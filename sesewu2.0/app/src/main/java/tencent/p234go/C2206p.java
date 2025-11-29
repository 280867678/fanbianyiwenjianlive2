package tencent.p234go;

import java.util.Objects;
import tencent.p455ns.Unit;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.FunctionReferenceImpl;

/* compiled from: XiaoZhuGroupListFragment.kt */
/* renamed from: tencent.go.p */
/* loaded from: classes.dex */
public final /* synthetic */ class C2206p extends FunctionReferenceImpl implements AbstractC5675l<String, Unit> {
    public C2206p(Object obj) {
        super(1, obj, C2207q.class, "onSecondChange", "onSecondChange(Ljava/lang/String;)V", 0);
    }

    @Override // tencent.p672us.AbstractC5675l
    /* renamed from: a */
    public Unit mo49a(String str) {
        String str2 = str;
        C5964j.m2153e(str2, "p0");
        C2207q qVar = (C2207q) this.receiver;
        int i = C2207q.f9968x0;
        Objects.requireNonNull(qVar);
        qVar.f9983v0 = Integer.parseInt(str2);
        qVar.m8394h1();
        return Unit.f15028a;
    }
}
