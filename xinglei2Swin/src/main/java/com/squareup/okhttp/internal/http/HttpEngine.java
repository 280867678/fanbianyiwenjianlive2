package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.Address;
import com.squareup.okhttp.Connection;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.MediaType;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.Response.Builder;
import com.squareup.okhttp.ResponseBody;
import com.squareup.okhttp.Route;
import com.squareup.okhttp.internal.Dns;
import com.squareup.okhttp.internal.Internal;
import com.squareup.okhttp.internal.InternalCache;
import com.squareup.okhttp.internal.Util;
import com.squareup.okhttp.internal.http.CacheStrategy.Factory;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.CacheRequest;
import java.net.CookieHandler;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Proxy.Type;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSocketFactory;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.http.HttpMethods;

public final class HttpEngine {
    private static final ResponseBody EMPTY_BODY = new ResponseBody() {
        public long contentLength() {
            return 0;
        }

        public MediaType contentType() {
            return null;
        }

        public BufferedSource source() {
            return new Buffer();
        }
    };
    public static final int MAX_REDIRECTS = 20;
    public final boolean bufferRequestBody;
    private BufferedSink bufferedRequestBody;
    private Response cacheResponse;
    private CacheStrategy cacheStrategy;
    final OkHttpClient client;
    private Connection connection;
    private Request networkRequest;
    private Response networkResponse;
    private final Response priorResponse;
    private Sink requestBodyOut;
    private BufferedSource responseBody;
    private InputStream responseBodyBytes;
    private Source responseTransferSource;
    private Route route;
    private RouteSelector routeSelector;
    long sentRequestMillis = -1;
    private CacheRequest storeRequest;
    private boolean transparentGzip;
    private Transport transport;
    private final Request userRequest;
    private Response userResponse;

    public HttpEngine(OkHttpClient okHttpClient, Request request, boolean z, Connection connection, RouteSelector routeSelector, RetryableSink retryableSink, Response response) {
        this.client = okHttpClient;
        this.userRequest = request;
        this.bufferRequestBody = z;
        this.connection = connection;
        this.routeSelector = routeSelector;
        this.requestBodyOut = retryableSink;
        this.priorResponse = response;
        if (connection != null) {
            Internal.instance.setOwner(connection, this);
            this.route = connection.getRoute();
            return;
        }
        this.route = null;
    }

    public void sendRequest() throws IOException {
        if (this.cacheStrategy == null) {
            if (this.transport == null) {
                Request networkRequest = networkRequest(this.userRequest);
                InternalCache internalCache = Internal.instance.internalCache(this.client);
                Response response = internalCache != null ? internalCache.get(networkRequest) : null;
                this.cacheStrategy = new Factory(System.currentTimeMillis(), networkRequest, response).get();
                CacheStrategy cacheStrategy = this.cacheStrategy;
                this.networkRequest = cacheStrategy.networkRequest;
                this.cacheResponse = cacheStrategy.cacheResponse;
                if (internalCache != null) {
                    internalCache.trackResponse(cacheStrategy);
                }
                if (response != null && this.cacheResponse == null) {
                    Util.closeQuietly(response.body());
                }
                Request request = this.networkRequest;
                if (request != null) {
                    if (this.connection == null) {
                        connect(request);
                    }
                    if (Internal.instance.getOwner(this.connection) != this) {
                        if (!Internal.instance.isSpdy(this.connection)) {
                            throw new AssertionError();
                        }
                    }
                    this.transport = Internal.instance.newTransport(this.connection, this);
                    if (hasRequestBody() && this.requestBodyOut == null) {
                        this.requestBodyOut = this.transport.createRequestBody(networkRequest);
                    }
                } else {
                    if (this.connection != null) {
                        Internal.instance.recycle(this.client.getConnectionPool(), this.connection);
                        this.connection = null;
                    }
                    Response response2 = this.cacheResponse;
                    if (response2 != null) {
                        this.userResponse = response2.newBuilder().request(this.userRequest).priorResponse(stripBody(this.priorResponse)).cacheResponse(stripBody(this.cacheResponse)).build();
                    } else {
                        this.userResponse = new Builder().request(this.userRequest).priorResponse(stripBody(this.priorResponse)).protocol(Protocol.HTTP_1_1).code(504).message("Unsatisfiable Request (only-if-cached)").body(EMPTY_BODY).build();
                    }
                    if (this.userResponse.body() != null) {
                        initContentStream(this.userResponse.body().source());
                    }
                }
                return;
            }
            throw new IllegalStateException();
        }
    }

