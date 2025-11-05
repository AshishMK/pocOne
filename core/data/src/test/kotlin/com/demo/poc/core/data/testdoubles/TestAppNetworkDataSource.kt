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

package com.demo.poc.core.data.testdoubles

import com.demo.poc.core.data.model.OnNewsUiState
import com.demo.poc.core.data.test.repository.FakeNewsRepository
import com.demo.poc.core.network.AppNetworkDataSource
import com.demo.poc.core.network.model.NetworkNewsItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.UnconfinedTestDispatcher

/**
 * Test double for [AppNetworkDataSource]
 */
class TestAppNetworkDataSource : AppNetworkDataSource {

    var source = FakeNewsRepository(UnconfinedTestDispatcher())

    private val getNewsArticles = runBlocking { source.getNewsArticles().first() }
    override fun getNewsArticles(): Flow<List<NetworkNewsItem>> {
        return flow {

            emit((getNewsArticles as OnNewsUiState.Success).data.map { news ->
                NetworkNewsItem(
                    news.title,
                    news.description,
                    news.publishedAt,
                    news.urlToImage
                )
            })
        }
    }
}