package kotlin.p507io;

import android.support.p014f.C0460a;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.internal.AbstractC19477f;
import kotlin.internal.C19484l;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19560ab;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.sequences.AbstractC19710m;
import kotlin.sequences.C19713p;
import kotlin.text.C19753d;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u0017\u0010\u0000\u001a\u00020\u0005*\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u001c\u0010\u0007\u001a\u00020\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u001e\u0010\n\u001a\u00020\u000b*\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\r\u001a\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010*\u00020\u0001\u001a\n\u0010\u0011\u001a\u00020\u0012*\u00020\u0013\u001a\u0010\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015*\u00020\u0002\u001a\n\u0010\u0016\u001a\u00020\u000e*\u00020\u0002\u001a\u0017\u0010\u0016\u001a\u00020\u000e*\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0087\b\u001a\r\u0010\u0019\u001a\u00020\u001a*\u00020\u000eH\u0087\b\u001a5\u0010\u001b\u001a\u0002H\u001c\"\u0004\b\u0000\u0010\u001c*\u00020\u00022\u0018\u0010\u001d\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0010\u0012\u0004\u0012\u0002H\u001c0\rH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u001f\u0082\u0002\b\n\u0006\b\u0011(\u001e0\u0001¨\u0006 "}, m10020e = {"buffered", "Ljava/io/BufferedReader;", "Ljava/io/Reader;", "bufferSize", "", "Ljava/io/BufferedWriter;", "Ljava/io/Writer;", "copyTo", "", "out", "forEachLine", "", "action", "Lkotlin/Function1;", "", "lineSequence", "Lkotlin/sequences/Sequence;", "readBytes", "", "Ljava/net/URL;", "readLines", "", "readText", "charset", "Ljava/nio/charset/Charset;", "reader", "Ljava/io/StringReader;", "useLines", C0460a.f1912er, "block", "Requires newer compiler version to be inlined correctly.", "(Ljava/io/Reader;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "kotlin-stdlib"})
@AbstractC19544e(m10785a = "TextStreamsKt")
/* renamed from: kotlin.io.p */
/* loaded from: classes.dex */
public final class C19512p {
    @AbstractC19477f
    /* renamed from: a */
    private static final BufferedReader m10812a(@AbstractC21186d Reader reader, int i) {
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, i);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final BufferedWriter m10807a(@AbstractC21186d Writer writer, int i) {
        return writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer, i);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final List<String> m10813a(@AbstractC21186d Reader readLines) {
        C19563ae.m10736f(readLines, "$this$readLines");
        ArrayList arrayList = new ArrayList();
        m10808a(readLines, new TextStreamsKt$readLines$1(arrayList));
        return arrayList;
    }

    /* renamed from: b */
    public static final <T> T m10800b(@AbstractC21186d Reader useLines, @AbstractC21186d AbstractC19518b<? super AbstractC19710m<String>, ? extends T> block) {
        C19563ae.m10736f(useLines, "$this$useLines");
        C19563ae.m10736f(block, "block");
        BufferedReader bufferedReader = useLines instanceof BufferedReader ? (BufferedReader) useLines : new BufferedReader(useLines, 8192);
        Throwable th = null;
        try {
            T invoke = block.invoke(m10814a(bufferedReader));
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

    @AbstractC19477f
    /* renamed from: a */
    private static final StringReader m10805a(@AbstractC21186d String str) {
        return new StringReader(str);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final AbstractC19710m<String> m10814a(@AbstractC21186d BufferedReader lineSequence) {
        C19563ae.m10736f(lineSequence, "$this$lineSequence");
        return C19713p.m10201d(new C19509n(lineSequence));
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final String m10801b(@AbstractC21186d Reader readText) {
        C19563ae.m10736f(readText, "$this$readText");
        StringWriter stringWriter = new StringWriter();
        m10809a(readText, stringWriter, 0, 2, null);
        String stringWriter2 = stringWriter.toString();
        C19563ae.m10749b(stringWriter2, "buffer.toString()");
        return stringWriter2;
    }

    /* renamed from: a */
    public static /* synthetic */ long m10809a(Reader reader, Writer writer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        return m10810a(reader, writer, i);
    }

    /* renamed from: a */
    public static final long m10810a(@AbstractC21186d Reader copyTo, @AbstractC21186d Writer out, int i) {
        C19563ae.m10736f(copyTo, "$this$copyTo");
        C19563ae.m10736f(out, "out");
        char[] cArr = new char[i];
        int read = copyTo.read(cArr);
        long j = 0;
        while (read >= 0) {
            out.write(cArr, 0, read);
            j += read;
            read = copyTo.read(cArr);
        }
        return j;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final String m10803a(@AbstractC21186d URL url, Charset charset) {
        return new String(m10804a(url), charset);
    }

    /* renamed from: a */
    static /* synthetic */ String m10802a(URL url, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C19753d.f60377a;
        }
        return new String(m10804a(url), charset);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final byte[] m10804a(@AbstractC21186d URL readBytes) {
        C19563ae.m10736f(readBytes, "$this$readBytes");
        th = null;
        try {
            InputStream it2 = readBytes.openStream();
            C19563ae.m10749b(it2, "it");
            return C19489a.m10968a(it2);
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ BufferedReader m10811a(Reader reader, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, i);
    }

    /* renamed from: a */
    static /* synthetic */ BufferedWriter m10806a(Writer writer, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        return writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer, i);
    }

    /* renamed from: a */
    public static final void m10808a(@AbstractC21186d Reader forEachLine, @AbstractC21186d AbstractC19518b<? super String, C19193bi> action) {
        C19563ae.m10736f(forEachLine, "$this$forEachLine");
        C19563ae.m10736f(action, "action");
        th = null;
        try {
            Iterator<String> a = m10814a(forEachLine instanceof BufferedReader ? (BufferedReader) forEachLine : new BufferedReader(forEachLine, 8192)).mo9448a();
            while (a.hasNext()) {
                action.invoke(a.next());
            }
            C19193bi biVar = C19193bi.f59810a;
        } finally {
            try {
            } finally {
            }
        }
    }
}
