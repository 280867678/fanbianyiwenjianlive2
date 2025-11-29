package tencent.p357kn;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.xfb.api.model.XFBVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1559v;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.kn.f */
/* loaded from: classes.dex */
public final class XFBVideoAdapter extends BaseQuickAdapter<XFBVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f12935q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XFBVideoAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f12935q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, XFBVideo xFBVideo) {
        XFBVideo xFBVideo2 = xFBVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(xFBVideo2, "item");
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(xFBVideo2.getBiaoti());
        GlideUtil.m2234a(this.f12935q, C1559v.f7744a, (ImageView) baseViewHolder.getView(R.id.video_img), xFBVideo2.getTupian());
    }
}
