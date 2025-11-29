package tencent.p379le;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p085c2.Glide;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p345kb.L;
import tencent.p410me.ComicContentInfo;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;
import tencent.p801z2.RequestOptions;

/* renamed from: tencent.le.b */
/* loaded from: classes.dex */
public final class ComicContentAdapter extends BaseQuickAdapter<ComicContentInfo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f13292q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComicContentAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f13292q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, ComicContentInfo bVar) {
        ComicContentInfo bVar2 = bVar;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(bVar2, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        Fragment mVar = this.f13292q;
        String str = bVar2.f13751b;
        RequestOptions fVar = GlideUtil.f22554a;
        try {
            Glide.m9549e(mVar).mo8288m().mo8291I(str).mo436a(GlideUtil.f22558e).m9535G(imageView);
        } catch (Exception e) {
            L.m7373a(e.getMessage());
        }
    }
}
