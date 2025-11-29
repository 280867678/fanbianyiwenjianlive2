package com.one.cucumber.p292ui.vip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.view.View;
import android.widget.TextView;
import com.flyco.tablayout.SlidingTabLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.vip.UserConsumptionRecordActivity */
/* loaded from: classes4.dex */
public class UserConsumptionRecordActivity extends BaseActivity {

    /* renamed from: b */
    public static final long f35902b = 1000;

    /* renamed from: c */
    public static final String f35903c = "type";

    /* renamed from: j */
    private static long f35904j;

    /* renamed from: a */
    ViewPager f35905a;

    /* renamed from: d */
    private SlidingTabLayout f35906d;

    /* renamed from: e */
    private List<Fragment> f35907e;

    /* renamed from: f */
    private RechargeRecordListFragment f35908f;

    /* renamed from: g */
    private CoinRecordListFragment f35909g;

    /* renamed from: h */
    private List<String> f35910h = new ArrayList();

    /* renamed from: i */
    private String[] f35911i = {"", ""};

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_user_consumption_record;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        TextView textView = (TextView) findViewById(C8607R.C8610id.tv_title);
        textView.setText(C8607R.string.txt_income_detail);
        textView.setVisibility(0);
        this.f35905a = (ViewPager) findViewById(C8607R.C8610id.viewPager);
        this.f35906d = (SlidingTabLayout) findViewById(C8607R.C8610id.st_tab);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.iv_back) {
            finish();
        }
    }

    /* renamed from: a */
    public static void m36812a(Context context, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f35904j > 1000) {
            f35904j = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            Intent intent = new Intent();
            intent.setClass(context, UserConsumptionRecordActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        int i = getIntent().getExtras().getInt("type");
        this.f35907e = new ArrayList();
        this.f35911i[0] = getResources().getString(C8607R.string.txt_recharge_record);
        if (this.f35908f == null) {
            this.f35908f = RechargeRecordListFragment.m36817a(i);
            this.f35907e.add(this.f35908f);
        }
        if (i == 0) {
            this.f35911i[1] = getResources().getString(C8607R.string.balance_record);
            if (this.f35909g == null) {
                this.f35909g = new CoinRecordListFragment();
                this.f35907e.add(this.f35909g);
            }
        } else {
            this.f35906d.setVisibility(8);
        }
        this.f35905a.setAdapter(new C10576a(getSupportFragmentManager()));
        this.f35906d.setViewPager(this.f35905a);
        this.f35905a.setOffscreenPageLimit(this.f35910h.size());
    }

    /* renamed from: com.one.cucumber.ui.vip.UserConsumptionRecordActivity$a */
    /* loaded from: classes4.dex */
    private class C10576a extends FragmentPagerAdapter {
        public C10576a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return UserConsumptionRecordActivity.this.f35907e.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return UserConsumptionRecordActivity.this.f35911i[i];
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) UserConsumptionRecordActivity.this.f35907e.get(i);
        }
    }
}
