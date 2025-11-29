package com.google.android.exoplayer2.p217ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6039d;
import com.google.android.exoplayer2.AbstractC6872w;
import com.google.android.exoplayer2.AbstractC6873x;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6087e;
import com.google.android.exoplayer2.C6256m;
import com.google.android.exoplayer2.p217ui.AbstractC6731g;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6839u;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.ui.PlayerControlView */
/* loaded from: classes4.dex */
public class PlayerControlView extends FrameLayout {

    /* renamed from: a */
    private static final long f21929a = 3000;

    /* renamed from: g */
    public static final int f21930g = 15000;

    /* renamed from: h */
    public static final int f21931h = 5000;

    /* renamed from: i */
    public static final int f21932i = 5000;

    /* renamed from: j */
    public static final int f21933j = 0;

    /* renamed from: k */
    public static final int f21934k = 100;

    /* renamed from: A */
    private final String f21935A;

    /* renamed from: B */
    private final String f21936B;

    /* renamed from: C */
    private AbstractC6873x f21937C;

    /* renamed from: D */
    private AbstractC6039d f21938D;

    /* renamed from: E */
    private AbstractC6706b f21939E;
    @AbstractC0209ag

    /* renamed from: F */
    private AbstractC6872w f21940F;

    /* renamed from: G */
    private boolean f21941G;

    /* renamed from: H */
    private boolean f21942H;

    /* renamed from: I */
    private boolean f21943I;

    /* renamed from: J */
    private boolean f21944J;

    /* renamed from: K */
    private int f21945K;

    /* renamed from: L */
    private int f21946L;

    /* renamed from: M */
    private int f21947M;

    /* renamed from: N */
    private int f21948N;

    /* renamed from: O */
    private boolean f21949O;

    /* renamed from: P */
    private long f21950P;

    /* renamed from: Q */
    private long[] f21951Q;

    /* renamed from: R */
    private boolean[] f21952R;

    /* renamed from: S */
    private long[] f21953S;

    /* renamed from: T */
    private boolean[] f21954T;

    /* renamed from: U */
    private final Runnable f21955U;

    /* renamed from: V */
    private final Runnable f21956V;

    /* renamed from: b */
    private final View$OnClickListenerC6705a f21957b;

    /* renamed from: c */
    private final View f21958c;

    /* renamed from: d */
    private final View f21959d;

    /* renamed from: e */
    private final View f21960e;

    /* renamed from: f */
    private final View f21961f;

    /* renamed from: l */
    private final View f21962l;

    /* renamed from: m */
    private final View f21963m;

    /* renamed from: n */
    private final ImageView f21964n;

    /* renamed from: o */
    private final View f21965o;

    /* renamed from: p */
    private final TextView f21966p;

    /* renamed from: q */
    private final TextView f21967q;

    /* renamed from: r */
    private final AbstractC6731g f21968r;

    /* renamed from: s */
    private final StringBuilder f21969s;

    /* renamed from: t */
    private final Formatter f21970t;

    /* renamed from: u */
    private final AbstractC5959af.C5961a f21971u;

    /* renamed from: v */
    private final AbstractC5959af.C5962b f21972v;

    /* renamed from: w */
    private final Drawable f21973w;

    /* renamed from: x */
    private final Drawable f21974x;

    /* renamed from: y */
    private final Drawable f21975y;

