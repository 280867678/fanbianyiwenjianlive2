package com.one.cucumber.agent.agencyPayment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.view.View;
import com.flyco.tablayout.SlidingTabLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.p292ui.video.CustomScrollViewPager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class AgencyRechargeFeedbackActivity extends BaseActivity {
    public static String FEEDBACK_TYPE = "feedback_type";
    public static final String PACKAGE_TYPE = "package_type";
    public static final long TIME_INTERVAL = 1000;
    private static long mLastClickTime;
    private AgentMyFeedbackListFragment agencyFeedbackListFragment;
    private AgencySubmitRechargeFeedbackFragment agencyRechargeFeedbackFragment;
    private List<Fragment> mFragmentLists;
    private SlidingTabLayout mStTab;
    CustomScrollViewPager mViewPager;
    private List<String> titleList = new ArrayList();
    private String[] mTitles = {"", ""};

    public static void startActivity(Context context, int i, int i2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - mLastClickTime > 1000) {
            mLastClickTime = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putInt("package_type", i);
            bundle.putInt(FEEDBACK_TYPE, i2);
            Intent intent = new Intent();
            intent.setClass(context, AgencyRechargeFeedbackActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    public static void startActivity(Context context, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - mLastClickTime > 1000) {
            mLastClickTime = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putInt("package_type", i);
            bundle.putInt(FEEDBACK_TYPE, 1);
            Intent intent = new Intent();
            intent.setClass(context, AgencyRechargeFeedbackActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_agency_recharge_feedback;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.mViewPager = (CustomScrollViewPager) findViewById(C8607R.C8610id.viewPager);
        this.mStTab = (SlidingTabLayout) findViewById(C8607R.C8610id.st_tab);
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
        Bundle extras = getIntent().getExtras();
        int i = extras.getInt("package_type");
        int i2 = extras.getInt(FEEDBACK_TYPE);
        this.mTitles[0] = getResources().getString(C8607R.string.pay_txt_recharge_feedback);
        this.mTitles[1] = getResources().getString(C8607R.string.pay_txt_myself_pay_feedback);
        this.mFragmentLists = new ArrayList();
        if (this.agencyRechargeFeedbackFragment == null) {
            this.agencyRechargeFeedbackFragment = AgencySubmitRechargeFeedbackFragment.newInstance(i, i2);
            this.mFragmentLists.add(this.agencyRechargeFeedbackFragment);
        }
        if (this.agencyFeedbackListFragment == null) {
            this.agencyFeedbackListFragment = new AgentMyFeedbackListFragment();
            this.mFragmentLists.add(this.agencyFeedbackListFragment);
        }
        this.mViewPager.setAdapter(new MyPagerAdapter(getSupportFragmentManager()));
        this.mStTab.setViewPager(this.mViewPager);
        this.mViewPager.setOffscreenPageLimit(this.titleList.size());
    }

    /* loaded from: classes4.dex */
    private class MyPagerAdapter extends FragmentPagerAdapter {
        public MyPagerAdapter(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return AgencyRechargeFeedbackActivity.this.mFragmentLists.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return AgencyRechargeFeedbackActivity.this.mTitles[i];
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) AgencyRechargeFeedbackActivity.this.mFragmentLists.get(i);
        }
    }
}
