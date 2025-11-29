package kotlin.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001c\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t\u001a!\u0010\n\u001a\u00020\u000b*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rH\b\u001a!\u0010\u000e\u001a\u00020\u000f*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rH\b\u001aB\u0010\u0010\u001a\u00020\u0001*\u00020\u000226\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00010\u0012\u001aJ\u0010\u0010\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\r26\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00010\u0012\u001a7\u0010\u0018\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\t2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00010\u0019\u001a\r\u0010\u001b\u001a\u00020\u001c*\u00020\u0002H\b\u001a\r\u0010\u001d\u001a\u00020\u001e*\u00020\u0002H\b\u001a\u0017\u0010\u001f\u001a\u00020 *\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\tH\b\u001a\n\u0010!\u001a\u00020\u0004*\u00020\u0002\u001a\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070#*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\t\u001a\u0014\u0010$\u001a\u00020\u0007*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\t\u001a\u0017\u0010%\u001a\u00020&*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\tH\b\u001aB\u0010'\u001a\u0002H(\"\u0004\b\u0000\u0010(*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\t2\u0018\u0010)\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070*\u0012\u0004\u0012\u0002H(0\u0019H\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\u0010,\u001a\u0012\u0010-\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001c\u0010.\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t\u001a\u0017\u0010/\u001a\u000200*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\tH\b\u0002\u000f\n\u0006\b\u0011(+0\u0001\n\u0005\b20\u0001¨\u00061"}, d2 = {"appendBytes", "", "Ljava/io/File;", "array", "", "appendText", "text", "", "charset", "Ljava/nio/charset/Charset;", "bufferedReader", "Ljava/io/BufferedReader;", "bufferSize", "", "bufferedWriter", "Ljava/io/BufferedWriter;", "forEachBlock", "action", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "buffer", "bytesRead", "blockSize", "forEachLine", "Lkotlin/Function1;", "line", "inputStream", "Ljava/io/FileInputStream;", "outputStream", "Ljava/io/FileOutputStream;", "printWriter", "Ljava/io/PrintWriter;", "readBytes", "readLines", "", "readText", "reader", "Ljava/io/InputStreamReader;", "useLines", "T", "block", "Lkotlin/sequences/Sequence;", "Requires newer compiler version to be inlined correctly.", "(Ljava/io/File;Ljava/nio/charset/Charset;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "writeBytes", "writeText", "writer", "Ljava/io/OutputStreamWriter;", "kotlin-stdlib"}, k = 5, mv = {1, 4, 0}, xi = 1, xs = "kotlin/io/FilesKt")
class FilesKt__FileReadWriteKt extends FilesKt__FilePathComponentsKt {
    static /* synthetic */ InputStreamReader reader$default(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return new InputStreamReader(new FileInputStream(file), charset);
    }

    @InlineOnly
    private static final InputStreamReader reader(File file, Charset charset) {
        return new InputStreamReader(new FileInputStream(file), charset);
    }

