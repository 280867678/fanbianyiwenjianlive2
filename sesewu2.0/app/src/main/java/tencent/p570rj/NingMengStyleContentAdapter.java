package tencent.p570rj;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengLabel;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p703vs.C5964j;

/* renamed from: tencent.rj.h */
/* loaded from: classes.dex */
public final class NingMengStyleContentAdapter extends BaseQuickAdapter<NingMengLabel, BaseViewHolder> implements AbstractC0809c {
    public NingMengStyleContentAdapter(int i) {
        super(i, null);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, NingMengLabel ningMengLabel) {
        NingMengLabel ningMengLabel2 = ningMengLabel;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(ningMengLabel2, "item");
        baseViewHolder.setText(R.id.content, ningMengLabel2.getVlName());
    }
}
