package com.danikula.videocache.net;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class OkHttpManager {
    private OkHttpClient.Builder builder;
    private RetryIntercepter retryIntercepter;

    /* access modifiers changed from: private */
    public static class OkHttpHolder {
        private static final OkHttpManager instance = new OkHttpManager();
    }

    private OkHttpManager() {
        this.retryIntercepter = new RetryIntercepter(3);
        OkHttpClient.Builder builder2 = new OkHttpClient.Builder();
        builder2.connectTimeout(30, TimeUnit.SECONDS);
        builder2.writeTimeout(30, TimeUnit.SECONDS);
        builder2.readTimeout(30, TimeUnit.SECONDS);
        builder2.addInterceptor(this.retryIntercepter);
        builder2.addInterceptor(new RepResultIntercepter());
        builder2.retryOnConnectionFailure(true);
        this.builder = builder2;
    }

    public static OkHttpManager getInstance() {
        return OkHttpHolder.instance;
    }

    public Call initRequest(String str, long j) throws IOException {
        Request.Builder builder2 = new Request.Builder();
        builder2.url(str);
        builder2.header("Range", "bytes=" + j + "-");
        Request build = builder2.build();
        this.retryIntercepter.setRetryNum(0);
        return this.builder.build().newCall(build);
    }

    public Response requestHeader(String str) throws IOException {
        Request.Builder builder2 = new Request.Builder();
        builder2.url(str);
        Request build = builder2.build();
        this.retryIntercepter.setRetryNum(0);
        return this.builder.build().newCall(build).execute();
    }
}
