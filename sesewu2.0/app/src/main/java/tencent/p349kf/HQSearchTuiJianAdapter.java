package tencent.p349kf;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.kf.m */
/* loaded from: classes.dex */
public final class HQSearchTuiJianAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HQSearchTuiJianAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e((CommonIndexSectionModel) obj, "item");
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar, "item");
    }
}
