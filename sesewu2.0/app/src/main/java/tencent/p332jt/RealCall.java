package tencent.p332jt;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p363kt.NamedRunnable;
import tencent.p425mt.Transmitter;
import tencent.p580rt.C5248f;

/* renamed from: tencent.jt.c0 */
/* loaded from: classes.dex */
public final class RealCall implements AbstractC2791i {

    /* renamed from: a */
    public final OkHttpClient f12090a;

    /* renamed from: b */
    public Transmitter f12091b;

    /* renamed from: c */
    public final Request f12092c;

    /* renamed from: d */
    public final boolean f12093d;

    /* renamed from: e */
    public boolean f12094e;

    /* compiled from: RealCall.java */
    /* renamed from: tencent.jt.c0$a */
    /* loaded from: classes.dex */
    public final class C2778a extends NamedRunnable {

        /* renamed from: b */
        public final AbstractC2795j f12095b;

        /* renamed from: c */
        public volatile AtomicInteger f12096c = new AtomicInteger(0);

        public C2778a(AbstractC2795j jVar) {
            super("OkHttp %s", RealCall.this.f12092c.f12098a.m7575s());
            this.f12095b = jVar;
        }

        @Override // tencent.p363kt.NamedRunnable
        /* renamed from: a */
        public void mo4855a() {
            IOException e;
            Throwable th;
            RealCall.this.f12091b.f14063e.m2140i();
            boolean z = false;
            try {
                try {
                } catch (Throwable th2) {
                    RealCall.this.f12090a.f12027a.m7613b(this);
                    throw th2;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                this.f12095b.mo36c(RealCall.this, RealCall.this.m7666c());
            } catch (IOException e3) {
                e = e3;
                z = true;
                if (z) {
                    C5248f.f20090a.mo3678n(4, "Callback failure for " + RealCall.this.m7665d(), e);
                } else {
                    this.f12095b.mo35d(RealCall.this, e);
                }
                RealCall.this.f12090a.f12027a.m7613b(this);
            } catch (Throwable th4) {
                th = th4;
                z = true;
                RealCall.this.f12091b.m6947b();
                if (!z) {
                    IOException iOException = new IOException("canceled due to " + th);
                    iOException.addSuppressed(th);
                    this.f12095b.mo35d(RealCall.this, iOException);
                }
                throw th;
            }
            RealCall.this.f12090a.f12027a.m7613b(this);
        }

        /* renamed from: b */
        public String m7664b() {
            return RealCall.this.f12092c.f12098a.f12293d;
        }
    }

    public RealCall(OkHttpClient a0Var, Request d0Var, boolean z) {
        this.f12090a = a0Var;
        this.f12092c = d0Var;
        this.f12093d = z;
    }

