package com.squareup.okhttp.internal.huc;

import com.squareup.okhttp.Handshake;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.MediaType;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Request.Builder;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.ResponseBody;
import com.squareup.okhttp.internal.Util;
import com.squareup.okhttp.internal.http.OkHeaders;
import com.squareup.okhttp.internal.http.StatusLine;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.CacheResponse;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.SecureCacheResponse;
import java.net.URI;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import okio.BufferedSource;
import okio.Okio;

public final class JavaApiConverter {

    private static final class CacheHttpURLConnection extends HttpURLConnection {
        private final Request request;
        private final Response response;

        public boolean getAllowUserInteraction() {
            return false;
        }

        public int getConnectTimeout() {
            return 0;
        }

        public boolean getDoInput() {
            return true;
        }

        public InputStream getErrorStream() {
            return null;
        }

        public long getIfModifiedSince() {
            return 0;
        }

        public int getReadTimeout() {
            return 0;
        }

        public boolean usingProxy() {
            return false;
        }

        public CacheHttpURLConnection(Response response) {
            super(response.request().url());
            this.request = response.request();
            this.response = response;
            boolean z = true;
            this.connected = true;
            if (response.body() != null) {
                z = false;
            }
            this.doOutput = z;
            this.method = this.request.method();
        }

        public void connect() throws IOException {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public void disconnect() {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public void setRequestProperty(String str, String str2) {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public void addRequestProperty(String str, String str2) {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public String getRequestProperty(String str) {
            return this.request.header(str);
        }

        public Map<String, List<String>> getRequestProperties() {
            throw JavaApiConverter.throwRequestHeaderAccessException();
        }

        public void setFixedLengthStreamingMode(int i) {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public void setFixedLengthStreamingMode(long j) {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public void setChunkedStreamingMode(int i) {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public void setInstanceFollowRedirects(boolean z) {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public boolean getInstanceFollowRedirects() {
            return super.getInstanceFollowRedirects();
        }

        public void setRequestMethod(String str) throws ProtocolException {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public String getRequestMethod() {
            return this.request.method();
        }

        public String getHeaderFieldKey(int i) {
            if (i < 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid header index: ");
                stringBuilder.append(i);
                throw new IllegalArgumentException(stringBuilder.toString());
            } else if (i == 0) {
                return 0;
            } else {
                return this.response.headers().name(i - 1);
            }
        }

        public String getHeaderField(int i) {
            if (i < 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid header index: ");
                stringBuilder.append(i);
                throw new IllegalArgumentException(stringBuilder.toString());
            } else if (i == 0) {
                return StatusLine.get(this.response).toString();
            } else {
                return this.response.headers().value(i - 1);
            }
        }

        public String getHeaderField(String str) {
            return str == null ? StatusLine.get(this.response).toString() : this.response.headers().get(str);
        }

        public Map<String, List<String>> getHeaderFields() {
            return OkHeaders.toMultimap(this.response.headers(), StatusLine.get(this.response).toString());
        }

        public int getResponseCode() throws IOException {
            return this.response.code();
        }

        public String getResponseMessage() throws IOException {
            return this.response.message();
        }

        public void setConnectTimeout(int i) {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public void setReadTimeout(int i) {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public Object getContent() throws IOException {
            throw JavaApiConverter.throwResponseBodyAccessException();
        }

        public Object getContent(Class[] clsArr) throws IOException {
            throw JavaApiConverter.throwResponseBodyAccessException();
        }

        public InputStream getInputStream() throws IOException {
            throw JavaApiConverter.throwResponseBodyAccessException();
        }

        public OutputStream getOutputStream() throws IOException {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public void setDoInput(boolean z) {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public void setDoOutput(boolean z) {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public boolean getDoOutput() {
            return this.request.body() != null;
        }

        public void setAllowUserInteraction(boolean z) {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public void setUseCaches(boolean z) {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public boolean getUseCaches() {
            return super.getUseCaches();
        }

        public void setIfModifiedSince(long j) {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public boolean getDefaultUseCaches() {
            return super.getDefaultUseCaches();
        }

        public void setDefaultUseCaches(boolean z) {
            super.setDefaultUseCaches(z);
        }
    }

    private static final class CacheHttpsURLConnection extends DelegatingHttpsURLConnection {
        private final CacheHttpURLConnection delegate;

        public CacheHttpsURLConnection(CacheHttpURLConnection cacheHttpURLConnection) {
            super(cacheHttpURLConnection);
            this.delegate = cacheHttpURLConnection;
        }

        protected Handshake handshake() {
            return this.delegate.response.handshake();
        }

        public void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public HostnameVerifier getHostnameVerifier() {
            throw JavaApiConverter.throwRequestSslAccessException();
        }

        public void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory) {
            throw JavaApiConverter.throwRequestModificationException();
        }

        public SSLSocketFactory getSSLSocketFactory() {
            throw JavaApiConverter.throwRequestSslAccessException();
        }

        public long getContentLengthLong() {
            return this.delegate.getContentLengthLong();
        }

        public void setFixedLengthStreamingMode(long j) {
            this.delegate.setFixedLengthStreamingMode(j);
        }

        public long getHeaderFieldLong(String str, long j) {
            return this.delegate.getHeaderFieldLong(str, j);
        }
    }

    private JavaApiConverter() {
    }

    public static com.squareup.okhttp.Response createOkResponse(java.net.URI r4, java.net.URLConnection r5) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r5;
        r0 = (java.net.HttpURLConnection) r0;
        r1 = new com.squareup.okhttp.Response$Builder;
        r1.<init>();
        r2 = r0.getRequestMethod();
        r3 = 0;
        r4 = createOkRequest(r4, r2, r3);
        r1.request(r4);
        r4 = extractStatusLine(r0);
        r4 = com.squareup.okhttp.internal.http.StatusLine.parse(r4);
        r2 = r4.protocol;
        r1.protocol(r2);
        r2 = r4.code;
        r1.code(r2);
        r4 = r4.message;
        r1.message(r4);
        r4 = extractOkResponseHeaders(r0);
        r1.headers(r4);
        r5 = r5.getInputStream();
        r4 = createOkBody(r4, r5);
        r1.body(r4);
        r4 = r0 instanceof javax.net.ssl.HttpsURLConnection;
        if (r4 == 0) goto L_0x005e;
    L_0x0041:
        r0 = (javax.net.ssl.HttpsURLConnection) r0;
        r3 = r0.getServerCertificates();	 Catch:{ SSLPeerUnverifiedException -> 0x0047 }
    L_0x0047:
        r4 = r0.getLocalCertificates();
        r5 = r0.getCipherSuite();
        r0 = nullSafeImmutableList(r3);
        r4 = nullSafeImmutableList(r4);
        r4 = com.squareup.okhttp.Handshake.get(r5, r0, r4);
        r1.handshake(r4);
    L_0x005e:
        r4 = r1.build();
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.huc.JavaApiConverter.createOkResponse(java.net.URI, java.net.URLConnection):com.squareup.okhttp.Response");
    }

    static com.squareup.okhttp.Response createOkResponse(com.squareup.okhttp.Request r2, java.net.CacheResponse r3) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new com.squareup.okhttp.Response$Builder;
        r0.<init>();
        r0.request(r2);
        r2 = extractStatusLine(r3);
        r2 = com.squareup.okhttp.internal.http.StatusLine.parse(r2);
        r1 = r2.protocol;
        r0.protocol(r1);
        r1 = r2.code;
        r0.code(r1);
        r2 = r2.message;
        r0.message(r2);
        r2 = extractOkHeaders(r3);
        r0.headers(r2);
        r1 = r3.getBody();
        r2 = createOkBody(r2, r1);
        r0.body(r2);
        r2 = r3 instanceof java.net.SecureCacheResponse;
        if (r2 == 0) goto L_0x0055;
    L_0x0035:
        r3 = (java.net.SecureCacheResponse) r3;
        r2 = r3.getServerCertificateChain();	 Catch:{ SSLPeerUnverifiedException -> 0x003c }
        goto L_0x0040;
    L_0x003c:
        r2 = java.util.Collections.emptyList();
    L_0x0040:
        r1 = r3.getLocalCertificateChain();
        if (r1 != 0) goto L_0x004a;
    L_0x0046:
        r1 = java.util.Collections.emptyList();
    L_0x004a:
        r3 = r3.getCipherSuite();
        r2 = com.squareup.okhttp.Handshake.get(r3, r2, r1);
        r0.handshake(r2);
    L_0x0055:
        r2 = r0.build();
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.huc.JavaApiConverter.createOkResponse(com.squareup.okhttp.Request, java.net.CacheResponse):com.squareup.okhttp.Response");
    }

    public static Request createOkRequest(URI uri, String str, Map<String, List<String>> map) {
        uri = new Builder().url(uri.toString()).method(str, null);
        if (map != null) {
            uri.headers(extractOkHeaders((Map) map));
        }
        return uri.build();
    }

    public static CacheResponse createJavaCacheResponse(final Response response) {
        final Headers headers = response.headers();
        final ResponseBody body = response.body();
        if (!response.request().isHttps()) {
            return new CacheResponse() {
                public Map<String, List<String>> getHeaders() throws IOException {
                    return OkHeaders.toMultimap(headers, StatusLine.get(response).toString());
                }

                public InputStream getBody() throws IOException {
                    ResponseBody responseBody = body;
                    if (responseBody == null) {
                        return null;
                    }
                    return responseBody.byteStream();
                }
            };
        }
        final Handshake handshake = response.handshake();
        return new SecureCacheResponse() {
            public String getCipherSuite() {
                Handshake handshake = handshake;
                return handshake != null ? handshake.cipherSuite() : null;
            }

            public List<Certificate> getLocalCertificateChain() {
                Handshake handshake = handshake;
                if (handshake == null) {
                    return null;
                }
                List<Certificate> localCertificates = handshake.localCertificates();
                if (localCertificates.size() <= 0) {
                    localCertificates = null;
                }
                return localCertificates;
            }

            public List<Certificate> getServerCertificateChain() throws SSLPeerUnverifiedException {
                Handshake handshake = handshake;
                if (handshake == null) {
                    return null;
                }
                List<Certificate> peerCertificates = handshake.peerCertificates();
                if (peerCertificates.size() <= 0) {
                    peerCertificates = null;
                }
                return peerCertificates;
            }

            public Principal getPeerPrincipal() throws SSLPeerUnverifiedException {
                Handshake handshake = handshake;
                if (handshake == null) {
                    return null;
                }
                return handshake.peerPrincipal();
            }

            public Principal getLocalPrincipal() {
                Handshake handshake = handshake;
                if (handshake == null) {
                    return null;
                }
                return handshake.localPrincipal();
            }

            public Map<String, List<String>> getHeaders() throws IOException {
                return OkHeaders.toMultimap(headers, StatusLine.get(response).toString());
            }

            public InputStream getBody() throws IOException {
                ResponseBody responseBody = body;
                if (responseBody == null) {
                    return null;
                }
                return responseBody.byteStream();
            }
        };
    }

    static HttpURLConnection createJavaUrlConnection(Response response) {
        if (response.request().isHttps()) {
            return new CacheHttpsURLConnection(new CacheHttpURLConnection(response));
        }
        return new CacheHttpURLConnection(response);
    }

    static Map<String, List<String>> extractJavaHeaders(Request request) {
        return OkHeaders.toMultimap(request.headers(), null);
    }

    private static Headers extractOkHeaders(CacheResponse cacheResponse) throws IOException {
        return extractOkHeaders(cacheResponse.getHeaders());
    }

    private static Headers extractOkResponseHeaders(HttpURLConnection httpURLConnection) {
        return extractOkHeaders(httpURLConnection.getHeaderFields());
    }

    static Headers extractOkHeaders(Map<String, List<String>> map) {
        Headers.Builder builder = new Headers.Builder();
        map = map.entrySet().iterator();
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            String str = (String) entry.getKey();
            if (str != null) {
                for (String add : (List) entry.getValue()) {
                    builder.add(str, add);
                }
            }
        }
        return builder.build();
    }

    private static String extractStatusLine(HttpURLConnection httpURLConnection) {
        return httpURLConnection.getHeaderField(null);
    }

    private static String extractStatusLine(CacheResponse cacheResponse) throws IOException {
        return extractStatusLine(cacheResponse.getHeaders());
    }

    static String extractStatusLine(Map<String, List<String>> map) {
        List list = (List) map.get(null);
        if (list != null) {
            if (list.size() != 0) {
                return (String) list.get(0);
            }
        }
        return null;
    }

    private static ResponseBody createOkBody(final Headers headers, InputStream inputStream) {
        inputStream = Okio.buffer(Okio.source(inputStream));
        return new ResponseBody() {
            public MediaType contentType() {
                String str = headers.get("Content-Type");
                if (str == null) {
                    return null;
                }
                return MediaType.parse(str);
            }

            public long contentLength() {
                return OkHeaders.contentLength(headers);
            }

            public BufferedSource source() {
                return inputStream;
            }
        };
    }

    private static RuntimeException throwRequestModificationException() {
        throw new UnsupportedOperationException("ResponseCache cannot modify the request.");
    }

    private static RuntimeException throwRequestHeaderAccessException() {
        throw new UnsupportedOperationException("ResponseCache cannot access request headers");
    }

    private static RuntimeException throwRequestSslAccessException() {
        throw new UnsupportedOperationException("ResponseCache cannot access SSL internals");
    }

    private static RuntimeException throwResponseBodyAccessException() {
        throw new UnsupportedOperationException("ResponseCache cannot access the response body.");
    }

    private static <T> List<T> nullSafeImmutableList(T[] tArr) {
        return tArr == null ? Collections.emptyList() : Util.immutableList((Object[]) tArr);
    }
}
