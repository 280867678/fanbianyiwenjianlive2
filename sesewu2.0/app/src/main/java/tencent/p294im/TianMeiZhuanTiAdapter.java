package tencent.p294im;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeZhuanTi;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1519c;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p718wc.TianMeiFakeImageUtil;
import tencent.p768y0.Fragment;

/* renamed from: tencent.im.e */
/* loaded from: classes.dex */
public final class TianMeiZhuanTiAdapter extends BaseQuickAdapter<TianMeiFakeZhuanTi, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f10937q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TianMeiZhuanTiAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f10937q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, TianMeiFakeZhuanTi tianMeiFakeZhuanTi) {
        TianMeiFakeZhuanTi tianMeiFakeZhuanTi2 = tianMeiFakeZhuanTi;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(tianMeiFakeZhuanTi2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.video_title);
        textView.setText(tianMeiFakeZhuanTi2.getName());
        textView.setTextColor(textView.getResources().getColor(R.color.you_shou_indicator_normal));
        GlideUtil.m2234a(this.f10937q, C1519c.f7531a, (ImageView) baseViewHolder.getView(R.id.video_img), TianMeiFakeImageUtil.m1796a(tianMeiFakeZhuanTi2.getH_image()));
    }
}
