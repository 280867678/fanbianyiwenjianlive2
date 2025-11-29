package tencent.p558r7;

import java.util.Objects;
import tencent.p279i7.C2384c;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.x9 */
/* loaded from: classes.dex */
public final class RunnableC5050x9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4871ia f19540a;

    /* renamed from: b */
    public final /* synthetic */ C4859ha f19541b;

    public RunnableC5050x9(C4859ha haVar, C4871ia iaVar) {
        this.f19541b = haVar;
        this.f19540a = iaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4859ha haVar = this.f19541b;
        haVar.mo4177a().mo4266h();
        haVar.f18914k = new C4961q4(haVar);
        C4908m mVar = new C4908m(haVar);
        mVar.m3915j();
        haVar.f18906c = mVar;
        C4836g K = haVar.m4219K();
        C4769a5 a5Var = haVar.f18904a;
        Objects.requireNonNull(a5Var, "null reference");
        K.f18850c = a5Var;
        C4798c9 c9Var = new C4798c9(haVar);
        c9Var.m3915j();
        haVar.f18912i = c9Var;
        C4775ab abVar = new C4775ab(haVar);
        abVar.m3915j();
        haVar.f18909f = abVar;
        C4964q7 q7Var = new C4964q7(haVar);
        q7Var.m3915j();
        haVar.f18911h = q7Var;
        C5002t9 t9Var = new C5002t9(haVar);
        t9Var.m3915j();
        haVar.f18908e = t9Var;
        haVar.f18907d = new C4853h4(haVar);
        if (haVar.f18920q != haVar.f18921r) {
            haVar.mo4174d().f19578f.m3907c("Not all upload components initialized", Integer.valueOf(haVar.f18920q), Integer.valueOf(haVar.f18921r));
        }
        haVar.f18916m = true;
        C4859ha haVar2 = this.f19541b;
        haVar2.mo4177a().mo4266h();
        C4908m mVar2 = haVar2.f18906c;
        C4859ha.m4221I(mVar2);
        mVar2.m4072R();
        if (haVar2.f18912i.f18768j.m4119a() == 0) {
            C4889k4 k4Var = haVar2.f18912i.f18768j;
            Objects.requireNonNull((C2384c) haVar2.mo4172f());
            k4Var.m4118b(System.currentTimeMillis());
        }
        haVar2.m4226D();
    }
}
