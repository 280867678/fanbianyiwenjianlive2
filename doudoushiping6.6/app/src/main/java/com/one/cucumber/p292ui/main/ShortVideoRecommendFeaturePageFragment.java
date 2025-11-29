package com.one.cucumber.p292ui.main;

import android.content.Context;
import android.os.Bundle;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.entity.event.JumpEvent;
import com.one.cucumber.main.SlidingTabLayout;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p292ui.video.AbstractC10552d;
import com.one.cucumber.p292ui.video.CustomScrollViewPager;
import com.one.cucumber.p292ui.video.DouPaFragment;
import com.one.cucumber.p292ui.video.ShortVideoAttentionFragment;
import com.one.cucumber.utils.C10624ag;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.main.ShortVideoRecommendFeaturePageFragment */
/* loaded from: classes4.dex */
public class ShortVideoRecommendFeaturePageFragment extends BaseFragment implements AbstractC10552d {

    /* renamed from: a */
    private CustomScrollViewPager f32697a;

    /* renamed from: c */
    private ShortVideoHomeFeatureListFragment f32699c;

    /* renamed from: d */
    private ShortVideoAttentionFragment f32700d;

    /* renamed from: e */
    private DouPaFragment f32701e;

    /* renamed from: f */
    private View f32702f;

    /* renamed from: g */
    private SlidingTabLayout f32703g;

    /* renamed from: b */
    private final List<Fragment> f32698b = new ArrayList();

    /* renamed from: h */
    private int f32704h = 0;

