package tencent.p725wj;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1519c;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.wj.g */
/* loaded from: classes.dex */
public final class PaPaCategoryListAdapter extends BaseQuickAdapter<PaPaVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f23774q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaPaCategoryListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f23774q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, PaPaVideo paPaVideo) {
        PaPaVideo paPaVideo2 = paPaVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(paPaVideo2, "video");
        baseViewHolder.setText(R.id.video_title, paPaVideo2.getV_title());
        GlideUtil.m2234a(this.f23774q, C1519c.f7531a, (ImageView) baseViewHolder.getView(R.id.video_img), paPaVideo2.getV_cover());
    }
}
