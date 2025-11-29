package com.one.cucumber.p292ui.main;

import android.os.Bundle;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.view.View;
import android.widget.ImageView;
import com.flyco.tablayout.SlidingTabLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.main.CommunitySecondBegNumberListFragment */
/* loaded from: classes4.dex */
public class CommunitySecondBegNumberListFragment extends BaseFragment {

    /* renamed from: a */
    public static final int f32275a = 1;

    /* renamed from: b */
    public static final int f32276b = 2;

    /* renamed from: c */
    public static final int f32277c = 3;

    /* renamed from: d */
    private ViewPager f32278d;

    /* renamed from: e */
    private SlidingTabLayout f32279e;

    /* renamed from: f */
    private String[] f32280f;

    /* renamed from: g */
    private List<Fragment> f32281g = new ArrayList();

    /* renamed from: h */
    private ImageView f32282h;

    /* renamed from: a */
    public static CommunitySecondBegNumberListFragment m39599a() {
        return new CommunitySecondBegNumberListFragment();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_community_second_begnumber_list;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.img_back);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.img_back && getActivity() != null) {
            getActivity().finish();
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32278d = (ViewPager) findViewById(C8607R.C8610id.viewPager);
        this.f32279e = (SlidingTabLayout) findViewById(C8607R.C8610id.st_tab);
        this.f32282h = (ImageView) findViewById(C8607R.C8610id.img_back);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView();
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        this.f32280f = new String[]{getString(C8607R.string.title_number_all), getString(C8607R.string.title_number_success), getString(C8607R.string.title_number_ing)};
        this.f32279e.setFocusable(true);
        this.f32279e.setFocusableInTouchMode(true);
        this.f32279e.requestFocus();
        this.f32281g.add(CommunitySecondLevelStartMovFragment.m39583a(5, 1));
        this.f32281g.add(CommunitySecondLevelStartMovFragment.m39583a(5, 2));
        this.f32281g.add(CommunitySecondLevelStartMovFragment.m39583a(5, 3));
        this.f32278d.setAdapter(new C9661a(getChildFragmentManager()));
        this.f32279e.setViewPager(this.f32278d);
        this.f32278d.setOffscreenPageLimit(this.f32281g.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.ui.main.CommunitySecondBegNumberListFragment$a */
    /* loaded from: classes4.dex */
    public class C9661a extends FragmentPagerAdapter {
        public C9661a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return CommunitySecondBegNumberListFragment.this.f32281g.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return CommunitySecondBegNumberListFragment.this.f32280f[i];
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) CommunitySecondBegNumberListFragment.this.f32281g.get(i);
        }
    }
}
