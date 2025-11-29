package com.slzhibo.library.p095ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p002v4.content.ContextCompat;
import android.support.p002v4.view.ViewPager;
import android.view.View;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.p095ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.p095ui.fragment.RankingWeekStarLiveFragment;
import com.slzhibo.library.p095ui.interfaces.OnUserCardCallback;
import com.slzhibo.library.p095ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.fragment.RankingWeekStarLiveFragment */
public class RankingWeekStarLiveFragment extends BaseFragment {
    private AnchorEntity anchorItemEntity;
    private CommonNavigator commonNavigator;
    private CommonNavigatorAdapter commonNavigatorAdapter;
    private List<BaseFragment> fragmentList = new ArrayList();
    private List<LabelEntity> labelList = new ArrayList();
    private ViewPager mViewPager;
    private MagicIndicator magicIndicator;
    private String markId;
    private HomeMenuTagAdapter menuTagAdapter;
    private OnUserCardCallback onUserCardCallback = null;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public BasePresenter createPresenter() {
        return null;
    }

    public static RankingWeekStarLiveFragment newInstance(AnchorEntity anchorEntity, String str, OnUserCardCallback onUserCardCallback2) {
        Bundle bundle = new Bundle();
        RankingWeekStarLiveFragment rankingWeekStarLiveFragment = new RankingWeekStarLiveFragment();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        rankingWeekStarLiveFragment.setArguments(bundle);
        rankingWeekStarLiveFragment.setOnUserCardCallback(onUserCardCallback2);
        return rankingWeekStarLiveFragment;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.markId = bundle.getString(ConstantUtils.RESULT_ID);
        this.anchorItemEntity = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_ranking_week_star_live;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.magicIndicator = (MagicIndicator) view.findViewById(R$id.magic_indicator);
        this.mViewPager = (ViewPager) view.findViewById(R$id.view_pager);
        initViewPager();
        initFragmentLabelList();
        notifyDataSetChangedViewPager();
    }

    public void setOnUserCardCallback(OnUserCardCallback onUserCardCallback2) {
        this.onUserCardCallback = onUserCardCallback2;
    }

    private void initViewPager() {
        this.menuTagAdapter = new HomeMenuTagAdapter(this.fragmentList, this.labelList, getChildFragmentManager());
        this.commonNavigator = new CommonNavigator(this.mContext);
        this.commonNavigator.setAdjustMode(true);
        this.commonNavigatorAdapter = new CommonNavigatorAdapter() {
            /* class com.slzhibo.library.p095ui.fragment.RankingWeekStarLiveFragment.C32061 */

            @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public int getCount() {
                if (RankingWeekStarLiveFragment.this.fragmentList == null) {
                    return 0;
                }
                return RankingWeekStarLiveFragment.this.fragmentList.size();
            }

            @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerTitleView getTitleView(Context context, int i) {
                SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
                simplePagerTitleView.setText(((LabelEntity) RankingWeekStarLiveFragment.this.labelList.get(i)).name);
                simplePagerTitleView.setTextSize(16.0f);
                simplePagerTitleView.setNormalColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_color));
                simplePagerTitleView.setSelectedColor(ContextCompat.getColor(context, RankingWeekStarLiveFragment.this.fragmentList.size() == 1 ? R$color.fq_colorTextTitlePrimary : R$color.fq_tab_menu_text_select_color));
                simplePagerTitleView.setOnClickListener(new View.OnClickListener(i) {
                    /* class com.slzhibo.library.p095ui.fragment.View$OnClickListenerC3175x5267b01d */
                    private final /* synthetic */ int f$1;

                    {
                        this.f$1 = r2;
                    }

                    public final void onClick(View view) {
                        RankingWeekStarLiveFragment.C32061.this.lambda$getTitleView$0$RankingWeekStarLiveFragment$1(this.f$1, view);
                    }
                });
                return simplePagerTitleView;
            }

            public /* synthetic */ void lambda$getTitleView$0$RankingWeekStarLiveFragment$1(int i, View view) {
                RankingWeekStarLiveFragment.this.mViewPager.setCurrentItem(i, false);
            }

            @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerIndicator getIndicator(Context context) {
                LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                int i = 0;
                linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(((BaseFragment) RankingWeekStarLiveFragment.this).mContext, R$color.fq_tab_menu_text_select_color)));
                linePagerIndicator.setLineHeight((float) ConvertUtils.dp2px(2.0f));
                linePagerIndicator.setLineWidth((float) ConvertUtils.dp2px(18.0f));
                linePagerIndicator.setRoundRadius((float) ConvertUtils.dp2px(3.0f));
                linePagerIndicator.setMode(2);
                if (RankingWeekStarLiveFragment.this.fragmentList.size() <= 1) {
                    i = 4;
                }
                linePagerIndicator.setVisibility(i);
                return linePagerIndicator;
            }
        };
        this.commonNavigator.setAdapter(this.commonNavigatorAdapter);
        this.magicIndicator.setNavigator(this.commonNavigator);
        ViewPagerHelper.bind(this.magicIndicator, this.mViewPager);
        this.mViewPager.setAdapter(this.menuTagAdapter);
    }

    private void initFragmentLabelList() {
        String[] stringArray = getResources().getStringArray(R$array.fq_week_star_live_tab);
        addFragment(RankingWeekStarAnchorFragment.newInstance(this.anchorItemEntity, this.markId, false, this.onUserCardCallback), stringArray[0]);
        addFragment(RankingWeekStarAnchorFragment.newInstance(this.anchorItemEntity, this.markId, true, this.onUserCardCallback), stringArray[1]);
    }

    private void addFragment(BaseFragment baseFragment, String str) {
        if (this.fragmentList == null) {
            this.fragmentList = new ArrayList();
        }
        if (this.labelList == null) {
            this.labelList = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.fragmentList.add(baseFragment);
            this.labelList.add(new LabelEntity(str));
        }
    }

    private void notifyDataSetChangedViewPager() {
        this.commonNavigatorAdapter.notifyDataSetChanged();
        this.menuTagAdapter.notifyDataSetChanged();
        this.mViewPager.setOffscreenPageLimit(this.fragmentList.size());
        this.mViewPager.setCurrentItem(0, false);
    }
}
