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

package com.demo.poc.core.data.test.repository

import com.demo.poc.core.network.AppDispatchers.IO
import com.demo.poc.core.network.Dispatcher
import com.demo.poc.core.data.model.OnNewsUiState
import com.demo.poc.core.data.repository.NewsRepository
import com.demo.poc.core.model.data.NewsItem
import com.demo.poc.core.testing.data.newsItemsTestData
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

/**
 * Fake implementation of the [NewsRepository] that retrieves the Categories from a JSON String, and
 * uses a local DataStore instance to save and retrieve followed category ids.
 *
 * This allows us to run the app with fake data, without needing an internet connection or working
 * backend.
 */
 class FakeNewsRepository @Inject constructor(
    @Dispatcher(IO) private val ioDispatcher: CoroutineDispatcher,

    ) : NewsRepository {
    override fun getNewsArticles(): Flow<OnNewsUiState<List<NewsItem>>> = flow {
        emit(
            OnNewsUiState.Success(newsItemsTestData)
        )
    }.flowOn(ioDispatcher)
}


