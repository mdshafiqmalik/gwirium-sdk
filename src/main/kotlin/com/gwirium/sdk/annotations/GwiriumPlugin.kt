package com.gwirium.sdk.annotations

@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
annotation class GwiriumPlugin(
    val id: String,
    val name: String,
    val version: String
)