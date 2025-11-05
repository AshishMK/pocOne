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

package com.demo.poc.feature.detail.navigation

import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.demo.poc.feature.detail.NewsDetailRoute
import kotlinx.serialization.Serializable

@Serializable data class NewsDetailRoute(val newsTitle: String,val newsDescription: String,val newsImage: String?)

fun NavController.navigateToNewsDetail(newsTitle: String, newsDescription: String, newsImage: String?, navOptions: NavOptions? = null) =
    navigate(route = NewsDetailRoute(newsTitle, newsDescription, newsImage), navOptions)

fun NavGraphBuilder.newsDetailScreen(

    windowAdaptiveInfo: WindowAdaptiveInfo,
    onBackClick: () -> Unit,
) {
    composable<NewsDetailRoute> {

        NewsDetailRoute(windowAdaptiveInfo = windowAdaptiveInfo, onBackClick = onBackClick)

    }
}
