package tencent.p409md;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuVideoModel;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1516b;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.md.i */
/* loaded from: classes.dex */
public final class AiQuVideoAdapter extends BaseQuickAdapter<AiQuVideoModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f13747q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiQuVideoAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f13747q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, AiQuVideoModel aiQuVideoModel) {
        AiQuVideoModel aiQuVideoModel2 = aiQuVideoModel;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aiQuVideoModel2, "video");
        baseViewHolder.setText(R.id.video_title, aiQuVideoModel2.getName());
        GlideUtil.m2234a(this.f13747q, C1516b.f7525a, (ImageView) baseViewHolder.getView(R.id.video_img), aiQuVideoModel2.getCover());
    }
}
