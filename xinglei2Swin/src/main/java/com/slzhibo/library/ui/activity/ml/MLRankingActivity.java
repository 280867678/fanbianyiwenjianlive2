package com.slzhibo.library.ui.activity.ml;

import android.content.Context;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.ml.MLRankingTabFragment;
import com.slzhibo.library.ui.view.widget.ScaleTransitionPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.LiveEventBus;
import com.slzhibo.library.utils.MLCallAnchorManager;
import java.util.ArrayList;
import java.util.List;

public class MLRankingActivity extends BaseActivity {
    private MLCallAnchorManager callAnchorManager;
    private int currentIndex = 0;

    protected BasePresenter createPresenter() {
        return null;
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.statusBarDarkFont(true).init();
    }

    protected int getLayoutId() {
        return R.layout.fq_ml_activity_ranking;
    }

    public void initView(Bundle bundle) {
        this.currentIndex = getIntent().getIntExtra(ConstantUtils.RESULT_FLAG, 0);
        setActivityTitle(R.string.fq_ml_ranking_title);
        observeActivityEvent();
        initMagicIndicator(this.mContext, getSupportFragmentManager(), (MagicIndicator) findViewById(R.id.magic_indicator), (ViewPager) findViewById(R.id.view_pager), getFragmentList(), getLabelList(), this.currentIndex);
    }

    private List<BaseFragment> getFragmentList() {
        List<BaseFragment> arrayList = new ArrayList();
        arrayList.add(MLRankingTabFragment.newInstance(6));
        arrayList.add(MLRankingTabFragment.newInstance(5));
        arrayList.add(MLRankingTabFragment.newInstance(4));
        return arrayList;
    }

    private List<LabelEntity> getLabelList() {
        List<LabelEntity> arrayList = new ArrayList();
        String[] stringArray = getResources().getStringArray(R.array.fq_ml_ranking_menu);
        arrayList.add(new LabelEntity(stringArray[0]));
        arrayList.add(new LabelEntity(stringArray[1]));
        arrayList.add(new LabelEntity(stringArray[2]));
        return arrayList;
    }

    private void initMagicIndicator(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, final ViewPager viewPager, final List<BaseFragment> list, final List<LabelEntity> list2, int i) {
        viewPager.setAdapter(new HomeMenuTagAdapter(list, list2, fragmentManager));
        fragmentManager = new CommonNavigator(context);
        fragmentManager.setAdjustMode(true);
        fragmentManager.setAdapter(new CommonNavigatorAdapter() {
            public int getCount() {
                List list = list;
                return list == null ? 0 : list.size();
            }

            public IPagerTitleView getTitleView(Context context, int i) {
                Object scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
                scaleTransitionPagerTitleView.setText(((LabelEntity) list2.get(i)).name);
                scaleTransitionPagerTitleView.setTextSize(20.0f);
                scaleTransitionPagerTitleView.setNormalColor(MLRankingActivity.this.getTabTextNormalColorRes());
                scaleTransitionPagerTitleView.setSelectedColor(MLRankingActivity.this.getTabTextSelectedColorRes(list.size()));
                scaleTransitionPagerTitleView.setOnClickListener(new -$$Lambda$MLRankingActivity$1$Jl9SYoy4nveakhrAZTilKubl3ck(viewPager, i));
                return scaleTransitionPagerTitleView;
            }

            public IPagerIndicator getIndicator(Context context) {
                Object linePagerIndicator = new LinePagerIndicator(context);
                Integer[] numArr = new Integer[1];
                int i = 0;
                numArr[0] = Integer.valueOf(ContextCompat.getColor(MLRankingActivity.this.mContext, R.color.fq_color_transparent));
                linePagerIndicator.setColors(numArr);
                linePagerIndicator.setLineHeight((float) ConvertUtils.dp2px(0.0f));
                linePagerIndicator.setLineWidth((float) ConvertUtils.dp2px(30.0f));
                linePagerIndicator.setRoundRadius((float) ConvertUtils.dp2px(3.0f));
                linePagerIndicator.setMode(2);
                if (list.size() <= 1) {
                    i = 4;
                }
                linePagerIndicator.setVisibility(i);
                return linePagerIndicator;
            }
        });
        magicIndicator.setNavigator(fragmentManager);
        ViewPagerHelper.bind(magicIndicator, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i, null);
    }

    private int getTabTextNormalColorRes() {
        return ContextCompat.getColor(this.mContext, R.color.fq_tab_menu_text_color);
    }

    private int getTabTextSelectedColorRes(int i) {
        return ContextCompat.getColor(this.mContext, i == 1 ? R.color.fq_colorTextTitlePrimary : R.color.fq_tab_menu_text_select_color);
    }

    private void observeActivityEvent() {
        LiveEventBus.get().with(ConstantUtils.LIVE_EVENT_BASE_KEY, String.class).observe(this, new -$$Lambda$MLRankingActivity$mQQoX6CyWuFb9bIE-hRn02aKldc());
    }

    public /* synthetic */ void lambda$observeActivityEvent$0$MLRankingActivity(String str) {
        if (str.hashCode() == 1341871401) {
            if (str.equals(ConstantUtils.LIVE_EVENT_VALUE_BALANCE) != null) {
                str = null;
                if (str != null) {
                    if (this.callAnchorManager == null) {
                        this.callAnchorManager = new MLCallAnchorManager(this.mContext, getSupportFragmentManager());
                    }
                    this.callAnchorManager.showBalanceDialog();
                }
            }
        }
        str = -1;
        if (str != null) {
            if (this.callAnchorManager == null) {
                this.callAnchorManager = new MLCallAnchorManager(this.mContext, getSupportFragmentManager());
            }
            this.callAnchorManager.showBalanceDialog();
        }
    }
}
