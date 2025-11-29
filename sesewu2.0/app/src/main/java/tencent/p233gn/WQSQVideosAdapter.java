package tencent.p233gn;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1546o0;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.gn.f */
/* loaded from: classes.dex */
public final class WQSQVideosAdapter extends BaseQuickAdapter<WQSQVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f9949q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WQSQVideosAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f9949q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, WQSQVideo wQSQVideo) {
        WQSQVideo wQSQVideo2 = wQSQVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(wQSQVideo2, "item");
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(wQSQVideo2.getName());
        GlideUtil.m2234a(this.f9949q, C1546o0.f7671a, (ImageView) baseViewHolder.getView(R.id.video_img), wQSQVideo2.getLogo());
    }
}
