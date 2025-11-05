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

import app.cash.turbine.test
import com.demo.poc.core.data.testdoubles.TestAppNetworkDataSource
import com.demo.poc.core.data.model.OnNewsUiState
import com.demo.poc.core.testing.data.newsItemsTestData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

class NewsRepositoryImplTest {

    private val testScope = TestScope(UnconfinedTestDispatcher())

    /**
     * Subject under test
     */
    private lateinit var subject: NewsRepositoryImpl

    private lateinit var network: TestAppNetworkDataSource

    @Before
    fun setup() {
        network = TestAppNetworkDataSource()

        subject = NewsRepositoryImpl(
            network = network, UnconfinedTestDispatcher()
        )
    }

    @Test
    fun offlineFirstNewsRepository_news_stream_fetched_from_network() =
        testScope.runTest {
            subject.getNewsArticles().test {
                assertEquals(OnNewsUiState.Loading, awaitItem())
                assertEquals(OnNewsUiState.Success(newsItemsTestData), awaitItem())
                awaitComplete()
            }
        }

    @Test
    fun offlineFirstNewsRepository_news_stream_catching_errors() = runTest {
        flow {

            emit(newsItemsTestData)
            throw Exception("Test Done")

        }.asNewsUiState().test {
            assertEquals(OnNewsUiState.Loading, awaitItem())
            assertEquals(OnNewsUiState.Success(newsItemsTestData), awaitItem())

            when (val errorResult = awaitItem()) {
                is OnNewsUiState.Error -> assertEquals(
                    "Test Done",
                    errorResult.exception.message,
                )

                OnNewsUiState.Loading,
                is OnNewsUiState.Success,
                    -> throw IllegalStateException(
                    "The flow should have emitted an Error Result",
                )
            }

            awaitComplete()
        }
    }

    fun <T> Flow<T>.asNewsUiState(): Flow<OnNewsUiState<T>> =
        map<T, OnNewsUiState<T>> { OnNewsUiState.Success(it) }
            .onStart { emit(OnNewsUiState.Loading) }
            .catch { emit(OnNewsUiState.Error(it)) }
}
