package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import com.blmvl.blvl.activity.MyIncomeActivity;
import com.blmvl.blvl.fragment.PromoteIncomeFragment;
import com.blmvl.blvl.fragment.VideoIncomeFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.comod.view.magicindicator.ext.titles.ScaleTransitionPagerTitleView;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p148b.p149a.ViewPagerHelper;
import p067e.p130f.p148b.p149a.p151e.UIUtil;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;

/* loaded from: classes.dex */
public class MyIncomeActivity extends AbsActivity {

    /* renamed from: b */
    public MagicIndicator f616b;

    /* renamed from: c */
    public MyViewPager f617c;

    /* renamed from: d */
    public List<String> f618d = null;

    /* renamed from: e */
    public int f619e = 0;

    /* renamed from: com.blmvl.blvl.activity.MyIncomeActivity$a */
    /* loaded from: classes.dex */
    public class C0645a extends CommonNavigatorAdapter {
        public C0645a() {
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo8987a() {
            if (MyIncomeActivity.this.f618d == null) {
                return 0;
            }
            return MyIncomeActivity.this.f618d.size();
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: b */
        public float mo8982b(Context context, int i) {
            return 1.0f;
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo8985a(Context context, final int i) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText((CharSequence) MyIncomeActivity.this.f618d.get(i));
            scaleTransitionPagerTitleView.setTextSize(16.0f);
            scaleTransitionPagerTitleView.setNormalColor(MyIncomeActivity.this.getResources().getColor(R.color.color_666));
            scaleTransitionPagerTitleView.setSelectedColor(MyIncomeActivity.this.getResources().getColor(R.color.color_d7ab64));
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MyIncomeActivity.C0645a.this.m21010a(i, view);
                }
            });
            return scaleTransitionPagerTitleView;
        }

        /* renamed from: a */
        public /* synthetic */ void m21010a(int i, View view) {
            MyIncomeActivity.this.f617c.setCurrentItem(i);
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo8986a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setMode(2);
            linePagerIndicator.setLineHeight(UIUtil.m8988a(context, 3.0d));
            linePagerIndicator.setLineWidth(UIUtil.m8988a(context, 16.0d));
            linePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            linePagerIndicator.setEndInterpolator(new DecelerateInterpolator(1.5f));
            linePagerIndicator.setColors(Integer.valueOf(MyIncomeActivity.this.getResources().getColor(R.color.color_d7ab64)));
            return linePagerIndicator;
        }
    }

    /* renamed from: G */
    public final void m21018G() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(VideoIncomeFragment.newInstance());
        arrayList.add(PromoteIncomeFragment.newInstance());
        this.f617c.setAdapter(new CommonPagerAdapter(getSupportFragmentManager(), arrayList));
    }

    /* renamed from: N */
    public final void m21017N() {
        this.f618d = new ArrayList();
        this.f618d.add(CustomWordUtil.m9463a((int) R.string.str_video_income));
        this.f618d.add(CustomWordUtil.m9463a((int) R.string.str_promote_income));
    }

    /* renamed from: Q */
    public final void m21016Q() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdjustMode(true);
            commonNavigator.setAdapter(new C0645a());
            this.f616b.setNavigator(commonNavigator);
            LinearLayout titleContainer = commonNavigator.getTitleContainer();
            titleContainer.setShowDividers(2);
            titleContainer.setDividerPadding(DpUtil.m9101a(this, 15));
            titleContainer.setDividerDrawable(getResources().getDrawable(R.drawable.vertical_line_color_ccc));
            ViewPagerHelper.m8992a(this.f616b, this.f617c);
            this.f617c.setCurrentItem(this.f619e);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: R */
    public final void m21015R() {
        this.f616b = (MagicIndicator) findViewById(R.id.indicator);
        this.f617c = (MyViewPager) findViewById(R.id.viewPager);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_my_income;
    }

    /* renamed from: a */
    public static void m21014a(Context context, int i) {
        Intent intent = new Intent(context, MyIncomeActivity.class);
        intent.putExtra("index", i);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_my_income));
        m21292c(getString(R.string.str_withdraw_record));
        this.f619e = getIntent().getIntExtra("index", 0);
        m21015R();
        findViewById(R.id.tv_sub_title).setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyIncomeActivity.this.m21013a(view);
            }
        });
        m21017N();
        m21018G();
        m21016Q();
        LogUtil.m9410a("BL_MY_INCOME_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void m21013a(View view) {
        WithdrawRecordActivity.m20615a(this);
    }
}