    private static Response stripBody(Response response) {
        return (response == null || response.body() == null) ? response : response.newBuilder().body(null).build();
    }

    private void connect(Request request) throws IOException {
        if (this.connection == null) {
            if (this.routeSelector == null) {
                String host = request.url().getHost();
                if (host == null || host.length() == 0) {
                    throw new UnknownHostException(request.url().toString());
                }
                SSLSocketFactory sslSocketFactory;
                HostnameVerifier hostnameVerifier;
                if (request.isHttps()) {
                    sslSocketFactory = this.client.getSslSocketFactory();
                    hostnameVerifier = this.client.getHostnameVerifier();
                } else {
                    sslSocketFactory = null;
                    hostnameVerifier = sslSocketFactory;
                }
                this.routeSelector = new RouteSelector(new Address(host, Util.getEffectivePort(request.url()), this.client.getSocketFactory(), sslSocketFactory, hostnameVerifier, this.client.getAuthenticator(), this.client.getProxy(), this.client.getProtocols()), request.uri(), this.client.getProxySelector(), this.client.getConnectionPool(), Dns.DEFAULT, Internal.instance.routeDatabase(this.client));
            }
            this.connection = this.routeSelector.next(request.method());
            Internal.instance.setOwner(this.connection, this);
            if (!Internal.instance.isConnected(this.connection)) {
                Internal.instance.connect(this.connection, this.client.getConnectTimeout(), this.client.getReadTimeout(), this.client.getWriteTimeout(), tunnelRequest(this.connection, request));
                if (Internal.instance.isSpdy(this.connection) != null) {
                    Internal.instance.share(this.client.getConnectionPool(), this.connection);
                }
                Internal.instance.routeDatabase(this.client).connected(this.connection.getRoute());
            }
            Internal.instance.setTimeouts(this.connection, this.client.getReadTimeout(), this.client.getWriteTimeout());
            this.route = this.connection.getRoute();
            return;
        }
        throw new IllegalStateException();
    }

    public void writingRequestHeaders() {
        if (this.sentRequestMillis == -1) {
            this.sentRequestMillis = System.currentTimeMillis();
            return;
        }
        throw new IllegalStateException();
    }

    boolean hasRequestBody() {
        return HttpMethod.hasRequestBody(this.userRequest.method()) && !Util.emptySink().equals(this.requestBodyOut);
    }

    public Sink getRequestBody() {
        if (this.cacheStrategy != null) {
            return this.requestBodyOut;
        }
        throw new IllegalStateException();
    }

    public BufferedSink getBufferedRequestBody() {
        BufferedSink bufferedSink = this.bufferedRequestBody;
        if (bufferedSink != null) {
            return bufferedSink;
        }
        Sink requestBody = getRequestBody();
        if (requestBody != null) {
            bufferedSink = Okio.buffer(requestBody);
            this.bufferedRequestBody = bufferedSink;
        } else {
            bufferedSink = null;
        }
        return bufferedSink;
    }

    public boolean hasResponse() {
        return this.userResponse != null;
    }

    public Request getRequest() {
        return this.userRequest;
    }

    public Response getResponse() {
        Response response = this.userResponse;
        if (response != null) {
            return response;
        }
        throw new IllegalStateException();
    }

    public BufferedSource getResponseBody() {
        if (this.userResponse != null) {
            return this.responseBody;
        }
        throw new IllegalStateException();
    }

    public InputStream getResponseBodyBytes() {
        InputStream inputStream = this.responseBodyBytes;
        if (inputStream != null) {
            return inputStream;
        }
        inputStream = Okio.buffer(getResponseBody()).inputStream();
        this.responseBodyBytes = inputStream;
        return inputStream;
    }

    public Connection getConnection() {
        return this.connection;
    }

    public HttpEngine recover(IOException iOException, Sink sink) {
        Object obj;
        RouteSelector routeSelector;
        RouteSelector routeSelector2 = this.routeSelector;
        if (routeSelector2 != null) {
            Connection connection = this.connection;
            if (connection != null) {
                routeSelector2.connectFailed(connection, iOException);
            }
        }
        if (sink != null) {
            if (!(sink instanceof RetryableSink)) {
                obj = null;
                if (!(this.routeSelector == null && this.connection == null)) {
                    routeSelector = this.routeSelector;
                    if ((routeSelector == null || routeSelector.hasNext()) && isRecoverable(iOException) != null) {
                        if (obj != null) {
                            return new HttpEngine(this.client, this.userRequest, this.bufferRequestBody, close(), this.routeSelector, (RetryableSink) sink, this.priorResponse);
                        }
                    }
                }
                return null;
            }
        }
        obj = 1;
        routeSelector = this.routeSelector;
        if (obj != null) {
            return null;
        }
        return new HttpEngine(this.client, this.userRequest, this.bufferRequestBody, close(), this.routeSelector, (RetryableSink) sink, this.priorResponse);
    }

