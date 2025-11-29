package com.limit.cache.p342ui.page.search;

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
import com.limit.cache.p336d.C5378j;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p342ui.page.main.MoviesDetailActivity;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import com.stx.xhb.xbanner.XBanner;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.search.SearchMovieFragment */
/* loaded from: classes.dex */
public final class SearchMovieFragment extends LazyFragment implements AbstractC6204h {

    /* renamed from: f */
    public static final C6030a f24257f = new C6030a(null);

    /* renamed from: g */
    private MovieMatchKeywordsAdapter f24258g;

    /* renamed from: h */
    private int f24259h = 1;

    /* renamed from: i */
    private String f24260i = "";

    /* renamed from: com.limit.cache.ui.page.search.SearchMovieFragment$a */
    /* loaded from: classes.dex */
    public static final class C6030a {
        private C6030a() {
        }

        public /* synthetic */ C6030a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final SearchMovieFragment m5585a(String str, Integer num) {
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
    public static final class C6031b extends AbstractC5471c<ListEntity<Movies>> {
        C6031b(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            View view = SearchMovieFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5115w();
            View view3 = SearchMovieFragment.this.getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).m5120r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Movies> listEntity) {
            SearchMovieFragment.this.m5588P(listEntity == null ? null : listEntity.getList());
        }
    }

    /* renamed from: M */
    private final void m5591M() {
        AdData m7469a = C5379k.m7469a();
        C5378j.m7481g((XBanner) requireView().findViewById(R.id.banner1), m7469a == null ? null : m7469a.getS_top(), 0, 4, null);
        C5378j.m7481g((XBanner) requireView().findViewById(R.id.banner2), m7469a == null ? null : m7469a.getS_under(), 0, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public static final void m5590N(SearchMovieFragment searchMovieFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item;
        C7261l.m1863e(searchMovieFragment, "this$0");
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter = searchMovieFragment.f24258g;
        String str = null;
        if ((movieMatchKeywordsAdapter == null ? null : movieMatchKeywordsAdapter.getItem(i)) != null) {
            MoviesDetailActivity.C5789a c5789a = MoviesDetailActivity.f23811A;
            Activity activity = searchMovieFragment.f13549b;
            MovieMatchKeywordsAdapter movieMatchKeywordsAdapter2 = searchMovieFragment.f24258g;
            if (movieMatchKeywordsAdapter2 != null && (item = movieMatchKeywordsAdapter2.getItem(i)) != null) {
                str = item.getId();
            }
            c5789a.m6184a(activity, String.valueOf(str));
        }
    }

    /* renamed from: Q */
    private final void m5587Q() {
        C5482i.m7101b().m7188M0(this.f24260i, this.f24259h, 20, 0).m2454k(C1477v.m20620g(this)).mo2376d(new C6031b(this.f13549b));
    }

    /* renamed from: R */
    private final void m5586R(Integer num) {
        String str = "关键词:" + this.f24260i + ",搜到" + num + "部电影";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C5534k.m6985f(getContext(), R.color.colorPrimary)), str.length() - (String.valueOf(num).length() + 3), str.length() - 3, 33);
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
    /* renamed from: K */
    public void mo5551K() {
        String string;
        m5591M();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("keywords")) != null) {
            str = string;
        }
        this.f24260i = str;
        Bundle arguments2 = getArguments();
        m5586R(Integer.valueOf(arguments2 == null ? 0 : arguments2.getInt("itemCount")));
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.rvSearchResult))).setNestedScrollingEnabled(false);
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5136O(this);
        this.f24258g = new MovieMatchKeywordsAdapter(this.f24260i);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5142I(true);
        View view5 = getView();
        ((RecyclerView) (view5 == null ? null : view5.findViewById(R$id.rvSearchResult))).setLayoutManager(new GridLayoutManager(this.f13549b, 2));
        View view6 = getView();
        if (view6 != null) {
            view2 = view6.findViewById(R$id.rvSearchResult);
        }
        ((RecyclerView) view2).setAdapter(this.f24258g);
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter = this.f24258g;
        if (movieMatchKeywordsAdapter == null) {
            return;
        }
        movieMatchKeywordsAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.search.d
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view7, int i) {
                SearchMovieFragment.m5590N(SearchMovieFragment.this, baseQuickAdapter, view7, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m5587Q();
    }

    /* renamed from: P */
    public final void m5588P(List<? extends Movies> list) {
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5115w();
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5120r();
        boolean z = true;
        if (list != null && (list.isEmpty() ^ true)) {
            if (this.f24259h == 1) {
                MovieMatchKeywordsAdapter movieMatchKeywordsAdapter = this.f24258g;
                if (movieMatchKeywordsAdapter == null) {
                    return;
                }
                movieMatchKeywordsAdapter.setNewData(list);
                return;
            }
            MovieMatchKeywordsAdapter movieMatchKeywordsAdapter2 = this.f24258g;
            if (movieMatchKeywordsAdapter2 == null) {
                return;
            }
            movieMatchKeywordsAdapter2.addData((Collection) list);
            return;
        }
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter3 = this.f24258g;
        if (movieMatchKeywordsAdapter3 == null || movieMatchKeywordsAdapter3.getItemCount() != 0) {
            z = false;
        }
        if (!z) {
            View view4 = getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).m5142I(false);
            return;
        }
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter4 = this.f24258g;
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

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
    /* renamed from: g */
    public void mo5089g(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        View view = getView();
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5142I(true);
        this.f24259h = 1;
        m5587Q();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_sub_search, (ViewGroup) null);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f24259h++;
        m5587Q();
    }
}
