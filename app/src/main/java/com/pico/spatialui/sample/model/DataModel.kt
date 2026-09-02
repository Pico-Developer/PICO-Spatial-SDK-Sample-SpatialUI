/*
 * Copyright 2025 - 2026 PICO. All rights reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.pico.spatialui.sample.model

import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class CardData(
    val id: String,
    @DrawableRes val imageId: Int,
    val imageDescription: String? = null
)

data class UserData(
    val id: String,
    @StringRes val nameRes: Int,
    @StringRes val descriptionRes: Int,
    @DrawableRes val imageId: Int,
    @ColorRes val bgId: Int,
    val imageDescription: String? = null,
    val hot: Boolean = false
)

data class Suggestion(@StringRes val valueRes: Int, val hot: Boolean)

data class Category(@StringRes val nameRes: Int, val isSelected: Boolean)

data class User(
    val id: String,
    @DrawableRes val imageId: Int,
    @StringRes val nameRes: Int,
    @StringRes val descriptionRes: Int,
    val hot: Boolean = false,
    val isFollowing: Boolean = false,
    val isFollower: Boolean = false
)
