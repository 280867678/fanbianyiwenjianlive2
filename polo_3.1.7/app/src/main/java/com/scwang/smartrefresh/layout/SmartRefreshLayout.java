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
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.view.NestedScrollingChildHelper;
import android.support.v4.view.NestedScrollingParent;
import android.support.v4.view.NestedScrollingParentHelper;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
import com.scwang.smartrefresh.layout.header.BezierRadarHeader;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public class SmartRefreshLayout extends ViewGroup implements e.r.a.a.a.j, NestedScrollingParent {
    public static e.r.a.a.a.a O0;
    public static e.r.a.a.a.b P0;
    public static e.r.a.a.a.c Q0;
    public static ViewGroup.MarginLayoutParams R0 = new ViewGroup.MarginLayoutParams(-1, -1);
    public Interpolator A;
    public e.r.a.a.a.i A0;
    public int[] B;
    public RefreshState B0;
    public boolean C;
    public RefreshState C0;
    public boolean D;
    public long D0;
    public boolean E;
    public int E0;
    public boolean F;
    public int F0;
    public boolean G;
    public boolean G0;
    public boolean H;
    public boolean H0;
    public boolean I;
    public boolean I0;
    public boolean J;
    public boolean J0;
    public boolean K;
    public boolean K0;
    public boolean L;
    public MotionEvent L0;
    public boolean M;
    public Runnable M0;
    public boolean N;
    public ValueAnimator N0;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean a0;

    /* renamed from: b  reason: collision with root package name */
    public int f2951b;
    public boolean b0;

    /* renamed from: c  reason: collision with root package name */
    public int f2952c;
    public e.r.a.a.e.d c0;

    /* renamed from: d  reason: collision with root package name */
    public int f2953d;
    public e.r.a.a.e.b d0;

    /* renamed from: e  reason: collision with root package name */
    public int f2954e;
    public e.r.a.a.e.c e0;

    /* renamed from: f  reason: collision with root package name */
    public int f2955f;
    public e.r.a.a.a.k f0;

    /* renamed from: g  reason: collision with root package name */
    public int f2956g;
    public int g0;

    /* renamed from: h  reason: collision with root package name */
    public int f2957h;
    public boolean h0;

    /* renamed from: i  reason: collision with root package name */
    public float f2958i;
    public int[] i0;
    public float j;
    public NestedScrollingChildHelper j0;
    public float k;
    public NestedScrollingParentHelper k0;
    public float l;
    public int l0;
    public float m;
    public e.r.a.a.b.a m0;
    public char n;
    public int n0;
    public boolean o;
    public e.r.a.a.b.a o0;
    public boolean p;
    public int p0;
    public boolean q;
    public int q0;
    public int r;
    public float r0;
    public int s;
    public float s0;
    public int t;
    public float t0;
    public int u;
    public float u0;
    public int v;
    public e.r.a.a.a.h v0;
    public int w;
    public e.r.a.a.a.h w0;
    public int x;
    public e.r.a.a.a.e x0;
    public Scroller y;
    public Paint y0;
    public VelocityTracker z;
    public Handler z0;

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2961a = new int[RefreshState.values().length];

        static {
            try {
                f2961a[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2961a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2961a[RefreshState.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2961a[RefreshState.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2961a[RefreshState.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2961a[RefreshState.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2961a[RefreshState.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2961a[RefreshState.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2961a[RefreshState.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2961a[RefreshState.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2961a[RefreshState.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f2961a[RefreshState.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f2962b;

        public b(boolean z) {
            this.f2962b = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.f2962b);
            }
        }
    }

    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f2964b;

        public c(boolean z) {
            this.f2964b = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.D0 = System.currentTimeMillis();
                SmartRefreshLayout.this.a(RefreshState.Refreshing);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                e.r.a.a.e.d dVar = smartRefreshLayout.c0;
                if (dVar != null) {
                    if (this.f2964b) {
                        dVar.b(smartRefreshLayout);
                    }
                } else if (smartRefreshLayout.e0 == null) {
                    smartRefreshLayout.b(3000);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                e.r.a.a.a.h hVar = smartRefreshLayout2.v0;
                if (hVar != null) {
                    int i2 = smartRefreshLayout2.l0;
                    hVar.a(smartRefreshLayout2, i2, (int) (smartRefreshLayout2.r0 * i2));
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                e.r.a.a.e.c cVar = smartRefreshLayout3.e0;
                if (cVar != null && (smartRefreshLayout3.v0 instanceof e.r.a.a.a.g)) {
                    if (this.f2964b) {
                        cVar.b(smartRefreshLayout3);
                    }
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    int i3 = smartRefreshLayout4.l0;
                    smartRefreshLayout4.e0.b((e.r.a.a.a.g) smartRefreshLayout4.v0, i3, (int) (smartRefreshLayout4.r0 * i3));
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            RefreshState refreshState;
            RefreshState refreshState2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.N0 = null;
                if (smartRefreshLayout.f2952c != 0 || (refreshState = smartRefreshLayout.B0) == (refreshState2 = RefreshState.None) || refreshState.isOpening || refreshState.isDragging) {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    RefreshState refreshState3 = smartRefreshLayout2.B0;
                    if (refreshState3 != smartRefreshLayout2.C0) {
                        smartRefreshLayout2.setViceState(refreshState3);
                        return;
                    }
                    return;
                }
                smartRefreshLayout.a(refreshState2);
            }
        }
    }

    /* loaded from: classes.dex */
    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.N0 != null) {
                smartRefreshLayout.A0.moveSpinner(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
            }
        }
    }

    /* loaded from: classes.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            e.r.a.a.e.b bVar = smartRefreshLayout.d0;
            if (bVar != null) {
                bVar.a(smartRefreshLayout);
            } else if (smartRefreshLayout.e0 == null) {
                smartRefreshLayout.a(2000);
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            e.r.a.a.e.c cVar = smartRefreshLayout2.e0;
            if (cVar != null) {
                cVar.a(smartRefreshLayout2);
            }
        }
    }

    /* loaded from: classes.dex */
    public class g implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public int f2969b = 0;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f2970c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ Boolean f2971d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ boolean f2972e;

        public g(int i2, Boolean bool, boolean z) {
            this.f2970c = i2;
            this.f2971d = bool;
            this.f2972e = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
            if (this.f2969b == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.B0 == RefreshState.None && smartRefreshLayout.C0 == RefreshState.Refreshing) {
                    smartRefreshLayout.C0 = RefreshState.None;
                } else {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.N0 != null) {
                        RefreshState refreshState = smartRefreshLayout2.B0;
                        if (refreshState.isHeader && (refreshState.isDragging || refreshState == RefreshState.RefreshReleased)) {
                            SmartRefreshLayout.this.N0.setDuration(0L);
                            SmartRefreshLayout.this.N0.cancel();
                            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                            smartRefreshLayout3.N0 = null;
                            if (smartRefreshLayout3.A0.animSpinner(0) == null) {
                                SmartRefreshLayout.this.a(RefreshState.None);
                            } else {
                                SmartRefreshLayout.this.a(RefreshState.PullDownCanceled);
                            }
                        }
                    }
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (!(smartRefreshLayout4.B0 != RefreshState.Refreshing || smartRefreshLayout4.v0 == null || smartRefreshLayout4.x0 == null)) {
                        this.f2969b++;
                        smartRefreshLayout4.z0.postDelayed(this, this.f2970c);
                        SmartRefreshLayout.this.a(RefreshState.RefreshFinish);
                        if (this.f2971d == Boolean.FALSE) {
                            SmartRefreshLayout.this.f(false);
                        }
                    }
                }
                if (this.f2971d == Boolean.TRUE) {
                    SmartRefreshLayout.this.f(true);
                    return;
                }
                return;
            }
            SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
            int a2 = smartRefreshLayout5.v0.a(smartRefreshLayout5, this.f2972e);
            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
            e.r.a.a.e.c cVar = smartRefreshLayout6.e0;
            if (cVar != null) {
                e.r.a.a.a.h hVar = smartRefreshLayout6.v0;
                if (hVar instanceof e.r.a.a.a.g) {
                    cVar.a((e.r.a.a.a.g) hVar, this.f2972e);
                }
            }
            if (a2 < Integer.MAX_VALUE) {
                SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                if (smartRefreshLayout7.o || smartRefreshLayout7.h0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.o) {
                        float f2 = smartRefreshLayout8.l;
                        smartRefreshLayout8.j = f2;
                        smartRefreshLayout8.f2954e = 0;
                        smartRefreshLayout8.o = false;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout8.k, (f2 + smartRefreshLayout8.f2952c) - (smartRefreshLayout8.f2951b * 2), 0));
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout9.k, smartRefreshLayout9.l + smartRefreshLayout9.f2952c, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    if (smartRefreshLayout10.h0) {
                        smartRefreshLayout10.g0 = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout10.k, smartRefreshLayout10.l, 0));
                        SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                        smartRefreshLayout11.h0 = false;
                        smartRefreshLayout11.f2954e = 0;
                    }
                }
                SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                int i2 = smartRefreshLayout12.f2952c;
                if (i2 > 0) {
                    ValueAnimator a3 = smartRefreshLayout12.a(0, a2, smartRefreshLayout12.A, smartRefreshLayout12.f2956g);
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (smartRefreshLayout13.P) {
                        animatorUpdateListener = smartRefreshLayout13.x0.scrollContentWhenFinished(smartRefreshLayout13.f2952c);
                    }
                    if (a3 != null && animatorUpdateListener != null) {
                        a3.addUpdateListener(animatorUpdateListener);
                    }
                } else if (i2 < 0) {
                    smartRefreshLayout12.a(0, a2, smartRefreshLayout12.A, smartRefreshLayout12.f2956g);
                } else {
                    smartRefreshLayout12.A0.moveSpinner(0, false);
                    SmartRefreshLayout.this.A0.a(RefreshState.None);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class h implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public int f2974b = 0;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f2975c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ boolean f2976d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ boolean f2977e;

        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ int f2979b;

            /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$h$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public class C0024a extends AnimatorListenerAdapter {
                public C0024a() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (animator == null || animator.getDuration() != 0) {
                        h hVar = h.this;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.J0 = false;
                        if (hVar.f2976d) {
                            smartRefreshLayout.f(true);
                        }
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.B0 == RefreshState.LoadFinish) {
                            smartRefreshLayout2.a(RefreshState.None);
                        }
                    }
                }
            }

            public a(int i2) {
                this.f2979b = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener;
                ValueAnimator valueAnimator;
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.O || this.f2979b >= 0) {
                    animatorUpdateListener = null;
                } else {
                    animatorUpdateListener = smartRefreshLayout.x0.scrollContentWhenFinished(smartRefreshLayout.f2952c);
                    if (animatorUpdateListener != null) {
                        animatorUpdateListener.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                }
                C0024a aVar = new C0024a();
                h hVar = h.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i2 = smartRefreshLayout2.f2952c;
                if (i2 > 0) {
                    valueAnimator = smartRefreshLayout2.A0.animSpinner(0);
                } else {
                    if (animatorUpdateListener != null || i2 == 0) {
                        ValueAnimator valueAnimator2 = SmartRefreshLayout.this.N0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.setDuration(0L);
                            SmartRefreshLayout.this.N0.cancel();
                            SmartRefreshLayout.this.N0 = null;
                        }
                        SmartRefreshLayout.this.A0.moveSpinner(0, false);
                        SmartRefreshLayout.this.A0.a(RefreshState.None);
                    } else if (!hVar.f2976d || !smartRefreshLayout2.I) {
                        valueAnimator = SmartRefreshLayout.this.A0.animSpinner(0);
                    } else {
                        int i3 = smartRefreshLayout2.n0;
                        if (i2 >= (-i3)) {
                            smartRefreshLayout2.a(RefreshState.None);
                        } else {
                            valueAnimator = smartRefreshLayout2.A0.animSpinner(-i3);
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

        public h(int i2, boolean z, boolean z2) {
            this.f2975c = i2;
            this.f2976d = z;
            this.f2977e = z2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:46:0x00c4, code lost:
            if (r6.x0.canLoadMore() != false) goto L_0x00c8;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 354
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.h.run():void");
        }
    }

    /* loaded from: classes.dex */
    public class i implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ float f2982b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f2983c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ boolean f2984d;

        /* loaded from: classes.dex */
        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.N0 != null && smartRefreshLayout.v0 != null) {
                    smartRefreshLayout.A0.moveSpinner(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                }
            }
        }

        /* loaded from: classes.dex */
        public class b extends AnimatorListenerAdapter {
            public b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.N0 = null;
                    if (smartRefreshLayout.v0 != null) {
                        RefreshState refreshState = smartRefreshLayout.B0;
                        RefreshState refreshState2 = RefreshState.ReleaseToRefresh;
                        if (refreshState != refreshState2) {
                            smartRefreshLayout.A0.a(refreshState2);
                        }
                        i iVar = i.this;
                        SmartRefreshLayout.this.setStateRefreshing(!iVar.f2984d);
                        return;
                    }
                    smartRefreshLayout.A0.a(RefreshState.None);
                }
            }
        }

        public i(float f2, int i2, boolean z) {
            this.f2982b = f2;
            this.f2983c = i2;
            this.f2984d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.C0 == RefreshState.Refreshing) {
                ValueAnimator valueAnimator = smartRefreshLayout.N0;
                if (valueAnimator != null) {
                    valueAnimator.setDuration(0L);
                    SmartRefreshLayout.this.N0.cancel();
                    SmartRefreshLayout.this.N0 = null;
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                smartRefreshLayout2.k = smartRefreshLayout2.getMeasuredWidth() / 2.0f;
                SmartRefreshLayout.this.A0.a(RefreshState.PullDownToRefresh);
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                smartRefreshLayout3.N0 = ValueAnimator.ofInt(smartRefreshLayout3.f2952c, (int) (smartRefreshLayout3.l0 * this.f2982b));
                SmartRefreshLayout.this.N0.setDuration(this.f2983c);
                SmartRefreshLayout.this.N0.setInterpolator(new e.r.a.a.f.b(e.r.a.a.f.b.f11651b));
                SmartRefreshLayout.this.N0.addUpdateListener(new a());
                SmartRefreshLayout.this.N0.addListener(new b());
                SmartRefreshLayout.this.N0.start();
            }
        }
    }

    /* loaded from: classes.dex */
    public class j implements Runnable {

        /* renamed from: d  reason: collision with root package name */
        public int f2990d;

        /* renamed from: g  reason: collision with root package name */
        public float f2993g;

        /* renamed from: b  reason: collision with root package name */
        public int f2988b = 0;

        /* renamed from: c  reason: collision with root package name */
        public int f2989c = 10;

        /* renamed from: f  reason: collision with root package name */
        public float f2992f = 0.0f;

        /* renamed from: e  reason: collision with root package name */
        public long f2991e = AnimationUtils.currentAnimationTimeMillis();

        public j(float f2, int i2) {
            this.f2993g = f2;
            this.f2990d = i2;
            SmartRefreshLayout.this.z0.postDelayed(this, this.f2989c);
            if (f2 > 0.0f) {
                SmartRefreshLayout.this.A0.a(RefreshState.PullDownToRefresh);
            } else {
                SmartRefreshLayout.this.A0.a(RefreshState.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            int i3;
            int i4;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.M0 == this && !smartRefreshLayout.B0.isFinishing) {
                if (Math.abs(smartRefreshLayout.f2952c) < Math.abs(this.f2990d)) {
                    double d2 = this.f2993g;
                    this.f2988b = this.f2988b + 1;
                    double pow = Math.pow(0.949999988079071d, i2 * 2);
                    Double.isNaN(d2);
                    this.f2993g = (float) (d2 * pow);
                } else if (this.f2990d != 0) {
                    double d3 = this.f2993g;
                    this.f2988b = this.f2988b + 1;
                    double pow2 = Math.pow(0.44999998807907104d, i4 * 2);
                    Double.isNaN(d3);
                    this.f2993g = (float) (d3 * pow2);
                } else {
                    double d4 = this.f2993g;
                    this.f2988b = this.f2988b + 1;
                    double pow3 = Math.pow(0.8500000238418579d, i3 * 2);
                    Double.isNaN(d4);
                    this.f2993g = (float) (d4 * pow3);
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float f2 = this.f2993g * ((((float) (currentAnimationTimeMillis - this.f2991e)) * 1.0f) / 1000.0f);
                if (Math.abs(f2) >= 1.0f) {
                    this.f2991e = currentAnimationTimeMillis;
                    this.f2992f += f2;
                    SmartRefreshLayout.this.b(this.f2992f);
                    SmartRefreshLayout.this.z0.postDelayed(this, this.f2989c);
                    return;
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                RefreshState refreshState = smartRefreshLayout2.C0;
                if (!refreshState.isDragging || !refreshState.isHeader) {
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    RefreshState refreshState2 = smartRefreshLayout3.C0;
                    if (refreshState2.isDragging && refreshState2.isFooter) {
                        smartRefreshLayout3.A0.a(RefreshState.PullUpCanceled);
                    }
                } else {
                    smartRefreshLayout2.A0.a(RefreshState.PullDownCanceled);
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                smartRefreshLayout4.M0 = null;
                if (Math.abs(smartRefreshLayout4.f2952c) >= Math.abs(this.f2990d)) {
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    smartRefreshLayout5.a(this.f2990d, 0, smartRefreshLayout5.A, Math.min(Math.max((int) e.r.a.a.f.b.a(Math.abs(SmartRefreshLayout.this.f2952c - this.f2990d)), 30), 100) * 10);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class k implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public int f2995b;

        /* renamed from: d  reason: collision with root package name */
        public float f2997d;

        /* renamed from: c  reason: collision with root package name */
        public int f2996c = 10;

        /* renamed from: e  reason: collision with root package name */
        public float f2998e = 0.98f;

        /* renamed from: f  reason: collision with root package name */
        public long f2999f = 0;

        /* renamed from: g  reason: collision with root package name */
        public long f3000g = AnimationUtils.currentAnimationTimeMillis();

        public k(float f2) {
            this.f2997d = f2;
            this.f2995b = SmartRefreshLayout.this.f2952c;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
            if (r0.f2952c >= (-r0.n0)) goto L_0x004b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
            if (r0.f2952c > r0.l0) goto L_0x0059;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00ae, code lost:
            if (r0 < (-r1.n0)) goto L_0x00b0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Runnable a() {
            /*
                Method dump skipped, instructions count: 198
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.k.a():java.lang.Runnable");
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.M0 == this && !smartRefreshLayout.B0.isFinishing) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                double d2 = this.f2997d;
                double pow = Math.pow(this.f2998e, ((float) (currentAnimationTimeMillis - this.f2999f)) / (1000.0f / this.f2996c));
                Double.isNaN(d2);
                this.f2997d = (float) (d2 * pow);
                float f2 = this.f2997d * ((((float) (currentAnimationTimeMillis - this.f3000g)) * 1.0f) / 1000.0f);
                if (Math.abs(f2) > 1.0f) {
                    this.f3000g = currentAnimationTimeMillis;
                    this.f2995b = (int) (this.f2995b + f2);
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    int i2 = smartRefreshLayout2.f2952c;
                    int i3 = this.f2995b;
                    if (i2 * i3 > 0) {
                        smartRefreshLayout2.A0.moveSpinner(i3, true);
                        SmartRefreshLayout.this.z0.postDelayed(this, this.f2996c);
                        return;
                    }
                    smartRefreshLayout2.M0 = null;
                    smartRefreshLayout2.A0.moveSpinner(0, true);
                    e.r.a.a.f.b.b(SmartRefreshLayout.this.x0.getScrollableView(), (int) (-this.f2997d));
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.J0 && f2 > 0.0f) {
                        smartRefreshLayout3.J0 = false;
                        return;
                    }
                    return;
                }
                SmartRefreshLayout.this.M0 = null;
            }
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public static void setDefaultRefreshFooterCreator(@NonNull e.r.a.a.a.a aVar) {
        O0 = aVar;
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull e.r.a.a.a.b bVar) {
        P0 = bVar;
    }

    public static void setDefaultRefreshInitializer(@NonNull e.r.a.a.a.c cVar) {
        Q0 = cVar;
    }

    @Override // e.r.a.a.a.j
    public e.r.a.a.a.j closeHeaderOrFooter() {
        RefreshState refreshState;
        if (this.B0 == RefreshState.None && ((refreshState = this.C0) == RefreshState.Refreshing || refreshState == RefreshState.Loading)) {
            this.C0 = RefreshState.None;
        }
        RefreshState refreshState2 = this.B0;
        if (refreshState2 == RefreshState.Refreshing) {
            d();
        } else if (refreshState2 == RefreshState.Loading) {
            b();
        } else if (this.A0.animSpinner(0) == null) {
            a(RefreshState.None);
        } else if (this.B0.isHeader) {
            a(RefreshState.PullDownCanceled);
        } else {
            a(RefreshState.PullUpCanceled);
        }
        return this;
    }

    @Override // android.view.View
    public void computeScroll() {
        float f2;
        this.y.getCurrY();
        if (this.y.computeScrollOffset()) {
            int finalY = this.y.getFinalY();
            if ((finalY >= 0 || ((!this.C && !this.L) || !this.x0.canRefresh())) && (finalY <= 0 || ((!this.D && !this.L) || !this.x0.canLoadMore()))) {
                this.K0 = true;
                invalidate();
                return;
            }
            if (this.K0) {
                if (Build.VERSION.SDK_INT >= 14) {
                    f2 = finalY > 0 ? -this.y.getCurrVelocity() : this.y.getCurrVelocity();
                } else {
                    f2 = ((this.y.getCurrY() - finalY) * 1.0f) / Math.max(this.y.getDuration() - this.y.timePassed(), 1);
                }
                a(f2);
            }
            this.y.forceFinished(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c6, code lost:
        if (r2.isFinishing == false) goto L_0x00ce;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00cc, code lost:
        if (r22.B0.isHeader == false) goto L_0x00ce;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00da, code lost:
        if (r2.isFinishing == false) goto L_0x00e4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00e0, code lost:
        if (r22.B0.isFooter == false) goto L_0x00e4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x010e, code lost:
        if (r6 != 3) goto L_0x0321;
     */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02b6  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r23) {
        /*
            Method dump skipped, instructions count: 881
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        Paint paint;
        Paint paint2;
        e.r.a.a.a.e eVar = this.x0;
        View view2 = eVar != null ? eVar.getView() : null;
        e.r.a.a.a.h hVar = this.v0;
        if (hVar != null && hVar.getView() == view) {
            if (!c(this.C) || (!this.J && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int max = Math.max(view2.getTop() + view2.getPaddingTop() + this.f2952c, view.getTop());
                int i2 = this.E0;
                if (!(i2 == 0 || (paint2 = this.y0) == null)) {
                    paint2.setColor(i2);
                    if (this.v0.getSpinnerStyle().f11629c) {
                        max = view.getBottom();
                    } else if (this.v0.getSpinnerStyle() == e.r.a.a.b.b.f11621d) {
                        max = view.getBottom() + this.f2952c;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), max, this.y0);
                }
                if ((this.E && this.v0.getSpinnerStyle() == e.r.a.a.b.b.f11623f) || this.v0.getSpinnerStyle().f11629c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j2);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        e.r.a.a.a.h hVar2 = this.w0;
        if (hVar2 != null && hVar2.getView() == view) {
            if (!c(this.D) || (!this.J && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int min = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.f2952c, view.getBottom());
                int i3 = this.F0;
                if (!(i3 == 0 || (paint = this.y0) == null)) {
                    paint.setColor(i3);
                    if (this.w0.getSpinnerStyle().f11629c) {
                        min = view.getTop();
                    } else if (this.w0.getSpinnerStyle() == e.r.a.a.b.b.f11621d) {
                        min = view.getTop() + this.f2952c;
                    }
                    canvas.drawRect(0.0f, min, getWidth(), view.getBottom(), this.y0);
                }
                if ((this.F && this.w0.getSpinnerStyle() == e.r.a.a.b.b.f11623f) || this.w0.getSpinnerStyle().f11629c) {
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

    public e.r.a.a.a.j g() {
        return f(false);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // e.r.a.a.a.j
    @NonNull
    public ViewGroup getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup, android.support.v4.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.k0.getNestedScrollAxes();
    }

    @Nullable
    public e.r.a.a.a.f getRefreshFooter() {
        e.r.a.a.a.h hVar = this.w0;
        if (hVar instanceof e.r.a.a.a.f) {
            return (e.r.a.a.a.f) hVar;
        }
        return null;
    }

    @Nullable
    public e.r.a.a.a.g getRefreshHeader() {
        e.r.a.a.a.h hVar = this.v0;
        if (hVar instanceof e.r.a.a.a.g) {
            return (e.r.a.a.a.g) hVar;
        }
        return null;
    }

    @Override // e.r.a.a.a.j
    @NonNull
    public RefreshState getState() {
        return this.B0;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.R && (this.L || this.C || this.D);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        e.r.a.a.a.h hVar;
        super.onAttachedToWindow();
        boolean z = true;
        this.I0 = true;
        if (!isInEditMode()) {
            if (this.v0 == null) {
                e.r.a.a.a.b bVar = P0;
                if (bVar != null) {
                    a(bVar.a(getContext(), this));
                } else {
                    a(new BezierRadarHeader(getContext()));
                }
            }
            if (this.w0 == null) {
                e.r.a.a.a.a aVar = O0;
                if (aVar != null) {
                    a(aVar.a(getContext(), this));
                } else {
                    boolean z2 = this.D;
                    a(new BallPulseFooter(getContext()));
                    this.D = z2;
                }
            } else {
                if (!this.D && this.W) {
                    z = false;
                }
                this.D = z;
            }
            if (this.x0 == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    e.r.a.a.a.h hVar2 = this.v0;
                    if ((hVar2 == null || childAt != hVar2.getView()) && ((hVar = this.w0) == null || childAt != hVar.getView())) {
                        this.x0 = new e.r.a.a.c.a(childAt);
                    }
                }
            }
            if (this.x0 == null) {
                int a2 = e.r.a.a.f.b.a(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R$string.srl_content_empty);
                super.addView(textView, 0, new LayoutParams(-1, -1));
                this.x0 = new e.r.a.a.c.a(textView);
                this.x0.getView().setPadding(a2, a2, a2, a2);
            }
            View findViewById = findViewById(this.r);
            View findViewById2 = findViewById(this.s);
            this.x0.a(this.f0);
            this.x0.setEnableLoadMoreWhenContentNotFull(this.Q);
            this.x0.a(this.A0, findViewById, findViewById2);
            if (this.f2952c != 0) {
                a(RefreshState.None);
                e.r.a.a.a.e eVar = this.x0;
                this.f2952c = 0;
                eVar.moveSpinner(0, this.t, this.u);
            }
        }
        int[] iArr = this.B;
        if (iArr != null) {
            e.r.a.a.a.h hVar3 = this.v0;
            if (hVar3 != null) {
                hVar3.setPrimaryColors(iArr);
            }
            e.r.a.a.a.h hVar4 = this.w0;
            if (hVar4 != null) {
                hVar4.setPrimaryColors(this.B);
            }
        }
        e.r.a.a.a.e eVar2 = this.x0;
        if (eVar2 != null) {
            super.bringChildToFront(eVar2.getView());
        }
        e.r.a.a.a.h hVar5 = this.v0;
        if (hVar5 != null && hVar5.getSpinnerStyle().f11628b) {
            super.bringChildToFront(this.v0.getView());
        }
        e.r.a.a.a.h hVar6 = this.w0;
        if (hVar6 != null && hVar6.getSpinnerStyle().f11628b) {
            super.bringChildToFront(this.w0.getView());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I0 = false;
        this.A0.moveSpinner(0, true);
        a(RefreshState.None);
        Handler handler = this.z0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.W = true;
        this.M0 = null;
        ValueAnimator valueAnimator = this.N0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.N0.removeAllUpdateListeners();
            this.N0.setDuration(0L);
            this.N0.cancel();
            this.N0 = null;
        }
        this.J0 = false;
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
            boolean r10 = e.r.a.a.f.b.a(r9)
            if (r10 == 0) goto L_0x0024
            if (r6 < r7) goto L_0x0021
            if (r4 != r8) goto L_0x0024
        L_0x0021:
            r5 = r4
            r6 = 2
            goto L_0x0030
        L_0x0024:
            boolean r7 = r9 instanceof e.r.a.a.a.h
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
            e.r.a.a.c.a r4 = new e.r.a.a.c.a
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.x0 = r4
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
            e.r.a.a.a.h r6 = r11.v0
            if (r6 != 0) goto L_0x0065
            boolean r6 = r5 instanceof e.r.a.a.a.g
            if (r6 == 0) goto L_0x0065
            goto L_0x008b
        L_0x0065:
            if (r4 == r7) goto L_0x006d
            if (r7 != r2) goto L_0x009a
            boolean r6 = r5 instanceof e.r.a.a.a.f
            if (r6 == 0) goto L_0x009a
        L_0x006d:
            boolean r6 = r11.D
            if (r6 != 0) goto L_0x0078
            boolean r6 = r11.W
            if (r6 != 0) goto L_0x0076
            goto L_0x0078
        L_0x0076:
            r6 = 0
            goto L_0x0079
        L_0x0078:
            r6 = 1
        L_0x0079:
            r11.D = r6
            boolean r6 = r5 instanceof e.r.a.a.a.f
            if (r6 == 0) goto L_0x0082
            e.r.a.a.a.f r5 = (e.r.a.a.a.f) r5
            goto L_0x0088
        L_0x0082:
            com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper r6 = new com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper
            r6.<init>(r5)
            r5 = r6
        L_0x0088:
            r11.w0 = r5
            goto L_0x009a
        L_0x008b:
            boolean r6 = r5 instanceof e.r.a.a.a.g
            if (r6 == 0) goto L_0x0092
            e.r.a.a.a.g r5 = (e.r.a.a.a.g) r5
            goto L_0x0098
        L_0x0092:
            com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper r6 = new com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper
            r6.<init>(r5)
            r5 = r6
        L_0x0098:
            r11.v0 = r5
        L_0x009a:
            int r4 = r4 + 1
            goto L_0x0050
        L_0x009d:
            return
        L_0x009e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "最多只支持3个子View，Most only support three sub view"
            r0.<init>(r1)
            goto L_0x00a7
        L_0x00a6:
            throw r0
        L_0x00a7:
            goto L_0x00a6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.onFinishInflate():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = super.getChildAt(i7);
            if (!(childAt.getVisibility() == 8 || childAt.getTag(R$string.srl_component_falsify) == childAt)) {
                e.r.a.a.a.e eVar = this.x0;
                boolean z2 = true;
                if (eVar != null && eVar.getView() == childAt) {
                    boolean z3 = isInEditMode() && this.J && c(this.C) && this.v0 != null;
                    View view = this.x0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : R0;
                    int i8 = marginLayoutParams.leftMargin + paddingLeft;
                    int i9 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i8;
                    int measuredHeight = view.getMeasuredHeight() + i9;
                    if (z3 && a(this.G, this.v0)) {
                        int i10 = this.l0;
                        i9 += i10;
                        measuredHeight += i10;
                    }
                    view.layout(i8, i9, measuredWidth, measuredHeight);
                }
                e.r.a.a.a.h hVar = this.v0;
                if (hVar != null && hVar.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.J && c(this.C);
                    View view2 = this.v0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : R0;
                    int i11 = marginLayoutParams2.leftMargin;
                    int i12 = marginLayoutParams2.topMargin + this.p0;
                    int measuredWidth2 = view2.getMeasuredWidth() + i11;
                    int measuredHeight2 = view2.getMeasuredHeight() + i12;
                    if (!z4 && this.v0.getSpinnerStyle() == e.r.a.a.b.b.f11621d) {
                        int i13 = this.l0;
                        i12 -= i13;
                        measuredHeight2 -= i13;
                    }
                    view2.layout(i11, i12, measuredWidth2, measuredHeight2);
                }
                e.r.a.a.a.h hVar2 = this.w0;
                if (hVar2 != null && hVar2.getView() == childAt) {
                    if (!isInEditMode() || !this.J || !c(this.D)) {
                        z2 = false;
                    }
                    View view3 = this.w0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : R0;
                    e.r.a.a.b.b spinnerStyle = this.w0.getSpinnerStyle();
                    int i14 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.q0;
                    if (this.U && this.V && this.I && this.x0 != null && this.w0.getSpinnerStyle() == e.r.a.a.b.b.f11621d && c(this.D)) {
                        View view4 = this.x0.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == e.r.a.a.b.b.f11625h) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.q0;
                    } else {
                        if (z2 || spinnerStyle == e.r.a.a.b.b.f11624g || spinnerStyle == e.r.a.a.b.b.f11623f) {
                            i6 = this.n0;
                        } else if (spinnerStyle.f11629c && this.f2952c < 0) {
                            i6 = Math.max(c(this.D) ? -this.f2952c : 0, 0);
                        }
                        measuredHeight3 -= i6;
                    }
                    view3.layout(i14, measuredHeight3, view3.getMeasuredWidth() + i14, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z = isInEditMode() && this.J;
        int childCount = super.getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = super.getChildAt(i9);
            if (childAt.getVisibility() != 8 && childAt.getTag(R$string.srl_component_falsify) != childAt) {
                e.r.a.a.a.h hVar = this.v0;
                if (hVar != null && hVar.getView() == childAt) {
                    View view = this.v0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : R0;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                    int i10 = this.l0;
                    e.r.a.a.b.a aVar = this.m0;
                    if (aVar.f11619a < e.r.a.a.b.a.f11618i.f11619a) {
                        int i11 = layoutParams.height;
                        if (i11 > 0) {
                            i10 = i11 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                            if (aVar.a(e.r.a.a.b.a.f11616g)) {
                                this.l0 = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                this.m0 = e.r.a.a.b.a.f11616g;
                            }
                        } else if (i11 == -2 && (this.v0.getSpinnerStyle() != e.r.a.a.b.b.f11625h || !this.m0.f11620b)) {
                            int max = Math.max((View.MeasureSpec.getSize(i3) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                            view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE));
                            int measuredHeight = view.getMeasuredHeight();
                            if (measuredHeight > 0) {
                                if (measuredHeight != max && this.m0.a(e.r.a.a.b.a.f11614e)) {
                                    this.l0 = measuredHeight + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                    this.m0 = e.r.a.a.b.a.f11614e;
                                }
                                i10 = -1;
                            }
                        }
                    }
                    if (this.v0.getSpinnerStyle() == e.r.a.a.b.b.f11625h) {
                        i10 = View.MeasureSpec.getSize(i3);
                        i7 = -1;
                        i6 = 0;
                    } else {
                        if (!this.v0.getSpinnerStyle().f11629c || z) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            i10 = Math.max(0, c(this.C) ? this.f2952c : 0);
                        }
                        i7 = -1;
                    }
                    if (i10 != i7) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((i10 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, i6), AntiCollisionHashMap.MAXIMUM_CAPACITY));
                    }
                    e.r.a.a.b.a aVar2 = this.m0;
                    if (!aVar2.f11620b) {
                        this.m0 = aVar2.a();
                        e.r.a.a.a.h hVar2 = this.v0;
                        e.r.a.a.a.i iVar = this.A0;
                        int i12 = this.l0;
                        hVar2.a(iVar, i12, (int) (this.r0 * i12));
                    }
                    if (z && c(this.C)) {
                        i8 += view.getMeasuredHeight();
                    }
                }
                e.r.a.a.a.h hVar3 = this.w0;
                if (hVar3 != null && hVar3.getView() == childAt) {
                    View view2 = this.w0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : R0;
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width);
                    int i13 = this.n0;
                    e.r.a.a.b.a aVar3 = this.o0;
                    if (aVar3.f11619a < e.r.a.a.b.a.f11618i.f11619a) {
                        int i14 = layoutParams2.height;
                        if (i14 > 0) {
                            i13 = marginLayoutParams2.bottomMargin + i14 + marginLayoutParams2.topMargin;
                            if (aVar3.a(e.r.a.a.b.a.f11616g)) {
                                this.n0 = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                this.o0 = e.r.a.a.b.a.f11616g;
                            }
                        } else if (i14 == -2 && (this.w0.getSpinnerStyle() != e.r.a.a.b.b.f11625h || !this.o0.f11620b)) {
                            int max2 = Math.max((View.MeasureSpec.getSize(i3) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(max2, Integer.MIN_VALUE));
                            int measuredHeight2 = view2.getMeasuredHeight();
                            if (measuredHeight2 > 0) {
                                if (measuredHeight2 != max2 && this.o0.a(e.r.a.a.b.a.f11614e)) {
                                    this.n0 = measuredHeight2 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                    this.o0 = e.r.a.a.b.a.f11614e;
                                }
                                i13 = -1;
                            }
                        }
                    }
                    if (this.w0.getSpinnerStyle() == e.r.a.a.b.b.f11625h) {
                        i13 = View.MeasureSpec.getSize(i3);
                        i5 = -1;
                        i4 = 0;
                    } else {
                        if (!this.w0.getSpinnerStyle().f11629c || z) {
                            i4 = 0;
                        } else {
                            i4 = 0;
                            i13 = Math.max(0, c(this.D) ? -this.f2952c : 0);
                        }
                        i5 = -1;
                    }
                    if (i13 != i5) {
                        view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((i13 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i4), AntiCollisionHashMap.MAXIMUM_CAPACITY));
                    }
                    e.r.a.a.b.a aVar4 = this.o0;
                    if (!aVar4.f11620b) {
                        this.o0 = aVar4.a();
                        e.r.a.a.a.h hVar4 = this.w0;
                        e.r.a.a.a.i iVar2 = this.A0;
                        int i15 = this.n0;
                        hVar4.a(iVar2, i15, (int) (this.s0 * i15));
                    }
                    if (z && c(this.D)) {
                        i8 += view2.getMeasuredHeight();
                    }
                }
                e.r.a.a.a.e eVar = this.x0;
                if (eVar != null && eVar.getView() == childAt) {
                    View view3 = this.x0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : R0;
                    view3.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingLeft() + getPaddingRight() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin + ((!z || !(this.v0 != null && c(this.C) && a(this.G, this.v0))) ? 0 : this.l0) + ((!z || !(this.w0 != null && c(this.D) && a(this.H, this.w0))) ? 0 : this.n0), layoutParams3.height));
                    i8 += view3.getMeasuredHeight();
                }
            }
        }
        super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i2), View.resolveSize(i8, i3));
        this.k = getMeasuredWidth() / 2.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View view, float f2, float f3, boolean z) {
        return this.j0.dispatchNestedFling(f2, f3, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View view, float f2, float f3) {
        return (this.J0 && f3 > 0.0f) || c(-f3) || this.j0.dispatchNestedPreFling(f2, f3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public void onNestedPreScroll(@NonNull View view, int i2, int i3, @NonNull int[] iArr) {
        int i4;
        int i5 = this.g0;
        if (i3 * i5 > 0) {
            if (Math.abs(i3) > Math.abs(this.g0)) {
                i4 = this.g0;
                this.g0 = 0;
            } else {
                this.g0 -= i3;
                i4 = i3;
            }
            b(this.g0);
        } else if (i3 <= 0 || !this.J0) {
            i4 = 0;
        } else {
            this.g0 = i5 - i3;
            b(this.g0);
            i4 = i3;
        }
        this.j0.dispatchNestedPreScroll(i2, i3 - i4, iArr, null);
        iArr[1] = iArr[1] + i4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View view, int i2, int i3, int i4, int i5) {
        e.r.a.a.a.k kVar;
        e.r.a.a.a.k kVar2;
        boolean dispatchNestedScroll = this.j0.dispatchNestedScroll(i2, i3, i4, i5, this.i0);
        int i6 = i5 + this.i0[1];
        if ((i6 < 0 && ((this.C || this.L) && (this.g0 != 0 || (kVar2 = this.f0) == null || kVar2.canRefresh(this.x0.getView())))) || (i6 > 0 && ((this.D || this.L) && (this.g0 != 0 || (kVar = this.f0) == null || kVar.canLoadMore(this.x0.getView()))))) {
            RefreshState refreshState = this.C0;
            if (refreshState == RefreshState.None || refreshState.isOpening) {
                this.A0.a(i6 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
                if (!dispatchNestedScroll) {
                    ViewParent parent = getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            int i7 = this.g0 - i6;
            this.g0 = i7;
            b(i7);
        }
        if (this.J0 && i3 < 0) {
            this.J0 = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i2) {
        this.k0.onNestedScrollAccepted(view, view2, i2);
        this.j0.startNestedScroll(i2 & 2);
        this.g0 = this.f2952c;
        this.h0 = true;
        c(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i2) {
        return (isEnabled() && isNestedScrollingEnabled() && (i2 & 2) != 0) && (this.L || this.C || this.D);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public void onStopNestedScroll(@NonNull View view) {
        this.k0.onStopNestedScroll(view);
        this.h0 = false;
        this.g0 = 0;
        f();
        this.j0.stopNestedScroll();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        View scrollableView = this.x0.getScrollableView();
        if ((Build.VERSION.SDK_INT >= 21 || !(scrollableView instanceof AbsListView)) && ViewCompat.isNestedScrollingEnabled(scrollableView)) {
            this.q = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // e.r.a.a.a.j
    public e.r.a.a.a.j setEnableAutoLoadMore(boolean z) {
        this.M = z;
        return this;
    }

    @Override // e.r.a.a.a.j
    public e.r.a.a.a.j setEnableNestedScroll(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    @Override // e.r.a.a.a.j
    public e.r.a.a.a.j setHeaderMaxDragRate(float f2) {
        this.r0 = f2;
        e.r.a.a.a.h hVar = this.v0;
        if (hVar == null || !this.I0) {
            this.m0 = this.m0.b();
        } else {
            e.r.a.a.a.i iVar = this.A0;
            int i2 = this.l0;
            hVar.a(iVar, i2, (int) (this.r0 * i2));
        }
        return this;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.R = z;
        this.j0.setNestedScrollingEnabled(z);
    }

    public void setStateDirectLoading(boolean z) {
        if (this.B0 != RefreshState.Loading) {
            this.D0 = System.currentTimeMillis();
            this.J0 = true;
            a(RefreshState.Loading);
            e.r.a.a.e.b bVar = this.d0;
            if (bVar != null) {
                if (z) {
                    bVar.a(this);
                }
            } else if (this.e0 == null) {
                a(2000);
            }
            e.r.a.a.a.h hVar = this.w0;
            if (hVar != null) {
                int i2 = this.n0;
                hVar.a(this, i2, (int) (this.s0 * i2));
            }
            e.r.a.a.e.c cVar = this.e0;
            if (cVar != null && (this.w0 instanceof e.r.a.a.a.f)) {
                if (z) {
                    cVar.a(this);
                }
                int i3 = this.n0;
                this.e0.a((e.r.a.a.a.f) this.w0, i3, (int) (this.s0 * i3));
            }
        }
    }

    public void setStateLoading(boolean z) {
        b bVar = new b(z);
        a(RefreshState.LoadReleased);
        ValueAnimator animSpinner = this.A0.animSpinner(-this.n0);
        if (animSpinner != null) {
            animSpinner.addListener(bVar);
        }
        e.r.a.a.a.h hVar = this.w0;
        if (hVar != null) {
            int i2 = this.n0;
            hVar.b(this, i2, (int) (this.s0 * i2));
        }
        e.r.a.a.e.c cVar = this.e0;
        if (cVar != null) {
            e.r.a.a.a.h hVar2 = this.w0;
            if (hVar2 instanceof e.r.a.a.a.f) {
                int i3 = this.n0;
                cVar.b((e.r.a.a.a.f) hVar2, i3, (int) (this.s0 * i3));
            }
        }
        if (animSpinner == null) {
            bVar.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(boolean z) {
        c cVar = new c(z);
        a(RefreshState.RefreshReleased);
        ValueAnimator animSpinner = this.A0.animSpinner(this.l0);
        if (animSpinner != null) {
            animSpinner.addListener(cVar);
        }
        e.r.a.a.a.h hVar = this.v0;
        if (hVar != null) {
            int i2 = this.l0;
            hVar.b(this, i2, (int) (this.r0 * i2));
        }
        e.r.a.a.e.c cVar2 = this.e0;
        if (cVar2 != null) {
            e.r.a.a.a.h hVar2 = this.v0;
            if (hVar2 instanceof e.r.a.a.a.g) {
                int i3 = this.l0;
                cVar2.a((e.r.a.a.a.g) hVar2, i3, (int) (this.r0 * i3));
            }
        }
        if (animSpinner == null) {
            cVar.onAnimationEnd(null);
        }
    }

    public void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.B0;
        if (refreshState2.isDragging && refreshState2.isHeader != refreshState.isHeader) {
            a(RefreshState.None);
        }
        if (this.C0 != refreshState) {
            this.C0 = refreshState;
        }
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2955f = 300;
        this.f2956g = 300;
        this.m = 0.5f;
        this.n = 'n';
        this.r = -1;
        this.s = -1;
        this.t = -1;
        this.u = -1;
        this.C = true;
        this.D = false;
        this.E = true;
        this.F = true;
        this.G = true;
        this.H = true;
        this.I = false;
        this.J = true;
        this.K = true;
        this.L = false;
        this.M = true;
        this.N = false;
        this.O = true;
        this.P = true;
        this.Q = true;
        this.R = true;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = false;
        this.a0 = false;
        this.b0 = false;
        this.i0 = new int[2];
        this.j0 = new NestedScrollingChildHelper(this);
        this.k0 = new NestedScrollingParentHelper(this);
        e.r.a.a.b.a aVar = e.r.a.a.b.a.f11612c;
        this.m0 = aVar;
        this.o0 = aVar;
        this.r0 = 2.5f;
        this.s0 = 2.5f;
        this.t0 = 1.0f;
        this.u0 = 1.0f;
        this.A0 = new l();
        RefreshState refreshState = RefreshState.None;
        this.B0 = refreshState;
        this.C0 = refreshState;
        this.D0 = 0L;
        this.E0 = 0;
        this.F0 = 0;
        this.J0 = false;
        this.K0 = false;
        this.L0 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.z0 = new Handler();
        this.y = new Scroller(context);
        this.z = VelocityTracker.obtain();
        this.f2957h = context.getResources().getDisplayMetrics().heightPixels;
        this.A = new e.r.a.a.f.b(e.r.a.a.f.b.f11651b);
        this.f2951b = viewConfiguration.getScaledTouchSlop();
        this.v = viewConfiguration.getScaledMinimumFlingVelocity();
        this.w = viewConfiguration.getScaledMaximumFlingVelocity();
        this.n0 = e.r.a.a.f.b.a(60.0f);
        this.l0 = e.r.a.a.f.b.a(100.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout);
        if (!obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipChildren)) {
            super.setClipChildren(false);
        }
        e.r.a.a.a.c cVar = Q0;
        if (cVar != null) {
            cVar.a(context, this);
        }
        this.m = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlDragRate, this.m);
        this.r0 = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.r0);
        this.s0 = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.s0);
        this.t0 = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.t0);
        this.u0 = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterTriggerRate, this.u0);
        this.C = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableRefresh, this.C);
        this.f2956g = obtainStyledAttributes.getInt(R$styleable.SmartRefreshLayout_srlReboundDuration, this.f2956g);
        this.D = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableLoadMore, this.D);
        this.l0 = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlHeaderHeight, this.l0);
        this.n0 = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlFooterHeight, this.n0);
        this.p0 = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlHeaderInsetStart, this.p0);
        this.q0 = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlFooterInsetStart, this.q0);
        this.S = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.S);
        this.T = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.T);
        this.G = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.G);
        this.H = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterTranslationContent, this.H);
        this.J = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.J);
        this.M = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.M);
        this.K = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.K);
        this.N = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.N);
        this.O = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.O);
        this.P = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.P);
        this.Q = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.Q);
        this.I = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.I);
        this.I = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, this.I);
        this.E = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.E);
        this.F = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.F);
        this.L = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.L);
        this.r = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.r);
        this.s = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedFooterViewId, this.s);
        this.t = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.t);
        this.u = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.u);
        this.R = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.R);
        this.j0.setNestedScrollingEnabled(this.R);
        this.W = this.W || obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableLoadMore);
        this.a0 = this.a0 || obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent);
        this.b0 = this.b0 || obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableFooterTranslationContent);
        this.m0 = obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlHeaderHeight) ? e.r.a.a.b.a.f11618i : this.m0;
        this.o0 = obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlFooterHeight) ? e.r.a.a.b.a.f11618i : this.o0;
        int color = obtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = obtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.B = new int[]{color2, color};
            } else {
                this.B = new int[]{color2};
            }
        } else if (color != 0) {
            this.B = new int[]{0, color};
        }
        if (this.N && !this.W && !this.D) {
            this.D = true;
        }
        obtainStyledAttributes.recycle();
    }

    public void a(RefreshState refreshState) {
        RefreshState refreshState2 = this.B0;
        if (refreshState2 != refreshState) {
            this.B0 = refreshState;
            this.C0 = refreshState;
            e.r.a.a.a.h hVar = this.v0;
            e.r.a.a.a.h hVar2 = this.w0;
            e.r.a.a.e.c cVar = this.e0;
            if (hVar != null) {
                hVar.a(this, refreshState2, refreshState);
            }
            if (hVar2 != null) {
                hVar2.a(this, refreshState2, refreshState);
            }
            if (cVar != null) {
                cVar.a(this, refreshState2, refreshState);
            }
            if (refreshState == RefreshState.LoadFinish) {
                this.J0 = false;
            }
        } else if (this.C0 != refreshState2) {
            this.C0 = refreshState2;
        }
    }

    public void b(float f2) {
        RefreshState refreshState;
        float f3 = (!this.h0 || this.Q || f2 >= 0.0f || this.x0.canLoadMore()) ? f2 : 0.0f;
        if (f3 > this.f2957h * 5 && getTag() == null) {
            float f4 = this.l;
            int i2 = this.f2957h;
            if (f4 < i2 / 6.0f && this.k < i2 / 16.0f) {
                Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                setTag("你这么死拉，臣妾做不到啊！");
            }
        }
        if (this.B0 == RefreshState.TwoLevel && f3 > 0.0f) {
            this.A0.moveSpinner(Math.min((int) f3, getMeasuredHeight()), true);
        } else if (this.B0 == RefreshState.Refreshing && f3 >= 0.0f) {
            int i3 = this.l0;
            if (f3 < i3) {
                this.A0.moveSpinner((int) f3, true);
            } else {
                double d2 = (this.r0 - 1.0f) * i3;
                int max = Math.max((this.f2957h * 4) / 3, getHeight());
                int i4 = this.l0;
                double d3 = max - i4;
                double max2 = Math.max(0.0f, (f3 - i4) * this.m);
                Double.isNaN(max2);
                double d4 = -max2;
                if (d3 == 0.0d) {
                    d3 = 1.0d;
                }
                Double.isNaN(d2);
                this.A0.moveSpinner(((int) Math.min(d2 * (1.0d - Math.pow(100.0d, d4 / d3)), max2)) + this.l0, true);
            }
        } else if (f3 < 0.0f && (this.B0 == RefreshState.Loading || ((this.I && this.U && this.V && c(this.D)) || (this.M && !this.U && c(this.D))))) {
            int i5 = this.n0;
            if (f3 > (-i5)) {
                this.A0.moveSpinner((int) f3, true);
            } else {
                double d5 = (this.s0 - 1.0f) * i5;
                int max3 = Math.max((this.f2957h * 4) / 3, getHeight());
                int i6 = this.n0;
                double d6 = max3 - i6;
                double d7 = -Math.min(0.0f, (i6 + f3) * this.m);
                Double.isNaN(d7);
                double d8 = -d7;
                if (d6 == 0.0d) {
                    d6 = 1.0d;
                }
                Double.isNaN(d5);
                this.A0.moveSpinner(((int) (-Math.min(d5 * (1.0d - Math.pow(100.0d, d8 / d6)), d7))) - this.n0, true);
            }
        } else if (f3 >= 0.0f) {
            double d9 = this.r0 * this.l0;
            double max4 = Math.max(this.f2957h / 2, getHeight());
            double max5 = Math.max(0.0f, this.m * f3);
            Double.isNaN(max5);
            double d10 = -max5;
            if (max4 == 0.0d) {
                max4 = 1.0d;
            }
            Double.isNaN(d9);
            this.A0.moveSpinner((int) Math.min(d9 * (1.0d - Math.pow(100.0d, d10 / max4)), max5), true);
        } else {
            double d11 = this.s0 * this.n0;
            double max6 = Math.max(this.f2957h / 2, getHeight());
            double d12 = -Math.min(0.0f, this.m * f3);
            Double.isNaN(d12);
            double d13 = -d12;
            if (max6 == 0.0d) {
                max6 = 1.0d;
            }
            Double.isNaN(d11);
            this.A0.moveSpinner((int) (-Math.min(d11 * (1.0d - Math.pow(100.0d, d13 / max6)), d12)), true);
        }
        if (this.M && !this.U && c(this.D) && f3 < 0.0f && (refreshState = this.B0) != RefreshState.Refreshing && refreshState != RefreshState.Loading && refreshState != RefreshState.LoadFinish) {
            if (this.T) {
                this.M0 = null;
                this.A0.animSpinner(-this.n0);
            }
            setStateDirectLoading(false);
            this.z0.postDelayed(new f(), this.f2956g);
        }
    }

    public boolean c(float f2) {
        if (f2 == 0.0f) {
            f2 = this.x;
        }
        if (Build.VERSION.SDK_INT > 27 && this.x0 != null) {
            getScaleY();
            View view = this.x0.getView();
            if (getScaleY() == -1.0f && view.getScaleY() == -1.0f) {
                f2 = -f2;
            }
        }
        if (Math.abs(f2) > this.v) {
            int i2 = this.f2952c;
            if (i2 * f2 < 0.0f) {
                RefreshState refreshState = this.B0;
                if (refreshState == RefreshState.Refreshing || refreshState == RefreshState.Loading || (i2 < 0 && this.U)) {
                    this.M0 = new k(f2).a();
                    return true;
                } else if (this.B0.isReleaseToOpening) {
                    return true;
                }
            }
            if ((f2 < 0.0f && ((this.K && (this.D || this.L)) || ((this.B0 == RefreshState.Loading && this.f2952c >= 0) || (this.M && c(this.D))))) || (f2 > 0.0f && ((this.K && this.C) || this.L || (this.B0 == RefreshState.Refreshing && this.f2952c <= 0)))) {
                this.K0 = false;
                this.y.fling(0, 0, 0, (int) (-f2), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.y.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    public e.r.a.a.a.j d(boolean z) {
        this.W = true;
        this.D = z;
        return this;
    }

    public e.r.a.a.a.j e(boolean z) {
        this.C = z;
        return this;
    }

    public void f() {
        RefreshState refreshState = this.B0;
        if (refreshState == RefreshState.TwoLevel) {
            if (this.x > -1000 && this.f2952c > getMeasuredHeight() / 2) {
                ValueAnimator animSpinner = this.A0.animSpinner(getMeasuredHeight());
                if (animSpinner != null) {
                    animSpinner.setDuration(this.f2955f);
                }
            } else if (this.o) {
                this.A0.finishTwoLevel();
            }
        } else if (refreshState == RefreshState.Loading || (this.I && this.U && this.V && this.f2952c < 0 && c(this.D))) {
            int i2 = this.f2952c;
            int i3 = this.n0;
            if (i2 < (-i3)) {
                this.A0.animSpinner(-i3);
            } else if (i2 > 0) {
                this.A0.animSpinner(0);
            }
        } else {
            RefreshState refreshState2 = this.B0;
            if (refreshState2 == RefreshState.Refreshing) {
                int i4 = this.f2952c;
                int i5 = this.l0;
                if (i4 > i5) {
                    this.A0.animSpinner(i5);
                } else if (i4 < 0) {
                    this.A0.animSpinner(0);
                }
            } else if (refreshState2 == RefreshState.PullDownToRefresh) {
                this.A0.a(RefreshState.PullDownCanceled);
            } else if (refreshState2 == RefreshState.PullUpToLoad) {
                this.A0.a(RefreshState.PullUpCanceled);
            } else if (refreshState2 == RefreshState.ReleaseToRefresh) {
                this.A0.a(RefreshState.Refreshing);
            } else if (refreshState2 == RefreshState.ReleaseToLoad) {
                this.A0.a(RefreshState.Loading);
            } else if (refreshState2 == RefreshState.ReleaseToTwoLevel) {
                this.A0.a(RefreshState.TwoLevelReleased);
            } else if (refreshState2 == RefreshState.RefreshReleased) {
                if (this.N0 == null) {
                    this.A0.animSpinner(this.l0);
                }
            } else if (refreshState2 == RefreshState.LoadReleased) {
                if (this.N0 == null) {
                    this.A0.animSpinner(-this.n0);
                }
            } else if (this.f2952c != 0) {
                this.A0.animSpinner(0);
            }
        }
    }

    public e.r.a.a.a.j e() {
        return a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.D0))), 300) << 16, true, Boolean.TRUE);
    }

    public e.r.a.a.a.j d() {
        return b(true);
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public int f2959a;

        /* renamed from: b  reason: collision with root package name */
        public e.r.a.a.b.b f2960b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2959a = 0;
            this.f2960b = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout_Layout);
            this.f2959a = obtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.f2959a);
            if (obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle)) {
                this.f2960b = e.r.a.a.b.b.f11626i[obtainStyledAttributes.getInt(R$styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, e.r.a.a.b.b.f11621d.f11627a)];
            }
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i2, int i3) {
            super(i2, i3);
            this.f2959a = 0;
            this.f2960b = null;
        }
    }

    public boolean a(boolean z, e.r.a.a.a.h hVar) {
        return z || this.N || hVar == null || hVar.getSpinnerStyle() == e.r.a.a.b.b.f11623f;
    }

    public ValueAnimator a(int i2, int i3, Interpolator interpolator, int i4) {
        if (this.f2952c == i2) {
            return null;
        }
        ValueAnimator valueAnimator = this.N0;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.N0.cancel();
            this.N0 = null;
        }
        this.M0 = null;
        this.N0 = ValueAnimator.ofInt(this.f2952c, i2);
        this.N0.setDuration(i4);
        this.N0.setInterpolator(interpolator);
        this.N0.addListener(new d());
        this.N0.addUpdateListener(new e());
        this.N0.setStartDelay(i3);
        this.N0.start();
        return this.N0;
    }

    public boolean c(int i2) {
        if (i2 == 0) {
            if (this.N0 != null) {
                RefreshState refreshState = this.B0;
                if (refreshState.isFinishing || refreshState == RefreshState.TwoLevelReleased || refreshState == RefreshState.RefreshReleased || refreshState == RefreshState.LoadReleased) {
                    return true;
                }
                if (refreshState == RefreshState.PullDownCanceled) {
                    this.A0.a(RefreshState.PullDownToRefresh);
                } else if (refreshState == RefreshState.PullUpCanceled) {
                    this.A0.a(RefreshState.PullUpToLoad);
                }
                this.N0.setDuration(0L);
                this.N0.cancel();
                this.N0 = null;
            }
            this.M0 = null;
        }
        return this.N0 != null;
    }

    public boolean c(boolean z) {
        return z && !this.N;
    }

    public e.r.a.a.a.j c() {
        return a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.D0))), 300) << 16, true, true);
    }

    public void a(float f2) {
        RefreshState refreshState;
        if (this.N0 != null) {
            return;
        }
        if (f2 > 0.0f && ((refreshState = this.B0) == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel)) {
            this.M0 = new j(f2, this.l0);
        } else if (f2 < 0.0f && (this.B0 == RefreshState.Loading || ((this.I && this.U && this.V && c(this.D)) || (this.M && !this.U && c(this.D) && this.B0 != RefreshState.Refreshing)))) {
            this.M0 = new j(f2, -this.n0);
        } else if (this.f2952c == 0 && this.K) {
            this.M0 = new j(f2, 0);
        }
    }

    public e.r.a.a.a.j f(boolean z) {
        if (this.B0 == RefreshState.Refreshing && z) {
            e();
        } else if (this.B0 == RefreshState.Loading && z) {
            c();
        } else if (this.U != z) {
            this.U = z;
            e.r.a.a.a.h hVar = this.w0;
            if (hVar instanceof e.r.a.a.a.f) {
                if (((e.r.a.a.a.f) hVar).setNoMoreData(z)) {
                    this.V = true;
                    if (this.U && this.I && this.f2952c > 0 && this.w0.getSpinnerStyle() == e.r.a.a.b.b.f11621d && c(this.D) && a(this.C, this.v0)) {
                        this.w0.getView().setTranslationY(this.f2952c);
                    }
                } else {
                    this.V = false;
                    new RuntimeException("Footer:" + this.w0 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    /* loaded from: classes.dex */
    public class l implements e.r.a.a.a.i {

        /* loaded from: classes.dex */
        public class a extends AnimatorListenerAdapter {
            public a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout.this.A0.a(RefreshState.TwoLevel);
                }
            }
        }

        public l() {
        }

        @Override // e.r.a.a.a.i
        public e.r.a.a.a.i a(@NonNull RefreshState refreshState) {
            switch (a.f2961a[refreshState.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    RefreshState refreshState2 = smartRefreshLayout.B0;
                    RefreshState refreshState3 = RefreshState.None;
                    if (refreshState2 != refreshState3 && smartRefreshLayout.f2952c == 0) {
                        smartRefreshLayout.a(refreshState3);
                        return null;
                    } else if (SmartRefreshLayout.this.f2952c == 0) {
                        return null;
                    } else {
                        animSpinner(0);
                        return null;
                    }
                case 2:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.B0.isOpening || !smartRefreshLayout2.c(smartRefreshLayout2.C)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.a(RefreshState.PullDownToRefresh);
                    return null;
                case 3:
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.c(smartRefreshLayout3.D)) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        RefreshState refreshState4 = smartRefreshLayout4.B0;
                        if (!refreshState4.isOpening && !refreshState4.isFinishing && (!smartRefreshLayout4.U || !smartRefreshLayout4.I || !smartRefreshLayout4.V)) {
                            SmartRefreshLayout.this.a(RefreshState.PullUpToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpToLoad);
                    return null;
                case 4:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (smartRefreshLayout5.B0.isOpening || !smartRefreshLayout5.c(smartRefreshLayout5.C)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownCanceled);
                        return null;
                    }
                    SmartRefreshLayout.this.a(RefreshState.PullDownCanceled);
                    a(RefreshState.None);
                    return null;
                case 5:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.c(smartRefreshLayout6.D)) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout7.B0.isOpening && (!smartRefreshLayout7.U || !smartRefreshLayout7.I || !smartRefreshLayout7.V)) {
                            SmartRefreshLayout.this.a(RefreshState.PullUpCanceled);
                            a(RefreshState.None);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpCanceled);
                    return null;
                case 6:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.B0.isOpening || !smartRefreshLayout8.c(smartRefreshLayout8.C)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.a(RefreshState.ReleaseToRefresh);
                    return null;
                case 7:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.c(smartRefreshLayout9.D)) {
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        RefreshState refreshState5 = smartRefreshLayout10.B0;
                        if (!refreshState5.isOpening && !refreshState5.isFinishing && (!smartRefreshLayout10.U || !smartRefreshLayout10.I || !smartRefreshLayout10.V)) {
                            SmartRefreshLayout.this.a(RefreshState.ReleaseToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToLoad);
                    return null;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (smartRefreshLayout11.B0.isOpening || !smartRefreshLayout11.c(smartRefreshLayout11.C)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToTwoLevel);
                        return null;
                    }
                    SmartRefreshLayout.this.a(RefreshState.ReleaseToTwoLevel);
                    return null;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (smartRefreshLayout12.B0.isOpening || !smartRefreshLayout12.c(smartRefreshLayout12.C)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.a(RefreshState.RefreshReleased);
                    return null;
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (smartRefreshLayout13.B0.isOpening || !smartRefreshLayout13.c(smartRefreshLayout13.D)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.LoadReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.a(RefreshState.LoadReleased);
                    return null;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    return null;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    return null;
                default:
                    SmartRefreshLayout.this.a(refreshState);
                    return null;
            }
        }

        @Override // e.r.a.a.a.i
        public ValueAnimator animSpinner(int i2) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.a(i2, 0, smartRefreshLayout.A, smartRefreshLayout.f2956g);
        }

        @Override // e.r.a.a.a.i
        public e.r.a.a.a.i finishTwoLevel() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.B0 == RefreshState.TwoLevel) {
                smartRefreshLayout.A0.a(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.f2952c == 0) {
                    moveSpinner(0, false);
                    SmartRefreshLayout.this.a(RefreshState.None);
                } else {
                    animSpinner(0).setDuration(SmartRefreshLayout.this.f2955f);
                }
            }
            return this;
        }

        @Override // e.r.a.a.a.i
        @NonNull
        public e.r.a.a.a.j getRefreshLayout() {
            return SmartRefreshLayout.this;
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x00b8  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00c1  */
        @Override // e.r.a.a.a.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public e.r.a.a.a.i moveSpinner(int r19, boolean r20) {
            /*
                Method dump skipped, instructions count: 917
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.l.moveSpinner(int, boolean):e.r.a.a.a.i");
        }

        @Override // e.r.a.a.a.i
        public e.r.a.a.a.i startTwoLevel(boolean z) {
            if (z) {
                a aVar = new a();
                ValueAnimator animSpinner = animSpinner(SmartRefreshLayout.this.getMeasuredHeight());
                if (animSpinner != null) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    if (animSpinner == smartRefreshLayout.N0) {
                        animSpinner.setDuration(smartRefreshLayout.f2955f);
                        animSpinner.addListener(aVar);
                    }
                }
                aVar.onAnimationEnd(null);
            } else if (animSpinner(0) == null) {
                SmartRefreshLayout.this.a(RefreshState.None);
            }
            return this;
        }

        @Override // e.r.a.a.a.i
        public e.r.a.a.a.i a(@NonNull e.r.a.a.a.h hVar, int i2) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.y0 == null && i2 != 0) {
                smartRefreshLayout.y0 = new Paint();
            }
            if (hVar.equals(SmartRefreshLayout.this.v0)) {
                SmartRefreshLayout.this.E0 = i2;
            } else if (hVar.equals(SmartRefreshLayout.this.w0)) {
                SmartRefreshLayout.this.F0 = i2;
            }
            return this;
        }

        @Override // e.r.a.a.a.i
        public e.r.a.a.a.i a(@NonNull e.r.a.a.a.h hVar, boolean z) {
            if (hVar.equals(SmartRefreshLayout.this.v0)) {
                SmartRefreshLayout.this.G0 = z;
            } else if (hVar.equals(SmartRefreshLayout.this.w0)) {
                SmartRefreshLayout.this.H0 = z;
            }
            return this;
        }

        @Override // e.r.a.a.a.i
        public e.r.a.a.a.i a(@NonNull e.r.a.a.a.h hVar) {
            if (hVar.equals(SmartRefreshLayout.this.v0)) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                e.r.a.a.b.a aVar = smartRefreshLayout.m0;
                if (aVar.f11620b) {
                    smartRefreshLayout.m0 = aVar.b();
                }
            } else if (hVar.equals(SmartRefreshLayout.this.w0)) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                e.r.a.a.b.a aVar2 = smartRefreshLayout2.o0;
                if (aVar2.f11620b) {
                    smartRefreshLayout2.o0 = aVar2.b();
                }
            }
            return this;
        }

        @Override // e.r.a.a.a.i
        public e.r.a.a.a.i a(int i2) {
            SmartRefreshLayout.this.f2955f = i2;
            return this;
        }
    }

    public e.r.a.a.a.j a(@NonNull e.r.a.a.a.g gVar) {
        return a(gVar, 0, 0);
    }

    public e.r.a.a.a.j a(@NonNull e.r.a.a.a.g gVar, int i2, int i3) {
        e.r.a.a.a.h hVar;
        e.r.a.a.a.h hVar2 = this.v0;
        if (hVar2 != null) {
            super.removeView(hVar2.getView());
        }
        this.v0 = gVar;
        this.E0 = 0;
        this.G0 = false;
        this.m0 = this.m0.b();
        if (this.v0 != null) {
            if (i2 == 0) {
                i2 = -1;
            }
            if (i3 == 0) {
                i3 = -2;
            }
            LayoutParams layoutParams = new LayoutParams(i2, i3);
            ViewGroup.LayoutParams layoutParams2 = gVar.getView().getLayoutParams();
            if (layoutParams2 instanceof LayoutParams) {
                layoutParams = (LayoutParams) layoutParams2;
            }
            if (this.v0.getSpinnerStyle().f11628b) {
                super.addView(this.v0.getView(), getChildCount(), layoutParams);
            } else {
                super.addView(this.v0.getView(), 0, layoutParams);
            }
            int[] iArr = this.B;
            if (!(iArr == null || (hVar = this.v0) == null)) {
                hVar.setPrimaryColors(iArr);
            }
        }
        return this;
    }

    public e.r.a.a.a.j b() {
        return a(true);
    }

    public e.r.a.a.a.j b(int i2) {
        return a(i2, true, Boolean.FALSE);
    }

    public e.r.a.a.a.j b(boolean z) {
        if (z) {
            return a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.D0))), 300) << 16, true, Boolean.FALSE);
        }
        return a(0, false, (Boolean) null);
    }

    public e.r.a.a.a.j a(@NonNull e.r.a.a.a.f fVar) {
        return a(fVar, 0, 0);
    }

    public e.r.a.a.a.j a(@NonNull e.r.a.a.a.f fVar, int i2, int i3) {
        e.r.a.a.a.h hVar;
        e.r.a.a.a.h hVar2 = this.w0;
        if (hVar2 != null) {
            super.removeView(hVar2.getView());
        }
        this.w0 = fVar;
        this.J0 = false;
        this.F0 = 0;
        this.V = false;
        this.H0 = false;
        this.o0 = this.o0.b();
        this.D = !this.W || this.D;
        if (this.w0 != null) {
            if (i2 == 0) {
                i2 = -1;
            }
            if (i3 == 0) {
                i3 = -2;
            }
            LayoutParams layoutParams = new LayoutParams(i2, i3);
            ViewGroup.LayoutParams layoutParams2 = fVar.getView().getLayoutParams();
            if (layoutParams2 instanceof LayoutParams) {
                layoutParams = (LayoutParams) layoutParams2;
            }
            if (this.w0.getSpinnerStyle().f11628b) {
                super.addView(this.w0.getView(), getChildCount(), layoutParams);
            } else {
                super.addView(this.w0.getView(), 0, layoutParams);
            }
            int[] iArr = this.B;
            if (!(iArr == null || (hVar = this.w0) == null)) {
                hVar.setPrimaryColors(iArr);
            }
        }
        return this;
    }

    public e.r.a.a.a.j a(e.r.a.a.e.d dVar) {
        this.c0 = dVar;
        return this;
    }

    public e.r.a.a.a.j a(e.r.a.a.e.b bVar) {
        this.d0 = bVar;
        this.D = this.D || (!this.W && bVar != null);
        return this;
    }

    public e.r.a.a.a.j a(int i2, boolean z, Boolean bool) {
        int i3 = i2 >> 16;
        int i4 = (i2 << 16) >> 16;
        g gVar = new g(i3, bool, z);
        if (i4 > 0) {
            this.z0.postDelayed(gVar, i4);
        } else {
            gVar.run();
        }
        return this;
    }

    public e.r.a.a.a.j a(int i2) {
        return a(i2, true, false);
    }

    public e.r.a.a.a.j a(boolean z) {
        return a(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.D0))), 300) << 16 : 0, z, false);
    }

    public e.r.a.a.a.j a(int i2, boolean z, boolean z2) {
        int i3 = i2 >> 16;
        int i4 = (i2 << 16) >> 16;
        h hVar = new h(i3, z2, z);
        if (i4 > 0) {
            this.z0.postDelayed(hVar, i4);
        } else {
            hVar.run();
        }
        return this;
    }

    public boolean a() {
        int i2 = this.I0 ? 0 : 400;
        int i3 = this.f2956g;
        int i4 = this.l0;
        float f2 = ((this.r0 / 2.0f) + 0.5f) * i4 * 1.0f;
        if (i4 == 0) {
            i4 = 1;
        }
        return a(i2, i3, f2 / i4, false);
    }

    public boolean a(int i2, int i3, float f2, boolean z) {
        if (this.B0 != RefreshState.None || !c(this.C)) {
            return false;
        }
        i iVar = new i(f2, i3, z);
        setViceState(RefreshState.Refreshing);
        if (i2 > 0) {
            this.z0.postDelayed(iVar, i2);
            return true;
        }
        iVar.run();
        return true;
    }
}
