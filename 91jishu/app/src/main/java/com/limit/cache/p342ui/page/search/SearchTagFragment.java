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
import com.google.android.flexbox.FlexboxLayoutManager;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MovieMatchKeywordsAdapter;
import com.limit.cache.adapter.SearchKeywordsTagAdapter;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.SearchLikeWordsItem;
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
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1482y;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.search.SearchTagFragment */
/* loaded from: classes.dex */
public final class SearchTagFragment extends LazyFragment implements AbstractC6204h {

    /* renamed from: f */
    public static final C6038a f24278f = new C6038a(null);

    /* renamed from: g */
    private MovieMatchKeywordsAdapter f24279g;

    /* renamed from: h */
    private int f24280h = 1;

    /* renamed from: i */
    private String f24281i = "";

    /* renamed from: j */
    private int f24282j;

    /* renamed from: k */
    private int f24283k;

    /* renamed from: com.limit.cache.ui.page.search.SearchTagFragment$a */
    /* loaded from: classes.dex */
    public static final class C6038a {
        private C6038a() {
        }

        public /* synthetic */ C6038a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final SearchTagFragment m5553a(String str, Integer num, ArrayList<SearchLikeWordsItem> arrayList) {
            C7261l.m1863e(str, "mKeyWords");
            SearchTagFragment searchTagFragment = new SearchTagFragment();
            Bundle bundle = new Bundle();
            bundle.putString("keywords", str);
            bundle.putInt("itemCount", num == null ? 0 : num.intValue());
            bundle.putParcelableArrayList("tags", arrayList);
            searchTagFragment.setArguments(bundle);
            return searchTagFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchTagFragment$b */
    /* loaded from: classes.dex */
    public static final class C6039b extends AbstractC5471c<ListEntity<Movies>> {
        C6039b(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            View view = SearchTagFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5115w();
            View view3 = SearchTagFragment.this.getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).m5120r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Movies> listEntity) {
            SearchTagFragment.this.m5556S(listEntity == null ? null : listEntity.getList());
        }
    }

    /* renamed from: M */
    private final void m5562M() {
        AdData m7469a = C5379k.m7469a();
        C5378j.m7481g((XBanner) requireView().findViewById(R.id.banner1), m7469a == null ? null : m7469a.getS_top(), 0, 4, null);
        C5378j.m7481g((XBanner) requireView().findViewById(R.id.banner2), m7469a == null ? null : m7469a.getS_under(), 0, 4, null);
    }

