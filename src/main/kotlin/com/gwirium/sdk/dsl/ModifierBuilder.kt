package com.gwirium.sdk.dsl
import com.gwirium.sdk.core.ModifierSpec
import com.gwirium.sdk.core.PaddingSpec

class ModifierBuilder {
    private var padding: PaddingSpec? = null
    var fillMaxSize = false
    var fillMaxWidth = false
    var fillMaxHeight = false

    fun fillMaxSize() {
        fillMaxSize = true
    }

    fun fillMaxWidth() {
        fillMaxWidth = true
    }

    fun fillMaxHeight() {
        fillMaxHeight = true
    }

    fun padding(all: Int) {
        padding = PaddingSpec(
            start = all,
            top = all,
            end = all,
            bottom = all
        )
    }

    fun padding(
        horizontal: Int,
        vertical: Int
    ) {

        padding = PaddingSpec(
            start = horizontal,
            end = horizontal,
            top = vertical,
            bottom = vertical
        )
    }

    fun padding(
        start: Int = 0,
        top: Int = 0,
        end: Int = 0,
        bottom: Int = 0
    ) {

        padding = PaddingSpec(
            start,
            top,
            end,
            bottom
        )
    }


    fun build() =
        ModifierSpec(
            fillMaxSize = fillMaxSize,
            fillMaxWidth = fillMaxWidth,
            fillMaxHeight = fillMaxHeight,
            padding = padding
        )
}