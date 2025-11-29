package com.limit.cache.p343ui.fragment;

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
import com.limit.cache.p336c.C5329b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.page.main.MoviesDetailActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6174e;
import com.scwang.smart.refresh.layout.p355d.AbstractC6176g;
import com.umeng.analytics.pro.C6448am;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.AbstractC7103e;
import p423f.C7105g;
import p423f.C7118r;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.StarMovieListFragment */
/* loaded from: classes.dex */
public final class StarMovieListFragment extends LazyFragment {

    /* renamed from: f */
    public static final C5569a f21207f = new C5569a(null);

    /* renamed from: g */
    private final AbstractC7103e f21208g;

    /* renamed from: h */
    private final AbstractC7103e f21209h;

    /* renamed from: i */
    private int f21210i = 1;

    /* renamed from: j */
    private boolean f21211j;

    /* renamed from: k */
    private MovieAdapter f21212k;

    /* renamed from: l */
    private LoadService<Object> f21213l;

    /* renamed from: com.limit.cache.ui.fragment.StarMovieListFragment$a */
    /* loaded from: classes.dex */
    public static final class C5569a {
        private C5569a() {
        }

        public /* synthetic */ C5569a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final StarMovieListFragment mo21256a(String str, int i) {
            C7234l.m30617e(str, "id");
            StarMovieListFragment starMovieListFragment = new StarMovieListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            bundle.putInt("type", i);
            C7118r c7118r = C7118r.f26294a;
            starMovieListFragment.setArguments(bundle);
            return starMovieListFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.StarMovieListFragment$b */
    /* loaded from: classes.dex */
    public static final class C5570b extends AbstractC7236m implements AbstractC7198a<String> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5570b() {
            super(0);
            StarMovieListFragment.this = r1;
        }

        @Override // p423f.p437x.p438b.AbstractC7198a
        /* renamed from: d */
        public final String mo21221b() {
            String string;
            Bundle arguments = StarMovieListFragment.this.getArguments();
            return (arguments == null || (string = arguments.getString("id", "")) == null) ? "" : string;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.StarMovieListFragment$c */
    /* loaded from: classes.dex */
    public static final class C5571c extends AbstractC5445c<ListEntity<ActorMovie>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5571c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            StarMovieListFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            C7234l.m30617e(th, "e");
            super.mo10572a(th);
            LoadService loadService = StarMovieListFragment.this.f21213l;
            if (loadService == null) {
                return;
            }
            loadService.showCallback(C5329b.class);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<ActorMovie> listEntity) {
            C7234l.m30617e(listEntity, C6448am.f23979aH);
            LoadService loadService = StarMovieListFragment.this.f21213l;
            if (loadService != null) {
                loadService.showSuccess();
            }
            MovieAdapter movieAdapter = StarMovieListFragment.this.f21212k;
            View view = null;
            if (movieAdapter != null) {
                View view2 = StarMovieListFragment.this.getView();
                movieAdapter.setEmptyView(R.layout.empty_activity_two, (ViewGroup) (view2 == null ? null : view2.findViewById(R$id.recyclerView)));
            }
            boolean z = true;
            if (StarMovieListFragment.this.f21210i == 1) {
                View view3 = StarMovieListFragment.this.getView();
                ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).mo22393w();
            } else {
                View view4 = StarMovieListFragment.this.getView();
                ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).mo22382r();
            }
            if (listEntity.getList() != null) {
                StarMovieListFragment starMovieListFragment = StarMovieListFragment.this;
                if (listEntity.getList().size() >= 12) {
                    z = false;
                }
                starMovieListFragment.f21211j = z;
                StarMovieListFragment starMovieListFragment2 = StarMovieListFragment.this;
                List<ActorMovie> list = listEntity.getList();
                C7234l.m30616d(list, "t.list");
                starMovieListFragment2.m24832a0(list);
                if (!StarMovieListFragment.this.f21211j) {
                    return;
                }
                View view5 = StarMovieListFragment.this.getView();
                if (view5 != null) {
                    view = view5.findViewById(R$id.mRefresh);
                }
                ((SmartRefreshLayout) view).mo22392v();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.StarMovieListFragment$d */
    /* loaded from: classes.dex */
    public static final class C5572d extends AbstractC7236m implements AbstractC7198a<Integer> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5572d() {
            super(0);
            StarMovieListFragment.this = r1;
        }

        @Override // p423f.p437x.p438b.AbstractC7198a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Integer mo21221b() {
            return Integer.valueOf(mo21259d());
        }

