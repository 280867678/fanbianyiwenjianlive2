package tencent.p814zf;

import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHZQLabel;
import com.qq.ssw.v2.nidongde.p010kh.label.KHLabelsActivity;
import com.qq.ssw6.R;
import tencent.p455ns.Unit;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.FunctionReferenceImpl;

/* compiled from: KHLabelsActivity.kt */
/* renamed from: tencent.zf.o */
/* loaded from: classes.dex */
public final /* synthetic */ class C7222o extends FunctionReferenceImpl implements AbstractC5675l<KHZQLabel, Unit> {
    public C7222o(Object obj) {
        super(1, obj, KHLabelsActivity.class, "onLabelSelect", "onLabelSelect(Lcom/qq/ssw/v2/nidongde/kh/api/model/KHZQLabel;)V", 0);
    }

    @Override // tencent.p672us.AbstractC5675l
    /* renamed from: a */
    public Unit mo49a(KHZQLabel kHZQLabel) {
        KHZQLabel kHZQLabel2 = kHZQLabel;
        C5964j.m2153e(kHZQLabel2, "p0");
        KHLabelsActivity kHLabelsActivity = (KHLabelsActivity) this.receiver;
        int i = KHLabelsActivity.f2775w;
        ((ViewPager2) kHLabelsActivity.m11572z(R.id.novel_container)).setCurrentItem(kHLabelsActivity.f2783v.indexOf(kHZQLabel2), false);
        return Unit.f15028a;
    }
}
