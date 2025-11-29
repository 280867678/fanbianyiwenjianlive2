package tencent.p465o7;

import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.i3 */
/* loaded from: classes.dex */
public final class C3790i3 {

    /* renamed from: a */
    public final C4011x f15707a;

    /* renamed from: b */
    public final C3806j4 f15708b;

    /* renamed from: c */
    public final C3806j4 f15709c;

    /* renamed from: d */
    public final C4003w6 f15710d;

    public C3790i3() {
        C4011x xVar = new C4011x();
        this.f15707a = xVar;
        C3806j4 j4Var = new C3806j4(null, xVar);
        this.f15709c = j4Var;
        this.f15708b = j4Var.m6108a();
        C4003w6 w6Var = new C4003w6();
        this.f15710d = w6Var;
        j4Var.m6103f("require", new C3965td(w6Var));
        w6Var.f16124a.put("internal.platform", CallableC3804j2.f15731a);
        j4Var.m6103f("runtime.counter", new C3786i(Double.valueOf(0.0d)));
    }

    /* renamed from: a */
    public final AbstractC3891p m6169a(C3806j4 j4Var, C3747f5... f5VarArr) {
        AbstractC3891p pVar = AbstractC3891p.f15993G;
        for (C3747f5 f5Var : f5VarArr) {
            pVar = C5817h0.m2419u0(f5Var);
            C5817h0.m2498O0(this.f15709c);
            if ((pVar instanceof C3906q) || (pVar instanceof C3876o)) {
                pVar = this.f15707a.m5586a(j4Var, pVar);
            }
        }
        return pVar;
    }
}
