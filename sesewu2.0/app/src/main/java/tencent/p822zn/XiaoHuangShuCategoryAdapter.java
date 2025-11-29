package tencent.p822zn;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuCategory;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p703vs.C5964j;

/* renamed from: tencent.zn.f */
/* loaded from: classes.dex */
public final class XiaoHuangShuCategoryAdapter extends BaseQuickAdapter<XiaoHuangShuCategory, BaseViewHolder> implements AbstractC0809c {
    public XiaoHuangShuCategoryAdapter(int i) {
        super(i, null);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, XiaoHuangShuCategory xiaoHuangShuCategory) {
        XiaoHuangShuCategory xiaoHuangShuCategory2 = xiaoHuangShuCategory;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(xiaoHuangShuCategory2, "item");
        baseViewHolder.setText(R.id.content, xiaoHuangShuCategory2.getName());
    }
}
