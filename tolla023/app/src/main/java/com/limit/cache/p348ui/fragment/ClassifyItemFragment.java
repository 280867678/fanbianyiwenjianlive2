package com.limit.cache.p348ui.fragment;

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
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.AdDataItem;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MovieBuyEvent;
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p341d.C5466c0;
import com.limit.cache.p341d.C5478k;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p429c0.C7464p;
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p446z.C7626c;

/* renamed from: com.limit.cache.ui.fragment.ClassifyItemFragment */
/* loaded from: classes.dex */
public final class ClassifyItemFragment extends LazyFragment implements AbstractC6546h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5699a f23569f = new C5699a(null);

    /* renamed from: g */
    private View f23570g;

    /* renamed from: h */
    private SmartRefreshLayout f23571h;

    /* renamed from: i */
    private MovieAdapter f23572i;

    /* renamed from: l */
    private int f23575l;

    /* renamed from: o */
    private LoadService<?> f23578o;

    /* renamed from: p */
    private boolean f23579p;

    /* renamed from: j */
    private String f23573j = "";

    /* renamed from: k */
    private int f23574k = 2;

    /* renamed from: m */
    private int f23576m = 1;

    /* renamed from: n */
    private final int f23577n = 16;

    /* renamed from: com.limit.cache.ui.fragment.ClassifyItemFragment$a */
    /* loaded from: classes.dex */
    public static final class C5699a {
        private C5699a() {
        }

        public /* synthetic */ C5699a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final ClassifyItemFragment m7578a(int i, String str, int i2) {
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
    public static final class C5700b extends AbstractC5583c<ListEntity<Movies>> {
        C5700b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            LoadService loadService;
            List<Movies> data;
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            SmartRefreshLayout smartRefreshLayout = ClassifyItemFragment.this.f23571h;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            SmartRefreshLayout smartRefreshLayout2 = ClassifyItemFragment.this.f23571h;
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.m5247r();
            }
            SmartRefreshLayout smartRefreshLayout3 = ClassifyItemFragment.this.f23571h;
            boolean z = false;
            if (smartRefreshLayout3 != null) {
                smartRefreshLayout3.m5269I(false);
            }
            if (ClassifyItemFragment.this.f23576m == 1) {
                MovieAdapter movieAdapter = ClassifyItemFragment.this.f23572i;
                if (movieAdapter != null && (data = movieAdapter.getData()) != null && data.isEmpty()) {
                    z = true;
                }
                if (!z || (loadService = ClassifyItemFragment.this.f23578o) == null) {
                    return;
                }
                loadService.showCallback(C5447b.class);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Movies> listEntity) {
            List<Movies> data;
            LoadService loadService;
            SmartRefreshLayout smartRefreshLayout;
            List<Movies> list;
            LoadService loadService2 = ClassifyItemFragment.this.f23578o;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            Integer num = null;
            boolean z = true;
            if (ClassifyItemFragment.this.f23576m == 1) {
                SmartRefreshLayout smartRefreshLayout2 = ClassifyItemFragment.this.f23571h;
                if (smartRefreshLayout2 != null) {
                    smartRefreshLayout2.m5242w();
                }
                SmartRefreshLayout smartRefreshLayout3 = ClassifyItemFragment.this.f23571h;
                if (smartRefreshLayout3 != null) {
                    smartRefreshLayout3.m5269I(true);
                }
                MovieAdapter movieAdapter = ClassifyItemFragment.this.f23572i;
                if (movieAdapter != null) {
                    movieAdapter.setNewData(listEntity == null ? null : listEntity.getList());
                }
            } else {
                SmartRefreshLayout smartRefreshLayout4 = ClassifyItemFragment.this.f23571h;
                if (smartRefreshLayout4 != null) {
                    smartRefreshLayout4.m5247r();
                }
                MovieAdapter movieAdapter2 = ClassifyItemFragment.this.f23572i;
                if (movieAdapter2 != null) {
                    List<Movies> list2 = listEntity == null ? null : listEntity.getList();
                    C7603l.m1982c(list2);
                    movieAdapter2.addData((Collection) list2);
                }
            }
            if (listEntity != null && (list = listEntity.getList()) != null) {
                num = Integer.valueOf(list.size());
            }
            C7603l.m1982c(num);
            if (num.intValue() < ClassifyItemFragment.this.f23577n && (smartRefreshLayout = ClassifyItemFragment.this.f23571h) != null) {
                smartRefreshLayout.m5243v();
            }
            MovieAdapter movieAdapter3 = ClassifyItemFragment.this.f23572i;
            if (movieAdapter3 == null || (data = movieAdapter3.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = ClassifyItemFragment.this.f23578o) == null) {
                return;
            }
            loadService.showCallback(C5446a.class);
        }
    }

    /* renamed from: W */
    private final C7487r m7585W() {
        C5594i.m7839b().m7963F0(this.f23573j, this.f23575l + "", this.f23574k + "", "", this.f23576m, this.f23577n).m2583k(C1493w.m21633g(this)).mo2505d(new C5700b(getActivity(), this.f23579p));
        return C7487r.f29901a;
    }

    /* renamed from: X */
    private final void m7584X(View view) {
        AdData m8261a = C5479l.m8261a();
        C5478k.m8280g((XBanner) view.findViewById(R$id.banner), m7579c0(m8261a == null ? null : m8261a.getZ_top()), 0, 4, null);
        View view2 = getView();
        C5478k.m8280g((XBanner) (view2 == null ? null : view2.findViewById(R$id.banner2)), m7579c0(m8261a == null ? null : m8261a.getZ_under()), 0, 4, null);
    }

    /* renamed from: Y */
    private final void m7583Y() {
        this.f23574k = requireArguments().getInt("subCategoryId");
        this.f23573j = requireArguments().getString("categoryId");
        this.f23575l = requireArguments().getInt("typeId");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public static final void m7582Z(ClassifyItemFragment classifyItemFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(classifyItemFragment, "this$0");
        MoviesDetailActivity.C6067a c6067a = MoviesDetailActivity.f24428A;
        FragmentActivity activity = classifyItemFragment.getActivity();
        MovieAdapter movieAdapter = classifyItemFragment.f23572i;
        C7603l.m1982c(movieAdapter);
        Movies item = movieAdapter.getItem(i);
        C7603l.m1982c(item);
        c6067a.m6491a(activity, item.getId());
    }

    /* renamed from: b0 */
    private final void m7580b0() {
        List<Movies> data;
        MovieAdapter movieAdapter = this.f23572i;
        C7626c m2099h = (movieAdapter == null || (data = movieAdapter.getData()) == null) ? null : C7512l.m2099h(data);
        C7603l.m1982c(m2099h);
        int m1937b = m2099h.m1937b();
        int m1936c = m2099h.m1936c();
        if (m1937b <= m1936c) {
            while (true) {
                int i = m1937b + 1;
                MovieAdapter movieAdapter2 = this.f23572i;
                List<Movies> data2 = movieAdapter2 == null ? null : movieAdapter2.getData();
                C7603l.m1982c(data2);
                Movies movies = data2.get(m1937b);
                if (movies.getIs_buy() == 1) {
                    movies.setIs_buy(0);
                    MovieAdapter movieAdapter3 = this.f23572i;
                    if (movieAdapter3 != null) {
                        movieAdapter3.notifyItemChanged(m1937b);
                    }
                }
                if (m1937b == m1936c) {
                    return;
                }
                m1937b = i;
            }
        }
    }

    /* renamed from: c0 */
    private final List<AdDataItem> m7579c0(List<AdDataItem> list) {
        boolean z;
        boolean m2271m;
        boolean m2271m2;
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (AdDataItem adDataItem : list) {
            if (!ApplicationC5437b.f23061h.m15537i()) {
                m2271m2 = C7464p.m2271m("4", adDataItem.getRestriction(), true);
                if (m2271m2) {
                    z = true;
                    m2271m = C7464p.m2271m(SdkVersion.MINI_VERSION, adDataItem.getRestriction(), true);
                    if (!m2271m || z) {
                        arrayList.add(adDataItem);
                    }
                }
            }
            z = false;
            m2271m = C7464p.m2271m(SdkVersion.MINI_VERSION, adDataItem.getRestriction(), true);
            if (!m2271m) {
            }
            arrayList.add(adDataItem);
        }
        return arrayList;
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        View view = this.f23570g;
        C7603l.m1982c(view);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.mRefresh);
        this.f23571h = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5268J(true);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f23571h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5269I(true);
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f23571h;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.m5263O(this);
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 2);
        View view2 = getView();
        ((RecyclerView) (view2 == null ? null : view2.findViewById(R$id.recyclerView))).setLayoutManager(gridLayoutManager);
        View view3 = getView();
        ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).setHasFixedSize(true);
        MovieAdapter movieAdapter = new MovieAdapter();
        this.f23572i = movieAdapter;
        if (movieAdapter != null) {
            View view4 = getView();
            movieAdapter.bindToRecyclerView((RecyclerView) (view4 == null ? null : view4.findViewById(R$id.recyclerView)));
        }
        MovieAdapter movieAdapter2 = this.f23572i;
        if (movieAdapter2 != null) {
            movieAdapter2.openLoadAnimation();
        }
        View inflate = LayoutInflater.from(requireContext()).inflate(R.layout.list_top_banner, (ViewGroup) null);
        C7603l.m1981d(inflate, "headerView");
        m7584X(inflate);
        MovieAdapter movieAdapter3 = this.f23572i;
        if (movieAdapter3 != null) {
            movieAdapter3.addHeaderView(inflate);
        }
        MovieAdapter movieAdapter4 = this.f23572i;
        if (movieAdapter4 == null) {
            return;
        }
        movieAdapter4.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.a
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view5, int i) {
                ClassifyItemFragment.m7582Z(ClassifyItemFragment.this, baseQuickAdapter, view5, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m7583Y();
        m7585W();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f23576m++;
        this.f23579p = false;
        m7585W();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        this.f23570g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        this.f23578o = LoadSir.getDefault().register(this.f23570g, this);
        if (!C8162c.m177c().m170j(this)) {
            C8162c.m177c().m164p(this);
        }
        LoadService<?> loadService = this.f23578o;
        if (loadService == null) {
            return null;
        }
        return loadService.getLoadLayout();
    }

    @AbstractC8178m
    public final void onMovieBuyEvent(MovieBuyEvent movieBuyEvent) {
        List<Movies> data;
        List<Movies> data2;
        C7603l.m1980e(movieBuyEvent, "event");
        String id = movieBuyEvent.getId();
        MovieAdapter movieAdapter = this.f23572i;
        C7626c m2099h = (movieAdapter == null || (data = movieAdapter.getData()) == null) ? null : C7512l.m2099h(data);
        C7603l.m1982c(m2099h);
        int m1937b = m2099h.m1937b();
        int m1936c = m2099h.m1936c();
        if (m1937b <= m1936c) {
            while (true) {
                int i = m1937b + 1;
                MovieAdapter movieAdapter2 = this.f23572i;
                Movies movies = (movieAdapter2 == null || (data2 = movieAdapter2.getData()) == null) ? null : data2.get(m1937b);
                if (C7603l.m1984a(movies == null ? null : movies.getId(), id)) {
                    if (movies != null) {
                        movies.setIs_buy(1);
                    }
                    MovieAdapter movieAdapter3 = this.f23572i;
                    if (movieAdapter3 != null) {
                        movieAdapter3.notifyItemChanged(m1937b);
                    }
                }
                if (m1937b == m1936c) {
                    return;
                }
                m1937b = i;
            }
        }
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserClearInfoEvent updateUserClearInfoEvent) {
        C7603l.m1980e(updateUserClearInfoEvent, "e");
        m7580b0();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        C7603l.m1980e(updateUserLocalDataEvent, "e");
        if (ApplicationC5437b.f23061h.m15534l()) {
            m7580b0();
        } else {
            this.f23576m = 1;
        }
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        this.f23579p = true;
        m7585W();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f23576m = 1;
        m7585W();
        this.f23579p = false;
        C8162c.m177c().m168l(new C5466c0());
    }
}
