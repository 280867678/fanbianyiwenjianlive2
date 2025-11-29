package com.limit.cache.p342ui.page.vip;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.adapter.C5322p;
import com.limit.cache.p342ui.fragment.LikeFragment;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p093l.C1481x;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.vip.MyBuyVideoActivity */
/* loaded from: classes.dex */
public final class MyBuyVideoActivity extends BaseActivity {

    /* renamed from: u */
    private SlidingTabLayout f24370u;

    /* renamed from: v */
    private final List<Fragment> f24371v = new ArrayList();

    /* renamed from: w */
    private final List<String> f24372w = new ArrayList();

    /* renamed from: x */
    private ViewPager f24373x;

    /* renamed from: G0 */
    private final void m5434G0() {
        this.f24371v.clear();
        this.f24372w.clear();
        this.f24372w.add("我已购买");
        this.f24371v.add(LikeFragment.f23260f.m6854a(2));
        AbstractC0557j m24335c0 = m24335c0();
        C7261l.m1864d(m24335c0, "supportFragmentManager");
        C5322p c5322p = new C5322p(m24335c0, this.f24371v, this.f24372w);
        ViewPager viewPager = this.f24373x;
        C7261l.m1865c(viewPager);
        viewPager.setAdapter(c5322p);
        ViewPager viewPager2 = this.f24373x;
        C7261l.m1865c(viewPager2);
        viewPager2.setOffscreenPageLimit(3);
        SlidingTabLayout slidingTabLayout = this.f24370u;
        C7261l.m1865c(slidingTabLayout);
        slidingTabLayout.setViewPager(this.f24373x);
    }

    /* renamed from: H0 */
    private final void m5433H0() {
        m14617A0().setText("我已购买");
        this.f24370u = (SlidingTabLayout) findViewById(R.id.tabs);
        this.f24373x = (ViewPager) findViewById(R.id.viewPager);
        m5434G0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_buy);
        m14616B0(findViewById(R.id.toolbar));
        m5433H0();
        C1481x.f6880a.m20602g("mine_my_buy_video");
    }
}
