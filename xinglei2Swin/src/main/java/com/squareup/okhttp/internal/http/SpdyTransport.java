package com.squareup.okhttp.internal.http;

import com.alipay.sdk.cons.c;
import com.slzhibo.library.utils.ConstantUtils;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response.Builder;
import com.squareup.okhttp.internal.Util;
import com.squareup.okhttp.internal.spdy.ErrorCode;
import com.squareup.okhttp.internal.spdy.Header;
import com.squareup.okhttp.internal.spdy.SpdyConnection;
import com.squareup.okhttp.internal.spdy.SpdyStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.CacheRequest;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.ByteString;
import okio.Sink;
import okio.Source;
import okio.Timeout;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpVersions;

public final class SpdyTransport implements Transport {
    private static final List<ByteString> HTTP_2_PROHIBITED_HEADERS;
    private static final List<ByteString> SPDY_3_PROHIBITED_HEADERS;
    private final HttpEngine httpEngine;
    private final SpdyConnection spdyConnection;
    private SpdyStream stream;

    private static class SpdySource implements Source {
        private final OutputStream cacheBody;
        private final CacheRequest cacheRequest;
        private boolean closed;
        private boolean inputExhausted;
        private final Source source;
        private final SpdyStream stream;

        SpdySource(SpdyStream spdyStream, CacheRequest cacheRequest) throws IOException {
            this.stream = spdyStream;
            this.source = spdyStream.getSource();
            spdyStream = null;
            OutputStream body = cacheRequest != null ? cacheRequest.getBody() : null;
            if (body != null) {
                spdyStream = cacheRequest;
            }
            this.cacheBody = body;
            this.cacheRequest = spdyStream;
        }

        public long read(Buffer buffer, long j) throws IOException {
            if (j < 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("byteCount < 0: ");
                stringBuilder.append(j);
                throw new IllegalArgumentException(stringBuilder.toString());
            } else if (this.closed) {
                throw new IllegalStateException("closed");
            } else if (this.inputExhausted) {
                return -1;
            } else {
                j = this.source.read(buffer, j);
                if (j == -1) {
                    this.inputExhausted = true;
                    if (this.cacheRequest != null) {
                        this.cacheBody.close();
                    }
                    return -1;
                }
                OutputStream outputStream = this.cacheBody;
                if (outputStream != null) {
                    buffer.copyTo(outputStream, buffer.size() - j, j);
                }
                return j;
            }
        }

        public Timeout timeout() {
            return this.source.timeout();
        }

        public void close() throws IOException {
            if (!this.closed) {
                if (!(this.inputExhausted || this.cacheBody == null)) {
                    discardStream();
                }
                this.closed = true;
                if (!this.inputExhausted) {
                    this.stream.closeLater(ErrorCode.CANCEL);
                    CacheRequest cacheRequest = this.cacheRequest;
                    if (cacheRequest != null) {
                        cacheRequest.abort();
                    }
                }
            }
        }

