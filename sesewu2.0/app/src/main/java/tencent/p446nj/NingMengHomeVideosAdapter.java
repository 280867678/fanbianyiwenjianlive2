package tencent.p446nj;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1567z;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.nj.r */
/* loaded from: classes.dex */
public final class NingMengHomeVideosAdapter extends BaseQuickAdapter<NingMengVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f14907q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NingMengHomeVideosAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f14907q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, NingMengVideo ningMengVideo) {
        NingMengVideo ningMengVideo2 = ningMengVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(ningMengVideo2, "item");
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(ningMengVideo2.getTitle());
        GlideUtil.m2234a(this.f14907q, C1567z.f7797a, (ImageView) baseViewHolder.getView(R.id.video_img), ningMengVideo2.getCover());
    }
}
