package com.wasai.apk.activity;

import android.support.p025v4.view.ViewPager;
import android.view.View;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.fragment.VipFragment;
import com.wasai.apk.view.tab.FragmentParamBuilder;
import com.wasai.apk.view.tab.LabelViewHolder;
import com.wasai.apk.view.tab.TabFragmentAdapter;
import com.wasai.apk.view.tab.TabPagerLayout;

/* loaded from: classes2.dex */
public class VipActivity extends BaseActivity {
    @Override // com.wasai.apk.base.BaseActivity
    public boolean isImmersionBarEnabled() {
        return true;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_vip);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        ViewPager viewPager = (ViewPager) findViewById(R.id.content_vp);
        TabPagerLayout tabPagerLayout = (TabPagerLayout) findViewById(R.id.vip_tab);
        new TabFragmentAdapter(getSupportFragmentManager(), viewPager).m3431a(FragmentParamBuilder.m3451a().m3447a("普通VIP").m3448a(VipFragment.class).m3449a(new LabelViewHolder(tabPagerLayout)).m3445c(), FragmentParamBuilder.m3451a().m3447a("超级VIP").m3448a(VipFragment.class).m3449a(new LabelViewHolder(tabPagerLayout)).m3445c());
        tabPagerLayout.m3461a(viewPager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        AppManager.m4489h().m4485l();
    }
}