    /* renamed from: z */
    private final String f21976z;

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$b */
    /* loaded from: classes4.dex */
    public interface AbstractC6706b {
        /* renamed from: a */
        void m48228a(int i);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    private static boolean m48280a(int i) {
        return i == 90 || i == 89 || i == 85 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    static {
        C6256m.m50023a("goog.exo.ui");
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

    public PlayerControlView(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) {
        super(context, attributeSet, i);
        this.f21955U = new Runnable() { // from class: com.google.android.exoplayer2.ui.PlayerControlView.1
            @Override // java.lang.Runnable
            public void run() {
                PlayerControlView.this.m48251k();
            }
        };
        this.f21956V = new Runnable() { // from class: com.google.android.exoplayer2.ui.PlayerControlView.2
            @Override // java.lang.Runnable
            public void run() {
                PlayerControlView.this.m48270b();
            }
        };
        int i2 = C6709R.C6712layout.exo_player_control_view;
        this.f21945K = 5000;
        this.f21946L = 15000;
        this.f21947M = 5000;
        this.f21948N = 0;
        this.f21950P = C6011c.f17743b;
        this.f21949O = false;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C6709R.styleable.PlayerControlView, 0, 0);
            try {
                this.f21945K = obtainStyledAttributes.getInt(C6709R.styleable.PlayerControlView_rewind_increment, this.f21945K);
                this.f21946L = obtainStyledAttributes.getInt(C6709R.styleable.PlayerControlView_fastforward_increment, this.f21946L);
                this.f21947M = obtainStyledAttributes.getInt(C6709R.styleable.PlayerControlView_show_timeout, this.f21947M);
                i2 = obtainStyledAttributes.getResourceId(C6709R.styleable.PlayerControlView_controller_layout_id, i2);
                this.f21948N = m48277a(obtainStyledAttributes, this.f21948N);
                this.f21949O = obtainStyledAttributes.getBoolean(C6709R.styleable.PlayerControlView_show_shuffle_button, this.f21949O);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f21971u = new AbstractC5959af.C5961a();
        this.f21972v = new AbstractC5959af.C5962b();
        this.f21969s = new StringBuilder();
        this.f21970t = new Formatter(this.f21969s, Locale.getDefault());
        this.f21951Q = new long[0];
        this.f21952R = new boolean[0];
        this.f21953S = new long[0];
        this.f21954T = new boolean[0];
        this.f21957b = new View$OnClickListenerC6705a();
        this.f21938D = new C6087e();
        LayoutInflater.from(context).inflate(i2, this);
        setDescendantFocusability(262144);
        this.f21966p = (TextView) findViewById(C6709R.C6711id.exo_duration);
        this.f21967q = (TextView) findViewById(C6709R.C6711id.exo_position);
        this.f21968r = (AbstractC6731g) findViewById(C6709R.C6711id.exo_progress);
        AbstractC6731g gVar = this.f21968r;
        if (gVar != null) {
            gVar.addListener(this.f21957b);
        }
        this.f21960e = findViewById(C6709R.C6711id.exo_play);
        View view = this.f21960e;
        if (view != null) {
            view.setOnClickListener(this.f21957b);
        }
        this.f21961f = findViewById(C6709R.C6711id.exo_pause);
        View view2 = this.f21961f;
        if (view2 != null) {
            view2.setOnClickListener(this.f21957b);
        }
        this.f21958c = findViewById(C6709R.C6711id.exo_prev);
        View view3 = this.f21958c;
        if (view3 != null) {
            view3.setOnClickListener(this.f21957b);
        }
        this.f21959d = findViewById(C6709R.C6711id.exo_next);
        View view4 = this.f21959d;
        if (view4 != null) {
            view4.setOnClickListener(this.f21957b);
        }
        this.f21963m = findViewById(C6709R.C6711id.exo_rew);
        View view5 = this.f21963m;
        if (view5 != null) {
            view5.setOnClickListener(this.f21957b);
        }
        this.f21962l = findViewById(C6709R.C6711id.exo_ffwd);
        View view6 = this.f21962l;
        if (view6 != null) {
            view6.setOnClickListener(this.f21957b);
        }
        this.f21964n = (ImageView) findViewById(C6709R.C6711id.exo_repeat_toggle);
        ImageView imageView = this.f21964n;
        if (imageView != null) {
            imageView.setOnClickListener(this.f21957b);
        }
        this.f21965o = findViewById(C6709R.C6711id.exo_shuffle);
        View view7 = this.f21965o;
        if (view7 != null) {
            view7.setOnClickListener(this.f21957b);
        }
        Resources resources = context.getResources();
        this.f21973w = resources.getDrawable(C6709R.C6710drawable.exo_controls_repeat_off);
        this.f21974x = resources.getDrawable(C6709R.C6710drawable.exo_controls_repeat_one);
        this.f21975y = resources.getDrawable(C6709R.C6710drawable.exo_controls_repeat_all);
        this.f21976z = resources.getString(C6709R.string.exo_controls_repeat_off_description);
        this.f21935A = resources.getString(C6709R.string.exo_controls_repeat_one_description);
        this.f21936B = resources.getString(C6709R.string.exo_controls_repeat_all_description);
    }

    /* renamed from: a */
    private static int m48277a(TypedArray typedArray, int i) {
        return typedArray.getInt(C6709R.styleable.PlayerControlView_repeat_toggle_modes, i);
    }

    public AbstractC6873x getPlayer() {
        return this.f21937C;
    }

    public void setPlayer(AbstractC6873x xVar) {
        AbstractC6873x xVar2 = this.f21937C;
        if (xVar2 != xVar) {
            if (xVar2 != null) {
                xVar2.mo47423b(this.f21957b);
            }
            this.f21937C = xVar;
            if (xVar != null) {
                xVar.mo47427a(this.f21957b);
            }
            m48263e();
        }
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.f21942H = z;
        m48253j();
    }

    public void setExtraAdGroupMarkers(@AbstractC0209ag long[] jArr, @AbstractC0209ag boolean[] zArr) {
        boolean z = false;
        if (jArr == null) {
            this.f21953S = new long[0];
            this.f21954T = new boolean[0];
        } else {
            if (jArr.length == zArr.length) {
                z = true;
            }
            C6808a.m47824a(z);
            this.f21953S = jArr;
            this.f21954T = zArr;
        }
        m48251k();
    }

    public void setVisibilityListener(AbstractC6706b bVar) {
        this.f21939E = bVar;
    }

    public void setPlaybackPreparer(@AbstractC0209ag AbstractC6872w wVar) {
        this.f21940F = wVar;
    }

    public void setControlDispatcher(@AbstractC0209ag AbstractC6039d dVar) {
        if (dVar == null) {
            dVar = new C6087e();
        }
        this.f21938D = dVar;
    }

    public void setRewindIncrementMs(int i) {
        this.f21945K = i;
        m48259g();
    }

    public void setFastForwardIncrementMs(int i) {
        this.f21946L = i;
        m48259g();
    }

    public int getShowTimeoutMs() {
        return this.f21947M;
    }

    public void setShowTimeoutMs(int i) {
        this.f21947M = i;
        if (m48267c()) {
            m48265d();
        }
    }

    public int getRepeatToggleModes() {
        return this.f21948N;
    }

    public void setRepeatToggleModes(int i) {
        this.f21948N = i;
        AbstractC6873x xVar = this.f21937C;
        if (xVar != null) {
            int g = xVar.mo47415g();
            if (i == 0 && g != 0) {
                this.f21938D.mo50619a(this.f21937C, 0);
            } else if (i == 1 && g == 2) {
                this.f21938D.mo50619a(this.f21937C, 1);
            } else if (i == 2 && g == 1) {
                this.f21938D.mo50619a(this.f21937C, 2);
            }
        }
    }

    public boolean getShowShuffleButton() {
        return this.f21949O;
    }

    public void setShowShuffleButton(boolean z) {
        this.f21949O = z;
        m48255i();
    }

    /* renamed from: a */
    public void m48281a() {
        if (!m48267c()) {
            setVisibility(0);
            AbstractC6706b bVar = this.f21939E;
            if (bVar != null) {
                bVar.m48228a(getVisibility());
            }
            m48263e();
            m48249l();
        }
        m48265d();
    }

    /* renamed from: b */
    public void m48270b() {
        if (m48267c()) {
            setVisibility(8);
            AbstractC6706b bVar = this.f21939E;
            if (bVar != null) {
                bVar.m48228a(getVisibility());
            }
            removeCallbacks(this.f21955U);
            removeCallbacks(this.f21956V);
            this.f21950P = C6011c.f17743b;
        }
    }

    /* renamed from: c */
    public boolean m48267c() {
        return getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m48265d() {
        removeCallbacks(this.f21956V);
        if (this.f21947M > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i = this.f21947M;
            this.f21950P = uptimeMillis + i;
            if (this.f21941G) {
                postDelayed(this.f21956V, i);
                return;
            }
            return;
        }
        this.f21950P = C6011c.f17743b;
    }

    /* renamed from: e */
    private void m48263e() {
        m48261f();
        m48259g();
        m48257h();
        m48255i();
        m48251k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m48261f() {
        boolean z;
        if (m48267c() && this.f21941G) {
            boolean q = m48239q();
            View view = this.f21960e;
            int i = 8;
            boolean z2 = true;
            if (view != null) {
                z = (q && view.isFocused()) | false;
                this.f21960e.setVisibility(q ? 8 : 0);
            } else {
                z = false;
            }
            View view2 = this.f21961f;
            if (view2 != null) {
                if (q || !view2.isFocused()) {
                    z2 = false;
                }
                z |= z2;
                View view3 = this.f21961f;
                if (q) {
                    i = 0;
                }
                view3.setVisibility(i);
            }
            if (z) {
                m48249l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m48259g() {
        boolean z;
        boolean z2;
        boolean z3;
        if (m48267c() && this.f21941G) {
            AbstractC6873x xVar = this.f21937C;
            AbstractC5959af F = xVar != null ? xVar.mo47433F() : null;
            boolean z4 = true;
            if (!(F != null && !F.m51031a()) || this.f21937C.mo47397y()) {
                z3 = false;
                z2 = false;
                z = false;
            } else {
                F.m51028a(this.f21937C.mo47406p(), this.f21972v);
                z3 = this.f21972v.f17305d;
                z = z3 || !this.f21972v.f17306e || this.f21937C.mo47404r() != -1;
                z2 = this.f21972v.f17306e || this.f21937C.mo47405q() != -1;
            }
            m48271a(z, this.f21958c);
            m48271a(z2, this.f21959d);
            m48271a(this.f21946L > 0 && z3, this.f21962l);
            if (this.f21945K <= 0 || !z3) {
                z4 = false;
            }
            m48271a(z4, this.f21963m);
            AbstractC6731g gVar = this.f21968r;
            if (gVar != null) {
                gVar.setEnabled(z3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m48257h() {
        ImageView imageView;
        if (m48267c() && this.f21941G && (imageView = this.f21964n) != null) {
            if (this.f21948N == 0) {
                imageView.setVisibility(8);
            } else if (this.f21937C == null) {
                m48271a(false, (View) imageView);
            } else {
                m48271a(true, (View) imageView);
                int g = this.f21937C.mo47415g();
                if (g == 0) {
                    this.f21964n.setImageDrawable(this.f21973w);
                    this.f21964n.setContentDescription(this.f21976z);
                } else if (g == 1) {
                    this.f21964n.setImageDrawable(this.f21974x);
                    this.f21964n.setContentDescription(this.f21935A);
                } else if (g == 2) {
                    this.f21964n.setImageDrawable(this.f21975y);
                    this.f21964n.setContentDescription(this.f21936B);
                }
                this.f21964n.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m48255i() {
        View view;
        if (m48267c() && this.f21941G && (view = this.f21965o) != null) {
            if (!this.f21949O) {
                view.setVisibility(8);
                return;
            }
            AbstractC6873x xVar = this.f21937C;
            if (xVar == null) {
                m48271a(false, view);
                return;
            }
            view.setAlpha(xVar.mo47414h() ? 1.0f : 0.3f);
            this.f21965o.setEnabled(true);
            this.f21965o.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m48253j() {
        AbstractC6873x xVar = this.f21937C;
        if (xVar != null) {
            this.f21943I = this.f21942H && m48275a(xVar.mo47433F(), this.f21972v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m48251k() {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        long j5;
        int i2;
        long j6;
        if (m48267c() && this.f21941G) {
            AbstractC6873x xVar = this.f21937C;
            boolean z = true;
            if (xVar != null) {
                AbstractC5959af F = xVar.mo47433F();
                if (!F.m51031a()) {
                    int p = this.f21937C.mo47406p();
                    int i3 = this.f21943I ? 0 : p;
                    int b = this.f21943I ? F.mo48984b() - 1 : p;
                    j5 = 0;
                    i = 0;
                    j4 = 0;
                    while (true) {
                        if (i3 > b) {
                            break;
                        }
                        if (i3 == p) {
                            j4 = j5;
                        }
                        F.m51028a(i3, this.f21972v);
                        if (this.f21972v.f17310i == C6011c.f17743b) {
                            C6808a.m47822b(this.f21943I ^ z);
                            break;
                        }
                        int i4 = this.f21972v.f17307f;
                        while (i4 <= this.f21972v.f17308g) {
                            F.m51030a(i4, this.f21971u);
                            int e = this.f21971u.m51008e();
                            int i5 = i;
                            int i6 = 0;
                            while (i6 < e) {
                                long a = this.f21971u.m51022a(i6);
                                if (a != Long.MIN_VALUE) {
                                    j6 = a;
                                } else if (this.f21971u.f17299d == C6011c.f17743b) {
                                    i2 = p;
                                    i6++;
                                    p = i2;
                                } else {
                                    j6 = this.f21971u.f17299d;
                                }
                                long d = j6 + this.f21971u.m51010d();
                                if (d >= 0) {
                                    i2 = p;
                                    if (d <= this.f21972v.f17310i) {
                                        long[] jArr = this.f21951Q;
                                        if (i5 == jArr.length) {
                                            int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                            this.f21951Q = Arrays.copyOf(this.f21951Q, length);
                                            this.f21952R = Arrays.copyOf(this.f21952R, length);
                                        }
                                        this.f21951Q[i5] = C6011c.m50783a(d + j5);
                                        this.f21952R[i5] = this.f21971u.m51012c(i6);
                                        i5++;
                                    }
                                } else {
                                    i2 = p;
                                }
                                i6++;
                                p = i2;
                            }
                            i4++;
                            i = i5;
                        }
                        j5 += this.f21972v.f17310i;
                        i3++;
                        z = true;
                    }
                } else {
                    j5 = 0;
                    j4 = 0;
                    i = 0;
                }
                j3 = C6011c.m50783a(j5);
                long a2 = C6011c.m50783a(j4);
                if (this.f21937C.mo47397y()) {
                    j2 = a2 + this.f21937C.mo47437B();
                    j = j2;
                } else {
                    j2 = this.f21937C.mo47402t() + a2;
                    j = a2 + this.f21937C.mo47401u();
                }
                if (this.f21968r != null) {
                    int length2 = this.f21953S.length;
                    int i7 = i + length2;
                    long[] jArr2 = this.f21951Q;
                    if (i7 > jArr2.length) {
                        this.f21951Q = Arrays.copyOf(jArr2, i7);
                        this.f21952R = Arrays.copyOf(this.f21952R, i7);
                    }
                    System.arraycopy(this.f21953S, 0, this.f21951Q, i, length2);
                    System.arraycopy(this.f21954T, 0, this.f21952R, i, length2);
                    this.f21968r.setAdGroupTimesMs(this.f21951Q, this.f21952R, i7);
                }
            } else {
                j3 = 0;
                j2 = 0;
                j = 0;
            }
            TextView textView = this.f21966p;
            if (textView != null) {
                textView.setText(C6812ad.m47773a(this.f21969s, this.f21970t, j3));
            }
            TextView textView2 = this.f21967q;
            if (textView2 != null && !this.f21944J) {
                textView2.setText(C6812ad.m47773a(this.f21969s, this.f21970t, j2));
            }
            AbstractC6731g gVar = this.f21968r;
            if (gVar != null) {
                gVar.setPosition(j2);
                this.f21968r.setBufferedPosition(j);
                this.f21968r.setDuration(j3);
            }
            removeCallbacks(this.f21955U);
            AbstractC6873x xVar2 = this.f21937C;
            int d2 = xVar2 == null ? 1 : xVar2.mo47418d();
            if (d2 != 1 && d2 != 4) {
                long j7 = 1000;
                if (this.f21937C.mo47416f() && d2 == 3) {
                    float f = this.f21937C.mo47411k().f22667b;
                    if (f > 0.1f) {
                        if (f <= 5.0f) {
                            long max = 1000 / Math.max(1, Math.round(1.0f / f));
                            long j8 = max - (j2 % max);
                            if (j8 < max / 5) {
                                j8 += max;
                            }
                            if (f != 1.0f) {
                                j8 = ((float) j8) / f;
                            }
                            j7 = j8;
                        } else {
                            j7 = 200;
                        }
                    }
                }
                postDelayed(this.f21955U, j7);
            }
        }
    }

    /* renamed from: l */
    private void m48249l() {
        View view;
        View view2;
        boolean q = m48239q();
        if (!q && (view2 = this.f21960e) != null) {
            view2.requestFocus();
        } else if (q && (view = this.f21961f) != null) {
            view.requestFocus();
        }
    }

    /* renamed from: a */
    private void m48271a(boolean z, View view) {
        if (view != null) {
            view.setEnabled(z);
            view.setAlpha(z ? 1.0f : 0.3f);
            view.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m48247m() {
        AbstractC5959af F = this.f21937C.mo47433F();
        if (!F.m51031a()) {
            F.m51028a(this.f21937C.mo47406p(), this.f21972v);
            int r = this.f21937C.mo47404r();
            if (r == -1 || (this.f21937C.mo47402t() > f21929a && (!this.f21972v.f17306e || this.f21972v.f17305d))) {
                m48278a(0L);
            } else {
                m48279a(r, C6011c.f17743b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m48245n() {
        AbstractC5959af F = this.f21937C.mo47433F();
        if (!F.m51031a()) {
            int p = this.f21937C.mo47406p();
            int q = this.f21937C.mo47405q();
            if (q != -1) {
                m48279a(q, C6011c.f17743b);
            } else if (F.m51027a(p, this.f21972v, false).f17306e) {
                m48279a(p, C6011c.f17743b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m48243o() {
        if (this.f21945K > 0) {
            m48278a(Math.max(this.f21937C.mo47402t() - this.f21945K, 0L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m48241p() {
        if (this.f21946L > 0) {
            long s = this.f21937C.mo47403s();
            long t = this.f21937C.mo47402t() + this.f21946L;
            if (s != C6011c.f17743b) {
                t = Math.min(t, s);
            }
            m48278a(t);
        }
    }

    /* renamed from: a */
    private void m48278a(long j) {
        m48279a(this.f21937C.mo47406p(), j);
    }

    /* renamed from: a */
    private void m48279a(int i, long j) {
        if (!this.f21938D.mo50618a(this.f21937C, i, j)) {
            m48251k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m48269b(long j) {
        int i;
        AbstractC5959af F = this.f21937C.mo47433F();
        if (this.f21943I && !F.m51031a()) {
            int b = F.mo48984b();
            i = 0;
            while (true) {
                long c = F.m51028a(i, this.f21972v).m51003c();
                if (j < c) {
                    break;
                } else if (i == b - 1) {
                    j = c;
                    break;
                } else {
                    j -= c;
                    i++;
                }
            }
        } else {
            i = this.f21937C.mo47406p();
        }
        m48279a(i, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f21941G = true;
        long j = this.f21950P;
        if (j != C6011c.f17743b) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                m48270b();
            } else {
                postDelayed(this.f21956V, uptimeMillis);
            }
        } else if (m48267c()) {
            m48265d();
        }
        m48263e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f21941G = false;
        removeCallbacks(this.f21955U);
        removeCallbacks(this.f21956V);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m48276a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: a */
    public boolean m48276a(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.f21937C == null || !m48280a(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 90) {
                m48241p();
            } else if (keyCode == 89) {
                m48243o();
            } else if (keyEvent.getRepeatCount() == 0) {
                if (keyCode == 85) {
                    AbstractC6039d dVar = this.f21938D;
                    AbstractC6873x xVar = this.f21937C;
                    dVar.mo50617a(xVar, !xVar.mo47416f());
                } else if (keyCode == 87) {
                    m48245n();
                } else if (keyCode == 88) {
                    m48247m();
                } else if (keyCode == 126) {
                    this.f21938D.mo50617a(this.f21937C, true);
                } else if (keyCode == 127) {
                    this.f21938D.mo50617a(this.f21937C, false);
                }
            }
        }
        return true;
    }

    /* renamed from: q */
    private boolean m48239q() {
        AbstractC6873x xVar = this.f21937C;
        return (xVar == null || xVar.mo47418d() == 4 || this.f21937C.mo47418d() == 1 || !this.f21937C.mo47416f()) ? false : true;
    }

    /* renamed from: a */
    private static boolean m48275a(AbstractC5959af afVar, AbstractC5959af.C5962b bVar) {
        if (afVar.mo48984b() > 100) {
            return false;
        }
        int b = afVar.mo48984b();
        for (int i = 0; i < b; i++) {
            if (afVar.m51028a(i, bVar).f17310i == C6011c.f17743b) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$a */
    /* loaded from: classes4.dex */
    private final class View$OnClickListenerC6705a extends AbstractC6873x.AbstractC6874a implements View.OnClickListener, AbstractC6731g.AbstractC6732a {
        private View$OnClickListenerC6705a() {
        }

        @Override // com.google.android.exoplayer2.p217ui.AbstractC6731g.AbstractC6732a
        /* renamed from: a */
        public void mo48094a(AbstractC6731g gVar, long j) {
            PlayerControlView playerControlView = PlayerControlView.this;
            playerControlView.removeCallbacks(playerControlView.f21956V);
            PlayerControlView.this.f21944J = true;
        }

        @Override // com.google.android.exoplayer2.p217ui.AbstractC6731g.AbstractC6732a
        /* renamed from: b */
        public void mo48092b(AbstractC6731g gVar, long j) {
            if (PlayerControlView.this.f21967q != null) {
                PlayerControlView.this.f21967q.setText(C6812ad.m47773a(PlayerControlView.this.f21969s, PlayerControlView.this.f21970t, j));
            }
        }

        @Override // com.google.android.exoplayer2.p217ui.AbstractC6731g.AbstractC6732a
        /* renamed from: a */
        public void mo48093a(AbstractC6731g gVar, long j, boolean z) {
            PlayerControlView.this.f21944J = false;
            if (!z && PlayerControlView.this.f21937C != null) {
                PlayerControlView.this.m48269b(j);
            }
            PlayerControlView.this.m48265d();
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6874a, com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onPlayerStateChanged(boolean z, int i) {
            PlayerControlView.this.m48261f();
            PlayerControlView.this.m48251k();
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6874a, com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onRepeatModeChanged(int i) {
            PlayerControlView.this.m48257h();
            PlayerControlView.this.m48259g();
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6874a, com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onShuffleModeEnabledChanged(boolean z) {
            PlayerControlView.this.m48255i();
            PlayerControlView.this.m48259g();
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6874a, com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onPositionDiscontinuity(int i) {
            PlayerControlView.this.m48259g();
            PlayerControlView.this.m48251k();
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6874a, com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onTimelineChanged(AbstractC5959af afVar, @AbstractC0209ag Object obj, int i) {
            PlayerControlView.this.m48259g();
            PlayerControlView.this.m48253j();
            PlayerControlView.this.m48251k();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PlayerControlView.this.f21937C != null) {
                if (PlayerControlView.this.f21959d == view) {
                    PlayerControlView.this.m48245n();
                } else if (PlayerControlView.this.f21958c == view) {
                    PlayerControlView.this.m48247m();
                } else if (PlayerControlView.this.f21962l == view) {
                    PlayerControlView.this.m48241p();
                } else if (PlayerControlView.this.f21963m == view) {
                    PlayerControlView.this.m48243o();
                } else if (PlayerControlView.this.f21960e == view) {
                    if (PlayerControlView.this.f21937C.mo47418d() == 1) {
                        if (PlayerControlView.this.f21940F != null) {
                            PlayerControlView.this.f21940F.m47439a();
                        }
                    } else if (PlayerControlView.this.f21937C.mo47418d() == 4) {
                        PlayerControlView.this.f21938D.mo50618a(PlayerControlView.this.f21937C, PlayerControlView.this.f21937C.mo47406p(), C6011c.f17743b);
                    }
                    PlayerControlView.this.f21938D.mo50617a(PlayerControlView.this.f21937C, true);
                } else if (PlayerControlView.this.f21961f == view) {
                    PlayerControlView.this.f21938D.mo50617a(PlayerControlView.this.f21937C, false);
                } else if (PlayerControlView.this.f21964n == view) {
                    PlayerControlView.this.f21938D.mo50619a(PlayerControlView.this.f21937C, C6839u.m47556a(PlayerControlView.this.f21937C.mo47415g(), PlayerControlView.this.f21948N));
                } else if (PlayerControlView.this.f21965o == view) {
                    PlayerControlView.this.f21938D.mo50616b(PlayerControlView.this.f21937C, true ^ PlayerControlView.this.f21937C.mo47414h());
                }
            }
            PlayerControlView.this.m48265d();
        }
    }
}
