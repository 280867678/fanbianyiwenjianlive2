package com.google.android.exoplayer2.p200ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.DefaultControlDispatcher;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.PlaybackPreparer;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.p200ui.TimeBar;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.RepeatModeUtil;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Locale;
import kotlinx.coroutines.scheduling.C7427n;

/* renamed from: com.google.android.exoplayer2.ui.PlayerControlView */
/* loaded from: classes.dex */
public class PlayerControlView extends FrameLayout {

    /* renamed from: a */
    private static final long f19806a = 3000;

    /* renamed from: g */
    public static final int f19807g = 15000;

    /* renamed from: h */
    public static final int f19808h = 5000;

    /* renamed from: i */
    public static final int f19809i = 5000;

    /* renamed from: j */
    public static final int f19810j = 0;

    /* renamed from: k */
    public static final int f19811k = 100;

    /* renamed from: A */
    private final String f19812A;

    /* renamed from: B */
    private final String f19813B;

    /* renamed from: C */
    private Player f19814C;

    /* renamed from: D */
    private ControlDispatcher f19815D;

    /* renamed from: E */
    private AbstractC2813b f19816E;
    @Nullable

    /* renamed from: F */
    private PlaybackPreparer f19817F;

    /* renamed from: G */
    private boolean f19818G;

    /* renamed from: H */
    private boolean f19819H;

    /* renamed from: I */
    private boolean f19820I;

    /* renamed from: J */
    private boolean f19821J;

    /* renamed from: K */
    private int f19822K;

    /* renamed from: L */
    private int f19823L;

    /* renamed from: M */
    private int f19824M;

    /* renamed from: N */
    private int f19825N;

    /* renamed from: O */
    private boolean f19826O;

    /* renamed from: P */
    private long f19827P;

    /* renamed from: Q */
    private long[] f19828Q;

    /* renamed from: R */
    private boolean[] f19829R;

    /* renamed from: S */
    private long[] f19830S;

    /* renamed from: T */
    private boolean[] f19831T;

    /* renamed from: U */
    private final Runnable f19832U;

    /* renamed from: V */
    private final Runnable f19833V;

    /* renamed from: b */
    private final View$OnClickListenerC2812a f19834b;

    /* renamed from: c */
    private final View f19835c;

    /* renamed from: d */
    private final View f19836d;

    /* renamed from: e */
    private final View f19837e;

    /* renamed from: f */
    private final View f19838f;

    /* renamed from: l */
    private final View f19839l;

    /* renamed from: m */
    private final View f19840m;

    /* renamed from: n */
    private final ImageView f19841n;

    /* renamed from: o */
    private final View f19842o;

    /* renamed from: p */
    private final TextView f19843p;

    /* renamed from: q */
    private final TextView f19844q;

    /* renamed from: r */
    private final TimeBar f19845r;

    /* renamed from: s */
    private final StringBuilder f19846s;

    /* renamed from: t */
    private final Formatter f19847t;

    /* renamed from: u */
    private final Timeline.C2441a f19848u;

    /* renamed from: v */
    private final Timeline.C2442b f19849v;

    /* renamed from: w */
    private final Drawable f19850w;

    /* renamed from: x */
    private final Drawable f19851x;

    /* renamed from: y */
    private final Drawable f19852y;

