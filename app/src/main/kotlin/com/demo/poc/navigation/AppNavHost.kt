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

package com.demo.poc.navigation

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.navOptions
import com.demo.poc.feature.detail.navigation.newsDetailScreen
import com.demo.poc.feature.detail.navigation.navigateToNewsDetail
import com.demo.poc.feature.home.navigation.HomeBaseRoute
import com.demo.poc.feature.home.navigation.homeSection
import com.demo.poc.ui.MyAppState

/**
 * All navigation graph. Navigation is organized as explained at
 * https://d.android.com/jetpack/compose/nav-adaptive
 *
 * The navigation graph defined in this file defines the different top level and other routes. Navigation
 * within each route is handled using state and Back Handlers.
 */
@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    appState: MyAppState,
    windowAdaptiveInfo: WindowAdaptiveInfo,
) {
    val navController = appState.navController

            NavHost(
                navController = navController,
                startDestination = HomeBaseRoute,
                modifier = modifier,
            ) {
                homeSection(onNewsClick = { newsItem -> navController.navigateToNewsDetail(newsItem.title, newsItem.description, newsItem.urlToImage,navOptions = getNavOptions(appState.navController)) })

                newsDetailScreen(windowAdaptiveInfo, onBackClick = navController::popBackStack)

            }

}

fun getNavOptions(navController: NavHostController) =  navOptions {
    // Pop up to the start destination of the graph to
    // avoid building up a large stack of destinations
    // on the back stack as users select items
    popUpTo(navController.graph.findStartDestination().id) {
        saveState = true
    }
    // Avoid multiple copies of the same destination when
    // reselecting the same item
    launchSingleTop = true
    // Restore state when reselecting a previously selected item
    restoreState = true
}