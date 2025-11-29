package com.limit.cache.p348ui.page.main;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.bean.Advertisment;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.bumptech.glide.load.p285q.p286d.C3852i;
import com.google.android.exoplayer2.upstream.AbstractC4571c0;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import com.gyf.immersionbar.C5160h;
import com.gyf.immersionbar.EnumC5152b;
import com.limit.cache.R$id;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p342e.C5580b;
import com.limit.cache.p343f.C5584d;
import com.limit.cache.p343f.p344j.C5603h;
import com.limit.cache.p345g.C5638k;
import com.limit.cache.p346h.C5655d0;
import com.limit.cache.p346h.C5672n;
import com.limit.cache.p347i.AbstractC5697g;
import com.limit.cache.p348ui.widget.CircleProgress;
import com.p490wr.p491xf0493707.R;
import com.shuyu.gsyvideoplayer.p362l.C6574a;
import com.shuyu.gsyvideoplayer.p365o.C6596e;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6817am;
import java.io.File;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.exo2.AbstractC8209xc9807453;
import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager;
import tv.danmaku.ijk.media.exo2.ExoSourceManager;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.page.main.WelComeActivity */
/* loaded from: classes.dex */
public final class WelComeActivity extends PlayerBaseActivity implements AbstractC5697g {

    /* renamed from: u */
    private C5638k f24601u;

    /* renamed from: v */
    private boolean f24602v;

    /* renamed from: w */
    private CircleProgress f24603w;

    /* renamed from: x */
    private CountDownTimer f24604x;

    /* renamed from: com.limit.cache.ui.page.main.WelComeActivity$a */
    /* loaded from: classes.dex */
    public static final class C6125a implements AbstractC8209xc9807453 {
        C6125a() {
        }

        @Override // tv.danmaku.ijk.media.exo2.AbstractC8209xc9807453
        public AbstractC4571c0.AbstractC4572a getHttpDataSourceFactory(String str, AbstractC4612l0 abstractC4612l0, int i, int i2, boolean z) {
            return new C5580b(str, abstractC4612l0, 120000, i2, true);
        }

        @Override // tv.danmaku.ijk.media.exo2.AbstractC8209xc9807453
        public AbstractC2240e0 getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
            return null;
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.WelComeActivity$b */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC6126b extends CountDownTimer {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC6126b(long j) {
            super(j, 100L);
            WelComeActivity.this = r3;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            WelComeActivity welComeActivity = WelComeActivity.this;
            int i = R$id.btnSkip;
            FrameLayout frameLayout = (FrameLayout) welComeActivity.findViewById(i);
            if (frameLayout != null) {
                frameLayout.setEnabled(true);
            }
            ((TextView) WelComeActivity.this.findViewById(R$id.tvJump)).setText("进入");
            CircleProgress circleProgress = WelComeActivity.this.f24603w;
            if (circleProgress != null) {
                circleProgress.setCurProgress(5000.0f);
            }
            FrameLayout frameLayout2 = (FrameLayout) WelComeActivity.this.findViewById(i);
            if (frameLayout2 == null) {
                return;
            }
            frameLayout2.setVisibility(0);
        }

        @Override // android.os.CountDownTimer
        @SuppressLint({"SetTextI18n"})
        public void onTick(long j) {
            WelComeActivity welComeActivity = WelComeActivity.this;
            int i = R$id.btnSkip;
            FrameLayout frameLayout = (FrameLayout) welComeActivity.findViewById(i);
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            FrameLayout frameLayout2 = (FrameLayout) WelComeActivity.this.findViewById(i);
            if (frameLayout2 != null) {
                frameLayout2.setEnabled(false);
            }
            ((TextView) WelComeActivity.this.findViewById(R$id.tvJump)).setText(String.valueOf(j / ((long) IjkMediaCodecInfo.RANK_MAX)));
            CircleProgress circleProgress = WelComeActivity.this.f24603w;
            if (circleProgress == null) {
                return;
            }
            circleProgress.setCurProgress((float) (5000 - j));
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.WelComeActivity$c */
    /* loaded from: classes.dex */
    public static final class C6127c implements ViewPager.AbstractC0835j {

        /* renamed from: b */
        final /* synthetic */ List<Advertisment> f24607b;

        /* JADX WARN: Multi-variable type inference failed */
        C6127c(List<? extends Advertisment> list) {
            WelComeActivity.this = r1;
            this.f24607b = list;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: b */
        public void mo5002b(int i, float f, int i2) {
            ((XBanner) WelComeActivity.this.findViewById(R$id.banner)).m5004C();
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: c */
        public void mo5001c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: d */
        public void mo5000d(int i) {
            if (i == this.f24607b.size() - 1) {
                WelComeActivity.this.m6172d1(0);
            } else {
                WelComeActivity.this.m6172d1(1);
            }
        }
    }

    /* renamed from: R0 */
    private final void m6184R0() {
        m6181U0();
        m6180V0();
        m6168g1(new C5638k(this));
        C5638k c5638k = this.f24601u;
        if (c5638k == null) {
            return;
        }
        c5638k.m7730G();
    }

    /* renamed from: S0 */
    private final void m6183S0() {
        C5160h.m9301q0(this).m9345O(R.color.color_translate).m9356D(EnumC5152b.FLAG_HIDE_BAR).m9355E();
    }

    /* renamed from: T0 */
    private final void m6182T0() {
        GSYVideoType.setRenderType(2);
        C6596e.m5084b(Exo2PlayerManager.class);
        C6574a.m5138b(ExoPlayerCacheManager.class);
        Debuger.enable();
        ExoSourceManager.setSkipSSLChain(true);
        ExoSourceManager.m14x9abfabb1(new C6125a());
    }

    /* renamed from: W0 */
    public static final void m6179W0(WelComeActivity welComeActivity, XBanner xBanner, Object obj, View view, int i) {
        C7603l.m1980e(welComeActivity, "this$0");
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.basics.frame.bean.Advertisment");
        Advertisment advertisment = (Advertisment) obj;
        C5584d.f23406a.m7850a((Activity) ((XBanner) welComeActivity.findViewById(R$id.banner)).getContext(), advertisment.getId());
        welComeActivity.f24602v = true;
        C5477j.m8316a(welComeActivity, advertisment);
    }

    /* renamed from: X0 */
    public static final void m6178X0(XBanner xBanner, Object obj, View view, int i) {
        C7603l.m1980e(obj, "model");
        C7603l.m1980e(view, "view");
        C1457d.f6844a.m21747d((ImageView) view, ((Advertisment) obj).getPic(), new C3852i());
    }

    /* renamed from: Y0 */
    public static final void m6177Y0(WelComeActivity welComeActivity, View view) {
        C7603l.m1980e(welComeActivity, "this$0");
        welComeActivity.f24602v = true;
        C5638k c5638k = welComeActivity.f24601u;
        if (c5638k == null) {
            return;
        }
        c5638k.m7731F();
    }

    /* renamed from: e1 */
    public static final void m6171e1(WelComeActivity welComeActivity, int i) {
        C7603l.m1980e(welComeActivity, "this$0");
        ((XBanner) welComeActivity.findViewById(R$id.banner)).m4980x(i, true);
    }

    /* renamed from: f1 */
    private final void m6170f1(List<? extends Advertisment> list) {
        if (list.size() > 1) {
            m6172d1(1);
        }
        ((XBanner) findViewById(R$id.banner)).setOnPageChangeListener(new C6127c(list));
    }

    /* renamed from: U0 */
    public void m6181U0() {
        this.f24603w = (CircleProgress) findViewById(R.id.progress);
    }

    /* renamed from: V0 */
    public void m6180V0() {
        int i = R$id.banner;
        ((XBanner) findViewById(i)).setOnItemClickListener(new XBanner.AbstractC6656c() { // from class: com.limit.cache.ui.page.main.d2
            {
                WelComeActivity.this = this;
            }

            @Override // com.stx.xhb.xbanner.XBanner.AbstractC6656c
            /* renamed from: a */
            public final void mo4977a(XBanner xBanner, Object obj, View view, int i2) {
                WelComeActivity.m6179W0(WelComeActivity.this, xBanner, obj, view, i2);
            }
        });
        ((XBanner) findViewById(i)).m4983u(C6147e2.f24633a);
        ((FrameLayout) findViewById(R$id.btnSkip)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.f2
            {
                WelComeActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WelComeActivity.m6177Y0(WelComeActivity.this, view);
            }
        });
    }

    /* renamed from: d1 */
    public final void m6172d1(final int i) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.limit.cache.ui.page.main.g2
            {
                WelComeActivity.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                WelComeActivity.m6171e1(WelComeActivity.this, i);
            }
        }, 3000L);
    }

