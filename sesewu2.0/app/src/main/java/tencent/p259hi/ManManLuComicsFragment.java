package tencent.p259hi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.adapter.ManManLuShouYeSection;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComic;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuHanManComicsResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuShouYeCategoryResponse;
import com.qq.ssw.v2.nidongde.manmanlu.comics.ManManLuComicsActivity;
import com.qq.ssw.v2.nidongde.manmanlu.detail.ManManLuDetailActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.GridSectionAverageGapItemDecoration;
import tencent.p143ds.SingleFromCallable;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p228gi.ManManLuApi;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p507pi.ManManLuHandler;
import tencent.p542qm.EnumC4689a;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p654ua.TypeToken;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p686vb.GsonUtil;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.hi.n */
/* loaded from: classes.dex */
public final class ManManLuComicsFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f10336q0 = 0;

    /* renamed from: o0 */
    public int f10341o0;

    /* renamed from: k0 */
    public Map<Integer, View> f10337k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public int f10338l0 = EnumC4689a.ManManLu.type;

    /* renamed from: m0 */
    public String f10339m0 = "";

    /* renamed from: n0 */
    public String f10340n0 = "";

    /* renamed from: p0 */
    public final ManManLuComicsAdapter f10342p0 = new ManManLuComicsAdapter(this, R.layout.hg_index_item_header, R.layout.man_man_lu_comic_item);

    /* compiled from: ManManLuComicsFragment.kt */
    /* renamed from: tencent.hi.n$a */
    /* loaded from: classes.dex */
    public static final class C2312a extends TypeToken<List<? extends ManManLuComic>> {
    }

    /* renamed from: p1 */
    public static final ManManLuComicsFragment m8248p1(int i, String str, String str2) {
        C5964j.m2153e(str, "actionFrom");
        C5964j.m2153e(str2, "param");
        ManManLuComicsFragment nVar = new ManManLuComicsFragment();
        Bundle e = outline.m3631e("key_activity_param_1", i, "key_activity_param_2", str);
        e.putString("key_activity_param_3", str2);
        nVar.m936R0(e);
        return nVar;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f10337k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f10338l0 = bundle.getInt("key_activity_param_1");
            String string = bundle.getString("key_activity_param_2");
            C5964j.m2155c(string);
            C5964j.m2154d(string, "getString(KEY_ACTIVITY_PARAM_2)!!");
            this.f10340n0 = string;
            String string2 = bundle.getString("key_activity_param_3");
            C5964j.m2155c(string2);
            C5964j.m2154d(string2, "getString(KEY_ACTIVITY_PARAM_3)!!");
            this.f10339m0 = string2;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10337k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.hg_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 4 : 3);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f10341o0 = 0;
        m8249o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f10342p0;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSectionAverageGapItemDecoration(4.0f, 4.0f, 4.0f, 8.0f);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f10337k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        if (!C5964j.m2157a(this.f10340n0, "REQUEST_DATA_ACTION_FROM_SHOU_YE") && !C5964j.m2157a(this.f10340n0, "REQUEST_DATA_ACTION_FROM_DETAIL_SIMILAR")) {
            LoadMoreModule i = this.f10342p0.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.hi.e
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    ManManLuComicsFragment nVar = ManManLuComicsFragment.this;
                    int i2 = ManManLuComicsFragment.f10336q0;
                    C5964j.m2153e(nVar, "this$0");
                    nVar.m8249o1();
                }
            };
            i.m9960i(true);
        }
        ManManLuComicsAdapter mVar = this.f10342p0;
        mVar.f8760i = new AbstractC2229c() { // from class: tencent.hi.f
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                ManManLuComicsFragment nVar = ManManLuComicsFragment.this;
                int i3 = ManManLuComicsFragment.f10336q0;
                C5964j.m2153e(nVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                ManManLuComic manManLuComic = null;
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    if (obj2 instanceof ManManLuComic) {
                        manManLuComic = (ManManLuComic) obj2;
                    }
                    if (manManLuComic != null) {
                        ActivityC6903p K0 = nVar.m950K0();
                        C5964j.m2154d(K0, "requireActivity()");
                        nVar.m926W0(ManManLuDetailActivity.m11531C(K0, nVar.f10338l0, manManLuComic.getId()));
                    }
                }
            }
        };
        mVar.f8761j = new OnItemChildClickListener() { // from class: tencent.hi.d
            @Override // tencent.p244h3.OnItemChildClickListener
            /* renamed from: a */
            public final void mo89a(BaseQuickAdapter bVar, View view, int i2) {
                ManManLuComicsFragment nVar = ManManLuComicsFragment.this;
                int i3 = ManManLuComicsFragment.f10336q0;
                C5964j.m2153e(nVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && aVar.f9905a) {
                    ManManLuShouYeSection manManLuShouYeSection = (ManManLuShouYeSection) aVar.f9906b;
                    ActivityC6903p K0 = nVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    int i4 = nVar.f10338l0;
                    String actionFrom = manManLuShouYeSection.getActionFrom();
                    String requestMoreParam = manManLuShouYeSection.getRequestMoreParam();
                    String title = manManLuShouYeSection.getTitle();
                    C5964j.m2153e(K0, "activity");
                    C5964j.m2153e(actionFrom, "actionFrom");
                    C5964j.m2153e(requestMoreParam, "params");
                    C5964j.m2153e(title, "title");
                    Intent intent = new Intent(K0, ManManLuComicsActivity.class);
                    intent.putExtra("key_activity_param_1", i4);
                    intent.putExtra("key_activity_param_2", actionFrom);
                    intent.putExtra("key_activity_param_3", requestMoreParam);
                    intent.putExtra("key_activity_param_4", title);
                    nVar.m926W0(intent);
                }
            }
        };
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m8249o1() {
        Single kVar;
        Single kVar2;
        ManManLuApi.C2165a aVar = ManManLuApi.f9900a;
        Objects.requireNonNull(aVar);
        if (ManManLuApi.C2165a.f9902b != null) {
            final int i = this.f10341o0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            if (C5964j.m2157a(this.f10340n0, "REQUEST_DATA_ACTION_FROM_SHOU_YE")) {
                Objects.requireNonNull(aVar);
                ManManLuApi aVar3 = ManManLuApi.C2165a.f9902b;
                C5964j.m2155c(aVar3);
                kVar = aVar3.m8412f(this.f10339m0).m3712c(C2308i.f10330a).m3712c(new AbstractC5961d() { // from class: tencent.hi.g
                    @Override // tencent.p702vr.AbstractC5961d
                    public final Object apply(Object obj) {
                        ManManLuComicsFragment nVar = ManManLuComicsFragment.this;
                        ManManLuHanManComicsResponse manManLuHanManComicsResponse = (ManManLuHanManComicsResponse) obj;
                        int i2 = ManManLuComicsFragment.f10336q0;
                        C5964j.m2153e(nVar, "this$0");
                        C5964j.m2153e(manManLuHanManComicsResponse, "it");
                        ArrayList arrayList = new ArrayList();
                        if (C5964j.m2157a(nVar.f10339m0, "4")) {
                            arrayList.add(new ManManLuShouYeSection("REQUEST_DATA_ACTION_FROM_NEW_SECTION", "最新", nVar.f10339m0, manManLuHanManComicsResponse.getNew().getData()));
                            arrayList.add(new ManManLuShouYeSection("REQUEST_DATA_ACTION_FROM_HAN_MAN_LIAN_ZAI_ZHONG", "连载韩漫", "2", manManLuHanManComicsResponse.getKorea_serial().getData()));
                            arrayList.add(new ManManLuShouYeSection("REQUEST_DATA_ACTION_FROM_HAN_MAN_WAN_JIE", "完结韩漫", "1", manManLuHanManComicsResponse.getKorea_end().getData()));
                            arrayList.add(new ManManLuShouYeSection("REQUEST_DATA_ACTION_FROM_TUI_JIAN", "推荐", "4", manManLuHanManComicsResponse.getRecommend().getData()));
                            for (ManManLuShouYeCategoryResponse manManLuShouYeCategoryResponse : manManLuHanManComicsResponse.getCategory()) {
                                arrayList.add(new ManManLuShouYeSection("REQUEST_DATA_ACTION_FROM_SEARCH", manManLuShouYeCategoryResponse.getInfo().getName(), manManLuShouYeCategoryResponse.getInfo().getTag(), manManLuShouYeCategoryResponse.getData()));
                            }
                            arrayList.add(new ManManLuShouYeSection("REQUEST_DATA_ACTION_FROM_NO_MORE_CONTENT", "人气榜", "", manManLuHanManComicsResponse.getRanking().getData()));
                        } else {
                            arrayList.add(new ManManLuShouYeSection("REQUEST_DATA_ACTION_FROM_NEW_SECTION", "最新", nVar.f10339m0, manManLuHanManComicsResponse.getNew().getData()));
                            arrayList.add(new ManManLuShouYeSection("REQUEST_DATA_ACTION_FROM_TUI_JIAN", "推荐", nVar.f10339m0, manManLuHanManComicsResponse.getRecommend().getData()));
                            for (ManManLuShouYeCategoryResponse manManLuShouYeCategoryResponse2 : manManLuHanManComicsResponse.getCategory()) {
                                arrayList.add(new ManManLuShouYeSection("REQUEST_DATA_ACTION_FROM_SEARCH", manManLuShouYeCategoryResponse2.getInfo().getName(), manManLuShouYeCategoryResponse2.getInfo().getTag(), manManLuShouYeCategoryResponse2.getData()));
                            }
                        }
                        return arrayList;
                    }
                }).m3712c(C2300a.f10322a);
                C5964j.m2154d(kVar, "ManManLuApi.api!!\n      …sedData\n                }");
            } else {
                if (C5964j.m2157a(this.f10340n0, "REQUEST_DATA_ACTION_FROM_DETAIL_SIMILAR")) {
                    kVar2 = new SingleFromCallable(new Callable() { // from class: tencent.hi.l
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            ManManLuComicsFragment nVar = ManManLuComicsFragment.this;
                            int i2 = ManManLuComicsFragment.f10336q0;
                            C5964j.m2153e(nVar, "this$0");
                            return (List) GsonUtil.m2230b(nVar.f10339m0, new ManManLuComicsFragment.C2312a().getType());
                        }
                    });
                } else {
                    Objects.requireNonNull(aVar);
                    ManManLuApi aVar4 = ManManLuApi.C2165a.f9902b;
                    C5964j.m2155c(aVar4);
                    ManManLuHandler aVar5 = ManManLuHandler.f17258a;
                    kVar2 = aVar4.m8415c(ManManLuHandler.m4904a(this.f10340n0, this.f10339m0, i)).m3712c(C2302c.f10324a);
                }
                kVar = kVar2.m3712c(C2307h.f10329a).m3712c(C2301b.f10323a);
                C5964j.m2154d(kVar, "if (actionFrom == REQUES…     parsedData\n        }");
            }
            aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.hi.k
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    ManManLuComicsFragment nVar = ManManLuComicsFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = ManManLuComicsFragment.f10336q0;
                    C5964j.m2153e(nVar, "this$0");
                    C5964j.m2154d(list, "it");
                    nVar.f10342p0.m8741i().m9963f();
                    if (list.isEmpty()) {
                        LoadMoreModule.m9962g(nVar.f10342p0.m8741i(), false, 1, null);
                    } else {
                        if (i2 == 1) {
                            nVar.f10342p0.m8735r(list);
                        } else {
                            nVar.f10342p0.m8747b(list);
                        }
                        nVar.f10341o0 = i2;
                    }
                    ((SmartRefreshLayout) nVar.mo59e1(R.id.refreshLayout)).m11329q();
                    nVar.f10342p0.m8741i().m9963f();
                }
            }, new AbstractC5960c() { // from class: tencent.hi.j
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    ManManLuComicsFragment nVar = ManManLuComicsFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = ManManLuComicsFragment.f10336q0;
                    C5964j.m2153e(nVar, "this$0");
                    ((SmartRefreshLayout) nVar.mo59e1(R.id.refreshLayout)).m11329q();
                    nVar.f10342p0.m8741i().m9963f();
                    LoadMoreModule.m9962g(nVar.f10342p0.m8741i(), false, 1, null);
                    AnimatorSetCompat.m2317s0("无更多更数据");
                }
            }));
        }
    }
}
