/*
 * Copyright 2023 The Android Open Source Project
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

@file:OptIn(ExperimentalSharedTransitionApi::class, ExperimentalAnimationApi::class)

package com.demo.poc.feature.detail

import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.window.core.layout.WindowWidthSizeClass
import coil.compose.AsyncImagePainter
import coil.compose.rememberAsyncImagePainter
import com.demo.poc.core.ui.R as uiR
import com.demo.poc.core.designsystem.icon.AppIcons
import com.demo.poc.core.model.data.NewsItem
import com.demo.poc.core.ui.DevicePreviews
import com.demo.poc.core.ui.NewsResourcePreviewParameterProvider

@Composable
internal fun NewsDetailRoute(
    windowAdaptiveInfo: WindowAdaptiveInfo,
    onBackClick: () -> Unit,
    viewModel: ProductViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    NewsDetailScreen(
        newsItem = viewModel.newsItem,
        id = viewModel.newsItem.id,
        windowAdaptiveInfo = windowAdaptiveInfo,
        onBackClick = onBackClick,
        modifier = modifier,
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun NewsDetailScreen(
    newsItem: NewsItem,
    id: Int,
    windowAdaptiveInfo: WindowAdaptiveInfo,
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {},
) {

    val state = rememberScrollState()
    val isCompact =
        windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.COMPACT
    Box(
        modifier = modifier//.background(MaterialTheme.colorScheme.surface)
            .clip(RoundedCornerShape(16.dp))
            .fillMaxSize(),

        ) {
        FlowRow(
            modifier = Modifier
                .testTag("Scroll_News_Details")
                .fillMaxSize()
                .verticalScroll(state),
            //  .windowInsetsPadding(insets),
            horizontalArrangement = Arrangement.Center,
            verticalArrangement = if(isCompact)Arrangement.Top else Arrangement.Center,
            maxItemsInEachRow = 2,
        ) {
            Row(
                modifier = modifier
                    .height(400.dp)
                    .border(3.dp, MaterialTheme.colorScheme.primaryContainer, roundShape)
                    .clip(
                        roundShape,
                    ),
            ) {
                ProductImageLoader(
                    headerImageUrl = newsItem.urlToImage,
                    modifier = Modifier.widthIn(max = 600.dp)
                        .fillMaxHeight(),
                )

            }
            ContentDescription(Modifier.weight(1f), isCompact, newsItem, id)
            // ContentDescription(Modifier.weight(1.0f))
        }
        IconButton(
            onClick = { onBackClick() },
            modifier = Modifier
                .statusBarsPadding()

                .background(
                    color = Color(0xff121212).copy(alpha = .32f),
                    shape = CircleShape,
                ),
       ) {
            Icon(
                imageVector = AppIcons.ArrowBack,
                tint = Color.White,
                contentDescription = stringResource(
                    id = uiR.string.core_ui_back,
                ),
            )
        }

    }
}

private val roundShape = RoundedCornerShape(40.dp, 40.dp, 40.dp, 40.dp)

@Composable
fun ProductImageLoader(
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
        modifier = modifier,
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
            modifier = modifier,
            contentScale = ContentScale.Crop,
            painter = if (isError.not() && !isLocalInspection) {
                imageLoader
            } else {
                painterResource(com.demo.poc.core.designsystem.R.drawable.core_designsystem_ic_placeholder_default)
            },
            // TODO b/226661685: Investigate using alt text of  image to populate content description
            // decorative image,
            contentDescription = null,
        )
    }
}

@Composable
internal fun ContentDescription(
    modifier: Modifier = Modifier,
    isCompact: Boolean = true,
    newsItem: NewsItem,
    id: Int,
) {
    Column(
        modifier = modifier
            .heightIn(min = 400.dp)
            .padding(all = 16.dp),
        verticalArrangement = if (isCompact) Arrangement.Top else Arrangement.Center,

        ) {

        NewsItemTitle(
            modifier = Modifier,
            newsResourceTitle = newsItem.title,

            )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            text = newsItem.description,
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}

@Composable
fun NewsItemTitle(
    newsResourceTitle: String,
    modifier: Modifier = Modifier,
) {
    Text(
        modifier = modifier,
        textAlign = TextAlign.Start,
        text = newsResourceTitle,
        style = MaterialTheme.typography.headlineSmall,
    )
}

@Preview
@Composable
fun ContentImagesPreview(
    @PreviewParameter(NewsResourcePreviewParameterProvider::class)
    newsItems: List<NewsItem>,
) {
    ProductImageLoader(
        headerImageUrl = newsItems[0].urlToImage,
    )
}



@DevicePreviews
@Composable
fun NewsDetailScreenLoadedPreview(
    @PreviewParameter(NewsResourcePreviewParameterProvider::class)
    newsItems: List<NewsItem>,
) {
    NewsDetailScreen(
        newsItem = newsItems[0],
        id = newsItems[0].id,
        windowAdaptiveInfo = currentWindowAdaptiveInfo(),
        onBackClick = {},
    )
}
