package com.gwirium.sdk.core

abstract class GwiriumApp {

    abstract fun screen(): Any

    open fun dispatch(
        action: String,
        params: Map<String, Any?> = emptyMap()
    ) {}

    open fun onCreate() {}

    open fun onDestroy() {}
}