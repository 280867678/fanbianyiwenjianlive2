package com.limit.cache.p342ui.page.search;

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
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5324r;
import com.limit.cache.adapter.StarMatchKeywordsAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Star;
import com.limit.cache.p336d.C5369a0;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5530h;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p342ui.page.main.StarDetailActivity;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.C7145r;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.search.SearchStarFragment */
/* loaded from: classes.dex */
public final class SearchStarFragment extends LazyFragment implements AbstractC6204h {

    /* renamed from: f */
    public static final C6035a f24270f = new C6035a(null);

    /* renamed from: g */
    private StarMatchKeywordsAdapter f24271g;

    /* renamed from: h */
    private int f24272h = 1;

    /* renamed from: i */
    private String f24273i = "";

    /* renamed from: j */
    private final ArrayList<Star> f24274j = new ArrayList<>();

    /* renamed from: com.limit.cache.ui.page.search.SearchStarFragment$a */
    /* loaded from: classes.dex */
    public static final class C6035a {
        private C6035a() {
        }

        public /* synthetic */ C6035a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final SearchStarFragment m5564a(String str, Integer num) {
            C7261l.m1863e(str, "mKeyWords");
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
    public static final class C6036b extends AbstractC5471c<Object> {

        /* renamed from: e */
        final /* synthetic */ int f24276e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6036b(int i, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            this.f24276e = i;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            Context context;
            SearchStarFragment searchStarFragment;
            int i;
            int i2 = ((Star) SearchStarFragment.this.f24274j.get(this.f24276e)).is_subscrib() == 1 ? 0 : 1;
            ((Star) SearchStarFragment.this.f24274j.get(this.f24276e)).set_subscrib(i2);
            StarMatchKeywordsAdapter m5569Q = SearchStarFragment.this.m5569Q();
            if (m5569Q != null) {
                m5569Q.notifyDataSetChanged();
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
            C1483z.m20581e(context, searchStarFragment.getString(i));
            C7786c.m177c().m168l(new C5369a0(((Star) SearchStarFragment.this.f24274j.get(this.f24276e)).getId(), i2));
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchStarFragment$c */
    /* loaded from: classes.dex */
    public static final class C6037c extends AbstractC5471c<ListEntity<Star>> {
        C6037c(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            View view = SearchStarFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5115w();
            View view3 = SearchStarFragment.this.getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).m5120r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Star> listEntity) {
            List<Star> list;
            View view = SearchStarFragment.this.getView();
            Integer num = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5115w();
            View view2 = SearchStarFragment.this.getView();
            ((SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.mRefresh))).m5120r();
            List<Star> list2 = listEntity == null ? null : listEntity.getList();
            boolean z = true;
            if (!(list2 == null || list2.isEmpty())) {
                if (SearchStarFragment.this.f24272h == 1) {
                    SearchStarFragment.this.f24274j.clear();
                }
                if (listEntity != null && (list = listEntity.getList()) != null) {
                    SearchStarFragment.this.f24274j.addAll(list);
                }
                StarMatchKeywordsAdapter m5569Q = SearchStarFragment.this.m5569Q();
                if (m5569Q != null) {
                    m5569Q.notifyDataSetChanged();
                }
            } else {
                StarMatchKeywordsAdapter m5569Q2 = SearchStarFragment.this.m5569Q();
                if (m5569Q2 == null || m5569Q2.getItemCount() != 0) {
                    z = false;
                }
                SearchStarFragment searchStarFragment = SearchStarFragment.this;
                if (z) {
                    StarMatchKeywordsAdapter m5569Q3 = searchStarFragment.m5569Q();
                    if (m5569Q3 != null) {
                        LayoutInflater from = LayoutInflater.from(SearchStarFragment.this.getContext());
                        View view3 = SearchStarFragment.this.getView();
                        m5569Q3.setEmptyView(from.inflate(R.layout.empty_activity_two, (ViewGroup) (view3 == null ? null : view3.findViewById(R$id.rvSearchResult)), false));
                    }
                } else {
                    View view4 = searchStarFragment.getView();
                    ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5142I(false);
                }
            }
            SearchStarFragment searchStarFragment2 = SearchStarFragment.this;
            StarMatchKeywordsAdapter m5569Q4 = searchStarFragment2.m5569Q();
            if (m5569Q4 != null) {
                num = Integer.valueOf(m5569Q4.getItemCount());
            }
            searchStarFragment2.m5565U(num);
        }
    }

    /* renamed from: P */
    private final void m5570P(int i) {
        C5482i.m7101b().m7209C(this.f24274j.get(i).getId()).m2454k(C1477v.m20620g(this)).mo2376d(new C6036b(i, getActivity()));
    }

    /* renamed from: R */
    private final void m5568R() {
        C5482i.m7101b().m7206D0(this.f24273i, this.f24272h).m2454k(C1477v.m20620g(this)).mo2376d(new C6037c(this.f13549b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public static final void m5567S(StarMatchKeywordsAdapter starMatchKeywordsAdapter, SearchStarFragment searchStarFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(starMatchKeywordsAdapter, "$this_apply");
        C7261l.m1863e(searchStarFragment, "this$0");
        if (C5530h.m7000a()) {
            return;
        }
        if (view.getId() == R.id.rootView) {
            Bundle bundle = new Bundle();
            bundle.putString("id", starMatchKeywordsAdapter.m7725c().get(i).getId());
            bundle.putString("avatar", starMatchKeywordsAdapter.m7725c().get(i).getAvatar());
            C5377i.m7523O(searchStarFragment.getActivity(), StarDetailActivity.class, bundle);
        } else if (view.getId() != R.id.btnAction) {
        } else {
            if (ApplicationC5344b.f22811h.m14597l()) {
                C5377i.m7491w(searchStarFragment.f13549b);
            } else {
                searchStarFragment.m5570P(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public final void m5565U(Integer num) {
        String str = "关键词:" + this.f24273i + ",搜到" + num + "个明星";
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
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.rvSearchResult))).setNestedScrollingEnabled(false);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("keywords")) != null) {
            str = string;
        }
        this.f24273i = str;
        Bundle arguments2 = getArguments();
        m5565U(Integer.valueOf(arguments2 == null ? 0 : arguments2.getInt("itemCount")));
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5136O(this);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5142I(true);
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.mRefresh))).m5141J(false);
        View view6 = getView();
        ((RecyclerView) (view6 == null ? null : view6.findViewById(R$id.rvSearchResult))).setLayoutManager(new LinearLayoutManager(getContext()));
        View view7 = getView();
        ((RecyclerView) (view7 == null ? null : view7.findViewById(R$id.rvSearchResult))).m23733h(new C5324r(2, 16, true));
        final StarMatchKeywordsAdapter starMatchKeywordsAdapter = new StarMatchKeywordsAdapter(this.f24273i, this.f24274j);
        starMatchKeywordsAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.page.search.g
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view8, int i) {
                SearchStarFragment.m5567S(StarMatchKeywordsAdapter.this, this, baseQuickAdapter, view8, i);
            }
        });
        C7145r c7145r = C7145r.f29143a;
        this.f24271g = starMatchKeywordsAdapter;
        View view8 = getView();
        if (view8 != null) {
            view2 = view8.findViewById(R$id.rvSearchResult);
        }
        ((RecyclerView) view2).setAdapter(this.f24271g);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m5568R();
    }

    /* renamed from: Q */
    public final StarMatchKeywordsAdapter m5569Q() {
        return this.f24271g;
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
    /* renamed from: g */
    public void mo5089g(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        View view = getView();
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5142I(true);
        this.f24272h = 1;
        m5568R();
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
        this.f24272h++;
        m5568R();
    }
}
