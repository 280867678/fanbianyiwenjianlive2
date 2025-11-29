package tencent.p465o7;

import java.util.List;
import tencent.p558r7.C5057y4;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.qd */
/* loaded from: classes.dex */
public final class C3920qd extends AbstractC3801j {

    /* renamed from: c */
    public final C5057y4 f16038c;

    public C3920qd(C5057y4 y4Var) {
        super("internal.logger");
        this.f16038c = y4Var;
        this.f15730b.put("log", new C3905pd(this, false, true));
        this.f15730b.put("silent", new C3814jc());
        ((AbstractC3801j) this.f15730b.get("silent")).f15730b.put("log", new C3905pd(this, true, true));
        this.f15730b.put("unmonitored", new C3830kd());
        ((AbstractC3801j) this.f15730b.get("unmonitored")).f15730b.put("log", new C3905pd(this, false, false));
    }

    @Override // tencent.p465o7.AbstractC3801j
    /* renamed from: a */
    public final AbstractC3891p mo5609a(C3806j4 j4Var, List list) {
        return AbstractC3891p.f15993G;
    }
}
