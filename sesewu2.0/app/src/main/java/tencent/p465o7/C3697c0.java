package tencent.p465o7;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.c0 */
/* loaded from: classes.dex */
public final class C3697c0 extends AbstractC3996w {
    public C3697c0() {
        this.f16117a.add(EnumC3832l0.AND);
        this.f16117a.add(EnumC3832l0.NOT);
        this.f16117a.add(EnumC3832l0.OR);
    }

    @Override // tencent.p465o7.AbstractC3996w
    /* renamed from: a */
    public final AbstractC3891p mo5510a(String str, C3806j4 j4Var, List list) {
        EnumC3832l0 l0Var = EnumC3832l0.ADD;
        int ordinal = C5817h0.m2480X0(str).ordinal();
        if (ordinal == 1) {
            AbstractC3891p b = j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.AND, 2, list, 0));
            return !b.mo5677g().booleanValue() ? b : j4Var.m6107b((AbstractC3891p) list.get(1));
        } else if (ordinal == 47) {
            return new C3756g(Boolean.valueOf(!j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.NOT, 1, list, 0)).mo5677g().booleanValue()));
        } else {
            if (ordinal == 50) {
                AbstractC3891p b2 = j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.OR, 2, list, 0));
                return b2.mo5677g().booleanValue() ? b2 : j4Var.m6107b((AbstractC3891p) list.get(1));
            }
            m5608b(str);
            throw null;
        }
    }
}
