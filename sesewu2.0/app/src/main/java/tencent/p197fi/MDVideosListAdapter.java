package tencent.p197fi;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1537k;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.fi.q */
/* loaded from: classes.dex */
public final class MDVideosListAdapter extends BaseQuickAdapter<MDVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f9328q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDVideosListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f9328q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, MDVideo mDVideo) {
        MDVideo mDVideo2 = mDVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(mDVideo2, "video");
        baseViewHolder.setText(R.id.video_title, mDVideo2.getVod_name());
        baseViewHolder.setText(R.id.video_duration, mDVideo2.getVod_length());
        GlideUtil.m2234a(this.f9328q, C1537k.f7616a, (ImageView) baseViewHolder.getView(R.id.video_img), mDVideo2.getImageUrl());
    }
}
