package com.google.android.exoplayer2.p322ui;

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
import com.google.android.exoplayer2.p322ui.AbstractC4479u0;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p063c.p118i.p119a.p120a.AbstractC2065j0;
import p063c.p118i.p119a.p120a.AbstractC2109k1;
import p063c.p118i.p119a.p120a.AbstractC2201m1;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2066j1;
import p063c.p118i.p119a.p120a.C2108k0;
import p063c.p118i.p119a.p120a.C2194l1;
import p063c.p118i.p119a.p120a.C2432p0;
import p063c.p118i.p119a.p120a.C2515t0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p164o2.C2424l;
import p063c.p118i.p119a.p120a.p165p2.C2444e0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.exoplayer2.ui.PlayerControlView */
/* loaded from: classes.dex */
public class PlayerControlView extends FrameLayout {

    /* renamed from: A */
    private final Drawable f16667A;

    /* renamed from: B */
    private final Drawable f16668B;

    /* renamed from: C */
    private final float f16669C;

    /* renamed from: D */
    private final float f16670D;

    /* renamed from: G */
    private final String f16671G;

    /* renamed from: H */
    private final String f16672H;

    /* renamed from: I */
    private AbstractC2201m1 f16673I;

    /* renamed from: J */
    private AbstractC2065j0 f16674J;

    /* renamed from: K */
    private AbstractC4390c f16675K;

    /* renamed from: L */
    private AbstractC2109k1 f16676L;

    /* renamed from: M */
    private boolean f16677M;

    /* renamed from: N */
    private boolean f16678N;

    /* renamed from: O */
    private boolean f16679O;

    /* renamed from: P */
    private boolean f16680P;

    /* renamed from: Q */
    private int f16681Q;

    /* renamed from: R */
    private int f16682R;

    /* renamed from: S */
    private int f16683S;

    /* renamed from: T */
    private boolean f16684T;

    /* renamed from: U */
    private boolean f16685U;

    /* renamed from: V */
    private boolean f16686V;

    /* renamed from: W */
    private boolean f16687W;

    /* renamed from: a */
    private final View$OnClickListenerC4389b f16688a;

    /* renamed from: a0 */
    private boolean f16689a0;

    /* renamed from: b */
    private final CopyOnWriteArrayList<AbstractC4391d> f16690b;

    /* renamed from: b0 */
    private long f16691b0;

    /* renamed from: c */
    private final View f16692c;

    /* renamed from: c0 */
    private long[] f16693c0;

    /* renamed from: d */
    private final View f16694d;

    /* renamed from: d0 */
    private boolean[] f16695d0;

    /* renamed from: e */
    private final View f16696e;

    /* renamed from: e0 */
    private long[] f16697e0;

    /* renamed from: f */
    private final View f16698f;

    /* renamed from: f0 */
    private boolean[] f16699f0;

    /* renamed from: g */
    private final View f16700g;

    /* renamed from: g0 */
    private long f16701g0;

    /* renamed from: h */
    private final View f16702h;

    /* renamed from: i */
    private final ImageView f16703i;

    /* renamed from: j */
    private final ImageView f16704j;

    /* renamed from: k */
    private final View f16705k;

    /* renamed from: l */
    private final TextView f16706l;

    /* renamed from: m */
    private final TextView f16707m;

    /* renamed from: n */
    private final AbstractC4479u0 f16708n;

    /* renamed from: o */
    private final StringBuilder f16709o;

    /* renamed from: p */
    private final Formatter f16710p;

    /* renamed from: q */
    private final AbstractC2539y1.C2541b f16711q;

    /* renamed from: r */
    private final AbstractC2539y1.C2542c f16712r;

    /* renamed from: s */
    private final Runnable f16713s;

    /* renamed from: t */
    private final Runnable f16714t;

    /* renamed from: u */
    private final Drawable f16715u;

    /* renamed from: v */
    private final Drawable f16716v;

    /* renamed from: w */
    private final Drawable f16717w;

    /* renamed from: x */
    private final String f16718x;

    /* renamed from: y */
    private final String f16719y;

    /* renamed from: z */
    private final String f16720z;

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$b */
    /* loaded from: classes.dex */
    private final class View$OnClickListenerC4389b implements AbstractC2201m1.AbstractC2202a, AbstractC4479u0.AbstractC4480a, View.OnClickListener {
        private View$OnClickListenerC4389b() {
        }

        @Override // com.google.android.exoplayer2.p322ui.AbstractC4479u0.AbstractC4480a
        /* renamed from: a */
        public void mo11253a(AbstractC4479u0 abstractC4479u0, long j) {
            if (PlayerControlView.this.f16707m != null) {
                PlayerControlView.this.f16707m.setText(C2476p0.m17396d0(PlayerControlView.this.f16709o, PlayerControlView.this.f16710p, j));
            }
        }

        @Override // com.google.android.exoplayer2.p322ui.AbstractC4479u0.AbstractC4480a
        /* renamed from: b */
        public void mo11252b(AbstractC4479u0 abstractC4479u0, long j, boolean z) {
            PlayerControlView.this.f16680P = false;
            if (z || PlayerControlView.this.f16673I == null) {
                return;
            }
            PlayerControlView playerControlView = PlayerControlView.this;
            playerControlView.m11632N(playerControlView.f16673I, j);
        }

