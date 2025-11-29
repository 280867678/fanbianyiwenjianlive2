package tencent.p724wi;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.maomi.model.MMNovelModel;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1559v;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.wi.i */
/* loaded from: classes.dex */
public final class NovelListAdapter extends BaseQuickAdapter<MMNovelModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f23760q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f23760q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, MMNovelModel mMNovelModel) {
        MMNovelModel mMNovelModel2 = mMNovelModel;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(mMNovelModel2, "item");
        baseViewHolder.setText(R.id.novel_title, mMNovelModel2.getTitle());
        GlideUtil.m2234a(this.f23760q, C1559v.f7744a, (ImageView) baseViewHolder.getView(R.id.novel_img), mMNovelModel2.getThumb());
    }
}
