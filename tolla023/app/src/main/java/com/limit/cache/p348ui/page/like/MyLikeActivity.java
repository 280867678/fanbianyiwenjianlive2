package com.limit.cache.p348ui.page.like;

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
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.like.MyLikeActivity */
/* loaded from: classes.dex */
public final class MyLikeActivity extends BaseActivity {

    /* renamed from: u */
    private SlidingTabLayout f24326u;

    /* renamed from: v */
    private final List<Fragment> f24327v = new ArrayList();

    /* renamed from: w */
    private final List<String> f24328w = new ArrayList();

    /* renamed from: x */
    private ViewPager f24329x;

    /* renamed from: Q0 */
    private final void m6714Q0() {
        int intExtra = getIntent().getIntExtra("index", 0);
        this.f24327v.clear();
        this.f24328w.clear();
        this.f24328w.add("长视频");
        this.f24327v.add(LikeFragment.f23647f.m7460a(1));
        AbstractC0557j m25370m0 = m25370m0();
        C7603l.m1981d(m25370m0, "supportFragmentManager");
        C5414t c5414t = new C5414t(m25370m0, this.f24327v, this.f24328w);
        ViewPager viewPager = this.f24329x;
        C7603l.m1982c(viewPager);
        viewPager.setAdapter(c5414t);
        ViewPager viewPager2 = this.f24329x;
        C7603l.m1982c(viewPager2);
        viewPager2.setOffscreenPageLimit(3);
        SlidingTabLayout slidingTabLayout = this.f24326u;
        C7603l.m1982c(slidingTabLayout);
        slidingTabLayout.setViewPager(this.f24329x);
        SlidingTabLayout slidingTabLayout2 = this.f24326u;
        C7603l.m1982c(slidingTabLayout2);
        slidingTabLayout2.m13318o(intExtra, true);
    }

    /* renamed from: R0 */
    private final void m6713R0() {
        m15553K0().setText("点赞视频");
        this.f24326u = (SlidingTabLayout) findViewById(R.id.tabs);
        this.f24329x = (ViewPager) findViewById(R.id.viewPager);
        m6714Q0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_like);
        m15552L0(findViewById(R.id.toolbar));
        m6713R0();
    }
}
