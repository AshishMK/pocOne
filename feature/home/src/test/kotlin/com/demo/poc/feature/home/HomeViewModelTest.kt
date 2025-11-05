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

package com.demo.poc.feature.home

import com.demo.poc.core.network.AppDispatchers
import com.demo.poc.core.network.Dispatcher
import com.demo.poc.core.testing.data.newsItemsTestData
import com.demo.poc.core.testing.repository.TestNewsRepository
import com.demo.poc.core.testing.util.MainDispatcherRule
import com.demo.poc.core.ui.ItemFeedUiState
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import javax.inject.Inject
import kotlin.test.assertEquals
import kotlin.test.assertIs

/**
 * To learn more about how this test handles Flows created with stateIn, see
 * https://developer.android.com/kotlin/flow/test#statein
 */

class HomeViewModelTest {



    @get:Rule
    val dispatcherRule = MainDispatcherRule()


    /**
     * Pto perform send data into repo which then emits it, so viewmodel can observe it
     * to validate our tests
     */
    private val newsRepository = TestNewsRepository()
    private lateinit var viewModel: HomeViewModel

    @Before
    fun setup() {
        viewModel = HomeViewModel(
            newsRepository = newsRepository
        )
    }

    @Test
    fun stateIsInitiallyLoading() = runTest {
        assertEquals(ItemFeedUiState.Loading, viewModel.feedState.value)
    }

    @Test
    fun fiveItem_showsInHome() = runTest {
        backgroundScope.launch(UnconfinedTestDispatcher()) { viewModel.feedState.collect() }

        newsRepository.sendNews(newsItemsTestData.take(5))
        val item = viewModel.feedState.value
        assertIs<ItemFeedUiState.Success>(item)
        assertEquals(item.feed.size, 5)
    }
    @Test
    fun empty_showsInHome() = runTest {
        backgroundScope.launch(UnconfinedTestDispatcher()) { viewModel.feedState.collect() }

        newsRepository.sendNews(emptyList())
        val item = viewModel.feedState.value
        assertIs<ItemFeedUiState.Success>(item)
        assertEquals(item.feed.size, 0)
    }
}
