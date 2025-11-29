package com.limit.cache.p342ui.page.like;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.adapter.C5322p;
import com.limit.cache.p342ui.fragment.LikeFragment;
import com.limit.cache.p342ui.fragment.like.MyLikeShortFragment;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.like.MyLikeActivity */
/* loaded from: classes.dex */
public final class MyLikeActivity extends BaseActivity {

    /* renamed from: u */
    private SlidingTabLayout f23743u;

    /* renamed from: v */
    private final List<Fragment> f23744v = new ArrayList();

    /* renamed from: w */
    private final List<String> f23745w = new ArrayList();

    /* renamed from: x */
    private ViewPager f23746x;

    /* renamed from: G0 */
    private final void m6363G0() {
        int intExtra = getIntent().getIntExtra("index", 0);
        this.f23744v.clear();
        this.f23745w.clear();
        this.f23745w.add("短视频");
        this.f23745w.add("长视频");
        this.f23744v.add(MyLikeShortFragment.f23619f.m6460a());
        this.f23744v.add(LikeFragment.f23260f.m6854a(1));
        AbstractC0557j m24335c0 = m24335c0();
        C7261l.m1864d(m24335c0, "supportFragmentManager");
        C5322p c5322p = new C5322p(m24335c0, this.f23744v, this.f23745w);
        ViewPager viewPager = this.f23746x;
        C7261l.m1865c(viewPager);
        viewPager.setAdapter(c5322p);
        ViewPager viewPager2 = this.f23746x;
        C7261l.m1865c(viewPager2);
        viewPager2.setOffscreenPageLimit(3);
        SlidingTabLayout slidingTabLayout = this.f23743u;
        C7261l.m1865c(slidingTabLayout);
        slidingTabLayout.setViewPager(this.f23746x);
        SlidingTabLayout slidingTabLayout2 = this.f23743u;
        C7261l.m1865c(slidingTabLayout2);
        slidingTabLayout2.m12407o(intExtra, true);
    }

    /* renamed from: H0 */
    private final void m6362H0() {
        m14617A0().setText("点赞视频");
        this.f23743u = (SlidingTabLayout) findViewById(R.id.tabs);
        this.f23746x = (ViewPager) findViewById(R.id.viewPager);
        m6363G0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_like);
        m14616B0(findViewById(R.id.toolbar));
        m6362H0();
    }
}
