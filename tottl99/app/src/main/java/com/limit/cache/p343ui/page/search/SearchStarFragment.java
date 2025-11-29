package com.limit.cache.p343ui.page.search;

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
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5299r;
import com.limit.cache.adapter.StarMatchKeywordsAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Star;
import com.limit.cache.p337d.C5344a0;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5504h;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p343ui.page.main.StarDetailActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.C7118r;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.search.SearchStarFragment */
/* loaded from: classes.dex */
public final class SearchStarFragment extends LazyFragment implements AbstractC6177h {

    /* renamed from: f */
    public static final C6008a f22118f = new C6008a(null);

    /* renamed from: g */
    private StarMatchKeywordsAdapter f22119g;

    /* renamed from: h */
    private int f22120h = 1;

    /* renamed from: i */
    private String f22121i = "";

    /* renamed from: j */
    private final ArrayList<Star> f22122j = new ArrayList<>();

    /* renamed from: com.limit.cache.ui.page.search.SearchStarFragment$a */
    /* loaded from: classes.dex */
    public static final class C6008a {
        private C6008a() {
        }

        public /* synthetic */ C6008a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final SearchStarFragment mo21704a(String str, Integer num) {
            C7234l.m30617e(str, "mKeyWords");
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
    public static final class C6009b extends AbstractC5445c<Object> {

        /* renamed from: e */
        final /* synthetic */ int f22124e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6009b(int i, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            this.f22124e = i;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            Context context;
            SearchStarFragment searchStarFragment;
            int i;
            int i2 = ((Star) SearchStarFragment.this.f22122j.get(this.f22124e)).is_subscrib() == 1 ? 0 : 1;
            ((Star) SearchStarFragment.this.f22122j.get(this.f22124e)).set_subscrib(i2);
            StarMatchKeywordsAdapter mo21703Q = SearchStarFragment.this.mo21703Q();
            if (mo21703Q != null) {
                mo21703Q.notifyDataSetChanged();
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
            C1465z.m7463e(context, searchStarFragment.getString(i));
            C7759c.m32683c().mo26425l(new C5344a0(((Star) SearchStarFragment.this.f22122j.get(this.f22124e)).getId(), i2));
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchStarFragment$c */
    /* loaded from: classes.dex */
    public static final class C6010c extends AbstractC5445c<ListEntity<Star>> {
        C6010c(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
            View view = SearchStarFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22393w();
            View view3 = SearchStarFragment.this.getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).mo22382r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Star> listEntity) {
            List<Star> list;
            View view = SearchStarFragment.this.getView();
            Integer num = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22393w();
            View view2 = SearchStarFragment.this.getView();
            ((SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.mRefresh))).mo22382r();
            List<Star> list2 = listEntity == null ? null : listEntity.getList();
            boolean z = true;
            if (!(list2 == null || list2.isEmpty())) {
                if (SearchStarFragment.this.f22120h == 1) {
                    SearchStarFragment.this.f22122j.clear();
                }
                if (listEntity != null && (list = listEntity.getList()) != null) {
                    SearchStarFragment.this.f22122j.addAll(list);
                }
                StarMatchKeywordsAdapter mo21703Q = SearchStarFragment.this.mo21703Q();
                if (mo21703Q != null) {
                    mo21703Q.notifyDataSetChanged();
                }
            } else {
                StarMatchKeywordsAdapter mo21703Q2 = SearchStarFragment.this.mo21703Q();
                if (mo21703Q2 == null || mo21703Q2.getItemCount() != 0) {
                    z = false;
                }
                SearchStarFragment searchStarFragment = SearchStarFragment.this;
                if (z) {
                    StarMatchKeywordsAdapter mo21703Q3 = searchStarFragment.mo21703Q();
                    if (mo21703Q3 != null) {
                        LayoutInflater from = LayoutInflater.from(SearchStarFragment.this.getContext());
                        View view3 = SearchStarFragment.this.getView();
                        mo21703Q3.setEmptyView(from.inflate(R.layout.empty_activity_two, (ViewGroup) (view3 == null ? null : view3.findViewById(R$id.rvSearchResult)), false));
                    }
                } else {
                    View view4 = searchStarFragment.getView();
                    ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).mo22350I(false);
                }
            }
            SearchStarFragment searchStarFragment2 = SearchStarFragment.this;
            StarMatchKeywordsAdapter mo21703Q4 = searchStarFragment2.mo21703Q();
            if (mo21703Q4 != null) {
                num = Integer.valueOf(mo21703Q4.getItemCount());
            }
            searchStarFragment2.m26308U(num);
        }
    }

    /* renamed from: P */
    private final void m26304P(int i) {
        C5456i.m24297b().mo20982C(this.f22122j.get(i).getId()).mo24599k(C1459v.m7425g(this)).mo24598d(new C6009b(i, getActivity()));
    }

    /* renamed from: R */
    private final void m26305R() {
        C5456i.m24297b().mo20985D0(this.f22121i, this.f22120h).mo24599k(C1459v.m7425g(this)).mo24598d(new C6010c(this.f13543b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public static final void m26306S(StarMatchKeywordsAdapter starMatchKeywordsAdapter, SearchStarFragment searchStarFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(starMatchKeywordsAdapter, "$this_apply");
        C7234l.m30617e(searchStarFragment, "this$0");
        if (C5504h.m24441a()) {
            return;
        }
        if (view.getId() == R.id.rootView) {
            Bundle bundle = new Bundle();
            bundle.putString("id", starMatchKeywordsAdapter.mo19314c().get(i).getId());
            bundle.putString("avatar", starMatchKeywordsAdapter.mo19314c().get(i).getAvatar());
            C5352i.m23813O(searchStarFragment.getActivity(), StarDetailActivity.class, bundle);
        } else if (view.getId() != R.id.btnAction) {
        } else {
            if (ApplicationC5319b.f20658h.mo12209l()) {
                C5352i.m23845w(searchStarFragment.f13543b);
            } else {
                searchStarFragment.m26304P(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public final void m26308U(Integer num) {
        String str = "关键词:" + this.f22121i + ",搜到" + num + "个明星";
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
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.rvSearchResult))).setNestedScrollingEnabled(false);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("keywords")) != null) {
            str = string;
        }
        this.f22121i = str;
        Bundle arguments2 = getArguments();
        m26308U(Integer.valueOf(arguments2 == null ? 0 : arguments2.getInt("itemCount")));
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).mo22356O(this);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).mo22350I(true);
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.mRefresh))).mo22351J(false);
        View view6 = getView();
        ((RecyclerView) (view6 == null ? null : view6.findViewById(R$id.rvSearchResult))).setLayoutManager(new LinearLayoutManager(getContext()));
        View view7 = getView();
        ((RecyclerView) (view7 == null ? null : view7.findViewById(R$id.rvSearchResult))).mo3835h(new C5299r(2, 16, true));
        final StarMatchKeywordsAdapter starMatchKeywordsAdapter = new StarMatchKeywordsAdapter(this.f22121i, this.f22122j);
        starMatchKeywordsAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.page.search.g
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view8, int i) {
                SearchStarFragment.m26306S(StarMatchKeywordsAdapter.this, this, baseQuickAdapter, view8, i);
            }
        });
        C7118r c7118r = C7118r.f26294a;
        this.f22119g = starMatchKeywordsAdapter;
        View view8 = getView();
        if (view8 != null) {
            view2 = view8.findViewById(R$id.rvSearchResult);
        }
        ((RecyclerView) view2).setAdapter(this.f22119g);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m26305R();
    }

    /* renamed from: Q */
    public final StarMatchKeywordsAdapter mo21703Q() {
        return this.f22119g;
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
    /* renamed from: g */
    public void mo20900g(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        View view = getView();
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22350I(true);
        this.f22120h = 1;
        m26305R();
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
        this.f22120h++;
        m26305R();
    }
}
