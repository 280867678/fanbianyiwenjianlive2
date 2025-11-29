package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import okhttp3.internal.C20026c;
import okio.AbstractC20178e;
import okio.ByteString;
import okio.C20173c;

/* renamed from: okhttp3.ae */
/* loaded from: classes3.dex */
public abstract class AbstractC19979ae implements Closeable {
    @Nullable

    /* renamed from: a */
    private Reader f61384a;

    @Nullable
    /* renamed from: a */
    public abstract C20160x mo344a();

    /* renamed from: b */
    public abstract long mo343b();

    /* renamed from: c */
    public abstract AbstractC20178e mo342c();

    /* renamed from: d */
    public final InputStream m8499d() {
        return mo342c().mo7341g();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: e */
    public final byte[] m8498e() throws IOException {
        long b = mo343b();
        if (b <= 2147483647L) {
            AbstractC20178e c = mo342c();
            try {
                byte[] w = c.mo7324w();
                C20026c.m8336a(c);
                if (b == -1 || b == w.length) {
                    return w;
                }
                throw new IOException("Content-Length (" + b + ") and stream length (" + w.length + ") disagree");
            } catch (Throwable th) {
                C20026c.m8336a(c);
                throw th;
            }
        } else {
            throw new IOException("Cannot buffer entire body for content length: " + b);
        }
    }

    /* renamed from: f */
    public final Reader m8497f() {
        Reader reader = this.f61384a;
        if (reader != null) {
            return reader;
        }
        C19981a aVar = new C19981a(mo342c(), m8495h());
        this.f61384a = aVar;
        return aVar;
    }

    /* renamed from: g */
    public final String m8496g() throws IOException {
        AbstractC20178e c = mo342c();
        try {
            return c.mo7358a(C20026c.m8316a(c, m8495h()));
        } finally {
            C20026c.m8336a(c);
        }
    }

    /* renamed from: h */
    private Charset m8495h() {
        C20160x a = mo344a();
        return a != null ? a.m7624a(C20026c.f61678e) : C20026c.f61678e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C20026c.m8336a(mo342c());
    }

    /* renamed from: a */
    public static AbstractC19979ae m8502a(@Nullable C20160x xVar, String str) {
        Charset charset = C20026c.f61678e;
        if (xVar != null && (charset = xVar.m7621c()) == null) {
            charset = C20026c.f61678e;
            xVar = C20160x.m7622b(xVar + "; charset=utf-8");
        }
        C20173c a = new C20173c().mo7381b(str, charset);
        return m8503a(xVar, a.m7488a(), a);
    }

    /* renamed from: a */
    public static AbstractC19979ae m8500a(@Nullable C20160x xVar, byte[] bArr) {
        return m8503a(xVar, bArr.length, new C20173c().mo7378d(bArr));
    }

    /* renamed from: a */
    public static AbstractC19979ae m8501a(@Nullable C20160x xVar, ByteString byteString) {
        return m8503a(xVar, byteString.size(), new C20173c().mo7376g(byteString));
    }

    /* renamed from: a */
    public static AbstractC19979ae m8503a(@Nullable final C20160x xVar, final long j, final AbstractC20178e eVar) {
        if (eVar != null) {
            return new AbstractC19979ae() { // from class: okhttp3.ae.1
                @Override // okhttp3.AbstractC19979ae
                @Nullable
                /* renamed from: a */
                public C20160x mo344a() {
                    return C20160x.this;
                }

                @Override // okhttp3.AbstractC19979ae
                /* renamed from: b */
                public long mo343b() {
                    return j;
                }

                @Override // okhttp3.AbstractC19979ae
                /* renamed from: c */
                public AbstractC20178e mo342c() {
                    return eVar;
                }
            };
        }
        throw new NullPointerException("source == null");
    }

    /* renamed from: okhttp3.ae$a */
    /* loaded from: classes3.dex */
    static final class C19981a extends Reader {

        /* renamed from: a */
        private final AbstractC20178e f61388a;

        /* renamed from: b */
        private final Charset f61389b;

        /* renamed from: c */
        private boolean f61390c;
        @Nullable

        /* renamed from: d */
        private Reader f61391d;

        C19981a(AbstractC20178e eVar, Charset charset) {
            this.f61388a = eVar;
            this.f61389b = charset;
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            if (!this.f61390c) {
                Reader reader = this.f61391d;
                if (reader == null) {
                    InputStreamReader inputStreamReader = new InputStreamReader(this.f61388a.mo7341g(), C20026c.m8316a(this.f61388a, this.f61389b));
                    this.f61391d = inputStreamReader;
                    reader = inputStreamReader;
                }
                return reader.read(cArr, i, i2);
            }
            throw new IOException("Stream closed");
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f61390c = true;
            Reader reader = this.f61391d;
            if (reader != null) {
                reader.close();
            } else {
                this.f61388a.close();
            }
        }
    }
}
