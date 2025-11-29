package com.slzhibo.library.ui.activity.mylive;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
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
import com.slzhibo.library.ui.fragment.ConsumeFragment;
import com.slzhibo.library.ui.fragment.IncomeFragment;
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

public class IncomeRecordActivity extends BaseActivity {
    private boolean isAuth = false;

    protected BasePresenter createPresenter() {
        return null;
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_income_record;
    }

    public void initView(Bundle bundle) {
        setTitle(getString(R.string.fq_my_live_income_record));
        this.isAuth = getIntent().getBooleanExtra(ConstantUtils.IS_AUTH, false);
        initMagicIndicator(this.mContext, getSupportFragmentManager(), (MagicIndicator) findViewById(R.id.magic_indicator), (ViewPager) findViewById(R.id.view_pager), getFragmentList(), getLabelList(), 0);
    }

    public void initListener() {
        super.initListener();
        findViewById(R.id.ctv_back).setOnClickListener(new -$$Lambda$IncomeRecordActivity$lMQE6zmfA5TgK6FEgr43g5dW46s());
    }

    public /* synthetic */ void lambda$initListener$0$IncomeRecordActivity(View view) {
        onBackPressed();
    }

    private List<BaseFragment> getFragmentList() {
        List<BaseFragment> arrayList = new ArrayList();
        if (this.isAuth) {
            arrayList.add(IncomeFragment.newInstance());
        }
        arrayList.add(ConsumeFragment.newInstance());
        return arrayList;
    }

    private List<LabelEntity> getLabelList() {
        List<LabelEntity> arrayList = new ArrayList();
        if (this.isAuth) {
            arrayList.add(new LabelEntity(getString(R.string.fq_my_live_income_detail)));
        }
        arrayList.add(new LabelEntity(getString(R.string.fq_my_live_consume_detail)));
        return arrayList;
    }

    private void initMagicIndicator(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, final ViewPager viewPager, final List<BaseFragment> list, final List<LabelEntity> list2, int i) {
        magicIndicator.setBackgroundColor(ContextCompat.getColor(context, R.color.fq_colorWhite));
        viewPager.setAdapter(new HomeMenuTagAdapter(list, list2, fragmentManager));
        fragmentManager = new CommonNavigator(context);
        fragmentManager.setAdjustMode(true);
        fragmentManager.setAdapter(new CommonNavigatorAdapter() {
            public int getCount() {
                List list = list;
                return list == null ? 0 : list.size();
            }

            public IPagerTitleView getTitleView(Context context, int i) {
                Object simplePagerTitleView = new SimplePagerTitleView(context);
                simplePagerTitleView.setText(((LabelEntity) list2.get(i)).name);
                simplePagerTitleView.setTextSize(18.0f);
                simplePagerTitleView.setNormalColor(ContextCompat.getColor(context, R.color.fq_tab_menu_text_color));
                simplePagerTitleView.setSelectedColor(ContextCompat.getColor(context, list.size() == 1 ? R.color.fq_colorTextTitlePrimary : R.color.fq_tab_menu_text_select_color));
                simplePagerTitleView.setOnClickListener(new -$$Lambda$IncomeRecordActivity$1$XnajGLVeOGmx8kNuqc1hzUMRlZs(viewPager, i));
                return simplePagerTitleView;
            }

            public IPagerIndicator getIndicator(Context context) {
                Object linePagerIndicator = new LinePagerIndicator(context);
                Integer[] numArr = new Integer[1];
                int i = 0;
                numArr[0] = Integer.valueOf(ContextCompat.getColor(IncomeRecordActivity.this.mContext, R.color.fq_tab_menu_text_select_color));
                linePagerIndicator.setColors(numArr);
                linePagerIndicator.setLineHeight((float) ConvertUtils.dp2px(2.0f));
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
}
