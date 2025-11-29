package tencent.p465o7;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.td */
/* loaded from: classes.dex */
public final class C3965td extends AbstractC3801j {

    /* renamed from: c */
    public final C4003w6 f16095c;

    /* renamed from: d */
    public final Map f16096d = new HashMap();

    public C3965td(C4003w6 w6Var) {
        super("require");
        this.f16095c = w6Var;
    }

    @Override // tencent.p465o7.AbstractC3801j
    /* renamed from: a */
    public final AbstractC3891p mo5609a(C3806j4 j4Var, List list) {
        AbstractC3891p pVar;
        C5817h0.m2461e1("require", 1, list);
        String h = j4Var.m6107b((AbstractC3891p) list.get(0)).mo5676h();
        if (this.f16096d.containsKey(h)) {
            return (AbstractC3891p) this.f16096d.get(h);
        }
        C4003w6 w6Var = this.f16095c;
        if (w6Var.f16124a.containsKey(h)) {
            try {
                pVar = (AbstractC3891p) ((Callable) w6Var.f16124a.get(h)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(h)));
            }
        } else {
            pVar = AbstractC3891p.f15993G;
        }
        if (pVar instanceof AbstractC3801j) {
            this.f16096d.put(h, (AbstractC3801j) pVar);
        }
        return pVar;
    }
}
