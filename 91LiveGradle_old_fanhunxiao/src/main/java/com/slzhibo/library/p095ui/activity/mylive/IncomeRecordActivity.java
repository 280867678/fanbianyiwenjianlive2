package com.slzhibo.library.p095ui.activity.mylive;

import android.content.Context;
import android.os.Bundle;
import android.support.p002v4.app.FragmentManager;
import android.support.p002v4.content.ContextCompat;
import android.support.p002v4.view.ViewPager;
import android.view.View;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.p095ui.activity.mylive.IncomeRecordActivity;
import com.slzhibo.library.p095ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.p095ui.fragment.ConsumeFragment;
import com.slzhibo.library.p095ui.fragment.IncomeFragment;
import com.slzhibo.library.p095ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.activity.mylive.IncomeRecordActivity */
public class IncomeRecordActivity extends BaseActivity {
    private boolean isAuth = false;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public BasePresenter createPresenter() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R$layout.fq_activity_income_record;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setTitle(getString(R$string.fq_my_live_income_record));
        this.isAuth = getIntent().getBooleanExtra(ConstantUtils.IS_AUTH, false);
        initMagicIndicator(this.mContext, getSupportFragmentManager(), (MagicIndicator) findViewById(R$id.magic_indicator), (ViewPager) findViewById(R$id.view_pager), getFragmentList(), getLabelList(), 0);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        findViewById(R$id.ctv_back).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.activity.mylive.$$Lambda$IncomeRecordActivity$lMQE6zmfA5TgK6FEgr43g5dW46s */

            public final void onClick(View view) {
                IncomeRecordActivity.this.lambda$initListener$0$IncomeRecordActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$IncomeRecordActivity(View view) {
        onBackPressed();
    }

    private List<BaseFragment> getFragmentList() {
        ArrayList arrayList = new ArrayList();
        if (this.isAuth) {
            arrayList.add(IncomeFragment.newInstance());
        }
        arrayList.add(ConsumeFragment.newInstance());
        return arrayList;
    }

    private List<LabelEntity> getLabelList() {
        ArrayList arrayList = new ArrayList();
        if (this.isAuth) {
            arrayList.add(new LabelEntity(getString(R$string.fq_my_live_income_detail)));
        }
        arrayList.add(new LabelEntity(getString(R$string.fq_my_live_consume_detail)));
        return arrayList;
    }

    private void initMagicIndicator(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, final ViewPager viewPager, final List<BaseFragment> list, final List<LabelEntity> list2, int i) {
        magicIndicator.setBackgroundColor(ContextCompat.getColor(context, R$color.fq_colorWhite));
        viewPager.setAdapter(new HomeMenuTagAdapter(list, list2, fragmentManager));
        CommonNavigator commonNavigator = new CommonNavigator(context);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setAdapter(new CommonNavigatorAdapter() {
            /* class com.slzhibo.library.p095ui.activity.mylive.IncomeRecordActivity.C30521 */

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
                SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
                simplePagerTitleView.setText(((LabelEntity) list2.get(i)).name);
                simplePagerTitleView.setTextSize(18.0f);
                simplePagerTitleView.setNormalColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_color));
                simplePagerTitleView.setSelectedColor(ContextCompat.getColor(context, list.size() == 1 ? R$color.fq_colorTextTitlePrimary : R$color.fq_tab_menu_text_select_color));
                simplePagerTitleView.setOnClickListener(new View.OnClickListener(i) {
                    /* class com.slzhibo.library.p095ui.activity.mylive.$$Lambda$IncomeRecordActivity$1$fdtzal5fvZKXZ218TNnaraBhXuc */
                    private final /* synthetic */ int f$1;

                    {
                        this.f$1 = r2;
                    }

                    public final void onClick(View view) {
                        IncomeRecordActivity.C30521.lambda$getTitleView$0(ViewPager.this, this.f$1, view);
                    }
                });
                return simplePagerTitleView;
            }

            @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerIndicator getIndicator(Context context) {
                LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                int i = 0;
                linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(((BaseActivity) IncomeRecordActivity.this).mContext, R$color.fq_tab_menu_text_select_color)));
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
        magicIndicator.setNavigator(commonNavigator);
        ViewPagerHelper.bind(magicIndicator, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i, false);
    }
}
