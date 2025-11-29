package com.one.cucumber.main;

import android.os.Bundle;
import android.support.annotation.AbstractC0213ak;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CoordinatorLayout;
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
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.search.SearchActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10642au;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.component.VideoTagView;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.tomatolive.library.http.RequestParams;
import com.zhy.view.flowlayout.AbstractC17453b;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagFlowLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TabClassifyMoreFragment extends BaseFragment {

    /* renamed from: N */
    private static long f30606N = 0;

    /* renamed from: a */
    public static final long f30607a = 1000;

    /* renamed from: b */
    private static final String f30608b = "isClassify";

    /* renamed from: c */
    private static final String f30609c = "hideSearchBar";

    /* renamed from: d */
    private static final String f30610d = "moduleId";

    /* renamed from: e */
    private static final String f30611e = "classifyId";

    /* renamed from: A */
    private List<WrapClassifyBean> f30612A;

    /* renamed from: B */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> f30613B;

    /* renamed from: C */
    private List<WrapClassifyBean> f30614C;

    /* renamed from: D */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> f30615D;

    /* renamed from: E */
    private WrapClassifyBean f30616E;

    /* renamed from: F */
    private WrapClassifyBean f30617F;

    /* renamed from: G */
    private WrapClassifyBean f30618G;

    /* renamed from: H */
    private WrapClassifyBean f30619H;

    /* renamed from: I */
    private WrapClassifyBean f30620I;

    /* renamed from: J */
    private Gloading.Holder f30621J;

    /* renamed from: K */
    private Gloading.Holder f30622K;

    /* renamed from: M */
    private BaseRecyclerViewAdapter<MovBean> f30624M;

    /* renamed from: f */
    private LinearLayout f30625f;

    /* renamed from: g */
    private AbstractC11536j f30626g;

    /* renamed from: h */
    private RecyclerView f30627h;

    /* renamed from: i */
    private RecyclerView f30628i;

    /* renamed from: j */
    private RecyclerView f30629j;

    /* renamed from: k */
    private RecyclerView f30630k;

    /* renamed from: l */
    private RecyclerView f30631l;

    /* renamed from: m */
    private TextView f30632m;

    /* renamed from: n */
    private RecyclerView f30633n;

    /* renamed from: o */
    private AppBarLayout f30634o;

    /* renamed from: s */
    private int f30638s;

    /* renamed from: u */
    private List<WrapClassifyBean> f30640u;

    /* renamed from: v */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> f30641v;

    /* renamed from: w */
    private List<WrapClassifyBean> f30642w;

    /* renamed from: x */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> f30643x;

    /* renamed from: y */
    private List<WrapClassifyBean> f30644y;

    /* renamed from: z */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> f30645z;

    /* renamed from: p */
    private int f30635p = -1;

    /* renamed from: q */
    private int f30636q = -1;

    /* renamed from: r */
    private int f30637r = 1;

    /* renamed from: t */
    private boolean f30639t = false;

    /* renamed from: L */
    private boolean f30623L = true;

    /* renamed from: b */
    static /* synthetic */ int m40791b(TabClassifyMoreFragment tabClassifyMoreFragment) {
        int i = tabClassifyMoreFragment.f30637r;
        tabClassifyMoreFragment.f30637r = i + 1;
        return i;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_tab_more_classify;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.rl_top_search, C8607R.C8610id.tv_title);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f30625f = (LinearLayout) findViewById(C8607R.C8610id.ll_classify);
        this.f30626g = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f30627h = (RecyclerView) findViewById(C8607R.C8610id.rv_type);
        this.f30628i = (RecyclerView) findViewById(C8607R.C8610id.rv_channel);
        this.f30629j = (RecyclerView) findViewById(C8607R.C8610id.rv_local);
        this.f30630k = (RecyclerView) findViewById(C8607R.C8610id.rv_duration);
        this.f30631l = (RecyclerView) findViewById(C8607R.C8610id.rv_date);
        this.f30632m = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f30633n = (RecyclerView) findViewById(C8607R.C8610id.rv_more);
        this.f30634o = (AppBarLayout) findViewById(C8607R.C8610id.apl);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.rl_top_search) {
            SearchActivity.m38174a(getActivity());
        } else if (id == C8607R.C8610id.tv_title) {
            m40767j();
        }
    }

    /* renamed from: a */
    public static TabClassifyMoreFragment m40803a(int i) {
        TabClassifyMoreFragment tabClassifyMoreFragment = new TabClassifyMoreFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f30610d, i);
        tabClassifyMoreFragment.setArguments(bundle);
        return tabClassifyMoreFragment;
    }

    /* renamed from: a */
    public static TabClassifyMoreFragment m40802a(int i, int i2, boolean z) {
        TabClassifyMoreFragment tabClassifyMoreFragment = new TabClassifyMoreFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f30610d, i);
        bundle.putInt(f30611e, i2);
        bundle.putBoolean(f30608b, z);
        bundle.putBoolean(f30609c, true);
        tabClassifyMoreFragment.setArguments(bundle);
        return tabClassifyMoreFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m40773g();
        if (getArguments() != null) {
            this.f30635p = getArguments().getInt(f30610d, -1);
            this.f30636q = getArguments().getInt(f30611e, -1);
            this.f30623L = getArguments().getBoolean(f30608b, true);
            this.f30639t = getArguments().getBoolean(f30609c, false);
            if (!this.f30623L) {
                this.f30642w.get(0).setName(getString(C8607R.string.txt_classify_all_nav));
            }
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    @AbstractC0213ak(m72228b = 23)
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f30633n.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f30624M = new BaseRecyclerViewAdapter<MovBean>(this.mContext, C8607R.C8611layout.item_classify) { // from class: com.one.cucumber.main.TabClassifyMoreFragment.1
            @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
            /* renamed from: b */
            public void mo35595b(int i) {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, MovBean movBean) {
                super.convert(baseViewHolder, movBean);
                VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
                if (videoTagView != null) {
                    videoTagView.m34956a(movBean);
                }
                TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.mov_name);
                TextView textView2 = (TextView) baseViewHolder.getView(C8607R.C8610id.mov_play_times);
                TextView textView3 = (TextView) baseViewHolder.getView(C8607R.C8610id.tv_score);
                TagFlowLayout tagFlowLayout = (TagFlowLayout) baseViewHolder.getView(C8607R.C8610id.mov_label);
                ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.guess_pic);
                TextView textView4 = (TextView) baseViewHolder.getView(C8607R.C8610id.mov_num);
                baseViewHolder.addOnClickListener(C8607R.C8610id.guess_pic);
                baseViewHolder.addOnClickListener(C8607R.C8610id.mov_name);
                final TagFlowLayout tagFlowLayout2 = (TagFlowLayout) baseViewHolder.getView(C8607R.C8610id.mov_label);
                ArrayList arrayList = (ArrayList) C10642au.m36495a().m36494a(C10642au.C10643a.f36162b);
                int i = 0;
                if (arrayList == null || arrayList.size() <= 0) {
                    textView.setText(movBean.getMovName());
                    if (!movBean.getMovSnOri().isEmpty()) {
                        textView4.setText(movBean.getMovSnOri());
                    } else {
                        textView4.setText("");
                    }
                    textView2.setText(movBean.getPlayCntStr());
                    textView3.setText(movBean.getMins());
                    C8930b.m41333c(imageView, movBean.getCover());
                    final List<MovBean.RelTagNameBean> relTag = movBean.getRelTag();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < relTag.size()) {
                        arrayList2.add(relTag.get(i).getName());
                        i++;
                    }
                    tagFlowLayout.setAdapter(new AbstractC17453b<String>(arrayList2) { // from class: com.one.cucumber.main.TabClassifyMoreFragment.1.3

                        /* renamed from: a */
                        final LayoutInflater f30652a;

                        {
                            this.f30652a = LayoutInflater.from(TabClassifyMoreFragment.this.getActivity());
                        }

                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public View mo18231a(FlowLayout flowLayout, int i2, String str) {
                            TextView textView5 = (TextView) this.f30652a.inflate(C8607R.C8611layout.video_textview, (ViewGroup) tagFlowLayout2, false);
                            textView5.setText(str);
                            return textView5;
                        }
                    });
                    tagFlowLayout2.setOnTagClickListener(new TagFlowLayout.AbstractC17451b() { // from class: com.one.cucumber.main.TabClassifyMoreFragment.1.4
                        @Override // com.zhy.view.flowlayout.TagFlowLayout.AbstractC17451b
                        /* renamed from: a */
                        public boolean mo18236a(View view, int i2, FlowLayout flowLayout) {
                            C8932e.m41311a("首页", C9025c.C9089w.C9096g.f30034a, C9025c.C9089w.C9096g.f30036c);
                            ((MovBean.RelTagNameBean) relTag.get(i2)).getId();
                            SearchActivity.m38172a(C92141.this.mContext, ((MovBean.RelTagNameBean) relTag.get(i2)).getName());
                            return true;
                        }
                    });
                    return;
                }
                textView.setText(movBean.getMovName());
                textView4.setText(movBean.getMovSnOri());
                textView2.setText(movBean.getPlayCntStr());
                textView3.setText(movBean.getMins());
                C8930b.m41333c(imageView, movBean.getCover());
                final List<MovBean.RelTagNameBean> relTag2 = movBean.getRelTag();
                ArrayList arrayList3 = new ArrayList();
                while (i < relTag2.size()) {
                    arrayList3.add(relTag2.get(i).getName());
                    i++;
                }
                tagFlowLayout.setAdapter(new AbstractC17453b<String>(arrayList3) { // from class: com.one.cucumber.main.TabClassifyMoreFragment.1.1

                    /* renamed from: a */
                    final LayoutInflater f30647a;

                    {
                        this.f30647a = LayoutInflater.from(TabClassifyMoreFragment.this.getActivity());
                    }

                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public View mo18231a(FlowLayout flowLayout, int i2, String str) {
                        TextView textView5 = (TextView) this.f30647a.inflate(C8607R.C8611layout.video_textview, (ViewGroup) tagFlowLayout2, false);
                        textView5.setText(str);
                        return textView5;
                    }
                });
                tagFlowLayout2.setOnTagClickListener(new TagFlowLayout.AbstractC17451b() { // from class: com.one.cucumber.main.TabClassifyMoreFragment.1.2
                    @Override // com.zhy.view.flowlayout.TagFlowLayout.AbstractC17451b
                    /* renamed from: a */
                    public boolean mo18236a(View view, int i2, FlowLayout flowLayout) {
                        C8932e.m41311a("首页", C9025c.C9089w.C9096g.f30034a, C9025c.C9089w.C9096g.f30036c);
                        String name = ((MovBean.RelTagNameBean) relTag2.get(i2)).getName();
                        ((MovBean.RelTagNameBean) relTag2.get(i2)).getId();
                        SearchActivity.m38172a(C92141.this.mContext, name);
                        return true;
                    }
                });
            }

            @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
            /* renamed from: b */
            public void mo38185b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                super.mo38185b(baseQuickAdapter, view, i);
                int id = view.getId();
                if (id == C8607R.C8610id.guess_pic || id == C8607R.C8610id.mov_name) {
                    MovBean movBean = (MovBean) TabClassifyMoreFragment.this.f30624M.getData().get(i);
                    VideoPlayActivity.m37181a(this.mContext, movBean.getId(), movBean.getMovName(), movBean.getAddress());
                    C8932e.m41311a("首页", C9025c.C9089w.C9096g.f30034a, C9025c.C9089w.C9096g.f30035b, movBean.getId() + C10724x.m35987d(movBean.getMovName()));
                }
            }
        };
        this.f30633n.setAdapter(this.f30624M);
        if (!this.f30639t) {
            this.f30642w.get(0).setName(getString(C8607R.string.txt_classify_all_channel));
        }
        this.f30626g.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.main.TabClassifyMoreFragment.8
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                TabClassifyMoreFragment.m40791b(TabClassifyMoreFragment.this);
                TabClassifyMoreFragment tabClassifyMoreFragment = TabClassifyMoreFragment.this;
                tabClassifyMoreFragment.m40792b(tabClassifyMoreFragment.f30637r);
            }
        });
        this.f30626g.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.main.TabClassifyMoreFragment.9
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(AbstractC11536j jVar) {
                TabClassifyMoreFragment.this.f30637r = 1;
                TabClassifyMoreFragment.this.f30626g.mo33328t(true);
                TabClassifyMoreFragment tabClassifyMoreFragment = TabClassifyMoreFragment.this;
                tabClassifyMoreFragment.m40792b(tabClassifyMoreFragment.f30637r);
            }
        });
        m40775f();
        this.f30622K = Gloading.getDefault().wrap(this.f30633n).withRetry(new Runnable() { // from class: com.one.cucumber.main.TabClassifyMoreFragment.10
            @Override // java.lang.Runnable
            public void run() {
                TabClassifyMoreFragment.this.f30637r = 1;
                TabClassifyMoreFragment tabClassifyMoreFragment = TabClassifyMoreFragment.this;
                tabClassifyMoreFragment.m40792b(tabClassifyMoreFragment.f30637r);
            }
        });
        this.f30621J = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.main.TabClassifyMoreFragment.11
            @Override // java.lang.Runnable
            public void run() {
                TabClassifyMoreFragment.this.m40778e();
            }
        });
        this.f30621J.showLoading();
        m40778e();
        return this.f30621J.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m40778e() {
        m40771h();
        m40786c();
    }

    /* renamed from: f */
    private void m40775f() {
        this.f30641v = m40794a(this.f30640u);
        this.f30643x = m40794a(this.f30642w);
        this.f30645z = m40794a(this.f30644y);
        this.f30613B = m40794a(this.f30612A);
        this.f30615D = m40794a(this.f30614C);
        m40800a(this.f30641v, this.f30640u);
        m40800a(this.f30643x, this.f30642w);
        m40800a(this.f30645z, this.f30644y);
        m40800a(this.f30613B, this.f30612A);
        m40800a(this.f30615D, this.f30614C);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(0);
        this.f30627h.setLayoutManager(linearLayoutManager);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(getActivity());
        linearLayoutManager2.setOrientation(0);
        this.f30628i.setLayoutManager(linearLayoutManager2);
        LinearLayoutManager linearLayoutManager3 = new LinearLayoutManager(getActivity());
        linearLayoutManager3.setOrientation(0);
        this.f30629j.setLayoutManager(linearLayoutManager3);
        LinearLayoutManager linearLayoutManager4 = new LinearLayoutManager(getActivity());
        linearLayoutManager4.setOrientation(0);
        this.f30630k.setLayoutManager(linearLayoutManager4);
        LinearLayoutManager linearLayoutManager5 = new LinearLayoutManager(getActivity());
        linearLayoutManager5.setOrientation(0);
        this.f30631l.setLayoutManager(linearLayoutManager5);
        this.f30627h.setAdapter(this.f30641v);
        this.f30628i.setAdapter(this.f30643x);
        this.f30629j.setAdapter(this.f30645z);
        this.f30630k.setAdapter(this.f30613B);
        this.f30631l.setAdapter(this.f30615D);
    }

    /* renamed from: g */
    private void m40773g() {
        this.f30640u = new ArrayList();
        this.f30642w = new ArrayList();
        this.f30644y = new ArrayList();
        this.f30612A = new ArrayList();
        this.f30614C = new ArrayList();
        WrapClassifyBean wrapClassifyBean = new WrapClassifyBean();
        wrapClassifyBean.setName(getString(C8607R.string.txt_classify_type_most_new));
        wrapClassifyBean.setLocalId(2);
        wrapClassifyBean.setSelected(true);
        this.f30616E = wrapClassifyBean;
        this.f30640u.add(wrapClassifyBean);
        WrapClassifyBean wrapClassifyBean2 = new WrapClassifyBean();
        wrapClassifyBean2.setName(getString(C8607R.string.txt_classify_type_most_watch));
        wrapClassifyBean2.setLocalId(1);
        this.f30640u.add(wrapClassifyBean2);
        WrapClassifyBean wrapClassifyBean3 = new WrapClassifyBean();
        wrapClassifyBean3.setName(getString(C8607R.string.txt_classify_type_most_like));
        wrapClassifyBean3.setLocalId(3);
        this.f30640u.add(wrapClassifyBean3);
        WrapClassifyBean wrapClassifyBean4 = new WrapClassifyBean();
        wrapClassifyBean4.setName(getString(C8607R.string.txt_classify_time_all));
        wrapClassifyBean4.setLocalId(-1);
        wrapClassifyBean4.setSelected(true);
        this.f30619H = wrapClassifyBean4;
        this.f30612A.add(wrapClassifyBean4);
        WrapClassifyBean wrapClassifyBean5 = new WrapClassifyBean();
        wrapClassifyBean5.setName(getString(C8607R.string.txt_classify_time_0_30));
        wrapClassifyBean5.setStartMin(0);
        wrapClassifyBean5.setEndMin(30);
        this.f30612A.add(wrapClassifyBean5);
        WrapClassifyBean wrapClassifyBean6 = new WrapClassifyBean();
        wrapClassifyBean6.setName(getString(C8607R.string.txt_classify_time_30_60));
        wrapClassifyBean6.setStartMin(30);
        wrapClassifyBean6.setEndMin(60);
        this.f30612A.add(wrapClassifyBean6);
        WrapClassifyBean wrapClassifyBean7 = new WrapClassifyBean();
        wrapClassifyBean7.setName(getString(C8607R.string.txt_classify_time_60_120));
        wrapClassifyBean7.setStartMin(60);
        wrapClassifyBean7.setEndMin(120);
        this.f30612A.add(wrapClassifyBean7);
        WrapClassifyBean wrapClassifyBean8 = new WrapClassifyBean();
        wrapClassifyBean8.setName(getString(C8607R.string.txt_classify_time_120));
        wrapClassifyBean8.setStartMin(120);
        this.f30612A.add(wrapClassifyBean8);
        WrapClassifyBean wrapClassifyBean9 = new WrapClassifyBean();
        wrapClassifyBean9.setName(getString(C8607R.string.txt_classify_date_all));
        wrapClassifyBean9.setLocalId(-1);
        wrapClassifyBean9.setSelected(true);
        this.f30620I = wrapClassifyBean9;
        this.f30614C.add(wrapClassifyBean9);
        WrapClassifyBean wrapClassifyBean10 = new WrapClassifyBean();
        wrapClassifyBean10.setName(getString(C8607R.string.txt_classify_date_one_day));
        wrapClassifyBean10.setDayFrom(1);
        this.f30614C.add(wrapClassifyBean10);
        WrapClassifyBean wrapClassifyBean11 = new WrapClassifyBean();
        wrapClassifyBean11.setName(getString(C8607R.string.txt_classify_date_one_week));
        wrapClassifyBean11.setDayFrom(7);
        this.f30614C.add(wrapClassifyBean11);
        WrapClassifyBean wrapClassifyBean12 = new WrapClassifyBean();
        wrapClassifyBean12.setName(getString(C8607R.string.txt_classify_date_two_week));
        wrapClassifyBean12.setDayFrom(14);
        this.f30614C.add(wrapClassifyBean12);
        WrapClassifyBean wrapClassifyBean13 = new WrapClassifyBean();
        wrapClassifyBean13.setName(getString(C8607R.string.txt_classify_date_one_month));
        wrapClassifyBean13.setDayFrom(30);
        this.f30614C.add(wrapClassifyBean13);
        WrapClassifyBean wrapClassifyBean14 = new WrapClassifyBean();
        wrapClassifyBean14.setName(getString(C8607R.string.txt_classify_date_one_year));
        wrapClassifyBean14.setDayFrom(365);
        this.f30614C.add(wrapClassifyBean14);
        WrapClassifyBean wrapClassifyBean15 = new WrapClassifyBean();
        wrapClassifyBean15.setName(getString(C8607R.string.txt_classify_all_classify));
        wrapClassifyBean15.setLocalId(-1);
        wrapClassifyBean15.setSelected(true);
        this.f30617F = wrapClassifyBean15;
        this.f30642w.add(wrapClassifyBean15);
        WrapClassifyBean wrapClassifyBean16 = new WrapClassifyBean();
        wrapClassifyBean16.setName(getString(C8607R.string.txt_classify_all_locate));
        wrapClassifyBean16.setLocalId(-1);
        wrapClassifyBean16.setSelected(true);
        this.f30618G = wrapClassifyBean16;
        this.f30644y.add(wrapClassifyBean16);
    }

    /* renamed from: a */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> m40794a(List<WrapClassifyBean> list) {
        return new BaseQuickAdapter<WrapClassifyBean, BaseViewHolder>(C8607R.C8611layout.item_classify_select, list) { // from class: com.one.cucumber.main.TabClassifyMoreFragment.12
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
    private void m40800a(BaseQuickAdapter baseQuickAdapter, final List<WrapClassifyBean> list) {
        baseQuickAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.main.TabClassifyMoreFragment.13
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter2, View view, int i) {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - TabClassifyMoreFragment.f30606N > 1000) {
                    long unused = TabClassifyMoreFragment.f30606N = currentTimeMillis;
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        ((WrapClassifyBean) list.get(i2)).setSelected(false);
                    }
                    WrapClassifyBean wrapClassifyBean = (WrapClassifyBean) list.get(i);
                    wrapClassifyBean.setSelected(true);
                    if (baseQuickAdapter2 == TabClassifyMoreFragment.this.f30641v) {
                        TabClassifyMoreFragment.this.f30616E = wrapClassifyBean;
                        C8932e.m41311a("首页", C9025c.C9089w.C9096g.f30034a, C9025c.C9089w.C9096g.f30037d, TabClassifyMoreFragment.this.f30616E.getName());
                    } else if (baseQuickAdapter2 == TabClassifyMoreFragment.this.f30643x) {
                        TabClassifyMoreFragment.this.f30617F = wrapClassifyBean;
                        C8932e.m41311a("首页", C9025c.C9089w.C9096g.f30034a, C9025c.C9089w.C9096g.f30038e, TabClassifyMoreFragment.this.f30617F.getName());
                    } else if (baseQuickAdapter2 == TabClassifyMoreFragment.this.f30645z) {
                        TabClassifyMoreFragment.this.f30618G = wrapClassifyBean;
                        C8932e.m41311a("首页", C9025c.C9089w.C9096g.f30034a, C9025c.C9089w.C9096g.f30039f, TabClassifyMoreFragment.this.f30618G.getName());
                    } else if (baseQuickAdapter2 == TabClassifyMoreFragment.this.f30613B) {
                        C8932e.m41311a("首页", C9025c.C9089w.C9096g.f30034a, C9025c.C9089w.C9096g.f30040g, TabClassifyMoreFragment.this.f30619H.getName());
                        TabClassifyMoreFragment.this.f30619H = wrapClassifyBean;
                    } else if (baseQuickAdapter2 == TabClassifyMoreFragment.this.f30615D) {
                        TabClassifyMoreFragment.this.f30620I = wrapClassifyBean;
                        C8932e.m41311a("首页", C9025c.C9089w.C9096g.f30034a, C9025c.C9089w.C9096g.f30041h, TabClassifyMoreFragment.this.f30620I.getName());
                    }
                    TabClassifyMoreFragment.this.f30622K.showLoading();
                    TabClassifyMoreFragment.this.f30633n.getLayoutParams().height = 200;
                    TabClassifyMoreFragment.this.f30637r = 1;
                    TabClassifyMoreFragment tabClassifyMoreFragment = TabClassifyMoreFragment.this;
                    tabClassifyMoreFragment.m40792b(tabClassifyMoreFragment.f30637r);
                    baseQuickAdapter2.notifyDataSetChanged();
                }
            }
        });
    }

    /* renamed from: h */
    private void m40771h() {
        if (this.f30623L) {
            m40793b();
        } else {
            m40804a();
        }
    }

    /* renamed from: a */
    public void m40804a() {
        HashMap hashMap = new HashMap();
        hashMap.put(f30610d, Integer.valueOf(this.f30635p));
        C9314l.m40427a(this.mContext, C8915i.f29230bt, new TypeToken<HttpResult<ArrayList<ClassifyBean>>>() { // from class: com.one.cucumber.main.TabClassifyMoreFragment.15
        }.getType(), hashMap, new C9314l.AbstractC9318a<ArrayList<ClassifyBean>>() { // from class: com.one.cucumber.main.TabClassifyMoreFragment.14
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<ClassifyBean>> httpResult) {
                m40750c(httpResult);
            }

            /* renamed from: c */
            private void m40750c(HttpResult<ArrayList<ClassifyBean>> httpResult) {
                ArrayList<ClassifyBean> arrayList = httpResult.data;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    ClassifyBean classifyBean = arrayList.get(i);
                    WrapClassifyBean wrapClassifyBean = new WrapClassifyBean();
                    wrapClassifyBean.setName(classifyBean.getNavName());
                    wrapClassifyBean.setLocalId(classifyBean.getNavId());
                    arrayList2.add(wrapClassifyBean);
                }
                TabClassifyMoreFragment.this.m40795a((ArrayList<WrapClassifyBean>) arrayList2);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<ClassifyBean>> httpResult) {
                m40750c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                TabClassifyMoreFragment.this.f30621J.showNetError();
            }
        });
    }

    /* renamed from: b */
    public void m40793b() {
        HashMap hashMap = new HashMap();
        hashMap.put(f30610d, Integer.valueOf(this.f30635p));
        C9314l.m40427a(this.mContext, C8915i.f29229bs, new TypeToken<HttpResult<ArrayList<ClassifyBean>>>() { // from class: com.one.cucumber.main.TabClassifyMoreFragment.3
        }.getType(), hashMap, new C9314l.AbstractC9318a<ArrayList<ClassifyBean>>() { // from class: com.one.cucumber.main.TabClassifyMoreFragment.2
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<ClassifyBean>> httpResult) {
                m40749c(httpResult);
            }

            /* renamed from: c */
            private void m40749c(HttpResult<ArrayList<ClassifyBean>> httpResult) {
                ArrayList<ClassifyBean> arrayList = httpResult.data;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    ClassifyBean classifyBean = arrayList.get(i);
                    if (classifyBean != null) {
                        WrapClassifyBean wrapClassifyBean = new WrapClassifyBean();
                        wrapClassifyBean.setName(classifyBean.getClsName());
                        wrapClassifyBean.setLocalId(classifyBean.getId());
                        arrayList2.add(wrapClassifyBean);
                    }
                }
                TabClassifyMoreFragment.this.m40795a((ArrayList<WrapClassifyBean>) arrayList2);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<ClassifyBean>> httpResult) {
                m40749c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                TabClassifyMoreFragment.this.f30621J.showNetError();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m40795a(ArrayList<WrapClassifyBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            this.f30642w.addAll(arrayList);
            m40769i();
            this.f30643x.setNewData(this.f30642w);
            m40792b(this.f30637r);
        }
    }

    /* renamed from: i */
    private void m40769i() {
        int i = this.f30636q;
        if (i != -1) {
            if (i == 0) {
                WrapClassifyBean wrapClassifyBean = this.f30642w.get(1);
                wrapClassifyBean.setSelected(true);
                this.f30617F = wrapClassifyBean;
                this.f30642w.get(0).setSelected(false);
                return;
            }
            for (int i2 = 0; i2 < this.f30642w.size(); i2++) {
                WrapClassifyBean wrapClassifyBean2 = this.f30642w.get(i2);
                if (wrapClassifyBean2.getLocalId() == this.f30636q) {
                    wrapClassifyBean2.setSelected(true);
                    this.f30617F = wrapClassifyBean2;
                } else {
                    wrapClassifyBean2.setSelected(false);
                }
            }
        }
    }

    /* renamed from: c */
    public void m40786c() {
        C9314l.m40428a(this.mContext, C8915i.f29232bv, new TypeToken<HttpResult<ArrayList<LocalBean>>>() { // from class: com.one.cucumber.main.TabClassifyMoreFragment.5
        }.getType(), new C9314l.AbstractC9318a<ArrayList<LocalBean>>() { // from class: com.one.cucumber.main.TabClassifyMoreFragment.4
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<LocalBean>> httpResult) {
                m40748c(httpResult);
            }

            /* renamed from: c */
            private void m40748c(HttpResult<ArrayList<LocalBean>> httpResult) {
                ArrayList<LocalBean> arrayList = httpResult.data;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    LocalBean localBean = arrayList.get(i);
                    WrapClassifyBean wrapClassifyBean = new WrapClassifyBean();
                    wrapClassifyBean.setName(localBean.getLocalName());
                    wrapClassifyBean.setLocalId(localBean.getId());
                    arrayList2.add(wrapClassifyBean);
                }
                TabClassifyMoreFragment.this.m40787b(arrayList2);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<LocalBean>> httpResult) {
                m40748c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                TabClassifyMoreFragment.this.f30621J.showNetError();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m40787b(ArrayList<WrapClassifyBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            this.f30644y.addAll(arrayList);
            this.f30645z.setNewData(this.f30644y);
        }
    }

    /* renamed from: j */
    private void m40767j() {
        RecyclerView recyclerView = this.f30633n;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
        CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0393e) this.f30634o.getLayoutParams()).m71427b();
        if (b instanceof AppBarLayout.Behavior) {
            AppBarLayout.Behavior behavior = (AppBarLayout.Behavior) b;
            if (behavior.mo71281d() != 0) {
                behavior.mo71284b(0);
                this.f30634o.setExpanded(true, true);
            }
        }
    }

    /* renamed from: b */
    public void m40792b(final int i) {
        int i2 = 1;
        this.f30626g.mo33368b(true);
        this.f30626g.mo33328t(false);
        TextView textView = this.f30632m;
        textView.setText(this.f30616E.getName() + " · " + this.f30617F.getName() + " · " + this.f30618G.getName() + " · " + this.f30619H.getName() + " · " + this.f30620I.getName());
        this.f30626g.mo33368b(true);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ShortVideoSecondLevelActivity.f35061e, i);
            jSONObject.put(RequestParams.PAGE_SIZE, 10);
            if (!this.f30623L) {
                i2 = 2;
            }
            jSONObject.put("selectionType", i2);
            jSONObject.put(f30610d, this.f30635p);
            if (this.f30616E.getLocalId() != -1) {
                jSONObject.put("filter", this.f30616E.getLocalId());
            }
            if (this.f30619H.getLocalId() != -1) {
                jSONObject.put("startMin", this.f30619H.getStartMin());
                if (this.f30619H.getEndMin() > 0) {
                    jSONObject.put("endMin", this.f30619H.getEndMin());
                }
            }
            if (this.f30620I.getLocalId() != -1) {
                jSONObject.put("dayFrom", this.f30620I.getDayFrom());
            }
            if (this.f30618G.getLocalId() != -1) {
                jSONObject.put("localId", this.f30618G.getLocalId());
            }
            if (this.f30617F.getLocalId() != -1) {
                jSONObject.put(NavActivity.f31012a, this.f30617F.getLocalId());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C9314l.m40420a(this.mContext, C8915i.f29226bp, new TypeToken<HttpResult<ArrayList<MovBean>>>() { // from class: com.one.cucumber.main.TabClassifyMoreFragment.7
        }.getType(), true, jSONObject, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<MovBean>>() { // from class: com.one.cucumber.main.TabClassifyMoreFragment.6
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<MovBean>> httpResult) {
                m40747c(httpResult);
            }

            /* renamed from: c */
            private void m40747c(HttpResult<ArrayList<MovBean>> httpResult) {
                TabClassifyMoreFragment.this.f30638s = httpResult.pageCount;
                TabClassifyMoreFragment.this.f30626g.mo33363d();
                TabClassifyMoreFragment.this.f30626g.mo33366c();
                if (i == TabClassifyMoreFragment.this.f30638s) {
                    TabClassifyMoreFragment.this.f30626g.mo33355f();
                    TabClassifyMoreFragment.this.f30626g.mo33328t(true);
                }
                TabClassifyMoreFragment.this.f30621J.showLoadSuccess();
                TabClassifyMoreFragment.this.m40782c(httpResult.data);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                TabClassifyMoreFragment.this.f30621J.showLoadFailed();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<MovBean>> httpResult) {
                m40747c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                TabClassifyMoreFragment.this.f30621J.showNetError();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m40782c(ArrayList<MovBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            this.f30633n.getLayoutParams().height = -1;
            if (this.f30637r == 1) {
                this.f30624M.getData().clear();
            }
            this.f30624M.addData(arrayList);
            this.f30622K.showLoadSuccess();
        } else if (this.f30637r == 1) {
            this.f30622K.showEmpty();
            this.f30633n.getLayoutParams().height = 200;
            this.f30626g.mo33328t(false);
            this.f30626g.mo33368b(false);
        }
    }
}
