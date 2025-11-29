package tencent.p419mn;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1552r0;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.mn.h */
/* loaded from: classes.dex */
public final class XJCategoryListAdapter extends BaseQuickAdapter<XJVideoModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f13924q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XJCategoryListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f13924q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, XJVideoModel xJVideoModel) {
        XJVideoModel xJVideoModel2 = xJVideoModel;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(xJVideoModel2, "video");
        baseViewHolder.setText(R.id.video_title, xJVideoModel2.getTitle());
        GlideUtil.m2234a(this.f13924q, C1552r0.f7702a, (ImageView) baseViewHolder.getView(R.id.video_img), xJVideoModel2.getCoverpic());
        baseViewHolder.setText(R.id.video_score, xJVideoModel2.getScorenum());
        baseViewHolder.setText(R.id.video_duration, xJVideoModel2.getDuration());
        baseViewHolder.getView(R.id.item_root).setBackgroundColor(this.f13924q.m939Q().getColor(R.color.xj_bg));
        baseViewHolder.getView(R.id.icon_bf).setVisibility(8);
        baseViewHolder.getView(R.id.icon_vip).setVisibility(C5964j.m2157a(xJVideoModel2.getIsvip(), "1") ? 0 : 4);
        int o = XJUtil.m3463o(xJVideoModel2);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.icon_definition);
        if (o == -1) {
            imageView.setVisibility(4);
            return;
        }
        imageView.setVisibility(0);
        imageView.setImageResource(o);
    }
}
