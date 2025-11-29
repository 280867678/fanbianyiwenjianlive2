package com;

import arm.we;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: ۢۢۖۖۖۖۖۖۖۖۖۖۖۖۢۖۖۢۢۢۖۢۢۖۢۢۖۖۢۖ */
/* renamed from: com.pn */
/* loaded from: classes6.dex */
public class C11271pn implements AbstractC11270pm {

    /* renamed from: a */
    public final C5134fh f38560a;

    /* renamed from: b */
    public final /* synthetic */ ComponentCallbacks2C11272po f38561b;

    public C11271pn(ComponentCallbacks2C11272po poVar, C5134fh fhVar) {
        this.f38561b = poVar;
        this.f38560a = fhVar;
    }

    /* renamed from: a */
    public void m34060a(boolean z) {
        if (z) {
            synchronized (this.f38561b) {
                C5134fh fhVar = this.f38560a;
                Iterator it2 = ((ArrayList) C12065tH.m31484a(fhVar.f15149a)).iterator();
                while (it2.hasNext()) {
                    we weVar = (AbstractC2398aR) it2.next();
                    if (!weVar.m67799a() && !weVar.m67797b()) {
                        weVar.clear();
                        if (!fhVar.f15151c) {
                            weVar.m67796c();
                        } else {
                            fhVar.f15150b.add(weVar);
                        }
                    }
                }
            }
        }
    }
}
