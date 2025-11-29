package tencent.p465o7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.x */
/* loaded from: classes.dex */
public final class C4011x {

    /* renamed from: a */
    public final Map f16132a = new HashMap();

    /* renamed from: b */
    public final C3802j0 f16133b = new C3802j0();

    public C4011x() {
        m5585b(new C3981v());
        m5585b(new C4025y());
        m5585b(new C4039z());
        m5585b(new C3697c0());
        m5585b(new C3772h0());
        m5585b(new C3787i0());
        m5585b(new C3817k0());
    }

    /* renamed from: a */
    public final AbstractC3891p m5586a(C3806j4 j4Var, AbstractC3891p pVar) {
        AbstractC3996w wVar;
        C5817h0.m2498O0(j4Var);
        if (!(pVar instanceof C3906q)) {
            return pVar;
        }
        C3906q qVar = (C3906q) pVar;
        ArrayList arrayList = qVar.f16024b;
        String str = qVar.f16023a;
        if (this.f16132a.containsKey(str)) {
            wVar = (AbstractC3996w) this.f16132a.get(str);
        } else {
            wVar = this.f16133b;
        }
        return wVar.mo5510a(str, j4Var, arrayList);
    }

    /* renamed from: b */
    public final void m5585b(AbstractC3996w wVar) {
        for (EnumC3832l0 l0Var : wVar.f16117a) {
            this.f16132a.put(l0Var.m6075a().toString(), wVar);
        }
    }
}
