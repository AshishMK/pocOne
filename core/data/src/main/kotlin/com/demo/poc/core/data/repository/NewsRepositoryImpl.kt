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

package com.demo.poc.core.data.repository

import android.util.Log
import com.demo.poc.core.network.AppDispatchers
import com.demo.poc.core.network.Dispatcher
import com.demo.poc.core.data.model.OnNewsUiState
import com.demo.poc.core.model.data.NewsItem
import com.demo.poc.core.network.AppNetworkDataSource
import com.demo.poc.core.network.model.asExternalModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject

/**
 * Disk storage backed implementation of the [NewsRepository].
 */
internal class NewsRepositoryImpl @Inject constructor(
    private val network: AppNetworkDataSource,
    @Dispatcher(AppDispatchers.IO) private val ioDispatcher: CoroutineDispatcher,
) : NewsRepository {

    override fun getNewsArticles(): Flow<OnNewsUiState<List<NewsItem>>> {
        return flow {

            network.getNewsArticles().onStart { emit(OnNewsUiState.Loading) }
                .catch { throwable ->
                emit(

                    OnNewsUiState.Error(
                            throwable
                        )
                    )
                }.map { items -> items.mapIndexed {  index, newsItem-> newsItem.asExternalModel(index)} }
                .collect { it ->
                    emit(OnNewsUiState.Success(it))

                }


        }.flowOn(ioDispatcher)
    }
}
