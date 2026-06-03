package com.gwirium.sdk.runtime

interface WalletAPI {

    fun address(): String

    fun balance(): String
}