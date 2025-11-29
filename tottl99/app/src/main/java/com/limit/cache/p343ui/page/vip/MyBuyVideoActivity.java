package com.limit.cache.p343ui.page.vip;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.adapter.C5297p;
import com.limit.cache.p343ui.fragment.LikeFragment;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p093l.C1463x;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.vip.MyBuyVideoActivity */
/* loaded from: classes.dex */
public final class MyBuyVideoActivity extends BaseActivity {

    /* renamed from: u */
    private SlidingTabLayout f22218u;

    /* renamed from: v */
    private final List<Fragment> f22219v = new ArrayList();

    /* renamed from: w */
    private final List<String> f22220w = new ArrayList();

    /* renamed from: x */
    private ViewPager f22221x;

    /* renamed from: G0 */
    private final void m26484G0() {
        this.f22219v.clear();
        this.f22220w.clear();
        this.f22220w.add("我已购买");
        this.f22219v.add(LikeFragment.f21108f.mo21218a(2));
        AbstractC0546j mo3155c0 = mo3155c0();
        C7234l.m30616d(mo3155c0, "supportFragmentManager");
        C5297p c5297p = new C5297p(mo3155c0, this.f22219v, this.f22220w);
        ViewPager viewPager = this.f22221x;
        C7234l.m30615c(viewPager);
        viewPager.setAdapter(c5297p);
        ViewPager viewPager2 = this.f22221x;
        C7234l.m30615c(viewPager2);
        viewPager2.setOffscreenPageLimit(3);
        SlidingTabLayout slidingTabLayout = this.f22218u;
        C7234l.m30615c(slidingTabLayout);
        slidingTabLayout.setViewPager(this.f22221x);
    }

    /* renamed from: H0 */
    private final void m26485H0() {
        mo12186A0().setText("我已购买");
        this.f22218u = (SlidingTabLayout) findViewById(R.id.tabs);
        this.f22221x = (ViewPager) findViewById(R.id.viewPager);
        m26484G0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_buy);
        mo12187B0(findViewById(R.id.toolbar));
        m26485H0();
        C1463x.f6874a.mo6790g("mine_my_buy_video");
    }
}
