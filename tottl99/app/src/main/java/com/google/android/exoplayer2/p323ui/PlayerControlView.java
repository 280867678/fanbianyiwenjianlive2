package com.google.android.exoplayer2.p323ui;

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
import com.google.android.exoplayer2.p323ui.AbstractC4457u0;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p063c.p118i.p119a.p120a.AbstractC2047j0;
import p063c.p118i.p119a.p120a.AbstractC2091k1;
import p063c.p118i.p119a.p120a.AbstractC2183m1;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2048j1;
import p063c.p118i.p119a.p120a.C2090k0;
import p063c.p118i.p119a.p120a.C2176l1;
import p063c.p118i.p119a.p120a.C2414p0;
import p063c.p118i.p119a.p120a.C2497t0;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p164o2.C2406l;
import p063c.p118i.p119a.p120a.p165p2.C2426e0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.exoplayer2.ui.PlayerControlView */
/* loaded from: classes.dex */
public class PlayerControlView extends FrameLayout {

    /* renamed from: A */
    private final Drawable f16654A;

    /* renamed from: B */
    private final Drawable f16655B;

    /* renamed from: C */
    private final float f16656C;

    /* renamed from: D */
    private final float f16657D;

    /* renamed from: G */
    private final String f16658G;

    /* renamed from: H */
    private final String f16659H;

    /* renamed from: I */
    private AbstractC2183m1 f16660I;

    /* renamed from: J */
    private AbstractC2047j0 f16661J;

    /* renamed from: K */
    private AbstractC4368c f16662K;

    /* renamed from: L */
    private AbstractC2091k1 f16663L;

    /* renamed from: M */
    private boolean f16664M;

    /* renamed from: N */
    private boolean f16665N;

    /* renamed from: O */
    private boolean f16666O;

    /* renamed from: P */
    private boolean f16667P;

    /* renamed from: Q */
    private int f16668Q;

    /* renamed from: R */
    private int f16669R;

    /* renamed from: S */
    private int f16670S;

    /* renamed from: T */
    private boolean f16671T;

    /* renamed from: U */
    private boolean f16672U;

    /* renamed from: V */
    private boolean f16673V;

    /* renamed from: W */
    private boolean f16674W;

    /* renamed from: a */
    private final View$OnClickListenerC4367b f16675a;

    /* renamed from: a0 */
    private boolean f16676a0;

    /* renamed from: b */
    private final CopyOnWriteArrayList<AbstractC4369d> f16677b;

    /* renamed from: b0 */
    private long f16678b0;

    /* renamed from: c */
    private final View f16679c;

    /* renamed from: c0 */
    private long[] f16680c0;

    /* renamed from: d */
    private final View f16681d;

    /* renamed from: d0 */
    private boolean[] f16682d0;

    /* renamed from: e */
    private final View f16683e;

    /* renamed from: e0 */
    private long[] f16684e0;

    /* renamed from: f */
    private final View f16685f;

    /* renamed from: f0 */
    private boolean[] f16686f0;

    /* renamed from: g */
    private final View f16687g;

    /* renamed from: g0 */
    private long f16688g0;

    /* renamed from: h */
    private final View f16689h;

    /* renamed from: i */
    private final ImageView f16690i;

    /* renamed from: j */
    private final ImageView f16691j;

    /* renamed from: k */
    private final View f16692k;

    /* renamed from: l */
    private final TextView f16693l;

    /* renamed from: m */
    private final TextView f16694m;

    /* renamed from: n */
    private final AbstractC4457u0 f16695n;

    /* renamed from: o */
    private final StringBuilder f16696o;

    /* renamed from: p */
    private final Formatter f16697p;

    /* renamed from: q */
    private final AbstractC2521y1.C2523b f16698q;

    /* renamed from: r */
    private final AbstractC2521y1.C2524c f16699r;

    /* renamed from: s */
    private final Runnable f16700s;

    /* renamed from: t */
    private final Runnable f16701t;

    /* renamed from: u */
    private final Drawable f16702u;

    /* renamed from: v */
    private final Drawable f16703v;

    /* renamed from: w */
    private final Drawable f16704w;

    /* renamed from: x */
    private final String f16705x;

    /* renamed from: y */
    private final String f16706y;

    /* renamed from: z */
    private final String f16707z;

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$b */
    /* loaded from: classes.dex */
    private final class View$OnClickListenerC4367b implements AbstractC2183m1.AbstractC2184a, AbstractC4457u0.AbstractC4458a, View.OnClickListener {
        private View$OnClickListenerC4367b() {
        }

        @Override // com.google.android.exoplayer2.p323ui.AbstractC4457u0.AbstractC4458a
        /* renamed from: a */
        public void mo15416a(AbstractC4457u0 abstractC4457u0, long j) {
            if (PlayerControlView.this.f16694m != null) {
                PlayerControlView.this.f16694m.setText(C2458p0.m11953d0(PlayerControlView.this.f16696o, PlayerControlView.this.f16697p, j));
            }
        }

