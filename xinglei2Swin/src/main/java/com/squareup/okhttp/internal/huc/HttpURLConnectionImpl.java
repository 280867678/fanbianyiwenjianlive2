package com.squareup.okhttp.internal.huc;

import com.squareup.okhttp.Connection;
import com.squareup.okhttp.Handshake;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.Headers.Builder;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.Route;
import com.squareup.okhttp.internal.Internal;
import com.squareup.okhttp.internal.Platform;
import com.squareup.okhttp.internal.Util;
import com.squareup.okhttp.internal.http.HttpDate;
import com.squareup.okhttp.internal.http.HttpEngine;
import com.squareup.okhttp.internal.http.HttpMethod;
import com.squareup.okhttp.internal.http.OkHeaders;
import com.squareup.okhttp.internal.http.RetryableSink;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpRetryException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Proxy.Type;
import java.net.SocketPermission;
import java.net.URL;
import java.security.Permission;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okio.BufferedSink;
import okio.Sink;
import org.eclipse.jetty.http.HttpMethods;

public class HttpURLConnectionImpl extends HttpURLConnection {
    final OkHttpClient client;
    private long fixedContentLength = -1;
    Handshake handshake;
    protected HttpEngine httpEngine;
    protected IOException httpEngineFailure;
    private int redirectionCount;
    private Builder requestHeaders = new Builder();
    private Headers responseHeaders;
    private Route route;

    public HttpURLConnectionImpl(URL url, OkHttpClient okHttpClient) {
        super(url);
        this.client = okHttpClient;
    }

    public final void connect() throws IOException {
        initHttpEngine();
        do {
        } while (!execute(false));
    }

    public final void disconnect() {
        HttpEngine httpEngine = this.httpEngine;
        if (httpEngine != null) {
            httpEngine.disconnect();
        }
    }

