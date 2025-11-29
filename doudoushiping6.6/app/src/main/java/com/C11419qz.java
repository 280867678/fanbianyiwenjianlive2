package com;

import arm.ag;
import arm.e7;
import arm.f9;
import arm.j7;
import arm.ja;
import arm.r8;
import arm.v8;
import arm.w8;
import arm.y;
import arm.z8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ۖۖۢۢۖۖۢۢۖۖۢۖۖۢۢۢۢۢۢۢۖۢۖۢۖۖۢۢۢۖ */
/* renamed from: com.qz */
/* loaded from: classes6.dex */
public class C11419qz<R> implements r8.a<R>, ag.d {

    /* renamed from: y */
    public static final C11416qw f39077y = new C11416qw();

    /* renamed from: c */
    public final AbstractC11363pw f39080c;

    /* renamed from: d */
    public final y<v8<?>> f39081d;

    /* renamed from: e */
    public final C11416qw f39082e;

    /* renamed from: f */
    public final AbstractC11362pv f39083f;

    /* renamed from: g */
    public final ExecutorServiceC7578hd f39084g;

    /* renamed from: h */
    public final ExecutorServiceC7578hd f39085h;

    /* renamed from: i */
    public final ExecutorServiceC7578hd f39086i;

    /* renamed from: j */
    public final ExecutorServiceC7578hd f39087j;

    /* renamed from: l */
    public AbstractC4545dz f39089l;

    /* renamed from: m */
    public boolean f39090m;

    /* renamed from: n */
    public boolean f39091n;

    /* renamed from: o */
    public boolean f39092o;

    /* renamed from: p */
    public boolean f39093p;

    /* renamed from: q */
    public f9<?> f39094q;

    /* renamed from: r */
    public EnumC4534do f39095r;

    /* renamed from: s */
    public boolean f39096s;

    /* renamed from: t */
    public C2013A f39097t;

    /* renamed from: u */
    public boolean f39098u;

    /* renamed from: v */
    public z8<?> f39099v;

    /* renamed from: w */
    public r8<R> f39100w;

    /* renamed from: x */
    public volatile boolean f39101x;

    /* renamed from: a */
    public final C11418qy f39078a = new C11418qy();

    /* renamed from: b */
    public final AbstractC3955cV f39079b = new C3956cW();

    /* renamed from: k */
    public final AtomicInteger f39088k = new AtomicInteger();

    public C11419qz(ja jaVar, ja jaVar2, ja jaVar3, ja jaVar4, w8 w8Var, z8.a aVar, y<v8<?>> yVar) {
        C11416qw qwVar = f39077y;
        this.f39084g = jaVar;
        this.f39085h = jaVar2;
        this.f39086i = jaVar3;
        this.f39087j = jaVar4;
        this.f39083f = w8Var;
        this.f39080c = aVar;
        this.f39081d = yVar;
        this.f39082e = qwVar;
    }

    /* renamed from: a */
    public AbstractC3955cV m33657a() {
        return this.f39079b;
    }

    /* renamed from: a */
    public synchronized v8<R> m33651a(j7 j7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f39089l = j7Var;
        this.f39090m = z;
        this.f39091n = z2;
        this.f39092o = z3;
        this.f39093p = z4;
        return this;
    }

    /* renamed from: a */
    public synchronized void m33656a(int i) {
        C11458rl.m33497a(m33647c(), "Not yet complete!");
        if (this.f39088k.getAndAdd(i) == 0 && this.f39099v != null) {
            this.f39099v.m24764a();
        }
    }

    /* renamed from: a */
    public void m33655a(C2013A a) {
        synchronized (this) {
            this.f39097t = a;
        }
        m33646d();
    }

