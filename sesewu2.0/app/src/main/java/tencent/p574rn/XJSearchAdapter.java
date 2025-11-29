package tencent.p574rn;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.qq.ssw6.R;
import tencent.p127dc.C1552r0;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.rn.m */
/* loaded from: classes.dex */
public final class XJSearchAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {

    /* renamed from: s */
    public final Fragment f20017s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XJSearchAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f20017s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        XJVideoModel xJVideoModel = (XJVideoModel) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, xJVideoModel.getTitle());
        GlideUtil.m2234a(this.f20017s, C1552r0.f7702a, (ImageView) baseViewHolder.getView(R.id.video_img), xJVideoModel.getCoverpic());
        baseViewHolder.setText(R.id.video_score, xJVideoModel.getScorenum());
        baseViewHolder.setText(R.id.video_duration, xJVideoModel.getDuration());
        baseViewHolder.getView(R.id.icon_bf).setVisibility(8);
        baseViewHolder.getView(R.id.icon_vip).setVisibility(C5964j.m2157a(xJVideoModel.getIsvip(), "1") ? 0 : 4);
        int o = XJUtil.m3463o(xJVideoModel);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.icon_definition);
        if (o == -1) {
            imageView.setVisibility(4);
            return;
        }
        imageView.setVisibility(0);
        imageView.setImageResource(o);
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        ((TextView) baseViewHolder.getView(R.id.header_content)).setText((String) aVar2.f9906b);
        baseViewHolder.getView(R.id.header_more).setVisibility(4);
        baseViewHolder.getView(R.id.header_more_icon).setVisibility(4);
    }
}
