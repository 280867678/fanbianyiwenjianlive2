package com.google.android.exoplayer2.p180ui;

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
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.DefaultControlDispatcher;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.PlaybackPreparer;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.p180ui.TimeBar;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.RepeatModeUtil;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Locale;
import kotlinx.coroutines.scheduling.C6359n;

/* renamed from: com.google.android.exoplayer2.ui.PlayerControlView */
/* loaded from: classes.dex */
public class PlayerControlView extends FrameLayout {

    /* renamed from: a */
    private static final long f17780a = 3000;

    /* renamed from: g */
    public static final int f17781g = 15000;

    /* renamed from: h */
    public static final int f17782h = 5000;

    /* renamed from: i */
    public static final int f17783i = 5000;

    /* renamed from: j */
    public static final int f17784j = 0;

    /* renamed from: k */
    public static final int f17785k = 100;

    /* renamed from: A */
    private final String f17786A;

    /* renamed from: B */
    private final String f17787B;

    /* renamed from: C */
    private Player f17788C;

    /* renamed from: D */
    private ControlDispatcher f17789D;

    /* renamed from: E */
    private AbstractC2451b f17790E;
    @Nullable

    /* renamed from: F */
    private PlaybackPreparer f17791F;

    /* renamed from: G */
    private boolean f17792G;

    /* renamed from: H */
    private boolean f17793H;

    /* renamed from: I */
    private boolean f17794I;

    /* renamed from: J */
    private boolean f17795J;

    /* renamed from: K */
    private int f17796K;

    /* renamed from: L */
    private int f17797L;

    /* renamed from: M */
    private int f17798M;

    /* renamed from: N */
    private int f17799N;

    /* renamed from: O */
    private boolean f17800O;

    /* renamed from: P */
    private long f17801P;

    /* renamed from: Q */
    private long[] f17802Q;

    /* renamed from: R */
    private boolean[] f17803R;

    /* renamed from: S */
    private long[] f17804S;

    /* renamed from: T */
    private boolean[] f17805T;

    /* renamed from: U */
    private final Runnable f17806U;

    /* renamed from: V */
    private final Runnable f17807V;

    /* renamed from: b */
    private final View$OnClickListenerC2450a f17808b;

    /* renamed from: c */
    private final View f17809c;

    /* renamed from: d */
    private final View f17810d;

    /* renamed from: e */
    private final View f17811e;

    /* renamed from: f */
    private final View f17812f;

    /* renamed from: l */
    private final View f17813l;

    /* renamed from: m */
    private final View f17814m;

    /* renamed from: n */
    private final ImageView f17815n;

    /* renamed from: o */
    private final View f17816o;

    /* renamed from: p */
    private final TextView f17817p;

    /* renamed from: q */
    private final TextView f17818q;

    /* renamed from: r */
    private final TimeBar f17819r;

    /* renamed from: s */
    private final StringBuilder f17820s;

    /* renamed from: t */
    private final Formatter f17821t;

    /* renamed from: u */
    private final Timeline.C2079a f17822u;

    /* renamed from: v */
    private final Timeline.C2080b f17823v;

    /* renamed from: w */
    private final Drawable f17824w;

    /* renamed from: x */
    private final Drawable f17825x;

    /* renamed from: y */
    private final Drawable f17826y;

