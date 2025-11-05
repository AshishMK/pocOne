/*
 * Copyright 2022 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.demo.poc.core.network.retrofit

import com.demo.poc.core.network.AppNetworkDataSource
import com.demo.poc.core.network.BuildConfig
import com.demo.poc.core.network.model.NetworkNewsItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.Call
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Retrofit API declaration for JU app Network API
 */
private interface RetrofitAppNetworkApi {
    @GET(value = "everything")
    suspend fun getNewsArticles(
        @Query("q") query: String = "apple",
        @Query("from") from: String = "2025-11-02",
        @Query("to") to: String = "2025-11-02",
        @Query("sortBy") sortBy: String = "popularity",
        @Query("apiKey") apiKey: String = BuildConfig.API_KEY

    ): NetworkResponse<List<NetworkNewsItem>>

}

private const val APP_BASE_URL = BuildConfig.BACKEND_URL

/**
 * Wrapper for data provided from the [APP_BASE_URL]
 */
@Serializable
private data class NetworkResponse<T>(
    val articles: T,
)

/**
 * [Retrofit] backed [AppNetworkDataSource]
 */
@Singleton
internal class RetrofitAppNetwork @Inject constructor(
    networkJson: Json,
    okhttpCallFactory: dagger.Lazy<Call.Factory>,
) : AppNetworkDataSource {

    private val networkApi =
        Retrofit.Builder()
            .baseUrl(APP_BASE_URL)
            // We use callFactory lambda here with dagger.Lazy<Call.Factory>
            // to prevent initializing OkHttp on the main thread.
            .callFactory { okhttpCallFactory.get().newCall(it) }
            .addConverterFactory(
                networkJson.asConverterFactory("application/json".toMediaType()),
            )
            .build()
            .create(RetrofitAppNetworkApi::class.java)


    // works like data source
    override  fun getNewsArticles():Flow<List<NetworkNewsItem>> =
        flow {

            emit(networkApi.getNewsArticles().articles)
        }
}
