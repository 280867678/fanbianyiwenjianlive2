package com.limit.cache.p348ui.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.bean.Advertisment;
import com.basics.frame.bean.Movies;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.adapter.FlowTagAdapter;
import com.limit.cache.adapter.GameAdapter;
import com.limit.cache.adapter.HomeActressAdapter;
import com.limit.cache.adapter.HomeProductAdapter;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.bean.MovieBuyEvent;
import com.limit.cache.bean.ObGameData;
import com.limit.cache.bean.ObSubGame;
import com.limit.cache.bean.Recommend;
import com.limit.cache.bean.StarRecommend;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.dialog.GameDialogFragment;
import com.limit.cache.p341d.C5466c0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p345g.C5612g;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.limit.cache.p348ui.page.main.ProductDetailActivity;
import com.limit.cache.p348ui.page.main.ProductListActivity;
import com.limit.cache.p348ui.page.main.StarDetailActivity;
import com.limit.cache.p348ui.page.main.StarsActivity;
import com.limit.cache.p348ui.page.main.TagFilterActivity;
import com.limit.cache.p348ui.page.main.TagFragmentDialog;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import com.stx.xhb.xbanner.XBanner;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1498z;
import p063c.p104h.p105a.C1551c;
import p063c.p104h.p105a.C1555e;
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7603l;
import p426f.p446z.C7626c;

/* renamed from: com.limit.cache.ui.fragment.RecommendFragment */
/* loaded from: classes.dex */
public final class RecommendFragment extends BaseHomeFragment implements AbstractC6545g {

    /* renamed from: d */
    private XBanner f23742d;

    /* renamed from: e */
    private HomeActressAdapter f23743e;

    /* renamed from: f */
    private MovieAdapter f23744f;

    /* renamed from: g */
    private MovieAdapter f23745g;

    /* renamed from: h */
    private MovieAdapter f23746h;

    /* renamed from: i */
    private FlowTagAdapter f23747i;

    /* renamed from: j */
    private SmartRefreshLayout f23748j;

    /* renamed from: k */
    private HomeProductAdapter f23749k;

    /* renamed from: l */
    private GameAdapter f23750l;

    /* renamed from: m */
    private List<ObGameData> f23751m;

    /* renamed from: n */
    private C1551c f23752n;

    /* renamed from: o */
    private C1551c f23753o;

    /* renamed from: p */
    private C1551c f23754p;

    /* renamed from: q */
    private C1551c f23755q;

    /* renamed from: r */
    private C1551c f23756r;

    /* renamed from: s */
    private C1551c f23757s;

    /* renamed from: t */
    private C1551c f23758t;

    /* renamed from: u */
    private boolean f23759u;

    /* renamed from: H0 */
    private final void m7332H0(List<ObGameData> list) {
        if (!this.f23759u) {
            this.f23759u = true;
            if (list == null) {
                return;
            }
            for (ObGameData obGameData : list) {
                for (ObSubGame obSubGame : obGameData.getSub()) {
                    C1457d.f6844a.m21737n(this.f13691b, obSubGame.getImg());
                }
            }
        }
    }

    /* renamed from: T */
    private final void m7331T() {
        C1551c c1551c = this.f23752n;
        if (c1551c != null) {
            c1551c.m21476a();
        }
        C1551c c1551c2 = this.f23753o;
        if (c1551c2 != null) {
            c1551c2.m21476a();
        }
        C1551c c1551c3 = this.f23754p;
        if (c1551c3 != null) {
            c1551c3.m21476a();
        }
        C1551c c1551c4 = this.f23757s;
        if (c1551c4 != null) {
            c1551c4.m21476a();
        }
        C1551c c1551c5 = this.f23752n;
        if (c1551c5 != null) {
            c1551c5.m21476a();
        }
        C1551c c1551c6 = this.f23755q;
        if (c1551c6 != null) {
            c1551c6.m21476a();
        }
        C1551c c1551c7 = this.f23758t;
        if (c1551c7 != null) {
            c1551c7.m21476a();
        }
        C1551c c1551c8 = this.f23756r;
        if (c1551c8 == null) {
            return;
        }
        c1551c8.m21476a();
    }

