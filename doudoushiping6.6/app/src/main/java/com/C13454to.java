package com;

import android.os.Looper;

/* compiled from: ۖۢۖۢۖۖۢۖۢۖۖۖۖۖۢۢۖۢۖۖۢۖۖۖۖۢۢۖۢۢ */
/* renamed from: com.to */
/* loaded from: classes6.dex */
public class C13454to implements AbstractC11234pe {

    /* renamed from: a */
    public final boolean f47037a;

    /* renamed from: b */
    public final C8094mK f47038b;

    /* renamed from: c */
    public int f47039c;

    public C13454to(C8094mK mKVar, boolean z) {
        this.f47037a = z;
        this.f47038b = mKVar;
    }

    /* renamed from: a */
    public void m26124a() {
        boolean z = this.f47039c > 0;
        LayoutInflater$Factory2C15815tp tpVar = this.f47038b.f26311a;
        int size = tpVar.f49048d.size();
        for (int i = 0; i < size; i++) {
            ComponentCallbacksC4668fJ fJVar = tpVar.f49048d.get(i);
            fJVar.m55158a((AbstractC11234pe) null);
            if (z) {
                C11232pc pcVar = fJVar.f13583M;
                if (pcVar == null ? false : pcVar.f38423q) {
                    LayoutInflater$Factory2C15815tp tpVar2 = fJVar.f13610r;
                    if (tpVar2 == null || tpVar2.f49056l == null) {
                        fJVar.m55152d().f38423q = false;
                    } else if (Looper.myLooper() != fJVar.f13610r.f49056l.f39229c.getLooper()) {
                        fJVar.f13610r.f49056l.f39229c.postAtFrontOfQueue(new RunnableC8606on(fJVar));
                    } else {
                        fJVar.m55154c();
                    }
                }
            }
        }
        C8094mK mKVar = this.f47038b;
        mKVar.f26311a.m25228a(mKVar, this.f47037a, !z, true);
    }
}
