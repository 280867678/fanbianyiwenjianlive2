package com.limit.cache.p348ui.page.main;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0557j;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.adapter.C5414t;
import com.limit.cache.p348ui.fragment.GameListFragment;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.main.GameListActivity */
/* loaded from: classes.dex */
public final class GameListActivity extends BaseActivity {

    /* renamed from: u */
    public static final C6063a f24405u = new C6063a(null);

    /* renamed from: v */
    private final List<GameListFragment> f24406v = new ArrayList();

    /* renamed from: w */
    private final List<String> f24407w = new ArrayList();

    /* renamed from: x */
    private SlidingTabLayout f24408x;

    /* renamed from: y */
    private ViewPager f24409y;

    /* renamed from: z */
    private String f24410z;

    /* renamed from: com.limit.cache.ui.page.main.GameListActivity$a */
    /* loaded from: classes.dex */
    public static final class C6063a {
        private C6063a() {
        }

        public /* synthetic */ C6063a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.GameListActivity$b */
    /* loaded from: classes.dex */
    public static final class C6064b implements ViewPager.AbstractC0835j {
        C6064b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: b */
        public void mo5002b(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: c */
        public void mo5001c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: d */
        public void mo5000d(int i) {
        }
    }

    /* renamed from: Q0 */
    private final void m6566Q0() {
        List<GameListFragment> list = this.f24406v;
        GameListFragment.C5717a c5717a = GameListFragment.f23617f;
        list.add(c5717a.m7521a(1, this.f24410z));
        this.f24406v.add(c5717a.m7521a(2, this.f24410z));
        this.f24406v.add(c5717a.m7521a(3, this.f24410z));
        this.f24407w.add("全部");
        this.f24407w.add("最热");
        this.f24407w.add("最新");
        AbstractC0557j m25370m0 = m25370m0();
        C7603l.m1981d(m25370m0, "supportFragmentManager");
        C5414t c5414t = new C5414t(m25370m0, this.f24406v, this.f24407w);
        ViewPager viewPager = this.f24409y;
        C7603l.m1982c(viewPager);
        viewPager.setAdapter(c5414t);
        SlidingTabLayout slidingTabLayout = this.f24408x;
        C7603l.m1982c(slidingTabLayout);
        slidingTabLayout.setViewPager(this.f24409y);
        ViewPager viewPager2 = this.f24409y;
        C7603l.m1982c(viewPager2);
        viewPager2.setOffscreenPageLimit(3);
        ViewPager viewPager3 = this.f24409y;
        C7603l.m1982c(viewPager3);
        viewPager3.addOnPageChangeListener(new C6064b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_product);
        m15552L0(findViewById(R.id.toolbar));
        this.f24408x = (SlidingTabLayout) findViewById(R.id.tabs);
        this.f24409y = (ViewPager) findViewById(R.id.viewPager);
        this.f24410z = getIntent().getStringExtra("id");
        String stringExtra = getIntent().getStringExtra("title");
        m15548P0(stringExtra);
        m6566Q0();
        C1498z.f6887a.m21612i("dialog_ob_dz", "", stringExtra);
    }
}
