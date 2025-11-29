package tencent.p752xf;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCommonRequest;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHHeJiCategory;
import com.qq.ssw.v2.nidongde.p010kh.collection.KHCollectionActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment;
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

/* renamed from: tencent.xf.h */
/* loaded from: classes.dex */
public final class KHHeJiListFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f25425n0 = 0;

    /* renamed from: l0 */
    public Map<Integer, View> f25426l0 = new LinkedHashMap();

    /* renamed from: m0 */
    public KHCategoryListAdapter f25427m0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((LinearLayout) mo59e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.kh_bg));
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.kh_toolbar));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f25426l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f25426l0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.kh_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.kh_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.xf.a
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                KHHeJiListFragment hVar = KHHeJiListFragment.this;
                int i = KHHeJiListFragment.f25425n0;
                C5964j.m2153e(hVar, "this$0");
                C5964j.m2153e(fVar, "it");
                hVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.kh_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new LinearLayoutManager(m946M0());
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
            KHCommonRequest a = KHUtil.m8565a(null);
            C5964j.m2155c(a);
            C5964j.m2154d(a, "buildRequestParams(null)!!");
            CompositeDisposable aVar = this.f9200e0;
            KHApi aVar2 = KHApi.C5871a.f22599b;
            C5964j.m2155c(aVar2);
            C5964j.m2154d(c, "headers");
            aVar.mo1729c(aVar2.m2211k(c, a).m3712c(C6767d.f25421a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.xf.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KHHeJiListFragment hVar = KHHeJiListFragment.this;
                    List list = (List) obj;
                    int i = KHHeJiListFragment.f25425n0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    KHCategoryListAdapter gVar = hVar.f25427m0;
                    if (gVar != null) {
                        gVar.m8741i().m9963f();
                        KHCategoryListAdapter gVar2 = hVar.f25427m0;
                        if (gVar2 != null) {
                            LoadMoreModule.m9962g(gVar2.m8741i(), false, 1, null);
                            KHCategoryListAdapter gVar3 = hVar.f25427m0;
                            if (gVar3 != null) {
                                gVar3.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.xf.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KHHeJiListFragment hVar = KHHeJiListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i = KHHeJiListFragment.f25425n0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    KHCategoryListAdapter gVar = hVar.f25427m0;
                    if (gVar != null) {
                        gVar.m8741i().m9963f();
                        KHCategoryListAdapter gVar2 = hVar.f25427m0;
                        if (gVar2 != null) {
                            LoadMoreModule.m9962g(gVar2.m8741i(), false, 1, null);
                            AnimatorSetCompat.m2317s0("无更多更数据");
                            return;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }));
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        KHCategoryListAdapter gVar = this.f25427m0;
        if (gVar != null) {
            return gVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3777r(6.0f));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f25426l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        KHCategoryListAdapter gVar = new KHCategoryListAdapter(this, R.layout.kh_category_item);
        this.f25427m0 = gVar;
        if (gVar != null) {
            gVar.m8741i().m9960i(false);
            KHCategoryListAdapter gVar2 = this.f25427m0;
            if (gVar2 != null) {
                gVar2.f8760i = new AbstractC2229c() { // from class: tencent.xf.f
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                        KHHeJiListFragment hVar = KHHeJiListFragment.this;
                        int i2 = KHHeJiListFragment.f25425n0;
                        C5964j.m2153e(hVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i);
                        KHHeJiCategory kHHeJiCategory = obj instanceof KHHeJiCategory ? (KHHeJiCategory) obj : null;
                        if (kHHeJiCategory != null) {
                            ActivityC6903p K0 = hVar.m950K0();
                            C5964j.m2154d(K0, "requireActivity()");
                            hVar.m926W0(KHCollectionActivity.m11574C(K0, kHHeJiCategory.getChannelIdStrings(), kHHeJiCategory.getChannelGroupName(), 4));
                        }
                    }
                };
            } else {
                C5964j.m2147k("adapter");
                throw null;
            }
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: o1 */
    public void mo92o1() {
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.xf.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KHHeJiListFragment hVar = KHHeJiListFragment.this;
                int i = KHHeJiListFragment.f25425n0;
                C5964j.m2153e(hVar, "this$0");
                hVar.m950K0().finish();
            }
        });
        ((TextView) mo59e1(R.id.nav_title)).setText("合集");
        ((TextView) mo59e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.white));
        ((ImageView) mo59e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.white)));
    }
}
