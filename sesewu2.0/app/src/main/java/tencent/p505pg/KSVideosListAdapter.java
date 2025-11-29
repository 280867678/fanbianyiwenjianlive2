package tencent.p505pg;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1537k;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.pg.g */
/* loaded from: classes.dex */
public final class KSVideosListAdapter extends BaseQuickAdapter<KSVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f17252q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KSVideosListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f17252q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, KSVideo kSVideo) {
        KSVideo kSVideo2 = kSVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(kSVideo2, "video");
        baseViewHolder.setText(R.id.video_title, kSVideo2.getTitle());
        GlideUtil.m2234a(this.f17252q, C1537k.f7616a, (ImageView) baseViewHolder.getView(R.id.video_img), C5964j.m2149i("KS_IMG:", kSVideo2.getThumbImg()));
    }
}
