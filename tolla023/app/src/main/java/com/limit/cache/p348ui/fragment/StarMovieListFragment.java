package com.limit.cache.p348ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.bean.ActorMovie;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6543e;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import com.umeng.analytics.pro.C6817am;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.AbstractC7472e;
import p426f.C7474g;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.StarMovieListFragment */
/* loaded from: classes.dex */
public final class StarMovieListFragment extends LazyFragment {

    /* renamed from: f */
    public static final C5757a f23770f = new C5757a(null);

    /* renamed from: g */
    private final AbstractC7472e f23771g;

    /* renamed from: h */
    private final AbstractC7472e f23772h;

    /* renamed from: i */
    private int f23773i = 1;

    /* renamed from: j */
    private boolean f23774j;

    /* renamed from: k */
    private MovieAdapter f23775k;

    /* renamed from: l */
    private LoadService<Object> f23776l;

    /* renamed from: com.limit.cache.ui.fragment.StarMovieListFragment$a */
    /* loaded from: classes.dex */
    public static final class C5757a {
        private C5757a() {
        }

        public /* synthetic */ C5757a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final StarMovieListFragment m7259a(String str, int i) {
            C7603l.m1980e(str, "id");
            StarMovieListFragment starMovieListFragment = new StarMovieListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            bundle.putInt("type", i);
            C7487r c7487r = C7487r.f29901a;
            starMovieListFragment.setArguments(bundle);
            return starMovieListFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.StarMovieListFragment$b */
    /* loaded from: classes.dex */
    public static final class C5758b extends AbstractC7605m implements AbstractC7567a<String> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5758b() {
            super(0);
            StarMovieListFragment.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: d */
        public final String mo851b() {
            String string;
            Bundle arguments = StarMovieListFragment.this.getArguments();
            return (arguments == null || (string = arguments.getString("id", "")) == null) ? "" : string;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.StarMovieListFragment$c */
    /* loaded from: classes.dex */
    public static final class C5759c extends AbstractC5583c<ListEntity<ActorMovie>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5759c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            StarMovieListFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
            super.mo248a(th);
            LoadService loadService = StarMovieListFragment.this.f23776l;
            if (loadService == null) {
                return;
            }
            loadService.showCallback(C5447b.class);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<ActorMovie> listEntity) {
            C7603l.m1980e(listEntity, C6817am.f26898aH);
            LoadService loadService = StarMovieListFragment.this.f23776l;
            if (loadService != null) {
                loadService.showSuccess();
            }
            MovieAdapter movieAdapter = StarMovieListFragment.this.f23775k;
            View view = null;
            if (movieAdapter != null) {
                View view2 = StarMovieListFragment.this.getView();
                movieAdapter.setEmptyView(R.layout.empty_activity_two, (ViewGroup) (view2 == null ? null : view2.findViewById(R$id.recyclerView)));
            }
            boolean z = true;
            if (StarMovieListFragment.this.f23773i == 1) {
                View view3 = StarMovieListFragment.this.getView();
                ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5242w();
            } else {
                View view4 = StarMovieListFragment.this.getView();
                ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5247r();
            }
            if (listEntity.getList() != null) {
                StarMovieListFragment starMovieListFragment = StarMovieListFragment.this;
                if (listEntity.getList().size() >= 12) {
                    z = false;
                }
                starMovieListFragment.f23774j = z;
                StarMovieListFragment starMovieListFragment2 = StarMovieListFragment.this;
                List<ActorMovie> list = listEntity.getList();
                C7603l.m1981d(list, "t.list");
                starMovieListFragment2.m7261f0(list);
                if (!StarMovieListFragment.this.f23774j) {
                    return;
                }
                View view5 = StarMovieListFragment.this.getView();
                if (view5 != null) {
                    view = view5.findViewById(R$id.mRefresh);
                }
                ((SmartRefreshLayout) view).m5243v();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.StarMovieListFragment$d */
    /* loaded from: classes.dex */
    public static final class C5760d extends AbstractC7605m implements AbstractC7567a<Integer> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5760d() {
            super(0);
            StarMovieListFragment.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Integer mo851b() {
            return Integer.valueOf(m7256d());
        }

        /* renamed from: d */
        public final int m7256d() {
            Bundle arguments = StarMovieListFragment.this.getArguments();
            if (arguments == null) {
                return 1;
            }
            return arguments.getInt("type");
        }
    }

    public StarMovieListFragment() {
        AbstractC7472e m2205a;
        AbstractC7472e m2205a2;
        m2205a = C7474g.m2205a(new C5760d());
        this.f23771g = m2205a;
        m2205a2 = C7474g.m2205a(new C5758b());
        this.f23772h = m2205a2;
    }

    /* renamed from: X */
    private final String m7269X() {
        return (String) this.f23772h.getValue();
    }

    /* renamed from: Y */
    private final int m7268Y() {
        return ((Number) this.f23771g.getValue()).intValue();
    }

    /* renamed from: Z */
    public static final void m7267Z(StarMovieListFragment starMovieListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item;
        C7603l.m1980e(starMovieListFragment, "this$0");
        MoviesDetailActivity.C6067a c6067a = MoviesDetailActivity.f24428A;
        Context context = starMovieListFragment.getContext();
        MovieAdapter movieAdapter = starMovieListFragment.f23775k;
        String str = null;
        if (movieAdapter != null && (item = movieAdapter.getItem(i)) != null) {
            str = item.getId();
        }
        c6067a.m6491a(context, str);
    }

    /* renamed from: a0 */
    public static final void m7266a0(StarMovieListFragment starMovieListFragment, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(starMovieListFragment, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        starMovieListFragment.f23773i = 1;
        MovieAdapter movieAdapter = starMovieListFragment.f23775k;
        if (movieAdapter != null) {
            movieAdapter.removeAllFooterView();
        }
        starMovieListFragment.m7260g0();
    }

    /* renamed from: b0 */
    public static final void m7265b0(StarMovieListFragment starMovieListFragment, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(starMovieListFragment, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        if (!starMovieListFragment.f23774j) {
            starMovieListFragment.f23773i++;
            MovieAdapter movieAdapter = starMovieListFragment.f23775k;
            if (movieAdapter != null) {
                movieAdapter.removeAllFooterView();
            }
            starMovieListFragment.m7260g0();
        }
    }

    /* renamed from: f0 */
    public final void m7261f0(List<? extends ActorMovie> list) {
        if (this.f23773i == 1) {
            MovieAdapter movieAdapter = this.f23775k;
            if (movieAdapter == null) {
                return;
            }
            movieAdapter.setNewData(list);
            return;
        }
        MovieAdapter movieAdapter2 = this.f23775k;
        if (movieAdapter2 == null) {
            return;
        }
        movieAdapter2.addData((Collection) list);
    }

    /* renamed from: g0 */
    private final void m7260g0() {
        C5594i.m7839b().m7920a1(m7269X(), String.valueOf(this.f23773i), String.valueOf(m7268Y())).m2583k(C1493w.m21633g(this)).mo2505d(new C5759c(getActivity()));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView))).setLayoutManager(gridLayoutManager);
        MovieAdapter movieAdapter = new MovieAdapter();
        movieAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.w0
            {
                StarMovieListFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view3, int i) {
                StarMovieListFragment.m7267Z(StarMovieListFragment.this, baseQuickAdapter, view3, i);
            }
        });
        C7487r c7487r = C7487r.f29901a;
        this.f23775k = movieAdapter;
        if (movieAdapter != null) {
            View view3 = getView();
            movieAdapter.bindToRecyclerView((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView)));
        }
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5264N(new AbstractC6545g() { // from class: com.limit.cache.ui.fragment.u0
            {
                StarMovieListFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
            /* renamed from: p */
            public final void mo5216p(AbstractC6532f abstractC6532f) {
                StarMovieListFragment.m7266a0(StarMovieListFragment.this, abstractC6532f);
            }
        });
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.mRefresh);
        }
        ((SmartRefreshLayout) view2).m5265M(new AbstractC6543e() { // from class: com.limit.cache.ui.fragment.v0
            {
                StarMovieListFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
            /* renamed from: l */
            public final void mo5225l(AbstractC6532f abstractC6532f) {
                StarMovieListFragment.m7265b0(StarMovieListFragment.this, abstractC6532f);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m7260g0();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        LoadService<Object> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false));
        this.f23776l = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }
}
