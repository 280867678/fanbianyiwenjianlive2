package g.k0.j;

import g.c0;
import g.e0;
import g.f0;
import g.k0.i.h;
import g.k0.i.i;
import g.k0.i.k;
import g.u;
import g.v;
import g.z;
import h.j;
import h.p;
import h.x;
import h.y;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* compiled from: Http1Codec.java */
/* loaded from: classes.dex */
public final class a implements g.k0.i.c {

    /* renamed from: g  reason: collision with root package name */
    private static final int f12037g = 0;

    /* renamed from: h  reason: collision with root package name */
    private static final int f12038h = 1;

    /* renamed from: i  reason: collision with root package name */
    private static final int f12039i = 2;

    /* renamed from: j  reason: collision with root package name */
    private static final int f12040j = 3;

    /* renamed from: k  reason: collision with root package name */
    private static final int f12041k = 4;
    private static final int l = 5;
    private static final int m = 6;
    private static final int n = 262144;

    /* renamed from: a  reason: collision with root package name */
    final z f12042a;

    /* renamed from: b  reason: collision with root package name */
    final g.k0.h.g f12043b;

    /* renamed from: c  reason: collision with root package name */
    final h.e f12044c;

    /* renamed from: d  reason: collision with root package name */
    final h.d f12045d;

    /* renamed from: e  reason: collision with root package name */
    int f12046e = 0;

    /* renamed from: f  reason: collision with root package name */
    private long f12047f = 262144;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: classes.dex */
    public abstract class b implements y {

        /* renamed from: a  reason: collision with root package name */
        protected final j f12048a;

        /* renamed from: b  reason: collision with root package name */
        protected boolean f12049b;

        /* renamed from: c  reason: collision with root package name */
        protected long f12050c;

        private b() {
            this.f12048a = new j(a.this.f12044c.U());
            this.f12050c = 0L;
        }

        @Override // h.y
        public h.z U() {
            return this.f12048a;
        }