    public HttpEngine recover(IOException iOException) {
        return recover(iOException, this.requestBodyOut);
    }

    private boolean isRecoverable(IOException iOException) {
        Object obj = ((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) ? 1 : null;
        iOException = iOException instanceof ProtocolException;
        if (obj == null && iOException == null) {
            return true;
        }
        return false;
    }

    public Route getRoute() {
        return this.route;
    }

    private void maybeCache() throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r0 = com.squareup.okhttp.internal.Internal.instance;
        r1 = r3.client;
        r0 = r0.internalCache(r1);
        if (r0 != 0) goto L_0x000b;
    L_0x000a:
        return;
    L_0x000b:
        r1 = r3.userResponse;
        r2 = r3.networkRequest;
        r1 = com.squareup.okhttp.internal.http.CacheStrategy.isCacheable(r1, r2);
        if (r1 != 0) goto L_0x0027;
    L_0x0015:
        r1 = r3.networkRequest;
        r1 = r1.method();
        r1 = com.squareup.okhttp.internal.http.HttpMethod.invalidatesCache(r1);
        if (r1 == 0) goto L_0x0026;
    L_0x0021:
        r1 = r3.networkRequest;	 Catch:{ IOException -> 0x0026 }
        r0.remove(r1);	 Catch:{ IOException -> 0x0026 }
    L_0x0026:
        return;
    L_0x0027:
        r1 = r3.userResponse;
        r1 = stripBody(r1);
        r0 = r0.put(r1);
        r3.storeRequest = r0;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.http.HttpEngine.maybeCache():void");
    }

    public void releaseConnection() throws IOException {
        Transport transport = this.transport;
        if (!(transport == null || this.connection == null)) {
            transport.releaseConnectionOnIdle();
        }
        this.connection = null;
    }

