package com.slzhibo.library.ui.activity.ml;

import android.arch.lifecycle.Observer;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.view.View;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.activity.ml.MLRankingActivity;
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

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public BasePresenter createPresenter() {
        return null;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.statusBarDarkFont(true).init();
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_ml_activity_ranking;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.currentIndex = getIntent().getIntExtra(ConstantUtils.RESULT_FLAG, 0);
        setActivityTitle(R.string.fq_ml_ranking_title);
        observeActivityEvent();
        initMagicIndicator(this.mContext, getSupportFragmentManager(), (MagicIndicator) findViewById(R.id.magic_indicator), (ViewPager) findViewById(R.id.view_pager), getFragmentList(), getLabelList(), this.currentIndex);
    }

    private List<BaseFragment> getFragmentList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(MLRankingTabFragment.newInstance(6));
        arrayList.add(MLRankingTabFragment.newInstance(5));
        arrayList.add(MLRankingTabFragment.newInstance(4));
        return arrayList;
    }

    private List<LabelEntity> getLabelList() {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = getResources().getStringArray(R.array.fq_ml_ranking_menu);
        arrayList.add(new LabelEntity(stringArray[0]));
        arrayList.add(new LabelEntity(stringArray[1]));
        arrayList.add(new LabelEntity(stringArray[2]));
        return arrayList;
    }

    private void initMagicIndicator(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, final ViewPager viewPager, final List<BaseFragment> list, final List<LabelEntity> list2, int i) {
        viewPager.setAdapter(new HomeMenuTagAdapter(list, list2, fragmentManager));
        CommonNavigator commonNavigator = new CommonNavigator(context);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setAdapter(new CommonNavigatorAdapter() {
            /* class com.slzhibo.library.ui.activity.ml.MLRankingActivity.AnonymousClass1 */

            @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public int getCount() {
                List list = list;
                if (list == null) {
                    return 0;
                }
                return list.size();
            }

            @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerTitleView getTitleView(Context context, int i) {
                ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
                scaleTransitionPagerTitleView.setText(((LabelEntity) list2.get(i)).name);
                scaleTransitionPagerTitleView.setTextSize(20.0f);
                scaleTransitionPagerTitleView.setNormalColor(MLRankingActivity.this.getTabTextNormalColorRes());
                scaleTransitionPagerTitleView.setSelectedColor(MLRankingActivity.this.getTabTextSelectedColorRes(list.size()));
                scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener(i) {
                    /* class com.slzhibo.library.ui.activity.ml.$$Lambda$MLRankingActivity$1$MUFpXpVMJRTRA4dDvB0PAncaxMg */
                    private final /* synthetic */ int f$1;

                    {
                        this.f$1 = r2;
                    }

                    public final void onClick(View view) {
                        MLRankingActivity.AnonymousClass1.lambda$getTitleView$0(ViewPager.this, this.f$1, view);
                    }
                });
                return scaleTransitionPagerTitleView;
            }

            @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerIndicator getIndicator(Context context) {
                LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                int i = 0;
                linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(MLRankingActivity.this.mContext, R.color.fq_color_transparent)));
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
        magicIndicator.setNavigator(commonNavigator);
        ViewPagerHelper.bind(magicIndicator, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i, false);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private int getTabTextNormalColorRes() {
        return ContextCompat.getColor(this.mContext, R.color.fq_tab_menu_text_color);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private int getTabTextSelectedColorRes(int i) {
        return ContextCompat.getColor(this.mContext, i == 1 ? R.color.fq_colorTextTitlePrimary : R.color.fq_tab_menu_text_select_color);
    }

    private void observeActivityEvent() {
        LiveEventBus.get().with(ConstantUtils.LIVE_EVENT_BASE_KEY, String.class).observe(this, new Observer() {
            /* class com.slzhibo.library.ui.activity.ml.$$Lambda$MLRankingActivity$GHuiOblaOQ3Dmkg99lAtlzcciPc */

            @Override // android.arch.lifecycle.Observer
            public final void onChanged(Object obj) {
                MLRankingActivity.this.lambda$observeActivityEvent$0$MLRankingActivity((String) obj);
            }
        });
    }

    public /* synthetic */ void lambda$observeActivityEvent$0$MLRankingActivity(String str) {
        if (((str.hashCode() == 1341871401 && str.equals(ConstantUtils.LIVE_EVENT_VALUE_BALANCE)) ? (char) 0 : 65535) == 0) {
            if (this.callAnchorManager == null) {
                this.callAnchorManager = new MLCallAnchorManager(this.mContext, getSupportFragmentManager());
            }
            this.callAnchorManager.showBalanceDialog();
        }
    }
}
