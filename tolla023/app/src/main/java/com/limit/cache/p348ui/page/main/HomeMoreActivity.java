package com.limit.cache.p348ui.page.main;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.adapter.C5414t;
import com.limit.cache.p348ui.fragment.home.more.HomeMoreOneFragment;
import com.limit.cache.p348ui.fragment.home.more.HomeMoreTwoFragment;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.main.HomeMoreActivity */
/* loaded from: classes.dex */
public final class HomeMoreActivity extends BaseActivity {

    /* renamed from: u */
    private SlidingTabLayout f24411u;

    /* renamed from: v */
    private final List<Fragment> f24412v = new ArrayList();

    /* renamed from: w */
    private final List<String> f24413w = new ArrayList();

    /* renamed from: x */
    private ViewPager f24414x;

    /* renamed from: Q0 */
    private final void m6565Q0() {
        int intExtra = getIntent().getIntExtra("id", 0);
        int intExtra2 = getIntent().getIntExtra("pic_type", 0);
        this.f24412v.clear();
        this.f24413w.clear();
        this.f24413w.add("最近播放");
        this.f24413w.add("热播榜");
        this.f24413w.add("好评榜");
        this.f24412v.add(HomeMoreTwoFragment.f24060f.m6956a(String.valueOf(intExtra), Integer.valueOf(intExtra2)));
        List<Fragment> list = this.f24412v;
        HomeMoreOneFragment.C5868a c5868a = HomeMoreOneFragment.f24024f;
        list.add(c5868a.m6977a(String.valueOf(intExtra), "2"));
        this.f24412v.add(c5868a.m6977a(String.valueOf(intExtra), "3"));
        AbstractC0557j m25370m0 = m25370m0();
        C7603l.m1981d(m25370m0, "supportFragmentManager");
        C5414t c5414t = new C5414t(m25370m0, this.f24412v, this.f24413w);
        ViewPager viewPager = this.f24414x;
        if (viewPager != null) {
            viewPager.setAdapter(c5414t);
        }
        ViewPager viewPager2 = this.f24414x;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(3);
        }
        SlidingTabLayout slidingTabLayout = this.f24411u;
        if (slidingTabLayout == null) {
            return;
        }
        slidingTabLayout.setViewPager(this.f24414x);
    }

    /* renamed from: R0 */
    private final void m6564R0() {
        m15553K0().setText(String.valueOf(getIntent().getStringExtra("title")));
        this.f24411u = (SlidingTabLayout) findViewById(R.id.tabs);
        this.f24414x = (ViewPager) findViewById(R.id.viewPager);
        m6565Q0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_home_more);
        m15552L0(findViewById(R.id.toolbar));
        m6564R0();
    }
}
