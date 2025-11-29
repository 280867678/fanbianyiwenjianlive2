package com.seven.movie.commonsdk.utils;

import java.io.IOException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient.Builder;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.Response;
import okhttp3.internal.Util;
import org.apache.commons.cli.HelpFormatter;
import org.eclipse.jetty.http.HttpHeaders;
import org.fourthline.cling.model.types.BytesRange;

public class HttpUtil {
    private static final long CONNECT_TIMEOUT = 30;
    private static final long READ_TIMEOUT = 120;
    private static final long WRITE_TIMEOUT = 120;
    static ExecutorService executorService = new ThreadPoolExecutor(0, 128, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkHttp Dispatcher", false));
    private static HttpUtil mInstance = null;
    public static final int maximumPoolSize = 128;
    public OkHttpClient mOkHttpClient = getOkHttpClient();
    public OkHttpClient mOkHttpClientSSl = getUnsafeOkHttpClient();

    public void downloadFileByRange(String str, long j, long j2, Callback callback) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(BytesRange.PREFIX);
        stringBuilder.append(j);
        stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        String stringBuilder2 = stringBuilder.toString();
        if (j2 > j) {
            j = new StringBuilder();
            j.append(stringBuilder2);
            j.append("");
            j.append(j2);
            stringBuilder2 = j.toString();
        }
        doAsync(new Request$Builder().addHeader("RANGE", stringBuilder2).addHeader(HttpHeaders.ACCEPT_ENCODING, "identity").url(str).build(), callback);
    }

    public void downFile(String str, Callback callback) {
        doAsync(new Request$Builder().url(str).build(), callback);
    }

    public long getHttpFileLenght(String str) throws IOException {
        str = doSync(new Request$Builder().url(str).head().build());
        long contentLength = str.body().contentLength();
        str.close();
        return contentLength;
    }

    public Response doGetSync(String str) throws IOException {
        return doSync(new Request$Builder().url(str).build());
    }

    private void doAsync(Request request, Callback callback) {
        request = getCall(request);
        if (request != null) {
            request.enqueue(callback);
        }
    }

    private Call getCall(Request request) {
        if (request.url().toString().startsWith("https://")) {
            return this.mOkHttpClientSSl.newCall(request);
        }
        return this.mOkHttpClient.newCall(request);
    }

    private Response doSync(Request request) throws IOException {
        request = getCall(request);
        return request != null ? request.execute() : null;
    }

    public static HttpUtil getInstance() {
        if (mInstance == null) {
            synchronized (HttpUtil.class) {
                if (mInstance == null) {
                    mInstance = new HttpUtil();
                }
            }
        }
        return mInstance;
    }

    private HttpUtil() {
    }

    private static OkHttpClient getOkHttpClient() {
        Builder builder = new Builder();
        builder.protocols(Arrays.asList(new Protocol[]{Protocol.HTTP_1_1, Protocol.HTTP_2}));
        builder.connectTimeout(30, TimeUnit.SECONDS).dispatcher(new Dispatcher()).writeTimeout(120, TimeUnit.SECONDS).readTimeout(120, TimeUnit.SECONDS);
        return builder.build();
    }

    private static OkHttpClient getUnsafeOkHttpClient() {
        try {
            TrustManager[] trustManagerArr = new TrustManager[]{new X509TrustManager() {
                public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                }

                public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                }

                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }
            }};
            SSLContext instance = SSLContext.getInstance("SSL");
            instance.init(null, trustManagerArr, new SecureRandom());
            SSLSocketFactory socketFactory = instance.getSocketFactory();
            Builder builder = new Builder();
            builder.protocols(Arrays.asList(new Protocol[]{Protocol.HTTP_1_1, Protocol.HTTP_2}));
            builder.sslSocketFactory(socketFactory);
            builder.dispatcher(new Dispatcher(executorService));
            builder.hostnameVerifier(new HostnameVerifier() {
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            });
            return builder.connectTimeout(30, TimeUnit.SECONDS).writeTimeout(120, TimeUnit.SECONDS).readTimeout(120, TimeUnit.SECONDS).build();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}
