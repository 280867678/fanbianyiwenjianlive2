package tencent.p819zk;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeZhuanTi;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1519c;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.zk.f */
/* loaded from: classes.dex */
public final class RiYeCategoriesAdapter extends BaseQuickAdapter<RiYeZhuanTi, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f27545q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RiYeCategoriesAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f27545q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, RiYeZhuanTi riYeZhuanTi) {
        RiYeZhuanTi riYeZhuanTi2 = riYeZhuanTi;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(riYeZhuanTi2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.video_title);
        textView.setText(riYeZhuanTi2.getTitle());
        textView.setTextColor(textView.getResources().getColor(R.color.you_shou_indicator_normal));
        String pic = riYeZhuanTi2.getPic();
        C5964j.m2153e(pic, "originalImgPath");
        GlideUtil.m2234a(this.f27545q, C1519c.f7531a, (ImageView) baseViewHolder.getView(R.id.video_img), C5964j.m2149i("RIYE211114:", pic));
    }
}
