package com.limit.cache.p343ui.page.main;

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
import com.bumptech.glide.load.p281q.p282d.C3761i;
import com.google.android.exoplayer2.upstream.AbstractC4476c0;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import com.gyf.immersionbar.C5062h;
import com.gyf.immersionbar.EnumC5054b;
import com.limit.cache.R$id;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p338e.C5442b;
import com.limit.cache.p339f.C5446d;
import com.limit.cache.p340g.C5485i;
import com.limit.cache.p341h.C5505i;
import com.limit.cache.p341h.C5526y;
import com.limit.cache.p342i.AbstractC5533e;
import com.limit.cache.p343ui.widget.CircleProgress;
import com.p486fq.p000x2d5a7ca1.R;
import com.shuyu.gsyvideoplayer.p358l.C6205a;
import com.shuyu.gsyvideoplayer.p361o.C6227e;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6448am;
import java.io.File;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.exo2.AbstractC7864xc9807453;
import p485tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import p485tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager;
import p485tv.danmaku.ijk.media.exo2.ExoSourceManager;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.page.main.WelComeActivity */
/* loaded from: classes.dex */
public final class WelComeActivity extends PlayerBaseActivity implements AbstractC5533e {

    /* renamed from: u */
    private C5485i f21821u;

    /* renamed from: v */
    private boolean f21822v;

    /* renamed from: w */
    private CircleProgress f21823w;

    /* renamed from: x */
    private CountDownTimer f21824x;

    /* renamed from: com.limit.cache.ui.page.main.WelComeActivity$a */
    /* loaded from: classes.dex */
    public static final class C5819a implements AbstractC7864xc9807453 {
        C5819a() {
        }

        @Override // p485tv.danmaku.ijk.media.exo2.AbstractC7864xc9807453
        public AbstractC4476c0.AbstractC4477a getHttpDataSourceFactory(String str, AbstractC4517l0 abstractC4517l0, int i, int i2, boolean z) {
            return new C5442b(str, abstractC4517l0, 120000, i2, true);
        }

        @Override // p485tv.danmaku.ijk.media.exo2.AbstractC7864xc9807453
        public AbstractC2198e0 getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
            return null;
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.WelComeActivity$b */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5820b extends CountDownTimer {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5820b(long j) {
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
            CircleProgress circleProgress = WelComeActivity.this.f21823w;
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
            CircleProgress circleProgress = WelComeActivity.this.f21823w;
            if (circleProgress == null) {
                return;
            }
            circleProgress.setCurProgress((float) (5000 - j));
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.WelComeActivity$c */
    /* loaded from: classes.dex */
    public static final class C5821c implements ViewPager.AbstractC0811j {

        /* renamed from: b */
        final /* synthetic */ List<Advertisment> f21827b;

        /* JADX WARN: Multi-variable type inference failed */
        C5821c(List<? extends Advertisment> list) {
            WelComeActivity.this = r1;
            this.f21827b = list;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: a */
        public void mo4844a(int i, float f, int i2) {
            ((XBanner) WelComeActivity.this.findViewById(R$id.banner)).mo23192C();
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: c */
        public void mo4846c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: d */
        public void mo4847d(int i) {
            if (i == this.f21827b.size() - 1) {
                WelComeActivity.this.mo21530T0(0);
            } else {
                WelComeActivity.this.mo21530T0(1);
            }
        }
    }

    /* renamed from: H0 */
    private final void m25857H0() {
        mo21528K0();
        mo21529L0();
        mo21531W0(new C5485i(this));
        C5485i c5485i = this.f21821u;
        if (c5485i == null) {
            return;
        }
        c5485i.mo21133G();
    }

    /* renamed from: I0 */
    private final void m25858I0() {
        C5062h.m22686q0(this).mo18437O(R.color.color_translate).mo18431D(EnumC5054b.FLAG_HIDE_BAR).mo18432E();
    }

    /* renamed from: J0 */
    private final void m25859J0() {
        GSYVideoType.setRenderType(2);
        C6227e.m27079b(Exo2PlayerManager.class);
        C6205a.m27002b(ExoPlayerCacheManager.class);
        Debuger.enable();
        ExoSourceManager.setSkipSSLChain(true);
        ExoSourceManager.m32898x9abfabb1(new C5819a());
    }

    /* renamed from: M0 */
    public static final void m25860M0(WelComeActivity welComeActivity, XBanner xBanner, Object obj, View view, int i) {
        C7234l.m30617e(welComeActivity, "this$0");
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.basics.frame.bean.Advertisment");
        Advertisment advertisment = (Advertisment) obj;
        C5446d.f20950a.mo21078a((Activity) ((XBanner) welComeActivity.findViewById(R$id.banner)).getContext(), advertisment.getId());
        welComeActivity.f21822v = true;
        C5352i.m23823a(welComeActivity, advertisment);
    }

    /* renamed from: N0 */
    public static final void m25861N0(XBanner xBanner, Object obj, View view, int i) {
        C7234l.m30617e(obj, "model");
        C7234l.m30617e(view, "view");
        C1427c.f6839a.mo6740d((ImageView) view, ((Advertisment) obj).getPic(), new C3761i());
    }

    /* renamed from: O0 */
    public static final void m25862O0(WelComeActivity welComeActivity, View view) {
        C7234l.m30617e(welComeActivity, "this$0");
        welComeActivity.f21822v = true;
        C5485i c5485i = welComeActivity.f21821u;
        if (c5485i == null) {
            return;
        }
        c5485i.mo21132F();
    }

    /* renamed from: U0 */
    public static final void m25867U0(WelComeActivity welComeActivity, int i) {
        C7234l.m30617e(welComeActivity, "this$0");
        ((XBanner) welComeActivity.findViewById(R$id.banner)).mo23222x(i, true);
    }

    /* renamed from: V0 */
    private final void m25868V0(List<? extends Advertisment> list) {
        if (list.size() > 1) {
            mo21530T0(1);
        }
        ((XBanner) findViewById(R$id.banner)).setOnPageChangeListener(new C5821c(list));
    }

    /* renamed from: K0 */
    public void mo21528K0() {
        this.f21823w = (CircleProgress) findViewById(R.id.progress);
    }

    /* renamed from: L0 */
    public void mo21529L0() {
        int i = R$id.banner;
        ((XBanner) findViewById(i)).setOnItemClickListener(new XBanner.AbstractC6287c() { // from class: com.limit.cache.ui.page.main.s1
            {
                WelComeActivity.this = this;
            }

            @Override // com.stx.xhb.xbanner.XBanner.AbstractC6287c
            /* renamed from: a */
            public final void mo19343a(XBanner xBanner, Object obj, View view, int i2) {
                WelComeActivity.m25860M0(WelComeActivity.this, xBanner, obj, view, i2);
            }
        });
        ((XBanner) findViewById(i)).mo23221u(C5881t1.f21898a);
        ((FrameLayout) findViewById(R$id.btnSkip)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.u1
            {
                WelComeActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WelComeActivity.m25862O0(WelComeActivity.this, view);
            }
        });
    }

    /* renamed from: T0 */
    public final void mo21530T0(final int i) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.limit.cache.ui.page.main.v1
            {
                WelComeActivity.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                WelComeActivity.m25867U0(WelComeActivity.this, i);
            }
        }, 3000L);
    }

