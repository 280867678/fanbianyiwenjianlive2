package com.limit.cache.p343ui.page.shortVideo;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.adapter.C5297p;
import com.limit.cache.p343ui.page.p347short.HotShortVideoFragment;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.shortVideo.HotShortVideoActivity */
/* loaded from: classes.dex */
public final class HotShortVideoActivity extends BaseActivity {

    /* renamed from: u */
    private SlidingTabLayout f22154u;

    /* renamed from: v */
    private final List<Fragment> f22155v = new ArrayList();

    /* renamed from: w */
    private final List<String> f22156w = new ArrayList();

    /* renamed from: x */
    private ViewPager f22157x;

    /* renamed from: G0 */
    private final void m26350G0() {
        this.f22155v.clear();
        this.f22156w.clear();
        this.f22156w.add("短视频");
        this.f22155v.add(HotShortVideoFragment.f22146f.mo21710a());
        AbstractC0546j mo3155c0 = mo3155c0();
        C7234l.m30616d(mo3155c0, "supportFragmentManager");
        C5297p c5297p = new C5297p(mo3155c0, this.f22155v, this.f22156w);
        ViewPager viewPager = this.f22157x;
        if (viewPager != null) {
            viewPager.setAdapter(c5297p);
        }
        ViewPager viewPager2 = this.f22157x;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(1);
        }
        SlidingTabLayout slidingTabLayout = this.f22154u;
        if (slidingTabLayout == null) {
            return;
        }
        slidingTabLayout.setViewPager(this.f22157x);
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: H0 */
    private final void m26351H0() {
        mo12186A0().setText("热播");
        this.f22154u = (SlidingTabLayout) findViewById(R.id.tabs);
        this.f22157x = (ViewPager) findViewById(R.id.viewPager);
        m26350G0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_hot_video);
        mo12187B0(findViewById(R.id.toolbar));
        m26351H0();
    }
}