    /* renamed from: z */
    private final String f19853z;

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$b */
    /* loaded from: classes.dex */
    public interface AbstractC2813b {
        /* renamed from: a */
        void m23394a(int i);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    private static boolean m23447a(int i) {
        return i == 90 || i == 89 || i == 85 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    static {
        ExoPlayerLibraryInfo.m25207a("goog.exo.ui");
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
        this.f19832U = new Runnable() { // from class: com.google.android.exoplayer2.ui.PlayerControlView.1
            @Override // java.lang.Runnable
            public void run() {
                PlayerControlView.this.m23417k();
            }
        };
        this.f19833V = new Runnable() { // from class: com.google.android.exoplayer2.ui.PlayerControlView.2
            @Override // java.lang.Runnable
            public void run() {
                PlayerControlView.this.m23436b();
            }
        };
        int i2 = C2824R.C2827layout.exo_player_control_view;
        this.f19822K = 5000;
        this.f19823L = 15000;
        this.f19824M = 5000;
        this.f19825N = 0;
        this.f19827P = C2423C.f15137b;
        this.f19826O = false;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C2824R.styleable.PlayerControlView, 0, 0);
            try {
                this.f19822K = obtainStyledAttributes.getInt(C2824R.styleable.PlayerControlView_rewind_increment, this.f19822K);
                this.f19823L = obtainStyledAttributes.getInt(C2824R.styleable.PlayerControlView_fastforward_increment, this.f19823L);
                this.f19824M = obtainStyledAttributes.getInt(C2824R.styleable.PlayerControlView_show_timeout, this.f19824M);
                i2 = obtainStyledAttributes.getResourceId(C2824R.styleable.PlayerControlView_controller_layout_id, i2);
                this.f19825N = m23444a(obtainStyledAttributes, this.f19825N);
                this.f19826O = obtainStyledAttributes.getBoolean(C2824R.styleable.PlayerControlView_show_shuffle_button, this.f19826O);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f19848u = new Timeline.C2441a();
        this.f19849v = new Timeline.C2442b();
        this.f19846s = new StringBuilder();
        this.f19847t = new Formatter(this.f19846s, Locale.getDefault());
        this.f19828Q = new long[0];
        this.f19829R = new boolean[0];
        this.f19830S = new long[0];
        this.f19831T = new boolean[0];
        this.f19834b = new View$OnClickListenerC2812a();
        this.f19815D = new DefaultControlDispatcher();
        LayoutInflater.from(context).inflate(i2, this);
        setDescendantFocusability(262144);
        this.f19843p = (TextView) findViewById(C2824R.C2826id.exo_duration);
        this.f19844q = (TextView) findViewById(C2824R.C2826id.exo_position);
        this.f19845r = (TimeBar) findViewById(C2824R.C2826id.exo_progress);
        TimeBar fVar = this.f19845r;
        if (fVar != null) {
            fVar.mo23255a(this.f19834b);
        }
        this.f19837e = findViewById(C2824R.C2826id.exo_play);
        View view = this.f19837e;
        if (view != null) {
            view.setOnClickListener(this.f19834b);
        }
        this.f19838f = findViewById(C2824R.C2826id.exo_pause);
        View view2 = this.f19838f;
        if (view2 != null) {
            view2.setOnClickListener(this.f19834b);
        }
        this.f19835c = findViewById(C2824R.C2826id.exo_prev);
        View view3 = this.f19835c;
        if (view3 != null) {
            view3.setOnClickListener(this.f19834b);
        }
        this.f19836d = findViewById(C2824R.C2826id.exo_next);
        View view4 = this.f19836d;
        if (view4 != null) {
            view4.setOnClickListener(this.f19834b);
        }
        this.f19840m = findViewById(C2824R.C2826id.exo_rew);
        View view5 = this.f19840m;
        if (view5 != null) {
            view5.setOnClickListener(this.f19834b);
        }
        this.f19839l = findViewById(C2824R.C2826id.exo_ffwd);
        View view6 = this.f19839l;
        if (view6 != null) {
            view6.setOnClickListener(this.f19834b);
        }
        this.f19841n = (ImageView) findViewById(C2824R.C2826id.exo_repeat_toggle);
        ImageView imageView = this.f19841n;
        if (imageView != null) {
            imageView.setOnClickListener(this.f19834b);
        }
        this.f19842o = findViewById(C2824R.C2826id.exo_shuffle);
        View view7 = this.f19842o;
        if (view7 != null) {
            view7.setOnClickListener(this.f19834b);
        }
        Resources resources = context.getResources();
        this.f19850w = resources.getDrawable(C2824R.C2825drawable.exo_controls_repeat_off);
        this.f19851x = resources.getDrawable(C2824R.C2825drawable.exo_controls_repeat_one);
        this.f19852y = resources.getDrawable(C2824R.C2825drawable.exo_controls_repeat_all);
        this.f19853z = resources.getString(C2824R.string.exo_controls_repeat_off_description);
        this.f19812A = resources.getString(C2824R.string.exo_controls_repeat_one_description);
        this.f19813B = resources.getString(C2824R.string.exo_controls_repeat_all_description);
    }

    /* renamed from: a */
    private static int m23444a(TypedArray typedArray, int i) {
        return typedArray.getInt(C2824R.styleable.PlayerControlView_repeat_toggle_modes, i);
    }

    public Player getPlayer() {
        return this.f19814C;
    }

    public void setPlayer(Player player) {
        Player player2 = this.f19814C;
        if (player2 != player) {
            if (player2 != null) {
                player2.mo25314b(this.f19834b);
            }
            this.f19814C = player;
            if (player != null) {
                player.mo25328a(this.f19834b);
            }
            m23429e();
        }
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.f19819H = z;
        m23419j();
    }

    /* renamed from: a */
    public void m23437a(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        boolean z = false;
        if (jArr == null) {
            this.f19830S = new long[0];
            this.f19831T = new boolean[0];
        } else {
            if (jArr.length == zArr.length) {
                z = true;
            }
            Assertions.m22987a(z);
            this.f19830S = jArr;
            this.f19831T = zArr;
        }
        m23417k();
    }

    public void setVisibilityListener(AbstractC2813b bVar) {
        this.f19816E = bVar;
    }

    public void setPlaybackPreparer(@Nullable PlaybackPreparer vVar) {
        this.f19817F = vVar;
    }

    public void setControlDispatcher(@Nullable ControlDispatcher dVar) {
        if (dVar == null) {
            dVar = new DefaultControlDispatcher();
        }
        this.f19815D = dVar;
    }

    public void setRewindIncrementMs(int i) {
        this.f19822K = i;
        m23425g();
    }

    public void setFastForwardIncrementMs(int i) {
        this.f19823L = i;
        m23425g();
    }

    public int getShowTimeoutMs() {
        return this.f19824M;
    }

    public void setShowTimeoutMs(int i) {
        this.f19824M = i;
        if (m23433c()) {
            m23431d();
        }
    }

    public int getRepeatToggleModes() {
        return this.f19825N;
    }

    public void setRepeatToggleModes(int i) {
        this.f19825N = i;
        Player player = this.f19814C;
        if (player != null) {
            int g = player.mo25305g();
            if (i == 0 && g != 0) {
                this.f19815D.mo25839a(this.f19814C, 0);
            } else if (i == 1 && g == 2) {
                this.f19815D.mo25839a(this.f19814C, 1);
            } else if (i == 2 && g == 1) {
                this.f19815D.mo25839a(this.f19814C, 2);
            }
        }
    }

    public boolean getShowShuffleButton() {
        return this.f19826O;
    }

    public void setShowShuffleButton(boolean z) {
        this.f19826O = z;
        m23421i();
    }

    /* renamed from: a */
    public void m23448a() {
        if (!m23433c()) {
            setVisibility(0);
            AbstractC2813b bVar = this.f19816E;
            if (bVar != null) {
                bVar.m23394a(getVisibility());
            }
            m23429e();
            m23415l();
        }
        m23431d();
    }

    /* renamed from: b */
    public void m23436b() {
        if (m23433c()) {
            setVisibility(8);
            AbstractC2813b bVar = this.f19816E;
            if (bVar != null) {
                bVar.m23394a(getVisibility());
            }
            removeCallbacks(this.f19832U);
            removeCallbacks(this.f19833V);
            this.f19827P = C2423C.f15137b;
        }
    }

    /* renamed from: c */
    public boolean m23433c() {
        return getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m23431d() {
        removeCallbacks(this.f19833V);
        if (this.f19824M > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i = this.f19824M;
            this.f19827P = uptimeMillis + i;
            if (this.f19818G) {
                postDelayed(this.f19833V, i);
                return;
            }
            return;
        }
        this.f19827P = C2423C.f15137b;
    }

    /* renamed from: e */
    private void m23429e() {
        m23427f();
        m23425g();
        m23423h();
        m23421i();
        m23417k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m23427f() {
        boolean z;
        if (m23433c() && this.f19818G) {
            boolean q = m23405q();
            View view = this.f19837e;
            int i = 8;
            boolean z2 = true;
            if (view != null) {
                z = (q && view.isFocused()) | false;
                this.f19837e.setVisibility(q ? 8 : 0);
            } else {
                z = false;
            }
            View view2 = this.f19838f;
            if (view2 != null) {
                if (q || !view2.isFocused()) {
                    z2 = false;
                }
                z |= z2;
                View view3 = this.f19838f;
                if (q) {
                    i = 0;
                }
                view3.setVisibility(i);
            }
            if (z) {
                m23415l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m23425g() {
        boolean z;
        boolean z2;
        boolean z3;
        if (m23433c() && this.f19818G) {
            Player player = this.f19814C;
            Timeline F = player != null ? player.mo25336F() : null;
            boolean z4 = true;
            if (!(F != null && !F.m26250a()) || this.f19814C.mo25287y()) {
                z3 = false;
                z2 = false;
                z = false;
            } else {
                F.m26247a(this.f19814C.mo25296p(), this.f19849v);
                z3 = this.f19849v.f15322d;
                z = z3 || !this.f19849v.f15323e || this.f19814C.mo25294r() != -1;
                z2 = this.f19849v.f15323e || this.f19814C.mo25295q() != -1;
            }
            m23438a(z, this.f19835c);
            m23438a(z2, this.f19836d);
            m23438a(this.f19823L > 0 && z3, this.f19839l);
            if (this.f19822K <= 0 || !z3) {
                z4 = false;
            }
            m23438a(z4, this.f19840m);
            TimeBar fVar = this.f19845r;
            if (fVar != null) {
                fVar.setEnabled(z3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m23423h() {
        ImageView imageView;
        if (m23433c() && this.f19818G && (imageView = this.f19841n) != null) {
            if (this.f19825N == 0) {
                imageView.setVisibility(8);
            } else if (this.f19814C == null) {
                m23438a(false, (View) imageView);
            } else {
                m23438a(true, (View) imageView);
                switch (this.f19814C.mo25305g()) {
                    case 0:
                        this.f19841n.setImageDrawable(this.f19850w);
                        this.f19841n.setContentDescription(this.f19853z);
                        break;
                    case 1:
                        this.f19841n.setImageDrawable(this.f19851x);
                        this.f19841n.setContentDescription(this.f19812A);
                        break;
                    case 2:
                        this.f19841n.setImageDrawable(this.f19852y);
                        this.f19841n.setContentDescription(this.f19813B);
                        break;
                }
                this.f19841n.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m23421i() {
        View view;
        if (m23433c() && this.f19818G && (view = this.f19842o) != null) {
            if (!this.f19826O) {
                view.setVisibility(8);
                return;
            }
            Player player = this.f19814C;
            if (player == null) {
                m23438a(false, view);
                return;
            }
            view.setAlpha(player.mo25304h() ? 1.0f : 0.3f);
            this.f19842o.setEnabled(true);
            this.f19842o.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m23419j() {
        Player player = this.f19814C;
        if (player != null) {
            this.f19820I = this.f19819H && m23442a(player.mo25336F(), this.f19849v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m23417k() {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        long j5;
        long j6;
        if (m23433c() && this.f19818G) {
            Player player = this.f19814C;
            boolean z = true;
            if (player != null) {
                Timeline F = player.mo25336F();
                if (!F.m26250a()) {
                    int p = this.f19814C.mo25296p();
                    int i2 = this.f19820I ? 0 : p;
                    int b = this.f19820I ? F.mo24144b() - 1 : p;
                    j5 = 0;
                    i = 0;
                    j4 = 0;
                    while (true) {
                        if (i2 > b) {
                            break;
                        }
                        if (i2 == p) {
                            j4 = j5;
                        }
                        F.m26247a(i2, this.f19849v);
                        if (this.f19849v.f15327i == C2423C.f15137b) {
                            Assertions.m22985b(this.f19820I ^ z);
                            break;
                        }
                        int i3 = this.f19849v.f15324f;
                        while (i3 <= this.f19849v.f15325g) {
                            F.m26249a(i3, this.f19848u);
                            int e = this.f19848u.m26227e();
                            int i4 = i;
                            for (int i5 = 0; i5 < e; i5++) {
                                long a = this.f19848u.m26241a(i5);
                                if (a != Long.MIN_VALUE) {
                                    j6 = a;
                                } else if (this.f19848u.f15316d == C2423C.f15137b) {
                                    p = p;
                                } else {
                                    j6 = this.f19848u.f15316d;
                                }
                                long d = j6 + this.f19848u.m26229d();
                                if (d >= 0) {
                                    p = p;
                                    if (d <= this.f19849v.f15327i) {
                                        long[] jArr = this.f19828Q;
                                        if (i4 == jArr.length) {
                                            int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                            this.f19828Q = Arrays.copyOf(this.f19828Q, length);
                                            this.f19829R = Arrays.copyOf(this.f19829R, length);
                                        }
                                        this.f19828Q[i4] = C2423C.m26391a(d + j5);
                                        this.f19829R[i4] = this.f19848u.m26231c(i5);
                                        i4++;
                                    }
                                } else {
                                    p = p;
                                }
                            }
                            i3++;
                            i = i4;
                        }
                        j5 += this.f19849v.f15327i;
                        i2++;
                        z = true;
                    }
                } else {
                    j5 = 0;
                    j4 = 0;
                    i = 0;
                }
                j3 = C2423C.m26391a(j5);
                long a2 = C2423C.m26391a(j4);
                if (this.f19814C.mo25287y()) {
                    j2 = a2 + this.f19814C.mo25340B();
                    j = j2;
                } else {
                    j2 = this.f19814C.mo25292t() + a2;
                    j = a2 + this.f19814C.mo25291u();
                }
                if (this.f19845r != null) {
                    int length2 = this.f19830S.length;
                    int i6 = i + length2;
                    long[] jArr2 = this.f19828Q;
                    if (i6 > jArr2.length) {
                        this.f19828Q = Arrays.copyOf(jArr2, i6);
                        this.f19829R = Arrays.copyOf(this.f19829R, i6);
                    }
                    System.arraycopy(this.f19830S, 0, this.f19828Q, i, length2);
                    System.arraycopy(this.f19831T, 0, this.f19829R, i, length2);
                    this.f19845r.mo23254a(this.f19828Q, this.f19829R, i6);
                }
            } else {
                j3 = 0;
                j2 = 0;
                j = 0;
            }
            TextView textView = this.f19843p;
            if (textView != null) {
                textView.setText(C2855ab.m22950a(this.f19846s, this.f19847t, j3));
            }
            TextView textView2 = this.f19844q;
            if (textView2 != null && !this.f19821J) {
                textView2.setText(C2855ab.m22950a(this.f19846s, this.f19847t, j2));
            }
            TimeBar fVar = this.f19845r;
            if (fVar != null) {
                fVar.setPosition(j2);
                this.f19845r.setBufferedPosition(j);
                this.f19845r.setDuration(j3);
            }
            removeCallbacks(this.f19832U);
            Player player2 = this.f19814C;
            int d2 = player2 == null ? 1 : player2.mo25308d();
            if (!(d2 == 1 || d2 == 4)) {
                long j7 = 1000;
                if (this.f19814C.mo25306f() && d2 == 3) {
                    float f = this.f19814C.mo25301k().f19731b;
                    if (f > 0.1f) {
                        if (f <= 5.0f) {
                            long max = 1000 / Math.max(1, Math.round(1.0f / f));
                            j7 = max - (j2 % max);
                            if (j7 < max / 5) {
                                j7 += max;
                            }
                            if (f != 1.0f) {
                                j7 = ((float) j7) / f;
                            }
                        } else {
                            j7 = 200;
                        }
                    }
                }
                postDelayed(this.f19832U, j7);
            }
        }
    }

    /* renamed from: l */
    private void m23415l() {
        View view;
        View view2;
        boolean q = m23405q();
        if (!q && (view2 = this.f19837e) != null) {
            view2.requestFocus();
        } else if (q && (view = this.f19838f) != null) {
            view.requestFocus();
        }
    }

    /* renamed from: a */
    private void m23438a(boolean z, View view) {
        if (view != null) {
            view.setEnabled(z);
            view.setAlpha(z ? 1.0f : 0.3f);
            view.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m23413m() {
        Timeline F = this.f19814C.mo25336F();
        if (!F.m26250a()) {
            F.m26247a(this.f19814C.mo25296p(), this.f19849v);
            int r = this.f19814C.mo25294r();
            if (r == -1 || (this.f19814C.mo25292t() > f19806a && (!this.f19849v.f15323e || this.f19849v.f15322d))) {
                m23445a(0L);
            } else {
                m23446a(r, C2423C.f15137b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m23411n() {
        Timeline F = this.f19814C.mo25336F();
        if (!F.m26250a()) {
            int p = this.f19814C.mo25296p();
            int q = this.f19814C.mo25295q();
            if (q != -1) {
                m23446a(q, C2423C.f15137b);
            } else if (F.m26246a(p, this.f19849v, false).f15323e) {
                m23446a(p, C2423C.f15137b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m23409o() {
        if (this.f19822K > 0) {
            m23445a(Math.max(this.f19814C.mo25292t() - this.f19822K, 0L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m23407p() {
        if (this.f19823L > 0) {
            long s = this.f19814C.mo25293s();
            long t = this.f19814C.mo25292t() + this.f19823L;
            if (s != C2423C.f15137b) {
                t = Math.min(t, s);
            }
            m23445a(t);
        }
    }

    /* renamed from: a */
    private void m23445a(long j) {
        m23446a(this.f19814C.mo25296p(), j);
    }

    /* renamed from: a */
    private void m23446a(int i, long j) {
        if (!this.f19815D.mo25838a(this.f19814C, i, j)) {
            m23417k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m23435b(long j) {
        int i;
        Timeline F = this.f19814C.mo25336F();
        if (this.f19820I && !F.m26250a()) {
            int b = F.mo24144b();
            i = 0;
            while (true) {
                long c = F.m26247a(i, this.f19849v).m26222c();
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
            i = this.f19814C.mo25296p();
        }
        m23446a(i, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f19818G = true;
        long j = this.f19827P;
        if (j != C2423C.f15137b) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                m23436b();
            } else {
                postDelayed(this.f19833V, uptimeMillis);
            }
        } else if (m23433c()) {
            m23431d();
        }
        m23429e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f19818G = false;
        removeCallbacks(this.f19832U);
        removeCallbacks(this.f19833V);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m23443a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: a */
    public boolean m23443a(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.f19814C == null || !m23447a(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode != 90) {
                if (keyCode != 89) {
                    if (keyEvent.getRepeatCount() == 0) {
                        switch (keyCode) {
                            case 85:
                                ControlDispatcher dVar = this.f19815D;
                                Player player = this.f19814C;
                                dVar.mo25837a(player, !player.mo25306f());
                                break;
                            case 87:
                                m23411n();
                                break;
                            case 88:
                                m23413m();
                                break;
                            case 126:
                                this.f19815D.mo25837a(this.f19814C, true);
                                break;
                            case C7427n.f36217c /* 127 */:
                                this.f19815D.mo25837a(this.f19814C, false);
                                break;
                        }
                    }
                } else {
                    m23409o();
                }
            } else {
                m23407p();
            }
        }
        return true;
    }

    /* renamed from: q */
    private boolean m23405q() {
        Player player = this.f19814C;
        return (player == null || player.mo25308d() == 4 || this.f19814C.mo25308d() == 1 || !this.f19814C.mo25306f()) ? false : true;
    }

    /* renamed from: a */
    private static boolean m23442a(Timeline acVar, Timeline.C2442b bVar) {
        if (acVar.mo24144b() > 100) {
            return false;
        }
        int b = acVar.mo24144b();
        for (int i = 0; i < b; i++) {
            if (acVar.m26247a(i, bVar).f15327i == C2423C.f15137b) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$a */
    /* loaded from: classes.dex */
    private final class View$OnClickListenerC2812a extends Player.AbstractC2425a implements View.OnClickListener, TimeBar.AbstractC2831a {
        private View$OnClickListenerC2812a() {
        }

        @Override // com.google.android.exoplayer2.p200ui.TimeBar.AbstractC2831a
        /* renamed from: a */
        public void mo23252a(TimeBar fVar, long j) {
            PlayerControlView playerControlView = PlayerControlView.this;
            playerControlView.removeCallbacks(playerControlView.f19833V);
            PlayerControlView.this.f19821J = true;
        }

        @Override // com.google.android.exoplayer2.p200ui.TimeBar.AbstractC2831a
        /* renamed from: b */
        public void mo23250b(TimeBar fVar, long j) {
            if (PlayerControlView.this.f19844q != null) {
                PlayerControlView.this.f19844q.setText(C2855ab.m22950a(PlayerControlView.this.f19846s, PlayerControlView.this.f19847t, j));
            }
        }

        @Override // com.google.android.exoplayer2.p200ui.TimeBar.AbstractC2831a
        /* renamed from: a */
        public void mo23251a(TimeBar fVar, long j, boolean z) {
            PlayerControlView.this.f19821J = false;
            if (!z && PlayerControlView.this.f19814C != null) {
                PlayerControlView.this.m23435b(j);
            }
            PlayerControlView.this.m23431d();
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2425a, com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: a */
        public void mo324a(boolean z, int i) {
            PlayerControlView.this.m23427f();
            PlayerControlView.this.m23417k();
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2425a, com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: c_ */
        public void mo311c_(int i) {
            PlayerControlView.this.m23423h();
            PlayerControlView.this.m23425g();
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2425a, com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: b */
        public void mo315b(boolean z) {
            PlayerControlView.this.m23421i();
            PlayerControlView.this.m23425g();
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2425a, com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: b */
        public void mo323b(int i) {
            PlayerControlView.this.m23425g();
            PlayerControlView.this.m23417k();
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2425a, com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: a */
        public void mo330a(Timeline acVar, @Nullable Object obj, int i) {
            PlayerControlView.this.m23425g();
            PlayerControlView.this.m23419j();
            PlayerControlView.this.m23417k();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PlayerControlView.this.f19814C != null) {
                if (PlayerControlView.this.f19836d == view) {
                    PlayerControlView.this.m23411n();
                } else if (PlayerControlView.this.f19835c == view) {
                    PlayerControlView.this.m23413m();
                } else if (PlayerControlView.this.f19839l == view) {
                    PlayerControlView.this.m23407p();
                } else if (PlayerControlView.this.f19840m == view) {
                    PlayerControlView.this.m23409o();
                } else if (PlayerControlView.this.f19837e == view) {
                    if (PlayerControlView.this.f19814C.mo25308d() == 1) {
                        if (PlayerControlView.this.f19817F != null) {
                            PlayerControlView.this.f19817F.m22693a();
                        }
                    } else if (PlayerControlView.this.f19814C.mo25308d() == 4) {
                        PlayerControlView.this.f19815D.mo25838a(PlayerControlView.this.f19814C, PlayerControlView.this.f19814C.mo25296p(), C2423C.f15137b);
                    }
                    PlayerControlView.this.f19815D.mo25837a(PlayerControlView.this.f19814C, true);
                } else if (PlayerControlView.this.f19838f == view) {
                    PlayerControlView.this.f19815D.mo25837a(PlayerControlView.this.f19814C, false);
                } else if (PlayerControlView.this.f19841n == view) {
                    PlayerControlView.this.f19815D.mo25839a(PlayerControlView.this.f19814C, RepeatModeUtil.m22995a(PlayerControlView.this.f19814C.mo25305g(), PlayerControlView.this.f19825N));
                } else if (PlayerControlView.this.f19842o == view) {
                    PlayerControlView.this.f19815D.mo25836b(PlayerControlView.this.f19814C, true ^ PlayerControlView.this.f19814C.mo25304h());
                }
            }
            PlayerControlView.this.m23431d();
        }
    }
}
