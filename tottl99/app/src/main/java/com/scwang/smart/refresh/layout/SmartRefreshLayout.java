package com.scwang.smart.refresh.layout;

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
import android.widget.AbsListView;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.scwang.smart.refresh.layout.p352a.AbstractC6158a;
import com.scwang.smart.refresh.layout.p352a.AbstractC6159b;
import com.scwang.smart.refresh.layout.p352a.AbstractC6160c;
import com.scwang.smart.refresh.layout.p352a.AbstractC6161d;
import com.scwang.smart.refresh.layout.p352a.AbstractC6162e;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p353b.C6164a;
import com.scwang.smart.refresh.layout.p353b.C6166c;
import com.scwang.smart.refresh.layout.p353b.EnumC6165b;
import com.scwang.smart.refresh.layout.p354c.C6167a;
import com.scwang.smart.refresh.layout.p354c.C6168b;
import com.scwang.smart.refresh.layout.p354c.C6169c;
import com.scwang.smart.refresh.layout.p355d.AbstractC6171b;
import com.scwang.smart.refresh.layout.p355d.AbstractC6172c;
import com.scwang.smart.refresh.layout.p355d.AbstractC6173d;
import com.scwang.smart.refresh.layout.p355d.AbstractC6174e;
import com.scwang.smart.refresh.layout.p355d.AbstractC6175f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6176g;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import com.scwang.smart.refresh.layout.p355d.AbstractC6179j;
import com.scwang.smart.refresh.layout.p356e.animationInterpolatorC6182b;
import com.scwang.smart.refresh.layout.wrapper.C6184a;
import com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper;
import com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import p006b.p028g.p038l.AbstractC1124o;
import p006b.p028g.p038l.C1121l;
import p006b.p028g.p038l.C1125p;
import p006b.p028g.p038l.C1132w;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public class SmartRefreshLayout extends ViewGroup implements AbstractC6163f, AbstractC1124o {

    /* renamed from: a */
    protected static AbstractC6171b f22753a;

    /* renamed from: b */
    protected static AbstractC6172c f22754b;

    /* renamed from: c */
    protected static AbstractC6173d f22755c;

    /* renamed from: d */
    protected static ViewGroup.MarginLayoutParams f22756d = new ViewGroup.MarginLayoutParams(-1, -1);

    /* renamed from: A */
    protected int f22757A;

    /* renamed from: A0 */
    protected float f22758A0;

    /* renamed from: B */
    protected Scroller f22759B;

    /* renamed from: B0 */
    protected AbstractC6158a f22760B0;

    /* renamed from: C */
    protected VelocityTracker f22761C;

    /* renamed from: C0 */
    protected AbstractC6158a f22762C0;

    /* renamed from: D */
    protected Interpolator f22763D;

    /* renamed from: D0 */
    protected AbstractC6159b f22764D0;

    /* renamed from: E0 */
    protected Paint f22765E0;

    /* renamed from: F0 */
    protected Handler f22766F0;

    /* renamed from: G */
    protected int[] f22767G;

    /* renamed from: G0 */
    protected AbstractC6162e f22768G0;

    /* renamed from: H */
    protected boolean f22769H;

    /* renamed from: H0 */
    protected EnumC6165b f22770H0;

    /* renamed from: I */
    protected boolean f22771I;

    /* renamed from: I0 */
    protected EnumC6165b f22772I0;

    /* renamed from: J */
    protected boolean f22773J;

    /* renamed from: J0 */
    protected long f22774J0;

    /* renamed from: K */
    protected boolean f22775K;

    /* renamed from: K0 */
    protected int f22776K0;

    /* renamed from: L */
    protected boolean f22777L;

    /* renamed from: L0 */
    protected int f22778L0;

    /* renamed from: M */
    protected boolean f22779M;

    /* renamed from: M0 */
    protected boolean f22780M0;

    /* renamed from: N */
    protected boolean f22781N;

    /* renamed from: N0 */
    protected boolean f22782N0;

    /* renamed from: O */
    protected boolean f22783O;

    /* renamed from: O0 */
    protected boolean f22784O0;

    /* renamed from: P */
    protected boolean f22785P;

    /* renamed from: P0 */
    protected boolean f22786P0;

    /* renamed from: Q */
    protected boolean f22787Q;

    /* renamed from: Q0 */
    protected boolean f22788Q0;

    /* renamed from: R */
    protected boolean f22789R;

    /* renamed from: R0 */
    protected MotionEvent f22790R0;

    /* renamed from: S */
    protected boolean f22791S;

    /* renamed from: S0 */
    protected Runnable f22792S0;

    /* renamed from: T */
    protected boolean f22793T;

    /* renamed from: T0 */
    protected ValueAnimator f22794T0;

    /* renamed from: U */
    protected boolean f22795U;

    /* renamed from: V */
    protected boolean f22796V;

    /* renamed from: W */
    protected boolean f22797W;

    /* renamed from: a0 */
    protected boolean f22798a0;

    /* renamed from: b0 */
    protected boolean f22799b0;

    /* renamed from: c0 */
    protected boolean f22800c0;

    /* renamed from: d0 */
    protected boolean f22801d0;

    /* renamed from: e */
    protected int f22802e;

    /* renamed from: e0 */
    protected boolean f22803e0;

    /* renamed from: f */
    protected int f22804f;

    /* renamed from: f0 */
    protected boolean f22805f0;

    /* renamed from: g */
    protected int f22806g;

    /* renamed from: g0 */
    protected boolean f22807g0;

    /* renamed from: h */
    protected int f22808h;

    /* renamed from: h0 */
    protected AbstractC6176g f22809h0;

    /* renamed from: i */
    protected int f22810i;

    /* renamed from: i0 */
    protected AbstractC6174e f22811i0;

    /* renamed from: j */
    protected int f22812j;

    /* renamed from: j0 */
    protected AbstractC6175f f22813j0;

    /* renamed from: k */
    protected int f22814k;

    /* renamed from: k0 */
    protected AbstractC6179j f22815k0;

    /* renamed from: l */
    protected float f22816l;

    /* renamed from: l0 */
    protected int f22817l0;

    /* renamed from: m */
    protected float f22818m;

    /* renamed from: m0 */
    protected boolean f22819m0;

    /* renamed from: n */
    protected float f22820n;

    /* renamed from: n0 */
    protected int[] f22821n0;

    /* renamed from: o */
    protected float f22822o;

    /* renamed from: o0 */
    protected C1121l f22823o0;

    /* renamed from: p */
    protected float f22824p;

    /* renamed from: p0 */
    protected C1125p f22825p0;

    /* renamed from: q */
    protected char f22826q;

    /* renamed from: q0 */
    protected int f22827q0;

    /* renamed from: r */
    protected boolean f22828r;

    /* renamed from: r0 */
    protected C6164a f22829r0;

    /* renamed from: s */
    protected boolean f22830s;

    /* renamed from: s0 */
    protected int f22831s0;

    /* renamed from: t */
    protected boolean f22832t;

    /* renamed from: t0 */
    protected C6164a f22833t0;

    /* renamed from: u */
    protected int f22834u;

    /* renamed from: u0 */
    protected int f22835u0;

    /* renamed from: v */
    protected int f22836v;

    /* renamed from: v0 */
    protected int f22837v0;

    /* renamed from: w */
    protected int f22838w;

    /* renamed from: w0 */
    protected float f22839w0;

    /* renamed from: x */
    protected int f22840x;

    /* renamed from: x0 */
    protected float f22841x0;

    /* renamed from: y */
    protected int f22842y;

    /* renamed from: y0 */
    protected float f22843y0;

    /* renamed from: z */
    protected int f22844z;

    /* renamed from: z0 */
    protected float f22845z0;

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C6141a {

        /* renamed from: a */
        static final /* synthetic */ int[] f22846a;

        static {
            int[] iArr = new int[EnumC6165b.values().length];
            f22846a = iArr;
            try {
                iArr[EnumC6165b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22846a[EnumC6165b.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22846a[EnumC6165b.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22846a[EnumC6165b.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22846a[EnumC6165b.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22846a[EnumC6165b.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22846a[EnumC6165b.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f22846a[EnumC6165b.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f22846a[EnumC6165b.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f22846a[EnumC6165b.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f22846a[EnumC6165b.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f22846a[EnumC6165b.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$b */
    /* loaded from: classes.dex */
    public class C6142b extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f22847a;

        C6142b(boolean z) {
            SmartRefreshLayout.this = r1;
            this.f22847a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.f22847a);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$c */
    /* loaded from: classes.dex */
    public class C6143c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f22849a;

        C6143c(boolean z) {
            SmartRefreshLayout.this = r1;
            this.f22849a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.f22774J0 = System.currentTimeMillis();
                SmartRefreshLayout.this.mo22347F(EnumC6165b.Refreshing);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                AbstractC6176g abstractC6176g = smartRefreshLayout.f22809h0;
                if (abstractC6176g != null) {
                    if (this.f22849a) {
                        abstractC6176g.mo20900g(smartRefreshLayout);
                    }
                } else if (smartRefreshLayout.f22813j0 == null) {
                    smartRefreshLayout.mo22394x(3000);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                AbstractC6158a abstractC6158a = smartRefreshLayout2.f22760B0;
                if (abstractC6158a != null) {
                    float f = smartRefreshLayout2.f22839w0;
                    if (f < 10.0f) {
                        f *= smartRefreshLayout2.f22827q0;
                    }
                    abstractC6158a.mo12540o(smartRefreshLayout2, smartRefreshLayout2.f22827q0, (int) f);
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                AbstractC6175f abstractC6175f = smartRefreshLayout3.f22813j0;
                if (abstractC6175f == null || !(smartRefreshLayout3.f22760B0 instanceof AbstractC6161d)) {
                    return;
                }
                if (this.f22849a) {
                    abstractC6175f.mo20900g(smartRefreshLayout3);
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                float f2 = smartRefreshLayout4.f22839w0;
                if (f2 < 10.0f) {
                    f2 *= smartRefreshLayout4.f22827q0;
                }
                smartRefreshLayout4.f22813j0.mo22436c((AbstractC6161d) smartRefreshLayout4.f22760B0, smartRefreshLayout4.f22827q0, (int) f2);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$d */
    /* loaded from: classes.dex */
    public class C6144d extends AnimatorListenerAdapter {
        C6144d() {
            SmartRefreshLayout.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            EnumC6165b enumC6165b;
            EnumC6165b enumC6165b2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f22794T0 = null;
                if (smartRefreshLayout.f22804f == 0 && (enumC6165b = smartRefreshLayout.f22770H0) != (enumC6165b2 = EnumC6165b.None) && !enumC6165b.isOpening && !enumC6165b.isDragging) {
                    smartRefreshLayout.mo22347F(enumC6165b2);
                    return;
                }
                EnumC6165b enumC6165b3 = smartRefreshLayout.f22770H0;
                if (enumC6165b3 == smartRefreshLayout.f22772I0) {
                    return;
                }
                smartRefreshLayout.setViceState(enumC6165b3);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$e */
    /* loaded from: classes.dex */
    public class C6145e implements ValueAnimator.AnimatorUpdateListener {
        C6145e() {
            SmartRefreshLayout.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout.this.f22768G0.mo22415d(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$f */
    /* loaded from: classes.dex */
    public class RunnableC6146f implements Runnable {
        RunnableC6146f() {
            SmartRefreshLayout.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            AbstractC6174e abstractC6174e = smartRefreshLayout.f22811i0;
            if (abstractC6174e != null) {
                abstractC6174e.mo20881p(smartRefreshLayout);
            } else if (smartRefreshLayout.f22813j0 == null) {
                smartRefreshLayout.mo22384s(GSYVideoView.CHANGE_DELAY_TIME);
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            AbstractC6175f abstractC6175f = smartRefreshLayout2.f22813j0;
            if (abstractC6175f != null) {
                abstractC6175f.mo20881p(smartRefreshLayout2);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$g */
    /* loaded from: classes.dex */
    public class RunnableC6147g implements Runnable {

        /* renamed from: a */
        int f22854a = 0;

        /* renamed from: b */
        final /* synthetic */ int f22855b;

        /* renamed from: c */
        final /* synthetic */ Boolean f22856c;

        /* renamed from: d */
        final /* synthetic */ boolean f22857d;

        RunnableC6147g(int i, Boolean bool, boolean z) {
            SmartRefreshLayout.this = r1;
            this.f22855b = i;
            this.f22856c = bool;
            this.f22857d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.f22854a;
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
            if (i == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                EnumC6165b enumC6165b = smartRefreshLayout.f22770H0;
                EnumC6165b enumC6165b2 = EnumC6165b.None;
                if (enumC6165b == enumC6165b2 && smartRefreshLayout.f22772I0 == EnumC6165b.Refreshing) {
                    smartRefreshLayout.f22772I0 = enumC6165b2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.f22794T0;
                    if (valueAnimator != null && enumC6165b.isHeader && (enumC6165b.isDragging || enumC6165b == EnumC6165b.RefreshReleased)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.f22794T0.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.f22794T0 = null;
                        if (smartRefreshLayout2.f22768G0.mo22413b(0) == null) {
                            SmartRefreshLayout.this.mo22347F(enumC6165b2);
                        } else {
                            SmartRefreshLayout.this.mo22347F(EnumC6165b.PullDownCanceled);
                        }
                    } else if (enumC6165b == EnumC6165b.Refreshing && smartRefreshLayout.f22760B0 != null && smartRefreshLayout.f22764D0 != null) {
                        this.f22854a = i + 1;
                        smartRefreshLayout.f22766F0.postDelayed(this, this.f22855b);
                        SmartRefreshLayout.this.mo22347F(EnumC6165b.RefreshFinish);
                        if (this.f22856c == Boolean.FALSE) {
                            SmartRefreshLayout.this.mo22353L(false);
                        }
                    }
                }
                if (this.f22856c != Boolean.TRUE) {
                    return;
                }
                SmartRefreshLayout.this.mo22353L(true);
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int mo12534g = smartRefreshLayout3.f22760B0.mo12534g(smartRefreshLayout3, this.f22857d);
            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
            AbstractC6175f abstractC6175f = smartRefreshLayout4.f22813j0;
            if (abstractC6175f != null) {
                AbstractC6158a abstractC6158a = smartRefreshLayout4.f22760B0;
                if (abstractC6158a instanceof AbstractC6161d) {
                    abstractC6175f.mo22438h((AbstractC6161d) abstractC6158a, this.f22857d);
                }
            }
            if (mo12534g >= Integer.MAX_VALUE) {
                return;
            }
            SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
            if (smartRefreshLayout5.f22828r || smartRefreshLayout5.f22819m0) {
                long currentTimeMillis = System.currentTimeMillis();
                SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                if (smartRefreshLayout6.f22828r) {
                    float f = smartRefreshLayout6.f22822o;
                    smartRefreshLayout6.f22818m = f;
                    smartRefreshLayout6.f22808h = 0;
                    smartRefreshLayout6.f22828r = false;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout6.f22820n, (f + smartRefreshLayout6.f22804f) - (smartRefreshLayout6.f22802e * 2), 0));
                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout7.f22820n, smartRefreshLayout7.f22822o + smartRefreshLayout7.f22804f, 0));
                }
                SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                if (smartRefreshLayout8.f22819m0) {
                    smartRefreshLayout8.f22817l0 = 0;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout8.f22820n, smartRefreshLayout8.f22822o, 0));
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    smartRefreshLayout9.f22819m0 = false;
                    smartRefreshLayout9.f22808h = 0;
                }
            }
            SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
            int i2 = smartRefreshLayout10.f22804f;
            if (i2 <= 0) {
                if (i2 < 0) {
                    smartRefreshLayout10.mo22372i(0, mo12534g, smartRefreshLayout10.f22763D, smartRefreshLayout10.f22812j);
                    return;
                }
                smartRefreshLayout10.f22768G0.mo22415d(0, false);
                SmartRefreshLayout.this.f22768G0.mo22417f(EnumC6165b.None);
                return;
            }
            ValueAnimator mo22372i = smartRefreshLayout10.mo22372i(0, mo12534g, smartRefreshLayout10.f22763D, smartRefreshLayout10.f22812j);
            SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
            if (smartRefreshLayout11.f22795U) {
                animatorUpdateListener = smartRefreshLayout11.f22764D0.mo22424g(smartRefreshLayout11.f22804f);
            }
            if (mo22372i == null || animatorUpdateListener == null) {
                return;
            }
            mo22372i.addUpdateListener(animatorUpdateListener);
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h */
    /* loaded from: classes.dex */
    public class RunnableC6148h implements Runnable {

        /* renamed from: a */
        int f22859a = 0;

        /* renamed from: b */
        final /* synthetic */ int f22860b;

        /* renamed from: c */
        final /* synthetic */ boolean f22861c;

        /* renamed from: d */
        final /* synthetic */ boolean f22862d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a */
        /* loaded from: classes.dex */
        public class RunnableC6149a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ int f22864a;

            /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a$a */
            /* loaded from: classes.dex */
            class C6150a extends AnimatorListenerAdapter {
                C6150a() {
                    RunnableC6149a.this = r1;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (animator == null || animator.getDuration() != 0) {
                        RunnableC6148h runnableC6148h = RunnableC6148h.this;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.f22786P0 = false;
                        if (runnableC6148h.f22861c) {
                            smartRefreshLayout.mo22353L(true);
                        }
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.f22770H0 != EnumC6165b.LoadFinish) {
                            return;
                        }
                        smartRefreshLayout2.mo22347F(EnumC6165b.None);
                    }
                }
            }

            RunnableC6149a(int i) {
                RunnableC6148h.this = r1;
                this.f22864a = i;
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x008e  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener;
                ValueAnimator valueAnimator;
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.f22793T || this.f22864a >= 0) {
                    animatorUpdateListener = null;
                } else {
                    animatorUpdateListener = smartRefreshLayout.f22764D0.mo22424g(smartRefreshLayout.f22804f);
                    if (animatorUpdateListener != null) {
                        animatorUpdateListener.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                }
                C6150a c6150a = new C6150a();
                RunnableC6148h runnableC6148h = RunnableC6148h.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i = smartRefreshLayout2.f22804f;
                if (i <= 0) {
                    if (animatorUpdateListener != null || i == 0) {
                        ValueAnimator valueAnimator2 = smartRefreshLayout2.f22794T0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.setDuration(0L);
                            SmartRefreshLayout.this.f22794T0.cancel();
                            SmartRefreshLayout.this.f22794T0 = null;
                        }
                        SmartRefreshLayout.this.f22768G0.mo22415d(0, false);
                        SmartRefreshLayout.this.f22768G0.mo22417f(EnumC6165b.None);
                    } else if (runnableC6148h.f22861c && smartRefreshLayout2.f22781N) {
                        int i2 = smartRefreshLayout2.f22831s0;
                        if (i < (-i2)) {
                            valueAnimator = smartRefreshLayout2.f22768G0.mo22413b(-i2);
                            if (valueAnimator != null) {
                                valueAnimator.addListener(c6150a);
                                return;
                            } else {
                                c6150a.onAnimationEnd(null);
                                return;
                            }
                        }
                        smartRefreshLayout2.mo22347F(EnumC6165b.None);
                    }
                    valueAnimator = null;
                    if (valueAnimator != null) {
                    }
                }
                valueAnimator = smartRefreshLayout2.f22768G0.mo22413b(0);
                if (valueAnimator != null) {
                }
            }
        }

        RunnableC6148h(int i, boolean z, boolean z2) {
            SmartRefreshLayout.this = r1;
            this.f22860b = i;
            this.f22861c = z;
            this.f22862d = z2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x00b0, code lost:
            if (r6.f22764D0.mo22426h() != false) goto L49;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            int i = this.f22859a;
            long j = 0;
            boolean z = true;
            if (i == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                EnumC6165b enumC6165b = smartRefreshLayout.f22770H0;
                EnumC6165b enumC6165b2 = EnumC6165b.None;
                if (enumC6165b == enumC6165b2 && smartRefreshLayout.f22772I0 == EnumC6165b.Loading) {
                    smartRefreshLayout.f22772I0 = enumC6165b2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.f22794T0;
                    if (valueAnimator != null && ((enumC6165b.isDragging || enumC6165b == EnumC6165b.LoadReleased) && enumC6165b.isFooter)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.f22794T0.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.f22794T0 = null;
                        if (smartRefreshLayout2.f22768G0.mo22413b(0) == null) {
                            SmartRefreshLayout.this.mo22347F(enumC6165b2);
                        } else {
                            SmartRefreshLayout.this.mo22347F(EnumC6165b.PullUpCanceled);
                        }
                    } else if (enumC6165b == EnumC6165b.Loading && smartRefreshLayout.f22762C0 != null && smartRefreshLayout.f22764D0 != null) {
                        this.f22859a = i + 1;
                        smartRefreshLayout.f22766F0.postDelayed(this, this.f22860b);
                        SmartRefreshLayout.this.mo22347F(EnumC6165b.LoadFinish);
                        return;
                    }
                }
                if (!this.f22861c) {
                    return;
                }
                SmartRefreshLayout.this.mo22353L(true);
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int mo12534g = smartRefreshLayout3.f22762C0.mo12534g(smartRefreshLayout3, this.f22862d);
            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
            AbstractC6175f abstractC6175f = smartRefreshLayout4.f22813j0;
            if (abstractC6175f != null) {
                AbstractC6158a abstractC6158a = smartRefreshLayout4.f22762C0;
                if (abstractC6158a instanceof AbstractC6160c) {
                    abstractC6175f.mo22439k((AbstractC6160c) abstractC6158a, this.f22862d);
                }
            }
            if (mo12534g >= Integer.MAX_VALUE) {
                return;
            }
            if (this.f22861c) {
                SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                if (smartRefreshLayout5.f22781N) {
                    if (smartRefreshLayout5.f22804f < 0) {
                    }
                }
            }
            z = false;
            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
            int i2 = smartRefreshLayout6.f22804f;
            int max = i2 - (z ? Math.max(i2, -smartRefreshLayout6.f22831s0) : 0);
            SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
            if (smartRefreshLayout7.f22828r || smartRefreshLayout7.f22819m0) {
                long currentTimeMillis = System.currentTimeMillis();
                SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                if (smartRefreshLayout8.f22828r) {
                    float f = smartRefreshLayout8.f22822o;
                    smartRefreshLayout8.f22818m = f;
                    smartRefreshLayout8.f22808h = smartRefreshLayout8.f22804f - max;
                    smartRefreshLayout8.f22828r = false;
                    float f2 = smartRefreshLayout8.f22779M ? max : 0;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout8.f22820n, f + f2 + (smartRefreshLayout8.f22802e * 2), 0));
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout9.f22820n, smartRefreshLayout9.f22822o + f2, 0));
                }
                SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                if (smartRefreshLayout10.f22819m0) {
                    smartRefreshLayout10.f22817l0 = 0;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout10.f22820n, smartRefreshLayout10.f22822o, 0));
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    smartRefreshLayout11.f22819m0 = false;
                    smartRefreshLayout11.f22808h = 0;
                }
            }
            Handler handler = SmartRefreshLayout.this.f22766F0;
            RunnableC6149a runnableC6149a = new RunnableC6149a(max);
            if (SmartRefreshLayout.this.f22804f < 0) {
                j = mo12534g;
            }
            handler.postDelayed(runnableC6149a, j);
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$i */
    /* loaded from: classes.dex */
    public class RunnableC6151i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ float f22867a;

        /* renamed from: b */
        final /* synthetic */ int f22868b;

        /* renamed from: c */
        final /* synthetic */ boolean f22869c;

        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$i$a */
        /* loaded from: classes.dex */
        class C6152a implements ValueAnimator.AnimatorUpdateListener {
            C6152a() {
                RunnableC6151i.this = r1;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.f22794T0 == null || smartRefreshLayout.f22760B0 == null) {
                    return;
                }
                smartRefreshLayout.f22768G0.mo22415d(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
            }
        }

        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$i$b */
        /* loaded from: classes.dex */
        class C6153b extends AnimatorListenerAdapter {
            C6153b() {
                RunnableC6151i.this = r1;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f22794T0 = null;
                    if (smartRefreshLayout.f22760B0 == null) {
                        smartRefreshLayout.f22768G0.mo22417f(EnumC6165b.None);
                        return;
                    }
                    EnumC6165b enumC6165b = smartRefreshLayout.f22770H0;
                    EnumC6165b enumC6165b2 = EnumC6165b.ReleaseToRefresh;
                    if (enumC6165b != enumC6165b2) {
                        smartRefreshLayout.f22768G0.mo22417f(enumC6165b2);
                    }
                    RunnableC6151i runnableC6151i = RunnableC6151i.this;
                    SmartRefreshLayout.this.setStateRefreshing(!runnableC6151i.f22869c);
                }
            }
        }

        RunnableC6151i(float f, int i, boolean z) {
            SmartRefreshLayout.this = r1;
            this.f22867a = f;
            this.f22868b = i;
            this.f22869c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f22772I0 != EnumC6165b.Refreshing) {
                return;
            }
            ValueAnimator valueAnimator = smartRefreshLayout.f22794T0;
            if (valueAnimator != null) {
                valueAnimator.setDuration(0L);
                SmartRefreshLayout.this.f22794T0.cancel();
                SmartRefreshLayout.this.f22794T0 = null;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            smartRefreshLayout2.f22820n = smartRefreshLayout2.getMeasuredWidth() / 2.0f;
            SmartRefreshLayout.this.f22768G0.mo22417f(EnumC6165b.PullDownToRefresh);
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int i = smartRefreshLayout3.f22827q0;
            float f = i == 0 ? smartRefreshLayout3.f22843y0 : i;
            float f2 = this.f22867a;
            if (f2 < 10.0f) {
                f2 *= f;
            }
            smartRefreshLayout3.f22794T0 = ValueAnimator.ofInt(smartRefreshLayout3.f22804f, (int) f2);
            SmartRefreshLayout.this.f22794T0.setDuration(this.f22868b);
            SmartRefreshLayout.this.f22794T0.setInterpolator(new animationInterpolatorC6182b(animationInterpolatorC6182b.f22959a));
            SmartRefreshLayout.this.f22794T0.addUpdateListener(new C6152a());
            SmartRefreshLayout.this.f22794T0.addListener(new C6153b());
            SmartRefreshLayout.this.f22794T0.start();
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$j */
    /* loaded from: classes.dex */
    public class RunnableC6154j implements Runnable {

        /* renamed from: c */
        int f22875c;

        /* renamed from: f */
        float f22878f;

        /* renamed from: a */
        int f22873a = 0;

        /* renamed from: b */
        int f22874b = 10;

        /* renamed from: e */
        float f22877e = 0.0f;

        /* renamed from: d */
        long f22876d = AnimationUtils.currentAnimationTimeMillis();

        RunnableC6154j(float f, int i) {
            SmartRefreshLayout.this = r4;
            this.f22878f = f;
            this.f22875c = i;
            r4.f22766F0.postDelayed(this, this.f22874b);
            r4.f22768G0.mo22417f(f > 0.0f ? EnumC6165b.PullDownToRefresh : EnumC6165b.PullUpToLoad);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x00af  */
        /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            double d;
            double d2;
            int i;
            AbstractC6162e abstractC6162e;
            EnumC6165b enumC6165b;
            SmartRefreshLayout smartRefreshLayout;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            if (smartRefreshLayout2.f22792S0 != this || smartRefreshLayout2.f22770H0.isFinishing) {
                return;
            }
            if (Math.abs(smartRefreshLayout2.f22804f) < Math.abs(this.f22875c)) {
                d = this.f22878f;
                d2 = 0.949999988079071d;
            } else if (this.f22875c != 0) {
                d = this.f22878f;
                d2 = 0.44999998807907104d;
            } else {
                d = this.f22878f;
                d2 = 0.8500000238418579d;
            }
            this.f22873a = this.f22873a + 1;
            this.f22878f = (float) (d * Math.pow(d2, i * 2));
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f = this.f22878f * ((((float) (currentAnimationTimeMillis - this.f22876d)) * 1.0f) / 1000.0f);
            if (Math.abs(f) >= 1.0f) {
                this.f22876d = currentAnimationTimeMillis;
                float f2 = this.f22877e + f;
                this.f22877e = f2;
                SmartRefreshLayout.this.mo22346E(f2);
                SmartRefreshLayout.this.f22766F0.postDelayed(this, this.f22874b);
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            EnumC6165b enumC6165b2 = smartRefreshLayout3.f22772I0;
            boolean z = enumC6165b2.isDragging;
            if (!z || !enumC6165b2.isHeader) {
                if (z && enumC6165b2.isFooter) {
                    abstractC6162e = smartRefreshLayout3.f22768G0;
                    enumC6165b = EnumC6165b.PullUpCanceled;
                }
                smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f22792S0 = null;
                if (Math.abs(smartRefreshLayout.f22804f) >= Math.abs(this.f22875c)) {
                    return;
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                smartRefreshLayout4.mo22372i(this.f22875c, 0, smartRefreshLayout4.f22763D, Math.min(Math.max((int) animationInterpolatorC6182b.m26909i(Math.abs(SmartRefreshLayout.this.f22804f - this.f22875c)), 30), 100) * 10);
                return;
            }
            abstractC6162e = smartRefreshLayout3.f22768G0;
            enumC6165b = EnumC6165b.PullDownCanceled;
            abstractC6162e.mo22417f(enumC6165b);
            smartRefreshLayout = SmartRefreshLayout.this;
            smartRefreshLayout.f22792S0 = null;
            if (Math.abs(smartRefreshLayout.f22804f) >= Math.abs(this.f22875c)) {
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$k */
    /* loaded from: classes.dex */
    public class RunnableC6155k implements Runnable {

        /* renamed from: a */
        int f22880a;

        /* renamed from: d */
        float f22883d;

        /* renamed from: b */
        int f22881b = 0;

        /* renamed from: c */
        int f22882c = 10;

        /* renamed from: e */
        float f22884e = 0.98f;

        /* renamed from: f */
        long f22885f = 0;

        /* renamed from: g */
        long f22886g = AnimationUtils.currentAnimationTimeMillis();

        RunnableC6155k(float f) {
            SmartRefreshLayout.this = r3;
            this.f22883d = f;
            this.f22880a = r3.f22804f;
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x0057, code lost:
            if (r0.f22804f > r0.f22827q0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0049, code lost:
            if (r0.f22804f >= (-r0.f22831s0)) goto L45;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Runnable mo22410a() {
            EnumC6165b enumC6165b;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            EnumC6165b enumC6165b2 = smartRefreshLayout.f22770H0;
            if (enumC6165b2.isFinishing) {
                return null;
            }
            if (smartRefreshLayout.f22804f != 0) {
                if (enumC6165b2.isOpening || (smartRefreshLayout.f22800c0 && smartRefreshLayout.f22781N && smartRefreshLayout.f22801d0 && smartRefreshLayout.mo22344C(smartRefreshLayout.f22771I))) {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.f22770H0 == EnumC6165b.Loading || (smartRefreshLayout2.f22800c0 && smartRefreshLayout2.f22781N && smartRefreshLayout2.f22801d0 && smartRefreshLayout2.mo22344C(smartRefreshLayout2.f22771I))) {
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    }
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (smartRefreshLayout4.f22770H0 == EnumC6165b.Refreshing) {
                    }
                }
                int i = 0;
                int i2 = SmartRefreshLayout.this.f22804f;
                float f = this.f22883d;
                int i3 = i2;
                while (true) {
                    if (i2 * i3 <= 0) {
                        break;
                    }
                    i++;
                    f = (float) (f * Math.pow(this.f22884e, (this.f22882c * i) / 10.0f));
                    float f2 = ((this.f22882c * 1.0f) / 1000.0f) * f;
                    if (Math.abs(f2) < 1.0f) {
                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                        EnumC6165b enumC6165b3 = smartRefreshLayout5.f22770H0;
                        if (!enumC6165b3.isOpening || ((enumC6165b3 == (enumC6165b = EnumC6165b.Refreshing) && i3 > smartRefreshLayout5.f22827q0) || (enumC6165b3 != enumC6165b && i3 < (-smartRefreshLayout5.f22831s0)))) {
                            return null;
                        }
                    } else {
                        i3 = (int) (i3 + f2);
                    }
                }
            }
            this.f22885f = AnimationUtils.currentAnimationTimeMillis();
            SmartRefreshLayout.this.f22766F0.postDelayed(this, this.f22882c);
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f22792S0 != this || smartRefreshLayout.f22770H0.isFinishing) {
                return;
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float pow = (float) (this.f22883d * Math.pow(this.f22884e, ((float) (currentAnimationTimeMillis - this.f22885f)) / (1000.0f / this.f22882c)));
            this.f22883d = pow;
            float f = pow * ((((float) (currentAnimationTimeMillis - this.f22886g)) * 1.0f) / 1000.0f);
            if (Math.abs(f) <= 1.0f) {
                SmartRefreshLayout.this.f22792S0 = null;
                return;
            }
            this.f22886g = currentAnimationTimeMillis;
            int i = (int) (this.f22880a + f);
            this.f22880a = i;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            if (smartRefreshLayout2.f22804f * i > 0) {
                smartRefreshLayout2.f22768G0.mo22415d(i, true);
                SmartRefreshLayout.this.f22766F0.postDelayed(this, this.f22882c);
                return;
            }
            smartRefreshLayout2.f22792S0 = null;
            smartRefreshLayout2.f22768G0.mo22415d(0, true);
            animationInterpolatorC6182b.m26904d(SmartRefreshLayout.this.f22764D0.mo22427j(), (int) (-this.f22883d));
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            if (!smartRefreshLayout3.f22786P0 || f <= 0.0f) {
                return;
            }
            smartRefreshLayout3.f22786P0 = false;
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$l */
    /* loaded from: classes.dex */
    public static class C6156l extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f22888a;

        /* renamed from: b */
        public C6166c f22889b;

        public C6156l(int i, int i2) {
            super(i, i2);
            this.f22888a = 0;
            this.f22889b = null;
        }

        public C6156l(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f22888a = 0;
            this.f22889b = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6169c.f22929M);
            this.f22888a = obtainStyledAttributes.getColor(C6169c.f22930N, this.f22888a);
            int i = C6169c.f22931O;
            if (obtainStyledAttributes.hasValue(i)) {
                this.f22889b = C6166c.f22911f[obtainStyledAttributes.getInt(i, C6166c.f22906a.f22912g)];
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$m */
    /* loaded from: classes.dex */
    public class C6157m implements AbstractC6162e {
        public C6157m() {
            SmartRefreshLayout.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6162e
        /* renamed from: a */
        public AbstractC6162e mo22412a() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f22770H0 == EnumC6165b.TwoLevel) {
                smartRefreshLayout.f22768G0.mo22417f(EnumC6165b.TwoLevelFinish);
                if (SmartRefreshLayout.this.f22804f == 0) {
                    mo22415d(0, false);
                    SmartRefreshLayout.this.mo22347F(EnumC6165b.None);
                } else {
                    mo22413b(0).setDuration(SmartRefreshLayout.this.f22810i);
                }
            }
            return this;
        }

        @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6162e
        /* renamed from: b */
        public ValueAnimator mo22413b(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.mo22372i(i, 0, smartRefreshLayout.f22763D, smartRefreshLayout.f22812j);
        }

        @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6162e
        /* renamed from: c */
        public AbstractC6163f mo22414c() {
            return SmartRefreshLayout.this;
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
        @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6162e
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public AbstractC6162e mo22415d(int i, boolean z) {
            int i2;
            int i3;
            AbstractC6175f abstractC6175f;
            AbstractC6175f abstractC6175f2;
            int i4;
            boolean z2;
            AbstractC6158a abstractC6158a;
            AbstractC6158a abstractC6158a2;
            AbstractC6162e abstractC6162e;
            EnumC6165b enumC6165b;
            AbstractC6158a abstractC6158a3;
            AbstractC6158a abstractC6158a4;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f22804f != i || (((abstractC6158a3 = smartRefreshLayout.f22760B0) != null && abstractC6158a3.mo12533e()) || ((abstractC6158a4 = SmartRefreshLayout.this.f22762C0) != null && abstractC6158a4.mo12533e()))) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i5 = smartRefreshLayout2.f22804f;
                smartRefreshLayout2.f22804f = i;
                if (z) {
                    EnumC6165b enumC6165b2 = smartRefreshLayout2.f22772I0;
                    if (enumC6165b2.isDragging || enumC6165b2.isOpening) {
                        float f = i;
                        float f2 = smartRefreshLayout2.f22843y0;
                        if (f2 < 10.0f) {
                            f2 *= smartRefreshLayout2.f22827q0;
                        }
                        if (f <= f2) {
                            float f3 = -i;
                            float f4 = smartRefreshLayout2.f22845z0;
                            if (f4 < 10.0f) {
                                f4 *= smartRefreshLayout2.f22831s0;
                            }
                            if (f3 > f4 && !smartRefreshLayout2.f22800c0) {
                                abstractC6162e = smartRefreshLayout2.f22768G0;
                                enumC6165b = EnumC6165b.ReleaseToLoad;
                            } else if (i < 0 && !smartRefreshLayout2.f22800c0) {
                                abstractC6162e = smartRefreshLayout2.f22768G0;
                                enumC6165b = EnumC6165b.PullUpToLoad;
                            } else if (i > 0) {
                                abstractC6162e = smartRefreshLayout2.f22768G0;
                                enumC6165b = EnumC6165b.PullDownToRefresh;
                            }
                            abstractC6162e.mo22417f(enumC6165b);
                        } else if (smartRefreshLayout2.f22770H0 != EnumC6165b.ReleaseToTwoLevel) {
                            abstractC6162e = smartRefreshLayout2.f22768G0;
                            enumC6165b = EnumC6165b.ReleaseToRefresh;
                            abstractC6162e.mo22417f(enumC6165b);
                        }
                    }
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                if (smartRefreshLayout3.f22764D0 != null) {
                    if (i >= 0) {
                        if (smartRefreshLayout3.mo22345D(smartRefreshLayout3.f22777L, smartRefreshLayout3.f22760B0)) {
                            i4 = i;
                        } else if (i5 < 0) {
                            i4 = 0;
                        }
                        z2 = true;
                        if (i <= 0) {
                            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                            if (smartRefreshLayout4.mo22345D(smartRefreshLayout4.f22779M, smartRefreshLayout4.f22762C0)) {
                                i4 = i;
                            } else if (i5 > 0) {
                                i4 = 0;
                            }
                            z2 = true;
                        }
                        if (z2) {
                            SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                            smartRefreshLayout5.f22764D0.mo22422e(i4, smartRefreshLayout5.f22838w, smartRefreshLayout5.f22840x);
                            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                            if (smartRefreshLayout6.f22800c0 && smartRefreshLayout6.f22801d0 && smartRefreshLayout6.f22781N) {
                                AbstractC6158a abstractC6158a5 = smartRefreshLayout6.f22762C0;
                                if ((abstractC6158a5 instanceof AbstractC6160c) && abstractC6158a5.getSpinnerStyle() == C6166c.f22906a) {
                                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                                    if (smartRefreshLayout7.mo22344C(smartRefreshLayout7.f22771I)) {
                                        SmartRefreshLayout.this.f22762C0.getView().setTranslationY(Math.max(0, i4));
                                    }
                                }
                            }
                            SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                            boolean z3 = (smartRefreshLayout8.f22773J && (abstractC6158a2 = smartRefreshLayout8.f22760B0) != null && abstractC6158a2.getSpinnerStyle() == C6166c.f22908c) || SmartRefreshLayout.this.f22776K0 != 0;
                            SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                            boolean z4 = (smartRefreshLayout9.f22775K && (abstractC6158a = smartRefreshLayout9.f22762C0) != null && abstractC6158a.getSpinnerStyle() == C6166c.f22908c) || SmartRefreshLayout.this.f22778L0 != 0;
                            if ((z3 && (i4 >= 0 || i5 > 0)) || (z4 && (i4 <= 0 || i5 < 0))) {
                                smartRefreshLayout2.invalidate();
                            }
                        }
                    }
                    i4 = 0;
                    z2 = false;
                    if (i <= 0) {
                    }
                    if (z2) {
                    }
                }
                if ((i >= 0 || i5 > 0) && SmartRefreshLayout.this.f22760B0 != null) {
                    int max = Math.max(i, 0);
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    int i6 = smartRefreshLayout10.f22827q0;
                    float f5 = smartRefreshLayout10.f22839w0;
                    if (f5 < 10.0f) {
                        f5 *= i6;
                    }
                    int i7 = (int) f5;
                    float f6 = max * 1.0f;
                    float f7 = smartRefreshLayout10.f22843y0;
                    if (f7 < 10.0f) {
                        f7 *= i6;
                    }
                    float f8 = f6 / f7;
                    if (smartRefreshLayout10.mo22344C(smartRefreshLayout10.f22769H) || (SmartRefreshLayout.this.f22770H0 == EnumC6165b.RefreshFinish && !z)) {
                        SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                        if (i5 != smartRefreshLayout11.f22804f) {
                            if (smartRefreshLayout11.f22760B0.getSpinnerStyle() == C6166c.f22906a) {
                                SmartRefreshLayout.this.f22760B0.getView().setTranslationY(SmartRefreshLayout.this.f22804f);
                                SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                                if (smartRefreshLayout12.f22776K0 != 0 && smartRefreshLayout12.f22765E0 != null && !smartRefreshLayout12.mo22345D(smartRefreshLayout12.f22777L, smartRefreshLayout12.f22760B0)) {
                                    smartRefreshLayout2.invalidate();
                                }
                            } else if (SmartRefreshLayout.this.f22760B0.getSpinnerStyle().f22914i) {
                                View view = SmartRefreshLayout.this.f22760B0.getView();
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : SmartRefreshLayout.f22756d;
                                view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((SmartRefreshLayout.this.f22804f - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                                int i8 = marginLayoutParams.leftMargin;
                                int i9 = marginLayoutParams.topMargin + SmartRefreshLayout.this.f22835u0;
                                view.layout(i8, i9, view.getMeasuredWidth() + i8, view.getMeasuredHeight() + i9);
                            }
                            i2 = i7;
                            i3 = i6;
                            SmartRefreshLayout.this.f22760B0.mo12537i(z, f8, max, i6, i2);
                        } else {
                            i2 = i7;
                            i3 = i6;
                        }
                        if (z && SmartRefreshLayout.this.f22760B0.mo12533e()) {
                            int i10 = (int) SmartRefreshLayout.this.f22820n;
                            int width = smartRefreshLayout2.getWidth();
                            SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                            smartRefreshLayout13.f22760B0.mo12532d(smartRefreshLayout13.f22820n / (width == 0 ? 1 : width), i10, width);
                        }
                    } else {
                        i2 = i7;
                        i3 = i6;
                    }
                    SmartRefreshLayout smartRefreshLayout14 = SmartRefreshLayout.this;
                    if (i5 != smartRefreshLayout14.f22804f && (abstractC6175f = smartRefreshLayout14.f22813j0) != null) {
                        AbstractC6158a abstractC6158a6 = smartRefreshLayout14.f22760B0;
                        if (abstractC6158a6 instanceof AbstractC6161d) {
                            abstractC6175f.mo22437f((AbstractC6161d) abstractC6158a6, z, f8, max, i3, i2);
                        }
                    }
                }
                if ((i <= 0 || i5 < 0) && SmartRefreshLayout.this.f22762C0 != null) {
                    int i11 = -Math.min(i, 0);
                    SmartRefreshLayout smartRefreshLayout15 = SmartRefreshLayout.this;
                    int i12 = smartRefreshLayout15.f22831s0;
                    float f9 = smartRefreshLayout15.f22841x0;
                    if (f9 < 10.0f) {
                        f9 *= i12;
                    }
                    int i13 = (int) f9;
                    float f10 = i11 * 1.0f;
                    float f11 = smartRefreshLayout15.f22845z0;
                    if (f11 < 10.0f) {
                        f11 *= i12;
                    }
                    float f12 = f10 / f11;
                    if (smartRefreshLayout15.mo22344C(smartRefreshLayout15.f22771I) || (SmartRefreshLayout.this.f22770H0 == EnumC6165b.LoadFinish && !z)) {
                        SmartRefreshLayout smartRefreshLayout16 = SmartRefreshLayout.this;
                        if (i5 != smartRefreshLayout16.f22804f) {
                            if (smartRefreshLayout16.f22762C0.getSpinnerStyle() == C6166c.f22906a) {
                                SmartRefreshLayout.this.f22762C0.getView().setTranslationY(SmartRefreshLayout.this.f22804f);
                                SmartRefreshLayout smartRefreshLayout17 = SmartRefreshLayout.this;
                                if (smartRefreshLayout17.f22778L0 != 0 && smartRefreshLayout17.f22765E0 != null && !smartRefreshLayout17.mo22345D(smartRefreshLayout17.f22779M, smartRefreshLayout17.f22762C0)) {
                                    smartRefreshLayout2.invalidate();
                                }
                            } else if (SmartRefreshLayout.this.f22762C0.getSpinnerStyle().f22914i) {
                                View view2 = SmartRefreshLayout.this.f22762C0.getView();
                                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : SmartRefreshLayout.f22756d;
                                view2.measure(View.MeasureSpec.makeMeasureSpec(view2.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(((-SmartRefreshLayout.this.f22804f) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0), 1073741824));
                                int i14 = marginLayoutParams2.leftMargin;
                                int measuredHeight = (marginLayoutParams2.topMargin + smartRefreshLayout2.getMeasuredHeight()) - SmartRefreshLayout.this.f22837v0;
                                view2.layout(i14, measuredHeight - view2.getMeasuredHeight(), view2.getMeasuredWidth() + i14, measuredHeight);
                            }
                            SmartRefreshLayout.this.f22762C0.mo12537i(z, f12, i11, i12, i13);
                        }
                        if (z && SmartRefreshLayout.this.f22762C0.mo12533e()) {
                            int i15 = (int) SmartRefreshLayout.this.f22820n;
                            int width2 = smartRefreshLayout2.getWidth();
                            SmartRefreshLayout smartRefreshLayout18 = SmartRefreshLayout.this;
                            smartRefreshLayout18.f22762C0.mo12532d(smartRefreshLayout18.f22820n / (width2 == 0 ? 1 : width2), i15, width2);
                        }
                    }
                    SmartRefreshLayout smartRefreshLayout19 = SmartRefreshLayout.this;
                    if (i5 != smartRefreshLayout19.f22804f && (abstractC6175f2 = smartRefreshLayout19.f22813j0) != null) {
                        AbstractC6158a abstractC6158a7 = smartRefreshLayout19.f22762C0;
                        if (abstractC6158a7 instanceof AbstractC6160c) {
                            abstractC6175f2.mo22441m((AbstractC6160c) abstractC6158a7, z, f12, i11, i12, i13);
                        }
                    }
                }
                return this;
            }
            return this;
        }

        @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6162e
        /* renamed from: e */
        public AbstractC6162e mo22416e(AbstractC6158a abstractC6158a, int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f22765E0 == null && i != 0) {
                smartRefreshLayout.f22765E0 = new Paint();
            }
            if (abstractC6158a.equals(SmartRefreshLayout.this.f22760B0)) {
                SmartRefreshLayout.this.f22776K0 = i;
            } else if (abstractC6158a.equals(SmartRefreshLayout.this.f22762C0)) {
                SmartRefreshLayout.this.f22778L0 = i;
            }
            return this;
        }

        @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6162e
        /* renamed from: f */
        public AbstractC6162e mo22417f(EnumC6165b enumC6165b) {
            SmartRefreshLayout smartRefreshLayout;
            EnumC6165b enumC6165b2;
            SmartRefreshLayout smartRefreshLayout2;
            EnumC6165b enumC6165b3;
            SmartRefreshLayout smartRefreshLayout3;
            EnumC6165b enumC6165b4;
            switch (C6141a.f22846a[enumC6165b.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    EnumC6165b enumC6165b5 = smartRefreshLayout4.f22770H0;
                    EnumC6165b enumC6165b6 = EnumC6165b.None;
                    if (enumC6165b5 != enumC6165b6 && smartRefreshLayout4.f22804f == 0) {
                        smartRefreshLayout4.mo22347F(enumC6165b6);
                        return null;
                    } else if (smartRefreshLayout4.f22804f == 0) {
                        return null;
                    } else {
                        mo22413b(0);
                        return null;
                    }
                case 2:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (smartRefreshLayout5.f22770H0.isOpening || !smartRefreshLayout5.mo22344C(smartRefreshLayout5.f22769H)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6165b2 = EnumC6165b.PullDownToRefresh;
                        smartRefreshLayout.setViceState(enumC6165b2);
                        return null;
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    enumC6165b3 = EnumC6165b.PullDownToRefresh;
                    smartRefreshLayout2.mo22347F(enumC6165b3);
                    return null;
                case 3:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.mo22344C(smartRefreshLayout6.f22771I)) {
                        smartRefreshLayout2 = SmartRefreshLayout.this;
                        EnumC6165b enumC6165b7 = smartRefreshLayout2.f22770H0;
                        if (!enumC6165b7.isOpening && !enumC6165b7.isFinishing && (!smartRefreshLayout2.f22800c0 || !smartRefreshLayout2.f22781N || !smartRefreshLayout2.f22801d0)) {
                            enumC6165b3 = EnumC6165b.PullUpToLoad;
                            smartRefreshLayout2.mo22347F(enumC6165b3);
                            return null;
                        }
                    }
                    smartRefreshLayout = SmartRefreshLayout.this;
                    enumC6165b2 = EnumC6165b.PullUpToLoad;
                    smartRefreshLayout.setViceState(enumC6165b2);
                    return null;
                case 4:
                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                    if (smartRefreshLayout7.f22770H0.isOpening || !smartRefreshLayout7.mo22344C(smartRefreshLayout7.f22769H)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6165b2 = EnumC6165b.PullDownCanceled;
                        smartRefreshLayout.setViceState(enumC6165b2);
                        return null;
                    }
                    smartRefreshLayout3 = SmartRefreshLayout.this;
                    enumC6165b4 = EnumC6165b.PullDownCanceled;
                    smartRefreshLayout3.mo22347F(enumC6165b4);
                    mo22417f(EnumC6165b.None);
                    return null;
                case 5:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.mo22344C(smartRefreshLayout8.f22771I)) {
                        smartRefreshLayout3 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout3.f22770H0.isOpening && (!smartRefreshLayout3.f22800c0 || !smartRefreshLayout3.f22781N || !smartRefreshLayout3.f22801d0)) {
                            enumC6165b4 = EnumC6165b.PullUpCanceled;
                            smartRefreshLayout3.mo22347F(enumC6165b4);
                            mo22417f(EnumC6165b.None);
                            return null;
                        }
                    }
                    smartRefreshLayout = SmartRefreshLayout.this;
                    enumC6165b2 = EnumC6165b.PullUpCanceled;
                    smartRefreshLayout.setViceState(enumC6165b2);
                    return null;
                case 6:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.f22770H0.isOpening || !smartRefreshLayout9.mo22344C(smartRefreshLayout9.f22769H)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6165b2 = EnumC6165b.ReleaseToRefresh;
                        smartRefreshLayout.setViceState(enumC6165b2);
                        return null;
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    enumC6165b3 = EnumC6165b.ReleaseToRefresh;
                    smartRefreshLayout2.mo22347F(enumC6165b3);
                    return null;
                case 7:
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    if (smartRefreshLayout10.mo22344C(smartRefreshLayout10.f22771I)) {
                        smartRefreshLayout2 = SmartRefreshLayout.this;
                        EnumC6165b enumC6165b8 = smartRefreshLayout2.f22770H0;
                        if (!enumC6165b8.isOpening && !enumC6165b8.isFinishing && (!smartRefreshLayout2.f22800c0 || !smartRefreshLayout2.f22781N || !smartRefreshLayout2.f22801d0)) {
                            enumC6165b3 = EnumC6165b.ReleaseToLoad;
                            smartRefreshLayout2.mo22347F(enumC6165b3);
                            return null;
                        }
                    }
                    smartRefreshLayout = SmartRefreshLayout.this;
                    enumC6165b2 = EnumC6165b.ReleaseToLoad;
                    smartRefreshLayout.setViceState(enumC6165b2);
                    return null;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (smartRefreshLayout11.f22770H0.isOpening || !smartRefreshLayout11.mo22344C(smartRefreshLayout11.f22769H)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6165b2 = EnumC6165b.ReleaseToTwoLevel;
                        smartRefreshLayout.setViceState(enumC6165b2);
                        return null;
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    enumC6165b3 = EnumC6165b.ReleaseToTwoLevel;
                    smartRefreshLayout2.mo22347F(enumC6165b3);
                    return null;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (smartRefreshLayout12.f22770H0.isOpening || !smartRefreshLayout12.mo22344C(smartRefreshLayout12.f22769H)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6165b2 = EnumC6165b.RefreshReleased;
                        smartRefreshLayout.setViceState(enumC6165b2);
                        return null;
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    enumC6165b3 = EnumC6165b.RefreshReleased;
                    smartRefreshLayout2.mo22347F(enumC6165b3);
                    return null;
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (smartRefreshLayout13.f22770H0.isOpening || !smartRefreshLayout13.mo22344C(smartRefreshLayout13.f22771I)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6165b2 = EnumC6165b.LoadReleased;
                        smartRefreshLayout.setViceState(enumC6165b2);
                        return null;
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    enumC6165b3 = EnumC6165b.LoadReleased;
                    smartRefreshLayout2.mo22347F(enumC6165b3);
                    return null;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    return null;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    return null;
                default:
                    SmartRefreshLayout.this.mo22347F(enumC6165b);
                    return null;
            }
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22810i = IjkMediaCodecInfo.RANK_SECURE;
        this.f22812j = IjkMediaCodecInfo.RANK_SECURE;
        this.f22824p = 0.5f;
        this.f22826q = 'n';
        this.f22834u = -1;
        this.f22836v = -1;
        this.f22838w = -1;
        this.f22840x = -1;
        this.f22769H = true;
        this.f22771I = false;
        this.f22773J = true;
        this.f22775K = true;
        this.f22777L = true;
        this.f22779M = true;
        this.f22781N = false;
        this.f22783O = true;
        this.f22785P = true;
        this.f22787Q = false;
        this.f22789R = true;
        this.f22791S = false;
        this.f22793T = true;
        this.f22795U = true;
        this.f22796V = true;
        this.f22797W = true;
        this.f22798a0 = false;
        this.f22799b0 = false;
        this.f22800c0 = false;
        this.f22801d0 = false;
        this.f22803e0 = false;
        this.f22805f0 = false;
        this.f22807g0 = false;
        this.f22821n0 = new int[2];
        this.f22823o0 = new C1121l(this);
        this.f22825p0 = new C1125p(this);
        C6164a c6164a = C6164a.f22891a;
        this.f22829r0 = c6164a;
        this.f22833t0 = c6164a;
        this.f22839w0 = 2.5f;
        this.f22841x0 = 2.5f;
        this.f22843y0 = 1.0f;
        this.f22845z0 = 1.0f;
        this.f22758A0 = 0.16666667f;
        this.f22768G0 = new C6157m();
        EnumC6165b enumC6165b = EnumC6165b.None;
        this.f22770H0 = enumC6165b;
        this.f22772I0 = enumC6165b;
        this.f22774J0 = 0L;
        this.f22776K0 = 0;
        this.f22778L0 = 0;
        this.f22786P0 = false;
        this.f22788Q0 = false;
        this.f22790R0 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f22766F0 = new Handler(Looper.getMainLooper());
        this.f22759B = new Scroller(context);
        this.f22761C = VelocityTracker.obtain();
        this.f22814k = context.getResources().getDisplayMetrics().heightPixels;
        this.f22763D = new animationInterpolatorC6182b(animationInterpolatorC6182b.f22959a);
        this.f22802e = viewConfiguration.getScaledTouchSlop();
        this.f22842y = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f22844z = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f22831s0 = animationInterpolatorC6182b.m26903c(60.0f);
        this.f22827q0 = animationInterpolatorC6182b.m26903c(100.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6169c.f22932a);
        if (!obtainStyledAttributes.hasValue(C6169c.f22934c)) {
            super.setClipToPadding(false);
        }
        if (!obtainStyledAttributes.hasValue(C6169c.f22933b)) {
            super.setClipChildren(false);
        }
        AbstractC6173d abstractC6173d = f22755c;
        if (abstractC6173d != null) {
            abstractC6173d.mo22435a(context, this);
        }
        this.f22824p = obtainStyledAttributes.getFloat(C6169c.f22938g, this.f22824p);
        this.f22839w0 = obtainStyledAttributes.getFloat(C6169c.f22924H, this.f22839w0);
        this.f22841x0 = obtainStyledAttributes.getFloat(C6169c.f22919C, this.f22841x0);
        this.f22843y0 = obtainStyledAttributes.getFloat(C6169c.f22926J, this.f22843y0);
        this.f22845z0 = obtainStyledAttributes.getFloat(C6169c.f22921E, this.f22845z0);
        this.f22769H = obtainStyledAttributes.getBoolean(C6169c.f22953v, this.f22769H);
        this.f22812j = obtainStyledAttributes.getInt(C6169c.f22928L, this.f22812j);
        int i = C6169c.f22946o;
        this.f22771I = obtainStyledAttributes.getBoolean(i, this.f22771I);
        int i2 = C6169c.f22922F;
        this.f22827q0 = obtainStyledAttributes.getDimensionPixelOffset(i2, this.f22827q0);
        int i3 = C6169c.f22917A;
        this.f22831s0 = obtainStyledAttributes.getDimensionPixelOffset(i3, this.f22831s0);
        this.f22835u0 = obtainStyledAttributes.getDimensionPixelOffset(C6169c.f22923G, this.f22835u0);
        this.f22837v0 = obtainStyledAttributes.getDimensionPixelOffset(C6169c.f22918B, this.f22837v0);
        this.f22798a0 = obtainStyledAttributes.getBoolean(C6169c.f22937f, this.f22798a0);
        this.f22799b0 = obtainStyledAttributes.getBoolean(C6169c.f22936e, this.f22799b0);
        int i4 = C6169c.f22945n;
        this.f22777L = obtainStyledAttributes.getBoolean(i4, this.f22777L);
        int i5 = C6169c.f22944m;
        this.f22779M = obtainStyledAttributes.getBoolean(i5, this.f22779M);
        this.f22783O = obtainStyledAttributes.getBoolean(C6169c.f22951t, this.f22783O);
        this.f22789R = obtainStyledAttributes.getBoolean(C6169c.f22939h, this.f22789R);
        this.f22785P = obtainStyledAttributes.getBoolean(C6169c.f22949r, this.f22785P);
        this.f22791S = obtainStyledAttributes.getBoolean(C6169c.f22952u, this.f22791S);
        this.f22793T = obtainStyledAttributes.getBoolean(C6169c.f22954w, this.f22793T);
        this.f22795U = obtainStyledAttributes.getBoolean(C6169c.f22955x, this.f22795U);
        this.f22796V = obtainStyledAttributes.getBoolean(C6169c.f22947p, this.f22796V);
        boolean z = obtainStyledAttributes.getBoolean(C6169c.f22942k, this.f22781N);
        this.f22781N = z;
        this.f22781N = obtainStyledAttributes.getBoolean(C6169c.f22943l, z);
        this.f22773J = obtainStyledAttributes.getBoolean(C6169c.f22941j, this.f22773J);
        this.f22775K = obtainStyledAttributes.getBoolean(C6169c.f22940i, this.f22775K);
        this.f22787Q = obtainStyledAttributes.getBoolean(C6169c.f22950s, this.f22787Q);
        this.f22834u = obtainStyledAttributes.getResourceId(C6169c.f22957z, this.f22834u);
        this.f22836v = obtainStyledAttributes.getResourceId(C6169c.f22956y, this.f22836v);
        this.f22838w = obtainStyledAttributes.getResourceId(C6169c.f22925I, this.f22838w);
        this.f22840x = obtainStyledAttributes.getResourceId(C6169c.f22920D, this.f22840x);
        boolean z2 = obtainStyledAttributes.getBoolean(C6169c.f22948q, this.f22797W);
        this.f22797W = z2;
        this.f22823o0.mo6084m(z2);
        this.f22803e0 = this.f22803e0 || obtainStyledAttributes.hasValue(i);
        this.f22805f0 = this.f22805f0 || obtainStyledAttributes.hasValue(i4);
        this.f22807g0 = this.f22807g0 || obtainStyledAttributes.hasValue(i5);
        this.f22829r0 = obtainStyledAttributes.hasValue(i2) ? C6164a.f22897g : this.f22829r0;
        this.f22833t0 = obtainStyledAttributes.hasValue(i3) ? C6164a.f22897g : this.f22833t0;
        int color = obtainStyledAttributes.getColor(C6169c.f22935d, 0);
        int color2 = obtainStyledAttributes.getColor(C6169c.f22927K, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.f22767G = new int[]{color2, color};
            } else {
                this.f22767G = new int[]{color2};
            }
        } else if (color != 0) {
            this.f22767G = new int[]{0, color};
        }
        if (this.f22791S && !this.f22803e0 && !this.f22771I) {
            this.f22771I = true;
        }
        obtainStyledAttributes.recycle();
    }

    public static void setDefaultRefreshFooterCreator(AbstractC6171b abstractC6171b) {
        f22753a = abstractC6171b;
    }

    public static void setDefaultRefreshHeaderCreator(AbstractC6172c abstractC6172c) {
        f22754b = abstractC6172c;
    }

    public static void setDefaultRefreshInitializer(AbstractC6173d abstractC6173d) {
        f22755c = abstractC6173d;
    }

    /* renamed from: A */
    public AbstractC6163f mo22342A() {
        return mo22395y(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f22774J0))), (int) IjkMediaCodecInfo.RANK_SECURE) << 16, true, Boolean.TRUE);
    }

    /* renamed from: B */
    protected boolean mo22343B(int i) {
        AbstractC6162e abstractC6162e;
        EnumC6165b enumC6165b;
        if (i == 0) {
            if (this.f22794T0 != null) {
                EnumC6165b enumC6165b2 = this.f22770H0;
                if (enumC6165b2.isFinishing || enumC6165b2 == EnumC6165b.TwoLevelReleased || enumC6165b2 == EnumC6165b.RefreshReleased || enumC6165b2 == EnumC6165b.LoadReleased) {
                    return true;
                }
                if (enumC6165b2 == EnumC6165b.PullDownCanceled) {
                    abstractC6162e = this.f22768G0;
                    enumC6165b = EnumC6165b.PullDownToRefresh;
                } else {
                    if (enumC6165b2 == EnumC6165b.PullUpCanceled) {
                        abstractC6162e = this.f22768G0;
                        enumC6165b = EnumC6165b.PullUpToLoad;
                    }
                    this.f22794T0.setDuration(0L);
                    this.f22794T0.cancel();
                    this.f22794T0 = null;
                }
                abstractC6162e.mo22417f(enumC6165b);
                this.f22794T0.setDuration(0L);
                this.f22794T0.cancel();
                this.f22794T0 = null;
            }
            this.f22792S0 = null;
        }
        return this.f22794T0 != null;
    }

    /* renamed from: C */
    protected boolean mo22344C(boolean z) {
        return z && !this.f22791S;
    }

    /* renamed from: D */
    protected boolean mo22345D(boolean z, AbstractC6158a abstractC6158a) {
        return z || this.f22791S || abstractC6158a == null || abstractC6158a.getSpinnerStyle() == C6166c.f22908c;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void mo22346E(float f) {
        double d;
        AbstractC6162e abstractC6162e;
        int i;
        AbstractC6162e abstractC6162e2;
        int i2;
        EnumC6165b enumC6165b;
        float f2 = (!this.f22819m0 || this.f22796V || f >= 0.0f || this.f22764D0.mo22426h()) ? f : 0.0f;
        if (f2 > this.f22814k * 5 && getTag() == null) {
            int i3 = C6167a.f22915a;
            if (getTag(i3) == null) {
                float f3 = this.f22822o;
                int i4 = this.f22814k;
                if (f3 < i4 / 6.0f && this.f22820n < i4 / 16.0f) {
                    Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                    setTag(i3, "你这么死拉，臣妾做不到啊！");
                }
            }
        }
        EnumC6165b enumC6165b2 = this.f22770H0;
        if (enumC6165b2 != EnumC6165b.TwoLevel || f2 <= 0.0f) {
            if (enumC6165b2 == EnumC6165b.Refreshing && f2 >= 0.0f) {
                int i5 = this.f22827q0;
                if (f2 < i5) {
                    abstractC6162e2 = this.f22768G0;
                    i2 = (int) f2;
                } else {
                    float f4 = this.f22839w0;
                    if (f4 < 10.0f) {
                        f4 *= i5;
                    }
                    double d2 = f4 - i5;
                    int max = Math.max((this.f22814k * 4) / 3, getHeight());
                    int i6 = this.f22827q0;
                    double d3 = max - i6;
                    double max2 = Math.max(0.0f, (f2 - i6) * this.f22824p);
                    double d4 = -max2;
                    if (d3 == 0.0d) {
                        d3 = 1.0d;
                    }
                    double min = Math.min(d2 * (1.0d - Math.pow(100.0d, d4 / d3)), max2);
                    abstractC6162e = this.f22768G0;
                    i = ((int) min) + this.f22827q0;
                }
            } else if (f2 >= 0.0f || (enumC6165b2 != EnumC6165b.Loading && ((!this.f22781N || !this.f22800c0 || !this.f22801d0 || !mo22344C(this.f22771I)) && (!this.f22789R || this.f22800c0 || !mo22344C(this.f22771I))))) {
                if (f2 >= 0.0f) {
                    float f5 = this.f22839w0;
                    double d5 = f5 < 10.0f ? this.f22827q0 * f5 : f5;
                    double max3 = Math.max(this.f22814k / 2, getHeight());
                    double max4 = Math.max(0.0f, this.f22824p * f2);
                    double d6 = -max4;
                    if (max3 == 0.0d) {
                        max3 = 1.0d;
                    }
                    d = Math.min(d5 * (1.0d - Math.pow(100.0d, d6 / max3)), max4);
                } else {
                    float f6 = this.f22841x0;
                    double d7 = f6 < 10.0f ? this.f22831s0 * f6 : f6;
                    double max5 = Math.max(this.f22814k / 2, getHeight());
                    double d8 = -Math.min(0.0f, this.f22824p * f2);
                    d = -Math.min(d7 * (1.0d - Math.pow(100.0d, (-d8) / (max5 == 0.0d ? 1.0d : max5))), d8);
                }
                abstractC6162e = this.f22768G0;
                i = (int) d;
            } else {
                int i7 = this.f22831s0;
                if (f2 > (-i7)) {
                    this.f22768G0.mo22415d((int) f2, true);
                    if (this.f22789R || this.f22800c0 || !mo22344C(this.f22771I) || f2 >= 0.0f || (enumC6165b = this.f22770H0) == EnumC6165b.Refreshing || enumC6165b == EnumC6165b.Loading || enumC6165b == EnumC6165b.LoadFinish) {
                        return;
                    }
                    if (this.f22799b0) {
                        this.f22792S0 = null;
                        this.f22768G0.mo22413b(-this.f22831s0);
                    }
                    setStateDirectLoading(false);
                    this.f22766F0.postDelayed(new RunnableC6146f(), this.f22812j);
                    return;
                }
                float f7 = this.f22841x0;
                if (f7 < 10.0f) {
                    f7 *= i7;
                }
                double d9 = f7 - i7;
                int max6 = Math.max((this.f22814k * 4) / 3, getHeight());
                int i8 = this.f22831s0;
                double d10 = max6 - i8;
                double d11 = -Math.min(0.0f, (i8 + f2) * this.f22824p);
                double d12 = -d11;
                if (d10 == 0.0d) {
                    d10 = 1.0d;
                }
                abstractC6162e = this.f22768G0;
                i = ((int) (-Math.min(d9 * (1.0d - Math.pow(100.0d, d12 / d10)), d11))) - this.f22831s0;
            }
            abstractC6162e.mo22415d(i, true);
            if (this.f22789R) {
                return;
            }
            return;
        }
        abstractC6162e2 = this.f22768G0;
        i2 = Math.min((int) f2, getMeasuredHeight());
        abstractC6162e2.mo22415d(i2, true);
        if (this.f22789R) {
        }
    }

    /* renamed from: F */
    protected void mo22347F(EnumC6165b enumC6165b) {
        EnumC6165b enumC6165b2 = this.f22770H0;
        if (enumC6165b2 == enumC6165b) {
            if (this.f22772I0 == enumC6165b2) {
                return;
            }
            this.f22772I0 = enumC6165b2;
            return;
        }
        this.f22770H0 = enumC6165b;
        this.f22772I0 = enumC6165b;
        AbstractC6158a abstractC6158a = this.f22760B0;
        AbstractC6158a abstractC6158a2 = this.f22762C0;
        AbstractC6175f abstractC6175f = this.f22813j0;
        if (abstractC6158a != null) {
            abstractC6158a.mo12539n(this, enumC6165b2, enumC6165b);
        }
        if (abstractC6158a2 != null) {
            abstractC6158a2.mo12539n(this, enumC6165b2, enumC6165b);
        }
        if (abstractC6175f != null) {
            abstractC6175f.mo12539n(this, enumC6165b2, enumC6165b);
        }
        if (enumC6165b != EnumC6165b.LoadFinish) {
            return;
        }
        this.f22786P0 = false;
    }

    /* renamed from: G */
    protected void mo22348G() {
        int i;
        AbstractC6162e abstractC6162e;
        int i2;
        AbstractC6162e abstractC6162e2;
        EnumC6165b enumC6165b = this.f22770H0;
        if (enumC6165b == EnumC6165b.TwoLevel) {
            if (this.f22757A <= -1000 || this.f22804f <= getHeight() / 2) {
                if (!this.f22828r) {
                    return;
                }
                this.f22768G0.mo22412a();
                return;
            }
            ValueAnimator mo22413b = this.f22768G0.mo22413b(getHeight());
            if (mo22413b == null) {
                return;
            }
            mo22413b.setDuration(this.f22810i);
            return;
        }
        EnumC6165b enumC6165b2 = EnumC6165b.Loading;
        if (enumC6165b == enumC6165b2 || (this.f22781N && this.f22800c0 && this.f22801d0 && this.f22804f < 0 && mo22344C(this.f22771I))) {
            int i3 = this.f22804f;
            i = this.f22831s0;
            if (i3 >= (-i)) {
                if (i3 <= 0) {
                    return;
                }
                this.f22768G0.mo22413b(0);
                return;
            }
            abstractC6162e = this.f22768G0;
            i2 = -i;
        } else {
            EnumC6165b enumC6165b3 = this.f22770H0;
            EnumC6165b enumC6165b4 = EnumC6165b.Refreshing;
            if (enumC6165b3 != enumC6165b4) {
                if (enumC6165b3 == EnumC6165b.PullDownToRefresh) {
                    abstractC6162e2 = this.f22768G0;
                    enumC6165b2 = EnumC6165b.PullDownCanceled;
                } else if (enumC6165b3 == EnumC6165b.PullUpToLoad) {
                    abstractC6162e2 = this.f22768G0;
                    enumC6165b2 = EnumC6165b.PullUpCanceled;
                } else if (enumC6165b3 == EnumC6165b.ReleaseToRefresh) {
                    this.f22768G0.mo22417f(enumC6165b4);
                    return;
                } else if (enumC6165b3 == EnumC6165b.ReleaseToLoad) {
                    abstractC6162e2 = this.f22768G0;
                } else if (enumC6165b3 == EnumC6165b.ReleaseToTwoLevel) {
                    abstractC6162e2 = this.f22768G0;
                    enumC6165b2 = EnumC6165b.TwoLevelReleased;
                } else if (enumC6165b3 == EnumC6165b.RefreshReleased) {
                    if (this.f22794T0 != null) {
                        return;
                    }
                    abstractC6162e = this.f22768G0;
                    i2 = this.f22827q0;
                } else if (enumC6165b3 != EnumC6165b.LoadReleased) {
                    if (enumC6165b3 == EnumC6165b.LoadFinish || this.f22804f == 0) {
                        return;
                    }
                    this.f22768G0.mo22413b(0);
                    return;
                } else if (this.f22794T0 != null) {
                    return;
                } else {
                    abstractC6162e = this.f22768G0;
                    i = this.f22831s0;
                    i2 = -i;
                }
                abstractC6162e2.mo22417f(enumC6165b2);
                return;
            }
            int i4 = this.f22804f;
            i2 = this.f22827q0;
            if (i4 <= i2) {
                if (i4 >= 0) {
                    return;
                }
                this.f22768G0.mo22413b(0);
                return;
            }
            abstractC6162e = this.f22768G0;
        }
        abstractC6162e.mo22413b(i2);
    }

    /* renamed from: H */
    public AbstractC6163f mo22349H(boolean z) {
        this.f22781N = z;
        return this;
    }

    /* renamed from: I */
    public AbstractC6163f mo22350I(boolean z) {
        this.f22803e0 = true;
        this.f22771I = z;
        return this;
    }

    /* renamed from: J */
    public AbstractC6163f mo22351J(boolean z) {
        this.f22796V = z;
        AbstractC6159b abstractC6159b = this.f22764D0;
        if (abstractC6159b != null) {
            abstractC6159b.mo22423f(z);
        }
        return this;
    }

    /* renamed from: K */
    public AbstractC6163f mo22352K(boolean z) {
        this.f22769H = z;
        return this;
    }

    /* renamed from: L */
    public AbstractC6163f mo22353L(boolean z) {
        EnumC6165b enumC6165b = this.f22770H0;
        if (enumC6165b == EnumC6165b.Refreshing && z) {
            mo22342A();
        } else if (enumC6165b == EnumC6165b.Loading && z) {
            mo22392v();
        } else if (this.f22800c0 != z) {
            this.f22800c0 = z;
            AbstractC6158a abstractC6158a = this.f22762C0;
            if (abstractC6158a instanceof AbstractC6160c) {
                if (((AbstractC6160c) abstractC6158a).mo22339b(z)) {
                    this.f22801d0 = true;
                    if (this.f22800c0 && this.f22781N && this.f22804f > 0 && this.f22762C0.getSpinnerStyle() == C6166c.f22906a && mo22344C(this.f22771I) && mo22345D(this.f22769H, this.f22760B0)) {
                        this.f22762C0.getView().setTranslationY(this.f22804f);
                    }
                } else {
                    this.f22801d0 = false;
                    new RuntimeException("Footer:" + this.f22762C0 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    /* renamed from: M */
    public AbstractC6163f mo22354M(AbstractC6174e abstractC6174e) {
        this.f22811i0 = abstractC6174e;
        this.f22771I = this.f22771I || (!this.f22803e0 && abstractC6174e != null);
        return this;
    }

    /* renamed from: N */
    public AbstractC6163f mo22355N(AbstractC6176g abstractC6176g) {
        this.f22809h0 = abstractC6176g;
        return this;
    }

    /* renamed from: O */
    public AbstractC6163f mo22356O(AbstractC6177h abstractC6177h) {
        this.f22809h0 = abstractC6177h;
        this.f22811i0 = abstractC6177h;
        this.f22771I = this.f22771I || (!this.f22803e0 && abstractC6177h != null);
        return this;
    }

    /* renamed from: P */
    public AbstractC6163f mo22357P(AbstractC6160c abstractC6160c) {
        return mo22358Q(abstractC6160c, 0, 0);
    }

    /* renamed from: Q */
    public AbstractC6163f mo22358Q(AbstractC6160c abstractC6160c, int i, int i2) {
        AbstractC6158a abstractC6158a;
        AbstractC6158a abstractC6158a2 = this.f22762C0;
        if (abstractC6158a2 != null) {
            super.removeView(abstractC6158a2.getView());
        }
        this.f22762C0 = abstractC6160c;
        this.f22786P0 = false;
        this.f22778L0 = 0;
        this.f22801d0 = false;
        this.f22782N0 = false;
        this.f22833t0 = C6164a.f22891a;
        this.f22771I = !this.f22803e0 || this.f22771I;
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -2;
        }
        C6156l c6156l = new C6156l(i, i2);
        ViewGroup.LayoutParams layoutParams = abstractC6160c.getView().getLayoutParams();
        if (layoutParams instanceof C6156l) {
            c6156l = (C6156l) layoutParams;
        }
        if (this.f22762C0.getSpinnerStyle().f22913h) {
            super.addView(this.f22762C0.getView(), getChildCount(), c6156l);
        } else {
            super.addView(this.f22762C0.getView(), 0, c6156l);
        }
        int[] iArr = this.f22767G;
        if (iArr != null && (abstractC6158a = this.f22762C0) != null) {
            abstractC6158a.setPrimaryColors(iArr);
        }
        return this;
    }

    /* renamed from: R */
    public AbstractC6163f mo22359R(AbstractC6161d abstractC6161d) {
        return mo22360S(abstractC6161d, 0, 0);
    }

    /* renamed from: S */
    public AbstractC6163f mo22360S(AbstractC6161d abstractC6161d, int i, int i2) {
        AbstractC6158a abstractC6158a;
        AbstractC6158a abstractC6158a2 = this.f22760B0;
        if (abstractC6158a2 != null) {
            super.removeView(abstractC6158a2.getView());
        }
        this.f22760B0 = abstractC6161d;
        this.f22776K0 = 0;
        this.f22780M0 = false;
        this.f22829r0 = C6164a.f22891a;
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -2;
        }
        C6156l c6156l = new C6156l(i, i2);
        ViewGroup.LayoutParams layoutParams = abstractC6161d.getView().getLayoutParams();
        if (layoutParams instanceof C6156l) {
            c6156l = (C6156l) layoutParams;
        }
        if (this.f22760B0.getSpinnerStyle().f22913h) {
            super.addView(this.f22760B0.getView(), getChildCount(), c6156l);
        } else {
            super.addView(this.f22760B0.getView(), 0, c6156l);
        }
        int[] iArr = this.f22767G;
        if (iArr != null && (abstractC6158a = this.f22760B0) != null) {
            abstractC6158a.setPrimaryColors(iArr);
        }
        return this;
    }

    /* renamed from: T */
    protected boolean mo22361T(float f) {
        if (f == 0.0f) {
            f = this.f22757A;
        }
        if (Build.VERSION.SDK_INT > 27 && this.f22764D0 != null) {
            getScaleY();
            View view = this.f22764D0.getView();
            if (getScaleY() == -1.0f && view.getScaleY() == -1.0f) {
                f = -f;
            }
        }
        if (Math.abs(f) > this.f22842y) {
            int i = this.f22804f;
            if (i * f < 0.0f) {
                EnumC6165b enumC6165b = this.f22770H0;
                if (enumC6165b == EnumC6165b.Refreshing || enumC6165b == EnumC6165b.Loading || (i < 0 && this.f22800c0)) {
                    this.f22792S0 = new RunnableC6155k(f).mo22410a();
                    return true;
                } else if (enumC6165b.isReleaseToOpening) {
                    return true;
                }
            }
            if ((f < 0.0f && ((this.f22785P && (this.f22771I || this.f22787Q)) || ((this.f22770H0 == EnumC6165b.Loading && i >= 0) || (this.f22789R && mo22344C(this.f22771I))))) || (f > 0.0f && ((this.f22785P && this.f22769H) || this.f22787Q || (this.f22770H0 == EnumC6165b.Refreshing && this.f22804f <= 0)))) {
                this.f22788Q0 = false;
                this.f22759B.fling(0, 0, 0, (int) (-f), 0, 0, -2147483647, SubsamplingScaleImageView.TILE_SIZE_AUTO);
                this.f22759B.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6163f
    /* renamed from: a */
    public AbstractC6163f mo22362a(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f22759B.getCurrY();
        if (this.f22759B.computeScrollOffset()) {
            int finalY = this.f22759B.getFinalY();
            if ((finalY >= 0 || ((!this.f22769H && !this.f22787Q) || !this.f22764D0.mo22419b())) && (finalY <= 0 || ((!this.f22771I && !this.f22787Q) || !this.f22764D0.mo22426h()))) {
                this.f22788Q0 = true;
                invalidate();
                return;
            }
            if (this.f22788Q0) {
                mo22374j(finalY > 0 ? -this.f22759B.getCurrVelocity() : this.f22759B.getCurrVelocity());
            }
            this.f22759B.forceFinished(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c4, code lost:
        if (r2.isFinishing == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c8, code lost:
        if (r2.isHeader == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00d6, code lost:
        if (r2.isFinishing == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00da, code lost:
        if (r2.isFooter == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0106, code lost:
        if (r6 != 3) goto L100;
     */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02a2  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        EnumC6165b enumC6165b;
        AbstractC6162e abstractC6162e;
        EnumC6165b enumC6165b2;
        EnumC6165b enumC6165b3;
        char c;
        float f;
        AbstractC6158a abstractC6158a;
        AbstractC6158a abstractC6158a2;
        AbstractC6158a abstractC6158a3;
        int actionMasked = motionEvent.getActionMasked();
        int i = 0;
        int i2 = 1;
        boolean z = actionMasked == 6;
        int actionIndex = z ? motionEvent.getActionIndex() : -1;
        int pointerCount = motionEvent.getPointerCount();
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (int i3 = 0; i3 < pointerCount; i3++) {
            if (actionIndex != i3) {
                f2 += motionEvent.getX(i3);
                f3 += motionEvent.getY(i3);
            }
        }
        if (z) {
            pointerCount--;
        }
        float f4 = pointerCount;
        float f5 = f2 / f4;
        float f6 = f3 / f4;
        if ((actionMasked == 6 || actionMasked == 5) && this.f22828r) {
            this.f22818m += f6 - this.f22822o;
        }
        this.f22820n = f5;
        this.f22822o = f6;
        if (this.f22819m0) {
            int i4 = this.f22817l0;
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked == 2 && i4 == this.f22817l0) {
                int i5 = (int) this.f22820n;
                int width = getWidth();
                float f7 = this.f22820n;
                if (width != 0) {
                    i2 = width;
                }
                float f8 = f7 / i2;
                if (mo22344C(this.f22769H) && this.f22804f > 0 && (abstractC6158a3 = this.f22760B0) != null && abstractC6158a3.mo12533e()) {
                    abstractC6158a2 = this.f22760B0;
                } else if (mo22344C(this.f22771I) && this.f22804f < 0 && (abstractC6158a = this.f22762C0) != null && abstractC6158a.mo12533e()) {
                    abstractC6158a2 = this.f22762C0;
                }
                abstractC6158a2.mo12532d(f8, i5, width);
            }
            return dispatchTouchEvent;
        }
        if (isEnabled() && (this.f22769H || this.f22771I || this.f22787Q)) {
            if (this.f22780M0) {
                EnumC6165b enumC6165b4 = this.f22770H0;
                if (!enumC6165b4.isOpening) {
                }
            }
            if (this.f22782N0) {
                EnumC6165b enumC6165b5 = this.f22770H0;
                if (!enumC6165b5.isOpening) {
                }
            }
            if (!mo22343B(actionMasked)) {
                EnumC6165b enumC6165b6 = this.f22770H0;
                if (!enumC6165b6.isFinishing && ((enumC6165b6 != (enumC6165b = EnumC6165b.Loading) || !this.f22799b0) && (enumC6165b6 != EnumC6165b.Refreshing || !this.f22798a0))) {
                    if (actionMasked == 0) {
                        this.f22757A = 0;
                        this.f22761C.addMovement(motionEvent);
                        this.f22759B.forceFinished(true);
                        this.f22816l = f5;
                        this.f22818m = f6;
                        this.f22806g = 0;
                        this.f22808h = this.f22804f;
                        this.f22828r = false;
                        this.f22832t = false;
                        this.f22830s = super.dispatchTouchEvent(motionEvent);
                        if (this.f22770H0 == EnumC6165b.TwoLevel && this.f22818m < getMeasuredHeight() * (1.0f - this.f22758A0)) {
                            this.f22826q = 'h';
                            return this.f22830s;
                        }
                        AbstractC6159b abstractC6159b = this.f22764D0;
                        if (abstractC6159b != null) {
                            abstractC6159b.mo22420c(motionEvent);
                        }
                        return true;
                    }
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            float f9 = f5 - this.f22816l;
                            float f10 = f6 - this.f22818m;
                            this.f22761C.addMovement(motionEvent);
                            if (!this.f22828r && !this.f22832t && (c = this.f22826q) != 'h' && this.f22764D0 != null) {
                                if (c == 'v' || (Math.abs(f10) >= this.f22802e && Math.abs(f9) < Math.abs(f10))) {
                                    this.f22826q = 'v';
                                    if (f10 <= 0.0f || (this.f22804f >= 0 && ((!this.f22787Q && !this.f22769H) || !this.f22764D0.mo22419b()))) {
                                        if (f10 < 0.0f && (this.f22804f > 0 || ((this.f22787Q || this.f22771I) && ((this.f22770H0 == enumC6165b && this.f22786P0) || this.f22764D0.mo22426h())))) {
                                            this.f22828r = true;
                                            f = this.f22802e + f6;
                                        }
                                        if (this.f22828r) {
                                            f10 = f6 - this.f22818m;
                                            if (this.f22830s) {
                                                motionEvent.setAction(3);
                                                super.dispatchTouchEvent(motionEvent);
                                            }
                                            AbstractC6162e abstractC6162e2 = this.f22768G0;
                                            int i6 = this.f22804f;
                                            abstractC6162e2.mo22417f((i6 > 0 || (i6 == 0 && f10 > 0.0f)) ? EnumC6165b.PullDownToRefresh : EnumC6165b.PullUpToLoad);
                                            ViewParent parent = getParent();
                                            if (parent instanceof ViewGroup) {
                                                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                                            }
                                        }
                                    } else {
                                        this.f22828r = true;
                                        f = f6 - this.f22802e;
                                    }
                                    this.f22818m = f;
                                    if (this.f22828r) {
                                    }
                                } else if (Math.abs(f9) >= this.f22802e && Math.abs(f9) > Math.abs(f10) && this.f22826q != 'v') {
                                    this.f22826q = 'h';
                                }
                            }
                            if (this.f22828r) {
                                int i7 = ((int) f10) + this.f22808h;
                                EnumC6165b enumC6165b7 = this.f22772I0;
                                if ((enumC6165b7.isHeader && (i7 < 0 || this.f22806g < 0)) || (enumC6165b7.isFooter && (i7 > 0 || this.f22806g > 0))) {
                                    this.f22806g = i7;
                                    long eventTime = motionEvent.getEventTime();
                                    if (this.f22790R0 == null) {
                                        MotionEvent obtain = MotionEvent.obtain(eventTime, eventTime, 0, this.f22816l + f9, this.f22818m, 0);
                                        this.f22790R0 = obtain;
                                        super.dispatchTouchEvent(obtain);
                                    }
                                    MotionEvent obtain2 = MotionEvent.obtain(eventTime, eventTime, 2, this.f22816l + f9, this.f22818m + i7, 0);
                                    super.dispatchTouchEvent(obtain2);
                                    if (this.f22786P0 && f10 > this.f22802e && this.f22804f < 0) {
                                        this.f22786P0 = false;
                                    }
                                    if (i7 > 0 && ((this.f22787Q || this.f22769H) && this.f22764D0.mo22419b())) {
                                        this.f22822o = f6;
                                        this.f22818m = f6;
                                        this.f22808h = 0;
                                        abstractC6162e = this.f22768G0;
                                        enumC6165b2 = EnumC6165b.PullDownToRefresh;
                                    } else if (i7 >= 0 || ((!this.f22787Q && !this.f22771I) || !this.f22764D0.mo22426h())) {
                                        i = i7;
                                        enumC6165b3 = this.f22772I0;
                                        if ((!enumC6165b3.isHeader && i < 0) || (enumC6165b3.isFooter && i > 0)) {
                                            if (this.f22804f != 0) {
                                                mo22346E(0.0f);
                                            }
                                            return true;
                                        }
                                        if (this.f22790R0 != null) {
                                            this.f22790R0 = null;
                                            obtain2.setAction(3);
                                            super.dispatchTouchEvent(obtain2);
                                        }
                                        obtain2.recycle();
                                        i7 = i;
                                    } else {
                                        this.f22822o = f6;
                                        this.f22818m = f6;
                                        this.f22808h = 0;
                                        abstractC6162e = this.f22768G0;
                                        enumC6165b2 = EnumC6165b.PullUpToLoad;
                                    }
                                    abstractC6162e.mo22417f(enumC6165b2);
                                    enumC6165b3 = this.f22772I0;
                                    if (!enumC6165b3.isHeader) {
                                    }
                                    if (this.f22790R0 != null) {
                                    }
                                    obtain2.recycle();
                                    i7 = i;
                                }
                                mo22346E(i7);
                                return true;
                            } else if (this.f22786P0 && f10 > this.f22802e && this.f22804f < 0) {
                                this.f22786P0 = false;
                            }
                        }
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    this.f22761C.addMovement(motionEvent);
                    this.f22761C.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f22844z);
                    this.f22757A = (int) this.f22761C.getYVelocity();
                    mo22361T(0.0f);
                    this.f22761C.clear();
                    this.f22826q = 'n';
                    MotionEvent motionEvent2 = this.f22790R0;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                        this.f22790R0 = null;
                        long eventTime2 = motionEvent.getEventTime();
                        MotionEvent obtain3 = MotionEvent.obtain(eventTime2, eventTime2, actionMasked, this.f22816l, f6, 0);
                        super.dispatchTouchEvent(obtain3);
                        obtain3.recycle();
                    }
                    mo22348G();
                    if (this.f22828r) {
                        this.f22828r = false;
                        return true;
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        AbstractC6159b abstractC6159b = this.f22764D0;
        View view2 = abstractC6159b != null ? abstractC6159b.getView() : null;
        AbstractC6158a abstractC6158a = this.f22760B0;
        if (abstractC6158a != null && abstractC6158a.getView() == view) {
            if (!mo22344C(this.f22769H) || (!this.f22783O && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int max = Math.max(view2.getTop() + view2.getPaddingTop() + this.f22804f, view.getTop());
                int i = this.f22776K0;
                if (i != 0 && (paint2 = this.f22765E0) != null) {
                    paint2.setColor(i);
                    if (this.f22760B0.getSpinnerStyle().f22914i) {
                        max = view.getBottom();
                    } else if (this.f22760B0.getSpinnerStyle() == C6166c.f22906a) {
                        max = view.getBottom() + this.f22804f;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), max, this.f22765E0);
                }
                if ((this.f22773J && this.f22760B0.getSpinnerStyle() == C6166c.f22908c) || this.f22760B0.getSpinnerStyle().f22914i) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        AbstractC6158a abstractC6158a2 = this.f22762C0;
        if (abstractC6158a2 != null && abstractC6158a2.getView() == view) {
            if (!mo22344C(this.f22771I) || (!this.f22783O && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int min = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.f22804f, view.getBottom());
                int i2 = this.f22778L0;
                if (i2 != 0 && (paint = this.f22765E0) != null) {
                    paint.setColor(i2);
                    if (this.f22762C0.getSpinnerStyle().f22914i) {
                        min = view.getTop();
                    } else if (this.f22762C0.getSpinnerStyle() == C6166c.f22906a) {
                        min = view.getTop() + this.f22804f;
                    }
                    canvas.drawRect(0.0f, min, getWidth(), view.getBottom(), this.f22765E0);
                }
                if ((this.f22775K && this.f22762C0.getSpinnerStyle() == C6166c.f22908c) || this.f22762C0.getSpinnerStyle().f22914i) {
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
        return new C6156l(getContext(), attributeSet);
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6163f
    public ViewGroup getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f22825p0.mo6089a();
    }

    public AbstractC6160c getRefreshFooter() {
        AbstractC6158a abstractC6158a = this.f22762C0;
        if (abstractC6158a instanceof AbstractC6160c) {
            return (AbstractC6160c) abstractC6158a;
        }
        return null;
    }

    public AbstractC6161d getRefreshHeader() {
        AbstractC6158a abstractC6158a = this.f22760B0;
        if (abstractC6158a instanceof AbstractC6161d) {
            return (AbstractC6161d) abstractC6158a;
        }
        return null;
    }

    public EnumC6165b getState() {
        return this.f22770H0;
    }

    /* renamed from: i */
    protected ValueAnimator mo22372i(int i, int i2, Interpolator interpolator, int i3) {
        if (this.f22804f != i) {
            ValueAnimator valueAnimator = this.f22794T0;
            if (valueAnimator != null) {
                valueAnimator.setDuration(0L);
                this.f22794T0.cancel();
                this.f22794T0 = null;
            }
            this.f22792S0 = null;
            ValueAnimator ofInt = ValueAnimator.ofInt(this.f22804f, i);
            this.f22794T0 = ofInt;
            ofInt.setDuration(i3);
            this.f22794T0.setInterpolator(interpolator);
            this.f22794T0.addListener(new C6144d());
            this.f22794T0.addUpdateListener(new C6145e());
            this.f22794T0.setStartDelay(i2);
            this.f22794T0.start();
            return this.f22794T0;
        }
        return null;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f22797W && (this.f22787Q || this.f22769H || this.f22771I);
    }

    /* renamed from: j */
    protected void mo22374j(float f) {
        RunnableC6154j runnableC6154j;
        EnumC6165b enumC6165b;
        if (this.f22794T0 == null) {
            if (f > 0.0f && ((enumC6165b = this.f22770H0) == EnumC6165b.Refreshing || enumC6165b == EnumC6165b.TwoLevel)) {
                runnableC6154j = new RunnableC6154j(f, this.f22827q0);
            } else if (f < 0.0f && (this.f22770H0 == EnumC6165b.Loading || ((this.f22781N && this.f22800c0 && this.f22801d0 && mo22344C(this.f22771I)) || (this.f22789R && !this.f22800c0 && mo22344C(this.f22771I) && this.f22770H0 != EnumC6165b.Refreshing)))) {
                runnableC6154j = new RunnableC6154j(f, -this.f22831s0);
            } else if (this.f22804f != 0 || !this.f22785P) {
                return;
            } else {
                runnableC6154j = new RunnableC6154j(f, 0);
            }
            this.f22792S0 = runnableC6154j;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        AbstractC6158a abstractC6158a;
        AbstractC6172c abstractC6172c;
        super.onAttachedToWindow();
        boolean z = true;
        this.f22784O0 = true;
        if (!isInEditMode()) {
            if (this.f22760B0 == null && (abstractC6172c = f22754b) != null) {
                AbstractC6161d mo22434a = abstractC6172c.mo22434a(getContext(), this);
                if (mo22434a == null) {
                    throw new RuntimeException("DefaultRefreshHeaderCreator can not return null");
                }
                mo22359R(mo22434a);
            }
            if (this.f22762C0 == null) {
                AbstractC6171b abstractC6171b = f22753a;
                if (abstractC6171b != null) {
                    AbstractC6160c mo22433a = abstractC6171b.mo22433a(getContext(), this);
                    if (mo22433a == null) {
                        throw new RuntimeException("DefaultRefreshFooterCreator can not return null");
                    }
                    mo22357P(mo22433a);
                }
            } else {
                if (!this.f22771I && this.f22803e0) {
                    z = false;
                }
                this.f22771I = z;
            }
            if (this.f22764D0 == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    AbstractC6158a abstractC6158a2 = this.f22760B0;
                    if ((abstractC6158a2 == null || childAt != abstractC6158a2.getView()) && ((abstractC6158a = this.f22762C0) == null || childAt != abstractC6158a.getView())) {
                        this.f22764D0 = new C6184a(childAt);
                    }
                }
            }
            if (this.f22764D0 == null) {
                int m26903c = animationInterpolatorC6182b.m26903c(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(C6168b.f22916a);
                super.addView(textView, 0, new C6156l(-1, -1));
                C6184a c6184a = new C6184a(textView);
                this.f22764D0 = c6184a;
                c6184a.getView().setPadding(m26903c, m26903c, m26903c, m26903c);
            }
            View findViewById = findViewById(this.f22834u);
            View findViewById2 = findViewById(this.f22836v);
            this.f22764D0.mo22418a(this.f22815k0);
            this.f22764D0.mo22423f(this.f22796V);
            this.f22764D0.mo22421d(this.f22768G0, findViewById, findViewById2);
            if (this.f22804f != 0) {
                mo22347F(EnumC6165b.None);
                AbstractC6159b abstractC6159b = this.f22764D0;
                this.f22804f = 0;
                abstractC6159b.mo22422e(0, this.f22838w, this.f22840x);
            }
        }
        int[] iArr = this.f22767G;
        if (iArr != null) {
            AbstractC6158a abstractC6158a3 = this.f22760B0;
            if (abstractC6158a3 != null) {
                abstractC6158a3.setPrimaryColors(iArr);
            }
            AbstractC6158a abstractC6158a4 = this.f22762C0;
            if (abstractC6158a4 != null) {
                abstractC6158a4.setPrimaryColors(this.f22767G);
            }
        }
        AbstractC6159b abstractC6159b2 = this.f22764D0;
        if (abstractC6159b2 != null) {
            super.bringChildToFront(abstractC6159b2.getView());
        }
        AbstractC6158a abstractC6158a5 = this.f22760B0;
        if (abstractC6158a5 != null && abstractC6158a5.getSpinnerStyle().f22913h) {
            super.bringChildToFront(this.f22760B0.getView());
        }
        AbstractC6158a abstractC6158a6 = this.f22762C0;
        if (abstractC6158a6 == null || !abstractC6158a6.getSpinnerStyle().f22913h) {
            return;
        }
        super.bringChildToFront(this.f22762C0.getView());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f22784O0 = false;
        this.f22803e0 = true;
        this.f22792S0 = null;
        ValueAnimator valueAnimator = this.f22794T0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f22794T0.removeAllUpdateListeners();
            this.f22794T0.setDuration(0L);
            this.f22794T0.cancel();
            this.f22794T0 = null;
        }
        AbstractC6158a abstractC6158a = this.f22760B0;
        if (abstractC6158a != null && this.f22770H0 == EnumC6165b.Refreshing) {
            abstractC6158a.mo12534g(this, false);
        }
        AbstractC6158a abstractC6158a2 = this.f22762C0;
        if (abstractC6158a2 != null && this.f22770H0 == EnumC6165b.Loading) {
            abstractC6158a2.mo12534g(this, false);
        }
        if (this.f22804f != 0) {
            this.f22768G0.mo22415d(0, true);
        }
        EnumC6165b enumC6165b = this.f22770H0;
        EnumC6165b enumC6165b2 = EnumC6165b.None;
        if (enumC6165b != enumC6165b2) {
            mo22347F(enumC6165b2);
        }
        Handler handler = this.f22766F0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f22786P0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onFinishInflate() {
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
                if (i4 >= childCount) {
                    break;
                }
                View childAt = super.getChildAt(i4);
                if (animationInterpolatorC6182b.m26905e(childAt) && (c < 2 || i4 == 1)) {
                    i5 = i4;
                    c = 2;
                } else if (!(childAt instanceof AbstractC6158a) && c < 1) {
                    c = i4 > 0 ? (char) 1 : (char) 0;
                    i5 = i4;
                }
                i4++;
            }
            if (i5 >= 0) {
                this.f22764D0 = new C6184a(super.getChildAt(i5));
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
                    if (i3 == i2 || (i3 != i && i2 == -1 && this.f22760B0 == null && (childAt2 instanceof AbstractC6161d))) {
                        this.f22760B0 = childAt2 instanceof AbstractC6161d ? (AbstractC6161d) childAt2 : new RefreshHeaderWrapper(childAt2);
                    } else if (i3 == i || (i == -1 && (childAt2 instanceof AbstractC6160c))) {
                        this.f22771I = this.f22771I || !this.f22803e0;
                        this.f22762C0 = childAt2 instanceof AbstractC6160c ? (AbstractC6160c) childAt2 : new RefreshFooterWrapper(childAt2);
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
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = super.getChildAt(i6);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(C6167a.f22915a))) {
                AbstractC6159b abstractC6159b = this.f22764D0;
                boolean z2 = true;
                if (abstractC6159b != null && abstractC6159b.getView() == childAt) {
                    boolean z3 = isInEditMode() && this.f22783O && mo22344C(this.f22769H) && this.f22760B0 != null;
                    View view = this.f22764D0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f22756d;
                    int i7 = marginLayoutParams.leftMargin + paddingLeft;
                    int i8 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i7;
                    int measuredHeight = view.getMeasuredHeight() + i8;
                    if (z3 && mo22345D(this.f22777L, this.f22760B0)) {
                        int i9 = this.f22827q0;
                        i8 += i9;
                        measuredHeight += i9;
                    }
                    view.layout(i7, i8, measuredWidth, measuredHeight);
                }
                AbstractC6158a abstractC6158a = this.f22760B0;
                if (abstractC6158a != null && abstractC6158a.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.f22783O && mo22344C(this.f22769H);
                    View view2 = this.f22760B0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f22756d;
                    int i10 = marginLayoutParams2.leftMargin;
                    int i11 = marginLayoutParams2.topMargin + this.f22835u0;
                    int measuredWidth2 = view2.getMeasuredWidth() + i10;
                    int measuredHeight2 = view2.getMeasuredHeight() + i11;
                    if (!z4 && this.f22760B0.getSpinnerStyle() == C6166c.f22906a) {
                        int i12 = this.f22827q0;
                        i11 -= i12;
                        measuredHeight2 -= i12;
                    }
                    view2.layout(i10, i11, measuredWidth2, measuredHeight2);
                }
                AbstractC6158a abstractC6158a2 = this.f22762C0;
                if (abstractC6158a2 != null && abstractC6158a2.getView() == childAt) {
                    if (!isInEditMode() || !this.f22783O || !mo22344C(this.f22771I)) {
                        z2 = false;
                    }
                    View view3 = this.f22762C0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f22756d;
                    C6166c spinnerStyle = this.f22762C0.getSpinnerStyle();
                    int i13 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.f22837v0;
                    if (this.f22800c0 && this.f22801d0 && this.f22781N && this.f22764D0 != null && this.f22762C0.getSpinnerStyle() == C6166c.f22906a && mo22344C(this.f22771I)) {
                        View view4 = this.f22764D0.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == C6166c.f22910e) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.f22837v0;
                    } else {
                        if (z2 || spinnerStyle == C6166c.f22909d || spinnerStyle == C6166c.f22908c) {
                            i5 = this.f22831s0;
                        } else if (spinnerStyle.f22914i && this.f22804f < 0) {
                            i5 = Math.max(mo22344C(this.f22771I) ? -this.f22804f : 0, 0);
                        }
                        measuredHeight3 -= i5;
                    }
                    view3.layout(i13, measuredHeight3, view3.getMeasuredWidth() + i13, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x025e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        C6164a c6164a;
        int i6;
        int i7;
        boolean z = isInEditMode() && this.f22783O;
        int childCount = super.getChildCount();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < childCount) {
            View childAt = super.getChildAt(i8);
            if (childAt.getVisibility() == 8 || "GONE".equals(childAt.getTag(C6167a.f22915a))) {
                i3 = childCount;
            } else {
                AbstractC6158a abstractC6158a = this.f22760B0;
                if (abstractC6158a == null || abstractC6158a.getView() != childAt) {
                    i3 = childCount;
                } else {
                    View view = this.f22760B0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f22756d;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                    int i11 = this.f22827q0;
                    C6164a c6164a2 = this.f22829r0;
                    i3 = childCount;
                    if (c6164a2.f22904n < C6164a.f22897g.f22904n) {
                        int i12 = layoutParams.height;
                        if (i12 > 0) {
                            int i13 = i12 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                            C6164a c6164a3 = C6164a.f22895e;
                            if (c6164a2.mo22428a(c6164a3)) {
                                this.f22827q0 = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                this.f22829r0 = c6164a3;
                            }
                            i11 = i13;
                        } else if (i12 == -2 && (this.f22760B0.getSpinnerStyle() != C6166c.f22910e || !this.f22829r0.f22905o)) {
                            int max = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                            view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE));
                            int measuredHeight = view.getMeasuredHeight();
                            if (measuredHeight > 0) {
                                if (measuredHeight != max) {
                                    C6164a c6164a4 = this.f22829r0;
                                    C6164a c6164a5 = C6164a.f22893c;
                                    if (c6164a4.mo22428a(c6164a5)) {
                                        this.f22827q0 = measuredHeight + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                        this.f22829r0 = c6164a5;
                                    }
                                }
                                i11 = -1;
                            }
                        }
                    }
                    if (this.f22760B0.getSpinnerStyle() == C6166c.f22910e) {
                        i11 = View.MeasureSpec.getSize(i2);
                        i7 = -1;
                        i6 = 0;
                    } else {
                        if (!this.f22760B0.getSpinnerStyle().f22914i || z) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            i11 = Math.max(0, mo22344C(this.f22769H) ? this.f22804f : 0);
                        }
                        i7 = -1;
                    }
                    if (i11 != i7) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((i11 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, i6), 1073741824));
                    }
                    C6164a c6164a6 = this.f22829r0;
                    if (!c6164a6.f22905o) {
                        float f = this.f22839w0;
                        if (f < 10.0f) {
                            f *= this.f22827q0;
                        }
                        this.f22829r0 = c6164a6.mo22429b();
                        this.f22760B0.mo12538j(this.f22768G0, this.f22827q0, (int) f);
                    }
                    if (z && mo22344C(this.f22769H)) {
                        i9 += view.getMeasuredWidth();
                        i10 += view.getMeasuredHeight();
                    }
                }
                AbstractC6158a abstractC6158a2 = this.f22762C0;
                if (abstractC6158a2 != null && abstractC6158a2.getView() == childAt) {
                    View view2 = this.f22762C0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f22756d;
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width);
                    int i14 = this.f22831s0;
                    C6164a c6164a7 = this.f22833t0;
                    if (c6164a7.f22904n < C6164a.f22897g.f22904n) {
                        int i15 = layoutParams2.height;
                        if (i15 > 0) {
                            i14 = marginLayoutParams2.bottomMargin + i15 + marginLayoutParams2.topMargin;
                            C6164a c6164a8 = C6164a.f22895e;
                            if (c6164a7.mo22428a(c6164a8)) {
                                this.f22831s0 = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                this.f22833t0 = c6164a8;
                            }
                        } else if (i15 == -2 && (this.f22762C0.getSpinnerStyle() != C6166c.f22910e || !this.f22833t0.f22905o)) {
                            int max2 = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(max2, Integer.MIN_VALUE));
                            int measuredHeight2 = view2.getMeasuredHeight();
                            if (measuredHeight2 > 0) {
                                if (measuredHeight2 != max2) {
                                    C6164a c6164a9 = this.f22833t0;
                                    C6164a c6164a10 = C6164a.f22893c;
                                    if (c6164a9.mo22428a(c6164a10)) {
                                        this.f22831s0 = measuredHeight2 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                        this.f22833t0 = c6164a10;
                                    }
                                }
                                i4 = -1;
                                if (this.f22762C0.getSpinnerStyle() != C6166c.f22910e) {
                                    i4 = View.MeasureSpec.getSize(i2);
                                } else if (this.f22762C0.getSpinnerStyle().f22914i && !z) {
                                    i5 = 0;
                                    i4 = Math.max(0, mo22344C(this.f22771I) ? -this.f22804f : 0);
                                    if (i4 != -1) {
                                        view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((i4 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i5), 1073741824));
                                    }
                                    c6164a = this.f22833t0;
                                    if (!c6164a.f22905o) {
                                        float f2 = this.f22841x0;
                                        if (f2 < 10.0f) {
                                            f2 *= this.f22831s0;
                                        }
                                        this.f22833t0 = c6164a.mo22429b();
                                        this.f22762C0.mo12538j(this.f22768G0, this.f22831s0, (int) f2);
                                    }
                                    if (z && mo22344C(this.f22771I)) {
                                        i9 += view2.getMeasuredWidth();
                                        i10 += view2.getMeasuredHeight();
                                    }
                                }
                                i5 = 0;
                                if (i4 != -1) {
                                }
                                c6164a = this.f22833t0;
                                if (!c6164a.f22905o) {
                                }
                                if (z) {
                                    i9 += view2.getMeasuredWidth();
                                    i10 += view2.getMeasuredHeight();
                                }
                            }
                        }
                    }
                    i4 = i14;
                    if (this.f22762C0.getSpinnerStyle() != C6166c.f22910e) {
                    }
                    i5 = 0;
                    if (i4 != -1) {
                    }
                    c6164a = this.f22833t0;
                    if (!c6164a.f22905o) {
                    }
                    if (z) {
                    }
                }
                AbstractC6159b abstractC6159b = this.f22764D0;
                if (abstractC6159b != null && abstractC6159b.getView() == childAt) {
                    View view3 = this.f22764D0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f22756d;
                    view3.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin + ((!z || !(this.f22760B0 != null && mo22344C(this.f22769H) && mo22345D(this.f22777L, this.f22760B0))) ? 0 : this.f22827q0) + ((!z || !(this.f22762C0 != null && mo22344C(this.f22771I) && mo22345D(this.f22779M, this.f22762C0))) ? 0 : this.f22831s0), layoutParams3.height));
                    i9 += view3.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
                    i10 += view3.getMeasuredHeight() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
                }
            }
            i8++;
            childCount = i3;
        }
        super.setMeasuredDimension(View.resolveSize(Math.max(i9 + getPaddingLeft() + getPaddingRight(), super.getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(i10 + getPaddingTop() + getPaddingBottom(), super.getSuggestedMinimumHeight()), i2));
        this.f22820n = getMeasuredWidth() / 2.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.f22823o0.mo6075a(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public boolean onNestedPreFling(View view, float f, float f2) {
        return (this.f22786P0 && f2 > 0.0f) || mo22361T(-f2) || this.f22823o0.mo6076b(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        int i3 = this.f22817l0;
        int i4 = 0;
        if (i2 * i3 > 0) {
            if (Math.abs(i2) > Math.abs(this.f22817l0)) {
                int i5 = this.f22817l0;
                this.f22817l0 = 0;
                i4 = i5;
            } else {
                this.f22817l0 -= i2;
                i4 = i2;
            }
            mo22346E(this.f22817l0);
        } else if (i2 > 0 && this.f22786P0) {
            int i6 = i3 - i2;
            this.f22817l0 = i6;
            mo22346E(i6);
            i4 = i2;
        }
        this.f22823o0.mo6077c(i, i2 - i4, iArr, null);
        iArr[1] = iArr[1] + i4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        AbstractC6179j abstractC6179j;
        ViewParent parent;
        AbstractC6179j abstractC6179j2;
        boolean mo6080f = this.f22823o0.mo6080f(i, i2, i3, i4, this.f22821n0);
        int i5 = i4 + this.f22821n0[1];
        if ((i5 < 0 && ((this.f22769H || this.f22787Q) && (this.f22817l0 != 0 || (abstractC6179j2 = this.f22815k0) == null || abstractC6179j2.mo22444a(this.f22764D0.getView())))) || (i5 > 0 && ((this.f22771I || this.f22787Q) && (this.f22817l0 != 0 || (abstractC6179j = this.f22815k0) == null || abstractC6179j.mo22445b(this.f22764D0.getView()))))) {
            EnumC6165b enumC6165b = this.f22772I0;
            if (enumC6165b == EnumC6165b.None || enumC6165b.isOpening) {
                this.f22768G0.mo22417f(i5 > 0 ? EnumC6165b.PullUpToLoad : EnumC6165b.PullDownToRefresh);
                if (!mo6080f && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i6 = this.f22817l0 - i5;
            this.f22817l0 = i6;
            mo22346E(i6);
        }
        if (!this.f22786P0 || i2 >= 0) {
            return;
        }
        this.f22786P0 = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f22825p0.mo6090b(view, view2, i);
        this.f22823o0.mo6085o(i & 2);
        this.f22817l0 = this.f22804f;
        this.f22819m0 = true;
        mo22343B(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) && (this.f22787Q || this.f22769H || this.f22771I);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onStopNestedScroll(View view) {
        this.f22825p0.mo6092d(view);
        this.f22819m0 = false;
        this.f22817l0 = 0;
        mo22348G();
        this.f22823o0.mo6087q();
    }

    /* renamed from: p */
    public boolean mo22380p() {
        return mo22381q(this.f22784O0 ? 0 : 400, this.f22812j, (this.f22839w0 + this.f22843y0) / 2.0f, false);
    }

    /* renamed from: q */
    public boolean mo22381q(int i, int i2, float f, boolean z) {
        if (this.f22770H0 != EnumC6165b.None || !mo22344C(this.f22769H)) {
            return false;
        }
        RunnableC6151i runnableC6151i = new RunnableC6151i(f, i2, z);
        setViceState(EnumC6165b.Refreshing);
        if (i > 0) {
            this.f22766F0.postDelayed(runnableC6151i, i);
            return true;
        }
        runnableC6151i.run();
        return true;
    }

    /* renamed from: r */
    public AbstractC6163f mo22382r() {
        return mo22391u(true);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        View mo22427j = this.f22764D0.mo22427j();
        if ((Build.VERSION.SDK_INT >= 21 || !(mo22427j instanceof AbsListView)) && C1132w.m6285T(mo22427j)) {
            this.f22832t = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: s */
    public AbstractC6163f mo22384s(int i) {
        return mo22390t(i, true, false);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f22797W = z;
        this.f22823o0.mo6084m(z);
    }

    protected void setStateDirectLoading(boolean z) {
        EnumC6165b enumC6165b = this.f22770H0;
        EnumC6165b enumC6165b2 = EnumC6165b.Loading;
        if (enumC6165b != enumC6165b2) {
            this.f22774J0 = System.currentTimeMillis();
            this.f22786P0 = true;
            mo22347F(enumC6165b2);
            AbstractC6174e abstractC6174e = this.f22811i0;
            if (abstractC6174e != null) {
                if (z) {
                    abstractC6174e.mo20881p(this);
                }
            } else if (this.f22813j0 == null) {
                mo22384s(GSYVideoView.CHANGE_DELAY_TIME);
            }
            AbstractC6158a abstractC6158a = this.f22762C0;
            if (abstractC6158a != null) {
                float f = this.f22841x0;
                if (f < 10.0f) {
                    f *= this.f22831s0;
                }
                abstractC6158a.mo12540o(this, this.f22831s0, (int) f);
            }
            AbstractC6175f abstractC6175f = this.f22813j0;
            if (abstractC6175f == null || !(this.f22762C0 instanceof AbstractC6160c)) {
                return;
            }
            if (z) {
                abstractC6175f.mo20881p(this);
            }
            float f2 = this.f22841x0;
            if (f2 < 10.0f) {
                f2 *= this.f22831s0;
            }
            this.f22813j0.mo22442v((AbstractC6160c) this.f22762C0, this.f22831s0, (int) f2);
        }
    }

    protected void setStateLoading(boolean z) {
        C6142b c6142b = new C6142b(z);
        mo22347F(EnumC6165b.LoadReleased);
        ValueAnimator mo22413b = this.f22768G0.mo22413b(-this.f22831s0);
        if (mo22413b != null) {
            mo22413b.addListener(c6142b);
        }
        AbstractC6158a abstractC6158a = this.f22762C0;
        if (abstractC6158a != null) {
            float f = this.f22841x0;
            if (f < 10.0f) {
                f *= this.f22831s0;
            }
            abstractC6158a.mo12531a(this, this.f22831s0, (int) f);
        }
        AbstractC6175f abstractC6175f = this.f22813j0;
        if (abstractC6175f != null) {
            AbstractC6158a abstractC6158a2 = this.f22762C0;
            if (abstractC6158a2 instanceof AbstractC6160c) {
                float f2 = this.f22841x0;
                if (f2 < 10.0f) {
                    f2 *= this.f22831s0;
                }
                abstractC6175f.mo22443y((AbstractC6160c) abstractC6158a2, this.f22831s0, (int) f2);
            }
        }
        if (mo22413b == null) {
            c6142b.onAnimationEnd(null);
        }
    }

    protected void setStateRefreshing(boolean z) {
        C6143c c6143c = new C6143c(z);
        mo22347F(EnumC6165b.RefreshReleased);
        ValueAnimator mo22413b = this.f22768G0.mo22413b(this.f22827q0);
        if (mo22413b != null) {
            mo22413b.addListener(c6143c);
        }
        AbstractC6158a abstractC6158a = this.f22760B0;
        if (abstractC6158a != null) {
            float f = this.f22839w0;
            if (f < 10.0f) {
                f *= this.f22827q0;
            }
            abstractC6158a.mo12531a(this, this.f22827q0, (int) f);
        }
        AbstractC6175f abstractC6175f = this.f22813j0;
        if (abstractC6175f != null) {
            AbstractC6158a abstractC6158a2 = this.f22760B0;
            if (abstractC6158a2 instanceof AbstractC6161d) {
                float f2 = this.f22839w0;
                if (f2 < 10.0f) {
                    f2 *= this.f22827q0;
                }
                abstractC6175f.mo22440l((AbstractC6161d) abstractC6158a2, this.f22827q0, (int) f2);
            }
        }
        if (mo22413b == null) {
            c6143c.onAnimationEnd(null);
        }
    }

    protected void setViceState(EnumC6165b enumC6165b) {
        EnumC6165b enumC6165b2 = this.f22770H0;
        if (enumC6165b2.isDragging && enumC6165b2.isHeader != enumC6165b.isHeader) {
            mo22347F(EnumC6165b.None);
        }
        if (this.f22772I0 != enumC6165b) {
            this.f22772I0 = enumC6165b;
        }
    }

    /* renamed from: t */
    public AbstractC6163f mo22390t(int i, boolean z, boolean z2) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        RunnableC6148h runnableC6148h = new RunnableC6148h(i2, z2, z);
        if (i3 > 0) {
            this.f22766F0.postDelayed(runnableC6148h, i3);
        } else {
            runnableC6148h.run();
        }
        return this;
    }

    /* renamed from: u */
    public AbstractC6163f mo22391u(boolean z) {
        return mo22390t(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f22774J0))), (int) IjkMediaCodecInfo.RANK_SECURE) << 16 : 0, z, false);
    }

    /* renamed from: v */
    public AbstractC6163f mo22392v() {
        return mo22390t(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f22774J0))), (int) IjkMediaCodecInfo.RANK_SECURE) << 16, true, true);
    }

    /* renamed from: w */
    public AbstractC6163f mo22393w() {
        return mo22396z(true);
    }

    /* renamed from: x */
    public AbstractC6163f mo22394x(int i) {
        return mo22395y(i, true, Boolean.FALSE);
    }

    /* renamed from: y */
    public AbstractC6163f mo22395y(int i, boolean z, Boolean bool) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        RunnableC6147g runnableC6147g = new RunnableC6147g(i2, bool, z);
        if (i3 > 0) {
            this.f22766F0.postDelayed(runnableC6147g, i3);
        } else {
            runnableC6147g.run();
        }
        return this;
    }

    /* renamed from: z */
    public AbstractC6163f mo22396z(boolean z) {
        return z ? mo22395y(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f22774J0))), (int) IjkMediaCodecInfo.RANK_SECURE) << 16, true, Boolean.FALSE) : mo22395y(0, false, null);
    }
}
