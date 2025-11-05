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

package com.demo.poc.core.testing.repository

import com.demo.poc.core.data.model.OnNewsUiState
import com.demo.poc.core.data.repository.NewsRepository
import com.demo.poc.core.model.data.NewsItem
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow

class TestNewsRepository : NewsRepository {
    /**
     * The backing hot flow for the list of news for testing.
     */
    private val newsFlow: MutableSharedFlow<OnNewsUiState<List<NewsItem>>> =
        MutableSharedFlow(replay = 1, onBufferOverflow = BufferOverflow.DROP_OLDEST)

    override fun getNewsArticles(): Flow<OnNewsUiState<List<NewsItem>>> = newsFlow


    /**
     * A test-only API to allow controlling the list of news from tests.
     */
    fun sendNews(news: List<NewsItem>) {
        newsFlow.tryEmit(OnNewsUiState.Success(news))
    }

}
