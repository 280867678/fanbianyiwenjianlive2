package e.j0.g;

import d.j.b.d;
import e.a0;
import e.c0;
import e.e0;
import e.f;
import e.j0.k.h;
import e.q;
import e.t;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class e implements f {

    /* renamed from: b  reason: collision with root package name */
    public final j f3099b;

    /* renamed from: c  reason: collision with root package name */
    public final t f3100c;

    /* renamed from: d  reason: collision with root package name */
    public final c f3101d;

    /* renamed from: f  reason: collision with root package name */
    public Object f3103f;

    /* renamed from: g  reason: collision with root package name */
    public d f3104g;
    public i h;
    public boolean i;
    public e.j0.g.c j;
    public boolean k;
    public boolean l;
    public volatile boolean n;
    public volatile e.j0.g.c o;
    public volatile i p;
    public final a0 q;
    public final c0 r;
    public final boolean s;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f3102e = new AtomicBoolean();
    public boolean m = true;

    /* loaded from: classes.dex */
    public final class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            new StringBuilder().append("OkHttp ");
            throw null;
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends WeakReference<e> {

        /* renamed from: a  reason: collision with root package name */
        public final Object f3105a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar, Object obj) {
            super(eVar);
            d.d(eVar, "referent");
            this.f3105a = obj;
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends f.b {
        public c() {
        }

        @Override // f.b
        public void k() {
            e.this.c();
        }
    }

    public e(a0 a0Var, c0 c0Var, boolean z) {
        d.d(a0Var, "client");
        d.d(c0Var, "originalRequest");
        this.q = a0Var;
        this.r = c0Var;
        this.s = z;
        this.f3099b = a0Var.f2956c.f3371a;
        this.f3100c = a0Var.f2959f.a(this);
        c cVar = new c();
        cVar.g(0, TimeUnit.MILLISECONDS);
        this.f3101d = cVar;
    }

    public final void a(i iVar) {
        d.d(iVar, "connection");
        byte[] bArr = e.j0.c.f3038a;
        if (this.h == null) {
            this.h = iVar;
            iVar.o.add(new b(this, this.f3103f));
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final <E extends IOException> E b(E e2) {
        InterruptedIOException interruptedIOException;
        Socket i;
        byte[] bArr = e.j0.c.f3038a;
        i iVar = this.h;
        if (iVar != null) {
            synchronized (iVar) {
                i = i();
            }
            if (this.h == null) {
                if (i != null) {
                    e.j0.c.d(i);
                }
                this.f3100c.getClass();
                d.d(this, "call");
                d.d(iVar, "connection");
            } else {
                if (!(i == null)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }
        if (!this.i && this.f3101d.i()) {
            InterruptedIOException interruptedIOException2 = new InterruptedIOException("timeout");
            interruptedIOException = interruptedIOException2;
            if (e2 != null) {
                interruptedIOException2.initCause(e2);
                interruptedIOException = interruptedIOException2;
            }
        } else {
            interruptedIOException = e2;
        }
        if (e2 != null) {
            t tVar = this.f3100c;
            d.b(interruptedIOException);
            tVar.getClass();
            d.d(this, "call");
            d.d(interruptedIOException, "ioe");
        } else {
            this.f3100c.getClass();
            d.d(this, "call");
        }
        return interruptedIOException;
    }

    public void c() {
        Socket socket;
        if (!this.n) {
            this.n = true;
            e.j0.g.c cVar = this.o;
            if (cVar != null) {
                cVar.f3081g.cancel();
            }
            i iVar = this.p;
            if (!(iVar == null || (socket = iVar.f3111b) == null)) {
                e.j0.c.d(socket);
            }
            this.f3100c.getClass();
            d.d(this, "call");
        }
    }

    public Object clone() {
        return new e(this.q, this.r, this.s);
    }

    public e0 d() {
        if (this.f3102e.compareAndSet(false, true)) {
            this.f3101d.h();
            h.a aVar = h.f3345c;
            this.f3103f = h.f3343a.g("response.body().close()");
            this.f3100c.getClass();
            d.d(this, "call");
            try {
                q qVar = this.q.f2955b;
                synchronized (qVar) {
                    d.d(this, "call");
                    qVar.f3394d.add(this);
                }
                return f();
            } finally {
                q qVar2 = this.q.f2955b;
                qVar2.getClass();
                d.d(this, "call");
                qVar2.a(qVar2.f3394d, this);
            }
        } else {
            throw new IllegalStateException("Already Executed".toString());
        }
    }

    public final void e(boolean z) {
        e.j0.g.c cVar;
        synchronized (this) {
            if (!this.m) {
                throw new IllegalStateException("released".toString());
            }
        }
        if (z && (cVar = this.o) != null) {
            cVar.f3081g.cancel();
            cVar.f3078d.g(cVar, true, true, null);
        }
        this.j = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final e.e0 f() {
        /*
            r10 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            e.a0 r0 = r10.q
            java.util.List<e.y> r0 = r0.f2957d
            b.b.a.a.a.b(r2, r0)
            e.j0.h.i r0 = new e.j0.h.i
            e.a0 r1 = r10.q
            r0.<init>(r1)
            r2.add(r0)
            e.j0.h.a r0 = new e.j0.h.a
            e.a0 r1 = r10.q
            e.p r1 = r1.k
            r0.<init>(r1)
            r2.add(r0)
            e.j0.e.a r0 = new e.j0.e.a
            e.a0 r1 = r10.q
            r1.getClass()
            r0.<init>()
            r2.add(r0)
            e.j0.g.a r0 = e.j0.g.a.f3070a
            r2.add(r0)
            boolean r0 = r10.s
            if (r0 != 0) goto L_0x003f
            e.a0 r0 = r10.q
            java.util.List<e.y> r0 = r0.f2958e
            b.b.a.a.a.b(r2, r0)
        L_0x003f:
            e.j0.h.b r0 = new e.j0.h.b
            boolean r1 = r10.s
            r0.<init>(r1)
            r2.add(r0)
            e.j0.h.g r9 = new e.j0.h.g
            r3 = 0
            r4 = 0
            e.c0 r5 = r10.r
            e.a0 r0 = r10.q
            int r6 = r0.w
            int r7 = r0.x
            int r8 = r0.y
            r0 = r9
            r1 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = 0
            r1 = 0
            e.c0 r2 = r10.r     // Catch: all -> 0x0077, IOException -> 0x0079
            e.e0 r2 = r9.b(r2)     // Catch: all -> 0x0077, IOException -> 0x0079
            boolean r3 = r10.n     // Catch: all -> 0x0077, IOException -> 0x0079
            if (r3 != 0) goto L_0x006c
            r10.h(r1)
            return r2
        L_0x006c:
            e.j0.c.c(r2)     // Catch: all -> 0x0077, IOException -> 0x0079
            java.io.IOException r2 = new java.io.IOException     // Catch: all -> 0x0077, IOException -> 0x0079
            java.lang.String r3 = "Canceled"
            r2.<init>(r3)     // Catch: all -> 0x0077, IOException -> 0x0079
            throw r2     // Catch: all -> 0x0077, IOException -> 0x0079
        L_0x0077:
            r2 = move-exception
            goto L_0x008c
        L_0x0079:
            r0 = move-exception
            java.io.IOException r0 = r10.h(r0)     // Catch: all -> 0x0089
            if (r0 != 0) goto L_0x0088
            java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch: all -> 0x0089
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Throwable"
            r0.<init>(r2)     // Catch: all -> 0x0089
            throw r0     // Catch: all -> 0x0089
        L_0x0088:
            throw r0     // Catch: all -> 0x0089
        L_0x0089:
            r0 = move-exception
            r2 = r0
            r0 = 1
        L_0x008c:
            if (r0 != 0) goto L_0x0091
            r10.h(r1)
        L_0x0091:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.g.e.f():e.e0");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0023 A[Catch: all -> 0x0019, TryCatch #1 {all -> 0x0019, blocks: (B:8:0x0014, B:14:0x001d, B:17:0x0023, B:19:0x0027, B:20:0x0029, B:22:0x002d, B:27:0x0036, B:29:0x003a), top: B:50:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0027 A[Catch: all -> 0x0019, TryCatch #1 {all -> 0x0019, blocks: (B:8:0x0014, B:14:0x001d, B:17:0x0023, B:19:0x0027, B:20:0x0029, B:22:0x002d, B:27:0x0036, B:29:0x003a), top: B:50:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <E extends java.io.IOException> E g(e.j0.g.c r3, boolean r4, boolean r5, E r6) {
        /*
            r2 = this;
            java.lang.String r0 = "exchange"
            d.j.b.d.d(r3, r0)
            e.j0.g.c r0 = r2.o
            boolean r3 = d.j.b.d.a(r3, r0)
            r0 = 1
            r3 = r3 ^ r0
            if (r3 == 0) goto L_0x0010
            return r6
        L_0x0010:
            monitor-enter(r2)
            r3 = 0
            if (r4 == 0) goto L_0x001b
            boolean r1 = r2.k     // Catch: all -> 0x0019
            if (r1 != 0) goto L_0x0021
            goto L_0x001b
        L_0x0019:
            r3 = move-exception
            goto L_0x0042
        L_0x001b:
            if (r5 == 0) goto L_0x0044
            boolean r1 = r2.l     // Catch: all -> 0x0019
            if (r1 == 0) goto L_0x0044
        L_0x0021:
            if (r4 == 0) goto L_0x0025
            r2.k = r3     // Catch: all -> 0x0019
        L_0x0025:
            if (r5 == 0) goto L_0x0029
            r2.l = r3     // Catch: all -> 0x0019
        L_0x0029:
            boolean r4 = r2.k     // Catch: all -> 0x0019
            if (r4 != 0) goto L_0x0033
            boolean r5 = r2.l     // Catch: all -> 0x0019
            if (r5 != 0) goto L_0x0033
            r5 = 1
            goto L_0x0034
        L_0x0033:
            r5 = 0
        L_0x0034:
            if (r4 != 0) goto L_0x003f
            boolean r4 = r2.l     // Catch: all -> 0x0019
            if (r4 != 0) goto L_0x003f
            boolean r4 = r2.m     // Catch: all -> 0x0019
            if (r4 != 0) goto L_0x003f
            r3 = 1
        L_0x003f:
            r4 = r3
            r3 = r5
            goto L_0x0045
        L_0x0042:
            monitor-exit(r2)
            throw r3
        L_0x0044:
            r4 = 0
        L_0x0045:
            monitor-exit(r2)
            if (r3 == 0) goto L_0x005a
            r3 = 0
            r2.o = r3
            e.j0.g.i r3 = r2.h
            if (r3 == 0) goto L_0x005a
            monitor-enter(r3)
            int r5 = r3.l     // Catch: all -> 0x0057
            int r5 = r5 + r0
            r3.l = r5     // Catch: all -> 0x0057
            monitor-exit(r3)
            goto L_0x005a
        L_0x0057:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        L_0x005a:
            if (r4 == 0) goto L_0x0061
            java.io.IOException r3 = r2.b(r6)
            return r3
        L_0x0061:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.g.e.g(e.j0.g.c, boolean, boolean, java.io.IOException):java.io.IOException");
    }

    public final IOException h(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.m) {
                this.m = false;
                if (!this.k) {
                    if (!this.l) {
                        z = true;
                    }
                }
            }
        }
        return z ? b(iOException) : iOException;
    }

    public final Socket i() {
        i iVar = this.h;
        d.b(iVar);
        byte[] bArr = e.j0.c.f3038a;
        List<Reference<e>> list = iVar.o;
        Iterator<Reference<e>> it = list.iterator();
        boolean z = false;
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (d.a(it.next().get(), this)) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            list.remove(i);
            this.h = null;
            if (list.isEmpty()) {
                iVar.p = System.nanoTime();
                j jVar = this.f3099b;
                jVar.getClass();
                d.d(iVar, "connection");
                byte[] bArr2 = e.j0.c.f3038a;
                if (iVar.i || jVar.f3121e == 0) {
                    iVar.i = true;
                    jVar.f3120d.remove(iVar);
                    if (jVar.f3120d.isEmpty()) {
                        jVar.f3118b.a();
                    }
                    z = true;
                } else {
                    jVar.f3118b.c(jVar.f3119c, 0L);
                }
                if (z) {
                    Socket socket = iVar.f3112c;
                    d.b(socket);
                    return socket;
                }
            }
            return null;
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
