package tencent.p571rk;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouDSPVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1560v0;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.rk.l */
/* loaded from: classes.dex */
public final class ReGouDSPVideosListAdapter extends BaseQuickAdapter<ReGouDSPVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f19988q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReGouDSPVideosListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f19988q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, ReGouDSPVideo reGouDSPVideo) {
        ReGouDSPVideo reGouDSPVideo2 = reGouDSPVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(reGouDSPVideo2, "video");
        baseViewHolder.setText(R.id.video_title, reGouDSPVideo2.getName());
        GlideUtil.m2234a(this.f19988q, C1560v0.f7750b, (ImageView) baseViewHolder.getView(R.id.video_img), reGouDSPVideo2.getPoster());
    }
}
