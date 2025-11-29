package com.limit.cache.p342ui.page.main;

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
import com.bumptech.glide.load.p280q.p281d.C3779i;
import com.google.android.exoplayer2.upstream.AbstractC4498c0;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import com.gyf.immersionbar.C5087h;
import com.gyf.immersionbar.EnumC5079b;
import com.limit.cache.R$id;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p337e.C5468b;
import com.limit.cache.p338f.C5472d;
import com.limit.cache.p339g.C5511i;
import com.limit.cache.p340h.C5531i;
import com.limit.cache.p340h.C5552y;
import com.limit.cache.p341i.AbstractC5559e;
import com.limit.cache.p342ui.widget.CircleProgress;
import com.p481cw.p482x173d658.R;
import com.shuyu.gsyvideoplayer.p357l.C6232a;
import com.shuyu.gsyvideoplayer.p360o.C6254e;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6475am;
import java.io.File;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.exo2.AbstractC7833xc9807453;
import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager;
import tv.danmaku.ijk.media.exo2.ExoSourceManager;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.page.main.WelComeActivity */
/* loaded from: classes.dex */
public final class WelComeActivity extends PlayerBaseActivity implements AbstractC5559e {

    /* renamed from: u */
    private C5511i f23973u;

    /* renamed from: v */
    private boolean f23974v;

    /* renamed from: w */
    private CircleProgress f23975w;

    /* renamed from: x */
    private CountDownTimer f23976x;

    /* renamed from: com.limit.cache.ui.page.main.WelComeActivity$a */
    /* loaded from: classes.dex */
    public static final class C5845a implements AbstractC7833xc9807453 {
        C5845a() {
        }

        @Override // tv.danmaku.ijk.media.exo2.AbstractC7833xc9807453
        public AbstractC4498c0.AbstractC4499a getHttpDataSourceFactory(String str, AbstractC4539l0 abstractC4539l0, int i, int i2, boolean z) {
            return new C5468b(str, abstractC4539l0, 120000, i2, true);
        }

        @Override // tv.danmaku.ijk.media.exo2.AbstractC7833xc9807453
        public AbstractC2216e0 getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
            return null;
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.WelComeActivity$b */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5846b extends CountDownTimer {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5846b(long j) {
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
            CircleProgress circleProgress = WelComeActivity.this.f23975w;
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
            CircleProgress circleProgress = WelComeActivity.this.f23975w;
            if (circleProgress == null) {
                return;
            }
            circleProgress.setCurProgress((float) (5000 - j));
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.WelComeActivity$c */
    /* loaded from: classes.dex */
    public static final class C5847c implements ViewPager.AbstractC0828j {

        /* renamed from: b */
        final /* synthetic */ List<Advertisment> f23979b;

        /* JADX WARN: Multi-variable type inference failed */
        C5847c(List<? extends Advertisment> list) {
            WelComeActivity.this = r1;
            this.f23979b = list;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: a */
        public void mo4875a(int i, float f, int i2) {
            ((XBanner) WelComeActivity.this.findViewById(R$id.banner)).m4877C();
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: c */
        public void mo4874c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: d */
        public void mo4873d(int i) {
            if (i == this.f23979b.size() - 1) {
                WelComeActivity.this.m5897T0(0);
            } else {
                WelComeActivity.this.m5897T0(1);
            }
        }
    }

    /* renamed from: H0 */
    private final void m5909H0() {
        m5906K0();
        m5905L0();
        m5893W0(new C5511i(this));
        C5511i c5511i = this.f23973u;
        if (c5511i == null) {
            return;
        }
        c5511i.m7038G();
    }

    /* renamed from: I0 */
    private final void m5908I0() {
        C5087h.m8391q0(this).m8435O(R.color.color_translate).m8446D(EnumC5079b.FLAG_HIDE_BAR).m8445E();
    }

    /* renamed from: J0 */
    private final void m5907J0() {
        GSYVideoType.setRenderType(2);
        C6254e.m4957b(Exo2PlayerManager.class);
        C6232a.m5011b(ExoPlayerCacheManager.class);
        Debuger.enable();
        ExoSourceManager.setSkipSSLChain(true);
        ExoSourceManager.m14x9abfabb1(new C5845a());
    }

    /* renamed from: M0 */
    public static final void m5904M0(WelComeActivity welComeActivity, XBanner xBanner, Object obj, View view, int i) {
        C7261l.m1863e(welComeActivity, "this$0");
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.basics.frame.bean.Advertisment");
        Advertisment advertisment = (Advertisment) obj;
        C5472d.f23102a.m7112a((Activity) ((XBanner) welComeActivity.findViewById(R$id.banner)).getContext(), advertisment.getId());
        welComeActivity.f23974v = true;
        C5377i.m7513a(welComeActivity, advertisment);
    }

    /* renamed from: N0 */
    public static final void m5903N0(XBanner xBanner, Object obj, View view, int i) {
        C7261l.m1863e(obj, "model");
        C7261l.m1863e(view, "view");
        C1445c.f6845a.m20704d((ImageView) view, ((Advertisment) obj).getPic(), new C3779i());
    }

    /* renamed from: O0 */
    public static final void m5902O0(WelComeActivity welComeActivity, View view) {
        C7261l.m1863e(welComeActivity, "this$0");
        welComeActivity.f23974v = true;
        C5511i c5511i = welComeActivity.f23973u;
        if (c5511i == null) {
            return;
        }
        c5511i.m7039F();
    }

    /* renamed from: U0 */
    public static final void m5896U0(WelComeActivity welComeActivity, int i) {
        C7261l.m1863e(welComeActivity, "this$0");
        ((XBanner) welComeActivity.findViewById(R$id.banner)).m4853x(i, true);
    }

    /* renamed from: V0 */
    private final void m5895V0(List<? extends Advertisment> list) {
        if (list.size() > 1) {
            m5897T0(1);
        }
        ((XBanner) findViewById(R$id.banner)).setOnPageChangeListener(new C5847c(list));
    }

    /* renamed from: K0 */
    public void m5906K0() {
        this.f23975w = (CircleProgress) findViewById(R.id.progress);
    }

    /* renamed from: L0 */
    public void m5905L0() {
        int i = R$id.banner;
        ((XBanner) findViewById(i)).setOnItemClickListener(new XBanner.AbstractC6314c() { // from class: com.limit.cache.ui.page.main.s1
            {
                WelComeActivity.this = this;
            }

            @Override // com.stx.xhb.xbanner.XBanner.AbstractC6314c
            /* renamed from: a */
            public final void mo4850a(XBanner xBanner, Object obj, View view, int i2) {
                WelComeActivity.m5904M0(WelComeActivity.this, xBanner, obj, view, i2);
            }
        });
        ((XBanner) findViewById(i)).m4856u(C5907t1.f24050a);
        ((FrameLayout) findViewById(R$id.btnSkip)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.u1
            {
                WelComeActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WelComeActivity.m5902O0(WelComeActivity.this, view);
            }
        });
    }

    /* renamed from: T0 */
    public final void m5897T0(final int i) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.limit.cache.ui.page.main.v1
            {
                WelComeActivity.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                WelComeActivity.m5896U0(WelComeActivity.this, i);
            }
        }, 3000L);
    }

