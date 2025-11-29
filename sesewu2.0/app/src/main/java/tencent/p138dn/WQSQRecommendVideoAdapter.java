package tencent.p138dn;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQRecommendSection;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1546o0;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.dn.h */
/* loaded from: classes.dex */
public final class WQSQRecommendVideoAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: s */
    public final Fragment f8022s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WQSQRecommendVideoAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f8022s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        WQSQVideo wQSQVideo = (WQSQVideo) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, wQSQVideo.getName());
        GlideUtil.m2234a(this.f8022s, C1546o0.f7671a, (ImageView) baseViewHolder.getView(R.id.video_img), wQSQVideo.getLogo());
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.header_content);
        textView.setText(((WQSQRecommendSection) aVar2.f9906b).getName());
        textView.setTextColor(-7829368);
        ((TextView) baseViewHolder.getView(R.id.header_more)).setTextColor(-7829368);
        textView.setCompoundDrawableTintList(ColorStateList.valueOf(-7829368));
    }
}
