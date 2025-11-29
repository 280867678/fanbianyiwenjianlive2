package tencent.p384lj;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.p014mt.api.model.response.MTV2Video;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1559v;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.lj.k */
/* loaded from: classes.dex */
public final class MTVideosAdapter extends BaseQuickAdapter<MTV2Video, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f13451q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MTVideosAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f13451q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, MTV2Video mTV2Video) {
        MTV2Video mTV2Video2 = mTV2Video;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(mTV2Video2, "item");
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(mTV2Video2.getVod_name());
        GlideUtil.m2234a(this.f13451q, C1559v.f7744a, (ImageView) baseViewHolder.getView(R.id.video_img), mTV2Video2.getVod_pic());
    }
}
