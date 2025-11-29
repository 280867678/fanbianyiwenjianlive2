package tencent.p465o7;

import java.util.Collections;
import java.util.TreeMap;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.wd */
/* loaded from: classes.dex */
public final class C4010wd {

    /* renamed from: a */
    public final TreeMap f16130a = new TreeMap();

    /* renamed from: b */
    public final TreeMap f16131b = new TreeMap();

    /* renamed from: b */
    public static final int m5587b(C3806j4 j4Var, C3876o oVar, AbstractC3891p pVar) {
        AbstractC3891p a = oVar.mo5609a(j4Var, Collections.singletonList(pVar));
        if (a instanceof C3786i) {
            return C5817h0.m2518E0(a.mo5679b().doubleValue());
        }
        return -1;
    }

    /* renamed from: a */
    public final void m5588a(C3806j4 j4Var, C3696c cVar) {
        C3855m8 m8Var = new C3855m8(cVar);
        for (Integer num : this.f16130a.keySet()) {
            C3681b a = cVar.f15572b.clone();
            int b = m5587b(j4Var, (C3876o) this.f16130a.get(num), m8Var);
            if (b == 2 || b == -1) {
                cVar.f15572b = a;
            }
        }
        for (Integer num2 : this.f16131b.keySet()) {
            m5587b(j4Var, (C3876o) this.f16131b.get(num2), m8Var);
        }
    }
}
