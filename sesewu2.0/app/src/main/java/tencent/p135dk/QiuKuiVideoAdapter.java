package tencent.p135dk;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1523d0;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.dk.h */
/* loaded from: classes.dex */
public final class QiuKuiVideoAdapter extends BaseQuickAdapter<QiuKuiVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f7982q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QiuKuiVideoAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f7982q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, QiuKuiVideo qiuKuiVideo) {
        QiuKuiVideo qiuKuiVideo2 = qiuKuiVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(qiuKuiVideo2, "video");
        baseViewHolder.setText(R.id.video_title, qiuKuiVideo2.getTitle());
        String img = qiuKuiVideo2.getImg();
        C5964j.m2153e(img, "imageUrl");
        String str = "BL210526:" + img;
        C5964j.m2154d(str, "pack(imageUrl)");
        GlideUtil.m2234a(this.f7982q, C1523d0.f7555a, (ImageView) baseViewHolder.getView(R.id.video_img), str);
    }
}
