package tencent.p255he;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p095cc.CommonVideoAdapter;
import tencent.p127dc.C1537k;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.he.k */
/* loaded from: classes.dex */
public final class BangBangTangVideosListAdapter extends CommonVideoAdapter<BangBangVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f10263q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BangBangTangVideosListAdapter(Fragment mVar, int i) {
        super(i, null, 2);
        C5964j.m2153e(mVar, "fragment");
        this.f10263q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        BangBangVideo bangBangVideo = (BangBangVideo) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(bangBangVideo, "video");
        baseViewHolder.setText(R.id.video_title, bangBangVideo.getTitle());
        GlideUtil.m2234a(this.f10263q, C1537k.f7616a, (ImageView) baseViewHolder.getView(R.id.video_img), bangBangVideo.getImgUrl());
        baseViewHolder.setText(R.id.video_duration, bangBangVideo.getTimeDuration());
    }
}
