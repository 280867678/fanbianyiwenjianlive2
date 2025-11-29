package com.slzhibo.library.ui.activity.home;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.widget.ImageView;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.RankingTabFragment;
import com.slzhibo.library.ui.fragment.RankingWeekStarFragment;
import com.slzhibo.library.ui.fragment.SJRankingTabFragment;
import com.slzhibo.library.ui.view.widget.ScaleTransitionPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RankingNewActivity extends BaseActivity {
    private int currentIndex = 0;
    private ImageView ivBack;
    private ArrayList<String> rankingList = null;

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
        return R.layout.fq_activity_ranking_new;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setTitle(R.string.fq_home_top);
        SysConfigInfoManager.getInstance().setEnableShowCurrentTop10(false);
        this.currentIndex = getIntent().getIntExtra(ConstantUtils.RESULT_FLAG, 0);
        this.rankingList = getIntent().getStringArrayListExtra(ConstantUtils.RESULT_ITEM);
        this.ivBack = (ImageView) findViewById(R.id.ctv_back);
        initMagicIndicator(this.mContext, getSupportFragmentManager(), (MagicIndicator) findViewById(R.id.magic_indicator), (ViewPager) findViewById(R.id.view_pager), getFragmentList(), getLabelList(), this.currentIndex);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.ivBack.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$RankingNewActivity$mJpnHvfKdLehDiuBeMNNZEzJYOA */

            public final void onClick(View view) {
                RankingNewActivity.this.lambda$initListener$0$RankingNewActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$RankingNewActivity(View view) {
        onBackPressed();
    }

    private List<BaseFragment> getFragmentList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(RankingTabFragment.newInstance(4));
        arrayList.add(RankingTabFragment.newInstance(5));
        ArrayList<String> arrayList2 = this.rankingList;
        if (arrayList2 == null) {
            return arrayList;
        }
        Iterator<String> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            char c = 65535;
            int hashCode = next.hashCode();
            if (hashCode != -622460826) {
                if (hashCode == -602412325 && next.equals(ConstantUtils.RANK_TYPE_COMMERCE)) {
                    c = 1;
                }
            } else if (next.equals(ConstantUtils.RANK_TYPE_WEEKSTAR)) {
                c = 0;
            }
            if (c == 0) {
                arrayList.add(RankingWeekStarFragment.newInstance());
            } else if (c == 1) {
                arrayList.add(SJRankingTabFragment.newInstance());
            }
        }
        return arrayList;
    }

    private List<LabelEntity> getLabelList() {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = getResources().getStringArray(R.array.fq_home_ranking_menu);
        arrayList.add(new LabelEntity(stringArray[0]));
        arrayList.add(new LabelEntity(stringArray[1]));
        ArrayList<String> arrayList2 = this.rankingList;
        if (arrayList2 == null) {
            return arrayList;
        }
        Iterator<String> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            char c = 65535;
            int hashCode = next.hashCode();
            if (hashCode != -622460826) {
                if (hashCode == -602412325 && next.equals(ConstantUtils.RANK_TYPE_COMMERCE)) {
                    c = 1;
                }
            } else if (next.equals(ConstantUtils.RANK_TYPE_WEEKSTAR)) {
                c = 0;
            }
            if (c == 0) {
                arrayList.add(new LabelEntity(stringArray[2]));
            } else if (c == 1) {
                arrayList.add(new LabelEntity(stringArray[3]));
            }
        }
        return arrayList;
    }

    private void initMagicIndicator(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, final ViewPager viewPager, final List<BaseFragment> list, final List<LabelEntity> list2, int i) {
        viewPager.setAdapter(new HomeMenuTagAdapter(list, list2, fragmentManager));
        CommonNavigator commonNavigator = new CommonNavigator(context);
        if (list.size() > 3) {
            commonNavigator.setAdjustMode(false);
        } else {
            commonNavigator.setAdjustMode(true);
        }
        commonNavigator.setAdapter(new CommonNavigatorAdapter() {
            /* class com.slzhibo.library.ui.activity.home.RankingNewActivity.AnonymousClass1 */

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
                scaleTransitionPagerTitleView.setNormalColor(RankingNewActivity.this.getTabTextNormalColorRes());
                scaleTransitionPagerTitleView.setSelectedColor(RankingNewActivity.this.getTabTextSelectedColorRes(list.size()));
                scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener(i) {
                    /* class com.slzhibo.library.ui.activity.home.$$Lambda$RankingNewActivity$1$KtwX5VYjBoSvgll7dO5A6d1vCxU */
                    private final /* synthetic */ int f$1;

                    {
                        this.f$1 = r2;
                    }

                    public final void onClick(View view) {
                        ViewPager.this.setCurrentItem(this.f$1, false);
                    }
                });
                return scaleTransitionPagerTitleView;
            }

            @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerIndicator getIndicator(Context context) {
                LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                int i = 0;
                linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(RankingNewActivity.this.mContext, R.color.fq_color_transparent)));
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
}
