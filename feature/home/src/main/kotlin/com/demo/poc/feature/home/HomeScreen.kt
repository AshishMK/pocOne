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

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsBottomHeight
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.demo.poc.core.designsystem.theme.LocalTintTheme
import com.demo.poc.core.designsystem.theme.PocTheme
import com.demo.poc.core.model.data.NewsItem
import com.demo.poc.core.ui.DevicePreviews
import com.demo.poc.core.ui.ItemFeedUiState
import com.demo.poc.core.ui.NewsResourcePreviewParameterProvider
import com.demo.poc.core.ui.itemFeed

@Composable
internal fun HomeScreenRoute(
    onNewsClick: (NewsItem) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val feedState by viewModel.feedState.collectAsStateWithLifecycle()
    HomeScreen(onNewsClick, feedState = feedState)
}

@Composable
fun HomeScreen(
    onNewsClick: (NewsItem) -> Unit,
    feedState: ItemFeedUiState, modifier: Modifier = Modifier
) {
    when (feedState) {
        ItemFeedUiState.Loading -> LoadingState(modifier)
        is ItemFeedUiState.Success -> if (feedState.feed.isNotEmpty()) {
            NewsGrid(newsItems = feedState.feed, modifier = modifier, onNewsClick = onNewsClick)
        } else {
            EmptyState(modifier)
        }
    }
}

@Composable
private fun EmptyState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize()
            .testTag("news:empty"),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        val iconTint = LocalTintTheme.current.iconTint
        Image(
            modifier = Modifier.fillMaxWidth(),
            painter = painterResource(id = R.drawable.feature_home_img_empty_cart),
            colorFilter = if (iconTint != Color.Unspecified) ColorFilter.tint(iconTint) else null,
            contentDescription = null,
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = stringResource(id = R.string.feature_home_empty_error),
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
        )

    }
}

@Composable
private fun LoadingState(modifier: Modifier = Modifier) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(
            modifier = Modifier//.align(Alignment.Center) align individual element to the center of the parent
                .size(40.dp)
                .testTag(stringResource(id = R.string.feature_home_loading)),
            color = MaterialTheme.colorScheme.tertiary,

            )
    }
}

@Composable
private fun NewsGrid(
    newsItems: List<NewsItem>,
    onNewsClick: (NewsItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollableState = rememberLazyGridState()
    Box(
        modifier = modifier
            .fillMaxSize(),
    ) {
        LazyVerticalGrid(
            columns = GridCells.Adaptive(150.dp),
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(0.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            state = scrollableState,
            modifier = Modifier
                .fillMaxSize()
                .testTag("news:feed"),
        ) {
            itemFeed(
                newsItems = newsItems,
                onNewsClick = onNewsClick,
            )
            item(span = { GridItemSpan(maxLineSpan) }) {
                Spacer(Modifier.windowInsetsBottomHeight(WindowInsets.safeDrawing))
            }
            /* item(span = GridItemSpan.FullLine) {
                 Spacer(Modifier.windowInsetsBottomHeight(WindowInsets.safeDrawing))
             }*/
        }

    }
}

@DevicePreviews
@Composable
fun HomeScreenPreview(
    @PreviewParameter(NewsResourcePreviewParameterProvider::class)
    newsItems: List<NewsItem>
) {
    HomeScreen(onNewsClick = {}, ItemFeedUiState.Success(newsItems))
}

@Preview
@Composable
fun HomeScreenEmptyPreview(
) {
    PocTheme {

        HomeScreen(onNewsClick = {}, ItemFeedUiState.Success(emptyList()))
    }
}

@Preview
@Composable
fun HomeScreenLoadingPreview(
) {
    PocTheme {

        HomeScreen(onNewsClick = {}, ItemFeedUiState.Loading)
    }
}