    /* renamed from: a */
    public synchronized void m33653a(AbstractC2032T t, Executor executor) {
        Runnable runnable;
        this.f39079b.mo57204a();
        this.f39078a.f39076a.add(new C11417qx(t, executor));
        boolean z = true;
        if (this.f39096s) {
            m33656a(1);
            runnable = new RunnableC11415qv(this, t);
        } else if (this.f39098u) {
            m33656a(1);
            runnable = new RunnableC11414qu(this, t);
        } else {
            if (this.f39101x) {
                z = false;
            }
            C11458rl.m33497a(z, "Cannot add callbacks to a cancelled EngineJob");
        }
        executor.execute(runnable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m33652a(f9<R> f9Var, e7 e7Var) {
        synchronized (this) {
            this.f39094q = f9Var;
            this.f39095r = e7Var;
        }
        m33645e();
    }

    /* renamed from: b */
    public void m33649b() {
        z8<?> z8Var;
        synchronized (this) {
            this.f39079b.mo57204a();
            C11458rl.m33497a(m33647c(), "Not yet complete!");
            int decrementAndGet = this.f39088k.decrementAndGet();
            C11458rl.m33497a(decrementAndGet >= 0, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                z8Var = this.f39099v;
                m33644f();
            } else {
                z8Var = null;
            }
        }
        if (z8Var != null) {
            z8Var.m24759f();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0019 A[Catch: all -> 0x0035, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000f, B:13:0x0019, B:14:0x001c, B:16:0x0020, B:17:0x0023, B:19:0x0027, B:20:0x002a, B:21:0x002c, B:25:0x0034), top: B:28:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001c A[Catch: all -> 0x0035, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000f, B:13:0x0019, B:14:0x001c, B:16:0x0020, B:17:0x0023, B:19:0x0027, B:20:0x002a, B:21:0x002c, B:25:0x0034), top: B:28:0x0001 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m33648b(arm.r8<R> r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            r2.f39100w = r3     // Catch: java.lang.Throwable -> L35
            if (r3 == 0) goto L33
            com.mZ r0 = com.EnumC8109mZ.INITIALIZE     // Catch: java.lang.Throwable -> L35
            com.mZ r0 = r3.m42180a(r0)     // Catch: java.lang.Throwable -> L35
            com.mZ r1 = com.EnumC8109mZ.RESOURCE_CACHE     // Catch: java.lang.Throwable -> L35
            if (r0 == r1) goto L16
            com.mZ r1 = com.EnumC8109mZ.DATA_CACHE     // Catch: java.lang.Throwable -> L35
            if (r0 != r1) goto L14
            goto L16
        L14:
            r0 = 0
            goto L17
        L16:
            r0 = 1
        L17:
            if (r0 == 0) goto L1c
            com.hd r0 = r2.f39084g     // Catch: java.lang.Throwable -> L35
            goto L2c
        L1c:
            boolean r0 = r2.f39091n     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L23
            com.hd r0 = r2.f39086i     // Catch: java.lang.Throwable -> L35
            goto L2c
        L23:
            boolean r0 = r2.f39092o     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L2a
            com.hd r0 = r2.f39087j     // Catch: java.lang.Throwable -> L35
            goto L2c
        L2a:
            com.hd r0 = r2.f39085h     // Catch: java.lang.Throwable -> L35
        L2c:
            java.util.concurrent.ExecutorService r0 = r0.f25325a     // Catch: java.lang.Throwable -> L35
            r0.execute(r3)     // Catch: java.lang.Throwable -> L35
            monitor-exit(r2)
            return
        L33:
            r3 = 0
            throw r3     // Catch: java.lang.Throwable -> L35
        L35:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C11419qz.m33648b(com.na):void");
    }

    /* renamed from: c */
    public final boolean m33647c() {
        return this.f39098u || this.f39096s || this.f39101x;
    }

    /* renamed from: d */
    public void m33646d() {
        synchronized (this) {
            this.f39079b.mo57204a();
            if (this.f39101x) {
                m33644f();
            } else if (this.f39078a.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            } else if (!this.f39098u) {
                this.f39098u = true;
                j7 j7Var = this.f39089l;
                C11418qy qyVar = this.f39078a;
                if (qyVar != null) {
                    ArrayList arrayList = new ArrayList(qyVar.f39076a);
                    m33656a(arrayList.size() + 1);
                    ((C11364px) this.f39083f).m33743a((v8<?>) this, j7Var, (z8<?>) null);
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C11417qx qxVar = (C11417qx) it2.next();
                        qxVar.f39075b.execute(new RunnableC11414qu(this, qxVar.f39074a));
                    }
                    m33649b();
                    return;
                }
                throw null;
            } else {
                throw new IllegalStateException("Already failed once");
            }
        }
    }

    /* renamed from: e */
    public void m33645e() {
        synchronized (this) {
            this.f39079b.mo57204a();
            if (this.f39101x) {
                this.f39094q.mo67800e();
                m33644f();
            } else if (this.f39078a.isEmpty()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            } else if (!this.f39096s) {
                C11416qw qwVar = this.f39082e;
                f9<?> f9Var = this.f39094q;
                boolean z = this.f39090m;
                AbstractC4545dz dzVar = this.f39089l;
                AbstractC11363pw pwVar = this.f39080c;
                if (qwVar != null) {
                    this.f39099v = new C15954tx(f9Var, z, true, dzVar, pwVar);
                    this.f39096s = true;
                    C11418qy qyVar = this.f39078a;
                    if (qyVar != null) {
                        ArrayList arrayList = new ArrayList(qyVar.f39076a);
                        m33656a(arrayList.size() + 1);
                        ((C11364px) this.f39083f).m33743a((v8<?>) this, this.f39089l, this.f39099v);
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            C11417qx qxVar = (C11417qx) it2.next();
                            qxVar.f39075b.execute(new RunnableC11415qv(this, qxVar.f39074a));
                        }
                        m33649b();
                        return;
                    }
                    throw null;
                }
                throw null;
            } else {
                throw new IllegalStateException("Already have resource");
            }
        }
    }

    /* renamed from: f */
    public final synchronized void m33644f() {
        if (this.f39089l != null) {
            this.f39078a.f39076a.clear();
            this.f39089l = null;
            this.f39099v = null;
            this.f39094q = null;
            this.f39098u = false;
            this.f39101x = false;
            this.f39096s = false;
            r8<R> r8Var = this.f39100w;
            if (r8Var.f27559g.m43448b(false)) {
                r8Var.m42173f();
            }
            this.f39100w = null;
            this.f39097t = null;
            this.f39095r = null;
            this.f39081d.m44027a(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
        if (r3.f39088k.get() != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
        m33644f();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m33654a(com.AbstractC2032T r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            com.cV r0 = r3.f39079b     // Catch: java.lang.Throwable -> L53
            r0.mo57204a()     // Catch: java.lang.Throwable -> L53
            com.qy r0 = r3.f39078a     // Catch: java.lang.Throwable -> L53
            java.util.List<arm.v8$d> r0 = r0.f39076a     // Catch: java.lang.Throwable -> L53
            com.qx r1 = new com.qx     // Catch: java.lang.Throwable -> L53
            java.util.concurrent.Executor r2 = com.C11216pM.f38361b     // Catch: java.lang.Throwable -> L53
            r1.<init>(r4, r2)     // Catch: java.lang.Throwable -> L53
            r0.remove(r1)     // Catch: java.lang.Throwable -> L53
            com.qy r4 = r3.f39078a     // Catch: java.lang.Throwable -> L53
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L53
            if (r4 == 0) goto L51
            boolean r4 = r3.m33647c()     // Catch: java.lang.Throwable -> L53
            r0 = 1
            if (r4 == 0) goto L24
            goto L3a
        L24:
            r3.f39101x = r0     // Catch: java.lang.Throwable -> L53
            arm.r8<R> r4 = r3.f39100w     // Catch: java.lang.Throwable -> L53
            r4.f27552E = r0     // Catch: java.lang.Throwable -> L53
            com.eT r4 = r4.f27550C     // Catch: java.lang.Throwable -> L53
            if (r4 == 0) goto L31
            r4.mo44552c()     // Catch: java.lang.Throwable -> L53
        L31:
            com.pv r4 = r3.f39083f     // Catch: java.lang.Throwable -> L53
            com.dz r1 = r3.f39089l     // Catch: java.lang.Throwable -> L53
            com.px r4 = (com.C11364px) r4     // Catch: java.lang.Throwable -> L53
            r4.m33744a(r3, r1)     // Catch: java.lang.Throwable -> L53
        L3a:
            boolean r4 = r3.f39096s     // Catch: java.lang.Throwable -> L53
            if (r4 != 0) goto L44
            boolean r4 = r3.f39098u     // Catch: java.lang.Throwable -> L53
            if (r4 == 0) goto L43
            goto L44
        L43:
            r0 = 0
        L44:
            if (r0 == 0) goto L51
            java.util.concurrent.atomic.AtomicInteger r4 = r3.f39088k     // Catch: java.lang.Throwable -> L53
            int r4 = r4.get()     // Catch: java.lang.Throwable -> L53
            if (r4 != 0) goto L51
            r3.m33644f()     // Catch: java.lang.Throwable -> L53
        L51:
            monitor-exit(r3)
            return
        L53:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C11419qz.m33654a(com.T):void");
    }

    /* renamed from: a */
    public void m33650a(r8<?> r8Var) {
        (this.f39091n ? this.f39086i : this.f39092o ? this.f39087j : this.f39085h).f25325a.execute(r8Var);
    }
}
