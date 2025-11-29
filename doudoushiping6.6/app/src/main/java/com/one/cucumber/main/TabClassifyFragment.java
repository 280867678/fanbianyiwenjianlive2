package com.one.cucumber.main;

import android.os.Bundle;
import android.support.annotation.AbstractC0213ak;
import android.support.constraint.ConstraintLayout;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.main.ClassifyBean;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.main.LocalBean;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.entity.main.WrapClassifyBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p276a.AbstractC8623b;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.search.SearchActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.component.VideoTagView;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TabClassifyFragment extends BaseFragment implements AbstractC8623b {

    /* renamed from: L */
    private static long f30549L = 0;

    /* renamed from: a */
    public static final long f30550a = 1000;

    /* renamed from: b */
    private static final String f30551b = "isClassify";

    /* renamed from: c */
    private static final String f30552c = "hideSearchBar";

    /* renamed from: d */
    private static final String f30553d = "moduleId";

    /* renamed from: e */
    private static final String f30554e = "classifyId";

    /* renamed from: A */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> f30555A;

    /* renamed from: B */
    private List<WrapClassifyBean> f30556B;

    /* renamed from: C */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> f30557C;

    /* renamed from: D */
    private WrapClassifyBean f30558D;

    /* renamed from: E */
    private WrapClassifyBean f30559E;

    /* renamed from: F */
    private WrapClassifyBean f30560F;

    /* renamed from: G */
    private WrapClassifyBean f30561G;

    /* renamed from: H */
    private WrapClassifyBean f30562H;

    /* renamed from: I */
    private Gloading.Holder f30563I;

    /* renamed from: J */
    private Gloading.Holder f30564J;

    /* renamed from: K */
    private List<MovBean> f30565K;

    /* renamed from: M */
    private RecyclerView f30566M;

    /* renamed from: N */
    private BaseQuickAdapter<MovBean, BaseViewHolder> f30567N;

    /* renamed from: f */
    private LinearLayout f30568f;

    /* renamed from: g */
    private AbstractC11536j f30569g;

    /* renamed from: h */
    private RecyclerView f30570h;

    /* renamed from: i */
    private RecyclerView f30571i;

    /* renamed from: j */
    private RecyclerView f30572j;

    /* renamed from: k */
    private RecyclerView f30573k;

    /* renamed from: l */
    private RecyclerView f30574l;

    /* renamed from: m */
    private TextView f30575m;

    /* renamed from: n */
    private ConstraintLayout f30576n;

    /* renamed from: r */
    private int f30580r;

    /* renamed from: t */
    private List<WrapClassifyBean> f30582t;

    /* renamed from: u */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> f30583u;

    /* renamed from: v */
    private List<WrapClassifyBean> f30584v;

    /* renamed from: w */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> f30585w;

    /* renamed from: x */
    private List<WrapClassifyBean> f30586x;

    /* renamed from: y */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> f30587y;

    /* renamed from: z */
    private List<WrapClassifyBean> f30588z;

    /* renamed from: o */
    private int f30577o = -1;

    /* renamed from: p */
    private int f30578p = -1;

    /* renamed from: q */
    private int f30579q = 1;

    /* renamed from: s */
    private boolean f30581s = false;

    /* renamed from: a */
    static /* synthetic */ int m40847a(TabClassifyFragment tabClassifyFragment) {
        int i = tabClassifyFragment.f30579q;
        tabClassifyFragment.f30579q = i + 1;
        return i;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_tab_classify;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.rl_top_search);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f30568f = (LinearLayout) findViewById(C8607R.C8610id.ll_classify);
        this.f30569g = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f30570h = (RecyclerView) findViewById(C8607R.C8610id.rv_type);
        this.f30571i = (RecyclerView) findViewById(C8607R.C8610id.rv_channel);
        this.f30572j = (RecyclerView) findViewById(C8607R.C8610id.rv_local);
        this.f30573k = (RecyclerView) findViewById(C8607R.C8610id.rv_duration);
        this.f30574l = (RecyclerView) findViewById(C8607R.C8610id.rv_date);
        this.f30575m = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f30576n = (ConstraintLayout) findViewById(C8607R.C8610id.search_bar);
        this.f30566M = (RecyclerView) findViewById(C8607R.C8610id.rv_normal);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.rl_top_search) {
            SearchActivity.m38174a(getActivity());
        }
    }

    /* renamed from: a */
    public static TabClassifyFragment m40851a(int i) {
        TabClassifyFragment tabClassifyFragment = new TabClassifyFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f30553d, i);
        tabClassifyFragment.setArguments(bundle);
        return tabClassifyFragment;
    }

    /* renamed from: a */
    public static TabClassifyFragment m40850a(int i, int i2, boolean z) {
        TabClassifyFragment tabClassifyFragment = new TabClassifyFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f30553d, i);
        bundle.putInt(f30554e, i2);
        bundle.putBoolean(f30552c, true);
        bundle.putBoolean(f30551b, z);
        tabClassifyFragment.setArguments(bundle);
        return tabClassifyFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m40823f();
        if (getArguments() != null) {
            this.f30577o = getArguments().getInt(f30553d, -1);
            this.f30578p = getArguments().getInt(f30554e, -1);
            this.f30581s = getArguments().getBoolean(f30552c, false);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    @AbstractC0213ak(m72228b = 23)
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f30565K = new ArrayList();
        this.f30566M.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        this.f30567N = new BaseQuickAdapter<MovBean, BaseViewHolder>(C8607R.C8611layout.layout_movie_item, this.f30565K) { // from class: com.one.cucumber.main.TabClassifyFragment.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, final MovBean movBean) {
                VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
                if (videoTagView != null) {
                    videoTagView.m34956a(movBean);
                }
                ((TextView) baseViewHolder.getView(C8607R.C8610id.tv_name)).setText(movBean.getMovName());
                baseViewHolder.setText(C8607R.C8610id.tv_score, movBean.getMins());
                C8930b.m41335b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), movBean.getCover(), C8930b.m41352a(10));
                baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.TabClassifyFragment.1.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        VideoPlayActivity.m37181a(C92001.this.mContext, movBean.getId(), movBean.getMovName(), movBean.getAddress());
                    }
                });
                C8932e.m41311a("首页", C9025c.C9089w.C9096g.f30034a, C9025c.C9089w.C9096g.f30035b, movBean.getId() + C10724x.m35987d(movBean.getMovName()));
            }
        };
        this.f30566M.setAdapter(this.f30567N);
        if (this.f30581s) {
            this.f30576n.setVisibility(8);
        } else {
            this.f30584v.get(0).setName(getString(C8607R.string.txt_classify_all_channel));
        }
        this.f30569g.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.main.TabClassifyFragment.6
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                TabClassifyFragment.m40847a(TabClassifyFragment.this);
                TabClassifyFragment tabClassifyFragment = TabClassifyFragment.this;
                tabClassifyFragment.m40840b(tabClassifyFragment.f30579q);
            }
        });
        this.f30569g.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.main.TabClassifyFragment.7
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(AbstractC11536j jVar) {
                TabClassifyFragment.this.f30579q = 1;
                TabClassifyFragment.this.f30569g.mo33328t(true);
                TabClassifyFragment tabClassifyFragment = TabClassifyFragment.this;
                tabClassifyFragment.m40840b(tabClassifyFragment.f30579q);
            }
        });
        this.f30564J = Gloading.getDefault().wrap(this.f30566M).withRetry(new Runnable() { // from class: com.one.cucumber.main.TabClassifyFragment.8
            @Override // java.lang.Runnable
            public void run() {
                TabClassifyFragment.this.f30579q = 1;
                TabClassifyFragment tabClassifyFragment = TabClassifyFragment.this;
                tabClassifyFragment.m40840b(tabClassifyFragment.f30579q);
            }
        });
        this.f30563I = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.main.TabClassifyFragment.9
            @Override // java.lang.Runnable
            public void run() {
                TabClassifyFragment.this.m40841b();
                TabClassifyFragment.this.m40834c();
            }
        });
        this.f30563I.showLoading();
        return this.f30563I.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        m40826e();
        m40841b();
        m40834c();
    }

    /* renamed from: e */
    private void m40826e() {
        this.f30583u = m40842a(this.f30582t);
        this.f30585w = m40842a(this.f30584v);
        this.f30587y = m40842a(this.f30586x);
        this.f30555A = m40842a(this.f30588z);
        this.f30557C = m40842a(this.f30556B);
        m40848a(this.f30583u, this.f30582t);
        m40848a(this.f30585w, this.f30584v);
        m40848a(this.f30587y, this.f30586x);
        m40848a(this.f30555A, this.f30588z);
        m40848a(this.f30557C, this.f30556B);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(0);
        this.f30570h.setLayoutManager(linearLayoutManager);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(getActivity());
        linearLayoutManager2.setOrientation(0);
        this.f30571i.setLayoutManager(linearLayoutManager2);
        LinearLayoutManager linearLayoutManager3 = new LinearLayoutManager(getActivity());
        linearLayoutManager3.setOrientation(0);
        this.f30572j.setLayoutManager(linearLayoutManager3);
        LinearLayoutManager linearLayoutManager4 = new LinearLayoutManager(getActivity());
        linearLayoutManager4.setOrientation(0);
        this.f30573k.setLayoutManager(linearLayoutManager4);
        LinearLayoutManager linearLayoutManager5 = new LinearLayoutManager(getActivity());
        linearLayoutManager5.setOrientation(0);
        this.f30574l.setLayoutManager(linearLayoutManager5);
        this.f30570h.setAdapter(this.f30583u);
        this.f30571i.setAdapter(this.f30585w);
        this.f30572j.setAdapter(this.f30587y);
        this.f30573k.setAdapter(this.f30555A);
        this.f30574l.setAdapter(this.f30557C);
    }

    /* renamed from: f */
    private void m40823f() {
        this.f30582t = new ArrayList();
        this.f30584v = new ArrayList();
        this.f30586x = new ArrayList();
        this.f30588z = new ArrayList();
        this.f30556B = new ArrayList();
        WrapClassifyBean wrapClassifyBean = new WrapClassifyBean();
        wrapClassifyBean.setName(getString(C8607R.string.txt_classify_type_most_new));
        wrapClassifyBean.setLocalId(2);
        wrapClassifyBean.setSelected(true);
        this.f30558D = wrapClassifyBean;
        this.f30582t.add(wrapClassifyBean);
        WrapClassifyBean wrapClassifyBean2 = new WrapClassifyBean();
        wrapClassifyBean2.setName(getString(C8607R.string.txt_classify_type_most_watch));
        wrapClassifyBean2.setLocalId(1);
        this.f30582t.add(wrapClassifyBean2);
        WrapClassifyBean wrapClassifyBean3 = new WrapClassifyBean();
        wrapClassifyBean3.setName(getString(C8607R.string.txt_classify_type_most_like));
        wrapClassifyBean3.setLocalId(3);
        this.f30582t.add(wrapClassifyBean3);
        WrapClassifyBean wrapClassifyBean4 = new WrapClassifyBean();
        wrapClassifyBean4.setName(getString(C8607R.string.txt_classify_time_all));
        wrapClassifyBean4.setLocalId(-1);
        wrapClassifyBean4.setSelected(true);
        this.f30561G = wrapClassifyBean4;
        this.f30588z.add(wrapClassifyBean4);
        WrapClassifyBean wrapClassifyBean5 = new WrapClassifyBean();
        wrapClassifyBean5.setName(getString(C8607R.string.txt_classify_time_0_30));
        wrapClassifyBean5.setStartMin(0);
        wrapClassifyBean5.setEndMin(30);
        this.f30588z.add(wrapClassifyBean5);
        WrapClassifyBean wrapClassifyBean6 = new WrapClassifyBean();
        wrapClassifyBean6.setName(getString(C8607R.string.txt_classify_time_30_60));
        wrapClassifyBean6.setStartMin(30);
        wrapClassifyBean6.setEndMin(60);
        this.f30588z.add(wrapClassifyBean6);
        WrapClassifyBean wrapClassifyBean7 = new WrapClassifyBean();
        wrapClassifyBean7.setName(getString(C8607R.string.txt_classify_time_60_120));
        wrapClassifyBean7.setStartMin(60);
        wrapClassifyBean7.setEndMin(120);
        this.f30588z.add(wrapClassifyBean7);
        WrapClassifyBean wrapClassifyBean8 = new WrapClassifyBean();
        wrapClassifyBean8.setName(getString(C8607R.string.txt_classify_time_120));
        wrapClassifyBean8.setStartMin(120);
        this.f30588z.add(wrapClassifyBean8);
        WrapClassifyBean wrapClassifyBean9 = new WrapClassifyBean();
        wrapClassifyBean9.setName(getString(C8607R.string.txt_classify_date_all));
        wrapClassifyBean9.setLocalId(-1);
        wrapClassifyBean9.setSelected(true);
        this.f30562H = wrapClassifyBean9;
        this.f30556B.add(wrapClassifyBean9);
        WrapClassifyBean wrapClassifyBean10 = new WrapClassifyBean();
        wrapClassifyBean10.setName(getString(C8607R.string.txt_classify_date_one_day));
        wrapClassifyBean10.setDayFrom(1);
        this.f30556B.add(wrapClassifyBean10);
        WrapClassifyBean wrapClassifyBean11 = new WrapClassifyBean();
        wrapClassifyBean11.setName(getString(C8607R.string.txt_classify_date_one_week));
        wrapClassifyBean11.setDayFrom(7);
        this.f30556B.add(wrapClassifyBean11);
        WrapClassifyBean wrapClassifyBean12 = new WrapClassifyBean();
        wrapClassifyBean12.setName(getString(C8607R.string.txt_classify_date_two_week));
        wrapClassifyBean12.setDayFrom(14);
        this.f30556B.add(wrapClassifyBean12);
        WrapClassifyBean wrapClassifyBean13 = new WrapClassifyBean();
        wrapClassifyBean13.setName(getString(C8607R.string.txt_classify_date_one_month));
        wrapClassifyBean13.setDayFrom(30);
        this.f30556B.add(wrapClassifyBean13);
        WrapClassifyBean wrapClassifyBean14 = new WrapClassifyBean();
        wrapClassifyBean14.setName(getString(C8607R.string.txt_classify_date_one_year));
        wrapClassifyBean14.setDayFrom(365);
        this.f30556B.add(wrapClassifyBean14);
        WrapClassifyBean wrapClassifyBean15 = new WrapClassifyBean();
        wrapClassifyBean15.setName(getString(C8607R.string.txt_classify_all_classify));
        wrapClassifyBean15.setLocalId(-1);
        wrapClassifyBean15.setSelected(true);
        this.f30559E = wrapClassifyBean15;
        this.f30584v.add(wrapClassifyBean15);
        WrapClassifyBean wrapClassifyBean16 = new WrapClassifyBean();
        wrapClassifyBean16.setName(getString(C8607R.string.txt_classify_all_locate));
        wrapClassifyBean16.setLocalId(-1);
        wrapClassifyBean16.setSelected(true);
        this.f30560F = wrapClassifyBean16;
        this.f30586x.add(wrapClassifyBean16);
    }

    /* renamed from: a */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> m40842a(List<WrapClassifyBean> list) {
        return new BaseQuickAdapter<WrapClassifyBean, BaseViewHolder>(C8607R.C8611layout.item_classify_select, list) { // from class: com.one.cucumber.main.TabClassifyFragment.10
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, WrapClassifyBean wrapClassifyBean) {
                baseViewHolder.setText(C8607R.C8610id.tv_classify, wrapClassifyBean.getName());
                if (wrapClassifyBean.isSelected()) {
                    baseViewHolder.setBackgroundRes(C8607R.C8610id.tv_classify, C8607R.C8609drawable.shape_classify_select);
                } else {
                    baseViewHolder.setBackgroundColor(C8607R.C8610id.tv_classify, 0);
                }
            }
        };
    }

    /* renamed from: a */
    private void m40848a(BaseQuickAdapter baseQuickAdapter, final List<WrapClassifyBean> list) {
        baseQuickAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.main.TabClassifyFragment.11
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter2, View view, int i) {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - TabClassifyFragment.f30549L > 1000) {
                    long unused = TabClassifyFragment.f30549L = currentTimeMillis;
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        ((WrapClassifyBean) list.get(i2)).setSelected(false);
                    }
                    WrapClassifyBean wrapClassifyBean = (WrapClassifyBean) list.get(i);
                    wrapClassifyBean.setSelected(true);
                    if (baseQuickAdapter2 == TabClassifyFragment.this.f30583u) {
                        TabClassifyFragment.this.f30558D = wrapClassifyBean;
                        C8932e.m41311a("首页", C9025c.C9089w.C9096g.f30034a, C9025c.C9089w.C9096g.f30037d, TabClassifyFragment.this.f30558D.getName());
                    } else if (baseQuickAdapter2 == TabClassifyFragment.this.f30585w) {
                        TabClassifyFragment.this.f30559E = wrapClassifyBean;
                        C8932e.m41311a("首页", C9025c.C9089w.C9096g.f30034a, C9025c.C9089w.C9096g.f30038e, TabClassifyFragment.this.f30559E.getName());
                    } else if (baseQuickAdapter2 == TabClassifyFragment.this.f30587y) {
                        TabClassifyFragment.this.f30560F = wrapClassifyBean;
                        C8932e.m41311a("首页", C9025c.C9089w.C9096g.f30034a, C9025c.C9089w.C9096g.f30039f, TabClassifyFragment.this.f30560F.getName());
                    } else if (baseQuickAdapter2 == TabClassifyFragment.this.f30555A) {
                        TabClassifyFragment.this.f30561G = wrapClassifyBean;
                        C8932e.m41311a("首页", C9025c.C9089w.C9096g.f30034a, C9025c.C9089w.C9096g.f30040g, TabClassifyFragment.this.f30561G.getName());
                    } else if (baseQuickAdapter2 == TabClassifyFragment.this.f30557C) {
                        TabClassifyFragment.this.f30562H = wrapClassifyBean;
                        C8932e.m41311a("首页", C9025c.C9089w.C9096g.f30034a, C9025c.C9089w.C9096g.f30041h, TabClassifyFragment.this.f30562H.getName());
                    }
                    TabClassifyFragment.this.f30564J.showLoading();
                    TabClassifyFragment.this.f30579q = 1;
                    TabClassifyFragment tabClassifyFragment = TabClassifyFragment.this;
                    tabClassifyFragment.m40840b(tabClassifyFragment.f30579q);
                    baseQuickAdapter2.notifyDataSetChanged();
                }
            }
        });
    }

    /* renamed from: b */
    public void m40841b() {
        HashMap hashMap = new HashMap();
        hashMap.put(NavActivity.f31012a, Integer.valueOf(this.f30577o));
        C9314l.m40427a(this.mContext, C8915i.f29231bu, new TypeToken<HttpResult<ArrayList<ClassifyBean>>>() { // from class: com.one.cucumber.main.TabClassifyFragment.13
        }.getType(), hashMap, new C9314l.AbstractC9318a<ArrayList<ClassifyBean>>() { // from class: com.one.cucumber.main.TabClassifyFragment.12
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<ClassifyBean>> httpResult) {
                m40807c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<ClassifyBean>> httpResult) {
                m40807c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                TabClassifyFragment.this.f30563I.showNetError();
            }

            /* renamed from: c */
            private void m40807c(HttpResult<ArrayList<ClassifyBean>> httpResult) {
                ClassifyBean classifyBean;
                ArrayList<ClassifyBean> arrayList = httpResult.data;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size() && (classifyBean = arrayList.get(i)) != null; i++) {
                    WrapClassifyBean wrapClassifyBean = new WrapClassifyBean();
                    wrapClassifyBean.setName(classifyBean.getModuleName());
                    wrapClassifyBean.setLocalId(classifyBean.getId());
                    arrayList2.add(wrapClassifyBean);
                }
                TabClassifyFragment.this.m40843a((ArrayList<WrapClassifyBean>) arrayList2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m40843a(ArrayList<WrapClassifyBean> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            Gloading.Holder holder = this.f30563I;
            if (holder != null) {
                holder.showEmpty();
                return;
            }
            return;
        }
        this.f30584v.addAll(arrayList);
        m40821g();
        this.f30585w.setNewData(this.f30584v);
        m40840b(this.f30579q);
    }

    /* renamed from: g */
    private void m40821g() {
        if (this.f30578p != -1) {
            for (int i = 0; i < this.f30584v.size(); i++) {
                WrapClassifyBean wrapClassifyBean = this.f30584v.get(i);
                if (wrapClassifyBean.getLocalId() == this.f30578p) {
                    wrapClassifyBean.setSelected(true);
                    this.f30559E = wrapClassifyBean;
                } else {
                    wrapClassifyBean.setSelected(false);
                }
            }
        }
    }

    /* renamed from: c */
    public void m40834c() {
        C9314l.m40428a(this.mContext, C8915i.f29232bv, new TypeToken<HttpResult<ArrayList<LocalBean>>>() { // from class: com.one.cucumber.main.TabClassifyFragment.3
        }.getType(), new C9314l.AbstractC9318a<ArrayList<LocalBean>>() { // from class: com.one.cucumber.main.TabClassifyFragment.2
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<LocalBean>> httpResult) {
                m40806c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<LocalBean>> httpResult) {
                m40806c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                TabClassifyFragment.this.f30563I.showNetError();
            }

            /* renamed from: c */
            private void m40806c(HttpResult<ArrayList<LocalBean>> httpResult) {
                ArrayList<LocalBean> arrayList = httpResult.data;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    LocalBean localBean = arrayList.get(i);
                    WrapClassifyBean wrapClassifyBean = new WrapClassifyBean();
                    wrapClassifyBean.setName(localBean.getLocalName());
                    wrapClassifyBean.setLocalId(localBean.getId());
                    arrayList2.add(wrapClassifyBean);
                }
                TabClassifyFragment.this.m40835b(arrayList2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m40835b(ArrayList<WrapClassifyBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            this.f30586x.addAll(arrayList);
            this.f30587y.setNewData(this.f30586x);
        }
    }

    /* renamed from: b */
    public void m40840b(final int i) {
        this.f30569g.mo33368b(true);
        this.f30569g.mo33328t(false);
        TextView textView = this.f30575m;
        textView.setText(this.f30558D.getName() + " · " + this.f30559E.getName() + " · " + this.f30560F.getName() + " · " + this.f30561G.getName() + " · " + this.f30562H.getName());
        this.f30569g.mo33368b(true);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ShortVideoSecondLevelActivity.f35061e, i);
            jSONObject.put(RequestParams.PAGE_SIZE, 10);
            jSONObject.put("selectionType", 1);
            jSONObject.put(NavActivity.f31012a, this.f30577o);
            if (this.f30558D.getLocalId() != -1) {
                jSONObject.put("filter", this.f30558D.getLocalId());
            }
            if (this.f30561G.getLocalId() != -1) {
                jSONObject.put("startMin", this.f30561G.getStartMin());
                if (this.f30561G.getEndMin() > 0) {
                    jSONObject.put("endMin", this.f30561G.getEndMin());
                }
            }
            if (this.f30562H.getLocalId() != -1) {
                jSONObject.put("dayFrom", this.f30562H.getDayFrom());
            }
            if (this.f30560F.getLocalId() != -1) {
                jSONObject.put("localId", this.f30560F.getLocalId());
            }
            if (this.f30559E.getLocalId() != -1) {
                jSONObject.put(f30553d, this.f30559E.getLocalId());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C9314l.m40420a(this.mContext, C8915i.f29226bp, new TypeToken<HttpResult<ArrayList<MovBean>>>() { // from class: com.one.cucumber.main.TabClassifyFragment.5
        }.getType(), true, jSONObject, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<MovBean>>() { // from class: com.one.cucumber.main.TabClassifyFragment.4
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<MovBean>> httpResult) {
                m40805c(httpResult);
            }

            /* renamed from: c */
            private void m40805c(HttpResult<ArrayList<MovBean>> httpResult) {
                TabClassifyFragment.this.f30580r = httpResult.pageCount;
                TabClassifyFragment.this.f30569g.mo33363d();
                TabClassifyFragment.this.f30569g.mo33366c();
                if (i == TabClassifyFragment.this.f30580r) {
                    TabClassifyFragment.this.f30569g.mo33355f();
                }
                TabClassifyFragment.this.m40830c(httpResult.data);
                TabClassifyFragment.this.f30563I.showLoadSuccess();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                TabClassifyFragment.this.f30563I.showLoadFailed();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<MovBean>> httpResult) {
                m40805c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                TabClassifyFragment.this.f30563I.showNetError();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m40830c(ArrayList<MovBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            this.f30564J.showLoadSuccess();
            if (this.f30579q == 1) {
                this.f30565K = arrayList;
                this.f30567N.setNewData(this.f30565K);
                return;
            }
            this.f30567N.addData(arrayList);
        } else if (this.f30579q == 1) {
            this.f30564J.showEmpty();
            this.f30569g.mo33368b(false);
        }
    }

    @Override // com.one.cucumber.p276a.AbstractC8623b
    /* renamed from: a */
    public void mo37239a() {
        RecyclerView recyclerView = this.f30566M;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
    }
}