    /* renamed from: U */
    private final void m7330U() {
        m7323b0();
        m7327X();
        m7314j0();
        m7307p0();
        m7317g0();
        m7320d0();
        m7311m0();
        this.f23748j = (SmartRefreshLayout) requireView().findViewById(R.id.mRefresh);
        this.f23742d = (XBanner) requireView().findViewById(R.id.banner);
        SmartRefreshLayout smartRefreshLayout = this.f23748j;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5269I(false);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f23748j;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5264N(this);
        }
        XBanner xBanner = this.f23742d;
        if (xBanner != null) {
            xBanner.setOnItemClickListener(new XBanner.AbstractC6656c() { // from class: com.limit.cache.ui.fragment.d0
                {
                    RecommendFragment.this = this;
                }

                @Override // com.stx.xhb.xbanner.XBanner.AbstractC6656c
                /* renamed from: a */
                public final void mo4977a(XBanner xBanner2, Object obj, View view, int i) {
                    RecommendFragment.m7329V(RecommendFragment.this, xBanner2, obj, view, i);
                }
            });
        }
        XBanner xBanner2 = this.f23742d;
        if (xBanner2 != null) {
            xBanner2.m4983u(C5837g0.f23970a);
        }
        if (C5479l.m8249m() != null) {
            Recommend.RecommendList m8249m = C5479l.m8249m();
            C7603l.m1982c(m8249m);
            mo7309o(m8249m);
        }
    }

    /* renamed from: V */
    public static final void m7329V(RecommendFragment recommendFragment, XBanner xBanner, Object obj, View view, int i) {
        C7603l.m1980e(recommendFragment, "this$0");
        Advertisment advertisment = (Advertisment) obj;
        C5477j.m8316a(recommendFragment.f13691b, advertisment);
        C1498z.f6887a.m21613h("home_ad", advertisment == null ? null : advertisment.getUrl());
    }

    /* renamed from: W */
    public static final void m7328W(XBanner xBanner, Object obj, View view, int i) {
        C7603l.m1980e(obj, "model");
        C7603l.m1980e(view, "view");
        ImageView imageView = (ImageView) view;
        imageView.setBackgroundResource(R.drawable.default_image_oval);
        C1457d.f6844a.m21745f(imageView, ((Advertisment) obj).getPic());
    }

    /* renamed from: X */
    private final void m7327X() {
        View findViewById = requireView().findViewById(R.id.startLayout);
        View findViewById2 = findViewById.findViewById(R.id.recyclerView);
        C7603l.m1981d(findViewById2, "starView.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById2;
        ((TextView) findViewById.findViewById(R.id.tv_title)).setText(R.string.active_star);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        HomeActressAdapter homeActressAdapter = new HomeActressAdapter(R.layout.item_actress_hor, new ArrayList());
        this.f23743e = homeActressAdapter;
        recyclerView.setAdapter(homeActressAdapter);
        ((TextView) findViewById.findViewById(R.id.tv_more)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.l0
            {
                RecommendFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecommendFragment.m7326Y(RecommendFragment.this, view);
            }
        });
        this.f23753o = C1555e.m21460a(recyclerView).m21465j(this.f23743e).m21462m(R.layout.item_actress_hor).m21463l(6).m21461n();
        HomeActressAdapter homeActressAdapter2 = this.f23743e;
        if (homeActressAdapter2 == null) {
            return;
        }
        homeActressAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.k0
            {
                RecommendFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RecommendFragment.m7325Z(RecommendFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: Y */
    public static final void m7326Y(RecommendFragment recommendFragment, View view) {
        C7603l.m1980e(recommendFragment, "this$0");
        C5477j.m8322U(recommendFragment.f13691b, StarsActivity.class);
    }

    /* renamed from: Z */
    public static final void m7325Z(RecommendFragment recommendFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(recommendFragment, "this$0");
        C7603l.m1980e(baseQuickAdapter, "adapter");
        StarRecommend starRecommend = (StarRecommend) baseQuickAdapter.getItem(i);
        Bundle bundle = new Bundle();
        String str = null;
        bundle.putString("id", starRecommend == null ? null : starRecommend.getId());
        if (starRecommend != null) {
            str = starRecommend.getAvatar();
        }
        bundle.putString("avatar", str);
        C5477j.m8321V(recommendFragment.getActivity(), StarDetailActivity.class, bundle);
    }

    /* renamed from: b0 */
    private final void m7323b0() {
        View findViewById = requireView().findViewById(R.id.rv_games);
        C7603l.m1981d(findViewById, "requireView().findViewById(R.id.rv_games)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new GridLayoutManager(this.f13691b, 3));
        GameAdapter gameAdapter = new GameAdapter();
        this.f23750l = gameAdapter;
        recyclerView.setAdapter(gameAdapter);
        this.f23754p = C1555e.m21460a(recyclerView).m21465j(this.f23750l).m21462m(R.layout.item_game).m21464k(R.color.color_dadbda).m21463l(6).m21461n();
        GameAdapter gameAdapter2 = this.f23750l;
        if (gameAdapter2 == null) {
            return;
        }
        gameAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.c0
            {
                RecommendFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RecommendFragment.m7321c0(RecommendFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: c0 */
    public static final void m7321c0(RecommendFragment recommendFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(recommendFragment, "this$0");
        GameAdapter gameAdapter = recommendFragment.f23750l;
        String str = null;
        ObGameData item = gameAdapter == null ? null : gameAdapter.getItem(i);
        GameDialogFragment.C5513a c5513a = GameDialogFragment.f23243a;
        if (item != null) {
            str = item.getCode();
        }
        C7603l.m1982c(str);
        ArrayList<ObGameData> arrayList = (ArrayList) recommendFragment.f23751m;
        C7603l.m1982c(arrayList);
        c5513a.m8115a(str, arrayList).show(recommendFragment.getChildFragmentManager(), "gameDialog");
        C5612g m7596O = recommendFragment.m7596O();
        if (m7596O == null) {
            return;
        }
        m7596O.m7789e();
    }

    /* renamed from: d0 */
    private final void m7320d0() {
        View findViewById = requireView().findViewById(R.id.hotLayout);
        TextView textView = (TextView) findViewById.findViewById(R.id.tv_more);
        View findViewById2 = findViewById.findViewById(R.id.recyclerView);
        C7603l.m1981d(findViewById2, "newView.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById2;
        ((TextView) findViewById.findViewById(R.id.tv_title)).setText(R.string.hot_move);
        recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        this.f23745g = new MovieAdapter();
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(this.f23745g);
        this.f23757s = C1555e.m21460a(recyclerView).m21465j(this.f23745g).m21462m(R.layout.item_skeleton_news).m21463l(6).m21461n();
        MovieAdapter movieAdapter = this.f23745g;
        if (movieAdapter != null) {
            movieAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.o0
                {
                    RecommendFragment.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    RecommendFragment.m7318f0(RecommendFragment.this, baseQuickAdapter, view, i);
                }
            });
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.p0
            {
                RecommendFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecommendFragment.m7319e0(RecommendFragment.this, view);
            }
        });
    }

    /* renamed from: e0 */
    public static final void m7319e0(RecommendFragment recommendFragment, View view) {
        C7603l.m1980e(recommendFragment, "this$0");
        C5477j.m8292u(recommendFragment.f13691b, "", 1);
    }

    /* renamed from: f0 */
    public static final void m7318f0(RecommendFragment recommendFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<Movies> data;
        C7603l.m1980e(recommendFragment, "this$0");
        MovieAdapter movieAdapter = recommendFragment.f23745g;
        String str = null;
        Movies movies = (movieAdapter == null || (data = movieAdapter.getData()) == null) ? null : data.get(i);
        MoviesDetailActivity.C6067a c6067a = MoviesDetailActivity.f24428A;
        Activity activity = recommendFragment.f13691b;
        if (movies != null) {
            str = movies.getId();
        }
        c6067a.m6491a(activity, str);
    }

    /* renamed from: g0 */
    private final void m7317g0() {
        View findViewById = requireView().findViewById(R.id.newestLayout);
        View findViewById2 = findViewById.findViewById(R.id.recyclerView);
        C7603l.m1981d(findViewById2, "newView.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById2;
        ((TextView) findViewById.findViewById(R.id.tv_title)).setText(R.string.newest_move);
        ((TextView) findViewById.findViewById(R.id.tv_more)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.f0
            {
                RecommendFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecommendFragment.m7316h0(RecommendFragment.this, view);
            }
        });
        recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        this.f23744f = new MovieAdapter();
        recyclerView.setNestedScrollingEnabled(false);
        this.f23752n = C1555e.m21460a(recyclerView).m21465j(this.f23744f).m21462m(R.layout.item_skeleton_news).m21463l(6).m21461n();
        MovieAdapter movieAdapter = this.f23744f;
        if (movieAdapter == null) {
            return;
        }
        movieAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.j0
            {
                RecommendFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RecommendFragment.m7315i0(RecommendFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: h0 */
    public static final void m7316h0(RecommendFragment recommendFragment, View view) {
        C7603l.m1980e(recommendFragment, "this$0");
        C5477j.m8292u(recommendFragment.f13691b, "", 2);
    }

    /* renamed from: i0 */
    public static final void m7315i0(RecommendFragment recommendFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<Movies> data;
        C7603l.m1980e(recommendFragment, "this$0");
        MovieAdapter movieAdapter = recommendFragment.f23744f;
        Movies movies = null;
        if (movieAdapter != null && (data = movieAdapter.getData()) != null) {
            movies = data.get(i);
        }
        Bundle bundle = new Bundle();
        if (movies != null) {
            bundle.putString("movies_id", C7603l.m1974k(movies.getId(), ""));
            C5477j.m8321V(recommendFragment.getActivity(), MoviesDetailActivity.class, bundle);
        }
    }

    /* renamed from: j0 */
    private final void m7314j0() {
        View findViewById = requireView().findViewById(R.id.ogLayout);
        ((TextView) findViewById.findViewById(R.id.tv_title)).setText(R.string.product_group);
        View findViewById2 = findViewById.findViewById(R.id.recyclerView);
        C7603l.m1981d(findViewById2, "ogView.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById2;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f13691b, 0, false));
        this.f23749k = new HomeProductAdapter(R.layout.item_preview_movie);
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(this.f23749k);
        this.f23758t = C1555e.m21460a(recyclerView).m21465j(this.f23749k).m21462m(R.layout.item_preview_movie).m21463l(4).m21461n();
        ((TextView) findViewById.findViewById(R.id.tv_more)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.m0
            {
                RecommendFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecommendFragment.m7313k0(RecommendFragment.this, view);
            }
        });
        HomeProductAdapter homeProductAdapter = this.f23749k;
        if (homeProductAdapter == null) {
            return;
        }
        homeProductAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.q0
            {
                RecommendFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RecommendFragment.m7312l0(RecommendFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: k0 */
    public static final void m7313k0(RecommendFragment recommendFragment, View view) {
        C7603l.m1980e(recommendFragment, "this$0");
        C5477j.m8322U(recommendFragment.f13691b, ProductListActivity.class);
    }

    /* renamed from: l0 */
    public static final void m7312l0(RecommendFragment recommendFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(recommendFragment, "this$0");
        HomeProductAdapter homeProductAdapter = recommendFragment.f23749k;
        String str = null;
        Recommend.Product item = homeProductAdapter == null ? null : homeProductAdapter.getItem(i);
        Bundle bundle = new Bundle();
        bundle.putString("id", item == null ? null : item.getId());
        bundle.putString("icon", item == null ? null : item.getIcon());
        if (item != null) {
            str = item.getImage();
        }
        bundle.putString("image", str);
        C5477j.m8321V(recommendFragment.f13691b, ProductDetailActivity.class, bundle);
    }

    /* renamed from: m0 */
    private final void m7311m0() {
        View findViewById = requireView().findViewById(R.id.recommendLayout);
        View findViewById2 = findViewById.findViewById(R.id.recyclerView);
        C7603l.m1981d(findViewById2, "newView.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById2;
        ((TextView) findViewById.findViewById(R.id.tv_title)).setText(R.string.editor_recommend);
        recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        this.f23746h = new MovieAdapter();
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(this.f23746h);
        this.f23756r = C1555e.m21460a(recyclerView).m21465j(this.f23746h).m21462m(R.layout.item_skeleton_news).m21463l(6).m21461n();
        ((TextView) findViewById.findViewById(R.id.tv_more)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.n0
            {
                RecommendFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecommendFragment.m7310n0(RecommendFragment.this, view);
            }
        });
        MovieAdapter movieAdapter = this.f23746h;
        if (movieAdapter == null) {
            return;
        }
        movieAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.h0
            {
                RecommendFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RecommendFragment.m7308o0(RecommendFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: n0 */
    public static final void m7310n0(RecommendFragment recommendFragment, View view) {
        C7603l.m1980e(recommendFragment, "this$0");
        C5477j.m8292u(recommendFragment.f13691b, "", 3);
    }

    /* renamed from: o0 */
    public static final void m7308o0(RecommendFragment recommendFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<Movies> data;
        C7603l.m1980e(recommendFragment, "this$0");
        MovieAdapter movieAdapter = recommendFragment.f23746h;
        String str = null;
        Movies movies = (movieAdapter == null || (data = movieAdapter.getData()) == null) ? null : data.get(i);
        MoviesDetailActivity.C6067a c6067a = MoviesDetailActivity.f24428A;
        Activity activity = recommendFragment.f13691b;
        if (movies != null) {
            str = movies.getId();
        }
        c6067a.m6491a(activity, str);
    }

    /* renamed from: p0 */
    private final void m7307p0() {
        View findViewById = requireView().findViewById(R.id.tagLayout);
        View findViewById2 = findViewById.findViewById(R.id.recyclerView);
        C7603l.m1981d(findViewById2, "newView.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById2;
        ((TextView) findViewById.findViewById(R.id.tv_title)).setText(R.string.hot_tag);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f13691b, 4);
        this.f23747i = new FlowTagAdapter(R.layout.item_home_tag, new ArrayList());
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setAdapter(this.f23747i);
        this.f23755q = C1555e.m21460a(recyclerView).m21465j(this.f23747i).m21462m(R.layout.item_home_tag).m21463l(12).m21461n();
        ((TextView) findViewById.findViewById(R.id.tv_more)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.e0
            {
                RecommendFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecommendFragment.m7306q0(RecommendFragment.this, view);
            }
        });
        FlowTagAdapter flowTagAdapter = this.f23747i;
        if (flowTagAdapter == null) {
            return;
        }
        flowTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.i0
            {
                RecommendFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RecommendFragment.m7305r0(RecommendFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: q0 */
    public static final void m7306q0(RecommendFragment recommendFragment, View view) {
        C7603l.m1980e(recommendFragment, "this$0");
        new TagFragmentDialog().show(recommendFragment.getChildFragmentManager(), "tag");
    }

    /* renamed from: r0 */
    public static final void m7305r0(RecommendFragment recommendFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(recommendFragment, "this$0");
        FlowTagAdapter flowTagAdapter = recommendFragment.f23747i;
        String str = null;
        VideoTag item = flowTagAdapter == null ? null : flowTagAdapter.getItem(i);
        Activity activity = recommendFragment.f13691b;
        String title = item == null ? null : item.getTitle();
        if (item != null) {
            str = item.getId();
        }
        TagFilterActivity.m6264a1(activity, title, str);
    }

    @AbstractC8178m
    public final void OnMovieBuyEvent(MovieBuyEvent movieBuyEvent) {
        List<Movies> data;
        List<Movies> data2;
        List<Movies> data3;
        C7603l.m1980e(movieBuyEvent, "event");
        String id = movieBuyEvent.getId();
        MovieAdapter movieAdapter = this.f23744f;
        C7626c m2099h = (movieAdapter == null || (data = movieAdapter.getData()) == null) ? null : C7512l.m2099h(data);
        C7603l.m1982c(m2099h);
        int m1937b = m2099h.m1937b();
        int m1936c = m2099h.m1936c();
        if (m1937b <= m1936c) {
            while (true) {
                int i = m1937b + 1;
                MovieAdapter movieAdapter2 = this.f23744f;
                List<Movies> data4 = movieAdapter2 == null ? null : movieAdapter2.getData();
                C7603l.m1982c(data4);
                Movies movies = data4.get(m1937b);
                if (C7603l.m1984a(id, movies.getId())) {
                    movies.setIs_buy(1);
                    MovieAdapter movieAdapter3 = this.f23744f;
                    if (movieAdapter3 != null) {
                        movieAdapter3.notifyItemChanged(m1937b);
                    }
                }
                if (m1937b == m1936c) {
                    break;
                }
                m1937b = i;
            }
        }
        MovieAdapter movieAdapter4 = this.f23745g;
        C7626c m2099h2 = (movieAdapter4 == null || (data2 = movieAdapter4.getData()) == null) ? null : C7512l.m2099h(data2);
        C7603l.m1982c(m2099h2);
        int m1937b2 = m2099h2.m1937b();
        int m1936c2 = m2099h2.m1936c();
        if (m1937b2 <= m1936c2) {
            while (true) {
                int i2 = m1937b2 + 1;
                MovieAdapter movieAdapter5 = this.f23745g;
                List<Movies> data5 = movieAdapter5 == null ? null : movieAdapter5.getData();
                C7603l.m1982c(data5);
                Movies movies2 = data5.get(m1937b2);
                if (C7603l.m1984a(id, movies2.getId())) {
                    movies2.setIs_buy(1);
                    MovieAdapter movieAdapter6 = this.f23745g;
                    if (movieAdapter6 != null) {
                        movieAdapter6.notifyItemChanged(m1937b2);
                    }
                }
                if (m1937b2 == m1936c2) {
                    break;
                }
                m1937b2 = i2;
            }
        }
        MovieAdapter movieAdapter7 = this.f23746h;
        C7626c m2099h3 = (movieAdapter7 == null || (data3 = movieAdapter7.getData()) == null) ? null : C7512l.m2099h(data3);
        C7603l.m1982c(m2099h3);
        int m1937b3 = m2099h3.m1937b();
        int m1936c3 = m2099h3.m1936c();
        if (m1937b3 <= m1936c3) {
            while (true) {
                int i3 = m1937b3 + 1;
                MovieAdapter movieAdapter8 = this.f23746h;
                List<Movies> data6 = movieAdapter8 == null ? null : movieAdapter8.getData();
                C7603l.m1982c(data6);
                Movies movies3 = data6.get(m1937b3);
                if (C7603l.m1984a(id, movies3.getId())) {
                    movies3.setIs_buy(1);
                    MovieAdapter movieAdapter9 = this.f23746h;
                    if (movieAdapter9 != null) {
                        movieAdapter9.notifyItemChanged(m1937b3);
                    }
                }
                if (m1937b3 == m1936c3) {
                    return;
                }
                m1937b3 = i3;
            }
        }
    }

    /* renamed from: a0 */
    public final void m7324a0() {
        C5612g m7596O = m7596O();
        if (m7596O == null) {
            return;
        }
        m7596O.m7783k();
    }

    @Override // com.limit.cache.p348ui.fragment.BaseHomeFragment, com.limit.cache.p347i.AbstractC5693c
    /* renamed from: c */
    public void mo7322c() {
        SmartRefreshLayout smartRefreshLayout = this.f23748j;
        if (smartRefreshLayout == null) {
            return;
        }
        smartRefreshLayout.m5242w();
    }

    @Override // com.limit.cache.p348ui.fragment.BaseHomeFragment, com.limit.cache.p347i.AbstractC5693c
    /* renamed from: o */
    public void mo7309o(Recommend.RecommendList recommendList) {
        GameAdapter gameAdapter;
        C7603l.m1980e(recommendList, "recommend");
        m7331T();
        C5479l.m8270H(recommendList);
        List<Advertisment> ad = recommendList.getAd();
        List<StarRecommend> stars = recommendList.getStars();
        List<Recommend.Product> products = recommendList.getProducts();
        List<VideoTag> labels = recommendList.getLabels();
        List<Movies> latest_movies = recommendList.getLatest_movies();
        List<Movies> hot_movies = recommendList.getHot_movies();
        List<Movies> recommend_movies = recommendList.getRecommend_movies();
        XBanner xBanner = this.f23742d;
        if (xBanner != null) {
            boolean z = true;
            if (ad.size() <= 1) {
                z = false;
            }
            xBanner.setAutoPlayAble(z);
        }
        XBanner xBanner2 = this.f23742d;
        if (xBanner2 != null) {
            xBanner2.m4979y(R.layout.xbanner_item_image, ad);
        }
        HomeActressAdapter homeActressAdapter = this.f23743e;
        if (homeActressAdapter != null) {
            homeActressAdapter.setNewData(stars);
        }
        HomeProductAdapter homeProductAdapter = this.f23749k;
        if (homeProductAdapter != null) {
            homeProductAdapter.setNewData(products);
        }
        MovieAdapter movieAdapter = this.f23744f;
        if (movieAdapter != null) {
            movieAdapter.setNewData(latest_movies);
        }
        MovieAdapter movieAdapter2 = this.f23745g;
        if (movieAdapter2 != null) {
            movieAdapter2.setNewData(hot_movies);
        }
        MovieAdapter movieAdapter3 = this.f23746h;
        if (movieAdapter3 != null) {
            movieAdapter3.setNewData(recommend_movies);
        }
        FlowTagAdapter flowTagAdapter = this.f23747i;
        if (flowTagAdapter != null) {
            flowTagAdapter.setNewData(labels);
        }
        List<ObGameData> ob_game_list = recommendList.getOb_game_list();
        this.f23751m = ob_game_list;
        m7332H0(ob_game_list);
        if (ob_game_list == null || (gameAdapter = this.f23750l) == null) {
            return;
        }
        gameAdapter.setNewData(ob_game_list);
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"InflateParams"})
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_recommend, (ViewGroup) null);
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserClearInfoEvent updateUserClearInfoEvent) {
        List<Movies> data;
        C7603l.m1980e(updateUserClearInfoEvent, "e");
        MovieAdapter movieAdapter = this.f23744f;
        C7626c m2099h = (movieAdapter == null || (data = movieAdapter.getData()) == null) ? null : C7512l.m2099h(data);
        C7603l.m1982c(m2099h);
        int m1937b = m2099h.m1937b();
        int m1936c = m2099h.m1936c();
        if (m1937b <= m1936c) {
            while (true) {
                int i = m1937b + 1;
                MovieAdapter movieAdapter2 = this.f23744f;
                List<Movies> data2 = movieAdapter2 == null ? null : movieAdapter2.getData();
                C7603l.m1982c(data2);
                Movies movies = data2.get(m1937b);
                if (movies.getIs_buy() == 1) {
                    movies.setIs_buy(0);
                    MovieAdapter movieAdapter3 = this.f23744f;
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
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        C7603l.m1980e(updateUserLocalDataEvent, "e");
        m7324a0();
    }

    @Override // com.limit.cache.p348ui.fragment.BaseHomeFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        if (!C8162c.m177c().m170j(this)) {
            C8162c.m177c().m164p(this);
        }
        m7330U();
        m7324a0();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        m7324a0();
        C8162c.m177c().m168l(new C5466c0());
    }

    @Override // com.limit.cache.p348ui.fragment.BaseHomeFragment, com.limit.cache.p347i.AbstractC5693c
    /* renamed from: w */
    public void mo7300w() {
        SmartRefreshLayout smartRefreshLayout = this.f23748j;
        if (smartRefreshLayout == null) {
            return;
        }
        smartRefreshLayout.m5242w();
    }
}
