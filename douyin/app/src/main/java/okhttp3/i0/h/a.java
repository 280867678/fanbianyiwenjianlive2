package okhttp3.i0.h;

import android.support.v4.media.session.PlaybackStateCompat;
import com.lzy.okgo.model.HttpHeaders;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.i0.g.h;
import okhttp3.i0.g.k;
import okhttp3.u;
import okhttp3.v;
import okhttp3.z;
import okio.i;
import okio.o;
import okio.w;
import okio.x;
import okio.y;

/* compiled from: Http1Codec.java */
/* loaded from: classes2.dex */
public final class a implements okhttp3.i0.g.c {
    private static final int h = 0;
    private static final int i = 1;
    private static final int j = 2;
    private static final int k = 3;
    private static final int l = 4;
    private static final int m = 5;
    private static final int n = 6;
    private static final int o = 262144;

    /* renamed from: b  reason: collision with root package name */
    final z f10393b;

    /* renamed from: c  reason: collision with root package name */
    final okhttp3.internal.connection.f f10394c;

    /* renamed from: d  reason: collision with root package name */
    final okio.e f10395d;
    final okio.d e;
    int f = 0;
    private long g = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: classes2.dex */
    public abstract class b implements x {
        protected final i o0;
        protected boolean p0;
        protected long q0;

        private b() {
            this.o0 = new i(a.this.f10395d.a());
            this.q0 = 0L;
        }

        @Override // okio.x
        public y a() {
            return this.o0;
        }

        @Override // okio.x
        public long c(okio.c cVar, long j) throws IOException {
            try {
                long c2 = a.this.f10395d.c(cVar, j);
                if (c2 > 0) {
                    this.q0 += c2;
                }
                return c2;
            } catch (IOException e) {
                a(false, e);
                throw e;
            }
        }

