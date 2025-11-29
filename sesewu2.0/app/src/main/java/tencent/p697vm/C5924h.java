package tencent.p697vm;

import tencent.p455ns.Unit;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.FunctionReferenceImpl;

/* compiled from: WoWoCategoryListFragment.kt */
/* renamed from: tencent.vm.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C5924h extends FunctionReferenceImpl implements AbstractC5675l<String, Unit> {
    public C5924h(Object obj) {
        super(1, obj, C5928l.class, "onFirstCategoryChange", "onFirstCategoryChange(Ljava/lang/String;)V", 0);
    }

    @Override // tencent.p672us.AbstractC5675l
    /* renamed from: a */
    public Unit mo49a(String str) {
        String str2 = str;
        C5964j.m2153e(str2, "p0");
        C5928l lVar = (C5928l) this.receiver;
        lVar.f22701o0 = str2;
        lVar.m2180h1();
        return Unit.f15028a;
    }
}
