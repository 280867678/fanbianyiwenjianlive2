package com.liulishuo.okdownload.core.connection;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.RedirectUtil;
import com.liulishuo.okdownload.core.connection.DownloadConnection.Connected;
import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient.Builder;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class DownloadOkHttp3Connection implements DownloadConnection, Connected {
    @NonNull
    final OkHttpClient client;
    private Request request;
    @NonNull
    private final Request$Builder requestBuilder;
    Response response;

    public static class Factory implements com.liulishuo.okdownload.core.connection.DownloadConnection.Factory {
        private volatile OkHttpClient client;
        private Builder clientBuilder;

        public Factory setBuilder(@NonNull Builder builder) {
            this.clientBuilder = builder;
            return this;
        }

        @NonNull
        public Builder builder() {
            if (this.clientBuilder == null) {
                this.clientBuilder = new Builder();
            }
            this.clientBuilder.connectTimeout(30, TimeUnit.SECONDS);
            this.clientBuilder.readTimeout(30, TimeUnit.SECONDS);
            this.clientBuilder.writeTimeout(30, TimeUnit.SECONDS);
            this.clientBuilder.sslSocketFactory(SSLSocketClient.getSSLSocketFactory(), SSLSocketClient.getTrustManager());
            this.clientBuilder.hostnameVerifier(SSLSocketClient.getHostnameVerifier());
            return this.clientBuilder;
        }

        public DownloadConnection create(String str) throws IOException {
            if (this.client == null) {
                synchronized (Factory.class) {
                    builder();
                    if (this.client == null) {
                        this.client = this.clientBuilder != null ? this.clientBuilder.build() : new OkHttpClient();
                        this.clientBuilder = null;
                    }
                }
            }
            return new DownloadOkHttp3Connection(this.client, str);
        }
    }

    DownloadOkHttp3Connection(@NonNull OkHttpClient okHttpClient, @NonNull Request$Builder request$Builder) {
        this.client = okHttpClient;
        this.requestBuilder = request$Builder;
    }

    DownloadOkHttp3Connection(@NonNull OkHttpClient okHttpClient, @NonNull String str) {
        this(okHttpClient, new Request$Builder().url(str));
    }

    public void addHeader(String str, String str2) {
        this.requestBuilder.addHeader(str, str2);
    }

    public Connected execute() throws IOException {
        this.request = this.requestBuilder.build();
        this.response = this.client.newCall(this.request).execute();
        return this;
    }

    public void release() {
        this.request = null;
        Response response = this.response;
        if (response != null) {
            response.close();
        }
        this.response = null;
    }

    public Map<String, List<String>> getRequestProperties() {
        Request request = this.request;
        if (request != null) {
            return request.headers().toMultimap();
        }
        return this.requestBuilder.build().headers().toMultimap();
    }

    public String getRequestProperty(String str) {
        Request request = this.request;
        if (request != null) {
            return request.header(str);
        }
        return this.requestBuilder.build().header(str);
    }

    public int getResponseCode() throws IOException {
        Response response = this.response;
        if (response != null) {
            return response.code();
        }
        throw new IOException("Please invoke execute first!");
    }

    public InputStream getInputStream() throws IOException {
        Response response = this.response;
        if (response != null) {
            ResponseBody body = response.body();
            if (body != null) {
                return body.byteStream();
            }
            throw new IOException("no body found on response!");
        }
        throw new IOException("Please invoke execute first!");
    }

    public boolean setRequestMethod(@NonNull String str) throws ProtocolException {
        this.requestBuilder.method(str, null);
        return true;
    }

    public Map<String, List<String>> getResponseHeaderFields() {
        Response response = this.response;
        return response == null ? null : response.headers().toMultimap();
    }

    public String getResponseHeaderField(String str) {
        Response response = this.response;
        return response == null ? null : response.header(str);
    }

    public String getRedirectLocation() {
        Response priorResponse = this.response.priorResponse();
        return (priorResponse != null && this.response.isSuccessful() && RedirectUtil.isRedirect(priorResponse.code())) ? this.response.request().url().toString() : null;
    }
}
