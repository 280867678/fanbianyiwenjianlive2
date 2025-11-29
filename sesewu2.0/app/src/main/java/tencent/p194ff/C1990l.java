package tencent.p194ff;

import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGStyles;
import com.qq.ssw6.R;
import tencent.p455ns.Unit;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.FunctionReferenceImpl;

/* compiled from: FGStylesFragment.kt */
/* renamed from: tencent.ff.l */
/* loaded from: classes.dex */
public final /* synthetic */ class C1990l extends FunctionReferenceImpl implements AbstractC5675l<FGStyles, Unit> {
    public C1990l(Object obj) {
        super(1, obj, C1991m.class, "onLabelSelect", "onLabelSelect(Lcom/qq/ssw/v2/nidongde/fiftygrey/api/model/FGStyleCollection;)V", 0);
    }

    @Override // tencent.p672us.AbstractC5675l
    /* renamed from: a */
    public Unit mo49a(FGStyles fGStyleCollection) {
        FGStyles fGStyleCollection2 = fGStyleCollection;
        C5964j.m2153e(fGStyleCollection2, "p0");
        C1991m mVar = (C1991m) this.receiver;
        int i = C1991m.f9272m0;
        ((ViewPager2) mVar.m8572e1(R.id.novel_container)).setCurrentItem(mVar.f9277l0.indexOf(fGStyleCollection2), false);
        return Unit.f15028a;
    }
}
