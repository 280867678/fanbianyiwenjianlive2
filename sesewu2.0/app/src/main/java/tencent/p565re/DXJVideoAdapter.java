package tencent.p565re;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p095cc.CommonVideoAdapter;
import tencent.p127dc.C1559v;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.re.f */
/* loaded from: classes.dex */
public final class DXJVideoAdapter extends CommonVideoAdapter<DXJVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f19880q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DXJVideoAdapter(Fragment mVar, int i) {
        super(i, null, 2);
        C5964j.m2153e(mVar, "fragment");
        this.f19880q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        DXJVideo dXJVideo = (DXJVideo) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(dXJVideo, "item");
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(dXJVideo.getTitle());
        GlideUtil.m2234a(this.f19880q, C1559v.f7744a, (ImageView) baseViewHolder.getView(R.id.video_img), dXJVideo.getCoverimg());
    }
}
