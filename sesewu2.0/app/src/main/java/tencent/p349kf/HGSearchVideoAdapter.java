package tencent.p349kf;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1537k;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.kf.l */
/* loaded from: classes.dex */
public final class HGSearchVideoAdapter extends BaseQuickAdapter<HGVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f12827q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HGSearchVideoAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f12827q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, HGVideo hGVideo) {
        HGVideo hGVideo2 = hGVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(hGVideo2, "video");
        baseViewHolder.setText(R.id.video_title, hGVideo2.getMovName());
        baseViewHolder.getView(R.id.video_duration).setVisibility(4);
        baseViewHolder.getView(R.id.bottom_text_bg).setVisibility(4);
        GlideUtil.m2234a(this.f12827q, C1537k.f7616a, (ImageView) baseViewHolder.getView(R.id.video_img), C5964j.m2149i(C1537k.f7623h, hGVideo2.getCover()));
    }
}
