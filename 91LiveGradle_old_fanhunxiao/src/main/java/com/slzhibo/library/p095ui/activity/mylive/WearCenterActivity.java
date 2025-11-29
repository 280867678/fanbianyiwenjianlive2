package com.slzhibo.library.p095ui.activity.mylive;

import android.content.Context;
import android.os.Bundle;
import android.support.p002v4.app.FragmentManager;
import android.support.p002v4.content.ContextCompat;
import android.support.p002v4.view.ViewPager;
import android.view.View;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.p095ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.p095ui.fragment.WearCenterSpeakMedalFragment;
import com.slzhibo.library.p095ui.view.widget.DrawableTransitionPagerTitleView;
import com.slzhibo.library.p095ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.activity.mylive.WearCenterActivity */
public class WearCenterActivity extends BaseActivity {
    private int currentIndex = 0;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public BasePresenter createPresenter() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R$layout.fq_activity_wear_center;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(R$string.fq_achieve_wear_center);
        initMagicIndicator(this.mContext, getSupportFragmentManager(), (MagicIndicator) findViewById(R$id.magic_indicator), (ViewPager) findViewById(R$id.view_pager), getFragmentList(), getLabelList(), this.currentIndex);
    }

    private List<BaseFragment> getFragmentList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(WearCenterSpeakMedalFragment.newInstance());
        return arrayList;
    }

    private List<LabelEntity> getLabelList() {
        ArrayList arrayList = new ArrayList();
        for (String str : getResources().getStringArray(R$array.fq_achieve_wear_center_menu)) {
            arrayList.add(new LabelEntity(str));
        }
        return arrayList;
    }

    private void initMagicIndicator(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, final ViewPager viewPager, final List<BaseFragment> list, final List<LabelEntity> list2, int i) {
        viewPager.setAdapter(new HomeMenuTagAdapter(list, list2, fragmentManager));
        CommonNavigator commonNavigator = new CommonNavigator(context);
        commonNavigator.setAdapter(new CommonNavigatorAdapter() {
            /* class com.slzhibo.library.p095ui.activity.mylive.WearCenterActivity.C30811 */

            @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public int getCount() {
                List list = list;
                if (list == null) {
                    return 0;
                }
                return list.size();
            }

            @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerTitleView getTitleView(Context context, int i) {
                DrawableTransitionPagerTitleView drawableTransitionPagerTitleView = new DrawableTransitionPagerTitleView(context);
                drawableTransitionPagerTitleView.setText(((LabelEntity) list2.get(i)).name);
                drawableTransitionPagerTitleView.setTextSize(2, 14.0f);
                drawableTransitionPagerTitleView.setNormalColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_color));
                drawableTransitionPagerTitleView.setSelectedColor(ContextCompat.getColor(context, R$color.image_color_white));
                drawableTransitionPagerTitleView.setOnClickListener(new View.OnClickListener(i) {
                    /* class com.slzhibo.library.p095ui.activity.mylive.$$Lambda$WearCenterActivity$1$P8AA_S0E8ORJU57d9MObCRMyz80 */
                    private final /* synthetic */ int f$1;

                    {
                        this.f$1 = r2;
                    }

                    public final void onClick(View view) {
                        ViewPager.this.setCurrentItem(this.f$1, false);
                    }
                });
                return drawableTransitionPagerTitleView;
            }

            @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerIndicator getIndicator(Context context) {
                LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(((BaseActivity) WearCenterActivity.this).mContext, R$color.fq_color_transparent)));
                linePagerIndicator.setMode(1);
                return linePagerIndicator;
            }
        });
        magicIndicator.setNavigator(commonNavigator);
        ViewPagerHelper.bind(magicIndicator, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i, false);
    }
}
