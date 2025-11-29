package tencent.p196fh;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1560v0;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.fh.k */
/* loaded from: classes.dex */
public final class LaiLiaoDSPVideosListAdapter extends BaseQuickAdapter<LaiLiaoVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f9300q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaiLiaoDSPVideosListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f9300q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, LaiLiaoVideo laiLiaoVideo) {
        LaiLiaoVideo laiLiaoVideo2 = laiLiaoVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(laiLiaoVideo2, "video");
        baseViewHolder.setText(R.id.video_title, laiLiaoVideo2.getTitle());
        GlideUtil.m2234a(this.f9300q, C1560v0.f7750b, (ImageView) baseViewHolder.getView(R.id.video_img), laiLiaoVideo2.getThumb());
    }
}