    /* renamed from: z */
    private final String f17827z;

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$b */
    /* loaded from: classes.dex */
    public interface AbstractC2451b {
        /* renamed from: a */
        void m20809a(int i);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    private static boolean m20862a(int i) {
        return i == 90 || i == 89 || i == 85 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    static {
        ExoPlayerLibraryInfo.m22622a("goog.exo.ui");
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
        this.f17806U = new Runnable() { // from class: com.google.android.exoplayer2.ui.PlayerControlView.1
            @Override // java.lang.Runnable
            public void run() {
                PlayerControlView.this.m20832k();
            }
        };
        this.f17807V = new Runnable() { // from class: com.google.android.exoplayer2.ui.PlayerControlView.2
            @Override // java.lang.Runnable
            public void run() {
                PlayerControlView.this.m20851b();
            }
        };
        int i2 = C2462R.C2465layout.exo_player_control_view;
        this.f17796K = 5000;
        this.f17797L = 15000;
        this.f17798M = 5000;
        this.f17799N = 0;
        this.f17801P = C2061C.f13111b;
        this.f17800O = false;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C2462R.styleable.PlayerControlView, 0, 0);
            try {
                this.f17796K = obtainStyledAttributes.getInt(C2462R.styleable.PlayerControlView_rewind_increment, this.f17796K);
                this.f17797L = obtainStyledAttributes.getInt(C2462R.styleable.PlayerControlView_fastforward_increment, this.f17797L);
                this.f17798M = obtainStyledAttributes.getInt(C2462R.styleable.PlayerControlView_show_timeout, this.f17798M);
                i2 = obtainStyledAttributes.getResourceId(C2462R.styleable.PlayerControlView_controller_layout_id, i2);
                this.f17799N = m20859a(obtainStyledAttributes, this.f17799N);
                this.f17800O = obtainStyledAttributes.getBoolean(C2462R.styleable.PlayerControlView_show_shuffle_button, this.f17800O);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f17822u = new Timeline.C2079a();
        this.f17823v = new Timeline.C2080b();
        this.f17820s = new StringBuilder();
        this.f17821t = new Formatter(this.f17820s, Locale.getDefault());
        this.f17802Q = new long[0];
        this.f17803R = new boolean[0];
        this.f17804S = new long[0];
        this.f17805T = new boolean[0];
        this.f17808b = new View$OnClickListenerC2450a();
        this.f17789D = new DefaultControlDispatcher();
        LayoutInflater.from(context).inflate(i2, this);
        setDescendantFocusability(262144);
        this.f17817p = (TextView) findViewById(C2462R.C2464id.exo_duration);
        this.f17818q = (TextView) findViewById(C2462R.C2464id.exo_position);
        this.f17819r = (TimeBar) findViewById(C2462R.C2464id.exo_progress);
        TimeBar fVar = this.f17819r;
        if (fVar != null) {
            fVar.mo20670a(this.f17808b);
        }
        this.f17811e = findViewById(C2462R.C2464id.exo_play);
        View view = this.f17811e;
        if (view != null) {
            view.setOnClickListener(this.f17808b);
        }
        this.f17812f = findViewById(C2462R.C2464id.exo_pause);
        View view2 = this.f17812f;
        if (view2 != null) {
            view2.setOnClickListener(this.f17808b);
        }
        this.f17809c = findViewById(C2462R.C2464id.exo_prev);
        View view3 = this.f17809c;
        if (view3 != null) {
            view3.setOnClickListener(this.f17808b);
        }
        this.f17810d = findViewById(C2462R.C2464id.exo_next);
        View view4 = this.f17810d;
        if (view4 != null) {
            view4.setOnClickListener(this.f17808b);
        }
        this.f17814m = findViewById(C2462R.C2464id.exo_rew);
        View view5 = this.f17814m;
        if (view5 != null) {
            view5.setOnClickListener(this.f17808b);
        }
        this.f17813l = findViewById(C2462R.C2464id.exo_ffwd);
        View view6 = this.f17813l;
        if (view6 != null) {
            view6.setOnClickListener(this.f17808b);
        }
        this.f17815n = (ImageView) findViewById(C2462R.C2464id.exo_repeat_toggle);
        ImageView imageView = this.f17815n;
        if (imageView != null) {
            imageView.setOnClickListener(this.f17808b);
        }
        this.f17816o = findViewById(C2462R.C2464id.exo_shuffle);
        View view7 = this.f17816o;
        if (view7 != null) {
            view7.setOnClickListener(this.f17808b);
        }
        Resources resources = context.getResources();
        this.f17824w = resources.getDrawable(C2462R.C2463drawable.exo_controls_repeat_off);
        this.f17825x = resources.getDrawable(C2462R.C2463drawable.exo_controls_repeat_one);
        this.f17826y = resources.getDrawable(C2462R.C2463drawable.exo_controls_repeat_all);
        this.f17827z = resources.getString(C2462R.string.exo_controls_repeat_off_description);
        this.f17786A = resources.getString(C2462R.string.exo_controls_repeat_one_description);
        this.f17787B = resources.getString(C2462R.string.exo_controls_repeat_all_description);
    }

    /* renamed from: a */
    private static int m20859a(TypedArray typedArray, int i) {
        return typedArray.getInt(C2462R.styleable.PlayerControlView_repeat_toggle_modes, i);
    }

    public Player getPlayer() {
        return this.f17788C;
    }

    public void setPlayer(Player player) {
        Player player2 = this.f17788C;
        if (player2 != player) {
            if (player2 != null) {
                player2.mo22729b(this.f17808b);
            }
            this.f17788C = player;
            if (player != null) {
                player.mo22743a(this.f17808b);
            }
            m20844e();
        }
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.f17793H = z;
        m20834j();
    }

    /* renamed from: a */
    public void m20852a(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        boolean z = false;
        if (jArr == null) {
            this.f17804S = new long[0];
            this.f17805T = new boolean[0];
        } else {
            if (jArr.length == zArr.length) {
                z = true;
            }
            Assertions.m20402a(z);
            this.f17804S = jArr;
            this.f17805T = zArr;
        }
        m20832k();
    }

    public void setVisibilityListener(AbstractC2451b bVar) {
        this.f17790E = bVar;
    }

    public void setPlaybackPreparer(@Nullable PlaybackPreparer vVar) {
        this.f17791F = vVar;
    }

    public void setControlDispatcher(@Nullable ControlDispatcher dVar) {
        if (dVar == null) {
            dVar = new DefaultControlDispatcher();
        }
        this.f17789D = dVar;
    }

    public void setRewindIncrementMs(int i) {
        this.f17796K = i;
        m20840g();
    }

    public void setFastForwardIncrementMs(int i) {
        this.f17797L = i;
        m20840g();
    }

    public int getShowTimeoutMs() {
        return this.f17798M;
    }

    public void setShowTimeoutMs(int i) {
        this.f17798M = i;
        if (m20848c()) {
            m20846d();
        }
    }

    public int getRepeatToggleModes() {
        return this.f17799N;
    }

    public void setRepeatToggleModes(int i) {
        this.f17799N = i;
        Player player = this.f17788C;
        if (player != null) {
            int g = player.mo22720g();
            if (i == 0 && g != 0) {
                this.f17789D.mo23254a(this.f17788C, 0);
            } else if (i == 1 && g == 2) {
                this.f17789D.mo23254a(this.f17788C, 1);
            } else if (i == 2 && g == 1) {
                this.f17789D.mo23254a(this.f17788C, 2);
            }
        }
    }

    public boolean getShowShuffleButton() {
        return this.f17800O;
    }

    public void setShowShuffleButton(boolean z) {
        this.f17800O = z;
        m20836i();
    }

    /* renamed from: a */
    public void m20863a() {
        if (!m20848c()) {
            setVisibility(0);
            AbstractC2451b bVar = this.f17790E;
            if (bVar != null) {
                bVar.m20809a(getVisibility());
            }
            m20844e();
            m20830l();
        }
        m20846d();
    }

    /* renamed from: b */
    public void m20851b() {
        if (m20848c()) {
            setVisibility(8);
            AbstractC2451b bVar = this.f17790E;
            if (bVar != null) {
                bVar.m20809a(getVisibility());
            }
            removeCallbacks(this.f17806U);
            removeCallbacks(this.f17807V);
            this.f17801P = C2061C.f13111b;
        }
    }

    /* renamed from: c */
    public boolean m20848c() {
        return getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m20846d() {
        removeCallbacks(this.f17807V);
        if (this.f17798M > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i = this.f17798M;
            this.f17801P = uptimeMillis + i;
            if (this.f17792G) {
                postDelayed(this.f17807V, i);
                return;
            }
            return;
        }
        this.f17801P = C2061C.f13111b;
    }

    /* renamed from: e */
    private void m20844e() {
        m20842f();
        m20840g();
        m20838h();
        m20836i();
        m20832k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m20842f() {
        boolean z;
        if (m20848c() && this.f17792G) {
            boolean q = m20820q();
            View view = this.f17811e;
            int i = 8;
            boolean z2 = true;
            if (view != null) {
                z = (q && view.isFocused()) | false;
                this.f17811e.setVisibility(q ? 8 : 0);
            } else {
                z = false;
            }
            View view2 = this.f17812f;
            if (view2 != null) {
                if (q || !view2.isFocused()) {
                    z2 = false;
                }
                z |= z2;
                View view3 = this.f17812f;
                if (q) {
                    i = 0;
                }
                view3.setVisibility(i);
            }
            if (z) {
                m20830l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m20840g() {
        boolean z;
        boolean z2;
        boolean z3;
        if (m20848c() && this.f17792G) {
            Player player = this.f17788C;
            Timeline F = player != null ? player.mo22751F() : null;
            boolean z4 = true;
            if (!(F != null && !F.m23665a()) || this.f17788C.mo22702y()) {
                z3 = false;
                z2 = false;
                z = false;
            } else {
                F.m23662a(this.f17788C.mo22711p(), this.f17823v);
                z3 = this.f17823v.f13296d;
                z = z3 || !this.f17823v.f13297e || this.f17788C.mo22709r() != -1;
                z2 = this.f17823v.f13297e || this.f17788C.mo22710q() != -1;
            }
            m20853a(z, this.f17809c);
            m20853a(z2, this.f17810d);
            m20853a(this.f17797L > 0 && z3, this.f17813l);
            if (this.f17796K <= 0 || !z3) {
                z4 = false;
            }
            m20853a(z4, this.f17814m);
            TimeBar fVar = this.f17819r;
            if (fVar != null) {
                fVar.setEnabled(z3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m20838h() {
        ImageView imageView;
        if (m20848c() && this.f17792G && (imageView = this.f17815n) != null) {
            if (this.f17799N == 0) {
                imageView.setVisibility(8);
            } else if (this.f17788C == null) {
                m20853a(false, (View) imageView);
            } else {
                m20853a(true, (View) imageView);
                switch (this.f17788C.mo22720g()) {
                    case 0:
                        this.f17815n.setImageDrawable(this.f17824w);
                        this.f17815n.setContentDescription(this.f17827z);
                        break;
                    case 1:
                        this.f17815n.setImageDrawable(this.f17825x);
                        this.f17815n.setContentDescription(this.f17786A);
                        break;
                    case 2:
                        this.f17815n.setImageDrawable(this.f17826y);
                        this.f17815n.setContentDescription(this.f17787B);
                        break;
                }
                this.f17815n.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m20836i() {
        View view;
        if (m20848c() && this.f17792G && (view = this.f17816o) != null) {
            if (!this.f17800O) {
                view.setVisibility(8);
                return;
            }
            Player player = this.f17788C;
            if (player == null) {
                m20853a(false, view);
                return;
            }
            view.setAlpha(player.mo22719h() ? 1.0f : 0.3f);
            this.f17816o.setEnabled(true);
            this.f17816o.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m20834j() {
        Player player = this.f17788C;
        if (player != null) {
            this.f17794I = this.f17793H && m20857a(player.mo22751F(), this.f17823v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m20832k() {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        long j5;
        long j6;
        if (m20848c() && this.f17792G) {
            Player player = this.f17788C;
            boolean z = true;
            if (player != null) {
                Timeline F = player.mo22751F();
                if (!F.m23665a()) {
                    int p = this.f17788C.mo22711p();
                    int i2 = this.f17794I ? 0 : p;
                    int b = this.f17794I ? F.mo21559b() - 1 : p;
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
                        F.m23662a(i2, this.f17823v);
                        if (this.f17823v.f13301i == C2061C.f13111b) {
                            Assertions.m20400b(this.f17794I ^ z);
                            break;
                        }
                        int i3 = this.f17823v.f13298f;
                        while (i3 <= this.f17823v.f13299g) {
                            F.m23664a(i3, this.f17822u);
                            int e = this.f17822u.m23642e();
                            int i4 = i;
                            for (int i5 = 0; i5 < e; i5++) {
                                long a = this.f17822u.m23656a(i5);
                                if (a != Long.MIN_VALUE) {
                                    j6 = a;
                                } else if (this.f17822u.f13290d == C2061C.f13111b) {
                                    p = p;
                                } else {
                                    j6 = this.f17822u.f13290d;
                                }
                                long d = j6 + this.f17822u.m23644d();
                                if (d >= 0) {
                                    p = p;
                                    if (d <= this.f17823v.f13301i) {
                                        long[] jArr = this.f17802Q;
                                        if (i4 == jArr.length) {
                                            int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                            this.f17802Q = Arrays.copyOf(this.f17802Q, length);
                                            this.f17803R = Arrays.copyOf(this.f17803R, length);
                                        }
                                        this.f17802Q[i4] = C2061C.m23806a(d + j5);
                                        this.f17803R[i4] = this.f17822u.m23646c(i5);
                                        i4++;
                                    }
                                } else {
                                    p = p;
                                }
                            }
                            i3++;
                            i = i4;
                        }
                        j5 += this.f17823v.f13301i;
                        i2++;
                        z = true;
                    }
                } else {
                    j5 = 0;
                    j4 = 0;
                    i = 0;
                }
                j3 = C2061C.m23806a(j5);
                long a2 = C2061C.m23806a(j4);
                if (this.f17788C.mo22702y()) {
                    j2 = a2 + this.f17788C.mo22755B();
                    j = j2;
                } else {
                    j2 = this.f17788C.mo22707t() + a2;
                    j = a2 + this.f17788C.mo22706u();
                }
                if (this.f17819r != null) {
                    int length2 = this.f17804S.length;
                    int i6 = i + length2;
                    long[] jArr2 = this.f17802Q;
                    if (i6 > jArr2.length) {
                        this.f17802Q = Arrays.copyOf(jArr2, i6);
                        this.f17803R = Arrays.copyOf(this.f17803R, i6);
                    }
                    System.arraycopy(this.f17804S, 0, this.f17802Q, i, length2);
                    System.arraycopy(this.f17805T, 0, this.f17803R, i, length2);
                    this.f17819r.mo20669a(this.f17802Q, this.f17803R, i6);
                }
            } else {
                j3 = 0;
                j2 = 0;
                j = 0;
            }
            TextView textView = this.f17817p;
            if (textView != null) {
                textView.setText(C2493ab.m20365a(this.f17820s, this.f17821t, j3));
            }
            TextView textView2 = this.f17818q;
            if (textView2 != null && !this.f17795J) {
                textView2.setText(C2493ab.m20365a(this.f17820s, this.f17821t, j2));
            }
            TimeBar fVar = this.f17819r;
            if (fVar != null) {
                fVar.setPosition(j2);
                this.f17819r.setBufferedPosition(j);
                this.f17819r.setDuration(j3);
            }
            removeCallbacks(this.f17806U);
            Player player2 = this.f17788C;
            int d2 = player2 == null ? 1 : player2.mo22723d();
            if (!(d2 == 1 || d2 == 4)) {
                long j7 = 1000;
                if (this.f17788C.mo22721f() && d2 == 3) {
                    float f = this.f17788C.mo22716k().f17705b;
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
                postDelayed(this.f17806U, j7);
            }
        }
    }

    /* renamed from: l */
    private void m20830l() {
        View view;
        View view2;
        boolean q = m20820q();
        if (!q && (view2 = this.f17811e) != null) {
            view2.requestFocus();
        } else if (q && (view = this.f17812f) != null) {
            view.requestFocus();
        }
    }

    /* renamed from: a */
    private void m20853a(boolean z, View view) {
        if (view != null) {
            view.setEnabled(z);
            view.setAlpha(z ? 1.0f : 0.3f);
            view.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m20828m() {
        Timeline F = this.f17788C.mo22751F();
        if (!F.m23665a()) {
            F.m23662a(this.f17788C.mo22711p(), this.f17823v);
            int r = this.f17788C.mo22709r();
            if (r == -1 || (this.f17788C.mo22707t() > f17780a && (!this.f17823v.f13297e || this.f17823v.f13296d))) {
                m20860a(0L);
            } else {
                m20861a(r, C2061C.f13111b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m20826n() {
        Timeline F = this.f17788C.mo22751F();
        if (!F.m23665a()) {
            int p = this.f17788C.mo22711p();
            int q = this.f17788C.mo22710q();
            if (q != -1) {
                m20861a(q, C2061C.f13111b);
            } else if (F.m23661a(p, this.f17823v, false).f13297e) {
                m20861a(p, C2061C.f13111b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m20824o() {
        if (this.f17796K > 0) {
            m20860a(Math.max(this.f17788C.mo22707t() - this.f17796K, 0L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m20822p() {
        if (this.f17797L > 0) {
            long s = this.f17788C.mo22708s();
            long t = this.f17788C.mo22707t() + this.f17797L;
            if (s != C2061C.f13111b) {
                t = Math.min(t, s);
            }
            m20860a(t);
        }
    }

    /* renamed from: a */
    private void m20860a(long j) {
        m20861a(this.f17788C.mo22711p(), j);
    }

    /* renamed from: a */
    private void m20861a(int i, long j) {
        if (!this.f17789D.mo23253a(this.f17788C, i, j)) {
            m20832k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m20850b(long j) {
        int i;
        Timeline F = this.f17788C.mo22751F();
        if (this.f17794I && !F.m23665a()) {
            int b = F.mo21559b();
            i = 0;
            while (true) {
                long c = F.m23662a(i, this.f17823v).m23637c();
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
            i = this.f17788C.mo22711p();
        }
        m20861a(i, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f17792G = true;
        long j = this.f17801P;
        if (j != C2061C.f13111b) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                m20851b();
            } else {
                postDelayed(this.f17807V, uptimeMillis);
            }
        } else if (m20848c()) {
            m20846d();
        }
        m20844e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f17792G = false;
        removeCallbacks(this.f17806U);
        removeCallbacks(this.f17807V);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m20858a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: a */
    public boolean m20858a(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.f17788C == null || !m20862a(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode != 90) {
                if (keyCode != 89) {
                    if (keyEvent.getRepeatCount() == 0) {
                        switch (keyCode) {
                            case 85:
                                ControlDispatcher dVar = this.f17789D;
                                Player player = this.f17788C;
                                dVar.mo23252a(player, !player.mo22721f());
                                break;
                            case 87:
                                m20826n();
                                break;
                            case 88:
                                m20828m();
                                break;
                            case 126:
                                this.f17789D.mo23252a(this.f17788C, true);
                                break;
                            case C6359n.f32699c /* 127 */:
                                this.f17789D.mo23252a(this.f17788C, false);
                                break;
                        }
                    }
                } else {
                    m20824o();
                }
            } else {
                m20822p();
            }
        }
        return true;
    }

    /* renamed from: q */
    private boolean m20820q() {
        Player player = this.f17788C;
        return (player == null || player.mo22723d() == 4 || this.f17788C.mo22723d() == 1 || !this.f17788C.mo22721f()) ? false : true;
    }

    /* renamed from: a */
    private static boolean m20857a(Timeline acVar, Timeline.C2080b bVar) {
        if (acVar.mo21559b() > 100) {
            return false;
        }
        int b = acVar.mo21559b();
        for (int i = 0; i < b; i++) {
            if (acVar.m23662a(i, bVar).f13301i == C2061C.f13111b) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$a */
    /* loaded from: classes.dex */
    private final class View$OnClickListenerC2450a extends Player.AbstractC2063a implements View.OnClickListener, TimeBar.AbstractC2469a {
        private View$OnClickListenerC2450a() {
        }

        @Override // com.google.android.exoplayer2.p180ui.TimeBar.AbstractC2469a
        /* renamed from: a */
        public void mo20667a(TimeBar fVar, long j) {
            PlayerControlView playerControlView = PlayerControlView.this;
            playerControlView.removeCallbacks(playerControlView.f17807V);
            PlayerControlView.this.f17795J = true;
        }

        @Override // com.google.android.exoplayer2.p180ui.TimeBar.AbstractC2469a
        /* renamed from: b */
        public void mo20665b(TimeBar fVar, long j) {
            if (PlayerControlView.this.f17818q != null) {
                PlayerControlView.this.f17818q.setText(C2493ab.m20365a(PlayerControlView.this.f17820s, PlayerControlView.this.f17821t, j));
            }
        }

        @Override // com.google.android.exoplayer2.p180ui.TimeBar.AbstractC2469a
        /* renamed from: a */
        public void mo20666a(TimeBar fVar, long j, boolean z) {
            PlayerControlView.this.f17795J = false;
            if (!z && PlayerControlView.this.f17788C != null) {
                PlayerControlView.this.m20850b(j);
            }
            PlayerControlView.this.m20846d();
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2063a, com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a */
        public void mo324a(boolean z, int i) {
            PlayerControlView.this.m20842f();
            PlayerControlView.this.m20832k();
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2063a, com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a_ */
        public void mo323a_(int i) {
            PlayerControlView.this.m20838h();
            PlayerControlView.this.m20840g();
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2063a, com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: b */
        public void mo314b(boolean z) {
            PlayerControlView.this.m20836i();
            PlayerControlView.this.m20840g();
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2063a, com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: b */
        public void mo322b(int i) {
            PlayerControlView.this.m20840g();
            PlayerControlView.this.m20832k();
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2063a, com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a */
        public void mo330a(Timeline acVar, @Nullable Object obj, int i) {
            PlayerControlView.this.m20840g();
            PlayerControlView.this.m20834j();
            PlayerControlView.this.m20832k();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PlayerControlView.this.f17788C != null) {
                if (PlayerControlView.this.f17810d == view) {
                    PlayerControlView.this.m20826n();
                } else if (PlayerControlView.this.f17809c == view) {
                    PlayerControlView.this.m20828m();
                } else if (PlayerControlView.this.f17813l == view) {
                    PlayerControlView.this.m20822p();
                } else if (PlayerControlView.this.f17814m == view) {
                    PlayerControlView.this.m20824o();
                } else if (PlayerControlView.this.f17811e == view) {
                    if (PlayerControlView.this.f17788C.mo22723d() == 1) {
                        if (PlayerControlView.this.f17791F != null) {
                            PlayerControlView.this.f17791F.m20108a();
                        }
                    } else if (PlayerControlView.this.f17788C.mo22723d() == 4) {
                        PlayerControlView.this.f17789D.mo23253a(PlayerControlView.this.f17788C, PlayerControlView.this.f17788C.mo22711p(), C2061C.f13111b);
                    }
                    PlayerControlView.this.f17789D.mo23252a(PlayerControlView.this.f17788C, true);
                } else if (PlayerControlView.this.f17812f == view) {
                    PlayerControlView.this.f17789D.mo23252a(PlayerControlView.this.f17788C, false);
                } else if (PlayerControlView.this.f17815n == view) {
                    PlayerControlView.this.f17789D.mo23254a(PlayerControlView.this.f17788C, RepeatModeUtil.m20410a(PlayerControlView.this.f17788C.mo22720g(), PlayerControlView.this.f17799N));
                } else if (PlayerControlView.this.f17816o == view) {
                    PlayerControlView.this.f17789D.mo23251b(PlayerControlView.this.f17788C, true ^ PlayerControlView.this.f17788C.mo22719h());
                }
            }
            PlayerControlView.this.m20846d();
        }
    }
}
