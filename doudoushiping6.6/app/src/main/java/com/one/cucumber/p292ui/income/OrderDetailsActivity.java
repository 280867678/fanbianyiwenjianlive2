package com.one.cucumber.p292ui.income;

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

/* renamed from: com.one.cucumber.ui.income.OrderDetailsActivity */
/* loaded from: classes4.dex */
public class OrderDetailsActivity extends BaseActivity {

    /* renamed from: a */
    ViewPager f31875a;

    /* renamed from: b */
    private SlidingTabLayout f31876b;

    /* renamed from: c */
    private List<Fragment> f31877c;

    /* renamed from: d */
    private IncomeRecordListFragment f31878d;

    /* renamed from: e */
    private CashWithdrawalListFragment f31879e;

    /* renamed from: f */
    private List<String> f31880f = new ArrayList();

    /* renamed from: g */
    private String[] f31881g = {"", ""};

    /* renamed from: a */
    public static void m39847a(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, OrderDetailsActivity.class);
        context.startActivity(intent);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_order_details;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        TextView textView = (TextView) findViewById(C8607R.C8610id.tv_title);
        textView.setText(C8607R.string.txt_withdraw_order);
        textView.setVisibility(0);
        this.f31875a = (ViewPager) findViewById(C8607R.C8610id.viewPager);
        this.f31876b = (SlidingTabLayout) findViewById(C8607R.C8610id.st_tab);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.iv_back) {
            finish();
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f31881g[1] = getResources().getString(C8607R.string.withdrawals_record);
        this.f31877c = new ArrayList();
        if (this.f31879e == null) {
            this.f31879e = new CashWithdrawalListFragment();
            this.f31877c.add(this.f31879e);
        }
        this.f31876b.setVisibility(8);
        this.f31875a.setAdapter(new C9543a(getSupportFragmentManager()));
        this.f31876b.setViewPager(this.f31875a);
        this.f31875a.setOffscreenPageLimit(this.f31880f.size());
    }

    /* renamed from: com.one.cucumber.ui.income.OrderDetailsActivity$a */
    /* loaded from: classes4.dex */
    private class C9543a extends FragmentPagerAdapter {
        public C9543a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return OrderDetailsActivity.this.f31877c.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return OrderDetailsActivity.this.f31881g[i];
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) OrderDetailsActivity.this.f31877c.get(i);
        }
    }
}
