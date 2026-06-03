package com.gwirium.sdk.core
import com.gwirium.sdk.core.ModifierSpec

data class ModifierSpec(
    val fillMaxSize: Boolean = false,
    val fillMaxWidth: Boolean = false,
    val fillMaxHeight: Boolean = false,


    val width: Int? = null,
    val height: Int? = null,
    val padding: PaddingSpec? = null,
    val background: String? = null,

    val borderColor: String? = null,
    val borderWidth: Int? = null
)