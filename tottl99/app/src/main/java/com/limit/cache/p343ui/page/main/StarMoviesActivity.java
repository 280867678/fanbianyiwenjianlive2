package com.limit.cache.p343ui.page.main;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.core.content.C0453b;
import androidx.fragment.app.AbstractC0546j;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5297p;
import com.limit.cache.p337d.C5344a0;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.fragment.StarMovieListFragment;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.p427s.C7143l;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.main.StarMoviesActivity */
/* loaded from: classes.dex */
public final class StarMoviesActivity extends BaseActivity {

    /* renamed from: u */
    private String f21758u = "";

    /* renamed from: v */
    private String f21759v = "";

    /* renamed from: w */
    private int f21760w;

    /* renamed from: x */
    private int f21761x;

    /* renamed from: com.limit.cache.ui.page.main.StarMoviesActivity$a */
    /* loaded from: classes.dex */
    public static final class C5798a extends AbstractC5445c<Object> {
        C5798a() {
            super(StarMoviesActivity.this, true);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            StarMoviesActivity starMoviesActivity;
            int i;
            StarMoviesActivity starMoviesActivity2 = StarMoviesActivity.this;
            starMoviesActivity2.f21761x = starMoviesActivity2.f21761x == 1 ? 0 : 1;
            if (StarMoviesActivity.this.f21761x == 1) {
                starMoviesActivity = StarMoviesActivity.this;
                i = R.string.star_subscribed;
            } else {
                starMoviesActivity = StarMoviesActivity.this;
                i = R.string.cancel_star_subscribed;
            }
            C1465z.m7463e(starMoviesActivity, starMoviesActivity.getString(i));
            StarMoviesActivity.this.m25708O0();
            C7759c.m32683c().mo26425l(new C5344a0(StarMoviesActivity.this.f21758u, StarMoviesActivity.this.f21761x));
        }
    }

    /* renamed from: K0 */
    private final void m25704K0() {
        C5456i.m24297b().mo20982C(this.f21758u).mo24599k(C1459v.m7424f(this)).mo24598d(new C5798a());
    }

    /* renamed from: L0 */
    private final void m25705L0() {
        List m30488i;
        List m30488i2;
        m25708O0();
        ((Button) findViewById(R$id.btnAction)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarMoviesActivity.m25706M0(StarMoviesActivity.this, view);
            }
        });
        int i = R$id.viewPager;
        ((ViewPager) findViewById(i)).setOffscreenPageLimit(4);
        AbstractC0546j mo3155c0 = mo3155c0();
        C7234l.m30616d(mo3155c0, "supportFragmentManager");
        StarMovieListFragment.C5569a c5569a = StarMovieListFragment.f21207f;
        m30488i = C7143l.m30488i(c5569a.mo21256a(this.f21758u, 1), c5569a.mo21256a(this.f21758u, 2), c5569a.mo21256a(this.f21758u, 3), c5569a.mo21256a(this.f21758u, 4));
        m30488i2 = C7143l.m30488i("最多播放", "最多好评", "最多收藏", "最新发布");
        ((ViewPager) findViewById(i)).setAdapter(new C5297p(mo3155c0, m30488i, m30488i2));
        ((SlidingTabLayout) findViewById(R$id.tabLayout)).setViewPager((ViewPager) findViewById(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public static final void m25706M0(StarMoviesActivity starMoviesActivity, View view) {
        C7234l.m30617e(starMoviesActivity, "this$0");
        if (ApplicationC5319b.f20658h.mo12209l()) {
            C5352i.m23845w(starMoviesActivity);
        } else {
            starMoviesActivity.m25704K0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public final void m25708O0() {
        int i = R$id.btnAction;
        ((Button) findViewById(i)).setBackgroundResource(this.f21761x == 1 ? R.drawable.holo_btn_selector : R.drawable.normal_btn_selector);
        ((Button) findViewById(i)).setTextColor(C0453b.m2466b(this, this.f21761x == 1 ? R.color.color_33 : R.color.white));
        ((Button) findViewById(i)).setText(this.f21761x == 1 ? "已关注" : "+ 关注");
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
            this.f21758u = stringExtra;
            String stringExtra2 = intent.getStringExtra("name");
            if (stringExtra2 != null) {
                str = stringExtra2;
            }
            this.f21759v = str;
            this.f21760w = intent.getIntExtra("movieNum", 0);
            this.f21761x = intent.getIntExtra("isSubscribed", 0);
        }
        mo12188C0();
        mo12190F0(this.f21759v + '(' + this.f21760w + "部)");
        m25705L0();
    }
}
