package tencent.p043an;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQCategory;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1546o0;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.an.e */
/* loaded from: classes.dex */
public final class WQSQCategoriesAdapter extends BaseQuickAdapter<WQSQCategory, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f5596q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WQSQCategoriesAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f5596q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, WQSQCategory wQSQCategory) {
        WQSQCategory wQSQCategory2 = wQSQCategory;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(wQSQCategory2, "item");
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(wQSQCategory2.getTitle());
        GlideUtil.m2234a(this.f5596q, C1546o0.f7671a, (ImageView) baseViewHolder.getView(R.id.video_img), wQSQCategory2.getPic_url());
    }
}