    /* renamed from: N */
    private final void m5561N(final List<SearchLikeWordsItem> list) {
        if ((list == null ? 0 : list.size()) > 30) {
            list = list == null ? null : list.subList(0, 30);
        }
        RecyclerView recyclerView = (RecyclerView) requireView().findViewById(R.id.rlv_tag_search_hint);
        recyclerView.setLayoutManager(new FlexboxLayoutManager(getContext()));
        SearchKeywordsTagAdapter searchKeywordsTagAdapter = new SearchKeywordsTagAdapter(R.layout.item_tag_search, list);
        searchKeywordsTagAdapter.bindToRecyclerView(recyclerView);
        searchKeywordsTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.search.i
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SearchTagFragment.m5560O(list, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public static final void m5560O(List list, SearchTagFragment searchTagFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        SearchLikeWordsItem searchLikeWordsItem;
        C7261l.m1863e(searchTagFragment, "this$0");
        String str = null;
        if (list != null && (searchLikeWordsItem = (SearchLikeWordsItem) list.get(i)) != null) {
            str = searchLikeWordsItem.getTitle();
        }
        if (C1482y.m20597a(str)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, searchTagFragment.getString(R.string.contain_emoji));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public static final void m5559P(SearchTagFragment searchTagFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item;
        C7261l.m1863e(searchTagFragment, "this$0");
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter = searchTagFragment.f24279g;
        String str = null;
        if ((movieMatchKeywordsAdapter == null ? null : movieMatchKeywordsAdapter.getItem(i)) != null) {
            MoviesDetailActivity.C5789a c5789a = MoviesDetailActivity.f23811A;
            Activity activity = searchTagFragment.f13549b;
            MovieMatchKeywordsAdapter movieMatchKeywordsAdapter2 = searchTagFragment.f24279g;
            if (movieMatchKeywordsAdapter2 != null && (item = movieMatchKeywordsAdapter2.getItem(i)) != null) {
                str = item.getId();
            }
            c5789a.m6184a(activity, String.valueOf(str));
        }
    }

    /* renamed from: T */
    private final void m5555T() {
        C5482i.m7101b().m7188M0(this.f24281i, this.f24280h, 20, 1).m2454k(C1477v.m20620g(this)).mo2376d(new C6039b(this.f13549b));
    }

    /* renamed from: U */
    private final void m5554U() {
        String str = "关键词:" + this.f24281i + ",关联标签" + this.f24282j + "个 搜到" + this.f24283k + "部电影";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C5534k.m6985f(getContext(), R.color.colorPrimary)), str.length() - ((String.valueOf(this.f24282j).length() + 7) + String.valueOf(this.f24283k).length()), str.length() - (String.valueOf(this.f24283k).length() + 7), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C5534k.m6985f(getContext(), R.color.colorPrimary)), str.length() - (String.valueOf(this.f24283k).length() + 3), str.length() - 3, 33);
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
        m5562M();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("keywords")) != null) {
            str = string;
        }
        this.f24281i = str;
        Bundle arguments2 = getArguments();
        this.f24283k = arguments2 == null ? 0 : arguments2.getInt("itemCount");
        Bundle arguments3 = getArguments();
        View view = null;
        ArrayList parcelableArrayList = arguments3 == null ? null : arguments3.getParcelableArrayList("tags");
        if ((parcelableArrayList == null ? 0 : parcelableArrayList.size()) > 0) {
            this.f24282j = parcelableArrayList == null ? 0 : parcelableArrayList.size();
            m5561N(parcelableArrayList);
        }
        m5554U();
        View view2 = getView();
        ((RecyclerView) (view2 == null ? null : view2.findViewById(R$id.rvSearchResult))).setNestedScrollingEnabled(false);
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5136O(this);
        this.f24279g = new MovieMatchKeywordsAdapter(this.f24281i);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5142I(true);
        View view5 = getView();
        ((RecyclerView) (view5 == null ? null : view5.findViewById(R$id.rvSearchResult))).setLayoutManager(new GridLayoutManager(this.f13549b, 2));
        View view6 = getView();
        if (view6 != null) {
            view = view6.findViewById(R$id.rvSearchResult);
        }
        ((RecyclerView) view).setAdapter(this.f24279g);
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter = this.f24279g;
        if (movieMatchKeywordsAdapter == null) {
            return;
        }
        movieMatchKeywordsAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.search.h
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view7, int i) {
                SearchTagFragment.m5559P(SearchTagFragment.this, baseQuickAdapter, view7, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m5555T();
    }

    /* renamed from: S */
    public final void m5556S(List<? extends Movies> list) {
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5115w();
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5120r();
        boolean z = true;
        if (list != null && (list.isEmpty() ^ true)) {
            if (this.f24280h == 1) {
                MovieMatchKeywordsAdapter movieMatchKeywordsAdapter = this.f24279g;
                if (movieMatchKeywordsAdapter == null) {
                    return;
                }
                movieMatchKeywordsAdapter.setNewData(list);
                return;
            }
            MovieMatchKeywordsAdapter movieMatchKeywordsAdapter2 = this.f24279g;
            if (movieMatchKeywordsAdapter2 == null) {
                return;
            }
            movieMatchKeywordsAdapter2.addData((Collection) list);
            return;
        }
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter3 = this.f24279g;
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
        MovieMatchKeywordsAdapter movieMatchKeywordsAdapter4 = this.f24279g;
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
        this.f24280h = 1;
        m5555T();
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
        this.f24280h++;
        m5555T();
    }
}
