package okhttp3;

import com.facebook.common.util.UriUtil;
import java.io.Closeable;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u0000 !2\u00020\u0001:\u0002 !B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\u0004J\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J@\u0010\u0010\u001a\u0002H\u0011\"\b\b\u0000\u0010\u0011*\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002H\u00110\u00142\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u0002H\u0011\u0012\u0004\u0012\u00020\u00170\u0014H\b¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\u001aH&J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH&J\b\u0010\u001d\u001a\u00020\u0015H&J\u0006\u0010\u001e\u001a\u00020\u001fR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lokhttp3/ResponseBody;", "Ljava/io/Closeable;", "()V", "reader", "Ljava/io/Reader;", "byteStream", "Ljava/io/InputStream;", "byteString", "Lokio/ByteString;", "bytes", "", "charStream", "charset", "Ljava/nio/charset/Charset;", "close", "", "consumeSource", "T", "", "consumer", "Lkotlin/Function1;", "Lokio/BufferedSource;", "sizeMapper", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "contentLength", "", "contentType", "Lokhttp3/MediaType;", "source", "string", "", "BomAwareReader", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
public abstract class ResponseBody implements Closeable {
    public static final Companion Companion = new Companion();
    private Reader reader;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\"\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u000bH\u0007J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\fH\u0007J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\rH\u0007J'\u0010\u000e\u001a\u00020\u0004*\u00020\u000b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\b\u0003J\u001d\u0010\u000f\u001a\u00020\u0004*\u00020\b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\b\u0003J\u001d\u0010\u000f\u001a\u00020\u0004*\u00020\f2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\b\u0003J\u001d\u0010\u000f\u001a\u00020\u0004*\u00020\r2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\b\u0003¨\u0006\u0010"}, d2 = {"Lokhttp3/ResponseBody$Companion;", "", "()V", "create", "Lokhttp3/ResponseBody;", "contentType", "Lokhttp3/MediaType;", "content", "", "contentLength", "", "Lokio/BufferedSource;", "", "Lokio/ByteString;", "asResponseBody", "toResponseBody", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, String str, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            return companion.create(str, mediaType);
        }

        @JvmStatic
        @NotNull
        @JvmName(name = "create")
        public final ResponseBody create(@NotNull String str, @Nullable MediaType mediaType) {
            Intrinsics.checkParameterIsNotNull(str, "$this$toResponseBody");
            Charset charset = Charsets.UTF_8;
            if (mediaType != null) {
                charset = MediaType.charset$default(mediaType, null, 1, null);
                if (charset == null) {
                    charset = Charsets.UTF_8;
                    okhttp3.MediaType.Companion companion = MediaType.Companion;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(mediaType);
                    stringBuilder.append("; charset=utf-8");
                    mediaType = companion.parse(stringBuilder.toString());
                }
            }
            BufferedSource writeString = new Buffer().writeString(str, charset);
            return create(writeString, mediaType, writeString.size());
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, byte[] bArr, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            return companion.create(bArr, mediaType);
        }

        @JvmStatic
        @NotNull
        @JvmName(name = "create")
        public final ResponseBody create(@NotNull byte[] bArr, @Nullable MediaType mediaType) {
            Intrinsics.checkParameterIsNotNull(bArr, "$this$toResponseBody");
            return create(new Buffer().write(bArr), mediaType, (long) bArr.length);
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, ByteString byteString, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            return companion.create(byteString, mediaType);
        }

        @JvmStatic
        @NotNull
        @JvmName(name = "create")
        public final ResponseBody create(@NotNull ByteString byteString, @Nullable MediaType mediaType) {
            Intrinsics.checkParameterIsNotNull(byteString, "$this$toResponseBody");
            return create(new Buffer().write(byteString), mediaType, (long) byteString.size());
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, BufferedSource bufferedSource, MediaType mediaType, long j, int i, Object obj) {
            if ((i & 1) != null) {
                mediaType = null;
            }
            if ((i & 2) != 0) {
                j = -1;
            }
            return companion.create(bufferedSource, mediaType, j);
        }

        @JvmStatic
        @NotNull
        @JvmName(name = "create")
        public final ResponseBody create(@NotNull BufferedSource bufferedSource, @Nullable MediaType mediaType, long j) {
            Intrinsics.checkParameterIsNotNull(bufferedSource, "$this$asResponseBody");
            return new ResponseBody$Companion$asResponseBody$1(bufferedSource, mediaType, j);
        }

        @JvmStatic
        @NotNull
        @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
        public final ResponseBody create(@Nullable MediaType mediaType, @NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, UriUtil.LOCAL_CONTENT_SCHEME);
            return create(str, mediaType);
        }

        @JvmStatic
        @NotNull
        @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
        public final ResponseBody create(@Nullable MediaType mediaType, @NotNull byte[] bArr) {
            Intrinsics.checkParameterIsNotNull(bArr, UriUtil.LOCAL_CONTENT_SCHEME);
            return create(bArr, mediaType);
        }

        @JvmStatic
        @NotNull
        @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
        public final ResponseBody create(@Nullable MediaType mediaType, @NotNull ByteString byteString) {
            Intrinsics.checkParameterIsNotNull(byteString, UriUtil.LOCAL_CONTENT_SCHEME);
            return create(byteString, mediaType);
        }

        @JvmStatic
        @NotNull
        @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.asResponseBody(contentType, contentLength)", imports = {"okhttp3.ResponseBody.Companion.asResponseBody"}))
        public final ResponseBody create(@Nullable MediaType mediaType, long j, @NotNull BufferedSource bufferedSource) {
            Intrinsics.checkParameterIsNotNull(bufferedSource, UriUtil.LOCAL_CONTENT_SCHEME);
            return create(bufferedSource, mediaType, j);
        }
    }

    @JvmStatic
    @NotNull
    @JvmName(name = "create")
    public static final ResponseBody create(@NotNull String str, @Nullable MediaType mediaType) {
        return Companion.create(str, mediaType);
    }

    @JvmStatic
    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.asResponseBody(contentType, contentLength)", imports = {"okhttp3.ResponseBody.Companion.asResponseBody"}))
    public static final ResponseBody create(@Nullable MediaType mediaType, long j, @NotNull BufferedSource bufferedSource) {
        return Companion.create(mediaType, j, bufferedSource);
    }

    @JvmStatic
    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
    public static final ResponseBody create(@Nullable MediaType mediaType, @NotNull String str) {
        return Companion.create(mediaType, str);
    }

    @JvmStatic
    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
    public static final ResponseBody create(@Nullable MediaType mediaType, @NotNull ByteString byteString) {
        return Companion.create(mediaType, byteString);
    }

    @JvmStatic
    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
    public static final ResponseBody create(@Nullable MediaType mediaType, @NotNull byte[] bArr) {
        return Companion.create(mediaType, bArr);
    }

    @JvmStatic
    @NotNull
    @JvmName(name = "create")
    public static final ResponseBody create(@NotNull BufferedSource bufferedSource, @Nullable MediaType mediaType, long j) {
        return Companion.create(bufferedSource, mediaType, j);
    }

    @JvmStatic
    @NotNull
    @JvmName(name = "create")
    public static final ResponseBody create(@NotNull ByteString byteString, @Nullable MediaType mediaType) {
        return Companion.create(byteString, mediaType);
    }

    @JvmStatic
    @NotNull
    @JvmName(name = "create")
    public static final ResponseBody create(@NotNull byte[] bArr, @Nullable MediaType mediaType) {
        return Companion.create(bArr, mediaType);
    }

    public abstract long contentLength();

    @Nullable
    public abstract MediaType contentType();

    @NotNull
    public abstract BufferedSource source();

    @NotNull
    public final InputStream byteStream() {
        return source().inputStream();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final <T> T consumeSource(kotlin.jvm.functions.Function1<? super okio.BufferedSource, ? extends T> r6, kotlin.jvm.functions.Function1<? super T, java.lang.Integer> r7) {
        /*
        r5 = this;
        r0 = r5.contentLength();
        r2 = 2147483647; // 0x7fffffff float:NaN double:1.060997895E-314;
        r2 = (long) r2;
        r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r4 > 0) goto L_0x0067;
    L_0x000c:
        r2 = r5.source();
        r3 = 0;
        r4 = 1;
        r6 = r6.invoke(r2);	 Catch:{ all -> 0x005a }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlin.io.CloseableKt.closeFinally(r2, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        r7 = r7.invoke(r6);
        r7 = (java.lang.Number) r7;
        r7 = r7.intValue();
        r2 = -1;
        r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r4 == 0) goto L_0x0059;
    L_0x002f:
        r2 = (long) r7;
        r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r4 != 0) goto L_0x0035;
    L_0x0034:
        goto L_0x0059;
    L_0x0035:
        r6 = new java.io.IOException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Content-Length (";
        r2.append(r3);
        r2.append(r0);
        r0 = ") and stream length (";
        r2.append(r0);
        r2.append(r7);
        r7 = ") disagree";
        r2.append(r7);
        r7 = r2.toString();
        r6.<init>(r7);
        throw r6;
    L_0x0059:
        return r6;
    L_0x005a:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x005c }
    L_0x005c:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlin.io.CloseableKt.closeFinally(r2, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        throw r7;
    L_0x0067:
        r6 = new java.io.IOException;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r2 = "Cannot buffer entire body for content length: ";
        r7.append(r2);
        r7.append(r0);
        r7 = r7.toString();
        r6.<init>(r7);
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ResponseBody.consumeSource(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):T");
    }

    @NotNull
    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        reader = new ResponseBody$BomAwareReader(source(), charset());
        this.reader = reader;
        return reader;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public final java.lang.String string() throws java.io.IOException {
        /*
        r3 = this;
        r0 = r3.source();
        r1 = r3.charset();	 Catch:{ all -> 0x0015 }
        r1 = okhttp3.internal.Util.readBomAsCharset(r0, r1);	 Catch:{ all -> 0x0015 }
        r1 = r0.readString(r1);	 Catch:{ all -> 0x0015 }
        r2 = 0;
        kotlin.io.CloseableKt.closeFinally(r0, r2);
        return r1;
    L_0x0015:
        r1 = move-exception;
        throw r1;	 Catch:{ all -> 0x0017 }
    L_0x0017:
        r2 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r0, r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ResponseBody.string():java.lang.String");
    }

    private final Charset charset() {
        MediaType contentType = contentType();
        if (contentType != null) {
            Charset charset = contentType.charset(Charsets.UTF_8);
            if (charset != null) {
                return charset;
            }
        }
        return Charsets.UTF_8;
    }

    public void close() {
        Util.closeQuietly(source());
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public final byte[] bytes() throws java.io.IOException {
        /*
        r7 = this;
        r0 = r7.contentLength();
        r2 = 2147483647; // 0x7fffffff float:NaN double:1.060997895E-314;
        r2 = (long) r2;
        r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r4 > 0) goto L_0x0051;
    L_0x000c:
        r2 = r7.source();
        r3 = 0;
        r4 = r2.readByteArray();	 Catch:{ all -> 0x004a }
        kotlin.io.CloseableKt.closeFinally(r2, r3);
        r2 = r4.length;
        r5 = -1;
        r3 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1));
        if (r3 == 0) goto L_0x0049;
    L_0x001f:
        r5 = (long) r2;
        r3 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1));
        if (r3 != 0) goto L_0x0025;
    L_0x0024:
        goto L_0x0049;
    L_0x0025:
        r3 = new java.io.IOException;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "Content-Length (";
        r4.append(r5);
        r4.append(r0);
        r0 = ") and stream length (";
        r4.append(r0);
        r4.append(r2);
        r0 = ") disagree";
        r4.append(r0);
        r0 = r4.toString();
        r3.<init>(r0);
        throw r3;
    L_0x0049:
        return r4;
    L_0x004a:
        r0 = move-exception;
        throw r0;	 Catch:{ all -> 0x004c }
    L_0x004c:
        r1 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r2, r0);
        throw r1;
    L_0x0051:
        r2 = new java.io.IOException;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "Cannot buffer entire body for content length: ";
        r3.append(r4);
        r3.append(r0);
        r0 = r3.toString();
        r2.<init>(r0);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ResponseBody.bytes():byte[]");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public final okio.ByteString byteString() throws java.io.IOException {
        /*
        r7 = this;
        r0 = r7.contentLength();
        r2 = 2147483647; // 0x7fffffff float:NaN double:1.060997895E-314;
        r2 = (long) r2;
        r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r4 > 0) goto L_0x0054;
    L_0x000c:
        r2 = r7.source();
        r3 = 0;
        r4 = r2.readByteString();	 Catch:{ all -> 0x004d }
        kotlin.io.CloseableKt.closeFinally(r2, r3);
        r2 = r4.size();
        r5 = -1;
        r3 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1));
        if (r3 == 0) goto L_0x004c;
    L_0x0022:
        r5 = (long) r2;
        r3 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1));
        if (r3 != 0) goto L_0x0028;
    L_0x0027:
        goto L_0x004c;
    L_0x0028:
        r3 = new java.io.IOException;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "Content-Length (";
        r4.append(r5);
        r4.append(r0);
        r0 = ") and stream length (";
        r4.append(r0);
        r4.append(r2);
        r0 = ") disagree";
        r4.append(r0);
        r0 = r4.toString();
        r3.<init>(r0);
        throw r3;
    L_0x004c:
        return r4;
    L_0x004d:
        r0 = move-exception;
        throw r0;	 Catch:{ all -> 0x004f }
    L_0x004f:
        r1 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r2, r0);
        throw r1;
    L_0x0054:
        r2 = new java.io.IOException;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "Cannot buffer entire body for content length: ";
        r3.append(r4);
        r3.append(r0);
        r0 = r3.toString();
        r2.<init>(r0);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ResponseBody.byteString():okio.ByteString");
    }
}
