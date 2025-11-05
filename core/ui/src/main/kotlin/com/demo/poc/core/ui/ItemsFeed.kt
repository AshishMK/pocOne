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

package com.demo.poc.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import com.demo.poc.core.model.data.NewsItem

/**
 * An extension on [LazyListScope] defining a feed with news items.
 * Depending on the [feedState], this might emit no items.
 */
fun LazyGridScope.itemFeed(
    newsItems: List<NewsItem>,
    onNewsClick: (NewsItem) -> Unit
) {
    items(items = newsItems, key = { it.id }, contentType = { "itemFeedItem" }) { newsItem ->
        ItemResourceCardForList(
            newsItem = newsItem,
            onClick = {
                onNewsClick(newsItem)
            },
            modifier = Modifier
                .padding(horizontal = 8.dp)
                .animateItem(),
        )
    }
}

/**
 * A sealed hierarchy describing the state of the feed of news items.
 */
sealed interface ItemFeedUiState {
    /**
     * The feed is still loading.
     */
    data object Loading : ItemFeedUiState

    /**
     * The feed is loaded with the given list of news items.
     */
    data class Success(
        /**
         * The list of news items contained in this feed.
         */
        val feed: List<NewsItem>,
    ) : ItemFeedUiState
}

@Preview
@Preview(device = Devices.TABLET)
@Composable
private fun ItemFeedContentPreview(
    @PreviewParameter(NewsResourcePreviewParameterProvider::class)
    newsItems: List<NewsItem>,
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(150.dp),
        contentPadding = PaddingValues(0.dp),
        horizontalArrangement = Arrangement.spacedBy(0.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        itemFeed(
            newsItems = newsItems,
            onNewsClick = {},
        )
    }
}
