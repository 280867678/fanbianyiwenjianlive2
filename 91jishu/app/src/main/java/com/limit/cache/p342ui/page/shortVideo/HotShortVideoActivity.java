package com.limit.cache.p342ui.page.shortVideo;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.adapter.C5322p;
import com.limit.cache.p342ui.page.p346short.HotShortVideoFragment;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.shortVideo.HotShortVideoActivity */
/* loaded from: classes.dex */
public final class HotShortVideoActivity extends BaseActivity {

    /* renamed from: u */
    private SlidingTabLayout f24306u;

    /* renamed from: v */
    private final List<Fragment> f24307v = new ArrayList();

    /* renamed from: w */
    private final List<String> f24308w = new ArrayList();

    /* renamed from: x */
    private ViewPager f24309x;

    /* renamed from: G0 */
    private final void m5541G0() {
        this.f24307v.clear();
        this.f24308w.clear();
        this.f24308w.add("短视频");
        this.f24307v.add(HotShortVideoFragment.f24298f.m5543a());
        AbstractC0557j m24335c0 = m24335c0();
        C7261l.m1864d(m24335c0, "supportFragmentManager");
        C5322p c5322p = new C5322p(m24335c0, this.f24307v, this.f24308w);
        ViewPager viewPager = this.f24309x;
        if (viewPager != null) {
            viewPager.setAdapter(c5322p);
        }
        ViewPager viewPager2 = this.f24309x;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(1);
        }
        SlidingTabLayout slidingTabLayout = this.f24306u;
        if (slidingTabLayout == null) {
            return;
        }
        slidingTabLayout.setViewPager(this.f24309x);
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: H0 */
    private final void m5540H0() {
        m14617A0().setText("热播");
        this.f24306u = (SlidingTabLayout) findViewById(R.id.tabs);
        this.f24309x = (ViewPager) findViewById(R.id.viewPager);
        m5541G0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_hot_video);
        m14616B0(findViewById(R.id.toolbar));
        m5540H0();
    }
}
