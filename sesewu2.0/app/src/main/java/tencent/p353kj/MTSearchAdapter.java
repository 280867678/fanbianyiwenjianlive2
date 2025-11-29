package tencent.p353kj;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.p014mt.api.model.response.MTVideo;
import com.qq.ssw6.R;
import tencent.p127dc.C1559v;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.kj.k */
/* loaded from: classes.dex */
public final class MTSearchAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {

    /* renamed from: s */
    public final Fragment f12865s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MTSearchAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f12865s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        MTVideo mTVideo = (MTVideo) aVar.f9906b;
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(mTVideo.getTitle());
        GlideUtil.m2234a(this.f12865s, C1559v.f7744a, (ImageView) baseViewHolder.getView(R.id.video_img), mTVideo.getPic());
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.header_content);
        textView.setText((String) aVar2.f9906b);
        textView.setTextColor(m8745e().getResources().getColor(R.color.black));
        baseViewHolder.getView(R.id.header_more).setVisibility(4);
        baseViewHolder.getView(R.id.header_more_icon).setVisibility(4);
    }
}
