package com.limit.cache.p343ui.page.like;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.adapter.C5297p;
import com.limit.cache.p343ui.fragment.LikeFragment;
import com.limit.cache.p343ui.fragment.like.MyLikeShortFragment;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.like.MyLikeActivity */
/* loaded from: classes.dex */
public final class MyLikeActivity extends BaseActivity {

    /* renamed from: u */
    private SlidingTabLayout f21591u;

    /* renamed from: v */
    private final List<Fragment> f21592v = new ArrayList();

    /* renamed from: w */
    private final List<String> f21593w = new ArrayList();

    /* renamed from: x */
    private ViewPager f21594x;

    /* renamed from: G0 */
    private final void m25314G0() {
        int intExtra = getIntent().getIntExtra("index", 0);
        this.f21592v.clear();
        this.f21593w.clear();
        this.f21593w.add("短视频");
        this.f21593w.add("长视频");
        this.f21592v.add(MyLikeShortFragment.f21467f.mo21366a());
        this.f21592v.add(LikeFragment.f21108f.mo21218a(1));
        AbstractC0546j mo3155c0 = mo3155c0();
        C7234l.m30616d(mo3155c0, "supportFragmentManager");
        C5297p c5297p = new C5297p(mo3155c0, this.f21592v, this.f21593w);
        ViewPager viewPager = this.f21594x;
        C7234l.m30615c(viewPager);
        viewPager.setAdapter(c5297p);
        ViewPager viewPager2 = this.f21594x;
        C7234l.m30615c(viewPager2);
        viewPager2.setOffscreenPageLimit(3);
        SlidingTabLayout slidingTabLayout = this.f21591u;
        C7234l.m30615c(slidingTabLayout);
        slidingTabLayout.setViewPager(this.f21594x);
        SlidingTabLayout slidingTabLayout2 = this.f21591u;
        C7234l.m30615c(slidingTabLayout2);
        slidingTabLayout2.mo14855o(intExtra, true);
    }

    /* renamed from: H0 */
    private final void m25315H0() {
        mo12186A0().setText("点赞视频");
        this.f21591u = (SlidingTabLayout) findViewById(R.id.tabs);
        this.f21594x = (ViewPager) findViewById(R.id.viewPager);
        m25314G0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_like);
        mo12187B0(findViewById(R.id.toolbar));
        m25315H0();
    }
}
