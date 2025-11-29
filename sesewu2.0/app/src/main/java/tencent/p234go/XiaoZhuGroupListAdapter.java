package tencent.p234go;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1558u0;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.go.j */
/* loaded from: classes.dex */
public final class XiaoZhuGroupListAdapter extends BaseQuickAdapter<XiaoZhuVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f9967q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiaoZhuGroupListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f9967q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, XiaoZhuVideo xiaoZhuVideo) {
        XiaoZhuVideo xiaoZhuVideo2 = xiaoZhuVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(xiaoZhuVideo2, "video");
        baseViewHolder.setText(R.id.video_title, xiaoZhuVideo2.getTitle());
        baseViewHolder.setText(R.id.video_score, xiaoZhuVideo2.getGrade());
        GlideUtil.m2234a(this.f9967q, C1558u0.f7739a, (ImageView) baseViewHolder.getView(R.id.video_img), xiaoZhuVideo2.getImgUrl_4_3());
    }
}
