package tencent.p569ri;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.maomi.model.MMVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1559v;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ri.i */
/* loaded from: classes.dex */
public final class CollectionContentAdapter extends BaseQuickAdapter<MMVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f19941q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionContentAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f19941q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, MMVideo mMVideo) {
        MMVideo mMVideo2 = mMVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(mMVideo2, "item");
        baseViewHolder.setText(R.id.video_title, mMVideo2.getName());
        GlideUtil.m2234a(this.f19941q, C1559v.f7744a, (ImageView) baseViewHolder.getView(R.id.video_img), mMVideo2.getImage());
        baseViewHolder.setText(R.id.video_score, String.valueOf(mMVideo2.getRate()));
    }
}
