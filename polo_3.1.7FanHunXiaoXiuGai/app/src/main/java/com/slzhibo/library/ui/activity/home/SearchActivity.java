package com.slzhibo.library.ui.activity.home;

import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.content.ContextCompat;
import android.support.p001v4.view.ViewPager;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.KeywordEvent;
import com.slzhibo.library.model.event.SearchEvent;
import com.slzhibo.library.model.p017db.SearchKeywordEntity;
import com.slzhibo.library.ui.adapter.HomeLiveAdapter;
import com.slzhibo.library.ui.adapter.MenuTabAdapter;
import com.slzhibo.library.ui.adapter.SearchKeywordAdapter;
import com.slzhibo.library.ui.fragment.SearchAllFragment;
import com.slzhibo.library.ui.fragment.SearchAnchorFragment;
import com.slzhibo.library.ui.fragment.SearchLiveFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.divider.RVDividerLive;
import com.slzhibo.library.ui.view.headview.SearchHistoryHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.slzhibo.library.ui.view.widget.tagview.TagView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p067e.blankj.utilcode.util.ConvertUtils;
import p067e.slzhibo.library.ui.p317a.p318a.View$OnClickListenerC4883z;
import p067e.slzhibo.library.ui.presenter.SearchPresenter;
import p067e.slzhibo.library.ui.view.iview.ISearchView;
import p067e.slzhibo.library.ui.view.widget.magicindicator.C5903c;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.C5907b;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import p067e.slzhibo.library.utils.DBUtils;
import p067e.slzhibo.library.utils.EmojiFilter;
import p067e.slzhibo.library.utils.SoftKeyboardUtils;
import org1.greenrobot.eventbus.EventBus;

/* renamed from: com.slzhibo.library.ui.activity.home.SearchActivity */
/* loaded from: classes2.dex */
public class SearchActivity extends BaseActivity<SearchPresenter> implements ISearchView, SearchAllFragment.AbstractC2280a {

    /* renamed from: A */
    public boolean f4736A;

    /* renamed from: n */
    public RecyclerView f4737n;

    /* renamed from: o */
    public RecyclerView f4738o;

    /* renamed from: p */
    public LinearLayout f4739p;

    /* renamed from: q */
    public ViewPager f4740q;

    /* renamed from: r */
    public EditText f4741r;

    /* renamed from: s */
    public FrameLayout f4742s;

    /* renamed from: t */
    public MagicIndicator f4743t;

    /* renamed from: u */
    public List<BaseFragment> f4744u;

    /* renamed from: v */
    public HomeLiveAdapter f4745v;

    /* renamed from: w */
    public SearchHistoryHeadView f4746w;

    /* renamed from: x */
    public SearchKeywordAdapter f4747x;

    /* renamed from: y */
    public boolean f4748y;

    /* renamed from: z */
    public boolean f4749z;

