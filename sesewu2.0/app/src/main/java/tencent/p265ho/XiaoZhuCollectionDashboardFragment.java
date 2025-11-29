package tencent.p265ho;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuChannel;
import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuChannelsResponse;
import com.qq.ssw.v2.nidongde.xiaozhu.collection.XiaoZhuCollectionDetailActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.umeng.analytics.pro.UContent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p203fo.XiaoZhuApi;
import tencent.p244h3.AbstractC2229c;
import tencent.p362ks.Schedulers;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;

/* renamed from: tencent.ho.l */
/* loaded from: classes.dex */
public final class XiaoZhuCollectionDashboardFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: m0 */
    public static final /* synthetic */ int f10399m0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f10400k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public XiaoZhuCollectionDashboardAdapter f10401l0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f10400k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10400k0;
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
    /* renamed from: f1 */
    public void mo58f1(RecyclerView recyclerView) {
        C5964j.m2153e(recyclerView, "recyclerView");
        C5964j.m2153e(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.xz_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.xz_toolbar);
        classicsHeader.m11347k(R.color.white);
        smartRefreshLayout.m11341A(classicsHeader);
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
        Objects.requireNonNull(XiaoZhuApi.f9366a);
        XiaoZhuApi eVar = XiaoZhuApi.C2034a.f9368b;
        if (eVar != null) {
            CompositeDisposable aVar = this.f9200e0;
            C5964j.m2155c(eVar);
            aVar.mo1729c(eVar.m8544c(0, 100, "valid").m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.ho.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XiaoZhuCollectionDashboardFragment lVar = XiaoZhuCollectionDashboardFragment.this;
                    int i = XiaoZhuCollectionDashboardFragment.f10399m0;
                    C5964j.m2153e(lVar, "this$0");
                    List<XiaoZhuChannel> channels = ((XiaoZhuChannelsResponse) obj).getChannels();
                    ((SmartRefreshLayout) lVar.mo59e1(R.id.refreshLayout)).m11329q();
                    XiaoZhuCollectionDashboardAdapter kVar = lVar.f10401l0;
                    if (kVar != null) {
                        kVar.m8735r(channels);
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
        XiaoZhuCollectionDashboardAdapter kVar = this.f10401l0;
        if (kVar != null) {
            return kVar;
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
        this.f10400k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        XiaoZhuCollectionDashboardAdapter kVar = new XiaoZhuCollectionDashboardAdapter(this, R.layout.mm_dashboard_item);
        this.f10401l0 = kVar;
        if (kVar != null) {
            kVar.f8760i = new AbstractC2229c() { // from class: tencent.ho.h
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                    XiaoZhuCollectionDashboardFragment lVar = XiaoZhuCollectionDashboardFragment.this;
                    int i2 = XiaoZhuCollectionDashboardFragment.f10399m0;
                    C5964j.m2153e(lVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i);
                    XiaoZhuChannel xiaoZhuChannel = obj instanceof XiaoZhuChannel ? (XiaoZhuChannel) obj : null;
                    if (xiaoZhuChannel != null) {
                        Context M0 = lVar.m946M0();
                        Context M02 = lVar.m946M0();
                        C5964j.m2154d(M02, "requireContext()");
                        String valueOf = String.valueOf(xiaoZhuChannel.getId());
                        String title = xiaoZhuChannel.getTitle();
                        C5964j.m2153e(M02, UContent.f3484Q);
                        C5964j.m2153e(valueOf, "collectionId");
                        C5964j.m2153e(title, "title");
                        Intent intent = new Intent(M02, XiaoZhuCollectionDetailActivity.class);
                        intent.putExtra("key_activity_param_1", valueOf);
                        intent.putExtra("key_toolbar_title", title);
                        M0.startActivity(intent);
                    }
                }
            };
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }
}
