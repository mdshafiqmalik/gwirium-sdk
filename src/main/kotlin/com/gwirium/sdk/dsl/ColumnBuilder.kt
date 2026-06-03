package com.gwirium.sdk.dsl

import com.gwirium.sdk.core.*
import java.lang.reflect.Modifier

class ColumnBuilder {

    private val children = mutableListOf<UiNode>()

    var modifier: ModifierSpec = ModifierSpec()

    fun Text(
        modifier: ModifierSpec,
        text: String
    ) {
        children += TextNode(modifier,text)
    }

    fun Button(
        modifier: ModifierSpec,
        text: String,
        action: String? = null
    ) {
        children += ButtonNode(modifier,text, action)
    }

    fun Spacer(
        modifier: ModifierSpec
    ) {
        children += SpacerNode(modifier)
    }

    fun Image(
        modifier: ModifierSpec,
        src: String
    ) {
        children += ImageNode(modifier,src)
    }

    fun Icon(
        modifier: ModifierSpec,
        src: String
    ) {
        children += IconNode(modifier,src)
    }

    fun Row(
        modifier: ModifierSpec = ModifierSpec(),
        block: RowBuilder.() -> Unit
    ) {

        val builder = RowBuilder()

        builder.modifier = modifier

        builder.block()

        children += builder.build()
    }



    fun build(): ColumnNode {
        return ColumnNode(
            modifier = modifier,
            children = children
        )
    }
}