    @Override // com.limit.cache.p341i.AbstractC5559e
    /* renamed from: W */
    public void mo5894W(List<? extends Advertisment> list) {
        ((ConstraintLayout) findViewById(R$id.cst)).setVisibility(8);
        ((FrameLayout) findViewById(R$id.btnSkip)).setVisibility(0);
        if (list == null) {
            C5511i c5511i = this.f23973u;
            if (c5511i == null) {
                return;
            }
            c5511i.m7039F();
            return;
        }
        int i = R$id.banner;
        ((XBanner) findViewById(i)).setVisibility(0);
        if (list.size() > 2) {
            ((XBanner) findViewById(i)).setAutoPlayAble(true);
        } else {
            ((XBanner) findViewById(i)).setAutoPlayAble(false);
            ((XBanner) findViewById(i)).setAllowUserScrollable(false);
            m5895V0(list);
        }
        XBanner xBanner = (XBanner) findViewById(i);
        if (xBanner != null) {
            xBanner.m4852y(R.layout.xbanner_item_image, list);
        }
        CountDownTimerC5846b countDownTimerC5846b = new CountDownTimerC5846b(6000L);
        this.f23976x = countDownTimerC5846b;
        if (countDownTimerC5846b == null) {
            return;
        }
        countDownTimerC5846b.start();
    }

    /* renamed from: W0 */
    public void m5893W0(C5511i c5511i) {
        C7261l.m1863e(c5511i, C6475am.f26182ax);
        this.f23973u = c5511i;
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
        m5908I0();
        if (C5552y.f23221a.m6926a(this)) {
            C5531i.m6996c(this);
            return;
        }
        m5907J0();
        m5909H0();
        C7786c.m177c().m164p(this);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.f23976x;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        C7786c.m177c().m162r(this);
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void updateUserLocalDataEvent(UpdateUserClearInfoEvent updateUserClearInfoEvent) {
        C5511i c5511i = this.f23973u;
        if (c5511i == null) {
            return;
        }
        c5511i.m7038G();
    }
}