    @Override // com.limit.cache.p347i.AbstractC5697g
    /* renamed from: g0 */
    public void mo6169g0(List<? extends Advertisment> list) {
        ((ConstraintLayout) findViewById(R$id.cst)).setVisibility(8);
        ((FrameLayout) findViewById(R$id.btnSkip)).setVisibility(0);
        if (list == null) {
            C5638k c5638k = this.f24601u;
            if (c5638k == null) {
                return;
            }
            c5638k.m7731F();
            return;
        }
        int i = R$id.banner;
        ((XBanner) findViewById(i)).setVisibility(0);
        if (list.size() > 2) {
            ((XBanner) findViewById(i)).setAutoPlayAble(true);
        } else {
            ((XBanner) findViewById(i)).setAutoPlayAble(false);
            ((XBanner) findViewById(i)).setAllowUserScrollable(false);
            m6170f1(list);
        }
        XBanner xBanner = (XBanner) findViewById(i);
        if (xBanner != null) {
            xBanner.m4979y(R.layout.xbanner_item_image, list);
        }
        CountDownTimerC6126b countDownTimerC6126b = new CountDownTimerC6126b(6000L);
        this.f24604x = countDownTimerC6126b;
        if (countDownTimerC6126b == null) {
            return;
        }
        countDownTimerC6126b.start();
    }

    /* renamed from: g1 */
    public void m6168g1(C5638k c5638k) {
        C7603l.m1980e(c5638k, C6817am.f26940ax);
        this.f24601u = c5638k;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"CheckResult"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!isTaskRoot()) {
            finish();
            return;
        }
        setContentView(R.layout.activity_welcome);
        m6183S0();
        if (C5655d0.f23505a.m7680a(this)) {
            C5672n.m7651p(this);
            return;
        }
        m6182T0();
        m6184R0();
        C8162c.m177c().m164p(this);
        if (C5479l.m8250l() == null) {
            return;
        }
        C5603h.f23433a.m7801m(C5479l.m8250l());
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.f24604x;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        C8162c.m177c().m162r(this);
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void updateUserLocalDataEvent(UpdateUserClearInfoEvent updateUserClearInfoEvent) {
        C5638k c5638k = this.f24601u;
        if (c5638k == null) {
            return;
        }
        c5638k.m7730G();
    }
}
