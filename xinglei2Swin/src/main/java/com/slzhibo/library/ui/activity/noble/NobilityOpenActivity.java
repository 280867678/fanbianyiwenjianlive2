package com.slzhibo.library.ui.activity.noble;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.NobilityEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.NobilityOpenFragment;
import com.slzhibo.library.ui.presenter.NobilityOpenPresenter;
import com.slzhibo.library.ui.view.iview.INobilityOpenView;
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

public class NobilityOpenActivity extends BaseActivity<NobilityOpenPresenter> implements INobilityOpenView {
    private AnchorEntity anchorInfoItem = null;
    private CommonNavigator commonNavigator;
    private CommonNavigatorAdapter commonNavigatorAdapter;
    private List<BaseFragment> fragmentList = new ArrayList();
    private List<LabelEntity> labelList = new ArrayList();
    private ViewPager mViewPager;
    private MagicIndicator magicIndicator;
    private HomeMenuTagAdapter menuTagAdapter;

    public void onInitDataFail() {
    }

    public void onResultError(int i) {
    }

    protected NobilityOpenPresenter createPresenter() {
        return new NobilityOpenPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_nobility_open;
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.statusBarDarkFont(false).init();
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        this.anchorInfoItem = (AnchorEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        setActivityTitle(R.drawable.fq_ic_title_back_white, getString(R.string.fq_nobility));
        this.magicIndicator = (MagicIndicator) findViewById(R.id.magic_indicator);
        this.mViewPager = (ViewPager) findViewById(R.id.view_pager);
        initViewPager();
        ((NobilityOpenPresenter) this.mPresenter).getInitData(this.mStateView);
    }

    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new -$$Lambda$NobilityOpenActivity$QQMi40o1U3LQBW7pcyjza83aNiE());
    }

    public /* synthetic */ void lambda$initListener$0$NobilityOpenActivity() {
        ((NobilityOpenPresenter) this.mPresenter).getInitData(this.mStateView);
    }

    private void initViewPager() {
        this.menuTagAdapter = new HomeMenuTagAdapter(this.fragmentList, this.labelList, getSupportFragmentManager());
        this.commonNavigator = new CommonNavigator(this.mContext);
        this.commonNavigator.setAdjustMode(true);
        this.commonNavigatorAdapter = new CommonNavigatorAdapter() {
            public int getCount() {
                return NobilityOpenActivity.this.fragmentList == null ? 0 : NobilityOpenActivity.this.fragmentList.size();
            }

            public IPagerTitleView getTitleView(Context context, int i) {
                Object simplePagerTitleView = new SimplePagerTitleView(context);
                simplePagerTitleView.setText(((LabelEntity) NobilityOpenActivity.this.labelList.get(i)).name);
                simplePagerTitleView.setTextSize(14.0f);
                simplePagerTitleView.setNormalColor(ContextCompat.getColor(context, R.color.fq_nobility_tab_normal));
                simplePagerTitleView.setSelectedColor(ContextCompat.getColor(context, NobilityOpenActivity.this.fragmentList.size() == 1 ? R.color.fq_nobility_tab_normal : R.color.fq_nobility_tab_selected));
                simplePagerTitleView.setOnClickListener(new -$$Lambda$NobilityOpenActivity$1$ABArmaX08TWlanOC9Vohw8sYrWU(this, i));
                return simplePagerTitleView;
            }

            public /* synthetic */ void lambda$getTitleView$0$NobilityOpenActivity$1(int i, View view) {
                NobilityOpenActivity.this.mViewPager.setCurrentItem(i, false);
            }

            public IPagerIndicator getIndicator(Context context) {
                Object linePagerIndicator = new LinePagerIndicator(context);
                Integer[] numArr = new Integer[1];
                int i = 0;
                numArr[0] = Integer.valueOf(ContextCompat.getColor(NobilityOpenActivity.this.mContext, R.color.fq_nobility_tab_selected));
                linePagerIndicator.setColors(numArr);
                linePagerIndicator.setLineHeight((float) ConvertUtils.dp2px(2.0f));
                linePagerIndicator.setLineWidth((float) ConvertUtils.dp2px(30.0f));
                linePagerIndicator.setRoundRadius((float) ConvertUtils.dp2px(3.0f));
                linePagerIndicator.setMode(2);
                if (NobilityOpenActivity.this.fragmentList.size() <= 1) {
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

    private void initFragmentLabelList(List<NobilityEntity> list) {
        List list2 = this.fragmentList;
        if (list2 != null) {
            list2.clear();
        }
        list2 = this.labelList;
        if (list2 != null) {
            list2.clear();
        }
        for (NobilityEntity nobilityEntity : list) {
            AnchorEntity anchorEntity = this.anchorInfoItem;
            if (anchorEntity != null) {
                nobilityEntity.anchorInfoItem = anchorEntity;
            }
            addFragment(NobilityOpenFragment.newInstance(nobilityEntity), nobilityEntity.name);
        }
    }

    private void notifyDataSetChangedViewPager() {
        this.commonNavigatorAdapter.notifyDataSetChanged();
        this.menuTagAdapter.notifyDataSetChanged();
        this.mViewPager.setOffscreenPageLimit(this.fragmentList.size());
        this.mViewPager.setCurrentItem(0, false);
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

    public void onInitDataSuccess(List<NobilityEntity> list) {
        try {
            initFragmentLabelList(list);
            notifyDataSetChangedViewPager();
        } catch (List<NobilityEntity> list2) {
            list2.printStackTrace();
        }
    }

    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof NobilityOpenEvent) && ((NobilityOpenEvent) baseEvent).isOpenSuccess != null) {
            finish();
        }
    }
}
