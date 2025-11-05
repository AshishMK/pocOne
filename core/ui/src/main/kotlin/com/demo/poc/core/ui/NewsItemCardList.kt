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

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImagePainter
import coil.compose.rememberAsyncImagePainter
import com.demo.poc.core.designsystem.R.drawable
import com.demo.poc.core.model.data.NewsItem

/**
 * [NewsItem] card used on the Home screen
 */

@OptIn(ExperimentalFoundationApi::class, ExperimentalSharedTransitionApi::class)
@Composable
fun ItemResourceCardForList(
    newsItem: NewsItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {

    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
        // Use custom label for accessibility services to communicate button's action to user.
        // Pass null for action to only override the label and not the actual action.
        modifier = modifier
            .border(
                0.dp,
                MaterialTheme.colorScheme.surface.copy(alpha = 0.12f),
                RoundedCornerShape(16.dp),
            )
            .testTag("newsItemCard:${newsItem.id}"),
    ) {
        Column {
            Row {

                ItemResourceHeaderImageList(
                    headerImageUrl = newsItem.urlToImage,
                )
            }
            Box(
                modifier = Modifier.padding(16.dp),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),

                ) {

                    ItemTitleList(
                        newsItem.title,
                        modifier = Modifier
                            .fillMaxWidth(),

                        )

                    Spacer(modifier = Modifier.height(4.dp))


                    ItemDescriptionText(
                        description = newsItem.description
                    )

                }
            }
        }
    }
}

@Composable
fun ItemResourceHeaderImageList(
    headerImageUrl: String?,
    modifier: Modifier = Modifier,
) {
    var isLoading by remember { mutableStateOf(true) }
    var isError by remember { mutableStateOf(false) }
    val imageLoader = rememberAsyncImagePainter(
        model = headerImageUrl,
        onState = { state ->
            isLoading = state is AsyncImagePainter.State.Loading
            isError = state is AsyncImagePainter.State.Error
        },
    )
    val isLocalInspection = LocalInspectionMode.current
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(170.dp),
        contentAlignment = Alignment.Center,
    ) {
        if (isLoading) {
            // Display a progress bar while loading
            CircularProgressIndicator(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(40.dp),
                color = MaterialTheme.colorScheme.tertiary,
            )
        }

        Image(
            modifier = modifier
                .fillMaxWidth()
                .height(180.dp),
            contentScale = ContentScale.Crop,
            painter = if (isError.not() && !isLocalInspection) {
                imageLoader
            } else {
                painterResource(drawable.core_designsystem_ic_placeholder_default)
            },
            // TODO b/226661685: Investigate using alt text of  image to populate content description
            // decorative image,
            contentDescription = null,
        )
    }
}

@Composable
fun ItemTitleList(
    newsItemTitle: String,
    modifier: Modifier = Modifier,
) {
    Text(
        newsItemTitle,
        style = MaterialTheme.typography.titleMedium,
        maxLines = 1,
        modifier = modifier,
    )
}

@Composable
fun ItemDescriptionText(
    description: String,
    modifier: Modifier = Modifier,
) {
    Text(
        modifier = modifier,
        text = description,
        overflow = TextOverflow.Ellipsis,
        maxLines = 2,

        style = MaterialTheme.typography.bodyMedium,
    )
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Preview("ItemResourceCardForList")
@Composable
private fun ExpandedItemResourcePreview(
    @PreviewParameter(NewsResourcePreviewParameterProvider::class)
    newsItems: List<NewsItem>,
) {
    CompositionLocalProvider(
        LocalInspectionMode provides true,
    ) {
        Surface {
            ItemResourceCardForList(
                newsItem = newsItems[0],
                onClick = {},
            )
        }

    }
}
