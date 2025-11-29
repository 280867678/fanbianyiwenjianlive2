package e.j0.j;

import d.j.b.d;
import e.w;
import f.e;
import f.y;
import f.z;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public long f3281a;

    /* renamed from: b  reason: collision with root package name */
    public long f3282b;

    /* renamed from: c  reason: collision with root package name */
    public long f3283c;

    /* renamed from: d  reason: collision with root package name */
    public long f3284d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayDeque<w> f3285e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3286f;

    /* renamed from: g  reason: collision with root package name */
    public final b f3287g;
    public final a h;
    public final c i = new c();
    public final c j = new c();
    public e.j0.j.b k;
    public IOException l;
    public final int m;
    public final f n;

    /* loaded from: classes.dex */
    public final class a implements f.w {

        /* renamed from: b  reason: collision with root package name */
        public final e f3288b = new e();

        /* renamed from: c  reason: collision with root package name */
        public boolean f3289c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f3290d;

        public a(boolean z) {
            this.f3290d = z;
        }

        @Override // f.w
        public z b() {
            return o.this.j;
        }

        @Override // f.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            o oVar = o.this;
            byte[] bArr = e.j0.c.f3038a;
            synchronized (oVar) {
                if (!this.f3289c) {
                    boolean z = false;
                    boolean z2 = o.this.f() == null;
                    o oVar2 = o.this;
                    if (!oVar2.h.f3290d) {
                        if (this.f3288b.f3436c > 0) {
                            z = true;
                        }
                        if (z) {
                            while (this.f3288b.f3436c > 0) {
                                y(true);
                            }
                        } else if (z2) {
                            oVar2.n.E(oVar2.m, true, null, 0L);
                        }
                    }
                    synchronized (o.this) {
                        this.f3289c = true;
                    }
                    o.this.n.A.flush();
                    o.this.a();
                }
            }
        }

        @Override // f.w
        public void d(e eVar, long j) {
            d.d(eVar, "source");
            byte[] bArr = e.j0.c.f3038a;
            this.f3288b.d(eVar, j);
            while (this.f3288b.f3436c >= 16384) {
                y(false);
            }
        }

        @Override // f.w, java.io.Flushable
        public void flush() {
            o oVar = o.this;
            byte[] bArr = e.j0.c.f3038a;
            synchronized (oVar) {
                o.this.b();
            }
            while (this.f3288b.f3436c > 0) {
                y(false);
                o.this.n.A.flush();
            }
        }

        public final void y(boolean z) {
            long min;
            o oVar;
            boolean z2;
            synchronized (o.this) {
                o.this.j.h();
                while (true) {
                    o oVar2 = o.this;
                    if (oVar2.f3283c < oVar2.f3284d || this.f3290d || this.f3289c || oVar2.f() != null) {
                        break;
                    }
                    o.this.l();
                }
                o.this.j.l();
                o.this.b();
                o oVar3 = o.this;
                min = Math.min(oVar3.f3284d - oVar3.f3283c, this.f3288b.f3436c);
                oVar = o.this;
                oVar.f3283c += min;
                if (z) {
                    if (min == this.f3288b.f3436c) {
                        z2 = true;
                    }
                }
                z2 = false;
            }
            oVar.j.h();
            try {
                o oVar4 = o.this;
                oVar4.n.E(oVar4.m, z2, this.f3288b, min);
            } finally {
                o.this.j.l();
            }
        }
    }

    /* loaded from: classes.dex */
    public final class b implements y {

        /* renamed from: b  reason: collision with root package name */
        public final e f3292b = new e();

        /* renamed from: c  reason: collision with root package name */
        public final e f3293c = new e();

        /* renamed from: d  reason: collision with root package name */
        public boolean f3294d;

        /* renamed from: e  reason: collision with root package name */
        public final long f3295e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f3296f;

        public b(long j, boolean z) {
            this.f3295e = j;
            this.f3296f = z;
        }

        @Override // f.y
        public z b() {
            return o.this.i;
        }

        @Override // f.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long j;
            synchronized (o.this) {
                this.f3294d = true;
                e eVar = this.f3293c;
                j = eVar.f3436c;
                eVar.j(j);
                o oVar = o.this;
                if (oVar != null) {
                    oVar.notifyAll();
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
            }
            if (j > 0) {
                y(j);
            }
            o.this.a();
        }

        /* JADX WARN: Code restructure failed: missing block: B:47:0x00b7, code lost:
            throw new java.io.IOException("stream closed");
         */
        @Override // f.y
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long g(f.e r17, long r18) {
            /*
                Method dump skipped, instructions count: 225
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: e.j0.j.o.b.g(f.e, long):long");
        }

        public final void y(long j) {
            o oVar = o.this;
            byte[] bArr = e.j0.c.f3038a;
            oVar.n.D(j);
        }
    }

    /* loaded from: classes.dex */
    public final class c extends f.b {
        public c() {
        }

        @Override // f.b
        public IOException j(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // f.b
        public void k() {
            o.this.e(e.j0.j.b.CANCEL);
            f fVar = o.this.n;
            synchronized (fVar) {
                long j = fVar.q;
                long j2 = fVar.p;
                if (j >= j2) {
                    fVar.p = j2 + 1;
                    fVar.s = System.nanoTime() + 1000000000;
                    e.j0.f.c cVar = fVar.j;
                    String g2 = b.a.a.a.a.g(new StringBuilder(), fVar.f3218e, " ping");
                    cVar.c(new l(g2, true, g2, true, fVar), 0L);
                }
            }
        }

        public final void l() {
            if (i()) {
                throw new SocketTimeoutException("timeout");
            }
        }
    }

    public o(int i, f fVar, boolean z, boolean z2, w wVar) {
        d.d(fVar, "connection");
        this.m = i;
        this.n = fVar;
        this.f3284d = fVar.u.a();
        ArrayDeque<w> arrayDeque = new ArrayDeque<>();
        this.f3285e = arrayDeque;
        this.f3287g = new b(fVar.t.a(), z2);
        this.h = new a(z);
        if (wVar != null) {
            if (!h()) {
                arrayDeque.add(wVar);
                return;
            }
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
        } else if (!h()) {
            throw new IllegalStateException("remotely-initiated streams should have headers".toString());
        }
    }

    public final void a() {
        boolean z;
        boolean i;
        byte[] bArr = e.j0.c.f3038a;
        synchronized (this) {
            b bVar = this.f3287g;
            if (!bVar.f3296f && bVar.f3294d) {
                a aVar = this.h;
                if (aVar.f3290d || aVar.f3289c) {
                    z = true;
                    i = i();
                }
            }
            z = false;
            i = i();
        }
        if (z) {
            c(e.j0.j.b.CANCEL, null);
        } else if (!i) {
            this.n.B(this.m);
        }
    }

    public final void b() {
        a aVar = this.h;
        if (aVar.f3289c) {
            throw new IOException("stream closed");
        } else if (aVar.f3290d) {
            throw new IOException("stream finished");
        } else if (this.k != null) {
            IOException iOException = this.l;
            if (iOException == null) {
                e.j0.j.b bVar = this.k;
                d.b(bVar);
                throw new u(bVar);
            }
        }
    }

    public final void c(e.j0.j.b bVar, IOException iOException) {
        d.d(bVar, "rstStatusCode");
        if (d(bVar, iOException)) {
            f fVar = this.n;
            int i = this.m;
            fVar.getClass();
            d.d(bVar, "statusCode");
            fVar.A.E(i, bVar);
        }
    }

    public final boolean d(e.j0.j.b bVar, IOException iOException) {
        byte[] bArr = e.j0.c.f3038a;
        synchronized (this) {
            if (this.k != null) {
                return false;
            }
            if (this.f3287g.f3296f && this.h.f3290d) {
                return false;
            }
            this.k = bVar;
            this.l = iOException;
            notifyAll();
            this.n.B(this.m);
            return true;
        }
    }

    public final void e(e.j0.j.b bVar) {
        d.d(bVar, "errorCode");
        if (d(bVar, null)) {
            this.n.G(this.m, bVar);
        }
    }

    public final synchronized e.j0.j.b f() {
        return this.k;
    }

    public final f.w g() {
        synchronized (this) {
            if (!(this.f3286f || h())) {
                throw new IllegalStateException("reply before requesting the sink".toString());
            }
        }
        return this.h;
    }

    public final boolean h() {
        return this.n.f3215b == ((this.m & 1) == 1);
    }

    public final synchronized boolean i() {
        if (this.k != null) {
            return false;
        }
        b bVar = this.f3287g;
        if (bVar.f3296f || bVar.f3294d) {
            a aVar = this.h;
            if (aVar.f3290d || aVar.f3289c) {
                if (this.f3286f) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f A[Catch: all -> 0x0035, TryCatch #0 {, blocks: (B:4:0x0008, B:8:0x0010, B:9:0x0016, B:11:0x001f, B:12:0x0023), top: B:19:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(e.w r3, boolean r4) {
        /*
            r2 = this;
            java.lang.String r0 = "headers"
            d.j.b.d.d(r3, r0)
            byte[] r0 = e.j0.c.f3038a
            monitor-enter(r2)
            boolean r0 = r2.f3286f     // Catch: all -> 0x0035
            r1 = 1
            if (r0 == 0) goto L_0x0016
            if (r4 != 0) goto L_0x0010
            goto L_0x0016
        L_0x0010:
            e.j0.j.o$b r3 = r2.f3287g     // Catch: all -> 0x0035
            r3.getClass()     // Catch: all -> 0x0035
            goto L_0x001d
        L_0x0016:
            r2.f3286f = r1     // Catch: all -> 0x0035
            java.util.ArrayDeque<e.w> r0 = r2.f3285e     // Catch: all -> 0x0035
            r0.add(r3)     // Catch: all -> 0x0035
        L_0x001d:
            if (r4 == 0) goto L_0x0023
            e.j0.j.o$b r3 = r2.f3287g     // Catch: all -> 0x0035
            r3.f3296f = r1     // Catch: all -> 0x0035
        L_0x0023:
            boolean r3 = r2.i()     // Catch: all -> 0x0035
            r2.notifyAll()     // Catch: all -> 0x0035
            monitor-exit(r2)
            if (r3 != 0) goto L_0x0034
            e.j0.j.f r3 = r2.n
            int r4 = r2.m
            r3.B(r4)
        L_0x0034:
            return
        L_0x0035:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.j.o.j(e.w, boolean):void");
    }

    public final synchronized void k(e.j0.j.b bVar) {
        d.d(bVar, "errorCode");
        if (this.k == null) {
            this.k = bVar;
            notifyAll();
        }
    }

    public final void l() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
