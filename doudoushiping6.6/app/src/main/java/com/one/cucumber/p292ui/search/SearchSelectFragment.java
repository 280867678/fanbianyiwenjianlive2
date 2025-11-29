package com.one.cucumber.p292ui.search;

import android.os.Bundle;
import android.os.Message;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.SearchAdapter;
import com.one.cucumber.adapter.SearchLabelAdapter;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.LabelSearch;
import com.one.cucumber.entity.Search;
import com.one.cucumber.entity.event.SearchEvent;
import com.one.cucumber.entity.event.WatchPreEvent;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.utils.C10641at;
import com.one.cucumber.widget.FixTabLayout;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import org.xutils.common.util.DensityUtil;

/* renamed from: com.one.cucumber.ui.search.SearchSelectFragment */
/* loaded from: classes4.dex */
public class SearchSelectFragment extends BaseFragment {

    /* renamed from: a */
    RecyclerView f34008a;

    /* renamed from: b */
    RecyclerView f34009b;

    /* renamed from: c */
    RecyclerView f34010c;

    /* renamed from: d */
    FixTabLayout f34011d;

    /* renamed from: e */
    C10641at f34012e;

    /* renamed from: f */
    private LinearLayout f34013f;

    /* renamed from: g */
    private LinearLayout f34014g;

    /* renamed from: h */
    private SearchAdapter f34015h;

    /* renamed from: i */
    private SearchAdapter f34016i;

    /* renamed from: j */
    private SearchLabelAdapter f34017j;

    /* renamed from: k */
    private final byte f34018k = 10;

    /* renamed from: l */
    private final byte f34019l = WatchPreEvent.NO_CHIOCE;

    /* renamed from: m */
    private final byte f34020m = WatchPreEvent.CHIOCE;

    /* renamed from: n */
    private final byte f34021n = 40;

    /* renamed from: o */
    private ArrayList<LabelSearch> f34022o;

    /* renamed from: p */
    private LinearLayoutManager f34023p;

    /* renamed from: a */
    public static SearchSelectFragment m38111a(C10641at atVar) {
        SearchSelectFragment searchSelectFragment = new SearchSelectFragment();
        searchSelectFragment.m38107b(atVar);
        return searchSelectFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView();
        m38109b();
        m38105c();
        m38102d();
    }

