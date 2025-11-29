package tencent.p599sh;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTAvActorModel;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1559v;
import tencent.p127dc.C1565y;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;
import tencent.p768y0.Fragment;

/* renamed from: tencent.sh.r */
/* loaded from: classes.dex */
public final class LTAVActorListAdapter extends BaseQuickAdapter<LTAvActorModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f20303q;

    /* renamed from: r */
    public final boolean f20304r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LTAVActorListAdapter(Fragment mVar, boolean z, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f20303q = mVar;
        this.f20304r = z;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, LTAvActorModel lTAvActorModel) {
        LTAvActorModel lTAvActorModel2 = lTAvActorModel;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(lTAvActorModel2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.title);
        textView.setText(lTAvActorModel2.getActor_name());
        if (!this.f20304r) {
            textView.setTextColor(XJUtil.m3453y(R.color.white));
        }
        GlideUtil.m2234a(this.f20303q, this.f20304r ? C1559v.f7744a : C1565y.f7783a, (ImageView) baseViewHolder.getView(R.id.icon), LutubeHandler.f23749a.m1783c(lTAvActorModel2.getActor_url()));
    }
}
