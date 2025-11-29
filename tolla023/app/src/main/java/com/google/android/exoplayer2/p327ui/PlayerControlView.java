package com.google.android.exoplayer2.p327ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.p327ui.AbstractC4552u0;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p063c.p120j.p121a.p122a.AbstractC2089j0;
import p063c.p120j.p121a.p122a.AbstractC2133k1;
import p063c.p120j.p121a.p122a.AbstractC2225m1;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2090j1;
import p063c.p120j.p121a.p122a.C2132k0;
import p063c.p120j.p121a.p122a.C2218l1;
import p063c.p120j.p121a.p122a.C2456p0;
import p063c.p120j.p121a.p122a.C2539t0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p166o2.C2448l;
import p063c.p120j.p121a.p122a.p167p2.C2468e0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.exoplayer2.ui.PlayerControlView */
/* loaded from: classes.dex */
public class PlayerControlView extends FrameLayout {

    /* renamed from: A */
    private final Drawable f16840A;

    /* renamed from: B */
    private final Drawable f16841B;

    /* renamed from: C */
    private final float f16842C;

    /* renamed from: D */
    private final float f16843D;

    /* renamed from: G */
    private final String f16844G;

    /* renamed from: H */
    private final String f16845H;

    /* renamed from: I */
    private AbstractC2225m1 f16846I;

    /* renamed from: J */
    private AbstractC2089j0 f16847J;

    /* renamed from: K */
    private AbstractC4463c f16848K;

    /* renamed from: L */
    private AbstractC2133k1 f16849L;

    /* renamed from: M */
    private boolean f16850M;

    /* renamed from: N */
    private boolean f16851N;

    /* renamed from: O */
    private boolean f16852O;

    /* renamed from: P */
    private boolean f16853P;

    /* renamed from: Q */
    private int f16854Q;

    /* renamed from: R */
    private int f16855R;

    /* renamed from: S */
    private int f16856S;

    /* renamed from: T */
    private boolean f16857T;

    /* renamed from: U */
    private boolean f16858U;

    /* renamed from: V */
    private boolean f16859V;

    /* renamed from: W */
    private boolean f16860W;

    /* renamed from: a */
    private final View$OnClickListenerC4462b f16861a;

    /* renamed from: a0 */
    private boolean f16862a0;

    /* renamed from: b */
    private final CopyOnWriteArrayList<AbstractC4464d> f16863b;

    /* renamed from: b0 */
    private long f16864b0;

    /* renamed from: c */
    private final View f16865c;

    /* renamed from: c0 */
    private long[] f16866c0;

    /* renamed from: d */
    private final View f16867d;

    /* renamed from: d0 */
    private boolean[] f16868d0;

    /* renamed from: e */
    private final View f16869e;

    /* renamed from: e0 */
    private long[] f16870e0;

    /* renamed from: f */
    private final View f16871f;

    /* renamed from: f0 */
    private boolean[] f16872f0;

    /* renamed from: g */
    private final View f16873g;

    /* renamed from: g0 */
    private long f16874g0;

    /* renamed from: h */
    private final View f16875h;

    /* renamed from: i */
    private final ImageView f16876i;

    /* renamed from: j */
    private final ImageView f16877j;

    /* renamed from: k */
    private final View f16878k;

    /* renamed from: l */
    private final TextView f16879l;

    /* renamed from: m */
    private final TextView f16880m;

    /* renamed from: n */
    private final AbstractC4552u0 f16881n;

    /* renamed from: o */
    private final StringBuilder f16882o;

    /* renamed from: p */
    private final Formatter f16883p;

    /* renamed from: q */
    private final AbstractC2563y1.C2565b f16884q;

    /* renamed from: r */
    private final AbstractC2563y1.C2566c f16885r;

    /* renamed from: s */
    private final Runnable f16886s;

    /* renamed from: t */
    private final Runnable f16887t;

    /* renamed from: u */
    private final Drawable f16888u;

    /* renamed from: v */
    private final Drawable f16889v;

    /* renamed from: w */
    private final Drawable f16890w;

    /* renamed from: x */
    private final String f16891x;

    /* renamed from: y */
    private final String f16892y;

    /* renamed from: z */
    private final String f16893z;

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$b */
    /* loaded from: classes.dex */
    private final class View$OnClickListenerC4462b implements AbstractC2225m1.AbstractC2226a, AbstractC4552u0.AbstractC4553a, View.OnClickListener {
        private View$OnClickListenerC4462b() {
        }

        @Override // com.google.android.exoplayer2.p327ui.AbstractC4552u0.AbstractC4553a
        /* renamed from: a */
        public void mo12163a(AbstractC4552u0 abstractC4552u0, long j) {
            if (PlayerControlView.this.f16880m != null) {
                PlayerControlView.this.f16880m.setText(C2500p0.m18403d0(PlayerControlView.this.f16882o, PlayerControlView.this.f16883p, j));
            }
        }

        @Override // com.google.android.exoplayer2.p327ui.AbstractC4552u0.AbstractC4553a
        /* renamed from: b */
        public void mo12162b(AbstractC4552u0 abstractC4552u0, long j, boolean z) {
            PlayerControlView.this.f16853P = false;
            if (z || PlayerControlView.this.f16846I == null) {
                return;
            }
            PlayerControlView playerControlView = PlayerControlView.this;
            playerControlView.m12542N(playerControlView.f16846I, j);
        }

