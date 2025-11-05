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

import androidx.activity.ComponentActivity
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollToNode
import com.demo.poc.core.testing.data.newsItemsTestData
import com.demo.poc.core.ui.ItemFeedUiState
import org.junit.Rule
import org.junit.Test

/**
 * UI tests for [HomeScreen] composable.
 */
@OptIn(ExperimentalSharedTransitionApi::class)
class HomeScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun loading_showsLoadingSpinner() {
        composeTestRule.setContent {

            HomeScreen(
                feedState = ItemFeedUiState.Loading,
                onNewsClick = {},
            )
        }


        composeTestRule
            .onNodeWithTag(
                composeTestRule.activity.resources.getString(R.string.feature_home_loading),
            )
            .assertExists()
    }

    @Test
    fun feed_whenHasItems_showsItems() {
        composeTestRule.setContent {

            HomeScreen(
                feedState = ItemFeedUiState.Success(
                    newsItemsTestData.take(10),
                ),
                onNewsClick = {},
            )
        }



        composeTestRule
            .onNodeWithText(
                newsItemsTestData[0].title,
                substring = true,
            )
            .assertExists()
        //.assertHasClickAction()

        composeTestRule.onNode(hasScrollToNodeAction())
            .performScrollToNode(
                hasText(
                    newsItemsTestData[6].title,
                    substring = true,
                ),
            )

        composeTestRule.onNodeWithTag("newsItemCard:${newsItemsTestData[6].id}").assertHasClickAction()
        composeTestRule
            .onNodeWithText(
                newsItemsTestData[6].title,
                substring = true,
            )
            .assertExists()
    }

    @Test
    fun feed_whenHasNoItems_showsEmptyState() {
        composeTestRule.setContent {

            HomeScreen(
                feedState = ItemFeedUiState.Success(emptyList()),
                onNewsClick = {},
            )
        }


        composeTestRule
            .onNodeWithText(
                composeTestRule.activity.getString(R.string.feature_home_empty_error),
            )
            .assertExists()
    }
}
