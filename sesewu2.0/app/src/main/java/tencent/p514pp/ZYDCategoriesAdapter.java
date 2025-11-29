package tencent.p514pp;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDCategory;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1559v;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.pp.e */
/* loaded from: classes.dex */
public final class ZYDCategoriesAdapter extends BaseQuickAdapter<ZYDCategory, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f17318q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZYDCategoriesAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f17318q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, ZYDCategory zYDCategory) {
        ZYDCategory zYDCategory2 = zYDCategory;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(zYDCategory2, "item");
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(zYDCategory2.getTitle());
        GlideUtil.m2234a(this.f17318q, C1559v.f7744a, (ImageView) baseViewHolder.getView(R.id.video_img), zYDCategory2.getThumb());
    }
}
