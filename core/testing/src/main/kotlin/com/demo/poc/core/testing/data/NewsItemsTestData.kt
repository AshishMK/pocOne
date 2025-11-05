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

@file:Suppress("ktlint:standard:max-line-length")

package com.demo.poc.core.testing.data

import com.demo.poc.core.model.data.NewsItem

val newsItemsTestData: List<NewsItem> =  listOf(
    NewsItem(
        id = 0,
        //  author = "Hartley Charlton",
        title = "Report: New Apple TV and HomePod mini could launch shortly, but don’t be too hopeful",
        description = "In the latest Power On newsletter, Bloomberg’s Mark Gurman outlined that Apple retail employees are being asked to prepare for an overnight refresh on the evening of November 11th, signaling potential store changes on November 12th – though they might be mino…",
        publishedAt = "2025-11-02T13:49:43Z",
        urlToImage = "https://heise.cloudimg.io/bound/1200x1200/q85.png-lossy-85.webp-lossy-85.foil1/_www-heise-de_/imgs/18/4/9/6/6/8/1/1/shutterstock_2074445740-537b5452e842cc38.jpg"
    ),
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

    NewsItem(
        id = 5,
        //  author = "Hartley Charlton",
        title = "Today's the final day to get this MacBook Pro for 78% off",
        description = "TL;DR: Keep the holiday blues at bay with a MacBook Pro for just $429.97 (reg. $1,999). \n" +
            "The holidays are right around the corner, and there are some exciting things up for grabs around here.\n" +
            "This refurbished 2020 MacBook Pro may be a little too big to be a s…",
        publishedAt = "2025-11-02T13:49:43Z",
        urlToImage = "https://i0.wp.com/boingboing.net/wp-content/uploads/2025/10/Apple-MacBook-Pro-13-2.jpg?fit=1260%2C946&quality=60&ssl=1"
    ),
    NewsItem(
        id = 6,
        //author = "Mitchel Broussard",
        title = "Prince William burnishes credentials as king-in-waiting with Earthshot Prize and COP30 in Brazil",
        description = "We’ve seen a lot of Prince William recently — and we’re going to see a lot more.  The heir to the British throne will be on the streets of Rio de Janeiro..",
        publishedAt = "22025-11-02T22:26:24Z",
        urlToImage = "https://s.yimg.com/ny/api/res/1.2/kQ.dBJX_rW_GyyHMWaoMdQ--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD04MDA7Y2Y9d2VicA--/https://media.zenfs.com/en/ap.org/c2ebb78bd29b9fd9a679eb2b39103f68"
    ),
    NewsItem(
        id = 7,
        //   author = "Lauren Edmonds",
        title = "Llevar gafas contra la \"luz azul\" es cosa del pasado. El futuro son las gafas contra el reconocimiento",
        description = "El reconocimiento facial lleva años en nuestros móviles y cada vez se implanta en más sitios. Aeropuertos, investigaciones policiales y hasta apps que quieren implementarlo para  comprobar que somos humanos. Cada vez más sistemas quieren vernos la cara y la p…",
        publishedAt = "2025-11-02T21:18:58Z",
        urlToImage = "https://i.blogs.es/996bde/pexels-karola-g-7588113/840_560.jpeg"
    ),
    NewsItem(
        id = 8,
        //   author = "Insider Inc.",
        title = "No esperes al 1 de enero: si tienes que comprar tu baliza V16, Leroy Merlin las tiene por menos de 40 euros",
        description = "Desde la DGT, ya llevan tiempo informando que, desde el próximo 1 de enero de 2026, tendremos que llevar una baliza V16 conectada. Si aún no tienes la tuya, en Leroy Merlin hemos encontrado algunos modelos que te pueden venir muy bien y que, ahora, podrás con…",
        publishedAt = "2025-11-02T10:19:01Z",
        urlToImage = "https://i.blogs.es/f8d97d/balizas-v16/840_560.jpeg"
    ),
    NewsItem(
        id = 9,
        //  author = "Hartley Charlton",
        title = "El legado enterrado: el negocio detrás de la gestión de nuestra huella digital una vez nos hemos muer",
        description = "La madre de María falleció en Burgos en 2013 y algunos de sus amigos de Facebook todavía la siguen felicitando por su cumpleaños. “No tenía ni tengo su usuario y contraseña. Cuando murió, acabé llamando a un teléfono y me dijeron que tenía que mandar un e-mai…",
        publishedAt = "2025-11-02T13:49:43Z",
        urlToImage = "https://i.blogs.es/e24ec8/photo-1759931300350-39eb98d8ed74/840_560.jpeg"
    ),
    NewsItem(
        id = 10,
        //author = "Mitchel Broussard",
        title = "Amazon Takes $49 Off Apple Watch SE 3 in Early Black Friday Sale",
        description = "We began tracking early Black Friday deals yesterday, and a new discount has emerged on the Apple Watch SE 3 today. You can get the 44mm GPS model for \$229.99, down from \$279.00, a \$49 discount and the best price we've ever seen on this brand new Apple Watch.…",
        publishedAt = "22025-11-02T22:26:24Z",
        urlToImage = "https://images.macrumors.com/t/2YoSJg3RGQ4pE5DuXAysOP9fvSA=/2500x/article-new/2025/11/apple-watch-se-3-mint.jpeg"
    ),
    NewsItem(
        id = 11,
        //   author = "Lauren Edmonds",
        title = "Hace 55 años, un ingeniero se encerró en su sótano para crear una moto con apodo de perro: fue el renacer de Moto Guzzi",
        description = "Ducati, Yamaha o hasta Aprilia y KTM puede que sean nombres que te suenen de algo si te digo que pienses en una marca de motos. Sin embargo, si te hablo de Moto Guzzi, puede que el nombre no te inspire nada en absoluto. Se trata de un mítico fabricante de mot…",
        publishedAt = "2025-11-02T21:18:58Z",
        urlToImage = "https://i.blogs.es/68ea15/v7sport72_01/840_560.jpeg"
    ),
    NewsItem(
        id = 12,
        //   author = "Insider Inc.",
        title = "Dreame Aqua10 Ultra Roller Review: Just Buy a Mop",
        description = "Dreamers newest mop-bot has a lot of cool ideas, but fails to deliver on some of the most basic robot vacuum abilities.",
        publishedAt = "2025-11-02T10:19:01Z",
        urlToImage = "https://gizmodo.com/app/uploads/2025/10/Dreame-Aqua10-Ultra-Roller-review-01-1200x675.jpg"
    ),
)
