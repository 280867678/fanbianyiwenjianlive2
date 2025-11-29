package com.scwang.smartrefresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.t;
import androidx.core.view.w;
import androidx.core.view.x;
import androidx.recyclerview.widget.m;
import com.scwang.smartrefresh.layout.constant.DimensionStatus;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
import com.scwang.smartrefresh.layout.header.BezierRadarHeader;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes2.dex */
public class SmartRefreshLayout extends ViewGroup implements com.scwang.smartrefresh.layout.b.j, w {
    protected static com.scwang.smartrefresh.layout.b.a V1;
    protected static com.scwang.smartrefresh.layout.b.b W1;
    protected static com.scwang.smartrefresh.layout.b.c X1;
    protected char A0;
    protected float A1;
    protected boolean B0;
    protected float B1;
    protected boolean C0;
    protected com.scwang.smartrefresh.layout.b.h C1;
    protected int D0;
    protected com.scwang.smartrefresh.layout.b.h D1;
    protected int E0;
    protected com.scwang.smartrefresh.layout.b.e E1;
    protected int F0;
    protected Paint F1;
    protected int G0;
    protected Handler G1;
    protected int H0;
    protected com.scwang.smartrefresh.layout.b.i H1;
    protected int I0;
    protected List<com.scwang.smartrefresh.layout.d.a> I1;
    protected int J0;
    protected RefreshState J1;
    protected Scroller K0;
    protected RefreshState K1;
    protected VelocityTracker L0;
    protected long L1;
    protected Interpolator M0;
    protected int M1;
    protected int[] N0;
    protected int N1;
    protected boolean O0;
    protected boolean O1;
    protected boolean P0;
    protected boolean P1;
    protected boolean Q0;
    protected boolean Q1;
    protected boolean R0;
    protected boolean R1;
    protected boolean S0;
    protected MotionEvent S1;
    protected boolean T0;
    protected Runnable T1;
    protected boolean U0;
    protected ValueAnimator U1;
    protected boolean V0;
    protected boolean W0;
    protected boolean X0;
    protected boolean Y0;
    protected boolean Z0;
    protected boolean a1;
    protected boolean b1;
    protected boolean c1;
    protected boolean d1;
    protected boolean e1;
    protected boolean f1;
    protected boolean g1;
    protected boolean h1;
    protected boolean i1;
    protected com.scwang.smartrefresh.layout.c.d j1;
    protected com.scwang.smartrefresh.layout.c.b k1;
    protected com.scwang.smartrefresh.layout.c.c l1;
    protected com.scwang.smartrefresh.layout.b.k m1;
    protected int n1;
    protected int o0;
    protected boolean o1;
    protected int p0;
    protected int[] p1;
    protected int q0;
    protected t q1;
    protected int r0;
    protected x r1;
    protected int s0;
    protected int s1;
    protected int t0;
    protected DimensionStatus t1;
    protected int u0;
    protected int u1;
    protected float v0;
    protected DimensionStatus v1;
    protected float w0;
    protected int w1;
    protected float x0;
    protected int x1;
    protected float y0;
    protected float y1;
    protected float z0;
    protected float z1;

    /* loaded from: classes2.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9420a = new int[RefreshState.values().length];

        static {
            try {
                f9420a[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9420a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9420a[RefreshState.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9420a[RefreshState.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9420a[RefreshState.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9420a[RefreshState.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9420a[RefreshState.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9420a[RefreshState.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9420a[RefreshState.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9420a[RefreshState.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9420a[RefreshState.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9420a[RefreshState.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f9420a[RefreshState.RefreshFinish.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f9420a[RefreshState.LoadFinish.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f9420a[RefreshState.TwoLevelReleased.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f9420a[RefreshState.TwoLevelFinish.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f9420a[RefreshState.TwoLevel.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SmartRefreshLayout.this.setStateDirectLoading(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SmartRefreshLayout.this.L1 = System.currentTimeMillis();
            SmartRefreshLayout.this.a(RefreshState.Refreshing);
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            com.scwang.smartrefresh.layout.c.d dVar = smartRefreshLayout.j1;
            if (dVar != null) {
                dVar.a(smartRefreshLayout);
            } else if (smartRefreshLayout.l1 == null) {
                smartRefreshLayout.d(3000);
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            com.scwang.smartrefresh.layout.b.h hVar = smartRefreshLayout2.C1;
            if (hVar != null) {
                int i = smartRefreshLayout2.s1;
                hVar.a(smartRefreshLayout2, i, (int) (smartRefreshLayout2.y1 * i));
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            com.scwang.smartrefresh.layout.c.c cVar = smartRefreshLayout3.l1;
            if (cVar != null && (smartRefreshLayout3.C1 instanceof com.scwang.smartrefresh.layout.b.g)) {
                cVar.a(smartRefreshLayout3);
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                int i2 = smartRefreshLayout4.s1;
                smartRefreshLayout4.l1.b((com.scwang.smartrefresh.layout.b.g) smartRefreshLayout4.C1, i2, (int) (smartRefreshLayout4.y1 * i2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            RefreshState refreshState;
            RefreshState refreshState2;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            smartRefreshLayout.U1 = null;
            if (smartRefreshLayout.p0 != 0 || (refreshState = smartRefreshLayout.J1) == (refreshState2 = RefreshState.None) || refreshState.isOpening) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                RefreshState refreshState3 = smartRefreshLayout2.J1;
                if (refreshState3 != smartRefreshLayout2.K1) {
                    smartRefreshLayout2.setViceState(refreshState3);
                    return;
                }
                return;
            }
            smartRefreshLayout.a(refreshState2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout.this.H1.a(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            com.scwang.smartrefresh.layout.c.b bVar = smartRefreshLayout.k1;
            if (bVar != null) {
                bVar.b(smartRefreshLayout);
            } else if (smartRefreshLayout.l1 == null) {
                smartRefreshLayout.e(2000);
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            com.scwang.smartrefresh.layout.c.c cVar = smartRefreshLayout2.l1;
            if (cVar != null) {
                cVar.b(smartRefreshLayout2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class g implements Runnable {
        final /* synthetic */ boolean o0;

