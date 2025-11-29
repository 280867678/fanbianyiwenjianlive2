package com.jess.arms.http;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import okhttp3.Interceptor.Chain;
import okhttp3.Request;
import okhttp3.Response;

class GlobalHttpHandler$1 implements GlobalHttpHandler {
    @NonNull
    public Request onHttpRequestBefore(@NonNull Chain chain, @NonNull Request request) {
        return request;
    }

    @NonNull
    public Response onHttpResultResponse(@Nullable String str, @NonNull Chain chain, @NonNull Response response) {
        return response;
    }

    GlobalHttpHandler$1() {
    }
}