        @Override // com.google.android.exoplayer2.p322ui.AbstractC4479u0.AbstractC4480a
        /* renamed from: c */
        public void mo11251c(AbstractC4479u0 abstractC4479u0, long j) {
            PlayerControlView.this.f16680P = true;
            if (PlayerControlView.this.f16707m != null) {
                PlayerControlView.this.f16707m.setText(C2476p0.m17396d0(PlayerControlView.this.f16709o, PlayerControlView.this.f16710p, j));
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractC2201m1 abstractC2201m1 = PlayerControlView.this.f16673I;
            if (abstractC2201m1 == null) {
                return;
            }
            if (PlayerControlView.this.f16694d == view) {
                PlayerControlView.this.f16674J.mo18649j(abstractC2201m1);
            } else if (PlayerControlView.this.f16692c == view) {
                PlayerControlView.this.f16674J.mo18650i(abstractC2201m1);
            } else if (PlayerControlView.this.f16700g == view) {
                if (abstractC2201m1.mo16966G() == 4) {
                    return;
                }
                PlayerControlView.this.f16674J.mo18656c(abstractC2201m1);
            } else if (PlayerControlView.this.f16702h == view) {
                PlayerControlView.this.f16674J.mo18654e(abstractC2201m1);
            } else if (PlayerControlView.this.f16696e == view) {
                PlayerControlView.this.m11643C(abstractC2201m1);
            } else if (PlayerControlView.this.f16698f == view) {
                PlayerControlView.this.m11644B(abstractC2201m1);
            } else if (PlayerControlView.this.f16703i == view) {
                PlayerControlView.this.f16674J.mo18657b(abstractC2201m1, C2444e0.m17566a(abstractC2201m1.mo16947Q(), PlayerControlView.this.f16683S));
            } else if (PlayerControlView.this.f16704j != view) {
            } else {
                PlayerControlView.this.f16674J.mo18652g(abstractC2201m1, !abstractC2201m1.mo16941T());
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public void onEvents(AbstractC2201m1 abstractC2201m1, AbstractC2201m1.C2203b c2203b) {
            if (c2203b.mo17265c(5, 6)) {
                PlayerControlView.this.m11626T();
            }
            if (c2203b.mo17265c(5, 6, 8)) {
                PlayerControlView.this.m11625U();
            }
            if (c2203b.mo17266b(9)) {
                PlayerControlView.this.m11624V();
            }
            if (c2203b.mo17266b(10)) {
                PlayerControlView.this.m11623W();
            }
            if (c2203b.mo17265c(9, 10, 12, 0)) {
                PlayerControlView.this.m11627S();
            }
            if (c2203b.mo17265c(12, 0)) {
                PlayerControlView.this.m11622X();
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
        public /* synthetic */ void mo12x285eed75(boolean z) {
            C2194l1.m18509b(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        /* renamed from: onExperimentalSleepingForOffloadChanged */
        public /* synthetic */ void mo11x87d9a236(boolean z) {
            C2194l1.m18508c(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            C2194l1.m18507d(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            C2194l1.m18506e(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onLoadingChanged(boolean z) {
            C2194l1.m18505f(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onMediaItemTransition(C1603a1 c1603a1, int i) {
            C2194l1.m18504g(this, c1603a1, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            C2194l1.m18503h(this, z, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlaybackParametersChanged(C2066j1 c2066j1) {
            C2194l1.m18502i(this, c2066j1);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlaybackStateChanged(int i) {
            C2194l1.m18501j(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        /* renamed from: onPlaybackSuppressionReasonChanged */
        public /* synthetic */ void mo10x54c8497(int i) {
            C2194l1.m18500k(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlayerError(C2432p0 c2432p0) {
            C2194l1.m18499l(this, c2432p0);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            C2194l1.m18498m(this, z, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            C2194l1.m18497n(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onRepeatModeChanged(int i) {
            C2194l1.m18496o(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onSeekProcessed() {
            C2194l1.m18495p(this);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            C2194l1.m18494q(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onStaticMetadataChanged(List list) {
            C2194l1.m18493r(this, list);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onTimelineChanged(AbstractC2539y1 abstractC2539y1, int i) {
            C2194l1.m18492s(this, abstractC2539y1, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onTimelineChanged(AbstractC2539y1 abstractC2539y1, Object obj, int i) {
            C2194l1.m18491t(this, abstractC2539y1, obj, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onTracksChanged(C2265s0 c2265s0, C2424l c2424l) {
            C2194l1.m18490u(this, c2265s0, c2424l);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$c */
    /* loaded from: classes.dex */
    public interface AbstractC4390c {
        /* renamed from: a */
        void m11595a(long j, long j2);
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$d */
    /* loaded from: classes.dex */
    public interface AbstractC4391d {
        /* renamed from: a */
        void mo11552a(int i);
    }

    static {
        C2515t0.m17054a("goog.exo.ui");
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
        AbstractC4479u0 abstractC4479u0;
        View findViewById;
        View findViewById2;
        View findViewById3;
        View findViewById4;
        View findViewById5;
        View findViewById6;
        ImageView imageView;
        ImageView imageView2;
        int i2 = C4436l0.f17016b;
        int i3 = 5000;
        this.f16681Q = 5000;
        this.f16683S = 0;
        this.f16682R = 200;
        this.f16691b0 = -9223372036854775807L;
        this.f16684T = true;
        this.f16685U = true;
        this.f16686V = true;
        this.f16687W = true;
        this.f16689a0 = false;
        int i4 = 15000;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C4444p0.f17132w, 0, 0);
            try {
                i3 = obtainStyledAttributes.getInt(C4444p0.f17060A, 5000);
                i4 = obtainStyledAttributes.getInt(C4444p0.f17136y, 15000);
                this.f16681Q = obtainStyledAttributes.getInt(C4444p0.f17068G, this.f16681Q);
                i2 = obtainStyledAttributes.getResourceId(C4444p0.f17134x, i2);
                this.f16683S = m11641E(obtainStyledAttributes, this.f16683S);
                this.f16684T = obtainStyledAttributes.getBoolean(C4444p0.f17066E, this.f16684T);
                this.f16685U = obtainStyledAttributes.getBoolean(C4444p0.f17062B, this.f16685U);
                this.f16686V = obtainStyledAttributes.getBoolean(C4444p0.f17065D, this.f16686V);
                this.f16687W = obtainStyledAttributes.getBoolean(C4444p0.f17064C, this.f16687W);
                this.f16689a0 = obtainStyledAttributes.getBoolean(C4444p0.f17067F, this.f16689a0);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(C4444p0.f17069H, this.f16682R));
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f16690b = new CopyOnWriteArrayList<>();
        this.f16711q = new AbstractC2539y1.C2541b();
        this.f16712r = new AbstractC2539y1.C2542c();
        StringBuilder sb = new StringBuilder();
        this.f16709o = sb;
        this.f16710p = new Formatter(sb, Locale.getDefault());
        this.f16693c0 = new long[0];
        this.f16695d0 = new boolean[0];
        this.f16697e0 = new long[0];
        this.f16699f0 = new boolean[0];
        View$OnClickListenerC4389b view$OnClickListenerC4389b = new View$OnClickListenerC4389b();
        this.f16688a = view$OnClickListenerC4389b;
        this.f16674J = new C2108k0(i4, i3);
        this.f16713s = new Runnable() { // from class: com.google.android.exoplayer2.ui.d
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView.this.m11625U();
            }
        };
        this.f16714t = new Runnable() { // from class: com.google.android.exoplayer2.ui.a
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView.this.m11640F();
            }
        };
        LayoutInflater.from(context).inflate(i2, this);
        setDescendantFocusability(262144);
        int i5 = C4432j0.f16970F;
        AbstractC4479u0 abstractC4479u02 = (AbstractC4479u0) findViewById(i5);
        View findViewById7 = findViewById(C4432j0.f16971G);
        DefaultTimeBar defaultTimeBar = abstractC4479u02;
        if (abstractC4479u02 == null) {
            if (findViewById7 == null) {
                this.f16708n = null;
                this.f16706l = (TextView) findViewById(C4432j0.f16995l);
                this.f16707m = (TextView) findViewById(C4432j0.f16968D);
                abstractC4479u0 = this.f16708n;
                if (abstractC4479u0 != null) {
                    abstractC4479u0.mo11254b(view$OnClickListenerC4389b);
                }
                findViewById = findViewById(C4432j0.f16966B);
                this.f16696e = findViewById;
                if (findViewById != null) {
                    findViewById.setOnClickListener(view$OnClickListenerC4389b);
                }
                findViewById2 = findViewById(C4432j0.f16965A);
                this.f16698f = findViewById2;
                if (findViewById2 != null) {
                    findViewById2.setOnClickListener(view$OnClickListenerC4389b);
                }
                findViewById3 = findViewById(C4432j0.f16969E);
                this.f16692c = findViewById3;
                if (findViewById3 != null) {
                    findViewById3.setOnClickListener(view$OnClickListenerC4389b);
                }
                findViewById4 = findViewById(C4432j0.f17006w);
                this.f16694d = findViewById4;
                if (findViewById4 != null) {
                    findViewById4.setOnClickListener(view$OnClickListenerC4389b);
                }
                findViewById5 = findViewById(C4432j0.f16973I);
                this.f16702h = findViewById5;
                if (findViewById5 != null) {
                    findViewById5.setOnClickListener(view$OnClickListenerC4389b);
                }
                findViewById6 = findViewById(C4432j0.f16999p);
                this.f16700g = findViewById6;
                if (findViewById6 != null) {
                    findViewById6.setOnClickListener(view$OnClickListenerC4389b);
                }
                imageView = (ImageView) findViewById(C4432j0.f16972H);
                this.f16703i = imageView;
                if (imageView != null) {
                    imageView.setOnClickListener(view$OnClickListenerC4389b);
                }
                imageView2 = (ImageView) findViewById(C4432j0.f16976L);
                this.f16704j = imageView2;
                if (imageView2 != null) {
                    imageView2.setOnClickListener(view$OnClickListenerC4389b);
                }
                View findViewById8 = findViewById(C4432j0.f16983S);
                this.f16705k = findViewById8;
                setShowVrButton(false);
                m11628R(false, false, findViewById8);
                Resources resources = context.getResources();
                this.f16669C = resources.getInteger(C4434k0.f17013b) / 100.0f;
                this.f16670D = resources.getInteger(C4434k0.f17012a) / 100.0f;
                this.f16715u = resources.getDrawable(C4428h0.f16944b);
                this.f16716v = resources.getDrawable(C4428h0.f16945c);
                this.f16717w = resources.getDrawable(C4428h0.f16943a);
                this.f16667A = resources.getDrawable(C4428h0.f16947e);
                this.f16668B = resources.getDrawable(C4428h0.f16946d);
                this.f16718x = resources.getString(C4440n0.f17040j);
                this.f16719y = resources.getString(C4440n0.f17041k);
                this.f16720z = resources.getString(C4440n0.f17039i);
                this.f16671G = resources.getString(C4440n0.f17044n);
                this.f16672H = resources.getString(C4440n0.f17043m);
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
        this.f16708n = defaultTimeBar;
        this.f16706l = (TextView) findViewById(C4432j0.f16995l);
        this.f16707m = (TextView) findViewById(C4432j0.f16968D);
        abstractC4479u0 = this.f16708n;
        if (abstractC4479u0 != null) {
        }
        findViewById = findViewById(C4432j0.f16966B);
        this.f16696e = findViewById;
        if (findViewById != null) {
        }
        findViewById2 = findViewById(C4432j0.f16965A);
        this.f16698f = findViewById2;
        if (findViewById2 != null) {
        }
        findViewById3 = findViewById(C4432j0.f16969E);
        this.f16692c = findViewById3;
        if (findViewById3 != null) {
        }
        findViewById4 = findViewById(C4432j0.f17006w);
        this.f16694d = findViewById4;
        if (findViewById4 != null) {
        }
        findViewById5 = findViewById(C4432j0.f16973I);
        this.f16702h = findViewById5;
        if (findViewById5 != null) {
        }
        findViewById6 = findViewById(C4432j0.f16999p);
        this.f16700g = findViewById6;
        if (findViewById6 != null) {
        }
        imageView = (ImageView) findViewById(C4432j0.f16972H);
        this.f16703i = imageView;
        if (imageView != null) {
        }
        imageView2 = (ImageView) findViewById(C4432j0.f16976L);
        this.f16704j = imageView2;
        if (imageView2 != null) {
        }
        View findViewById82 = findViewById(C4432j0.f16983S);
        this.f16705k = findViewById82;
        setShowVrButton(false);
        m11628R(false, false, findViewById82);
        Resources resources2 = context.getResources();
        this.f16669C = resources2.getInteger(C4434k0.f17013b) / 100.0f;
        this.f16670D = resources2.getInteger(C4434k0.f17012a) / 100.0f;
        this.f16715u = resources2.getDrawable(C4428h0.f16944b);
        this.f16716v = resources2.getDrawable(C4428h0.f16945c);
        this.f16717w = resources2.getDrawable(C4428h0.f16943a);
        this.f16667A = resources2.getDrawable(C4428h0.f16947e);
        this.f16668B = resources2.getDrawable(C4428h0.f16946d);
        this.f16718x = resources2.getString(C4440n0.f17040j);
        this.f16719y = resources2.getString(C4440n0.f17041k);
        this.f16720z = resources2.getString(C4440n0.f17039i);
        this.f16671G = resources2.getString(C4440n0.f17044n);
        this.f16672H = resources2.getString(C4440n0.f17043m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public void m11644B(AbstractC2201m1 abstractC2201m1) {
        this.f16674J.mo18647l(abstractC2201m1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public void m11643C(AbstractC2201m1 abstractC2201m1) {
        int mo16966G = abstractC2201m1.mo16966G();
        if (mo16966G == 1) {
            AbstractC2109k1 abstractC2109k1 = this.f16676L;
            if (abstractC2109k1 != null) {
                abstractC2109k1.m18641a();
            } else {
                this.f16674J.mo18651h(abstractC2201m1);
            }
        } else if (mo16966G == 4) {
            m11633M(abstractC2201m1, abstractC2201m1.mo16882y(), -9223372036854775807L);
        }
        this.f16674J.mo18647l(abstractC2201m1, true);
    }

    /* renamed from: D */
    private void m11642D(AbstractC2201m1 abstractC2201m1) {
        int mo16966G = abstractC2201m1.mo16966G();
        if (mo16966G == 1 || mo16966G == 4 || !abstractC2201m1.mo16911j()) {
            m11643C(abstractC2201m1);
        } else {
            m11644B(abstractC2201m1);
        }
    }

    /* renamed from: E */
    private static int m11641E(TypedArray typedArray, int i) {
        return typedArray.getInt(C4444p0.f17138z, i);
    }

    /* renamed from: G */
    private void m11639G() {
        removeCallbacks(this.f16714t);
        if (this.f16681Q <= 0) {
            this.f16691b0 = -9223372036854775807L;
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int i = this.f16681Q;
        this.f16691b0 = uptimeMillis + i;
        if (!this.f16677M) {
            return;
        }
        postDelayed(this.f16714t, i);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: H */
    private static boolean m11638H(int i) {
        return i == 90 || i == 89 || i == 85 || i == 79 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    /* renamed from: L */
    private void m11634L() {
        View view;
        View view2;
        boolean m11631O = m11631O();
        if (!m11631O && (view2 = this.f16696e) != null) {
            view2.requestFocus();
        } else if (!m11631O || (view = this.f16698f) == null) {
        } else {
            view.requestFocus();
        }
    }

    /* renamed from: M */
    private boolean m11633M(AbstractC2201m1 abstractC2201m1, int i, long j) {
        return this.f16674J.mo18653f(abstractC2201m1, i, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m11632N(AbstractC2201m1 abstractC2201m1, long j) {
        int mo16882y;
        AbstractC2539y1 mo16945R = abstractC2201m1.mo16945R();
        if (this.f16679O && !mo16945R.m16822q()) {
            int mo12221p = mo16945R.mo12221p();
            mo16882y = 0;
            while (true) {
                long m16801d = mo16945R.m16823n(mo16882y, this.f16712r).m16801d();
                if (j < m16801d) {
                    break;
                } else if (mo16882y == mo12221p - 1) {
                    j = m16801d;
                    break;
                } else {
                    j -= m16801d;
                    mo16882y++;
                }
            }
        } else {
            mo16882y = abstractC2201m1.mo16882y();
        }
        if (!m11633M(abstractC2201m1, mo16882y, j)) {
            m11625U();
        }
    }

    /* renamed from: O */
    private boolean m11631O() {
        AbstractC2201m1 abstractC2201m1 = this.f16673I;
        return (abstractC2201m1 == null || abstractC2201m1.mo16966G() == 4 || this.f16673I.mo16966G() == 1 || !this.f16673I.mo16911j()) ? false : true;
    }

    /* renamed from: Q */
    private void m11629Q() {
        m11626T();
        m11627S();
        m11624V();
        m11623W();
        m11622X();
    }

    /* renamed from: R */
    private void m11628R(boolean z, boolean z2, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z2);
        view.setAlpha(z2 ? this.f16669C : this.f16670D);
        view.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m11627S() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        AbstractC4479u0 abstractC4479u0;
        if (!m11637I() || !this.f16677M) {
            return;
        }
        AbstractC2201m1 abstractC2201m1 = this.f16673I;
        boolean z5 = false;
        if (abstractC2201m1 != null) {
            AbstractC2539y1 mo16945R = abstractC2201m1.mo16945R();
            if (!mo16945R.m16822q() && !abstractC2201m1.mo16919f()) {
                mo16945R.m16823n(abstractC2201m1.mo16882y(), this.f16712r);
                AbstractC2539y1.C2542c c2542c = this.f16712r;
                z2 = c2542c.f10819j;
                boolean z6 = z2 || !c2542c.m16799f() || abstractC2201m1.hasPrevious();
                z3 = z2 && this.f16674J.mo18655d();
                z4 = z2 && this.f16674J.mo18648k();
                if ((this.f16712r.m16799f() && this.f16712r.f10820k) || abstractC2201m1.hasNext()) {
                    z5 = true;
                }
                z = z5;
                z5 = z6;
                m11628R(this.f16686V, z5, this.f16692c);
                m11628R(this.f16684T, z3, this.f16702h);
                m11628R(this.f16685U, z4, this.f16700g);
                m11628R(this.f16687W, z, this.f16694d);
                abstractC4479u0 = this.f16708n;
                if (abstractC4479u0 != null) {
                    return;
                }
                abstractC4479u0.setEnabled(z2);
                return;
            }
        }
        z = false;
        z2 = false;
        z3 = false;
        z4 = false;
        m11628R(this.f16686V, z5, this.f16692c);
        m11628R(this.f16684T, z3, this.f16702h);
        m11628R(this.f16685U, z4, this.f16700g);
        m11628R(this.f16687W, z, this.f16694d);
        abstractC4479u0 = this.f16708n;
        if (abstractC4479u0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public void m11626T() {
        boolean z;
        if (!m11637I() || !this.f16677M) {
            return;
        }
        boolean m11631O = m11631O();
        View view = this.f16696e;
        int i = 8;
        boolean z2 = true;
        if (view != null) {
            z = (m11631O && view.isFocused()) | false;
            this.f16696e.setVisibility(m11631O ? 8 : 0);
        } else {
            z = false;
        }
        View view2 = this.f16698f;
        if (view2 != null) {
            if (m11631O || !view2.isFocused()) {
                z2 = false;
            }
            z |= z2;
            View view3 = this.f16698f;
            if (m11631O) {
                i = 0;
            }
            view3.setVisibility(i);
        }
        if (!z) {
            return;
        }
        m11634L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public void m11625U() {
        long j;
        if (!m11637I() || !this.f16677M) {
            return;
        }
        AbstractC2201m1 abstractC2201m1 = this.f16673I;
        long j2 = 0;
        if (abstractC2201m1 != null) {
            j2 = this.f16701g0 + abstractC2201m1.mo16971D();
            j = this.f16701g0 + abstractC2201m1.mo16939U();
        } else {
            j = 0;
        }
        TextView textView = this.f16707m;
        if (textView != null && !this.f16680P) {
            textView.setText(C2476p0.m17396d0(this.f16709o, this.f16710p, j2));
        }
        AbstractC4479u0 abstractC4479u0 = this.f16708n;
        if (abstractC4479u0 != null) {
            abstractC4479u0.setPosition(j2);
            this.f16708n.setBufferedPosition(j);
        }
        AbstractC4390c abstractC4390c = this.f16675K;
        if (abstractC4390c != null) {
            abstractC4390c.m11595a(j2, j);
        }
        removeCallbacks(this.f16713s);
        int mo16966G = abstractC2201m1 == null ? 1 : abstractC2201m1.mo16966G();
        long j3 = 1000;
        if (abstractC2201m1 == null || !abstractC2201m1.isPlaying()) {
            if (mo16966G == 4 || mo16966G == 1) {
                return;
            }
            postDelayed(this.f16713s, 1000L);
            return;
        }
        AbstractC4479u0 abstractC4479u02 = this.f16708n;
        long min = Math.min(abstractC4479u02 != null ? abstractC4479u02.getPreferredUpdateDelay() : 1000L, 1000 - (j2 % 1000));
        float f = abstractC2201m1.mo16923c().f9037b;
        if (f > 0.0f) {
            j3 = ((float) min) / f;
        }
        postDelayed(this.f16713s, C2476p0.m17369r(j3, this.f16682R, 1000L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public void m11624V() {
        ImageView imageView;
        ImageView imageView2;
        String str;
        if (!m11637I() || !this.f16677M || (imageView = this.f16703i) == null) {
            return;
        }
        if (this.f16683S == 0) {
            m11628R(false, false, imageView);
            return;
        }
        AbstractC2201m1 abstractC2201m1 = this.f16673I;
        if (abstractC2201m1 == null) {
            m11628R(true, false, imageView);
            this.f16703i.setImageDrawable(this.f16715u);
            this.f16703i.setContentDescription(this.f16718x);
            return;
        }
        m11628R(true, true, imageView);
        int mo16947Q = abstractC2201m1.mo16947Q();
        if (mo16947Q == 0) {
            this.f16703i.setImageDrawable(this.f16715u);
            imageView2 = this.f16703i;
            str = this.f16718x;
        } else if (mo16947Q != 1) {
            if (mo16947Q == 2) {
                this.f16703i.setImageDrawable(this.f16717w);
                imageView2 = this.f16703i;
                str = this.f16720z;
            }
            this.f16703i.setVisibility(0);
        } else {
            this.f16703i.setImageDrawable(this.f16716v);
            imageView2 = this.f16703i;
            str = this.f16719y;
        }
        imageView2.setContentDescription(str);
        this.f16703i.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public void m11623W() {
        ImageView imageView;
        ImageView imageView2;
        String str;
        if (!m11637I() || !this.f16677M || (imageView = this.f16704j) == null) {
            return;
        }
        AbstractC2201m1 abstractC2201m1 = this.f16673I;
        if (!this.f16689a0) {
            m11628R(false, false, imageView);
            return;
        }
        if (abstractC2201m1 == null) {
            m11628R(true, false, imageView);
            this.f16704j.setImageDrawable(this.f16668B);
            imageView2 = this.f16704j;
        } else {
            m11628R(true, true, imageView);
            this.f16704j.setImageDrawable(abstractC2201m1.mo16941T() ? this.f16667A : this.f16668B);
            imageView2 = this.f16704j;
            if (abstractC2201m1.mo16941T()) {
                str = this.f16671G;
                imageView2.setContentDescription(str);
            }
        }
        str = this.f16672H;
        imageView2.setContentDescription(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m11622X() {
        int i;
        AbstractC2539y1.C2542c c2542c;
        AbstractC2201m1 abstractC2201m1 = this.f16673I;
        if (abstractC2201m1 == null) {
            return;
        }
        boolean z = true;
        this.f16679O = this.f16678N && m11596z(abstractC2201m1.mo16945R(), this.f16712r);
        long j = 0;
        this.f16701g0 = 0L;
        AbstractC2539y1 mo16945R = abstractC2201m1.mo16945R();
        if (!mo16945R.m16822q()) {
            int mo16882y = abstractC2201m1.mo16882y();
            boolean z2 = this.f16679O;
            int i2 = z2 ? 0 : mo16882y;
            int mo12221p = z2 ? mo16945R.mo12221p() - 1 : mo16882y;
            long j2 = 0;
            i = 0;
            while (true) {
                if (i2 > mo12221p) {
                    break;
                }
                if (i2 == mo16882y) {
                    this.f16701g0 = C1856i0.m19598d(j2);
                }
                mo16945R.m16823n(i2, this.f16712r);
                AbstractC2539y1.C2542c c2542c2 = this.f16712r;
                if (c2542c2.f10827r == -9223372036854775807L) {
                    C2445f.m17559f(this.f16679O ^ z);
                    break;
                }
                int i3 = c2542c2.f10824o;
                while (true) {
                    c2542c = this.f16712r;
                    if (i3 <= c2542c.f10825p) {
                        mo16945R.m16828f(i3, this.f16711q);
                        int m16818c = this.f16711q.m16818c();
                        for (int i4 = 0; i4 < m16818c; i4++) {
                            long m16815f = this.f16711q.m16815f(i4);
                            if (m16815f == Long.MIN_VALUE) {
                                long j3 = this.f16711q.f10807d;
                                if (j3 != -9223372036854775807L) {
                                    m16815f = j3;
                                }
                            }
                            long m16808m = m16815f + this.f16711q.m16808m();
                            if (m16808m >= 0) {
                                long[] jArr = this.f16693c0;
                                if (i == jArr.length) {
                                    int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                    this.f16693c0 = Arrays.copyOf(jArr, length);
                                    this.f16695d0 = Arrays.copyOf(this.f16695d0, length);
                                }
                                this.f16693c0[i] = C1856i0.m19598d(j2 + m16808m);
                                this.f16695d0[i] = this.f16711q.m16807n(i4);
                                i++;
                            }
                        }
                        i3++;
                    }
                }
                j2 += c2542c.f10827r;
                i2++;
                z = true;
            }
            j = j2;
        } else {
            i = 0;
        }
        long m19598d = C1856i0.m19598d(j);
        TextView textView = this.f16706l;
        if (textView != null) {
            textView.setText(C2476p0.m17396d0(this.f16709o, this.f16710p, m19598d));
        }
        AbstractC4479u0 abstractC4479u0 = this.f16708n;
        if (abstractC4479u0 != null) {
            abstractC4479u0.setDuration(m19598d);
            int length2 = this.f16697e0.length;
            int i5 = i + length2;
            long[] jArr2 = this.f16693c0;
            if (i5 > jArr2.length) {
                this.f16693c0 = Arrays.copyOf(jArr2, i5);
                this.f16695d0 = Arrays.copyOf(this.f16695d0, i5);
            }
            System.arraycopy(this.f16697e0, 0, this.f16693c0, i, length2);
            System.arraycopy(this.f16699f0, 0, this.f16695d0, i, length2);
            this.f16708n.mo11255a(this.f16693c0, this.f16695d0, i5);
        }
        m11625U();
    }

    /* renamed from: z */
    private static boolean m11596z(AbstractC2539y1 abstractC2539y1, AbstractC2539y1.C2542c c2542c) {
        if (abstractC2539y1.mo12221p() > 100) {
            return false;
        }
        int mo12221p = abstractC2539y1.mo12221p();
        for (int i = 0; i < mo12221p; i++) {
            if (abstractC2539y1.m16823n(i, c2542c).f10827r == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: A */
    public boolean m11645A(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC2201m1 abstractC2201m1 = this.f16673I;
        if (abstractC2201m1 == null || !m11638H(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (abstractC2201m1.mo16966G() == 4) {
                return true;
            }
            this.f16674J.mo18656c(abstractC2201m1);
            return true;
        } else if (keyCode == 89) {
            this.f16674J.mo18654e(abstractC2201m1);
            return true;
        } else if (keyEvent.getRepeatCount() != 0) {
            return true;
        } else {
            if (keyCode == 79 || keyCode == 85) {
                m11642D(abstractC2201m1);
                return true;
            } else if (keyCode == 87) {
                this.f16674J.mo18649j(abstractC2201m1);
                return true;
            } else if (keyCode == 88) {
                this.f16674J.mo18650i(abstractC2201m1);
                return true;
            } else if (keyCode == 126) {
                m11643C(abstractC2201m1);
                return true;
            } else if (keyCode != 127) {
                return true;
            } else {
                m11644B(abstractC2201m1);
                return true;
            }
        }
    }

    /* renamed from: F */
    public void m11640F() {
        if (m11637I()) {
            setVisibility(8);
            Iterator<AbstractC4391d> it = this.f16690b.iterator();
            while (it.hasNext()) {
                it.next().mo11552a(getVisibility());
            }
            removeCallbacks(this.f16713s);
            removeCallbacks(this.f16714t);
            this.f16691b0 = -9223372036854775807L;
        }
    }

    /* renamed from: I */
    public boolean m11637I() {
        return getVisibility() == 0;
    }

    /* renamed from: K */
    public void m11635K(AbstractC4391d abstractC4391d) {
        this.f16690b.remove(abstractC4391d);
    }

    /* renamed from: P */
    public void m11630P() {
        if (!m11637I()) {
            setVisibility(0);
            Iterator<AbstractC4391d> it = this.f16690b.iterator();
            while (it.hasNext()) {
                it.next().mo11552a(getVisibility());
            }
            m11629Q();
            m11634L();
        }
        m11639G();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m11645A(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.f16714t);
        } else if (motionEvent.getAction() == 1) {
            m11639G();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public AbstractC2201m1 getPlayer() {
        return this.f16673I;
    }

    public int getRepeatToggleModes() {
        return this.f16683S;
    }

    public boolean getShowShuffleButton() {
        return this.f16689a0;
    }

    public int getShowTimeoutMs() {
        return this.f16681Q;
    }

    public boolean getShowVrButton() {
        View view = this.f16705k;
        return view != null && view.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f16677M = true;
        long j = this.f16691b0;
        if (j != -9223372036854775807L) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                m11640F();
            } else {
                postDelayed(this.f16714t, uptimeMillis);
            }
        } else if (m11637I()) {
            m11639G();
        }
        m11629Q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f16677M = false;
        removeCallbacks(this.f16713s);
        removeCallbacks(this.f16714t);
    }

    public void setControlDispatcher(AbstractC2065j0 abstractC2065j0) {
        if (this.f16674J != abstractC2065j0) {
            this.f16674J = abstractC2065j0;
            m11627S();
        }
    }

    @Deprecated
    public void setFastForwardIncrementMs(int i) {
        AbstractC2065j0 abstractC2065j0 = this.f16674J;
        if (abstractC2065j0 instanceof C2108k0) {
            ((C2108k0) abstractC2065j0).m18643p(i);
            m11627S();
        }
    }

    @Deprecated
    public void setPlaybackPreparer(AbstractC2109k1 abstractC2109k1) {
        this.f16676L = abstractC2109k1;
    }

    public void setPlayer(AbstractC2201m1 abstractC2201m1) {
        boolean z = true;
        C2445f.m17559f(Looper.myLooper() == Looper.getMainLooper());
        if (abstractC2201m1 != null && abstractC2201m1.mo16943S() != Looper.getMainLooper()) {
            z = false;
        }
        C2445f.m17564a(z);
        AbstractC2201m1 abstractC2201m12 = this.f16673I;
        if (abstractC2201m12 == abstractC2201m1) {
            return;
        }
        if (abstractC2201m12 != null) {
            abstractC2201m12.mo16884x(this.f16688a);
        }
        this.f16673I = abstractC2201m1;
        if (abstractC2201m1 != null) {
            abstractC2201m1.mo16892t(this.f16688a);
        }
        m11629Q();
    }

    public void setProgressUpdateListener(AbstractC4390c abstractC4390c) {
        this.f16675K = abstractC4390c;
    }

    public void setRepeatToggleModes(int i) {
        int i2;
        AbstractC2065j0 abstractC2065j0;
        AbstractC2201m1 abstractC2201m1;
        this.f16683S = i;
        AbstractC2201m1 abstractC2201m12 = this.f16673I;
        if (abstractC2201m12 != null) {
            int mo16947Q = abstractC2201m12.mo16947Q();
            if (i != 0 || mo16947Q == 0) {
                i2 = 2;
                if (i == 1 && mo16947Q == 2) {
                    this.f16674J.mo18657b(this.f16673I, 1);
                } else if (i == 2 && mo16947Q == 1) {
                    abstractC2065j0 = this.f16674J;
                    abstractC2201m1 = this.f16673I;
                }
            } else {
                abstractC2065j0 = this.f16674J;
                abstractC2201m1 = this.f16673I;
                i2 = 0;
            }
            abstractC2065j0.mo18657b(abstractC2201m1, i2);
        }
        m11624V();
    }

    @Deprecated
    public void setRewindIncrementMs(int i) {
        AbstractC2065j0 abstractC2065j0 = this.f16674J;
        if (abstractC2065j0 instanceof C2108k0) {
            ((C2108k0) abstractC2065j0).m18642q(i);
            m11627S();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        this.f16685U = z;
        m11627S();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.f16678N = z;
        m11622X();
    }

    public void setShowNextButton(boolean z) {
        this.f16687W = z;
        m11627S();
    }

    public void setShowPreviousButton(boolean z) {
        this.f16686V = z;
        m11627S();
    }

    public void setShowRewindButton(boolean z) {
        this.f16684T = z;
        m11627S();
    }

    public void setShowShuffleButton(boolean z) {
        this.f16689a0 = z;
        m11623W();
    }

    public void setShowTimeoutMs(int i) {
        this.f16681Q = i;
        if (m11637I()) {
            m11639G();
        }
    }

    public void setShowVrButton(boolean z) {
        View view = this.f16705k;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.f16682R = C2476p0.m17371q(i, 16, IjkMediaCodecInfo.RANK_MAX);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.f16705k;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m11628R(getShowVrButton(), onClickListener != null, this.f16705k);
        }
    }

    /* renamed from: y */
    public void m11597y(AbstractC4391d abstractC4391d) {
        C2445f.m17560e(abstractC4391d);
        this.f16690b.add(abstractC4391d);
    }
}
