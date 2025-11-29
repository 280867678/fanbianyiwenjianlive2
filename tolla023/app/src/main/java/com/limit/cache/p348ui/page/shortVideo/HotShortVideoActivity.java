package com.limit.cache.p348ui.page.shortVideo;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.adapter.C5414t;
import com.limit.cache.p348ui.fragment.p351short.HotShortVideoFragment;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.shortVideo.HotShortVideoActivity */
/* loaded from: classes.dex */
public final class HotShortVideoActivity extends BaseActivity {

    /* renamed from: u */
    private SlidingTabLayout f24951u;

    /* renamed from: v */
    private final List<Fragment> f24952v = new ArrayList();

    /* renamed from: w */
    private final List<String> f24953w = new ArrayList();

    /* renamed from: x */
    private ViewPager f24954x;

    /* renamed from: Q0 */
    private final void m5809Q0() {
        this.f24952v.clear();
        this.f24953w.clear();
        this.f24953w.add("短视频");
        this.f24952v.add(HotShortVideoFragment.f24195f.m6847a());
        AbstractC0557j m25370m0 = m25370m0();
        C7603l.m1981d(m25370m0, "supportFragmentManager");
        C5414t c5414t = new C5414t(m25370m0, this.f24952v, this.f24953w);
        ViewPager viewPager = this.f24954x;
        if (viewPager != null) {
            viewPager.setAdapter(c5414t);
        }
        ViewPager viewPager2 = this.f24954x;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(1);
        }
        SlidingTabLayout slidingTabLayout = this.f24951u;
        if (slidingTabLayout == null) {
            return;
        }
        slidingTabLayout.setViewPager(this.f24954x);
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: R0 */
    private final void m5808R0() {
        m15553K0().setText("热播");
        this.f24951u = (SlidingTabLayout) findViewById(R.id.tabs);
        this.f24954x = (ViewPager) findViewById(R.id.viewPager);
        m5809Q0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_hot_video);
        m15552L0(findViewById(R.id.toolbar));
        m5808R0();
    }
}
