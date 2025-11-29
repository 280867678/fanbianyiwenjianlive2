package kotlin.p507io;

import android.support.p014f.C0460a;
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
import java.util.Arrays;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.internal.AbstractC19477f;
import kotlin.internal.C19484l;
import kotlin.jvm.internal.C19560ab;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.jvm.p509a.AbstractC19529m;
import kotlin.p505i.C19455o;
import kotlin.sequences.AbstractC19710m;
import kotlin.text.C19753d;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000z\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001c\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t\u001a!\u0010\n\u001a\u00020\u000b*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rH\u0087\b\u001a!\u0010\u000e\u001a\u00020\u000f*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rH\u0087\b\u001aB\u0010\u0010\u001a\u00020\u0001*\u00020\u000226\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00010\u0012\u001aJ\u0010\u0010\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\r26\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00010\u0012\u001a7\u0010\u0018\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\t2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00010\u0019\u001a\r\u0010\u001b\u001a\u00020\u001c*\u00020\u0002H\u0087\b\u001a\r\u0010\u001d\u001a\u00020\u001e*\u00020\u0002H\u0087\b\u001a\u0017\u0010\u001f\u001a\u00020 *\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\tH\u0087\b\u001a\n\u0010!\u001a\u00020\u0004*\u00020\u0002\u001a\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070#*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\t\u001a\u0014\u0010$\u001a\u00020\u0007*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\t\u001a\u0017\u0010%\u001a\u00020&*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\tH\u0087\b\u001a?\u0010'\u001a\u0002H(\"\u0004\b\u0000\u0010(*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\t2\u0018\u0010)\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070*\u0012\u0004\u0012\u0002H(0\u0019H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010,\u001a\u0012\u0010-\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001c\u0010.\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t\u001a\u0017\u0010/\u001a\u000200*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\tH\u0087\b\u0082\u0002\b\n\u0006\b\u0011(+0\u0001¨\u00061"}, m10020e = {"appendBytes", "", "Ljava/io/File;", "array", "", "appendText", "text", "", "charset", "Ljava/nio/charset/Charset;", "bufferedReader", "Ljava/io/BufferedReader;", "bufferSize", "", "bufferedWriter", "Ljava/io/BufferedWriter;", "forEachBlock", "action", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "buffer", "bytesRead", "blockSize", "forEachLine", "Lkotlin/Function1;", "line", "inputStream", "Ljava/io/FileInputStream;", "outputStream", "Ljava/io/FileOutputStream;", "printWriter", "Ljava/io/PrintWriter;", "readBytes", "readLines", "", "readText", "reader", "Ljava/io/InputStreamReader;", "useLines", C0460a.f1912er, "block", "Lkotlin/sequences/Sequence;", "Requires newer compiler version to be inlined correctly.", "(Ljava/io/File;Ljava/nio/charset/Charset;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "writeBytes", "writeText", "writer", "Ljava/io/OutputStreamWriter;", "kotlin-stdlib"}, m10019f = "kotlin/io/FilesKt", m10017h = 1)
/* renamed from: kotlin.io.k */
/* loaded from: classes.dex */
public class C19506k extends C19505j {
    /* renamed from: a */
    static /* synthetic */ InputStreamReader m10872a(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C19753d.f60377a;
        }
        return new InputStreamReader(new FileInputStream(file), charset);
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final InputStreamReader m10858c(@AbstractC21186d File file, Charset charset) {
        return new InputStreamReader(new FileInputStream(file), charset);
    }

