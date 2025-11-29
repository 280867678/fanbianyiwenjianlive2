package com.slzhibo.library.ui.activity.mylive;

import android.content.Context;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.WearCenterSpeakMedalFragment;
import com.slzhibo.library.ui.view.widget.DrawableTransitionPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import java.util.ArrayList;
import java.util.List;

public class WearCenterActivity extends BaseActivity {
    private int currentIndex = 0;

    protected BasePresenter createPresenter() {
        return null;
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_wear_center;
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_achieve_wear_center);
        initMagicIndicator(this.mContext, getSupportFragmentManager(), (MagicIndicator) findViewById(R.id.magic_indicator), (ViewPager) findViewById(R.id.view_pager), getFragmentList(), getLabelList(), this.currentIndex);
    }

    private List<BaseFragment> getFragmentList() {
        List<BaseFragment> arrayList = new ArrayList();
        arrayList.add(WearCenterSpeakMedalFragment.newInstance());
        return arrayList;
    }

    private List<LabelEntity> getLabelList() {
        List<LabelEntity> arrayList = new ArrayList();
        for (String labelEntity : getResources().getStringArray(R.array.fq_achieve_wear_center_menu)) {
            arrayList.add(new LabelEntity(labelEntity));
        }
        return arrayList;
    }

    private void initMagicIndicator(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, final ViewPager viewPager, final List<BaseFragment> list, final List<LabelEntity> list2, int i) {
        viewPager.setAdapter(new HomeMenuTagAdapter(list, list2, fragmentManager));
        fragmentManager = new CommonNavigator(context);
        fragmentManager.setAdapter(new CommonNavigatorAdapter() {
            public int getCount() {
                List list = list;
                return list == null ? 0 : list.size();
            }

            public IPagerTitleView getTitleView(Context context, int i) {
                Object drawableTransitionPagerTitleView = new DrawableTransitionPagerTitleView(context);
                drawableTransitionPagerTitleView.setText(((LabelEntity) list2.get(i)).name);
                drawableTransitionPagerTitleView.setTextSize(2, 14.0f);
                drawableTransitionPagerTitleView.setNormalColor(ContextCompat.getColor(context, R.color.fq_tab_menu_text_color));
                drawableTransitionPagerTitleView.setSelectedColor(ContextCompat.getColor(context, R.color.image_color_white));
                drawableTransitionPagerTitleView.setOnClickListener(new -$$Lambda$WearCenterActivity$1$KO-9FTSJ6Ipxcm_5daqTqwmPQ0w(viewPager, i));
                return drawableTransitionPagerTitleView;
            }

            public IPagerIndicator getIndicator(Context context) {
                IPagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                linePagerIndicator.setColors(new Integer[]{Integer.valueOf(ContextCompat.getColor(WearCenterActivity.this.mContext, R.color.fq_color_transparent))});
                linePagerIndicator.setMode(1);
                return linePagerIndicator;
            }
        });
        magicIndicator.setNavigator(fragmentManager);
        ViewPagerHelper.bind(magicIndicator, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i, null);
    }
}
