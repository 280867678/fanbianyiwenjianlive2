package tencent.p194ff;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGStyle;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p703vs.C5964j;

/* renamed from: tencent.ff.h */
/* loaded from: classes.dex */
public final class FGStyleContentAdapter extends BaseQuickAdapter<FGStyle, BaseViewHolder> implements AbstractC0809c {
    public FGStyleContentAdapter(int i) {
        super(i, null);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, FGStyle fGStyle) {
        FGStyle fGStyle2 = fGStyle;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(fGStyle2, "item");
        baseViewHolder.setText(R.id.content, fGStyle2.getName());
    }
}
