package kotlin.p507io;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.NoSuchElementException;
import kotlin.AbstractC19146af;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19199c;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.collections.AbstractC19307s;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import kotlin.text.C19753d;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0017\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u0017\u0010\u0000\u001a\u00020\u0005*\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u0017\u0010\u0007\u001a\u00020\b*\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\nH\u0087\b\u001a\u0017\u0010\u000b\u001a\u00020\f*\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\nH\u0087\b\u001a\u0017\u0010\r\u001a\u00020\u000e*\u00020\u000f2\b\b\u0002\u0010\t\u001a\u00020\nH\u0087\b\u001a\u001c\u0010\u0010\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\r\u0010\u0013\u001a\u00020\u000e*\u00020\u0014H\u0087\b\u001a\u001d\u0010\u0013\u001a\u00020\u000e*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0087\b\u001a\r\u0010\u0017\u001a\u00020\u0018*\u00020\u0001H\u0086\u0002\u001a\f\u0010\u0019\u001a\u00020\u0014*\u00020\u0002H\u0007\u001a\u0016\u0010\u0019\u001a\u00020\u0014*\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u0004H\u0007\u001a\u0017\u0010\u001b\u001a\u00020\u001c*\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\nH\u0087\b\u001a\u0017\u0010\u001d\u001a\u00020\u001e*\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\nH\u0087\b¨\u0006\u001f"}, m10020e = {"buffered", "Ljava/io/BufferedInputStream;", "Ljava/io/InputStream;", "bufferSize", "", "Ljava/io/BufferedOutputStream;", "Ljava/io/OutputStream;", "bufferedReader", "Ljava/io/BufferedReader;", "charset", "Ljava/nio/charset/Charset;", "bufferedWriter", "Ljava/io/BufferedWriter;", "byteInputStream", "Ljava/io/ByteArrayInputStream;", "", "copyTo", "", "out", "inputStream", "", "offset", "length", "iterator", "Lkotlin/collections/ByteIterator;", "readBytes", "estimatedSize", "reader", "Ljava/io/InputStreamReader;", "writer", "Ljava/io/OutputStreamWriter;", "kotlin-stdlib"})
@AbstractC19544e(m10785a = "ByteStreamsKt")
/* renamed from: kotlin.io.a */
/* loaded from: classes3.dex */
public final class C19489a {

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u0096\u0002J\b\u0010\b\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0005\"\u0004\b\u0010\u0010\u0007¨\u0006\u0015"}, m10020e = {"kotlin/io/ByteStreamsKt$iterator$1", "Lkotlin/collections/ByteIterator;", "finished", "", "getFinished", "()Z", "setFinished", "(Z)V", "nextByte", "", "getNextByte", "()I", "setNextByte", "(I)V", "nextPrepared", "getNextPrepared", "setNextPrepared", "hasNext", "", "prepareNext", "", "kotlin-stdlib"})
    /* renamed from: kotlin.io.a$a */
    /* loaded from: classes.dex */
    public static final class C19490a extends AbstractC19307s {

        /* renamed from: a */
        final /* synthetic */ BufferedInputStream f60046a;

        /* renamed from: b */
        private int f60047b = -1;

        /* renamed from: c */
        private boolean f60048c;

        /* renamed from: d */
        private boolean f60049d;

        C19490a(BufferedInputStream bufferedInputStream) {
            this.f60046a = bufferedInputStream;
        }

        /* renamed from: a */
        public final void m10947a(int i) {
            this.f60047b = i;
        }

        /* renamed from: c */
        public final int m10944c() {
            return this.f60047b;
        }

        /* renamed from: a */
        public final void m10946a(boolean z) {
            this.f60048c = z;
        }

        /* renamed from: d */
        public final boolean m10943d() {
            return this.f60048c;
        }

        /* renamed from: b */
        public final void m10945b(boolean z) {
            this.f60049d = z;
        }

        /* renamed from: e */
        public final boolean m10942e() {
            return this.f60049d;
        }

        /* renamed from: f */
        private final void m10941f() {
            if (!this.f60048c && !this.f60049d) {
                this.f60047b = this.f60046a.read();
                boolean z = true;
                this.f60048c = true;
                if (this.f60047b != -1) {
                    z = false;
                }
                this.f60049d = z;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m10941f();
            return !this.f60049d;
        }

        @Override // kotlin.collections.AbstractC19307s
        /* renamed from: b */
        public byte mo10615b() {
            m10941f();
            if (!this.f60049d) {
                byte b = (byte) this.f60047b;
                this.f60048c = false;
                return b;
            }
            throw new NoSuchElementException("Input stream is over.");
        }
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final AbstractC19307s m10969a(@AbstractC21186d BufferedInputStream iterator) {
        C19563ae.m10736f(iterator, "$this$iterator");
        return new C19490a(iterator);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final ByteArrayInputStream m10957a(@AbstractC21186d String str, Charset charset) {
        if (str != null) {
            byte[] bytes = str.getBytes(charset);
            C19563ae.m10749b(bytes, "(this as java.lang.String).getBytes(charset)");
            return new ByteArrayInputStream(bytes);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    /* renamed from: a */
    static /* synthetic */ ByteArrayInputStream m10956a(String str, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C19753d.f60377a;
        }
        if (str != null) {
            byte[] bytes = str.getBytes(charset);
            C19563ae.m10749b(bytes, "(this as java.lang.String).getBytes(charset)");
            return new ByteArrayInputStream(bytes);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final ByteArrayInputStream m10955a(@AbstractC21186d byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final ByteArrayInputStream m10954a(@AbstractC21186d byte[] bArr, int i, int i2) {
        return new ByteArrayInputStream(bArr, i, i2);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final BufferedInputStream m10953b(@AbstractC21186d InputStream inputStream, int i) {
        return inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, i);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final InputStreamReader m10963a(@AbstractC21186d InputStream inputStream, Charset charset) {
        return new InputStreamReader(inputStream, charset);
    }

    /* renamed from: a */
    static /* synthetic */ InputStreamReader m10962a(InputStream inputStream, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C19753d.f60377a;
        }
        return new InputStreamReader(inputStream, charset);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final BufferedReader m10951b(@AbstractC21186d InputStream inputStream, Charset charset) {
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, charset);
        return inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
    }

    /* renamed from: b */
    static /* synthetic */ BufferedReader m10950b(InputStream inputStream, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C19753d.f60377a;
        }
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, charset);
        return inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final BufferedOutputStream m10961a(@AbstractC21186d OutputStream outputStream, int i) {
        return outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, i);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final OutputStreamWriter m10959a(@AbstractC21186d OutputStream outputStream, Charset charset) {
        return new OutputStreamWriter(outputStream, charset);
    }

    /* renamed from: a */
    static /* synthetic */ OutputStreamWriter m10958a(OutputStream outputStream, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C19753d.f60377a;
        }
        return new OutputStreamWriter(outputStream, charset);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final BufferedWriter m10949b(@AbstractC21186d OutputStream outputStream, Charset charset) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, charset);
        return outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
    }

    /* renamed from: b */
    static /* synthetic */ BufferedWriter m10948b(OutputStream outputStream, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C19753d.f60377a;
        }
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, charset);
        return outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
    }

    /* renamed from: a */
    public static /* synthetic */ long m10964a(InputStream inputStream, OutputStream outputStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        return m10965a(inputStream, outputStream, i);
    }

    /* renamed from: a */
    public static final long m10965a(@AbstractC21186d InputStream copyTo, @AbstractC21186d OutputStream out, int i) {
        C19563ae.m10736f(copyTo, "$this$copyTo");
        C19563ae.m10736f(out, "out");
        byte[] bArr = new byte[i];
        int read = copyTo.read(bArr);
        long j = 0;
        while (read >= 0) {
            out.write(bArr, 0, read);
            j += read;
            read = copyTo.read(bArr);
        }
        return j;
    }

    /* renamed from: b */
    public static /* synthetic */ byte[] m10952b(InputStream inputStream, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        return m10967a(inputStream, i);
    }

    @AbstractC19199c(m14071a = "Use readBytes() overload without estimatedSize parameter", m14070b = @AbstractC19146af(m14500a = "readBytes()", m14499b = {}))
    @AbstractC21186d
    /* renamed from: a */
    public static final byte[] m10967a(@AbstractC21186d InputStream readBytes, int i) {
        C19563ae.m10736f(readBytes, "$this$readBytes");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(i, readBytes.available()));
        m10964a(readBytes, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C19563ae.m10749b(byteArray, "buffer.toByteArray()");
        return byteArray;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final byte[] m10968a(@AbstractC21186d InputStream readBytes) {
        C19563ae.m10736f(readBytes, "$this$readBytes");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, readBytes.available()));
        m10964a(readBytes, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C19563ae.m10749b(byteArray, "buffer.toByteArray()");
        return byteArray;
    }

    /* renamed from: a */
    static /* synthetic */ BufferedInputStream m10966a(InputStream inputStream, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        return inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, i);
    }

    /* renamed from: a */
    static /* synthetic */ BufferedOutputStream m10960a(OutputStream outputStream, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        return outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, i);
    }
}
