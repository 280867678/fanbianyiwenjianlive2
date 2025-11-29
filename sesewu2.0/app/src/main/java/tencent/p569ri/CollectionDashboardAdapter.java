package tencent.p569ri;

import android.widget.ImageView;
import com.qq.ssw.v2.nidongde.maomi.collection.CollectionDashboardVH;
import com.qq.ssw.v2.nidongde.maomi.model.MMCollectionModel;
import com.qq.ssw6.R;
import tencent.p127dc.C1559v;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ri.j */
/* loaded from: classes.dex */
public final class CollectionDashboardAdapter extends BaseQuickAdapter<MMCollectionModel, CollectionDashboardVH> {

    /* renamed from: q */
    public final Fragment f19942q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionDashboardAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f19942q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(CollectionDashboardVH collectionDashboardVH, MMCollectionModel mMCollectionModel) {
        CollectionDashboardVH collectionDashboardVH2 = collectionDashboardVH;
        MMCollectionModel mMCollectionModel2 = mMCollectionModel;
        C5964j.m2153e(collectionDashboardVH2, "holder");
        C5964j.m2153e(mMCollectionModel2, "item");
        collectionDashboardVH2.setText(R.id.title, mMCollectionModel2.getName());
        GlideUtil.m2234a(this.f19942q, C1559v.f7745b, (ImageView) collectionDashboardVH2.getView(R.id.icon), mMCollectionModel2.getImage());
    }
}
