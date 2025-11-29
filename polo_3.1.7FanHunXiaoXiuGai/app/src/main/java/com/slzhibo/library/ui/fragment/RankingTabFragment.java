package com.slzhibo.library.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.support.p001v4.view.ViewPager;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.ClipPagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;
import p067e.blankj.utilcode.util.ConvertUtils;
import p067e.slzhibo.library.ui.presenter.RankingTabPresenter;
import p067e.slzhibo.library.ui.view.iview.IRankingTabView;
import p067e.slzhibo.library.ui.view.widget.magicindicator.C5903c;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;

/* renamed from: com.slzhibo.library.ui.fragment.RankingTabFragment */
/* loaded from: classes2.dex */
public class RankingTabFragment extends BaseFragment<RankingTabPresenter> implements IRankingTabView {

    /* renamed from: b */
    public MagicIndicator f5818b;

    /* renamed from: c */
    public ViewPager f5819c;

    /* renamed from: d */
    public CommonNavigator f5820d;

    /* renamed from: e */
    public List<BaseFragment> f5821e = new ArrayList();

    /* renamed from: f */
    public List<LabelEntity> f5822f = new ArrayList();

    /* renamed from: g */
    public CommonNavigatorAdapter f5823g;

    /* renamed from: h */
    public HomeMenuTagAdapter f5824h;

    /* renamed from: i */
    public int f5825i;

    /* renamed from: com.slzhibo.library.ui.fragment.RankingTabFragment$a */
    /* loaded from: classes2.dex */
    public class C2273a implements StateView.AbstractC2856e {
        public C2273a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
        /* renamed from: a */
        public void mo3390a() {
            ((RankingTabPresenter) RankingTabFragment.this.mPresenter).m3531a(RankingTabFragment.this.mStateView);
        }
    }

    /* renamed from: com.slzhibo.library.ui.fragment.RankingTabFragment$b */
    /* loaded from: classes2.dex */
    public class C2274b extends CommonNavigatorAdapter {
        public C2274b() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo2074a() {
            if (RankingTabFragment.this.f5821e == null) {
                return 0;
            }
            return RankingTabFragment.this.f5821e.size();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo2072a(Context context, final int i) {
            ClipPagerTitleView clipPagerTitleView = new ClipPagerTitleView(context);
            int a = ConvertUtils.m10356a(27.0f);
            clipPagerTitleView.setPadding(a, 0, a, 0);
            clipPagerTitleView.setText(((LabelEntity) RankingTabFragment.this.f5822f.get(i)).name);
            clipPagerTitleView.setTextColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_color));
            clipPagerTitleView.setClipColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_select_color));
            clipPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.o0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RankingTabFragment.C2274b.this.m16715a(i, view);
                }
            });
            return clipPagerTitleView;
        }

        /* renamed from: a */
        public /* synthetic */ void m16715a(int i, View view) {
            RankingTabFragment.this.f5819c.setCurrentItem(i, false);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo2073a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            float dimension = context.getResources().getDimension(R$dimen.fq_home_ranking_tab_height);
            linePagerIndicator.setLineHeight(dimension);
            linePagerIndicator.setRoundRadius(dimension / 2.0f);
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(context, R$color.fq_colorWhite)));
            return linePagerIndicator;
        }
    }

    public final void addFragment(BaseFragment baseFragment, String str) {
        if (this.f5821e == null) {
            this.f5821e = new ArrayList();
        }
        if (this.f5822f == null) {
            this.f5822f = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.f5821e.add(baseFragment);
            this.f5822f.add(new LabelEntity(str));
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IRankingTabView
    /* renamed from: d */
    public void mo3050d() {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f5825i = bundle.getInt(ConstantUtils.RESULT_ID, 4);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_ranking_tab;
    }

    public final void initFragmentLabelList(List<LabelEntity> list) {
        List<BaseFragment> list2 = this.f5821e;
        if (list2 != null) {
            list2.clear();
        }
        List<LabelEntity> list3 = this.f5822f;
        if (list3 != null) {
            list3.clear();
        }
        if (list != null && list.size() > 0) {
            for (LabelEntity labelEntity : list) {
                addFragment(RankingFragment.m16745a(this.f5825i, labelEntity.f4640id, labelEntity.isSelected), labelEntity.name);
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new C2273a());
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f5818b = (MagicIndicator) view.findViewById(R$id.magic_indicator);
        this.f5819c = (ViewPager) view.findViewById(R$id.view_pager);
        initViewPager();
    }

    public final void initViewPager() {
        this.f5824h = new HomeMenuTagAdapter(this.f5821e, this.f5822f, getChildFragmentManager());
        this.f5820d = new CommonNavigator(this.mContext);
        this.f5823g = new C2274b();
        this.f5820d.setAdapter(this.f5823g);
        this.f5818b.setNavigator(this.f5820d);
        C5903c.m2079a(this.f5818b, this.f5819c);
        this.f5819c.setAdapter(this.f5824h);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isLazyLoad() {
        return true;
    }

    public final void notifyDataSetChangedViewPager() {
        this.f5823g.m2070b();
        this.f5824h.notifyDataSetChanged();
        this.f5819c.setOffscreenPageLimit(this.f5821e.size());
        this.f5819c.setCurrentItem(0, false);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onLazyLoad() {
        ((RankingTabPresenter) this.mPresenter).m3531a(this.mStateView);
    }

    /* renamed from: a */
    public static RankingTabFragment m16721a(int i) {
        Bundle bundle = new Bundle();
        RankingTabFragment rankingTabFragment = new RankingTabFragment();
        bundle.putInt(ConstantUtils.RESULT_ID, i);
        rankingTabFragment.setArguments(bundle);
        return rankingTabFragment;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public RankingTabPresenter createPresenter() {
        return new RankingTabPresenter(this.mContext, this);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IRankingTabView
    /* renamed from: a */
    public void mo3051a(List<LabelEntity> list) {
        initFragmentLabelList(list);
        notifyDataSetChangedViewPager();
    }
}
