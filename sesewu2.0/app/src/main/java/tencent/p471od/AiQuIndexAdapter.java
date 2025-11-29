package tencent.p471od;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuHomeCategoryModel;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuVideoModel;
import com.qq.ssw6.R;
import tencent.p127dc.C1516b;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.od.f */
/* loaded from: classes.dex */
public final class AiQuIndexAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {

    /* renamed from: s */
    public final Fragment f16386s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiQuIndexAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f16386s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        AiQuVideoModel aiQuVideoModel = (AiQuVideoModel) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, aiQuVideoModel.getName());
        GlideUtil.m2234a(this.f16386s, C1516b.f7525a, (ImageView) baseViewHolder.getView(R.id.video_img), aiQuVideoModel.getCover());
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        ((TextView) baseViewHolder.getView(R.id.header_content)).setText(((AiQuHomeCategoryModel) aVar2.f9906b).getName());
    }
}
