package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import okhttp3.i0.c;
import okio.ByteString;
import okio.e;

/* compiled from: ResponseBody.java */
/* loaded from: classes2.dex */
public abstract class e0 implements Closeable {
    @Nullable
    private Reader o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ResponseBody.java */
    /* loaded from: classes2.dex */
    public class a extends e0 {
        final /* synthetic */ x p0;
        final /* synthetic */ long q0;
        final /* synthetic */ e r0;

        a(x xVar, long j, e eVar) {
            this.p0 = xVar;
            this.q0 = j;
            this.r0 = eVar;
        }

        @Override // okhttp3.e0
        public long T() {
            return this.q0;
        }

        @Override // okhttp3.e0
        @Nullable
        public x U() {
            return this.p0;
        }

        @Override // okhttp3.e0
        public e V() {
            return this.r0;
        }
    }

    /* compiled from: ResponseBody.java */
    /* loaded from: classes2.dex */
    static final class b extends Reader {
        private final e o0;
        private final Charset p0;
        private boolean q0;
        @Nullable
        private Reader r0;

        b(e eVar, Charset charset) {
            this.o0 = eVar;
            this.p0 = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.q0 = true;
            Reader reader = this.r0;
            if (reader != null) {
                reader.close();
            } else {
                this.o0.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            if (!this.q0) {
                Reader reader = this.r0;
                if (reader == null) {
                    InputStreamReader inputStreamReader = new InputStreamReader(this.o0.s(), c.a(this.o0, this.p0));
                    this.r0 = inputStreamReader;
                    reader = inputStreamReader;
                }
                return reader.read(cArr, i, i2);
            }
            throw new IOException("Stream closed");
        }
    }

    private Charset X() {
        x U = U();
        return U != null ? U.a(c.j) : c.j;
    }

    public static e0 a(@Nullable x xVar, String str) {
        Charset charset = c.j;
        if (xVar != null && (charset = xVar.a()) == null) {
            charset = c.j;
            xVar = x.b(xVar + "; charset=utf-8");
        }
        okio.c a2 = new okio.c().a(str, charset);
        return a(xVar, a2.H(), a2);
    }

    public final InputStream Q() {
        return V().s();
    }

    /* JADX WARN: Finally extract failed */
    public final byte[] R() throws IOException {
        long T = T();
        if (T <= 2147483647L) {
            e V = V();
            try {
                byte[] g = V.g();
                c.a(V);
                if (T == -1 || T == g.length) {
                    return g;
                }
                throw new IOException("Content-Length (" + T + ") and stream length (" + g.length + ") disagree");
            } catch (Throwable th) {
                c.a(V);
                throw th;
            }
        } else {
            throw new IOException("Cannot buffer entire body for content length: " + T);
        }
    }

    public final Reader S() {
        Reader reader = this.o0;
        if (reader != null) {
            return reader;
        }
        b bVar = new b(V(), X());
        this.o0 = bVar;
        return bVar;
    }

    public abstract long T();

    @Nullable
    public abstract x U();

    public abstract e V();

    public final String W() throws IOException {
        e V = V();
        try {
            return V.a(c.a(V, X()));
        } finally {
            c.a(V);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        c.a(V());
    }

    public static e0 a(@Nullable x xVar, byte[] bArr) {
        return a(xVar, bArr.length, new okio.c().write(bArr));
    }

    public static e0 a(@Nullable x xVar, ByteString byteString) {
        return a(xVar, byteString.size(), new okio.c().a(byteString));
    }

    public static e0 a(@Nullable x xVar, long j, e eVar) {
        if (eVar != null) {
            return new a(xVar, j, eVar);
        }
        throw new NullPointerException("source == null");
    }
}