    static /* synthetic */ BufferedReader bufferedReader$default(File file, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != null) {
            charset = Charsets.UTF_8;
        }
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        file = new InputStreamReader(new FileInputStream(file), charset);
        return (file instanceof BufferedReader) != null ? (BufferedReader) file : new BufferedReader(file, i);
    }

    @InlineOnly
    private static final BufferedReader bufferedReader(File file, Charset charset, int i) {
        file = new InputStreamReader(new FileInputStream(file), charset);
        return (file instanceof BufferedReader) != null ? (BufferedReader) file : new BufferedReader(file, i);
    }

    static /* synthetic */ OutputStreamWriter writer$default(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return new OutputStreamWriter(new FileOutputStream(file), charset);
    }

    @InlineOnly
    private static final OutputStreamWriter writer(File file, Charset charset) {
        return new OutputStreamWriter(new FileOutputStream(file), charset);
    }

    static /* synthetic */ BufferedWriter bufferedWriter$default(File file, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != null) {
            charset = Charsets.UTF_8;
        }
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        file = new OutputStreamWriter(new FileOutputStream(file), charset);
        return (file instanceof BufferedWriter) != null ? (BufferedWriter) file : new BufferedWriter(file, i);
    }

    @InlineOnly
    private static final BufferedWriter bufferedWriter(File file, Charset charset, int i) {
        file = new OutputStreamWriter(new FileOutputStream(file), charset);
        return (file instanceof BufferedWriter) != null ? (BufferedWriter) file : new BufferedWriter(file, i);
    }

    static /* synthetic */ PrintWriter printWriter$default(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        file = new OutputStreamWriter(new FileOutputStream(file), charset);
        return new PrintWriter((file instanceof BufferedWriter) != null ? (BufferedWriter) file : new BufferedWriter(file, 8192));
    }

    @InlineOnly
    private static final PrintWriter printWriter(File file, Charset charset) {
        file = new OutputStreamWriter(new FileOutputStream(file), charset);
        return new PrintWriter((file instanceof BufferedWriter) != null ? (BufferedWriter) file : new BufferedWriter(file, 8192));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public static final byte[] readBytes(@org.jetbrains.annotations.NotNull java.io.File r9) {
        /*
        r0 = "$this$readBytes";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0);
        r0 = new java.io.FileInputStream;
        r0.<init>(r9);
        r1 = r9.length();	 Catch:{ all -> 0x00a8 }
        r3 = 2147483647; // 0x7fffffff float:NaN double:1.060997895E-314;
        r3 = (long) r3;
        r5 = "File ";
        r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));
        if (r6 > 0) goto L_0x0086;
    L_0x0018:
        r2 = (int) r1;
        r1 = new byte[r2];	 Catch:{ all -> 0x00a8 }
        r3 = 0;
        r4 = 0;
    L_0x001d:
        if (r2 <= 0) goto L_0x0029;
    L_0x001f:
        r6 = r0.read(r1, r4, r2);	 Catch:{ all -> 0x00a8 }
        if (r6 >= 0) goto L_0x0026;
    L_0x0025:
        goto L_0x0029;
    L_0x0026:
        r2 = r2 - r6;
        r4 = r4 + r6;
        goto L_0x001d;
    L_0x0029:
        r6 = "java.util.Arrays.copyOf(this, newSize)";
        r7 = 0;
        if (r2 <= 0) goto L_0x0036;
    L_0x002e:
        r1 = java.util.Arrays.copyOf(r1, r4);	 Catch:{ all -> 0x00a8 }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6);	 Catch:{ all -> 0x00a8 }
        goto L_0x0068;
    L_0x0036:
        r2 = r0.read();	 Catch:{ all -> 0x00a8 }
        r4 = -1;
        if (r2 != r4) goto L_0x003e;
    L_0x003d:
        goto L_0x0068;
    L_0x003e:
        r4 = new kotlin.io.ExposingBufferByteArrayOutputStream;	 Catch:{ all -> 0x00a8 }
        r8 = 8193; // 0x2001 float:1.1481E-41 double:4.048E-320;
        r4.<init>(r8);	 Catch:{ all -> 0x00a8 }
        r4.write(r2);	 Catch:{ all -> 0x00a8 }
        r2 = 2;
        kotlin.io.ByteStreamsKt.copyTo$default(r0, r4, r3, r2, r7);	 Catch:{ all -> 0x00a8 }
        r2 = r1.length;	 Catch:{ all -> 0x00a8 }
        r8 = r4.size();	 Catch:{ all -> 0x00a8 }
        r2 = r2 + r8;
        if (r2 < 0) goto L_0x006c;
    L_0x0054:
        r9 = r4.getBuffer();	 Catch:{ all -> 0x00a8 }
        r2 = java.util.Arrays.copyOf(r1, r2);	 Catch:{ all -> 0x00a8 }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r6);	 Catch:{ all -> 0x00a8 }
        r1 = r1.length;	 Catch:{ all -> 0x00a8 }
        r4 = r4.size();	 Catch:{ all -> 0x00a8 }
        r1 = kotlin.collections.ArraysKt___ArraysJvmKt.copyInto(r9, r2, r1, r3, r4);	 Catch:{ all -> 0x00a8 }
    L_0x0068:
        kotlin.io.CloseableKt.closeFinally(r0, r7);
        return r1;
    L_0x006c:
        r1 = new java.lang.OutOfMemoryError;	 Catch:{ all -> 0x00a8 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00a8 }
        r2.<init>();	 Catch:{ all -> 0x00a8 }
        r2.append(r5);	 Catch:{ all -> 0x00a8 }
        r2.append(r9);	 Catch:{ all -> 0x00a8 }
        r9 = " is too big to fit in memory.";
        r2.append(r9);	 Catch:{ all -> 0x00a8 }
        r9 = r2.toString();	 Catch:{ all -> 0x00a8 }
        r1.<init>(r9);	 Catch:{ all -> 0x00a8 }
        throw r1;	 Catch:{ all -> 0x00a8 }
    L_0x0086:
        r3 = new java.lang.OutOfMemoryError;	 Catch:{ all -> 0x00a8 }
        r4 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00a8 }
        r4.<init>();	 Catch:{ all -> 0x00a8 }
        r4.append(r5);	 Catch:{ all -> 0x00a8 }
        r4.append(r9);	 Catch:{ all -> 0x00a8 }
        r9 = " is too big (";
        r4.append(r9);	 Catch:{ all -> 0x00a8 }
        r4.append(r1);	 Catch:{ all -> 0x00a8 }
        r9 = " bytes) to fit in memory.";
        r4.append(r9);	 Catch:{ all -> 0x00a8 }
        r9 = r4.toString();	 Catch:{ all -> 0x00a8 }
        r3.<init>(r9);	 Catch:{ all -> 0x00a8 }
        throw r3;	 Catch:{ all -> 0x00a8 }
    L_0x00a8:
        r9 = move-exception;
        throw r9;	 Catch:{ all -> 0x00aa }
    L_0x00aa:
        r1 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r0, r9);
        goto L_0x00b0;
    L_0x00af:
        throw r1;
    L_0x00b0:
        goto L_0x00af;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.FilesKt__FileReadWriteKt.readBytes(java.io.File):byte[]");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void writeBytes(@org.jetbrains.annotations.NotNull java.io.File r1, @org.jetbrains.annotations.NotNull byte[] r2) {
        /*
        r0 = "$this$writeBytes";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0);
        r0 = "array";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0);
        r0 = new java.io.FileOutputStream;
        r0.<init>(r1);
        r0.write(r2);	 Catch:{ all -> 0x0019 }
        r1 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0019 }
        r1 = 0;
        kotlin.io.CloseableKt.closeFinally(r0, r1);
        return;
    L_0x0019:
        r1 = move-exception;
        throw r1;	 Catch:{ all -> 0x001b }
    L_0x001b:
        r2 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r0, r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.FilesKt__FileReadWriteKt.writeBytes(java.io.File, byte[]):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void appendBytes(@org.jetbrains.annotations.NotNull java.io.File r2, @org.jetbrains.annotations.NotNull byte[] r3) {
        /*
        r0 = "$this$appendBytes";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0);
        r0 = "array";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0);
        r0 = new java.io.FileOutputStream;
        r1 = 1;
        r0.<init>(r2, r1);
        r0.write(r3);	 Catch:{ all -> 0x001a }
        r2 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x001a }
        r2 = 0;
        kotlin.io.CloseableKt.closeFinally(r0, r2);
        return;
    L_0x001a:
        r2 = move-exception;
        throw r2;	 Catch:{ all -> 0x001c }
    L_0x001c:
        r3 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r0, r2);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.FilesKt__FileReadWriteKt.appendBytes(java.io.File, byte[]):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String readText(@org.jetbrains.annotations.NotNull java.io.File r1, @org.jetbrains.annotations.NotNull java.nio.charset.Charset r2) {
        /*
        r0 = "$this$readText";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0);
        r0 = "charset";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0);
        r0 = new java.io.FileInputStream;
        r0.<init>(r1);
        r1 = new java.io.InputStreamReader;
        r1.<init>(r0, r2);
        r2 = kotlin.io.TextStreamsKt.readText(r1);	 Catch:{ all -> 0x001d }
        r0 = 0;
        kotlin.io.CloseableKt.closeFinally(r1, r0);
        return r2;
    L_0x001d:
        r2 = move-exception;
        throw r2;	 Catch:{ all -> 0x001f }
    L_0x001f:
        r0 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r1, r2);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.FilesKt__FileReadWriteKt.readText(java.io.File, java.nio.charset.Charset):java.lang.String");
    }

    public static /* synthetic */ String readText$default(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return readText(file, charset);
    }

    public static final void writeText(@NotNull File file, @NotNull String str, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(file, "$this$writeText");
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(charset, "charset");
        str = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(str, "(this as java.lang.String).getBytes(charset)");
        writeBytes(file, str);
    }

    public static /* synthetic */ void writeText$default(File file, String str, Charset charset, int i, Object obj) {
        if ((i & 2) != 0) {
            charset = Charsets.UTF_8;
        }
        writeText(file, str, charset);
    }

    public static final void appendText(@NotNull File file, @NotNull String str, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(file, "$this$appendText");
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(charset, "charset");
        str = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(str, "(this as java.lang.String).getBytes(charset)");
        appendBytes(file, str);
    }

    public static /* synthetic */ void appendText$default(File file, String str, Charset charset, int i, Object obj) {
        if ((i & 2) != 0) {
            charset = Charsets.UTF_8;
        }
        appendText(file, str, charset);
    }

    public static final void forEachBlock(@NotNull File file, @NotNull Function2<? super byte[], ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(file, "$this$forEachBlock");
        Intrinsics.checkNotNullParameter(function2, "action");
        forEachBlock(file, 4096, function2);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void forEachBlock(@org.jetbrains.annotations.NotNull java.io.File r1, int r2, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super byte[], ? super java.lang.Integer, kotlin.Unit> r3) {
        /*
        r0 = "$this$forEachBlock";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0);
        r0 = "action";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0);
        r0 = 512; // 0x200 float:7.175E-43 double:2.53E-321;
        r2 = kotlin.ranges.RangesKt___RangesKt.coerceAtLeast(r2, r0);
        r2 = new byte[r2];
        r0 = new java.io.FileInputStream;
        r0.<init>(r1);
    L_0x0017:
        r1 = r0.read(r2);	 Catch:{ all -> 0x002c }
        if (r1 > 0) goto L_0x0024;
    L_0x001d:
        r1 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x002c }
        r1 = 0;
        kotlin.io.CloseableKt.closeFinally(r0, r1);
        return;
    L_0x0024:
        r1 = java.lang.Integer.valueOf(r1);	 Catch:{ all -> 0x002c }
        r3.invoke(r2, r1);	 Catch:{ all -> 0x002c }
        goto L_0x0017;
    L_0x002c:
        r1 = move-exception;
        throw r1;	 Catch:{ all -> 0x002e }
    L_0x002e:
        r2 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r0, r1);
        goto L_0x0034;
    L_0x0033:
        throw r2;
    L_0x0034:
        goto L_0x0033;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.FilesKt__FileReadWriteKt.forEachBlock(java.io.File, int, kotlin.jvm.functions.Function2):void");
    }

    public static /* synthetic */ void forEachLine$default(File file, Charset charset, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        forEachLine(file, charset, function1);
    }

    public static final void forEachLine(@NotNull File file, @NotNull Charset charset, @NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(file, "$this$forEachLine");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Intrinsics.checkNotNullParameter(function1, "action");
        TextStreamsKt.forEachLine(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)), function1);
    }

    @InlineOnly
    private static final FileInputStream inputStream(File file) {
        return new FileInputStream(file);
    }

    @InlineOnly
    private static final FileOutputStream outputStream(File file) {
        return new FileOutputStream(file);
    }

    public static /* synthetic */ List readLines$default(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return readLines(file, charset);
    }

    @NotNull
    public static List<String> readLines(@NotNull File file, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(file, "$this$readLines");
        Intrinsics.checkNotNullParameter(charset, "charset");
        List arrayList = new ArrayList();
        forEachLine(file, charset, new FilesKt__FileReadWriteKt$readLines$1(arrayList));
        return arrayList;
    }

    public static /* synthetic */ java.lang.Object useLines$default(java.io.File r1, java.nio.charset.Charset r2, kotlin.jvm.functions.Function1 r3, int r4, java.lang.Object r5) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r5 = 1;
        r4 = r4 & r5;
        if (r4 == 0) goto L_0x0006;
    L_0x0004:
        r2 = kotlin.text.Charsets.UTF_8;
    L_0x0006:
        r4 = "$this$useLines";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4);
        r4 = "charset";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r4);
        r4 = "block";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r4);
        r4 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r0 = new java.io.FileInputStream;
        r0.<init>(r1);
        r1 = new java.io.InputStreamReader;
        r1.<init>(r0, r2);
        r2 = r1 instanceof java.io.BufferedReader;
        if (r2 == 0) goto L_0x0028;
    L_0x0025:
        r1 = (java.io.BufferedReader) r1;
        goto L_0x002e;
    L_0x0028:
        r2 = new java.io.BufferedReader;
        r2.<init>(r1, r4);
        r1 = r2;
    L_0x002e:
        r2 = 0;
        r4 = 0;
        r0 = kotlin.io.TextStreamsKt.lineSequence(r1);	 Catch:{ all -> 0x004c }
        r3 = r3.invoke(r0);	 Catch:{ all -> 0x004c }
        kotlin.jvm.internal.InlineMarker.finallyStart(r5);
        r4 = kotlin.internal.PlatformImplementationsKt.apiVersionIsAtLeast(r5, r5, r4);
        if (r4 == 0) goto L_0x0045;
    L_0x0041:
        kotlin.io.CloseableKt.closeFinally(r1, r2);
        goto L_0x0048;
    L_0x0045:
        r1.close();
    L_0x0048:
        kotlin.jvm.internal.InlineMarker.finallyEnd(r5);
        return r3;
    L_0x004c:
        r2 = move-exception;
        throw r2;	 Catch:{ all -> 0x004e }
    L_0x004e:
        r3 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r5);
        r4 = kotlin.internal.PlatformImplementationsKt.apiVersionIsAtLeast(r5, r5, r4);
        if (r4 != 0) goto L_0x005c;
    L_0x0058:
        r1.close();	 Catch:{ all -> 0x005f }
        goto L_0x005f;
    L_0x005c:
        kotlin.io.CloseableKt.closeFinally(r1, r2);
    L_0x005f:
        kotlin.jvm.internal.InlineMarker.finallyEnd(r5);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.FilesKt__FileReadWriteKt.useLines$default(java.io.File, java.nio.charset.Charset, kotlin.jvm.functions.Function1, int, java.lang.Object):java.lang.Object");
    }

    public static final <T> T useLines(@org.jetbrains.annotations.NotNull java.io.File r3, @org.jetbrains.annotations.NotNull java.nio.charset.Charset r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.sequences.Sequence<java.lang.String>, ? extends T> r5) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "$this$useLines";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0);
        r0 = "charset";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0);
        r0 = "block";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0);
        r0 = new java.io.FileInputStream;
        r0.<init>(r3);
        r3 = new java.io.InputStreamReader;
        r3.<init>(r0, r4);
        r4 = r3 instanceof java.io.BufferedReader;
        if (r4 == 0) goto L_0x0020;
    L_0x001d:
        r3 = (java.io.BufferedReader) r3;
        goto L_0x0028;
    L_0x0020:
        r4 = new java.io.BufferedReader;
        r0 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r4.<init>(r3, r0);
        r3 = r4;
    L_0x0028:
        r4 = 0;
        r0 = 0;
        r1 = 1;
        r2 = kotlin.io.TextStreamsKt.lineSequence(r3);	 Catch:{ all -> 0x0047 }
        r5 = r5.invoke(r2);	 Catch:{ all -> 0x0047 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        r0 = kotlin.internal.PlatformImplementationsKt.apiVersionIsAtLeast(r1, r1, r0);
        if (r0 == 0) goto L_0x0040;
    L_0x003c:
        kotlin.io.CloseableKt.closeFinally(r3, r4);
        goto L_0x0043;
    L_0x0040:
        r3.close();
    L_0x0043:
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        return r5;
    L_0x0047:
        r4 = move-exception;
        throw r4;	 Catch:{ all -> 0x0049 }
    L_0x0049:
        r5 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        r0 = kotlin.internal.PlatformImplementationsKt.apiVersionIsAtLeast(r1, r1, r0);
        if (r0 != 0) goto L_0x0057;
    L_0x0053:
        r3.close();	 Catch:{ all -> 0x005a }
        goto L_0x005a;
    L_0x0057:
        kotlin.io.CloseableKt.closeFinally(r3, r4);
    L_0x005a:
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.FilesKt__FileReadWriteKt.useLines(java.io.File, java.nio.charset.Charset, kotlin.jvm.functions.Function1):T");
    }
}
