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
import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.ClipPagerTitleView;
import java.util.ArrayList;
import java.util.List;

public class SJRankingTabFragment extends BaseFragment<BasePresenter<BaseView>> implements BaseView {
    public static String RANK_NEW_PRODUCT = "rank_new_product";
    public static String RANK_PRODUCT = "rank_product";
    public static String RANK_SHOP_PRODUCT = "rank_shop_product";
    private CommonNavigator commonNavigator;
    private CommonNavigatorAdapter commonNavigatorAdapter;
    private List<BaseFragment> fragmentList = new ArrayList();
    private List<LabelEntity> labelList = new ArrayList();
    private ViewPager mViewPager;
    private MagicIndicator magicIndicator;
    private HomeMenuTagAdapter menuTagAdapter;

    public void onResultError(int i) {
    }

    public static SJRankingTabFragment newInstance() {
        Bundle bundle = new Bundle();
        Fragment sJRankingTabFragment = new SJRankingTabFragment();
        sJRankingTabFragment.setArguments(bundle);
        return sJRankingTabFragment;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
    }

    protected BasePresenter<BaseView> createPresenter() {
        return new BasePresenter(this.mContext, this);
    }

    public int getLayoutId() {
        return R.layout.fq_fragment_ranking_tab;
    }

    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.magicIndicator = (MagicIndicator) view.findViewById(R.id.magic_indicator);
        this.mViewPager = (ViewPager) view.findViewById(R.id.view_pager);
        initViewPager();
        initData();
    }

    private void initData() {
        List arrayList = new ArrayList();
        arrayList.add(new LabelEntity(RANK_PRODUCT, getString(R.string.fq_sj_rank_hot_product), true));
        arrayList.add(new LabelEntity(RANK_SHOP_PRODUCT, getString(R.string.fq_sj_rank_talent_anchor), true));
        arrayList.add(new LabelEntity(RANK_NEW_PRODUCT, getString(R.string.fq_sj_rank_new_product), true));
        initFragmentLabelList(arrayList);
        notifyDataSetChangedViewPager();
    }

    private void initViewPager() {
        this.menuTagAdapter = new HomeMenuTagAdapter(this.fragmentList, this.labelList, getChildFragmentManager());
        this.commonNavigator = new CommonNavigator(this.mContext);
        this.commonNavigatorAdapter = new CommonNavigatorAdapter() {
            public int getCount() {
                return SJRankingTabFragment.this.fragmentList == null ? 0 : SJRankingTabFragment.this.fragmentList.size();
            }

            public IPagerTitleView getTitleView(Context context, int i) {
                Object clipPagerTitleView = new ClipPagerTitleView(context);
                int dp2px = ConvertUtils.dp2px(17.0f);
                clipPagerTitleView.setPadding(dp2px, 0, dp2px, 0);
                clipPagerTitleView.setText(((LabelEntity) SJRankingTabFragment.this.labelList.get(i)).name);
                clipPagerTitleView.setTextSize((float) ConvertUtils.sp2px(14.0f));
                clipPagerTitleView.setTextColor(ContextCompat.getColor(context, R.color.fq_tab_menu_text_color));
                clipPagerTitleView.setClipColor(ContextCompat.getColor(context, R.color.fq_tab_menu_text_select_color));
                clipPagerTitleView.setOnClickListener(new -$$Lambda$SJRankingTabFragment$1$GsyfNR7itpJY2-6q8fxvoFSKXQ8(this, i));
                return clipPagerTitleView;
            }

            public /* synthetic */ void lambda$getTitleView$0$SJRankingTabFragment$1(int i, View view) {
                SJRankingTabFragment.this.mViewPager.setCurrentItem(i, false);
            }

            public IPagerIndicator getIndicator(Context context) {
                IPagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                float dimension = context.getResources().getDimension(R.dimen.fq_home_ranking_tab_height);
                linePagerIndicator.setLineHeight(dimension);
                linePagerIndicator.setRoundRadius(dimension / 2.0f);
                linePagerIndicator.setColors(new Integer[]{Integer.valueOf(ContextCompat.getColor(context, R.color.fq_colorWhite))});
                return linePagerIndicator;
            }
        };
        this.commonNavigator.setAdapter(this.commonNavigatorAdapter);
        this.magicIndicator.setNavigator(this.commonNavigator);
        ViewPagerHelper.bind(this.magicIndicator, this.mViewPager);
        this.mViewPager.setAdapter(this.menuTagAdapter);
    }

    private void initFragmentLabelList(List<LabelEntity> list) {
        List list2 = this.fragmentList;
        if (list2 != null) {
            list2.clear();
        }
        list2 = this.labelList;
        if (list2 != null) {
            list2.clear();
        }
        if (list != null && list.size() > 0) {
            for (LabelEntity labelEntity : list) {
                if (labelEntity.id.equals(RANK_SHOP_PRODUCT)) {
                    addFragment(SJRankingShopFragment.newInstance(labelEntity.id, labelEntity.isSelected), labelEntity.name);
                } else {
                    addFragment(SJRankingFragment.newInstance(labelEntity.id, labelEntity.isSelected), labelEntity.name);
                }
            }
        }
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
