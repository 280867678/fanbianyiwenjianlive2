package tencent.p569ri;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.qq.ssw.v2.nidongde.maomi.collection.MMCollectionDetailActivity;
import com.qq.ssw.v2.nidongde.maomi.model.MMCollectionModel;
import com.qq.ssw.v2.nidongde.maomi.model.MMResponse;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p362ks.Schedulers;
import tencent.p538qi.MMApi;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;

/* renamed from: tencent.ri.l */
/* loaded from: classes.dex */
public final class MMCollectionDashboardFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: m0 */
    public static final /* synthetic */ int f19949m0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f19950k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public CollectionDashboardAdapter f19951l0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f19950k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f19950k0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.f25994P;
        if (view2 == null || (findViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m946M0());
        materialHeader.m11342j(R.color.mm_primary_color);
        smartRefreshLayout.m11341A(materialHeader);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new StaggeredGridLayoutManager(3, 1);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        Objects.requireNonNull(MMApi.f18193a);
        MMApi eVar = MMApi.C4647a.f18195b;
        if (eVar != null) {
            CompositeDisposable aVar = this.f9200e0;
            C5964j.m2155c(eVar);
            aVar.mo1729c(eVar.m4511c().m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.ri.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MMCollectionDashboardFragment lVar = MMCollectionDashboardFragment.this;
                    int i = MMCollectionDashboardFragment.f19949m0;
                    C5964j.m2153e(lVar, "this$0");
                    List list = (List) ((MMResponse) obj).getData();
                    ((SmartRefreshLayout) lVar.mo59e1(R.id.refreshLayout)).m11329q();
                    CollectionDashboardAdapter jVar = lVar.f19951l0;
                    if (jVar != null) {
                        jVar.m8735r(list);
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, C6840a.f25597d, C6840a.f25595b, C6840a.f25596c));
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        CollectionDashboardAdapter jVar = this.f19951l0;
        if (jVar != null) {
            return jVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(15.0f), true, 0, 0, 12);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f19950k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        CollectionDashboardAdapter jVar = new CollectionDashboardAdapter(this, R.layout.mm_dashboard_item);
        this.f19951l0 = jVar;
        if (jVar != null) {
            jVar.f8760i = new AbstractC2229c() { // from class: tencent.ri.g
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                    MMCollectionDashboardFragment lVar = MMCollectionDashboardFragment.this;
                    int i2 = MMCollectionDashboardFragment.f19949m0;
                    C5964j.m2153e(lVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i);
                    MMCollectionModel mMCollectionModel = obj instanceof MMCollectionModel ? (MMCollectionModel) obj : null;
                    if (mMCollectionModel != null) {
                        Context M0 = lVar.m946M0();
                        Context M02 = lVar.m946M0();
                        C5964j.m2154d(M02, "requireContext()");
                        M0.startActivity(MMCollectionDetailActivity.m11526C(M02, String.valueOf(mMCollectionModel.getId()), mMCollectionModel.getName()));
                    }
                }
            };
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }
}
