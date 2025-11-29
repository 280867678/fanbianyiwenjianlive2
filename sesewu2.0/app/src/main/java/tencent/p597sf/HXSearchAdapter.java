package tencent.p597sf;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXVideo;
import com.qq.ssw6.R;
import tencent.p127dc.C1539l;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p659uf.HXImgUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.sf.m */
/* loaded from: classes.dex */
public final class HXSearchAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {

    /* renamed from: s */
    public final Fragment f20261s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HXSearchAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f20261s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        HXVideo hXVideo = (HXVideo) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, hXVideo.getTitle());
        GlideUtil.m2234a(this.f20261s, C1539l.f7636a, (ImageView) baseViewHolder.getView(R.id.video_img), HXImgUtil.m3046b(hXVideo.getThumb()));
        baseViewHolder.setText(R.id.video_score, hXVideo.getScore());
        baseViewHolder.setText(R.id.video_duration, hXVideo.getDuration());
        baseViewHolder.getView(R.id.icon_bf).setVisibility(8);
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
