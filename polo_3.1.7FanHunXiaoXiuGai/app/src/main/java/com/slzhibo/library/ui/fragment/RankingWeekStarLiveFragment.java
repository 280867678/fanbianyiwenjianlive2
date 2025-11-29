package com.slzhibo.library.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.support.p001v4.view.ViewPager;
import android.view.View;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;
import p067e.blankj.utilcode.util.ConvertUtils;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.p325d.OnUserCardCallback;
import p067e.slzhibo.library.ui.view.widget.magicindicator.C5903c;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;

/* renamed from: com.slzhibo.library.ui.fragment.RankingWeekStarLiveFragment */
/* loaded from: classes2.dex */
public class RankingWeekStarLiveFragment extends BaseFragment {

    /* renamed from: b */
    public MagicIndicator f5858b;

    /* renamed from: c */
    public ViewPager f5859c;

    /* renamed from: d */
    public CommonNavigator f5860d;

    /* renamed from: g */
    public CommonNavigatorAdapter f5863g;

    /* renamed from: h */
    public HomeMenuTagAdapter f5864h;

    /* renamed from: i */
    public AnchorEntity f5865i;

    /* renamed from: j */
    public String f5866j;

    /* renamed from: e */
    public List<BaseFragment> f5861e = new ArrayList();

    /* renamed from: f */
    public List<LabelEntity> f5862f = new ArrayList();

    /* renamed from: k */
    public OnUserCardCallback f5867k = null;

    /* renamed from: com.slzhibo.library.ui.fragment.RankingWeekStarLiveFragment$a */
    /* loaded from: classes2.dex */
    public class C2279a extends CommonNavigatorAdapter {
        public C2279a() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo2074a() {
            if (RankingWeekStarLiveFragment.this.f5861e == null) {
                return 0;
            }
            return RankingWeekStarLiveFragment.this.f5861e.size();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo2072a(Context context, final int i) {
            SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
            simplePagerTitleView.setText(((LabelEntity) RankingWeekStarLiveFragment.this.f5862f.get(i)).name);
            simplePagerTitleView.setTextSize(16.0f);
            simplePagerTitleView.setNormalColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_color));
            simplePagerTitleView.setSelectedColor(ContextCompat.getColor(context, RankingWeekStarLiveFragment.this.f5861e.size() == 1 ? R$color.fq_colorTextTitlePrimary : R$color.fq_tab_menu_text_select_color));
            simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.r0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RankingWeekStarLiveFragment.C2279a.this.m16680a(i, view);
                }
            });
            return simplePagerTitleView;
        }

        /* renamed from: a */
        public /* synthetic */ void m16680a(int i, View view) {
            RankingWeekStarLiveFragment.this.f5859c.setCurrentItem(i, false);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo2073a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            int i = 0;
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(RankingWeekStarLiveFragment.this.mContext, R$color.fq_tab_menu_text_select_color)));
            linePagerIndicator.setLineHeight(ConvertUtils.m10356a(2.0f));
            linePagerIndicator.setLineWidth(ConvertUtils.m10356a(18.0f));
            linePagerIndicator.setRoundRadius(ConvertUtils.m10356a(3.0f));
            linePagerIndicator.setMode(2);
            if (RankingWeekStarLiveFragment.this.f5861e.size() <= 1) {
                i = 4;
            }
            linePagerIndicator.setVisibility(i);
            return linePagerIndicator;
        }
    }

    public final void addFragment(BaseFragment baseFragment, String str) {
        if (this.f5861e == null) {
            this.f5861e = new ArrayList();
        }
        if (this.f5862f == null) {
            this.f5862f = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.f5861e.add(baseFragment);
            this.f5862f.add(new LabelEntity(str));
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public BasePresenter createPresenter() {
        return null;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f5866j = bundle.getString(ConstantUtils.RESULT_ID);
        this.f5865i = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_ranking_week_star_live;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f5858b = (MagicIndicator) view.findViewById(R$id.magic_indicator);
        this.f5859c = (ViewPager) view.findViewById(R$id.view_pager);
        initViewPager();
        m16681q();
        notifyDataSetChangedViewPager();
    }

    public final void initViewPager() {
        this.f5864h = new HomeMenuTagAdapter(this.f5861e, this.f5862f, getChildFragmentManager());
        this.f5860d = new CommonNavigator(this.mContext);
        this.f5860d.setAdjustMode(true);
        this.f5863g = new C2279a();
        this.f5860d.setAdapter(this.f5863g);
        this.f5858b.setNavigator(this.f5860d);
        C5903c.m2079a(this.f5858b, this.f5859c);
        this.f5859c.setAdapter(this.f5864h);
    }

    public final void notifyDataSetChangedViewPager() {
        this.f5863g.m2070b();
        this.f5864h.notifyDataSetChanged();
        this.f5859c.setOffscreenPageLimit(this.f5861e.size());
        this.f5859c.setCurrentItem(0, false);
    }

    /* renamed from: q */
    public final void m16681q() {
        String[] stringArray = getResources().getStringArray(R$array.fq_week_star_live_tab);
        addFragment(RankingWeekStarAnchorFragment.m16712a(this.f5865i, this.f5866j, false, this.f5867k), stringArray[0]);
        addFragment(RankingWeekStarAnchorFragment.m16712a(this.f5865i, this.f5866j, true, this.f5867k), stringArray[1]);
    }

    /* renamed from: a */
    public static RankingWeekStarLiveFragment m16687a(AnchorEntity anchorEntity, String str, OnUserCardCallback mVar) {
        Bundle bundle = new Bundle();
        RankingWeekStarLiveFragment rankingWeekStarLiveFragment = new RankingWeekStarLiveFragment();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        rankingWeekStarLiveFragment.setArguments(bundle);
        rankingWeekStarLiveFragment.m16685a(mVar);
        return rankingWeekStarLiveFragment;
    }

    /* renamed from: a */
    public void m16685a(OnUserCardCallback mVar) {
        this.f5867k = mVar;
    }
}