        private boolean discardStream() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r6 = this;
            r0 = r6.stream;
            r0 = r0.readTimeout();
            r0 = r0.timeoutNanos();
            r2 = r6.stream;
            r2 = r2.readTimeout();
            r3 = java.util.concurrent.TimeUnit.MILLISECONDS;
            r4 = 100;
            r2.timeout(r4, r3);
            r2 = 100;
            com.squareup.okhttp.internal.Util.skipAll(r6, r2);	 Catch:{ IOException -> 0x0036, all -> 0x0029 }
            r2 = 1;
        L_0x001d:
            r3 = r6.stream;
            r3 = r3.readTimeout();
            r4 = java.util.concurrent.TimeUnit.NANOSECONDS;
            r3.timeout(r0, r4);
            return r2;
        L_0x0029:
            r2 = move-exception;
            r3 = r6.stream;
            r3 = r3.readTimeout();
            r4 = java.util.concurrent.TimeUnit.NANOSECONDS;
            r3.timeout(r0, r4);
            throw r2;
        L_0x0036:
            r2 = 0;
            goto L_0x001d;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.http.SpdyTransport.SpdySource.discardStream():boolean");
        }
    }

    public boolean canReuseConnection() {
        return true;
    }

    public void emptyTransferStream() {
    }

    public void releaseConnectionOnIdle() {
    }

    static {
        Object[] objArr = new ByteString[5];
        objArr[0] = ByteString.encodeUtf8("connection");
        objArr[1] = ByteString.encodeUtf8(c.f);
        objArr[2] = ByteString.encodeUtf8(HttpHeaderValues.KEEP_ALIVE);
        objArr[3] = ByteString.encodeUtf8("proxy-connection");
        objArr[4] = ByteString.encodeUtf8("transfer-encoding");
        SPDY_3_PROHIBITED_HEADERS = Util.immutableList(objArr);
        HTTP_2_PROHIBITED_HEADERS = Util.immutableList(ByteString.encodeUtf8("connection"), ByteString.encodeUtf8(r3), ByteString.encodeUtf8(r5), ByteString.encodeUtf8("proxy-connection"), ByteString.encodeUtf8("te"), ByteString.encodeUtf8("transfer-encoding"), ByteString.encodeUtf8("encoding"), ByteString.encodeUtf8("upgrade"));
    }

    public SpdyTransport(HttpEngine httpEngine, SpdyConnection spdyConnection) {
        this.httpEngine = httpEngine;
        this.spdyConnection = spdyConnection;
    }

    public Sink createRequestBody(Request request) throws IOException {
        writeRequestHeaders(request);
        return this.stream.getSink();
    }

    public void writeRequestHeaders(Request request) throws IOException {
        if (this.stream == null) {
            this.httpEngine.writingRequestHeaders();
            boolean hasRequestBody = this.httpEngine.hasRequestBody();
            String version = RequestLine.version(this.httpEngine.getConnection().getProtocol());
            SpdyConnection spdyConnection = this.spdyConnection;
            this.stream = spdyConnection.newStream(writeNameValueBlock(request, spdyConnection.getProtocol(), version), hasRequestBody, true);
            this.stream.readTimeout().timeout((long) this.httpEngine.client.getReadTimeout(), TimeUnit.MILLISECONDS);
        }
    }

    public void writeRequestBody(RetryableSink retryableSink) throws IOException {
        throw new UnsupportedOperationException();
    }

    public void flushRequest() throws IOException {
        this.stream.getSink().close();
    }

    public Builder readResponseHeaders() throws IOException {
        return readNameValueBlock(this.stream.getResponseHeaders(), this.spdyConnection.getProtocol());
    }

    public static List<Header> writeNameValueBlock(Request request, Protocol protocol, String str) {
        Headers headers = request.headers();
        List<Header> arrayList = new ArrayList(headers.size() + 10);
        arrayList.add(new Header(Header.TARGET_METHOD, request.method()));
        arrayList.add(new Header(Header.TARGET_PATH, RequestLine.requestPath(request.url())));
        String hostHeader = HttpEngine.hostHeader(request.url());
        if (Protocol.SPDY_3 == protocol) {
            arrayList.add(new Header(Header.VERSION, str));
            arrayList.add(new Header(Header.TARGET_HOST, hostHeader));
        } else if (Protocol.HTTP_2 == protocol) {
            arrayList.add(new Header(Header.TARGET_AUTHORITY, hostHeader));
        } else {
            throw new AssertionError();
        }
        arrayList.add(new Header(Header.TARGET_SCHEME, request.url().getProtocol()));
        request = new LinkedHashSet();
        for (int i = 0; i < headers.size(); i++) {
            ByteString encodeUtf8 = ByteString.encodeUtf8(headers.name(i).toLowerCase(Locale.US));
            String value = headers.value(i);
            if (!isProhibitedHeader(protocol, encodeUtf8)) {
                if (!encodeUtf8.equals(Header.TARGET_METHOD) && !encodeUtf8.equals(Header.TARGET_PATH) && !encodeUtf8.equals(Header.TARGET_SCHEME) && !encodeUtf8.equals(Header.TARGET_AUTHORITY) && !encodeUtf8.equals(Header.TARGET_HOST)) {
                    if (!encodeUtf8.equals(Header.VERSION)) {
                        if (request.add(encodeUtf8)) {
                            arrayList.add(new Header(encodeUtf8, value));
                        } else {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                if (((Header) arrayList.get(i2)).name.equals(encodeUtf8)) {
                                    arrayList.set(i2, new Header(encodeUtf8, joinOnNull(((Header) arrayList.get(i2)).value.utf8(), value)));
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private static String joinOnNull(String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder(str);
        stringBuilder.append(null);
        stringBuilder.append(str2);
        return stringBuilder.toString();
    }

    public static Builder readNameValueBlock(List<Header> list, Protocol protocol) throws IOException {
        Headers.Builder builder = new Headers.Builder();
        builder.set(OkHeaders.SELECTED_PROTOCOL, protocol.toString());
        String str = HttpVersions.HTTP_1_1;
        String str2 = null;
        int i = 0;
        while (i < list.size()) {
            ByteString byteString = ((Header) list.get(i)).name;
            String utf8 = ((Header) list.get(i)).value.utf8();
            String str3 = str;
            str = str2;
            int i2 = 0;
            while (i2 < utf8.length()) {
                int indexOf = utf8.indexOf(0, i2);
                if (indexOf == -1) {
                    indexOf = utf8.length();
                }
                str2 = utf8.substring(i2, indexOf);
                if (byteString.equals(Header.RESPONSE_STATUS)) {
                    str = str2;
                } else if (byteString.equals(Header.VERSION)) {
                    str3 = str2;
                } else if (!isProhibitedHeader(protocol, byteString)) {
                    builder.add(byteString.utf8(), str2);
                }
                i2 = indexOf + 1;
            }
            i++;
            str2 = str;
            str = str3;
        }
        if (str2 == null) {
            throw new ProtocolException("Expected ':status' header not present");
        } else if (str != null) {
            list = new StringBuilder();
            list.append(str);
            list.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            list.append(str2);
            list = StatusLine.parse(list.toString());
            return new Builder().protocol(list.protocol).code(list.code).message(list.message).headers(builder.build());
        } else {
            throw new ProtocolException("Expected ':version' header not present");
        }
    }

    public Source getTransferStream(CacheRequest cacheRequest) throws IOException {
        return new SpdySource(this.stream, cacheRequest);
    }

    public void disconnect(HttpEngine httpEngine) throws IOException {
        this.stream.close(ErrorCode.CANCEL);
    }

    private static boolean isProhibitedHeader(Protocol protocol, ByteString byteString) {
        if (protocol == Protocol.SPDY_3) {
            return SPDY_3_PROHIBITED_HEADERS.contains(byteString);
        }
        if (protocol == Protocol.HTTP_2) {
            return HTTP_2_PROHIBITED_HEADERS.contains(byteString);
        }
        throw new AssertionError(protocol);
    }
}
