package tencent.p760xn;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.xiangyao.api.model.XiangYaoVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1560v0;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.xn.l */
/* loaded from: classes.dex */
public final class XiangYaoDSPVideosListAdapter extends BaseQuickAdapter<XiangYaoVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f25550q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiangYaoDSPVideosListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f25550q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, XiangYaoVideo xiangYaoVideo) {
        XiangYaoVideo xiangYaoVideo2 = xiangYaoVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(xiangYaoVideo2, "video");
        baseViewHolder.setText(R.id.video_title, xiangYaoVideo2.getTitle());
        GlideUtil.m2234a(this.f25550q, C1560v0.f7750b, (ImageView) baseViewHolder.getView(R.id.video_img), xiangYaoVideo2.getCover());
    }
}