        /* renamed from: d */
        public final int mo21259d() {
            Bundle arguments = StarMovieListFragment.this.getArguments();
            if (arguments == null) {
                return 1;
            }
            return arguments.getInt("type");
        }
    }

    public StarMovieListFragment() {
        AbstractC7103e m30382a;
        AbstractC7103e m30382a2;
        m30382a = C7105g.m30382a(new C5572d());
        this.f21208g = m30382a;
        m30382a2 = C7105g.m30382a(new C5570b());
        this.f21209h = m30382a2;
    }

    /* renamed from: S */
    private final String m24824S() {
        return (String) this.f21209h.getValue();
    }

    /* renamed from: T */
    private final int m24825T() {
        return ((Number) this.f21208g.getValue()).intValue();
    }

    /* renamed from: U */
    public static final void m24826U(StarMovieListFragment starMovieListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item;
        C7234l.m30617e(starMovieListFragment, "this$0");
        MoviesDetailActivity.C5763a c5763a = MoviesDetailActivity.f21659A;
        Context context = starMovieListFragment.getContext();
        MovieAdapter movieAdapter = starMovieListFragment.f21212k;
        String str = null;
        if (movieAdapter != null && (item = movieAdapter.getItem(i)) != null) {
            str = item.getId();
        }
        c5763a.mo21475a(context, str);
    }

    /* renamed from: V */
    public static final void m24827V(StarMovieListFragment starMovieListFragment, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(starMovieListFragment, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        starMovieListFragment.f21210i = 1;
        MovieAdapter movieAdapter = starMovieListFragment.f21212k;
        if (movieAdapter != null) {
            movieAdapter.removeAllFooterView();
        }
        starMovieListFragment.m24833b0();
    }

    /* renamed from: W */
    public static final void m24828W(StarMovieListFragment starMovieListFragment, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(starMovieListFragment, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        if (!starMovieListFragment.f21211j) {
            starMovieListFragment.f21210i++;
            MovieAdapter movieAdapter = starMovieListFragment.f21212k;
            if (movieAdapter != null) {
                movieAdapter.removeAllFooterView();
            }
            starMovieListFragment.m24833b0();
        }
    }

    /* renamed from: a0 */
    public final void m24832a0(List<? extends ActorMovie> list) {
        if (this.f21210i == 1) {
            MovieAdapter movieAdapter = this.f21212k;
            if (movieAdapter == null) {
                return;
            }
            movieAdapter.setNewData(list);
            return;
        }
        MovieAdapter movieAdapter2 = this.f21212k;
        if (movieAdapter2 == null) {
            return;
        }
        movieAdapter2.addData((Collection) list);
    }

    /* renamed from: b0 */
    private final void m24833b0() {
        C5456i.m24297b().mo20987E0(m24824S(), String.valueOf(this.f21210i), String.valueOf(m24825T())).mo24599k(C1459v.m7425g(this)).mo24598d(new C5571c(getActivity()));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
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
                StarMovieListFragment.m24826U(StarMovieListFragment.this, baseQuickAdapter, view3, i);
            }
        });
        C7118r c7118r = C7118r.f26294a;
        this.f21212k = movieAdapter;
        if (movieAdapter != null) {
            View view3 = getView();
            movieAdapter.bindToRecyclerView((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView)));
        }
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).mo22355N(new AbstractC6176g() { // from class: com.limit.cache.ui.fragment.a0
            {
                StarMovieListFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
            /* renamed from: g */
            public final void mo20900g(AbstractC6163f abstractC6163f) {
                StarMovieListFragment.m24827V(StarMovieListFragment.this, abstractC6163f);
            }
        });
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.mRefresh);
        }
        ((SmartRefreshLayout) view2).mo22354M(new AbstractC6174e() { // from class: com.limit.cache.ui.fragment.b0
            {
                StarMovieListFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
            /* renamed from: p */
            public final void mo20881p(AbstractC6163f abstractC6163f) {
                StarMovieListFragment.m24828W(StarMovieListFragment.this, abstractC6163f);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m24833b0();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        LoadService<Object> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false));
        this.f21213l = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }
}
