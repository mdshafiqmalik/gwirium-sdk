package com.gwirium.sdk.dsl

import com.gwirium.sdk.core.ModifierSpec

fun Modifier(
    block: ModifierBuilder.() -> Unit
): ModifierSpec {

    val builder = ModifierBuilder()

    builder.block()

    return builder.build()
}