    /* renamed from: com.slzhibo.library.ui.activity.home.SearchActivity$a */
    /* loaded from: classes2.dex */
    public class C1994a implements TagView.AbstractC3066c {
        public C1994a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.tagview.TagView.AbstractC3066c
        /* renamed from: a */
        public void mo13229a(int i) {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.tagview.TagView.AbstractC3066c
        /* renamed from: a */
        public void mo13228a(int i, String str) {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.tagview.TagView.AbstractC3066c
        /* renamed from: b */
        public void mo13227b(int i, String str) {
            SearchActivity.this.f4748y = true;
            SearchActivity.this.f4749z = true;
            SearchActivity.this.f4736A = false;
            SearchActivity.this.m18270k(str);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.tagview.TagView.AbstractC3066c
        /* renamed from: c */
        public void mo13226c(int i, String str) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.SearchActivity$b */
    /* loaded from: classes2.dex */
    public class C1995b implements TagView.AbstractC3066c {
        public C1995b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.tagview.TagView.AbstractC3066c
        /* renamed from: a */
        public void mo13229a(int i) {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.tagview.TagView.AbstractC3066c
        /* renamed from: a */
        public void mo13228a(int i, String str) {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.tagview.TagView.AbstractC3066c
        /* renamed from: b */
        public void mo13227b(int i, String str) {
            SearchActivity.this.f4748y = true;
            SearchActivity.this.f4736A = true;
            SearchActivity.this.f4749z = false;
            SearchActivity.this.m18270k(str);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.tagview.TagView.AbstractC3066c
        /* renamed from: c */
        public void mo13226c(int i, String str) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.SearchActivity$c */
    /* loaded from: classes2.dex */
    public class C1996c extends CommonNavigatorAdapter {

        /* renamed from: b */
        public final /* synthetic */ List f4752b;

        /* renamed from: c */
        public final /* synthetic */ List f4753c;

        /* renamed from: d */
        public final /* synthetic */ ViewPager f4754d;

        public C1996c(SearchActivity searchActivity, List list, List list2, ViewPager viewPager) {
            this.f4752b = list;
            this.f4753c = list2;
            this.f4754d = viewPager;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo2074a() {
            List list = this.f4752b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo2072a(Context context, final int i) {
            SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
            simplePagerTitleView.setText((CharSequence) this.f4753c.get(i));
            simplePagerTitleView.setTextSize(18.0f);
            simplePagerTitleView.setNormalColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_color));
            simplePagerTitleView.setSelectedColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_select_color));
            final ViewPager viewPager = this.f4754d;
            simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewPager.this.setCurrentItem(i);
                }
            });
            return simplePagerTitleView;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo2073a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(context, R$color.fq_tab_menu_text_select_color)));
            linePagerIndicator.setLineHeight(ConvertUtils.m10356a(2.0f));
            linePagerIndicator.setRoundRadius(C5907b.m2075a(context, 3.0d));
            linePagerIndicator.setLineWidth(ConvertUtils.m10356a(18.0f));
            linePagerIndicator.setMode(2);
            return linePagerIndicator;
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_search;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.a.c0
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                SearchActivity.this.m18268l0();
            }
        });
        findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchActivity.this.m18284a(view);
            }
        });
        this.f4746w.setOnTagClickListener(new C1994a(), new C1995b());
        this.f4746w.findViewById(R$id.tv_clear).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchActivity.this.m18279b(view);
            }
        });
        this.f4741r.setOnClickListener(View$OnClickListenerC4883z.f17700b);
        this.f4741r.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: e.t.a.h.a.a.d0
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return SearchActivity.this.m18283a(textView, i, keyEvent);
            }
        });
        this.f4747x.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.a.a0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SearchActivity.this.m18280a(baseQuickAdapter, view, i);
            }
        });
        this.f4745v.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.a.y
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SearchActivity.this.m18277b(baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.p018ui.fragment.SearchAllFragment.AbstractC2280a
    /* renamed from: e */
    public void mo16671e(int i) {
        if (i >= 0) {
            this.f4740q.setCurrentItem(i);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISearchView
    /* renamed from: h */
    public void mo2965h(List<LabelEntity> list) {
        this.f4746w.m14469b(list);
    }

    /* renamed from: h0 */
    public final void m18274h0() {
        ((DefaultItemAnimator) this.f4737n.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f4746w = new SearchHistoryHeadView(this.f4601c);
        this.f4745v = new HomeLiveAdapter(R$layout.fq_item_list_live_view_new);
        this.f4737n.setLayoutManager(new GridLayoutManager(this.f4601c, 2));
        this.f4737n.setHasFixedSize(true);
        this.f4737n.addItemDecoration(new RVDividerLive(this.f4601c, R$color.fq_colorWhite, true, false));
        this.f4737n.setAdapter(this.f4745v);
        this.f4745v.bindToRecyclerView(this.f4737n);
        this.f4745v.addHeaderView(this.f4746w);
        this.f4746w.m14470a(DBUtils.m1560a(SearchKeywordEntity.class, "insertTime desc"));
    }

    /* renamed from: i0 */
    public final void m18273i0() {
        this.f4744u = new ArrayList();
        this.f4744u.add(SearchAllFragment.newInstance());
        this.f4744u.add(SearchAnchorFragment.newInstance());
        this.f4744u.add(SearchLiveFragment.newInstance());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setTitle(getString(R$string.fq_hit_home_search));
        this.f4737n = (RecyclerView) findViewById(R$id.recycler_view);
        this.f4738o = (RecyclerView) findViewById(R$id.recycler_view_keyword);
        this.f4739p = (LinearLayout) findViewById(R$id.ll_view_pager);
        this.f4743t = (MagicIndicator) findViewById(R$id.magic_indicator);
        this.f4740q = (ViewPager) findViewById(R$id.view_pager);
        this.f4741r = (EditText) findViewById(R$id.et_search);
        this.f4742s = (FrameLayout) findViewById(R$id.fl_keyword_bg);
        m18271j0();
        m18274h0();
        ((SearchPresenter) this.f4602d).m3924a(this.f4604f);
        ((SearchPresenter) this.f4602d).m3920i();
        m18269k0();
    }

    /* renamed from: j */
    public final void m18272j(String str) {
        if (this.f4744u == null) {
            m18273i0();
            m18285a(this.f4601c, getSupportFragmentManager(), this.f4743t, this.f4740q, this.f4744u, Arrays.asList(this.f4601c.getResources().getStringArray(R$array.fq_search_tab_menu)), 0);
        }
        int i = 4;
        this.f4742s.setVisibility(4);
        this.f4739p.setVisibility(TextUtils.isEmpty(str) ? 4 : 0);
        RecyclerView recyclerView = this.f4737n;
        if (TextUtils.isEmpty(str)) {
            i = 0;
        }
        recyclerView.setVisibility(i);
        EventBus.m309d().m312b(new SearchEvent(str, this.f4749z, this.f4736A));
    }

    /* renamed from: j0 */
    public final void m18271j0() {
        this.f4738o.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f4738o.addItemDecoration(new RVDividerLinear(this.f4601c, R$color.fq_view_divider_color));
        this.f4747x = new SearchKeywordAdapter(R$layout.fq_item_list_search_keyword);
        this.f4738o.setAdapter(this.f4747x);
        this.f4747x.bindToRecyclerView(this.f4738o);
    }

    /* renamed from: k */
    public final void m18270k(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f4741r.setText(str);
            this.f4741r.setSelection(str.length());
            DBUtils.m1518j(str);
            m18272j(str);
        }
    }

    /* renamed from: k0 */
    public final void m18269k0() {
    }

    /* renamed from: l0 */
    public /* synthetic */ void m18268l0() {
        ((SearchPresenter) this.f4602d).m3924a(this.f4604f);
        ((SearchPresenter) this.f4602d).m3920i();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof KeywordEvent) {
            this.f4746w.m14470a(DBUtils.m1560a(SearchKeywordEntity.class, "insertTime desc"));
        }
    }

    @Override // p067e.p304t.p305a.p311e.BaseView
    public void onResultError(int i) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISearchView
    /* renamed from: q */
    public void mo2964q(List<LiveEntity> list) {
        this.f4745v.setNewData(list);
    }

    /* renamed from: b */
    public /* synthetic */ void m18279b(View view) {
        DBUtils.m1562a(SearchKeywordEntity.class);
        this.f4746w.m14470a(new ArrayList());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public SearchPresenter mo17085z() {
        return new SearchPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m18284a(View view) {
        SoftKeyboardUtils.m1634a(this.f4600b);
        onBackPressed();
    }

    /* renamed from: b */
    public /* synthetic */ void m18277b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (liveEntity != null) {
            SoftKeyboardUtils.m1634a(this.f4600b);
            AppUtils.startSLLiveActivity(this.f4601c, liveEntity, "2", getString(R$string.fq_live_enter_source_search));
        }
    }

    /* renamed from: a */
    public /* synthetic */ boolean m18283a(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 3) {
            String trim = this.f4741r.getText().toString().trim();
            if (EmojiFilter.m1470a(trim)) {
                m18393j(R$string.fq_no_emoji_search);
                return true;
            } else if (TextUtils.isEmpty(trim)) {
                m18393j(R$string.fq_text_search_content);
                return false;
            } else {
                SoftKeyboardUtils.m1634a(this.f4600b);
                DBUtils.m1518j(trim);
                this.f4736A = false;
                this.f4749z = false;
                m18272j(trim);
            }
        }
        return true;
    }

    /* renamed from: a */
    public /* synthetic */ void m18280a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LabelEntity item = this.f4747x.getItem(i);
        if (item != null && !TextUtils.isEmpty(item.keyword)) {
            this.f4736A = false;
            this.f4749z = false;
            m18272j(item.keyword);
        }
    }

    /* renamed from: a */
    public final void m18285a(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, ViewPager viewPager, List<BaseFragment> list, List<String> list2, int i) {
        magicIndicator.setBackgroundColor(ContextCompat.getColor(context, R$color.fq_colorWhite));
        viewPager.setAdapter(new MenuTabAdapter(list, list2, fragmentManager));
        CommonNavigator commonNavigator = new CommonNavigator(context);
        commonNavigator.setAdapter(new C1996c(this, list, list2, viewPager));
        magicIndicator.setNavigator(commonNavigator);
        C5903c.m2079a(magicIndicator, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i);
    }
}
