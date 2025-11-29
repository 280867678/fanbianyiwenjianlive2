package com.danikula.videocache.net;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes6.dex */
public class HeaderIntercepter implements Interceptor {
    private Map<String, String> headerMap = new HashMap();

    public HeaderIntercepter() {
        this.headerMap.put("User-Agent", "Lavf/57.83.100");
        this.headerMap.put("Accept", "*/*");
        this.headerMap.put("Range", "bytes=0-");
        this.headerMap.put("Icy-MetaData", "1");
        this.headerMap.put("Host", "172.16.10.25:9427");
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request.Builder newBuilder = chain.request().newBuilder();
        for (String str : this.headerMap.keySet()) {
            newBuilder.addHeader(str, this.headerMap.get(str));
        }
        return chain.proceed(newBuilder.build());
    }
}
