package com.limit.cache.p348ui.page.vip;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.adapter.C5414t;
import com.limit.cache.p348ui.fragment.LikeFragment;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.vip.MyBuyVideoActivity */
/* loaded from: classes.dex */
public final class MyBuyVideoActivity extends BaseActivity {

    /* renamed from: u */
    private SlidingTabLayout f25115u;

    /* renamed from: v */
    private final List<Fragment> f25116v = new ArrayList();

    /* renamed from: w */
    private final List<String> f25117w = new ArrayList();

    /* renamed from: x */
    private ViewPager f25118x;

    /* renamed from: Q0 */
    private final void m5565Q0() {
        this.f25116v.clear();
        this.f25117w.clear();
        this.f25117w.add("我已购买");
        this.f25116v.add(LikeFragment.f23647f.m7460a(2));
        AbstractC0557j m25370m0 = m25370m0();
        C7603l.m1981d(m25370m0, "supportFragmentManager");
        C5414t c5414t = new C5414t(m25370m0, this.f25116v, this.f25117w);
        ViewPager viewPager = this.f25118x;
        C7603l.m1982c(viewPager);
        viewPager.setAdapter(c5414t);
        ViewPager viewPager2 = this.f25118x;
        C7603l.m1982c(viewPager2);
        viewPager2.setOffscreenPageLimit(3);
        SlidingTabLayout slidingTabLayout = this.f25115u;
        C7603l.m1982c(slidingTabLayout);
        slidingTabLayout.setViewPager(this.f25118x);
    }

    /* renamed from: R0 */
    private final void m5564R0() {
        m15553K0().setText("我已购买");
        this.f25115u = (SlidingTabLayout) findViewById(R.id.tabs);
        this.f25118x = (ViewPager) findViewById(R.id.viewPager);
        m5565Q0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_buy);
        m15552L0(findViewById(R.id.toolbar));
        m5564R0();
        C1498z.f6887a.m21614g("mine_my_buy_video");
    }
}
