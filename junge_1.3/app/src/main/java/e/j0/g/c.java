package e.j0.g;

import e.c0;
import e.d0;
import e.e0;
import e.g0;
import e.j0.h.d;
import e.j0.h.h;
import e.t;
import f.e;
import f.i;
import f.j;
import f.w;
import f.y;
import java.io.IOException;
import java.net.ProtocolException;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3075a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3076b;

    /* renamed from: c  reason: collision with root package name */
    public final i f3077c;

    /* renamed from: d  reason: collision with root package name */
    public final e f3078d;

    /* renamed from: e  reason: collision with root package name */
    public final t f3079e;

    /* renamed from: f  reason: collision with root package name */
    public final d f3080f;

    /* renamed from: g  reason: collision with root package name */
    public final d f3081g;

    /* loaded from: classes.dex */
    public final class a extends i {

        /* renamed from: c  reason: collision with root package name */
        public boolean f3082c;

        /* renamed from: d  reason: collision with root package name */
        public long f3083d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f3084e;

        /* renamed from: f  reason: collision with root package name */
        public final long f3085f;

        /* renamed from: g  reason: collision with root package name */
        public final /* synthetic */ c f3086g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, w wVar, long j) {
            super(wVar);
            d.j.b.d.d(wVar, "delegate");
            this.f3086g = cVar;
            this.f3085f = j;
        }

        @Override // f.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f3084e) {
                this.f3084e = true;
                long j = this.f3085f;
                if (j == -1 || this.f3083d == j) {
                    try {
                        this.f3442b.close();
                        y(null);
                    } catch (IOException e2) {
                        throw y(e2);
                    }
                } else {
                    throw new ProtocolException("unexpected end of stream");
                }
            }
        }

        @Override // f.w
        public void d(e eVar, long j) {
            d.j.b.d.d(eVar, "source");
            if (!this.f3084e) {
                long j2 = this.f3085f;
                if (j2 == -1 || this.f3083d + j <= j2) {
                    try {
                        d.j.b.d.d(eVar, "source");
                        this.f3442b.d(eVar, j);
                        this.f3083d += j;
                    } catch (IOException e2) {
                        throw y(e2);
                    }
                } else {
                    StringBuilder i = b.a.a.a.a.i("expected ");
                    i.append(this.f3085f);
                    i.append(" bytes but received ");
                    i.append(this.f3083d + j);
                    throw new ProtocolException(i.toString());
                }
            } else {
                throw new IllegalStateException("closed".toString());
            }
        }

        @Override // f.w, java.io.Flushable
        public void flush() {
            try {
                this.f3442b.flush();
            } catch (IOException e2) {
                throw y(e2);
            }
        }

        public final <E extends IOException> E y(E e2) {
            if (this.f3082c) {
                return e2;
            }
            this.f3082c = true;
            return (E) this.f3086g.a(this.f3083d, false, true, e2);
        }
    }

    /* loaded from: classes.dex */
    public final class b extends j {

        /* renamed from: c  reason: collision with root package name */
        public long f3087c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f3088d = true;

        /* renamed from: e  reason: collision with root package name */
        public boolean f3089e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f3090f;

        /* renamed from: g  reason: collision with root package name */
        public final long f3091g;
        public final /* synthetic */ c h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar, y yVar, long j) {
            super(yVar);
            d.j.b.d.d(yVar, "delegate");
            this.h = cVar;
            this.f3091g = j;
            if (j == 0) {
                y(null);
            }
        }

        @Override // f.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f3090f) {
                this.f3090f = true;
                try {
                    this.f3443b.close();
                    y(null);
                } catch (IOException e2) {
                    throw y(e2);
                }
            }
        }

        @Override // f.y
        public long g(e eVar, long j) {
            d.j.b.d.d(eVar, "sink");
            if (!this.f3090f) {
                try {
                    long g2 = this.f3443b.g(eVar, j);
                    if (this.f3088d) {
                        this.f3088d = false;
                        c cVar = this.h;
                        t tVar = cVar.f3079e;
                        e eVar2 = cVar.f3078d;
                        tVar.getClass();
                        d.j.b.d.d(eVar2, "call");
                    }
                    if (g2 == -1) {
                        y(null);
                        return -1L;
                    }
                    long j2 = this.f3087c + g2;
                    long j3 = this.f3091g;
                    if (j3 != -1 && j2 > j3) {
                        throw new ProtocolException("expected " + this.f3091g + " bytes but received " + j2);
                    }
                    this.f3087c = j2;
                    if (j2 == j3) {
                        y(null);
                    }
                    return g2;
                } catch (IOException e2) {
                    throw y(e2);
                }
            } else {
                throw new IllegalStateException("closed".toString());
            }
        }

        public final <E extends IOException> E y(E e2) {
            if (this.f3089e) {
                return e2;
            }
            this.f3089e = true;
            if (e2 == null && this.f3088d) {
                this.f3088d = false;
                c cVar = this.h;
                t tVar = cVar.f3079e;
                e eVar = cVar.f3078d;
                tVar.getClass();
                d.j.b.d.d(eVar, "call");
            }
            return (E) this.h.a(this.f3087c, true, false, e2);
        }
    }

    public c(e eVar, t tVar, d dVar, d dVar2) {
        d.j.b.d.d(eVar, "call");
        d.j.b.d.d(tVar, "eventListener");
        d.j.b.d.d(dVar, "finder");
        d.j.b.d.d(dVar2, "codec");
        this.f3078d = eVar;
        this.f3079e = tVar;
        this.f3080f = dVar;
        this.f3081g = dVar2;
        this.f3077c = dVar2.h();
    }

    public final <E extends IOException> E a(long j, boolean z, boolean z2, E e2) {
        if (e2 != null) {
            f(e2);
        }
        if (z2) {
            t tVar = this.f3079e;
            e eVar = this.f3078d;
            if (e2 != null) {
                tVar.b(eVar, e2);
            } else {
                tVar.getClass();
                d.j.b.d.d(eVar, "call");
            }
        }
        if (z) {
            if (e2 != null) {
                this.f3079e.c(this.f3078d, e2);
            } else {
                t tVar2 = this.f3079e;
                e eVar2 = this.f3078d;
                tVar2.getClass();
                d.j.b.d.d(eVar2, "call");
            }
        }
        return (E) this.f3078d.g(this, z2, z, e2);
    }

    public final w b(c0 c0Var, boolean z) {
        d.j.b.d.d(c0Var, "request");
        this.f3075a = z;
        d0 d0Var = c0Var.f2979e;
        d.j.b.d.b(d0Var);
        long a2 = d0Var.a();
        t tVar = this.f3079e;
        e eVar = this.f3078d;
        tVar.getClass();
        d.j.b.d.d(eVar, "call");
        return new a(this, this.f3081g.d(c0Var, a2), a2);
    }

    public final g0 c(e0 e0Var) {
        d.j.b.d.d(e0Var, "response");
        try {
            String y = e0.y(e0Var, "Content-Type", null, 2);
            long e2 = this.f3081g.e(e0Var);
            return new h(y, e2, b.b.a.a.a.g(new b(this, this.f3081g.f(e0Var), e2)));
        } catch (IOException e3) {
            this.f3079e.c(this.f3078d, e3);
            f(e3);
            throw e3;
        }
    }

    public final e0.a d(boolean z) {
        try {
            e0.a g2 = this.f3081g.g(z);
            if (g2 != null) {
                d.j.b.d.d(this, "deferredTrailers");
                g2.m = this;
            }
            return g2;
        } catch (IOException e2) {
            this.f3079e.c(this.f3078d, e2);
            f(e2);
            throw e2;
        }
    }

    public final void e() {
        t tVar = this.f3079e;
        e eVar = this.f3078d;
        tVar.getClass();
        d.j.b.d.d(eVar, "call");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
        if (r6 > 1) goto L_0x002a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(java.io.IOException r6) {
        /*
            r5 = this;
            r0 = 1
            r5.f3076b = r0
            e.j0.g.d r1 = r5.f3080f
            r1.c(r6)
            e.j0.h.d r1 = r5.f3081g
            e.j0.g.i r1 = r1.h()
            e.j0.g.e r2 = r5.f3078d
            monitor-enter(r1)
            java.lang.String r3 = "call"
            d.j.b.d.d(r2, r3)     // Catch: all -> 0x0058
            boolean r3 = r6 instanceof e.j0.j.u     // Catch: all -> 0x0058
            if (r3 == 0) goto L_0x003a
            r3 = r6
            e.j0.j.u r3 = (e.j0.j.u) r3     // Catch: all -> 0x0058
            e.j0.j.b r3 = r3.f3314b     // Catch: all -> 0x0058
            e.j0.j.b r4 = e.j0.j.b.REFUSED_STREAM     // Catch: all -> 0x0058
            if (r3 != r4) goto L_0x002d
            int r6 = r1.m     // Catch: all -> 0x0058
            int r6 = r6 + r0
            r1.m = r6     // Catch: all -> 0x0058
            if (r6 <= r0) goto L_0x0056
        L_0x002a:
            r1.i = r0     // Catch: all -> 0x0058
            goto L_0x0051
        L_0x002d:
            e.j0.j.u r6 = (e.j0.j.u) r6     // Catch: all -> 0x0058
            e.j0.j.b r6 = r6.f3314b     // Catch: all -> 0x0058
            e.j0.j.b r3 = e.j0.j.b.CANCEL     // Catch: all -> 0x0058
            if (r6 != r3) goto L_0x002a
            boolean r6 = r2.n     // Catch: all -> 0x0058
            if (r6 == 0) goto L_0x002a
            goto L_0x0056
        L_0x003a:
            boolean r3 = r1.j()     // Catch: all -> 0x0058
            if (r3 == 0) goto L_0x0044
            boolean r3 = r6 instanceof e.j0.j.a     // Catch: all -> 0x0058
            if (r3 == 0) goto L_0x0056
        L_0x0044:
            r1.i = r0     // Catch: all -> 0x0058
            int r3 = r1.l     // Catch: all -> 0x0058
            if (r3 != 0) goto L_0x0056
            e.a0 r2 = r2.q     // Catch: all -> 0x0058
            e.h0 r3 = r1.q     // Catch: all -> 0x0058
            r1.d(r2, r3, r6)     // Catch: all -> 0x0058
        L_0x0051:
            int r6 = r1.k     // Catch: all -> 0x0058
            int r6 = r6 + r0
            r1.k = r6     // Catch: all -> 0x0058
        L_0x0056:
            monitor-exit(r1)
            return
        L_0x0058:
            r6 = move-exception
            monitor-exit(r1)
            goto L_0x005c
        L_0x005b:
            throw r6
        L_0x005c:
            goto L_0x005b
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.g.c.f(java.io.IOException):void");
    }

    public final void g(c0 c0Var) {
        d.j.b.d.d(c0Var, "request");
        try {
            t tVar = this.f3079e;
            e eVar = this.f3078d;
            tVar.getClass();
            d.j.b.d.d(eVar, "call");
            this.f3081g.b(c0Var);
            t tVar2 = this.f3079e;
            e eVar2 = this.f3078d;
            tVar2.getClass();
            d.j.b.d.d(eVar2, "call");
            d.j.b.d.d(c0Var, "request");
        } catch (IOException e2) {
            this.f3079e.b(this.f3078d, e2);
            f(e2);
            throw e2;
        }
    }
}
