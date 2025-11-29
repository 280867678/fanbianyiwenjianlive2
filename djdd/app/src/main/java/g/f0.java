package g;

import g.k0.c;
import h.e;
import h.f;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* compiled from: ResponseBody.java */
/* loaded from: classes.dex */
public abstract class f0 implements Closeable {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Reader f11842a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ResponseBody.java */
    /* loaded from: classes.dex */
    public class a extends f0 {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ x f11843b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ long f11844c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ e f11845d;

        a(x xVar, long j2, e eVar) {
            this.f11843b = xVar;
            this.f11844c = j2;
            this.f11845d = eVar;
        }

        @Override // g.f0
        public long C() {
            return this.f11844c;
        }

        @Override // g.f0
        @Nullable
        public x D() {
            return this.f11843b;
        }

        @Override // g.f0
        public e E() {
            return this.f11845d;
        }
    }

    /* compiled from: ResponseBody.java */
    /* loaded from: classes.dex */
    static final class b extends Reader {

        /* renamed from: a  reason: collision with root package name */
        private final e f11846a;

        /* renamed from: b  reason: collision with root package name */
        private final Charset f11847b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f11848c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private Reader f11849d;

        b(e eVar, Charset charset) {
            this.f11846a = eVar;
            this.f11847b = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f11848c = true;
            Reader reader = this.f11849d;
            if (reader != null) {
                reader.close();
            } else {
                this.f11846a.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i2, int i3) throws IOException {
            if (!this.f11848c) {
                Reader reader = this.f11849d;
                if (reader == null) {
                    InputStreamReader inputStreamReader = new InputStreamReader(this.f11846a.q(), c.a(this.f11846a, this.f11847b));
                    this.f11849d = inputStreamReader;
                    reader = inputStreamReader;
                }
                return reader.read(cArr, i2, i3);
            }
            throw new IOException("Stream closed");
        }
    }

    private Charset G() {
        x D = D();
        return D != null ? D.a(c.UTF_8) : c.UTF_8;
    }

    public static f0 a(@Nullable x xVar, String str) {
        Charset charset = c.UTF_8;
        if (xVar != null && (charset = xVar.a()) == null) {
            charset = c.UTF_8;
            xVar = x.b(xVar + "; charset=utf-8");
        }
        h.c a2 = new h.c().a(str, charset);
        return a(xVar, a2.A(), a2);
    }

    /* JADX WARN: Finally extract failed */
    public final byte[] A() throws IOException {
        long C = C();
        if (C <= 2147483647L) {
            e E = E();
            try {
                byte[] e2 = E.e();
                c.a(E);
                if (C == -1 || C == e2.length) {
                    return e2;
                }
                throw new IOException("Content-Length (" + C + ") and stream length (" + e2.length + ") disagree");
            } catch (Throwable th) {
                c.a(E);
                throw th;
            }
        } else {
            throw new IOException("Cannot buffer entire body for content length: " + C);
        }
    }

    public final Reader B() {
        Reader reader = this.f11842a;
        if (reader != null) {
            return reader;
        }
        b bVar = new b(E(), G());
        this.f11842a = bVar;
        return bVar;
    }

    public abstract long C();

    @Nullable
    public abstract x D();

    public abstract e E();

    public final String F() throws IOException {
        e E = E();
        try {
            return E.a(c.a(E, G()));
        } finally {
            c.a(E);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        c.a(E());
    }

    public final InputStream z() {
        return E().q();
    }

    public static f0 a(@Nullable x xVar, byte[] bArr) {
        return a(xVar, bArr.length, new h.c().write(bArr));
    }

    public static f0 a(@Nullable x xVar, f fVar) {
        return a(xVar, fVar.j(), new h.c().a(fVar));
    }

    public static f0 a(@Nullable x xVar, long j2, e eVar) {
        if (eVar != null) {
            return new a(xVar, j2, eVar);
        }
        throw new NullPointerException("source == null");
    }
}
