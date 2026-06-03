package com.gwirium.sdk.dsl

import com.gwirium.sdk.core.*

class RowBuilder {

    private val children =
        mutableListOf<UiNode>()

    var modifier: ModifierSpec = ModifierSpec()
    fun Text(
        text: String
    ) {
        children += TextNode(modifier,text)
    }

    fun Button(
        text: String,
        action: String? = null
    ) {
        children += ButtonNode(modifier,text, action)
    }

    fun build(): RowNode {
        return RowNode(modifier,children)
    }
}