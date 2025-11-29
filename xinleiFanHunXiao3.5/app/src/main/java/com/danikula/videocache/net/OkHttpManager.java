package com.danikula.videocache.net;

import com.danikula.videocache.file.FileNameUtil;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.CertificateFactory;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.apache.commons.cli.HelpFormatter;
import org.eclipse.jetty.http.HttpHeaders;
import org.fourthline.cling.model.types.BytesRange;

/* loaded from: classes7.dex */
public class OkHttpManager {
    private static final int OK_HTTP_TIME_OUT = 30;
    private OkHttpClient.Builder builder;
    private RetryIntercepter retryIntercepter;

    private OkHttpManager() {
        this.retryIntercepter = new RetryIntercepter(2);
        this.builder = new OkHttpClient.Builder().connectTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).sslSocketFactory(SSLSocketClient.getSSLSocketFactory(), SSLSocketClient.getTrustManager()).hostnameVerifier(SSLSocketClient.getHostnameVerifier()).addInterceptor(this.retryIntercepter).addInterceptor(new RepResultInterceptor()).retryOnConnectionFailure(true);
    }

    public static OkHttpManager getInstance() {
        return OkHttpHolder.instance;
    }

    /* loaded from: classes7.dex */
    private static class OkHttpHolder {
        private static final OkHttpManager instance = new OkHttpManager();

        private OkHttpHolder() {
        }
    }

    public Call initRequest(String str, long j, long j2, Callback callback) {
        Request.Builder url = new Request.Builder().url(str);
        Call newCall = this.builder.build().newCall(url.header("Range", BytesRange.PREFIX + j + HelpFormatter.DEFAULT_OPT_PREFIX + j2).build());
        newCall.enqueue(callback);
        return newCall;
    }

    public Call initRequest(String str, long j, Callback callback) {
        Request.Builder url = new Request.Builder().url(str);
        Call newCall = this.builder.build().newCall(url.header("Range", BytesRange.PREFIX + j + HelpFormatter.DEFAULT_OPT_PREFIX).build());
        newCall.enqueue(callback);
        return newCall;
    }

    public Call initRequest(String str, long j) throws IOException {
        Request request;
        if (FileNameUtil.isM3U8(str)) {
            request = new Request.Builder().url(str).build();
        } else {
            Request.Builder url = new Request.Builder().url(str);
            request = url.header("Range", BytesRange.PREFIX + j + HelpFormatter.DEFAULT_OPT_PREFIX).build();
        }
        this.retryIntercepter.setRetryNum(0);
        return this.builder.build().newCall(request);
    }

    public Response initRequest(String str) throws IOException {
        return this.builder.build().newCall(new Request.Builder().url(str).header("Range", "bytes=0-").build()).execute();
    }

    public Response requestHeader(String str) throws IOException {
        Request build = new Request.Builder().url(str).build();
        this.retryIntercepter.setRetryNum(0);
        return this.builder.build().newCall(build).execute();
    }

    public Response initRequest(String str, String str2) throws IOException {
        return this.builder.build().newCall(new Request.Builder().url(str).header("Range", "bytes=0-").header(HttpHeaders.IF_RANGE, str2).build()).execute();
    }

    public void setCertificates(InputStream... inputStreamArr) {
        try {
            CertificateFactory instance = CertificateFactory.getInstance("X.509");
            KeyStore instance2 = KeyStore.getInstance(KeyStore.getDefaultType());
            instance2.load(null);
            int i = 0;
            for (InputStream inputStream : inputStreamArr) {
                i++;
                instance2.setCertificateEntry(Integer.toString(i), instance.generateCertificate(inputStream));
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
            }
            SSLContext instance3 = SSLContext.getInstance("TLS");
            TrustManagerFactory instance4 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            instance4.init(instance2);
            instance3.init(null, instance4.getTrustManagers(), new SecureRandom());
            this.builder.sslSocketFactory(instance3.getSocketFactory());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Call initRequest(String str, RequestBody requestBody, Map<String, String> map, Callback callback) {
        Request.Builder post = new Request.Builder().url(str).post(requestBody);
        if (map != null && map.size() > 0) {
            Headers.Builder builder = new Headers.Builder();
            for (String str2 : map.keySet()) {
                builder.add(str2, map.get(str2));
            }
            post.headers(builder.build());
        }
        Call newCall = this.builder.build().newCall(post.build());
        newCall.enqueue(callback);
        return newCall;
    }
}
