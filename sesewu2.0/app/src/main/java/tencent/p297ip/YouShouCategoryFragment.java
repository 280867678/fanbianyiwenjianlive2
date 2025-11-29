package tencent.p297ip;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouTag;
import com.qq.ssw.v2.nidongde.youshou.category.YouShouCategoryDetailActivity;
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
import tencent.p266hp.YouShouApi;
import tencent.p362ks.Schedulers;
import tencent.p421mp.YouShouGenerateRequestTokenUtil;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.ip.h */
/* loaded from: classes.dex */
public final class YouShouCategoryFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f10961o0 = 0;

    /* renamed from: l0 */
    public int f10963l0;

    /* renamed from: n0 */
    public YouShouCategoriesAdapter f10965n0;

    /* renamed from: k0 */
    public Map<Integer, View> f10962k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f10964m0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f10962k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("LT_VIDEOS_PATH_KEY");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getString(LT_VIDEOS_PATH_KEY)!!");
        this.f10964m0 = string;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10962k0;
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
        this.f10963l0 = 0;
        m8095o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        YouShouCategoriesAdapter gVar = this.f10965n0;
        if (gVar != null) {
            return gVar;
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
        this.f10962k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        this.f10965n0 = new YouShouCategoriesAdapter(this, R.layout.zyd_category_item);
        if (!C5964j.m2157a(this.f10964m0, "%E7%B2%BE%E9%80%89")) {
            YouShouCategoriesAdapter gVar = this.f10965n0;
            if (gVar != null) {
                LoadMoreModule i = gVar.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.ip.c
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        YouShouCategoryFragment hVar = YouShouCategoryFragment.this;
                        int i2 = YouShouCategoryFragment.f10961o0;
                        C5964j.m2153e(hVar, "this$0");
                        hVar.m8095o1();
                    }
                };
                i.m9960i(true);
            } else {
                C5964j.m2147k("adapter");
                throw null;
            }
        }
        YouShouCategoriesAdapter gVar2 = this.f10965n0;
        if (gVar2 != null) {
            gVar2.f8760i = new AbstractC2229c() { // from class: tencent.ip.a
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                    YouShouCategoryFragment hVar = YouShouCategoryFragment.this;
                    int i3 = YouShouCategoryFragment.f10961o0;
                    C5964j.m2153e(hVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i2);
                    YouShouTag youShouTag = obj instanceof YouShouTag ? (YouShouTag) obj : null;
                    if (youShouTag != null) {
                        Context M0 = hVar.m946M0();
                        C5964j.m2154d(M0, "requireContext()");
                        String name = youShouTag.getName();
                        C5964j.m2153e(M0, UContent.f3484Q);
                        C5964j.m2153e(name, "title");
                        Intent intent = new Intent(M0, YouShouCategoryDetailActivity.class);
                        intent.putExtra("key_activity_param_title", name);
                        hVar.m926W0(intent);
                    }
                }
            };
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
    public final void m8095o1() {
        Single kVar;
        YouShouApi.C2342a aVar = YouShouApi.f10406a;
        Objects.requireNonNull(aVar);
        if (YouShouApi.C2342a.f10408b != null) {
            final int i = this.f10963l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            if (C5964j.m2157a(this.f10964m0, "%E7%B2%BE%E9%80%89")) {
                Objects.requireNonNull(aVar);
                YouShouApi eVar = YouShouApi.C2342a.f10408b;
                C5964j.m2155c(eVar);
                kVar = XJUtil.m3460r(eVar, null, 1, null).m3712c(C2482e.f10957a);
                C5964j.m2154d(kVar, "{\n                YouSho…          }\n            }");
            } else {
                Objects.requireNonNull(aVar);
                YouShouApi eVar2 = YouShouApi.C2342a.f10408b;
                C5964j.m2155c(eVar2);
                String a = YouShouGenerateRequestTokenUtil.m6996a();
                C5964j.m2154d(a, "generateRequestToken()");
                kVar = eVar2.m8237c(a, i, 10).m3712c(C2481d.f10956a);
                C5964j.m2154d(kVar, "{\n                YouSho…         }\n\n            }");
            }
            aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ip.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YouShouCategoryFragment hVar = YouShouCategoryFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = YouShouCategoryFragment.f10961o0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    YouShouCategoriesAdapter gVar = hVar.f10965n0;
                    if (gVar != null) {
                        gVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            YouShouCategoriesAdapter gVar2 = hVar.f10965n0;
                            if (gVar2 != null) {
                                LoadMoreModule.m9962g(gVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        if (i2 == 1) {
                            YouShouCategoriesAdapter gVar3 = hVar.f10965n0;
                            if (gVar3 != null) {
                                gVar3.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            YouShouCategoriesAdapter gVar4 = hVar.f10965n0;
                            if (gVar4 != null) {
                                gVar4.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        hVar.f10963l0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.ip.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YouShouCategoryFragment hVar = YouShouCategoryFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = YouShouCategoryFragment.f10961o0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    YouShouCategoriesAdapter gVar = hVar.f10965n0;
                    if (gVar != null) {
                        gVar.m8741i().m9963f();
                        YouShouCategoriesAdapter gVar2 = hVar.f10965n0;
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
}
