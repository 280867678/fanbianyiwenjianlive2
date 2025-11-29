package tencent.p265ho;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuChannel;
import com.qq.ssw6.R;
import tencent.p127dc.C1559v;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ho.k */
/* loaded from: classes.dex */
public final class XiaoZhuCollectionDashboardAdapter extends BaseQuickAdapter<XiaoZhuChannel, BaseViewHolder> {

    /* renamed from: q */
    public final Fragment f10398q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiaoZhuCollectionDashboardAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f10398q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, XiaoZhuChannel xiaoZhuChannel) {
        XiaoZhuChannel xiaoZhuChannel2 = xiaoZhuChannel;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(xiaoZhuChannel2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.title);
        textView.setText(xiaoZhuChannel2.getTitle());
        textView.setTextColor(textView.getResources().getColor(R.color.xz_text_normal_color));
        GlideUtil.m2234a(this.f10398q, C1559v.f7745b, (ImageView) baseViewHolder.getView(R.id.icon), xiaoZhuChannel2.getImgUrl());
    }
}
