package tencent.p511pm;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.tom.api.model.response.TomVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1559v;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.pm.j */
/* loaded from: classes.dex */
public final class TomVideosAdapter extends BaseQuickAdapter<TomVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f17282q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TomVideosAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f17282q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, TomVideo tomVideo) {
        TomVideo tomVideo2 = tomVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(tomVideo2, "item");
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(tomVideo2.getTitle());
        GlideUtil.m2234a(this.f17282q, C1559v.f7744a, (ImageView) baseViewHolder.getView(R.id.video_img), tomVideo2.getTitlepic());
    }
}
