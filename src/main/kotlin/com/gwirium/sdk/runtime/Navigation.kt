package com.gwirium.sdk.runtime

interface NavigationApi {

    fun push(screenId: String)

    fun pop()

    fun replace(screenId: String)
}