package com.tencent.qcloud.core.http;

import com.tencent.qcloud.core.http.HttpLoggingInterceptor;
import com.tencent.qcloud.core.http.QCloudHttpClient;
import com.tencent.qcloud.core.http.interceptor.RetryInterceptor;
import com.tencent.qcloud.core.http.interceptor.TrafficControlInterceptor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import okhttp3.Call;
import okhttp3.Dns;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;

/* loaded from: classes2.dex */
public class OkHttpClientImpl extends NetworkClient {
    public EventListener.Factory mEventListenerFactory = new C3439a(this);
    public OkHttpClient okHttpClient;

    /* renamed from: com.tencent.qcloud.core.http.OkHttpClientImpl$a */
    /* loaded from: classes2.dex */
    public class C3439a implements EventListener.Factory {
        public C3439a(OkHttpClientImpl okHttpClientImpl) {
        }

        @Override // okhttp3.EventListener.Factory
        public EventListener create(Call call) {
            return new CallMetricsListener(call);
        }
    }

    @Override // com.tencent.qcloud.core.http.NetworkClient
    public NetworkProxy getNetworkProxy() {
        return new OkHttpProxy(this.okHttpClient);
    }

    @Override // com.tencent.qcloud.core.http.NetworkClient
    public void init(QCloudHttpClient.Builder builder, HostnameVerifier hostnameVerifier, Dns dns, HttpLogger httpLogger) {
        super.init(builder, hostnameVerifier, dns, httpLogger);
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(httpLogger);
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.HEADERS);
        this.okHttpClient = builder.mBuilder.followRedirects(true).followSslRedirects(true).hostnameVerifier(hostnameVerifier).dns(dns).connectTimeout(builder.connectionTimeout, TimeUnit.MILLISECONDS).readTimeout(builder.socketTimeout, TimeUnit.MILLISECONDS).writeTimeout(builder.socketTimeout, TimeUnit.MILLISECONDS).eventListenerFactory(this.mEventListenerFactory).addInterceptor(httpLoggingInterceptor).addInterceptor(new RetryInterceptor(builder.retryStrategy)).addInterceptor(new TrafficControlInterceptor()).build();
    }
}
