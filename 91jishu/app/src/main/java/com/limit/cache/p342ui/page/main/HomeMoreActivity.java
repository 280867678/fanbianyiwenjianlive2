package com.limit.cache.p342ui.page.main;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.adapter.C5322p;
import com.limit.cache.p342ui.fragment.home.more.HomeMoreOneFragment;
import com.limit.cache.p342ui.fragment.home.more.HomeMoreTwoFragment;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.main.HomeMoreActivity */
/* loaded from: classes.dex */
public final class HomeMoreActivity extends BaseActivity {

    /* renamed from: u */
    private SlidingTabLayout f23793u;

    /* renamed from: v */
    private final List<Fragment> f23794v = new ArrayList();

    /* renamed from: w */
    private final List<String> f23795w = new ArrayList();

    /* renamed from: x */
    private ViewPager f23796x;

    /* renamed from: G0 */
    private final void m6258G0() {
        int intExtra = getIntent().getIntExtra("id", 0);
        int intExtra2 = getIntent().getIntExtra("pic_type", 0);
        this.f23794v.clear();
        this.f23795w.clear();
        this.f23795w.add("最近播放");
        this.f23795w.add("热播榜");
        this.f23795w.add("好评榜");
        this.f23794v.add(HomeMoreTwoFragment.f23588f.m6469a(String.valueOf(intExtra), Integer.valueOf(intExtra2)));
        List<Fragment> list = this.f23794v;
        HomeMoreOneFragment.C5666a c5666a = HomeMoreOneFragment.f23552f;
        list.add(c5666a.m6490a(String.valueOf(intExtra), "2"));
        this.f23794v.add(c5666a.m6490a(String.valueOf(intExtra), "3"));
        AbstractC0557j m24335c0 = m24335c0();
        C7261l.m1864d(m24335c0, "supportFragmentManager");
        C5322p c5322p = new C5322p(m24335c0, this.f23794v, this.f23795w);
        ViewPager viewPager = this.f23796x;
        if (viewPager != null) {
            viewPager.setAdapter(c5322p);
        }
        ViewPager viewPager2 = this.f23796x;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(3);
        }
        SlidingTabLayout slidingTabLayout = this.f23793u;
        if (slidingTabLayout == null) {
            return;
        }
        slidingTabLayout.setViewPager(this.f23796x);
    }

    /* renamed from: H0 */
    private final void m6257H0() {
        m14617A0().setText(String.valueOf(getIntent().getStringExtra("title")));
        this.f23793u = (SlidingTabLayout) findViewById(R.id.tabs);
        this.f23796x = (ViewPager) findViewById(R.id.viewPager);
        m6258G0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_home_more);
        m14616B0(findViewById(R.id.toolbar));
        m6257H0();
    }
}
