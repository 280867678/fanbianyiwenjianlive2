package com.limit.cache.p342ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.basics.frame.bean.Movies;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.AdDataItem;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MovieBuyEvent;
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p336d.C5378j;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p336d.C5404x;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.main.MoviesDetailActivity;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.C7145r;
import p421f.p424c0.C7122p;
import p421f.p425s.C7170l;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p421f.p441z.C7283c;

/* renamed from: com.limit.cache.ui.fragment.ClassifyItemFragment */
/* loaded from: classes.dex */
public final class ClassifyItemFragment extends LazyFragment implements AbstractC6204h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5561a f23234f = new C5561a(null);

    /* renamed from: g */
    private View f23235g;

    /* renamed from: h */
    private SmartRefreshLayout f23236h;

    /* renamed from: i */
    private MovieAdapter f23237i;

    /* renamed from: l */
    private int f23240l;

    /* renamed from: o */
    private LoadService<?> f23243o;

    /* renamed from: p */
    private boolean f23244p;

    /* renamed from: j */
    private String f23238j = "";

    /* renamed from: k */
    private int f23239k = 2;

    /* renamed from: m */
    private int f23241m = 1;

    /* renamed from: n */
    private final int f23242n = 16;

    /* renamed from: com.limit.cache.ui.fragment.ClassifyItemFragment$a */
    /* loaded from: classes.dex */
    public static final class C5561a {
        private C5561a() {
        }

        public /* synthetic */ C5561a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final ClassifyItemFragment m6902a(int i, String str, int i2) {
            ClassifyItemFragment classifyItemFragment = new ClassifyItemFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("subCategoryId", i);
            bundle.putInt("typeId", i2);
            bundle.putString("categoryId", str);
            classifyItemFragment.setArguments(bundle);
            return classifyItemFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.ClassifyItemFragment$b */
    /* loaded from: classes.dex */
    public static final class C5562b extends AbstractC5471c<ListEntity<Movies>> {
        C5562b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            LoadService loadService;
            List<Movies> data;
            C7261l.m1863e(str, "msg");
            super.mo5405f(str);
            SmartRefreshLayout smartRefreshLayout = ClassifyItemFragment.this.f23236h;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5115w();
            }
            SmartRefreshLayout smartRefreshLayout2 = ClassifyItemFragment.this.f23236h;
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.m5120r();
            }
            SmartRefreshLayout smartRefreshLayout3 = ClassifyItemFragment.this.f23236h;
            boolean z = false;
            if (smartRefreshLayout3 != null) {
                smartRefreshLayout3.m5142I(false);
            }
            if (ClassifyItemFragment.this.f23241m == 1) {
                MovieAdapter movieAdapter = ClassifyItemFragment.this.f23237i;
                if (movieAdapter != null && (data = movieAdapter.getData()) != null && data.isEmpty()) {
                    z = true;
                }
                if (!z || (loadService = ClassifyItemFragment.this.f23243o) == null) {
                    return;
                }
                loadService.showCallback(C5354b.class);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Movies> listEntity) {
            List<Movies> data;
            LoadService loadService;
            SmartRefreshLayout smartRefreshLayout;
            List<Movies> list;
            LoadService loadService2 = ClassifyItemFragment.this.f23243o;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            Integer num = null;
            boolean z = true;
            if (ClassifyItemFragment.this.f23241m == 1) {
                SmartRefreshLayout smartRefreshLayout2 = ClassifyItemFragment.this.f23236h;
                if (smartRefreshLayout2 != null) {
                    smartRefreshLayout2.m5115w();
                }
                SmartRefreshLayout smartRefreshLayout3 = ClassifyItemFragment.this.f23236h;
                if (smartRefreshLayout3 != null) {
                    smartRefreshLayout3.m5142I(true);
                }
                MovieAdapter movieAdapter = ClassifyItemFragment.this.f23237i;
                if (movieAdapter != null) {
                    movieAdapter.setNewData(listEntity == null ? null : listEntity.getList());
                }
            } else {
                SmartRefreshLayout smartRefreshLayout4 = ClassifyItemFragment.this.f23236h;
                if (smartRefreshLayout4 != null) {
                    smartRefreshLayout4.m5120r();
                }
                MovieAdapter movieAdapter2 = ClassifyItemFragment.this.f23237i;
                if (movieAdapter2 != null) {
                    List<Movies> list2 = listEntity == null ? null : listEntity.getList();
                    C7261l.m1865c(list2);
                    movieAdapter2.addData((Collection) list2);
                }
            }
            if (listEntity != null && (list = listEntity.getList()) != null) {
                num = Integer.valueOf(list.size());
            }
            C7261l.m1865c(num);
            if (num.intValue() < ClassifyItemFragment.this.f23242n && (smartRefreshLayout = ClassifyItemFragment.this.f23236h) != null) {
                smartRefreshLayout.m5116v();
            }
            MovieAdapter movieAdapter3 = ClassifyItemFragment.this.f23237i;
            if (movieAdapter3 == null || (data = movieAdapter3.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = ClassifyItemFragment.this.f23243o) == null) {
                return;
            }
            loadService.showCallback(C5353a.class);
        }
    }

    /* renamed from: R */
    private final C7145r m6909R() {
        C5482i.m7101b().m7138o0(this.f23238j, this.f23240l + "", this.f23239k + "", "", this.f23241m, this.f23242n).m2454k(C1477v.m20620g(this)).mo2376d(new C5562b(getActivity(), this.f23244p));
        return C7145r.f29143a;
    }

    /* renamed from: S */
    private final void m6908S(View view) {
        AdData m7469a = C5379k.m7469a();
        C5378j.m7481g((XBanner) view.findViewById(R$id.banner), m6903X(m7469a == null ? null : m7469a.getZ_top()), 0, 4, null);
        View view2 = getView();
        C5378j.m7481g((XBanner) (view2 == null ? null : view2.findViewById(R$id.banner2)), m6903X(m7469a == null ? null : m7469a.getZ_under()), 0, 4, null);
    }

    /* renamed from: T */
    private final void m6907T() {
        this.f23239k = requireArguments().getInt("subCategoryId");
        this.f23238j = requireArguments().getString("categoryId");
        this.f23240l = requireArguments().getInt("typeId");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public static final void m6906U(ClassifyItemFragment classifyItemFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(classifyItemFragment, "this$0");
        MoviesDetailActivity.C5789a c5789a = MoviesDetailActivity.f23811A;
        FragmentActivity activity = classifyItemFragment.getActivity();
        MovieAdapter movieAdapter = classifyItemFragment.f23237i;
        C7261l.m1865c(movieAdapter);
        Movies item = movieAdapter.getItem(i);
        C7261l.m1865c(item);
        c5789a.m6184a(activity, item.getId());
    }

    /* renamed from: W */
    private final void m6904W() {
        List<Movies> data;
        MovieAdapter movieAdapter = this.f23237i;
        C7283c m1980g = (movieAdapter == null || (data = movieAdapter.getData()) == null) ? null : C7170l.m1980g(data);
        C7261l.m1865c(m1980g);
        int m1820b = m1980g.m1820b();
        int m1819c = m1980g.m1819c();
        if (m1820b <= m1819c) {
            while (true) {
                int i = m1820b + 1;
                MovieAdapter movieAdapter2 = this.f23237i;
                List<Movies> data2 = movieAdapter2 == null ? null : movieAdapter2.getData();
                C7261l.m1865c(data2);
                Movies movies = data2.get(m1820b);
                if (movies.getIs_buy() == 1) {
                    movies.setIs_buy(0);
                    MovieAdapter movieAdapter3 = this.f23237i;
                    if (movieAdapter3 != null) {
                        movieAdapter3.notifyItemChanged(m1820b);
                    }
                }
                if (m1820b == m1819c) {
                    return;
                }
                m1820b = i;
            }
        }
    }

    /* renamed from: X */
    private final List<AdDataItem> m6903X(List<AdDataItem> list) {
        boolean z;
        boolean m2145m;
        boolean m2145m2;
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (AdDataItem adDataItem : list) {
            if (!ApplicationC5344b.f22811h.m14600i()) {
                m2145m2 = C7122p.m2145m("4", adDataItem.getRestriction(), true);
                if (m2145m2) {
                    z = true;
                    m2145m = C7122p.m2145m(SdkVersion.MINI_VERSION, adDataItem.getRestriction(), true);
                    if (!m2145m || z) {
                        arrayList.add(adDataItem);
                    }
                }
            }
            z = false;
            m2145m = C7122p.m2145m(SdkVersion.MINI_VERSION, adDataItem.getRestriction(), true);
            if (!m2145m) {
            }
            arrayList.add(adDataItem);
        }
        return arrayList;
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        View view = this.f23235g;
        C7261l.m1865c(view);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.mRefresh);
        this.f23236h = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5141J(true);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f23236h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5142I(true);
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f23236h;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.m5136O(this);
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 2);
        View view2 = getView();
        ((RecyclerView) (view2 == null ? null : view2.findViewById(R$id.recyclerView))).setLayoutManager(gridLayoutManager);
        View view3 = getView();
        ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).setHasFixedSize(true);
        MovieAdapter movieAdapter = new MovieAdapter();
        this.f23237i = movieAdapter;
        if (movieAdapter != null) {
            View view4 = getView();
            movieAdapter.bindToRecyclerView((RecyclerView) (view4 == null ? null : view4.findViewById(R$id.recyclerView)));
        }
        MovieAdapter movieAdapter2 = this.f23237i;
        if (movieAdapter2 != null) {
            movieAdapter2.openLoadAnimation();
        }
        View inflate = LayoutInflater.from(requireContext()).inflate(R.layout.list_top_banner, (ViewGroup) null);
        C7261l.m1864d(inflate, "headerView");
        m6908S(inflate);
        MovieAdapter movieAdapter3 = this.f23237i;
        if (movieAdapter3 != null) {
            movieAdapter3.addHeaderView(inflate);
        }
        MovieAdapter movieAdapter4 = this.f23237i;
        if (movieAdapter4 == null) {
            return;
        }
        movieAdapter4.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.a
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view5, int i) {
                ClassifyItemFragment.m6906U(ClassifyItemFragment.this, baseQuickAdapter, view5, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6907T();
        m6909R();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
    /* renamed from: g */
    public void mo5089g(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23241m = 1;
        m6909R();
        this.f23244p = false;
        C7786c.m177c().m168l(new C5404x());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        this.f23235g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        this.f23243o = LoadSir.getDefault().register(this.f23235g, this);
        if (!C7786c.m177c().m170j(this)) {
            C7786c.m177c().m164p(this);
        }
        LoadService<?> loadService = this.f23243o;
        if (loadService == null) {
            return null;
        }
        return loadService.getLoadLayout();
    }

    @AbstractC7802m
    public final void onMovieBuyEvent(MovieBuyEvent movieBuyEvent) {
        List<Movies> data;
        List<Movies> data2;
        C7261l.m1863e(movieBuyEvent, "event");
        String id = movieBuyEvent.getId();
        MovieAdapter movieAdapter = this.f23237i;
        C7283c m1980g = (movieAdapter == null || (data = movieAdapter.getData()) == null) ? null : C7170l.m1980g(data);
        C7261l.m1865c(m1980g);
        int m1820b = m1980g.m1820b();
        int m1819c = m1980g.m1819c();
        if (m1820b <= m1819c) {
            while (true) {
                int i = m1820b + 1;
                MovieAdapter movieAdapter2 = this.f23237i;
                Movies movies = (movieAdapter2 == null || (data2 = movieAdapter2.getData()) == null) ? null : data2.get(m1820b);
                if (C7261l.m1867a(movies == null ? null : movies.getId(), id)) {
                    if (movies != null) {
                        movies.setIs_buy(1);
                    }
                    MovieAdapter movieAdapter3 = this.f23237i;
                    if (movieAdapter3 != null) {
                        movieAdapter3.notifyItemChanged(m1820b);
                    }
                }
                if (m1820b == m1819c) {
                    return;
                }
                m1820b = i;
            }
        }
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserClearInfoEvent updateUserClearInfoEvent) {
        C7261l.m1863e(updateUserClearInfoEvent, "e");
        m6904W();
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        C7261l.m1863e(updateUserLocalDataEvent, "e");
        if (ApplicationC5344b.f22811h.m14597l()) {
            m6904W();
        } else {
            this.f23241m = 1;
        }
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        this.f23244p = true;
        m6909R();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23241m++;
        this.f23244p = false;
        m6909R();
    }
}