    /* renamed from: a */
    public void m7668a(AbstractC2795j jVar) {
        C2778a aVar;
        synchronized (this) {
            if (!this.f12094e) {
                this.f12094e = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        Transmitter kVar = this.f12091b;
        Objects.requireNonNull(kVar);
        kVar.f14064f = C5248f.f20090a.mo3681k("response.body().close()");
        Objects.requireNonNull(kVar.f14062d);
        Dispatcher qVar = this.f12090a.f12027a;
        C2778a aVar2 = new C2778a(jVar);
        synchronized (qVar) {
            qVar.f12273b.add(aVar2);
            if (!RealCall.this.f12093d) {
                String b = aVar2.m7664b();
                Iterator<C2778a> it = qVar.f12274c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        Iterator<C2778a> it2 = qVar.f12273b.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                aVar = null;
                                break;
                            }
                            aVar = it2.next();
                            if (aVar.m7664b().equals(b)) {
                                break;
                            }
                        }
                    } else {
                        aVar = it.next();
                        if (aVar.m7664b().equals(b)) {
                            break;
                        }
                    }
                }
                if (aVar != null) {
                    aVar2.f12096c = aVar.f12096c;
                }
            }
        }
        qVar.m7612c();
    }

    /* renamed from: b */
    public C2793i0 m7667b() {
        synchronized (this) {
            if (!this.f12094e) {
                this.f12094e = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        this.f12091b.f14063e.m2140i();
        Transmitter kVar = this.f12091b;
        Objects.requireNonNull(kVar);
        kVar.f14064f = C5248f.f20090a.mo3681k("response.body().close()");
        Objects.requireNonNull(kVar.f14062d);
        try {
            Dispatcher qVar = this.f12090a.f12027a;
            synchronized (qVar) {
                qVar.f12275d.add(this);
            }
            return m7666c();
        } finally {
            Dispatcher qVar2 = this.f12090a.f12027a;
            qVar2.m7614a(qVar2.f12275d, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p332jt.C2793i0 m7666c() {
        /*
            r13 = this;
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            tencent.jt.a0 r0 = r13.f12090a
            java.util.List<tencent.jt.x> r0 = r0.f12031e
            r1.addAll(r0)
            tencent.nt.h r0 = new tencent.nt.h
            tencent.jt.a0 r2 = r13.f12090a
            r0.<init>(r2)
            r1.add(r0)
            tencent.nt.a r0 = new tencent.nt.a
            tencent.jt.a0 r2 = r13.f12090a
            tencent.jt.p r2 = r2.f12035i
            r0.<init>(r2)
            r1.add(r0)
            tencent.lt.b r0 = new tencent.lt.b
            tencent.jt.a0 r2 = r13.f12090a
            tencent.jt.g r3 = r2.f12036j
            if (r3 == 0) goto L2d
            tencent.lt.g r2 = r3.f12127a
            goto L2f
        L2d:
            tencent.lt.g r2 = r2.f12037k
        L2f:
            r0.<init>(r2)
            r1.add(r0)
            tencent.mt.b r0 = new tencent.mt.b
            tencent.jt.a0 r2 = r13.f12090a
            r0.<init>(r2)
            r1.add(r0)
            boolean r0 = r13.f12093d
            if (r0 != 0) goto L4a
            tencent.jt.a0 r0 = r13.f12090a
            java.util.List<tencent.jt.x> r0 = r0.f12032f
            r1.addAll(r0)
        L4a:
            tencent.nt.b r0 = new tencent.nt.b
            boolean r2 = r13.f12093d
            r0.<init>(r2)
            r1.add(r0)
            tencent.nt.f r10 = new tencent.nt.f
            tencent.mt.k r2 = r13.f12091b
            r3 = 0
            r4 = 0
            tencent.jt.d0 r11 = r13.f12092c
            tencent.jt.a0 r0 = r13.f12090a
            int r7 = r0.f12051y
            int r8 = r0.f12052z
            int r9 = r0.f12025A
            r0 = r10
            r5 = r11
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = 0
            r1 = 0
            tencent.jt.i0 r2 = r10.m6688a(r11)     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8b
            tencent.mt.k r3 = r13.f12091b     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8b
            boolean r3 = r3.m6944e()     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8b
            if (r3 != 0) goto L7e
            tencent.mt.k r0 = r13.f12091b
            r0.m6942g(r1)
            return r2
        L7e:
            tencent.p363kt.C3002e.m7303e(r2)     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8b
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8b
            java.lang.String r3 = "Canceled"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8b
            throw r2     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8b
        L89:
            r2 = move-exception
            goto L98
        L8b:
            r0 = move-exception
            r2 = 1
            tencent.mt.k r3 = r13.f12091b     // Catch: java.lang.Throwable -> L94
            java.io.IOException r0 = r3.m6942g(r0)     // Catch: java.lang.Throwable -> L94
            throw r0     // Catch: java.lang.Throwable -> L94
        L94:
            r0 = move-exception
            r12 = r2
            r2 = r0
            r0 = r12
        L98:
            if (r0 != 0) goto L9f
            tencent.mt.k r0 = r13.f12091b
            r0.m6942g(r1)
        L9f:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p332jt.RealCall.m7666c():tencent.jt.i0");
    }

    public Object clone() {
        OkHttpClient a0Var = this.f12090a;
        RealCall c0Var = new RealCall(a0Var, this.f12092c, this.f12093d);
        c0Var.f12091b = new Transmitter(a0Var, c0Var);
        return c0Var;
    }

    /* renamed from: d */
    public String m7665d() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12091b.m6944e() ? "canceled " : "");
        sb.append(this.f12093d ? "web socket" : "call");
        sb.append(" to ");
        sb.append(this.f12092c.f12098a.m7575s());
        return sb.toString();
    }
}
