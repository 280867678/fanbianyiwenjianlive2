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
import android.support.p001v4.view.NestedScrollingChildHelper;
import android.support.p001v4.view.NestedScrollingParent;
import android.support.p001v4.view.NestedScrollingParentHelper;
import android.support.p001v4.view.ViewCompat;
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
import com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper;
import com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper;
import p067e.p282r.p283a.p284a.p285a.DefaultRefreshFooterCreator;
import p067e.p282r.p283a.p284a.p285a.DefaultRefreshHeaderCreator;
import p067e.p282r.p283a.p284a.p285a.DefaultRefreshInitializer;
import p067e.p282r.p283a.p284a.p285a.RefreshContent;
import p067e.p282r.p283a.p284a.p285a.RefreshFooter;
import p067e.p282r.p283a.p284a.p285a.RefreshHeader;
import p067e.p282r.p283a.p284a.p285a.RefreshInternal;
import p067e.p282r.p283a.p284a.p285a.RefreshKernel;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p285a.ScrollBoundaryDecider;
import p067e.p282r.p283a.p284a.p286b.DimensionStatus;
import p067e.p282r.p283a.p284a.p286b.SpinnerStyle;
import p067e.p282r.p283a.p284a.p287c.RefreshContentWrapper;
import p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener;
import p067e.p282r.p283a.p284a.p289e.OnMultiPurposeListener;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;
import p067e.p282r.p283a.p284a.p290f.SmartUtil;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public class SmartRefreshLayout extends ViewGroup implements RefreshLayout, NestedScrollingParent {

    /* renamed from: O0 */
    public static DefaultRefreshFooterCreator f4267O0;

    /* renamed from: P0 */
    public static DefaultRefreshHeaderCreator f4268P0;

    /* renamed from: Q0 */
    public static DefaultRefreshInitializer f4269Q0;

    /* renamed from: R0 */
    public static ViewGroup.MarginLayoutParams f4270R0 = new ViewGroup.MarginLayoutParams(-1, -1);

    /* renamed from: A */
    public Interpolator f4271A;

    /* renamed from: A0 */
    public RefreshKernel f4272A0;

    /* renamed from: B */
    public int[] f4273B;

    /* renamed from: B0 */
    public RefreshState f4274B0;

    /* renamed from: C */
    public boolean f4275C;

    /* renamed from: C0 */
    public RefreshState f4276C0;

    /* renamed from: D */
    public boolean f4277D;

    /* renamed from: D0 */
    public long f4278D0;

    /* renamed from: E */
    public boolean f4279E;

    /* renamed from: E0 */
    public int f4280E0;

    /* renamed from: F */
    public boolean f4281F;

    /* renamed from: F0 */
    public int f4282F0;

    /* renamed from: G */
    public boolean f4283G;

    /* renamed from: G0 */
    public boolean f4284G0;

    /* renamed from: H */
    public boolean f4285H;

    /* renamed from: H0 */
    public boolean f4286H0;

    /* renamed from: I */
    public boolean f4287I;

    /* renamed from: I0 */
    public boolean f4288I0;

    /* renamed from: J */
    public boolean f4289J;

    /* renamed from: J0 */
    public boolean f4290J0;

    /* renamed from: K */
    public boolean f4291K;

    /* renamed from: K0 */
    public boolean f4292K0;

    /* renamed from: L */
    public boolean f4293L;

    /* renamed from: L0 */
    public MotionEvent f4294L0;

    /* renamed from: M */
    public boolean f4295M;

    /* renamed from: M0 */
    public Runnable f4296M0;

    /* renamed from: N */
    public boolean f4297N;

    /* renamed from: N0 */
    public ValueAnimator f4298N0;

    /* renamed from: O */
    public boolean f4299O;

    /* renamed from: P */
    public boolean f4300P;

    /* renamed from: Q */
    public boolean f4301Q;

    /* renamed from: R */
    public boolean f4302R;

    /* renamed from: S */
    public boolean f4303S;

    /* renamed from: T */
    public boolean f4304T;

    /* renamed from: U */
    public boolean f4305U;

    /* renamed from: V */
    public boolean f4306V;

    /* renamed from: W */
    public boolean f4307W;

    /* renamed from: a0 */
    public boolean f4308a0;

    /* renamed from: b */
    public int f4309b;

    /* renamed from: b0 */
    public boolean f4310b0;

    /* renamed from: c */
    public int f4311c;

    /* renamed from: c0 */
    public OnRefreshListener f4312c0;

    /* renamed from: d */
    public int f4313d;

    /* renamed from: d0 */
    public OnLoadMoreListener f4314d0;

    /* renamed from: e */
    public int f4315e;

    /* renamed from: e0 */
    public OnMultiPurposeListener f4316e0;

    /* renamed from: f */
    public int f4317f;

    /* renamed from: f0 */
    public ScrollBoundaryDecider f4318f0;

    /* renamed from: g */
    public int f4319g;

    /* renamed from: g0 */
    public int f4320g0;

    /* renamed from: h */
    public int f4321h;

    /* renamed from: h0 */
    public boolean f4322h0;

    /* renamed from: i */
    public float f4323i;

    /* renamed from: i0 */
    public int[] f4324i0;

    /* renamed from: j */
    public float f4325j;

    /* renamed from: j0 */
    public NestedScrollingChildHelper f4326j0;

    /* renamed from: k */
    public float f4327k;

    /* renamed from: k0 */
    public NestedScrollingParentHelper f4328k0;

    /* renamed from: l */
    public float f4329l;

    /* renamed from: l0 */
    public int f4330l0;

    /* renamed from: m */
    public float f4331m;

    /* renamed from: m0 */
    public DimensionStatus f4332m0;

    /* renamed from: n */
    public char f4333n;

    /* renamed from: n0 */
    public int f4334n0;

    /* renamed from: o */
    public boolean f4335o;

    /* renamed from: o0 */
    public DimensionStatus f4336o0;

    /* renamed from: p */
    public boolean f4337p;

    /* renamed from: p0 */
    public int f4338p0;

    /* renamed from: q */
    public boolean f4339q;

    /* renamed from: q0 */
    public int f4340q0;

    /* renamed from: r */
    public int f4341r;

    /* renamed from: r0 */
    public float f4342r0;

    /* renamed from: s */
    public int f4343s;

    /* renamed from: s0 */
    public float f4344s0;

    /* renamed from: t */
    public int f4345t;

    /* renamed from: t0 */
    public float f4346t0;

    /* renamed from: u */
    public int f4347u;

    /* renamed from: u0 */
    public float f4348u0;

    /* renamed from: v */
    public int f4349v;

    /* renamed from: v0 */
    public RefreshInternal f4350v0;

    /* renamed from: w */
    public int f4351w;

    /* renamed from: w0 */
    public RefreshInternal f4352w0;

    /* renamed from: x */
    public int f4353x;

    /* renamed from: x0 */
    public RefreshContent f4354x0;

    /* renamed from: y */
    public Scroller f4355y;

    /* renamed from: y0 */
    public Paint f4356y0;

    /* renamed from: z */
    public VelocityTracker f4357z;

    /* renamed from: z0 */
    public Handler f4358z0;

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1813a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4361a = new int[RefreshState.values().length];

        static {
            try {
                f4361a[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4361a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4361a[RefreshState.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4361a[RefreshState.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4361a[RefreshState.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4361a[RefreshState.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4361a[RefreshState.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f4361a[RefreshState.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4361a[RefreshState.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f4361a[RefreshState.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f4361a[RefreshState.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f4361a[RefreshState.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$b */
    /* loaded from: classes.dex */
    public class C1814b extends AnimatorListenerAdapter {

        /* renamed from: b */
        public final /* synthetic */ boolean f4362b;

        public C1814b(boolean z) {
            this.f4362b = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.f4362b);
            }
        }
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$c */
    /* loaded from: classes.dex */
    public class C1815c extends AnimatorListenerAdapter {

        /* renamed from: b */
        public final /* synthetic */ boolean f4364b;

        public C1815c(boolean z) {
            this.f4364b = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.f4278D0 = System.currentTimeMillis();
                SmartRefreshLayout.this.m18543a(RefreshState.Refreshing);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                OnRefreshListener dVar = smartRefreshLayout.f4312c0;
                if (dVar != null) {
                    if (this.f4364b) {
                        dVar.mo4721b(smartRefreshLayout);
                    }
                } else if (smartRefreshLayout.f4316e0 == null) {
                    smartRefreshLayout.m18532b(3000);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                RefreshInternal hVar = smartRefreshLayout2.f4350v0;
                if (hVar != null) {
                    int i = smartRefreshLayout2.f4330l0;
                    hVar.mo4747a(smartRefreshLayout2, i, (int) (smartRefreshLayout2.f4342r0 * i));
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                OnMultiPurposeListener cVar = smartRefreshLayout3.f4316e0;
                if (cVar != null && (smartRefreshLayout3.f4350v0 instanceof RefreshHeader)) {
                    if (this.f4364b) {
                        cVar.mo4721b(smartRefreshLayout3);
                    }
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    int i2 = smartRefreshLayout4.f4330l0;
                    smartRefreshLayout4.f4316e0.m4722b((RefreshHeader) smartRefreshLayout4.f4350v0, i2, (int) (smartRefreshLayout4.f4342r0 * i2));
                }
            }
        }
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$d */
    /* loaded from: classes.dex */
    public class C1816d extends AnimatorListenerAdapter {
        public C1816d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            RefreshState refreshState;
            RefreshState refreshState2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f4298N0 = null;
                if (smartRefreshLayout.f4311c != 0 || (refreshState = smartRefreshLayout.f4274B0) == (refreshState2 = RefreshState.None) || refreshState.isOpening || refreshState.isDragging) {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    RefreshState refreshState3 = smartRefreshLayout2.f4274B0;
                    if (refreshState3 != smartRefreshLayout2.f4276C0) {
                        smartRefreshLayout2.setViceState(refreshState3);
                        return;
                    }
                    return;
                }
                smartRefreshLayout.m18543a(refreshState2);
            }
        }
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$e */
    /* loaded from: classes.dex */
    public class C1817e implements ValueAnimator.AnimatorUpdateListener {
        public C1817e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f4298N0 != null) {
                smartRefreshLayout.f4272A0.moveSpinner(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
            }
        }
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$f */
    /* loaded from: classes.dex */
    public class RunnableC1818f implements Runnable {
        public RunnableC1818f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            OnLoadMoreListener bVar = smartRefreshLayout.f4314d0;
            if (bVar != null) {
                bVar.mo4730a(smartRefreshLayout);
            } else if (smartRefreshLayout.f4316e0 == null) {
                smartRefreshLayout.m18549a(2000);
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            OnMultiPurposeListener cVar = smartRefreshLayout2.f4316e0;
            if (cVar != null) {
                cVar.mo4730a(smartRefreshLayout2);
            }
        }
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$g */
    /* loaded from: classes.dex */
    public class RunnableC1819g implements Runnable {

        /* renamed from: b */
        public int f4369b = 0;

        /* renamed from: c */
        public final /* synthetic */ int f4370c;

        /* renamed from: d */
        public final /* synthetic */ Boolean f4371d;

        /* renamed from: e */
        public final /* synthetic */ boolean f4372e;

        public RunnableC1819g(int i, Boolean bool, boolean z) {
            this.f4370c = i;
            this.f4371d = bool;
            this.f4372e = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
            if (this.f4369b == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.f4274B0 == RefreshState.None && smartRefreshLayout.f4276C0 == RefreshState.Refreshing) {
                    smartRefreshLayout.f4276C0 = RefreshState.None;
                } else {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.f4298N0 != null) {
                        RefreshState refreshState = smartRefreshLayout2.f4274B0;
                        if (refreshState.isHeader && (refreshState.isDragging || refreshState == RefreshState.RefreshReleased)) {
                            SmartRefreshLayout.this.f4298N0.setDuration(0L);
                            SmartRefreshLayout.this.f4298N0.cancel();
                            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                            smartRefreshLayout3.f4298N0 = null;
                            if (smartRefreshLayout3.f4272A0.animSpinner(0) == null) {
                                SmartRefreshLayout.this.m18543a(RefreshState.None);
                            } else {
                                SmartRefreshLayout.this.m18543a(RefreshState.PullDownCanceled);
                            }
                        }
                    }
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (!(smartRefreshLayout4.f4274B0 != RefreshState.Refreshing || smartRefreshLayout4.f4350v0 == null || smartRefreshLayout4.f4354x0 == null)) {
                        this.f4369b++;
                        smartRefreshLayout4.f4358z0.postDelayed(this, this.f4370c);
                        SmartRefreshLayout.this.m18543a(RefreshState.RefreshFinish);
                        if (this.f4371d == Boolean.FALSE) {
                            SmartRefreshLayout.this.m18516f(false);
                        }
                    }
                }
                if (this.f4371d == Boolean.TRUE) {
                    SmartRefreshLayout.this.m18516f(true);
                    return;
                }
                return;
            }
            SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
            int a = smartRefreshLayout5.f4350v0.mo4746a(smartRefreshLayout5, this.f4372e);
            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
            OnMultiPurposeListener cVar = smartRefreshLayout6.f4316e0;
            if (cVar != null) {
                RefreshInternal hVar = smartRefreshLayout6.f4350v0;
                if (hVar instanceof RefreshHeader) {
                    cVar.m4725a((RefreshHeader) hVar, this.f4372e);
                }
            }
            if (a < Integer.MAX_VALUE) {
                SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                if (smartRefreshLayout7.f4335o || smartRefreshLayout7.f4322h0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.f4335o) {
                        float f = smartRefreshLayout8.f4329l;
                        smartRefreshLayout8.f4325j = f;
                        smartRefreshLayout8.f4315e = 0;
                        smartRefreshLayout8.f4335o = false;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout8.f4327k, (f + smartRefreshLayout8.f4311c) - (smartRefreshLayout8.f4309b * 2), 0));
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout9.f4327k, smartRefreshLayout9.f4329l + smartRefreshLayout9.f4311c, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    if (smartRefreshLayout10.f4322h0) {
                        smartRefreshLayout10.f4320g0 = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout10.f4327k, smartRefreshLayout10.f4329l, 0));
                        SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                        smartRefreshLayout11.f4322h0 = false;
                        smartRefreshLayout11.f4315e = 0;
                    }
                }
                SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                int i = smartRefreshLayout12.f4311c;
                if (i > 0) {
                    ValueAnimator a2 = smartRefreshLayout12.m18547a(0, a, smartRefreshLayout12.f4271A, smartRefreshLayout12.f4319g);
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (smartRefreshLayout13.f4300P) {
                        animatorUpdateListener = smartRefreshLayout13.f4354x0.scrollContentWhenFinished(smartRefreshLayout13.f4311c);
                    }
                    if (a2 != null && animatorUpdateListener != null) {
                        a2.addUpdateListener(animatorUpdateListener);
                    }
                } else if (i < 0) {
                    smartRefreshLayout12.m18547a(0, a, smartRefreshLayout12.f4271A, smartRefreshLayout12.f4319g);
                } else {
                    smartRefreshLayout12.f4272A0.moveSpinner(0, false);
                    SmartRefreshLayout.this.f4272A0.mo4743a(RefreshState.None);
                }
            }
        }
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$h */
    /* loaded from: classes.dex */
    public class RunnableC1820h implements Runnable {

        /* renamed from: b */
        public int f4374b = 0;

        /* renamed from: c */
        public final /* synthetic */ int f4375c;

        /* renamed from: d */
        public final /* synthetic */ boolean f4376d;

        /* renamed from: e */
        public final /* synthetic */ boolean f4377e;

        /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$h$a */
        /* loaded from: classes.dex */
        public class RunnableC1821a implements Runnable {

            /* renamed from: b */
            public final /* synthetic */ int f4379b;

            /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$h$a$a */
            /* loaded from: classes.dex */
            public class C1822a extends AnimatorListenerAdapter {
                public C1822a() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (animator == null || animator.getDuration() != 0) {
                        RunnableC1820h hVar = RunnableC1820h.this;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.f4290J0 = false;
                        if (hVar.f4376d) {
                            smartRefreshLayout.m18516f(true);
                        }
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.f4274B0 == RefreshState.LoadFinish) {
                            smartRefreshLayout2.m18543a(RefreshState.None);
                        }
                    }
                }
            }

            public RunnableC1821a(int i) {
                this.f4379b = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener;
                ValueAnimator valueAnimator;
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.f4299O || this.f4379b >= 0) {
                    animatorUpdateListener = null;
                } else {
                    animatorUpdateListener = smartRefreshLayout.f4354x0.scrollContentWhenFinished(smartRefreshLayout.f4311c);
                    if (animatorUpdateListener != null) {
                        animatorUpdateListener.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                }
                C1822a aVar = new C1822a();
                RunnableC1820h hVar = RunnableC1820h.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i = smartRefreshLayout2.f4311c;
                if (i > 0) {
                    valueAnimator = smartRefreshLayout2.f4272A0.animSpinner(0);
                } else {
                    if (animatorUpdateListener != null || i == 0) {
                        ValueAnimator valueAnimator2 = SmartRefreshLayout.this.f4298N0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.setDuration(0L);
                            SmartRefreshLayout.this.f4298N0.cancel();
                            SmartRefreshLayout.this.f4298N0 = null;
                        }
                        SmartRefreshLayout.this.f4272A0.moveSpinner(0, false);
                        SmartRefreshLayout.this.f4272A0.mo4743a(RefreshState.None);
                    } else if (!hVar.f4376d || !smartRefreshLayout2.f4287I) {
                        valueAnimator = SmartRefreshLayout.this.f4272A0.animSpinner(0);
                    } else {
                        int i2 = smartRefreshLayout2.f4334n0;
                        if (i >= (-i2)) {
                            smartRefreshLayout2.m18543a(RefreshState.None);
                        } else {
                            valueAnimator = smartRefreshLayout2.f4272A0.animSpinner(-i2);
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

        public RunnableC1820h(int i, boolean z, boolean z2) {
            this.f4375c = i;
            this.f4376d = z;
            this.f4377e = z2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:46:0x00c4, code lost:
            if (r6.f4354x0.canLoadMore() != false) goto L_0x00c8;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            boolean z = true;
            if (this.f4374b == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.f4274B0 == RefreshState.None && smartRefreshLayout.f4276C0 == RefreshState.Loading) {
                    smartRefreshLayout.f4276C0 = RefreshState.None;
                } else {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.f4298N0 != null) {
                        RefreshState refreshState = smartRefreshLayout2.f4274B0;
                        if (refreshState.isDragging || refreshState == RefreshState.LoadReleased) {
                            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                            if (smartRefreshLayout3.f4274B0.isFooter) {
                                smartRefreshLayout3.f4298N0.setDuration(0L);
                                SmartRefreshLayout.this.f4298N0.cancel();
                                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                                smartRefreshLayout4.f4298N0 = null;
                                if (smartRefreshLayout4.f4272A0.animSpinner(0) == null) {
                                    SmartRefreshLayout.this.m18543a(RefreshState.None);
                                } else {
                                    SmartRefreshLayout.this.m18543a(RefreshState.PullUpCanceled);
                                }
                            }
                        }
                    }
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (!(smartRefreshLayout5.f4274B0 != RefreshState.Loading || smartRefreshLayout5.f4352w0 == null || smartRefreshLayout5.f4354x0 == null)) {
                        this.f4374b++;
                        smartRefreshLayout5.f4358z0.postDelayed(this, this.f4375c);
                        SmartRefreshLayout.this.m18543a(RefreshState.LoadFinish);
                        return;
                    }
                }
                if (this.f4376d) {
                    SmartRefreshLayout.this.m18516f(true);
                    return;
                }
                return;
            }
            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
            int a = smartRefreshLayout6.f4352w0.mo4746a(smartRefreshLayout6, this.f4377e);
            SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
            OnMultiPurposeListener cVar = smartRefreshLayout7.f4316e0;
            if (cVar != null) {
                RefreshInternal hVar = smartRefreshLayout7.f4352w0;
                if (hVar instanceof RefreshFooter) {
                    cVar.m4728a((RefreshFooter) hVar, this.f4377e);
                }
            }
            if (a < Integer.MAX_VALUE) {
                if (this.f4376d) {
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.f4287I) {
                        if (smartRefreshLayout8.f4311c < 0) {
                        }
                    }
                }
                z = false;
                SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                int i = smartRefreshLayout9.f4311c;
                int max = i - (z ? Math.max(i, -smartRefreshLayout9.f4334n0) : 0);
                SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                if (smartRefreshLayout10.f4335o || smartRefreshLayout10.f4322h0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (smartRefreshLayout11.f4335o) {
                        smartRefreshLayout11.f4325j = smartRefreshLayout11.f4329l;
                        smartRefreshLayout11.f4315e = smartRefreshLayout11.f4311c - max;
                        smartRefreshLayout11.f4335o = false;
                        int i2 = smartRefreshLayout11.f4285H ? max : 0;
                        SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                        float f = i2;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout12.f4327k, smartRefreshLayout12.f4329l + f + (smartRefreshLayout12.f4309b * 2), 0));
                        SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout13.f4327k, smartRefreshLayout13.f4329l + f, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout14 = SmartRefreshLayout.this;
                    if (smartRefreshLayout14.f4322h0) {
                        smartRefreshLayout14.f4320g0 = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout14.f4327k, smartRefreshLayout14.f4329l, 0));
                        SmartRefreshLayout smartRefreshLayout15 = SmartRefreshLayout.this;
                        smartRefreshLayout15.f4322h0 = false;
                        smartRefreshLayout15.f4315e = 0;
                    }
                }
                SmartRefreshLayout.this.f4358z0.postDelayed(new RunnableC1821a(max), SmartRefreshLayout.this.f4311c < 0 ? a : 0L);
            }
        }
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$i */
    /* loaded from: classes.dex */
    public class RunnableC1823i implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ float f4382b;

        /* renamed from: c */
        public final /* synthetic */ int f4383c;

        /* renamed from: d */
        public final /* synthetic */ boolean f4384d;

        /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$i$a */
        /* loaded from: classes.dex */
        public class C1824a implements ValueAnimator.AnimatorUpdateListener {
            public C1824a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.f4298N0 != null && smartRefreshLayout.f4350v0 != null) {
                    smartRefreshLayout.f4272A0.moveSpinner(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                }
            }
        }

        /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$i$b */
        /* loaded from: classes.dex */
        public class C1825b extends AnimatorListenerAdapter {
            public C1825b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f4298N0 = null;
                    if (smartRefreshLayout.f4350v0 != null) {
                        RefreshState refreshState = smartRefreshLayout.f4274B0;
                        RefreshState refreshState2 = RefreshState.ReleaseToRefresh;
                        if (refreshState != refreshState2) {
                            smartRefreshLayout.f4272A0.mo4743a(refreshState2);
                        }
                        RunnableC1823i iVar = RunnableC1823i.this;
                        SmartRefreshLayout.this.setStateRefreshing(!iVar.f4384d);
                        return;
                    }
                    smartRefreshLayout.f4272A0.mo4743a(RefreshState.None);
                }
            }
        }

        public RunnableC1823i(float f, int i, boolean z) {
            this.f4382b = f;
            this.f4383c = i;
            this.f4384d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f4276C0 == RefreshState.Refreshing) {
                ValueAnimator valueAnimator = smartRefreshLayout.f4298N0;
                if (valueAnimator != null) {
                    valueAnimator.setDuration(0L);
                    SmartRefreshLayout.this.f4298N0.cancel();
                    SmartRefreshLayout.this.f4298N0 = null;
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                smartRefreshLayout2.f4327k = smartRefreshLayout2.getMeasuredWidth() / 2.0f;
                SmartRefreshLayout.this.f4272A0.mo4743a(RefreshState.PullDownToRefresh);
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                smartRefreshLayout3.f4298N0 = ValueAnimator.ofInt(smartRefreshLayout3.f4311c, (int) (smartRefreshLayout3.f4330l0 * this.f4382b));
                SmartRefreshLayout.this.f4298N0.setDuration(this.f4383c);
                SmartRefreshLayout.this.f4298N0.setInterpolator(new SmartUtil(SmartUtil.f17406b));
                SmartRefreshLayout.this.f4298N0.addUpdateListener(new C1824a());
                SmartRefreshLayout.this.f4298N0.addListener(new C1825b());
                SmartRefreshLayout.this.f4298N0.start();
            }
        }
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$j */
    /* loaded from: classes.dex */
    public class RunnableC1826j implements Runnable {

        /* renamed from: d */
        public int f4390d;

        /* renamed from: g */
        public float f4393g;

        /* renamed from: b */
        public int f4388b = 0;

        /* renamed from: c */
        public int f4389c = 10;

        /* renamed from: f */
        public float f4392f = 0.0f;

        /* renamed from: e */
        public long f4391e = AnimationUtils.currentAnimationTimeMillis();

        public RunnableC1826j(float f, int i) {
            this.f4393g = f;
            this.f4390d = i;
            SmartRefreshLayout.this.f4358z0.postDelayed(this, this.f4389c);
            if (f > 0.0f) {
                SmartRefreshLayout.this.f4272A0.mo4743a(RefreshState.PullDownToRefresh);
            } else {
                SmartRefreshLayout.this.f4272A0.mo4743a(RefreshState.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f4296M0 == this && !smartRefreshLayout.f4274B0.isFinishing) {
                if (Math.abs(smartRefreshLayout.f4311c) < Math.abs(this.f4390d)) {
                    double d = this.f4393g;
                    this.f4388b = this.f4388b + 1;
                    double pow = Math.pow(0.949999988079071d, i * 2);
                    Double.isNaN(d);
                    this.f4393g = (float) (d * pow);
                } else if (this.f4390d != 0) {
                    double d2 = this.f4393g;
                    this.f4388b = this.f4388b + 1;
                    double pow2 = Math.pow(0.44999998807907104d, i3 * 2);
                    Double.isNaN(d2);
                    this.f4393g = (float) (d2 * pow2);
                } else {
                    double d3 = this.f4393g;
                    this.f4388b = this.f4388b + 1;
                    double pow3 = Math.pow(0.8500000238418579d, i2 * 2);
                    Double.isNaN(d3);
                    this.f4393g = (float) (d3 * pow3);
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float f = this.f4393g * ((((float) (currentAnimationTimeMillis - this.f4391e)) * 1.0f) / 1000.0f);
                if (Math.abs(f) >= 1.0f) {
                    this.f4391e = currentAnimationTimeMillis;
                    this.f4392f += f;
                    SmartRefreshLayout.this.m18533b(this.f4392f);
                    SmartRefreshLayout.this.f4358z0.postDelayed(this, this.f4389c);
                    return;
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                RefreshState refreshState = smartRefreshLayout2.f4276C0;
                if (!refreshState.isDragging || !refreshState.isHeader) {
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    RefreshState refreshState2 = smartRefreshLayout3.f4276C0;
                    if (refreshState2.isDragging && refreshState2.isFooter) {
                        smartRefreshLayout3.f4272A0.mo4743a(RefreshState.PullUpCanceled);
                    }
                } else {
                    smartRefreshLayout2.f4272A0.mo4743a(RefreshState.PullDownCanceled);
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                smartRefreshLayout4.f4296M0 = null;
                if (Math.abs(smartRefreshLayout4.f4311c) >= Math.abs(this.f4390d)) {
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    smartRefreshLayout5.m18547a(this.f4390d, 0, smartRefreshLayout5.f4271A, Math.min(Math.max((int) SmartUtil.m4717a(Math.abs(SmartRefreshLayout.this.f4311c - this.f4390d)), 30), 100) * 10);
                }
            }
        }
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$k */
    /* loaded from: classes.dex */
    public class RunnableC1827k implements Runnable {

        /* renamed from: b */
        public int f4395b;

        /* renamed from: d */
        public float f4397d;

        /* renamed from: c */
        public int f4396c = 10;

        /* renamed from: e */
        public float f4398e = 0.98f;

        /* renamed from: f */
        public long f4399f = 0;

        /* renamed from: g */
        public long f4400g = AnimationUtils.currentAnimationTimeMillis();

        public RunnableC1827k(float f) {
            this.f4397d = f;
            this.f4395b = SmartRefreshLayout.this.f4311c;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
            if (r0.f4311c >= (-r0.f4334n0)) goto L_0x004b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
            if (r0.f4311c > r0.f4330l0) goto L_0x0059;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00ae, code lost:
            if (r0 < (-r1.f4334n0)) goto L_0x00b0;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Runnable m18514a() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            RefreshState refreshState = smartRefreshLayout.f4274B0;
            if (refreshState.isFinishing) {
                return null;
            }
            if (smartRefreshLayout.f4311c != 0) {
                if (refreshState.isOpening || (smartRefreshLayout.f4305U && smartRefreshLayout.f4287I && smartRefreshLayout.f4306V && smartRefreshLayout.m18525c(smartRefreshLayout.f4277D))) {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.f4274B0 == RefreshState.Loading || (smartRefreshLayout2.f4305U && smartRefreshLayout2.f4287I && smartRefreshLayout2.f4306V && smartRefreshLayout2.m18525c(smartRefreshLayout2.f4277D))) {
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    }
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (smartRefreshLayout4.f4274B0 == RefreshState.Refreshing) {
                    }
                }
                int i = SmartRefreshLayout.this.f4311c;
                float f = this.f4397d;
                int i2 = i;
                int i3 = 0;
                while (true) {
                    if (i * i2 <= 0) {
                        break;
                    }
                    double d = f;
                    i3++;
                    double pow = Math.pow(this.f4398e, (this.f4396c * i3) / 10.0f);
                    Double.isNaN(d);
                    f = (float) (d * pow);
                    float f2 = ((this.f4396c * 1.0f) / 1000.0f) * f;
                    if (Math.abs(f2) < 1.0f) {
                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                        RefreshState refreshState2 = smartRefreshLayout5.f4274B0;
                        if (refreshState2.isOpening && (refreshState2 != RefreshState.Refreshing || i2 <= smartRefreshLayout5.f4330l0)) {
                            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                            if (smartRefreshLayout6.f4274B0 != RefreshState.Refreshing) {
                            }
                        }
                        return null;
                    }
                    i2 = (int) (i2 + f2);
                }
            }
            this.f4399f = AnimationUtils.currentAnimationTimeMillis();
            SmartRefreshLayout.this.f4358z0.postDelayed(this, this.f4396c);
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f4296M0 == this && !smartRefreshLayout.f4274B0.isFinishing) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                double d = this.f4397d;
                double pow = Math.pow(this.f4398e, ((float) (currentAnimationTimeMillis - this.f4399f)) / (1000.0f / this.f4396c));
                Double.isNaN(d);
                this.f4397d = (float) (d * pow);
                float f = this.f4397d * ((((float) (currentAnimationTimeMillis - this.f4400g)) * 1.0f) / 1000.0f);
                if (Math.abs(f) > 1.0f) {
                    this.f4400g = currentAnimationTimeMillis;
                    this.f4395b = (int) (this.f4395b + f);
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    int i = smartRefreshLayout2.f4311c;
                    int i2 = this.f4395b;
                    if (i * i2 > 0) {
                        smartRefreshLayout2.f4272A0.moveSpinner(i2, true);
                        SmartRefreshLayout.this.f4358z0.postDelayed(this, this.f4396c);
                        return;
                    }
                    smartRefreshLayout2.f4296M0 = null;
                    smartRefreshLayout2.f4272A0.moveSpinner(0, true);
                    SmartUtil.m4708b(SmartRefreshLayout.this.f4354x0.getScrollableView(), (int) (-this.f4397d));
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.f4290J0 && f > 0.0f) {
                        smartRefreshLayout3.f4290J0 = false;
                        return;
                    }
                    return;
                }
                SmartRefreshLayout.this.f4296M0 = null;
            }
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public static void setDefaultRefreshFooterCreator(@NonNull DefaultRefreshFooterCreator aVar) {
        f4267O0 = aVar;
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull DefaultRefreshHeaderCreator bVar) {
        f4268P0 = bVar;
    }

    public static void setDefaultRefreshInitializer(@NonNull DefaultRefreshInitializer cVar) {
        f4269Q0 = cVar;
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshLayout
    public RefreshLayout closeHeaderOrFooter() {
        RefreshState refreshState;
        if (this.f4274B0 == RefreshState.None && ((refreshState = this.f4276C0) == RefreshState.Refreshing || refreshState == RefreshState.Loading)) {
            this.f4276C0 = RefreshState.None;
        }
        RefreshState refreshState2 = this.f4274B0;
        if (refreshState2 == RefreshState.Refreshing) {
            m18524d();
        } else if (refreshState2 == RefreshState.Loading) {
            m18534b();
        } else if (this.f4272A0.animSpinner(0) == null) {
            m18543a(RefreshState.None);
        } else if (this.f4274B0.isHeader) {
            m18543a(RefreshState.PullDownCanceled);
        } else {
            m18543a(RefreshState.PullUpCanceled);
        }
        return this;
    }

    @Override // android.view.View
    public void computeScroll() {
        float f;
        this.f4355y.getCurrY();
        if (this.f4355y.computeScrollOffset()) {
            int finalY = this.f4355y.getFinalY();
            if ((finalY >= 0 || ((!this.f4275C && !this.f4293L) || !this.f4354x0.canRefresh())) && (finalY <= 0 || ((!this.f4277D && !this.f4293L) || !this.f4354x0.canLoadMore()))) {
                this.f4292K0 = true;
                invalidate();
                return;
            }
            if (this.f4292K0) {
                if (Build.VERSION.SDK_INT >= 14) {
                    f = finalY > 0 ? -this.f4355y.getCurrVelocity() : this.f4355y.getCurrVelocity();
                } else {
                    f = ((this.f4355y.getCurrY() - finalY) * 1.0f) / Math.max(this.f4355y.getDuration() - this.f4355y.timePassed(), 1);
                }
                m18550a(f);
            }
            this.f4355y.forceFinished(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c6, code lost:
        if (r2.isFinishing == false) goto L_0x00ce;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00cc, code lost:
        if (r22.f4274B0.isHeader == false) goto L_0x00ce;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00da, code lost:
        if (r2.isFinishing == false) goto L_0x00e4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00e0, code lost:
        if (r22.f4274B0.isFooter == false) goto L_0x00e4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x010e, code lost:
        if (r6 != 3) goto L_0x0321;
     */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02b6  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        char c;
        RefreshInternal hVar;
        RefreshInternal hVar2;
        int actionMasked = motionEvent.getActionMasked();
        int i = 1;
        boolean z = actionMasked == 6;
        int actionIndex = z ? motionEvent.getActionIndex() : -1;
        int pointerCount = motionEvent.getPointerCount();
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i2 = 0; i2 < pointerCount; i2++) {
            if (actionIndex != i2) {
                f += motionEvent.getX(i2);
                f2 += motionEvent.getY(i2);
            }
        }
        if (z) {
            pointerCount--;
        }
        float f3 = pointerCount;
        float f4 = f / f3;
        float f5 = f2 / f3;
        if ((actionMasked == 6 || actionMasked == 5) && this.f4335o) {
            this.f4325j += f5 - this.f4329l;
        }
        this.f4327k = f4;
        this.f4329l = f5;
        if (this.f4322h0) {
            int i3 = this.f4320g0;
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked == 2 && i3 == this.f4320g0) {
                int i4 = (int) this.f4327k;
                int width = getWidth();
                float f6 = this.f4327k;
                if (width != 0) {
                    i = width;
                }
                float f7 = f6 / i;
                if (m18525c(this.f4275C) && this.f4311c > 0 && (hVar2 = this.f4350v0) != null && hVar2.isSupportHorizontalDrag()) {
                    this.f4350v0.onHorizontalDrag(f7, i4, width);
                } else if (m18525c(this.f4277D) && this.f4311c < 0 && (hVar = this.f4352w0) != null && hVar.isSupportHorizontalDrag()) {
                    this.f4352w0.onHorizontalDrag(f7, i4, width);
                }
            }
            return dispatchTouchEvent;
        }
        if (isEnabled() && (this.f4275C || this.f4277D || this.f4293L)) {
            if (this.f4284G0) {
                RefreshState refreshState = this.f4274B0;
                if (!refreshState.isOpening) {
                }
            }
            if (this.f4286H0) {
                RefreshState refreshState2 = this.f4274B0;
                if (!refreshState2.isOpening) {
                }
            }
            if (!m18527c(actionMasked)) {
                RefreshState refreshState3 = this.f4274B0;
                if (!refreshState3.isFinishing && ((refreshState3 != RefreshState.Loading || !this.f4304T) && (this.f4274B0 != RefreshState.Refreshing || !this.f4303S))) {
                    if (actionMasked != 0) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                float f8 = f4 - this.f4323i;
                                float f9 = f5 - this.f4325j;
                                this.f4357z.addMovement(motionEvent);
                                if (!this.f4335o && !this.f4339q && (c = this.f4333n) != 'h' && this.f4354x0 != null) {
                                    if (c == 'v' || (Math.abs(f9) >= this.f4309b && Math.abs(f8) < Math.abs(f9))) {
                                        this.f4333n = 'v';
                                        if (f9 > 0.0f && (this.f4311c < 0 || ((this.f4293L || this.f4275C) && this.f4354x0.canRefresh()))) {
                                            this.f4335o = true;
                                            this.f4325j = f5 - this.f4309b;
                                        } else if (f9 < 0.0f && (this.f4311c > 0 || ((this.f4293L || this.f4277D) && ((this.f4274B0 == RefreshState.Loading && this.f4290J0) || this.f4354x0.canLoadMore())))) {
                                            this.f4335o = true;
                                            this.f4325j = this.f4309b + f5;
                                        }
                                        if (this.f4335o) {
                                            f9 = f5 - this.f4325j;
                                            if (this.f4337p) {
                                                motionEvent.setAction(3);
                                                super.dispatchTouchEvent(motionEvent);
                                            }
                                            RefreshKernel iVar = this.f4272A0;
                                            int i5 = this.f4311c;
                                            iVar.mo4743a((i5 > 0 || (i5 == 0 && f9 > 0.0f)) ? RefreshState.PullDownToRefresh : RefreshState.PullUpToLoad);
                                            ViewParent parent = getParent();
                                            if (parent instanceof ViewGroup) {
                                                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                                            }
                                        }
                                    } else if (Math.abs(f8) >= this.f4309b && Math.abs(f8) > Math.abs(f9) && this.f4333n != 'v') {
                                        this.f4333n = 'h';
                                    }
                                }
                                if (this.f4335o) {
                                    int i6 = ((int) f9) + this.f4315e;
                                    if ((this.f4276C0.isHeader && (i6 < 0 || this.f4313d < 0)) || (this.f4276C0.isFooter && (i6 > 0 || this.f4313d > 0))) {
                                        this.f4313d = i6;
                                        long eventTime = motionEvent.getEventTime();
                                        if (this.f4294L0 == null) {
                                            this.f4294L0 = MotionEvent.obtain(eventTime, eventTime, 0, this.f4323i + f8, this.f4325j, 0);
                                            super.dispatchTouchEvent(this.f4294L0);
                                        }
                                        MotionEvent obtain = MotionEvent.obtain(eventTime, eventTime, 2, this.f4323i + f8, this.f4325j + i6, 0);
                                        super.dispatchTouchEvent(obtain);
                                        if (this.f4290J0 && f9 > this.f4309b && this.f4311c < 0) {
                                            this.f4290J0 = false;
                                        }
                                        if (i6 <= 0 || ((!this.f4293L && !this.f4275C) || !this.f4354x0.canRefresh())) {
                                            if (i6 < 0 && ((this.f4293L || this.f4277D) && this.f4354x0.canLoadMore())) {
                                                this.f4329l = f5;
                                                this.f4325j = f5;
                                                this.f4315e = 0;
                                                this.f4272A0.mo4743a(RefreshState.PullUpToLoad);
                                            }
                                            if ((this.f4276C0.isHeader || i6 >= 0) && (!this.f4276C0.isFooter || i6 <= 0)) {
                                                if (this.f4294L0 != null) {
                                                    this.f4294L0 = null;
                                                    obtain.setAction(3);
                                                    super.dispatchTouchEvent(obtain);
                                                }
                                                obtain.recycle();
                                            } else {
                                                if (this.f4311c != 0) {
                                                    m18533b(0.0f);
                                                }
                                                return true;
                                            }
                                        } else {
                                            this.f4329l = f5;
                                            this.f4325j = f5;
                                            this.f4315e = 0;
                                            this.f4272A0.mo4743a(RefreshState.PullDownToRefresh);
                                        }
                                        i6 = 0;
                                        if (this.f4276C0.isHeader) {
                                        }
                                        if (this.f4294L0 != null) {
                                        }
                                        obtain.recycle();
                                    }
                                    m18533b(i6);
                                    return true;
                                } else if (this.f4290J0 && f9 > this.f4309b && this.f4311c < 0) {
                                    this.f4290J0 = false;
                                }
                            }
                            return super.dispatchTouchEvent(motionEvent);
                        }
                        this.f4357z.addMovement(motionEvent);
                        this.f4357z.computeCurrentVelocity(1000, this.f4351w);
                        this.f4353x = (int) this.f4357z.getYVelocity();
                        m18528c(0.0f);
                        this.f4357z.clear();
                        this.f4333n = 'n';
                        MotionEvent motionEvent2 = this.f4294L0;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                            this.f4294L0 = null;
                            long eventTime2 = motionEvent.getEventTime();
                            MotionEvent obtain2 = MotionEvent.obtain(eventTime2, eventTime2, actionMasked, this.f4323i, f5, 0);
                            super.dispatchTouchEvent(obtain2);
                            obtain2.recycle();
                        }
                        m18518f();
                        if (this.f4335o) {
                            this.f4335o = false;
                            return true;
                        }
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    this.f4353x = 0;
                    this.f4357z.addMovement(motionEvent);
                    this.f4355y.forceFinished(true);
                    this.f4323i = f4;
                    this.f4325j = f5;
                    this.f4313d = 0;
                    this.f4315e = this.f4311c;
                    this.f4335o = false;
                    this.f4339q = false;
                    this.f4337p = super.dispatchTouchEvent(motionEvent);
                    if (this.f4274B0 != RefreshState.TwoLevel || this.f4325j >= (getMeasuredHeight() * 5.0f) / 6.0f) {
                        RefreshContent eVar = this.f4354x0;
                        if (eVar != null) {
                            eVar.onActionDown(motionEvent);
                        }
                        return true;
                    }
                    this.f4333n = 'h';
                    return this.f4337p;
                }
            }
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        RefreshContent eVar = this.f4354x0;
        View view2 = eVar != null ? eVar.getView() : null;
        RefreshInternal hVar = this.f4350v0;
        if (hVar != null && hVar.getView() == view) {
            if (!m18525c(this.f4275C) || (!this.f4289J && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int max = Math.max(view2.getTop() + view2.getPaddingTop() + this.f4311c, view.getTop());
                int i = this.f4280E0;
                if (!(i == 0 || (paint2 = this.f4356y0) == null)) {
                    paint2.setColor(i);
                    if (this.f4350v0.getSpinnerStyle().f17383c) {
                        max = view.getBottom();
                    } else if (this.f4350v0.getSpinnerStyle() == SpinnerStyle.f17375d) {
                        max = view.getBottom() + this.f4311c;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), max, this.f4356y0);
                }
                if ((this.f4279E && this.f4350v0.getSpinnerStyle() == SpinnerStyle.f17377f) || this.f4350v0.getSpinnerStyle().f17383c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        RefreshInternal hVar2 = this.f4352w0;
        if (hVar2 != null && hVar2.getView() == view) {
            if (!m18525c(this.f4277D) || (!this.f4289J && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int min = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.f4311c, view.getBottom());
                int i2 = this.f4282F0;
                if (!(i2 == 0 || (paint = this.f4356y0) == null)) {
                    paint.setColor(i2);
                    if (this.f4352w0.getSpinnerStyle().f17383c) {
                        min = view.getTop();
                    } else if (this.f4352w0.getSpinnerStyle() == SpinnerStyle.f17375d) {
                        min = view.getTop() + this.f4311c;
                    }
                    canvas.drawRect(0.0f, min, getWidth(), view.getBottom(), this.f4356y0);
                }
                if ((this.f4281F && this.f4352w0.getSpinnerStyle() == SpinnerStyle.f17377f) || this.f4352w0.getSpinnerStyle().f17383c) {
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

    /* renamed from: g */
    public RefreshLayout m18515g() {
        return m18516f(false);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshLayout
    @NonNull
    public ViewGroup getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup, android.support.p001v4.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f4328k0.getNestedScrollAxes();
    }

    @Nullable
    public RefreshFooter getRefreshFooter() {
        RefreshInternal hVar = this.f4352w0;
        if (hVar instanceof RefreshFooter) {
            return (RefreshFooter) hVar;
        }
        return null;
    }

    @Nullable
    public RefreshHeader getRefreshHeader() {
        RefreshInternal hVar = this.f4350v0;
        if (hVar instanceof RefreshHeader) {
            return (RefreshHeader) hVar;
        }
        return null;
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshLayout
    @NonNull
    public RefreshState getState() {
        return this.f4274B0;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f4302R && (this.f4293L || this.f4275C || this.f4277D);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        RefreshInternal hVar;
        super.onAttachedToWindow();
        boolean z = true;
        this.f4288I0 = true;
        if (!isInEditMode()) {
            if (this.f4350v0 == null) {
                DefaultRefreshHeaderCreator bVar = f4268P0;
                if (bVar != null) {
                    m18540a(bVar.m4751a(getContext(), this));
                } else {
                    m18540a(new BezierRadarHeader(getContext()));
                }
            }
            if (this.f4352w0 == null) {
                DefaultRefreshFooterCreator aVar = f4267O0;
                if (aVar != null) {
                    m18542a(aVar.m4752a(getContext(), this));
                } else {
                    boolean z2 = this.f4277D;
                    m18542a(new BallPulseFooter(getContext()));
                    this.f4277D = z2;
                }
            } else {
                if (!this.f4277D && this.f4307W) {
                    z = false;
                }
                this.f4277D = z;
            }
            if (this.f4354x0 == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    RefreshInternal hVar2 = this.f4350v0;
                    if ((hVar2 == null || childAt != hVar2.getView()) && ((hVar = this.f4352w0) == null || childAt != hVar.getView())) {
                        this.f4354x0 = new RefreshContentWrapper(childAt);
                    }
                }
            }
            if (this.f4354x0 == null) {
                int a = SmartUtil.m4718a(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R$string.srl_content_empty);
                super.addView(textView, 0, new LayoutParams(-1, -1));
                this.f4354x0 = new RefreshContentWrapper(textView);
                this.f4354x0.getView().setPadding(a, a, a, a);
            }
            View findViewById = findViewById(this.f4341r);
            View findViewById2 = findViewById(this.f4343s);
            this.f4354x0.mo4732a(this.f4318f0);
            this.f4354x0.setEnableLoadMoreWhenContentNotFull(this.f4301Q);
            this.f4354x0.mo4733a(this.f4272A0, findViewById, findViewById2);
            if (this.f4311c != 0) {
                m18543a(RefreshState.None);
                RefreshContent eVar = this.f4354x0;
                this.f4311c = 0;
                eVar.moveSpinner(0, this.f4345t, this.f4347u);
            }
        }
        int[] iArr = this.f4273B;
        if (iArr != null) {
            RefreshInternal hVar3 = this.f4350v0;
            if (hVar3 != null) {
                hVar3.setPrimaryColors(iArr);
            }
            RefreshInternal hVar4 = this.f4352w0;
            if (hVar4 != null) {
                hVar4.setPrimaryColors(this.f4273B);
            }
        }
        RefreshContent eVar2 = this.f4354x0;
        if (eVar2 != null) {
            super.bringChildToFront(eVar2.getView());
        }
        RefreshInternal hVar5 = this.f4350v0;
        if (hVar5 != null && hVar5.getSpinnerStyle().f17382b) {
            super.bringChildToFront(this.f4350v0.getView());
        }
        RefreshInternal hVar6 = this.f4352w0;
        if (hVar6 != null && hVar6.getSpinnerStyle().f17382b) {
            super.bringChildToFront(this.f4352w0.getView());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f4288I0 = false;
        this.f4272A0.moveSpinner(0, true);
        m18543a(RefreshState.None);
        Handler handler = this.f4358z0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f4307W = true;
        this.f4296M0 = null;
        ValueAnimator valueAnimator = this.f4298N0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f4298N0.removeAllUpdateListeners();
            this.f4298N0.setDuration(0L);
            this.f4298N0.cancel();
            this.f4298N0 = null;
        }
        this.f4290J0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onFinishInflate() {
        int i;
        int i2;
        int i3;
        super.onFinishInflate();
        int childCount = super.getChildCount();
        if (childCount <= 3) {
            int i4 = 0;
            int i5 = -1;
            char c = 0;
            while (true) {
                i = 2;
                c = 1;
                if (i4 >= childCount) {
                    break;
                }
                View childAt = super.getChildAt(i4);
                if (SmartUtil.m4716a(childAt) && (c < 2 || i4 == 1)) {
                    i5 = i4;
                    c = 2;
                } else if (!(childAt instanceof RefreshInternal) && c < 1) {
                    if (i4 <= 0) {
                        c = 0;
                    }
                    i5 = i4;
                }
                i4++;
            }
            if (i5 >= 0) {
                this.f4354x0 = new RefreshContentWrapper(super.getChildAt(i5));
                if (i5 == 1) {
                    if (childCount == 3) {
                        i2 = 0;
                    } else {
                        i2 = 0;
                        i = -1;
                    }
                } else if (childCount == 2) {
                    i2 = -1;
                    i = 1;
                }
                for (i3 = 0; i3 < childCount; i3++) {
                    View childAt2 = super.getChildAt(i3);
                    if (i3 == i2 || (i3 != i && i2 == -1 && this.f4350v0 == null && (childAt2 instanceof RefreshHeader))) {
                        this.f4350v0 = childAt2 instanceof RefreshHeader ? (RefreshHeader) childAt2 : new RefreshHeaderWrapper(childAt2);
                    } else if (i3 == i || (i == -1 && (childAt2 instanceof RefreshFooter))) {
                        this.f4277D = this.f4277D || !this.f4307W;
                        this.f4352w0 = childAt2 instanceof RefreshFooter ? (RefreshFooter) childAt2 : new RefreshFooterWrapper(childAt2);
                    }
                }
                return;
            }
            i2 = -1;
            i = -1;
            while (i3 < childCount) {
            }
            return;
        }
        throw new RuntimeException("最多只支持3个子View，Most only support three sub view");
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
            if (!(childAt.getVisibility() == 8 || childAt.getTag(R$string.srl_component_falsify) == childAt)) {
                RefreshContent eVar = this.f4354x0;
                boolean z2 = true;
                if (eVar != null && eVar.getView() == childAt) {
                    boolean z3 = isInEditMode() && this.f4289J && m18525c(this.f4275C) && this.f4350v0 != null;
                    View view = this.f4354x0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f4270R0;
                    int i7 = marginLayoutParams.leftMargin + paddingLeft;
                    int i8 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i7;
                    int measuredHeight = view.getMeasuredHeight() + i8;
                    if (z3 && m18535a(this.f4283G, this.f4350v0)) {
                        int i9 = this.f4330l0;
                        i8 += i9;
                        measuredHeight += i9;
                    }
                    view.layout(i7, i8, measuredWidth, measuredHeight);
                }
                RefreshInternal hVar = this.f4350v0;
                if (hVar != null && hVar.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.f4289J && m18525c(this.f4275C);
                    View view2 = this.f4350v0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f4270R0;
                    int i10 = marginLayoutParams2.leftMargin;
                    int i11 = marginLayoutParams2.topMargin + this.f4338p0;
                    int measuredWidth2 = view2.getMeasuredWidth() + i10;
                    int measuredHeight2 = view2.getMeasuredHeight() + i11;
                    if (!z4 && this.f4350v0.getSpinnerStyle() == SpinnerStyle.f17375d) {
                        int i12 = this.f4330l0;
                        i11 -= i12;
                        measuredHeight2 -= i12;
                    }
                    view2.layout(i10, i11, measuredWidth2, measuredHeight2);
                }
                RefreshInternal hVar2 = this.f4352w0;
                if (hVar2 != null && hVar2.getView() == childAt) {
                    if (!isInEditMode() || !this.f4289J || !m18525c(this.f4277D)) {
                        z2 = false;
                    }
                    View view3 = this.f4352w0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f4270R0;
                    SpinnerStyle spinnerStyle = this.f4352w0.getSpinnerStyle();
                    int i13 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.f4340q0;
                    if (this.f4305U && this.f4306V && this.f4287I && this.f4354x0 != null && this.f4352w0.getSpinnerStyle() == SpinnerStyle.f17375d && m18525c(this.f4277D)) {
                        View view4 = this.f4354x0.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == SpinnerStyle.f17379h) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.f4340q0;
                    } else {
                        if (z2 || spinnerStyle == SpinnerStyle.f17378g || spinnerStyle == SpinnerStyle.f17377f) {
                            i5 = this.f4334n0;
                        } else if (spinnerStyle.f17383c && this.f4311c < 0) {
                            i5 = Math.max(m18525c(this.f4277D) ? -this.f4311c : 0, 0);
                        }
                        measuredHeight3 -= i5;
                    }
                    view3.layout(i13, measuredHeight3, view3.getMeasuredWidth() + i13, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z = isInEditMode() && this.f4289J;
        int childCount = super.getChildCount();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = super.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt.getTag(R$string.srl_component_falsify) != childAt) {
                RefreshInternal hVar = this.f4350v0;
                if (hVar != null && hVar.getView() == childAt) {
                    View view = this.f4350v0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f4270R0;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                    int i9 = this.f4330l0;
                    DimensionStatus aVar = this.f4332m0;
                    if (aVar.f17373a < DimensionStatus.f17366i.f17373a) {
                        int i10 = layoutParams.height;
                        if (i10 > 0) {
                            i9 = i10 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                            if (aVar.m4738a(DimensionStatus.f17364g)) {
                                this.f4330l0 = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                this.f4332m0 = DimensionStatus.f17364g;
                            }
                        } else if (i10 == -2 && (this.f4350v0.getSpinnerStyle() != SpinnerStyle.f17379h || !this.f4332m0.f17374b)) {
                            int max = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                            view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE));
                            int measuredHeight = view.getMeasuredHeight();
                            if (measuredHeight > 0) {
                                if (measuredHeight != max && this.f4332m0.m4738a(DimensionStatus.f17362e)) {
                                    this.f4330l0 = measuredHeight + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                    this.f4332m0 = DimensionStatus.f17362e;
                                }
                                i9 = -1;
                            }
                        }
                    }
                    if (this.f4350v0.getSpinnerStyle() == SpinnerStyle.f17379h) {
                        i9 = View.MeasureSpec.getSize(i2);
                        i6 = -1;
                        i5 = 0;
                    } else {
                        if (!this.f4350v0.getSpinnerStyle().f17383c || z) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                            i9 = Math.max(0, m18525c(this.f4275C) ? this.f4311c : 0);
                        }
                        i6 = -1;
                    }
                    if (i9 != i6) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((i9 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, i5), AntiCollisionHashMap.MAXIMUM_CAPACITY));
                    }
                    DimensionStatus aVar2 = this.f4332m0;
                    if (!aVar2.f17374b) {
                        this.f4332m0 = aVar2.m4739a();
                        RefreshInternal hVar2 = this.f4350v0;
                        RefreshKernel iVar = this.f4272A0;
                        int i11 = this.f4330l0;
                        hVar2.mo4748a(iVar, i11, (int) (this.f4342r0 * i11));
                    }
                    if (z && m18525c(this.f4275C)) {
                        i7 += view.getMeasuredHeight();
                    }
                }
                RefreshInternal hVar3 = this.f4352w0;
                if (hVar3 != null && hVar3.getView() == childAt) {
                    View view2 = this.f4352w0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f4270R0;
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width);
                    int i12 = this.f4334n0;
                    DimensionStatus aVar3 = this.f4336o0;
                    if (aVar3.f17373a < DimensionStatus.f17366i.f17373a) {
                        int i13 = layoutParams2.height;
                        if (i13 > 0) {
                            i12 = marginLayoutParams2.bottomMargin + i13 + marginLayoutParams2.topMargin;
                            if (aVar3.m4738a(DimensionStatus.f17364g)) {
                                this.f4334n0 = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                this.f4336o0 = DimensionStatus.f17364g;
                            }
                        } else if (i13 == -2 && (this.f4352w0.getSpinnerStyle() != SpinnerStyle.f17379h || !this.f4336o0.f17374b)) {
                            int max2 = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(max2, Integer.MIN_VALUE));
                            int measuredHeight2 = view2.getMeasuredHeight();
                            if (measuredHeight2 > 0) {
                                if (measuredHeight2 != max2 && this.f4336o0.m4738a(DimensionStatus.f17362e)) {
                                    this.f4334n0 = measuredHeight2 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                    this.f4336o0 = DimensionStatus.f17362e;
                                }
                                i12 = -1;
                            }
                        }
                    }
                    if (this.f4352w0.getSpinnerStyle() == SpinnerStyle.f17379h) {
                        i12 = View.MeasureSpec.getSize(i2);
                        i4 = -1;
                        i3 = 0;
                    } else {
                        if (!this.f4352w0.getSpinnerStyle().f17383c || z) {
                            i3 = 0;
                        } else {
                            i3 = 0;
                            i12 = Math.max(0, m18525c(this.f4277D) ? -this.f4311c : 0);
                        }
                        i4 = -1;
                    }
                    if (i12 != i4) {
                        view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((i12 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i3), AntiCollisionHashMap.MAXIMUM_CAPACITY));
                    }
                    DimensionStatus aVar4 = this.f4336o0;
                    if (!aVar4.f17374b) {
                        this.f4336o0 = aVar4.m4739a();
                        RefreshInternal hVar4 = this.f4352w0;
                        RefreshKernel iVar2 = this.f4272A0;
                        int i14 = this.f4334n0;
                        hVar4.mo4748a(iVar2, i14, (int) (this.f4344s0 * i14));
                    }
                    if (z && m18525c(this.f4277D)) {
                        i7 += view2.getMeasuredHeight();
                    }
                }
                RefreshContent eVar = this.f4354x0;
                if (eVar != null && eVar.getView() == childAt) {
                    View view3 = this.f4354x0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f4270R0;
                    view3.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin + ((!z || !(this.f4350v0 != null && m18525c(this.f4275C) && m18535a(this.f4283G, this.f4350v0))) ? 0 : this.f4330l0) + ((!z || !(this.f4352w0 != null && m18525c(this.f4277D) && m18535a(this.f4285H, this.f4352w0))) ? 0 : this.f4334n0), layoutParams3.height));
                    i7 += view3.getMeasuredHeight();
                }
            }
        }
        super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i), View.resolveSize(i7, i2));
        this.f4327k = getMeasuredWidth() / 2.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p001v4.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View view, float f, float f2, boolean z) {
        return this.f4326j0.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p001v4.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View view, float f, float f2) {
        return (this.f4290J0 && f2 > 0.0f) || m18528c(-f2) || this.f4326j0.dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p001v4.view.NestedScrollingParent
    public void onNestedPreScroll(@NonNull View view, int i, int i2, @NonNull int[] iArr) {
        int i3;
        int i4 = this.f4320g0;
        if (i2 * i4 > 0) {
            if (Math.abs(i2) > Math.abs(this.f4320g0)) {
                i3 = this.f4320g0;
                this.f4320g0 = 0;
            } else {
                this.f4320g0 -= i2;
                i3 = i2;
            }
            m18533b(this.f4320g0);
        } else if (i2 <= 0 || !this.f4290J0) {
            i3 = 0;
        } else {
            this.f4320g0 = i4 - i2;
            m18533b(this.f4320g0);
            i3 = i2;
        }
        this.f4326j0.dispatchNestedPreScroll(i, i2 - i3, iArr, null);
        iArr[1] = iArr[1] + i3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p001v4.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4) {
        ScrollBoundaryDecider kVar;
        ScrollBoundaryDecider kVar2;
        boolean dispatchNestedScroll = this.f4326j0.dispatchNestedScroll(i, i2, i3, i4, this.f4324i0);
        int i5 = i4 + this.f4324i0[1];
        if ((i5 < 0 && ((this.f4275C || this.f4293L) && (this.f4320g0 != 0 || (kVar2 = this.f4318f0) == null || kVar2.canRefresh(this.f4354x0.getView())))) || (i5 > 0 && ((this.f4277D || this.f4293L) && (this.f4320g0 != 0 || (kVar = this.f4318f0) == null || kVar.canLoadMore(this.f4354x0.getView()))))) {
            RefreshState refreshState = this.f4276C0;
            if (refreshState == RefreshState.None || refreshState.isOpening) {
                this.f4272A0.mo4743a(i5 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
                if (!dispatchNestedScroll) {
                    ViewParent parent = getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            int i6 = this.f4320g0 - i5;
            this.f4320g0 = i6;
            m18533b(i6);
        }
        if (this.f4290J0 && i2 < 0) {
            this.f4290J0 = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p001v4.view.NestedScrollingParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i) {
        this.f4328k0.onNestedScrollAccepted(view, view2, i);
        this.f4326j0.startNestedScroll(i & 2);
        this.f4320g0 = this.f4311c;
        this.f4322h0 = true;
        m18527c(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p001v4.view.NestedScrollingParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i) {
        return (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) && (this.f4293L || this.f4275C || this.f4277D);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p001v4.view.NestedScrollingParent
    public void onStopNestedScroll(@NonNull View view) {
        this.f4328k0.onStopNestedScroll(view);
        this.f4322h0 = false;
        this.f4320g0 = 0;
        m18518f();
        this.f4326j0.stopNestedScroll();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        View scrollableView = this.f4354x0.getScrollableView();
        if ((Build.VERSION.SDK_INT >= 21 || !(scrollableView instanceof AbsListView)) && ViewCompat.isNestedScrollingEnabled(scrollableView)) {
            this.f4339q = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshLayout
    public RefreshLayout setEnableAutoLoadMore(boolean z) {
        this.f4295M = z;
        return this;
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshLayout
    public RefreshLayout setEnableNestedScroll(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshLayout
    public RefreshLayout setHeaderMaxDragRate(float f) {
        this.f4342r0 = f;
        RefreshInternal hVar = this.f4350v0;
        if (hVar == null || !this.f4288I0) {
            this.f4332m0 = this.f4332m0.m4737b();
        } else {
            RefreshKernel iVar = this.f4272A0;
            int i = this.f4330l0;
            hVar.mo4748a(iVar, i, (int) (this.f4342r0 * i));
        }
        return this;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f4302R = z;
        this.f4326j0.setNestedScrollingEnabled(z);
    }

    public void setStateDirectLoading(boolean z) {
        if (this.f4274B0 != RefreshState.Loading) {
            this.f4278D0 = System.currentTimeMillis();
            this.f4290J0 = true;
            m18543a(RefreshState.Loading);
            OnLoadMoreListener bVar = this.f4314d0;
            if (bVar != null) {
                if (z) {
                    bVar.mo4730a(this);
                }
            } else if (this.f4316e0 == null) {
                m18549a(2000);
            }
            RefreshInternal hVar = this.f4352w0;
            if (hVar != null) {
                int i = this.f4334n0;
                hVar.mo4747a(this, i, (int) (this.f4344s0 * i));
            }
            OnMultiPurposeListener cVar = this.f4316e0;
            if (cVar != null && (this.f4352w0 instanceof RefreshFooter)) {
                if (z) {
                    cVar.mo4730a(this);
                }
                int i2 = this.f4334n0;
                this.f4316e0.m4729a((RefreshFooter) this.f4352w0, i2, (int) (this.f4344s0 * i2));
            }
        }
    }

    public void setStateLoading(boolean z) {
        C1814b bVar = new C1814b(z);
        m18543a(RefreshState.LoadReleased);
        ValueAnimator animSpinner = this.f4272A0.animSpinner(-this.f4334n0);
        if (animSpinner != null) {
            animSpinner.addListener(bVar);
        }
        RefreshInternal hVar = this.f4352w0;
        if (hVar != null) {
            int i = this.f4334n0;
            hVar.mo4745b(this, i, (int) (this.f4344s0 * i));
        }
        OnMultiPurposeListener cVar = this.f4316e0;
        if (cVar != null) {
            RefreshInternal hVar2 = this.f4352w0;
            if (hVar2 instanceof RefreshFooter) {
                int i2 = this.f4334n0;
                cVar.m4723b((RefreshFooter) hVar2, i2, (int) (this.f4344s0 * i2));
            }
        }
        if (animSpinner == null) {
            bVar.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(boolean z) {
        C1815c cVar = new C1815c(z);
        m18543a(RefreshState.RefreshReleased);
        ValueAnimator animSpinner = this.f4272A0.animSpinner(this.f4330l0);
        if (animSpinner != null) {
            animSpinner.addListener(cVar);
        }
        RefreshInternal hVar = this.f4350v0;
        if (hVar != null) {
            int i = this.f4330l0;
            hVar.mo4745b(this, i, (int) (this.f4342r0 * i));
        }
        OnMultiPurposeListener cVar2 = this.f4316e0;
        if (cVar2 != null) {
            RefreshInternal hVar2 = this.f4350v0;
            if (hVar2 instanceof RefreshHeader) {
                int i2 = this.f4330l0;
                cVar2.m4726a((RefreshHeader) hVar2, i2, (int) (this.f4342r0 * i2));
            }
        }
        if (animSpinner == null) {
            cVar.onAnimationEnd(null);
        }
    }

    public void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.f4274B0;
        if (refreshState2.isDragging && refreshState2.isHeader != refreshState.isHeader) {
            m18543a(RefreshState.None);
        }
        if (this.f4276C0 != refreshState) {
            this.f4276C0 = refreshState;
        }
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4317f = 300;
        this.f4319g = 300;
        this.f4331m = 0.5f;
        this.f4333n = 'n';
        this.f4341r = -1;
        this.f4343s = -1;
        this.f4345t = -1;
        this.f4347u = -1;
        this.f4275C = true;
        this.f4277D = false;
        this.f4279E = true;
        this.f4281F = true;
        this.f4283G = true;
        this.f4285H = true;
        this.f4287I = false;
        this.f4289J = true;
        this.f4291K = true;
        this.f4293L = false;
        this.f4295M = true;
        this.f4297N = false;
        this.f4299O = true;
        this.f4300P = true;
        this.f4301Q = true;
        this.f4302R = true;
        this.f4303S = false;
        this.f4304T = false;
        this.f4305U = false;
        this.f4306V = false;
        this.f4307W = false;
        this.f4308a0 = false;
        this.f4310b0 = false;
        this.f4324i0 = new int[2];
        this.f4326j0 = new NestedScrollingChildHelper(this);
        this.f4328k0 = new NestedScrollingParentHelper(this);
        DimensionStatus aVar = DimensionStatus.f17360c;
        this.f4332m0 = aVar;
        this.f4336o0 = aVar;
        this.f4342r0 = 2.5f;
        this.f4344s0 = 2.5f;
        this.f4346t0 = 1.0f;
        this.f4348u0 = 1.0f;
        this.f4272A0 = new C1828l();
        RefreshState refreshState = RefreshState.None;
        this.f4274B0 = refreshState;
        this.f4276C0 = refreshState;
        this.f4278D0 = 0L;
        this.f4280E0 = 0;
        this.f4282F0 = 0;
        this.f4290J0 = false;
        this.f4292K0 = false;
        this.f4294L0 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f4358z0 = new Handler();
        this.f4355y = new Scroller(context);
        this.f4357z = VelocityTracker.obtain();
        this.f4321h = context.getResources().getDisplayMetrics().heightPixels;
        this.f4271A = new SmartUtil(SmartUtil.f17406b);
        this.f4309b = viewConfiguration.getScaledTouchSlop();
        this.f4349v = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f4351w = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f4334n0 = SmartUtil.m4718a(60.0f);
        this.f4330l0 = SmartUtil.m4718a(100.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout);
        if (!obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipChildren)) {
            super.setClipChildren(false);
        }
        DefaultRefreshInitializer cVar = f4269Q0;
        if (cVar != null) {
            cVar.m4750a(context, this);
        }
        this.f4331m = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlDragRate, this.f4331m);
        this.f4342r0 = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.f4342r0);
        this.f4344s0 = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.f4344s0);
        this.f4346t0 = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.f4346t0);
        this.f4348u0 = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterTriggerRate, this.f4348u0);
        this.f4275C = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableRefresh, this.f4275C);
        this.f4319g = obtainStyledAttributes.getInt(R$styleable.SmartRefreshLayout_srlReboundDuration, this.f4319g);
        this.f4277D = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableLoadMore, this.f4277D);
        this.f4330l0 = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlHeaderHeight, this.f4330l0);
        this.f4334n0 = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlFooterHeight, this.f4334n0);
        this.f4338p0 = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlHeaderInsetStart, this.f4338p0);
        this.f4340q0 = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlFooterInsetStart, this.f4340q0);
        this.f4303S = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.f4303S);
        this.f4304T = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.f4304T);
        this.f4283G = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.f4283G);
        this.f4285H = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterTranslationContent, this.f4285H);
        this.f4289J = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.f4289J);
        this.f4295M = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.f4295M);
        this.f4291K = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.f4291K);
        this.f4297N = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.f4297N);
        this.f4299O = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.f4299O);
        this.f4300P = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.f4300P);
        this.f4301Q = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.f4301Q);
        this.f4287I = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.f4287I);
        this.f4287I = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, this.f4287I);
        this.f4279E = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.f4279E);
        this.f4281F = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.f4281F);
        this.f4293L = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.f4293L);
        this.f4341r = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.f4341r);
        this.f4343s = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedFooterViewId, this.f4343s);
        this.f4345t = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.f4345t);
        this.f4347u = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.f4347u);
        this.f4302R = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.f4302R);
        this.f4326j0.setNestedScrollingEnabled(this.f4302R);
        this.f4307W = this.f4307W || obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableLoadMore);
        this.f4308a0 = this.f4308a0 || obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent);
        this.f4310b0 = this.f4310b0 || obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableFooterTranslationContent);
        this.f4332m0 = obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlHeaderHeight) ? DimensionStatus.f17366i : this.f4332m0;
        this.f4336o0 = obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlFooterHeight) ? DimensionStatus.f17366i : this.f4336o0;
        int color = obtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = obtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.f4273B = new int[]{color2, color};
            } else {
                this.f4273B = new int[]{color2};
            }
        } else if (color != 0) {
            this.f4273B = new int[]{0, color};
        }
        if (this.f4297N && !this.f4307W && !this.f4277D) {
            this.f4277D = true;
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public void m18543a(RefreshState refreshState) {
        RefreshState refreshState2 = this.f4274B0;
        if (refreshState2 != refreshState) {
            this.f4274B0 = refreshState;
            this.f4276C0 = refreshState;
            RefreshInternal hVar = this.f4350v0;
            RefreshInternal hVar2 = this.f4352w0;
            OnMultiPurposeListener cVar = this.f4316e0;
            if (hVar != null) {
                hVar.mo4720a(this, refreshState2, refreshState);
            }
            if (hVar2 != null) {
                hVar2.mo4720a(this, refreshState2, refreshState);
            }
            if (cVar != null) {
                cVar.mo4720a(this, refreshState2, refreshState);
            }
            if (refreshState == RefreshState.LoadFinish) {
                this.f4290J0 = false;
            }
        } else if (this.f4276C0 != refreshState2) {
            this.f4276C0 = refreshState2;
        }
    }

    /* renamed from: b */
    public void m18533b(float f) {
        RefreshState refreshState;
        float f2 = (!this.f4322h0 || this.f4301Q || f >= 0.0f || this.f4354x0.canLoadMore()) ? f : 0.0f;
        if (f2 > this.f4321h * 5 && getTag() == null) {
            float f3 = this.f4329l;
            int i = this.f4321h;
            if (f3 < i / 6.0f && this.f4327k < i / 16.0f) {
                Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                setTag("你这么死拉，臣妾做不到啊！");
            }
        }
        if (this.f4274B0 == RefreshState.TwoLevel && f2 > 0.0f) {
            this.f4272A0.moveSpinner(Math.min((int) f2, getMeasuredHeight()), true);
        } else if (this.f4274B0 == RefreshState.Refreshing && f2 >= 0.0f) {
            int i2 = this.f4330l0;
            if (f2 < i2) {
                this.f4272A0.moveSpinner((int) f2, true);
            } else {
                double d = (this.f4342r0 - 1.0f) * i2;
                int max = Math.max((this.f4321h * 4) / 3, getHeight());
                int i3 = this.f4330l0;
                double d2 = max - i3;
                double max2 = Math.max(0.0f, (f2 - i3) * this.f4331m);
                Double.isNaN(max2);
                double d3 = -max2;
                if (d2 == 0.0d) {
                    d2 = 1.0d;
                }
                Double.isNaN(d);
                this.f4272A0.moveSpinner(((int) Math.min(d * (1.0d - Math.pow(100.0d, d3 / d2)), max2)) + this.f4330l0, true);
            }
        } else if (f2 < 0.0f && (this.f4274B0 == RefreshState.Loading || ((this.f4287I && this.f4305U && this.f4306V && m18525c(this.f4277D)) || (this.f4295M && !this.f4305U && m18525c(this.f4277D))))) {
            int i4 = this.f4334n0;
            if (f2 > (-i4)) {
                this.f4272A0.moveSpinner((int) f2, true);
            } else {
                double d4 = (this.f4344s0 - 1.0f) * i4;
                int max3 = Math.max((this.f4321h * 4) / 3, getHeight());
                int i5 = this.f4334n0;
                double d5 = max3 - i5;
                double d6 = -Math.min(0.0f, (i5 + f2) * this.f4331m);
                Double.isNaN(d6);
                double d7 = -d6;
                if (d5 == 0.0d) {
                    d5 = 1.0d;
                }
                Double.isNaN(d4);
                this.f4272A0.moveSpinner(((int) (-Math.min(d4 * (1.0d - Math.pow(100.0d, d7 / d5)), d6))) - this.f4334n0, true);
            }
        } else if (f2 >= 0.0f) {
            double d8 = this.f4342r0 * this.f4330l0;
            double max4 = Math.max(this.f4321h / 2, getHeight());
            double max5 = Math.max(0.0f, this.f4331m * f2);
            Double.isNaN(max5);
            double d9 = -max5;
            if (max4 == 0.0d) {
                max4 = 1.0d;
            }
            Double.isNaN(d8);
            this.f4272A0.moveSpinner((int) Math.min(d8 * (1.0d - Math.pow(100.0d, d9 / max4)), max5), true);
        } else {
            double d10 = this.f4344s0 * this.f4334n0;
            double max6 = Math.max(this.f4321h / 2, getHeight());
            double d11 = -Math.min(0.0f, this.f4331m * f2);
            Double.isNaN(d11);
            double d12 = -d11;
            if (max6 == 0.0d) {
                max6 = 1.0d;
            }
            Double.isNaN(d10);
            this.f4272A0.moveSpinner((int) (-Math.min(d10 * (1.0d - Math.pow(100.0d, d12 / max6)), d11)), true);
        }
        if (this.f4295M && !this.f4305U && m18525c(this.f4277D) && f2 < 0.0f && (refreshState = this.f4274B0) != RefreshState.Refreshing && refreshState != RefreshState.Loading && refreshState != RefreshState.LoadFinish) {
            if (this.f4304T) {
                this.f4296M0 = null;
                this.f4272A0.animSpinner(-this.f4334n0);
            }
            setStateDirectLoading(false);
            this.f4358z0.postDelayed(new RunnableC1818f(), this.f4319g);
        }
    }

    /* renamed from: c */
    public boolean m18528c(float f) {
        if (f == 0.0f) {
            f = this.f4353x;
        }
        if (Build.VERSION.SDK_INT > 27 && this.f4354x0 != null) {
            getScaleY();
            View view = this.f4354x0.getView();
            if (getScaleY() == -1.0f && view.getScaleY() == -1.0f) {
                f = -f;
            }
        }
        if (Math.abs(f) > this.f4349v) {
            int i = this.f4311c;
            if (i * f < 0.0f) {
                RefreshState refreshState = this.f4274B0;
                if (refreshState == RefreshState.Refreshing || refreshState == RefreshState.Loading || (i < 0 && this.f4305U)) {
                    this.f4296M0 = new RunnableC1827k(f).m18514a();
                    return true;
                } else if (this.f4274B0.isReleaseToOpening) {
                    return true;
                }
            }
            if ((f < 0.0f && ((this.f4291K && (this.f4277D || this.f4293L)) || ((this.f4274B0 == RefreshState.Loading && this.f4311c >= 0) || (this.f4295M && m18525c(this.f4277D))))) || (f > 0.0f && ((this.f4291K && this.f4275C) || this.f4293L || (this.f4274B0 == RefreshState.Refreshing && this.f4311c <= 0)))) {
                this.f4292K0 = false;
                this.f4355y.fling(0, 0, 0, (int) (-f), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.f4355y.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    /* renamed from: d */
    public RefreshLayout m18522d(boolean z) {
        this.f4307W = true;
        this.f4277D = z;
        return this;
    }

    /* renamed from: e */
    public RefreshLayout m18519e(boolean z) {
        this.f4275C = z;
        return this;
    }

    /* renamed from: f */
    public void m18518f() {
        RefreshState refreshState = this.f4274B0;
        if (refreshState == RefreshState.TwoLevel) {
            if (this.f4353x > -1000 && this.f4311c > getMeasuredHeight() / 2) {
                ValueAnimator animSpinner = this.f4272A0.animSpinner(getMeasuredHeight());
                if (animSpinner != null) {
                    animSpinner.setDuration(this.f4317f);
                }
            } else if (this.f4335o) {
                this.f4272A0.finishTwoLevel();
            }
        } else if (refreshState == RefreshState.Loading || (this.f4287I && this.f4305U && this.f4306V && this.f4311c < 0 && m18525c(this.f4277D))) {
            int i = this.f4311c;
            int i2 = this.f4334n0;
            if (i < (-i2)) {
                this.f4272A0.animSpinner(-i2);
            } else if (i > 0) {
                this.f4272A0.animSpinner(0);
            }
        } else {
            RefreshState refreshState2 = this.f4274B0;
            if (refreshState2 == RefreshState.Refreshing) {
                int i3 = this.f4311c;
                int i4 = this.f4330l0;
                if (i3 > i4) {
                    this.f4272A0.animSpinner(i4);
                } else if (i3 < 0) {
                    this.f4272A0.animSpinner(0);
                }
            } else if (refreshState2 == RefreshState.PullDownToRefresh) {
                this.f4272A0.mo4743a(RefreshState.PullDownCanceled);
            } else if (refreshState2 == RefreshState.PullUpToLoad) {
                this.f4272A0.mo4743a(RefreshState.PullUpCanceled);
            } else if (refreshState2 == RefreshState.ReleaseToRefresh) {
                this.f4272A0.mo4743a(RefreshState.Refreshing);
            } else if (refreshState2 == RefreshState.ReleaseToLoad) {
                this.f4272A0.mo4743a(RefreshState.Loading);
            } else if (refreshState2 == RefreshState.ReleaseToTwoLevel) {
                this.f4272A0.mo4743a(RefreshState.TwoLevelReleased);
            } else if (refreshState2 == RefreshState.RefreshReleased) {
                if (this.f4298N0 == null) {
                    this.f4272A0.animSpinner(this.f4330l0);
                }
            } else if (refreshState2 == RefreshState.LoadReleased) {
                if (this.f4298N0 == null) {
                    this.f4272A0.animSpinner(-this.f4334n0);
                }
            } else if (this.f4311c != 0) {
                this.f4272A0.animSpinner(0);
            }
        }
    }

    /* renamed from: e */
    public RefreshLayout m18521e() {
        return m18546a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f4278D0))), 300) << 16, true, Boolean.TRUE);
    }

    /* renamed from: d */
    public RefreshLayout m18524d() {
        return m18530b(true);
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f4359a;

        /* renamed from: b */
        public SpinnerStyle f4360b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4359a = 0;
            this.f4360b = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout_Layout);
            this.f4359a = obtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.f4359a);
            if (obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle)) {
                this.f4360b = SpinnerStyle.f17380i[obtainStyledAttributes.getInt(R$styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, SpinnerStyle.f17375d.f17381a)];
            }
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f4359a = 0;
            this.f4360b = null;
        }
    }

    /* renamed from: a */
    public boolean m18535a(boolean z, RefreshInternal hVar) {
        return z || this.f4297N || hVar == null || hVar.getSpinnerStyle() == SpinnerStyle.f17377f;
    }

    /* renamed from: a */
    public ValueAnimator m18547a(int i, int i2, Interpolator interpolator, int i3) {
        if (this.f4311c == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.f4298N0;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.f4298N0.cancel();
            this.f4298N0 = null;
        }
        this.f4296M0 = null;
        this.f4298N0 = ValueAnimator.ofInt(this.f4311c, i);
        this.f4298N0.setDuration(i3);
        this.f4298N0.setInterpolator(interpolator);
        this.f4298N0.addListener(new C1816d());
        this.f4298N0.addUpdateListener(new C1817e());
        this.f4298N0.setStartDelay(i2);
        this.f4298N0.start();
        return this.f4298N0;
    }

    /* renamed from: c */
    public boolean m18527c(int i) {
        if (i == 0) {
            if (this.f4298N0 != null) {
                RefreshState refreshState = this.f4274B0;
                if (refreshState.isFinishing || refreshState == RefreshState.TwoLevelReleased || refreshState == RefreshState.RefreshReleased || refreshState == RefreshState.LoadReleased) {
                    return true;
                }
                if (refreshState == RefreshState.PullDownCanceled) {
                    this.f4272A0.mo4743a(RefreshState.PullDownToRefresh);
                } else if (refreshState == RefreshState.PullUpCanceled) {
                    this.f4272A0.mo4743a(RefreshState.PullUpToLoad);
                }
                this.f4298N0.setDuration(0L);
                this.f4298N0.cancel();
                this.f4298N0 = null;
            }
            this.f4296M0 = null;
        }
        return this.f4298N0 != null;
    }

    /* renamed from: c */
    public boolean m18525c(boolean z) {
        return z && !this.f4297N;
    }

    /* renamed from: c */
    public RefreshLayout m18529c() {
        return m18545a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f4278D0))), 300) << 16, true, true);
    }

    /* renamed from: a */
    public void m18550a(float f) {
        RefreshState refreshState;
        if (this.f4298N0 != null) {
            return;
        }
        if (f > 0.0f && ((refreshState = this.f4274B0) == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel)) {
            this.f4296M0 = new RunnableC1826j(f, this.f4330l0);
        } else if (f < 0.0f && (this.f4274B0 == RefreshState.Loading || ((this.f4287I && this.f4305U && this.f4306V && m18525c(this.f4277D)) || (this.f4295M && !this.f4305U && m18525c(this.f4277D) && this.f4274B0 != RefreshState.Refreshing)))) {
            this.f4296M0 = new RunnableC1826j(f, -this.f4334n0);
        } else if (this.f4311c == 0 && this.f4291K) {
            this.f4296M0 = new RunnableC1826j(f, 0);
        }
    }

    /* renamed from: f */
    public RefreshLayout m18516f(boolean z) {
        if (this.f4274B0 == RefreshState.Refreshing && z) {
            m18521e();
        } else if (this.f4274B0 == RefreshState.Loading && z) {
            m18529c();
        } else if (this.f4305U != z) {
            this.f4305U = z;
            RefreshInternal hVar = this.f4352w0;
            if (hVar instanceof RefreshFooter) {
                if (((RefreshFooter) hVar).setNoMoreData(z)) {
                    this.f4306V = true;
                    if (this.f4305U && this.f4287I && this.f4311c > 0 && this.f4352w0.getSpinnerStyle() == SpinnerStyle.f17375d && m18525c(this.f4277D) && m18535a(this.f4275C, this.f4350v0)) {
                        this.f4352w0.getView().setTranslationY(this.f4311c);
                    }
                } else {
                    this.f4306V = false;
                    new RuntimeException("Footer:" + this.f4352w0 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$l */
    /* loaded from: classes.dex */
    public class C1828l implements RefreshKernel {

        /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$l$a */
        /* loaded from: classes.dex */
        public class C1829a extends AnimatorListenerAdapter {
            public C1829a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout.this.f4272A0.mo4743a(RefreshState.TwoLevel);
                }
            }
        }

        public C1828l() {
        }

        @Override // p067e.p282r.p283a.p284a.p285a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo4743a(@NonNull RefreshState refreshState) {
            switch (C1813a.f4361a[refreshState.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    RefreshState refreshState2 = smartRefreshLayout.f4274B0;
                    RefreshState refreshState3 = RefreshState.None;
                    if (refreshState2 != refreshState3 && smartRefreshLayout.f4311c == 0) {
                        smartRefreshLayout.m18543a(refreshState3);
                        return null;
                    } else if (SmartRefreshLayout.this.f4311c == 0) {
                        return null;
                    } else {
                        animSpinner(0);
                        return null;
                    }
                case 2:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.f4274B0.isOpening || !smartRefreshLayout2.m18525c(smartRefreshLayout2.f4275C)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.m18543a(RefreshState.PullDownToRefresh);
                    return null;
                case 3:
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.m18525c(smartRefreshLayout3.f4277D)) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        RefreshState refreshState4 = smartRefreshLayout4.f4274B0;
                        if (!refreshState4.isOpening && !refreshState4.isFinishing && (!smartRefreshLayout4.f4305U || !smartRefreshLayout4.f4287I || !smartRefreshLayout4.f4306V)) {
                            SmartRefreshLayout.this.m18543a(RefreshState.PullUpToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpToLoad);
                    return null;
                case 4:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (smartRefreshLayout5.f4274B0.isOpening || !smartRefreshLayout5.m18525c(smartRefreshLayout5.f4275C)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownCanceled);
                        return null;
                    }
                    SmartRefreshLayout.this.m18543a(RefreshState.PullDownCanceled);
                    mo4743a(RefreshState.None);
                    return null;
                case 5:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.m18525c(smartRefreshLayout6.f4277D)) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout7.f4274B0.isOpening && (!smartRefreshLayout7.f4305U || !smartRefreshLayout7.f4287I || !smartRefreshLayout7.f4306V)) {
                            SmartRefreshLayout.this.m18543a(RefreshState.PullUpCanceled);
                            mo4743a(RefreshState.None);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpCanceled);
                    return null;
                case 6:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.f4274B0.isOpening || !smartRefreshLayout8.m18525c(smartRefreshLayout8.f4275C)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.m18543a(RefreshState.ReleaseToRefresh);
                    return null;
                case 7:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.m18525c(smartRefreshLayout9.f4277D)) {
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        RefreshState refreshState5 = smartRefreshLayout10.f4274B0;
                        if (!refreshState5.isOpening && !refreshState5.isFinishing && (!smartRefreshLayout10.f4305U || !smartRefreshLayout10.f4287I || !smartRefreshLayout10.f4306V)) {
                            SmartRefreshLayout.this.m18543a(RefreshState.ReleaseToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToLoad);
                    return null;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (smartRefreshLayout11.f4274B0.isOpening || !smartRefreshLayout11.m18525c(smartRefreshLayout11.f4275C)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToTwoLevel);
                        return null;
                    }
                    SmartRefreshLayout.this.m18543a(RefreshState.ReleaseToTwoLevel);
                    return null;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (smartRefreshLayout12.f4274B0.isOpening || !smartRefreshLayout12.m18525c(smartRefreshLayout12.f4275C)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.m18543a(RefreshState.RefreshReleased);
                    return null;
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (smartRefreshLayout13.f4274B0.isOpening || !smartRefreshLayout13.m18525c(smartRefreshLayout13.f4277D)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.LoadReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.m18543a(RefreshState.LoadReleased);
                    return null;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    return null;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    return null;
                default:
                    SmartRefreshLayout.this.m18543a(refreshState);
                    return null;
            }
        }

        @Override // p067e.p282r.p283a.p284a.p285a.RefreshKernel
        public ValueAnimator animSpinner(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.m18547a(i, 0, smartRefreshLayout.f4271A, smartRefreshLayout.f4319g);
        }

        @Override // p067e.p282r.p283a.p284a.p285a.RefreshKernel
        public RefreshKernel finishTwoLevel() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f4274B0 == RefreshState.TwoLevel) {
                smartRefreshLayout.f4272A0.mo4743a(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.f4311c == 0) {
                    moveSpinner(0, false);
                    SmartRefreshLayout.this.m18543a(RefreshState.None);
                } else {
                    animSpinner(0).setDuration(SmartRefreshLayout.this.f4317f);
                }
            }
            return this;
        }

        @Override // p067e.p282r.p283a.p284a.p285a.RefreshKernel
        @NonNull
        public RefreshLayout getRefreshLayout() {
            return SmartRefreshLayout.this;
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x00b8  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00c1  */
        @Override // p067e.p282r.p283a.p284a.p285a.RefreshKernel
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public RefreshKernel moveSpinner(int i, boolean z) {
            OnMultiPurposeListener cVar;
            int i2;
            OnMultiPurposeListener cVar2;
            boolean z2;
            int i3;
            RefreshInternal hVar;
            RefreshInternal hVar2;
            SmartRefreshLayout smartRefreshLayout;
            RefreshInternal hVar3;
            RefreshInternal hVar4;
            RefreshInternal hVar5;
            RefreshInternal hVar6;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            if (smartRefreshLayout2.f4311c == i && (((hVar5 = smartRefreshLayout2.f4350v0) == null || !hVar5.isSupportHorizontalDrag()) && ((hVar6 = SmartRefreshLayout.this.f4352w0) == null || !hVar6.isSupportHorizontalDrag()))) {
                return this;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int i4 = smartRefreshLayout3.f4311c;
            smartRefreshLayout3.f4311c = i;
            if (z) {
                RefreshState refreshState = smartRefreshLayout3.f4276C0;
                if (refreshState.isDragging || refreshState.isOpening) {
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    int i5 = smartRefreshLayout4.f4311c;
                    if (i5 > smartRefreshLayout4.f4330l0 * smartRefreshLayout4.f4346t0) {
                        if (smartRefreshLayout4.f4274B0 != RefreshState.ReleaseToTwoLevel) {
                            smartRefreshLayout4.f4272A0.mo4743a(RefreshState.ReleaseToRefresh);
                        }
                    } else if ((-i5) <= smartRefreshLayout4.f4334n0 * smartRefreshLayout4.f4348u0 || smartRefreshLayout4.f4305U) {
                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                        if (smartRefreshLayout5.f4311c >= 0 || smartRefreshLayout5.f4305U) {
                            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                            if (smartRefreshLayout6.f4311c > 0) {
                                smartRefreshLayout6.f4272A0.mo4743a(RefreshState.PullDownToRefresh);
                            }
                        } else {
                            smartRefreshLayout5.f4272A0.mo4743a(RefreshState.PullUpToLoad);
                        }
                    } else {
                        smartRefreshLayout4.f4272A0.mo4743a(RefreshState.ReleaseToLoad);
                    }
                }
            }
            SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
            int i6 = 1;
            if (smartRefreshLayout7.f4354x0 != null) {
                if (i >= 0 && (hVar4 = smartRefreshLayout7.f4350v0) != null) {
                    if (smartRefreshLayout7.m18535a(smartRefreshLayout7.f4283G, hVar4)) {
                        i3 = i;
                    } else if (i4 < 0) {
                        i3 = 0;
                    }
                    z2 = true;
                    if (i <= 0 && (hVar3 = (smartRefreshLayout = SmartRefreshLayout.this).f4352w0) != null) {
                        if (!smartRefreshLayout.m18535a(smartRefreshLayout.f4285H, hVar3)) {
                            i3 = i;
                        } else if (i4 > 0) {
                            i3 = 0;
                        }
                        z2 = true;
                    }
                    if (z2) {
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        smartRefreshLayout8.f4354x0.moveSpinner(i3, smartRefreshLayout8.f4345t, smartRefreshLayout8.f4347u);
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        if (smartRefreshLayout9.f4305U && smartRefreshLayout9.f4306V && smartRefreshLayout9.f4287I) {
                            RefreshInternal hVar7 = smartRefreshLayout9.f4352w0;
                            if ((hVar7 instanceof RefreshFooter) && hVar7.getSpinnerStyle() == SpinnerStyle.f17375d) {
                                SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                                if (smartRefreshLayout10.m18525c(smartRefreshLayout10.f4277D)) {
                                    SmartRefreshLayout.this.f4352w0.getView().setTranslationY(Math.max(0, i3));
                                }
                            }
                        }
                        SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                        boolean z3 = (smartRefreshLayout11.f4279E && (hVar2 = smartRefreshLayout11.f4350v0) != null && hVar2.getSpinnerStyle() == SpinnerStyle.f17377f) || SmartRefreshLayout.this.f4280E0 != 0;
                        SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                        boolean z4 = (smartRefreshLayout12.f4281F && (hVar = smartRefreshLayout12.f4352w0) != null && hVar.getSpinnerStyle() == SpinnerStyle.f17377f) || SmartRefreshLayout.this.f4282F0 != 0;
                        if ((z3 && (i3 >= 0 || i4 > 0)) || (z4 && (i3 <= 0 || i4 < 0))) {
                            smartRefreshLayout3.invalidate();
                        }
                    }
                }
                i3 = 0;
                z2 = false;
                if (i <= 0) {
                    if (!smartRefreshLayout.m18535a(smartRefreshLayout.f4285H, hVar3)) {
                    }
                    z2 = true;
                }
                if (z2) {
                }
            }
            if ((i >= 0 || i4 > 0) && SmartRefreshLayout.this.f4350v0 != null) {
                int max = Math.max(i, 0);
                SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                int i7 = smartRefreshLayout13.f4330l0;
                int i8 = (int) (i7 * smartRefreshLayout13.f4342r0);
                float f = (max * 1.0f) / (i7 == 0 ? 1 : i7);
                SmartRefreshLayout smartRefreshLayout14 = SmartRefreshLayout.this;
                if (smartRefreshLayout14.m18525c(smartRefreshLayout14.f4275C) || (SmartRefreshLayout.this.f4274B0 == RefreshState.RefreshFinish && !z)) {
                    SmartRefreshLayout smartRefreshLayout15 = SmartRefreshLayout.this;
                    if (i4 != smartRefreshLayout15.f4311c) {
                        if (smartRefreshLayout15.f4350v0.getSpinnerStyle() == SpinnerStyle.f17375d) {
                            SmartRefreshLayout.this.f4350v0.getView().setTranslationY(SmartRefreshLayout.this.f4311c);
                            SmartRefreshLayout smartRefreshLayout16 = SmartRefreshLayout.this;
                            if (!(smartRefreshLayout16.f4280E0 == 0 || smartRefreshLayout16.f4356y0 == null || smartRefreshLayout16.m18535a(smartRefreshLayout16.f4283G, smartRefreshLayout16.f4350v0))) {
                                smartRefreshLayout3.invalidate();
                            }
                        } else if (SmartRefreshLayout.this.f4350v0.getSpinnerStyle().f17383c) {
                            View view = SmartRefreshLayout.this.f4350v0.getView();
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : SmartRefreshLayout.f4270R0;
                            view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(Math.max((SmartRefreshLayout.this.f4311c - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), AntiCollisionHashMap.MAXIMUM_CAPACITY));
                            int i9 = marginLayoutParams.leftMargin;
                            int i10 = marginLayoutParams.topMargin + SmartRefreshLayout.this.f4338p0;
                            view.layout(i9, i10, view.getMeasuredWidth() + i9, view.getMeasuredHeight() + i10);
                        }
                        i2 = i8;
                        SmartRefreshLayout.this.f4350v0.onMoving(z, f, max, i7, i8);
                    } else {
                        i2 = i8;
                    }
                    if (z && SmartRefreshLayout.this.f4350v0.isSupportHorizontalDrag()) {
                        int i11 = (int) SmartRefreshLayout.this.f4327k;
                        int width = smartRefreshLayout3.getWidth();
                        SmartRefreshLayout.this.f4350v0.onHorizontalDrag(SmartRefreshLayout.this.f4327k / (width == 0 ? 1 : width), i11, width);
                    }
                } else {
                    i2 = i8;
                }
                SmartRefreshLayout smartRefreshLayout17 = SmartRefreshLayout.this;
                if (!(i4 == smartRefreshLayout17.f4311c || (cVar2 = smartRefreshLayout17.f4316e0) == null)) {
                    RefreshInternal hVar8 = smartRefreshLayout17.f4350v0;
                    if (hVar8 instanceof RefreshHeader) {
                        cVar2.m4724a((RefreshHeader) hVar8, z, f, max, i7, i2);
                    }
                }
            }
            if ((i <= 0 || i4 < 0) && SmartRefreshLayout.this.f4352w0 != null) {
                int i12 = -Math.min(i, 0);
                SmartRefreshLayout smartRefreshLayout18 = SmartRefreshLayout.this;
                int i13 = smartRefreshLayout18.f4334n0;
                int i14 = (int) (i13 * smartRefreshLayout18.f4344s0);
                float f2 = (i12 * 1.0f) / (i13 == 0 ? 1 : i13);
                SmartRefreshLayout smartRefreshLayout19 = SmartRefreshLayout.this;
                if (smartRefreshLayout19.m18525c(smartRefreshLayout19.f4277D) || (SmartRefreshLayout.this.f4274B0 == RefreshState.LoadFinish && !z)) {
                    SmartRefreshLayout smartRefreshLayout20 = SmartRefreshLayout.this;
                    if (i4 != smartRefreshLayout20.f4311c) {
                        if (smartRefreshLayout20.f4352w0.getSpinnerStyle() == SpinnerStyle.f17375d) {
                            SmartRefreshLayout.this.f4352w0.getView().setTranslationY(SmartRefreshLayout.this.f4311c);
                            SmartRefreshLayout smartRefreshLayout21 = SmartRefreshLayout.this;
                            if (!(smartRefreshLayout21.f4282F0 == 0 || smartRefreshLayout21.f4356y0 == null || smartRefreshLayout21.m18535a(smartRefreshLayout21.f4285H, smartRefreshLayout21.f4352w0))) {
                                smartRefreshLayout3.invalidate();
                            }
                        } else if (SmartRefreshLayout.this.f4352w0.getSpinnerStyle().f17383c) {
                            View view2 = SmartRefreshLayout.this.f4352w0.getView();
                            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : SmartRefreshLayout.f4270R0;
                            view2.measure(View.MeasureSpec.makeMeasureSpec(view2.getMeasuredWidth(), AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(Math.max(((-SmartRefreshLayout.this.f4311c) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0), AntiCollisionHashMap.MAXIMUM_CAPACITY));
                            int i15 = marginLayoutParams2.leftMargin;
                            int measuredHeight = (marginLayoutParams2.topMargin + smartRefreshLayout3.getMeasuredHeight()) - SmartRefreshLayout.this.f4340q0;
                            view2.layout(i15, measuredHeight - view2.getMeasuredHeight(), view2.getMeasuredWidth() + i15, measuredHeight);
                        }
                        SmartRefreshLayout.this.f4352w0.onMoving(z, f2, i12, i13, i14);
                    }
                    if (z && SmartRefreshLayout.this.f4352w0.isSupportHorizontalDrag()) {
                        int i16 = (int) SmartRefreshLayout.this.f4327k;
                        int width2 = smartRefreshLayout3.getWidth();
                        float f3 = SmartRefreshLayout.this.f4327k;
                        if (width2 != 0) {
                            i6 = width2;
                        }
                        SmartRefreshLayout.this.f4352w0.onHorizontalDrag(f3 / i6, i16, width2);
                    }
                }
                SmartRefreshLayout smartRefreshLayout22 = SmartRefreshLayout.this;
                if (!(i4 == smartRefreshLayout22.f4311c || (cVar = smartRefreshLayout22.f4316e0) == null)) {
                    RefreshInternal hVar9 = smartRefreshLayout22.f4352w0;
                    if (hVar9 instanceof RefreshFooter) {
                        cVar.m4727a((RefreshFooter) hVar9, z, f2, i12, i13, i14);
                    }
                }
            }
            return this;
        }

        @Override // p067e.p282r.p283a.p284a.p285a.RefreshKernel
        public RefreshKernel startTwoLevel(boolean z) {
            if (z) {
                C1829a aVar = new C1829a();
                ValueAnimator animSpinner = animSpinner(SmartRefreshLayout.this.getMeasuredHeight());
                if (animSpinner != null) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    if (animSpinner == smartRefreshLayout.f4298N0) {
                        animSpinner.setDuration(smartRefreshLayout.f4317f);
                        animSpinner.addListener(aVar);
                    }
                }
                aVar.onAnimationEnd(null);
            } else if (animSpinner(0) == null) {
                SmartRefreshLayout.this.m18543a(RefreshState.None);
            }
            return this;
        }

        @Override // p067e.p282r.p283a.p284a.p285a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo4741a(@NonNull RefreshInternal hVar, int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f4356y0 == null && i != 0) {
                smartRefreshLayout.f4356y0 = new Paint();
            }
            if (hVar.equals(SmartRefreshLayout.this.f4350v0)) {
                SmartRefreshLayout.this.f4280E0 = i;
            } else if (hVar.equals(SmartRefreshLayout.this.f4352w0)) {
                SmartRefreshLayout.this.f4282F0 = i;
            }
            return this;
        }

        @Override // p067e.p282r.p283a.p284a.p285a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo4740a(@NonNull RefreshInternal hVar, boolean z) {
            if (hVar.equals(SmartRefreshLayout.this.f4350v0)) {
                SmartRefreshLayout.this.f4284G0 = z;
            } else if (hVar.equals(SmartRefreshLayout.this.f4352w0)) {
                SmartRefreshLayout.this.f4286H0 = z;
            }
            return this;
        }

        @Override // p067e.p282r.p283a.p284a.p285a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo4742a(@NonNull RefreshInternal hVar) {
            if (hVar.equals(SmartRefreshLayout.this.f4350v0)) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                DimensionStatus aVar = smartRefreshLayout.f4332m0;
                if (aVar.f17374b) {
                    smartRefreshLayout.f4332m0 = aVar.m4737b();
                }
            } else if (hVar.equals(SmartRefreshLayout.this.f4352w0)) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                DimensionStatus aVar2 = smartRefreshLayout2.f4336o0;
                if (aVar2.f17374b) {
                    smartRefreshLayout2.f4336o0 = aVar2.m4737b();
                }
            }
            return this;
        }

        @Override // p067e.p282r.p283a.p284a.p285a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo4744a(int i) {
            SmartRefreshLayout.this.f4317f = i;
            return this;
        }
    }

    /* renamed from: a */
    public RefreshLayout m18540a(@NonNull RefreshHeader gVar) {
        return m18539a(gVar, 0, 0);
    }

    /* renamed from: a */
    public RefreshLayout m18539a(@NonNull RefreshHeader gVar, int i, int i2) {
        RefreshInternal hVar;
        RefreshInternal hVar2 = this.f4350v0;
        if (hVar2 != null) {
            super.removeView(hVar2.getView());
        }
        this.f4350v0 = gVar;
        this.f4280E0 = 0;
        this.f4284G0 = false;
        this.f4332m0 = this.f4332m0.m4737b();
        if (this.f4350v0 != null) {
            if (i == 0) {
                i = -1;
            }
            if (i2 == 0) {
                i2 = -2;
            }
            LayoutParams layoutParams = new LayoutParams(i, i2);
            ViewGroup.LayoutParams layoutParams2 = gVar.getView().getLayoutParams();
            if (layoutParams2 instanceof LayoutParams) {
                layoutParams = (LayoutParams) layoutParams2;
            }
            if (this.f4350v0.getSpinnerStyle().f17382b) {
                super.addView(this.f4350v0.getView(), getChildCount(), layoutParams);
            } else {
                super.addView(this.f4350v0.getView(), 0, layoutParams);
            }
            int[] iArr = this.f4273B;
            if (!(iArr == null || (hVar = this.f4350v0) == null)) {
                hVar.setPrimaryColors(iArr);
            }
        }
        return this;
    }

    /* renamed from: b */
    public RefreshLayout m18534b() {
        return m18536a(true);
    }

    /* renamed from: b */
    public RefreshLayout m18532b(int i) {
        return m18546a(i, true, Boolean.FALSE);
    }

    /* renamed from: b */
    public RefreshLayout m18530b(boolean z) {
        if (z) {
            return m18546a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f4278D0))), 300) << 16, true, Boolean.FALSE);
        }
        return m18546a(0, false, (Boolean) null);
    }

    /* renamed from: a */
    public RefreshLayout m18542a(@NonNull RefreshFooter fVar) {
        return m18541a(fVar, 0, 0);
    }

    /* renamed from: a */
    public RefreshLayout m18541a(@NonNull RefreshFooter fVar, int i, int i2) {
        RefreshInternal hVar;
        RefreshInternal hVar2 = this.f4352w0;
        if (hVar2 != null) {
            super.removeView(hVar2.getView());
        }
        this.f4352w0 = fVar;
        this.f4290J0 = false;
        this.f4282F0 = 0;
        this.f4306V = false;
        this.f4286H0 = false;
        this.f4336o0 = this.f4336o0.m4737b();
        this.f4277D = !this.f4307W || this.f4277D;
        if (this.f4352w0 != null) {
            if (i == 0) {
                i = -1;
            }
            if (i2 == 0) {
                i2 = -2;
            }
            LayoutParams layoutParams = new LayoutParams(i, i2);
            ViewGroup.LayoutParams layoutParams2 = fVar.getView().getLayoutParams();
            if (layoutParams2 instanceof LayoutParams) {
                layoutParams = (LayoutParams) layoutParams2;
            }
            if (this.f4352w0.getSpinnerStyle().f17382b) {
                super.addView(this.f4352w0.getView(), getChildCount(), layoutParams);
            } else {
                super.addView(this.f4352w0.getView(), 0, layoutParams);
            }
            int[] iArr = this.f4273B;
            if (!(iArr == null || (hVar = this.f4352w0) == null)) {
                hVar.setPrimaryColors(iArr);
            }
        }
        return this;
    }

    /* renamed from: a */
    public RefreshLayout m18537a(OnRefreshListener dVar) {
        this.f4312c0 = dVar;
        return this;
    }

    /* renamed from: a */
    public RefreshLayout m18538a(OnLoadMoreListener bVar) {
        this.f4314d0 = bVar;
        this.f4277D = this.f4277D || (!this.f4307W && bVar != null);
        return this;
    }

    /* renamed from: a */
    public RefreshLayout m18546a(int i, boolean z, Boolean bool) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        RunnableC1819g gVar = new RunnableC1819g(i2, bool, z);
        if (i3 > 0) {
            this.f4358z0.postDelayed(gVar, i3);
        } else {
            gVar.run();
        }
        return this;
    }

    /* renamed from: a */
    public RefreshLayout m18549a(int i) {
        return m18545a(i, true, false);
    }

    /* renamed from: a */
    public RefreshLayout m18536a(boolean z) {
        return m18545a(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f4278D0))), 300) << 16 : 0, z, false);
    }

    /* renamed from: a */
    public RefreshLayout m18545a(int i, boolean z, boolean z2) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        RunnableC1820h hVar = new RunnableC1820h(i2, z2, z);
        if (i3 > 0) {
            this.f4358z0.postDelayed(hVar, i3);
        } else {
            hVar.run();
        }
        return this;
    }

    /* renamed from: a */
    public boolean m18551a() {
        int i = this.f4288I0 ? 0 : 400;
        int i2 = this.f4319g;
        int i3 = this.f4330l0;
        float f = ((this.f4342r0 / 2.0f) + 0.5f) * i3 * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return m18548a(i, i2, f / i3, false);
    }

    /* renamed from: a */
    public boolean m18548a(int i, int i2, float f, boolean z) {
        if (this.f4274B0 != RefreshState.None || !m18525c(this.f4275C)) {
            return false;
        }
        RunnableC1823i iVar = new RunnableC1823i(f, i2, z);
        setViceState(RefreshState.Refreshing);
        if (i > 0) {
            this.f4358z0.postDelayed(iVar, i);
            return true;
        }
        iVar.run();
        return true;
    }
}
