package com.one.cucumber.p292ui.main;

import android.os.Bundle;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.view.View;
import com.flyco.tablayout.SlidingTabLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.entity.event.JumpEvent;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p292ui.video.AbstractC10552d;
import com.one.cucumber.p292ui.video.CustomScrollViewPager;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.main.ShortVideoHomeFeatureListFragment */
/* loaded from: classes4.dex */
public class ShortVideoHomeFeatureListFragment extends BaseFragment implements AbstractC10552d {

    /* renamed from: a */
    private CustomScrollViewPager f32644a;

    /* renamed from: c */
    private ShortVideoLatestFragment f32646c;

    /* renamed from: d */
    private ShortVideoMostPlayedFragment f32647d;

    /* renamed from: e */
    private SlidingTabLayout f32648e;

    /* renamed from: b */
    private List<Fragment> f32645b = new ArrayList();

    /* renamed from: f */
    private String[] f32649f = {"", ""};

    /* renamed from: g */
    private boolean f32650g = false;

    @Override // com.one.cucumber.p292ui.video.AbstractC10552d
    /* renamed from: a */
    public boolean mo36858a() {
        return false;
    }

    public void onEventMainThread(JumpEvent jumpEvent) {
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        String[] strArr = this.f32649f;
        strArr[0] = "最新短片";
        strArr[1] = "播放最多";
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_short_video_feature_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32648e = (SlidingTabLayout) findViewById(C8607R.C8610id.st_tab);
        this.f32644a = (CustomScrollViewPager) findViewById(C8607R.C8610id.viewPager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        initView();
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        this.f32646c = ShortVideoLatestFragment.m39304a();
        this.f32647d = new ShortVideoMostPlayedFragment();
        this.f32645b.add(this.f32646c);
        this.f32645b.add(this.f32647d);
        this.f32644a.setAdapter(new C9777a(getChildFragmentManager()));
        this.f32644a.setOffscreenPageLimit(this.f32645b.size());
        this.f32644a.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.main.ShortVideoHomeFeatureListFragment.1
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                C8967c.m41225a(C8987b.C9015e.C9016a.f29711b);
            }
        });
        this.f32648e.setViewPager(this.f32644a);
        if (ShortVideoHomeFragment.f32653a) {
            this.f32644a.setCurrentItem(1);
        } else if (this.f32650g) {
            this.f32644a.setCurrentItem(1);
        } else {
            this.f32644a.setCurrentItem(0);
        }
        ShortVideoHomeFragment.f32653a = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.ui.main.ShortVideoHomeFeatureListFragment$a */
    /* loaded from: classes4.dex */
    public class C9777a extends FragmentPagerAdapter {
        public C9777a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return ShortVideoHomeFeatureListFragment.this.f32645b.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return ShortVideoHomeFeatureListFragment.this.f32649f[i];
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) ShortVideoHomeFeatureListFragment.this.f32645b.get(i);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    /* renamed from: a */
    public void m39313a(boolean z) {
        CustomScrollViewPager customScrollViewPager = this.f32644a;
        if (customScrollViewPager != null) {
            ShortVideoHomeFragment.f32653a = false;
            customScrollViewPager.setCurrentItem(1);
            this.f32650g = z;
        }
    }
}