    /* renamed from: b */
    public void m38107b(C10641at atVar) {
        this.f34012e = atVar;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        this.f34015h = new SearchAdapter();
        this.f34008a.setLayoutManager(new GridLayoutManager(getActivity(), 4));
        this.f34008a.setAdapter(this.f34015h);
        this.f34008a.setHasFixedSize(true);
        this.f34008a.setNestedScrollingEnabled(false);
        this.f34015h.m41798a(new SearchAdapter.AbstractC8713b() { // from class: com.one.cucumber.ui.search.SearchSelectFragment.1
            @Override // com.one.cucumber.adapter.SearchAdapter.AbstractC8713b
            /* renamed from: a */
            public void mo38100a(Search search, int i) {
                C8932e.m41311a("首页", "搜索", C9025c.C9089w.C9097h.f30044c, search.getSrchWord());
                C8967c.m41225a(C8987b.C8990b.C8991a.f29664d);
                SearchSelectFragment.this.m38113a(search);
            }
        });
        this.f34016i = new SearchAdapter();
        this.f34009b.setLayoutManager(new GridLayoutManager(getActivity(), 4));
        this.f34009b.setAdapter(this.f34016i);
        this.f34009b.setHasFixedSize(true);
        this.f34009b.setNestedScrollingEnabled(false);
        this.f34016i.m41798a(new SearchAdapter.AbstractC8713b() { // from class: com.one.cucumber.ui.search.SearchSelectFragment.2
            @Override // com.one.cucumber.adapter.SearchAdapter.AbstractC8713b
            /* renamed from: a */
            public void mo38100a(Search search, int i) {
                C8932e.m41311a("首页", "搜索", C9025c.C9089w.C9097h.f30043b, search.getSrchWord());
                C8967c.m41225a(C8987b.C8990b.C8991a.f29663c);
                SearchSelectFragment.this.m38113a(search);
            }
        });
        this.f34022o = new ArrayList<>();
        this.f34017j = new SearchLabelAdapter(getActivity(), 1001, this.f34012e);
        this.f34023p = new LinearLayoutManager(getActivity());
        this.f34010c.setLayoutManager(this.f34023p);
        this.f34010c.setAdapter(this.f34017j);
        this.f34011d.setSelectedTabIndicatorWidth(DensityUtil.dip2px(20.0f));
        this.f34010c.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.ui.search.SearchSelectFragment.3
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                SearchSelectFragment.this.f34011d.setScrollPosition(SearchSelectFragment.this.f34023p.findFirstVisibleItemPosition(), 0.0f, true);
            }
        });
        this.f34011d.addOnTabSelectedListener(new FixTabLayout.AbstractC10922c() { // from class: com.one.cucumber.ui.search.SearchSelectFragment.4
            @Override // com.one.cucumber.widget.FixTabLayout.AbstractC10922c
            /* renamed from: b */
            public void mo35376b(FixTabLayout.C10924e eVar) {
            }

            @Override // com.one.cucumber.widget.FixTabLayout.AbstractC10922c
            /* renamed from: c */
            public void mo35375c(FixTabLayout.C10924e eVar) {
            }

            @Override // com.one.cucumber.widget.FixTabLayout.AbstractC10922c
            /* renamed from: a */
            public void mo35377a(FixTabLayout.C10924e eVar) {
                SearchSelectFragment.this.f34023p.scrollToPositionWithOffset(eVar.m35386d(), 0);
            }
        });
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_search_select;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.delete_image);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34008a = (RecyclerView) findViewById(C8607R.C8610id.history_recycleView);
        this.f34009b = (RecyclerView) findViewById(C8607R.C8610id.trending_recycleView);
        this.f34010c = (RecyclerView) findViewById(C8607R.C8610id.lable_recycleView);
        this.f34011d = (FixTabLayout) findViewById(C8607R.C8610id.tabLayout);
        this.f34013f = (LinearLayout) findViewById(C8607R.C8610id.history_bar);
        this.f34014g = (LinearLayout) findViewById(C8607R.C8610id.hot_bar);
    }

    /* renamed from: a */
    public void m38114a() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29120P);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 30));
    }

    /* renamed from: b */
    public void m38109b() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29117M);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 10, new TypeToken<ArrayList<Search>>() { // from class: com.one.cucumber.ui.search.SearchSelectFragment.5
        }.getType()));
    }

    /* renamed from: c */
    public void m38105c() {
        C8940b.m41306a(C8915i.f29118N, Search.class).m41254a(4).m41253a(new RequestCallback<Search>() { // from class: com.one.cucumber.ui.search.SearchSelectFragment.6
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<Search> baseModel2, boolean z) {
                SearchSelectFragment.this.f34014g.setVisibility(0);
                SearchSelectFragment.this.f34016i.m41797a(baseModel2.dataList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                SearchSelectFragment.this.f34014g.setVisibility(8);
            }
        });
    }

    /* renamed from: a */
    public void m38110a(ArrayList<Search> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            this.f34013f.setVisibility(8);
            return;
        }
        this.f34013f.setVisibility(0);
        this.f34015h.m41797a(arrayList);
    }

    /* renamed from: b */
    public void m38106b(ArrayList<Search> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            this.f34014g.setVisibility(8);
            return;
        }
        this.f34014g.setVisibility(0);
        this.f34016i.m41797a(arrayList);
    }

    /* renamed from: c */
    public void m38103c(ArrayList<LabelSearch> arrayList) {
        this.f34012e.m36517a(arrayList);
        if (this.f34011d.getTabCount() == 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    FixTabLayout.C10924e b = this.f34011d.m35434b();
                    b.m35393a((CharSequence) arrayList.get(i).getPname());
                    this.f34011d.m35440a(b);
                }
            }
        }
        m38101d(arrayList);
    }

    /* renamed from: d */
    public void m38101d(ArrayList<LabelSearch> arrayList) {
        this.f34022o = arrayList;
        this.f34017j.m41792a(this.f34022o);
    }

    /* renamed from: d */
    private void m38102d() {
        C8940b.m41306a(C8915i.f29378x, LabelSearch.class).m41254a(4).m41253a(new RequestCallback<LabelSearch>() { // from class: com.one.cucumber.ui.search.SearchSelectFragment.7
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<LabelSearch> baseModel2, boolean z) {
                SearchSelectFragment.this.m38103c(baseModel2.dataList);
            }
        });
    }

    /* renamed from: a */
    public void m38113a(Search search) {
        EventBus.getDefault().post(new SearchEvent(1004, search));
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 10) {
            m38110a((ArrayList) baseModel.obj);
        } else if (i == 20) {
            m38106b((ArrayList) baseModel.obj);
        } else if (i == 30) {
            this.f34013f.setVisibility(8);
        } else if (i == 40) {
            m38103c((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.delete_image) {
            m38114a();
        }
    }
}
