package com.scwang.smart.refresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.Scroller;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.qq.ssw6.R;
import com.youth.banner.config.BannerConfig;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p453nq.RefreshComponent;
import tencent.p453nq.RefreshContent;
import tencent.p453nq.RefreshFooter;
import tencent.p453nq.RefreshHeader;
import tencent.p453nq.RefreshKernel;
import tencent.p453nq.RefreshLayout;
import tencent.p458o0.NestedScrollingChild;
import tencent.p458o0.NestedScrollingChildHelper;
import tencent.p458o0.NestedScrollingParent;
import tencent.p458o0.NestedScrollingParentHelper;
import tencent.p458o0.ViewCompat;
import tencent.p484oq.DimensionStatus;
import tencent.p484oq.RefreshState;
import tencent.p484oq.SpinnerStyle;
import tencent.p515pq.C4381a;
import tencent.p546qq.DefaultRefreshFooterCreator;
import tencent.p546qq.DefaultRefreshHeaderCreator;
import tencent.p546qq.DefaultRefreshInitializer;
import tencent.p546qq.OnRefreshListener;
import tencent.p583s1.outline;
import tencent.p608sq.DesignUtil;
import tencent.p608sq.SmartUtil;
import tencent.p639tq.RefreshContentWrapper;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public class SmartRefreshLayout extends ViewGroup implements RefreshLayout, NestedScrollingParent {

    /* renamed from: T0 */
    public static DefaultRefreshFooterCreator f3262T0;

    /* renamed from: U0 */
    public static DefaultRefreshHeaderCreator f3263U0;

    /* renamed from: V0 */
    public static DefaultRefreshInitializer f3264V0;

    /* renamed from: W0 */
    public static ViewGroup.MarginLayoutParams f3265W0 = new ViewGroup.MarginLayoutParams(-1, -1);

    /* renamed from: A */
    public int[] f3266A;

    /* renamed from: A0 */
    public float f3267A0;

    /* renamed from: B */
    public boolean f3268B;

    /* renamed from: B0 */
    public float f3269B0;

    /* renamed from: C */
    public boolean f3270C;

    /* renamed from: C0 */
    public RefreshComponent f3271C0;

    /* renamed from: D */
    public boolean f3272D;

    /* renamed from: D0 */
    public RefreshComponent f3273D0;

    /* renamed from: E0 */
    public RefreshContent f3274E0;

    /* renamed from: F0 */
    public Paint f3275F0;

    /* renamed from: G0 */
    public Handler f3276G0;

    /* renamed from: H0 */
    public RefreshKernel f3277H0;

    /* renamed from: I0 */
    public RefreshState f3278I0;

    /* renamed from: J0 */
    public RefreshState f3279J0;

    /* renamed from: K0 */
    public long f3280K0;

    /* renamed from: L0 */
    public int f3281L0;

    /* renamed from: M0 */
    public int f3282M0;

    /* renamed from: N0 */
    public boolean f3283N0;

    /* renamed from: O */
    public boolean f3284O;

    /* renamed from: O0 */
    public boolean f3285O0;

    /* renamed from: P */
    public boolean f3286P;

    /* renamed from: P0 */
    public boolean f3287P0;

    /* renamed from: Q */
    public boolean f3288Q;

    /* renamed from: Q0 */
    public MotionEvent f3289Q0;

    /* renamed from: R */
    public boolean f3290R;

    /* renamed from: R0 */
    public Runnable f3291R0;

    /* renamed from: S */
    public boolean f3292S;

    /* renamed from: S0 */
    public ValueAnimator f3293S0;

    /* renamed from: T */
    public boolean f3294T;

    /* renamed from: U */
    public boolean f3295U;

    /* renamed from: V */
    public boolean f3296V;

    /* renamed from: W */
    public boolean f3297W;

    /* renamed from: a */
    public int f3298a;

    /* renamed from: a0 */
    public boolean f3299a0;

    /* renamed from: b */
    public int f3300b;

    /* renamed from: b0 */
    public boolean f3301b0;

    /* renamed from: c */
    public int f3302c;

    /* renamed from: c0 */
    public boolean f3303c0;

    /* renamed from: d */
    public int f3304d;

    /* renamed from: d0 */
    public boolean f3305d0;

    /* renamed from: e */
    public int f3306e;

    /* renamed from: e0 */
    public boolean f3307e0;

    /* renamed from: f */
    public int f3308f;

    /* renamed from: f0 */
    public boolean f3309f0;

    /* renamed from: g */
    public int f3310g;

    /* renamed from: g0 */
    public boolean f3311g0;

    /* renamed from: h */
    public float f3312h;

    /* renamed from: h0 */
    public boolean f3313h0;

    /* renamed from: i */
    public float f3314i;

    /* renamed from: i0 */
    public boolean f3315i0;

    /* renamed from: j */
    public float f3316j;

    /* renamed from: j0 */
    public boolean f3317j0;

    /* renamed from: k */
    public float f3318k;

    /* renamed from: k0 */
    public boolean f3319k0;

    /* renamed from: l */
    public float f3320l;

    /* renamed from: l0 */
    public OnRefreshListener f3321l0;

    /* renamed from: m */
    public char f3322m;

    /* renamed from: m0 */
    public int f3323m0;

    /* renamed from: n */
    public boolean f3324n;

    /* renamed from: n0 */
    public boolean f3325n0;

    /* renamed from: o */
    public boolean f3326o;

    /* renamed from: o0 */
    public int[] f3327o0;

    /* renamed from: p */
    public boolean f3328p;

    /* renamed from: p0 */
    public NestedScrollingChildHelper f3329p0;

    /* renamed from: q */
    public int f3330q;

    /* renamed from: q0 */
    public NestedScrollingParentHelper f3331q0;

    /* renamed from: r */
    public int f3332r;

    /* renamed from: r0 */
    public int f3333r0;

    /* renamed from: s */
    public int f3334s;

    /* renamed from: s0 */
    public DimensionStatus f3335s0;

    /* renamed from: t */
    public int f3336t;

    /* renamed from: t0 */
    public int f3337t0;

    /* renamed from: u */
    public int f3338u;

    /* renamed from: u0 */
    public DimensionStatus f3339u0;

    /* renamed from: v */
    public int f3340v;

    /* renamed from: v0 */
    public int f3341v0;

    /* renamed from: w */
    public int f3342w;

    /* renamed from: w0 */
    public int f3343w0;

    /* renamed from: x */
    public Scroller f3344x;

    /* renamed from: x0 */
    public float f3345x0;

    /* renamed from: y */
    public VelocityTracker f3346y;

    /* renamed from: y0 */
    public float f3347y0;

    /* renamed from: z */
    public Interpolator f3348z;

    /* renamed from: z0 */
    public float f3349z0;

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$a */
    /* loaded from: classes.dex */
    public class C0546a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ boolean f3350a;

        public C0546a(boolean z) {
            this.f3350a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.f3350a);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$b */
    /* loaded from: classes.dex */
    public class C0547b extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ boolean f3351a;

        public C0547b(boolean z) {
            this.f3351a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.f3280K0 = System.currentTimeMillis();
                SmartRefreshLayout.this.m11322x(RefreshState.Refreshing);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                OnRefreshListener eVar = smartRefreshLayout.f3321l0;
                if (eVar == null) {
                    Objects.requireNonNull(smartRefreshLayout);
                    SmartRefreshLayout.this.m11328r(BannerConfig.LOOP_TIME);
                } else if (this.f3351a) {
                    eVar.mo50a(smartRefreshLayout);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                RefreshComponent aVar = smartRefreshLayout2.f3271C0;
                if (aVar != null) {
                    float f = smartRefreshLayout2.f3345x0;
                    if (f < 10.0f) {
                        f *= smartRefreshLayout2.f3333r0;
                    }
                    aVar.mo6705i(smartRefreshLayout2, smartRefreshLayout2.f3333r0, (int) f);
                }
                Objects.requireNonNull(SmartRefreshLayout.this);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$c */
    /* loaded from: classes.dex */
    public class C0548c extends AnimatorListenerAdapter {
        public C0548c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            RefreshState bVar;
            RefreshState bVar2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f3293S0 = null;
                if (smartRefreshLayout.f3300b != 0 || (bVar = smartRefreshLayout.f3278I0) == (bVar2 = RefreshState.None) || bVar.isOpening || bVar.isDragging) {
                    RefreshState bVar3 = smartRefreshLayout.f3278I0;
                    if (bVar3 != smartRefreshLayout.f3279J0) {
                        smartRefreshLayout.setViceState(bVar3);
                        return;
                    }
                    return;
                }
                smartRefreshLayout.m11322x(bVar2);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$d */
    /* loaded from: classes.dex */
    public class C0549d implements ValueAnimator.AnimatorUpdateListener {
        public C0549d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ((C0561l) SmartRefreshLayout.this.f3277H0).m11318b(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$e */
    /* loaded from: classes.dex */
    public class RunnableC0550e implements Runnable {
        public RunnableC0550e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Objects.requireNonNull(SmartRefreshLayout.this);
            Objects.requireNonNull(SmartRefreshLayout.this);
            SmartRefreshLayout.this.m11330p(2000, true, false);
            Objects.requireNonNull(SmartRefreshLayout.this);
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$f */
    /* loaded from: classes.dex */
    public class RunnableC0551f implements Runnable {

        /* renamed from: a */
        public int f3352a = 0;

        /* renamed from: b */
        public final /* synthetic */ int f3353b;

        /* renamed from: c */
        public final /* synthetic */ Boolean f3354c;

        /* renamed from: d */
        public final /* synthetic */ boolean f3355d;

        public RunnableC0551f(int i, Boolean bool, boolean z) {
            this.f3353b = i;
            this.f3354c = bool;
            this.f3355d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.f3352a;
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
            if (i == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                RefreshState bVar = smartRefreshLayout.f3278I0;
                RefreshState bVar2 = RefreshState.None;
                if (bVar == bVar2 && smartRefreshLayout.f3279J0 == RefreshState.Refreshing) {
                    smartRefreshLayout.f3279J0 = bVar2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.f3293S0;
                    if (valueAnimator != null && bVar.isHeader && (bVar.isDragging || bVar == RefreshState.RefreshReleased)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.f3293S0.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.f3293S0 = null;
                        if (((C0561l) smartRefreshLayout2.f3277H0).m11319a(0) == null) {
                            SmartRefreshLayout.this.m11322x(bVar2);
                        } else {
                            SmartRefreshLayout.this.m11322x(RefreshState.PullDownCanceled);
                        }
                    } else if (!(bVar != RefreshState.Refreshing || smartRefreshLayout.f3271C0 == null || smartRefreshLayout.f3274E0 == null)) {
                        this.f3352a = i + 1;
                        smartRefreshLayout.f3276G0.postDelayed(this, this.f3353b);
                        SmartRefreshLayout.this.m11322x(RefreshState.RefreshFinish);
                        if (this.f3354c == Boolean.FALSE) {
                            SmartRefreshLayout.this.m11320z(false);
                        }
                    }
                }
                if (this.f3354c == Boolean.TRUE) {
                    SmartRefreshLayout.this.m11320z(true);
                    return;
                }
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int d = smartRefreshLayout3.f3271C0.mo6709d(smartRefreshLayout3, this.f3355d);
            Objects.requireNonNull(SmartRefreshLayout.this);
            if (d < Integer.MAX_VALUE) {
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                if (smartRefreshLayout4.f3324n || smartRefreshLayout4.f3325n0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (smartRefreshLayout5.f3324n) {
                        float f = smartRefreshLayout5.f3318k;
                        smartRefreshLayout5.f3314i = f;
                        smartRefreshLayout5.f3304d = 0;
                        smartRefreshLayout5.f3324n = false;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout5.f3316j, (f + smartRefreshLayout5.f3300b) - (smartRefreshLayout5.f3298a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout6.f3316j, smartRefreshLayout6.f3318k + smartRefreshLayout6.f3300b, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                    if (smartRefreshLayout7.f3325n0) {
                        smartRefreshLayout7.f3323m0 = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout7.f3316j, smartRefreshLayout7.f3318k, 0));
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        smartRefreshLayout8.f3325n0 = false;
                        smartRefreshLayout8.f3304d = 0;
                    }
                }
                SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                int i2 = smartRefreshLayout9.f3300b;
                if (i2 > 0) {
                    ValueAnimator h = smartRefreshLayout9.m11333h(0, d, smartRefreshLayout9.f3348z, smartRefreshLayout9.f3308f);
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    if (smartRefreshLayout10.f3301b0) {
                        animatorUpdateListener = ((RefreshContentWrapper) smartRefreshLayout10.f3274E0).m3285e(smartRefreshLayout10.f3300b);
                    }
                    if (h != null && animatorUpdateListener != null) {
                        h.addUpdateListener(animatorUpdateListener);
                    }
                } else if (i2 < 0) {
                    smartRefreshLayout9.m11333h(0, d, smartRefreshLayout9.f3348z, smartRefreshLayout9.f3308f);
                } else {
                    ((C0561l) smartRefreshLayout9.f3277H0).m11318b(0, false);
                    ((C0561l) SmartRefreshLayout.this.f3277H0).m11316d(RefreshState.None);
                }
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$g */
    /* loaded from: classes.dex */
    public class RunnableC0552g implements Runnable {

        /* renamed from: a */
        public int f3356a = 0;

        /* renamed from: b */
        public final /* synthetic */ int f3357b;

        /* renamed from: c */
        public final /* synthetic */ boolean f3358c;

        /* renamed from: d */
        public final /* synthetic */ boolean f3359d;

        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$g$a */
        /* loaded from: classes.dex */
        public class RunnableC0553a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ int f3360a;

            /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$g$a$a */
            /* loaded from: classes.dex */
            public class C0554a extends AnimatorListenerAdapter {
                public C0554a() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (animator == null || animator.getDuration() != 0) {
                        RunnableC0552g gVar = RunnableC0552g.this;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.f3285O0 = false;
                        if (gVar.f3358c) {
                            smartRefreshLayout.m11320z(true);
                        }
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.f3278I0 == RefreshState.LoadFinish) {
                            smartRefreshLayout2.m11322x(RefreshState.None);
                        }
                    }
                }
            }

            public RunnableC0553a(int i) {
                this.f3360a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener;
                ValueAnimator valueAnimator;
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.f3299a0 || this.f3360a >= 0) {
                    animatorUpdateListener = null;
                } else {
                    animatorUpdateListener = ((RefreshContentWrapper) smartRefreshLayout.f3274E0).m3285e(smartRefreshLayout.f3300b);
                    if (animatorUpdateListener != null) {
                        ((RefreshContentWrapper) animatorUpdateListener).onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                }
                C0554a aVar = new C0554a();
                RunnableC0552g gVar = RunnableC0552g.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i = smartRefreshLayout2.f3300b;
                if (i > 0) {
                    valueAnimator = ((C0561l) smartRefreshLayout2.f3277H0).m11319a(0);
                } else {
                    if (animatorUpdateListener != null || i == 0) {
                        ValueAnimator valueAnimator2 = smartRefreshLayout2.f3293S0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.setDuration(0L);
                            SmartRefreshLayout.this.f3293S0.cancel();
                            SmartRefreshLayout.this.f3293S0 = null;
                        }
                        ((C0561l) SmartRefreshLayout.this.f3277H0).m11318b(0, false);
                        ((C0561l) SmartRefreshLayout.this.f3277H0).m11316d(RefreshState.None);
                    } else if (!gVar.f3358c || !smartRefreshLayout2.f3290R) {
                        valueAnimator = ((C0561l) smartRefreshLayout2.f3277H0).m11319a(0);
                    } else {
                        int i2 = smartRefreshLayout2.f3337t0;
                        if (i >= (-i2)) {
                            smartRefreshLayout2.m11322x(RefreshState.None);
                        } else {
                            valueAnimator = ((C0561l) smartRefreshLayout2.f3277H0).m11319a(-i2);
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

        public RunnableC0552g(int i, boolean z, boolean z2) {
            this.f3357b = i;
            this.f3358c = z;
            this.f3359d = z2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x00a6, code lost:
            if (((tencent.p639tq.RefreshContentWrapper) r6.f3274E0).m3289a() != false) goto L43;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 317
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.RunnableC0552g.run():void");
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h */
    /* loaded from: classes.dex */
    public class RunnableC0555h implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ float f3361a;

        /* renamed from: b */
        public final /* synthetic */ int f3362b;

        /* renamed from: c */
        public final /* synthetic */ boolean f3363c;

        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a */
        /* loaded from: classes.dex */
        public class C0556a implements ValueAnimator.AnimatorUpdateListener {
            public C0556a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.f3293S0 != null && smartRefreshLayout.f3271C0 != null) {
                    ((C0561l) smartRefreshLayout.f3277H0).m11318b(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                }
            }
        }

        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$b */
        /* loaded from: classes.dex */
        public class C0557b extends AnimatorListenerAdapter {
            public C0557b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f3293S0 = null;
                    if (smartRefreshLayout.f3271C0 != null) {
                        RefreshState bVar = smartRefreshLayout.f3278I0;
                        RefreshState bVar2 = RefreshState.ReleaseToRefresh;
                        if (bVar != bVar2) {
                            ((C0561l) smartRefreshLayout.f3277H0).m11316d(bVar2);
                        }
                        RunnableC0555h hVar = RunnableC0555h.this;
                        SmartRefreshLayout.this.setStateRefreshing(!hVar.f3363c);
                        return;
                    }
                    ((C0561l) smartRefreshLayout.f3277H0).m11316d(RefreshState.None);
                }
            }
        }

        public RunnableC0555h(float f, int i, boolean z) {
            this.f3361a = f;
            this.f3362b = i;
            this.f3363c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f3279J0 == RefreshState.Refreshing) {
                ValueAnimator valueAnimator = smartRefreshLayout.f3293S0;
                if (valueAnimator != null) {
                    valueAnimator.setDuration(0L);
                    SmartRefreshLayout.this.f3293S0.cancel();
                    SmartRefreshLayout.this.f3293S0 = null;
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                smartRefreshLayout2.f3316j = smartRefreshLayout2.getMeasuredWidth() / 2.0f;
                ((C0561l) SmartRefreshLayout.this.f3277H0).m11316d(RefreshState.PullDownToRefresh);
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                int i = smartRefreshLayout3.f3333r0;
                float f = i == 0 ? smartRefreshLayout3.f3349z0 : i;
                float f2 = this.f3361a;
                if (f2 < 10.0f) {
                    f2 *= f;
                }
                smartRefreshLayout3.f3293S0 = ValueAnimator.ofInt(smartRefreshLayout3.f3300b, (int) f2);
                SmartRefreshLayout.this.f3293S0.setDuration(this.f3362b);
                ValueAnimator valueAnimator2 = SmartRefreshLayout.this.f3293S0;
                float f3 = SmartUtil.f20402a;
                valueAnimator2.setInterpolator(new SmartUtil(0));
                SmartRefreshLayout.this.f3293S0.addUpdateListener(new C0556a());
                SmartRefreshLayout.this.f3293S0.addListener(new C0557b());
                SmartRefreshLayout.this.f3293S0.start();
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$i */
    /* loaded from: classes.dex */
    public class RunnableC0558i implements Runnable {

        /* renamed from: b */
        public int f3365b;

        /* renamed from: e */
        public float f3368e;

        /* renamed from: a */
        public int f3364a = 0;

        /* renamed from: d */
        public float f3367d = 0.0f;

        /* renamed from: c */
        public long f3366c = AnimationUtils.currentAnimationTimeMillis();

        public RunnableC0558i(float f, int i) {
            this.f3368e = f;
            this.f3365b = i;
            SmartRefreshLayout.this.f3276G0.postDelayed(this, 10);
            if (f > 0.0f) {
                ((C0561l) SmartRefreshLayout.this.f3277H0).m11316d(RefreshState.PullDownToRefresh);
                return;
            }
            ((C0561l) SmartRefreshLayout.this.f3277H0).m11316d(RefreshState.PullUpToLoad);
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f3291R0 == this && !smartRefreshLayout.f3278I0.isFinishing) {
                if (Math.abs(smartRefreshLayout.f3300b) < Math.abs(this.f3365b)) {
                    int i = this.f3364a + 1;
                    this.f3364a = i;
                    this.f3368e = (float) (Math.pow(0.949999988079071d, i * 2) * this.f3368e);
                } else if (this.f3365b != 0) {
                    int i2 = this.f3364a + 1;
                    this.f3364a = i2;
                    this.f3368e = (float) (Math.pow(0.44999998807907104d, i2 * 2) * this.f3368e);
                } else {
                    int i3 = this.f3364a + 1;
                    this.f3364a = i3;
                    this.f3368e = (float) (Math.pow(0.8500000238418579d, i3 * 2) * this.f3368e);
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float f = this.f3368e * ((((float) (currentAnimationTimeMillis - this.f3366c)) * 1.0f) / 1000.0f);
                if (Math.abs(f) >= 1.0f) {
                    this.f3366c = currentAnimationTimeMillis;
                    float f2 = this.f3367d + f;
                    this.f3367d = f2;
                    SmartRefreshLayout.this.m11323w(f2);
                    SmartRefreshLayout.this.f3276G0.postDelayed(this, 10);
                    return;
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                RefreshState bVar = smartRefreshLayout2.f3279J0;
                boolean z = bVar.isDragging;
                if (z && bVar.isHeader) {
                    ((C0561l) smartRefreshLayout2.f3277H0).m11316d(RefreshState.PullDownCanceled);
                } else if (z && bVar.isFooter) {
                    ((C0561l) smartRefreshLayout2.f3277H0).m11316d(RefreshState.PullUpCanceled);
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                smartRefreshLayout3.f3291R0 = null;
                if (Math.abs(smartRefreshLayout3.f3300b) >= Math.abs(this.f3365b)) {
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    smartRefreshLayout4.m11333h(this.f3365b, 0, smartRefreshLayout4.f3348z, Math.min(Math.max((int) (Math.abs(SmartRefreshLayout.this.f3300b - this.f3365b) / SmartUtil.f20402a), 30), 100) * 10);
                }
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$j */
    /* loaded from: classes.dex */
    public class RunnableC0559j implements Runnable {

        /* renamed from: a */
        public int f3369a;

        /* renamed from: b */
        public float f3370b;

        /* renamed from: c */
        public long f3371c = 0;

        /* renamed from: d */
        public long f3372d = AnimationUtils.currentAnimationTimeMillis();

        public RunnableC0559j(float f) {
            this.f3370b = f;
            this.f3369a = SmartRefreshLayout.this.f3300b;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f3291R0 == this && !smartRefreshLayout.f3278I0.isFinishing) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float pow = (float) (Math.pow(0.98f, ((float) (currentAnimationTimeMillis - this.f3371c)) / (1000.0f / 10)) * this.f3370b);
                this.f3370b = pow;
                float f = ((((float) (currentAnimationTimeMillis - this.f3372d)) * 1.0f) / 1000.0f) * pow;
                if (Math.abs(f) > 1.0f) {
                    this.f3372d = currentAnimationTimeMillis;
                    int i = (int) (this.f3369a + f);
                    this.f3369a = i;
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.f3300b * i > 0) {
                        ((C0561l) smartRefreshLayout2.f3277H0).m11318b(i, true);
                        SmartRefreshLayout.this.f3276G0.postDelayed(this, 10);
                        return;
                    }
                    smartRefreshLayout2.f3291R0 = null;
                    ((C0561l) smartRefreshLayout2.f3277H0).m11318b(0, true);
                    View view = ((RefreshContentWrapper) SmartRefreshLayout.this.f3274E0).f20878c;
                    int i2 = (int) (-this.f3370b);
                    float f2 = SmartUtil.f20402a;
                    if (view instanceof ScrollView) {
                        ((ScrollView) view).fling(i2);
                    } else if (view instanceof AbsListView) {
                        ((AbsListView) view).fling(i2);
                    } else if (view instanceof WebView) {
                        ((WebView) view).flingScroll(0, i2);
                    } else if (view instanceof NestedScrollView) {
                        ((NestedScrollView) view).m12310p(i2);
                    } else if (view instanceof RecyclerView) {
                        ((RecyclerView) view).fling(0, i2);
                    }
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.f3285O0 && f > 0.0f) {
                        smartRefreshLayout3.f3285O0 = false;
                        return;
                    }
                    return;
                }
                SmartRefreshLayout.this.f3291R0 = null;
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$l */
    /* loaded from: classes.dex */
    public class C0561l implements RefreshKernel {
        public C0561l() {
        }

        /* renamed from: a */
        public ValueAnimator m11319a(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.m11333h(i, 0, smartRefreshLayout.f3348z, smartRefreshLayout.f3308f);
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x00ab  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00c0  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public tencent.p453nq.RefreshKernel m11318b(int r17, boolean r18) {
            /*
                Method dump skipped, instructions count: 859
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.C0561l.m11318b(int, boolean):tencent.nq.e");
        }

        /* renamed from: c */
        public RefreshKernel m11317c(RefreshComponent aVar, int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f3275F0 == null && i != 0) {
                smartRefreshLayout.f3275F0 = new Paint();
            }
            if (aVar.equals(SmartRefreshLayout.this.f3271C0)) {
                SmartRefreshLayout.this.f3281L0 = i;
            } else if (aVar.equals(SmartRefreshLayout.this.f3273D0)) {
                SmartRefreshLayout.this.f3282M0 = i;
            }
            return this;
        }

        /* renamed from: d */
        public RefreshKernel m11316d(RefreshState bVar) {
            switch (bVar.ordinal()) {
                case 0:
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    RefreshState bVar2 = smartRefreshLayout.f3278I0;
                    RefreshState bVar3 = RefreshState.None;
                    if (bVar2 != bVar3 && smartRefreshLayout.f3300b == 0) {
                        smartRefreshLayout.m11322x(bVar3);
                        return null;
                    } else if (smartRefreshLayout.f3300b == 0) {
                        return null;
                    } else {
                        m11319a(0);
                        return null;
                    }
                case 1:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.f3278I0.isOpening || !smartRefreshLayout2.m11325u(smartRefreshLayout2.f3268B)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.m11322x(RefreshState.PullDownToRefresh);
                    return null;
                case 2:
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.m11325u(smartRefreshLayout3.f3270C)) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        RefreshState bVar4 = smartRefreshLayout4.f3278I0;
                        if (!bVar4.isOpening && !bVar4.isFinishing && (!smartRefreshLayout4.f3311g0 || !smartRefreshLayout4.f3290R || !smartRefreshLayout4.f3313h0)) {
                            smartRefreshLayout4.m11322x(RefreshState.PullUpToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpToLoad);
                    return null;
                case 3:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (smartRefreshLayout5.f3278I0.isOpening || !smartRefreshLayout5.m11325u(smartRefreshLayout5.f3268B)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownCanceled);
                        return null;
                    }
                    SmartRefreshLayout.this.m11322x(RefreshState.PullDownCanceled);
                    m11316d(RefreshState.None);
                    return null;
                case 4:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.m11325u(smartRefreshLayout6.f3270C)) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout7.f3278I0.isOpening && (!smartRefreshLayout7.f3311g0 || !smartRefreshLayout7.f3290R || !smartRefreshLayout7.f3313h0)) {
                            smartRefreshLayout7.m11322x(RefreshState.PullUpCanceled);
                            m11316d(RefreshState.None);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpCanceled);
                    return null;
                case 5:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.f3278I0.isOpening || !smartRefreshLayout8.m11325u(smartRefreshLayout8.f3268B)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.m11322x(RefreshState.ReleaseToRefresh);
                    return null;
                case 6:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.m11325u(smartRefreshLayout9.f3270C)) {
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        RefreshState bVar5 = smartRefreshLayout10.f3278I0;
                        if (!bVar5.isOpening && !bVar5.isFinishing && (!smartRefreshLayout10.f3311g0 || !smartRefreshLayout10.f3290R || !smartRefreshLayout10.f3313h0)) {
                            smartRefreshLayout10.m11322x(RefreshState.ReleaseToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToLoad);
                    return null;
                case 7:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (smartRefreshLayout11.f3278I0.isOpening || !smartRefreshLayout11.m11325u(smartRefreshLayout11.f3268B)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToTwoLevel);
                        return null;
                    }
                    SmartRefreshLayout.this.m11322x(RefreshState.ReleaseToTwoLevel);
                    return null;
                case 8:
                default:
                    SmartRefreshLayout.this.m11322x(bVar);
                    return null;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (smartRefreshLayout12.f3278I0.isOpening || !smartRefreshLayout12.m11325u(smartRefreshLayout12.f3268B)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.m11322x(RefreshState.RefreshReleased);
                    return null;
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (smartRefreshLayout13.f3278I0.isOpening || !smartRefreshLayout13.m11325u(smartRefreshLayout13.f3270C)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.LoadReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.m11322x(RefreshState.LoadReleased);
                    return null;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    return null;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    return null;
            }
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public static void setDefaultRefreshFooterCreator(DefaultRefreshFooterCreator bVar) {
        f3262T0 = bVar;
    }

    public static void setDefaultRefreshHeaderCreator(DefaultRefreshHeaderCreator cVar) {
        f3263U0 = cVar;
    }

    public static void setDefaultRefreshInitializer(DefaultRefreshInitializer dVar) {
        f3264V0 = dVar;
    }

    /* renamed from: A */
    public RefreshLayout m11341A(RefreshHeader dVar) {
        RefreshComponent aVar;
        RefreshComponent aVar2 = this.f3271C0;
        if (aVar2 != null) {
            super.removeView(aVar2.getView());
        }
        this.f3271C0 = dVar;
        this.f3281L0 = 0;
        this.f3335s0 = DimensionStatus.f16547c;
        C0560k kVar = new C0560k(-1, -2);
        ViewGroup.LayoutParams layoutParams = dVar.getView().getLayoutParams();
        if (layoutParams instanceof C0560k) {
            kVar = (C0560k) layoutParams;
        }
        if (this.f3271C0.getSpinnerStyle().f16587b) {
            super.addView(this.f3271C0.getView(), getChildCount(), kVar);
        } else {
            super.addView(this.f3271C0.getView(), 0, kVar);
        }
        int[] iArr = this.f3266A;
        if (!(iArr == null || (aVar = this.f3271C0) == null)) {
            aVar.setPrimaryColors(iArr);
        }
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a9, code lost:
        if (r14.f3300b >= (-r14.f3337t0)) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b5, code lost:
        if (r14.f3300b > r14.f3333r0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f3, code lost:
        if (r4 <= r14.f3333r0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00fa, code lost:
        if (r4 >= (-r14.f3337t0)) goto L74;
     */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m11340B(float r14) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.m11340B(float):boolean");
    }

    @Override // android.view.View
    public void computeScroll() {
        RefreshState bVar;
        this.f3344x.getCurrY();
        if (this.f3344x.computeScrollOffset()) {
            int finalY = this.f3344x.getFinalY();
            if ((finalY >= 0 || ((!this.f3268B && !this.f3295U) || !((RefreshContentWrapper) this.f3274E0).m3288b())) && (finalY <= 0 || ((!this.f3270C && !this.f3295U) || !((RefreshContentWrapper) this.f3274E0).m3289a()))) {
                this.f3287P0 = true;
                invalidate();
                return;
            }
            if (this.f3287P0) {
                float currVelocity = finalY > 0 ? -this.f3344x.getCurrVelocity() : this.f3344x.getCurrVelocity();
                if (this.f3293S0 == null) {
                    if (currVelocity > 0.0f && ((bVar = this.f3278I0) == RefreshState.Refreshing || bVar == RefreshState.TwoLevel)) {
                        this.f3291R0 = new RunnableC0558i(currVelocity, this.f3333r0);
                    } else if (currVelocity < 0.0f && (this.f3278I0 == RefreshState.Loading || ((this.f3290R && this.f3311g0 && this.f3313h0 && m11325u(this.f3270C)) || (this.f3296V && !this.f3311g0 && m11325u(this.f3270C) && this.f3278I0 != RefreshState.Refreshing)))) {
                        this.f3291R0 = new RunnableC0558i(currVelocity, -this.f3337t0);
                    } else if (this.f3300b == 0 && this.f3294T) {
                        this.f3291R0 = new RunnableC0558i(currVelocity, 0);
                    }
                }
            }
            this.f3344x.forceFinished(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x00e2, code lost:
        if (r6 != 3) goto L209;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 904
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        RefreshContent bVar = this.f3274E0;
        View view2 = bVar != null ? ((RefreshContentWrapper) bVar).f20876a : null;
        RefreshComponent aVar = this.f3271C0;
        if (aVar != null && aVar.getView() == view) {
            if (!m11325u(this.f3268B) || (!this.f3292S && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int max = Math.max(view2.getPaddingTop() + view2.getTop() + this.f3300b, view.getTop());
                int i = this.f3281L0;
                if (!(i == 0 || (paint2 = this.f3275F0) == null)) {
                    paint2.setColor(i);
                    if (this.f3271C0.getSpinnerStyle().f16588c) {
                        max = view.getBottom();
                    } else if (this.f3271C0.getSpinnerStyle() == SpinnerStyle.f16580d) {
                        max = view.getBottom() + this.f3300b;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), max, this.f3275F0);
                }
                if ((this.f3272D && this.f3271C0.getSpinnerStyle() == SpinnerStyle.f16582f) || this.f3271C0.getSpinnerStyle().f16588c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        RefreshComponent aVar2 = this.f3273D0;
        if (aVar2 != null && aVar2.getView() == view) {
            if (!m11325u(this.f3270C) || (!this.f3292S && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int min = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.f3300b, view.getBottom());
                int i2 = this.f3282M0;
                if (!(i2 == 0 || (paint = this.f3275F0) == null)) {
                    paint.setColor(i2);
                    if (this.f3273D0.getSpinnerStyle().f16588c) {
                        min = view.getTop();
                    } else if (this.f3273D0.getSpinnerStyle() == SpinnerStyle.f16580d) {
                        min = view.getTop() + this.f3300b;
                    }
                    canvas.drawRect(0.0f, min, getWidth(), view.getBottom(), this.f3275F0);
                }
                if ((this.f3284O && this.f3273D0.getSpinnerStyle() == SpinnerStyle.f16582f) || this.f3273D0.getSpinnerStyle().f16588c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), min, view.getRight(), view.getBottom());
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0560k(getContext(), attributeSet);
    }

    @Override // tencent.p453nq.RefreshLayout
    public ViewGroup getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f3331q0.m6543a();
    }

    public RefreshFooter getRefreshFooter() {
        RefreshComponent aVar = this.f3273D0;
        if (aVar instanceof RefreshFooter) {
            return (RefreshFooter) aVar;
        }
        return null;
    }

    public RefreshHeader getRefreshHeader() {
        RefreshComponent aVar = this.f3271C0;
        if (aVar instanceof RefreshHeader) {
            return (RefreshHeader) aVar;
        }
        return null;
    }

    public RefreshState getState() {
        return this.f3278I0;
    }

    /* renamed from: h */
    public ValueAnimator m11333h(int i, int i2, Interpolator interpolator, int i3) {
        if (this.f3300b == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.f3293S0;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.f3293S0.cancel();
            this.f3293S0 = null;
        }
        this.f3291R0 = null;
        ValueAnimator ofInt = ValueAnimator.ofInt(this.f3300b, i);
        this.f3293S0 = ofInt;
        ofInt.setDuration(i3);
        this.f3293S0.setInterpolator(interpolator);
        this.f3293S0.addListener(new C0548c());
        this.f3293S0.addUpdateListener(new C0549d());
        this.f3293S0.setStartDelay(i2);
        this.f3293S0.start();
        return this.f3293S0;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f3305d0 && (this.f3295U || this.f3268B || this.f3270C);
    }

    /* renamed from: k */
    public boolean m11332k(int i, int i2, float f, boolean z) {
        if (this.f3278I0 != RefreshState.None || !m11325u(this.f3268B)) {
            return false;
        }
        RunnableC0555h hVar = new RunnableC0555h(f, i2, z);
        setViceState(RefreshState.Refreshing);
        if (i > 0) {
            this.f3276G0.postDelayed(hVar, i);
            return true;
        }
        hVar.run();
        return true;
    }

    /* renamed from: l */
    public boolean m11331l() {
        return m11332k(this.f3283N0 ? 0 : 400, this.f3308f, (this.f3345x0 + this.f3349z0) / 2.0f, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        RefreshComponent aVar;
        RefreshComponent aVar2;
        DefaultRefreshHeaderCreator cVar;
        super.onAttachedToWindow();
        boolean z = true;
        this.f3283N0 = true;
        if (!isInEditMode()) {
            if (this.f3271C0 == null && (cVar = f3263U0) != null) {
                RefreshHeader a = cVar.m4478a(getContext(), this);
                if (a != null) {
                    m11341A(a);
                } else {
                    throw new RuntimeException("DefaultRefreshHeaderCreator can not return null");
                }
            }
            if (this.f3273D0 == null) {
                DefaultRefreshFooterCreator bVar = f3262T0;
                if (bVar != null) {
                    RefreshFooter a2 = bVar.m4479a(getContext(), this);
                    if (a2 != null) {
                        RefreshComponent aVar3 = this.f3273D0;
                        if (aVar3 != null) {
                            super.removeView(aVar3.getView());
                        }
                        this.f3273D0 = a2;
                        this.f3285O0 = false;
                        this.f3282M0 = 0;
                        this.f3313h0 = false;
                        this.f3339u0 = DimensionStatus.f16547c;
                        this.f3270C = !this.f3315i0 || this.f3270C;
                        ViewGroup.LayoutParams kVar = new C0560k(-1, -2);
                        ViewGroup.LayoutParams layoutParams = a2.getView().getLayoutParams();
                        if (layoutParams instanceof C0560k) {
                            kVar = (C0560k) layoutParams;
                        }
                        if (this.f3273D0.getSpinnerStyle().f16587b) {
                            super.addView(this.f3273D0.getView(), getChildCount(), kVar);
                        } else {
                            super.addView(this.f3273D0.getView(), 0, kVar);
                        }
                        int[] iArr = this.f3266A;
                        if (!(iArr == null || (aVar2 = this.f3273D0) == null)) {
                            aVar2.setPrimaryColors(iArr);
                        }
                    } else {
                        throw new RuntimeException("DefaultRefreshFooterCreator can not return null");
                    }
                }
            } else {
                this.f3270C = this.f3270C || !this.f3315i0;
            }
            if (this.f3274E0 == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    RefreshComponent aVar4 = this.f3271C0;
                    if ((aVar4 == null || childAt != aVar4.getView()) && ((aVar = this.f3273D0) == null || childAt != aVar.getView())) {
                        this.f3274E0 = new RefreshContentWrapper(childAt);
                    }
                }
            }
            if (this.f3274E0 == null) {
                int c = SmartUtil.m3442c(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R.string.srl_content_empty);
                super.addView(textView, 0, new C0560k(-1, -1));
                RefreshContentWrapper aVar5 = new RefreshContentWrapper(textView);
                this.f3274E0 = aVar5;
                aVar5.f20876a.setPadding(c, c, c, c);
            }
            View findViewById = findViewById(this.f3330q);
            View findViewById2 = findViewById(this.f3332r);
            RefreshContentWrapper aVar6 = (RefreshContentWrapper) this.f3274E0;
            Objects.requireNonNull(aVar6);
            ViewGroup viewGroup = null;
            aVar6.f20884i.f20052b = null;
            RefreshContentWrapper aVar7 = (RefreshContentWrapper) this.f3274E0;
            aVar7.f20884i.f20053c = this.f3303c0;
            RefreshKernel eVar = this.f3277H0;
            View view = aVar7.f20876a;
            boolean isInEditMode = view.isInEditMode();
            ViewGroup viewGroup2 = null;
            while (true) {
                if (viewGroup2 != null && (!(viewGroup2 instanceof NestedScrollingParent) || (viewGroup2 instanceof NestedScrollingChild))) {
                    break;
                }
                boolean z2 = viewGroup2 == null ? z : false;
                LinkedList linkedList = new LinkedList();
                linkedList.add(view);
                ViewGroup viewGroup3 = viewGroup;
                while (linkedList.size() > 0 && viewGroup3 == null) {
                    View view2 = (View) linkedList.poll();
                    if (view2 != null) {
                        if ((z2 || view2 != view) && SmartUtil.m3441d(view2)) {
                            viewGroup3 = view2;
                        } else if (view2 instanceof ViewGroup) {
                            ViewGroup viewGroup4 = (ViewGroup) view2;
                            for (int i2 = 0; i2 < viewGroup4.getChildCount(); i2++) {
                                linkedList.add(viewGroup4.getChildAt(i2));
                            }
                        }
                    }
                }
                if (viewGroup3 == null) {
                    viewGroup3 = view;
                }
                if (viewGroup3 == viewGroup2) {
                    break;
                }
                z = true;
                if (!isInEditMode) {
                    try {
                        if (viewGroup3 instanceof CoordinatorLayout) {
                            SmartRefreshLayout.this.setNestedScrollingEnabled(false);
                            ViewGroup viewGroup5 = viewGroup3;
                            int childCount2 = viewGroup5.getChildCount();
                            while (true) {
                                childCount2--;
                                if (childCount2 >= 0) {
                                    View childAt2 = viewGroup5.getChildAt(childCount2);
                                    if (childAt2 instanceof AppBarLayout) {
                                        ((AppBarLayout) childAt2).m11899a(new DesignUtil(aVar7));
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                view = viewGroup3;
                viewGroup2 = view;
                viewGroup = null;
            }
            if (viewGroup2 != null) {
                aVar7.f20878c = viewGroup2;
            }
            if (!(findViewById == null && findViewById2 == null)) {
                aVar7.f20879d = findViewById;
                aVar7.f20880e = findViewById2;
                FrameLayout frameLayout = new FrameLayout(aVar7.f20876a.getContext());
                C0561l lVar = (C0561l) eVar;
                int indexOfChild = SmartRefreshLayout.this.getLayout().indexOfChild(aVar7.f20876a);
                SmartRefreshLayout.this.getLayout().removeView(aVar7.f20876a);
                frameLayout.addView(aVar7.f20876a, 0, new ViewGroup.LayoutParams(-1, -1));
                SmartRefreshLayout.this.getLayout().addView(frameLayout, indexOfChild, aVar7.f20876a.getLayoutParams());
                aVar7.f20876a = frameLayout;
                if (findViewById != null) {
                    findViewById.setTag(R.id.srl_tag, "fixed-top");
                    ViewGroup.LayoutParams layoutParams2 = findViewById.getLayoutParams();
                    ViewGroup viewGroup6 = (ViewGroup) findViewById.getParent();
                    int indexOfChild2 = viewGroup6.indexOfChild(findViewById);
                    viewGroup6.removeView(findViewById);
                    layoutParams2.height = SmartUtil.m3438g(findViewById);
                    viewGroup6.addView(new Space(aVar7.f20876a.getContext()), indexOfChild2, layoutParams2);
                    frameLayout.addView(findViewById, 1, layoutParams2);
                }
                if (findViewById2 != null) {
                    findViewById2.setTag(R.id.srl_tag, "fixed-bottom");
                    ViewGroup.LayoutParams layoutParams3 = findViewById2.getLayoutParams();
                    ViewGroup viewGroup7 = (ViewGroup) findViewById2.getParent();
                    int indexOfChild3 = viewGroup7.indexOfChild(findViewById2);
                    viewGroup7.removeView(findViewById2);
                    FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(layoutParams3);
                    layoutParams3.height = SmartUtil.m3438g(findViewById2);
                    viewGroup7.addView(new Space(aVar7.f20876a.getContext()), indexOfChild3, layoutParams3);
                    layoutParams4.gravity = 80;
                    frameLayout.addView(findViewById2, 1, layoutParams4);
                }
            }
            if (this.f3300b != 0) {
                m11322x(RefreshState.None);
                RefreshContent bVar2 = this.f3274E0;
                this.f3300b = 0;
                ((RefreshContentWrapper) bVar2).m3286d(0, this.f3334s, this.f3336t);
            }
        }
        int[] iArr2 = this.f3266A;
        if (iArr2 != null) {
            RefreshComponent aVar8 = this.f3271C0;
            if (aVar8 != null) {
                aVar8.setPrimaryColors(iArr2);
            }
            RefreshComponent aVar9 = this.f3273D0;
            if (aVar9 != null) {
                aVar9.setPrimaryColors(this.f3266A);
            }
        }
        RefreshContent bVar3 = this.f3274E0;
        if (bVar3 != null) {
            super.bringChildToFront(((RefreshContentWrapper) bVar3).f20876a);
        }
        RefreshComponent aVar10 = this.f3271C0;
        if (aVar10 != null && aVar10.getSpinnerStyle().f16587b) {
            super.bringChildToFront(this.f3271C0.getView());
        }
        RefreshComponent aVar11 = this.f3273D0;
        if (aVar11 != null && aVar11.getSpinnerStyle().f16587b) {
            super.bringChildToFront(this.f3273D0.getView());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3283N0 = false;
        this.f3315i0 = true;
        this.f3291R0 = null;
        ValueAnimator valueAnimator = this.f3293S0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f3293S0.removeAllUpdateListeners();
            this.f3293S0.setDuration(0L);
            this.f3293S0.cancel();
            this.f3293S0 = null;
        }
        RefreshComponent aVar = this.f3271C0;
        if (aVar != null && this.f3278I0 == RefreshState.Refreshing) {
            aVar.mo6709d(this, false);
        }
        RefreshComponent aVar2 = this.f3273D0;
        if (aVar2 != null && this.f3278I0 == RefreshState.Loading) {
            aVar2.mo6709d(this, false);
        }
        if (this.f3300b != 0) {
            ((C0561l) this.f3277H0).m11318b(0, true);
        }
        RefreshState bVar = this.f3278I0;
        RefreshState bVar2 = RefreshState.None;
        if (bVar != bVar2) {
            m11322x(bVar2);
        }
        Handler handler = this.f3276G0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f3285O0 = false;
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
            if (r0 > r1) goto L9e
            r2 = -1
            r3 = 0
            r5 = r2
            r4 = r3
            r6 = r4
        Lf:
            r7 = 2
            r8 = 1
            if (r4 >= r0) goto L33
            android.view.View r9 = super.getChildAt(r4)
            boolean r10 = tencent.p608sq.SmartUtil.m3441d(r9)
            if (r10 == 0) goto L24
            if (r6 < r7) goto L21
            if (r4 != r8) goto L24
        L21:
            r5 = r4
            r6 = r7
            goto L30
        L24:
            boolean r7 = r9 instanceof tencent.p453nq.RefreshComponent
            if (r7 != 0) goto L30
            if (r6 >= r8) goto L30
            if (r4 <= 0) goto L2e
            r6 = r8
            goto L2f
        L2e:
            r6 = r3
        L2f:
            r5 = r4
        L30:
            int r4 = r4 + 1
            goto Lf
        L33:
            if (r5 < 0) goto L4d
            tencent.tq.a r4 = new tencent.tq.a
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.f3274E0 = r4
            if (r5 != r8) goto L48
            if (r0 != r1) goto L45
            goto L46
        L45:
            r7 = r2
        L46:
            r1 = r3
            goto L4f
        L48:
            if (r0 != r7) goto L4d
            r1 = r2
            r7 = r8
            goto L4f
        L4d:
            r1 = r2
            r7 = r1
        L4f:
            r4 = r3
        L50:
            if (r4 >= r0) goto L9d
            android.view.View r5 = super.getChildAt(r4)
            if (r4 == r1) goto L8b
            if (r4 == r7) goto L65
            if (r1 != r2) goto L65
            tencent.nq.a r6 = r11.f3271C0
            if (r6 != 0) goto L65
            boolean r6 = r5 instanceof tencent.p453nq.RefreshHeader
            if (r6 == 0) goto L65
            goto L8b
        L65:
            if (r4 == r7) goto L6d
            if (r7 != r2) goto L9a
            boolean r6 = r5 instanceof tencent.p453nq.RefreshFooter
            if (r6 == 0) goto L9a
        L6d:
            boolean r6 = r11.f3270C
            if (r6 != 0) goto L78
            boolean r6 = r11.f3315i0
            if (r6 != 0) goto L76
            goto L78
        L76:
            r6 = r3
            goto L79
        L78:
            r6 = r8
        L79:
            r11.f3270C = r6
            boolean r6 = r5 instanceof tencent.p453nq.RefreshFooter
            if (r6 == 0) goto L82
            tencent.nq.c r5 = (tencent.p453nq.RefreshFooter) r5
            goto L88
        L82:
            com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper r6 = new com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper
            r6.<init>(r5)
            r5 = r6
        L88:
            r11.f3273D0 = r5
            goto L9a
        L8b:
            boolean r6 = r5 instanceof tencent.p453nq.RefreshHeader
            if (r6 == 0) goto L92
            tencent.nq.d r5 = (tencent.p453nq.RefreshHeader) r5
            goto L98
        L92:
            com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper r6 = new com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper
            r6.<init>(r5)
            r5 = r6
        L98:
            r11.f3271C0 = r5
        L9a:
            int r4 = r4 + 1
            goto L50
        L9d:
            return
        L9e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "最多只支持3个子View，Most only support three sub view"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.onFinishInflate():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = super.getChildAt(i6);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(R.id.srl_tag))) {
                RefreshContent bVar = this.f3274E0;
                boolean z2 = true;
                if (bVar != null && ((RefreshContentWrapper) bVar).f20876a == childAt) {
                    boolean z3 = isInEditMode() && this.f3292S && m11325u(this.f3268B) && this.f3271C0 != null;
                    View view = ((RefreshContentWrapper) this.f3274E0).f20876a;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f3265W0;
                    int i7 = marginLayoutParams.leftMargin + paddingLeft;
                    int i8 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i7;
                    int measuredHeight = view.getMeasuredHeight() + i8;
                    if (z3 && m11324v(this.f3286P, this.f3271C0)) {
                        int i9 = this.f3333r0;
                        i8 += i9;
                        measuredHeight += i9;
                    }
                    view.layout(i7, i8, measuredWidth, measuredHeight);
                }
                RefreshComponent aVar = this.f3271C0;
                if (aVar != null && aVar.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.f3292S && m11325u(this.f3268B);
                    View view2 = this.f3271C0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f3265W0;
                    int i10 = marginLayoutParams2.leftMargin;
                    int i11 = marginLayoutParams2.topMargin + this.f3341v0;
                    int measuredWidth2 = view2.getMeasuredWidth() + i10;
                    int measuredHeight2 = view2.getMeasuredHeight() + i11;
                    if (!z4 && this.f3271C0.getSpinnerStyle() == SpinnerStyle.f16580d) {
                        int i12 = this.f3333r0;
                        i11 -= i12;
                        measuredHeight2 -= i12;
                    }
                    view2.layout(i10, i11, measuredWidth2, measuredHeight2);
                }
                RefreshComponent aVar2 = this.f3273D0;
                if (aVar2 != null && aVar2.getView() == childAt) {
                    if (!isInEditMode() || !this.f3292S || !m11325u(this.f3270C)) {
                        z2 = false;
                    }
                    View view3 = this.f3273D0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f3265W0;
                    SpinnerStyle spinnerStyle = this.f3273D0.getSpinnerStyle();
                    int i13 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (getMeasuredHeight() + marginLayoutParams3.topMargin) - this.f3343w0;
                    if (this.f3311g0 && this.f3313h0 && this.f3290R && this.f3274E0 != null && this.f3273D0.getSpinnerStyle() == SpinnerStyle.f16580d && m11325u(this.f3270C)) {
                        View view4 = ((RefreshContentWrapper) this.f3274E0).f20876a;
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == SpinnerStyle.f16584h) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.f3343w0;
                    } else {
                        if (z2 || spinnerStyle == SpinnerStyle.f16583g || spinnerStyle == SpinnerStyle.f16582f) {
                            i5 = this.f3337t0;
                        } else if (spinnerStyle.f16588c && this.f3300b < 0) {
                            i5 = Math.max(m11325u(this.f3270C) ? -this.f3300b : 0, 0);
                        }
                        measuredHeight3 -= i5;
                    }
                    view3.layout(i13, measuredHeight3, view3.getMeasuredWidth() + i13, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0264  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r19, int r20) {
        /*
            Method dump skipped, instructions count: 871
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.f3329p0.m6561a(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return (this.f3285O0 && f2 > 0.0f) || m11340B(-f2) || this.f3329p0.m6560b(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        int i3 = this.f3323m0;
        int i4 = 0;
        if (i2 * i3 > 0) {
            if (Math.abs(i2) > Math.abs(this.f3323m0)) {
                int i5 = this.f3323m0;
                this.f3323m0 = 0;
                i4 = i5;
            } else {
                this.f3323m0 -= i2;
                i4 = i2;
            }
            m11323w(this.f3323m0);
        } else if (i2 > 0 && this.f3285O0) {
            int i6 = i3 - i2;
            this.f3323m0 = i6;
            m11323w(i6);
            i4 = i2;
        }
        this.f3329p0.m6559c(i, i2 - i4, iArr, null);
        iArr[1] = iArr[1] + i4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ViewParent parent;
        boolean e = this.f3329p0.m6557e(i, i2, i3, i4, this.f3327o0);
        int i5 = i4 + this.f3327o0[1];
        if ((i5 < 0 && (this.f3268B || this.f3295U)) || (i5 > 0 && (this.f3270C || this.f3295U))) {
            int i6 = this.f3323m0;
            RefreshState bVar = this.f3279J0;
            if (bVar == RefreshState.None || bVar.isOpening) {
                ((C0561l) this.f3277H0).m11316d(i5 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
                if (!e && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i7 = this.f3323m0 - i5;
            this.f3323m0 = i7;
            m11323w(i7);
        }
        if (this.f3285O0 && i2 < 0) {
            this.f3285O0 = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f3331q0.f15278a = i;
        this.f3329p0.m6552j(i & 2);
        this.f3323m0 = this.f3300b;
        this.f3325n0 = true;
        m11326t(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) && (this.f3295U || this.f3268B || this.f3270C);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f3331q0.m6542b(0);
        this.f3325n0 = false;
        this.f3323m0 = 0;
        m11321y();
        this.f3329p0.m6550l(0);
    }

    /* renamed from: p */
    public RefreshLayout m11330p(int i, boolean z, boolean z2) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        RunnableC0552g gVar = new RunnableC0552g(i2, z2, z);
        if (i3 > 0) {
            this.f3276G0.postDelayed(gVar, i3);
        } else {
            gVar.run();
        }
        return this;
    }

    /* renamed from: q */
    public RefreshLayout m11329q() {
        m11327s(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f3280K0))), (int) IjkMediaCodecInfo.RANK_SECURE) << 16, true, Boolean.FALSE);
        return this;
    }

    /* renamed from: r */
    public RefreshLayout m11328r(int i) {
        m11327s(i, true, Boolean.FALSE);
        return this;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        View view = ((RefreshContentWrapper) this.f3274E0).f20878c;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (view.isNestedScrollingEnabled()) {
            this.f3328p = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: s */
    public RefreshLayout m11327s(int i, boolean z, Boolean bool) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        RunnableC0551f fVar = new RunnableC0551f(i2, bool, z);
        if (i3 > 0) {
            this.f3276G0.postDelayed(fVar, i3);
        } else {
            fVar.run();
        }
        return this;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f3305d0 = z;
        NestedScrollingChildHelper gVar = this.f3329p0;
        if (gVar.f15276d) {
            View view = gVar.f15275c;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            view.stopNestedScroll();
        }
        gVar.f15276d = z;
    }

    public void setStateDirectLoading(boolean z) {
        RefreshState bVar = this.f3278I0;
        RefreshState bVar2 = RefreshState.Loading;
        if (bVar != bVar2) {
            this.f3280K0 = System.currentTimeMillis();
            this.f3285O0 = true;
            m11322x(bVar2);
            m11330p(2000, true, false);
            RefreshComponent aVar = this.f3273D0;
            if (aVar != null) {
                float f = this.f3347y0;
                if (f < 10.0f) {
                    f *= this.f3337t0;
                }
                aVar.mo6705i(this, this.f3337t0, (int) f);
            }
        }
    }

    public void setStateLoading(boolean z) {
        C0546a aVar = new C0546a(z);
        m11322x(RefreshState.LoadReleased);
        ValueAnimator a = ((C0561l) this.f3277H0).m11319a(-this.f3337t0);
        if (a != null) {
            a.addListener(aVar);
        }
        RefreshComponent aVar2 = this.f3273D0;
        if (aVar2 != null) {
            float f = this.f3347y0;
            if (f < 10.0f) {
                f *= this.f3337t0;
            }
            aVar2.mo6711a(this, this.f3337t0, (int) f);
        }
        if (a == null) {
            aVar.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(boolean z) {
        C0547b bVar = new C0547b(z);
        m11322x(RefreshState.RefreshReleased);
        ValueAnimator a = ((C0561l) this.f3277H0).m11319a(this.f3333r0);
        if (a != null) {
            a.addListener(bVar);
        }
        RefreshComponent aVar = this.f3271C0;
        if (aVar != null) {
            float f = this.f3345x0;
            if (f < 10.0f) {
                f *= this.f3333r0;
            }
            aVar.mo6711a(this, this.f3333r0, (int) f);
        }
        if (a == null) {
            bVar.onAnimationEnd(null);
        }
    }

    public void setViceState(RefreshState bVar) {
        RefreshState bVar2 = this.f3278I0;
        if (bVar2.isDragging && bVar2.isHeader != bVar.isHeader) {
            m11322x(RefreshState.None);
        }
        if (this.f3279J0 != bVar) {
            this.f3279J0 = bVar;
        }
    }

    /* renamed from: t */
    public boolean m11326t(int i) {
        if (i == 0) {
            if (this.f3293S0 != null) {
                RefreshState bVar = this.f3278I0;
                if (bVar.isFinishing || bVar == RefreshState.TwoLevelReleased || bVar == RefreshState.RefreshReleased || bVar == RefreshState.LoadReleased) {
                    return true;
                }
                if (bVar == RefreshState.PullDownCanceled) {
                    ((C0561l) this.f3277H0).m11316d(RefreshState.PullDownToRefresh);
                } else if (bVar == RefreshState.PullUpCanceled) {
                    ((C0561l) this.f3277H0).m11316d(RefreshState.PullUpToLoad);
                }
                this.f3293S0.setDuration(0L);
                this.f3293S0.cancel();
                this.f3293S0 = null;
            }
            this.f3291R0 = null;
        }
        return this.f3293S0 != null;
    }

    /* renamed from: u */
    public boolean m11325u(boolean z) {
        return z && !this.f3297W;
    }

    /* renamed from: v */
    public boolean m11324v(boolean z, RefreshComponent aVar) {
        return z || this.f3297W || aVar == null || aVar.getSpinnerStyle() == SpinnerStyle.f16582f;
    }

    /* renamed from: w */
    public void m11323w(float f) {
        RefreshState bVar;
        float f2 = (!this.f3325n0 || this.f3303c0 || f >= 0.0f || ((RefreshContentWrapper) this.f3274E0).m3289a()) ? f : 0.0f;
        if (f2 > this.f3310g * 5 && getTag() == null && getTag(R.id.srl_tag) == null) {
            float f3 = this.f3318k;
            int i = this.f3310g;
            if (f3 < i / 6.0f && this.f3316j < i / 16.0f) {
                Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                setTag(R.id.srl_tag, "你这么死拉，臣妾做不到啊！");
            }
        }
        RefreshState bVar2 = this.f3278I0;
        if (bVar2 == RefreshState.TwoLevel && f2 > 0.0f) {
            ((C0561l) this.f3277H0).m11318b(Math.min((int) f2, getMeasuredHeight()), true);
        } else if (bVar2 == RefreshState.Refreshing && f2 >= 0.0f) {
            int i2 = this.f3333r0;
            if (f2 < i2) {
                ((C0561l) this.f3277H0).m11318b((int) f2, true);
            } else {
                float f4 = this.f3345x0;
                if (f4 < 10.0f) {
                    f4 *= i2;
                }
                double d = f4 - i2;
                int max = Math.max((this.f3310g * 4) / 3, getHeight());
                int i3 = this.f3333r0;
                double d2 = max - i3;
                double max2 = Math.max(0.0f, (f2 - i3) * this.f3320l);
                double d3 = -max2;
                if (d2 == 0.0d) {
                    d2 = 1.0d;
                }
                ((C0561l) this.f3277H0).m11318b(((int) Math.min((1.0d - Math.pow(100.0d, d3 / d2)) * d, max2)) + this.f3333r0, true);
            }
        } else if (f2 < 0.0f && (bVar2 == RefreshState.Loading || ((this.f3290R && this.f3311g0 && this.f3313h0 && m11325u(this.f3270C)) || (this.f3296V && !this.f3311g0 && m11325u(this.f3270C))))) {
            int i4 = this.f3337t0;
            if (f2 > (-i4)) {
                ((C0561l) this.f3277H0).m11318b((int) f2, true);
            } else {
                float f5 = this.f3347y0;
                if (f5 < 10.0f) {
                    f5 *= i4;
                }
                double d4 = f5 - i4;
                int max3 = Math.max((this.f3310g * 4) / 3, getHeight());
                int i5 = this.f3337t0;
                double d5 = max3 - i5;
                double d6 = -Math.min(0.0f, (i5 + f2) * this.f3320l);
                double d7 = -d6;
                if (d5 == 0.0d) {
                    d5 = 1.0d;
                }
                ((C0561l) this.f3277H0).m11318b(((int) (-Math.min((1.0d - Math.pow(100.0d, d7 / d5)) * d4, d6))) - this.f3337t0, true);
            }
        } else if (f2 >= 0.0f) {
            float f6 = this.f3345x0;
            double d8 = f6 < 10.0f ? this.f3333r0 * f6 : f6;
            double max4 = Math.max(this.f3310g / 2, getHeight());
            double max5 = Math.max(0.0f, this.f3320l * f2);
            double d9 = -max5;
            if (max4 == 0.0d) {
                max4 = 1.0d;
            }
            ((C0561l) this.f3277H0).m11318b((int) Math.min((1.0d - Math.pow(100.0d, d9 / max4)) * d8, max5), true);
        } else {
            float f7 = this.f3347y0;
            double d10 = f7 < 10.0f ? this.f3337t0 * f7 : f7;
            double max6 = Math.max(this.f3310g / 2, getHeight());
            double d11 = -Math.min(0.0f, this.f3320l * f2);
            ((C0561l) this.f3277H0).m11318b((int) (-Math.min((1.0d - Math.pow(100.0d, (-d11) / (max6 == 0.0d ? 1.0d : max6))) * d10, d11)), true);
        }
        if (this.f3296V && !this.f3311g0 && m11325u(this.f3270C) && f2 < 0.0f && (bVar = this.f3278I0) != RefreshState.Refreshing && bVar != RefreshState.Loading && bVar != RefreshState.LoadFinish) {
            if (this.f3309f0) {
                this.f3291R0 = null;
                ((C0561l) this.f3277H0).m11319a(-this.f3337t0);
            }
            setStateDirectLoading(false);
            this.f3276G0.postDelayed(new RunnableC0550e(), this.f3308f);
        }
    }

    /* renamed from: x */
    public void m11322x(RefreshState bVar) {
        RefreshState bVar2 = this.f3278I0;
        if (bVar2 != bVar) {
            this.f3278I0 = bVar;
            this.f3279J0 = bVar;
            RefreshComponent aVar = this.f3271C0;
            RefreshComponent aVar2 = this.f3273D0;
            if (aVar != null) {
                aVar.mo4476h(this, bVar2, bVar);
            }
            if (aVar2 != null) {
                aVar2.mo4476h(this, bVar2, bVar);
            }
            if (bVar == RefreshState.LoadFinish) {
                this.f3285O0 = false;
            }
        } else if (this.f3279J0 != bVar2) {
            this.f3279J0 = bVar2;
        }
    }

    /* renamed from: y */
    public void m11321y() {
        RefreshState bVar = this.f3278I0;
        RefreshState bVar2 = RefreshState.TwoLevel;
        if (bVar != bVar2) {
            RefreshState bVar3 = RefreshState.Loading;
            if (bVar == bVar3 || (this.f3290R && this.f3311g0 && this.f3313h0 && this.f3300b < 0 && m11325u(this.f3270C))) {
                int i = this.f3300b;
                int i2 = this.f3337t0;
                if (i < (-i2)) {
                    ((C0561l) this.f3277H0).m11319a(-i2);
                } else if (i > 0) {
                    ((C0561l) this.f3277H0).m11319a(0);
                }
            } else {
                RefreshState bVar4 = this.f3278I0;
                RefreshState bVar5 = RefreshState.Refreshing;
                if (bVar4 == bVar5) {
                    int i3 = this.f3300b;
                    int i4 = this.f3333r0;
                    if (i3 > i4) {
                        ((C0561l) this.f3277H0).m11319a(i4);
                    } else if (i3 < 0) {
                        ((C0561l) this.f3277H0).m11319a(0);
                    }
                } else if (bVar4 == RefreshState.PullDownToRefresh) {
                    ((C0561l) this.f3277H0).m11316d(RefreshState.PullDownCanceled);
                } else if (bVar4 == RefreshState.PullUpToLoad) {
                    ((C0561l) this.f3277H0).m11316d(RefreshState.PullUpCanceled);
                } else if (bVar4 == RefreshState.ReleaseToRefresh) {
                    ((C0561l) this.f3277H0).m11316d(bVar5);
                } else if (bVar4 == RefreshState.ReleaseToLoad) {
                    ((C0561l) this.f3277H0).m11316d(bVar3);
                } else if (bVar4 == RefreshState.ReleaseToTwoLevel) {
                    ((C0561l) this.f3277H0).m11316d(RefreshState.TwoLevelReleased);
                } else if (bVar4 == RefreshState.RefreshReleased) {
                    if (this.f3293S0 == null) {
                        ((C0561l) this.f3277H0).m11319a(this.f3333r0);
                    }
                } else if (bVar4 == RefreshState.LoadReleased) {
                    if (this.f3293S0 == null) {
                        ((C0561l) this.f3277H0).m11319a(-this.f3337t0);
                    }
                } else if (bVar4 != RefreshState.LoadFinish && this.f3300b != 0) {
                    ((C0561l) this.f3277H0).m11319a(0);
                }
            }
        } else if (this.f3342w > -1000 && this.f3300b > getHeight() / 2) {
            ValueAnimator a = ((C0561l) this.f3277H0).m11319a(getHeight());
            if (a != null) {
                a.setDuration(this.f3306e);
            }
        } else if (this.f3324n) {
            C0561l lVar = (C0561l) this.f3277H0;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f3278I0 == bVar2) {
                ((C0561l) smartRefreshLayout.f3277H0).m11316d(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.f3300b == 0) {
                    lVar.m11318b(0, false);
                    SmartRefreshLayout.this.m11322x(RefreshState.None);
                    return;
                }
                lVar.m11319a(0).setDuration(SmartRefreshLayout.this.f3306e);
            }
        }
    }

    /* renamed from: z */
    public RefreshLayout m11320z(boolean z) {
        RefreshState bVar = this.f3278I0;
        if (bVar == RefreshState.Refreshing && z) {
            m11327s(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f3280K0))), (int) IjkMediaCodecInfo.RANK_SECURE) << 16, true, Boolean.TRUE);
        } else if (bVar == RefreshState.Loading && z) {
            m11330p(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f3280K0))), (int) IjkMediaCodecInfo.RANK_SECURE) << 16, true, true);
        } else if (this.f3311g0 != z) {
            this.f3311g0 = z;
            RefreshComponent aVar = this.f3273D0;
            if (aVar instanceof RefreshFooter) {
                if (((RefreshFooter) aVar).mo6704b(z)) {
                    this.f3313h0 = true;
                    if (this.f3311g0 && this.f3290R && this.f3300b > 0 && this.f3273D0.getSpinnerStyle() == SpinnerStyle.f16580d && m11325u(this.f3270C) && m11324v(this.f3268B, this.f3271C0)) {
                        this.f3273D0.getView().setTranslationY(this.f3300b);
                    }
                } else {
                    this.f3313h0 = false;
                    StringBuilder T = outline.m3646T("Footer:");
                    T.append(this.f3273D0);
                    T.append(" NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])");
                    new RuntimeException(T.toString()).printStackTrace();
                }
            }
        }
        return this;
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3306e = IjkMediaCodecInfo.RANK_SECURE;
        this.f3308f = IjkMediaCodecInfo.RANK_SECURE;
        this.f3320l = 0.5f;
        this.f3322m = 'n';
        this.f3330q = -1;
        this.f3332r = -1;
        this.f3334s = -1;
        this.f3336t = -1;
        this.f3268B = true;
        this.f3270C = false;
        this.f3272D = true;
        this.f3284O = true;
        this.f3286P = true;
        this.f3288Q = true;
        this.f3290R = false;
        this.f3292S = true;
        this.f3294T = true;
        this.f3295U = false;
        this.f3296V = true;
        this.f3297W = false;
        this.f3299a0 = true;
        this.f3301b0 = true;
        this.f3303c0 = true;
        this.f3305d0 = true;
        this.f3307e0 = false;
        this.f3309f0 = false;
        this.f3311g0 = false;
        this.f3313h0 = false;
        this.f3315i0 = false;
        this.f3317j0 = false;
        this.f3319k0 = false;
        this.f3327o0 = new int[2];
        this.f3329p0 = new NestedScrollingChildHelper(this);
        this.f3331q0 = new NestedScrollingParentHelper();
        DimensionStatus aVar = DimensionStatus.f16547c;
        this.f3335s0 = aVar;
        this.f3339u0 = aVar;
        this.f3345x0 = 2.5f;
        this.f3347y0 = 2.5f;
        this.f3349z0 = 1.0f;
        this.f3267A0 = 1.0f;
        this.f3269B0 = 0.16666667f;
        this.f3277H0 = new C0561l();
        RefreshState bVar = RefreshState.None;
        this.f3278I0 = bVar;
        this.f3279J0 = bVar;
        this.f3280K0 = 0L;
        this.f3281L0 = 0;
        this.f3282M0 = 0;
        this.f3285O0 = false;
        this.f3287P0 = false;
        this.f3289Q0 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f3276G0 = new Handler(Looper.getMainLooper());
        this.f3344x = new Scroller(context);
        this.f3346y = VelocityTracker.obtain();
        this.f3310g = context.getResources().getDisplayMetrics().heightPixels;
        float f = SmartUtil.f20402a;
        this.f3348z = new SmartUtil(0);
        this.f3298a = viewConfiguration.getScaledTouchSlop();
        this.f3338u = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3340v = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f3337t0 = SmartUtil.m3442c(60.0f);
        this.f3333r0 = SmartUtil.m3442c(100.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4381a.f17323a);
        if (!obtainStyledAttributes.hasValue(1)) {
            super.setClipToPadding(false);
        }
        if (!obtainStyledAttributes.hasValue(0)) {
            super.setClipChildren(false);
        }
        DefaultRefreshInitializer dVar = f3264V0;
        if (dVar != null) {
            dVar.m4477a(context, this);
        }
        this.f3320l = obtainStyledAttributes.getFloat(5, this.f3320l);
        this.f3345x0 = obtainStyledAttributes.getFloat(32, this.f3345x0);
        this.f3347y0 = obtainStyledAttributes.getFloat(27, this.f3347y0);
        this.f3349z0 = obtainStyledAttributes.getFloat(34, this.f3349z0);
        this.f3267A0 = obtainStyledAttributes.getFloat(29, this.f3267A0);
        this.f3268B = obtainStyledAttributes.getBoolean(20, this.f3268B);
        this.f3308f = obtainStyledAttributes.getInt(36, this.f3308f);
        this.f3270C = obtainStyledAttributes.getBoolean(13, this.f3270C);
        this.f3333r0 = obtainStyledAttributes.getDimensionPixelOffset(30, this.f3333r0);
        this.f3337t0 = obtainStyledAttributes.getDimensionPixelOffset(25, this.f3337t0);
        this.f3341v0 = obtainStyledAttributes.getDimensionPixelOffset(31, this.f3341v0);
        this.f3343w0 = obtainStyledAttributes.getDimensionPixelOffset(26, this.f3343w0);
        this.f3307e0 = obtainStyledAttributes.getBoolean(4, this.f3307e0);
        this.f3309f0 = obtainStyledAttributes.getBoolean(3, this.f3309f0);
        this.f3286P = obtainStyledAttributes.getBoolean(12, this.f3286P);
        this.f3288Q = obtainStyledAttributes.getBoolean(11, this.f3288Q);
        this.f3292S = obtainStyledAttributes.getBoolean(18, this.f3292S);
        this.f3296V = obtainStyledAttributes.getBoolean(6, this.f3296V);
        this.f3294T = obtainStyledAttributes.getBoolean(16, this.f3294T);
        this.f3297W = obtainStyledAttributes.getBoolean(19, this.f3297W);
        this.f3299a0 = obtainStyledAttributes.getBoolean(21, this.f3299a0);
        this.f3301b0 = obtainStyledAttributes.getBoolean(22, this.f3301b0);
        this.f3303c0 = obtainStyledAttributes.getBoolean(14, this.f3303c0);
        boolean z = obtainStyledAttributes.getBoolean(9, this.f3290R);
        this.f3290R = z;
        this.f3290R = obtainStyledAttributes.getBoolean(10, z);
        this.f3272D = obtainStyledAttributes.getBoolean(8, this.f3272D);
        this.f3284O = obtainStyledAttributes.getBoolean(7, this.f3284O);
        this.f3295U = obtainStyledAttributes.getBoolean(17, this.f3295U);
        this.f3330q = obtainStyledAttributes.getResourceId(24, this.f3330q);
        this.f3332r = obtainStyledAttributes.getResourceId(23, this.f3332r);
        this.f3334s = obtainStyledAttributes.getResourceId(33, this.f3334s);
        this.f3336t = obtainStyledAttributes.getResourceId(28, this.f3336t);
        boolean z2 = obtainStyledAttributes.getBoolean(15, this.f3305d0);
        this.f3305d0 = z2;
        this.f3329p0.m6553i(z2);
        this.f3315i0 = this.f3315i0 || obtainStyledAttributes.hasValue(13);
        this.f3317j0 = this.f3317j0 || obtainStyledAttributes.hasValue(12);
        this.f3319k0 = this.f3319k0 || obtainStyledAttributes.hasValue(11);
        this.f3335s0 = obtainStyledAttributes.hasValue(30) ? DimensionStatus.f16553i : this.f3335s0;
        this.f3339u0 = obtainStyledAttributes.hasValue(25) ? DimensionStatus.f16553i : this.f3339u0;
        int color = obtainStyledAttributes.getColor(2, 0);
        int color2 = obtainStyledAttributes.getColor(35, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.f3266A = new int[]{color2, color};
            } else {
                this.f3266A = new int[]{color2};
            }
        } else if (color != 0) {
            this.f3266A = new int[]{0, color};
        }
        if (this.f3297W && !this.f3315i0 && !this.f3270C) {
            this.f3270C = true;
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$k */
    /* loaded from: classes.dex */
    public static class C0560k extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f3373a;

        /* renamed from: b */
        public SpinnerStyle f3374b;

        public C0560k(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3373a = 0;
            this.f3374b = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4381a.f17324b);
            this.f3373a = obtainStyledAttributes.getColor(0, this.f3373a);
            if (obtainStyledAttributes.hasValue(1)) {
                this.f3374b = SpinnerStyle.f16585i[obtainStyledAttributes.getInt(1, 0)];
            }
            obtainStyledAttributes.recycle();
        }

        public C0560k(int i, int i2) {
            super(i, i2);
            this.f3373a = 0;
            this.f3374b = null;
        }
    }
}
