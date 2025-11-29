package com.slzhibo.library.p115ui.activity.p116ml;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.p115ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.p115ui.fragment.p117ml.MLRankingTabFragment;
import com.slzhibo.library.p115ui.view.widget.ScaleTransitionPagerTitleView;
import com.slzhibo.library.p115ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.p115ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.LiveEventBus;
import com.slzhibo.library.utils.MLCallAnchorManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.activity.ml.MLRankingActivity */
/* loaded from: classes6.dex */
public class MLRankingActivity extends BaseActivity {
    private MLCallAnchorManager callAnchorManager;
    private int currentIndex = 0;

    @Override // com.slzhibo.library.base.BaseActivity
    protected BasePresenter createPresenter() {
        return null;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.statusBarDarkFont(true).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    protected int getLayoutId() {
        return C6134R.C6141layout.fq_ml_activity_ranking;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.currentIndex = getIntent().getIntExtra(ConstantUtils.RESULT_FLAG, 0);
        setActivityTitle(C6134R.string.fq_ml_ranking_title);
        observeActivityEvent();
        initMagicIndicator(this.mContext, getSupportFragmentManager(), (MagicIndicator) findViewById(C6134R.C6139id.magic_indicator), (ViewPager) findViewById(C6134R.C6139id.view_pager), getFragmentList(), getLabelList(), this.currentIndex);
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
        String[] stringArray = getResources().getStringArray(C6134R.array.fq_ml_ranking_menu);
        arrayList.add(new LabelEntity(stringArray[0]));
        arrayList.add(new LabelEntity(stringArray[1]));
        arrayList.add(new LabelEntity(stringArray[2]));
        return arrayList;
    }

    private void initMagicIndicator(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, ViewPager viewPager, List<BaseFragment> list, List<LabelEntity> list2, int i) {
        viewPager.setAdapter(new HomeMenuTagAdapter(list, list2, fragmentManager));
        CommonNavigator commonNavigator = new CommonNavigator(context);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setAdapter(new C64631(list, list2, viewPager));
        magicIndicator.setNavigator(commonNavigator);
        ViewPagerHelper.bind(magicIndicator, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.slzhibo.library.ui.activity.ml.MLRankingActivity$1 */
    /* loaded from: classes6.dex */
    public class C64631 extends CommonNavigatorAdapter {
        final /* synthetic */ List val$fragmentList;
        final /* synthetic */ List val$itemList;
        final /* synthetic */ ViewPager val$pager;

        C64631(List list, List list2, ViewPager viewPager) {
            this.val$fragmentList = list;
            this.val$itemList = list2;
            this.val$pager = viewPager;
        }

        @Override // com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
        public int getCount() {
            List list = this.val$fragmentList;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
        public IPagerTitleView getTitleView(Context context, final int i) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText(((LabelEntity) this.val$itemList.get(i)).name);
            scaleTransitionPagerTitleView.setTextSize(20.0f);
            scaleTransitionPagerTitleView.setNormalColor(MLRankingActivity.this.getTabTextNormalColorRes());
            scaleTransitionPagerTitleView.setSelectedColor(MLRankingActivity.this.getTabTextSelectedColorRes(this.val$fragmentList.size()));
            final ViewPager viewPager = this.val$pager;
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.activity.ml.-$$Lambda$MLRankingActivity$1$Jl9SYoy4nveakhrAZTilKubl3ck
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewPager.this.setCurrentItem(i, false);
                }
            });
            return scaleTransitionPagerTitleView;
        }

        @Override // com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
        public IPagerIndicator getIndicator(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            int i = 0;
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(((BaseActivity) MLRankingActivity.this).mContext, C6134R.C6137color.fq_color_transparent)));
            linePagerIndicator.setLineHeight(ConvertUtils.dp2px(0.0f));
            linePagerIndicator.setLineWidth(ConvertUtils.dp2px(30.0f));
            linePagerIndicator.setRoundRadius(ConvertUtils.dp2px(3.0f));
            linePagerIndicator.setMode(2);
            if (this.val$fragmentList.size() <= 1) {
                i = 4;
            }
            linePagerIndicator.setVisibility(i);
            return linePagerIndicator;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTabTextNormalColorRes() {
        return ContextCompat.getColor(this.mContext, C6134R.C6137color.fq_tab_menu_text_color);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTabTextSelectedColorRes(int i) {
        return ContextCompat.getColor(this.mContext, i == 1 ? C6134R.C6137color.fq_colorTextTitlePrimary : C6134R.C6137color.fq_tab_menu_text_select_color);
    }

    private void observeActivityEvent() {
        LiveEventBus.get().with(ConstantUtils.LIVE_EVENT_BASE_KEY, String.class).observe(this, new Observer() { // from class: com.slzhibo.library.ui.activity.ml.-$$Lambda$MLRankingActivity$mQQoX6CyWuFb9bIE-hRn02aKldc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MLRankingActivity.this.lambda$observeActivityEvent$0$MLRankingActivity((String) obj);
            }
        });
    }

    public /* synthetic */ void lambda$observeActivityEvent$0$MLRankingActivity(String str) {
        if (((str.hashCode() == 1341871401 && str.equals(ConstantUtils.LIVE_EVENT_VALUE_BALANCE)) ? (char) 0 : (char) 65535) == 0) {
            if (this.callAnchorManager == null) {
                this.callAnchorManager = new MLCallAnchorManager(this.mContext, getSupportFragmentManager());
            }
            this.callAnchorManager.showBalanceDialog();
        }
    }
}