        @Override // com.google.android.exoplayer2.p327ui.AbstractC4552u0.AbstractC4553a
        /* renamed from: c */
        public void mo12161c(AbstractC4552u0 abstractC4552u0, long j) {
            PlayerControlView.this.f16853P = true;
            if (PlayerControlView.this.f16880m != null) {
                PlayerControlView.this.f16880m.setText(C2500p0.m18403d0(PlayerControlView.this.f16882o, PlayerControlView.this.f16883p, j));
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractC2225m1 abstractC2225m1 = PlayerControlView.this.f16846I;
            if (abstractC2225m1 == null) {
                return;
            }
            if (PlayerControlView.this.f16867d == view) {
                PlayerControlView.this.f16847J.mo19656j(abstractC2225m1);
            } else if (PlayerControlView.this.f16865c == view) {
                PlayerControlView.this.f16847J.mo19657i(abstractC2225m1);
            } else if (PlayerControlView.this.f16873g == view) {
                if (abstractC2225m1.mo17973G() == 4) {
                    return;
                }
                PlayerControlView.this.f16847J.mo19663c(abstractC2225m1);
            } else if (PlayerControlView.this.f16875h == view) {
                PlayerControlView.this.f16847J.mo19661e(abstractC2225m1);
            } else if (PlayerControlView.this.f16869e == view) {
                PlayerControlView.this.m12553C(abstractC2225m1);
            } else if (PlayerControlView.this.f16871f == view) {
                PlayerControlView.this.m12554B(abstractC2225m1);
            } else if (PlayerControlView.this.f16876i == view) {
                PlayerControlView.this.f16847J.mo19664b(abstractC2225m1, C2468e0.m18573a(abstractC2225m1.mo17954Q(), PlayerControlView.this.f16856S));
            } else if (PlayerControlView.this.f16877j != view) {
            } else {
                PlayerControlView.this.f16847J.mo19659g(abstractC2225m1, !abstractC2225m1.mo17948T());
            }
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public void onEvents(AbstractC2225m1 abstractC2225m1, AbstractC2225m1.C2227b c2227b) {
            if (c2227b.mo18272c(5, 6)) {
                PlayerControlView.this.m12536T();
            }
            if (c2227b.mo18272c(5, 6, 8)) {
                PlayerControlView.this.m12535U();
            }
            if (c2227b.mo18273b(9)) {
                PlayerControlView.this.m12534V();
            }
            if (c2227b.mo18273b(10)) {
                PlayerControlView.this.m12533W();
            }
            if (c2227b.mo18272c(9, 10, 12, 0)) {
                PlayerControlView.this.m12537S();
            }
            if (c2227b.mo18272c(12, 0)) {
                PlayerControlView.this.m12532X();
            }
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
        public /* synthetic */ void mo12x285eed75(boolean z) {
            C2218l1.m19516b(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        /* renamed from: onExperimentalSleepingForOffloadChanged */
        public /* synthetic */ void mo11x87d9a236(boolean z) {
            C2218l1.m19515c(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            C2218l1.m19514d(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            C2218l1.m19513e(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onLoadingChanged(boolean z) {
            C2218l1.m19512f(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onMediaItemTransition(C1627a1 c1627a1, int i) {
            C2218l1.m19511g(this, c1627a1, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            C2218l1.m19510h(this, z, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlaybackParametersChanged(C2090j1 c2090j1) {
            C2218l1.m19509i(this, c2090j1);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlaybackStateChanged(int i) {
            C2218l1.m19508j(this, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        /* renamed from: onPlaybackSuppressionReasonChanged */
        public /* synthetic */ void mo10x54c8497(int i) {
            C2218l1.m19507k(this, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlayerError(C2456p0 c2456p0) {
            C2218l1.m19506l(this, c2456p0);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            C2218l1.m19505m(this, z, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            C2218l1.m19504n(this, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onRepeatModeChanged(int i) {
            C2218l1.m19503o(this, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onSeekProcessed() {
            C2218l1.m19502p(this);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            C2218l1.m19501q(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onStaticMetadataChanged(List list) {
            C2218l1.m19500r(this, list);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onTimelineChanged(AbstractC2563y1 abstractC2563y1, int i) {
            C2218l1.m19499s(this, abstractC2563y1, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onTimelineChanged(AbstractC2563y1 abstractC2563y1, Object obj, int i) {
            C2218l1.m19498t(this, abstractC2563y1, obj, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onTracksChanged(C2289s0 c2289s0, C2448l c2448l) {
            C2218l1.m19497u(this, c2289s0, c2448l);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$c */
    /* loaded from: classes.dex */
    public interface AbstractC4463c {
        /* renamed from: a */
        void m12505a(long j, long j2);
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$d */
    /* loaded from: classes.dex */
    public interface AbstractC4464d {
        /* renamed from: a */
        void mo12462a(int i);
    }

    static {
        C2539t0.m18061a("goog.exo.ui");
    }

    public PlayerControlView(Context context) {
        this(context, null);
    }

    public PlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PlayerControlView(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) {
        super(context, attributeSet, i);
        AbstractC4552u0 abstractC4552u0;
        View findViewById;
        View findViewById2;
        View findViewById3;
        View findViewById4;
        View findViewById5;
        View findViewById6;
        ImageView imageView;
        ImageView imageView2;
        int i2 = C4509l0.f17189b;
        int i3 = 5000;
        this.f16854Q = 5000;
        this.f16856S = 0;
        this.f16855R = 200;
        this.f16864b0 = -9223372036854775807L;
        this.f16857T = true;
        this.f16858U = true;
        this.f16859V = true;
        this.f16860W = true;
        this.f16862a0 = false;
        int i4 = 15000;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C4517p0.f17305w, 0, 0);
            try {
                i3 = obtainStyledAttributes.getInt(C4517p0.f17233A, 5000);
                i4 = obtainStyledAttributes.getInt(C4517p0.f17309y, 15000);
                this.f16854Q = obtainStyledAttributes.getInt(C4517p0.f17241G, this.f16854Q);
                i2 = obtainStyledAttributes.getResourceId(C4517p0.f17307x, i2);
                this.f16856S = m12551E(obtainStyledAttributes, this.f16856S);
                this.f16857T = obtainStyledAttributes.getBoolean(C4517p0.f17239E, this.f16857T);
                this.f16858U = obtainStyledAttributes.getBoolean(C4517p0.f17235B, this.f16858U);
                this.f16859V = obtainStyledAttributes.getBoolean(C4517p0.f17238D, this.f16859V);
                this.f16860W = obtainStyledAttributes.getBoolean(C4517p0.f17237C, this.f16860W);
                this.f16862a0 = obtainStyledAttributes.getBoolean(C4517p0.f17240F, this.f16862a0);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(C4517p0.f17242H, this.f16855R));
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f16863b = new CopyOnWriteArrayList<>();
        this.f16884q = new AbstractC2563y1.C2565b();
        this.f16885r = new AbstractC2563y1.C2566c();
        StringBuilder sb = new StringBuilder();
        this.f16882o = sb;
        this.f16883p = new Formatter(sb, Locale.getDefault());
        this.f16866c0 = new long[0];
        this.f16868d0 = new boolean[0];
        this.f16870e0 = new long[0];
        this.f16872f0 = new boolean[0];
        View$OnClickListenerC4462b view$OnClickListenerC4462b = new View$OnClickListenerC4462b();
        this.f16861a = view$OnClickListenerC4462b;
        this.f16847J = new C2132k0(i4, i3);
        this.f16886s = new Runnable() { // from class: com.google.android.exoplayer2.ui.d
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView.this.m12535U();
            }
        };
        this.f16887t = new Runnable() { // from class: com.google.android.exoplayer2.ui.a
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView.this.m12550F();
            }
        };
        LayoutInflater.from(context).inflate(i2, this);
        setDescendantFocusability(262144);
        int i5 = C4505j0.f17143F;
        AbstractC4552u0 abstractC4552u02 = (AbstractC4552u0) findViewById(i5);
        View findViewById7 = findViewById(C4505j0.f17144G);
        DefaultTimeBar defaultTimeBar = abstractC4552u02;
        if (abstractC4552u02 == null) {
            if (findViewById7 == null) {
                this.f16881n = null;
                this.f16879l = (TextView) findViewById(C4505j0.f17168l);
                this.f16880m = (TextView) findViewById(C4505j0.f17141D);
                abstractC4552u0 = this.f16881n;
                if (abstractC4552u0 != null) {
                    abstractC4552u0.mo12164b(view$OnClickListenerC4462b);
                }
                findViewById = findViewById(C4505j0.f17139B);
                this.f16869e = findViewById;
                if (findViewById != null) {
                    findViewById.setOnClickListener(view$OnClickListenerC4462b);
                }
                findViewById2 = findViewById(C4505j0.f17138A);
                this.f16871f = findViewById2;
                if (findViewById2 != null) {
                    findViewById2.setOnClickListener(view$OnClickListenerC4462b);
                }
                findViewById3 = findViewById(C4505j0.f17142E);
                this.f16865c = findViewById3;
                if (findViewById3 != null) {
                    findViewById3.setOnClickListener(view$OnClickListenerC4462b);
                }
                findViewById4 = findViewById(C4505j0.f17179w);
                this.f16867d = findViewById4;
                if (findViewById4 != null) {
                    findViewById4.setOnClickListener(view$OnClickListenerC4462b);
                }
                findViewById5 = findViewById(C4505j0.f17146I);
                this.f16875h = findViewById5;
                if (findViewById5 != null) {
                    findViewById5.setOnClickListener(view$OnClickListenerC4462b);
                }
                findViewById6 = findViewById(C4505j0.f17172p);
                this.f16873g = findViewById6;
                if (findViewById6 != null) {
                    findViewById6.setOnClickListener(view$OnClickListenerC4462b);
                }
                imageView = (ImageView) findViewById(C4505j0.f17145H);
                this.f16876i = imageView;
                if (imageView != null) {
                    imageView.setOnClickListener(view$OnClickListenerC4462b);
                }
                imageView2 = (ImageView) findViewById(C4505j0.f17149L);
                this.f16877j = imageView2;
                if (imageView2 != null) {
                    imageView2.setOnClickListener(view$OnClickListenerC4462b);
                }
                View findViewById8 = findViewById(C4505j0.f17156S);
                this.f16878k = findViewById8;
                setShowVrButton(false);
                m12538R(false, false, findViewById8);
                Resources resources = context.getResources();
                this.f16842C = resources.getInteger(C4507k0.f17186b) / 100.0f;
                this.f16843D = resources.getInteger(C4507k0.f17185a) / 100.0f;
                this.f16888u = resources.getDrawable(C4501h0.f17117b);
                this.f16889v = resources.getDrawable(C4501h0.f17118c);
                this.f16890w = resources.getDrawable(C4501h0.f17116a);
                this.f16840A = resources.getDrawable(C4501h0.f17120e);
                this.f16841B = resources.getDrawable(C4501h0.f17119d);
                this.f16891x = resources.getString(C4513n0.f17213j);
                this.f16892y = resources.getString(C4513n0.f17214k);
                this.f16893z = resources.getString(C4513n0.f17212i);
                this.f16844G = resources.getString(C4513n0.f17217n);
                this.f16845H = resources.getString(C4513n0.f17216m);
            }
            DefaultTimeBar defaultTimeBar2 = new DefaultTimeBar(context, null, 0, attributeSet2);
            defaultTimeBar2.setId(i5);
            defaultTimeBar2.setLayoutParams(findViewById7.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById7.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById7);
            viewGroup.removeView(findViewById7);
            viewGroup.addView(defaultTimeBar2, indexOfChild);
            defaultTimeBar = defaultTimeBar2;
        }
        this.f16881n = defaultTimeBar;
        this.f16879l = (TextView) findViewById(C4505j0.f17168l);
        this.f16880m = (TextView) findViewById(C4505j0.f17141D);
        abstractC4552u0 = this.f16881n;
        if (abstractC4552u0 != null) {
        }
        findViewById = findViewById(C4505j0.f17139B);
        this.f16869e = findViewById;
        if (findViewById != null) {
        }
        findViewById2 = findViewById(C4505j0.f17138A);
        this.f16871f = findViewById2;
        if (findViewById2 != null) {
        }
        findViewById3 = findViewById(C4505j0.f17142E);
        this.f16865c = findViewById3;
        if (findViewById3 != null) {
        }
        findViewById4 = findViewById(C4505j0.f17179w);
        this.f16867d = findViewById4;
        if (findViewById4 != null) {
        }
        findViewById5 = findViewById(C4505j0.f17146I);
        this.f16875h = findViewById5;
        if (findViewById5 != null) {
        }
        findViewById6 = findViewById(C4505j0.f17172p);
        this.f16873g = findViewById6;
        if (findViewById6 != null) {
        }
        imageView = (ImageView) findViewById(C4505j0.f17145H);
        this.f16876i = imageView;
        if (imageView != null) {
        }
        imageView2 = (ImageView) findViewById(C4505j0.f17149L);
        this.f16877j = imageView2;
        if (imageView2 != null) {
        }
        View findViewById82 = findViewById(C4505j0.f17156S);
        this.f16878k = findViewById82;
        setShowVrButton(false);
        m12538R(false, false, findViewById82);
        Resources resources2 = context.getResources();
        this.f16842C = resources2.getInteger(C4507k0.f17186b) / 100.0f;
        this.f16843D = resources2.getInteger(C4507k0.f17185a) / 100.0f;
        this.f16888u = resources2.getDrawable(C4501h0.f17117b);
        this.f16889v = resources2.getDrawable(C4501h0.f17118c);
        this.f16890w = resources2.getDrawable(C4501h0.f17116a);
        this.f16840A = resources2.getDrawable(C4501h0.f17120e);
        this.f16841B = resources2.getDrawable(C4501h0.f17119d);
        this.f16891x = resources2.getString(C4513n0.f17213j);
        this.f16892y = resources2.getString(C4513n0.f17214k);
        this.f16893z = resources2.getString(C4513n0.f17212i);
        this.f16844G = resources2.getString(C4513n0.f17217n);
        this.f16845H = resources2.getString(C4513n0.f17216m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public void m12554B(AbstractC2225m1 abstractC2225m1) {
        this.f16847J.mo19654l(abstractC2225m1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public void m12553C(AbstractC2225m1 abstractC2225m1) {
        int mo17973G = abstractC2225m1.mo17973G();
        if (mo17973G == 1) {
            AbstractC2133k1 abstractC2133k1 = this.f16849L;
            if (abstractC2133k1 != null) {
                abstractC2133k1.m19648a();
            } else {
                this.f16847J.mo19658h(abstractC2225m1);
            }
        } else if (mo17973G == 4) {
            m12543M(abstractC2225m1, abstractC2225m1.mo17889y(), -9223372036854775807L);
        }
        this.f16847J.mo19654l(abstractC2225m1, true);
    }

    /* renamed from: D */
    private void m12552D(AbstractC2225m1 abstractC2225m1) {
        int mo17973G = abstractC2225m1.mo17973G();
        if (mo17973G == 1 || mo17973G == 4 || !abstractC2225m1.mo17918j()) {
            m12553C(abstractC2225m1);
        } else {
            m12554B(abstractC2225m1);
        }
    }

    /* renamed from: E */
    private static int m12551E(TypedArray typedArray, int i) {
        return typedArray.getInt(C4517p0.f17311z, i);
    }

    /* renamed from: G */
    private void m12549G() {
        removeCallbacks(this.f16887t);
        if (this.f16854Q <= 0) {
            this.f16864b0 = -9223372036854775807L;
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int i = this.f16854Q;
        this.f16864b0 = uptimeMillis + i;
        if (!this.f16850M) {
            return;
        }
        postDelayed(this.f16887t, i);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: H */
    private static boolean m12548H(int i) {
        return i == 90 || i == 89 || i == 85 || i == 79 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    /* renamed from: L */
    private void m12544L() {
        View view;
        View view2;
        boolean m12541O = m12541O();
        if (!m12541O && (view2 = this.f16869e) != null) {
            view2.requestFocus();
        } else if (!m12541O || (view = this.f16871f) == null) {
        } else {
            view.requestFocus();
        }
    }

    /* renamed from: M */
    private boolean m12543M(AbstractC2225m1 abstractC2225m1, int i, long j) {
        return this.f16847J.mo19660f(abstractC2225m1, i, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m12542N(AbstractC2225m1 abstractC2225m1, long j) {
        int mo17889y;
        AbstractC2563y1 mo17952R = abstractC2225m1.mo17952R();
        if (this.f16852O && !mo17952R.m17829q()) {
            int mo13131p = mo17952R.mo13131p();
            mo17889y = 0;
            while (true) {
                long m17808d = mo17952R.m17830n(mo17889y, this.f16885r).m17808d();
                if (j < m17808d) {
                    break;
                } else if (mo17889y == mo13131p - 1) {
                    j = m17808d;
                    break;
                } else {
                    j -= m17808d;
                    mo17889y++;
                }
            }
        } else {
            mo17889y = abstractC2225m1.mo17889y();
        }
        if (!m12543M(abstractC2225m1, mo17889y, j)) {
            m12535U();
        }
    }

    /* renamed from: O */
    private boolean m12541O() {
        AbstractC2225m1 abstractC2225m1 = this.f16846I;
        return (abstractC2225m1 == null || abstractC2225m1.mo17973G() == 4 || this.f16846I.mo17973G() == 1 || !this.f16846I.mo17918j()) ? false : true;
    }

    /* renamed from: Q */
    private void m12539Q() {
        m12536T();
        m12537S();
        m12534V();
        m12533W();
        m12532X();
    }

    /* renamed from: R */
    private void m12538R(boolean z, boolean z2, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z2);
        view.setAlpha(z2 ? this.f16842C : this.f16843D);
        view.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m12537S() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        AbstractC4552u0 abstractC4552u0;
        if (!m12547I() || !this.f16850M) {
            return;
        }
        AbstractC2225m1 abstractC2225m1 = this.f16846I;
        boolean z5 = false;
        if (abstractC2225m1 != null) {
            AbstractC2563y1 mo17952R = abstractC2225m1.mo17952R();
            if (!mo17952R.m17829q() && !abstractC2225m1.mo17926f()) {
                mo17952R.m17830n(abstractC2225m1.mo17889y(), this.f16885r);
                AbstractC2563y1.C2566c c2566c = this.f16885r;
                z2 = c2566c.f10847j;
                boolean z6 = z2 || !c2566c.m17806f() || abstractC2225m1.hasPrevious();
                z3 = z2 && this.f16847J.mo19662d();
                z4 = z2 && this.f16847J.mo19655k();
                if ((this.f16885r.m17806f() && this.f16885r.f10848k) || abstractC2225m1.hasNext()) {
                    z5 = true;
                }
                z = z5;
                z5 = z6;
                m12538R(this.f16859V, z5, this.f16865c);
                m12538R(this.f16857T, z3, this.f16875h);
                m12538R(this.f16858U, z4, this.f16873g);
                m12538R(this.f16860W, z, this.f16867d);
                abstractC4552u0 = this.f16881n;
                if (abstractC4552u0 != null) {
                    return;
                }
                abstractC4552u0.setEnabled(z2);
                return;
            }
        }
        z = false;
        z2 = false;
        z3 = false;
        z4 = false;
        m12538R(this.f16859V, z5, this.f16865c);
        m12538R(this.f16857T, z3, this.f16875h);
        m12538R(this.f16858U, z4, this.f16873g);
        m12538R(this.f16860W, z, this.f16867d);
        abstractC4552u0 = this.f16881n;
        if (abstractC4552u0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public void m12536T() {
        boolean z;
        if (!m12547I() || !this.f16850M) {
            return;
        }
        boolean m12541O = m12541O();
        View view = this.f16869e;
        int i = 8;
        boolean z2 = true;
        if (view != null) {
            z = (m12541O && view.isFocused()) | false;
            this.f16869e.setVisibility(m12541O ? 8 : 0);
        } else {
            z = false;
        }
        View view2 = this.f16871f;
        if (view2 != null) {
            if (m12541O || !view2.isFocused()) {
                z2 = false;
            }
            z |= z2;
            View view3 = this.f16871f;
            if (m12541O) {
                i = 0;
            }
            view3.setVisibility(i);
        }
        if (!z) {
            return;
        }
        m12544L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public void m12535U() {
        long j;
        if (!m12547I() || !this.f16850M) {
            return;
        }
        AbstractC2225m1 abstractC2225m1 = this.f16846I;
        long j2 = 0;
        if (abstractC2225m1 != null) {
            j2 = this.f16874g0 + abstractC2225m1.mo17978D();
            j = this.f16874g0 + abstractC2225m1.mo17946U();
        } else {
            j = 0;
        }
        TextView textView = this.f16880m;
        if (textView != null && !this.f16853P) {
            textView.setText(C2500p0.m18403d0(this.f16882o, this.f16883p, j2));
        }
        AbstractC4552u0 abstractC4552u0 = this.f16881n;
        if (abstractC4552u0 != null) {
            abstractC4552u0.setPosition(j2);
            this.f16881n.setBufferedPosition(j);
        }
        AbstractC4463c abstractC4463c = this.f16848K;
        if (abstractC4463c != null) {
            abstractC4463c.m12505a(j2, j);
        }
        removeCallbacks(this.f16886s);
        int mo17973G = abstractC2225m1 == null ? 1 : abstractC2225m1.mo17973G();
        long j3 = 1000;
        if (abstractC2225m1 == null || !abstractC2225m1.isPlaying()) {
            if (mo17973G == 4 || mo17973G == 1) {
                return;
            }
            postDelayed(this.f16886s, 1000L);
            return;
        }
        AbstractC4552u0 abstractC4552u02 = this.f16881n;
        long min = Math.min(abstractC4552u02 != null ? abstractC4552u02.getPreferredUpdateDelay() : 1000L, 1000 - (j2 % 1000));
        float f = abstractC2225m1.mo17930c().f9065b;
        if (f > 0.0f) {
            j3 = ((float) min) / f;
        }
        postDelayed(this.f16886s, C2500p0.m18376r(j3, this.f16855R, 1000L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public void m12534V() {
        ImageView imageView;
        ImageView imageView2;
        String str;
        if (!m12547I() || !this.f16850M || (imageView = this.f16876i) == null) {
            return;
        }
        if (this.f16856S == 0) {
            m12538R(false, false, imageView);
            return;
        }
        AbstractC2225m1 abstractC2225m1 = this.f16846I;
        if (abstractC2225m1 == null) {
            m12538R(true, false, imageView);
            this.f16876i.setImageDrawable(this.f16888u);
            this.f16876i.setContentDescription(this.f16891x);
            return;
        }
        m12538R(true, true, imageView);
        int mo17954Q = abstractC2225m1.mo17954Q();
        if (mo17954Q == 0) {
            this.f16876i.setImageDrawable(this.f16888u);
            imageView2 = this.f16876i;
            str = this.f16891x;
        } else if (mo17954Q != 1) {
            if (mo17954Q == 2) {
                this.f16876i.setImageDrawable(this.f16890w);
                imageView2 = this.f16876i;
                str = this.f16893z;
            }
            this.f16876i.setVisibility(0);
        } else {
            this.f16876i.setImageDrawable(this.f16889v);
            imageView2 = this.f16876i;
            str = this.f16892y;
        }
        imageView2.setContentDescription(str);
        this.f16876i.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public void m12533W() {
        ImageView imageView;
        ImageView imageView2;
        String str;
        if (!m12547I() || !this.f16850M || (imageView = this.f16877j) == null) {
            return;
        }
        AbstractC2225m1 abstractC2225m1 = this.f16846I;
        if (!this.f16862a0) {
            m12538R(false, false, imageView);
            return;
        }
        if (abstractC2225m1 == null) {
            m12538R(true, false, imageView);
            this.f16877j.setImageDrawable(this.f16841B);
            imageView2 = this.f16877j;
        } else {
            m12538R(true, true, imageView);
            this.f16877j.setImageDrawable(abstractC2225m1.mo17948T() ? this.f16840A : this.f16841B);
            imageView2 = this.f16877j;
            if (abstractC2225m1.mo17948T()) {
                str = this.f16844G;
                imageView2.setContentDescription(str);
            }
        }
        str = this.f16845H;
        imageView2.setContentDescription(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m12532X() {
        int i;
        AbstractC2563y1.C2566c c2566c;
        AbstractC2225m1 abstractC2225m1 = this.f16846I;
        if (abstractC2225m1 == null) {
            return;
        }
        boolean z = true;
        this.f16852O = this.f16851N && m12506z(abstractC2225m1.mo17952R(), this.f16885r);
        long j = 0;
        this.f16874g0 = 0L;
        AbstractC2563y1 mo17952R = abstractC2225m1.mo17952R();
        if (!mo17952R.m17829q()) {
            int mo17889y = abstractC2225m1.mo17889y();
            boolean z2 = this.f16852O;
            int i2 = z2 ? 0 : mo17889y;
            int mo13131p = z2 ? mo17952R.mo13131p() - 1 : mo17889y;
            long j2 = 0;
            i = 0;
            while (true) {
                if (i2 > mo13131p) {
                    break;
                }
                if (i2 == mo17889y) {
                    this.f16874g0 = C1880i0.m20605d(j2);
                }
                mo17952R.m17830n(i2, this.f16885r);
                AbstractC2563y1.C2566c c2566c2 = this.f16885r;
                if (c2566c2.f10855r == -9223372036854775807L) {
                    C2469f.m18566f(this.f16852O ^ z);
                    break;
                }
                int i3 = c2566c2.f10852o;
                while (true) {
                    c2566c = this.f16885r;
                    if (i3 <= c2566c.f10853p) {
                        mo17952R.m17835f(i3, this.f16884q);
                        int m17825c = this.f16884q.m17825c();
                        for (int i4 = 0; i4 < m17825c; i4++) {
                            long m17822f = this.f16884q.m17822f(i4);
                            if (m17822f == Long.MIN_VALUE) {
                                long j3 = this.f16884q.f10835d;
                                if (j3 != -9223372036854775807L) {
                                    m17822f = j3;
                                }
                            }
                            long m17815m = m17822f + this.f16884q.m17815m();
                            if (m17815m >= 0) {
                                long[] jArr = this.f16866c0;
                                if (i == jArr.length) {
                                    int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                    this.f16866c0 = Arrays.copyOf(jArr, length);
                                    this.f16868d0 = Arrays.copyOf(this.f16868d0, length);
                                }
                                this.f16866c0[i] = C1880i0.m20605d(j2 + m17815m);
                                this.f16868d0[i] = this.f16884q.m17814n(i4);
                                i++;
                            }
                        }
                        i3++;
                    }
                }
                j2 += c2566c.f10855r;
                i2++;
                z = true;
            }
            j = j2;
        } else {
            i = 0;
        }
        long m20605d = C1880i0.m20605d(j);
        TextView textView = this.f16879l;
        if (textView != null) {
            textView.setText(C2500p0.m18403d0(this.f16882o, this.f16883p, m20605d));
        }
        AbstractC4552u0 abstractC4552u0 = this.f16881n;
        if (abstractC4552u0 != null) {
            abstractC4552u0.setDuration(m20605d);
            int length2 = this.f16870e0.length;
            int i5 = i + length2;
            long[] jArr2 = this.f16866c0;
            if (i5 > jArr2.length) {
                this.f16866c0 = Arrays.copyOf(jArr2, i5);
                this.f16868d0 = Arrays.copyOf(this.f16868d0, i5);
            }
            System.arraycopy(this.f16870e0, 0, this.f16866c0, i, length2);
            System.arraycopy(this.f16872f0, 0, this.f16868d0, i, length2);
            this.f16881n.mo12165a(this.f16866c0, this.f16868d0, i5);
        }
        m12535U();
    }

    /* renamed from: z */
    private static boolean m12506z(AbstractC2563y1 abstractC2563y1, AbstractC2563y1.C2566c c2566c) {
        if (abstractC2563y1.mo13131p() > 100) {
            return false;
        }
        int mo13131p = abstractC2563y1.mo13131p();
        for (int i = 0; i < mo13131p; i++) {
            if (abstractC2563y1.m17830n(i, c2566c).f10855r == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: A */
    public boolean m12555A(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC2225m1 abstractC2225m1 = this.f16846I;
        if (abstractC2225m1 == null || !m12548H(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (abstractC2225m1.mo17973G() == 4) {
                return true;
            }
            this.f16847J.mo19663c(abstractC2225m1);
            return true;
        } else if (keyCode == 89) {
            this.f16847J.mo19661e(abstractC2225m1);
            return true;
        } else if (keyEvent.getRepeatCount() != 0) {
            return true;
        } else {
            if (keyCode == 79 || keyCode == 85) {
                m12552D(abstractC2225m1);
                return true;
            } else if (keyCode == 87) {
                this.f16847J.mo19656j(abstractC2225m1);
                return true;
            } else if (keyCode == 88) {
                this.f16847J.mo19657i(abstractC2225m1);
                return true;
            } else if (keyCode == 126) {
                m12553C(abstractC2225m1);
                return true;
            } else if (keyCode != 127) {
                return true;
            } else {
                m12554B(abstractC2225m1);
                return true;
            }
        }
    }

    /* renamed from: F */
    public void m12550F() {
        if (m12547I()) {
            setVisibility(8);
            Iterator<AbstractC4464d> it = this.f16863b.iterator();
            while (it.hasNext()) {
                it.next().mo12462a(getVisibility());
            }
            removeCallbacks(this.f16886s);
            removeCallbacks(this.f16887t);
            this.f16864b0 = -9223372036854775807L;
        }
    }

    /* renamed from: I */
    public boolean m12547I() {
        return getVisibility() == 0;
    }

    /* renamed from: K */
    public void m12545K(AbstractC4464d abstractC4464d) {
        this.f16863b.remove(abstractC4464d);
    }

    /* renamed from: P */
    public void m12540P() {
        if (!m12547I()) {
            setVisibility(0);
            Iterator<AbstractC4464d> it = this.f16863b.iterator();
            while (it.hasNext()) {
                it.next().mo12462a(getVisibility());
            }
            m12539Q();
            m12544L();
        }
        m12549G();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m12555A(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.f16887t);
        } else if (motionEvent.getAction() == 1) {
            m12549G();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public AbstractC2225m1 getPlayer() {
        return this.f16846I;
    }

    public int getRepeatToggleModes() {
        return this.f16856S;
    }

    public boolean getShowShuffleButton() {
        return this.f16862a0;
    }

    public int getShowTimeoutMs() {
        return this.f16854Q;
    }

    public boolean getShowVrButton() {
        View view = this.f16878k;
        return view != null && view.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f16850M = true;
        long j = this.f16864b0;
        if (j != -9223372036854775807L) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                m12550F();
            } else {
                postDelayed(this.f16887t, uptimeMillis);
            }
        } else if (m12547I()) {
            m12549G();
        }
        m12539Q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f16850M = false;
        removeCallbacks(this.f16886s);
        removeCallbacks(this.f16887t);
    }

    public void setControlDispatcher(AbstractC2089j0 abstractC2089j0) {
        if (this.f16847J != abstractC2089j0) {
            this.f16847J = abstractC2089j0;
            m12537S();
        }
    }

    @Deprecated
    public void setFastForwardIncrementMs(int i) {
        AbstractC2089j0 abstractC2089j0 = this.f16847J;
        if (abstractC2089j0 instanceof C2132k0) {
            ((C2132k0) abstractC2089j0).m19650p(i);
            m12537S();
        }
    }

    @Deprecated
    public void setPlaybackPreparer(AbstractC2133k1 abstractC2133k1) {
        this.f16849L = abstractC2133k1;
    }

    public void setPlayer(AbstractC2225m1 abstractC2225m1) {
        boolean z = true;
        C2469f.m18566f(Looper.myLooper() == Looper.getMainLooper());
        if (abstractC2225m1 != null && abstractC2225m1.mo17950S() != Looper.getMainLooper()) {
            z = false;
        }
        C2469f.m18571a(z);
        AbstractC2225m1 abstractC2225m12 = this.f16846I;
        if (abstractC2225m12 == abstractC2225m1) {
            return;
        }
        if (abstractC2225m12 != null) {
            abstractC2225m12.mo17891x(this.f16861a);
        }
        this.f16846I = abstractC2225m1;
        if (abstractC2225m1 != null) {
            abstractC2225m1.mo17899t(this.f16861a);
        }
        m12539Q();
    }

    public void setProgressUpdateListener(AbstractC4463c abstractC4463c) {
        this.f16848K = abstractC4463c;
    }

    public void setRepeatToggleModes(int i) {
        int i2;
        AbstractC2089j0 abstractC2089j0;
        AbstractC2225m1 abstractC2225m1;
        this.f16856S = i;
        AbstractC2225m1 abstractC2225m12 = this.f16846I;
        if (abstractC2225m12 != null) {
            int mo17954Q = abstractC2225m12.mo17954Q();
            if (i != 0 || mo17954Q == 0) {
                i2 = 2;
                if (i == 1 && mo17954Q == 2) {
                    this.f16847J.mo19664b(this.f16846I, 1);
                } else if (i == 2 && mo17954Q == 1) {
                    abstractC2089j0 = this.f16847J;
                    abstractC2225m1 = this.f16846I;
                }
            } else {
                abstractC2089j0 = this.f16847J;
                abstractC2225m1 = this.f16846I;
                i2 = 0;
            }
            abstractC2089j0.mo19664b(abstractC2225m1, i2);
        }
        m12534V();
    }

    @Deprecated
    public void setRewindIncrementMs(int i) {
        AbstractC2089j0 abstractC2089j0 = this.f16847J;
        if (abstractC2089j0 instanceof C2132k0) {
            ((C2132k0) abstractC2089j0).m19649q(i);
            m12537S();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        this.f16858U = z;
        m12537S();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.f16851N = z;
        m12532X();
    }

    public void setShowNextButton(boolean z) {
        this.f16860W = z;
        m12537S();
    }

    public void setShowPreviousButton(boolean z) {
        this.f16859V = z;
        m12537S();
    }

    public void setShowRewindButton(boolean z) {
        this.f16857T = z;
        m12537S();
    }

    public void setShowShuffleButton(boolean z) {
        this.f16862a0 = z;
        m12533W();
    }

    public void setShowTimeoutMs(int i) {
        this.f16854Q = i;
        if (m12547I()) {
            m12549G();
        }
    }

    public void setShowVrButton(boolean z) {
        View view = this.f16878k;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.f16855R = C2500p0.m18378q(i, 16, IjkMediaCodecInfo.RANK_MAX);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.f16878k;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m12538R(getShowVrButton(), onClickListener != null, this.f16878k);
        }
    }

    /* renamed from: y */
    public void m12507y(AbstractC4464d abstractC4464d) {
        C2469f.m18567e(abstractC4464d);
        this.f16863b.add(abstractC4464d);
    }
}
