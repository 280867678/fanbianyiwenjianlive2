package tencent.p721wf;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1541m;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p195fg.KHUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.wf.i */
/* loaded from: classes.dex */
public final class KHVideosListAdapter extends BaseQuickAdapter<KHVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f23748q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KHVideosListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f23748q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, KHVideo kHVideo) {
        KHVideo kHVideo2 = kHVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(kHVideo2, "video");
        baseViewHolder.setText(R.id.video_title, kHVideo2.getTitle());
        GlideUtil.m2234a(this.f23748q, C1541m.f7641a, (ImageView) baseViewHolder.getView(R.id.video_img), kHVideo2.getCover());
        baseViewHolder.setText(R.id.video_score, KHUtil.m8562d(kHVideo2.getVisits()));
        baseViewHolder.setText(R.id.video_duration, kHVideo2.getTimes());
    }
}
