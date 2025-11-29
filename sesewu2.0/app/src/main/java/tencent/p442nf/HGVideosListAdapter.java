package tencent.p442nf;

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

/* renamed from: tencent.nf.i */
/* loaded from: classes.dex */
public final class HGVideosListAdapter extends BaseQuickAdapter<HGVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f14842q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HGVideosListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f14842q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, HGVideo hGVideo) {
        HGVideo hGVideo2 = hGVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(hGVideo2, "video");
        baseViewHolder.setText(R.id.video_title, hGVideo2.getMovName());
        GlideUtil.m2234a(this.f14842q, C1537k.f7616a, (ImageView) baseViewHolder.getView(R.id.video_img), C5964j.m2149i(C1537k.f7622g, hGVideo2.getCover()));
        baseViewHolder.setText(R.id.video_duration, hGVideo2.getMins());
    }
}
