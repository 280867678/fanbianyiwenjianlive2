package tencent.p699vo;

import tencent.p455ns.Unit;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.FunctionReferenceImpl;

/* compiled from: YaBoVideosFragment.kt */
/* renamed from: tencent.vo.r */
/* loaded from: classes.dex */
public final /* synthetic */ class C5956r extends FunctionReferenceImpl implements AbstractC5675l<String, Unit> {
    public C5956r(Object obj) {
        super(1, obj, YaBoVideosFragment.class, "onSecondCategoryChange", "onSecondCategoryChange(Ljava/lang/String;)V", 0);
    }

    @Override // tencent.p672us.AbstractC5675l
    /* renamed from: a */
    public Unit mo49a(String str) {
        String str2 = str;
        C5964j.m2153e(str2, "p0");
        YaBoVideosFragment mVar = (YaBoVideosFragment) this.receiver;
        mVar.f22742n0 = str2;
        mVar.m2170j1();
        return Unit.f15028a;
    }
}