    public final java.io.InputStream getErrorStream() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = 0;
        r1 = r4.getResponse();	 Catch:{ IOException -> 0x001b }
        r2 = r1.hasResponseBody();	 Catch:{ IOException -> 0x001b }
        if (r2 == 0) goto L_0x001b;	 Catch:{ IOException -> 0x001b }
    L_0x000b:
        r2 = r1.getResponse();	 Catch:{ IOException -> 0x001b }
        r2 = r2.code();	 Catch:{ IOException -> 0x001b }
        r3 = 400; // 0x190 float:5.6E-43 double:1.976E-321;	 Catch:{ IOException -> 0x001b }
        if (r2 < r3) goto L_0x001b;	 Catch:{ IOException -> 0x001b }
    L_0x0017:
        r0 = r1.getResponseBodyBytes();	 Catch:{ IOException -> 0x001b }
    L_0x001b:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.huc.HttpURLConnectionImpl.getErrorStream():java.io.InputStream");
    }

    private Headers getHeaders() throws IOException {
        if (this.responseHeaders == null) {
            Response response = getResponse().getResponse();
            Builder newBuilder = response.headers().newBuilder();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(Platform.get().getPrefix());
            stringBuilder.append("-Response-Source");
            this.responseHeaders = newBuilder.add(stringBuilder.toString(), responseSourceHeader(response)).build();
        }
        return this.responseHeaders;
    }

    private static String responseSourceHeader(Response response) {
        StringBuilder stringBuilder;
        if (response.networkResponse() == null) {
            if (response.cacheResponse() == null) {
                return "NONE";
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("CACHE ");
            stringBuilder.append(response.code());
            return stringBuilder.toString();
        } else if (response.cacheResponse() == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("NETWORK ");
            stringBuilder.append(response.code());
            return stringBuilder.toString();
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append("CONDITIONAL_CACHE ");
            stringBuilder.append(response.networkResponse().code());
            return stringBuilder.toString();
        }
    }

    public final java.lang.String getHeaderField(int r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.getHeaders();	 Catch:{ IOException -> 0x0009 }
        r2 = r0.value(r2);	 Catch:{ IOException -> 0x0009 }
        return r2;
    L_0x0009:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.huc.HttpURLConnectionImpl.getHeaderField(int):java.lang.String");
    }

    public final java.lang.String getHeaderField(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        if (r2 != 0) goto L_0x0013;
    L_0x0002:
        r2 = r1.getResponse();	 Catch:{ IOException -> 0x001c }
        r2 = r2.getResponse();	 Catch:{ IOException -> 0x001c }
        r2 = com.squareup.okhttp.internal.http.StatusLine.get(r2);	 Catch:{ IOException -> 0x001c }
        r2 = r2.toString();	 Catch:{ IOException -> 0x001c }
        goto L_0x001b;	 Catch:{ IOException -> 0x001c }
    L_0x0013:
        r0 = r1.getHeaders();	 Catch:{ IOException -> 0x001c }
        r2 = r0.get(r2);	 Catch:{ IOException -> 0x001c }
    L_0x001b:
        return r2;
    L_0x001c:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.huc.HttpURLConnectionImpl.getHeaderField(java.lang.String):java.lang.String");
    }

    public final java.lang.String getHeaderFieldKey(int r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.getHeaders();	 Catch:{ IOException -> 0x0009 }
        r2 = r0.name(r2);	 Catch:{ IOException -> 0x0009 }
        return r2;
    L_0x0009:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.huc.HttpURLConnectionImpl.getHeaderFieldKey(int):java.lang.String");
    }

    public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> getHeaderFields() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.getHeaders();	 Catch:{ IOException -> 0x0019 }
        r1 = r2.getResponse();	 Catch:{ IOException -> 0x0019 }
        r1 = r1.getResponse();	 Catch:{ IOException -> 0x0019 }
        r1 = com.squareup.okhttp.internal.http.StatusLine.get(r1);	 Catch:{ IOException -> 0x0019 }
        r1 = r1.toString();	 Catch:{ IOException -> 0x0019 }
        r0 = com.squareup.okhttp.internal.http.OkHeaders.toMultimap(r0, r1);	 Catch:{ IOException -> 0x0019 }
        return r0;
    L_0x0019:
        r0 = java.util.Collections.emptyMap();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.huc.HttpURLConnectionImpl.getHeaderFields():java.util.Map<java.lang.String, java.util.List<java.lang.String>>");
    }

    public final Map<String, List<String>> getRequestProperties() {
        if (!this.connected) {
            return OkHeaders.toMultimap(this.requestHeaders.build(), null);
        }
        throw new IllegalStateException("Cannot access request header fields after connection is set");
    }

    public final InputStream getInputStream() throws IOException {
        if (this.doInput) {
            HttpEngine response = getResponse();
            if (getResponseCode() < 400) {
                InputStream responseBodyBytes = response.getResponseBodyBytes();
                if (responseBodyBytes != null) {
                    return responseBodyBytes;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("No response body exists; responseCode=");
                stringBuilder.append(getResponseCode());
                throw new ProtocolException(stringBuilder.toString());
            }
            throw new FileNotFoundException(this.url.toString());
        }
        throw new ProtocolException("This protocol does not support input");
    }

    public final OutputStream getOutputStream() throws IOException {
        connect();
        BufferedSink bufferedRequestBody = this.httpEngine.getBufferedRequestBody();
        if (bufferedRequestBody == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("method does not support a request body: ");
            stringBuilder.append(this.method);
            throw new ProtocolException(stringBuilder.toString());
        } else if (!this.httpEngine.hasResponse()) {
            return bufferedRequestBody.outputStream();
        } else {
            throw new ProtocolException("cannot write request body after response has been read");
        }
    }

    public final Permission getPermission() throws IOException {
        String host = getURL().getHost();
        int effectivePort = Util.getEffectivePort(getURL());
        if (usingProxy()) {
            InetSocketAddress inetSocketAddress = (InetSocketAddress) this.client.getProxy().address();
            String hostName = inetSocketAddress.getHostName();
            effectivePort = inetSocketAddress.getPort();
            host = hostName;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(host);
        stringBuilder.append(":");
        stringBuilder.append(effectivePort);
        return new SocketPermission(stringBuilder.toString(), "connect, resolve");
    }

    public final String getRequestProperty(String str) {
        return str == null ? null : this.requestHeaders.get(str);
    }

    public void setConnectTimeout(int i) {
        this.client.setConnectTimeout((long) i, TimeUnit.MILLISECONDS);
    }

    public int getConnectTimeout() {
        return this.client.getConnectTimeout();
    }

    public void setReadTimeout(int i) {
        this.client.setReadTimeout((long) i, TimeUnit.MILLISECONDS);
    }

    public int getReadTimeout() {
        return this.client.getReadTimeout();
    }

    private void initHttpEngine() throws IOException {
        IOException iOException = this.httpEngineFailure;
        if (iOException != null) {
            throw iOException;
        } else if (this.httpEngine == null) {
            this.connected = true;
            try {
                if (this.doOutput) {
                    if (this.method.equals(HttpMethods.GET)) {
                        this.method = HttpMethods.POST;
                    } else if (!HttpMethod.hasRequestBody(this.method)) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(this.method);
                        stringBuilder.append(" does not support writing");
                        throw new ProtocolException(stringBuilder.toString());
                    }
                }
                RetryableSink emptySink = (this.doOutput && this.fixedContentLength == 0) ? Util.emptySink() : null;
                this.httpEngine = newHttpEngine(this.method, null, emptySink, null);
            } catch (IOException iOException2) {
                this.httpEngineFailure = iOException2;
                throw iOException2;
            }
        }
    }

    private HttpEngine newHttpEngine(String str, Connection connection, RetryableSink retryableSink, Response response) {
        String str2;
        boolean z;
        Request.Builder method = new Request.Builder().url(getURL()).method(str, null);
        Headers build = this.requestHeaders.build();
        boolean z2 = false;
        for (int i = 0; i < build.size(); i++) {
            method.addHeader(build.name(i), build.value(i));
        }
        if (HttpMethod.hasRequestBody(str)) {
            long j = r0.fixedContentLength;
            if (j != -1) {
                method.header("Content-Length", Long.toString(j));
            } else if (r0.chunkLength > 0) {
                method.header("Transfer-Encoding", "chunked");
            } else {
                z2 = true;
            }
            str2 = "Content-Type";
            if (build.get(str2) == null) {
                method.header(str2, "application/x-www-form-urlencoded");
            }
            z = z2;
        } else {
            z = false;
        }
        str2 = "User-Agent";
        if (build.get(str2) == null) {
            method.header(str2, defaultUserAgent());
        }
        Request build2 = method.build();
        OkHttpClient okHttpClient = r0.client;
        if (!(Internal.instance.internalCache(okHttpClient) == null || getUseCaches())) {
            okHttpClient = r0.client.clone().setCache(null);
        }
        return new HttpEngine(okHttpClient, build2, z, connection, null, retryableSink, response);
    }

    private String defaultUserAgent() {
        String property = System.getProperty("http.agent");
        if (property != null) {
            return property;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Java");
        stringBuilder.append(System.getProperty("java.version"));
        return stringBuilder.toString();
    }

    private HttpEngine getResponse() throws IOException {
        initHttpEngine();
        if (this.httpEngine.hasResponse()) {
            return this.httpEngine;
        }
        while (true) {
            if (execute(true)) {
                Response response = this.httpEngine.getResponse();
                Request followUpRequest = this.httpEngine.followUpRequest();
                if (followUpRequest == null) {
                    this.httpEngine.releaseConnection();
                    return this.httpEngine;
                }
                if (response.isRedirect()) {
                    int i = this.redirectionCount + 1;
                    this.redirectionCount = i;
                    if (i > 20) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Too many redirects: ");
                        stringBuilder.append(this.redirectionCount);
                        throw new ProtocolException(stringBuilder.toString());
                    }
                }
                this.url = followUpRequest.url();
                this.requestHeaders = followUpRequest.headers().newBuilder();
                Sink requestBody = this.httpEngine.getRequestBody();
                if (!followUpRequest.method().equals(this.method)) {
                    requestBody = null;
                }
                if (requestBody != null) {
                    if (!(requestBody instanceof RetryableSink)) {
                        throw new HttpRetryException("Cannot retry streamed HTTP body", this.responseCode);
                    }
                }
                if (!this.httpEngine.sameConnection(followUpRequest.url())) {
                    this.httpEngine.releaseConnection();
                }
                this.httpEngine = newHttpEngine(followUpRequest.method(), this.httpEngine.close(), (RetryableSink) requestBody, response);
            }
        }
    }

    private boolean execute(boolean z) throws IOException {
        try {
            this.httpEngine.sendRequest();
            this.route = this.httpEngine.getRoute();
            this.handshake = this.httpEngine.getConnection() != null ? this.httpEngine.getConnection().getHandshake() : null;
            if (z) {
                this.httpEngine.readResponse();
            }
            return true;
        } catch (boolean z2) {
            HttpEngine recover = this.httpEngine.recover(z2);
            if (recover != null) {
                this.httpEngine = recover;
                return false;
            }
            this.httpEngineFailure = z2;
            throw z2;
        }
    }

    public final boolean usingProxy() {
        Route route = this.route;
        Proxy proxy = route != null ? route.getProxy() : this.client.getProxy();
        return (proxy == null || proxy.type() == Type.DIRECT) ? false : true;
    }

    public String getResponseMessage() throws IOException {
        return getResponse().getResponse().message();
    }

    public final int getResponseCode() throws IOException {
        return getResponse().getResponse().code();
    }

    public final void setRequestProperty(String str, String str2) {
        if (this.connected) {
            throw new IllegalStateException("Cannot set request property after connection is made");
        } else if (str == null) {
            throw new NullPointerException("field == null");
        } else if (str2 == null) {
            str2 = Platform.get();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring header ");
            stringBuilder.append(str);
            stringBuilder.append(" because its value was null.");
            str2.logW(stringBuilder.toString());
        } else {
            if (!"X-Android-Transports".equals(str)) {
                if (!"X-Android-Protocols".equals(str)) {
                    this.requestHeaders.set(str, str2);
                }
            }
            setProtocols(str2, null);
        }
    }

    public void setIfModifiedSince(long j) {
        super.setIfModifiedSince(j);
        String str = "If-Modified-Since";
        if (this.ifModifiedSince != 0) {
            this.requestHeaders.set(str, HttpDate.format(new Date(this.ifModifiedSince)));
        } else {
            this.requestHeaders.removeAll(str);
        }
    }

    public final void addRequestProperty(String str, String str2) {
        if (this.connected) {
            throw new IllegalStateException("Cannot add request property after connection is made");
        } else if (str == null) {
            throw new NullPointerException("field == null");
        } else if (str2 == null) {
            str2 = Platform.get();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring header ");
            stringBuilder.append(str);
            stringBuilder.append(" because its value was null.");
            str2.logW(stringBuilder.toString());
        } else {
            if (!"X-Android-Transports".equals(str)) {
                if (!"X-Android-Protocols".equals(str)) {
                    this.requestHeaders.add(str, str2);
                }
            }
            setProtocols(str2, true);
        }
    }

    private void setProtocols(String str, boolean z) {
        List arrayList = new ArrayList();
        if (z) {
            arrayList.addAll(this.client.getProtocols());
        }
        str = str.split(",", true);
        z = str.length;
        boolean z2 = false;
        while (z2 < z) {
            try {
                arrayList.add(Protocol.get(str[z2]));
                z2++;
            } catch (String str2) {
                throw new IllegalStateException(str2);
            }
        }
        this.client.setProtocols(arrayList);
    }

    public void setRequestMethod(String str) throws ProtocolException {
        if (HttpMethod.METHODS.contains(str)) {
            this.method = str;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Expected one of ");
        stringBuilder.append(HttpMethod.METHODS);
        stringBuilder.append(" but was ");
        stringBuilder.append(str);
        throw new ProtocolException(stringBuilder.toString());
    }

    public void setFixedLengthStreamingMode(int i) {
        setFixedLengthStreamingMode((long) i);
    }

    public void setFixedLengthStreamingMode(long j) {
        if (this.connected) {
            throw new IllegalStateException("Already connected");
        } else if (this.chunkLength > 0) {
            throw new IllegalStateException("Already in chunked mode");
        } else if (j >= 0) {
            this.fixedContentLength = j;
            this.fixedContentLength = (int) Math.min(j, 2147483647L);
        } else {
            throw new IllegalArgumentException("contentLength < 0");
        }
    }
}
