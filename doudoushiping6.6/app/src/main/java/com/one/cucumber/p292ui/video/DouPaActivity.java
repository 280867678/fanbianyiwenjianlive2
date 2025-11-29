package com.one.cucumber.p292ui.video;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import com.flyco.tablayout.SlidingTabLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.entity.event.ReleaseShortVideoStateEvent;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.video.DouPaActivity */
/* loaded from: classes4.dex */
public class DouPaActivity extends BaseActivity {

    /* renamed from: b */
    public static final long f34806b = 1000;

    /* renamed from: c */
    public static final String f34807c = "type";

    /* renamed from: j */
    private static long f34808j;

    /* renamed from: a */
    CustomScrollViewPager f34809a;

    /* renamed from: d */
    private SlidingTabLayout f34810d;

    /* renamed from: e */
    private List<Fragment> f34811e;

    /* renamed from: f */
    private DouPaFragment f34812f;

    /* renamed from: g */
    private TestFragment f34813g;

    /* renamed from: h */
    private List<String> f34814h = new ArrayList();

    /* renamed from: i */
    private String[] f34815i = {"", ""};

    /* renamed from: a */
    public static void m37551a(Context context, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f34808j > 1000) {
            f34808j = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            Intent intent = new Intent();
            intent.setClass(context, DouPaActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_doupa;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34809a = (CustomScrollViewPager) findViewById(C8607R.C8610id.viewPager);
        this.f34810d = (SlidingTabLayout) findViewById(C8607R.C8610id.st_tab);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        getIntent().getExtras().getInt("type");
        this.f34811e = new ArrayList();
        if (this.f34812f == null) {
            this.f34812f = DouPaFragment.m37531a(false);
            this.f34811e.add(this.f34812f);
        }
        if (this.f34813g == null) {
            this.f34813g = TestFragment.m37252a(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.DouPaActivity.1
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    DouPaActivity.this.f34812f.m37508e();
                    DouPaActivity.this.f34812f.m37500h();
                }
            });
            this.f34811e.add(this.f34813g);
        }
        this.f34809a.setAdapter(new C10299a(getSupportFragmentManager()));
        this.f34810d.setViewPager(this.f34809a);
        this.f34809a.setOffscreenPageLimit(this.f34814h.size());
        this.f34809a.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.video.DouPaActivity.2
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                if (i == 1) {
                    DouPaActivity.this.f34812f.m37508e();
                } else {
                    DouPaActivity.this.f34812f.m37505f();
                }
            }
        });
        EventBus.getDefault().post(new ReleaseShortVideoStateEvent(1));
    }

    /* renamed from: com.one.cucumber.ui.video.DouPaActivity$a */
    /* loaded from: classes4.dex */
    private class C10299a extends FragmentPagerAdapter {
        public C10299a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return DouPaActivity.this.f34811e.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return DouPaActivity.this.f34815i[i];
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) DouPaActivity.this.f34811e.get(i);
        }
    }
}
