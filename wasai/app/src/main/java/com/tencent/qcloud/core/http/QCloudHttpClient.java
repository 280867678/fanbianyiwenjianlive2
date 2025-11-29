package com.tencent.qcloud.core.http;

import com.tencent.qcloud.core.auth.QCloudCredentialProvider;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.http.HttpLoggingInterceptor;
import com.tencent.qcloud.core.logger.QCloudLogger;
import com.tencent.qcloud.core.task.Task;
import com.tencent.qcloud.core.task.TaskManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import p054c.Call;
import p054c.OkHttpClient;
import p054c.Request;

/* loaded from: classes.dex */
public final class QCloudHttpClient {
    private static final QCloudHttpClient DEFAULT = new Builder().build();
    static final String HTTP_LOG_TAG = "QCloudHttp";
    private final HttpLoggingInterceptor logInterceptor;
    private HostnameVerifier mHostnameVerifier;
    private final OkHttpClient okHttpClient;
    private final TaskManager taskManager;
    private final Set<String> verifiedHost;

    public static QCloudHttpClient getDefault() {
        return DEFAULT;
    }

    public void addVerifiedHost(String str) {
        if (str != null) {
            this.verifiedHost.add(str);
        }
    }

    public void setDebuggable(boolean z) {
        this.logInterceptor.setLevel((z || QCloudLogger.isTagLoggable(HTTP_LOG_TAG)) ? HttpLoggingInterceptor.Level.BODY : HttpLoggingInterceptor.Level.NONE);
    }

    private QCloudHttpClient(Builder builder) {
        this.mHostnameVerifier = new HostnameVerifier() { // from class: com.tencent.qcloud.core.http.QCloudHttpClient.1
            @Override // javax.net.ssl.HostnameVerifier
            public boolean verify(String str, SSLSession sSLSession) {
                if (QCloudHttpClient.this.verifiedHost.size() > 0) {
                    for (String str2 : QCloudHttpClient.this.verifiedHost) {
                        if (HttpsURLConnection.getDefaultHostnameVerifier().verify(str2, sSLSession)) {
                            return true;
                        }
                    }
                }
                return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
            }
        };
        this.verifiedHost = new HashSet(5);
        this.taskManager = TaskManager.getInstance();
        OkHttpClient.C0899a a = new OkHttpClient.C0899a().m20909b(true).m20911a(true).m20913a(this.mHostnameVerifier);
        a.m20916a(builder.connectionTimeout, TimeUnit.MILLISECONDS).m20910b(builder.socketTimeout, TimeUnit.MILLISECONDS).m20908c(builder.socketTimeout, TimeUnit.MILLISECONDS);
        this.logInterceptor = new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: com.tencent.qcloud.core.http.QCloudHttpClient.2
            @Override // com.tencent.qcloud.core.http.HttpLoggingInterceptor.Logger
            public void log(String str) {
                QCloudLogger.m5420i(QCloudHttpClient.HTTP_LOG_TAG, str, new Object[0]);
            }
        });
        this.logInterceptor.setLevel(HttpLoggingInterceptor.Level.NONE);
        a.m20915a(this.logInterceptor);
        setDebuggable(false);
        a.m20915a(new RetryAndTrafficControlInterceptor());
        this.okHttpClient = a.m20917a();
    }

    public List<HttpTask> getTasksByTag(String str) {
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            return arrayList;
        }
        for (Task task : this.taskManager.snapshot()) {
            if ((task instanceof HttpTask) && str.equals(task.getTag())) {
                arrayList.add((HttpTask) task);
            }
        }
        return arrayList;
    }

    public <T> HttpTask<T> resolveRequest(HttpRequest<T> httpRequest) {
        return handleRequest(httpRequest, null);
    }

    public <T> HttpTask<T> resolveRequest(QCloudHttpRequest<T> qCloudHttpRequest, QCloudCredentialProvider qCloudCredentialProvider) {
        return handleRequest(qCloudHttpRequest, qCloudCredentialProvider);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Call getOkHttpCall(Request aaVar) {
        return this.okHttpClient.m20954a(aaVar);
    }

    private <T> HttpTask<T> handleRequest(HttpRequest<T> httpRequest, QCloudCredentialProvider qCloudCredentialProvider) {
        httpRequest.addHeader(HttpConstants.Header.HOST, httpRequest.host());
        return new HttpTask<>(httpRequest, qCloudCredentialProvider, this);
    }

    /* loaded from: classes.dex */
    private static final class Builder {
        int connectionTimeout = 15000;
        int socketTimeout = 30000;

        public Builder setConnectionTimeout(int i) {
            if (i >= 10000) {
                this.connectionTimeout = i;
                return this;
            }
            throw new IllegalArgumentException("connection timeout must be larger than 10 seconds.");
        }

        public Builder setSocketTimeout(int i) {
            if (i >= 10000) {
                this.socketTimeout = i;
                return this;
            }
            throw new IllegalArgumentException("socket timeout must be larger than 10 seconds.");
        }

        public QCloudHttpClient build() {
            return new QCloudHttpClient(this);
        }
    }
}