    /* renamed from: i */
    private final String[] f32705i = {"精选", "关注", "推荐"};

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
        m39250a(getActivity());
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_short_video_home;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32702f = findViewById(C8607R.C8610id.fake_status_bar);
        this.f32703g = (SlidingTabLayout) findViewById(C8607R.C8610id.st_tab);
        this.f32697a = (CustomScrollViewPager) findViewById(C8607R.C8610id.viewPager);
        initView();
    }

    /* renamed from: a */
    private void m39250a(Context context) {
        if (context != null) {
            int statusBarHeight = CommonUtil.getStatusBarHeight(context);
            C10624ag.m36658b("setFakeStatusBarHeight statusBarHeight = " + statusBarHeight);
            ViewGroup.LayoutParams layoutParams = this.f32702f.getLayoutParams();
            layoutParams.height = statusBarHeight;
            this.f32702f.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public void m39251a(int i) {
        ShortVideoAttentionFragment shortVideoAttentionFragment;
        DouPaFragment douPaFragment;
        C10624ag.m36660a("DDDDDDDDDDDDD", "第一层次的，改变mCurrentViewPagePosition=" + i);
        boolean z = i == 0;
        if (this.f32704h == 2 && (douPaFragment = this.f32701e) != null) {
            douPaFragment.m37522b(z);
        } else if (this.f32704h == 1 && (shortVideoAttentionFragment = this.f32700d) != null) {
            shortVideoAttentionFragment.m37447b(z);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        ShortVideoAttentionFragment shortVideoAttentionFragment;
        super.initView();
        this.f32699c = new ShortVideoHomeFeatureListFragment();
        this.f32700d = ShortVideoAttentionFragment.m37456a(false);
        this.f32701e = DouPaFragment.m37531a(false);
        this.f32698b.add(this.f32699c);
        this.f32698b.add(this.f32700d);
        this.f32698b.add(this.f32701e);
        this.f32697a.setAdapter(new C9788a(getChildFragmentManager()));
        this.f32697a.setOffscreenPageLimit(this.f32698b.size());
        this.f32697a.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.main.ShortVideoRecommendFeaturePageFragment.1
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                C10624ag.m36660a("DDDDDDDDDDDDD", "第二层次的，改变mCurrentViewPagePosition=" + i);
                ShortVideoRecommendFeaturePageFragment.this.f32704h = i;
                if (ShortVideoRecommendFeaturePageFragment.this.f32701e != null) {
                    ShortVideoRecommendFeaturePageFragment.this.f32701e.m37522b(false);
                }
                if (ShortVideoRecommendFeaturePageFragment.this.f32700d != null) {
                    ShortVideoRecommendFeaturePageFragment.this.f32700d.m37447b(false);
                }
                if (i == 0) {
                    ShortVideoRecommendFeaturePageFragment.this.m39241d();
                    ShortVideoRecommendFeaturePageFragment.this.f32701e.m37492l();
                } else if (i == 1) {
                    if (ShortVideoRecommendFeaturePageFragment.this.f32700d != null) {
                        ShortVideoRecommendFeaturePageFragment.this.f32700d.m37425g();
                        ShortVideoRecommendFeaturePageFragment.this.f32700d.m37447b(true);
                        ShortVideoRecommendFeaturePageFragment.this.f32700d.m37438d();
                    }
                    if (ShortVideoRecommendFeaturePageFragment.this.f32701e != null) {
                        ShortVideoRecommendFeaturePageFragment.this.f32701e.m37508e();
                    }
                } else if (i == 2) {
                    if (ShortVideoRecommendFeaturePageFragment.this.f32701e != null) {
                        ShortVideoRecommendFeaturePageFragment.this.f32701e.m37502g();
                        ShortVideoRecommendFeaturePageFragment.this.f32701e.m37522b(true);
                        ShortVideoRecommendFeaturePageFragment.this.f32701e.m37513d();
                    }
                    if (ShortVideoRecommendFeaturePageFragment.this.f32700d != null) {
                        ShortVideoRecommendFeaturePageFragment.this.f32700d.m37432e();
                    }
                }
                C8967c.m41225a(C8987b.C9015e.C9016a.f29710a);
            }
        });
        this.f32703g.setViewPager(this.f32697a);
        this.f32703g.setIndicatorCornerRadius(5.0f);
        this.f32697a.setOffscreenPageLimit(this.f32698b.size());
        if (ShortVideoHomeFragment.f32653a) {
            this.f32697a.setCurrentItem(0);
            DouPaFragment douPaFragment = this.f32701e;
            if (douPaFragment != null) {
                douPaFragment.m37522b(false);
            }
            ShortVideoAttentionFragment shortVideoAttentionFragment2 = this.f32700d;
            if (shortVideoAttentionFragment2 != null) {
                shortVideoAttentionFragment2.m37447b(false);
                return;
            }
            return;
        }
        this.f32697a.setCurrentItem(this.f32705i.length - 1);
        int i = this.f32704h;
        if (i == this.f32705i.length - 1) {
            DouPaFragment douPaFragment2 = this.f32701e;
            if (douPaFragment2 != null) {
                douPaFragment2.m37522b(true);
            }
        } else if (i == 1 && (shortVideoAttentionFragment = this.f32700d) != null) {
            shortVideoAttentionFragment.m37447b(true);
        }
    }

    /* renamed from: b */
    public String m39246b() {
        DouPaFragment douPaFragment = this.f32701e;
        return douPaFragment != null ? douPaFragment.m37496j() : "";
    }

    /* renamed from: c */
    public void m39243c() {
        DouPaFragment douPaFragment;
        int i = this.f32704h;
        if (i == 1) {
            ShortVideoAttentionFragment shortVideoAttentionFragment = this.f32700d;
            if (shortVideoAttentionFragment != null) {
                shortVideoAttentionFragment.m37438d();
            }
        } else if (i == 2 && (douPaFragment = this.f32701e) != null) {
            douPaFragment.m37513d();
        }
    }

    /* renamed from: d */
    public void m39241d() {
        DouPaFragment douPaFragment = this.f32701e;
        if (douPaFragment != null) {
            douPaFragment.m37508e();
        }
        ShortVideoAttentionFragment shortVideoAttentionFragment = this.f32700d;
        if (shortVideoAttentionFragment != null) {
            shortVideoAttentionFragment.m37432e();
        }
    }

    /* renamed from: e */
    public void m39239e() {
        DouPaFragment douPaFragment = this.f32701e;
        if (douPaFragment != null) {
            douPaFragment.m37492l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.ui.main.ShortVideoRecommendFeaturePageFragment$a */
    /* loaded from: classes4.dex */
    public class C9788a extends FragmentPagerAdapter {
        public C9788a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return ShortVideoRecommendFeaturePageFragment.this.f32698b.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return ShortVideoRecommendFeaturePageFragment.this.f32705i[i];
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) ShortVideoRecommendFeaturePageFragment.this.f32698b.get(i);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    /* renamed from: a */
    public void m39247a(boolean z) {
        CustomScrollViewPager customScrollViewPager = this.f32697a;
        if (customScrollViewPager != null) {
            customScrollViewPager.setCurrentItem(0);
            ShortVideoHomeFeatureListFragment shortVideoHomeFeatureListFragment = this.f32699c;
            if (shortVideoHomeFeatureListFragment != null) {
                shortVideoHomeFeatureListFragment.m39313a(z);
            }
        }
    }

    /* renamed from: b */
    public void m39244b(boolean z) {
        DouPaFragment douPaFragment = this.f32701e;
        if (douPaFragment != null) {
            douPaFragment.m37514c(z);
        }
        ShortVideoAttentionFragment shortVideoAttentionFragment = this.f32700d;
        if (shortVideoAttentionFragment != null) {
            shortVideoAttentionFragment.m37439c(z);
        }
    }
}
