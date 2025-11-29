package okhttp3;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import okhttp3.internal.cache.DiskLruCache.Editor;
import okhttp3.internal.cache.DiskLruCache.Snapshot;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Source;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 .2\u00020\u0001:\u0001.B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\n\u0010#\u001a\u00060$R\u00020%J\u001e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0012\u0010+\u001a\u00020'2\n\u0010,\u001a\u00060-R\u00020%R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8BX\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0010X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0017X\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lokhttp3/Cache$Entry;", "", "rawSource", "Lokio/Source;", "(Lokio/Source;)V", "response", "Lokhttp3/Response;", "(Lokhttp3/Response;)V", "code", "", "handshake", "Lokhttp3/Handshake;", "isHttps", "", "()Z", "message", "", "protocol", "Lokhttp3/Protocol;", "receivedResponseMillis", "", "requestMethod", "responseHeaders", "Lokhttp3/Headers;", "sentRequestMillis", "url", "varyHeaders", "matches", "request", "Lokhttp3/Request;", "readCertificateList", "", "Ljava/security/cert/Certificate;", "source", "Lokio/BufferedSource;", "snapshot", "Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "Lokhttp3/internal/cache/DiskLruCache;", "writeCertList", "", "sink", "Lokio/BufferedSink;", "certificates", "writeTo", "editor", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
final class Cache$Entry {
    public static final Companion Companion = new Companion();
    private static final String RECEIVED_MILLIS;
    private static final String SENT_MILLIS;
    private final int code;
    private final Handshake handshake;
    private final String message;
    private final Protocol protocol;
    private final long receivedResponseMillis;
    private final String requestMethod;
    private final Headers responseHeaders;
    private final long sentRequestMillis;
    private final String url;
    private final Headers varyHeaders;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lokhttp3/Cache$Entry$Companion;", "", "()V", "RECEIVED_MILLIS", "", "SENT_MILLIS", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }
    }

    private final boolean isHttps() {
        return StringsKt__StringsJVMKt.startsWith$default(this.url, "https://", false, 2, null);
    }

    public Cache$Entry(@NotNull Source source) throws IOException {
        Intrinsics.checkParameterIsNotNull(source, "rawSource");
        try {
            int i;
            BufferedSource buffer = Okio.buffer(source);
            this.url = buffer.readUtf8LineStrict();
            this.requestMethod = buffer.readUtf8LineStrict();
            Headers$Builder headers$Builder = new Headers$Builder();
            int readInt$okhttp = Cache.Companion.readInt$okhttp(buffer);
            Object obj = null;
            for (i = 0; i < readInt$okhttp; i++) {
                headers$Builder.addLenient$okhttp(buffer.readUtf8LineStrict());
            }
            this.varyHeaders = headers$Builder.build();
            StatusLine parse = StatusLine.Companion.parse(buffer.readUtf8LineStrict());
            this.protocol = parse.protocol;
            this.code = parse.code;
            this.message = parse.message;
            headers$Builder = new Headers$Builder();
            readInt$okhttp = Cache.Companion.readInt$okhttp(buffer);
            for (i = 0; i < readInt$okhttp; i++) {
                headers$Builder.addLenient$okhttp(buffer.readUtf8LineStrict());
            }
            String str = headers$Builder.get(SENT_MILLIS);
            String str2 = headers$Builder.get(RECEIVED_MILLIS);
            headers$Builder.removeAll(SENT_MILLIS);
            headers$Builder.removeAll(RECEIVED_MILLIS);
            long j = 0;
            this.sentRequestMillis = str != null ? Long.parseLong(str) : 0;
            if (str2 != null) {
                j = Long.parseLong(str2);
            }
            this.receivedResponseMillis = j;
            this.responseHeaders = headers$Builder.build();
            if (isHttps()) {
                Object readUtf8LineStrict = buffer.readUtf8LineStrict();
                if (readUtf8LineStrict.length() > 0) {
                    obj = 1;
                }
                if (obj == null) {
                    TlsVersion tlsVersion;
                    CipherSuite forJavaName = CipherSuite.Companion.forJavaName(buffer.readUtf8LineStrict());
                    List readCertificateList = readCertificateList(buffer);
                    List readCertificateList2 = readCertificateList(buffer);
                    if (buffer.exhausted()) {
                        tlsVersion = TlsVersion.SSL_3_0;
                    } else {
                        tlsVersion = TlsVersion.Companion.forJavaName(buffer.readUtf8LineStrict());
                    }
                    this.handshake = Handshake.Companion.get(tlsVersion, forJavaName, readCertificateList, readCertificateList2);
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("expected \"\" but was \"");
                    stringBuilder.append(readUtf8LineStrict);
                    stringBuilder.append(Typography.quote);
                    throw new IOException(stringBuilder.toString());
                }
            }
            this.handshake = null;
            source.close();
        } catch (Throwable th) {
            source.close();
        }
    }

    public Cache$Entry(@NotNull Response response) {
        Intrinsics.checkParameterIsNotNull(response, "response");
        this.url = response.request().url().toString();
        this.varyHeaders = Cache.Companion.varyHeaders(response);
        this.requestMethod = response.request().method();
        this.protocol = response.protocol();
        this.code = response.code();
        this.message = response.message();
        this.responseHeaders = response.headers();
        this.handshake = response.handshake();
        this.sentRequestMillis = response.sentRequestAtMillis();
        this.receivedResponseMillis = response.receivedResponseAtMillis();
    }

    public final void writeTo(@NotNull Editor editor) throws IOException {
        String str;
        Intrinsics.checkParameterIsNotNull(editor, "editor");
        int i = 0;
        editor = Okio.buffer(editor.newSink(0));
        editor.writeUtf8(this.url).writeByte(10);
        editor.writeUtf8(this.requestMethod).writeByte(10);
        editor.writeDecimalLong((long) this.varyHeaders.size()).writeByte(10);
        int size = this.varyHeaders.size();
        int i2 = 0;
        while (true) {
            str = ": ";
            if (i2 >= size) {
                break;
            }
            editor.writeUtf8(this.varyHeaders.name(i2)).writeUtf8(str).writeUtf8(this.varyHeaders.value(i2)).writeByte(10);
            i2++;
        }
        editor.writeUtf8(new StatusLine(this.protocol, this.code, this.message).toString()).writeByte(10);
        editor.writeDecimalLong((long) (this.responseHeaders.size() + 2)).writeByte(10);
        size = this.responseHeaders.size();
        while (i < size) {
            editor.writeUtf8(this.responseHeaders.name(i)).writeUtf8(str).writeUtf8(this.responseHeaders.value(i)).writeByte(10);
            i++;
        }
        editor.writeUtf8(SENT_MILLIS).writeUtf8(str).writeDecimalLong(this.sentRequestMillis).writeByte(10);
        editor.writeUtf8(RECEIVED_MILLIS).writeUtf8(str).writeDecimalLong(this.receivedResponseMillis).writeByte(10);
        if (isHttps()) {
            editor.writeByte(10);
            Handshake handshake = this.handshake;
            if (handshake == null) {
                Intrinsics.throwNpe();
            }
            editor.writeUtf8(handshake.cipherSuite().javaName()).writeByte(10);
            writeCertList(editor, this.handshake.peerCertificates());
            writeCertList(editor, this.handshake.localCertificates());
            editor.writeUtf8(this.handshake.tlsVersion().javaName()).writeByte(10);
        }
        editor.close();
    }

    private final List<Certificate> readCertificateList(BufferedSource bufferedSource) throws IOException {
        int readInt$okhttp = Cache.Companion.readInt$okhttp(bufferedSource);
        if (readInt$okhttp == -1) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        try {
            CertificateFactory instance = CertificateFactory.getInstance("X.509");
            List arrayList = new ArrayList(readInt$okhttp);
            for (int i = 0; i < readInt$okhttp; i++) {
                String readUtf8LineStrict = bufferedSource.readUtf8LineStrict();
                Buffer buffer = new Buffer();
                ByteString decodeBase64 = ByteString.Companion.decodeBase64(readUtf8LineStrict);
                if (decodeBase64 == null) {
                    Intrinsics.throwNpe();
                }
                buffer.write(decodeBase64);
                arrayList.add(instance.generateCertificate(buffer.inputStream()));
            }
            return arrayList;
        } catch (BufferedSource bufferedSource2) {
            throw new IOException(bufferedSource2.getMessage());
        }
    }

    private final void writeCertList(BufferedSink bufferedSink, List<? extends Certificate> list) throws IOException {
        try {
            bufferedSink.writeDecimalLong((long) list.size()).writeByte(10);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object encoded = ((Certificate) list.get(i)).getEncoded();
                okio.ByteString.Companion companion = ByteString.Companion;
                Intrinsics.checkExpressionValueIsNotNull(encoded, HttpHeaderValues.BYTES);
                bufferedSink.writeUtf8(okio.ByteString.Companion.of$default(companion, encoded, 0, 0, 3, null).base64()).writeByte(10);
            }
        } catch (BufferedSink bufferedSink2) {
            throw new IOException(bufferedSink2.getMessage());
        }
    }

    public final boolean matches(@NotNull Request request, @NotNull Response response) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        Intrinsics.checkParameterIsNotNull(response, "response");
        return (Intrinsics.areEqual(this.url, request.url().toString()) && Intrinsics.areEqual(this.requestMethod, request.method()) && Cache.Companion.varyMatches(response, this.varyHeaders, request) != null) ? true : null;
    }

    @NotNull
    public final Response response(@NotNull Snapshot snapshot) {
        Intrinsics.checkParameterIsNotNull(snapshot, "snapshot");
        String str = this.responseHeaders.get("Content-Type");
        String str2 = this.responseHeaders.get("Content-Length");
        return new Response$Builder().request(new Request$Builder().url(this.url).method(this.requestMethod, null).headers(this.varyHeaders).build()).protocol(this.protocol).code(this.code).message(this.message).headers(this.responseHeaders).body(new Cache$CacheResponseBody(snapshot, str, str2)).handshake(this.handshake).sentRequestAtMillis(this.sentRequestMillis).receivedResponseAtMillis(this.receivedResponseMillis).build();
    }

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Platform.Companion.get().getPrefix());
        stringBuilder.append("-Sent-Millis");
        SENT_MILLIS = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(Platform.Companion.get().getPrefix());
        stringBuilder.append("-Received-Millis");
        RECEIVED_MILLIS = stringBuilder.toString();
    }
}
