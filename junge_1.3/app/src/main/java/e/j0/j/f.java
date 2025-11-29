package e.j0.j;

import e.j0.j.n;
import e.j0.k.h;
import f.g;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class f implements Closeable {
    public static final t D;
    public static final f E = null;
    public final p A;
    public final d B;
    public final Set<Integer> C;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3215b;

    /* renamed from: c  reason: collision with root package name */
    public final c f3216c;

    /* renamed from: d  reason: collision with root package name */
    public final Map<Integer, o> f3217d = new LinkedHashMap();

    /* renamed from: e  reason: collision with root package name */
    public final String f3218e;

    /* renamed from: f  reason: collision with root package name */
    public int f3219f;

    /* renamed from: g  reason: collision with root package name */
    public int f3220g;
    public boolean h;
    public final e.j0.f.d i;
    public final e.j0.f.c j;
    public final e.j0.f.c k;
    public final e.j0.f.c l;
    public final s m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public final t t;
    public t u;
    public long v;
    public long w;
    public long x;
    public long y;
    public final Socket z;

    /* loaded from: classes.dex */
    public static final class a extends e.j0.f.a {

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ f f3221e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ long f3222f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, f fVar, long j) {
            super(str2, true);
            this.f3221e = fVar;
            this.f3222f = j;
        }

        @Override // e.j0.f.a
        public long a() {
            f fVar;
            boolean z;
            synchronized (this.f3221e) {
                fVar = this.f3221e;
                long j = fVar.o;
                long j2 = fVar.n;
                if (j < j2) {
                    z = true;
                } else {
                    fVar.n = j2 + 1;
                    z = false;
                }
            }
            if (z) {
                e.j0.j.b bVar = e.j0.j.b.PROTOCOL_ERROR;
                fVar.y(bVar, bVar, null);
                return -1L;
            }
            fVar.F(false, 1, 0);
            return this.f3222f;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public Socket f3223a;

        /* renamed from: b  reason: collision with root package name */
        public String f3224b;

        /* renamed from: c  reason: collision with root package name */
        public g f3225c;

        /* renamed from: d  reason: collision with root package name */
        public f.f f3226d;

        /* renamed from: e  reason: collision with root package name */
        public c f3227e = c.f3230a;

        /* renamed from: f  reason: collision with root package name */
        public s f3228f = s.f3311a;

        /* renamed from: g  reason: collision with root package name */
        public int f3229g;
        public boolean h;
        public final e.j0.f.d i;

        public b(boolean z, e.j0.f.d dVar) {
            d.j.b.d.d(dVar, "taskRunner");
            this.h = z;
            this.i = dVar;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        public static final c f3230a = new a();

        /* loaded from: classes.dex */
        public static final class a extends c {
            @Override // e.j0.j.f.c
            public void b(o oVar) {
                d.j.b.d.d(oVar, "stream");
                oVar.c(e.j0.j.b.REFUSED_STREAM, null);
            }
        }

        public void a(f fVar, t tVar) {
            d.j.b.d.d(fVar, "connection");
            d.j.b.d.d(tVar, "settings");
        }

        public abstract void b(o oVar);
    }

    /* loaded from: classes.dex */
    public final class d implements n.b, d.j.a.a<d.f> {

        /* renamed from: b  reason: collision with root package name */
        public final n f3231b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ f f3232c;

        /* loaded from: classes.dex */
        public static final class a extends e.j0.f.a {

            /* renamed from: e  reason: collision with root package name */
            public final /* synthetic */ o f3233e;

            /* renamed from: f  reason: collision with root package name */
            public final /* synthetic */ d f3234f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z, String str2, boolean z2, o oVar, d dVar, o oVar2, int i, List list, boolean z3) {
                super(str2, z2);
                this.f3233e = oVar;
                this.f3234f = dVar;
            }

            @Override // e.j0.f.a
            public long a() {
                try {
                    this.f3234f.f3232c.f3216c.b(this.f3233e);
                    return -1L;
                } catch (IOException e2) {
                    h.a aVar = h.f3345c;
                    h hVar = h.f3343a;
                    StringBuilder i = b.a.a.a.a.i("Http2Connection.Listener failure for ");
                    i.append(this.f3234f.f3232c.f3218e);
                    hVar.i(i.toString(), 4, e2);
                    try {
                        this.f3233e.c(e.j0.j.b.PROTOCOL_ERROR, e2);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* loaded from: classes.dex */
        public static final class b extends e.j0.f.a {

            /* renamed from: e  reason: collision with root package name */
            public final /* synthetic */ d f3235e;

            /* renamed from: f  reason: collision with root package name */
            public final /* synthetic */ int f3236f;

            /* renamed from: g  reason: collision with root package name */
            public final /* synthetic */ int f3237g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z, String str2, boolean z2, d dVar, int i, int i2) {
                super(str2, z2);
                this.f3235e = dVar;
                this.f3236f = i;
                this.f3237g = i2;
            }

            @Override // e.j0.f.a
            public long a() {
                this.f3235e.f3232c.F(true, this.f3236f, this.f3237g);
                return -1L;
            }
        }

        /* loaded from: classes.dex */
        public static final class c extends e.j0.f.a {

            /* renamed from: e  reason: collision with root package name */
            public final /* synthetic */ d f3238e;

            /* renamed from: f  reason: collision with root package name */
            public final /* synthetic */ boolean f3239f;

            /* renamed from: g  reason: collision with root package name */
            public final /* synthetic */ t f3240g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z, String str2, boolean z2, d dVar, boolean z3, t tVar) {
                super(str2, z2);
                this.f3238e = dVar;
                this.f3239f = z3;
                this.f3240g = tVar;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(9:(2:15|(11:17|21|22|60|23|24|58|25|28|29|(4:31|(3:33|ee|39)|63|64)(1:42))(2:18|19))|60|23|24|58|25|28|29|(0)(0)) */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x00d6, code lost:
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x00d7, code lost:
                r2 = r13.f3232c;
                r3 = e.j0.j.b.PROTOCOL_ERROR;
                r2.y(r3, r3, r0);
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00e5  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x0104 A[ORIG_RETURN, RETURN] */
            /* JADX WARN: Type inference failed for: r3v0, types: [e.j0.j.t, T] */
            /* JADX WARN: Type inference failed for: r3v15 */
            /* JADX WARN: Type inference failed for: r3v16 */
            /* JADX WARN: Unknown variable types count: 1 */
            @Override // e.j0.f.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public long a() {
                /*
                    Method dump skipped, instructions count: 281
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: e.j0.j.f.d.c.a():long");
            }
        }

        public d(f fVar, n nVar) {
            d.j.b.d.d(nVar, "reader");
            this.f3232c = fVar;
            this.f3231b = nVar;
        }

        @Override // e.j0.j.n.b
        public void a(boolean z, int i, int i2, List<e.j0.j.c> list) {
            d.j.b.d.d(list, "headerBlock");
            if (this.f3232c.A(i)) {
                f fVar = this.f3232c;
                fVar.getClass();
                d.j.b.d.d(list, "requestHeaders");
                String str = fVar.f3218e + '[' + i + "] onHeaders";
                fVar.k.c(new i(str, true, str, true, fVar, i, list, z), 0L);
                return;
            }
            synchronized (this.f3232c) {
                o z2 = this.f3232c.z(i);
                if (z2 == null) {
                    f fVar2 = this.f3232c;
                    if (!fVar2.h) {
                        if (i > fVar2.f3219f) {
                            if (i % 2 != fVar2.f3220g % 2) {
                                o oVar = new o(i, this.f3232c, false, z, e.j0.c.u(list));
                                f fVar3 = this.f3232c;
                                fVar3.f3219f = i;
                                fVar3.f3217d.put(Integer.valueOf(i), oVar);
                                String str2 = this.f3232c.f3218e + '[' + i + "] onStream";
                                this.f3232c.i.f().c(new a(str2, true, str2, true, oVar, this, z2, i, list, z), 0L);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                z2.j(e.j0.c.u(list), z);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [e.j0.j.b] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [d.f] */
        @Override // d.j.a.a
        public d.f b() {
            Throwable th;
            e.j0.j.b bVar;
            e.j0.j.b bVar2 = e.j0.j.b.INTERNAL_ERROR;
            IOException e2 = null;
            try {
                try {
                    this.f3231b.z(this);
                    while (this.f3231b.y(false, this)) {
                    }
                    e.j0.j.b bVar3 = e.j0.j.b.NO_ERROR;
                    try {
                        this.f3232c.y(bVar3, e.j0.j.b.CANCEL, null);
                        bVar = bVar3;
                    } catch (IOException e3) {
                        e2 = e3;
                        e.j0.j.b bVar4 = e.j0.j.b.PROTOCOL_ERROR;
                        f fVar = this.f3232c;
                        fVar.y(bVar4, bVar4, e2);
                        bVar = fVar;
                        e.j0.c.c(this.f3231b);
                        bVar2 = d.f.f2885a;
                        return bVar2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    this.f3232c.y(bVar, bVar2, e2);
                    e.j0.c.c(this.f3231b);
                    throw th;
                }
            } catch (IOException e4) {
                e2 = e4;
            } catch (Throwable th3) {
                th = th3;
                bVar = bVar2;
                this.f3232c.y(bVar, bVar2, e2);
                e.j0.c.c(this.f3231b);
                throw th;
            }
            e.j0.c.c(this.f3231b);
            bVar2 = d.f.f2885a;
            return bVar2;
        }

        @Override // e.j0.j.n.b
        public void c() {
        }

        @Override // e.j0.j.n.b
        public void d(int i, long j) {
            Object obj;
            if (i == 0) {
                Object obj2 = this.f3232c;
                synchronized (obj2) {
                    f fVar = this.f3232c;
                    fVar.y += j;
                    fVar.notifyAll();
                    obj = obj2;
                }
            } else {
                o z = this.f3232c.z(i);
                if (z != null) {
                    synchronized (z) {
                        z.f3284d += j;
                        obj = z;
                        if (j > 0) {
                            z.notifyAll();
                            obj = z;
                        }
                    }
                } else {
                    return;
                }
            }
        }

        @Override // e.j0.j.n.b
        public void e(boolean z, t tVar) {
            d.j.b.d.d(tVar, "settings");
            e.j0.f.c cVar = this.f3232c.j;
            String g2 = b.a.a.a.a.g(new StringBuilder(), this.f3232c.f3218e, " applyAndAckSettings");
            cVar.c(new c(g2, true, g2, true, this, z, tVar), 0L);
        }

        @Override // e.j0.j.n.b
        public void f(int i, int i2, List<e.j0.j.c> list) {
            d.j.b.d.d(list, "requestHeaders");
            f fVar = this.f3232c;
            fVar.getClass();
            d.j.b.d.d(list, "requestHeaders");
            synchronized (fVar) {
                if (fVar.C.contains(Integer.valueOf(i2))) {
                    fVar.G(i2, e.j0.j.b.PROTOCOL_ERROR);
                    return;
                }
                fVar.C.add(Integer.valueOf(i2));
                String str = fVar.f3218e + '[' + i2 + "] onRequest";
                fVar.k.c(new j(str, true, str, true, fVar, i2, list), 0L);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x00f1, code lost:
            throw new java.lang.NullPointerException("null cannot be cast to non-null type java.lang.Object");
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0108, code lost:
            if (r18 == false) goto L_?;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x010a, code lost:
            r3.j(e.j0.c.f3039b, true);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x010f, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:?, code lost:
            return;
         */
        @Override // e.j0.j.n.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void g(boolean r18, int r19, f.g r20, int r21) {
            /*
                Method dump skipped, instructions count: 272
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: e.j0.j.f.d.g(boolean, int, f.g, int):void");
        }

        @Override // e.j0.j.n.b
        public void h(boolean z, int i, int i2) {
            if (z) {
                synchronized (this.f3232c) {
                    if (i == 1) {
                        this.f3232c.o++;
                    } else if (i == 2) {
                        this.f3232c.q++;
                    } else if (i == 3) {
                        f fVar = this.f3232c;
                        fVar.r++;
                        fVar.notifyAll();
                    }
                }
                return;
            }
            e.j0.f.c cVar = this.f3232c.j;
            String g2 = b.a.a.a.a.g(new StringBuilder(), this.f3232c.f3218e, " ping");
            cVar.c(new b(g2, true, g2, true, this, i, i2), 0L);
        }

        @Override // e.j0.j.n.b
        public void i(int i, e.j0.j.b bVar, f.h hVar) {
            int i2;
            o[] oVarArr;
            d.j.b.d.d(bVar, "errorCode");
            d.j.b.d.d(hVar, "debugData");
            hVar.c();
            synchronized (this.f3232c) {
                Object[] array = this.f3232c.f3217d.values().toArray(new o[0]);
                if (array != null) {
                    oVarArr = (o[]) array;
                    this.f3232c.h = true;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            for (o oVar : oVarArr) {
                if (oVar.m > i && oVar.h()) {
                    oVar.k(e.j0.j.b.REFUSED_STREAM);
                    this.f3232c.B(oVar.m);
                }
            }
        }

        @Override // e.j0.j.n.b
        public void j(int i, int i2, int i3, boolean z) {
        }

        @Override // e.j0.j.n.b
        public void k(int i, e.j0.j.b bVar) {
            d.j.b.d.d(bVar, "errorCode");
            if (this.f3232c.A(i)) {
                f fVar = this.f3232c;
                fVar.getClass();
                d.j.b.d.d(bVar, "errorCode");
                String str = fVar.f3218e + '[' + i + "] onReset";
                fVar.k.c(new k(str, true, str, true, fVar, i, bVar), 0L);
                return;
            }
            o B = this.f3232c.B(i);
            if (B != null) {
                B.k(bVar);
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class e extends e.j0.f.a {

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ f f3241e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ int f3242f;

        /* renamed from: g  reason: collision with root package name */
        public final /* synthetic */ e.j0.j.b f3243g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, boolean z, String str2, boolean z2, f fVar, int i, e.j0.j.b bVar) {
            super(str2, z2);
            this.f3241e = fVar;
            this.f3242f = i;
            this.f3243g = bVar;
        }

        @Override // e.j0.f.a
        public long a() {
            try {
                f fVar = this.f3241e;
                int i = this.f3242f;
                e.j0.j.b bVar = this.f3243g;
                fVar.getClass();
                d.j.b.d.d(bVar, "statusCode");
                fVar.A.E(i, bVar);
                return -1L;
            } catch (IOException e2) {
                f fVar2 = this.f3241e;
                e.j0.j.b bVar2 = e.j0.j.b.PROTOCOL_ERROR;
                fVar2.y(bVar2, bVar2, e2);
                return -1L;
            }
        }
    }

    /* renamed from: e.j0.j.f$f  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0068f extends e.j0.f.a {

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ f f3244e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ int f3245f;

        /* renamed from: g  reason: collision with root package name */
        public final /* synthetic */ long f3246g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0068f(String str, boolean z, String str2, boolean z2, f fVar, int i, long j) {
            super(str2, z2);
            this.f3244e = fVar;
            this.f3245f = i;
            this.f3246g = j;
        }

        @Override // e.j0.f.a
        public long a() {
            try {
                this.f3244e.A.F(this.f3245f, this.f3246g);
                return -1L;
            } catch (IOException e2) {
                f fVar = this.f3244e;
                e.j0.j.b bVar = e.j0.j.b.PROTOCOL_ERROR;
                fVar.y(bVar, bVar, e2);
                return -1L;
            }
        }
    }

    static {
        t tVar = new t();
        tVar.c(7, 65535);
        tVar.c(5, 16384);
        D = tVar;
    }

    public f(b bVar) {
        d.j.b.d.d(bVar, "builder");
        boolean z = bVar.h;
        this.f3215b = z;
        this.f3216c = bVar.f3227e;
        String str = bVar.f3224b;
        if (str != null) {
            this.f3218e = str;
            this.f3220g = bVar.h ? 3 : 2;
            e.j0.f.d dVar = bVar.i;
            this.i = dVar;
            e.j0.f.c f2 = dVar.f();
            this.j = f2;
            this.k = dVar.f();
            this.l = dVar.f();
            this.m = bVar.f3228f;
            t tVar = new t();
            if (bVar.h) {
                tVar.c(7, 16777216);
            }
            this.t = tVar;
            t tVar2 = D;
            this.u = tVar2;
            this.y = tVar2.a();
            Socket socket = bVar.f3223a;
            if (socket != null) {
                this.z = socket;
                f.f fVar = bVar.f3226d;
                if (fVar != null) {
                    this.A = new p(fVar, z);
                    g gVar = bVar.f3225c;
                    if (gVar != null) {
                        this.B = new d(this, new n(gVar, z));
                        this.C = new LinkedHashSet();
                        int i = bVar.f3229g;
                        if (i != 0) {
                            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
                            String e2 = b.a.a.a.a.e(str, " ping");
                            f2.c(new a(e2, e2, this, nanos), nanos);
                            return;
                        }
                        return;
                    }
                    d.j.b.d.g("source");
                    throw null;
                }
                d.j.b.d.g("sink");
                throw null;
            }
            d.j.b.d.g("socket");
            throw null;
        }
        d.j.b.d.g("connectionName");
        throw null;
    }

    public final boolean A(int i) {
        return i != 0 && (i & 1) == 0;
    }

    public final synchronized o B(int i) {
        o remove;
        remove = this.f3217d.remove(Integer.valueOf(i));
        notifyAll();
        return remove;
    }

    public final void C(e.j0.j.b bVar) {
        d.j.b.d.d(bVar, "statusCode");
        synchronized (this.A) {
            synchronized (this) {
                if (!this.h) {
                    this.h = true;
                    this.A.B(this.f3219f, bVar, e.j0.c.f3038a);
                }
            }
        }
    }

    public final synchronized void D(long j) {
        long j2 = this.v + j;
        this.v = j2;
        long j3 = j2 - this.w;
        if (j3 >= this.t.a() / 2) {
            H(0, j3);
            this.w += j3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r5 - r3), r8.A.f3299c);
        r6 = r3;
        r8.x += r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E(int r9, boolean r10, f.e r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x000d
            e.j0.j.p r12 = r8.A
            r12.z(r10, r9, r11, r0)
            return
        L_0x000d:
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 <= 0) goto L_0x0068
            monitor-enter(r8)
        L_0x0012:
            long r3 = r8.x     // Catch: all -> 0x0057, InterruptedException -> 0x0059
            long r5 = r8.y     // Catch: all -> 0x0057, InterruptedException -> 0x0059
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 < 0) goto L_0x0032
            java.util.Map<java.lang.Integer, e.j0.j.o> r3 = r8.f3217d     // Catch: all -> 0x0057, InterruptedException -> 0x0059
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: all -> 0x0057, InterruptedException -> 0x0059
            boolean r3 = r3.containsKey(r4)     // Catch: all -> 0x0057, InterruptedException -> 0x0059
            if (r3 == 0) goto L_0x002a
            r8.wait()     // Catch: all -> 0x0057, InterruptedException -> 0x0059
            goto L_0x0012
        L_0x002a:
            java.io.IOException r9 = new java.io.IOException     // Catch: all -> 0x0057, InterruptedException -> 0x0059
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: all -> 0x0057, InterruptedException -> 0x0059
            throw r9     // Catch: all -> 0x0057, InterruptedException -> 0x0059
        L_0x0032:
            long r5 = r5 - r3
            long r3 = java.lang.Math.min(r12, r5)     // Catch: all -> 0x0057
            int r4 = (int) r3     // Catch: all -> 0x0057
            e.j0.j.p r3 = r8.A     // Catch: all -> 0x0057
            int r3 = r3.f3299c     // Catch: all -> 0x0057
            int r3 = java.lang.Math.min(r4, r3)     // Catch: all -> 0x0057
            long r4 = r8.x     // Catch: all -> 0x0057
            long r6 = (long) r3     // Catch: all -> 0x0057
            long r4 = r4 + r6
            r8.x = r4     // Catch: all -> 0x0057
            monitor-exit(r8)
            long r12 = r12 - r6
            e.j0.j.p r4 = r8.A
            if (r10 == 0) goto L_0x0052
            int r5 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r5 != 0) goto L_0x0052
            r5 = 1
            goto L_0x0053
        L_0x0052:
            r5 = 0
        L_0x0053:
            r4.z(r5, r9, r11, r3)
            goto L_0x000d
        L_0x0057:
            r9 = move-exception
            goto L_0x0066
        L_0x0059:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: all -> 0x0057
            r9.interrupt()     // Catch: all -> 0x0057
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: all -> 0x0057
            r9.<init>()     // Catch: all -> 0x0057
            throw r9     // Catch: all -> 0x0057
        L_0x0066:
            monitor-exit(r8)
            throw r9
        L_0x0068:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.j.f.E(int, boolean, f.e, long):void");
    }

    public final void F(boolean z, int i, int i2) {
        try {
            this.A.D(z, i, i2);
        } catch (IOException e2) {
            e.j0.j.b bVar = e.j0.j.b.PROTOCOL_ERROR;
            y(bVar, bVar, e2);
        }
    }

    public final void G(int i, e.j0.j.b bVar) {
        d.j.b.d.d(bVar, "errorCode");
        String str = this.f3218e + '[' + i + "] writeSynReset";
        this.j.c(new e(str, true, str, true, this, i, bVar), 0L);
    }

    public final void H(int i, long j) {
        String str = this.f3218e + '[' + i + "] windowUpdate";
        this.j.c(new C0068f(str, true, str, true, this, i, j), 0L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        y(e.j0.j.b.NO_ERROR, e.j0.j.b.CANCEL, null);
    }

    public final void y(e.j0.j.b bVar, e.j0.j.b bVar2, IOException iOException) {
        int i;
        d.j.b.d.d(bVar, "connectionCode");
        d.j.b.d.d(bVar2, "streamCode");
        byte[] bArr = e.j0.c.f3038a;
        try {
            C(bVar);
        } catch (IOException unused) {
        }
        o[] oVarArr = null;
        synchronized (this) {
            if (!this.f3217d.isEmpty()) {
                Object[] array = this.f3217d.values().toArray(new o[0]);
                if (array != null) {
                    oVarArr = (o[]) array;
                    this.f3217d.clear();
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
        }
        if (oVarArr != null) {
            for (o oVar : oVarArr) {
                try {
                    oVar.c(bVar2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.A.close();
        } catch (IOException unused3) {
        }
        try {
            this.z.close();
        } catch (IOException unused4) {
        }
        this.j.e();
        this.k.e();
        this.l.e();
    }

    public final synchronized o z(int i) {
        return this.f3217d.get(Integer.valueOf(i));
    }
}
