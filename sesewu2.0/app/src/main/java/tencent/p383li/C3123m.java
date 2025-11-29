package tencent.p383li;

import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuCategory;
import com.qq.ssw6.R;
import tencent.p455ns.Unit;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.FunctionReferenceImpl;

/* compiled from: ManManLuNovelFragment.kt */
/* renamed from: tencent.li.m */
/* loaded from: classes.dex */
public final /* synthetic */ class C3123m extends FunctionReferenceImpl implements AbstractC5675l<ManManLuCategory, Unit> {
    public C3123m(Object obj) {
        super(1, obj, C3124n.class, "onLabelSelect", "onLabelSelect(Lcom/qq/ssw/v2/nidongde/manmanlu/api/model/response/ManManLuCategory;)V", 0);
    }

    @Override // tencent.p672us.AbstractC5675l
    /* renamed from: a */
    public Unit mo49a(ManManLuCategory manManLuCategory) {
        ManManLuCategory manManLuCategory2 = manManLuCategory;
        C5964j.m2153e(manManLuCategory2, "p0");
        C3124n nVar = (C3124n) this.receiver;
        int i = C3124n.f13428m0;
        ((ViewPager2) nVar.m7147e1(R.id.novel_container)).setCurrentItem(nVar.f13433l0.indexOf(manManLuCategory2), false);
        return Unit.f15028a;
    }
}
