package com.seven.movie.net.global;

import com.jess.arms.http.GlobalHttpHandler;
import com.seven.movie.commonservice.api.ApiConstant;
import okhttp3.Interceptor.Chain;
import okhttp3.Request;
import okhttp3.Response;

public class NetHttpHandlerImpl implements GlobalHttpHandler {
    private static final String TAG = "NetHttpHandlerImpl";

    public Request onHttpRequestBefore(Chain chain, Request request) {
        return (request.url().uri().getPath().endsWith("gif") == null && request.url().uri().getPath().endsWith("GIF") == null) ? request : request;
    }

    public Response onHttpResultResponse(String str, Chain chain, Response response) {
        if (response.request().url().uri().getPath().endsWith("gif") == null) {
            if (response.request().url().uri().getPath().endsWith("GIF") == null) {
                if (response.request().url().uri().getPath().contains(ApiConstant.MESSAGE_GET) != null) {
                    return response;
                }
            }
        }
        return response;
    }
}
