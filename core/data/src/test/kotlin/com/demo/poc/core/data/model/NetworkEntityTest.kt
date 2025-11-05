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

package com.demo.poc.core.data.model

import com.demo.poc.core.network.model.NetworkNewsItem
import com.demo.poc.core.network.model.asExternalModel
import org.junit.Test
import kotlin.test.assertEquals

class NetworkEntityTest {
/***
 * Tests correct conversion from network model to external model
 * */
    @Test
    fun networkNewsMapsToExternalModel() {
        val networkModel = NetworkNewsItem(
            title = "Test",
            description = "short description",
            publishedAt = "22025-11-02T22:26:24Z",
            urlToImage = "https://s.yimg.com/ny/api/res/1.2/kQ.dBJX_rW_GyyHMWaoMdQ--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD04MDA7Y2Y9d2VicA--/https://media.zenfs.com/en/ap.org/c2ebb78bd29b9fd9a679eb2b39103f68"
        )
        val entity = networkModel.asExternalModel(0)

        assertEquals(0, entity.id)
        assertEquals("Test", entity.title)
        assertEquals("short description", entity.description)
        assertEquals("22025-11-02T22:26:24Z", entity.publishedAt)
        assertEquals(
            "https://s.yimg.com/ny/api/res/1.2/kQ.dBJX_rW_GyyHMWaoMdQ--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD04MDA7Y2Y9d2VicA--/https://media.zenfs.com/en/ap.org/c2ebb78bd29b9fd9a679eb2b39103f68",
            entity.urlToImage
        )
    }
}
