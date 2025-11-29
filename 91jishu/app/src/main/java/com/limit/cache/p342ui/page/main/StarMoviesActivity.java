package com.limit.cache.p342ui.page.main;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.core.content.C0464b;
import androidx.fragment.app.AbstractC0557j;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5322p;
import com.limit.cache.p336d.C5369a0;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.fragment.StarMovieListFragment;
import com.p481cw.p482x173d658.R;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p425s.C7170l;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.main.StarMoviesActivity */
/* loaded from: classes.dex */
public final class StarMoviesActivity extends BaseActivity {

    /* renamed from: u */
    private String f23910u = "";

    /* renamed from: v */
    private String f23911v = "";

    /* renamed from: w */
    private int f23912w;

    /* renamed from: x */
    private int f23913x;

    /* renamed from: com.limit.cache.ui.page.main.StarMoviesActivity$a */
    /* loaded from: classes.dex */
    public static final class C5824a extends AbstractC5471c<Object> {
        C5824a() {
            super(StarMoviesActivity.this, true);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            StarMoviesActivity starMoviesActivity;
            int i;
            StarMoviesActivity starMoviesActivity2 = StarMoviesActivity.this;
            starMoviesActivity2.f23913x = starMoviesActivity2.f23913x == 1 ? 0 : 1;
            if (StarMoviesActivity.this.f23913x == 1) {
                starMoviesActivity = StarMoviesActivity.this;
                i = R.string.star_subscribed;
            } else {
                starMoviesActivity = StarMoviesActivity.this;
                i = R.string.cancel_star_subscribed;
            }
            C1483z.m20581e(starMoviesActivity, starMoviesActivity.getString(i));
            StarMoviesActivity.this.m6039O0();
            C7786c.m177c().m168l(new C5369a0(StarMoviesActivity.this.f23910u, StarMoviesActivity.this.f23913x));
        }
    }

    /* renamed from: K0 */
    private final void m6043K0() {
        C5482i.m7101b().m7209C(this.f23910u).m2454k(C1477v.m20621f(this)).mo2376d(new C5824a());
    }

    /* renamed from: L0 */
    private final void m6042L0() {
        List m1978i;
        List m1978i2;
        m6039O0();
        ((Button) findViewById(R$id.btnAction)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarMoviesActivity.m6041M0(StarMoviesActivity.this, view);
            }
        });
        int i = R$id.viewPager;
        ((ViewPager) findViewById(i)).setOffscreenPageLimit(4);
        AbstractC0557j m24335c0 = m24335c0();
        C7261l.m1864d(m24335c0, "supportFragmentManager");
        StarMovieListFragment.C5595a c5595a = StarMovieListFragment.f23359f;
        m1978i = C7170l.m1978i(c5595a.m6705a(this.f23910u, 1), c5595a.m6705a(this.f23910u, 2), c5595a.m6705a(this.f23910u, 3), c5595a.m6705a(this.f23910u, 4));
        m1978i2 = C7170l.m1978i("最多播放", "最多好评", "最多收藏", "最新发布");
        ((ViewPager) findViewById(i)).setAdapter(new C5322p(m24335c0, m1978i, m1978i2));
        ((SlidingTabLayout) findViewById(R$id.tabLayout)).setViewPager((ViewPager) findViewById(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public static final void m6041M0(StarMoviesActivity starMoviesActivity, View view) {
        C7261l.m1863e(starMoviesActivity, "this$0");
        if (ApplicationC5344b.f22811h.m14597l()) {
            C5377i.m7491w(starMoviesActivity);
        } else {
            starMoviesActivity.m6043K0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public final void m6039O0() {
        int i = R$id.btnAction;
        ((Button) findViewById(i)).setBackgroundResource(this.f23913x == 1 ? R.drawable.holo_btn_selector : R.drawable.normal_btn_selector);
        ((Button) findViewById(i)).setTextColor(C0464b.m24647b(this, this.f23913x == 1 ? R.color.color_33 : R.color.white));
        ((Button) findViewById(i)).setText(this.f23913x == 1 ? "已关注" : "+ 关注");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_star_movies);
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("id");
            String str = "";
            if (stringExtra == null) {
                stringExtra = str;
            }
            this.f23910u = stringExtra;
            String stringExtra2 = intent.getStringExtra("name");
            if (stringExtra2 != null) {
                str = stringExtra2;
            }
            this.f23911v = str;
            this.f23912w = intent.getIntExtra("movieNum", 0);
            this.f23913x = intent.getIntExtra("isSubscribed", 0);
        }
        m14615C0();
        m14612F0(this.f23911v + '(' + this.f23912w + "部)");
        m6042L0();
    }
}
