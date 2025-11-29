package e.j0.i;

import e.a0;
import e.c0;
import e.e0;
import e.j0.g.i;
import e.j0.h.j;
import e.p;
import e.w;
import e.x;
import f.g;
import f.k;
import f.y;
import f.z;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class b implements e.j0.h.d {

    /* renamed from: a  reason: collision with root package name */
    public int f3158a;

    /* renamed from: b  reason: collision with root package name */
    public final e.j0.i.a f3159b;

    /* renamed from: c  reason: collision with root package name */
    public w f3160c;

    /* renamed from: d  reason: collision with root package name */
    public final a0 f3161d;

    /* renamed from: e  reason: collision with root package name */
    public final i f3162e;

    /* renamed from: f  reason: collision with root package name */
    public final g f3163f;

    /* renamed from: g  reason: collision with root package name */
    public final f.f f3164g;

    /* loaded from: classes.dex */
    public abstract class a implements y {

        /* renamed from: b  reason: collision with root package name */
        public final k f3165b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f3166c;

        public a() {
            this.f3165b = new k(b.this.f3163f.b());
        }

        @Override // f.y
        public z b() {
            return this.f3165b;
        }

        @Override // f.y
        public long g(f.e eVar, long j) {
            d.j.b.d.d(eVar, "sink");
            try {
                return b.this.f3163f.g(eVar, j);
            } catch (IOException e2) {
                b.this.f3162e.l();
                y();
                throw e2;
            }
        }

        public final void y() {
            b bVar = b.this;
            int i = bVar.f3158a;
            if (i != 6) {
                if (i == 5) {
                    b.i(bVar, this.f3165b);
                    b.this.f3158a = 6;
                    return;
                }
                StringBuilder i2 = b.a.a.a.a.i("state: ");
                i2.append(b.this.f3158a);
                throw new IllegalStateException(i2.toString());
            }
        }
    }

    /* renamed from: e.j0.i.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class C0067b implements f.w {

        /* renamed from: b  reason: collision with root package name */
        public final k f3168b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f3169c;

        public C0067b() {
            this.f3168b = new k(b.this.f3164g.b());
        }

        @Override // f.w
        public z b() {
            return this.f3168b;
        }

        @Override // f.w, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (!this.f3169c) {
                this.f3169c = true;
                b.this.f3164g.q("0\r\n\r\n");
                b.i(b.this, this.f3168b);
                b.this.f3158a = 3;
            }
        }

        @Override // f.w
        public void d(f.e eVar, long j) {
            d.j.b.d.d(eVar, "source");
            if (!(!this.f3169c)) {
                throw new IllegalStateException("closed".toString());
            } else if (j != 0) {
                b.this.f3164g.f(j);
                b.this.f3164g.q("\r\n");
                b.this.f3164g.d(eVar, j);
                b.this.f3164g.q("\r\n");
            }
        }

        @Override // f.w, java.io.Flushable
        public synchronized void flush() {
            if (!this.f3169c) {
                b.this.f3164g.flush();
            }
        }
    }

    /* loaded from: classes.dex */
    public final class c extends a {

        /* renamed from: e  reason: collision with root package name */
        public long f3171e = -1;

        /* renamed from: f  reason: collision with root package name */
        public boolean f3172f = true;

        /* renamed from: g  reason: collision with root package name */
        public final x f3173g;
        public final /* synthetic */ b h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar, x xVar) {
            super();
            d.j.b.d.d(xVar, "url");
            this.h = bVar;
            this.f3173g = xVar;
        }

        @Override // f.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f3166c) {
                if (this.f3172f && !e.j0.c.g(this, 100, TimeUnit.MILLISECONDS)) {
                    this.h.f3162e.l();
                    y();
                }
                this.f3166c = true;
            }
        }

        @Override // e.j0.i.b.a, f.y
        public long g(f.e eVar, long j) {
            d.j.b.d.d(eVar, "sink");
            boolean z = true;
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            } else if (!(!this.f3166c)) {
                throw new IllegalStateException("closed".toString());
            } else if (!this.f3172f) {
                return -1L;
            } else {
                long j2 = this.f3171e;
                if (j2 == 0 || j2 == -1) {
                    if (j2 != -1) {
                        this.h.f3163f.o();
                    }
                    try {
                        this.f3171e = this.h.f3163f.u();
                        String o = this.h.f3163f.o();
                        if (o != null) {
                            String obj = d.m.e.x(o).toString();
                            if (this.f3171e >= 0) {
                                if (obj.length() <= 0) {
                                    z = false;
                                }
                                if (!z || d.m.e.v(obj, ";", false, 2)) {
                                    if (this.f3171e == 0) {
                                        this.f3172f = false;
                                        b bVar = this.h;
                                        bVar.f3160c = bVar.f3159b.a();
                                        a0 a0Var = this.h.f3161d;
                                        d.j.b.d.b(a0Var);
                                        p pVar = a0Var.k;
                                        x xVar = this.f3173g;
                                        w wVar = this.h.f3160c;
                                        d.j.b.d.b(wVar);
                                        e.j0.h.e.d(pVar, xVar, wVar);
                                        y();
                                    }
                                    if (!this.f3172f) {
                                        return -1L;
                                    }
                                }
                            }
                            throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f3171e + obj + '\"');
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                    } catch (NumberFormatException e2) {
                        throw new ProtocolException(e2.getMessage());
                    }
                }
                long g2 = super.g(eVar, Math.min(j, this.f3171e));
                if (g2 != -1) {
                    this.f3171e -= g2;
                    return g2;
                }
                this.h.f3162e.l();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                y();
                throw protocolException;
            }
        }
    }

    /* loaded from: classes.dex */
    public final class d extends a {

        /* renamed from: e  reason: collision with root package name */
        public long f3174e;

        public d(long j) {
            super();
            this.f3174e = j;
            if (j == 0) {
                y();
            }
        }

        @Override // f.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f3166c) {
                if (this.f3174e != 0 && !e.j0.c.g(this, 100, TimeUnit.MILLISECONDS)) {
                    b.this.f3162e.l();
                    y();
                }
                this.f3166c = true;
            }
        }

        @Override // e.j0.i.b.a, f.y
        public long g(f.e eVar, long j) {
            d.j.b.d.d(eVar, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            } else if (true ^ this.f3166c) {
                long j2 = this.f3174e;
                if (j2 == 0) {
                    return -1L;
                }
                long g2 = super.g(eVar, Math.min(j2, j));
                if (g2 != -1) {
                    long j3 = this.f3174e - g2;
                    this.f3174e = j3;
                    if (j3 == 0) {
                        y();
                    }
                    return g2;
                }
                b.this.f3162e.l();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                y();
                throw protocolException;
            } else {
                throw new IllegalStateException("closed".toString());
            }
        }
    }

    /* loaded from: classes.dex */
    public final class e implements f.w {

        /* renamed from: b  reason: collision with root package name */
        public final k f3176b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f3177c;

        public e() {
            this.f3176b = new k(b.this.f3164g.b());
        }

        @Override // f.w
        public z b() {
            return this.f3176b;
        }

        @Override // f.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f3177c) {
                this.f3177c = true;
                b.i(b.this, this.f3176b);
                b.this.f3158a = 3;
            }
        }

        @Override // f.w
        public void d(f.e eVar, long j) {
            d.j.b.d.d(eVar, "source");
            if (!this.f3177c) {
                e.j0.c.b(eVar.f3436c, 0L, j);
                b.this.f3164g.d(eVar, j);
                return;
            }
            throw new IllegalStateException("closed".toString());
        }

        @Override // f.w, java.io.Flushable
        public void flush() {
            if (!this.f3177c) {
                b.this.f3164g.flush();
            }
        }
    }

    /* loaded from: classes.dex */
    public final class f extends a {

        /* renamed from: e  reason: collision with root package name */
        public boolean f3179e;

        public f(b bVar) {
            super();
        }

        @Override // f.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f3166c) {
                if (!this.f3179e) {
                    y();
                }
                this.f3166c = true;
            }
        }

        @Override // e.j0.i.b.a, f.y
        public long g(f.e eVar, long j) {
            d.j.b.d.d(eVar, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            } else if (!(!this.f3166c)) {
                throw new IllegalStateException("closed".toString());
            } else if (this.f3179e) {
                return -1L;
            } else {
                long g2 = super.g(eVar, j);
                if (g2 != -1) {
                    return g2;
                }
                this.f3179e = true;
                y();
                return -1L;
            }
        }
    }

    public b(a0 a0Var, i iVar, g gVar, f.f fVar) {
        d.j.b.d.d(iVar, "connection");
        d.j.b.d.d(gVar, "source");
        d.j.b.d.d(fVar, "sink");
        this.f3161d = a0Var;
        this.f3162e = iVar;
        this.f3163f = gVar;
        this.f3164g = fVar;
        this.f3159b = new e.j0.i.a(gVar);
    }

    public static final void i(b bVar, k kVar) {
        bVar.getClass();
        z zVar = kVar.f3444e;
        z zVar2 = z.f3480d;
        d.j.b.d.d(zVar2, "delegate");
        kVar.f3444e = zVar2;
        zVar.a();
        zVar.b();
    }

    @Override // e.j0.h.d
    public void a() {
        this.f3164g.flush();
    }

    @Override // e.j0.h.d
    public void b(c0 c0Var) {
        d.j.b.d.d(c0Var, "request");
        Proxy.Type type = this.f3162e.q.f3018b.type();
        d.j.b.d.c(type, "connection.route().proxy.type()");
        d.j.b.d.d(c0Var, "request");
        d.j.b.d.d(type, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(c0Var.f2977c);
        sb.append(' ');
        x xVar = c0Var.f2976b;
        if (!xVar.f3406a && type == Proxy.Type.HTTP) {
            sb.append(xVar);
        } else {
            d.j.b.d.d(xVar, "url");
            String b2 = xVar.b();
            String d2 = xVar.d();
            if (d2 != null) {
                b2 = b2 + '?' + d2;
            }
            sb.append(b2);
        }
        sb.append(" HTTP/1.1");
        String sb2 = sb.toString();
        d.j.b.d.c(sb2, "StringBuilder().apply(builderAction).toString()");
        k(c0Var.f2978d, sb2);
    }

    @Override // e.j0.h.d
    public void c() {
        this.f3164g.flush();
    }

    @Override // e.j0.h.d
    public void cancel() {
        Socket socket = this.f3162e.f3111b;
        if (socket != null) {
            e.j0.c.d(socket);
        }
    }

    @Override // e.j0.h.d
    public f.w d(c0 c0Var, long j) {
        d.j.b.d.d(c0Var, "request");
        boolean z = true;
        if (d.m.e.d("chunked", c0Var.b("Transfer-Encoding"), true)) {
            if (this.f3158a != 1) {
                z = false;
            }
            if (z) {
                this.f3158a = 2;
                return new C0067b();
            }
            StringBuilder i = b.a.a.a.a.i("state: ");
            i.append(this.f3158a);
            throw new IllegalStateException(i.toString().toString());
        } else if (j != -1) {
            if (this.f3158a != 1) {
                z = false;
            }
            if (z) {
                this.f3158a = 2;
                return new e();
            }
            StringBuilder i2 = b.a.a.a.a.i("state: ");
            i2.append(this.f3158a);
            throw new IllegalStateException(i2.toString().toString());
        } else {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
    }

    @Override // e.j0.h.d
    public long e(e0 e0Var) {
        d.j.b.d.d(e0Var, "response");
        if (!e.j0.h.e.a(e0Var)) {
            return 0L;
        }
        if (d.m.e.d("chunked", e0.y(e0Var, "Transfer-Encoding", null, 2), true)) {
            return -1L;
        }
        return e.j0.c.j(e0Var);
    }

    @Override // e.j0.h.d
    public y f(e0 e0Var) {
        d.j.b.d.d(e0Var, "response");
        if (!e.j0.h.e.a(e0Var)) {
            return j(0L);
        }
        boolean z = true;
        if (d.m.e.d("chunked", e0.y(e0Var, "Transfer-Encoding", null, 2), true)) {
            x xVar = e0Var.f2993b.f2976b;
            if (this.f3158a != 4) {
                z = false;
            }
            if (z) {
                this.f3158a = 5;
                return new c(this, xVar);
            }
            StringBuilder i = b.a.a.a.a.i("state: ");
            i.append(this.f3158a);
            throw new IllegalStateException(i.toString().toString());
        }
        long j = e.j0.c.j(e0Var);
        if (j != -1) {
            return j(j);
        }
        if (this.f3158a != 4) {
            z = false;
        }
        if (z) {
            this.f3158a = 5;
            this.f3162e.l();
            return new f(this);
        }
        StringBuilder i2 = b.a.a.a.a.i("state: ");
        i2.append(this.f3158a);
        throw new IllegalStateException(i2.toString().toString());
    }

    @Override // e.j0.h.d
    public e0.a g(boolean z) {
        int i = this.f3158a;
        boolean z2 = true;
        if (!(i == 1 || i == 2 || i == 3)) {
            z2 = false;
        }
        if (z2) {
            try {
                j a2 = j.a(this.f3159b.b());
                e0.a aVar = new e0.a();
                aVar.f(a2.f3153a);
                aVar.f3001c = a2.f3154b;
                aVar.e(a2.f3155c);
                aVar.d(this.f3159b.a());
                if (z && a2.f3154b == 100) {
                    return null;
                }
                if (a2.f3154b == 100) {
                    this.f3158a = 3;
                    return aVar;
                }
                this.f3158a = 4;
                return aVar;
            } catch (EOFException e2) {
                throw new IOException(b.a.a.a.a.e("unexpected end of stream on ", this.f3162e.q.f3017a.f2948a.f()), e2);
            }
        } else {
            StringBuilder i2 = b.a.a.a.a.i("state: ");
            i2.append(this.f3158a);
            throw new IllegalStateException(i2.toString().toString());
        }
    }

    @Override // e.j0.h.d
    public i h() {
        return this.f3162e;
    }

    public final y j(long j) {
        if (this.f3158a == 4) {
            this.f3158a = 5;
            return new d(j);
        }
        StringBuilder i = b.a.a.a.a.i("state: ");
        i.append(this.f3158a);
        throw new IllegalStateException(i.toString().toString());
    }

    public final void k(w wVar, String str) {
        d.j.b.d.d(wVar, "headers");
        d.j.b.d.d(str, "requestLine");
        if (this.f3158a == 0) {
            this.f3164g.q(str).q("\r\n");
            int size = wVar.size();
            for (int i = 0; i < size; i++) {
                this.f3164g.q(wVar.b(i)).q(": ").q(wVar.d(i)).q("\r\n");
            }
            this.f3164g.q("\r\n");
            this.f3158a = 1;
            return;
        }
        StringBuilder i2 = b.a.a.a.a.i("state: ");
        i2.append(this.f3158a);
        throw new IllegalStateException(i2.toString().toString());
    }
}
