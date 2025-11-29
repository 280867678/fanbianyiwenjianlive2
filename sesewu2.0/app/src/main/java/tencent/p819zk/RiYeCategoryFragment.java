package tencent.p819zk;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeZhuanTi;
import com.qq.ssw.v2.nidongde.riye.category.RiYeCategoryDetailActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.umeng.analytics.pro.UContent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p788yk.RiYeApi;

/* renamed from: tencent.zk.g */
/* loaded from: classes.dex */
public final class RiYeCategoryFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f27546n0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f27547k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public int f27548l0;

    /* renamed from: m0 */
    public RiYeCategoriesAdapter f27549m0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f27547k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("LT_VIDEOS_PATH_KEY");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getString(LT_VIDEOS_PATH_KEY)!!");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f27547k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.you_shou_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.you_shou_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.you_shou_bg));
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
        this.f27548l0 = 0;
        m80o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        RiYeCategoriesAdapter fVar = this.f27549m0;
        if (fVar != null) {
            return fVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(4), 0, 4);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f27547k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        RiYeCategoriesAdapter fVar = new RiYeCategoriesAdapter(this, R.layout.zyd_category_item);
        this.f27549m0 = fVar;
        if (fVar != null) {
            LoadMoreModule i = fVar.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.zk.c
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    RiYeCategoryFragment gVar = RiYeCategoryFragment.this;
                    int i2 = RiYeCategoryFragment.f27546n0;
                    C5964j.m2153e(gVar, "this$0");
                    gVar.m80o1();
                }
            };
            i.m9960i(true);
            RiYeCategoriesAdapter fVar2 = this.f27549m0;
            if (fVar2 != null) {
                fVar2.f8760i = new AbstractC2229c() { // from class: tencent.zk.a
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        RiYeZhuanTi riYeZhuanTi;
                        RiYeCategoryFragment gVar = RiYeCategoryFragment.this;
                        int i3 = RiYeCategoryFragment.f27546n0;
                        C5964j.m2153e(gVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        if ((obj instanceof RiYeZhuanTi ? (RiYeZhuanTi) obj : null) != null) {
                            Context M0 = gVar.m946M0();
                            C5964j.m2154d(M0, "requireContext()");
                            String str = riYeZhuanTi.getTitle() + ',' + riYeZhuanTi.getId();
                            C5964j.m2153e(M0, UContent.f3484Q);
                            C5964j.m2153e(str, "param");
                            Intent intent = new Intent(M0, RiYeCategoryDetailActivity.class);
                            intent.putExtra("key_activity_param_title", str);
                            gVar.m926W0(intent);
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

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m80o1() {
        RiYeApi.C7046a aVar = RiYeApi.f26581a;
        Objects.requireNonNull(aVar);
        if (RiYeApi.C7046a.f26583b != null) {
            final int i = this.f27548l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            RiYeApi iVar = RiYeApi.C7046a.f26583b;
            C5964j.m2155c(iVar);
            aVar2.mo1729c(iVar.m522d(i).m3712c(C7254e.f27544a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.zk.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    RiYeCategoryFragment gVar = RiYeCategoryFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = RiYeCategoryFragment.f27546n0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    RiYeCategoriesAdapter fVar = gVar.f27549m0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            RiYeCategoriesAdapter fVar2 = gVar.f27549m0;
                            if (fVar2 != null) {
                                LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        if (i2 == 1) {
                            RiYeCategoriesAdapter fVar3 = gVar.f27549m0;
                            if (fVar3 != null) {
                                fVar3.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            RiYeCategoriesAdapter fVar4 = gVar.f27549m0;
                            if (fVar4 != null) {
                                fVar4.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        gVar.f27548l0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.zk.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    RiYeCategoryFragment gVar = RiYeCategoryFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = RiYeCategoryFragment.f27546n0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    RiYeCategoriesAdapter fVar = gVar.f27549m0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        RiYeCategoriesAdapter fVar2 = gVar.f27549m0;
                        if (fVar2 != null) {
                            LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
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
}