    @Override // com.limit.cache.p342i.AbstractC5533e
    /* renamed from: W */
    public void mo21198W(List<? extends Advertisment> list) {
        ((ConstraintLayout) findViewById(R$id.cst)).setVisibility(8);
        ((FrameLayout) findViewById(R$id.btnSkip)).setVisibility(0);
        if (list == null) {
            C5485i c5485i = this.f21821u;
            if (c5485i == null) {
                return;
            }
            c5485i.mo21132F();
            return;
        }
        int i = R$id.banner;
        ((XBanner) findViewById(i)).setVisibility(0);
        if (list.size() > 2) {
            ((XBanner) findViewById(i)).setAutoPlayAble(true);
        } else {
            ((XBanner) findViewById(i)).setAutoPlayAble(false);
            ((XBanner) findViewById(i)).setAllowUserScrollable(false);
            m25868V0(list);
        }
        XBanner xBanner = (XBanner) findViewById(i);
        if (xBanner != null) {
            xBanner.mo23223y(R.layout.xbanner_item_image, list);
        }
        CountDownTimerC5820b countDownTimerC5820b = new CountDownTimerC5820b(6000L);
        this.f21824x = countDownTimerC5820b;
        if (countDownTimerC5820b == null) {
            return;
        }
        countDownTimerC5820b.start();
    }

    /* renamed from: W0 */
    public void mo21531W0(C5485i c5485i) {
        C7234l.m30617e(c5485i, C6448am.f24021ax);
        this.f21821u = c5485i;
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
        m25858I0();
        if (C5526y.f21069a.mo21176a(this)) {
            C5505i.m24445c(this);
            return;
        }
        m25859J0();
        m25857H0();
        C7759c.m32683c().mo26426p(this);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.f21824x;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        C7759c.m32683c().mo26427r(this);
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void updateUserLocalDataEvent(UpdateUserClearInfoEvent updateUserClearInfoEvent) {
        C5485i c5485i = this.f21821u;
        if (c5485i == null) {
            return;
        }
        c5485i.mo21133G();
    }
}
