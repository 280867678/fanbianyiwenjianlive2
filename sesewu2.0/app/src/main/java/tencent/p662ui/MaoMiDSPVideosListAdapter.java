package tencent.p662ui;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.maomi.model.MaoMiDSPVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1560v0;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ui.k */
/* loaded from: classes.dex */
public final class MaoMiDSPVideosListAdapter extends BaseQuickAdapter<MaoMiDSPVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f21485q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaoMiDSPVideosListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f21485q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, MaoMiDSPVideo maoMiDSPVideo) {
        MaoMiDSPVideo maoMiDSPVideo2 = maoMiDSPVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(maoMiDSPVideo2, "video");
        baseViewHolder.setText(R.id.video_title, maoMiDSPVideo2.getTitle());
        GlideUtil.m2234a(this.f21485q, C1560v0.f7750b, (ImageView) baseViewHolder.getView(R.id.video_img), maoMiDSPVideo2.getVideo_img());
    }
}
