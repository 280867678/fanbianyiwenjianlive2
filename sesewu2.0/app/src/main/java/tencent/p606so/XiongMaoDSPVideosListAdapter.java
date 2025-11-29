package tencent.p606so;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1560v0;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.so.l */
/* loaded from: classes.dex */
public final class XiongMaoDSPVideosListAdapter extends BaseQuickAdapter<XiongMaoVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f20372q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiongMaoDSPVideosListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f20372q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, XiongMaoVideo xiongMaoVideo) {
        XiongMaoVideo xiongMaoVideo2 = xiongMaoVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(xiongMaoVideo2, "video");
        baseViewHolder.setText(R.id.video_title, xiongMaoVideo2.getTitle());
        String img = xiongMaoVideo2.getImg();
        C5964j.m2153e(img, "originalImgPath");
        GlideUtil.m2234a(this.f20372q, C1560v0.f7750b, (ImageView) baseViewHolder.getView(R.id.video_img), C5964j.m2149i("XIONGMAO211120:", img));
    }
}