    public void disconnect() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r1 = this;
        r0 = r1.transport;
        if (r0 == 0) goto L_0x0007;
    L_0x0004:
        r0.disconnect(r1);	 Catch:{ IOException -> 0x0007 }
    L_0x0007:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.http.HttpEngine.disconnect():void");
    }

    public Connection close() {
        Closeable closeable = this.bufferedRequestBody;
        if (closeable != null) {
            Util.closeQuietly(closeable);
        } else {
            closeable = this.requestBodyOut;
            if (closeable != null) {
                Util.closeQuietly(closeable);
            }
        }
        closeable = this.responseBody;
        Connection connection;
        if (closeable == null) {
            connection = this.connection;
            if (connection != null) {
                Util.closeQuietly(connection.getSocket());
            }
            this.connection = null;
            return null;
        }
        Util.closeQuietly(closeable);
        Util.closeQuietly(this.responseBodyBytes);
        Transport transport = this.transport;
        if (transport == null || this.connection == null || transport.canReuseConnection()) {
            connection = this.connection;
            if (!(connection == null || Internal.instance.clearOwner(connection))) {
                this.connection = null;
            }
            connection = this.connection;
            this.connection = null;
            return connection;
        }
        Util.closeQuietly(this.connection.getSocket());
        this.connection = null;
        return null;
    }

    private void initContentStream(Source source) throws IOException {
        this.responseTransferSource = source;
        if (this.transparentGzip) {
            String str = "Content-Encoding";
            if (HttpHeaderValues.GZIP.equalsIgnoreCase(this.userResponse.header(str))) {
                this.userResponse = this.userResponse.newBuilder().removeHeader(str).removeHeader("Content-Length").build();
                this.responseBody = Okio.buffer(new GzipSource(source));
                return;
            }
        }
        this.responseBody = Okio.buffer(source);
    }

    public boolean hasResponseBody() {
        if (this.userRequest.method().equals("HEAD")) {
            return false;
        }
        int code = this.userResponse.code();
        if (((code >= 100 && code < 200) || code == 204 || code == 304) && OkHeaders.contentLength(this.networkResponse) == -1) {
            if (!"chunked".equalsIgnoreCase(this.networkResponse.header("Transfer-Encoding"))) {
                return false;
            }
        }
        return true;
    }

    private Request networkRequest(Request request) throws IOException {
        Request.Builder newBuilder = request.newBuilder();
        String str = "Host";
        if (request.header(str) == null) {
            newBuilder.header(str, hostHeader(request.url()));
        }
        Connection connection = this.connection;
        if (connection == null || connection.getProtocol() != Protocol.HTTP_1_0) {
            str = "Connection";
            if (request.header(str) == null) {
                newBuilder.header(str, HttpHeaders.KEEP_ALIVE);
            }
        }
        str = HttpHeaders.ACCEPT_ENCODING;
        if (request.header(str) == null) {
            this.transparentGzip = true;
            newBuilder.header(str, HttpHeaderValues.GZIP);
        }
        CookieHandler cookieHandler = this.client.getCookieHandler();
        if (cookieHandler != null) {
            OkHeaders.addCookies(newBuilder, cookieHandler.get(request.uri(), OkHeaders.toMultimap(newBuilder.build().headers(), null)));
        }
        return newBuilder.build();
    }

    public static String hostHeader(URL url) {
        if (Util.getEffectivePort(url) == Util.getDefaultPort(url.getProtocol())) {
            return url.getHost();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(url.getHost());
        stringBuilder.append(":");
        stringBuilder.append(url.getPort());
        return stringBuilder.toString();
    }

    public void readResponse() throws IOException {
        if (this.userResponse == null) {
            if (this.networkRequest == null) {
                if (this.cacheResponse == null) {
                    throw new IllegalStateException("call sendRequest() first!");
                }
            }
            if (this.networkRequest != null) {
                Sink sink;
                BufferedSink bufferedSink = this.bufferedRequestBody;
                if (bufferedSink != null && bufferedSink.buffer().size() > 0) {
                    this.bufferedRequestBody.flush();
                }
                if (this.sentRequestMillis == -1) {
                    if (OkHeaders.contentLength(this.networkRequest) == -1) {
                        sink = this.requestBodyOut;
                        if (sink instanceof RetryableSink) {
                            String str = "Content-Length";
                            this.networkRequest = this.networkRequest.newBuilder().header(str, Long.toString(((RetryableSink) sink).contentLength())).build();
                        }
                    }
                    this.transport.writeRequestHeaders(this.networkRequest);
                }
                sink = this.requestBodyOut;
                if (sink != null) {
                    Sink sink2 = this.bufferedRequestBody;
                    if (sink2 != null) {
                        sink2.close();
                    } else {
                        sink.close();
                    }
                    if ((this.requestBodyOut instanceof RetryableSink) && !Util.emptySink().equals(this.requestBodyOut)) {
                        this.transport.writeRequestBody((RetryableSink) this.requestBodyOut);
                    }
                }
                this.transport.flushRequest();
                this.networkResponse = this.transport.readResponseHeaders().request(this.networkRequest).handshake(this.connection.getHandshake()).header(OkHeaders.SENT_MILLIS, Long.toString(this.sentRequestMillis)).header(OkHeaders.RECEIVED_MILLIS, Long.toString(System.currentTimeMillis())).build();
                Internal.instance.setProtocol(this.connection, this.networkResponse.protocol());
                receiveHeaders(this.networkResponse.headers());
                Response response = this.cacheResponse;
                if (response != null) {
                    if (validate(response, this.networkResponse)) {
                        this.userResponse = this.cacheResponse.newBuilder().request(this.userRequest).priorResponse(stripBody(this.priorResponse)).headers(combine(this.cacheResponse.headers(), this.networkResponse.headers())).cacheResponse(stripBody(this.cacheResponse)).networkResponse(stripBody(this.networkResponse)).build();
                        this.transport.emptyTransferStream();
                        releaseConnection();
                        InternalCache internalCache = Internal.instance.internalCache(this.client);
                        internalCache.trackConditionalCacheHit();
                        internalCache.update(this.cacheResponse, stripBody(this.userResponse));
                        if (this.cacheResponse.body() != null) {
                            initContentStream(this.cacheResponse.body().source());
                        }
                        return;
                    }
                    Util.closeQuietly(this.cacheResponse.body());
                }
                this.userResponse = this.networkResponse.newBuilder().request(this.userRequest).priorResponse(stripBody(this.priorResponse)).cacheResponse(stripBody(this.cacheResponse)).networkResponse(stripBody(this.networkResponse)).build();
                if (hasResponseBody()) {
                    maybeCache();
                    initContentStream(this.transport.getTransferStream(this.storeRequest));
                    return;
                }
                this.responseTransferSource = this.transport.getTransferStream(this.storeRequest);
                this.responseBody = Okio.buffer(this.responseTransferSource);
            }
        }
    }

    private static boolean validate(Response response, Response response2) {
        if (response2.code() == 304) {
            return true;
        }
        String str = "Last-Modified";
        response = response.headers().getDate(str);
        if (response != null) {
            response2 = response2.headers().getDate(str);
            if (response2 != null && response2.getTime() < response.getTime()) {
                return true;
            }
        }
        return null;
    }

    private static Headers combine(Headers headers, Headers headers2) throws IOException {
        Headers.Builder builder = new Headers.Builder();
        for (int i = 0; i < headers.size(); i++) {
            String name = headers.name(i);
            String value = headers.value(i);
            if (!HttpHeaders.WARNING.equals(name) || !value.startsWith("1")) {
                if (!OkHeaders.isEndToEnd(name) || headers2.get(name) == null) {
                    builder.add(name, value);
                }
            }
        }
        for (int i2 = 0; i2 < headers2.size(); i2++) {
            headers = headers2.name(i2);
            if (OkHeaders.isEndToEnd(headers)) {
                builder.add(headers, headers2.value(i2));
            }
        }
        return builder.build();
    }

    private Request tunnelRequest(Connection connection, Request request) throws IOException {
        if (connection.getRoute().requiresTunnel() == null) {
            return null;
        }
        String str;
        connection = request.url().getHost();
        int effectivePort = Util.getEffectivePort(request.url());
        String str2 = "https";
        if (effectivePort == Util.getDefaultPort(str2)) {
            str = connection;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(connection);
            stringBuilder.append(":");
            stringBuilder.append(effectivePort);
            str = stringBuilder.toString();
        }
        connection = new Request.Builder().url(new URL(str2, connection, effectivePort, "/")).header("Host", str).header(HttpHeaders.PROXY_CONNECTION, HttpHeaders.KEEP_ALIVE);
        String str3 = "User-Agent";
        str2 = request.header(str3);
        if (str2 != null) {
            connection.header(str3, str2);
        }
        str3 = HttpHeaders.PROXY_AUTHORIZATION;
        request = request.header(str3);
        if (request != null) {
            connection.header(str3, request);
        }
        return connection.build();
    }

    public void receiveHeaders(Headers headers) throws IOException {
        CookieHandler cookieHandler = this.client.getCookieHandler();
        if (cookieHandler != null) {
            cookieHandler.put(this.userRequest.uri(), OkHeaders.toMultimap(headers, null));
        }
    }

    public Request followUpRequest() throws IOException {
        if (this.userResponse != null) {
            Proxy proxy = getRoute() != null ? getRoute().getProxy() : this.client.getProxy();
            int code = this.userResponse.code();
            String str = HttpMethods.GET;
            if (code != 307) {
                if (code != 401) {
                    if (code != 407) {
                        switch (code) {
                            case 300:
                            case 301:
                            case 302:
                            case 303:
                                break;
                            default:
                                return null;
                        }
                    } else if (proxy.type() != Type.HTTP) {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                }
                return OkHeaders.processAuthHeader(this.client.getAuthenticator(), this.userResponse, proxy);
            } else if (!(this.userRequest.method().equals(str) || this.userRequest.method().equals("HEAD"))) {
                return null;
            }
            String header = this.userResponse.header("Location");
            if (header == null) {
                return null;
            }
            URL url = new URL(this.userRequest.url(), header);
            if (!url.getProtocol().equals("https") && !url.getProtocol().equals("http")) {
                return null;
            }
            if (!url.getProtocol().equals(this.userRequest.url().getProtocol()) && !this.client.getFollowSslRedirects()) {
                return null;
            }
            Request.Builder newBuilder = this.userRequest.newBuilder();
            if (HttpMethod.hasRequestBody(this.userRequest.method())) {
                newBuilder.method(str, null);
                newBuilder.removeHeader("Transfer-Encoding");
                newBuilder.removeHeader("Content-Length");
                newBuilder.removeHeader("Content-Type");
            }
            if (!sameConnection(url)) {
                newBuilder.removeHeader("Authorization");
            }
            return newBuilder.url(url).build();
        }
        throw new IllegalStateException();
    }

    public boolean sameConnection(URL url) {
        URL url2 = this.userRequest.url();
        return (url2.getHost().equals(url.getHost()) && Util.getEffectivePort(url2) == Util.getEffectivePort(url) && url2.getProtocol().equals(url.getProtocol()) != null) ? true : null;
    }
}
