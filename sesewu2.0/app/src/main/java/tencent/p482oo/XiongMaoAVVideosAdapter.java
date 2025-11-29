package tencent.p482oo;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1537k;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.oo.h */
/* loaded from: classes.dex */
public final class XiongMaoAVVideosAdapter extends BaseQuickAdapter<XiongMaoVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f16532q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiongMaoAVVideosAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f16532q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, XiongMaoVideo xiongMaoVideo) {
        XiongMaoVideo xiongMaoVideo2 = xiongMaoVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(xiongMaoVideo2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.video_title);
        textView.setText(xiongMaoVideo2.getTitle());
        textView.setTextColor(textView.getResources().getColor(R.color.black));
        String img = xiongMaoVideo2.getImg();
        C5964j.m2153e(img, "originalImgPath");
        GlideUtil.m2234a(this.f16532q, C1537k.f7616a, (ImageView) baseViewHolder.getView(R.id.video_img), C5964j.m2149i("XIONGMAO211120:", img));
    }
}
