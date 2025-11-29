package com.limit.cache.p348ui.page.search;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MovieMatchKeywordsAdapter;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p341d.C5478k;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.stx.xhb.xbanner.XBanner;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.search.SearchMovieFragment */
/* loaded from: classes.dex */
public final class SearchMovieFragment extends LazyFragment implements AbstractC6546h {

    /* renamed from: f */
    public static final C6325a f24910f = new C6325a(null);

    /* renamed from: g */
    private MovieMatchKeywordsAdapter f24911g;

    /* renamed from: h */
    private int f24912h = 1;

    /* renamed from: i */
    private String f24913i = "";

    /* renamed from: com.limit.cache.ui.page.search.SearchMovieFragment$a */
    /* loaded from: classes.dex */
    public static final class C6325a {
        private C6325a() {
        }

        public /* synthetic */ C6325a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final SearchMovieFragment m5845a(String str, Integer num) {
            SearchMovieFragment searchMovieFragment = new SearchMovieFragment();
            Bundle bundle = new Bundle();
            bundle.putString("keywords", str);
            bundle.putInt("itemCount", num == null ? 0 : num.intValue());
            searchMovieFragment.setArguments(bundle);
            return searchMovieFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchMovieFragment$b */
    /* loaded from: classes.dex */
    public static final class C6326b extends AbstractC5583c<ListEntity<Movies>> {
        C6326b(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            View view = SearchMovieFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5242w();
            View view3 = SearchMovieFragment.this.getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).m5247r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Movies> listEntity) {
            SearchMovieFragment.this.m5848U(listEntity == null ? null : listEntity.getList());
        }
    }

    /* renamed from: Q */
    private final void m5851Q() {
        AdData m8261a = C5479l.m8261a();
        C5478k.m8280g((XBanner) requireView().findViewById(R.id.banner1), m8261a == null ? null : m8261a.getS_top(), 0, 4, null);
        C5478k.m8280g((XBanner) requireView().findViewById(R.id.banner2), m8261a == null ? null : m8261a.getS_under(), 0, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public static final void m5850S(SearchMovieFragment searchMovieFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item;
        C7603l.m1980e(searchMovieFragment, "this$0");
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter = searchMovieFragment.f24911g;
        String str = null;
        if ((movieMatchKeywordsAdapter == null ? null : movieMatchKeywordsAdapter.getItem(i)) != null) {
            MoviesDetailActivity.C6067a c6067a = MoviesDetailActivity.f24428A;
            Activity activity = searchMovieFragment.f13691b;
            MovieMatchKeywordsAdapter movieMatchKeywordsAdapter2 = searchMovieFragment.f24911g;
            if (movieMatchKeywordsAdapter2 != null && (item = movieMatchKeywordsAdapter2.getItem(i)) != null) {
                str = item.getId();
            }
            c6067a.m6491a(activity, String.valueOf(str));
        }
    }

    /* renamed from: V */
    private final void m5847V() {
        C5594i.m7839b().m7896i1(this.f24913i, this.f24912h, 20, 0).m2583k(C1493w.m21633g(this)).mo2505d(new C6326b(this.f13691b));
    }

    /* renamed from: W */
    private final void m5846W(Integer num) {
        String str = "关键词:" + this.f24913i + ",搜到" + num + "部电影";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C5677p.m7640f(getContext(), R.color.colorPrimary)), str.length() - (String.valueOf(num).length() + 3), str.length() - 3, 33);
        View view = getView();
        View view2 = null;
        ((TextView) (view == null ? null : view.findViewById(R$id.tv_search_hint))).setText(spannableStringBuilder);
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.tv_search_hint);
        }
        ((TextView) view2).setVisibility(0);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        String string;
        m5851Q();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("keywords")) != null) {
            str = string;
        }
        this.f24913i = str;
        Bundle arguments2 = getArguments();
        m5846W(Integer.valueOf(arguments2 == null ? 0 : arguments2.getInt("itemCount")));
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.rvSearchResult))).setNestedScrollingEnabled(false);
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5263O(this);
        this.f24911g = new MovieMatchKeywordsAdapter(this.f24913i);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5269I(true);
        View view5 = getView();
        ((RecyclerView) (view5 == null ? null : view5.findViewById(R$id.rvSearchResult))).setLayoutManager(new GridLayoutManager(this.f13691b, 2));
        View view6 = getView();
        if (view6 != null) {
            view2 = view6.findViewById(R$id.rvSearchResult);
        }
        ((RecyclerView) view2).setAdapter(this.f24911g);
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter = this.f24911g;
        if (movieMatchKeywordsAdapter == null) {
            return;
        }
        movieMatchKeywordsAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.search.d
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view7, int i) {
                SearchMovieFragment.m5850S(SearchMovieFragment.this, baseQuickAdapter, view7, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m5847V();
    }

    /* renamed from: U */
    public final void m5848U(List<? extends Movies> list) {
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5242w();
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5247r();
        boolean z = true;
        if (list != null && (list.isEmpty() ^ true)) {
            if (this.f24912h == 1) {
                MovieMatchKeywordsAdapter movieMatchKeywordsAdapter = this.f24911g;
                if (movieMatchKeywordsAdapter == null) {
                    return;
                }
                movieMatchKeywordsAdapter.setNewData(list);
                return;
            }
            MovieMatchKeywordsAdapter movieMatchKeywordsAdapter2 = this.f24911g;
            if (movieMatchKeywordsAdapter2 == null) {
                return;
            }
            movieMatchKeywordsAdapter2.addData((Collection) list);
            return;
        }
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter3 = this.f24911g;
        if (movieMatchKeywordsAdapter3 == null || movieMatchKeywordsAdapter3.getItemCount() != 0) {
            z = false;
        }
        if (!z) {
            View view4 = getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).m5269I(false);
            return;
        }
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter4 = this.f24911g;
        if (movieMatchKeywordsAdapter4 == null) {
            return;
        }
        LayoutInflater from = LayoutInflater.from(getContext());
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.rvSearchResult);
        }
        movieMatchKeywordsAdapter4.setEmptyView(from.inflate(R.layout.empty_activity_two, (ViewGroup) view2, false));
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f24912h++;
        m5847V();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_sub_search, (ViewGroup) null);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        View view = getView();
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5269I(true);
        this.f24912h = 1;
        m5847V();
    }
}
