package com.gwirium.sdk.core

import javax.lang.model.element.Modifier

sealed interface UiNode

data class ColumnNode(
    val modifier: ModifierSpec,
    val children: List<UiNode>
) : UiNode

data class RowNode(
    val modifier: ModifierSpec,
    val children: List<UiNode>
) : UiNode

data class TextNode(
    val modifier: ModifierSpec,
    val text: String
) : UiNode

data class ButtonNode(
    val modifier: ModifierSpec,
    val text: String,
    val action: String?
) : UiNode

data class SpacerNode(
    val modifier: ModifierSpec
) : UiNode

data class ImageNode(
    val modifier: ModifierSpec,
    val src: String
) : UiNode

data class IconNode(
    val modifier: ModifierSpec,
    val src: String
) : UiNode