        protected final void a(boolean z, IOException iOException) throws IOException {
            a aVar = a.this;
            int i2 = aVar.f12046e;
            if (i2 != 6) {
                if (i2 == 5) {
                    aVar.a(this.f12048a);
                    a aVar2 = a.this;
                    aVar2.f12046e = 6;
                    g.k0.h.g gVar = aVar2.f12043b;
                    if (gVar != null) {
                        gVar.a(!z, aVar2, this.f12050c, iOException);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("state: " + a.this.f12046e);
            }
        }

        @Override // h.y
        public long c(h.c cVar, long j2) throws IOException {
            try {
                long c2 = a.this.f12044c.c(cVar, j2);
                if (c2 > 0) {
                    this.f12050c += c2;
                }
                return c2;
            } catch (IOException e2) {
                a(false, e2);
                throw e2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: classes.dex */
    public final class c implements x {

        /* renamed from: a  reason: collision with root package name */
        private final j f12052a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f12053b;

        c() {
            this.f12052a = new j(a.this.f12045d.U());
        }

        @Override // h.x
        public h.z U() {
            return this.f12052a;
        }

        @Override // h.x
        public void b(h.c cVar, long j2) throws IOException {
            if (this.f12053b) {
                throw new IllegalStateException("closed");
            } else if (j2 != 0) {
                a.this.f12045d.b(j2);
                a.this.f12045d.a("\r\n");
                a.this.f12045d.b(cVar, j2);
                a.this.f12045d.a("\r\n");
            }
        }

        @Override // h.x, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (!this.f12053b) {
                this.f12053b = true;
                a.this.f12045d.a("0\r\n\r\n");
                a.this.a(this.f12052a);
                a.this.f12046e = 3;
            }
        }

        @Override // h.x, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (!this.f12053b) {
                a.this.f12045d.flush();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: classes.dex */
    public class d extends b {

        /* renamed from: i  reason: collision with root package name */
        private static final long f12055i = -1;

        /* renamed from: e  reason: collision with root package name */
        private final v f12056e;

        /* renamed from: f  reason: collision with root package name */
        private long f12057f = -1;

        /* renamed from: g  reason: collision with root package name */
        private boolean f12058g = true;

        d(v vVar) {
            super();
            this.f12056e = vVar;
        }

        private void b() throws IOException {
            if (this.f12057f != -1) {
                a.this.f12044c.k();
            }
            try {
                this.f12057f = a.this.f12044c.p();
                String trim = a.this.f12044c.k().trim();
                if (this.f12057f < 0 || (!trim.isEmpty() && !trim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f12057f + trim + "\"");
                } else if (this.f12057f == 0) {
                    this.f12058g = false;
                    g.k0.i.e.a(a.this.f12042a.h(), this.f12056e, a.this.f());
                    a(true, null);
                }
            } catch (NumberFormatException e2) {
                throw new ProtocolException(e2.getMessage());
            }
        }

        @Override // g.k0.j.a.b, h.y
        public long c(h.c cVar, long j2) throws IOException {
            if (j2 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j2);
            } else if (this.f12049b) {
                throw new IllegalStateException("closed");
            } else if (!this.f12058g) {
                return -1L;
            } else {
                long j3 = this.f12057f;
                if (j3 == 0 || j3 == -1) {
                    b();
                    if (!this.f12058g) {
                        return -1L;
                    }
                }
                long c2 = super.c(cVar, Math.min(j2, this.f12057f));
                if (c2 != -1) {
                    this.f12057f -= c2;
                    return c2;
                }
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            }
        }

        @Override // h.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f12049b) {
                if (this.f12058g && !g.k0.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                    a(false, null);
                }
                this.f12049b = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: classes.dex */
    public final class e implements x {

        /* renamed from: a  reason: collision with root package name */
        private final j f12060a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f12061b;

        /* renamed from: c  reason: collision with root package name */
        private long f12062c;

        e(long j2) {
            this.f12060a = new j(a.this.f12045d.U());
            this.f12062c = j2;
        }

        @Override // h.x
        public h.z U() {
            return this.f12060a;
        }

        @Override // h.x
        public void b(h.c cVar, long j2) throws IOException {
            if (!this.f12061b) {
                g.k0.c.a(cVar.A(), 0L, j2);
                if (j2 <= this.f12062c) {
                    a.this.f12045d.b(cVar, j2);
                    this.f12062c -= j2;
                    return;
                }
                throw new ProtocolException("expected " + this.f12062c + " bytes but received " + j2);
            }
            throw new IllegalStateException("closed");
        }

        @Override // h.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f12061b) {
                this.f12061b = true;
                if (this.f12062c <= 0) {
                    a.this.a(this.f12060a);
                    a.this.f12046e = 3;
                    return;
                }
                throw new ProtocolException("unexpected end of stream");
            }
        }

        @Override // h.x, java.io.Flushable
        public void flush() throws IOException {
            if (!this.f12061b) {
                a.this.f12045d.flush();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: classes.dex */
    public class f extends b {

        /* renamed from: e  reason: collision with root package name */
        private long f12064e;

        f(long j2) throws IOException {
            super();
            this.f12064e = j2;
            if (this.f12064e == 0) {
                a(true, null);
            }
        }

        @Override // g.k0.j.a.b, h.y
        public long c(h.c cVar, long j2) throws IOException {
            if (j2 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j2);
            } else if (!this.f12049b) {
                long j3 = this.f12064e;
                if (j3 == 0) {
                    return -1L;
                }
                long c2 = super.c(cVar, Math.min(j3, j2));
                if (c2 != -1) {
                    this.f12064e -= c2;
                    if (this.f12064e == 0) {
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

        @Override // h.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f12049b) {
                if (this.f12064e != 0 && !g.k0.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                    a(false, null);
                }
                this.f12049b = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: classes.dex */
    public class g extends b {

        /* renamed from: e  reason: collision with root package name */
        private boolean f12066e;

        g() {
            super();
        }

        @Override // g.k0.j.a.b, h.y
        public long c(h.c cVar, long j2) throws IOException {
            if (j2 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j2);
            } else if (this.f12049b) {
                throw new IllegalStateException("closed");
            } else if (this.f12066e) {
                return -1L;
            } else {
                long c2 = super.c(cVar, j2);
                if (c2 != -1) {
                    return c2;
                }
                this.f12066e = true;
                a(true, null);
                return -1L;
            }
        }

        @Override // h.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f12049b) {
                if (!this.f12066e) {
                    a(false, null);
                }
                this.f12049b = true;
            }
        }
    }

    public a(z zVar, g.k0.h.g gVar, h.e eVar, h.d dVar) {
        this.f12042a = zVar;
        this.f12043b = gVar;
        this.f12044c = eVar;
        this.f12045d = dVar;
    }

    private String g() throws IOException {
        String f2 = this.f12044c.f(this.f12047f);
        this.f12047f -= f2.length();
        return f2;
    }

    @Override // g.k0.i.c
    public x a(c0 c0Var, long j2) {
        if ("chunked".equalsIgnoreCase(c0Var.a("Transfer-Encoding"))) {
            return d();
        }
        if (j2 != -1) {
            return a(j2);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // g.k0.i.c
    public void b() throws IOException {
        this.f12045d.flush();
    }

    public boolean c() {
        return this.f12046e == 6;
    }

    @Override // g.k0.i.c
    public void cancel() {
        g.k0.h.c c2 = this.f12043b.c();
        if (c2 != null) {
            c2.e();
        }
    }

    public x d() {
        if (this.f12046e == 1) {
            this.f12046e = 2;
            return new c();
        }
        throw new IllegalStateException("state: " + this.f12046e);
    }

    public y e() throws IOException {
        if (this.f12046e == 4) {
            g.k0.h.g gVar = this.f12043b;
            if (gVar != null) {
                this.f12046e = 5;
                gVar.e();
                return new g();
            }
            throw new IllegalStateException("streamAllocation == null");
        }
        throw new IllegalStateException("state: " + this.f12046e);
    }

    public u f() throws IOException {
        u.a aVar = new u.a();
        while (true) {
            String g2 = g();
            if (g2.length() == 0) {
                return aVar.a();
            }
            g.k0.a.instance.a(aVar, g2);
        }
    }

    public y b(long j2) throws IOException {
        if (this.f12046e == 4) {
            this.f12046e = 5;
            return new f(j2);
        }
        throw new IllegalStateException("state: " + this.f12046e);
    }

    @Override // g.k0.i.c
    public void a(c0 c0Var) throws IOException {
        a(c0Var.c(), i.a(c0Var, this.f12043b.c().b().b().type()));
    }

    @Override // g.k0.i.c
    public f0 a(e0 e0Var) throws IOException {
        g.k0.h.g gVar = this.f12043b;
        gVar.f11999f.e(gVar.f11998e);
        String e2 = e0Var.e("Content-Type");
        if (!g.k0.i.e.b(e0Var)) {
            return new h(e2, 0L, p.a(b(0L)));
        }
        if ("chunked".equalsIgnoreCase(e0Var.e("Transfer-Encoding"))) {
            return new h(e2, -1L, p.a(a(e0Var.O().h())));
        }
        long a2 = g.k0.i.e.a(e0Var);
        if (a2 != -1) {
            return new h(e2, a2, p.a(b(a2)));
        }
        return new h(e2, -1L, p.a(e()));
    }

    @Override // g.k0.i.c
    public void a() throws IOException {
        this.f12045d.flush();
    }

    public void a(u uVar, String str) throws IOException {
        if (this.f12046e == 0) {
            this.f12045d.a(str).a("\r\n");
            int d2 = uVar.d();
            for (int i2 = 0; i2 < d2; i2++) {
                this.f12045d.a(uVar.a(i2)).a(": ").a(uVar.b(i2)).a("\r\n");
            }
            this.f12045d.a("\r\n");
            this.f12046e = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.f12046e);
    }

    @Override // g.k0.i.c
    public e0.a a(boolean z) throws IOException {
        int i2 = this.f12046e;
        if (i2 == 1 || i2 == 3) {
            try {
                k a2 = k.a(g());
                e0.a a3 = new e0.a().a(a2.f12034a).a(a2.f12035b).a(a2.f12036c).a(f());
                if (z && a2.f12035b == 100) {
                    return null;
                }
                if (a2.f12035b == 100) {
                    this.f12046e = 3;
                    return a3;
                }
                this.f12046e = 4;
                return a3;
            } catch (EOFException e2) {
                IOException iOException = new IOException("unexpected end of stream on " + this.f12043b);
                iOException.initCause(e2);
                throw iOException;
            }
        } else {
            throw new IllegalStateException("state: " + this.f12046e);
        }
    }

    public x a(long j2) {
        if (this.f12046e == 1) {
            this.f12046e = 2;
            return new e(j2);
        }
        throw new IllegalStateException("state: " + this.f12046e);
    }

    public y a(v vVar) throws IOException {
        if (this.f12046e == 4) {
            this.f12046e = 5;
            return new d(vVar);
        }
        throw new IllegalStateException("state: " + this.f12046e);
    }

    void a(j jVar) {
        h.z g2 = jVar.g();
        jVar.a(h.z.NONE);
        g2.a();
        g2.b();
    }
}
