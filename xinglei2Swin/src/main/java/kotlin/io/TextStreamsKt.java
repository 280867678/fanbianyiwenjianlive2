package kotlin.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\b\u001a\u0017\u0010\u0000\u001a\u00020\u0005*\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\b\u001a\u001c\u0010\u0007\u001a\u00020\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u001e\u0010\n\u001a\u00020\u000b*\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\r\u001a\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010*\u00020\u0001\u001a\n\u0010\u0011\u001a\u00020\u0012*\u00020\u0013\u001a\u0010\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015*\u00020\u0002\u001a\n\u0010\u0016\u001a\u00020\u000e*\u00020\u0002\u001a\u0017\u0010\u0016\u001a\u00020\u000e*\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\b\u001a\r\u0010\u0019\u001a\u00020\u001a*\u00020\u000eH\b\u001a8\u0010\u001b\u001a\u0002H\u001c\"\u0004\b\u0000\u0010\u001c*\u00020\u00022\u0018\u0010\u001d\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0010\u0012\u0004\u0012\u0002H\u001c0\rH\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\u0010\u001f\u0002\u000f\n\u0006\b\u0011(\u001e0\u0001\n\u0005\b20\u0001¨\u0006 "}, d2 = {"buffered", "Ljava/io/BufferedReader;", "Ljava/io/Reader;", "bufferSize", "", "Ljava/io/BufferedWriter;", "Ljava/io/Writer;", "copyTo", "", "out", "forEachLine", "", "action", "Lkotlin/Function1;", "", "lineSequence", "Lkotlin/sequences/Sequence;", "readBytes", "", "Ljava/net/URL;", "readLines", "", "readText", "charset", "Ljava/nio/charset/Charset;", "reader", "Ljava/io/StringReader;", "useLines", "T", "block", "Requires newer compiler version to be inlined correctly.", "(Ljava/io/Reader;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "kotlin-stdlib"}, k = 2, mv = {1, 4, 0})
@JvmName(name = "TextStreamsKt")
public final class TextStreamsKt {
    @InlineOnly
    private static final BufferedReader buffered(Reader reader, int i) {
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, i);
    }

    static /* synthetic */ BufferedReader buffered$default(Reader reader, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        return (reader instanceof BufferedReader) != 0 ? (BufferedReader) reader : new BufferedReader(reader, i);
    }

    @InlineOnly
    private static final BufferedWriter buffered(Writer writer, int i) {
        return writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer, i);
    }

    static /* synthetic */ BufferedWriter buffered$default(Writer writer, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        return (writer instanceof BufferedWriter) != 0 ? (BufferedWriter) writer : new BufferedWriter(writer, i);
    }

    @NotNull
    public static final List<String> readLines(@NotNull Reader reader) {
        Intrinsics.checkNotNullParameter(reader, "$this$readLines");
        List arrayList = new ArrayList();
        forEachLine(reader, new TextStreamsKt$readLines$1(arrayList));
        return arrayList;
    }

    public static final <T> T useLines(@org.jetbrains.annotations.NotNull java.io.Reader r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.sequences.Sequence<java.lang.String>, ? extends T> r5) {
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
        r0 = "$this$useLines";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0);
        r0 = "block";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0);
        r0 = r4 instanceof java.io.BufferedReader;
        if (r0 == 0) goto L_0x0011;
    L_0x000e:
        r4 = (java.io.BufferedReader) r4;
        goto L_0x0019;
    L_0x0011:
        r0 = new java.io.BufferedReader;
        r1 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r0.<init>(r4, r1);
        r4 = r0;
    L_0x0019:
        r0 = 0;
        r1 = 0;
        r2 = 1;
        r3 = lineSequence(r4);	 Catch:{ all -> 0x0038 }
        r5 = r5.invoke(r3);	 Catch:{ all -> 0x0038 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r2);
        r1 = kotlin.internal.PlatformImplementationsKt.apiVersionIsAtLeast(r2, r2, r1);
        if (r1 == 0) goto L_0x0031;
    L_0x002d:
        kotlin.io.CloseableKt.closeFinally(r4, r0);
        goto L_0x0034;
    L_0x0031:
        r4.close();
    L_0x0034:
        kotlin.jvm.internal.InlineMarker.finallyEnd(r2);
        return r5;
    L_0x0038:
        r5 = move-exception;
        throw r5;	 Catch:{ all -> 0x003a }
    L_0x003a:
        r0 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r2);
        r1 = kotlin.internal.PlatformImplementationsKt.apiVersionIsAtLeast(r2, r2, r1);
        if (r1 != 0) goto L_0x0048;
    L_0x0044:
        r4.close();	 Catch:{ all -> 0x004b }
        goto L_0x004b;
    L_0x0048:
        kotlin.io.CloseableKt.closeFinally(r4, r5);
    L_0x004b:
        kotlin.jvm.internal.InlineMarker.finallyEnd(r2);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.TextStreamsKt.useLines(java.io.Reader, kotlin.jvm.functions.Function1):T");
    }

    @InlineOnly
    private static final StringReader reader(String str) {
        return new StringReader(str);
    }

    @NotNull
    public static final Sequence<String> lineSequence(@NotNull BufferedReader bufferedReader) {
        Intrinsics.checkNotNullParameter(bufferedReader, "$this$lineSequence");
        return SequencesKt.constrainOnce(new LinesSequence(bufferedReader));
    }

    @NotNull
    public static final String readText(@NotNull Reader reader) {
        Intrinsics.checkNotNullParameter(reader, "$this$readText");
        Writer stringWriter = new StringWriter();
        copyTo$default(reader, stringWriter, 0, 2, null);
        reader = stringWriter.toString();
        Intrinsics.checkNotNullExpressionValue(reader, "buffer.toString()");
        return reader;
    }

    public static /* synthetic */ long copyTo$default(Reader reader, Writer writer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        return copyTo(reader, writer, i);
    }

    public static final long copyTo(@NotNull Reader reader, @NotNull Writer writer, int i) {
        Intrinsics.checkNotNullParameter(reader, "$this$copyTo");
        Intrinsics.checkNotNullParameter(writer, "out");
        i = new char[i];
        int read = reader.read(i);
        long j = 0;
        while (read >= 0) {
            writer.write(i, 0, read);
            j += (long) read;
            read = reader.read(i);
        }
        return j;
    }

    @InlineOnly
    private static final String readText(URL url, Charset charset) {
        return new String(readBytes(url), charset);
    }

    static /* synthetic */ String readText$default(URL url, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return new String(readBytes(url), charset);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public static final byte[] readBytes(@org.jetbrains.annotations.NotNull java.net.URL r2) {
        /*
        r0 = "$this$readBytes";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0);
        r2 = r2.openStream();
        r0 = "it";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0);	 Catch:{ all -> 0x0017 }
        r0 = kotlin.io.ByteStreamsKt.readBytes(r2);	 Catch:{ all -> 0x0017 }
        r1 = 0;
        kotlin.io.CloseableKt.closeFinally(r2, r1);
        return r0;
    L_0x0017:
        r0 = move-exception;
        throw r0;	 Catch:{ all -> 0x0019 }
    L_0x0019:
        r1 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r2, r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.TextStreamsKt.readBytes(java.net.URL):byte[]");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void forEachLine(@org.jetbrains.annotations.NotNull java.io.Reader r3, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r4) {
        /*
        r0 = "$this$forEachLine";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0);
        r0 = "action";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0);
        r0 = r3 instanceof java.io.BufferedReader;
        if (r0 == 0) goto L_0x0011;
    L_0x000e:
        r3 = (java.io.BufferedReader) r3;
        goto L_0x0019;
    L_0x0011:
        r0 = new java.io.BufferedReader;
        r1 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r0.<init>(r3, r1);
        r3 = r0;
    L_0x0019:
        r0 = 0;
        r1 = lineSequence(r3);	 Catch:{ all -> 0x0036 }
        r1 = r1.iterator();	 Catch:{ all -> 0x0036 }
    L_0x0022:
        r2 = r1.hasNext();	 Catch:{ all -> 0x0036 }
        if (r2 == 0) goto L_0x0030;
    L_0x0028:
        r2 = r1.next();	 Catch:{ all -> 0x0036 }
        r4.invoke(r2);	 Catch:{ all -> 0x0036 }
        goto L_0x0022;
    L_0x0030:
        r4 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0036 }
        kotlin.io.CloseableKt.closeFinally(r3, r0);
        return;
    L_0x0036:
        r4 = move-exception;
        throw r4;	 Catch:{ all -> 0x0038 }
    L_0x0038:
        r0 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r3, r4);
        goto L_0x003e;
    L_0x003d:
        throw r0;
    L_0x003e:
        goto L_0x003d;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.TextStreamsKt.forEachLine(java.io.Reader, kotlin.jvm.functions.Function1):void");
    }
}