        g(boolean z) {
            this.o0 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.J1 == RefreshState.Refreshing && smartRefreshLayout.C1 != null && smartRefreshLayout.E1 != null) {
                smartRefreshLayout.a(RefreshState.RefreshFinish);
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int a2 = smartRefreshLayout2.C1.a(smartRefreshLayout2, this.o0);
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                com.scwang.smartrefresh.layout.c.c cVar = smartRefreshLayout3.l1;
                if (cVar != null) {
                    com.scwang.smartrefresh.layout.b.h hVar = smartRefreshLayout3.C1;
                    if (hVar instanceof com.scwang.smartrefresh.layout.b.g) {
                        cVar.a((com.scwang.smartrefresh.layout.b.g) hVar, this.o0);
                    }
                }
                if (a2 < Integer.MAX_VALUE) {
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (smartRefreshLayout4.B0 || smartRefreshLayout4.o1) {
                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                        if (smartRefreshLayout5.B0) {
                            smartRefreshLayout5.w0 = smartRefreshLayout5.y0;
                            smartRefreshLayout5.r0 = 0;
                            smartRefreshLayout5.B0 = false;
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout6.x0, (smartRefreshLayout6.y0 + smartRefreshLayout6.p0) - (smartRefreshLayout6.o0 * 2), 0));
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout7.x0, smartRefreshLayout7.y0 + smartRefreshLayout7.p0, 0));
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        if (smartRefreshLayout8.o1) {
                            smartRefreshLayout8.n1 = 0;
                        }
                    }
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    int i = smartRefreshLayout9.p0;
                    if (i > 0) {
                        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
                        ValueAnimator a3 = smartRefreshLayout9.a(0, a2, smartRefreshLayout9.M0, smartRefreshLayout9.t0);
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        if (smartRefreshLayout10.b1) {
                            animatorUpdateListener = smartRefreshLayout10.E1.a(smartRefreshLayout10.p0);
                        }
                        if (a3 != null && animatorUpdateListener != null) {
                            a3.addUpdateListener(animatorUpdateListener);
                        }
                    } else if (i < 0) {
                        smartRefreshLayout9.a(0, a2, smartRefreshLayout9.M0, smartRefreshLayout9.t0);
                    } else {
                        smartRefreshLayout9.H1.a(0, false);
                        SmartRefreshLayout.this.k();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class h implements Runnable {
        final /* synthetic */ boolean o0;
        final /* synthetic */ boolean p0;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class a implements Runnable {
            final /* synthetic */ int o0;

            /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$h$a$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            class C0354a extends AnimatorListenerAdapter {
                C0354a() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    h hVar = h.this;
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.Q1 = false;
                    if (hVar.p0) {
                        smartRefreshLayout.a(true);
                    }
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.J1 == RefreshState.LoadFinish) {
                        smartRefreshLayout2.a(RefreshState.None);
                    }
                }
            }

            a(int i) {
                this.o0 = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator valueAnimator;
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                ValueAnimator.AnimatorUpdateListener a2 = (!smartRefreshLayout.a1 || this.o0 >= 0) ? null : smartRefreshLayout.E1.a(smartRefreshLayout.p0);
                if (a2 != null) {
                    a2.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                }
                C0354a aVar = new C0354a();
                h hVar = h.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i = smartRefreshLayout2.p0;
                if (i > 0) {
                    valueAnimator = smartRefreshLayout2.H1.a(0);
                } else {
                    if (a2 != null || i == 0) {
                        ValueAnimator valueAnimator2 = SmartRefreshLayout.this.U1;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                            SmartRefreshLayout.this.U1 = null;
                        }
                        SmartRefreshLayout.this.H1.a(0, false);
                        SmartRefreshLayout.this.k();
                    } else if (!hVar.p0 || !smartRefreshLayout2.U0) {
                        valueAnimator = SmartRefreshLayout.this.H1.a(0);
                    } else {
                        int i2 = smartRefreshLayout2.u1;
                        if (i >= (-i2)) {
                            smartRefreshLayout2.a(RefreshState.None);
                        } else {
                            valueAnimator = smartRefreshLayout2.H1.a(-i2);
                        }
                    }
                    valueAnimator = null;
                }
                if (valueAnimator != null) {
                    valueAnimator.addListener(aVar);
                } else {
                    aVar.onAnimationEnd(null);
                }
            }
        }

        h(boolean z, boolean z2) {
            this.o0 = z;
            this.p0 = z2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
            if (r2.E1.c() != false) goto L_0x0053;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 215
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.h.run():void");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class i implements Runnable {
        final /* synthetic */ float o0;
        final /* synthetic */ int p0;
        final /* synthetic */ boolean q0;

        /* loaded from: classes2.dex */
        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout.this.H1.a(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
            }
        }

        /* loaded from: classes2.dex */
        class b extends AnimatorListenerAdapter {
            b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                i iVar = i.this;
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.U1 = null;
                if (!iVar.q0) {
                    RefreshState refreshState = smartRefreshLayout.J1;
                    RefreshState refreshState2 = RefreshState.ReleaseToRefresh;
                    if (refreshState != refreshState2) {
                        smartRefreshLayout.H1.a(refreshState2);
                    }
                } else if (smartRefreshLayout.J1 == RefreshState.ReleaseToRefresh) {
                    smartRefreshLayout.H1.a(RefreshState.PullDownToRefresh);
                }
                SmartRefreshLayout.this.j();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.x0 = smartRefreshLayout.getMeasuredWidth() / 2;
                SmartRefreshLayout.this.H1.a(RefreshState.PullDownToRefresh);
            }
        }

        i(float f, int i, boolean z) {
            this.o0 = f;
            this.p0 = i;
            this.q0 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ValueAnimator valueAnimator = SmartRefreshLayout.this.U1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            smartRefreshLayout.U1 = ValueAnimator.ofInt(smartRefreshLayout.p0, (int) (smartRefreshLayout.s1 * this.o0));
            SmartRefreshLayout.this.U1.setDuration(this.p0);
            SmartRefreshLayout.this.U1.setInterpolator(new DecelerateInterpolator());
            SmartRefreshLayout.this.U1.addUpdateListener(new a());
            SmartRefreshLayout.this.U1.addListener(new b());
            SmartRefreshLayout.this.U1.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class j implements Runnable {
        final /* synthetic */ float o0;
        final /* synthetic */ int p0;
        final /* synthetic */ boolean q0;

        /* loaded from: classes2.dex */
        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout.this.H1.a(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
            }
        }

        /* loaded from: classes2.dex */
        class b extends AnimatorListenerAdapter {
            b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                j jVar = j.this;
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.U1 = null;
                if (!jVar.q0) {
                    RefreshState refreshState = smartRefreshLayout.J1;
                    RefreshState refreshState2 = RefreshState.ReleaseToLoad;
                    if (refreshState != refreshState2) {
                        smartRefreshLayout.H1.a(refreshState2);
                    }
                } else if (smartRefreshLayout.J1 == RefreshState.ReleaseToLoad) {
                    smartRefreshLayout.H1.a(RefreshState.PullUpToLoad);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                if (smartRefreshLayout2.Y0) {
                    smartRefreshLayout2.Y0 = false;
                    smartRefreshLayout2.j();
                    SmartRefreshLayout.this.Y0 = true;
                    return;
                }
                smartRefreshLayout2.j();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.x0 = smartRefreshLayout.getMeasuredWidth() / 2;
                SmartRefreshLayout.this.H1.a(RefreshState.PullUpToLoad);
            }
        }

        j(float f, int i, boolean z) {
            this.o0 = f;
            this.p0 = i;
            this.q0 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ValueAnimator valueAnimator = SmartRefreshLayout.this.U1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            smartRefreshLayout.U1 = ValueAnimator.ofInt(smartRefreshLayout.p0, -((int) (smartRefreshLayout.u1 * this.o0)));
            SmartRefreshLayout.this.U1.setDuration(this.p0);
            SmartRefreshLayout.this.U1.setInterpolator(new DecelerateInterpolator());
            SmartRefreshLayout.this.U1.addUpdateListener(new a());
            SmartRefreshLayout.this.U1.addListener(new b());
            SmartRefreshLayout.this.U1.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public class k implements Runnable {
        int q0;
        float t0;
        int o0 = 0;
        int p0 = 10;
        float s0 = 0.0f;
        long r0 = AnimationUtils.currentAnimationTimeMillis();

        k(float f, int i) {
            this.t0 = f;
            this.q0 = i;
            SmartRefreshLayout.this.postDelayed(this, this.p0);
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.T1 == this && !smartRefreshLayout.J1.isFinishing) {
                if (Math.abs(smartRefreshLayout.p0) < Math.abs(this.q0)) {
                    this.o0 = this.o0 + 1;
                    this.t0 = (float) (this.t0 * Math.pow(0.949999988079071d, i * 2));
                } else if (this.q0 != 0) {
                    this.o0 = this.o0 + 1;
                    this.t0 = (float) (this.t0 * Math.pow(0.44999998807907104d, i3 * 2));
                } else {
                    this.o0 = this.o0 + 1;
                    this.t0 = (float) (this.t0 * Math.pow(0.8500000238418579d, i2 * 2));
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float f = this.t0 * ((((float) (currentAnimationTimeMillis - this.r0)) * 1.0f) / 1000.0f);
                if (Math.abs(f) >= 1.0f) {
                    this.r0 = currentAnimationTimeMillis;
                    this.s0 += f;
                    SmartRefreshLayout.this.k(this.s0);
                    SmartRefreshLayout.this.postDelayed(this, this.p0);
                    return;
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                smartRefreshLayout2.T1 = null;
                if (Math.abs(smartRefreshLayout2.p0) >= Math.abs(this.q0)) {
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    smartRefreshLayout3.a(this.q0, 0, smartRefreshLayout3.M0, Math.min(Math.max((int) com.scwang.smartrefresh.layout.d.b.b(Math.abs(SmartRefreshLayout.this.p0 - this.q0)), 30), 100) * 10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public class l implements Runnable {
        int o0;
        float r0;
        int p0 = 0;
        int q0 = 10;
        float s0 = 0.98f;
        long t0 = 0;
        long u0 = AnimationUtils.currentAnimationTimeMillis();

        l(float f) {
            this.r0 = f;
            this.o0 = SmartRefreshLayout.this.p0;
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0041, code lost:
            if (r0.p0 >= (-r0.u1)) goto L_0x0043;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x004f, code lost:
            if (r0.p0 > r0.s1) goto L_0x0051;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00a1, code lost:
            if (r0 < (-r1.u1)) goto L_0x00a3;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Runnable a() {
            /*
                r11 = this;
                com.scwang.smartrefresh.layout.SmartRefreshLayout r0 = com.scwang.smartrefresh.layout.SmartRefreshLayout.this
                com.scwang.smartrefresh.layout.constant.RefreshState r1 = r0.J1
                boolean r2 = r1.isFinishing
                r3 = 0
                if (r2 == 0) goto L_0x000a
                return r3
            L_0x000a:
                int r2 = r0.p0
                if (r2 == 0) goto L_0x00a8
                boolean r1 = r1.isOpening
                if (r1 != 0) goto L_0x0022
                boolean r1 = r0.f1
                if (r1 == 0) goto L_0x0051
                boolean r1 = r0.U0
                if (r1 == 0) goto L_0x0051
                boolean r1 = r0.P0
                boolean r0 = r0.v(r1)
                if (r0 == 0) goto L_0x0051
            L_0x0022:
                com.scwang.smartrefresh.layout.SmartRefreshLayout r0 = com.scwang.smartrefresh.layout.SmartRefreshLayout.this
                com.scwang.smartrefresh.layout.constant.RefreshState r1 = r0.J1
                com.scwang.smartrefresh.layout.constant.RefreshState r2 = com.scwang.smartrefresh.layout.constant.RefreshState.Loading
                if (r1 == r2) goto L_0x003a
                boolean r1 = r0.f1
                if (r1 == 0) goto L_0x0043
                boolean r1 = r0.U0
                if (r1 == 0) goto L_0x0043
                boolean r1 = r0.P0
                boolean r0 = r0.v(r1)
                if (r0 == 0) goto L_0x0043
            L_0x003a:
                com.scwang.smartrefresh.layout.SmartRefreshLayout r0 = com.scwang.smartrefresh.layout.SmartRefreshLayout.this
                int r1 = r0.p0
                int r0 = r0.u1
                int r0 = -r0
                if (r1 < r0) goto L_0x0051
            L_0x0043:
                com.scwang.smartrefresh.layout.SmartRefreshLayout r0 = com.scwang.smartrefresh.layout.SmartRefreshLayout.this
                com.scwang.smartrefresh.layout.constant.RefreshState r1 = r0.J1
                com.scwang.smartrefresh.layout.constant.RefreshState r2 = com.scwang.smartrefresh.layout.constant.RefreshState.Refreshing
                if (r1 != r2) goto L_0x00a8
                int r1 = r0.p0
                int r0 = r0.s1
                if (r1 <= r0) goto L_0x00a8
            L_0x0051:
                r0 = 0
                com.scwang.smartrefresh.layout.SmartRefreshLayout r1 = com.scwang.smartrefresh.layout.SmartRefreshLayout.this
                int r1 = r1.p0
                float r2 = r11.r0
                r0 = r1
                r4 = 0
            L_0x005a:
                int r5 = r1 * r0
                if (r5 <= 0) goto L_0x00a8
                double r5 = (double) r2
                float r2 = r11.s0
                double r7 = (double) r2
                int r4 = r4 + 1
                int r2 = r11.q0
                int r2 = r2 * r4
                int r2 = r2 / 10
                double r9 = (double) r2
                double r7 = java.lang.Math.pow(r7, r9)
                double r5 = r5 * r7
                float r2 = (float) r5
                int r5 = r11.q0
                float r5 = (float) r5
                r6 = 1065353216(0x3f800000, float:1.0)
                float r5 = r5 * r6
                r7 = 1148846080(0x447a0000, float:1000.0)
                float r5 = r5 / r7
                float r5 = r5 * r2
                float r7 = java.lang.Math.abs(r5)
                int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
                if (r6 >= 0) goto L_0x00a4
                com.scwang.smartrefresh.layout.SmartRefreshLayout r1 = com.scwang.smartrefresh.layout.SmartRefreshLayout.this
                com.scwang.smartrefresh.layout.constant.RefreshState r2 = r1.J1
                boolean r4 = r2.isOpening
                if (r4 == 0) goto L_0x00a3
                com.scwang.smartrefresh.layout.constant.RefreshState r4 = com.scwang.smartrefresh.layout.constant.RefreshState.Refreshing
                if (r2 != r4) goto L_0x0096
                int r1 = r1.s1
                if (r0 > r1) goto L_0x00a3
            L_0x0096:
                com.scwang.smartrefresh.layout.SmartRefreshLayout r1 = com.scwang.smartrefresh.layout.SmartRefreshLayout.this
                com.scwang.smartrefresh.layout.constant.RefreshState r2 = r1.J1
                com.scwang.smartrefresh.layout.constant.RefreshState r4 = com.scwang.smartrefresh.layout.constant.RefreshState.Refreshing
                if (r2 == r4) goto L_0x00a8
                int r1 = r1.u1
                int r1 = -r1
                if (r0 >= r1) goto L_0x00a8
            L_0x00a3:
                return r3
            L_0x00a4:
                float r0 = (float) r0
                float r0 = r0 + r5
                int r0 = (int) r0
                goto L_0x005a
            L_0x00a8:
                long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
                r11.t0 = r0
                com.scwang.smartrefresh.layout.SmartRefreshLayout r0 = com.scwang.smartrefresh.layout.SmartRefreshLayout.this
                int r1 = r11.q0
                long r1 = (long) r1
                r0.postDelayed(r11, r1)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.l.a():java.lang.Runnable");
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.T1 == this && !smartRefreshLayout.J1.isFinishing) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                this.r0 = (float) (this.r0 * Math.pow(this.s0, (currentAnimationTimeMillis - this.t0) / (1000 / this.q0)));
                float f = this.r0 * ((((float) (currentAnimationTimeMillis - this.u0)) * 1.0f) / 1000.0f);
                if (Math.abs(f) > 1.0f) {
                    this.u0 = currentAnimationTimeMillis;
                    this.o0 = (int) (this.o0 + f);
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    int i = smartRefreshLayout2.p0;
                    int i2 = this.o0;
                    if (i * i2 > 0) {
                        smartRefreshLayout2.H1.a(i2, true);
                        SmartRefreshLayout.this.postDelayed(this, this.q0);
                        return;
                    }
                    smartRefreshLayout2.T1 = null;
                    smartRefreshLayout2.H1.a(0, true);
                    com.scwang.smartrefresh.layout.d.e.a(SmartRefreshLayout.this.E1.a(), (int) (-this.r0));
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.Q1 && f > 0.0f) {
                        smartRefreshLayout3.Q1 = false;
                        return;
                    }
                    return;
                }
                SmartRefreshLayout.this.T1 = null;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class m implements com.scwang.smartrefresh.layout.b.i {

        /* loaded from: classes2.dex */
        class a extends AnimatorListenerAdapter {
            a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SmartRefreshLayout.this.H1.a(RefreshState.TwoLevel);
            }
        }

        public m() {
        }

        @Override // com.scwang.smartrefresh.layout.b.i
        @NonNull
        public com.scwang.smartrefresh.layout.b.e a() {
            return SmartRefreshLayout.this.E1;
        }

        @Override // com.scwang.smartrefresh.layout.b.i
        public com.scwang.smartrefresh.layout.b.i b() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.J1 == RefreshState.TwoLevel) {
                smartRefreshLayout.H1.a(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.p0 == 0) {
                    a(0, false);
                    SmartRefreshLayout.this.a(RefreshState.None);
                } else {
                    a(0).setDuration(SmartRefreshLayout.this.s0);
                }
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.b.i
        @NonNull
        public com.scwang.smartrefresh.layout.b.j c() {
            return SmartRefreshLayout.this;
        }

        @Override // com.scwang.smartrefresh.layout.b.i
        public com.scwang.smartrefresh.layout.b.i a(@NonNull RefreshState refreshState) {
            switch (a.f9420a[refreshState.ordinal()]) {
                case 1:
                    SmartRefreshLayout.this.k();
                    return null;
                case 2:
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    if (smartRefreshLayout.J1.isOpening || !smartRefreshLayout.v(smartRefreshLayout.O0)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.a(RefreshState.PullDownToRefresh);
                    return null;
                case 3:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.v(smartRefreshLayout2.P0)) {
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                        RefreshState refreshState2 = smartRefreshLayout3.J1;
                        if (!refreshState2.isOpening && !refreshState2.isFinishing && (!smartRefreshLayout3.f1 || !smartRefreshLayout3.U0)) {
                            SmartRefreshLayout.this.a(RefreshState.PullUpToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpToLoad);
                    return null;
                case 4:
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (smartRefreshLayout4.J1.isOpening || !smartRefreshLayout4.v(smartRefreshLayout4.O0)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownCanceled);
                        return null;
                    }
                    SmartRefreshLayout.this.a(RefreshState.PullDownCanceled);
                    SmartRefreshLayout.this.k();
                    return null;
                case 5:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (smartRefreshLayout5.v(smartRefreshLayout5.P0)) {
                        SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout6.J1.isOpening && (!smartRefreshLayout6.f1 || !smartRefreshLayout6.U0)) {
                            SmartRefreshLayout.this.a(RefreshState.PullUpCanceled);
                            SmartRefreshLayout.this.k();
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpCanceled);
                    return null;
                case 6:
                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                    if (smartRefreshLayout7.J1.isOpening || !smartRefreshLayout7.v(smartRefreshLayout7.O0)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.a(RefreshState.ReleaseToRefresh);
                    return null;
                case 7:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.v(smartRefreshLayout8.P0)) {
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        RefreshState refreshState3 = smartRefreshLayout9.J1;
                        if (!refreshState3.isOpening && !refreshState3.isFinishing && (!smartRefreshLayout9.f1 || !smartRefreshLayout9.U0)) {
                            SmartRefreshLayout.this.a(RefreshState.ReleaseToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToLoad);
                    return null;
                case 8:
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    if (smartRefreshLayout10.J1.isOpening || !smartRefreshLayout10.v(smartRefreshLayout10.O0)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToTwoLevel);
                        return null;
                    }
                    SmartRefreshLayout.this.a(RefreshState.ReleaseToTwoLevel);
                    return null;
                case 9:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (smartRefreshLayout11.J1.isOpening || !smartRefreshLayout11.v(smartRefreshLayout11.O0)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.a(RefreshState.RefreshReleased);
                    return null;
                case 10:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (smartRefreshLayout12.J1.isOpening || !smartRefreshLayout12.v(smartRefreshLayout12.P0)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.LoadReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.a(RefreshState.LoadReleased);
                    return null;
                case 11:
                    SmartRefreshLayout.this.m();
                    return null;
                case 12:
                    SmartRefreshLayout.this.l();
                    return null;
                case 13:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (smartRefreshLayout13.J1 != RefreshState.Refreshing) {
                        return null;
                    }
                    smartRefreshLayout13.a(RefreshState.RefreshFinish);
                    return null;
                case 14:
                    SmartRefreshLayout smartRefreshLayout14 = SmartRefreshLayout.this;
                    if (smartRefreshLayout14.J1 != RefreshState.Loading) {
                        return null;
                    }
                    smartRefreshLayout14.a(RefreshState.LoadFinish);
                    return null;
                case 15:
                    SmartRefreshLayout.this.a(RefreshState.TwoLevelReleased);
                    return null;
                case 16:
                    SmartRefreshLayout.this.a(RefreshState.TwoLevelFinish);
                    return null;
                case 17:
                    SmartRefreshLayout.this.a(RefreshState.TwoLevel);
                    return null;
                default:
                    return null;
            }
        }

        @Override // com.scwang.smartrefresh.layout.b.i
        public com.scwang.smartrefresh.layout.b.i b(@NonNull com.scwang.smartrefresh.layout.b.h hVar, boolean z) {
            if (hVar.equals(SmartRefreshLayout.this.C1)) {
                SmartRefreshLayout.this.O1 = z;
            } else if (hVar.equals(SmartRefreshLayout.this.D1)) {
                SmartRefreshLayout.this.P1 = z;
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.b.i
        public com.scwang.smartrefresh.layout.b.i b(int i) {
            SmartRefreshLayout.this.s0 = i;
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.b.i
        public com.scwang.smartrefresh.layout.b.i a(boolean z) {
            if (z) {
                a aVar = new a();
                ValueAnimator a2 = a(SmartRefreshLayout.this.getMeasuredHeight());
                if (a2 != null) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    if (a2 == smartRefreshLayout.U1) {
                        a2.setDuration(smartRefreshLayout.s0);
                        a2.addListener(aVar);
                    }
                }
                aVar.onAnimationEnd(null);
            } else if (a(0) == null) {
                SmartRefreshLayout.this.a(RefreshState.None);
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.b.i
        public com.scwang.smartrefresh.layout.b.i a(int i, boolean z) {
            com.scwang.smartrefresh.layout.c.c cVar;
            com.scwang.smartrefresh.layout.c.c cVar2;
            com.scwang.smartrefresh.layout.b.h hVar;
            com.scwang.smartrefresh.layout.b.h hVar2;
            SmartRefreshLayout smartRefreshLayout;
            com.scwang.smartrefresh.layout.b.h hVar3;
            com.scwang.smartrefresh.layout.b.h hVar4;
            com.scwang.smartrefresh.layout.b.h hVar5;
            com.scwang.smartrefresh.layout.b.h hVar6;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            if (smartRefreshLayout2.p0 == i && (((hVar5 = smartRefreshLayout2.C1) == null || !hVar5.a()) && ((hVar6 = SmartRefreshLayout.this.D1) == null || !hVar6.a()))) {
                return this;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int i2 = smartRefreshLayout3.p0;
            smartRefreshLayout3.p0 = i;
            if (z) {
                RefreshState refreshState = smartRefreshLayout3.K1;
                if (refreshState.isDragging || refreshState.isOpening) {
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    int i3 = smartRefreshLayout4.p0;
                    if (i3 > smartRefreshLayout4.s1 * smartRefreshLayout4.A1) {
                        if (smartRefreshLayout4.J1 != RefreshState.ReleaseToTwoLevel) {
                            smartRefreshLayout4.H1.a(RefreshState.ReleaseToRefresh);
                        }
                    } else if ((-i3) <= smartRefreshLayout4.u1 * smartRefreshLayout4.B1 || smartRefreshLayout4.f1) {
                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                        if (smartRefreshLayout5.p0 >= 0 || smartRefreshLayout5.f1) {
                            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                            if (smartRefreshLayout6.p0 > 0) {
                                smartRefreshLayout6.H1.a(RefreshState.PullDownToRefresh);
                            }
                        } else {
                            smartRefreshLayout5.H1.a(RefreshState.PullUpToLoad);
                        }
                    } else {
                        smartRefreshLayout4.H1.a(RefreshState.ReleaseToLoad);
                    }
                }
            }
            SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
            int i4 = 1;
            if (smartRefreshLayout7.E1 != null) {
                Integer num = null;
                if (i >= 0 && (hVar4 = smartRefreshLayout7.C1) != null) {
                    if (smartRefreshLayout7.a(smartRefreshLayout7.S0, hVar4)) {
                        num = Integer.valueOf(i);
                    } else if (i2 < 0) {
                        num = 0;
                    }
                }
                if (i <= 0 && (hVar3 = (smartRefreshLayout = SmartRefreshLayout.this).D1) != null) {
                    if (smartRefreshLayout.a(smartRefreshLayout.T0, hVar3)) {
                        num = Integer.valueOf(i);
                    } else if (i2 > 0) {
                        num = 0;
                    }
                }
                if (num != null) {
                    com.scwang.smartrefresh.layout.b.e eVar = SmartRefreshLayout.this.E1;
                    int intValue = num.intValue();
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    eVar.a(intValue, smartRefreshLayout8.F0, smartRefreshLayout8.G0);
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    boolean z2 = (smartRefreshLayout9.Q0 && (hVar2 = smartRefreshLayout9.C1) != null && hVar2.getSpinnerStyle() == SpinnerStyle.FixedBehind) || SmartRefreshLayout.this.M1 != 0;
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    boolean z3 = (smartRefreshLayout10.R0 && (hVar = smartRefreshLayout10.D1) != null && hVar.getSpinnerStyle() == SpinnerStyle.FixedBehind) || SmartRefreshLayout.this.N1 != 0;
                    if ((z2 && (num.intValue() >= 0 || i2 > 0)) || (z3 && (num.intValue() <= 0 || i2 < 0))) {
                        smartRefreshLayout3.invalidate();
                    }
                }
            }
            if ((i >= 0 || i2 > 0) && SmartRefreshLayout.this.C1 != null) {
                int max = Math.max(i, 0);
                SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                int i5 = smartRefreshLayout11.s1;
                int i6 = (int) (i5 * smartRefreshLayout11.y1);
                float f = (max * 1.0f) / (i5 == 0 ? 1 : i5);
                SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                if (smartRefreshLayout12.v(smartRefreshLayout12.O0) || (SmartRefreshLayout.this.J1 == RefreshState.RefreshFinish && !z)) {
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (i2 != smartRefreshLayout13.p0) {
                        if (smartRefreshLayout13.C1.getSpinnerStyle() == SpinnerStyle.Translate) {
                            SmartRefreshLayout.this.C1.getView().setTranslationY(SmartRefreshLayout.this.p0);
                            SmartRefreshLayout smartRefreshLayout14 = SmartRefreshLayout.this;
                            if (!(smartRefreshLayout14.M1 == 0 || smartRefreshLayout14.F1 == null || smartRefreshLayout14.a(smartRefreshLayout14.S0, smartRefreshLayout14.C1))) {
                                smartRefreshLayout3.invalidate();
                            }
                        } else if (SmartRefreshLayout.this.C1.getSpinnerStyle() == SpinnerStyle.Scale) {
                            SmartRefreshLayout.this.C1.getView().requestLayout();
                        }
                        SmartRefreshLayout.this.C1.a(z, f, max, i5, i6);
                    }
                    if (z && SmartRefreshLayout.this.C1.a()) {
                        int i7 = (int) SmartRefreshLayout.this.x0;
                        int width = smartRefreshLayout3.getWidth();
                        SmartRefreshLayout.this.C1.a(SmartRefreshLayout.this.x0 / (width == 0 ? 1 : width), i7, width);
                    }
                }
                SmartRefreshLayout smartRefreshLayout15 = SmartRefreshLayout.this;
                if (!(i2 == smartRefreshLayout15.p0 || (cVar2 = smartRefreshLayout15.l1) == null)) {
                    com.scwang.smartrefresh.layout.b.h hVar7 = smartRefreshLayout15.C1;
                    if (hVar7 instanceof com.scwang.smartrefresh.layout.b.g) {
                        cVar2.a((com.scwang.smartrefresh.layout.b.g) hVar7, z, f, max, i5, i6);
                    }
                }
            }
            if ((i <= 0 || i2 < 0) && SmartRefreshLayout.this.D1 != null) {
                int i8 = -Math.min(i, 0);
                SmartRefreshLayout smartRefreshLayout16 = SmartRefreshLayout.this;
                int i9 = smartRefreshLayout16.u1;
                int i10 = (int) (i9 * smartRefreshLayout16.z1);
                float f2 = (i8 * 1.0f) / (i9 == 0 ? 1 : i9);
                SmartRefreshLayout smartRefreshLayout17 = SmartRefreshLayout.this;
                if (smartRefreshLayout17.v(smartRefreshLayout17.P0) || (SmartRefreshLayout.this.J1 == RefreshState.LoadFinish && !z)) {
                    SmartRefreshLayout smartRefreshLayout18 = SmartRefreshLayout.this;
                    if (i2 != smartRefreshLayout18.p0) {
                        if (smartRefreshLayout18.D1.getSpinnerStyle() == SpinnerStyle.Translate) {
                            SmartRefreshLayout.this.D1.getView().setTranslationY(SmartRefreshLayout.this.p0);
                            SmartRefreshLayout smartRefreshLayout19 = SmartRefreshLayout.this;
                            if (!(smartRefreshLayout19.N1 == 0 || smartRefreshLayout19.F1 == null || smartRefreshLayout19.a(smartRefreshLayout19.T0, smartRefreshLayout19.D1))) {
                                smartRefreshLayout3.invalidate();
                            }
                        } else if (SmartRefreshLayout.this.D1.getSpinnerStyle() == SpinnerStyle.Scale) {
                            SmartRefreshLayout.this.D1.getView().requestLayout();
                        }
                        SmartRefreshLayout.this.D1.a(z, f2, i8, i9, i10);
                    }
                    if (z && SmartRefreshLayout.this.D1.a()) {
                        int i11 = (int) SmartRefreshLayout.this.x0;
                        int width2 = smartRefreshLayout3.getWidth();
                        float f3 = SmartRefreshLayout.this.x0;
                        if (width2 != 0) {
                            i4 = width2;
                        }
                        SmartRefreshLayout.this.D1.a(f3 / i4, i11, width2);
                    }
                }
                SmartRefreshLayout smartRefreshLayout20 = SmartRefreshLayout.this;
                if (!(i2 == smartRefreshLayout20.p0 || (cVar = smartRefreshLayout20.l1) == null)) {
                    com.scwang.smartrefresh.layout.b.h hVar8 = smartRefreshLayout20.D1;
                    if (hVar8 instanceof com.scwang.smartrefresh.layout.b.f) {
                        cVar.a((com.scwang.smartrefresh.layout.b.f) hVar8, z, f2, i8, i9, i10);
                    }
                }
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.b.i
        public ValueAnimator a(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.a(i, 0, smartRefreshLayout.M0, smartRefreshLayout.t0);
        }

        @Override // com.scwang.smartrefresh.layout.b.i
        public com.scwang.smartrefresh.layout.b.i a(@NonNull com.scwang.smartrefresh.layout.b.h hVar, int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.F1 == null && i != 0) {
                smartRefreshLayout.F1 = new Paint();
            }
            if (hVar.equals(SmartRefreshLayout.this.C1)) {
                SmartRefreshLayout.this.M1 = i;
            } else if (hVar.equals(SmartRefreshLayout.this.D1)) {
                SmartRefreshLayout.this.N1 = i;
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.b.i
        public com.scwang.smartrefresh.layout.b.i a(@NonNull com.scwang.smartrefresh.layout.b.h hVar, boolean z) {
            if (hVar.equals(SmartRefreshLayout.this.C1)) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.h1) {
                    smartRefreshLayout.h1 = true;
                    smartRefreshLayout.S0 = z;
                }
            } else if (hVar.equals(SmartRefreshLayout.this.D1)) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                if (!smartRefreshLayout2.i1) {
                    smartRefreshLayout2.i1 = true;
                    smartRefreshLayout2.T0 = z;
                }
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.b.i
        public com.scwang.smartrefresh.layout.b.i a(@NonNull com.scwang.smartrefresh.layout.b.h hVar) {
            if (hVar.equals(SmartRefreshLayout.this.C1)) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                DimensionStatus dimensionStatus = smartRefreshLayout.t1;
                if (dimensionStatus.notified) {
                    smartRefreshLayout.t1 = dimensionStatus.unNotify();
                }
            } else if (hVar.equals(SmartRefreshLayout.this.D1)) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                DimensionStatus dimensionStatus2 = smartRefreshLayout2.v1;
                if (dimensionStatus2.notified) {
                    smartRefreshLayout2.v1 = dimensionStatus2.unNotify();
                }
            }
            return this;
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public static void setDefaultRefreshFooterCreator(@NonNull com.scwang.smartrefresh.layout.b.a aVar) {
        V1 = aVar;
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull com.scwang.smartrefresh.layout.b.b bVar) {
        W1 = bVar;
    }

    public static void setDefaultRefreshInitializer(@NonNull com.scwang.smartrefresh.layout.b.c cVar) {
        X1 = cVar;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public void computeScroll() {
        float f2;
        this.K0.getCurrY();
        if (this.K0.computeScrollOffset()) {
            int finalY = this.K0.getFinalY();
            if ((finalY >= 0 || !this.O0 || !this.E1.b()) && (finalY <= 0 || !this.P0 || !this.E1.c())) {
                this.R1 = true;
                invalidate();
                return;
            }
            if (this.R1) {
                if (Build.VERSION.SDK_INT >= 14) {
                    f2 = finalY > 0 ? -this.K0.getCurrVelocity() : this.K0.getCurrVelocity();
                } else {
                    f2 = ((this.K0.getCurrY() - finalY) * 1.0f) / Math.max(this.K0.getDuration() - this.K0.timePassed(), 1);
                }
                j(f2);
            }
            this.K0.forceFinished(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c2, code lost:
        if (r4.isFinishing == false) goto L_0x00ca;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c8, code lost:
        if (r22.J1.isHeader == false) goto L_0x00ca;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d6, code lost:
        if (r4.isFinishing == false) goto L_0x00e0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00dc, code lost:
        if (r22.J1.isFooter == false) goto L_0x00e0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x010a, code lost:
        if (r6 != 3) goto L_0x0305;
     */
    /* JADX WARN: Removed duplicated region for block: B:194:0x029a  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r23) {
        /*
            Method dump skipped, instructions count: 847
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j2) {
        Paint paint;
        Paint paint2;
        com.scwang.smartrefresh.layout.b.e eVar = this.E1;
        View view2 = eVar != null ? eVar.getView() : null;
        com.scwang.smartrefresh.layout.b.h hVar = this.C1;
        if (hVar != null && hVar.getView() == view) {
            if (!v(this.O0) || (!this.V0 && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int max = Math.max(view2.getTop() + view2.getPaddingTop() + this.p0, view.getTop());
                int i2 = this.M1;
                if (!(i2 == 0 || (paint2 = this.F1) == null)) {
                    paint2.setColor(i2);
                    if (this.C1.getSpinnerStyle() == SpinnerStyle.Scale) {
                        max = view.getBottom();
                    } else if (this.C1.getSpinnerStyle() == SpinnerStyle.Translate) {
                        max = view.getBottom() + this.p0;
                    }
                    canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), max, this.F1);
                }
                if (this.Q0 && this.C1.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j2);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        com.scwang.smartrefresh.layout.b.h hVar2 = this.D1;
        if (hVar2 != null && hVar2.getView() == view) {
            if (!v(this.P0) || (!this.V0 && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int min = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.p0, view.getBottom());
                int i3 = this.N1;
                if (!(i3 == 0 || (paint = this.F1) == null)) {
                    paint.setColor(i3);
                    if (this.D1.getSpinnerStyle() == SpinnerStyle.Scale) {
                        min = view.getTop();
                    } else if (this.D1.getSpinnerStyle() == SpinnerStyle.Translate) {
                        min = view.getTop() + this.p0;
                    }
                    canvas.drawRect(view.getLeft(), min, view.getRight(), view.getBottom(), this.F1);
                }
                if (this.R0 && this.D1.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), min, view.getRight(), view.getBottom());
                    boolean drawChild2 = super.drawChild(canvas, view, j2);
                    canvas.restore();
                    return drawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j2);
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    @NonNull
    public SmartRefreshLayout getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup, androidx.core.view.w
    public int getNestedScrollAxes() {
        return this.r1.a();
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    @Nullable
    public com.scwang.smartrefresh.layout.b.f getRefreshFooter() {
        com.scwang.smartrefresh.layout.b.h hVar = this.D1;
        if (hVar instanceof com.scwang.smartrefresh.layout.b.f) {
            return (com.scwang.smartrefresh.layout.b.f) hVar;
        }
        return null;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    @Nullable
    public com.scwang.smartrefresh.layout.b.g getRefreshHeader() {
        com.scwang.smartrefresh.layout.b.h hVar = this.C1;
        if (hVar instanceof com.scwang.smartrefresh.layout.b.g) {
            return (com.scwang.smartrefresh.layout.b.g) hVar;
        }
        return null;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    @NonNull
    public RefreshState getState() {
        return this.J1;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.q1.b();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        com.scwang.smartrefresh.layout.b.h hVar;
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            if (this.G1 == null) {
                this.G1 = new Handler();
            }
            List<com.scwang.smartrefresh.layout.d.a> list = this.I1;
            View view = null;
            if (list != null) {
                for (com.scwang.smartrefresh.layout.d.a aVar : list) {
                    this.G1.postDelayed(aVar, aVar.o0);
                }
                this.I1.clear();
                this.I1 = null;
            }
            if (this.C1 == null) {
                com.scwang.smartrefresh.layout.b.b bVar = W1;
                if (bVar != null) {
                    a(bVar.a(getContext(), this));
                } else {
                    a(new BezierRadarHeader(getContext()));
                }
            }
            if (this.D1 == null) {
                com.scwang.smartrefresh.layout.b.a aVar2 = V1;
                if (aVar2 != null) {
                    a(aVar2.a(getContext(), this));
                } else {
                    boolean z = this.P0;
                    a(new BallPulseFooter(getContext()));
                    this.P0 = z;
                }
            } else {
                this.P0 = this.P0 || !this.g1;
            }
            if (this.E1 == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    com.scwang.smartrefresh.layout.b.h hVar2 = this.C1;
                    if ((hVar2 == null || childAt != hVar2.getView()) && ((hVar = this.D1) == null || childAt != hVar.getView())) {
                        this.E1 = new com.scwang.smartrefresh.layout.impl.a(childAt);
                    }
                }
            }
            if (this.E1 == null) {
                int b2 = com.scwang.smartrefresh.layout.d.b.b(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R.string.srl_content_empty);
                super.addView(textView, -1, -1);
                this.E1 = new com.scwang.smartrefresh.layout.impl.a(textView);
                this.E1.getView().setPadding(b2, b2, b2, b2);
            }
            int i3 = this.D0;
            View findViewById = i3 > 0 ? findViewById(i3) : null;
            int i4 = this.E0;
            if (i4 > 0) {
                view = findViewById(i4);
            }
            this.E1.a(this.m1);
            this.E1.b(this.c1);
            this.E1.a(this.H1, findViewById, view);
            if (this.p0 != 0) {
                a(RefreshState.None);
                com.scwang.smartrefresh.layout.b.e eVar = this.E1;
                this.p0 = 0;
                eVar.a(0, this.F0, this.G0);
            }
        }
        int[] iArr = this.N0;
        if (iArr != null) {
            com.scwang.smartrefresh.layout.b.h hVar3 = this.C1;
            if (hVar3 != null) {
                hVar3.setPrimaryColors(iArr);
            }
            com.scwang.smartrefresh.layout.b.h hVar4 = this.D1;
            if (hVar4 != null) {
                hVar4.setPrimaryColors(this.N0);
            }
        }
        com.scwang.smartrefresh.layout.b.e eVar2 = this.E1;
        if (eVar2 != null) {
            super.bringChildToFront(eVar2.getView());
        }
        com.scwang.smartrefresh.layout.b.h hVar5 = this.C1;
        if (!(hVar5 == null || hVar5.getSpinnerStyle() == SpinnerStyle.FixedBehind)) {
            super.bringChildToFront(this.C1.getView());
        }
        com.scwang.smartrefresh.layout.b.h hVar6 = this.D1;
        if (!(hVar6 == null || hVar6.getSpinnerStyle() == SpinnerStyle.FixedBehind)) {
            super.bringChildToFront(this.D1.getView());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H1.a(0, true);
        a(RefreshState.None);
        Handler handler = this.G1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.G1 = null;
        }
        List<com.scwang.smartrefresh.layout.d.a> list = this.I1;
        if (list != null) {
            list.clear();
            this.I1 = null;
        }
        this.g1 = true;
        this.T1 = null;
        ValueAnimator valueAnimator = this.U1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.U1.removeAllUpdateListeners();
            this.U1.cancel();
            this.U1 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onFinishInflate() {
        /*
            r11 = this;
            super.onFinishInflate()
            int r0 = super.getChildCount()
            r1 = 3
            if (r0 > r1) goto L_0x009e
            r2 = -1
            r3 = 0
            r4 = 0
            r5 = -1
            r6 = 0
        L_0x000f:
            r7 = 2
            r8 = 1
            if (r4 >= r0) goto L_0x0033
            android.view.View r9 = super.getChildAt(r4)
            boolean r10 = com.scwang.smartrefresh.layout.d.e.a(r9)
            if (r10 == 0) goto L_0x0024
            if (r6 < r7) goto L_0x0021
            if (r4 != r8) goto L_0x0024
        L_0x0021:
            r5 = r4
            r6 = 2
            goto L_0x0030
        L_0x0024:
            boolean r7 = r9 instanceof com.scwang.smartrefresh.layout.b.h
            if (r7 != 0) goto L_0x0030
            if (r6 >= r8) goto L_0x0030
            if (r4 <= 0) goto L_0x002d
            goto L_0x002e
        L_0x002d:
            r8 = 0
        L_0x002e:
            r5 = r4
            r6 = r8
        L_0x0030:
            int r4 = r4 + 1
            goto L_0x000f
        L_0x0033:
            if (r5 < 0) goto L_0x004d
            com.scwang.smartrefresh.layout.impl.a r4 = new com.scwang.smartrefresh.layout.impl.a
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.E1 = r4
            if (r5 != r8) goto L_0x0048
            if (r0 != r1) goto L_0x0046
            r1 = 0
            goto L_0x004f
        L_0x0046:
            r1 = 0
            goto L_0x004e
        L_0x0048:
            if (r0 != r7) goto L_0x004d
            r1 = -1
            r7 = 1
            goto L_0x004f
        L_0x004d:
            r1 = -1
        L_0x004e:
            r7 = -1
        L_0x004f:
            r4 = 0
        L_0x0050:
            if (r4 >= r0) goto L_0x009d
            android.view.View r5 = super.getChildAt(r4)
            if (r4 == r1) goto L_0x008b
            if (r4 == r7) goto L_0x0065
            if (r1 != r2) goto L_0x0065
            com.scwang.smartrefresh.layout.b.h r6 = r11.C1
            if (r6 != 0) goto L_0x0065
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.b.g
            if (r6 == 0) goto L_0x0065
            goto L_0x008b
        L_0x0065:
            if (r4 == r7) goto L_0x006d
            if (r7 != r2) goto L_0x009a
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.b.f
            if (r6 == 0) goto L_0x009a
        L_0x006d:
            boolean r6 = r11.P0
            if (r6 != 0) goto L_0x0078
            boolean r6 = r11.g1
            if (r6 != 0) goto L_0x0076
            goto L_0x0078
        L_0x0076:
            r6 = 0
            goto L_0x0079
        L_0x0078:
            r6 = 1
        L_0x0079:
            r11.P0 = r6
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.b.f
            if (r6 == 0) goto L_0x0082
            com.scwang.smartrefresh.layout.b.f r5 = (com.scwang.smartrefresh.layout.b.f) r5
            goto L_0x0088
        L_0x0082:
            com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper r6 = new com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper
            r6.<init>(r5)
            r5 = r6
        L_0x0088:
            r11.D1 = r5
            goto L_0x009a
        L_0x008b:
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.b.g
            if (r6 == 0) goto L_0x0092
            com.scwang.smartrefresh.layout.b.g r5 = (com.scwang.smartrefresh.layout.b.g) r5
            goto L_0x0098
        L_0x0092:
            com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper r6 = new com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper
            r6.<init>(r5)
            r5 = r6
        L_0x0098:
            r11.C1 = r5
        L_0x009a:
            int r4 = r4 + 1
            goto L_0x0050
        L_0x009d:
            return
        L_0x009e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "最多只支持3个子View，Most only support three sub view"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.onFinishInflate():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = super.getChildAt(i7);
            if (!(childAt.getVisibility() == 8 || childAt.getTag(R.string.srl_component_falsify) == childAt)) {
                com.scwang.smartrefresh.layout.b.e eVar = this.E1;
                boolean z2 = true;
                if (eVar != null && eVar.getView() == childAt) {
                    boolean z3 = isInEditMode() && this.V0 && v(this.O0) && this.C1 != null;
                    View view = this.E1.getView();
                    LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                    int i8 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft;
                    int i9 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i8;
                    int measuredHeight = view.getMeasuredHeight() + i9;
                    if (z3 && a(this.S0, this.C1)) {
                        int i10 = this.s1;
                        i9 += i10;
                        measuredHeight += i10;
                    }
                    view.layout(i8, i9, measuredWidth, measuredHeight);
                }
                com.scwang.smartrefresh.layout.b.h hVar = this.C1;
                if (hVar != null && hVar.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.V0 && v(this.O0);
                    View view2 = this.C1.getView();
                    LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
                    int i11 = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                    int i12 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + this.w1;
                    int measuredWidth2 = view2.getMeasuredWidth() + i11;
                    int measuredHeight2 = view2.getMeasuredHeight() + i12;
                    if (!z4 && this.C1.getSpinnerStyle() == SpinnerStyle.Translate) {
                        int i13 = this.s1;
                        i12 -= i13;
                        measuredHeight2 -= i13;
                    }
                    view2.layout(i11, i12, measuredWidth2, measuredHeight2);
                }
                com.scwang.smartrefresh.layout.b.h hVar2 = this.D1;
                if (hVar2 != null && hVar2.getView() == childAt) {
                    if (!isInEditMode() || !this.V0 || !v(this.P0)) {
                        z2 = false;
                    }
                    View view3 = this.D1.getView();
                    LayoutParams layoutParams3 = (LayoutParams) view3.getLayoutParams();
                    SpinnerStyle spinnerStyle = this.D1.getSpinnerStyle();
                    int i14 = ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin;
                    int measuredHeight3 = ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin + getMeasuredHeight();
                    int i15 = this.x1;
                    int i16 = measuredHeight3 - i15;
                    if (spinnerStyle == SpinnerStyle.MatchLayout) {
                        i16 = ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin - i15;
                    } else {
                        if (z2 || spinnerStyle == SpinnerStyle.FixedFront || spinnerStyle == SpinnerStyle.FixedBehind) {
                            i6 = this.u1;
                        } else if (spinnerStyle == SpinnerStyle.Scale && this.p0 < 0) {
                            i6 = Math.max(v(this.P0) ? -this.p0 : 0, 0);
                        }
                        i16 -= i6;
                    }
                    view3.layout(i14, i16, view3.getMeasuredWidth() + i14, view3.getMeasuredHeight() + i16);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 760
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public boolean onNestedFling(@NonNull View view, float f2, float f3, boolean z) {
        return this.q1.a(f2, f3, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public boolean onNestedPreFling(@NonNull View view, float f2, float f3) {
        return (this.Q1 && f3 > 0.0f) || a(Float.valueOf(-f3)) || this.q1.a(f2, f3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onNestedPreScroll(@NonNull View view, int i2, int i3, @NonNull int[] iArr) {
        int i4;
        int i5 = this.n1;
        if (i3 * i5 > 0) {
            if (Math.abs(i3) > Math.abs(this.n1)) {
                i4 = this.n1;
                this.n1 = 0;
            } else {
                this.n1 -= i3;
                i4 = i3;
            }
            k(this.n1);
        } else if (i3 <= 0 || !this.Q1) {
            i4 = 0;
        } else {
            this.n1 = i5 - i3;
            k(this.n1);
            i4 = i3;
        }
        this.q1.a(i2, i3 - i4, iArr, null);
        iArr[1] = iArr[1] + i4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onNestedScroll(@NonNull View view, int i2, int i3, int i4, int i5) {
        this.q1.a(i2, i3, i4, i5, this.p1);
        int i6 = i5 + this.p1[1];
        if (i6 != 0 && ((i6 < 0 && this.O0) || (i6 > 0 && this.P0))) {
            RefreshState refreshState = this.K1;
            if (refreshState == RefreshState.None || refreshState.isOpening) {
                this.H1.a(i6 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
            }
            int i7 = this.n1 - i6;
            this.n1 = i7;
            k(i7);
        }
        if (this.Q1 && i3 < 0) {
            this.Q1 = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i2) {
        this.r1.a(view, view2, i2);
        this.q1.b(i2 & 2);
        this.n1 = this.p0;
        this.o1 = true;
        f(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i2) {
        return (isEnabled() && isNestedScrollingEnabled() && (i2 & 2) != 0) && (this.O0 || this.P0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onStopNestedScroll(@NonNull View view) {
        this.r1.a(view);
        this.o1 = false;
        this.n1 = 0;
        j();
        this.q1.d();
    }

    @Override // android.view.View
    public boolean post(@NonNull Runnable runnable) {
        Handler handler = this.G1;
        if (handler != null) {
            return handler.post(new com.scwang.smartrefresh.layout.d.a(runnable, 0L));
        }
        List<com.scwang.smartrefresh.layout.d.a> list = this.I1;
        if (list == null) {
            list = new ArrayList<>();
        }
        this.I1 = list;
        this.I1.add(new com.scwang.smartrefresh.layout.d.a(runnable, 0L));
        return false;
    }

    @Override // android.view.View
    public boolean postDelayed(@NonNull Runnable runnable, long j2) {
        if (j2 == 0) {
            new com.scwang.smartrefresh.layout.d.a(runnable, 0L).run();
            return true;
        }
        Handler handler = this.G1;
        if (handler != null) {
            return handler.postDelayed(new com.scwang.smartrefresh.layout.d.a(runnable, 0L), j2);
        }
        List<com.scwang.smartrefresh.layout.d.a> list = this.I1;
        if (list == null) {
            list = new ArrayList<>();
        }
        this.I1 = list;
        this.I1.add(new com.scwang.smartrefresh.layout.d.a(runnable, j2));
        return false;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public com.scwang.smartrefresh.layout.b.j q(boolean z) {
        this.U0 = z;
        return this;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.q1.a(z);
    }

    protected void setStateDirectLoading(boolean z) {
        if (this.J1 != RefreshState.Loading) {
            this.L1 = System.currentTimeMillis();
            this.Q1 = true;
            a(RefreshState.Loading);
            com.scwang.smartrefresh.layout.c.b bVar = this.k1;
            if (bVar != null) {
                if (z) {
                    bVar.b(this);
                }
            } else if (this.l1 == null) {
                e(2000);
            }
            com.scwang.smartrefresh.layout.b.h hVar = this.D1;
            if (hVar != null) {
                int i2 = this.u1;
                hVar.a(this, i2, (int) (this.z1 * i2));
            }
            com.scwang.smartrefresh.layout.c.c cVar = this.l1;
            if (cVar != null && (this.D1 instanceof com.scwang.smartrefresh.layout.b.f)) {
                if (cVar != null && z) {
                    cVar.b(this);
                }
                int i3 = this.u1;
                this.l1.a((com.scwang.smartrefresh.layout.b.f) this.D1, i3, (int) (this.z1 * i3));
            }
        }
    }

    protected void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.J1;
        if (refreshState2.isDragging && refreshState2.isHeader != refreshState.isHeader) {
            a(RefreshState.None);
        }
        if (this.K1 != refreshState) {
            this.K1 = refreshState;
        }
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public com.scwang.smartrefresh.layout.b.j u(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    protected boolean v(boolean z) {
        return z && !this.Z0;
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    protected void j(float f2) {
        RefreshState refreshState;
        if (this.U1 != null) {
            return;
        }
        if (f2 > 0.0f && ((refreshState = this.J1) == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel)) {
            this.T1 = new k(f2, this.s1);
        } else if (f2 < 0.0f && (this.J1 == RefreshState.Loading || ((this.U0 && this.f1 && v(this.P0)) || (this.Y0 && !this.f1 && v(this.P0) && this.J1 != RefreshState.Refreshing)))) {
            this.T1 = new k(f2, -this.u1);
        } else if (this.p0 == 0 && this.W0) {
            this.T1 = new k(f2, 0);
        }
    }

    protected void k() {
        RefreshState refreshState = this.J1;
        RefreshState refreshState2 = RefreshState.None;
        if (refreshState != refreshState2 && this.p0 == 0) {
            a(refreshState2);
        }
        if (this.p0 != 0) {
            this.H1.a(0);
        }
    }

    protected void l() {
        b bVar = new b();
        a(RefreshState.LoadReleased);
        ValueAnimator a2 = this.H1.a(-this.u1);
        if (a2 != null) {
            a2.addListener(bVar);
        }
        com.scwang.smartrefresh.layout.b.h hVar = this.D1;
        if (hVar != null) {
            int i2 = this.u1;
            hVar.b(this, i2, (int) (this.z1 * i2));
        }
        com.scwang.smartrefresh.layout.c.c cVar = this.l1;
        if (cVar != null) {
            com.scwang.smartrefresh.layout.b.h hVar2 = this.D1;
            if (hVar2 instanceof com.scwang.smartrefresh.layout.b.f) {
                int i3 = this.u1;
                cVar.b((com.scwang.smartrefresh.layout.b.f) hVar2, i3, (int) (this.z1 * i3));
            }
        }
        if (a2 == null) {
            bVar.onAnimationEnd(null);
        }
    }

    protected void m() {
        c cVar = new c();
        a(RefreshState.RefreshReleased);
        ValueAnimator a2 = this.H1.a(this.s1);
        if (a2 != null) {
            a2.addListener(cVar);
        }
        com.scwang.smartrefresh.layout.b.h hVar = this.C1;
        if (hVar != null) {
            int i2 = this.s1;
            hVar.b(this, i2, (int) (this.y1 * i2));
        }
        com.scwang.smartrefresh.layout.c.c cVar2 = this.l1;
        if (cVar2 != null) {
            com.scwang.smartrefresh.layout.b.h hVar2 = this.C1;
            if (hVar2 instanceof com.scwang.smartrefresh.layout.b.g) {
                int i3 = this.s1;
                cVar2.a((com.scwang.smartrefresh.layout.b.g) hVar2, i3, (int) (this.y1 * i3));
            }
        }
        if (a2 == null) {
            cVar.onAnimationEnd(null);
        }
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout n(boolean z) {
        this.Q0 = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout o(boolean z) {
        this.a1 = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout p(boolean z) {
        this.R0 = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout r(boolean z) {
        this.b1 = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout s(boolean z) {
        this.g1 = true;
        this.P0 = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout setPrimaryColors(@ColorInt int... iArr) {
        com.scwang.smartrefresh.layout.b.h hVar = this.C1;
        if (hVar != null) {
            hVar.setPrimaryColors(iArr);
        }
        com.scwang.smartrefresh.layout.b.h hVar2 = this.D1;
        if (hVar2 != null) {
            hVar2.setPrimaryColors(iArr);
        }
        this.N0 = iArr;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    @Deprecated
    public SmartRefreshLayout t(boolean z) {
        this.U0 = z;
        return this;
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.s0 = m.f.f1745c;
        this.t0 = m.f.f1745c;
        this.z0 = 0.5f;
        this.A0 = 'n';
        this.D0 = -1;
        this.E0 = -1;
        this.F0 = -1;
        this.G0 = -1;
        this.O0 = true;
        this.P0 = false;
        this.Q0 = true;
        this.R0 = true;
        this.S0 = true;
        this.T0 = true;
        this.U0 = false;
        this.V0 = true;
        this.W0 = true;
        this.X0 = false;
        this.Y0 = true;
        this.Z0 = false;
        this.a1 = true;
        this.b1 = true;
        this.c1 = true;
        this.d1 = false;
        this.e1 = false;
        this.f1 = false;
        this.g1 = false;
        this.h1 = false;
        this.i1 = false;
        this.p1 = new int[2];
        this.q1 = new t(this);
        this.r1 = new x(this);
        DimensionStatus dimensionStatus = DimensionStatus.DefaultUnNotify;
        this.t1 = dimensionStatus;
        this.v1 = dimensionStatus;
        this.y1 = 2.5f;
        this.z1 = 2.5f;
        this.A1 = 1.0f;
        this.B1 = 1.0f;
        this.H1 = new m();
        RefreshState refreshState = RefreshState.None;
        this.J1 = refreshState;
        this.K1 = refreshState;
        this.L1 = 0L;
        this.M1 = 0;
        this.N1 = 0;
        this.Q1 = false;
        this.R1 = false;
        this.S1 = null;
        super.setClipToPadding(false);
        com.scwang.smartrefresh.layout.d.b bVar = new com.scwang.smartrefresh.layout.d.b();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.K0 = new Scroller(context);
        this.L0 = VelocityTracker.obtain();
        this.u0 = context.getResources().getDisplayMetrics().heightPixels;
        this.M0 = new com.scwang.smartrefresh.layout.d.f();
        this.o0 = viewConfiguration.getScaledTouchSlop();
        this.H0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.I0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.u1 = bVar.a(60.0f);
        this.s1 = bVar.a(100.0f);
        this.q1.a(true);
        com.scwang.smartrefresh.layout.b.c cVar = X1;
        if (cVar != null) {
            cVar.a(context, this);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SmartRefreshLayout);
        t tVar = this.q1;
        tVar.a(obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableNestedScrolling, tVar.b()));
        this.z0 = obtainStyledAttributes.getFloat(R.styleable.SmartRefreshLayout_srlDragRate, this.z0);
        this.y1 = obtainStyledAttributes.getFloat(R.styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.y1);
        this.z1 = obtainStyledAttributes.getFloat(R.styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.z1);
        this.A1 = obtainStyledAttributes.getFloat(R.styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.A1);
        this.B1 = obtainStyledAttributes.getFloat(R.styleable.SmartRefreshLayout_srlFooterTriggerRate, this.B1);
        this.O0 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableRefresh, this.O0);
        this.t0 = obtainStyledAttributes.getInt(R.styleable.SmartRefreshLayout_srlReboundDuration, this.t0);
        this.P0 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableLoadMore, this.P0);
        this.s1 = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlHeaderHeight, this.s1);
        this.u1 = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlFooterHeight, this.u1);
        this.w1 = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlHeaderInsetStart, this.w1);
        this.x1 = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlFooterInsetStart, this.x1);
        this.d1 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.d1);
        this.e1 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.e1);
        this.S0 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.S0);
        this.T0 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent, this.T0);
        this.V0 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.V0);
        this.Y0 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.Y0);
        this.W0 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.W0);
        this.Z0 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.Z0);
        this.a1 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.a1);
        this.b1 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.b1);
        this.c1 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.c1);
        this.U0 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.U0);
        this.U0 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, this.U0);
        this.Q0 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.Q0);
        this.R0 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.R0);
        this.X0 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.X0);
        this.D0 = obtainStyledAttributes.getResourceId(R.styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.D0);
        this.E0 = obtainStyledAttributes.getResourceId(R.styleable.SmartRefreshLayout_srlFixedFooterViewId, this.E0);
        this.F0 = obtainStyledAttributes.getResourceId(R.styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.F0);
        this.G0 = obtainStyledAttributes.getResourceId(R.styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.G0);
        this.g1 = this.g1 || obtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_srlEnableLoadMore);
        this.h1 = this.h1 || obtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent);
        this.i1 = this.i1 || obtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent);
        this.t1 = obtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) ? DimensionStatus.XmlLayoutUnNotify : this.t1;
        this.v1 = obtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) ? DimensionStatus.XmlLayoutUnNotify : this.v1;
        int color = obtainStyledAttributes.getColor(R.styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = obtainStyledAttributes.getColor(R.styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.N0 = new int[]{color2, color};
            } else {
                this.N0 = new int[]{color2};
            }
        } else if (color != 0) {
            this.N0 = new int[]{0, color};
        }
        if (this.Z0 && !obtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_srlEnableOverScrollDrag)) {
            this.X0 = true;
        }
        if (this.X0 && !this.g1 && !this.P0) {
            this.P0 = true;
        }
        obtainStyledAttributes.recycle();
    }

    protected boolean f(int i2) {
        if (i2 == 0) {
            if (this.U1 != null) {
                RefreshState refreshState = this.J1;
                if (refreshState.isFinishing || refreshState == RefreshState.TwoLevelReleased) {
                    return true;
                }
                if (refreshState == RefreshState.PullDownCanceled) {
                    this.H1.a(RefreshState.PullDownToRefresh);
                } else if (refreshState == RefreshState.PullUpCanceled) {
                    this.H1.a(RefreshState.PullUpToLoad);
                }
                this.U1.cancel();
                this.U1 = null;
            }
            this.T1 = null;
        }
        return this.U1 != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout h(float f2) {
        this.z0 = f2;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout i(float f2) {
        if (this.t1.canReplaceWith(DimensionStatus.CodeExact)) {
            this.s1 = com.scwang.smartrefresh.layout.d.b.b(f2);
            this.t1 = DimensionStatus.CodeExactUnNotify;
            com.scwang.smartrefresh.layout.b.h hVar = this.C1;
            if (hVar != null) {
                hVar.getView().requestLayout();
            }
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout c(float f2) {
        if (this.v1.canReplaceWith(DimensionStatus.CodeExact)) {
            this.u1 = com.scwang.smartrefresh.layout.d.b.b(f2);
            this.v1 = DimensionStatus.CodeExactUnNotify;
            com.scwang.smartrefresh.layout.b.h hVar = this.D1;
            if (hVar != null) {
                hVar.getView().requestLayout();
            }
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout e(float f2) {
        this.x1 = com.scwang.smartrefresh.layout.d.b.b(f2);
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout g(float f2) {
        this.A1 = f2;
        return this;
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout h(boolean z) {
        this.O0 = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout e(boolean z) {
        long currentTimeMillis = System.currentTimeMillis() - this.L1;
        int i2 = 0;
        if (z) {
            i2 = Math.min(Math.max(0, 300 - ((int) currentTimeMillis)), (int) tv.danmaku.ijk.media.player.h.i);
        }
        return a(i2, z);
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout g(boolean z) {
        this.X0 = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public boolean h() {
        int i2 = this.G1 == null ? 400 : 0;
        int i3 = this.t0;
        int i4 = this.s1;
        float f2 = ((this.y1 / 2.0f) + 0.5f) * i4 * 1.0f;
        if (i4 == 0) {
            i4 = 1;
        }
        return b(i2, i3, f2 / i4, true);
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout b(float f2) {
        this.B1 = f2;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout d(float f2) {
        this.y1 = f2;
        com.scwang.smartrefresh.layout.b.h hVar = this.C1;
        if (hVar == null || this.G1 == null) {
            this.t1 = this.t1.unNotify();
        } else {
            com.scwang.smartrefresh.layout.b.i iVar = this.H1;
            int i2 = this.s1;
            hVar.a(iVar, i2, (int) (this.y1 * i2));
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout g() {
        return d(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.L1))), (int) tv.danmaku.ijk.media.player.h.i));
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout b(int i2) {
        this.t0 = i2;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout e(int i2) {
        return a(i2, true, false);
    }

    protected void k(float f2) {
        RefreshState refreshState;
        float f3 = (!this.o1 || this.c1 || f2 >= 0.0f || this.E1.c()) ? f2 : 0.0f;
        if (this.J1 == RefreshState.TwoLevel && f3 > 0.0f) {
            this.H1.a(Math.min((int) f3, getMeasuredHeight()), true);
        } else if (this.J1 == RefreshState.Refreshing && f3 >= 0.0f) {
            int i2 = this.s1;
            if (f3 < i2) {
                this.H1.a((int) f3, true);
            } else {
                double d2 = (this.y1 - 1.0f) * i2;
                int max = Math.max((this.u0 * 4) / 3, getHeight());
                int i3 = this.s1;
                double d3 = max - i3;
                double max2 = Math.max(0.0f, (f3 - i3) * this.z0);
                double d4 = -max2;
                if (d3 == 0.0d) {
                    d3 = 1.0d;
                }
                this.H1.a(((int) Math.min(d2 * (1.0d - Math.pow(100.0d, d4 / d3)), max2)) + this.s1, true);
            }
        } else if (f3 < 0.0f && (this.J1 == RefreshState.Loading || ((this.U0 && this.f1 && v(this.P0)) || (this.Y0 && !this.f1 && v(this.P0))))) {
            int i4 = this.u1;
            if (f3 > (-i4)) {
                this.H1.a((int) f3, true);
            } else {
                double d5 = (this.z1 - 1.0f) * i4;
                int max3 = Math.max((this.u0 * 4) / 3, getHeight());
                int i5 = this.u1;
                double d6 = max3 - i5;
                double d7 = -Math.min(0.0f, (i5 + f3) * this.z0);
                double d8 = -d7;
                if (d6 == 0.0d) {
                    d6 = 1.0d;
                }
                this.H1.a(((int) (-Math.min(d5 * (1.0d - Math.pow(100.0d, d8 / d6)), d7))) - this.u1, true);
            }
        } else if (f3 >= 0.0f) {
            double d9 = this.y1 * this.s1;
            double max4 = Math.max(this.u0 / 2, getHeight());
            double max5 = Math.max(0.0f, this.z0 * f3);
            double d10 = -max5;
            if (max4 == 0.0d) {
                max4 = 1.0d;
            }
            this.H1.a((int) Math.min(d9 * (1.0d - Math.pow(100.0d, d10 / max4)), max5), true);
        } else {
            double d11 = this.z1 * this.u1;
            double max6 = Math.max(this.u0 / 2, getHeight());
            double d12 = -Math.min(0.0f, this.z0 * f3);
            double d13 = -d12;
            if (max6 == 0.0d) {
                max6 = 1.0d;
            }
            this.H1.a((int) (-Math.min(d11 * (1.0d - Math.pow(100.0d, d13 / max6)), d12)), true);
        }
        if (this.Y0 && !this.f1 && v(this.P0) && f3 < 0.0f && (refreshState = this.J1) != RefreshState.Refreshing && refreshState != RefreshState.Loading && refreshState != RefreshState.LoadFinish) {
            if (this.e1) {
                this.T1 = null;
                this.H1.a(-this.u1);
            }
            setStateDirectLoading(false);
            postDelayed(new f(), this.t0);
        }
    }

    /* loaded from: classes2.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public int f9418a;

        /* renamed from: b  reason: collision with root package name */
        public SpinnerStyle f9419b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f9418a = 0;
            this.f9419b = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SmartRefreshLayout_Layout);
            this.f9418a = obtainStyledAttributes.getColor(R.styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.f9418a);
            if (obtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle)) {
                this.f9419b = SpinnerStyle.values()[obtainStyledAttributes.getInt(R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, SpinnerStyle.Translate.ordinal())];
            }
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f9418a = 0;
            this.f9419b = null;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f9418a = 0;
            this.f9419b = null;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f9418a = 0;
            this.f9419b = null;
        }
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout b(boolean z) {
        this.c1 = z;
        com.scwang.smartrefresh.layout.b.e eVar = this.E1;
        if (eVar != null) {
            eVar.b(z);
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public boolean e() {
        int i2 = this.G1 == null ? 400 : 0;
        int i3 = this.t0;
        int i4 = this.s1;
        float f2 = ((this.y1 / 2.0f) + 0.5f) * i4 * 1.0f;
        if (i4 == 0) {
            i4 = 1;
        }
        return b(i2, i3, f2 / i4, false);
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout i(boolean z) {
        return a(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.L1))), (int) tv.danmaku.ijk.media.player.h.i) : 0, z, false);
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout c(boolean z) {
        this.W0 = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public com.scwang.smartrefresh.layout.b.j c() {
        RefreshState refreshState = this.J1;
        if (refreshState == RefreshState.Refreshing) {
            g();
        } else if (refreshState == RefreshState.Loading) {
            b();
        } else if (this.p0 != 0) {
            a(0, 0, this.M0, this.t0);
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout d(boolean z) {
        this.d1 = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public boolean i() {
        int i2 = this.t0;
        int i3 = this.u1;
        float f2 = i3 * ((this.z1 / 2.0f) + 0.5f) * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return a(0, i2, f2 / i3, false);
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout b() {
        return e(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.L1))), (int) tv.danmaku.ijk.media.player.h.i));
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout d(int i2) {
        return a(i2, true);
    }

    protected void j() {
        RefreshState refreshState = this.J1;
        if (refreshState == RefreshState.TwoLevel) {
            if (this.J0 > -1000 && this.p0 > getMeasuredHeight() / 2) {
                ValueAnimator a2 = this.H1.a(getMeasuredHeight());
                if (a2 != null) {
                    a2.setDuration(this.s0);
                }
            } else if (this.B0) {
                this.H1.b();
            }
        } else if (refreshState == RefreshState.Loading || (this.U0 && this.f1 && this.p0 < 0 && v(this.P0))) {
            int i2 = this.p0;
            int i3 = this.u1;
            if (i2 < (-i3)) {
                this.H1.a(-i3);
            } else if (i2 > 0) {
                this.H1.a(0);
            }
        } else {
            RefreshState refreshState2 = this.J1;
            if (refreshState2 == RefreshState.Refreshing) {
                int i4 = this.p0;
                int i5 = this.s1;
                if (i4 > i5) {
                    this.H1.a(i5);
                } else if (i4 < 0) {
                    this.H1.a(0);
                }
            } else if (refreshState2 == RefreshState.PullDownToRefresh) {
                this.H1.a(RefreshState.PullDownCanceled);
            } else if (refreshState2 == RefreshState.PullUpToLoad) {
                this.H1.a(RefreshState.PullUpCanceled);
            } else if (refreshState2 == RefreshState.ReleaseToRefresh) {
                this.H1.a(RefreshState.Refreshing);
            } else if (refreshState2 == RefreshState.ReleaseToLoad) {
                this.H1.a(RefreshState.Loading);
            } else if (refreshState2 == RefreshState.ReleaseToTwoLevel) {
                this.H1.a(RefreshState.TwoLevelReleased);
            } else if (refreshState2 == RefreshState.RefreshReleased) {
                if (this.U1 == null) {
                    this.H1.a(this.s1);
                }
            } else if (refreshState2 == RefreshState.LoadReleased) {
                if (this.U1 == null) {
                    this.H1.a(-this.u1);
                }
            } else if (this.p0 != 0) {
                this.H1.a(0);
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout l(boolean z) {
        this.Y0 = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout m(boolean z) {
        this.e1 = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout d() {
        return a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.L1))), (int) tv.danmaku.ijk.media.player.h.i), true, true);
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public boolean b(int i2, int i3, float f2, boolean z) {
        if (this.J1 != RefreshState.None || !v(this.O0)) {
            return false;
        }
        i iVar = new i(f2, i3, z);
        if (i2 > 0) {
            postDelayed(iVar, i2);
            return true;
        }
        iVar.run();
        return true;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout f(float f2) {
        this.w1 = com.scwang.smartrefresh.layout.d.b.b(f2);
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout f(boolean z) {
        this.T0 = z;
        this.i1 = true;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    @Deprecated
    public boolean c(int i2) {
        int i3 = this.t0;
        int i4 = this.u1;
        float f2 = i4 * ((this.z1 / 2.0f) + 0.5f) * 1.0f;
        if (i4 == 0) {
            i4 = 1;
        }
        return a(i2, i3, f2 / i4, false);
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public com.scwang.smartrefresh.layout.b.j f() {
        this.f1 = false;
        com.scwang.smartrefresh.layout.b.h hVar = this.D1;
        if ((hVar instanceof com.scwang.smartrefresh.layout.b.f) && !((com.scwang.smartrefresh.layout.b.f) hVar).a(false)) {
            PrintStream printStream = System.out;
            printStream.println("Footer:" + this.D1 + " NoMoreData is not supported.(不支持NoMoreData，请使用ClassicsFooter或者自定义)");
        }
        return this;
    }

    protected boolean a(Float f2) {
        float floatValue = f2 == null ? this.J0 : f2.floatValue();
        if (Math.abs(floatValue) > this.H0) {
            int i2 = this.p0;
            if (i2 * floatValue < 0.0f) {
                RefreshState refreshState = this.J1;
                if (refreshState == RefreshState.Refreshing || refreshState == RefreshState.Loading || (i2 < 0 && this.f1)) {
                    this.T1 = new l(floatValue).a();
                    return true;
                } else if (this.J1.isReleaseToOpening) {
                    return true;
                }
            }
            if ((floatValue < 0.0f && ((this.W0 && this.P0) || ((this.J1 == RefreshState.Loading && this.p0 >= 0) || (this.Y0 && v(this.P0))))) || (floatValue > 0.0f && ((this.W0 && this.O0) || (this.J1 == RefreshState.Refreshing && this.p0 <= 0)))) {
                this.R1 = false;
                this.K0.fling(0, 0, 0, (int) (-floatValue), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.K0.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(RefreshState refreshState) {
        RefreshState refreshState2 = this.J1;
        if (refreshState2 != refreshState) {
            this.J1 = refreshState;
            this.K1 = refreshState;
            com.scwang.smartrefresh.layout.b.h hVar = this.C1;
            com.scwang.smartrefresh.layout.b.h hVar2 = this.D1;
            com.scwang.smartrefresh.layout.c.c cVar = this.l1;
            if (hVar != null) {
                hVar.a(this, refreshState2, refreshState);
            }
            if (hVar2 != null) {
                hVar2.a(this, refreshState2, refreshState);
            }
            if (cVar != null) {
                cVar.a(this, refreshState2, refreshState);
            }
        } else if (this.K1 != refreshState2) {
            this.K1 = refreshState2;
        }
    }

    protected boolean a(boolean z, com.scwang.smartrefresh.layout.b.h hVar) {
        return z || this.Z0 || hVar == null || hVar.getSpinnerStyle() == SpinnerStyle.FixedBehind;
    }

    protected ValueAnimator a(int i2, int i3, Interpolator interpolator, int i4) {
        if (this.p0 == i2) {
            return null;
        }
        ValueAnimator valueAnimator = this.U1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.T1 = null;
        this.U1 = ValueAnimator.ofInt(this.p0, i2);
        this.U1.setDuration(i4);
        this.U1.setInterpolator(interpolator);
        this.U1.addListener(new d());
        this.U1.addUpdateListener(new e());
        this.U1.setStartDelay(i3);
        this.U1.start();
        return this.U1;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout j(boolean z) {
        this.Z0 = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout k(boolean z) {
        this.S0 = z;
        this.h1 = true;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(float f2) {
        this.z1 = f2;
        com.scwang.smartrefresh.layout.b.h hVar = this.D1;
        if (hVar == null || this.G1 == null) {
            this.v1 = this.v1.unNotify();
        } else {
            com.scwang.smartrefresh.layout.b.i iVar = this.H1;
            int i2 = this.u1;
            hVar.a(iVar, i2, (int) (i2 * this.z1));
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(@NonNull Interpolator interpolator) {
        this.M0 = interpolator;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(@NonNull com.scwang.smartrefresh.layout.b.g gVar) {
        return a(gVar, -1, -2);
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(@NonNull com.scwang.smartrefresh.layout.b.g gVar, int i2, int i3) {
        com.scwang.smartrefresh.layout.b.h hVar = this.C1;
        if (hVar != null) {
            super.removeView(hVar.getView());
        }
        this.C1 = gVar;
        this.M1 = 0;
        this.O1 = false;
        this.t1 = this.t1.unNotify();
        if (this.C1.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
            super.addView(this.C1.getView(), 0, new LayoutParams(i2, i3));
        } else {
            super.addView(this.C1.getView(), i2, i3);
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(@NonNull com.scwang.smartrefresh.layout.b.f fVar) {
        return a(fVar, -1, -2);
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(@NonNull com.scwang.smartrefresh.layout.b.f fVar, int i2, int i3) {
        com.scwang.smartrefresh.layout.b.h hVar = this.D1;
        if (hVar != null) {
            super.removeView(hVar.getView());
        }
        this.D1 = fVar;
        this.N1 = 0;
        this.P1 = false;
        this.v1 = this.v1.unNotify();
        this.P0 = !this.g1 || this.P0;
        if (this.D1.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
            super.addView(this.D1.getView(), 0, new LayoutParams(i2, i3));
        } else {
            super.addView(this.D1.getView(), i2, i3);
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(@NonNull View view) {
        return a(view, -1, -1);
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(@NonNull View view, int i2, int i3) {
        com.scwang.smartrefresh.layout.b.e eVar = this.E1;
        if (eVar != null) {
            super.removeView(eVar.getView());
        }
        super.addView(view, 0, new LayoutParams(i2, i3));
        com.scwang.smartrefresh.layout.b.h hVar = this.C1;
        if (hVar == null || hVar.getSpinnerStyle() != SpinnerStyle.FixedBehind) {
            com.scwang.smartrefresh.layout.b.h hVar2 = this.D1;
            if (hVar2 != null && hVar2.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                super.bringChildToFront(view);
                com.scwang.smartrefresh.layout.b.h hVar3 = this.C1;
                if (hVar3 != null && hVar3.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                    super.bringChildToFront(this.C1.getView());
                }
            }
        } else {
            super.bringChildToFront(view);
            com.scwang.smartrefresh.layout.b.h hVar4 = this.D1;
            if (!(hVar4 == null || hVar4.getSpinnerStyle() == SpinnerStyle.FixedBehind)) {
                super.bringChildToFront(this.D1.getView());
            }
        }
        this.E1 = new com.scwang.smartrefresh.layout.impl.a(view);
        if (this.G1 != null) {
            int i4 = this.D0;
            View view2 = null;
            View findViewById = i4 > 0 ? findViewById(i4) : null;
            int i5 = this.E0;
            if (i5 > 0) {
                view2 = findViewById(i5);
            }
            this.E1.a(this.m1);
            this.E1.b(this.c1);
            this.E1.a(this.H1, findViewById, view2);
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(com.scwang.smartrefresh.layout.c.d dVar) {
        this.j1 = dVar;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(com.scwang.smartrefresh.layout.c.b bVar) {
        this.k1 = bVar;
        this.P0 = this.P0 || (!this.g1 && bVar != null);
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(com.scwang.smartrefresh.layout.c.e eVar) {
        this.j1 = eVar;
        this.k1 = eVar;
        this.P0 = this.P0 || (!this.g1 && eVar != null);
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(com.scwang.smartrefresh.layout.c.c cVar) {
        this.l1 = cVar;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(@ColorRes int... iArr) {
        int[] iArr2 = new int[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr2[i2] = com.scwang.smartrefresh.layout.d.e.a(getContext(), iArr[i2]);
        }
        setPrimaryColors(iArr2);
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(com.scwang.smartrefresh.layout.b.k kVar) {
        this.m1 = kVar;
        com.scwang.smartrefresh.layout.b.e eVar = this.E1;
        if (eVar != null) {
            eVar.a(kVar);
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    @Deprecated
    public SmartRefreshLayout a(boolean z) {
        if (this.J1 == RefreshState.Loading && z) {
            b();
        }
        this.f1 = z;
        com.scwang.smartrefresh.layout.b.h hVar = this.D1;
        if ((hVar instanceof com.scwang.smartrefresh.layout.b.f) && !((com.scwang.smartrefresh.layout.b.f) hVar).a(z)) {
            PrintStream printStream = System.out;
            printStream.println("Footer:" + this.D1 + " NoMoreData is not supported.(不支持NoMoreData，请使用ClassicsFooter或者自定义)");
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(int i2, boolean z) {
        if (this.J1 == RefreshState.Refreshing && z) {
            f();
        }
        postDelayed(new g(z), i2 <= 0 ? 1L : i2);
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public SmartRefreshLayout a(int i2, boolean z, boolean z2) {
        postDelayed(new h(z, z2), i2 <= 0 ? 1L : i2);
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    @Deprecated
    public boolean a(int i2) {
        int i3 = this.t0;
        int i4 = this.s1;
        float f2 = ((this.y1 / 2.0f) + 0.5f) * i4 * 1.0f;
        if (i4 == 0) {
            i4 = 1;
        }
        return b(i2, i3, f2 / i4, false);
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public boolean a() {
        int i2 = this.t0;
        int i3 = this.u1;
        float f2 = i3 * ((this.z1 / 2.0f) + 0.5f) * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return a(0, i2, f2 / i3, true);
    }

    @Override // com.scwang.smartrefresh.layout.b.j
    public boolean a(int i2, int i3, float f2, boolean z) {
        if (this.J1 != RefreshState.None || !v(this.P0) || this.f1) {
            return false;
        }
        j jVar = new j(f2, i3, z);
        if (i2 > 0) {
            postDelayed(jVar, i2);
            return true;
        }
        jVar.run();
        return true;
    }
}
