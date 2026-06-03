package com.gwirium.sdk.runtime

interface ContractApi {

    suspend fun read(
        function: String,
        args: List<Any> = emptyList()
    ): Any?

    suspend fun write(
        function: String,
        args: List<Any> = emptyList()
    ): String
}