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

@file:Suppress("ktlint:standard:max-line-length")

package com.demo.poc.core.ui

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.demo.poc.core.model.data.NewsItem
import com.demo.poc.core.ui.PreviewParameterData.newsItems

/**
 * This [PreviewParameterProvider](https://developer.android.com/reference/kotlin/androidx/compose/ui/tooling/preview/PreviewParameterProvider)
 * provides list of [NewsItem] for Composable previews.
 */
class NewsResourcePreviewParameterProvider : PreviewParameterProvider<List<NewsItem>> {

    override val values: Sequence<List<NewsItem>> = sequenceOf(newsItems)
}

object PreviewParameterData {

    val newsItems = listOf(
        NewsItem(
            id = 1,
          //  author = "Hartley Charlton",
            title = "New Apple TV and HomePod Mini Likely Launching Soon",
            description = "A new Apple TV and HomePod mini could launch as soon as this month, Bloomberg's Mark Gurman today suggested. In today's \"Power On\" newsletter, Gurman said that Apple retail stores are planning an overnight refresh on the evening of November 11, where cha…",
            publishedAt = "2025-11-02T13:49:43Z",
            urlToImage = "https://images.macrumors.com/t/ifIMjGGsqFD-tNpexKNi3ish2W4=/2500x/article-new/2025/01/HomePod-mini-and-Apple-TV.jpg"
        ),
        NewsItem(
            id = 2,
            //author = "Mitchel Broussard",
            title = "Amazon Takes $49 Off Apple Watch SE 3 in Early Black Friday Sale",
            description = "We began tracking early Black Friday deals yesterday, and a new discount has emerged on the Apple Watch SE 3 today. You can get the 44mm GPS model for \$229.99, down from \$279.00, a \$49 discount and the best price we've ever seen on this brand new Apple Watch.…",
            publishedAt = "22025-11-02T22:26:24Z",
            urlToImage = "https://images.macrumors.com/t/2YoSJg3RGQ4pE5DuXAysOP9fvSA=/2500x/article-new/2025/11/apple-watch-se-3-mint.jpeg"
        ),
        NewsItem(
            id = 3,
         //   author = "Lauren Edmonds",
            title = "A 17-year-old earned $72,000 after investing his e-commerce profits into stocks. Here's why he bet on the tech industry.",
            description = "The teenager told BI he had a good feeling about investing in tech companies in 2024. I caught the AI wave at the perfect time,he said.",
            publishedAt = "2025-11-02T21:18:58Z",
            urlToImage = "https://i.insider.com/6906840a0be9845f2dc58c71?width=1200&format=jpeg"
        ),
        NewsItem(
            id = 4,
         //   author = "Insider Inc.",
            title = "We quit our jobs and turned our obsession with true crime into a hit podcast — then we broke news on a major murder case",
            description = "We're a married couple who channeled our mutual obsession with true crime into a full-time podcasting business that eventually replaced our careers.",
            publishedAt = "2025-11-02T10:19:01Z",
            urlToImage = "https://www.businessinsider.com/public/assets/logos/og-image-logo-social.png?v=2023-11"
        ),
    )
}
