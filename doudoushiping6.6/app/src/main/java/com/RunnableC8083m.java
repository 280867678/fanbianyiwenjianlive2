package com;

import android.view.View;

/* compiled from: ۖۖۢۖۢۢۢۖۖۖۢۢۢۖۖۖۢۢۖۢۖۖۢۖۢۢۖۖۖۖ */
/* renamed from: com.m */
/* loaded from: classes6.dex */
public class RunnableC8083m implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C8566o f26294a;

    public RunnableC8083m(C8566o oVar) {
        this.f26294a = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f26294a.f27639c.m55150e() != null) {
            this.f26294a.f27639c.m55159a((View) null);
            C8566o oVar = this.f26294a;
            LayoutInflater$Factory2C15815tp tpVar = oVar.f27640d;
            ComponentCallbacksC4668fJ fJVar = oVar.f27639c;
            tpVar.m25237a(fJVar, fJVar.m55141n(), 0, 0, false);
        }
    }
}
