package tencent.p447nk;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1520c0;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.nk.h */
/* loaded from: classes.dex */
public final class QiYouVideosAdapter extends BaseQuickAdapter<QiYouVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f14922q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QiYouVideosAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f14922q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, QiYouVideo qiYouVideo) {
        QiYouVideo qiYouVideo2 = qiYouVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(qiYouVideo2, "video");
        TextView textView = (TextView) baseViewHolder.getView(R.id.video_title);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.white));
        textView.setText(qiYouVideo2.getTitle());
        baseViewHolder.setText(R.id.video_duration, qiYouVideo2.getDurationStr());
        GlideUtil.m2234a(this.f14922q, C1520c0.f7534a, (ImageView) baseViewHolder.getView(R.id.video_img), C5964j.m2149i("KS_IMG:", qiYouVideo2.getImgUrl()));
    }
}
