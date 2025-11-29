package com.fanchen.imovie.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.view.NoScrollViewPager;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes.dex */
public abstract class BaseTabActivity extends BaseToolbarActivity {
    public TabLayout mSlidingTab;
    public NoScrollViewPager mViewPager;

    /* renamed from: a */
    public abstract PagerAdapter m31588a(FragmentManager fragmentManager);

    @Override // com.fanchen.imovie.base.BaseToolbarActivity, com.fanchen.imovie.base.BaseActivity
    /* renamed from: a */
    public void mo10678a(Bundle bundle, LayoutInflater layoutInflater) {
        super.mo10678a(bundle, layoutInflater);
        PagerAdapter a = m31588a(getSupportFragmentManager());
        if (!checkTabViewNull()) {
            this.mViewPager.setAdapter(a);
            this.mViewPager.setOffscreenPageLimit(a.mo8677a());
            this.mSlidingTab.setupWithViewPager(this.mViewPager);
            this.mSlidingTab.setTabMode(m31587a(a));
        }
    }

    public boolean checkTabViewNull() {
        return this.mSlidingTab == null || this.mViewPager == null;
    }

    @Override // com.fanchen.imovie.base.BaseActivity
    /* renamed from: g */
    public int mo10656g() {
        return R.layout.activity_tab_pager;
    }

    public TabLayout getSlidingTab() {
        return this.mSlidingTab;
    }

    public ViewPager getViewPager() {
        return this.mViewPager;
    }

    /* renamed from: a */
    public int m31587a(PagerAdapter pagerAdapter) {
        return pagerAdapter.mo8677a() < 5 ? 1 : 0;
    }
}
