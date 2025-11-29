package tencent.p513po;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassify;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1537k;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.po.g */
/* loaded from: classes.dex */
public final class XiongMaoZhuanTiAdapter extends BaseQuickAdapter<XiongMaoVideoClassify, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f17313q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiongMaoZhuanTiAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f17313q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, XiongMaoVideoClassify xiongMaoVideoClassify) {
        XiongMaoVideoClassify xiongMaoVideoClassify2 = xiongMaoVideoClassify;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(xiongMaoVideoClassify2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.video_title);
        textView.setText(xiongMaoVideoClassify2.getName());
        textView.setTextColor(textView.getResources().getColor(R.color.black));
        String images = xiongMaoVideoClassify2.getImages();
        C5964j.m2153e(images, "originalImgPath");
        GlideUtil.m2234a(this.f17313q, C1537k.f7616a, (ImageView) baseViewHolder.getView(R.id.video_img), C5964j.m2149i("XIONGMAO211120:", images));
    }
}
