package com.one.cucumber.p292ui.main;

import android.os.Bundle;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.JumpEvent;
import com.one.cucumber.p292ui.mine.UserSpaceFragment;
import com.one.cucumber.p292ui.video.AbstractC10552d;
import com.one.cucumber.p292ui.video.CustomScrollViewPager;
import com.one.cucumber.utils.C10633an;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.main.ShortVideoHomeFragment */
/* loaded from: classes4.dex */
public class ShortVideoHomeFragment extends BaseFragment implements AbstractC10552d {

    /* renamed from: a */
    public static boolean f32653a;

    /* renamed from: b */
    private CustomScrollViewPager f32654b;

    /* renamed from: c */
    private List<Fragment> f32655c = new ArrayList();

    /* renamed from: d */
    private ShortVideoRecommendFeaturePageFragment f32656d;

    /* renamed from: e */
    private UserSpaceFragment f32657e;

    /* renamed from: f */
    private int f32658f;

    public void onEventMainThread(JumpEvent jumpEvent) {
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_short_video;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32654b = (CustomScrollViewPager) findViewById(C8607R.C8610id.viewPager);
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
        this.f32656d = new ShortVideoRecommendFeaturePageFragment();
        UserInfoBean l = C10633an.m36595a().m36558l();
        this.f32657e = UserSpaceFragment.m38658a();
        this.f32655c.add(this.f32656d);
        if (l != null) {
            this.f32655c.add(this.f32657e);
        }
        this.f32654b.setAdapter(new C9780a(getChildFragmentManager()));
        this.f32654b.setOffscreenPageLimit(this.f32655c.size());
        this.f32654b.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.main.ShortVideoHomeFragment.1
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                ShortVideoHomeFragment.this.f32658f = i;
                ShortVideoHomeFragment.this.f32656d.m39251a(ShortVideoHomeFragment.this.f32658f);
                if (i == 1) {
                    ShortVideoHomeFragment.this.f32656d.m39241d();
                    if (!TextUtils.isEmpty(ShortVideoHomeFragment.this.f32656d.m39246b())) {
                        ShortVideoHomeFragment.this.f32657e.m38638c(ShortVideoHomeFragment.this.f32656d.m39246b());
                    }
                    ShortVideoHomeFragment.this.f32656d.m39239e();
                    return;
                }
                ShortVideoHomeFragment.this.f32656d.m39243c();
            }
        });
        this.f32657e.setOnBackListener(new UserSpaceFragment.AbstractC9962a() { // from class: com.one.cucumber.ui.main.ShortVideoHomeFragment.2
            @Override // com.one.cucumber.p292ui.mine.UserSpaceFragment.AbstractC9962a
            /* renamed from: a */
            public void mo38610a() {
                ShortVideoHomeFragment.this.f32654b.setCurrentItem(0);
            }
        });
        this.f32657e.m38640c();
    }

    @Override // com.one.cucumber.p292ui.video.AbstractC10552d
    /* renamed from: a */
    public boolean mo36858a() {
        if (this.f32658f != 1) {
            return false;
        }
        this.f32654b.setCurrentItem(0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.ui.main.ShortVideoHomeFragment$a */
    /* loaded from: classes4.dex */
    public class C9780a extends FragmentPagerAdapter {
        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return "";
        }

        public C9780a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return ShortVideoHomeFragment.this.f32655c.size();
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) ShortVideoHomeFragment.this.f32655c.get(i);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        f32653a = false;
        EventBus.getDefault().unregister(this);
    }

    /* renamed from: a */
    public void m39309a(boolean z) {
        f32653a = true;
        CustomScrollViewPager customScrollViewPager = this.f32654b;
        if (customScrollViewPager != null) {
            customScrollViewPager.setCurrentItem(0);
            ShortVideoRecommendFeaturePageFragment shortVideoRecommendFeaturePageFragment = this.f32656d;
            if (shortVideoRecommendFeaturePageFragment != null) {
                shortVideoRecommendFeaturePageFragment.m39247a(z);
            }
        }
    }
}
