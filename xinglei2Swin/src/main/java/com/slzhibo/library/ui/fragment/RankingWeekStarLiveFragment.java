package com.slzhibo.library.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.interfaces.OnUserCardCallback;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;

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

    protected BasePresenter createPresenter() {
        return null;
    }

    public static RankingWeekStarLiveFragment newInstance(AnchorEntity anchorEntity, String str, OnUserCardCallback onUserCardCallback) {
        Bundle bundle = new Bundle();
        Fragment rankingWeekStarLiveFragment = new RankingWeekStarLiveFragment();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        rankingWeekStarLiveFragment.setArguments(bundle);
        rankingWeekStarLiveFragment.setOnUserCardCallback(onUserCardCallback);
        return rankingWeekStarLiveFragment;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.markId = bundle.getString(ConstantUtils.RESULT_ID);
        this.anchorItemEntity = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    public int getLayoutId() {
        return R.layout.fq_fragment_ranking_week_star_live;
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.magicIndicator = (MagicIndicator) view.findViewById(R.id.magic_indicator);
        this.mViewPager = (ViewPager) view.findViewById(R.id.view_pager);
        initViewPager();
        initFragmentLabelList();
        notifyDataSetChangedViewPager();
    }

    public void setOnUserCardCallback(OnUserCardCallback onUserCardCallback) {
        this.onUserCardCallback = onUserCardCallback;
    }

    private void initViewPager() {
        this.menuTagAdapter = new HomeMenuTagAdapter(this.fragmentList, this.labelList, getChildFragmentManager());
        this.commonNavigator = new CommonNavigator(this.mContext);
        this.commonNavigator.setAdjustMode(true);
        this.commonNavigatorAdapter = new CommonNavigatorAdapter() {
            public int getCount() {
                return RankingWeekStarLiveFragment.this.fragmentList == null ? 0 : RankingWeekStarLiveFragment.this.fragmentList.size();
            }

            public IPagerTitleView getTitleView(Context context, int i) {
                Object simplePagerTitleView = new SimplePagerTitleView(context);
                simplePagerTitleView.setText(((LabelEntity) RankingWeekStarLiveFragment.this.labelList.get(i)).name);
                simplePagerTitleView.setTextSize(16.0f);
                simplePagerTitleView.setNormalColor(ContextCompat.getColor(context, R.color.fq_tab_menu_text_color));
                simplePagerTitleView.setSelectedColor(ContextCompat.getColor(context, RankingWeekStarLiveFragment.this.fragmentList.size() == 1 ? R.color.fq_colorTextTitlePrimary : R.color.fq_tab_menu_text_select_color));
                simplePagerTitleView.setOnClickListener(new -$$Lambda$RankingWeekStarLiveFragment$1$iYLkuPx4bxM5m5Au72HZZ-yNNVI(this, i));
                return simplePagerTitleView;
            }

            public /* synthetic */ void lambda$getTitleView$0$RankingWeekStarLiveFragment$1(int i, View view) {
                RankingWeekStarLiveFragment.this.mViewPager.setCurrentItem(i, false);
            }

            public IPagerIndicator getIndicator(Context context) {
                Object linePagerIndicator = new LinePagerIndicator(context);
                Integer[] numArr = new Integer[1];
                int i = 0;
                numArr[0] = Integer.valueOf(ContextCompat.getColor(RankingWeekStarLiveFragment.this.mContext, R.color.fq_tab_menu_text_select_color));
                linePagerIndicator.setColors(numArr);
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
        String[] stringArray = getResources().getStringArray(R.array.fq_week_star_live_tab);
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
