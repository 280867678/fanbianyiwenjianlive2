package com;

/* compiled from: ۢۢۢۖۢۖۢۢۖۖۖۢۢۢۢۖۢۢۢۖۢۢۢۖۢۖۢۢۢۢ */
/* renamed from: com.qv */
/* loaded from: classes6.dex */
public class RunnableC11415qv implements Runnable {

    /* renamed from: a */
    public final AbstractC2032T f39072a;

    /* renamed from: b */
    public final /* synthetic */ C11419qz f39073b;

    public RunnableC11415qv(C11419qz qzVar, AbstractC2032T t) {
        this.f39073b = qzVar;
        this.f39072a = t;
    }

    @Override // java.lang.Runnable
    public void run() {
        C2400aT aTVar = (C2400aT) this.f39072a;
        aTVar.f4506b.mo57204a();
        synchronized (aTVar.f4507c) {
            synchronized (this.f39073b) {
                if (this.f39073b.f39078a.f39076a.contains(new C11417qx(this.f39072a, C11216pM.f38361b))) {
                    this.f39073b.f39099v.m24764a();
                    C11419qz qzVar = this.f39073b;
                    AbstractC2032T t = this.f39072a;
                    if (qzVar != null) {
                        ((C2400aT) t).m67790a(qzVar.f39099v, qzVar.f39095r);
                        this.f39073b.m33654a(this.f39072a);
                    } else {
                        throw null;
                    }
                }
                this.f39073b.m33649b();
            }
        }
    }
}
