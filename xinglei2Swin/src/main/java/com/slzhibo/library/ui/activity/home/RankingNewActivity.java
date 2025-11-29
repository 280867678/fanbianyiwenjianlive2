package com.slzhibo.library.ui.activity.home;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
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

    protected BasePresenter createPresenter() {
        return null;
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.statusBarDarkFont(true).init();
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_ranking_new;
    }

    public void initView(Bundle bundle) {
        setTitle(R.string.fq_home_top);
        SysConfigInfoManager.getInstance().setEnableShowCurrentTop10(false);
        this.currentIndex = getIntent().getIntExtra(ConstantUtils.RESULT_FLAG, 0);
        this.rankingList = getIntent().getStringArrayListExtra(ConstantUtils.RESULT_ITEM);
        this.ivBack = (ImageView) findViewById(R.id.ctv_back);
        initMagicIndicator(this.mContext, getSupportFragmentManager(), (MagicIndicator) findViewById(R.id.magic_indicator), (ViewPager) findViewById(R.id.view_pager), getFragmentList(), getLabelList(), this.currentIndex);
    }

    public void initListener() {
        super.initListener();
        this.ivBack.setOnClickListener(new -$$Lambda$RankingNewActivity$mJpnHvfKdLehDiuBeMNNZEzJYOA());
    }

    public /* synthetic */ void lambda$initListener$0$RankingNewActivity(View view) {
        onBackPressed();
    }

    private List<BaseFragment> getFragmentList() {
        List<BaseFragment> arrayList = new ArrayList();
        arrayList.add(RankingTabFragment.newInstance(4));
        arrayList.add(RankingTabFragment.newInstance(5));
        ArrayList arrayList2 = this.rankingList;
        if (arrayList2 == null) {
            return arrayList;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            int i = -1;
            int hashCode = str.hashCode();
            if (hashCode != -622460826) {
                if (hashCode == -602412325) {
                    if (str.equals(ConstantUtils.RANK_TYPE_COMMERCE)) {
                        i = 1;
                    }
                }
            } else if (str.equals(ConstantUtils.RANK_TYPE_WEEKSTAR)) {
                i = 0;
            }
            if (i == 0) {
                arrayList.add(RankingWeekStarFragment.newInstance());
            } else if (i == 1) {
                arrayList.add(SJRankingTabFragment.newInstance());
            }
        }
        return arrayList;
    }

    private List<LabelEntity> getLabelList() {
        List<LabelEntity> arrayList = new ArrayList();
        String[] stringArray = getResources().getStringArray(R.array.fq_home_ranking_menu);
        arrayList.add(new LabelEntity(stringArray[0]));
        arrayList.add(new LabelEntity(stringArray[1]));
        ArrayList arrayList2 = this.rankingList;
        if (arrayList2 == null) {
            return arrayList;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object obj = -1;
            int hashCode = str.hashCode();
            if (hashCode != -622460826) {
                if (hashCode == -602412325) {
                    if (str.equals(ConstantUtils.RANK_TYPE_COMMERCE)) {
                        obj = 1;
                    }
                }
            } else if (str.equals(ConstantUtils.RANK_TYPE_WEEKSTAR)) {
                obj = null;
            }
            if (obj == null) {
                arrayList.add(new LabelEntity(stringArray[2]));
            } else if (obj == 1) {
                arrayList.add(new LabelEntity(stringArray[3]));
            }
        }
        return arrayList;
    }

    private void initMagicIndicator(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, final ViewPager viewPager, final List<BaseFragment> list, final List<LabelEntity> list2, int i) {
        viewPager.setAdapter(new HomeMenuTagAdapter(list, list2, fragmentManager));
        fragmentManager = new CommonNavigator(context);
        if (list.size() > 3) {
            fragmentManager.setAdjustMode(false);
        } else {
            fragmentManager.setAdjustMode(true);
        }
        fragmentManager.setAdapter(new CommonNavigatorAdapter() {
            public int getCount() {
                List list = list;
                return list == null ? 0 : list.size();
            }

            public IPagerTitleView getTitleView(Context context, int i) {
                Object scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
                scaleTransitionPagerTitleView.setText(((LabelEntity) list2.get(i)).name);
                scaleTransitionPagerTitleView.setTextSize(20.0f);
                scaleTransitionPagerTitleView.setNormalColor(RankingNewActivity.this.getTabTextNormalColorRes());
                scaleTransitionPagerTitleView.setSelectedColor(RankingNewActivity.this.getTabTextSelectedColorRes(list.size()));
                scaleTransitionPagerTitleView.setOnClickListener(new -$$Lambda$RankingNewActivity$1$KKfWi5XlgiK0xsYSlTNsKzIXWJc(viewPager, i));
                return scaleTransitionPagerTitleView;
            }

            public IPagerIndicator getIndicator(Context context) {
                Object linePagerIndicator = new LinePagerIndicator(context);
                Integer[] numArr = new Integer[1];
                int i = 0;
                numArr[0] = Integer.valueOf(ContextCompat.getColor(RankingNewActivity.this.mContext, R.color.fq_color_transparent));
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
        viewPager.setCurrentItem(i, false);
    }

    private int getTabTextNormalColorRes() {
        return ContextCompat.getColor(this.mContext, R.color.fq_tab_menu_text_color);
    }

    private int getTabTextSelectedColorRes(int i) {
        return ContextCompat.getColor(this.mContext, i == 1 ? R.color.fq_colorTextTitlePrimary : R.color.fq_tab_menu_text_select_color);
    }
}
