package tencent.p136dl;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1519c;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.dl.p */
/* loaded from: classes.dex */
public final class RiYeSearchRecommendAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: s */
    public final Fragment f8003s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RiYeSearchRecommendAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f8003s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        RiYeVideo riYeVideo = (RiYeVideo) aVar.f9906b;
        TextView textView = (TextView) baseViewHolder.getView(R.id.video_title);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.white));
        textView.setText(riYeVideo.getTitle());
        String cover = riYeVideo.getCover();
        C5964j.m2153e(cover, "originalImgPath");
        GlideUtil.m2234a(this.f8003s, C1519c.f7531a, (ImageView) baseViewHolder.getView(R.id.video_img), C5964j.m2149i("RIYE211114:", cover));
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.header_content);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.white));
        textView.setText((String) aVar2.f9906b);
        textView.setCompoundDrawableTintList(ColorStateList.valueOf(XJUtil.m3453y(R.color.qiyou_indication_selected)));
        ((TextView) baseViewHolder.getView(R.id.header_more)).setVisibility(8);
        ((ImageView) baseViewHolder.getView(R.id.header_more_icon)).setVisibility(8);
    }
}
