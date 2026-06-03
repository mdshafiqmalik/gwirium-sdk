package com.gwirium.sdk.dsl
import com.gwirium.sdk.core.*

class ScreenBuilder {
    lateinit var root: UiNode
    fun Column(
        modifier: ModifierSpec = ModifierSpec(),
        block: ColumnBuilder.() -> Unit
    ) {
        val builder = ColumnBuilder()
        builder.modifier = modifier
        builder.block()
        root = builder.build()
    }
}

fun screen(
    id: String,
    block: ScreenBuilder.() -> Unit
): ScreenNode {

    val builder = ScreenBuilder()

    builder.block()

    return ScreenNode(
        id = id,
        root = builder.root
    )
}
