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

package com.demo.poc.ui

import androidx.compose.ui.semantics.SemanticsActions.ScrollBy
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.test.espresso.Espresso
import androidx.test.espresso.NoActivityResumedException
import com.demo.poc.MainActivity
import com.demo.poc.core.data.model.OnNewsUiState
import com.demo.poc.core.data.repository.NewsRepository
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import javax.inject.Inject
import com.demo.poc.core.ui.R as UIR
import com.demo.poc.feature.home.R as HomeR

/**
 * Tests all the navigation flows that are handled by the navigation library.
 */
@HiltAndroidTest
class NavigationTest {

    /**
     * Manages the components' state and is used to perform injection on your test
     */
    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    /**
     * Use the primary activity to initialize the app normally.
     */
    @get:Rule(order = 2)
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    /**
     * Provided using FakeNewsRepository from :core:data-test
     */
    @Inject
    lateinit var newsRepository: NewsRepository

    // The strings used for matching in these tests
    private val navigateUp by composeTestRule.stringResource(UIR.string.core_ui_back)
    private val home by composeTestRule.stringResource(HomeR.string.feature_home_title)

    @Before
    fun setup() = hiltRule.inject()

    @Test
    fun firstScreen_isHome() {
        composeTestRule.apply {
            // VERIFY for you is selected
            onNodeWithText(home).assertIsDisplayed()
            //onNodeWithText(home).assertExists()
        }
    }

    /*
     * Home destination should never show an up affordance.
     */
    @Test
    fun topLevelDestinations_doNotShowUpArrow() {
        composeTestRule.apply {
            // GIVEN the user is on any of the top level destinations, THEN the Up arrow is not shown.
            onNodeWithContentDescription(navigateUp).assertDoesNotExist()

        }
    }

    @Test
    fun navigatingToNewsDetailFromHome_showsNewsDetails() {
        composeTestRule.apply {
            // Get the first news resource
            val newsItem = runBlocking {
                (newsRepository.getNewsArticles()
                    .first() as OnNewsUiState.Success).data[6]//.first()
            }
            onNodeWithTag("news:feed")
                .performScrollToNode(hasTestTag("newsItemCard:${newsItem.id}"))
                .fetchSemanticsNode()
                .apply {
                    val newsResourceCardNode = onNodeWithTag("newsItemCard:${newsItem.id}")
                        .fetchSemanticsNode()
                    config[ScrollBy].action?.invoke(
                        0f,
                        // to ensure the bottom of the card is visible,
                        // manually scroll the difference between the height of
                        // the scrolling node and the height of the card
                        (newsResourceCardNode.size.height - size.height).coerceAtLeast(0)
                            .toFloat(),
                    )
                }
            onNodeWithTag("newsItemCard:${newsItem.id}").performClick()
            onNodeWithContentDescription(navigateUp).assertExists()

        }
    }

    /*
     * Application should closes on back click at Home Screen
     */

    @Test(expected = NoActivityResumedException::class)
    fun homeDestination_back_quitsApp() {
        composeTestRule.apply {
            val newsItem = runBlocking {
                (newsRepository.getNewsArticles().first() as OnNewsUiState.Success).data.first()
            }
            onNodeWithTag("newsItemCard:${newsItem.id}").performClick()
            onNodeWithContentDescription(navigateUp).assertExists()
            onNodeWithContentDescription(navigateUp).performClick()

            // WHEN the user uses the system button/gesture to go back
            Espresso.pressBack()
            // THEN the app quits
        }
    }
}