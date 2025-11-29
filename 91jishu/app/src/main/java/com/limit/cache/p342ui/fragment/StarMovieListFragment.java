package com.limit.cache.p342ui.fragment;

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
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.main.MoviesDetailActivity;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6201e;
import com.scwang.smart.refresh.layout.p354d.AbstractC6203g;
import com.umeng.analytics.pro.C6475am;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.AbstractC7130e;
import p421f.C7132g;
import p421f.C7145r;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.StarMovieListFragment */
/* loaded from: classes.dex */
public final class StarMovieListFragment extends LazyFragment {

    /* renamed from: f */
    public static final C5595a f23359f = new C5595a(null);

    /* renamed from: g */
    private final AbstractC7130e f23360g;

    /* renamed from: h */
    private final AbstractC7130e f23361h;

    /* renamed from: i */
    private int f23362i = 1;

    /* renamed from: j */
    private boolean f23363j;

    /* renamed from: k */
    private MovieAdapter f23364k;

    /* renamed from: l */
    private LoadService<Object> f23365l;

    /* renamed from: com.limit.cache.ui.fragment.StarMovieListFragment$a */
    /* loaded from: classes.dex */
    public static final class C5595a {
        private C5595a() {
        }

        public /* synthetic */ C5595a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final StarMovieListFragment m6705a(String str, int i) {
            C7261l.m1863e(str, "id");
            StarMovieListFragment starMovieListFragment = new StarMovieListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            bundle.putInt("type", i);
            C7145r c7145r = C7145r.f29143a;
            starMovieListFragment.setArguments(bundle);
            return starMovieListFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.StarMovieListFragment$b */
    /* loaded from: classes.dex */
    public static final class C5596b extends AbstractC7263m implements AbstractC7225a<String> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5596b() {
            super(0);
            StarMovieListFragment.this = r1;
        }

        @Override // p421f.p435x.p436b.AbstractC7225a
        /* renamed from: d */
        public final String mo803b() {
            String string;
            Bundle arguments = StarMovieListFragment.this.getArguments();
            return (arguments == null || (string = arguments.getString("id", "")) == null) ? "" : string;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.StarMovieListFragment$c */
    /* loaded from: classes.dex */
    public static final class C5597c extends AbstractC5471c<ListEntity<ActorMovie>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5597c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            StarMovieListFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            C7261l.m1863e(th, "e");
            super.mo216a(th);
            LoadService loadService = StarMovieListFragment.this.f23365l;
            if (loadService == null) {
                return;
            }
            loadService.showCallback(C5354b.class);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<ActorMovie> listEntity) {
            C7261l.m1863e(listEntity, C6475am.f26140aH);
            LoadService loadService = StarMovieListFragment.this.f23365l;
            if (loadService != null) {
                loadService.showSuccess();
            }
            MovieAdapter movieAdapter = StarMovieListFragment.this.f23364k;
            View view = null;
            if (movieAdapter != null) {
                View view2 = StarMovieListFragment.this.getView();
                movieAdapter.setEmptyView(R.layout.empty_activity_two, (ViewGroup) (view2 == null ? null : view2.findViewById(R$id.recyclerView)));
            }
            boolean z = true;
            if (StarMovieListFragment.this.f23362i == 1) {
                View view3 = StarMovieListFragment.this.getView();
                ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5115w();
            } else {
                View view4 = StarMovieListFragment.this.getView();
                ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5120r();
            }
            if (listEntity.getList() != null) {
                StarMovieListFragment starMovieListFragment = StarMovieListFragment.this;
                if (listEntity.getList().size() >= 12) {
                    z = false;
                }
                starMovieListFragment.f23363j = z;
                StarMovieListFragment starMovieListFragment2 = StarMovieListFragment.this;
                List<ActorMovie> list = listEntity.getList();
                C7261l.m1864d(list, "t.list");
                starMovieListFragment2.m6707a0(list);
                if (!StarMovieListFragment.this.f23363j) {
                    return;
                }
                View view5 = StarMovieListFragment.this.getView();
                if (view5 != null) {
                    view = view5.findViewById(R$id.mRefresh);
                }
                ((SmartRefreshLayout) view).m5116v();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.StarMovieListFragment$d */
    /* loaded from: classes.dex */
    public static final class C5598d extends AbstractC7263m implements AbstractC7225a<Integer> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5598d() {
            super(0);
            StarMovieListFragment.this = r1;
        }

        @Override // p421f.p435x.p436b.AbstractC7225a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Integer mo803b() {
            return Integer.valueOf(m6702d());
        }

        /* renamed from: d */
        public final int m6702d() {
            Bundle arguments = StarMovieListFragment.this.getArguments();
            if (arguments == null) {
                return 1;
            }
            return arguments.getInt("type");
        }
    }

    public StarMovieListFragment() {
        AbstractC7130e m2081a;
        AbstractC7130e m2081a2;
        m2081a = C7132g.m2081a(new C5598d());
        this.f23360g = m2081a;
        m2081a2 = C7132g.m2081a(new C5596b());
        this.f23361h = m2081a2;
    }

    /* renamed from: S */
    private final String m6715S() {
        return (String) this.f23361h.getValue();
    }

    /* renamed from: T */
    private final int m6714T() {
        return ((Number) this.f23360g.getValue()).intValue();
    }

    /* renamed from: U */
    public static final void m6713U(StarMovieListFragment starMovieListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item;
        C7261l.m1863e(starMovieListFragment, "this$0");
        MoviesDetailActivity.C5789a c5789a = MoviesDetailActivity.f23811A;
        Context context = starMovieListFragment.getContext();
        MovieAdapter movieAdapter = starMovieListFragment.f23364k;
        String str = null;
        if (movieAdapter != null && (item = movieAdapter.getItem(i)) != null) {
            str = item.getId();
        }
        c5789a.m6184a(context, str);
    }

    /* renamed from: V */
    public static final void m6712V(StarMovieListFragment starMovieListFragment, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(starMovieListFragment, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        starMovieListFragment.f23362i = 1;
        MovieAdapter movieAdapter = starMovieListFragment.f23364k;
        if (movieAdapter != null) {
            movieAdapter.removeAllFooterView();
        }
        starMovieListFragment.m6706b0();
    }

    /* renamed from: W */
    public static final void m6711W(StarMovieListFragment starMovieListFragment, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(starMovieListFragment, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        if (!starMovieListFragment.f23363j) {
            starMovieListFragment.f23362i++;
            MovieAdapter movieAdapter = starMovieListFragment.f23364k;
            if (movieAdapter != null) {
                movieAdapter.removeAllFooterView();
            }
            starMovieListFragment.m6706b0();
        }
    }

    /* renamed from: a0 */
    public final void m6707a0(List<? extends ActorMovie> list) {
        if (this.f23362i == 1) {
            MovieAdapter movieAdapter = this.f23364k;
            if (movieAdapter == null) {
                return;
            }
            movieAdapter.setNewData(list);
            return;
        }
        MovieAdapter movieAdapter2 = this.f23364k;
        if (movieAdapter2 == null) {
            return;
        }
        movieAdapter2.addData((Collection) list);
    }

    /* renamed from: b0 */
    private final void m6706b0() {
        C5482i.m7101b().m7204E0(m6715S(), String.valueOf(this.f23362i), String.valueOf(m6714T())).m2454k(C1477v.m20620g(this)).mo2376d(new C5597c(getActivity()));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView))).setLayoutManager(gridLayoutManager);
        MovieAdapter movieAdapter = new MovieAdapter();
        movieAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.c0
            {
                StarMovieListFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view3, int i) {
                StarMovieListFragment.m6713U(StarMovieListFragment.this, baseQuickAdapter, view3, i);
            }
        });
        C7145r c7145r = C7145r.f29143a;
        this.f23364k = movieAdapter;
        if (movieAdapter != null) {
            View view3 = getView();
            movieAdapter.bindToRecyclerView((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView)));
        }
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5137N(new AbstractC6203g() { // from class: com.limit.cache.ui.fragment.a0
            {
                StarMovieListFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
            /* renamed from: g */
            public final void mo5089g(AbstractC6190f abstractC6190f) {
                StarMovieListFragment.m6712V(StarMovieListFragment.this, abstractC6190f);
            }
        });
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.mRefresh);
        }
        ((SmartRefreshLayout) view2).m5138M(new AbstractC6201e() { // from class: com.limit.cache.ui.fragment.b0
            {
                StarMovieListFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
            /* renamed from: p */
            public final void mo5098p(AbstractC6190f abstractC6190f) {
                StarMovieListFragment.m6711W(StarMovieListFragment.this, abstractC6190f);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6706b0();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        LoadService<Object> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false));
        this.f23365l = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }
}