    /* renamed from: a */
    static /* synthetic */ BufferedReader m10873a(File file, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charset = C19753d.f60377a;
        }
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        return inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, i);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final BufferedReader m10874a(@AbstractC21186d File file, Charset charset, int i) {
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        return inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, i);
    }

    /* renamed from: b */
    static /* synthetic */ OutputStreamWriter m10862b(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C19753d.f60377a;
        }
        return new OutputStreamWriter(new FileOutputStream(file), charset);
    }

    @AbstractC19477f
    /* renamed from: d */
    private static final OutputStreamWriter m10856d(@AbstractC21186d File file, Charset charset) {
        return new OutputStreamWriter(new FileOutputStream(file), charset);
    }

    /* renamed from: b */
    static /* synthetic */ BufferedWriter m10863b(File file, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charset = C19753d.f60377a;
        }
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), charset);
        return outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, i);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final BufferedWriter m10864b(@AbstractC21186d File file, Charset charset, int i) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), charset);
        return outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, i);
    }

    /* renamed from: c */
    static /* synthetic */ PrintWriter m10857c(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C19753d.f60377a;
        }
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), charset);
        return new PrintWriter(outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192));
    }

    @AbstractC19477f
    /* renamed from: e */
    private static final PrintWriter m10853e(@AbstractC21186d File file, Charset charset) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), charset);
        return new PrintWriter(outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192));
    }

    @AbstractC21186d
    /* renamed from: e */
    public static final byte[] m10854e(@AbstractC21186d File readBytes) {
        C19563ae.m10736f(readBytes, "$this$readBytes");
        th = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(readBytes);
            int i = 0;
            long length = readBytes.length();
            if (length <= Integer.MAX_VALUE) {
                int i2 = (int) length;
                byte[] bArr = new byte[i2];
                while (i2 > 0) {
                    int read = fileInputStream.read(bArr, i, i2);
                    if (read < 0) {
                        break;
                    }
                    i2 -= read;
                    i += read;
                }
                if (i2 != 0) {
                    bArr = Arrays.copyOf(bArr, i);
                    C19563ae.m10749b(bArr, "java.util.Arrays.copyOf(this, newSize)");
                }
                return bArr;
            }
            throw new OutOfMemoryError("File " + readBytes + " is too big (" + length + " bytes) to fit in memory.");
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: a */
    public static final void m10868a(@AbstractC21186d File writeBytes, @AbstractC21186d byte[] array) {
        C19563ae.m10736f(writeBytes, "$this$writeBytes");
        C19563ae.m10736f(array, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(writeBytes);
        th = null;
        try {
            fileOutputStream.write(array);
            C19193bi biVar = C19193bi.f59810a;
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: b */
    public static final void m10859b(@AbstractC21186d File appendBytes, @AbstractC21186d byte[] array) {
        C19563ae.m10736f(appendBytes, "$this$appendBytes");
        C19563ae.m10736f(array, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(appendBytes, true);
        th = null;
        try {
            fileOutputStream.write(array);
            C19193bi biVar = C19193bi.f59810a;
        } finally {
            try {
            } finally {
            }
        }
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m10875a(@AbstractC21186d File readText, @AbstractC21186d Charset charset) {
        C19563ae.m10736f(readText, "$this$readText");
        C19563ae.m10736f(charset, "charset");
        return new String(C19504i.m10854e(readText), charset);
    }

    /* renamed from: d */
    public static /* synthetic */ String m10855d(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C19753d.f60377a;
        }
        return C19504i.m10875a(file, charset);
    }

    /* renamed from: a */
    public static final void m10877a(@AbstractC21186d File writeText, @AbstractC21186d String text, @AbstractC21186d Charset charset) {
        C19563ae.m10736f(writeText, "$this$writeText");
        C19563ae.m10736f(text, "text");
        C19563ae.m10736f(charset, "charset");
        byte[] bytes = text.getBytes(charset);
        C19563ae.m10749b(bytes, "(this as java.lang.String).getBytes(charset)");
        C19504i.m10868a(writeText, bytes);
    }

    /* renamed from: a */
    public static /* synthetic */ void m10876a(File file, String str, Charset charset, int i, Object obj) {
        if ((i & 2) != 0) {
            charset = C19753d.f60377a;
        }
        C19504i.m10877a(file, str, charset);
    }

    /* renamed from: b */
    public static final void m10867b(@AbstractC21186d File appendText, @AbstractC21186d String text, @AbstractC21186d Charset charset) {
        C19563ae.m10736f(appendText, "$this$appendText");
        C19563ae.m10736f(text, "text");
        C19563ae.m10736f(charset, "charset");
        byte[] bytes = text.getBytes(charset);
        C19563ae.m10749b(bytes, "(this as java.lang.String).getBytes(charset)");
        C19504i.m10859b(appendText, bytes);
    }

    /* renamed from: b */
    public static /* synthetic */ void m10866b(File file, String str, Charset charset, int i, Object obj) {
        if ((i & 2) != 0) {
            charset = C19753d.f60377a;
        }
        C19504i.m10867b(file, str, charset);
    }

    /* renamed from: a */
    public static final void m10869a(@AbstractC21186d File forEachBlock, @AbstractC21186d AbstractC19529m<? super byte[], ? super Integer, C19193bi> action) {
        C19563ae.m10736f(forEachBlock, "$this$forEachBlock");
        C19563ae.m10736f(action, "action");
        C19504i.m10878a(forEachBlock, 4096, action);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [byte[], java.lang.Object] */
    /* renamed from: a */
    public static final void m10878a(@AbstractC21186d File forEachBlock, int i, @AbstractC21186d AbstractC19529m<? super byte[], ? super Integer, C19193bi> action) {
        C19563ae.m10736f(forEachBlock, "$this$forEachBlock");
        C19563ae.m10736f(action, "action");
        ?? r4 = new byte[C19455o.m11083c(i, 512)];
        FileInputStream fileInputStream = new FileInputStream(forEachBlock);
        th = null;
        try {
            FileInputStream fileInputStream2 = fileInputStream;
            while (true) {
                int read = fileInputStream2.read(r4);
                if (read <= 0) {
                    C19193bi biVar = C19193bi.f59810a;
                    return;
                }
                action.invoke(r4, Integer.valueOf(read));
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m10870a(File file, Charset charset, AbstractC19518b bVar, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C19753d.f60377a;
        }
        C19504i.m10871a(file, charset, bVar);
    }

    /* renamed from: a */
    public static final void m10871a(@AbstractC21186d File forEachLine, @AbstractC21186d Charset charset, @AbstractC21186d AbstractC19518b<? super String, C19193bi> action) {
        C19563ae.m10736f(forEachLine, "$this$forEachLine");
        C19563ae.m10736f(charset, "charset");
        C19563ae.m10736f(action, "action");
        C19512p.m10808a(new BufferedReader(new InputStreamReader(new FileInputStream(forEachLine), charset)), action);
    }

    @AbstractC19477f
    /* renamed from: f */
    private static final FileInputStream m10851f(@AbstractC21186d File file) {
        return new FileInputStream(file);
    }

    @AbstractC19477f
    /* renamed from: g */
    private static final FileOutputStream m10850g(@AbstractC21186d File file) {
        return new FileOutputStream(file);
    }

    /* renamed from: e */
    public static /* synthetic */ List m10852e(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C19753d.f60377a;
        }
        return C19504i.m10865b(file, charset);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final List<String> m10865b(@AbstractC21186d File readLines, @AbstractC21186d Charset charset) {
        C19563ae.m10736f(readLines, "$this$readLines");
        C19563ae.m10736f(charset, "charset");
        ArrayList arrayList = new ArrayList();
        C19504i.m10871a(readLines, charset, new FilesKt__FileReadWriteKt$readLines$1(arrayList));
        return arrayList;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m10860b(File useLines, Charset charset, AbstractC19518b block, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C19753d.f60377a;
        }
        C19563ae.m10736f(useLines, "$this$useLines");
        C19563ae.m10736f(charset, "charset");
        C19563ae.m10736f(block, "block");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(useLines), charset);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        Throwable th = null;
        try {
            Object invoke = block.invoke(C19512p.m10814a(bufferedReader));
            C19560ab.m10775b(1);
            if (C19484l.m10986a(1, 1, 0)) {
                C19491b.m10940a(bufferedReader, th);
            } else {
                bufferedReader.close();
            }
            C19560ab.m10774c(1);
            return invoke;
        } finally {
            try {
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public static final <T> T m10861b(@AbstractC21186d File useLines, @AbstractC21186d Charset charset, @AbstractC21186d AbstractC19518b<? super AbstractC19710m<String>, ? extends T> block) {
        C19563ae.m10736f(useLines, "$this$useLines");
        C19563ae.m10736f(charset, "charset");
        C19563ae.m10736f(block, "block");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(useLines), charset);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        Throwable th = null;
        try {
            T invoke = block.invoke(C19512p.m10814a(bufferedReader));
            C19560ab.m10775b(1);
            if (C19484l.m10986a(1, 1, 0)) {
                C19491b.m10940a(bufferedReader, th);
            } else {
                bufferedReader.close();
            }
            C19560ab.m10774c(1);
            return invoke;
        } finally {
            try {
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
