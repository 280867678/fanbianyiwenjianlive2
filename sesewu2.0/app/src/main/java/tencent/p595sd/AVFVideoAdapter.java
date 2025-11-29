package tencent.p595sd;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p095cc.CommonVideoAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;
import tencent.p801z2.RequestOptions;

/* renamed from: tencent.sd.w */
/* loaded from: classes.dex */
public final class AVFVideoAdapter extends CommonVideoAdapter<AVFVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f20247q;

    /* renamed from: r */
    public final RequestOptions f20248r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AVFVideoAdapter(Fragment mVar, int i, RequestOptions fVar) {
        super(i, null, 2);
        C5964j.m2153e(mVar, "fragment");
        C5964j.m2153e(fVar, "imgLoadOption");
        this.f20247q = mVar;
        this.f20248r = fVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        AVFVideo aVFVideo = (AVFVideo) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVFVideo, "video");
        baseViewHolder.setText(R.id.video_title, aVFVideo.getTitle());
        GlideUtil.m2234a(this.f20247q, this.f20248r, (ImageView) baseViewHolder.getView(R.id.video_img), aVFVideo.getVideoImg());
    }
}
