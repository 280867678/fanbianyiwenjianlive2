package com.limit.cache.p348ui.page.main;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.core.content.C0464b;
import androidx.fragment.app.AbstractC0557j;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5414t;
import com.limit.cache.p341d.C5472f0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.fragment.StarMovieListFragment;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.main.StarMoviesActivity */
/* loaded from: classes.dex */
public final class StarMoviesActivity extends BaseActivity {

    /* renamed from: u */
    private String f24538u = "";

    /* renamed from: v */
    private String f24539v = "";

    /* renamed from: w */
    private int f24540w;

    /* renamed from: x */
    private int f24541x;

    /* renamed from: com.limit.cache.ui.page.main.StarMoviesActivity$a */
    /* loaded from: classes.dex */
    public static final class C6104a extends AbstractC5583c<Object> {
        C6104a() {
            super(StarMoviesActivity.this, true);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            StarMoviesActivity starMoviesActivity;
            int i;
            StarMoviesActivity starMoviesActivity2 = StarMoviesActivity.this;
            starMoviesActivity2.f24541x = starMoviesActivity2.f24541x == 1 ? 0 : 1;
            if (StarMoviesActivity.this.f24541x == 1) {
                starMoviesActivity = StarMoviesActivity.this;
                i = R.string.star_subscribed;
            } else {
                starMoviesActivity = StarMoviesActivity.this;
                i = R.string.cancel_star_subscribed;
            }
            C1467b0.m21713e(starMoviesActivity, starMoviesActivity.getString(i));
            StarMoviesActivity.this.m6313Y0();
            C8162c.m177c().m168l(new C5472f0(StarMoviesActivity.this.f24538u, StarMoviesActivity.this.f24541x));
        }
    }

    /* renamed from: U0 */
    private final void m6317U0() {
        C5594i.m7839b().m7958I(this.f24538u).m2583k(C1493w.m21634f(this)).mo2505d(new C6104a());
    }

    /* renamed from: V0 */
    private final void m6316V0() {
        List m2097j;
        List m2097j2;
        m6313Y0();
        ((Button) findViewById(R$id.btnAction)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarMoviesActivity.m6315W0(StarMoviesActivity.this, view);
            }
        });
        int i = R$id.viewPager;
        ((ViewPager) findViewById(i)).setOffscreenPageLimit(4);
        AbstractC0557j m25370m0 = m25370m0();
        C7603l.m1981d(m25370m0, "supportFragmentManager");
        StarMovieListFragment.C5757a c5757a = StarMovieListFragment.f23770f;
        m2097j = C7512l.m2097j(c5757a.m7259a(this.f24538u, 1), c5757a.m7259a(this.f24538u, 2), c5757a.m7259a(this.f24538u, 3), c5757a.m7259a(this.f24538u, 4));
        m2097j2 = C7512l.m2097j("最多播放", "最多好评", "最多收藏", "最新发布");
        ((ViewPager) findViewById(i)).setAdapter(new C5414t(m25370m0, m2097j, m2097j2));
        ((SlidingTabLayout) findViewById(R$id.tabLayout)).setViewPager((ViewPager) findViewById(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public static final void m6315W0(StarMoviesActivity starMoviesActivity, View view) {
        C7603l.m1980e(starMoviesActivity, "this$0");
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8341B(starMoviesActivity);
        } else {
            starMoviesActivity.m6317U0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public final void m6313Y0() {
        int i = R$id.btnAction;
        ((Button) findViewById(i)).setBackgroundResource(this.f24541x == 1 ? R.drawable.holo_btn_selector : R.drawable.normal_btn_selector);
        ((Button) findViewById(i)).setTextColor(C0464b.m25682b(this, this.f24541x == 1 ? R.color.color_33 : R.color.white));
        ((Button) findViewById(i)).setText(this.f24541x == 1 ? "已关注" : "+ 关注");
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
            this.f24538u = stringExtra;
            String stringExtra2 = intent.getStringExtra("name");
            if (stringExtra2 != null) {
                str = stringExtra2;
            }
            this.f24539v = str;
            this.f24540w = intent.getIntExtra("movieNum", 0);
            this.f24541x = intent.getIntExtra("isSubscribed", 0);
        }
        m15551M0();
        m15548P0(this.f24539v + '(' + this.f24540w + "部)");
        m6316V0();
    }
}
