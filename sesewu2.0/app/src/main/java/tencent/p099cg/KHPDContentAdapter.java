package tencent.p099cg;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHPD;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1541m;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.cg.i */
/* loaded from: classes.dex */
public final class KHPDContentAdapter extends BaseQuickAdapter<KHPD, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f6835q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KHPDContentAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f6835q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, KHPD khpd) {
        KHPD khpd2 = khpd;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(khpd2, "item");
        baseViewHolder.setText(R.id.kh_label_title, khpd2.getChannelName());
        GlideUtil.m2234a(this.f6835q, C1541m.f7642b, (ImageView) baseViewHolder.getView(R.id.kh_label_img), khpd2.getImage());
    }
}
