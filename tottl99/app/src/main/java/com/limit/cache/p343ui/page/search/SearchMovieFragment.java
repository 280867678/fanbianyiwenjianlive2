package com.limit.cache.p343ui.page.search;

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
import com.limit.cache.p337d.C5353j;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p343ui.page.main.MoviesDetailActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import com.stx.xhb.xbanner.XBanner;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.search.SearchMovieFragment */
/* loaded from: classes.dex */
public final class SearchMovieFragment extends LazyFragment implements AbstractC6177h {

    /* renamed from: f */
    public static final C6003a f22105f = new C6003a(null);

    /* renamed from: g */
    private MovieMatchKeywordsAdapter f22106g;

    /* renamed from: h */
    private int f22107h = 1;

    /* renamed from: i */
    private String f22108i = "";

    /* renamed from: com.limit.cache.ui.page.search.SearchMovieFragment$a */
    /* loaded from: classes.dex */
    public static final class C6003a {
        private C6003a() {
        }

        public /* synthetic */ C6003a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final SearchMovieFragment mo21699a(String str, Integer num) {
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
    public static final class C6004b extends AbstractC5445c<ListEntity<Movies>> {
        C6004b(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            View view = SearchMovieFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22393w();
            View view3 = SearchMovieFragment.this.getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).mo22382r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Movies> listEntity) {
            SearchMovieFragment.this.mo21698P(listEntity == null ? null : listEntity.getList());
        }
    }

    /* renamed from: M */
    private final void m26270M() {
        AdData m23863a = C5354k.m23863a();
        C5353j.m23855g((XBanner) requireView().findViewById(R.id.banner1), m23863a == null ? null : m23863a.getS_top(), 0, 4, null);
        C5353j.m23855g((XBanner) requireView().findViewById(R.id.banner2), m23863a == null ? null : m23863a.getS_under(), 0, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public static final void m26271N(SearchMovieFragment searchMovieFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item;
        C7234l.m30617e(searchMovieFragment, "this$0");
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter = searchMovieFragment.f22106g;
        String str = null;
        if ((movieMatchKeywordsAdapter == null ? null : movieMatchKeywordsAdapter.getItem(i)) != null) {
            MoviesDetailActivity.C5763a c5763a = MoviesDetailActivity.f21659A;
            Activity activity = searchMovieFragment.f13543b;
            MovieMatchKeywordsAdapter movieMatchKeywordsAdapter2 = searchMovieFragment.f22106g;
            if (movieMatchKeywordsAdapter2 != null && (item = movieMatchKeywordsAdapter2.getItem(i)) != null) {
                str = item.getId();
            }
            c5763a.mo21475a(activity, String.valueOf(str));
        }
    }

    /* renamed from: Q */
    private final void m26273Q() {
        C5456i.m24297b().mo21003M0(this.f22108i, this.f22107h, 20, 0).mo24599k(C1459v.m7425g(this)).mo24598d(new C6004b(this.f13543b));
    }

    /* renamed from: R */
    private final void m26274R(Integer num) {
        String str = "关键词:" + this.f22108i + ",搜到" + num + "部电影";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C5508k.m24456f(getContext(), R.color.colorPrimary)), str.length() - (String.valueOf(num).length() + 3), str.length() - 3, 33);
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
    public void mo12193K() {
        String string;
        m26270M();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("keywords")) != null) {
            str = string;
        }
        this.f22108i = str;
        Bundle arguments2 = getArguments();
        m26274R(Integer.valueOf(arguments2 == null ? 0 : arguments2.getInt("itemCount")));
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.rvSearchResult))).setNestedScrollingEnabled(false);
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).mo22356O(this);
        this.f22106g = new MovieMatchKeywordsAdapter(this.f22108i);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).mo22350I(true);
        View view5 = getView();
        ((RecyclerView) (view5 == null ? null : view5.findViewById(R$id.rvSearchResult))).setLayoutManager(new GridLayoutManager(this.f13543b, 2));
        View view6 = getView();
        if (view6 != null) {
            view2 = view6.findViewById(R$id.rvSearchResult);
        }
        ((RecyclerView) view2).setAdapter(this.f22106g);
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter = this.f22106g;
        if (movieMatchKeywordsAdapter == null) {
            return;
        }
        movieMatchKeywordsAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.search.d
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view7, int i) {
                SearchMovieFragment.m26271N(SearchMovieFragment.this, baseQuickAdapter, view7, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m26273Q();
    }

    /* renamed from: P */
    public final void mo21698P(List<? extends Movies> list) {
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22393w();
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).mo22382r();
        boolean z = true;
        if (list != null && (list.isEmpty() ^ true)) {
            if (this.f22107h == 1) {
                MovieMatchKeywordsAdapter movieMatchKeywordsAdapter = this.f22106g;
                if (movieMatchKeywordsAdapter == null) {
                    return;
                }
                movieMatchKeywordsAdapter.setNewData(list);
                return;
            }
            MovieMatchKeywordsAdapter movieMatchKeywordsAdapter2 = this.f22106g;
            if (movieMatchKeywordsAdapter2 == null) {
                return;
            }
            movieMatchKeywordsAdapter2.addData((Collection) list);
            return;
        }
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter3 = this.f22106g;
        if (movieMatchKeywordsAdapter3 == null || movieMatchKeywordsAdapter3.getItemCount() != 0) {
            z = false;
        }
        if (!z) {
            View view4 = getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).mo22350I(false);
            return;
        }
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter4 = this.f22106g;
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

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
    /* renamed from: g */
    public void mo20900g(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        View view = getView();
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22350I(true);
        this.f22107h = 1;
        m26273Q();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_sub_search, (ViewGroup) null);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f22107h++;
        m26273Q();
    }
}
