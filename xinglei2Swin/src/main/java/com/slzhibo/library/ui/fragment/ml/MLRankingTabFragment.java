package com.slzhibo.library.ui.fragment.ml;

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
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.presenter.RankingTabPresenter;
import com.slzhibo.library.ui.view.iview.IRankingTabView;
import com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.ClipPagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;

public class MLRankingTabFragment extends BaseFragment<RankingTabPresenter> implements IRankingTabView {
    private CommonNavigator commonNavigator;
    private CommonNavigatorAdapter commonNavigatorAdapter;
    private List<BaseFragment> fragmentList = new ArrayList();
    private List<LabelEntity> labelList = new ArrayList();
    private ViewPager mViewPager;
    private MagicIndicator magicIndicator;
    private HomeMenuTagAdapter menuTagAdapter;
    private int rankingType;

    public boolean isLazyLoad() {
        return true;
    }

    public void onRankConfigFail() {
    }

    public void onResultError(int i) {
    }

    public static MLRankingTabFragment newInstance(int i) {
        Bundle bundle = new Bundle();
        Fragment mLRankingTabFragment = new MLRankingTabFragment();
        bundle.putInt(ConstantUtils.RESULT_ID, i);
        mLRankingTabFragment.setArguments(bundle);
        return mLRankingTabFragment;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.rankingType = bundle.getInt(ConstantUtils.RESULT_ID, 4);
    }

    protected RankingTabPresenter createPresenter() {
        return new RankingTabPresenter(this.mContext, this);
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
    }

    public void onLazyLoad() {
        ((RankingTabPresenter) this.mPresenter).getMLRankConfig(this.mStateView);
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new OnRetryClickListener() {
            public void onRetryClick() {
                ((RankingTabPresenter) MLRankingTabFragment.this.mPresenter).getMLRankConfig(MLRankingTabFragment.this.mStateView);
            }
        });
    }

    private void initViewPager() {
        this.menuTagAdapter = new HomeMenuTagAdapter(this.fragmentList, this.labelList, getChildFragmentManager());
        this.commonNavigator = new CommonNavigator(this.mContext);
        this.commonNavigatorAdapter = new CommonNavigatorAdapter() {
            public int getCount() {
                return MLRankingTabFragment.this.fragmentList == null ? 0 : MLRankingTabFragment.this.fragmentList.size();
            }

            public IPagerTitleView getTitleView(Context context, int i) {
                Object clipPagerTitleView = new ClipPagerTitleView(context);
                int dp2px = ConvertUtils.dp2px(27.0f);
                clipPagerTitleView.setPadding(dp2px, 0, dp2px, 0);
                clipPagerTitleView.setText(((LabelEntity) MLRankingTabFragment.this.labelList.get(i)).name);
                clipPagerTitleView.setTextColor(ContextCompat.getColor(context, R.color.fq_tab_menu_text_color));
                clipPagerTitleView.setClipColor(ContextCompat.getColor(context, R.color.fq_tab_menu_text_select_color));
                clipPagerTitleView.setOnClickListener(new -$$Lambda$MLRankingTabFragment$2$MJv3cI_cVBhpxOBzGXEdtb35M_A(this, i));
                return clipPagerTitleView;
            }

            public /* synthetic */ void lambda$getTitleView$0$MLRankingTabFragment$2(int i, View view) {
                MLRankingTabFragment.this.mViewPager.setCurrentItem(i, false);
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
                addFragment(MLRankingFragment.newInstance(this.rankingType, labelEntity.id, labelEntity.isSelected), labelEntity.name);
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

    public void onRankConfigSuccess(List<LabelEntity> list) {
        initFragmentLabelList(list);
        notifyDataSetChangedViewPager();
    }
}
