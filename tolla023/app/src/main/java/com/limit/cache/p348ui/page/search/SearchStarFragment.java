package com.limit.cache.p348ui.page.search;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5416v;
import com.limit.cache.adapter.StarMatchKeywordsAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Star;
import com.limit.cache.p341d.C5472f0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5671m;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.page.main.StarDetailActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.search.SearchStarFragment */
/* loaded from: classes.dex */
public final class SearchStarFragment extends LazyFragment implements AbstractC6546h {

    /* renamed from: f */
    public static final C6330a f24923f = new C6330a(null);

    /* renamed from: g */
    private StarMatchKeywordsAdapter f24924g;

    /* renamed from: h */
    private int f24925h = 1;

    /* renamed from: i */
    private String f24926i = "";

    /* renamed from: j */
    private final ArrayList<Star> f24927j = new ArrayList<>();

    /* renamed from: com.limit.cache.ui.page.search.SearchStarFragment$a */
    /* loaded from: classes.dex */
    public static final class C6330a {
        private C6330a() {
        }

        public /* synthetic */ C6330a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final SearchStarFragment m5824a(String str, Integer num) {
            C7603l.m1980e(str, "mKeyWords");
            SearchStarFragment searchStarFragment = new SearchStarFragment();
            Bundle bundle = new Bundle();
            bundle.putString("keywords", str);
            bundle.putInt("itemCount", num == null ? 0 : num.intValue());
            searchStarFragment.setArguments(bundle);
            return searchStarFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchStarFragment$b */
    /* loaded from: classes.dex */
    public static final class C6331b extends AbstractC5583c<Object> {

        /* renamed from: e */
        final /* synthetic */ int f24929e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6331b(int i, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            this.f24929e = i;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            Context context;
            SearchStarFragment searchStarFragment;
            int i;
            int i2 = ((Star) SearchStarFragment.this.f24927j.get(this.f24929e)).is_subscrib() == 1 ? 0 : 1;
            ((Star) SearchStarFragment.this.f24927j.get(this.f24929e)).set_subscrib(i2);
            StarMatchKeywordsAdapter m5829V = SearchStarFragment.this.m5829V();
            if (m5829V != null) {
                m5829V.notifyDataSetChanged();
            }
            if (i2 == 1) {
                context = SearchStarFragment.this.getContext();
                searchStarFragment = SearchStarFragment.this;
                i = R.string.star_subscribed;
            } else {
                context = SearchStarFragment.this.getContext();
                searchStarFragment = SearchStarFragment.this;
                i = R.string.cancel_star_subscribed;
            }
            C1467b0.m21713e(context, searchStarFragment.getString(i));
            C8162c.m177c().m168l(new C5472f0(((Star) SearchStarFragment.this.f24927j.get(this.f24929e)).getId(), i2));
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchStarFragment$c */
    /* loaded from: classes.dex */
    public static final class C6332c extends AbstractC5583c<ListEntity<Star>> {
        C6332c(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            View view = SearchStarFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5242w();
            View view3 = SearchStarFragment.this.getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).m5247r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Star> listEntity) {
            List<Star> list;
            View view = SearchStarFragment.this.getView();
            Integer num = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5242w();
            View view2 = SearchStarFragment.this.getView();
            ((SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.mRefresh))).m5247r();
            List<Star> list2 = listEntity == null ? null : listEntity.getList();
            boolean z = true;
            if (!(list2 == null || list2.isEmpty())) {
                if (SearchStarFragment.this.f24925h == 1) {
                    SearchStarFragment.this.f24927j.clear();
                }
                if (listEntity != null && (list = listEntity.getList()) != null) {
                    SearchStarFragment.this.f24927j.addAll(list);
                }
                StarMatchKeywordsAdapter m5829V = SearchStarFragment.this.m5829V();
                if (m5829V != null) {
                    m5829V.notifyDataSetChanged();
                }
            } else {
                StarMatchKeywordsAdapter m5829V2 = SearchStarFragment.this.m5829V();
                if (m5829V2 == null || m5829V2.getItemCount() != 0) {
                    z = false;
                }
                SearchStarFragment searchStarFragment = SearchStarFragment.this;
                if (z) {
                    StarMatchKeywordsAdapter m5829V3 = searchStarFragment.m5829V();
                    if (m5829V3 != null) {
                        LayoutInflater from = LayoutInflater.from(SearchStarFragment.this.getContext());
                        View view3 = SearchStarFragment.this.getView();
                        m5829V3.setEmptyView(from.inflate(R.layout.empty_activity_two, (ViewGroup) (view3 == null ? null : view3.findViewById(R$id.rvSearchResult)), false));
                    }
                } else {
                    View view4 = searchStarFragment.getView();
                    ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5269I(false);
                }
            }
            SearchStarFragment searchStarFragment2 = SearchStarFragment.this;
            StarMatchKeywordsAdapter m5829V4 = searchStarFragment2.m5829V();
            if (m5829V4 != null) {
                num = Integer.valueOf(m5829V4.getItemCount());
            }
            searchStarFragment2.m5825Z(num);
        }
    }

    /* renamed from: U */
    private final void m5830U(int i) {
        C5594i.m7839b().m7958I(this.f24927j.get(i).getId()).m2583k(C1493w.m21633g(this)).mo2505d(new C6331b(i, getActivity()));
    }

    /* renamed from: W */
    private final void m5828W() {
        C5594i.m7839b().m7923Z0(this.f24926i, this.f24925h).m2583k(C1493w.m21633g(this)).mo2505d(new C6332c(this.f13691b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public static final void m5827X(StarMatchKeywordsAdapter starMatchKeywordsAdapter, SearchStarFragment searchStarFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(starMatchKeywordsAdapter, "$this_apply");
        C7603l.m1980e(searchStarFragment, "this$0");
        if (C5671m.m7668a()) {
            return;
        }
        if (view.getId() == R.id.rootView) {
            Bundle bundle = new Bundle();
            bundle.putString("id", starMatchKeywordsAdapter.m8593c().get(i).getId());
            bundle.putString("avatar", starMatchKeywordsAdapter.m8593c().get(i).getAvatar());
            C5477j.m8321V(searchStarFragment.getActivity(), StarDetailActivity.class, bundle);
        } else if (view.getId() != R.id.btnAction) {
        } else {
            if (ApplicationC5437b.f23061h.m15534l()) {
                C5477j.m8341B(searchStarFragment.f13691b);
            } else {
                searchStarFragment.m5830U(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public final void m5825Z(Integer num) {
        String str = "关键词:" + this.f24926i + ",搜到" + num + "个明星";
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
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.rvSearchResult))).setNestedScrollingEnabled(false);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("keywords")) != null) {
            str = string;
        }
        this.f24926i = str;
        Bundle arguments2 = getArguments();
        m5825Z(Integer.valueOf(arguments2 == null ? 0 : arguments2.getInt("itemCount")));
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5263O(this);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5269I(true);
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.mRefresh))).m5268J(false);
        View view6 = getView();
        ((RecyclerView) (view6 == null ? null : view6.findViewById(R$id.rvSearchResult))).setLayoutManager(new LinearLayoutManager(getContext()));
        View view7 = getView();
        ((RecyclerView) (view7 == null ? null : view7.findViewById(R$id.rvSearchResult))).m24767h(new C5416v(2, 16, true));
        final StarMatchKeywordsAdapter starMatchKeywordsAdapter = new StarMatchKeywordsAdapter(this.f24926i, this.f24927j);
        starMatchKeywordsAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.page.search.g
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view8, int i) {
                SearchStarFragment.m5827X(StarMatchKeywordsAdapter.this, this, baseQuickAdapter, view8, i);
            }
        });
        C7487r c7487r = C7487r.f29901a;
        this.f24924g = starMatchKeywordsAdapter;
        View view8 = getView();
        if (view8 != null) {
            view2 = view8.findViewById(R$id.rvSearchResult);
        }
        ((RecyclerView) view2).setAdapter(this.f24924g);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m5828W();
    }

    /* renamed from: V */
    public final StarMatchKeywordsAdapter m5829V() {
        return this.f24924g;
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f24925h++;
        m5828W();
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
        this.f24925h = 1;
        m5828W();
    }
}
