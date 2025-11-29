package tencent.p740x3;

import java.util.Collections;

/* renamed from: tencent.x3.y4 */
/* loaded from: classes.dex */
public final class C6668y4 implements AbstractC6480k7<C6378d0> {

    /* renamed from: a */
    public String f24872a;

    @Override // tencent.p740x3.AbstractC6480k7
    /* renamed from: a */
    public final void mo1472a(C6378d0 d0Var) {
        C6378d0 d0Var2 = d0Var;
        String str = d0Var2.f24183a;
        boolean z = d0Var2.f24184b;
        if (str != null && !str.equals(this.f24872a) && z) {
            C6537p0.m1545a();
            Collections.emptyMap();
            this.f24872a = str;
            C6555q2.m1529a().m1528b(new C6370c6(new C6387d6(str, z)));
        }
    }
}
