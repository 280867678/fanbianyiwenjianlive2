package tencent.p752xf;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHHeJiCategory;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1541m;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.xf.g */
/* loaded from: classes.dex */
public final class KHCategoryListAdapter extends BaseQuickAdapter<KHHeJiCategory, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f25424q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KHCategoryListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f25424q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, KHHeJiCategory kHHeJiCategory) {
        KHHeJiCategory kHHeJiCategory2 = kHHeJiCategory;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(kHHeJiCategory2, "category");
        baseViewHolder.setText(R.id.video_title, kHHeJiCategory2.getChannelGroupName());
        GlideUtil.m2234a(this.f25424q, C1541m.f7641a, (ImageView) baseViewHolder.getView(R.id.video_img), kHHeJiCategory2.getImage());
    }
}
