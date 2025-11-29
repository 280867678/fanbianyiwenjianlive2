package com.jess.arms.http.imageloader.glide;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.Request;
import okhttp3.Response;

public class ProgressInterceptor implements Interceptor {
    public static final Map<String, ProgressListener> LISTENER_MAP = new HashMap();

    public static void addListener(String str, ProgressListener progressListener) {
        LISTENER_MAP.put(str, progressListener);
    }

    public static void removeListener(String str) {
        LISTENER_MAP.remove(str);
    }

    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        chain = chain.proceed(request);
        String httpUrl = request.url().toString();
        if (!httpUrl.contains("#progress")) {
            return chain;
        }
        return chain.newBuilder().body(new ProgressResponseBody(httpUrl, chain.body())).build();
    }
}
