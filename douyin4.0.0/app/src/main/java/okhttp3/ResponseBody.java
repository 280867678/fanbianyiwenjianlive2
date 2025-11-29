package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import okhttp3.internal.C7516c;
import okio.BufferedSource;
import okio.ByteString;
import okio.C7593c;

/* renamed from: okhttp3.ae */
/* loaded from: classes2.dex */
public abstract class ResponseBody implements Closeable {
    @Nullable

    /* renamed from: a */
    private Reader f36435a;

    @Nullable
    /* renamed from: a */
    public abstract MediaType mo1571a();

    /* renamed from: b */
    public abstract long mo1570b();

    /* renamed from: c */
    public abstract BufferedSource mo1569c();

    /* renamed from: e */
    public final InputStream m1813e() {
        return mo1569c().mo647h();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: f */
    public final byte[] m1812f() throws IOException {
        long b = mo1570b();
        if (b <= 2147483647L) {
            BufferedSource c = mo1569c();
            try {
                byte[] x = c.mo630x();
                C7516c.m1641a(c);
                if (b == -1 || b == x.length) {
                    return x;
                }
                throw new IOException("Content-Length (" + b + ") and stream length (" + x.length + ") disagree");
            } catch (Throwable th) {
                C7516c.m1641a(c);
                throw th;
            }
        } else {
            throw new IOException("Cannot buffer entire body for content length: " + b);
        }
    }

    /* renamed from: g */
    public final Reader m1811g() {
        Reader reader = this.f36435a;
        if (reader != null) {
            return reader;
        }
        C7486a aVar = new C7486a(mo1569c(), m1814d());
        this.f36435a = aVar;
        return aVar;
    }

    /* renamed from: h */
    public final String m1810h() throws IOException {
        BufferedSource c = mo1569c();
        try {
            return c.mo664a(C7516c.m1621a(c, m1814d()));
        } finally {
            C7516c.m1641a(c);
        }
    }

    /* renamed from: d */
    private Charset m1814d() {
        MediaType a = mo1571a();
        return a != null ? a.m939a(C7516c.f36749e) : C7516c.f36749e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C7516c.m1641a(mo1569c());
    }

    /* renamed from: a */
    public static ResponseBody m1817a(@Nullable MediaType xVar, String str) {
        Charset charset = C7516c.f36749e;
        if (xVar != null && (charset = xVar.m936c()) == null) {
            charset = C7516c.f36749e;
            xVar = MediaType.m937b(xVar + "; charset=utf-8");
        }
        C7593c a = new C7593c().mo687b(str, charset);
        return m1818a(xVar, a.m777b(), a);
    }

    /* renamed from: a */
    public static ResponseBody m1815a(@Nullable MediaType xVar, byte[] bArr) {
        return m1818a(xVar, bArr.length, new C7593c().mo684d(bArr));
    }

    /* renamed from: a */
    public static ResponseBody m1816a(@Nullable MediaType xVar, ByteString byteString) {
        return m1818a(xVar, byteString.size(), new C7593c().mo682g(byteString));
    }

    /* renamed from: a */
    public static ResponseBody m1818a(@Nullable final MediaType xVar, final long j, final BufferedSource eVar) {
        if (eVar != null) {
            return new ResponseBody() { // from class: okhttp3.ae.1
                @Override // okhttp3.ResponseBody
                @Nullable
                /* renamed from: a */
                public MediaType mo1571a() {
                    return MediaType.this;
                }

                @Override // okhttp3.ResponseBody
                /* renamed from: b */
                public long mo1570b() {
                    return j;
                }

                @Override // okhttp3.ResponseBody
                /* renamed from: c */
                public BufferedSource mo1569c() {
                    return eVar;
                }
            };
        }
        throw new NullPointerException("source == null");
    }

    /* compiled from: ResponseBody.java */
    /* renamed from: okhttp3.ae$a */
    /* loaded from: classes2.dex */
    static final class C7486a extends Reader {

        /* renamed from: a */
        private final BufferedSource f36439a;

        /* renamed from: b */
        private final Charset f36440b;

        /* renamed from: c */
        private boolean f36441c;
        @Nullable

        /* renamed from: d */
        private Reader f36442d;

        C7486a(BufferedSource eVar, Charset charset) {
            this.f36439a = eVar;
            this.f36440b = charset;
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            if (!this.f36441c) {
                Reader reader = this.f36442d;
                if (reader == null) {
                    InputStreamReader inputStreamReader = new InputStreamReader(this.f36439a.mo647h(), C7516c.m1621a(this.f36439a, this.f36440b));
                    this.f36442d = inputStreamReader;
                    reader = inputStreamReader;
                }
                return reader.read(cArr, i, i2);
            }
            throw new IOException("Stream closed");
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f36441c = true;
            Reader reader = this.f36442d;
            if (reader != null) {
                reader.close();
            } else {
                this.f36439a.close();
            }
        }
    }
}
