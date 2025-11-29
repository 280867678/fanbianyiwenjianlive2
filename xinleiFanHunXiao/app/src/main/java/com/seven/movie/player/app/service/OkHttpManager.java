package com.seven.movie.player.app.service;

import com.danikula.videocache.net.RepResultInterceptor;
import com.danikula.videocache.net.RetryIntercepter;
import com.danikula.videocache.net.SSLSocketClient;
import java.util.concurrent.TimeUnit;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpHeaders;

/* loaded from: classes2.dex */
public class OkHttpManager {
    private static final int OK_HTTP_TIME_OUT = 30;
    private OkHttpClient.Builder builder;
    private OkHttpClient client;
    private RetryIntercepter retryIntercepter;

    private OkHttpManager() {
        this.retryIntercepter = new RetryIntercepter(3);
        this.builder = new OkHttpClient.Builder().connectTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).addInterceptor(this.retryIntercepter).sslSocketFactory(SSLSocketClient.getSSLSocketFactory(), SSLSocketClient.getTrustManager()).hostnameVerifier(SSLSocketClient.getHostnameVerifier()).addInterceptor(new ZipInterceptor()).addInterceptor(new RepResultInterceptor()).retryOnConnectionFailure(true);
        this.client = this.builder.build();
    }

    public static OkHttpManager getInstance() {
        return OkHttpHolder.instance;
    }

    /* loaded from: classes2.dex */
    private static class OkHttpHolder {
        private static final OkHttpManager instance = new OkHttpManager();

        private OkHttpHolder() {
        }
    }

    public void request(String str, Callback callback) {
        this.client.newCall(new Request.Builder().url(str).addHeader(HttpHeaders.ACCEPT_ENCODING, HttpHeaderValues.GZIP).build()).enqueue(callback);
    }
}