        protected final void a(boolean z, IOException iOException) throws IOException {
            a aVar = a.this;
            int i = aVar.f;
            if (i != 6) {
                if (i == 5) {
                    aVar.a(this.o0);
                    a aVar2 = a.this;
                    aVar2.f = 6;
                    okhttp3.internal.connection.f fVar = aVar2.f10394c;
                    if (fVar != null) {
                        fVar.a(!z, aVar2, this.q0, iOException);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("state: " + a.this.f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: classes2.dex */
    public final class c implements w {
        private final i o0;
        private boolean p0;

        c() {
            this.o0 = new i(a.this.e.a());
        }

        @Override // okio.w
        public y a() {
            return this.o0;
        }

        @Override // okio.w
        public void b(okio.c cVar, long j) throws IOException {
            if (this.p0) {
                throw new IllegalStateException("closed");
            } else if (j != 0) {
                a.this.e.b(j);
                a.this.e.a("\r\n");
                a.this.e.b(cVar, j);
                a.this.e.a("\r\n");
            }
        }

        @Override // okio.w, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (!this.p0) {
                this.p0 = true;
                a.this.e.a("0\r\n\r\n");
                a.this.a(this.o0);
                a.this.f = 3;
            }
        }

        @Override // okio.w, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (!this.p0) {
                a.this.e.flush();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: classes2.dex */
    public class d extends b {
        private static final long w0 = -1;
        private final v s0;
        private long t0 = -1;
        private boolean u0 = true;

        d(v vVar) {
            super();
            this.s0 = vVar;
        }

        private void b() throws IOException {
            if (this.t0 != -1) {
                a.this.f10395d.m();
            }
            try {
                this.t0 = a.this.f10395d.r();
                String trim = a.this.f10395d.m().trim();
                if (this.t0 < 0 || (!trim.isEmpty() && !trim.startsWith(com.alipay.sdk.util.g.f3193b))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.t0 + trim + "\"");
                } else if (this.t0 == 0) {
                    this.u0 = false;
                    okhttp3.i0.g.e.a(a.this.f10393b.j(), this.s0, a.this.f());
                    a(true, null);
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // okhttp3.i0.h.a.b, okio.x
        public long c(okio.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.p0) {
                throw new IllegalStateException("closed");
            } else if (!this.u0) {
                return -1L;
            } else {
                long j2 = this.t0;
                if (j2 == 0 || j2 == -1) {
                    b();
                    if (!this.u0) {
                        return -1L;
                    }
                }
                long c2 = super.c(cVar, Math.min(j, this.t0));
                if (c2 != -1) {
                    this.t0 -= c2;
                    return c2;
                }
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            }
        }

        @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.p0) {
                if (this.u0 && !okhttp3.i0.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                    a(false, null);
                }
                this.p0 = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: classes2.dex */
    public final class e implements w {
        private final i o0;
        private boolean p0;
        private long q0;

        e(long j) {
            this.o0 = new i(a.this.e.a());
            this.q0 = j;
        }

        @Override // okio.w
        public y a() {
            return this.o0;
        }

        @Override // okio.w
        public void b(okio.c cVar, long j) throws IOException {
            if (!this.p0) {
                okhttp3.i0.c.a(cVar.H(), 0L, j);
                if (j <= this.q0) {
                    a.this.e.b(cVar, j);
                    this.q0 -= j;
                    return;
                }
                throw new ProtocolException("expected " + this.q0 + " bytes but received " + j);
            }
            throw new IllegalStateException("closed");
        }

        @Override // okio.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.p0) {
                this.p0 = true;
                if (this.q0 <= 0) {
                    a.this.a(this.o0);
                    a.this.f = 3;
                    return;
                }
                throw new ProtocolException("unexpected end of stream");
            }
        }

        @Override // okio.w, java.io.Flushable
        public void flush() throws IOException {
            if (!this.p0) {
                a.this.e.flush();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: classes2.dex */
    public class f extends b {
        private long s0;

        f(long j) throws IOException {
            super();
            this.s0 = j;
            if (this.s0 == 0) {
                a(true, null);
            }
        }

        @Override // okhttp3.i0.h.a.b, okio.x
        public long c(okio.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (!this.p0) {
                long j2 = this.s0;
                if (j2 == 0) {
                    return -1L;
                }
                long c2 = super.c(cVar, Math.min(j2, j));
                if (c2 != -1) {
                    this.s0 -= c2;
                    if (this.s0 == 0) {
                        a(true, null);
                    }
                    return c2;
                }
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            } else {
                throw new IllegalStateException("closed");
            }
        }

        @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.p0) {
                if (this.s0 != 0 && !okhttp3.i0.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                    a(false, null);
                }
                this.p0 = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: classes2.dex */
    public class g extends b {
        private boolean s0;

        g() {
            super();
        }

        @Override // okhttp3.i0.h.a.b, okio.x
        public long c(okio.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.p0) {
                throw new IllegalStateException("closed");
            } else if (this.s0) {
                return -1L;
            } else {
                long c2 = super.c(cVar, j);
                if (c2 != -1) {
                    return c2;
                }
                this.s0 = true;
                a(true, null);
                return -1L;
            }
        }

        @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.p0) {
                if (!this.s0) {
                    a(false, null);
                }
                this.p0 = true;
            }
        }
    }

    public a(z zVar, okhttp3.internal.connection.f fVar, okio.e eVar, okio.d dVar) {
        this.f10393b = zVar;
        this.f10394c = fVar;
        this.f10395d = eVar;
        this.e = dVar;
    }

    private String g() throws IOException {
        String f2 = this.f10395d.f(this.g);
        this.g -= f2.length();
        return f2;
    }

    @Override // okhttp3.i0.g.c
    public w a(b0 b0Var, long j2) {
        if ("chunked".equalsIgnoreCase(b0Var.a("Transfer-Encoding"))) {
            return d();
        }
        if (j2 != -1) {
            return a(j2);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // okhttp3.i0.g.c
    public void b() throws IOException {
        this.e.flush();
    }

    public boolean c() {
        return this.f == 6;
    }

    @Override // okhttp3.i0.g.c
    public void cancel() {
        okhttp3.internal.connection.c c2 = this.f10394c.c();
        if (c2 != null) {
            c2.e();
        }
    }

    public w d() {
        if (this.f == 1) {
            this.f = 2;
            return new c();
        }
        throw new IllegalStateException("state: " + this.f);
    }

    public x e() throws IOException {
        if (this.f == 4) {
            okhttp3.internal.connection.f fVar = this.f10394c;
            if (fVar != null) {
                this.f = 5;
                fVar.e();
                return new g();
            }
            throw new IllegalStateException("streamAllocation == null");
        }
        throw new IllegalStateException("state: " + this.f);
    }

    public u f() throws IOException {
        u.a aVar = new u.a();
        while (true) {
            String g2 = g();
            if (g2.length() == 0) {
                return aVar.a();
            }
            okhttp3.i0.a.f10347a.a(aVar, g2);
        }
    }

    public x b(long j2) throws IOException {
        if (this.f == 4) {
            this.f = 5;
            return new f(j2);
        }
        throw new IllegalStateException("state: " + this.f);
    }

    @Override // okhttp3.i0.g.c
    public void a(b0 b0Var) throws IOException {
        a(b0Var.c(), okhttp3.i0.g.i.a(b0Var, this.f10394c.c().b().b().type()));
    }

    @Override // okhttp3.i0.g.c
    public e0 a(d0 d0Var) throws IOException {
        okhttp3.internal.connection.f fVar = this.f10394c;
        fVar.f.e(fVar.e);
        String e2 = d0Var.e(HttpHeaders.HEAD_KEY_CONTENT_TYPE);
        if (!okhttp3.i0.g.e.b(d0Var)) {
            return new h(e2, 0L, o.a(b(0L)));
        }
        if ("chunked".equalsIgnoreCase(d0Var.e("Transfer-Encoding"))) {
            return new h(e2, -1L, o.a(a(d0Var.f0().h())));
        }
        long a2 = okhttp3.i0.g.e.a(d0Var);
        if (a2 != -1) {
            return new h(e2, a2, o.a(b(a2)));
        }
        return new h(e2, -1L, o.a(e()));
    }

    @Override // okhttp3.i0.g.c
    public void a() throws IOException {
        this.e.flush();
    }

    public void a(u uVar, String str) throws IOException {
        if (this.f == 0) {
            this.e.a(str).a("\r\n");
            int d2 = uVar.d();
            for (int i2 = 0; i2 < d2; i2++) {
                this.e.a(uVar.a(i2)).a(": ").a(uVar.b(i2)).a("\r\n");
            }
            this.e.a("\r\n");
            this.f = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.f);
    }

    @Override // okhttp3.i0.g.c
    public d0.a a(boolean z) throws IOException {
        int i2 = this.f;
        if (i2 == 1 || i2 == 3) {
            try {
                k a2 = k.a(g());
                d0.a a3 = new d0.a().a(a2.f10390a).a(a2.f10391b).a(a2.f10392c).a(f());
                if (z && a2.f10391b == 100) {
                    return null;
                }
                if (a2.f10391b == 100) {
                    this.f = 3;
                    return a3;
                }
                this.f = 4;
                return a3;
            } catch (EOFException e2) {
                IOException iOException = new IOException("unexpected end of stream on " + this.f10394c);
                iOException.initCause(e2);
                throw iOException;
            }
        } else {
            throw new IllegalStateException("state: " + this.f);
        }
    }

    public w a(long j2) {
        if (this.f == 1) {
            this.f = 2;
            return new e(j2);
        }
        throw new IllegalStateException("state: " + this.f);
    }

    public x a(v vVar) throws IOException {
        if (this.f == 4) {
            this.f = 5;
            return new d(vVar);
        }
        throw new IllegalStateException("state: " + this.f);
    }

    void a(i iVar) {
        y g2 = iVar.g();
        iVar.a(y.f10590d);
        g2.a();
        g2.b();
    }
}
