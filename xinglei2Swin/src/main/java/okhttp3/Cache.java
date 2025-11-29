package okhttp3;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.io.FileSystem;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010)\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0004BCDEB\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0016\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0018\u00010\"R\u00020\fH\u0002J\b\u0010#\u001a\u00020 H\u0016J\u0006\u0010$\u001a\u00020 J\r\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\b%J\u0006\u0010&\u001a\u00020 J\b\u0010'\u001a\u00020 H\u0016J\u0017\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+H\u0000¢\u0006\u0002\b,J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010-\u001a\u00020 J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0015\u001a\u00020\u0011J\u0017\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020)H\u0000¢\u0006\u0002\b1J\u0015\u00102\u001a\u00020 2\u0006\u0010*\u001a\u00020+H\u0000¢\u0006\u0002\b3J\u0006\u0010\u0016\u001a\u00020\u0011J\u0006\u00104\u001a\u00020\u0006J\r\u00105\u001a\u00020 H\u0000¢\u0006\u0002\b6J\u0015\u00107\u001a\u00020 2\u0006\u00108\u001a\u000209H\u0000¢\u0006\u0002\b:J\u001d\u0010;\u001a\u00020 2\u0006\u0010<\u001a\u00020)2\u0006\u0010=\u001a\u00020)H\u0000¢\u0006\u0002\b>J\f\u0010?\u001a\b\u0012\u0004\u0012\u00020A0@J\u0006\u0010\u0017\u001a\u00020\u0011J\u0006\u0010\u001c\u001a\u00020\u0011R\u0014\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001b¨\u0006F"}, d2 = {"Lokhttp3/Cache;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", "directory", "Ljava/io/File;", "maxSize", "", "(Ljava/io/File;J)V", "fileSystem", "Lokhttp3/internal/io/FileSystem;", "(Ljava/io/File;JLokhttp3/internal/io/FileSystem;)V", "cache", "Lokhttp3/internal/cache/DiskLruCache;", "getCache$okhttp", "()Lokhttp3/internal/cache/DiskLruCache;", "()Ljava/io/File;", "hitCount", "", "isClosed", "", "()Z", "networkCount", "requestCount", "writeAbortCount", "getWriteAbortCount$okhttp", "()I", "setWriteAbortCount$okhttp", "(I)V", "writeSuccessCount", "getWriteSuccessCount$okhttp", "setWriteSuccessCount$okhttp", "abortQuietly", "", "editor", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "close", "delete", "-deprecated_directory", "evictAll", "flush", "get", "Lokhttp3/Response;", "request", "Lokhttp3/Request;", "get$okhttp", "initialize", "put", "Lokhttp3/internal/cache/CacheRequest;", "response", "put$okhttp", "remove", "remove$okhttp", "size", "trackConditionalCacheHit", "trackConditionalCacheHit$okhttp", "trackResponse", "cacheStrategy", "Lokhttp3/internal/cache/CacheStrategy;", "trackResponse$okhttp", "update", "cached", "network", "update$okhttp", "urls", "", "", "CacheResponseBody", "Companion", "Entry", "RealCacheRequest", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Cache implements Closeable, Flushable {
    public static final Cache$Companion Companion = new Cache$Companion(null);
    private static final int ENTRY_BODY = 1;
    private static final int ENTRY_COUNT = 2;
    private static final int ENTRY_METADATA = 0;
    private static final int VERSION = 201105;
    @NotNull
    private final DiskLruCache cache;
    private int hitCount;
    private int networkCount;
    private int requestCount;
    private int writeAbortCount;
    private int writeSuccessCount;

    @JvmStatic
    @NotNull
    public static final String key(@NotNull HttpUrl httpUrl) {
        return Companion.key(httpUrl);
    }

    public Cache(@NotNull File file, long j, @NotNull FileSystem fileSystem) {
        Intrinsics.checkParameterIsNotNull(file, "directory");
        Intrinsics.checkParameterIsNotNull(fileSystem, "fileSystem");
        this.cache = DiskLruCache.Companion.create(fileSystem, file, VERSION, 2, j);
    }

    @NotNull
    public final DiskLruCache getCache$okhttp() {
        return this.cache;
    }

    public final int getWriteSuccessCount$okhttp() {
        return this.writeSuccessCount;
    }

    public final void setWriteSuccessCount$okhttp(int i) {
        this.writeSuccessCount = i;
    }

    public final int getWriteAbortCount$okhttp() {
        return this.writeAbortCount;
    }

    public final void setWriteAbortCount$okhttp(int i) {
        this.writeAbortCount = i;
    }

    public final boolean isClosed() {
        return this.cache.isClosed();
    }

    public Cache(@NotNull File file, long j) {
        Intrinsics.checkParameterIsNotNull(file, "directory");
        this(file, j, FileSystem.SYSTEM);
    }

    @org.jetbrains.annotations.Nullable
    public final okhttp3.Response get$okhttp(@org.jetbrains.annotations.NotNull okhttp3.Request r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = "request";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0);
        r0 = Companion;
        r1 = r5.url();
        r0 = r0.key(r1);
        r1 = 0;
        r2 = r4.cache;	 Catch:{ IOException -> 0x003a }
        r0 = r2.get(r0);	 Catch:{ IOException -> 0x003a }
        if (r0 == 0) goto L_0x003a;
    L_0x0018:
        r2 = new okhttp3.Cache$Entry;	 Catch:{ IOException -> 0x0037 }
        r3 = 0;	 Catch:{ IOException -> 0x0037 }
        r3 = r0.getSource(r3);	 Catch:{ IOException -> 0x0037 }
        r2.<init>(r3);	 Catch:{ IOException -> 0x0037 }
        r0 = r2.response(r0);
        r5 = r2.matches(r5, r0);
        if (r5 != 0) goto L_0x0036;
    L_0x002c:
        r5 = r0.body();
        if (r5 == 0) goto L_0x0035;
    L_0x0032:
        okhttp3.internal.Util.closeQuietly(r5);
    L_0x0035:
        return r1;
    L_0x0036:
        return r0;
    L_0x0037:
        okhttp3.internal.Util.closeQuietly(r0);
    L_0x003a:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Cache.get$okhttp(okhttp3.Request):okhttp3.Response");
    }

    @org.jetbrains.annotations.Nullable
    public final okhttp3.internal.cache.CacheRequest put$okhttp(@org.jetbrains.annotations.NotNull okhttp3.Response r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = "response";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r10, r0);
        r0 = r10.request();
        r0 = r0.method();
        r1 = okhttp3.internal.http.HttpMethod.INSTANCE;
        r2 = r10.request();
        r2 = r2.method();
        r1 = r1.invalidatesCache(r2);
        r2 = 0;
        if (r1 == 0) goto L_0x0026;
    L_0x001e:
        r10 = r10.request();	 Catch:{ IOException -> 0x0025 }
        r9.remove$okhttp(r10);	 Catch:{ IOException -> 0x0025 }
    L_0x0025:
        return r2;
    L_0x0026:
        r1 = "GET";
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1);
        r0 = r0 ^ 1;
        if (r0 == 0) goto L_0x0031;
    L_0x0030:
        return r2;
    L_0x0031:
        r0 = Companion;
        r0 = r0.hasVaryAll(r10);
        if (r0 == 0) goto L_0x003a;
    L_0x0039:
        return r2;
    L_0x003a:
        r0 = new okhttp3.Cache$Entry;
        r0.<init>(r10);
        r3 = r9.cache;	 Catch:{ IOException -> 0x0063 }
        r1 = Companion;	 Catch:{ IOException -> 0x0063 }
        r10 = r10.request();	 Catch:{ IOException -> 0x0063 }
        r10 = r10.url();	 Catch:{ IOException -> 0x0063 }
        r4 = r1.key(r10);	 Catch:{ IOException -> 0x0063 }
        r5 = 0;	 Catch:{ IOException -> 0x0063 }
        r7 = 2;	 Catch:{ IOException -> 0x0063 }
        r8 = 0;	 Catch:{ IOException -> 0x0063 }
        r10 = okhttp3.internal.cache.DiskLruCache.edit$default(r3, r4, r5, r7, r8);	 Catch:{ IOException -> 0x0063 }
        if (r10 == 0) goto L_0x0062;
    L_0x0059:
        r0.writeTo(r10);	 Catch:{ IOException -> 0x0064 }
        r0 = new okhttp3.Cache$RealCacheRequest;	 Catch:{ IOException -> 0x0064 }
        r0.<init>(r9, r10);	 Catch:{ IOException -> 0x0064 }
        return r0;
    L_0x0062:
        return r2;
    L_0x0063:
        r10 = r2;
    L_0x0064:
        r9.abortQuietly(r10);
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Cache.put$okhttp(okhttp3.Response):okhttp3.internal.cache.CacheRequest");
    }

    public final void remove$okhttp(@NotNull Request request) throws IOException {
        Intrinsics.checkParameterIsNotNull(request, "request");
        this.cache.remove(Companion.key(request.url()));
    }

    public final void update$okhttp(@org.jetbrains.annotations.NotNull okhttp3.Response r2, @org.jetbrains.annotations.NotNull okhttp3.Response r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = "cached";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0);
        r0 = "network";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0);
        r0 = new okhttp3.Cache$Entry;
        r0.<init>(r3);
        r2 = r2.body();
        if (r2 == 0) goto L_0x002d;
    L_0x0015:
        r2 = (okhttp3.Cache$CacheResponseBody) r2;
        r2 = r2.getSnapshot$okhttp();
        r3 = 0;
        r3 = r2.edit();	 Catch:{ IOException -> 0x0029 }
        if (r3 == 0) goto L_0x002c;	 Catch:{ IOException -> 0x0029 }
    L_0x0022:
        r0.writeTo(r3);	 Catch:{ IOException -> 0x0029 }
        r3.commit();	 Catch:{ IOException -> 0x0029 }
        goto L_0x002c;
    L_0x0029:
        r1.abortQuietly(r3);
    L_0x002c:
        return;
    L_0x002d:
        r2 = new kotlin.TypeCastException;
        r3 = "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody";
        r2.<init>(r3);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Cache.update$okhttp(okhttp3.Response, okhttp3.Response):void");
    }

    private final void abortQuietly(okhttp3.internal.cache.DiskLruCache.Editor r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        if (r1 == 0) goto L_0x0005;
    L_0x0002:
        r1.abort();	 Catch:{ IOException -> 0x0005 }
    L_0x0005:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Cache.abortQuietly(okhttp3.internal.cache.DiskLruCache$Editor):void");
    }

    public final void initialize() throws IOException {
        this.cache.initialize();
    }

    public final void delete() throws IOException {
        this.cache.delete();
    }

    public final void evictAll() throws IOException {
        this.cache.evictAll();
    }

    @NotNull
    public final Iterator<String> urls() throws IOException {
        return new Cache$urls$1(this);
    }

    public final synchronized int writeAbortCount() {
        return this.writeAbortCount;
    }

    public final synchronized int writeSuccessCount() {
        return this.writeSuccessCount;
    }

    public final long size() throws IOException {
        return this.cache.size();
    }

    public final long maxSize() {
        return this.cache.getMaxSize();
    }

    public void flush() throws IOException {
        this.cache.flush();
    }

    public void close() throws IOException {
        this.cache.close();
    }

    @NotNull
    @JvmName(name = "directory")
    public final File directory() {
        return this.cache.getDirectory();
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "directory", imports = {}))
    @JvmName(name = "-deprecated_directory")
    public final File -deprecated_directory() {
        return this.cache.getDirectory();
    }

    public final synchronized void trackResponse$okhttp(@NotNull CacheStrategy cacheStrategy) {
        Intrinsics.checkParameterIsNotNull(cacheStrategy, "cacheStrategy");
        this.requestCount++;
        if (cacheStrategy.getNetworkRequest() != null) {
            this.networkCount++;
        } else if (cacheStrategy.getCacheResponse() != null) {
            this.hitCount++;
        }
    }

    public final synchronized void trackConditionalCacheHit$okhttp() {
        this.hitCount++;
    }

    public final synchronized int networkCount() {
        return this.networkCount;
    }

    public final synchronized int hitCount() {
        return this.hitCount;
    }

    public final synchronized int requestCount() {
        return this.requestCount;
    }
}
