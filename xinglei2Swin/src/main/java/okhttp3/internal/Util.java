package okhttp3.internal;

import com.seven.movie.commonservice.api.ApiConstant.SEARCH_RESULT;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import okhttp3.EventListener;
import okhttp3.EventListener.Factory;
import okhttp3.Headers;
import okhttp3.Headers$Builder;
import okhttp3.HttpUrl;
import okhttp3.RequestBody;
import okhttp3.RequestBody.Companion;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http2.Header;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u001a\u001e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013\u001a'\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0012\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001e0\u001d\"\u00020\u001e¢\u0006\u0002\u0010\u001f\u001a\u0017\u0010 \u001a\u00020\u00172\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\"H\b\u001a-\u0010#\u001a\b\u0012\u0004\u0012\u0002H%0$\"\u0004\b\u0000\u0010%2\u0012\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u0002H%0\u001d\"\u0002H%H\u0007¢\u0006\u0002\u0010'\u001a1\u0010(\u001a\u0004\u0018\u0001H%\"\u0004\b\u0000\u0010%2\u0006\u0010)\u001a\u00020\u001e2\f\u0010*\u001a\b\u0012\u0004\u0012\u0002H%0+2\u0006\u0010,\u001a\u00020\u0011¢\u0006\u0002\u0010-\u001a\u0016\u0010.\u001a\u00020/2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00100\u001a\u000201\u001a\u001f\u00102\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\"H\b\u001a\u0015\u00103\u001a\u00020\u000f*\u0002042\u0006\u00105\u001a\u00020\u000fH\u0004\u001a\u0015\u00103\u001a\u00020\u0013*\u00020\u000f2\u0006\u00105\u001a\u00020\u0013H\u0004\u001a\u0015\u00103\u001a\u00020\u000f*\u0002062\u0006\u00105\u001a\u00020\u000fH\u0004\u001a\n\u00107\u001a\u000208*\u000209\u001a\n\u0010:\u001a\u000201*\u00020\u0011\u001a\u0012\u0010;\u001a\u000201*\u00020<2\u0006\u0010=\u001a\u00020<\u001a\n\u0010>\u001a\u00020\u0017*\u00020?\u001a\n\u0010>\u001a\u00020\u0017*\u00020@\u001a\n\u0010>\u001a\u00020\u0017*\u00020A\u001a#\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00110\u001d*\b\u0012\u0004\u0012\u00020\u00110\u001d2\u0006\u0010C\u001a\u00020\u0011¢\u0006\u0002\u0010D\u001a\n\u0010E\u001a\u00020\u0011*\u00020A\u001a&\u0010F\u001a\u00020\u000f*\u00020\u00112\u0006\u0010G\u001a\u00020H2\b\b\u0002\u0010I\u001a\u00020\u000f2\b\b\u0002\u0010J\u001a\u00020\u000f\u001a&\u0010F\u001a\u00020\u000f*\u00020\u00112\u0006\u0010K\u001a\u00020\u00112\b\b\u0002\u0010I\u001a\u00020\u000f2\b\b\u0002\u0010J\u001a\u00020\u000f\u001a\u001a\u0010L\u001a\u000201*\u00020M2\u0006\u0010N\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u0015\u001a%\u0010P\u001a\u00020\u0017*\u00020Q2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\b\u0004\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\"H\b\u001a5\u0010R\u001a\u000201*\b\u0012\u0004\u0012\u00020\u00110\u001d2\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001d2\u000e\u0010S\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00110T¢\u0006\u0002\u0010U\u001a\n\u0010V\u001a\u00020\u0013*\u00020W\u001a+\u0010X\u001a\u00020\u000f*\b\u0012\u0004\u0012\u00020\u00110\u001d2\u0006\u0010C\u001a\u00020\u00112\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00110T¢\u0006\u0002\u0010Y\u001a\n\u0010Z\u001a\u00020\u000f*\u00020\u0011\u001a\u001e\u0010[\u001a\u00020\u000f*\u00020\u00112\b\b\u0002\u0010I\u001a\u00020\u000f2\b\b\u0002\u0010J\u001a\u00020\u000f\u001a\u001e\u0010\\\u001a\u00020\u000f*\u00020\u00112\b\b\u0002\u0010I\u001a\u00020\u000f2\b\b\u0002\u0010J\u001a\u00020\u000f\u001a\u0014\u0010]\u001a\u00020\u000f*\u00020\u00112\b\b\u0002\u0010I\u001a\u00020\u000f\u001a9\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00110\u001d*\b\u0012\u0004\u0012\u00020\u00110\u001d2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00110\u001d2\u000e\u0010S\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00110T¢\u0006\u0002\u0010_\u001a\u0012\u0010`\u001a\u00020\u0017*\u00020\u001e2\u0006\u0010a\u001a\u00020\u0013\u001a\r\u0010b\u001a\u00020\u0017*\u00020\u001eH\b\u001a\r\u0010c\u001a\u00020\u0017*\u00020\u001eH\b\u001a\n\u0010d\u001a\u00020\u000f*\u00020H\u001a\u0012\u0010e\u001a\u00020f*\u00020g2\u0006\u0010h\u001a\u00020f\u001a\n\u0010i\u001a\u00020\u000f*\u00020g\u001a\u0012\u0010j\u001a\u00020\u000f*\u00020k2\u0006\u0010l\u001a\u000204\u001a\u001a\u0010j\u001a\u000201*\u00020M2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u0015\u001a\u0010\u0010m\u001a\b\u0012\u0004\u0012\u00020n0$*\u00020\u0003\u001a\u0010\u0010o\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020n0$\u001a\n\u0010p\u001a\u00020\u0011*\u00020\u000f\u001a\n\u0010p\u001a\u00020\u0011*\u00020\u0013\u001a\u0014\u0010q\u001a\u00020\u0011*\u00020<2\b\b\u0002\u0010r\u001a\u000201\u001a\u001c\u0010s\u001a\b\u0012\u0004\u0012\u0002H%0$\"\u0004\b\u0000\u0010%*\b\u0012\u0004\u0012\u0002H%0$\u001a.\u0010t\u001a\u000e\u0012\u0004\u0012\u0002Hv\u0012\u0004\u0012\u0002Hw0u\"\u0004\b\u0000\u0010v\"\u0004\b\u0001\u0010w*\u000e\u0012\u0004\u0012\u0002Hv\u0012\u0004\u0012\u0002Hw0u\u001a\u0012\u0010x\u001a\u00020\u0013*\u00020\u00112\u0006\u0010y\u001a\u00020\u0013\u001a\u0014\u0010z\u001a\u00020\u000f*\u0004\u0018\u00010\u00112\u0006\u0010y\u001a\u00020\u000f\u001a\u001e\u0010{\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010I\u001a\u00020\u000f2\b\b\u0002\u0010J\u001a\u00020\u000f\u001a%\u0010|\u001a\u00020\u0017*\u00020Q2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\b\u0004\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\"H\b\u001a\r\u0010}\u001a\u00020\u0017*\u00020\u001eH\b\u001a\u001c\u0010~\u001a\u00020\u0017*\u00020\u001e2\u0006\u0010N\u001a\u00020\u00132\b\b\u0002\u0010a\u001a\u00020\u000f\u001a\u0014\u0010\u001a\u00020\u0017*\u00030\u00012\u0007\u0010\u0001\u001a\u00020\u000f\"\u0010\u0010\u0000\u001a\u00020\u00018\u0006X\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\n\u001a\u00020\u000b8\u0006X\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001"}, d2 = {"EMPTY_BYTE_ARRAY", "", "EMPTY_HEADERS", "Lokhttp3/Headers;", "EMPTY_REQUEST", "Lokhttp3/RequestBody;", "EMPTY_RESPONSE", "Lokhttp3/ResponseBody;", "UNICODE_BOMS", "Lokio/Options;", "UTC", "Ljava/util/TimeZone;", "VERIFY_AS_IP_ADDRESS", "Lkotlin/text/Regex;", "checkDuration", "", "name", "", "duration", "", "unit", "Ljava/util/concurrent/TimeUnit;", "checkOffsetAndCount", "", "arrayLength", "offset", "count", "format", "args", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "ignoreIoExceptions", "block", "Lkotlin/Function0;", "immutableListOf", "", "T", "elements", "([Ljava/lang/Object;)Ljava/util/List;", "readFieldOrNull", "instance", "fieldType", "Ljava/lang/Class;", "fieldName", "(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "threadFactory", "Ljava/util/concurrent/ThreadFactory;", "daemon", "", "threadName", "and", "", "mask", "", "asFactory", "Lokhttp3/EventListener$Factory;", "Lokhttp3/EventListener;", "canParseAsIpAddress", "canReuseConnectionFor", "Lokhttp3/HttpUrl;", "other", "closeQuietly", "Ljava/io/Closeable;", "Ljava/net/ServerSocket;", "Ljava/net/Socket;", "concat", "value", "([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;", "connectionName", "delimiterOffset", "delimiter", "", "startIndex", "endIndex", "delimiters", "discard", "Lokio/Source;", "timeout", "timeUnit", "execute", "Ljava/util/concurrent/Executor;", "hasIntersection", "comparator", "Ljava/util/Comparator;", "([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)Z", "headersContentLength", "Lokhttp3/Response;", "indexOf", "([Ljava/lang/String;Ljava/lang/String;Ljava/util/Comparator;)I", "indexOfControlOrNonAscii", "indexOfFirstNonAsciiWhitespace", "indexOfLastNonAsciiWhitespace", "indexOfNonWhitespace", "intersect", "([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)[Ljava/lang/String;", "lockAndWaitNanos", "nanos", "notify", "notifyAll", "parseHexDigit", "readBomAsCharset", "Ljava/nio/charset/Charset;", "Lokio/BufferedSource;", "default", "readMedium", "skipAll", "Lokio/Buffer;", "b", "toHeaderList", "Lokhttp3/internal/http2/Header;", "toHeaders", "toHexString", "toHostHeader", "includeDefaultPort", "toImmutableList", "toImmutableMap", "", "K", "V", "toLongOrDefault", "defaultValue", "toNonNegativeInt", "trimSubstring", "tryExecute", "wait", "waitMillis", "writeMedium", "Lokio/BufferedSink;", "medium", "okhttp"}, k = 2, mv = {1, 1, 15})
@JvmName(name = "Util")
public final class Util {
    @NotNull
    @JvmField
    public static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    @NotNull
    @JvmField
    public static final Headers EMPTY_HEADERS = Headers.Companion.of(new String[0]);
    @NotNull
    @JvmField
    public static final RequestBody EMPTY_REQUEST = Companion.create$default(RequestBody.Companion, EMPTY_BYTE_ARRAY, null, 0, 0, 7, null);
    @NotNull
    @JvmField
    public static final ResponseBody EMPTY_RESPONSE = ResponseBody.Companion.create$default(ResponseBody.Companion, EMPTY_BYTE_ARRAY, null, 1, null);
    private static final Options UNICODE_BOMS = Options.Companion.of(ByteString.Companion.decodeHex("efbbbf"), ByteString.Companion.decodeHex("feff"), ByteString.Companion.decodeHex("fffe"), ByteString.Companion.decodeHex("0000ffff"), ByteString.Companion.decodeHex("ffff0000"));
    @NotNull
    @JvmField
    public static final TimeZone UTC;
    private static final Regex VERIFY_AS_IP_ADDRESS = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    public static final int and(byte b, int i) {
        return b & i;
    }

    public static final int and(short s, int i) {
        return s & i;
    }

    public static final long and(int i, long j) {
        return j & ((long) i);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int parseHexDigit(char r2) {
        /*
        r0 = 48;
        if (r0 <= r2) goto L_0x0005;
    L_0x0004:
        goto L_0x000b;
    L_0x0005:
        r1 = 57;
        if (r1 < r2) goto L_0x000b;
    L_0x0009:
        r2 = r2 - r0;
        goto L_0x0023;
    L_0x000b:
        r0 = 102; // 0x66 float:1.43E-43 double:5.04E-322;
        r1 = 97;
        if (r1 <= r2) goto L_0x0012;
    L_0x0011:
        goto L_0x0018;
    L_0x0012:
        if (r0 < r2) goto L_0x0018;
    L_0x0014:
        r2 = r2 - r1;
        r2 = r2 + 10;
        goto L_0x0023;
    L_0x0018:
        r0 = 70;
        r1 = 65;
        if (r1 <= r2) goto L_0x001f;
    L_0x001e:
        goto L_0x0022;
    L_0x001f:
        if (r0 < r2) goto L_0x0022;
    L_0x0021:
        goto L_0x0014;
    L_0x0022:
        r2 = -1;
    L_0x0023:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.Util.parseHexDigit(char):int");
    }

    public static final boolean skipAll(@org.jetbrains.annotations.NotNull okio.Source r1, int r2, @org.jetbrains.annotations.NotNull java.util.concurrent.TimeUnit r3) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: okhttp3.internal.Util.skipAll(okio.Source, int, java.util.concurrent.TimeUnit):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 7 more
*/
        /*
        r0 = "$this$skipAll";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r11, r0);
        r0 = "timeUnit";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r13, r0);
        r0 = java.lang.System.nanoTime();
        r2 = r11.timeout();
        r2 = r2.hasDeadline();
        r3 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;
        if (r2 == 0) goto L_0x0027;
        r2 = r11.timeout();
        r5 = r2.deadlineNanoTime();
        r5 = r5 - r0;
        goto L_0x0028;
        r5 = r3;
        r2 = r11.timeout();
        r7 = (long) r12;
        r12 = r13.toNanos(r7);
        r12 = java.lang.Math.min(r5, r12);
        r12 = r12 + r0;
        r2.deadlineNanoTime(r12);
        r12 = new okio.Buffer;
        r12.<init>();
        r7 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r7 = r11.read(r12, r7);
        r9 = -1;
        r13 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1));
        if (r13 == 0) goto L_0x004e;
        r12.clear();
        goto L_0x003e;
        r12 = 1;
        r13 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1));
        if (r13 != 0) goto L_0x005b;
        r11 = r11.timeout();
        r11.clearDeadline();
        goto L_0x0081;
        r11 = r11.timeout();
        r0 = r0 + r5;
        r11.deadlineNanoTime(r0);
        goto L_0x0081;
        r12 = move-exception;
        r13 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1));
        if (r13 != 0) goto L_0x0071;
        r11 = r11.timeout();
        r11.clearDeadline();
        goto L_0x0079;
        r11 = r11.timeout();
        r0 = r0 + r5;
        r11.deadlineNanoTime(r0);
        throw r12;
        r12 = 0;
        r13 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1));
        if (r13 != 0) goto L_0x005b;
        goto L_0x0053;
        return r12;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.Util.skipAll(okio.Source, int, java.util.concurrent.TimeUnit):boolean");
    }

    static {
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        if (timeZone == null) {
            Intrinsics.throwNpe();
        }
        UTC = timeZone;
    }

    public static final void checkOffsetAndCount(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    @NotNull
    public static final ThreadFactory threadFactory(@NotNull String str, boolean z) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        return new Util$threadFactory$1(str, z);
    }

    @NotNull
    public static final String[] intersect(@NotNull String[] strArr, @NotNull String[] strArr2, @NotNull Comparator<? super String> comparator) {
        Intrinsics.checkParameterIsNotNull(strArr, "$this$intersect");
        Intrinsics.checkParameterIsNotNull(strArr2, SEARCH_RESULT.OTHER);
        Intrinsics.checkParameterIsNotNull(comparator, "comparator");
        Collection arrayList = new ArrayList();
        for (Object obj : strArr) {
            for (Object compare : strArr2) {
                if (comparator.compare(obj, compare) == 0) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        strArr = arrayList.toArray(new String[0]);
        if (strArr != null) {
            return strArr;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public static final boolean hasIntersection(@NotNull String[] strArr, @Nullable String[] strArr2, @NotNull Comparator<? super String> comparator) {
        Intrinsics.checkParameterIsNotNull(strArr, "$this$hasIntersection");
        Intrinsics.checkParameterIsNotNull(comparator, "comparator");
        if ((strArr.length == 0 ? 1 : null) == null && strArr2 != null) {
            if ((strArr2.length == 0 ? 1 : null) == null) {
                for (Object obj : strArr) {
                    for (Object compare : strArr2) {
                        if (comparator.compare(obj, compare) == 0) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static /* synthetic */ String toHostHeader$default(HttpUrl httpUrl, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return toHostHeader(httpUrl, z);
    }

    @NotNull
    public static final String toHostHeader(@NotNull HttpUrl httpUrl, boolean z) {
        String stringBuilder;
        Intrinsics.checkParameterIsNotNull(httpUrl, "$this$toHostHeader");
        if (StringsKt__StringsKt.contains$default(httpUrl.host(), (CharSequence) ":", false, 2, null)) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append('[');
            stringBuilder2.append(httpUrl.host());
            stringBuilder2.append(']');
            stringBuilder = stringBuilder2.toString();
        } else {
            stringBuilder = httpUrl.host();
        }
        if (!z && httpUrl.port() == HttpUrl.Companion.defaultPort(httpUrl.scheme())) {
            return stringBuilder;
        }
        z = new StringBuilder();
        z.append(stringBuilder);
        z.append(':');
        z.append(httpUrl.port());
        return z.toString();
    }

    @NotNull
    public static final String[] concat(@NotNull String[] strArr, @NotNull String str) {
        Intrinsics.checkParameterIsNotNull(strArr, "$this$concat");
        Intrinsics.checkParameterIsNotNull(str, "value");
        strArr = Arrays.copyOf(strArr, strArr.length + 1);
        Intrinsics.checkExpressionValueIsNotNull(strArr, "java.util.Arrays.copyOf(this, newSize)");
        Object[] objArr = strArr;
        objArr[ArraysKt___ArraysKt.getLastIndex(objArr)] = str;
        if (objArr != null) {
            return objArr;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
    }

    public static /* synthetic */ int indexOfFirstNonAsciiWhitespace$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != null) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return indexOfFirstNonAsciiWhitespace(str, i, i2);
    }

    public static final int indexOfFirstNonAsciiWhitespace(@NotNull String str, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "$this$indexOfFirstNonAsciiWhitespace");
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static /* synthetic */ int indexOfLastNonAsciiWhitespace$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != null) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return indexOfLastNonAsciiWhitespace(str, i, i2);
    }

    public static final int indexOfLastNonAsciiWhitespace(@NotNull String str, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "$this$indexOfLastNonAsciiWhitespace");
        i2--;
        if (i2 >= i) {
            while (true) {
                char charAt = str.charAt(i2);
                if (charAt == '\t' || charAt == '\n' || charAt == '\f' || charAt == '\r' || charAt == ' ') {
                    if (i2 == i) {
                        break;
                    }
                    i2--;
                } else {
                    return i2 + 1;
                }
            }
        }
        return i;
    }

    public static /* synthetic */ String trimSubstring$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != null) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return trimSubstring(str, i, i2);
    }

    @NotNull
    public static final String trimSubstring(@NotNull String str, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "$this$trimSubstring");
        i = indexOfFirstNonAsciiWhitespace(str, i, i2);
        str = str.substring(i, indexOfLastNonAsciiWhitespace(str, i, i2));
        Intrinsics.checkExpressionValueIsNotNull(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return str;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != null) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return delimiterOffset(str, str2, i, i2);
    }

    public static final int delimiterOffset(@NotNull String str, @NotNull String str2, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "$this$delimiterOffset");
        Intrinsics.checkParameterIsNotNull(str2, "delimiters");
        while (i < i2) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str2, str.charAt(i), false, 2, null)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, char c, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != null) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return delimiterOffset(str, c, i, i2);
    }

    public static final int delimiterOffset(@NotNull String str, char c, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "$this$delimiterOffset");
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int indexOfControlOrNonAscii(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "$this$indexOfControlOrNonAscii");
        int length = str.length();
        int i = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt > '\u001f') {
                if (charAt < '') {
                    i++;
                }
            }
            return i;
        }
        return -1;
    }

    public static final boolean canParseAsIpAddress(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "$this$canParseAsIpAddress");
        return VERIFY_AS_IP_ADDRESS.matches(str);
    }

    @NotNull
    public static final String format(@NotNull String str, @NotNull Object... objArr) {
        Intrinsics.checkParameterIsNotNull(str, "format");
        Intrinsics.checkParameterIsNotNull(objArr, "args");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.US");
        objArr = Arrays.copyOf(objArr, objArr.length);
        str = String.format(locale, str, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(locale, format, *args)");
        return str;
    }

    @NotNull
    public static final Charset readBomAsCharset(@NotNull BufferedSource bufferedSource, @NotNull Charset charset) throws IOException {
        Intrinsics.checkParameterIsNotNull(bufferedSource, "$this$readBomAsCharset");
        Intrinsics.checkParameterIsNotNull(charset, "default");
        bufferedSource = bufferedSource.select(UNICODE_BOMS);
        if (bufferedSource == -1) {
            return charset;
        }
        if (bufferedSource == null) {
            charset = StandardCharsets.UTF_8;
            Intrinsics.checkExpressionValueIsNotNull(charset, "UTF_8");
            return charset;
        } else if (bufferedSource == 1) {
            charset = StandardCharsets.UTF_16BE;
            Intrinsics.checkExpressionValueIsNotNull(charset, "UTF_16BE");
            return charset;
        } else if (bufferedSource == 2) {
            charset = StandardCharsets.UTF_16LE;
            Intrinsics.checkExpressionValueIsNotNull(charset, "UTF_16LE");
            return charset;
        } else if (bufferedSource == 3) {
            return Charsets.INSTANCE.UTF32_BE();
        } else {
            if (bufferedSource == 4) {
                return Charsets.INSTANCE.UTF32_LE();
            }
            throw new AssertionError();
        }
    }

    public static final int checkDuration(@NotNull String str, long j, @Nullable TimeUnit timeUnit) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Object obj = 1;
        if ((j >= 0 ? 1 : null) != null) {
            if ((timeUnit != null ? 1 : null) != null) {
                long toMillis = timeUnit.toMillis(j);
                if ((toMillis <= ((long) Integer.MAX_VALUE) ? true : null) != null) {
                    if (toMillis == 0) {
                        if (j > 0) {
                            obj = null;
                        }
                    }
                    if (obj != null) {
                        return (int) toMillis;
                    }
                    j = new StringBuilder();
                    j.append(str);
                    j.append(" too small.");
                    throw new IllegalArgumentException(j.toString().toString());
                }
                j = new StringBuilder();
                j.append(str);
                j.append(" too large.");
                throw new IllegalArgumentException(j.toString().toString());
            }
            throw new IllegalStateException("unit == null".toString());
        }
        j = new StringBuilder();
        j.append(str);
        j.append(" < 0");
        throw new IllegalStateException(j.toString().toString());
    }

    @NotNull
    public static final Headers toHeaders(@NotNull List<Header> list) {
        Intrinsics.checkParameterIsNotNull(list, "$this$toHeaders");
        Headers$Builder headers$Builder = new Headers$Builder();
        for (Header header : list) {
            headers$Builder.addLenient$okhttp(header.component1().utf8(), header.component2().utf8());
        }
        return headers$Builder.build();
    }

    @NotNull
    public static final List<Header> toHeaderList(@NotNull Headers headers) {
        Intrinsics.checkParameterIsNotNull(headers, "$this$toHeaderList");
        Iterable until = RangesKt___RangesKt.until(0, headers.size());
        Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(until, 10));
        Iterator it = until.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            arrayList.add(new Header(headers.name(nextInt), headers.value(nextInt)));
        }
        return arrayList;
    }

    public static final boolean canReuseConnectionFor(@NotNull HttpUrl httpUrl, @NotNull HttpUrl httpUrl2) {
        Intrinsics.checkParameterIsNotNull(httpUrl, "$this$canReuseConnectionFor");
        Intrinsics.checkParameterIsNotNull(httpUrl2, SEARCH_RESULT.OTHER);
        return (Intrinsics.areEqual(httpUrl.host(), httpUrl2.host()) && httpUrl.port() == httpUrl2.port() && Intrinsics.areEqual(httpUrl.scheme(), httpUrl2.scheme()) != null) ? true : null;
    }

    @NotNull
    public static final Factory asFactory(@NotNull EventListener eventListener) {
        Intrinsics.checkParameterIsNotNull(eventListener, "$this$asFactory");
        return new Util$asFactory$1(eventListener);
    }

    public static final void writeMedium(@NotNull BufferedSink bufferedSink, int i) throws IOException {
        Intrinsics.checkParameterIsNotNull(bufferedSink, "$this$writeMedium");
        bufferedSink.writeByte((i >>> 16) & 255);
        bufferedSink.writeByte((i >>> 8) & 255);
        bufferedSink.writeByte(i & 255);
    }

    public static final int readMedium(@NotNull BufferedSource bufferedSource) throws IOException {
        Intrinsics.checkParameterIsNotNull(bufferedSource, "$this$readMedium");
        return and(bufferedSource.readByte(), 255) | ((and(bufferedSource.readByte(), 255) << 16) | (and(bufferedSource.readByte(), 255) << 8));
    }

    public static final boolean discard(@org.jetbrains.annotations.NotNull okio.Source r1, int r2, @org.jetbrains.annotations.NotNull java.util.concurrent.TimeUnit r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "$this$discard";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r1, r0);
        r0 = "timeUnit";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0);
        r1 = skipAll(r1, r2, r3);	 Catch:{ IOException -> 0x000f }
        goto L_0x0010;
    L_0x000f:
        r1 = 0;
    L_0x0010:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.Util.discard(okio.Source, int, java.util.concurrent.TimeUnit):boolean");
    }

    @NotNull
    public static final String connectionName(@NotNull Socket socket) {
        Intrinsics.checkParameterIsNotNull(socket, "$this$connectionName");
        socket = socket.getRemoteSocketAddress();
        if (!(socket instanceof InetSocketAddress)) {
            return socket.toString();
        }
        socket = ((InetSocketAddress) socket).getHostName();
        Intrinsics.checkExpressionValueIsNotNull(socket, "address.hostName");
        return socket;
    }

    public static final void ignoreIoExceptions(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "block";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r1, r0);
        r1.invoke();	 Catch:{ IOException -> 0x0008 }
    L_0x0008:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.Util.ignoreIoExceptions(kotlin.jvm.functions.Function0):void");
    }

    public static final void threadName(@NotNull String str, @NotNull Function0<Unit> function0) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(function0, "block");
        Thread currentThread = Thread.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(currentThread, "currentThread");
        String name = currentThread.getName();
        currentThread.setName(str);
        try {
            function0.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            currentThread.setName(name);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final void execute(@NotNull Executor executor, @NotNull String str, @NotNull Function0<Unit> function0) {
        Intrinsics.checkParameterIsNotNull(executor, "$this$execute");
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(function0, "block");
        executor.execute(new Util$execute$1(str, function0));
    }

    public static final int skipAll(@NotNull Buffer buffer, byte b) {
        Intrinsics.checkParameterIsNotNull(buffer, "$this$skipAll");
        int i = 0;
        while (!buffer.exhausted() && buffer.getByte(0) == b) {
            i++;
            buffer.readByte();
        }
        return i;
    }

    public static /* synthetic */ int indexOfNonWhitespace$default(String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return indexOfNonWhitespace(str, i);
    }

    public static final int indexOfNonWhitespace(@NotNull String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, "$this$indexOfNonWhitespace");
        int length = str.length();
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\t') {
                return i;
            }
            i++;
        }
        return str.length();
    }

    public static final long headersContentLength(@NotNull Response response) {
        Intrinsics.checkParameterIsNotNull(response, "$this$headersContentLength");
        response = response.headers().get("Content-Length");
        return response != null ? toLongOrDefault(response, -1) : -1;
    }

    public static final long toLongOrDefault(@org.jetbrains.annotations.NotNull java.lang.String r1, long r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "$this$toLongOrDefault";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r1, r0);
        r2 = java.lang.Long.parseLong(r1);	 Catch:{ NumberFormatException -> 0x0009 }
    L_0x0009:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.Util.toLongOrDefault(java.lang.String, long):long");
    }

    public static final int toNonNegativeInt(@org.jetbrains.annotations.Nullable java.lang.String r4, int r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r4 == 0) goto L_0x0019;
    L_0x0002:
        r4 = java.lang.Long.parseLong(r4);	 Catch:{ NumberFormatException -> 0x0019 }
        r0 = 2147483647; // 0x7fffffff float:NaN double:1.060997895E-314;
        r1 = (long) r0;
        r3 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1));
        if (r3 <= 0) goto L_0x000f;
    L_0x000e:
        goto L_0x0018;
    L_0x000f:
        r0 = 0;
        r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1));
        if (r2 >= 0) goto L_0x0017;
    L_0x0015:
        r0 = 0;
        goto L_0x0018;
    L_0x0017:
        r0 = (int) r4;
    L_0x0018:
        return r0;
    L_0x0019:
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.Util.toNonNegativeInt(java.lang.String, int):int");
    }

    @NotNull
    public static final <T> List<T> toImmutableList(@NotNull List<? extends T> list) {
        Intrinsics.checkParameterIsNotNull(list, "$this$toImmutableList");
        list = Collections.unmodifiableList(CollectionsKt___CollectionsKt.toMutableList((Collection) list));
        Intrinsics.checkExpressionValueIsNotNull(list, "Collections.unmodifiableList(toMutableList())");
        return list;
    }

    @NotNull
    @SafeVarargs
    public static final <T> List<T> immutableListOf(@NotNull T... tArr) {
        Intrinsics.checkParameterIsNotNull(tArr, "elements");
        Object[] objArr = (Object[]) tArr.clone();
        tArr = Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(objArr, objArr.length)));
        Intrinsics.checkExpressionValueIsNotNull(tArr, "Collections.unmodifiable…sList(*elements.clone()))");
        return tArr;
    }

    @NotNull
    public static final <K, V> Map<K, V> toImmutableMap(@NotNull Map<K, ? extends V> map) {
        Intrinsics.checkParameterIsNotNull(map, "$this$toImmutableMap");
        if (map.isEmpty()) {
            return MapsKt__MapsKt.emptyMap();
        }
        map = Collections.unmodifiableMap(new LinkedHashMap(map));
        Intrinsics.checkExpressionValueIsNotNull(map, "Collections.unmodifiableMap(LinkedHashMap(this))");
        return map;
    }

    public static final void closeQuietly(@org.jetbrains.annotations.NotNull java.io.Closeable r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "$this$closeQuietly";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r1, r0);
        r1.close();	 Catch:{ RuntimeException -> 0x0009, Exception -> 0x0008 }
    L_0x0008:
        return;
    L_0x0009:
        r1 = move-exception;
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.Util.closeQuietly(java.io.Closeable):void");
    }

    public static final void closeQuietly(@org.jetbrains.annotations.NotNull java.net.Socket r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "$this$closeQuietly";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r1, r0);
        r1.close();	 Catch:{ AssertionError -> 0x000b, RuntimeException -> 0x0009, Exception -> 0x0008 }
    L_0x0008:
        return;
    L_0x0009:
        r1 = move-exception;
        throw r1;
    L_0x000b:
        r1 = move-exception;
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.Util.closeQuietly(java.net.Socket):void");
    }

    public static final void closeQuietly(@org.jetbrains.annotations.NotNull java.net.ServerSocket r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "$this$closeQuietly";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r1, r0);
        r1.close();	 Catch:{ RuntimeException -> 0x0009, Exception -> 0x0008 }
    L_0x0008:
        return;
    L_0x0009:
        r1 = move-exception;
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.Util.closeQuietly(java.net.ServerSocket):void");
    }

    @NotNull
    public static final String toHexString(long j) {
        j = Long.toHexString(j);
        Intrinsics.checkExpressionValueIsNotNull(j, "java.lang.Long.toHexString(this)");
        return j;
    }

    @NotNull
    public static final String toHexString(int i) {
        i = Integer.toHexString(i);
        Intrinsics.checkExpressionValueIsNotNull(i, "Integer.toHexString(this)");
        return i;
    }

    public static final void lockAndWaitNanos(@NotNull Object obj, long j) throws InterruptedException {
        Intrinsics.checkParameterIsNotNull(obj, "$this$lockAndWaitNanos");
        long j2 = j / 1000000;
        j -= 1000000 * j2;
        synchronized (obj) {
            waitMillis(obj, j2, (int) j);
            j = Unit.INSTANCE;
        }
    }

    public static final void wait(@NotNull Object obj) {
        Intrinsics.checkParameterIsNotNull(obj, "$this$wait");
        obj.wait();
    }

    public static /* synthetic */ void waitMillis$default(Object obj, long j, int i, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        waitMillis(obj, j, i);
    }

    public static final void waitMillis(@NotNull Object obj, long j, int i) {
        Intrinsics.checkParameterIsNotNull(obj, "$this$waitMillis");
        if (j > 0 || i > 0) {
            obj.wait(j, i);
        }
    }

    public static final void notify(@NotNull Object obj) {
        Intrinsics.checkParameterIsNotNull(obj, "$this$notify");
        obj.notify();
    }

    public static final void notifyAll(@NotNull Object obj) {
        Intrinsics.checkParameterIsNotNull(obj, "$this$notifyAll");
        obj.notifyAll();
    }

    @org.jetbrains.annotations.Nullable
    public static final <T> T readFieldOrNull(@org.jetbrains.annotations.NotNull java.lang.Object r6, @org.jetbrains.annotations.NotNull java.lang.Class<T> r7, @org.jetbrains.annotations.NotNull java.lang.String r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.Object.class;
        r1 = "instance";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r6, r1);
        r1 = "fieldType";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r7, r1);
        r1 = "fieldName";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r8, r1);
        r1 = r6.getClass();
    L_0x0015:
        r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0);
        r3 = 1;
        r2 = r2 ^ r3;
        r4 = 0;
        if (r2 == 0) goto L_0x0044;
    L_0x001e:
        r2 = r1.getDeclaredField(r8);	 Catch:{ NoSuchFieldException -> 0x003a }
        r5 = "field";	 Catch:{ NoSuchFieldException -> 0x003a }
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r5);	 Catch:{ NoSuchFieldException -> 0x003a }
        r2.setAccessible(r3);	 Catch:{ NoSuchFieldException -> 0x003a }
        r2 = r2.get(r6);	 Catch:{ NoSuchFieldException -> 0x003a }
        r3 = r7.isInstance(r2);	 Catch:{ NoSuchFieldException -> 0x003a }
        if (r3 != 0) goto L_0x0035;	 Catch:{ NoSuchFieldException -> 0x003a }
    L_0x0034:
        goto L_0x0039;	 Catch:{ NoSuchFieldException -> 0x003a }
    L_0x0035:
        r4 = r7.cast(r2);	 Catch:{ NoSuchFieldException -> 0x003a }
    L_0x0039:
        return r4;
    L_0x003a:
        r1 = r1.getSuperclass();
        r2 = "c.superclass";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r2);
        goto L_0x0015;
    L_0x0044:
        r1 = "delegate";
        r2 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1);
        r2 = r2 ^ r3;
        if (r2 == 0) goto L_0x0058;
    L_0x004d:
        r6 = readFieldOrNull(r6, r0, r1);
        if (r6 == 0) goto L_0x0058;
    L_0x0053:
        r6 = readFieldOrNull(r6, r7, r8);
        return r6;
    L_0x0058:
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.Util.readFieldOrNull(java.lang.Object, java.lang.Class, java.lang.String):T");
    }

    public static final int indexOf(@NotNull String[] strArr, @NotNull String str, @NotNull Comparator<String> comparator) {
        Intrinsics.checkParameterIsNotNull(strArr, "$this$indexOf");
        Intrinsics.checkParameterIsNotNull(str, "value");
        Intrinsics.checkParameterIsNotNull(comparator, "comparator");
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if ((comparator.compare(strArr[i], str) == 0 ? 1 : null) != null) {
                return i;
            }
        }
        return -1;
    }

    public static final void tryExecute(@org.jetbrains.annotations.NotNull java.util.concurrent.Executor r1, @org.jetbrains.annotations.NotNull java.lang.String r2, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "$this$tryExecute";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r1, r0);
        r0 = "name";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0);
        r0 = "block";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0);
        r0 = new okhttp3.internal.Util$execute$1;	 Catch:{ RejectedExecutionException -> 0x0017 }
        r0.<init>(r2, r3);	 Catch:{ RejectedExecutionException -> 0x0017 }
        r1.execute(r0);	 Catch:{ RejectedExecutionException -> 0x0017 }
    L_0x0017:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.Util.tryExecute(java.util.concurrent.Executor, java.lang.String, kotlin.jvm.functions.Function0):void");
    }
}
