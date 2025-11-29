package tencent.p289ih;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJCategory;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1547p;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ih.f */
/* loaded from: classes.dex */
public final class LSJCategoriesAdapter extends BaseQuickAdapter<LSJCategory, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f10886q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LSJCategoriesAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f10886q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, LSJCategory lSJCategory) {
        LSJCategory lSJCategory2 = lSJCategory;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(lSJCategory2, "item");
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(C5964j.m2149i("#", lSJCategory2.getChoiceTitle()));
        GlideUtil.m2234a(this.f10886q, C1547p.f7674a, (ImageView) baseViewHolder.getView(R.id.video_img), lSJCategory2.getCoverImgUrl());
    }
}
