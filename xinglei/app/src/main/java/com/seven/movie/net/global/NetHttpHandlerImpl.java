package com.seven.movie.net.global;

import com.jess.arms.http.GlobalHttpHandler;
import com.seven.movie.commonservice.api.ApiConstant;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes14.dex */
public class NetHttpHandlerImpl implements GlobalHttpHandler {
    private static final String TAG = "NetHttpHandlerImpl";

    @Override // com.jess.arms.http.GlobalHttpHandler
    public Request onHttpRequestBefore(Interceptor.Chain chain, Request request) {
        if (request.url().uri().getPath().endsWith("gif") || request.url().uri().getPath().endsWith("GIF")) {
        }
        return request;
    }

    @Override // com.jess.arms.http.GlobalHttpHandler
    public Response onHttpResultResponse(String str, Interceptor.Chain chain, Response response) {
        if (response.request().url().uri().getPath().endsWith("gif") || response.request().url().uri().getPath().endsWith("GIF") || response.request().url().uri().getPath().contains(ApiConstant.MESSAGE_GET)) {
        }
        return response;
    }
}
