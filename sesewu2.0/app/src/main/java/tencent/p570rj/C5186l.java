package tencent.p570rj;

import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengStyle;
import com.qq.ssw6.R;
import tencent.p455ns.Unit;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.FunctionReferenceImpl;

/* compiled from: NingMengStylesFragment.kt */
/* renamed from: tencent.rj.l */
/* loaded from: classes.dex */
public final /* synthetic */ class C5186l extends FunctionReferenceImpl implements AbstractC5675l<NingMengStyle, Unit> {
    public C5186l(Object obj) {
        super(1, obj, C5187m.class, "onLabelSelect", "onLabelSelect(Lcom/qq/ssw/v2/nidongde/ningmeng/api/model/response/NingMengStyle;)V", 0);
    }

    @Override // tencent.p672us.AbstractC5675l
    /* renamed from: a */
    public Unit mo49a(NingMengStyle ningMengStyle) {
        NingMengStyle ningMengStyle2 = ningMengStyle;
        C5964j.m2153e(ningMengStyle2, "p0");
        C5187m mVar = (C5187m) this.receiver;
        int i = C5187m.f19964m0;
        ((ViewPager2) mVar.m3749e1(R.id.novel_container)).setCurrentItem(mVar.f19969l0.indexOf(ningMengStyle2), false);
        return Unit.f15028a;
    }
}
