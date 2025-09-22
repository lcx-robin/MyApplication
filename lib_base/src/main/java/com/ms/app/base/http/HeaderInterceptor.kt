package com.ms.app.base.http

import okhttp3.Interceptor
import okhttp3.Response

class HeaderInterceptor : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val newBuilder = request.newBuilder()
        newBuilder.addHeader("Content-type", "application/json; charset=utf-8")
            .addHeader("Accept", "application/json")
            .addHeader("Accept-Encoding", "gzip")

        val host = request.url.host
        val url = request.url

        return chain.proceed(newBuilder.build())
    }

}