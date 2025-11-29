package com.slzhibo.library.ui.activity.mylive;

import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.content.ContextCompat;
import android.support.p001v4.view.ViewPager;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.ConsumeFragment;
import com.slzhibo.library.ui.fragment.IncomeFragment;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;
import p067e.blankj.utilcode.util.ConvertUtils;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.widget.magicindicator.C5903c;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;

/* renamed from: com.slzhibo.library.ui.activity.mylive.IncomeRecordActivity */
/* loaded from: classes2.dex */
public class IncomeRecordActivity extends BaseActivity {

    /* renamed from: n */
    public boolean f5323n = false;

    /* renamed from: com.slzhibo.library.ui.activity.mylive.IncomeRecordActivity$a */
    /* loaded from: classes2.dex */
    public class C2142a extends CommonNavigatorAdapter {

        /* renamed from: b */
        public final /* synthetic */ List f5324b;

        /* renamed from: c */
        public final /* synthetic */ List f5325c;

        /* renamed from: d */
        public final /* synthetic */ ViewPager f5326d;

        public C2142a(List list, List list2, ViewPager viewPager) {
            this.f5324b = list;
            this.f5325c = list2;
            this.f5326d = viewPager;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo2074a() {
            List list = this.f5324b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo2072a(Context context, final int i) {
            SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
            simplePagerTitleView.setText(((LabelEntity) this.f5325c.get(i)).name);
            simplePagerTitleView.setTextSize(18.0f);
            simplePagerTitleView.setNormalColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_color));
            simplePagerTitleView.setSelectedColor(ContextCompat.getColor(context, this.f5324b.size() == 1 ? R$color.fq_colorTextTitlePrimary : R$color.fq_tab_menu_text_select_color));
            final ViewPager viewPager = this.f5326d;
            simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.c1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewPager.this.setCurrentItem(i, false);
                }
            });
            return simplePagerTitleView;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo2073a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            int i = 0;
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(IncomeRecordActivity.this.f4601c, R$color.fq_tab_menu_text_select_color)));
            linePagerIndicator.setLineHeight(ConvertUtils.m10356a(2.0f));
            linePagerIndicator.setLineWidth(ConvertUtils.m10356a(30.0f));
            linePagerIndicator.setRoundRadius(ConvertUtils.m10356a(3.0f));
            linePagerIndicator.setMode(2);
            if (this.f5324b.size() <= 1) {
                i = 4;
            }
            linePagerIndicator.setVisibility(i);
            return linePagerIndicator;
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_income_record;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        findViewById(R$id.ctv_back).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IncomeRecordActivity.this.m17466a(view);
            }
        });
    }

    /* renamed from: h0 */
    public final List<BaseFragment> m17464h0() {
        ArrayList arrayList = new ArrayList();
        if (this.f5323n) {
            arrayList.add(IncomeFragment.newInstance());
        }
        arrayList.add(ConsumeFragment.newInstance());
        return arrayList;
    }

    /* renamed from: i0 */
    public final List<LabelEntity> m17463i0() {
        ArrayList arrayList = new ArrayList();
        if (this.f5323n) {
            arrayList.add(new LabelEntity(getString(R$string.fq_my_live_income_detail)));
        }
        arrayList.add(new LabelEntity(getString(R$string.fq_my_live_consume_detail)));
        return arrayList;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setTitle(getString(R$string.fq_my_live_income_record));
        this.f5323n = getIntent().getBooleanExtra(ConstantUtils.IS_AUTH, false);
        m17467a(this.f4601c, getSupportFragmentManager(), (MagicIndicator) findViewById(R$id.magic_indicator), (ViewPager) findViewById(R$id.view_pager), m17464h0(), m17463i0(), 0);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z */
    public BasePresenter mo17085z() {
        return null;
    }

    /* renamed from: a */
    public /* synthetic */ void m17466a(View view) {
        onBackPressed();
    }

    /* renamed from: a */
    public final void m17467a(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, ViewPager viewPager, List<BaseFragment> list, List<LabelEntity> list2, int i) {
        magicIndicator.setBackgroundColor(ContextCompat.getColor(context, R$color.fq_colorWhite));
        viewPager.setAdapter(new HomeMenuTagAdapter(list, list2, fragmentManager));
        CommonNavigator commonNavigator = new CommonNavigator(context);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setAdapter(new C2142a(list, list2, viewPager));
        magicIndicator.setNavigator(commonNavigator);
        C5903c.m2079a(magicIndicator, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i, false);
    }
}
