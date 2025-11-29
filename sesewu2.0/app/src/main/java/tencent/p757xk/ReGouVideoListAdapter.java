package tencent.p757xk;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouDSPVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1537k;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.xk.h */
/* loaded from: classes.dex */
public final class ReGouVideoListAdapter extends BaseQuickAdapter<ReGouDSPVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f25504q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReGouVideoListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f25504q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, ReGouDSPVideo reGouDSPVideo) {
        ReGouDSPVideo reGouDSPVideo2 = reGouDSPVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(reGouDSPVideo2, "video");
        baseViewHolder.setText(R.id.video_title, reGouDSPVideo2.getName());
        String durationName = reGouDSPVideo2.getDurationName();
        if (durationName != null) {
            baseViewHolder.setText(R.id.video_duration, durationName);
        }
        GlideUtil.m2234a(this.f25504q, C1537k.f7616a, (ImageView) baseViewHolder.getView(R.id.video_img), reGouDSPVideo2.getPoster());
    }
}