        @Override // com.google.android.exoplayer2.p323ui.AbstractC4457u0.AbstractC4458a
        /* renamed from: b */
        public void mo15417b(AbstractC4457u0 abstractC4457u0, long j, boolean z) {
            PlayerControlView.this.f16667P = false;
            if (z || PlayerControlView.this.f16660I == null) {
                return;
            }
            PlayerControlView playerControlView = PlayerControlView.this;
            playerControlView.m19015N(playerControlView.f16660I, j);
        }

        @Override // com.google.android.exoplayer2.p323ui.AbstractC4457u0.AbstractC4458a
        /* renamed from: c */
        public void mo15418c(AbstractC4457u0 abstractC4457u0, long j) {
            PlayerControlView.this.f16667P = true;
            if (PlayerControlView.this.f16694m != null) {
                PlayerControlView.this.f16694m.setText(C2458p0.m11953d0(PlayerControlView.this.f16696o, PlayerControlView.this.f16697p, j));
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractC2183m1 abstractC2183m1 = PlayerControlView.this.f16660I;
            if (abstractC2183m1 == null) {
                return;
            }
            if (PlayerControlView.this.f16681d == view) {
                PlayerControlView.this.f16661J.mo7855j(abstractC2183m1);
            } else if (PlayerControlView.this.f16679c == view) {
                PlayerControlView.this.f16661J.mo7854i(abstractC2183m1);
            } else if (PlayerControlView.this.f16687g == view) {
                if (abstractC2183m1.mo8232G() == 4) {
                    return;
                }
                PlayerControlView.this.f16661J.mo7848c(abstractC2183m1);
            } else if (PlayerControlView.this.f16689h == view) {
                PlayerControlView.this.f16661J.mo7850e(abstractC2183m1);
            } else if (PlayerControlView.this.f16683e == view) {
                PlayerControlView.this.m19007C(abstractC2183m1);
            } else if (PlayerControlView.this.f16685f == view) {
                PlayerControlView.this.m19006B(abstractC2183m1);
            } else if (PlayerControlView.this.f16690i == view) {
                PlayerControlView.this.f16661J.mo7847b(abstractC2183m1, C2426e0.m11760a(abstractC2183m1.mo8237Q(), PlayerControlView.this.f16670S));
            } else if (PlayerControlView.this.f16691j != view) {
            } else {
                PlayerControlView.this.f16661J.mo7852g(abstractC2183m1, !abstractC2183m1.mo8240T());
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public void onEvents(AbstractC2183m1 abstractC2183m1, AbstractC2183m1.C2185b c2185b) {
            if (c2185b.mo8262c(5, 6)) {
                PlayerControlView.this.m19020T();
            }
            if (c2185b.mo8262c(5, 6, 8)) {
                PlayerControlView.this.m19021U();
            }
            if (c2185b.mo7128b(9)) {
                PlayerControlView.this.m19022V();
            }
            if (c2185b.mo7128b(10)) {
                PlayerControlView.this.m19023W();
            }
            if (c2185b.mo8262c(9, 10, 12, 0)) {
                PlayerControlView.this.m19019S();
            }
            if (c2185b.mo8262c(12, 0)) {
                PlayerControlView.this.m19024X();
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
        public /* synthetic */ void mo32896x285eed75(boolean z) {
            C2176l1.m10373b(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        /* renamed from: onExperimentalSleepingForOffloadChanged */
        public /* synthetic */ void mo32895x87d9a236(boolean z) {
            C2176l1.m10374c(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            C2176l1.m10375d(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            C2176l1.m10376e(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onLoadingChanged(boolean z) {
            C2176l1.m10377f(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onMediaItemTransition(C1585a1 c1585a1, int i) {
            C2176l1.m10378g(this, c1585a1, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            C2176l1.m10379h(this, z, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlaybackParametersChanged(C2048j1 c2048j1) {
            C2176l1.m10380i(this, c2048j1);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlaybackStateChanged(int i) {
            C2176l1.m10381j(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        /* renamed from: onPlaybackSuppressionReasonChanged */
        public /* synthetic */ void mo32894x54c8497(int i) {
            C2176l1.m10382k(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlayerError(C2414p0 c2414p0) {
            C2176l1.m10383l(this, c2414p0);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            C2176l1.m10384m(this, z, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            C2176l1.m10385n(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onRepeatModeChanged(int i) {
            C2176l1.m10386o(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onSeekProcessed() {
            C2176l1.m10387p(this);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            C2176l1.m10388q(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onStaticMetadataChanged(List list) {
            C2176l1.m10389r(this, list);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onTimelineChanged(AbstractC2521y1 abstractC2521y1, int i) {
            C2176l1.m10390s(this, abstractC2521y1, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onTimelineChanged(AbstractC2521y1 abstractC2521y1, Object obj, int i) {
            C2176l1.m10391t(this, abstractC2521y1, obj, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onTracksChanged(C2247s0 c2247s0, C2406l c2406l) {
            C2176l1.m10392u(this, c2247s0, c2406l);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$c */
    /* loaded from: classes.dex */
    public interface AbstractC4368c {
        /* renamed from: a */
        void mo15420a(long j, long j2);
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$d */
    /* loaded from: classes.dex */
    public interface AbstractC4369d {
        /* renamed from: a */
        void mo15421a(int i);
    }

    static {
        C2497t0.m12341a("goog.exo.ui");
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
        AbstractC4457u0 abstractC4457u0;
        View findViewById;
        View findViewById2;
        View findViewById3;
        View findViewById4;
        View findViewById5;
        View findViewById6;
        ImageView imageView;
        ImageView imageView2;
        int i2 = C4414l0.f17003b;
        int i3 = 5000;
        this.f16668Q = 5000;
        this.f16670S = 0;
        this.f16669R = 200;
        this.f16678b0 = -9223372036854775807L;
        this.f16671T = true;
        this.f16672U = true;
        this.f16673V = true;
        this.f16674W = true;
        this.f16676a0 = false;
        int i4 = 15000;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C4422p0.f17119w, 0, 0);
            try {
                i3 = obtainStyledAttributes.getInt(C4422p0.f17047A, 5000);
                i4 = obtainStyledAttributes.getInt(C4422p0.f17123y, 15000);
                this.f16668Q = obtainStyledAttributes.getInt(C4422p0.f17055G, this.f16668Q);
                i2 = obtainStyledAttributes.getResourceId(C4422p0.f17121x, i2);
                this.f16670S = m19009E(obtainStyledAttributes, this.f16670S);
                this.f16671T = obtainStyledAttributes.getBoolean(C4422p0.f17053E, this.f16671T);
                this.f16672U = obtainStyledAttributes.getBoolean(C4422p0.f17049B, this.f16672U);
                this.f16673V = obtainStyledAttributes.getBoolean(C4422p0.f17052D, this.f16673V);
                this.f16674W = obtainStyledAttributes.getBoolean(C4422p0.f17051C, this.f16674W);
                this.f16676a0 = obtainStyledAttributes.getBoolean(C4422p0.f17054F, this.f16676a0);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(C4422p0.f17056H, this.f16669R));
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f16677b = new CopyOnWriteArrayList<>();
        this.f16698q = new AbstractC2521y1.C2523b();
        this.f16699r = new AbstractC2521y1.C2524c();
        StringBuilder sb = new StringBuilder();
        this.f16696o = sb;
        this.f16697p = new Formatter(sb, Locale.getDefault());
        this.f16680c0 = new long[0];
        this.f16682d0 = new boolean[0];
        this.f16684e0 = new long[0];
        this.f16686f0 = new boolean[0];
        View$OnClickListenerC4367b view$OnClickListenerC4367b = new View$OnClickListenerC4367b();
        this.f16675a = view$OnClickListenerC4367b;
        this.f16661J = new C2090k0(i4, i3);
        this.f16700s = new Runnable() { // from class: com.google.android.exoplayer2.ui.d
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView.this.m19021U();
            }
        };
        this.f16701t = new Runnable() { // from class: com.google.android.exoplayer2.ui.a
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView.this.mo15385F();
            }
        };
        LayoutInflater.from(context).inflate(i2, this);
        setDescendantFocusability(262144);
        int i5 = C4410j0.f16957F;
        AbstractC4457u0 abstractC4457u02 = (AbstractC4457u0) findViewById(i5);
        View findViewById7 = findViewById(C4410j0.f16958G);
        DefaultTimeBar defaultTimeBar = abstractC4457u02;
        if (abstractC4457u02 == null) {
            if (findViewById7 == null) {
                this.f16695n = null;
                this.f16693l = (TextView) findViewById(C4410j0.f16982l);
                this.f16694m = (TextView) findViewById(C4410j0.f16955D);
                abstractC4457u0 = this.f16695n;
                if (abstractC4457u0 != null) {
                    abstractC4457u0.mo15352b(view$OnClickListenerC4367b);
                }
                findViewById = findViewById(C4410j0.f16953B);
                this.f16683e = findViewById;
                if (findViewById != null) {
                    findViewById.setOnClickListener(view$OnClickListenerC4367b);
                }
                findViewById2 = findViewById(C4410j0.f16952A);
                this.f16685f = findViewById2;
                if (findViewById2 != null) {
                    findViewById2.setOnClickListener(view$OnClickListenerC4367b);
                }
                findViewById3 = findViewById(C4410j0.f16956E);
                this.f16679c = findViewById3;
                if (findViewById3 != null) {
                    findViewById3.setOnClickListener(view$OnClickListenerC4367b);
                }
                findViewById4 = findViewById(C4410j0.f16993w);
                this.f16681d = findViewById4;
                if (findViewById4 != null) {
                    findViewById4.setOnClickListener(view$OnClickListenerC4367b);
                }
                findViewById5 = findViewById(C4410j0.f16960I);
                this.f16689h = findViewById5;
                if (findViewById5 != null) {
                    findViewById5.setOnClickListener(view$OnClickListenerC4367b);
                }
                findViewById6 = findViewById(C4410j0.f16986p);
                this.f16687g = findViewById6;
                if (findViewById6 != null) {
                    findViewById6.setOnClickListener(view$OnClickListenerC4367b);
                }
                imageView = (ImageView) findViewById(C4410j0.f16959H);
                this.f16690i = imageView;
                if (imageView != null) {
                    imageView.setOnClickListener(view$OnClickListenerC4367b);
                }
                imageView2 = (ImageView) findViewById(C4410j0.f16963L);
                this.f16691j = imageView2;
                if (imageView2 != null) {
                    imageView2.setOnClickListener(view$OnClickListenerC4367b);
                }
                View findViewById8 = findViewById(C4410j0.f16970S);
                this.f16692k = findViewById8;
                setShowVrButton(false);
                m19018R(false, false, findViewById8);
                Resources resources = context.getResources();
                this.f16656C = resources.getInteger(C4412k0.f17000b) / 100.0f;
                this.f16657D = resources.getInteger(C4412k0.f16999a) / 100.0f;
                this.f16702u = resources.getDrawable(C4406h0.f16931b);
                this.f16703v = resources.getDrawable(C4406h0.f16932c);
                this.f16704w = resources.getDrawable(C4406h0.f16930a);
                this.f16654A = resources.getDrawable(C4406h0.f16934e);
                this.f16655B = resources.getDrawable(C4406h0.f16933d);
                this.f16705x = resources.getString(C4418n0.f17027j);
                this.f16706y = resources.getString(C4418n0.f17028k);
                this.f16707z = resources.getString(C4418n0.f17026i);
                this.f16658G = resources.getString(C4418n0.f17031n);
                this.f16659H = resources.getString(C4418n0.f17030m);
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
        this.f16695n = defaultTimeBar;
        this.f16693l = (TextView) findViewById(C4410j0.f16982l);
        this.f16694m = (TextView) findViewById(C4410j0.f16955D);
        abstractC4457u0 = this.f16695n;
        if (abstractC4457u0 != null) {
        }
        findViewById = findViewById(C4410j0.f16953B);
        this.f16683e = findViewById;
        if (findViewById != null) {
        }
        findViewById2 = findViewById(C4410j0.f16952A);
        this.f16685f = findViewById2;
        if (findViewById2 != null) {
        }
        findViewById3 = findViewById(C4410j0.f16956E);
        this.f16679c = findViewById3;
        if (findViewById3 != null) {
        }
        findViewById4 = findViewById(C4410j0.f16993w);
        this.f16681d = findViewById4;
        if (findViewById4 != null) {
        }
        findViewById5 = findViewById(C4410j0.f16960I);
        this.f16689h = findViewById5;
        if (findViewById5 != null) {
        }
        findViewById6 = findViewById(C4410j0.f16986p);
        this.f16687g = findViewById6;
        if (findViewById6 != null) {
        }
        imageView = (ImageView) findViewById(C4410j0.f16959H);
        this.f16690i = imageView;
        if (imageView != null) {
        }
        imageView2 = (ImageView) findViewById(C4410j0.f16963L);
        this.f16691j = imageView2;
        if (imageView2 != null) {
        }
        View findViewById82 = findViewById(C4410j0.f16970S);
        this.f16692k = findViewById82;
        setShowVrButton(false);
        m19018R(false, false, findViewById82);
        Resources resources2 = context.getResources();
        this.f16656C = resources2.getInteger(C4412k0.f17000b) / 100.0f;
        this.f16657D = resources2.getInteger(C4412k0.f16999a) / 100.0f;
        this.f16702u = resources2.getDrawable(C4406h0.f16931b);
        this.f16703v = resources2.getDrawable(C4406h0.f16932c);
        this.f16704w = resources2.getDrawable(C4406h0.f16930a);
        this.f16654A = resources2.getDrawable(C4406h0.f16934e);
        this.f16655B = resources2.getDrawable(C4406h0.f16933d);
        this.f16705x = resources2.getString(C4418n0.f17027j);
        this.f16706y = resources2.getString(C4418n0.f17028k);
        this.f16707z = resources2.getString(C4418n0.f17026i);
        this.f16658G = resources2.getString(C4418n0.f17031n);
        this.f16659H = resources2.getString(C4418n0.f17030m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public void m19006B(AbstractC2183m1 abstractC2183m1) {
        this.f16661J.mo7857l(abstractC2183m1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public void m19007C(AbstractC2183m1 abstractC2183m1) {
        int mo8232G = abstractC2183m1.mo8232G();
        if (mo8232G == 1) {
            AbstractC2091k1 abstractC2091k1 = this.f16663L;
            if (abstractC2091k1 != null) {
                abstractC2091k1.mo7967a();
            } else {
                this.f16661J.mo7853h(abstractC2183m1);
            }
        } else if (mo8232G == 4) {
            m19014M(abstractC2183m1, abstractC2183m1.mo8261y(), -9223372036854775807L);
        }
        this.f16661J.mo7857l(abstractC2183m1, true);
    }

    /* renamed from: D */
    private void m19008D(AbstractC2183m1 abstractC2183m1) {
        int mo8232G = abstractC2183m1.mo8232G();
        if (mo8232G == 1 || mo8232G == 4 || !abstractC2183m1.mo8253j()) {
            m19007C(abstractC2183m1);
        } else {
            m19006B(abstractC2183m1);
        }
    }

    /* renamed from: E */
    private static int m19009E(TypedArray typedArray, int i) {
        return typedArray.getInt(C4422p0.f17125z, i);
    }

    /* renamed from: G */
    private void m19010G() {
        removeCallbacks(this.f16701t);
        if (this.f16668Q <= 0) {
            this.f16678b0 = -9223372036854775807L;
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int i = this.f16668Q;
        this.f16678b0 = uptimeMillis + i;
        if (!this.f16664M) {
            return;
        }
        postDelayed(this.f16701t, i);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: H */
    private static boolean m19011H(int i) {
        return i == 90 || i == 89 || i == 85 || i == 79 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    /* renamed from: L */
    private void m19013L() {
        View view;
        View view2;
        boolean m19016O = m19016O();
        if (!m19016O && (view2 = this.f16683e) != null) {
            view2.requestFocus();
        } else if (!m19016O || (view = this.f16685f) == null) {
        } else {
            view.requestFocus();
        }
    }

    /* renamed from: M */
    private boolean m19014M(AbstractC2183m1 abstractC2183m1, int i, long j) {
        return this.f16661J.mo7851f(abstractC2183m1, i, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m19015N(AbstractC2183m1 abstractC2183m1, long j) {
        int mo8261y;
        AbstractC2521y1 mo8238R = abstractC2183m1.mo8238R();
        if (this.f16666O && !mo8238R.mo9122q()) {
            int mo8452p = mo8238R.mo8452p();
            mo8261y = 0;
            while (true) {
                long mo9145d = mo8238R.mo9121n(mo8261y, this.f16699r).mo9145d();
                if (j < mo9145d) {
                    break;
                } else if (mo8261y == mo8452p - 1) {
                    j = mo9145d;
                    break;
                } else {
                    j -= mo9145d;
                    mo8261y++;
                }
            }
        } else {
            mo8261y = abstractC2183m1.mo8261y();
        }
        if (!m19014M(abstractC2183m1, mo8261y, j)) {
            m19021U();
        }
    }

    /* renamed from: O */
    private boolean m19016O() {
        AbstractC2183m1 abstractC2183m1 = this.f16660I;
        return (abstractC2183m1 == null || abstractC2183m1.mo8232G() == 4 || this.f16660I.mo8232G() == 1 || !this.f16660I.mo8253j()) ? false : true;
    }

    /* renamed from: Q */
    private void m19017Q() {
        m19020T();
        m19019S();
        m19022V();
        m19023W();
        m19024X();
    }

    /* renamed from: R */
    private void m19018R(boolean z, boolean z2, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z2);
        view.setAlpha(z2 ? this.f16656C : this.f16657D);
        view.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m19019S() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        AbstractC4457u0 abstractC4457u0;
        if (!mo15386I() || !this.f16664M) {
            return;
        }
        AbstractC2183m1 abstractC2183m1 = this.f16660I;
        boolean z5 = false;
        if (abstractC2183m1 != null) {
            AbstractC2521y1 mo8238R = abstractC2183m1.mo8238R();
            if (!mo8238R.mo9122q() && !abstractC2183m1.mo8248f()) {
                mo8238R.mo9121n(abstractC2183m1.mo8261y(), this.f16699r);
                AbstractC2521y1.C2524c c2524c = this.f16699r;
                z2 = c2524c.f10813j;
                boolean z6 = z2 || !c2524c.mo9148f() || abstractC2183m1.hasPrevious();
                z3 = z2 && this.f16661J.mo7849d();
                z4 = z2 && this.f16661J.mo7856k();
                if ((this.f16699r.mo9148f() && this.f16699r.f10814k) || abstractC2183m1.hasNext()) {
                    z5 = true;
                }
                z = z5;
                z5 = z6;
                m19018R(this.f16673V, z5, this.f16679c);
                m19018R(this.f16671T, z3, this.f16689h);
                m19018R(this.f16672U, z4, this.f16687g);
                m19018R(this.f16674W, z, this.f16681d);
                abstractC4457u0 = this.f16695n;
                if (abstractC4457u0 != null) {
                    return;
                }
                abstractC4457u0.setEnabled(z2);
                return;
            }
        }
        z = false;
        z2 = false;
        z3 = false;
        z4 = false;
        m19018R(this.f16673V, z5, this.f16679c);
        m19018R(this.f16671T, z3, this.f16689h);
        m19018R(this.f16672U, z4, this.f16687g);
        m19018R(this.f16674W, z, this.f16681d);
        abstractC4457u0 = this.f16695n;
        if (abstractC4457u0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public void m19020T() {
        boolean z;
        if (!mo15386I() || !this.f16664M) {
            return;
        }
        boolean m19016O = m19016O();
        View view = this.f16683e;
        int i = 8;
        boolean z2 = true;
        if (view != null) {
            z = (m19016O && view.isFocused()) | false;
            this.f16683e.setVisibility(m19016O ? 8 : 0);
        } else {
            z = false;
        }
        View view2 = this.f16685f;
        if (view2 != null) {
            if (m19016O || !view2.isFocused()) {
                z2 = false;
            }
            z |= z2;
            View view3 = this.f16685f;
            if (m19016O) {
                i = 0;
            }
            view3.setVisibility(i);
        }
        if (!z) {
            return;
        }
        m19013L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public void m19021U() {
        long j;
        if (!mo15386I() || !this.f16664M) {
            return;
        }
        AbstractC2183m1 abstractC2183m1 = this.f16660I;
        long j2 = 0;
        if (abstractC2183m1 != null) {
            j2 = this.f16688g0 + abstractC2183m1.mo8230D();
            j = this.f16688g0 + abstractC2183m1.mo8241U();
        } else {
            j = 0;
        }
        TextView textView = this.f16694m;
        if (textView != null && !this.f16667P) {
            textView.setText(C2458p0.m11953d0(this.f16696o, this.f16697p, j2));
        }
        AbstractC4457u0 abstractC4457u0 = this.f16695n;
        if (abstractC4457u0 != null) {
            abstractC4457u0.setPosition(j2);
            this.f16695n.setBufferedPosition(j);
        }
        AbstractC4368c abstractC4368c = this.f16662K;
        if (abstractC4368c != null) {
            abstractC4368c.mo15420a(j2, j);
        }
        removeCallbacks(this.f16700s);
        int mo8232G = abstractC2183m1 == null ? 1 : abstractC2183m1.mo8232G();
        long j3 = 1000;
        if (abstractC2183m1 == null || !abstractC2183m1.isPlaying()) {
            if (mo8232G == 4 || mo8232G == 1) {
                return;
            }
            postDelayed(this.f16700s, 1000L);
            return;
        }
        AbstractC4457u0 abstractC4457u02 = this.f16695n;
        long min = Math.min(abstractC4457u02 != null ? abstractC4457u02.getPreferredUpdateDelay() : 1000L, 1000 - (j2 % 1000));
        float f = abstractC2183m1.mo8245c().f9031b;
        if (f > 0.0f) {
            j3 = ((float) min) / f;
        }
        postDelayed(this.f16700s, C2458p0.m11980r(j3, this.f16669R, 1000L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public void m19022V() {
        ImageView imageView;
        ImageView imageView2;
        String str;
        if (!mo15386I() || !this.f16664M || (imageView = this.f16690i) == null) {
            return;
        }
        if (this.f16670S == 0) {
            m19018R(false, false, imageView);
            return;
        }
        AbstractC2183m1 abstractC2183m1 = this.f16660I;
        if (abstractC2183m1 == null) {
            m19018R(true, false, imageView);
            this.f16690i.setImageDrawable(this.f16702u);
            this.f16690i.setContentDescription(this.f16705x);
            return;
        }
        m19018R(true, true, imageView);
        int mo8237Q = abstractC2183m1.mo8237Q();
        if (mo8237Q == 0) {
            this.f16690i.setImageDrawable(this.f16702u);
            imageView2 = this.f16690i;
            str = this.f16705x;
        } else if (mo8237Q != 1) {
            if (mo8237Q == 2) {
                this.f16690i.setImageDrawable(this.f16704w);
                imageView2 = this.f16690i;
                str = this.f16707z;
            }
            this.f16690i.setVisibility(0);
        } else {
            this.f16690i.setImageDrawable(this.f16703v);
            imageView2 = this.f16690i;
            str = this.f16706y;
        }
        imageView2.setContentDescription(str);
        this.f16690i.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public void m19023W() {
        ImageView imageView;
        ImageView imageView2;
        String str;
        if (!mo15386I() || !this.f16664M || (imageView = this.f16691j) == null) {
            return;
        }
        AbstractC2183m1 abstractC2183m1 = this.f16660I;
        if (!this.f16676a0) {
            m19018R(false, false, imageView);
            return;
        }
        if (abstractC2183m1 == null) {
            m19018R(true, false, imageView);
            this.f16691j.setImageDrawable(this.f16655B);
            imageView2 = this.f16691j;
        } else {
            m19018R(true, true, imageView);
            this.f16691j.setImageDrawable(abstractC2183m1.mo8240T() ? this.f16654A : this.f16655B);
            imageView2 = this.f16691j;
            if (abstractC2183m1.mo8240T()) {
                str = this.f16658G;
                imageView2.setContentDescription(str);
            }
        }
        str = this.f16659H;
        imageView2.setContentDescription(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m19024X() {
        int i;
        AbstractC2521y1.C2524c c2524c;
        AbstractC2183m1 abstractC2183m1 = this.f16660I;
        if (abstractC2183m1 == null) {
            return;
        }
        boolean z = true;
        this.f16666O = this.f16665N && m19049z(abstractC2183m1.mo8238R(), this.f16699r);
        long j = 0;
        this.f16688g0 = 0L;
        AbstractC2521y1 mo8238R = abstractC2183m1.mo8238R();
        if (!mo8238R.mo9122q()) {
            int mo8261y = abstractC2183m1.mo8261y();
            boolean z2 = this.f16666O;
            int i2 = z2 ? 0 : mo8261y;
            int mo8452p = z2 ? mo8238R.mo8452p() - 1 : mo8261y;
            long j2 = 0;
            i = 0;
            while (true) {
                if (i2 > mo8452p) {
                    break;
                }
                if (i2 == mo8261y) {
                    this.f16688g0 = C1838i0.m8818d(j2);
                }
                mo8238R.mo9121n(i2, this.f16699r);
                AbstractC2521y1.C2524c c2524c2 = this.f16699r;
                if (c2524c2.f10821r == -9223372036854775807L) {
                    C2427f.m11767f(this.f16666O ^ z);
                    break;
                }
                int i3 = c2524c2.f10818o;
                while (true) {
                    c2524c = this.f16699r;
                    if (i3 <= c2524c.f10819p) {
                        mo8238R.mo9117f(i3, this.f16698q);
                        int mo9126c = this.f16698q.mo9126c();
                        for (int i4 = 0; i4 < mo9126c; i4++) {
                            long mo9130f = this.f16698q.mo9130f(i4);
                            if (mo9130f == Long.MIN_VALUE) {
                                long j3 = this.f16698q.f10801d;
                                if (j3 != -9223372036854775807L) {
                                    mo9130f = j3;
                                }
                            }
                            long mo9138m = mo9130f + this.f16698q.mo9138m();
                            if (mo9138m >= 0) {
                                long[] jArr = this.f16680c0;
                                if (i == jArr.length) {
                                    int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                    this.f16680c0 = Arrays.copyOf(jArr, length);
                                    this.f16682d0 = Arrays.copyOf(this.f16682d0, length);
                                }
                                this.f16680c0[i] = C1838i0.m8818d(j2 + mo9138m);
                                this.f16682d0[i] = this.f16698q.mo9139n(i4);
                                i++;
                            }
                        }
                        i3++;
                    }
                }
                j2 += c2524c.f10821r;
                i2++;
                z = true;
            }
            j = j2;
        } else {
            i = 0;
        }
        long m8818d = C1838i0.m8818d(j);
        TextView textView = this.f16693l;
        if (textView != null) {
            textView.setText(C2458p0.m11953d0(this.f16696o, this.f16697p, m8818d));
        }
        AbstractC4457u0 abstractC4457u0 = this.f16695n;
        if (abstractC4457u0 != null) {
            abstractC4457u0.setDuration(m8818d);
            int length2 = this.f16684e0.length;
            int i5 = i + length2;
            long[] jArr2 = this.f16680c0;
            if (i5 > jArr2.length) {
                this.f16680c0 = Arrays.copyOf(jArr2, i5);
                this.f16682d0 = Arrays.copyOf(this.f16682d0, i5);
            }
            System.arraycopy(this.f16684e0, 0, this.f16680c0, i, length2);
            System.arraycopy(this.f16686f0, 0, this.f16682d0, i, length2);
            this.f16695n.mo15351a(this.f16680c0, this.f16682d0, i5);
        }
        m19021U();
    }

    /* renamed from: z */
    private static boolean m19049z(AbstractC2521y1 abstractC2521y1, AbstractC2521y1.C2524c c2524c) {
        if (abstractC2521y1.mo8452p() > 100) {
            return false;
        }
        int mo8452p = abstractC2521y1.mo8452p();
        for (int i = 0; i < mo8452p; i++) {
            if (abstractC2521y1.mo9121n(i, c2524c).f10821r == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: A */
    public boolean mo15384A(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC2183m1 abstractC2183m1 = this.f16660I;
        if (abstractC2183m1 == null || !m19011H(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (abstractC2183m1.mo8232G() == 4) {
                return true;
            }
            this.f16661J.mo7848c(abstractC2183m1);
            return true;
        } else if (keyCode == 89) {
            this.f16661J.mo7850e(abstractC2183m1);
            return true;
        } else if (keyEvent.getRepeatCount() != 0) {
            return true;
        } else {
            if (keyCode == 79 || keyCode == 85) {
                m19008D(abstractC2183m1);
                return true;
            } else if (keyCode == 87) {
                this.f16661J.mo7855j(abstractC2183m1);
                return true;
            } else if (keyCode == 88) {
                this.f16661J.mo7854i(abstractC2183m1);
                return true;
            } else if (keyCode == 126) {
                m19007C(abstractC2183m1);
                return true;
            } else if (keyCode != 127) {
                return true;
            } else {
                m19006B(abstractC2183m1);
                return true;
            }
        }
    }

    /* renamed from: F */
    public void mo15385F() {
        if (mo15386I()) {
            setVisibility(8);
            Iterator<AbstractC4369d> it = this.f16677b.iterator();
            while (it.hasNext()) {
                it.next().mo15421a(getVisibility());
            }
            removeCallbacks(this.f16700s);
            removeCallbacks(this.f16701t);
            this.f16678b0 = -9223372036854775807L;
        }
    }

    /* renamed from: I */
    public boolean mo15386I() {
        return getVisibility() == 0;
    }

    /* renamed from: K */
    public void mo15387K(AbstractC4369d abstractC4369d) {
        this.f16677b.remove(abstractC4369d);
    }

    /* renamed from: P */
    public void mo15388P() {
        if (!mo15386I()) {
            setVisibility(0);
            Iterator<AbstractC4369d> it = this.f16677b.iterator();
            while (it.hasNext()) {
                it.next().mo15421a(getVisibility());
            }
            m19017Q();
            m19013L();
        }
        m19010G();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return mo15384A(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.f16701t);
        } else if (motionEvent.getAction() == 1) {
            m19010G();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public AbstractC2183m1 getPlayer() {
        return this.f16660I;
    }

    public int getRepeatToggleModes() {
        return this.f16670S;
    }

    public boolean getShowShuffleButton() {
        return this.f16676a0;
    }

    public int getShowTimeoutMs() {
        return this.f16668Q;
    }

    public boolean getShowVrButton() {
        View view = this.f16692k;
        return view != null && view.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f16664M = true;
        long j = this.f16678b0;
        if (j != -9223372036854775807L) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                mo15385F();
            } else {
                postDelayed(this.f16701t, uptimeMillis);
            }
        } else if (mo15386I()) {
            m19010G();
        }
        m19017Q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f16664M = false;
        removeCallbacks(this.f16700s);
        removeCallbacks(this.f16701t);
    }

    public void setControlDispatcher(AbstractC2047j0 abstractC2047j0) {
        if (this.f16661J != abstractC2047j0) {
            this.f16661J = abstractC2047j0;
            m19019S();
        }
    }

    @Deprecated
    public void setFastForwardIncrementMs(int i) {
        AbstractC2047j0 abstractC2047j0 = this.f16661J;
        if (abstractC2047j0 instanceof C2090k0) {
            ((C2090k0) abstractC2047j0).mo7965p(i);
            m19019S();
        }
    }

    @Deprecated
    public void setPlaybackPreparer(AbstractC2091k1 abstractC2091k1) {
        this.f16663L = abstractC2091k1;
    }

    public void setPlayer(AbstractC2183m1 abstractC2183m1) {
        boolean z = true;
        C2427f.m11767f(Looper.myLooper() == Looper.getMainLooper());
        if (abstractC2183m1 != null && abstractC2183m1.mo8239S() != Looper.getMainLooper()) {
            z = false;
        }
        C2427f.m11762a(z);
        AbstractC2183m1 abstractC2183m12 = this.f16660I;
        if (abstractC2183m12 == abstractC2183m1) {
            return;
        }
        if (abstractC2183m12 != null) {
            abstractC2183m12.mo8260x(this.f16675a);
        }
        this.f16660I = abstractC2183m1;
        if (abstractC2183m1 != null) {
            abstractC2183m1.mo8258t(this.f16675a);
        }
        m19017Q();
    }

    public void setProgressUpdateListener(AbstractC4368c abstractC4368c) {
        this.f16662K = abstractC4368c;
    }

    public void setRepeatToggleModes(int i) {
        int i2;
        AbstractC2047j0 abstractC2047j0;
        AbstractC2183m1 abstractC2183m1;
        this.f16670S = i;
        AbstractC2183m1 abstractC2183m12 = this.f16660I;
        if (abstractC2183m12 != null) {
            int mo8237Q = abstractC2183m12.mo8237Q();
            if (i != 0 || mo8237Q == 0) {
                i2 = 2;
                if (i == 1 && mo8237Q == 2) {
                    this.f16661J.mo7847b(this.f16660I, 1);
                } else if (i == 2 && mo8237Q == 1) {
                    abstractC2047j0 = this.f16661J;
                    abstractC2183m1 = this.f16660I;
                }
            } else {
                abstractC2047j0 = this.f16661J;
                abstractC2183m1 = this.f16660I;
                i2 = 0;
            }
            abstractC2047j0.mo7847b(abstractC2183m1, i2);
        }
        m19022V();
    }

    @Deprecated
    public void setRewindIncrementMs(int i) {
        AbstractC2047j0 abstractC2047j0 = this.f16661J;
        if (abstractC2047j0 instanceof C2090k0) {
            ((C2090k0) abstractC2047j0).mo7966q(i);
            m19019S();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        this.f16672U = z;
        m19019S();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.f16665N = z;
        m19024X();
    }

    public void setShowNextButton(boolean z) {
        this.f16674W = z;
        m19019S();
    }

    public void setShowPreviousButton(boolean z) {
        this.f16673V = z;
        m19019S();
    }

    public void setShowRewindButton(boolean z) {
        this.f16671T = z;
        m19019S();
    }

    public void setShowShuffleButton(boolean z) {
        this.f16676a0 = z;
        m19023W();
    }

    public void setShowTimeoutMs(int i) {
        this.f16668Q = i;
        if (mo15386I()) {
            m19010G();
        }
    }

    public void setShowVrButton(boolean z) {
        View view = this.f16692k;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.f16669R = C2458p0.m11978q(i, 16, IjkMediaCodecInfo.RANK_MAX);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.f16692k;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m19018R(getShowVrButton(), onClickListener != null, this.f16692k);
        }
    }

    /* renamed from: y */
    public void mo15415y(AbstractC4369d abstractC4369d) {
        C2427f.m11766e(abstractC4369d);
        this.f16677b.add(abstractC4369d);
    }
}
