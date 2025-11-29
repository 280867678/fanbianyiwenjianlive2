package tencent.p465o7;

import java.util.List;
import java.util.Map;
import tencent.p558r7.C5069z4;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.m9 */
/* loaded from: classes.dex */
public final class C3856m9 extends AbstractC3801j {

    /* renamed from: c */
    public final /* synthetic */ C5069z4 f15938c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3856m9(C5069z4 z4Var) {
        super("getValue");
        this.f15938c = z4Var;
    }

    @Override // tencent.p465o7.AbstractC3801j
    /* renamed from: a */
    public final AbstractC3891p mo5609a(C3806j4 j4Var, List list) {
        C5817h0.m2461e1("getValue", 2, list);
        AbstractC3891p b = j4Var.m6107b((AbstractC3891p) list.get(0));
        AbstractC3891p b2 = j4Var.m6107b((AbstractC3891p) list.get(1));
        String h = b.mo5676h();
        C5069z4 z4Var = this.f15938c;
        Map map = (Map) z4Var.f19588b.f18644d.get(z4Var.f19587a);
        String str = (map == null || !map.containsKey(h)) ? null : (String) map.get(h);
        return str != null ? new C3951t(str) : b2;
    }
}
