package com;

/* compiled from: ۖۢۖۖۖۖۢۢۢۢۖۖۖۢۖۖۖۖۖۖۢۢۖۢۖۖۖۖۢۖ */
/* renamed from: com.qu */
/* loaded from: classes6.dex */
public class RunnableC11414qu implements Runnable {

    /* renamed from: a */
    public final AbstractC2032T f39070a;

    /* renamed from: b */
    public final /* synthetic */ C11419qz f39071b;

    public RunnableC11414qu(C11419qz qzVar, AbstractC2032T t) {
        this.f39071b = qzVar;
        this.f39070a = t;
    }

    @Override // java.lang.Runnable
    public void run() {
        C2400aT aTVar = (C2400aT) this.f39070a;
        aTVar.f4506b.mo57204a();
        synchronized (aTVar.f4507c) {
            synchronized (this.f39071b) {
                if (this.f39071b.f39078a.f39076a.contains(new C11417qx(this.f39070a, C11216pM.f38361b))) {
                    C11419qz qzVar = this.f39071b;
                    AbstractC2032T t = this.f39070a;
                    if (qzVar != null) {
                        ((C2400aT) t).m67791a(qzVar.f39097t, 5);
                    } else {
                        throw null;
                    }
                }
                this.f39071b.m33649b();
            }
        }
    }
}
