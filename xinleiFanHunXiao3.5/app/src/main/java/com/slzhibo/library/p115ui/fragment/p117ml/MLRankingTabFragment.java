package com.slzhibo.library.p115ui.fragment.p117ml;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.p115ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.p115ui.fragment.p117ml.MLRankingTabFragment;
import com.slzhibo.library.p115ui.presenter.RankingTabPresenter;
import com.slzhibo.library.p115ui.view.iview.IRankingTabView;
import com.slzhibo.library.p115ui.view.widget.StateView;
import com.slzhibo.library.p115ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.p115ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.titles.ClipPagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.fragment.ml.MLRankingTabFragment */
/* loaded from: classes6.dex */
public class MLRankingTabFragment extends BaseFragment<RankingTabPresenter> implements IRankingTabView {
    private CommonNavigator commonNavigator;
    private CommonNavigatorAdapter commonNavigatorAdapter;
    private List<BaseFragment> fragmentList = new ArrayList();
    private List<LabelEntity> labelList = new ArrayList();
    private ViewPager mViewPager;
    private MagicIndicator magicIndicator;
    private HomeMenuTagAdapter menuTagAdapter;
    private int rankingType;

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isLazyLoad() {
        return true;
    }

    @Override // com.slzhibo.library.p115ui.view.iview.IRankingTabView
    public void onRankConfigFail() {
    }

    @Override // com.slzhibo.library.base.BaseView
    public void onResultError(int i) {
    }

    public static MLRankingTabFragment newInstance(int i) {
        Bundle bundle = new Bundle();
        MLRankingTabFragment mLRankingTabFragment = new MLRankingTabFragment();
        bundle.putInt(ConstantUtils.RESULT_ID, i);
        mLRankingTabFragment.setArguments(bundle);
        return mLRankingTabFragment;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.rankingType = bundle.getInt(ConstantUtils.RESULT_ID, 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public RankingTabPresenter createPresenter() {
        return new RankingTabPresenter(this.mContext, this);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return C6134R.C6141layout.fq_fragment_ranking_tab;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    protected View injectStateView(View view) {
        return view.findViewById(C6134R.C6139id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.magicIndicator = (MagicIndicator) view.findViewById(C6134R.C6139id.magic_indicator);
        this.mViewPager = (ViewPager) view.findViewById(C6134R.C6139id.view_pager);
        initViewPager();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onLazyLoad() {
        ((RankingTabPresenter) this.mPresenter).getMLRankConfig(this.mStateView);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.slzhibo.library.ui.fragment.ml.MLRankingTabFragment.1
            @Override // com.slzhibo.library.p115ui.view.widget.StateView.OnRetryClickListener
            public void onRetryClick() {
                ((RankingTabPresenter) ((BaseFragment) MLRankingTabFragment.this).mPresenter).getMLRankConfig(((BaseFragment) MLRankingTabFragment.this).mStateView);
            }
        });
    }

    private void initViewPager() {
        this.menuTagAdapter = new HomeMenuTagAdapter(this.fragmentList, this.labelList, getChildFragmentManager());
        this.commonNavigator = new CommonNavigator(this.mContext);
        this.commonNavigatorAdapter = new C67102();
        this.commonNavigator.setAdapter(this.commonNavigatorAdapter);
        this.magicIndicator.setNavigator(this.commonNavigator);
        ViewPagerHelper.bind(this.magicIndicator, this.mViewPager);
        this.mViewPager.setAdapter(this.menuTagAdapter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.slzhibo.library.ui.fragment.ml.MLRankingTabFragment$2 */
    /* loaded from: classes6.dex */
    public class C67102 extends CommonNavigatorAdapter {
        C67102() {
        }

        @Override // com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
        public int getCount() {
            if (MLRankingTabFragment.this.fragmentList == null) {
                return 0;
            }
            return MLRankingTabFragment.this.fragmentList.size();
        }

        @Override // com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
        public IPagerTitleView getTitleView(Context context, final int i) {
            ClipPagerTitleView clipPagerTitleView = new ClipPagerTitleView(context);
            int dp2px = ConvertUtils.dp2px(27.0f);
            clipPagerTitleView.setPadding(dp2px, 0, dp2px, 0);
            clipPagerTitleView.setText(((LabelEntity) MLRankingTabFragment.this.labelList.get(i)).name);
            clipPagerTitleView.setTextColor(ContextCompat.getColor(context, C6134R.C6137color.fq_tab_menu_text_color));
            clipPagerTitleView.setClipColor(ContextCompat.getColor(context, C6134R.C6137color.fq_tab_menu_text_select_color));
            clipPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.fragment.ml.-$$Lambda$MLRankingTabFragment$2$MJv3cI_cVBhpxOBzGXEdtb35M_A
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MLRankingTabFragment.C67102.this.lambda$getTitleView$0$MLRankingTabFragment$2(i, view);
                }
            });
            return clipPagerTitleView;
        }

        public /* synthetic */ void lambda$getTitleView$0$MLRankingTabFragment$2(int i, View view) {
            MLRankingTabFragment.this.mViewPager.setCurrentItem(i, false);
        }

        @Override // com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
        public IPagerIndicator getIndicator(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            float dimension = context.getResources().getDimension(C6134R.dimen.fq_home_ranking_tab_height);
            linePagerIndicator.setLineHeight(dimension);
            linePagerIndicator.setRoundRadius(dimension / 2.0f);
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(context, C6134R.C6137color.fq_colorWhite)));
            return linePagerIndicator;
        }
    }

    private void initFragmentLabelList(List<LabelEntity> list) {
        List<BaseFragment> list2 = this.fragmentList;
        if (list2 != null) {
            list2.clear();
        }
        List<LabelEntity> list3 = this.labelList;
        if (list3 != null) {
            list3.clear();
        }
        if (list != null && list.size() > 0) {
            for (LabelEntity labelEntity : list) {
                addFragment(MLRankingFragment.newInstance(this.rankingType, labelEntity.f3097id, labelEntity.isSelected), labelEntity.name);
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

    @Override // com.slzhibo.library.p115ui.view.iview.IRankingTabView
    public void onRankConfigSuccess(List<LabelEntity> list) {
        initFragmentLabelList(list);
        notifyDataSetChangedViewPager();
    }
}
