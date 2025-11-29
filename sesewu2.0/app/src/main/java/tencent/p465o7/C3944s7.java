package tencent.p465o7;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.s7 */
/* loaded from: classes.dex */
public final class C3944s7 extends AbstractC3801j {

    /* renamed from: c */
    public final C3696c f16064c;

    public C3944s7(C3696c cVar) {
        super("internal.eventLogger");
        this.f16064c = cVar;
    }

    @Override // tencent.p465o7.AbstractC3801j
    /* renamed from: a */
    public final AbstractC3891p mo5609a(C3806j4 j4Var, List list) {
        Map map;
        C5817h0.m2461e1(this.f15729a, 3, list);
        String h = j4Var.m6107b((AbstractC3891p) list.get(0)).mo5676h();
        long q0 = (long) C5817h0.m2427q0(j4Var.m6107b((AbstractC3891p) list.get(1)).mo5679b().doubleValue());
        AbstractC3891p b = j4Var.m6107b((AbstractC3891p) list.get(2));
        if (b instanceof C3846m) {
            map = C5817h0.m2467c1((C3846m) b);
        } else {
            map = new HashMap();
        }
        this.f16064c.f15573c.add(new C3681b(h, q0, map));
        return AbstractC3891p.f15993G;
    }
}
