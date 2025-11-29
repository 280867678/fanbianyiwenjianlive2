package tencent.p814zf;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCommonRequest;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHZQLabelContent;
import com.qq.ssw.v2.nidongde.p010kh.collection.KHCollectionActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p195fg.KHUtil;
import tencent.p244h3.AbstractC2229c;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p690vf.KHApi;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.zf.l */
/* loaded from: classes.dex */
public final class KHLabelContentFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f27477n0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f27478k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public final KHLabelContentAdapter f27479l0 = new KHLabelContentAdapter(this, R.layout.kh_label_contentl_item);

    /* renamed from: m0 */
    public String f27480m0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f27478k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…t.KEY_ACTIVITY_PARAM_1)!!");
        this.f27480m0 = string;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f27478k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.white));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.white);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.zf.a
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                KHLabelContentFragment lVar = KHLabelContentFragment.this;
                int i = KHLabelContentFragment.f27477n0;
                C5964j.m2153e(lVar, "this$0");
                C5964j.m2153e(fVar, "it");
                lVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.white));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), 3);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        Objects.requireNonNull(KHApi.f22597a);
        if (KHApi.C5871a.f22599b != null) {
            Map<String, String> c = KHUtil.m8563c();
            TreeMap treeMap = new TreeMap();
            treeMap.put("labelClassifyId", this.f27480m0);
            treeMap.put("pageIndex", "1");
            treeMap.put("pageSize", "30");
            KHCommonRequest a = KHUtil.m8565a(treeMap);
            C5964j.m2155c(a);
            C5964j.m2154d(a, "buildRequestParams(extraParam)!!");
            CompositeDisposable aVar = this.f9200e0;
            KHApi aVar2 = KHApi.C5871a.f22599b;
            C5964j.m2155c(aVar2);
            C5964j.m2154d(c, "headers");
            aVar.mo1729c(aVar2.m2221a(c, a).m3712c(C7212b.f27466a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.zf.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KHLabelContentFragment lVar = KHLabelContentFragment.this;
                    List list = (List) obj;
                    int i = KHLabelContentFragment.f27477n0;
                    C5964j.m2153e(lVar, "this$0");
                    ((SmartRefreshLayout) lVar.mo59e1(R.id.refreshLayout)).m11329q();
                    lVar.f27479l0.m8741i().m9963f();
                    C5964j.m2154d(list, "it");
                    lVar.f27479l0.m8735r(list);
                }
            }, new AbstractC5960c() { // from class: tencent.zf.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KHLabelContentFragment lVar = KHLabelContentFragment.this;
                    Throwable th = (Throwable) obj;
                    int i = KHLabelContentFragment.f27477n0;
                    C5964j.m2153e(lVar, "this$0");
                    ((SmartRefreshLayout) lVar.mo59e1(R.id.refreshLayout)).m11329q();
                    lVar.f27479l0.m8741i().m9963f();
                    AnimatorSetCompat.m2317s0("无更多更数据");
                }
            }));
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f27479l0;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(15.0f), false, 0, 0, 14);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f27478k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        this.f27479l0.f8760i = new AbstractC2229c() { // from class: tencent.zf.e
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                KHLabelContentFragment lVar = KHLabelContentFragment.this;
                int i2 = KHLabelContentFragment.f27477n0;
                C5964j.m2153e(lVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                KHZQLabelContent kHZQLabelContent = obj instanceof KHZQLabelContent ? (KHZQLabelContent) obj : null;
                if (kHZQLabelContent != null) {
                    ActivityC6903p K0 = lVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    lVar.m926W0(KHCollectionActivity.m11574C(K0, kHZQLabelContent.getLableId(), kHZQLabelContent.getLableName(), 1));
                }
            }
        };
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }
}
