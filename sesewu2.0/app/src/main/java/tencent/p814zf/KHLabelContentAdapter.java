package tencent.p814zf;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHZQLabelContent;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1541m;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.zf.k */
/* loaded from: classes.dex */
public final class KHLabelContentAdapter extends BaseQuickAdapter<KHZQLabelContent, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f27476q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KHLabelContentAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f27476q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, KHZQLabelContent kHZQLabelContent) {
        KHZQLabelContent kHZQLabelContent2 = kHZQLabelContent;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(kHZQLabelContent2, "item");
        baseViewHolder.setText(R.id.kh_label_title, kHZQLabelContent2.getLableName());
        GlideUtil.m2234a(this.f27476q, C1541m.f7642b, (ImageView) baseViewHolder.getView(R.id.kh_label_img), kHZQLabelContent2.getImage());
    }
}
