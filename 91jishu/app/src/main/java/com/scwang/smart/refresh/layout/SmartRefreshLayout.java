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
import com.scwang.smart.refresh.layout.p351a.AbstractC6185a;
import com.scwang.smart.refresh.layout.p351a.AbstractC6186b;
import com.scwang.smart.refresh.layout.p351a.AbstractC6187c;
import com.scwang.smart.refresh.layout.p351a.AbstractC6188d;
import com.scwang.smart.refresh.layout.p351a.AbstractC6189e;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p352b.C6191a;
import com.scwang.smart.refresh.layout.p352b.C6193c;
import com.scwang.smart.refresh.layout.p352b.EnumC6192b;
import com.scwang.smart.refresh.layout.p353c.C6194a;
import com.scwang.smart.refresh.layout.p353c.C6195b;
import com.scwang.smart.refresh.layout.p353c.C6196c;
import com.scwang.smart.refresh.layout.p354d.AbstractC6198b;
import com.scwang.smart.refresh.layout.p354d.AbstractC6199c;
import com.scwang.smart.refresh.layout.p354d.AbstractC6200d;
import com.scwang.smart.refresh.layout.p354d.AbstractC6201e;
import com.scwang.smart.refresh.layout.p354d.AbstractC6202f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6203g;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import com.scwang.smart.refresh.layout.p354d.AbstractC6206j;
import com.scwang.smart.refresh.layout.p355e.animationInterpolatorC6209b;
import com.scwang.smart.refresh.layout.wrapper.C6211a;
import com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper;
import com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import p006b.p028g.p038l.AbstractC1142o;
import p006b.p028g.p038l.C1139l;
import p006b.p028g.p038l.C1143p;
import p006b.p028g.p038l.C1150w;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public class SmartRefreshLayout extends ViewGroup implements AbstractC6190f, AbstractC1142o {

    /* renamed from: a */
    protected static AbstractC6198b f24905a;

    /* renamed from: b */
    protected static AbstractC6199c f24906b;

    /* renamed from: c */
    protected static AbstractC6200d f24907c;

    /* renamed from: d */
    protected static ViewGroup.MarginLayoutParams f24908d = new ViewGroup.MarginLayoutParams(-1, -1);

    /* renamed from: A */
    protected int f24909A;

    /* renamed from: A0 */
    protected float f24910A0;

    /* renamed from: B */
    protected Scroller f24911B;

    /* renamed from: B0 */
    protected AbstractC6185a f24912B0;

    /* renamed from: C */
    protected VelocityTracker f24913C;

    /* renamed from: C0 */
    protected AbstractC6185a f24914C0;

    /* renamed from: D */
    protected Interpolator f24915D;

    /* renamed from: D0 */
    protected AbstractC6186b f24916D0;

    /* renamed from: E0 */
    protected Paint f24917E0;

    /* renamed from: F0 */
    protected Handler f24918F0;

    /* renamed from: G */
    protected int[] f24919G;

    /* renamed from: G0 */
    protected AbstractC6189e f24920G0;

    /* renamed from: H */
    protected boolean f24921H;

    /* renamed from: H0 */
    protected EnumC6192b f24922H0;

    /* renamed from: I */
    protected boolean f24923I;

    /* renamed from: I0 */
    protected EnumC6192b f24924I0;

    /* renamed from: J */
    protected boolean f24925J;

    /* renamed from: J0 */
    protected long f24926J0;

    /* renamed from: K */
    protected boolean f24927K;

    /* renamed from: K0 */
    protected int f24928K0;

    /* renamed from: L */
    protected boolean f24929L;

    /* renamed from: L0 */
    protected int f24930L0;

    /* renamed from: M */
    protected boolean f24931M;

    /* renamed from: M0 */
    protected boolean f24932M0;

    /* renamed from: N */
    protected boolean f24933N;

    /* renamed from: N0 */
    protected boolean f24934N0;

    /* renamed from: O */
    protected boolean f24935O;

    /* renamed from: O0 */
    protected boolean f24936O0;

    /* renamed from: P */
    protected boolean f24937P;

    /* renamed from: P0 */
    protected boolean f24938P0;

    /* renamed from: Q */
    protected boolean f24939Q;

    /* renamed from: Q0 */
    protected boolean f24940Q0;

    /* renamed from: R */
    protected boolean f24941R;

    /* renamed from: R0 */
    protected MotionEvent f24942R0;

    /* renamed from: S */
    protected boolean f24943S;

    /* renamed from: S0 */
    protected Runnable f24944S0;

    /* renamed from: T */
    protected boolean f24945T;

    /* renamed from: T0 */
    protected ValueAnimator f24946T0;

    /* renamed from: U */
    protected boolean f24947U;

    /* renamed from: V */
    protected boolean f24948V;

    /* renamed from: W */
    protected boolean f24949W;

    /* renamed from: a0 */
    protected boolean f24950a0;

    /* renamed from: b0 */
    protected boolean f24951b0;

    /* renamed from: c0 */
    protected boolean f24952c0;

    /* renamed from: d0 */
    protected boolean f24953d0;

    /* renamed from: e */
    protected int f24954e;

    /* renamed from: e0 */
    protected boolean f24955e0;

    /* renamed from: f */
    protected int f24956f;

    /* renamed from: f0 */
    protected boolean f24957f0;

    /* renamed from: g */
    protected int f24958g;

    /* renamed from: g0 */
    protected boolean f24959g0;

    /* renamed from: h */
    protected int f24960h;

    /* renamed from: h0 */
    protected AbstractC6203g f24961h0;

    /* renamed from: i */
    protected int f24962i;

    /* renamed from: i0 */
    protected AbstractC6201e f24963i0;

    /* renamed from: j */
    protected int f24964j;

    /* renamed from: j0 */
    protected AbstractC6202f f24965j0;

    /* renamed from: k */
    protected int f24966k;

    /* renamed from: k0 */
    protected AbstractC6206j f24967k0;

    /* renamed from: l */
    protected float f24968l;

    /* renamed from: l0 */
    protected int f24969l0;

    /* renamed from: m */
    protected float f24970m;

    /* renamed from: m0 */
    protected boolean f24971m0;

    /* renamed from: n */
    protected float f24972n;

    /* renamed from: n0 */
    protected int[] f24973n0;

    /* renamed from: o */
    protected float f24974o;

    /* renamed from: o0 */
    protected C1139l f24975o0;

    /* renamed from: p */
    protected float f24976p;

    /* renamed from: p0 */
    protected C1143p f24977p0;

    /* renamed from: q */
    protected char f24978q;

    /* renamed from: q0 */
    protected int f24979q0;

    /* renamed from: r */
    protected boolean f24980r;

    /* renamed from: r0 */
    protected C6191a f24981r0;

    /* renamed from: s */
    protected boolean f24982s;

    /* renamed from: s0 */
    protected int f24983s0;

    /* renamed from: t */
    protected boolean f24984t;

    /* renamed from: t0 */
    protected C6191a f24985t0;

    /* renamed from: u */
    protected int f24986u;

    /* renamed from: u0 */
    protected int f24987u0;

    /* renamed from: v */
    protected int f24988v;

    /* renamed from: v0 */
    protected int f24989v0;

    /* renamed from: w */
    protected int f24990w;

    /* renamed from: w0 */
    protected float f24991w0;

    /* renamed from: x */
    protected int f24992x;

    /* renamed from: x0 */
    protected float f24993x0;

    /* renamed from: y */
    protected int f24994y;

    /* renamed from: y0 */
    protected float f24995y0;

    /* renamed from: z */
    protected int f24996z;

    /* renamed from: z0 */
    protected float f24997z0;

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C6168a {

        /* renamed from: a */
        static final /* synthetic */ int[] f24998a;

        static {
            int[] iArr = new int[EnumC6192b.values().length];
            f24998a = iArr;
            try {
                iArr[EnumC6192b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24998a[EnumC6192b.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24998a[EnumC6192b.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24998a[EnumC6192b.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24998a[EnumC6192b.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24998a[EnumC6192b.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f24998a[EnumC6192b.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f24998a[EnumC6192b.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f24998a[EnumC6192b.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f24998a[EnumC6192b.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f24998a[EnumC6192b.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f24998a[EnumC6192b.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$b */
    /* loaded from: classes.dex */
    public class C6169b extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f24999a;

        C6169b(boolean z) {
            SmartRefreshLayout.this = r1;
            this.f24999a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.f24999a);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$c */
    /* loaded from: classes.dex */
    public class C6170c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f25001a;

        C6170c(boolean z) {
            SmartRefreshLayout.this = r1;
            this.f25001a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.f24926J0 = System.currentTimeMillis();
                SmartRefreshLayout.this.m5145F(EnumC6192b.Refreshing);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                AbstractC6203g abstractC6203g = smartRefreshLayout.f24961h0;
                if (abstractC6203g != null) {
                    if (this.f25001a) {
                        abstractC6203g.mo5089g(smartRefreshLayout);
                    }
                } else if (smartRefreshLayout.f24965j0 == null) {
                    smartRefreshLayout.m5114x(3000);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                AbstractC6185a abstractC6185a = smartRefreshLayout2.f24912B0;
                if (abstractC6185a != null) {
                    float f = smartRefreshLayout2.f24991w0;
                    if (f < 10.0f) {
                        f *= smartRefreshLayout2.f24979q0;
                    }
                    abstractC6185a.mo5067o(smartRefreshLayout2, smartRefreshLayout2.f24979q0, (int) f);
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                AbstractC6202f abstractC6202f = smartRefreshLayout3.f24965j0;
                if (abstractC6202f == null || !(smartRefreshLayout3.f24912B0 instanceof AbstractC6188d)) {
                    return;
                }
                if (this.f25001a) {
                    abstractC6202f.mo5089g(smartRefreshLayout3);
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                float f2 = smartRefreshLayout4.f24991w0;
                if (f2 < 10.0f) {
                    f2 *= smartRefreshLayout4.f24979q0;
                }
                smartRefreshLayout4.f24965j0.m5097c((AbstractC6188d) smartRefreshLayout4.f24912B0, smartRefreshLayout4.f24979q0, (int) f2);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$d */
    /* loaded from: classes.dex */
    public class C6171d extends AnimatorListenerAdapter {
        C6171d() {
            SmartRefreshLayout.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            EnumC6192b enumC6192b;
            EnumC6192b enumC6192b2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f24946T0 = null;
                if (smartRefreshLayout.f24956f == 0 && (enumC6192b = smartRefreshLayout.f24922H0) != (enumC6192b2 = EnumC6192b.None) && !enumC6192b.isOpening && !enumC6192b.isDragging) {
                    smartRefreshLayout.m5145F(enumC6192b2);
                    return;
                }
                EnumC6192b enumC6192b3 = smartRefreshLayout.f24922H0;
                if (enumC6192b3 == smartRefreshLayout.f24924I0) {
                    return;
                }
                smartRefreshLayout.setViceState(enumC6192b3);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$e */
    /* loaded from: classes.dex */
    public class C6172e implements ValueAnimator.AnimatorUpdateListener {
        C6172e() {
            SmartRefreshLayout.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout.this.f24920G0.mo5107d(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$f */
    /* loaded from: classes.dex */
    public class RunnableC6173f implements Runnable {
        RunnableC6173f() {
            SmartRefreshLayout.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            AbstractC6201e abstractC6201e = smartRefreshLayout.f24963i0;
            if (abstractC6201e != null) {
                abstractC6201e.mo5098p(smartRefreshLayout);
            } else if (smartRefreshLayout.f24965j0 == null) {
                smartRefreshLayout.m5119s(GSYVideoView.CHANGE_DELAY_TIME);
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            AbstractC6202f abstractC6202f = smartRefreshLayout2.f24965j0;
            if (abstractC6202f != null) {
                abstractC6202f.mo5098p(smartRefreshLayout2);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$g */
    /* loaded from: classes.dex */
    public class RunnableC6174g implements Runnable {

        /* renamed from: a */
        int f25006a = 0;

        /* renamed from: b */
        final /* synthetic */ int f25007b;

        /* renamed from: c */
        final /* synthetic */ Boolean f25008c;

        /* renamed from: d */
        final /* synthetic */ boolean f25009d;

        RunnableC6174g(int i, Boolean bool, boolean z) {
            SmartRefreshLayout.this = r1;
            this.f25007b = i;
            this.f25008c = bool;
            this.f25009d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.f25006a;
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
            if (i == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                EnumC6192b enumC6192b = smartRefreshLayout.f24922H0;
                EnumC6192b enumC6192b2 = EnumC6192b.None;
                if (enumC6192b == enumC6192b2 && smartRefreshLayout.f24924I0 == EnumC6192b.Refreshing) {
                    smartRefreshLayout.f24924I0 = enumC6192b2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.f24946T0;
                    if (valueAnimator != null && enumC6192b.isHeader && (enumC6192b.isDragging || enumC6192b == EnumC6192b.RefreshReleased)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.f24946T0.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.f24946T0 = null;
                        if (smartRefreshLayout2.f24920G0.mo5109b(0) == null) {
                            SmartRefreshLayout.this.m5145F(enumC6192b2);
                        } else {
                            SmartRefreshLayout.this.m5145F(EnumC6192b.PullDownCanceled);
                        }
                    } else if (enumC6192b == EnumC6192b.Refreshing && smartRefreshLayout.f24912B0 != null && smartRefreshLayout.f24916D0 != null) {
                        this.f25006a = i + 1;
                        smartRefreshLayout.f24918F0.postDelayed(this, this.f25007b);
                        SmartRefreshLayout.this.m5145F(EnumC6192b.RefreshFinish);
                        if (this.f25008c == Boolean.FALSE) {
                            SmartRefreshLayout.this.m5139L(false);
                        }
                    }
                }
                if (this.f25008c != Boolean.TRUE) {
                    return;
                }
                SmartRefreshLayout.this.m5139L(true);
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int mo5071g = smartRefreshLayout3.f24912B0.mo5071g(smartRefreshLayout3, this.f25009d);
            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
            AbstractC6202f abstractC6202f = smartRefreshLayout4.f24965j0;
            if (abstractC6202f != null) {
                AbstractC6185a abstractC6185a = smartRefreshLayout4.f24912B0;
                if (abstractC6185a instanceof AbstractC6188d) {
                    abstractC6202f.m5095h((AbstractC6188d) abstractC6185a, this.f25009d);
                }
            }
            if (mo5071g >= Integer.MAX_VALUE) {
                return;
            }
            SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
            if (smartRefreshLayout5.f24980r || smartRefreshLayout5.f24971m0) {
                long currentTimeMillis = System.currentTimeMillis();
                SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                if (smartRefreshLayout6.f24980r) {
                    float f = smartRefreshLayout6.f24974o;
                    smartRefreshLayout6.f24970m = f;
                    smartRefreshLayout6.f24960h = 0;
                    smartRefreshLayout6.f24980r = false;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout6.f24972n, (f + smartRefreshLayout6.f24956f) - (smartRefreshLayout6.f24954e * 2), 0));
                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout7.f24972n, smartRefreshLayout7.f24974o + smartRefreshLayout7.f24956f, 0));
                }
                SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                if (smartRefreshLayout8.f24971m0) {
                    smartRefreshLayout8.f24969l0 = 0;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout8.f24972n, smartRefreshLayout8.f24974o, 0));
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    smartRefreshLayout9.f24971m0 = false;
                    smartRefreshLayout9.f24960h = 0;
                }
            }
            SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
            int i2 = smartRefreshLayout10.f24956f;
            if (i2 <= 0) {
                if (i2 < 0) {
                    smartRefreshLayout10.m5124i(0, mo5071g, smartRefreshLayout10.f24915D, smartRefreshLayout10.f24964j);
                    return;
                }
                smartRefreshLayout10.f24920G0.mo5107d(0, false);
                SmartRefreshLayout.this.f24920G0.mo5105f(EnumC6192b.None);
                return;
            }
            ValueAnimator m5124i = smartRefreshLayout10.m5124i(0, mo5071g, smartRefreshLayout10.f24915D, smartRefreshLayout10.f24964j);
            SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
            if (smartRefreshLayout11.f24947U) {
                animatorUpdateListener = smartRefreshLayout11.f24916D0.mo5058g(smartRefreshLayout11.f24956f);
            }
            if (m5124i == null || animatorUpdateListener == null) {
                return;
            }
            m5124i.addUpdateListener(animatorUpdateListener);
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h */
    /* loaded from: classes.dex */
    public class RunnableC6175h implements Runnable {

        /* renamed from: a */
        int f25011a = 0;

        /* renamed from: b */
        final /* synthetic */ int f25012b;

        /* renamed from: c */
        final /* synthetic */ boolean f25013c;

        /* renamed from: d */
        final /* synthetic */ boolean f25014d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a */
        /* loaded from: classes.dex */
        public class RunnableC6176a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ int f25016a;

            /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a$a */
            /* loaded from: classes.dex */
            class C6177a extends AnimatorListenerAdapter {
                C6177a() {
                    RunnableC6176a.this = r1;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (animator == null || animator.getDuration() != 0) {
                        RunnableC6175h runnableC6175h = RunnableC6175h.this;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.f24938P0 = false;
                        if (runnableC6175h.f25013c) {
                            smartRefreshLayout.m5139L(true);
                        }
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.f24922H0 != EnumC6192b.LoadFinish) {
                            return;
                        }
                        smartRefreshLayout2.m5145F(EnumC6192b.None);
                    }
                }
            }

            RunnableC6176a(int i) {
                RunnableC6175h.this = r1;
                this.f25016a = i;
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
                if (!smartRefreshLayout.f24945T || this.f25016a >= 0) {
                    animatorUpdateListener = null;
                } else {
                    animatorUpdateListener = smartRefreshLayout.f24916D0.mo5058g(smartRefreshLayout.f24956f);
                    if (animatorUpdateListener != null) {
                        animatorUpdateListener.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                }
                C6177a c6177a = new C6177a();
                RunnableC6175h runnableC6175h = RunnableC6175h.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i = smartRefreshLayout2.f24956f;
                if (i <= 0) {
                    if (animatorUpdateListener != null || i == 0) {
                        ValueAnimator valueAnimator2 = smartRefreshLayout2.f24946T0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.setDuration(0L);
                            SmartRefreshLayout.this.f24946T0.cancel();
                            SmartRefreshLayout.this.f24946T0 = null;
                        }
                        SmartRefreshLayout.this.f24920G0.mo5107d(0, false);
                        SmartRefreshLayout.this.f24920G0.mo5105f(EnumC6192b.None);
                    } else if (runnableC6175h.f25013c && smartRefreshLayout2.f24933N) {
                        int i2 = smartRefreshLayout2.f24983s0;
                        if (i < (-i2)) {
                            valueAnimator = smartRefreshLayout2.f24920G0.mo5109b(-i2);
                            if (valueAnimator != null) {
                                valueAnimator.addListener(c6177a);
                                return;
                            } else {
                                c6177a.onAnimationEnd(null);
                                return;
                            }
                        }
                        smartRefreshLayout2.m5145F(EnumC6192b.None);
                    }
                    valueAnimator = null;
                    if (valueAnimator != null) {
                    }
                }
                valueAnimator = smartRefreshLayout2.f24920G0.mo5109b(0);
                if (valueAnimator != null) {
                }
            }
        }

        RunnableC6175h(int i, boolean z, boolean z2) {
            SmartRefreshLayout.this = r1;
            this.f25012b = i;
            this.f25013c = z;
            this.f25014d = z2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x00b0, code lost:
            if (r6.f24916D0.mo5057h() != false) goto L49;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            int i = this.f25011a;
            long j = 0;
            boolean z = true;
            if (i == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                EnumC6192b enumC6192b = smartRefreshLayout.f24922H0;
                EnumC6192b enumC6192b2 = EnumC6192b.None;
                if (enumC6192b == enumC6192b2 && smartRefreshLayout.f24924I0 == EnumC6192b.Loading) {
                    smartRefreshLayout.f24924I0 = enumC6192b2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.f24946T0;
                    if (valueAnimator != null && ((enumC6192b.isDragging || enumC6192b == EnumC6192b.LoadReleased) && enumC6192b.isFooter)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.f24946T0.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.f24946T0 = null;
                        if (smartRefreshLayout2.f24920G0.mo5109b(0) == null) {
                            SmartRefreshLayout.this.m5145F(enumC6192b2);
                        } else {
                            SmartRefreshLayout.this.m5145F(EnumC6192b.PullUpCanceled);
                        }
                    } else if (enumC6192b == EnumC6192b.Loading && smartRefreshLayout.f24914C0 != null && smartRefreshLayout.f24916D0 != null) {
                        this.f25011a = i + 1;
                        smartRefreshLayout.f24918F0.postDelayed(this, this.f25012b);
                        SmartRefreshLayout.this.m5145F(EnumC6192b.LoadFinish);
                        return;
                    }
                }
                if (!this.f25013c) {
                    return;
                }
                SmartRefreshLayout.this.m5139L(true);
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int mo5071g = smartRefreshLayout3.f24914C0.mo5071g(smartRefreshLayout3, this.f25014d);
            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
            AbstractC6202f abstractC6202f = smartRefreshLayout4.f24965j0;
            if (abstractC6202f != null) {
                AbstractC6185a abstractC6185a = smartRefreshLayout4.f24914C0;
                if (abstractC6185a instanceof AbstractC6187c) {
                    abstractC6202f.m5094k((AbstractC6187c) abstractC6185a, this.f25014d);
                }
            }
            if (mo5071g >= Integer.MAX_VALUE) {
                return;
            }
            if (this.f25013c) {
                SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                if (smartRefreshLayout5.f24933N) {
                    if (smartRefreshLayout5.f24956f < 0) {
                    }
                }
            }
            z = false;
            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
            int i2 = smartRefreshLayout6.f24956f;
            int max = i2 - (z ? Math.max(i2, -smartRefreshLayout6.f24983s0) : 0);
            SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
            if (smartRefreshLayout7.f24980r || smartRefreshLayout7.f24971m0) {
                long currentTimeMillis = System.currentTimeMillis();
                SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                if (smartRefreshLayout8.f24980r) {
                    float f = smartRefreshLayout8.f24974o;
                    smartRefreshLayout8.f24970m = f;
                    smartRefreshLayout8.f24960h = smartRefreshLayout8.f24956f - max;
                    smartRefreshLayout8.f24980r = false;
                    float f2 = smartRefreshLayout8.f24931M ? max : 0;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout8.f24972n, f + f2 + (smartRefreshLayout8.f24954e * 2), 0));
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout9.f24972n, smartRefreshLayout9.f24974o + f2, 0));
                }
                SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                if (smartRefreshLayout10.f24971m0) {
                    smartRefreshLayout10.f24969l0 = 0;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout10.f24972n, smartRefreshLayout10.f24974o, 0));
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    smartRefreshLayout11.f24971m0 = false;
                    smartRefreshLayout11.f24960h = 0;
                }
            }
            Handler handler = SmartRefreshLayout.this.f24918F0;
            RunnableC6176a runnableC6176a = new RunnableC6176a(max);
            if (SmartRefreshLayout.this.f24956f < 0) {
                j = mo5071g;
            }
            handler.postDelayed(runnableC6176a, j);
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$i */
    /* loaded from: classes.dex */
    public class RunnableC6178i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ float f25019a;

        /* renamed from: b */
        final /* synthetic */ int f25020b;

        /* renamed from: c */
        final /* synthetic */ boolean f25021c;

        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$i$a */
        /* loaded from: classes.dex */
        class C6179a implements ValueAnimator.AnimatorUpdateListener {
            C6179a() {
                RunnableC6178i.this = r1;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.f24946T0 == null || smartRefreshLayout.f24912B0 == null) {
                    return;
                }
                smartRefreshLayout.f24920G0.mo5107d(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
            }
        }

        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$i$b */
        /* loaded from: classes.dex */
        class C6180b extends AnimatorListenerAdapter {
            C6180b() {
                RunnableC6178i.this = r1;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f24946T0 = null;
                    if (smartRefreshLayout.f24912B0 == null) {
                        smartRefreshLayout.f24920G0.mo5105f(EnumC6192b.None);
                        return;
                    }
                    EnumC6192b enumC6192b = smartRefreshLayout.f24922H0;
                    EnumC6192b enumC6192b2 = EnumC6192b.ReleaseToRefresh;
                    if (enumC6192b != enumC6192b2) {
                        smartRefreshLayout.f24920G0.mo5105f(enumC6192b2);
                    }
                    RunnableC6178i runnableC6178i = RunnableC6178i.this;
                    SmartRefreshLayout.this.setStateRefreshing(!runnableC6178i.f25021c);
                }
            }
        }

        RunnableC6178i(float f, int i, boolean z) {
            SmartRefreshLayout.this = r1;
            this.f25019a = f;
            this.f25020b = i;
            this.f25021c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f24924I0 != EnumC6192b.Refreshing) {
                return;
            }
            ValueAnimator valueAnimator = smartRefreshLayout.f24946T0;
            if (valueAnimator != null) {
                valueAnimator.setDuration(0L);
                SmartRefreshLayout.this.f24946T0.cancel();
                SmartRefreshLayout.this.f24946T0 = null;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            smartRefreshLayout2.f24972n = smartRefreshLayout2.getMeasuredWidth() / 2.0f;
            SmartRefreshLayout.this.f24920G0.mo5105f(EnumC6192b.PullDownToRefresh);
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int i = smartRefreshLayout3.f24979q0;
            float f = i == 0 ? smartRefreshLayout3.f24995y0 : i;
            float f2 = this.f25019a;
            if (f2 < 10.0f) {
                f2 *= f;
            }
            smartRefreshLayout3.f24946T0 = ValueAnimator.ofInt(smartRefreshLayout3.f24956f, (int) f2);
            SmartRefreshLayout.this.f24946T0.setDuration(this.f25020b);
            SmartRefreshLayout.this.f24946T0.setInterpolator(new animationInterpolatorC6209b(animationInterpolatorC6209b.f25111a));
            SmartRefreshLayout.this.f24946T0.addUpdateListener(new C6179a());
            SmartRefreshLayout.this.f24946T0.addListener(new C6180b());
            SmartRefreshLayout.this.f24946T0.start();
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$j */
    /* loaded from: classes.dex */
    public class RunnableC6181j implements Runnable {

        /* renamed from: c */
        int f25027c;

        /* renamed from: f */
        float f25030f;

        /* renamed from: a */
        int f25025a = 0;

        /* renamed from: b */
        int f25026b = 10;

        /* renamed from: e */
        float f25029e = 0.0f;

        /* renamed from: d */
        long f25028d = AnimationUtils.currentAnimationTimeMillis();

        RunnableC6181j(float f, int i) {
            SmartRefreshLayout.this = r4;
            this.f25030f = f;
            this.f25027c = i;
            r4.f24918F0.postDelayed(this, this.f25026b);
            r4.f24920G0.mo5105f(f > 0.0f ? EnumC6192b.PullDownToRefresh : EnumC6192b.PullUpToLoad);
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
            AbstractC6189e abstractC6189e;
            EnumC6192b enumC6192b;
            SmartRefreshLayout smartRefreshLayout;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            if (smartRefreshLayout2.f24944S0 != this || smartRefreshLayout2.f24922H0.isFinishing) {
                return;
            }
            if (Math.abs(smartRefreshLayout2.f24956f) < Math.abs(this.f25027c)) {
                d = this.f25030f;
                d2 = 0.949999988079071d;
            } else if (this.f25027c != 0) {
                d = this.f25030f;
                d2 = 0.44999998807907104d;
            } else {
                d = this.f25030f;
                d2 = 0.8500000238418579d;
            }
            this.f25025a = this.f25025a + 1;
            this.f25030f = (float) (d * Math.pow(d2, i * 2));
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f = this.f25030f * ((((float) (currentAnimationTimeMillis - this.f25028d)) * 1.0f) / 1000.0f);
            if (Math.abs(f) >= 1.0f) {
                this.f25028d = currentAnimationTimeMillis;
                float f2 = this.f25029e + f;
                this.f25029e = f2;
                SmartRefreshLayout.this.m5146E(f2);
                SmartRefreshLayout.this.f24918F0.postDelayed(this, this.f25026b);
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            EnumC6192b enumC6192b2 = smartRefreshLayout3.f24924I0;
            boolean z = enumC6192b2.isDragging;
            if (!z || !enumC6192b2.isHeader) {
                if (z && enumC6192b2.isFooter) {
                    abstractC6189e = smartRefreshLayout3.f24920G0;
                    enumC6192b = EnumC6192b.PullUpCanceled;
                }
                smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f24944S0 = null;
                if (Math.abs(smartRefreshLayout.f24956f) >= Math.abs(this.f25027c)) {
                    return;
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                smartRefreshLayout4.m5124i(this.f25027c, 0, smartRefreshLayout4.f24915D, Math.min(Math.max((int) animationInterpolatorC6209b.m5078i(Math.abs(SmartRefreshLayout.this.f24956f - this.f25027c)), 30), 100) * 10);
                return;
            }
            abstractC6189e = smartRefreshLayout3.f24920G0;
            enumC6192b = EnumC6192b.PullDownCanceled;
            abstractC6189e.mo5105f(enumC6192b);
            smartRefreshLayout = SmartRefreshLayout.this;
            smartRefreshLayout.f24944S0 = null;
            if (Math.abs(smartRefreshLayout.f24956f) >= Math.abs(this.f25027c)) {
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$k */
    /* loaded from: classes.dex */
    public class RunnableC6182k implements Runnable {

        /* renamed from: a */
        int f25032a;

        /* renamed from: d */
        float f25035d;

        /* renamed from: b */
        int f25033b = 0;

        /* renamed from: c */
        int f25034c = 10;

        /* renamed from: e */
        float f25036e = 0.98f;

        /* renamed from: f */
        long f25037f = 0;

        /* renamed from: g */
        long f25038g = AnimationUtils.currentAnimationTimeMillis();

        RunnableC6182k(float f) {
            SmartRefreshLayout.this = r3;
            this.f25035d = f;
            this.f25032a = r3.f24956f;
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x0057, code lost:
            if (r0.f24956f > r0.f24979q0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0049, code lost:
            if (r0.f24956f >= (-r0.f24983s0)) goto L45;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Runnable m5111a() {
            EnumC6192b enumC6192b;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            EnumC6192b enumC6192b2 = smartRefreshLayout.f24922H0;
            if (enumC6192b2.isFinishing) {
                return null;
            }
            if (smartRefreshLayout.f24956f != 0) {
                if (enumC6192b2.isOpening || (smartRefreshLayout.f24952c0 && smartRefreshLayout.f24933N && smartRefreshLayout.f24953d0 && smartRefreshLayout.m5148C(smartRefreshLayout.f24923I))) {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.f24922H0 == EnumC6192b.Loading || (smartRefreshLayout2.f24952c0 && smartRefreshLayout2.f24933N && smartRefreshLayout2.f24953d0 && smartRefreshLayout2.m5148C(smartRefreshLayout2.f24923I))) {
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    }
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (smartRefreshLayout4.f24922H0 == EnumC6192b.Refreshing) {
                    }
                }
                int i = 0;
                int i2 = SmartRefreshLayout.this.f24956f;
                float f = this.f25035d;
                int i3 = i2;
                while (true) {
                    if (i2 * i3 <= 0) {
                        break;
                    }
                    i++;
                    f = (float) (f * Math.pow(this.f25036e, (this.f25034c * i) / 10.0f));
                    float f2 = ((this.f25034c * 1.0f) / 1000.0f) * f;
                    if (Math.abs(f2) < 1.0f) {
                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                        EnumC6192b enumC6192b3 = smartRefreshLayout5.f24922H0;
                        if (!enumC6192b3.isOpening || ((enumC6192b3 == (enumC6192b = EnumC6192b.Refreshing) && i3 > smartRefreshLayout5.f24979q0) || (enumC6192b3 != enumC6192b && i3 < (-smartRefreshLayout5.f24983s0)))) {
                            return null;
                        }
                    } else {
                        i3 = (int) (i3 + f2);
                    }
                }
            }
            this.f25037f = AnimationUtils.currentAnimationTimeMillis();
            SmartRefreshLayout.this.f24918F0.postDelayed(this, this.f25034c);
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f24944S0 != this || smartRefreshLayout.f24922H0.isFinishing) {
                return;
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float pow = (float) (this.f25035d * Math.pow(this.f25036e, ((float) (currentAnimationTimeMillis - this.f25037f)) / (1000.0f / this.f25034c)));
            this.f25035d = pow;
            float f = pow * ((((float) (currentAnimationTimeMillis - this.f25038g)) * 1.0f) / 1000.0f);
            if (Math.abs(f) <= 1.0f) {
                SmartRefreshLayout.this.f24944S0 = null;
                return;
            }
            this.f25038g = currentAnimationTimeMillis;
            int i = (int) (this.f25032a + f);
            this.f25032a = i;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            if (smartRefreshLayout2.f24956f * i > 0) {
                smartRefreshLayout2.f24920G0.mo5107d(i, true);
                SmartRefreshLayout.this.f24918F0.postDelayed(this, this.f25034c);
                return;
            }
            smartRefreshLayout2.f24944S0 = null;
            smartRefreshLayout2.f24920G0.mo5107d(0, true);
            animationInterpolatorC6209b.m5083d(SmartRefreshLayout.this.f24916D0.mo5055j(), (int) (-this.f25035d));
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            if (!smartRefreshLayout3.f24938P0 || f <= 0.0f) {
                return;
            }
            smartRefreshLayout3.f24938P0 = false;
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$l */
    /* loaded from: classes.dex */
    public static class C6183l extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f25040a;

        /* renamed from: b */
        public C6193c f25041b;

        public C6183l(int i, int i2) {
            super(i, i2);
            this.f25040a = 0;
            this.f25041b = null;
        }

        public C6183l(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f25040a = 0;
            this.f25041b = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6196c.f25081M);
            this.f25040a = obtainStyledAttributes.getColor(C6196c.f25082N, this.f25040a);
            int i = C6196c.f25083O;
            if (obtainStyledAttributes.hasValue(i)) {
                this.f25041b = C6193c.f25063f[obtainStyledAttributes.getInt(i, C6193c.f25058a.f25064g)];
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$m */
    /* loaded from: classes.dex */
    public class C6184m implements AbstractC6189e {
        public C6184m() {
            SmartRefreshLayout.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6189e
        /* renamed from: a */
        public AbstractC6189e mo5110a() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f24922H0 == EnumC6192b.TwoLevel) {
                smartRefreshLayout.f24920G0.mo5105f(EnumC6192b.TwoLevelFinish);
                if (SmartRefreshLayout.this.f24956f == 0) {
                    mo5107d(0, false);
                    SmartRefreshLayout.this.m5145F(EnumC6192b.None);
                } else {
                    mo5109b(0).setDuration(SmartRefreshLayout.this.f24962i);
                }
            }
            return this;
        }

        @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6189e
        /* renamed from: b */
        public ValueAnimator mo5109b(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.m5124i(i, 0, smartRefreshLayout.f24915D, smartRefreshLayout.f24964j);
        }

        @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6189e
        /* renamed from: c */
        public AbstractC6190f mo5108c() {
            return SmartRefreshLayout.this;
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
        @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6189e
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public AbstractC6189e mo5107d(int i, boolean z) {
            int i2;
            int i3;
            AbstractC6202f abstractC6202f;
            AbstractC6202f abstractC6202f2;
            int i4;
            boolean z2;
            AbstractC6185a abstractC6185a;
            AbstractC6185a abstractC6185a2;
            AbstractC6189e abstractC6189e;
            EnumC6192b enumC6192b;
            AbstractC6185a abstractC6185a3;
            AbstractC6185a abstractC6185a4;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f24956f != i || (((abstractC6185a3 = smartRefreshLayout.f24912B0) != null && abstractC6185a3.mo5072e()) || ((abstractC6185a4 = SmartRefreshLayout.this.f24914C0) != null && abstractC6185a4.mo5072e()))) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i5 = smartRefreshLayout2.f24956f;
                smartRefreshLayout2.f24956f = i;
                if (z) {
                    EnumC6192b enumC6192b2 = smartRefreshLayout2.f24924I0;
                    if (enumC6192b2.isDragging || enumC6192b2.isOpening) {
                        float f = i;
                        float f2 = smartRefreshLayout2.f24995y0;
                        if (f2 < 10.0f) {
                            f2 *= smartRefreshLayout2.f24979q0;
                        }
                        if (f <= f2) {
                            float f3 = -i;
                            float f4 = smartRefreshLayout2.f24997z0;
                            if (f4 < 10.0f) {
                                f4 *= smartRefreshLayout2.f24983s0;
                            }
                            if (f3 > f4 && !smartRefreshLayout2.f24952c0) {
                                abstractC6189e = smartRefreshLayout2.f24920G0;
                                enumC6192b = EnumC6192b.ReleaseToLoad;
                            } else if (i < 0 && !smartRefreshLayout2.f24952c0) {
                                abstractC6189e = smartRefreshLayout2.f24920G0;
                                enumC6192b = EnumC6192b.PullUpToLoad;
                            } else if (i > 0) {
                                abstractC6189e = smartRefreshLayout2.f24920G0;
                                enumC6192b = EnumC6192b.PullDownToRefresh;
                            }
                            abstractC6189e.mo5105f(enumC6192b);
                        } else if (smartRefreshLayout2.f24922H0 != EnumC6192b.ReleaseToTwoLevel) {
                            abstractC6189e = smartRefreshLayout2.f24920G0;
                            enumC6192b = EnumC6192b.ReleaseToRefresh;
                            abstractC6189e.mo5105f(enumC6192b);
                        }
                    }
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                if (smartRefreshLayout3.f24916D0 != null) {
                    if (i >= 0) {
                        if (smartRefreshLayout3.m5147D(smartRefreshLayout3.f24929L, smartRefreshLayout3.f24912B0)) {
                            i4 = i;
                        } else if (i5 < 0) {
                            i4 = 0;
                        }
                        z2 = true;
                        if (i <= 0) {
                            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                            if (smartRefreshLayout4.m5147D(smartRefreshLayout4.f24931M, smartRefreshLayout4.f24914C0)) {
                                i4 = i;
                            } else if (i5 > 0) {
                                i4 = 0;
                            }
                            z2 = true;
                        }
                        if (z2) {
                            SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                            smartRefreshLayout5.f24916D0.mo5060e(i4, smartRefreshLayout5.f24990w, smartRefreshLayout5.f24992x);
                            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                            if (smartRefreshLayout6.f24952c0 && smartRefreshLayout6.f24953d0 && smartRefreshLayout6.f24933N) {
                                AbstractC6185a abstractC6185a5 = smartRefreshLayout6.f24914C0;
                                if ((abstractC6185a5 instanceof AbstractC6187c) && abstractC6185a5.getSpinnerStyle() == C6193c.f25058a) {
                                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                                    if (smartRefreshLayout7.m5148C(smartRefreshLayout7.f24923I)) {
                                        SmartRefreshLayout.this.f24914C0.getView().setTranslationY(Math.max(0, i4));
                                    }
                                }
                            }
                            SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                            boolean z3 = (smartRefreshLayout8.f24925J && (abstractC6185a2 = smartRefreshLayout8.f24912B0) != null && abstractC6185a2.getSpinnerStyle() == C6193c.f25060c) || SmartRefreshLayout.this.f24928K0 != 0;
                            SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                            boolean z4 = (smartRefreshLayout9.f24927K && (abstractC6185a = smartRefreshLayout9.f24914C0) != null && abstractC6185a.getSpinnerStyle() == C6193c.f25060c) || SmartRefreshLayout.this.f24930L0 != 0;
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
                if ((i >= 0 || i5 > 0) && SmartRefreshLayout.this.f24912B0 != null) {
                    int max = Math.max(i, 0);
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    int i6 = smartRefreshLayout10.f24979q0;
                    float f5 = smartRefreshLayout10.f24991w0;
                    if (f5 < 10.0f) {
                        f5 *= i6;
                    }
                    int i7 = (int) f5;
                    float f6 = max * 1.0f;
                    float f7 = smartRefreshLayout10.f24995y0;
                    if (f7 < 10.0f) {
                        f7 *= i6;
                    }
                    float f8 = f6 / f7;
                    if (smartRefreshLayout10.m5148C(smartRefreshLayout10.f24921H) || (SmartRefreshLayout.this.f24922H0 == EnumC6192b.RefreshFinish && !z)) {
                        SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                        if (i5 != smartRefreshLayout11.f24956f) {
                            if (smartRefreshLayout11.f24912B0.getSpinnerStyle() == C6193c.f25058a) {
                                SmartRefreshLayout.this.f24912B0.getView().setTranslationY(SmartRefreshLayout.this.f24956f);
                                SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                                if (smartRefreshLayout12.f24928K0 != 0 && smartRefreshLayout12.f24917E0 != null && !smartRefreshLayout12.m5147D(smartRefreshLayout12.f24929L, smartRefreshLayout12.f24912B0)) {
                                    smartRefreshLayout2.invalidate();
                                }
                            } else if (SmartRefreshLayout.this.f24912B0.getSpinnerStyle().f25066i) {
                                View view = SmartRefreshLayout.this.f24912B0.getView();
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : SmartRefreshLayout.f24908d;
                                view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((SmartRefreshLayout.this.f24956f - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                                int i8 = marginLayoutParams.leftMargin;
                                int i9 = marginLayoutParams.topMargin + SmartRefreshLayout.this.f24987u0;
                                view.layout(i8, i9, view.getMeasuredWidth() + i8, view.getMeasuredHeight() + i9);
                            }
                            i2 = i7;
                            i3 = i6;
                            SmartRefreshLayout.this.f24912B0.mo5070i(z, f8, max, i6, i2);
                        } else {
                            i2 = i7;
                            i3 = i6;
                        }
                        if (z && SmartRefreshLayout.this.f24912B0.mo5072e()) {
                            int i10 = (int) SmartRefreshLayout.this.f24972n;
                            int width = smartRefreshLayout2.getWidth();
                            SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                            smartRefreshLayout13.f24912B0.mo5073d(smartRefreshLayout13.f24972n / (width == 0 ? 1 : width), i10, width);
                        }
                    } else {
                        i2 = i7;
                        i3 = i6;
                    }
                    SmartRefreshLayout smartRefreshLayout14 = SmartRefreshLayout.this;
                    if (i5 != smartRefreshLayout14.f24956f && (abstractC6202f = smartRefreshLayout14.f24965j0) != null) {
                        AbstractC6185a abstractC6185a6 = smartRefreshLayout14.f24912B0;
                        if (abstractC6185a6 instanceof AbstractC6188d) {
                            abstractC6202f.m5096f((AbstractC6188d) abstractC6185a6, z, f8, max, i3, i2);
                        }
                    }
                }
                if ((i <= 0 || i5 < 0) && SmartRefreshLayout.this.f24914C0 != null) {
                    int i11 = -Math.min(i, 0);
                    SmartRefreshLayout smartRefreshLayout15 = SmartRefreshLayout.this;
                    int i12 = smartRefreshLayout15.f24983s0;
                    float f9 = smartRefreshLayout15.f24993x0;
                    if (f9 < 10.0f) {
                        f9 *= i12;
                    }
                    int i13 = (int) f9;
                    float f10 = i11 * 1.0f;
                    float f11 = smartRefreshLayout15.f24997z0;
                    if (f11 < 10.0f) {
                        f11 *= i12;
                    }
                    float f12 = f10 / f11;
                    if (smartRefreshLayout15.m5148C(smartRefreshLayout15.f24923I) || (SmartRefreshLayout.this.f24922H0 == EnumC6192b.LoadFinish && !z)) {
                        SmartRefreshLayout smartRefreshLayout16 = SmartRefreshLayout.this;
                        if (i5 != smartRefreshLayout16.f24956f) {
                            if (smartRefreshLayout16.f24914C0.getSpinnerStyle() == C6193c.f25058a) {
                                SmartRefreshLayout.this.f24914C0.getView().setTranslationY(SmartRefreshLayout.this.f24956f);
                                SmartRefreshLayout smartRefreshLayout17 = SmartRefreshLayout.this;
                                if (smartRefreshLayout17.f24930L0 != 0 && smartRefreshLayout17.f24917E0 != null && !smartRefreshLayout17.m5147D(smartRefreshLayout17.f24931M, smartRefreshLayout17.f24914C0)) {
                                    smartRefreshLayout2.invalidate();
                                }
                            } else if (SmartRefreshLayout.this.f24914C0.getSpinnerStyle().f25066i) {
                                View view2 = SmartRefreshLayout.this.f24914C0.getView();
                                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : SmartRefreshLayout.f24908d;
                                view2.measure(View.MeasureSpec.makeMeasureSpec(view2.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(((-SmartRefreshLayout.this.f24956f) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0), 1073741824));
                                int i14 = marginLayoutParams2.leftMargin;
                                int measuredHeight = (marginLayoutParams2.topMargin + smartRefreshLayout2.getMeasuredHeight()) - SmartRefreshLayout.this.f24989v0;
                                view2.layout(i14, measuredHeight - view2.getMeasuredHeight(), view2.getMeasuredWidth() + i14, measuredHeight);
                            }
                            SmartRefreshLayout.this.f24914C0.mo5070i(z, f12, i11, i12, i13);
                        }
                        if (z && SmartRefreshLayout.this.f24914C0.mo5072e()) {
                            int i15 = (int) SmartRefreshLayout.this.f24972n;
                            int width2 = smartRefreshLayout2.getWidth();
                            SmartRefreshLayout smartRefreshLayout18 = SmartRefreshLayout.this;
                            smartRefreshLayout18.f24914C0.mo5073d(smartRefreshLayout18.f24972n / (width2 == 0 ? 1 : width2), i15, width2);
                        }
                    }
                    SmartRefreshLayout smartRefreshLayout19 = SmartRefreshLayout.this;
                    if (i5 != smartRefreshLayout19.f24956f && (abstractC6202f2 = smartRefreshLayout19.f24965j0) != null) {
                        AbstractC6185a abstractC6185a7 = smartRefreshLayout19.f24914C0;
                        if (abstractC6185a7 instanceof AbstractC6187c) {
                            abstractC6202f2.m5092m((AbstractC6187c) abstractC6185a7, z, f12, i11, i12, i13);
                        }
                    }
                }
                return this;
            }
            return this;
        }

        @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6189e
        /* renamed from: e */
        public AbstractC6189e mo5106e(AbstractC6185a abstractC6185a, int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f24917E0 == null && i != 0) {
                smartRefreshLayout.f24917E0 = new Paint();
            }
            if (abstractC6185a.equals(SmartRefreshLayout.this.f24912B0)) {
                SmartRefreshLayout.this.f24928K0 = i;
            } else if (abstractC6185a.equals(SmartRefreshLayout.this.f24914C0)) {
                SmartRefreshLayout.this.f24930L0 = i;
            }
            return this;
        }

        @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6189e
        /* renamed from: f */
        public AbstractC6189e mo5105f(EnumC6192b enumC6192b) {
            SmartRefreshLayout smartRefreshLayout;
            EnumC6192b enumC6192b2;
            SmartRefreshLayout smartRefreshLayout2;
            EnumC6192b enumC6192b3;
            SmartRefreshLayout smartRefreshLayout3;
            EnumC6192b enumC6192b4;
            switch (C6168a.f24998a[enumC6192b.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    EnumC6192b enumC6192b5 = smartRefreshLayout4.f24922H0;
                    EnumC6192b enumC6192b6 = EnumC6192b.None;
                    if (enumC6192b5 != enumC6192b6 && smartRefreshLayout4.f24956f == 0) {
                        smartRefreshLayout4.m5145F(enumC6192b6);
                        return null;
                    } else if (smartRefreshLayout4.f24956f == 0) {
                        return null;
                    } else {
                        mo5109b(0);
                        return null;
                    }
                case 2:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (smartRefreshLayout5.f24922H0.isOpening || !smartRefreshLayout5.m5148C(smartRefreshLayout5.f24921H)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6192b2 = EnumC6192b.PullDownToRefresh;
                        smartRefreshLayout.setViceState(enumC6192b2);
                        return null;
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    enumC6192b3 = EnumC6192b.PullDownToRefresh;
                    smartRefreshLayout2.m5145F(enumC6192b3);
                    return null;
                case 3:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.m5148C(smartRefreshLayout6.f24923I)) {
                        smartRefreshLayout2 = SmartRefreshLayout.this;
                        EnumC6192b enumC6192b7 = smartRefreshLayout2.f24922H0;
                        if (!enumC6192b7.isOpening && !enumC6192b7.isFinishing && (!smartRefreshLayout2.f24952c0 || !smartRefreshLayout2.f24933N || !smartRefreshLayout2.f24953d0)) {
                            enumC6192b3 = EnumC6192b.PullUpToLoad;
                            smartRefreshLayout2.m5145F(enumC6192b3);
                            return null;
                        }
                    }
                    smartRefreshLayout = SmartRefreshLayout.this;
                    enumC6192b2 = EnumC6192b.PullUpToLoad;
                    smartRefreshLayout.setViceState(enumC6192b2);
                    return null;
                case 4:
                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                    if (smartRefreshLayout7.f24922H0.isOpening || !smartRefreshLayout7.m5148C(smartRefreshLayout7.f24921H)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6192b2 = EnumC6192b.PullDownCanceled;
                        smartRefreshLayout.setViceState(enumC6192b2);
                        return null;
                    }
                    smartRefreshLayout3 = SmartRefreshLayout.this;
                    enumC6192b4 = EnumC6192b.PullDownCanceled;
                    smartRefreshLayout3.m5145F(enumC6192b4);
                    mo5105f(EnumC6192b.None);
                    return null;
                case 5:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.m5148C(smartRefreshLayout8.f24923I)) {
                        smartRefreshLayout3 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout3.f24922H0.isOpening && (!smartRefreshLayout3.f24952c0 || !smartRefreshLayout3.f24933N || !smartRefreshLayout3.f24953d0)) {
                            enumC6192b4 = EnumC6192b.PullUpCanceled;
                            smartRefreshLayout3.m5145F(enumC6192b4);
                            mo5105f(EnumC6192b.None);
                            return null;
                        }
                    }
                    smartRefreshLayout = SmartRefreshLayout.this;
                    enumC6192b2 = EnumC6192b.PullUpCanceled;
                    smartRefreshLayout.setViceState(enumC6192b2);
                    return null;
                case 6:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.f24922H0.isOpening || !smartRefreshLayout9.m5148C(smartRefreshLayout9.f24921H)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6192b2 = EnumC6192b.ReleaseToRefresh;
                        smartRefreshLayout.setViceState(enumC6192b2);
                        return null;
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    enumC6192b3 = EnumC6192b.ReleaseToRefresh;
                    smartRefreshLayout2.m5145F(enumC6192b3);
                    return null;
                case 7:
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    if (smartRefreshLayout10.m5148C(smartRefreshLayout10.f24923I)) {
                        smartRefreshLayout2 = SmartRefreshLayout.this;
                        EnumC6192b enumC6192b8 = smartRefreshLayout2.f24922H0;
                        if (!enumC6192b8.isOpening && !enumC6192b8.isFinishing && (!smartRefreshLayout2.f24952c0 || !smartRefreshLayout2.f24933N || !smartRefreshLayout2.f24953d0)) {
                            enumC6192b3 = EnumC6192b.ReleaseToLoad;
                            smartRefreshLayout2.m5145F(enumC6192b3);
                            return null;
                        }
                    }
                    smartRefreshLayout = SmartRefreshLayout.this;
                    enumC6192b2 = EnumC6192b.ReleaseToLoad;
                    smartRefreshLayout.setViceState(enumC6192b2);
                    return null;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (smartRefreshLayout11.f24922H0.isOpening || !smartRefreshLayout11.m5148C(smartRefreshLayout11.f24921H)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6192b2 = EnumC6192b.ReleaseToTwoLevel;
                        smartRefreshLayout.setViceState(enumC6192b2);
                        return null;
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    enumC6192b3 = EnumC6192b.ReleaseToTwoLevel;
                    smartRefreshLayout2.m5145F(enumC6192b3);
                    return null;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (smartRefreshLayout12.f24922H0.isOpening || !smartRefreshLayout12.m5148C(smartRefreshLayout12.f24921H)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6192b2 = EnumC6192b.RefreshReleased;
                        smartRefreshLayout.setViceState(enumC6192b2);
                        return null;
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    enumC6192b3 = EnumC6192b.RefreshReleased;
                    smartRefreshLayout2.m5145F(enumC6192b3);
                    return null;
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (smartRefreshLayout13.f24922H0.isOpening || !smartRefreshLayout13.m5148C(smartRefreshLayout13.f24923I)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6192b2 = EnumC6192b.LoadReleased;
                        smartRefreshLayout.setViceState(enumC6192b2);
                        return null;
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    enumC6192b3 = EnumC6192b.LoadReleased;
                    smartRefreshLayout2.m5145F(enumC6192b3);
                    return null;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    return null;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    return null;
                default:
                    SmartRefreshLayout.this.m5145F(enumC6192b);
                    return null;
            }
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24962i = IjkMediaCodecInfo.RANK_SECURE;
        this.f24964j = IjkMediaCodecInfo.RANK_SECURE;
        this.f24976p = 0.5f;
        this.f24978q = 'n';
        this.f24986u = -1;
        this.f24988v = -1;
        this.f24990w = -1;
        this.f24992x = -1;
        this.f24921H = true;
        this.f24923I = false;
        this.f24925J = true;
        this.f24927K = true;
        this.f24929L = true;
        this.f24931M = true;
        this.f24933N = false;
        this.f24935O = true;
        this.f24937P = true;
        this.f24939Q = false;
        this.f24941R = true;
        this.f24943S = false;
        this.f24945T = true;
        this.f24947U = true;
        this.f24948V = true;
        this.f24949W = true;
        this.f24950a0 = false;
        this.f24951b0 = false;
        this.f24952c0 = false;
        this.f24953d0 = false;
        this.f24955e0 = false;
        this.f24957f0 = false;
        this.f24959g0 = false;
        this.f24973n0 = new int[2];
        this.f24975o0 = new C1139l(this);
        this.f24977p0 = new C1143p(this);
        C6191a c6191a = C6191a.f25043a;
        this.f24981r0 = c6191a;
        this.f24985t0 = c6191a;
        this.f24991w0 = 2.5f;
        this.f24993x0 = 2.5f;
        this.f24995y0 = 1.0f;
        this.f24997z0 = 1.0f;
        this.f24910A0 = 0.16666667f;
        this.f24920G0 = new C6184m();
        EnumC6192b enumC6192b = EnumC6192b.None;
        this.f24922H0 = enumC6192b;
        this.f24924I0 = enumC6192b;
        this.f24926J0 = 0L;
        this.f24928K0 = 0;
        this.f24930L0 = 0;
        this.f24938P0 = false;
        this.f24940Q0 = false;
        this.f24942R0 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f24918F0 = new Handler(Looper.getMainLooper());
        this.f24911B = new Scroller(context);
        this.f24913C = VelocityTracker.obtain();
        this.f24966k = context.getResources().getDisplayMetrics().heightPixels;
        this.f24915D = new animationInterpolatorC6209b(animationInterpolatorC6209b.f25111a);
        this.f24954e = viewConfiguration.getScaledTouchSlop();
        this.f24994y = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f24996z = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f24983s0 = animationInterpolatorC6209b.m5084c(60.0f);
        this.f24979q0 = animationInterpolatorC6209b.m5084c(100.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6196c.f25084a);
        if (!obtainStyledAttributes.hasValue(C6196c.f25086c)) {
            super.setClipToPadding(false);
        }
        if (!obtainStyledAttributes.hasValue(C6196c.f25085b)) {
            super.setClipChildren(false);
        }
        AbstractC6200d abstractC6200d = f24907c;
        if (abstractC6200d != null) {
            abstractC6200d.m5099a(context, this);
        }
        this.f24976p = obtainStyledAttributes.getFloat(C6196c.f25090g, this.f24976p);
        this.f24991w0 = obtainStyledAttributes.getFloat(C6196c.f25076H, this.f24991w0);
        this.f24993x0 = obtainStyledAttributes.getFloat(C6196c.f25071C, this.f24993x0);
        this.f24995y0 = obtainStyledAttributes.getFloat(C6196c.f25078J, this.f24995y0);
        this.f24997z0 = obtainStyledAttributes.getFloat(C6196c.f25073E, this.f24997z0);
        this.f24921H = obtainStyledAttributes.getBoolean(C6196c.f25105v, this.f24921H);
        this.f24964j = obtainStyledAttributes.getInt(C6196c.f25080L, this.f24964j);
        int i = C6196c.f25098o;
        this.f24923I = obtainStyledAttributes.getBoolean(i, this.f24923I);
        int i2 = C6196c.f25074F;
        this.f24979q0 = obtainStyledAttributes.getDimensionPixelOffset(i2, this.f24979q0);
        int i3 = C6196c.f25069A;
        this.f24983s0 = obtainStyledAttributes.getDimensionPixelOffset(i3, this.f24983s0);
        this.f24987u0 = obtainStyledAttributes.getDimensionPixelOffset(C6196c.f25075G, this.f24987u0);
        this.f24989v0 = obtainStyledAttributes.getDimensionPixelOffset(C6196c.f25070B, this.f24989v0);
        this.f24950a0 = obtainStyledAttributes.getBoolean(C6196c.f25089f, this.f24950a0);
        this.f24951b0 = obtainStyledAttributes.getBoolean(C6196c.f25088e, this.f24951b0);
        int i4 = C6196c.f25097n;
        this.f24929L = obtainStyledAttributes.getBoolean(i4, this.f24929L);
        int i5 = C6196c.f25096m;
        this.f24931M = obtainStyledAttributes.getBoolean(i5, this.f24931M);
        this.f24935O = obtainStyledAttributes.getBoolean(C6196c.f25103t, this.f24935O);
        this.f24941R = obtainStyledAttributes.getBoolean(C6196c.f25091h, this.f24941R);
        this.f24937P = obtainStyledAttributes.getBoolean(C6196c.f25101r, this.f24937P);
        this.f24943S = obtainStyledAttributes.getBoolean(C6196c.f25104u, this.f24943S);
        this.f24945T = obtainStyledAttributes.getBoolean(C6196c.f25106w, this.f24945T);
        this.f24947U = obtainStyledAttributes.getBoolean(C6196c.f25107x, this.f24947U);
        this.f24948V = obtainStyledAttributes.getBoolean(C6196c.f25099p, this.f24948V);
        boolean z = obtainStyledAttributes.getBoolean(C6196c.f25094k, this.f24933N);
        this.f24933N = z;
        this.f24933N = obtainStyledAttributes.getBoolean(C6196c.f25095l, z);
        this.f24925J = obtainStyledAttributes.getBoolean(C6196c.f25093j, this.f24925J);
        this.f24927K = obtainStyledAttributes.getBoolean(C6196c.f25092i, this.f24927K);
        this.f24939Q = obtainStyledAttributes.getBoolean(C6196c.f25102s, this.f24939Q);
        this.f24986u = obtainStyledAttributes.getResourceId(C6196c.f25109z, this.f24986u);
        this.f24988v = obtainStyledAttributes.getResourceId(C6196c.f25108y, this.f24988v);
        this.f24990w = obtainStyledAttributes.getResourceId(C6196c.f25077I, this.f24990w);
        this.f24992x = obtainStyledAttributes.getResourceId(C6196c.f25072D, this.f24992x);
        boolean z2 = obtainStyledAttributes.getBoolean(C6196c.f25100q, this.f24949W);
        this.f24949W = z2;
        this.f24975o0.m21623m(z2);
        this.f24955e0 = this.f24955e0 || obtainStyledAttributes.hasValue(i);
        this.f24957f0 = this.f24957f0 || obtainStyledAttributes.hasValue(i4);
        this.f24959g0 = this.f24959g0 || obtainStyledAttributes.hasValue(i5);
        this.f24981r0 = obtainStyledAttributes.hasValue(i2) ? C6191a.f25049g : this.f24981r0;
        this.f24985t0 = obtainStyledAttributes.hasValue(i3) ? C6191a.f25049g : this.f24985t0;
        int color = obtainStyledAttributes.getColor(C6196c.f25087d, 0);
        int color2 = obtainStyledAttributes.getColor(C6196c.f25079K, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.f24919G = new int[]{color2, color};
            } else {
                this.f24919G = new int[]{color2};
            }
        } else if (color != 0) {
            this.f24919G = new int[]{0, color};
        }
        if (this.f24943S && !this.f24955e0 && !this.f24923I) {
            this.f24923I = true;
        }
        obtainStyledAttributes.recycle();
    }

    public static void setDefaultRefreshFooterCreator(AbstractC6198b abstractC6198b) {
        f24905a = abstractC6198b;
    }

    public static void setDefaultRefreshHeaderCreator(AbstractC6199c abstractC6199c) {
        f24906b = abstractC6199c;
    }

    public static void setDefaultRefreshInitializer(AbstractC6200d abstractC6200d) {
        f24907c = abstractC6200d;
    }

    /* renamed from: A */
    public AbstractC6190f m5150A() {
        return m5113y(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f24926J0))), (int) IjkMediaCodecInfo.RANK_SECURE) << 16, true, Boolean.TRUE);
    }

    /* renamed from: B */
    protected boolean m5149B(int i) {
        AbstractC6189e abstractC6189e;
        EnumC6192b enumC6192b;
        if (i == 0) {
            if (this.f24946T0 != null) {
                EnumC6192b enumC6192b2 = this.f24922H0;
                if (enumC6192b2.isFinishing || enumC6192b2 == EnumC6192b.TwoLevelReleased || enumC6192b2 == EnumC6192b.RefreshReleased || enumC6192b2 == EnumC6192b.LoadReleased) {
                    return true;
                }
                if (enumC6192b2 == EnumC6192b.PullDownCanceled) {
                    abstractC6189e = this.f24920G0;
                    enumC6192b = EnumC6192b.PullDownToRefresh;
                } else {
                    if (enumC6192b2 == EnumC6192b.PullUpCanceled) {
                        abstractC6189e = this.f24920G0;
                        enumC6192b = EnumC6192b.PullUpToLoad;
                    }
                    this.f24946T0.setDuration(0L);
                    this.f24946T0.cancel();
                    this.f24946T0 = null;
                }
                abstractC6189e.mo5105f(enumC6192b);
                this.f24946T0.setDuration(0L);
                this.f24946T0.cancel();
                this.f24946T0 = null;
            }
            this.f24944S0 = null;
        }
        return this.f24946T0 != null;
    }

    /* renamed from: C */
    protected boolean m5148C(boolean z) {
        return z && !this.f24943S;
    }

    /* renamed from: D */
    protected boolean m5147D(boolean z, AbstractC6185a abstractC6185a) {
        return z || this.f24943S || abstractC6185a == null || abstractC6185a.getSpinnerStyle() == C6193c.f25060c;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m5146E(float f) {
        double d;
        AbstractC6189e abstractC6189e;
        int i;
        AbstractC6189e abstractC6189e2;
        int i2;
        EnumC6192b enumC6192b;
        float f2 = (!this.f24971m0 || this.f24948V || f >= 0.0f || this.f24916D0.mo5057h()) ? f : 0.0f;
        if (f2 > this.f24966k * 5 && getTag() == null) {
            int i3 = C6194a.f25067a;
            if (getTag(i3) == null) {
                float f3 = this.f24974o;
                int i4 = this.f24966k;
                if (f3 < i4 / 6.0f && this.f24972n < i4 / 16.0f) {
                    Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                    setTag(i3, "你这么死拉，臣妾做不到啊！");
                }
            }
        }
        EnumC6192b enumC6192b2 = this.f24922H0;
        if (enumC6192b2 != EnumC6192b.TwoLevel || f2 <= 0.0f) {
            if (enumC6192b2 == EnumC6192b.Refreshing && f2 >= 0.0f) {
                int i5 = this.f24979q0;
                if (f2 < i5) {
                    abstractC6189e2 = this.f24920G0;
                    i2 = (int) f2;
                } else {
                    float f4 = this.f24991w0;
                    if (f4 < 10.0f) {
                        f4 *= i5;
                    }
                    double d2 = f4 - i5;
                    int max = Math.max((this.f24966k * 4) / 3, getHeight());
                    int i6 = this.f24979q0;
                    double d3 = max - i6;
                    double max2 = Math.max(0.0f, (f2 - i6) * this.f24976p);
                    double d4 = -max2;
                    if (d3 == 0.0d) {
                        d3 = 1.0d;
                    }
                    double min = Math.min(d2 * (1.0d - Math.pow(100.0d, d4 / d3)), max2);
                    abstractC6189e = this.f24920G0;
                    i = ((int) min) + this.f24979q0;
                }
            } else if (f2 >= 0.0f || (enumC6192b2 != EnumC6192b.Loading && ((!this.f24933N || !this.f24952c0 || !this.f24953d0 || !m5148C(this.f24923I)) && (!this.f24941R || this.f24952c0 || !m5148C(this.f24923I))))) {
                if (f2 >= 0.0f) {
                    float f5 = this.f24991w0;
                    double d5 = f5 < 10.0f ? this.f24979q0 * f5 : f5;
                    double max3 = Math.max(this.f24966k / 2, getHeight());
                    double max4 = Math.max(0.0f, this.f24976p * f2);
                    double d6 = -max4;
                    if (max3 == 0.0d) {
                        max3 = 1.0d;
                    }
                    d = Math.min(d5 * (1.0d - Math.pow(100.0d, d6 / max3)), max4);
                } else {
                    float f6 = this.f24993x0;
                    double d7 = f6 < 10.0f ? this.f24983s0 * f6 : f6;
                    double max5 = Math.max(this.f24966k / 2, getHeight());
                    double d8 = -Math.min(0.0f, this.f24976p * f2);
                    d = -Math.min(d7 * (1.0d - Math.pow(100.0d, (-d8) / (max5 == 0.0d ? 1.0d : max5))), d8);
                }
                abstractC6189e = this.f24920G0;
                i = (int) d;
            } else {
                int i7 = this.f24983s0;
                if (f2 > (-i7)) {
                    this.f24920G0.mo5107d((int) f2, true);
                    if (this.f24941R || this.f24952c0 || !m5148C(this.f24923I) || f2 >= 0.0f || (enumC6192b = this.f24922H0) == EnumC6192b.Refreshing || enumC6192b == EnumC6192b.Loading || enumC6192b == EnumC6192b.LoadFinish) {
                        return;
                    }
                    if (this.f24951b0) {
                        this.f24944S0 = null;
                        this.f24920G0.mo5109b(-this.f24983s0);
                    }
                    setStateDirectLoading(false);
                    this.f24918F0.postDelayed(new RunnableC6173f(), this.f24964j);
                    return;
                }
                float f7 = this.f24993x0;
                if (f7 < 10.0f) {
                    f7 *= i7;
                }
                double d9 = f7 - i7;
                int max6 = Math.max((this.f24966k * 4) / 3, getHeight());
                int i8 = this.f24983s0;
                double d10 = max6 - i8;
                double d11 = -Math.min(0.0f, (i8 + f2) * this.f24976p);
                double d12 = -d11;
                if (d10 == 0.0d) {
                    d10 = 1.0d;
                }
                abstractC6189e = this.f24920G0;
                i = ((int) (-Math.min(d9 * (1.0d - Math.pow(100.0d, d12 / d10)), d11))) - this.f24983s0;
            }
            abstractC6189e.mo5107d(i, true);
            if (this.f24941R) {
                return;
            }
            return;
        }
        abstractC6189e2 = this.f24920G0;
        i2 = Math.min((int) f2, getMeasuredHeight());
        abstractC6189e2.mo5107d(i2, true);
        if (this.f24941R) {
        }
    }

    /* renamed from: F */
    protected void m5145F(EnumC6192b enumC6192b) {
        EnumC6192b enumC6192b2 = this.f24922H0;
        if (enumC6192b2 == enumC6192b) {
            if (this.f24924I0 == enumC6192b2) {
                return;
            }
            this.f24924I0 = enumC6192b2;
            return;
        }
        this.f24922H0 = enumC6192b;
        this.f24924I0 = enumC6192b;
        AbstractC6185a abstractC6185a = this.f24912B0;
        AbstractC6185a abstractC6185a2 = this.f24914C0;
        AbstractC6202f abstractC6202f = this.f24965j0;
        if (abstractC6185a != null) {
            abstractC6185a.mo5068n(this, enumC6192b2, enumC6192b);
        }
        if (abstractC6185a2 != null) {
            abstractC6185a2.mo5068n(this, enumC6192b2, enumC6192b);
        }
        if (abstractC6202f != null) {
            abstractC6202f.mo5068n(this, enumC6192b2, enumC6192b);
        }
        if (enumC6192b != EnumC6192b.LoadFinish) {
            return;
        }
        this.f24938P0 = false;
    }

    /* renamed from: G */
    protected void m5144G() {
        int i;
        AbstractC6189e abstractC6189e;
        int i2;
        AbstractC6189e abstractC6189e2;
        EnumC6192b enumC6192b = this.f24922H0;
        if (enumC6192b == EnumC6192b.TwoLevel) {
            if (this.f24909A <= -1000 || this.f24956f <= getHeight() / 2) {
                if (!this.f24980r) {
                    return;
                }
                this.f24920G0.mo5110a();
                return;
            }
            ValueAnimator mo5109b = this.f24920G0.mo5109b(getHeight());
            if (mo5109b == null) {
                return;
            }
            mo5109b.setDuration(this.f24962i);
            return;
        }
        EnumC6192b enumC6192b2 = EnumC6192b.Loading;
        if (enumC6192b == enumC6192b2 || (this.f24933N && this.f24952c0 && this.f24953d0 && this.f24956f < 0 && m5148C(this.f24923I))) {
            int i3 = this.f24956f;
            i = this.f24983s0;
            if (i3 >= (-i)) {
                if (i3 <= 0) {
                    return;
                }
                this.f24920G0.mo5109b(0);
                return;
            }
            abstractC6189e = this.f24920G0;
            i2 = -i;
        } else {
            EnumC6192b enumC6192b3 = this.f24922H0;
            EnumC6192b enumC6192b4 = EnumC6192b.Refreshing;
            if (enumC6192b3 != enumC6192b4) {
                if (enumC6192b3 == EnumC6192b.PullDownToRefresh) {
                    abstractC6189e2 = this.f24920G0;
                    enumC6192b2 = EnumC6192b.PullDownCanceled;
                } else if (enumC6192b3 == EnumC6192b.PullUpToLoad) {
                    abstractC6189e2 = this.f24920G0;
                    enumC6192b2 = EnumC6192b.PullUpCanceled;
                } else if (enumC6192b3 == EnumC6192b.ReleaseToRefresh) {
                    this.f24920G0.mo5105f(enumC6192b4);
                    return;
                } else if (enumC6192b3 == EnumC6192b.ReleaseToLoad) {
                    abstractC6189e2 = this.f24920G0;
                } else if (enumC6192b3 == EnumC6192b.ReleaseToTwoLevel) {
                    abstractC6189e2 = this.f24920G0;
                    enumC6192b2 = EnumC6192b.TwoLevelReleased;
                } else if (enumC6192b3 == EnumC6192b.RefreshReleased) {
                    if (this.f24946T0 != null) {
                        return;
                    }
                    abstractC6189e = this.f24920G0;
                    i2 = this.f24979q0;
                } else if (enumC6192b3 != EnumC6192b.LoadReleased) {
                    if (enumC6192b3 == EnumC6192b.LoadFinish || this.f24956f == 0) {
                        return;
                    }
                    this.f24920G0.mo5109b(0);
                    return;
                } else if (this.f24946T0 != null) {
                    return;
                } else {
                    abstractC6189e = this.f24920G0;
                    i = this.f24983s0;
                    i2 = -i;
                }
                abstractC6189e2.mo5105f(enumC6192b2);
                return;
            }
            int i4 = this.f24956f;
            i2 = this.f24979q0;
            if (i4 <= i2) {
                if (i4 >= 0) {
                    return;
                }
                this.f24920G0.mo5109b(0);
                return;
            }
            abstractC6189e = this.f24920G0;
        }
        abstractC6189e.mo5109b(i2);
    }

    /* renamed from: H */
    public AbstractC6190f m5143H(boolean z) {
        this.f24933N = z;
        return this;
    }

    /* renamed from: I */
    public AbstractC6190f m5142I(boolean z) {
        this.f24955e0 = true;
        this.f24923I = z;
        return this;
    }

    /* renamed from: J */
    public AbstractC6190f m5141J(boolean z) {
        this.f24948V = z;
        AbstractC6186b abstractC6186b = this.f24916D0;
        if (abstractC6186b != null) {
            abstractC6186b.mo5059f(z);
        }
        return this;
    }

    /* renamed from: K */
    public AbstractC6190f m5140K(boolean z) {
        this.f24921H = z;
        return this;
    }

    /* renamed from: L */
    public AbstractC6190f m5139L(boolean z) {
        EnumC6192b enumC6192b = this.f24922H0;
        if (enumC6192b == EnumC6192b.Refreshing && z) {
            m5150A();
        } else if (enumC6192b == EnumC6192b.Loading && z) {
            m5116v();
        } else if (this.f24952c0 != z) {
            this.f24952c0 = z;
            AbstractC6185a abstractC6185a = this.f24914C0;
            if (abstractC6185a instanceof AbstractC6187c) {
                if (((AbstractC6187c) abstractC6185a).mo5074b(z)) {
                    this.f24953d0 = true;
                    if (this.f24952c0 && this.f24933N && this.f24956f > 0 && this.f24914C0.getSpinnerStyle() == C6193c.f25058a && m5148C(this.f24923I) && m5147D(this.f24921H, this.f24912B0)) {
                        this.f24914C0.getView().setTranslationY(this.f24956f);
                    }
                } else {
                    this.f24953d0 = false;
                    new RuntimeException("Footer:" + this.f24914C0 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    /* renamed from: M */
    public AbstractC6190f m5138M(AbstractC6201e abstractC6201e) {
        this.f24963i0 = abstractC6201e;
        this.f24923I = this.f24923I || (!this.f24955e0 && abstractC6201e != null);
        return this;
    }

    /* renamed from: N */
    public AbstractC6190f m5137N(AbstractC6203g abstractC6203g) {
        this.f24961h0 = abstractC6203g;
        return this;
    }

    /* renamed from: O */
    public AbstractC6190f m5136O(AbstractC6204h abstractC6204h) {
        this.f24961h0 = abstractC6204h;
        this.f24963i0 = abstractC6204h;
        this.f24923I = this.f24923I || (!this.f24955e0 && abstractC6204h != null);
        return this;
    }

    /* renamed from: P */
    public AbstractC6190f m5135P(AbstractC6187c abstractC6187c) {
        return m5134Q(abstractC6187c, 0, 0);
    }

    /* renamed from: Q */
    public AbstractC6190f m5134Q(AbstractC6187c abstractC6187c, int i, int i2) {
        AbstractC6185a abstractC6185a;
        AbstractC6185a abstractC6185a2 = this.f24914C0;
        if (abstractC6185a2 != null) {
            super.removeView(abstractC6185a2.getView());
        }
        this.f24914C0 = abstractC6187c;
        this.f24938P0 = false;
        this.f24930L0 = 0;
        this.f24953d0 = false;
        this.f24934N0 = false;
        this.f24985t0 = C6191a.f25043a;
        this.f24923I = !this.f24955e0 || this.f24923I;
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -2;
        }
        C6183l c6183l = new C6183l(i, i2);
        ViewGroup.LayoutParams layoutParams = abstractC6187c.getView().getLayoutParams();
        if (layoutParams instanceof C6183l) {
            c6183l = (C6183l) layoutParams;
        }
        if (this.f24914C0.getSpinnerStyle().f25065h) {
            super.addView(this.f24914C0.getView(), getChildCount(), c6183l);
        } else {
            super.addView(this.f24914C0.getView(), 0, c6183l);
        }
        int[] iArr = this.f24919G;
        if (iArr != null && (abstractC6185a = this.f24914C0) != null) {
            abstractC6185a.setPrimaryColors(iArr);
        }
        return this;
    }

    /* renamed from: R */
    public AbstractC6190f m5133R(AbstractC6188d abstractC6188d) {
        return m5132S(abstractC6188d, 0, 0);
    }

    /* renamed from: S */
    public AbstractC6190f m5132S(AbstractC6188d abstractC6188d, int i, int i2) {
        AbstractC6185a abstractC6185a;
        AbstractC6185a abstractC6185a2 = this.f24912B0;
        if (abstractC6185a2 != null) {
            super.removeView(abstractC6185a2.getView());
        }
        this.f24912B0 = abstractC6188d;
        this.f24928K0 = 0;
        this.f24932M0 = false;
        this.f24981r0 = C6191a.f25043a;
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -2;
        }
        C6183l c6183l = new C6183l(i, i2);
        ViewGroup.LayoutParams layoutParams = abstractC6188d.getView().getLayoutParams();
        if (layoutParams instanceof C6183l) {
            c6183l = (C6183l) layoutParams;
        }
        if (this.f24912B0.getSpinnerStyle().f25065h) {
            super.addView(this.f24912B0.getView(), getChildCount(), c6183l);
        } else {
            super.addView(this.f24912B0.getView(), 0, c6183l);
        }
        int[] iArr = this.f24919G;
        if (iArr != null && (abstractC6185a = this.f24912B0) != null) {
            abstractC6185a.setPrimaryColors(iArr);
        }
        return this;
    }

    /* renamed from: T */
    protected boolean m5131T(float f) {
        if (f == 0.0f) {
            f = this.f24909A;
        }
        if (Build.VERSION.SDK_INT > 27 && this.f24916D0 != null) {
            getScaleY();
            View view = this.f24916D0.getView();
            if (getScaleY() == -1.0f && view.getScaleY() == -1.0f) {
                f = -f;
            }
        }
        if (Math.abs(f) > this.f24994y) {
            int i = this.f24956f;
            if (i * f < 0.0f) {
                EnumC6192b enumC6192b = this.f24922H0;
                if (enumC6192b == EnumC6192b.Refreshing || enumC6192b == EnumC6192b.Loading || (i < 0 && this.f24952c0)) {
                    this.f24944S0 = new RunnableC6182k(f).m5111a();
                    return true;
                } else if (enumC6192b.isReleaseToOpening) {
                    return true;
                }
            }
            if ((f < 0.0f && ((this.f24937P && (this.f24923I || this.f24939Q)) || ((this.f24922H0 == EnumC6192b.Loading && i >= 0) || (this.f24941R && m5148C(this.f24923I))))) || (f > 0.0f && ((this.f24937P && this.f24921H) || this.f24939Q || (this.f24922H0 == EnumC6192b.Refreshing && this.f24956f <= 0)))) {
                this.f24940Q0 = false;
                this.f24911B.fling(0, 0, 0, (int) (-f), 0, 0, -2147483647, SubsamplingScaleImageView.TILE_SIZE_AUTO);
                this.f24911B.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6190f
    /* renamed from: a */
    public AbstractC6190f mo5104a(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f24911B.getCurrY();
        if (this.f24911B.computeScrollOffset()) {
            int finalY = this.f24911B.getFinalY();
            if ((finalY >= 0 || ((!this.f24921H && !this.f24939Q) || !this.f24916D0.mo5063b())) && (finalY <= 0 || ((!this.f24923I && !this.f24939Q) || !this.f24916D0.mo5057h()))) {
                this.f24940Q0 = true;
                invalidate();
                return;
            }
            if (this.f24940Q0) {
                m5123j(finalY > 0 ? -this.f24911B.getCurrVelocity() : this.f24911B.getCurrVelocity());
            }
            this.f24911B.forceFinished(true);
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
        EnumC6192b enumC6192b;
        AbstractC6189e abstractC6189e;
        EnumC6192b enumC6192b2;
        EnumC6192b enumC6192b3;
        char c;
        float f;
        AbstractC6185a abstractC6185a;
        AbstractC6185a abstractC6185a2;
        AbstractC6185a abstractC6185a3;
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
        if ((actionMasked == 6 || actionMasked == 5) && this.f24980r) {
            this.f24970m += f6 - this.f24974o;
        }
        this.f24972n = f5;
        this.f24974o = f6;
        if (this.f24971m0) {
            int i4 = this.f24969l0;
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked == 2 && i4 == this.f24969l0) {
                int i5 = (int) this.f24972n;
                int width = getWidth();
                float f7 = this.f24972n;
                if (width != 0) {
                    i2 = width;
                }
                float f8 = f7 / i2;
                if (m5148C(this.f24921H) && this.f24956f > 0 && (abstractC6185a3 = this.f24912B0) != null && abstractC6185a3.mo5072e()) {
                    abstractC6185a2 = this.f24912B0;
                } else if (m5148C(this.f24923I) && this.f24956f < 0 && (abstractC6185a = this.f24914C0) != null && abstractC6185a.mo5072e()) {
                    abstractC6185a2 = this.f24914C0;
                }
                abstractC6185a2.mo5073d(f8, i5, width);
            }
            return dispatchTouchEvent;
        }
        if (isEnabled() && (this.f24921H || this.f24923I || this.f24939Q)) {
            if (this.f24932M0) {
                EnumC6192b enumC6192b4 = this.f24922H0;
                if (!enumC6192b4.isOpening) {
                }
            }
            if (this.f24934N0) {
                EnumC6192b enumC6192b5 = this.f24922H0;
                if (!enumC6192b5.isOpening) {
                }
            }
            if (!m5149B(actionMasked)) {
                EnumC6192b enumC6192b6 = this.f24922H0;
                if (!enumC6192b6.isFinishing && ((enumC6192b6 != (enumC6192b = EnumC6192b.Loading) || !this.f24951b0) && (enumC6192b6 != EnumC6192b.Refreshing || !this.f24950a0))) {
                    if (actionMasked == 0) {
                        this.f24909A = 0;
                        this.f24913C.addMovement(motionEvent);
                        this.f24911B.forceFinished(true);
                        this.f24968l = f5;
                        this.f24970m = f6;
                        this.f24958g = 0;
                        this.f24960h = this.f24956f;
                        this.f24980r = false;
                        this.f24984t = false;
                        this.f24982s = super.dispatchTouchEvent(motionEvent);
                        if (this.f24922H0 == EnumC6192b.TwoLevel && this.f24970m < getMeasuredHeight() * (1.0f - this.f24910A0)) {
                            this.f24978q = 'h';
                            return this.f24982s;
                        }
                        AbstractC6186b abstractC6186b = this.f24916D0;
                        if (abstractC6186b != null) {
                            abstractC6186b.mo5062c(motionEvent);
                        }
                        return true;
                    }
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            float f9 = f5 - this.f24968l;
                            float f10 = f6 - this.f24970m;
                            this.f24913C.addMovement(motionEvent);
                            if (!this.f24980r && !this.f24984t && (c = this.f24978q) != 'h' && this.f24916D0 != null) {
                                if (c == 'v' || (Math.abs(f10) >= this.f24954e && Math.abs(f9) < Math.abs(f10))) {
                                    this.f24978q = 'v';
                                    if (f10 <= 0.0f || (this.f24956f >= 0 && ((!this.f24939Q && !this.f24921H) || !this.f24916D0.mo5063b()))) {
                                        if (f10 < 0.0f && (this.f24956f > 0 || ((this.f24939Q || this.f24923I) && ((this.f24922H0 == enumC6192b && this.f24938P0) || this.f24916D0.mo5057h())))) {
                                            this.f24980r = true;
                                            f = this.f24954e + f6;
                                        }
                                        if (this.f24980r) {
                                            f10 = f6 - this.f24970m;
                                            if (this.f24982s) {
                                                motionEvent.setAction(3);
                                                super.dispatchTouchEvent(motionEvent);
                                            }
                                            AbstractC6189e abstractC6189e2 = this.f24920G0;
                                            int i6 = this.f24956f;
                                            abstractC6189e2.mo5105f((i6 > 0 || (i6 == 0 && f10 > 0.0f)) ? EnumC6192b.PullDownToRefresh : EnumC6192b.PullUpToLoad);
                                            ViewParent parent = getParent();
                                            if (parent instanceof ViewGroup) {
                                                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                                            }
                                        }
                                    } else {
                                        this.f24980r = true;
                                        f = f6 - this.f24954e;
                                    }
                                    this.f24970m = f;
                                    if (this.f24980r) {
                                    }
                                } else if (Math.abs(f9) >= this.f24954e && Math.abs(f9) > Math.abs(f10) && this.f24978q != 'v') {
                                    this.f24978q = 'h';
                                }
                            }
                            if (this.f24980r) {
                                int i7 = ((int) f10) + this.f24960h;
                                EnumC6192b enumC6192b7 = this.f24924I0;
                                if ((enumC6192b7.isHeader && (i7 < 0 || this.f24958g < 0)) || (enumC6192b7.isFooter && (i7 > 0 || this.f24958g > 0))) {
                                    this.f24958g = i7;
                                    long eventTime = motionEvent.getEventTime();
                                    if (this.f24942R0 == null) {
                                        MotionEvent obtain = MotionEvent.obtain(eventTime, eventTime, 0, this.f24968l + f9, this.f24970m, 0);
                                        this.f24942R0 = obtain;
                                        super.dispatchTouchEvent(obtain);
                                    }
                                    MotionEvent obtain2 = MotionEvent.obtain(eventTime, eventTime, 2, this.f24968l + f9, this.f24970m + i7, 0);
                                    super.dispatchTouchEvent(obtain2);
                                    if (this.f24938P0 && f10 > this.f24954e && this.f24956f < 0) {
                                        this.f24938P0 = false;
                                    }
                                    if (i7 > 0 && ((this.f24939Q || this.f24921H) && this.f24916D0.mo5063b())) {
                                        this.f24974o = f6;
                                        this.f24970m = f6;
                                        this.f24960h = 0;
                                        abstractC6189e = this.f24920G0;
                                        enumC6192b2 = EnumC6192b.PullDownToRefresh;
                                    } else if (i7 >= 0 || ((!this.f24939Q && !this.f24923I) || !this.f24916D0.mo5057h())) {
                                        i = i7;
                                        enumC6192b3 = this.f24924I0;
                                        if ((!enumC6192b3.isHeader && i < 0) || (enumC6192b3.isFooter && i > 0)) {
                                            if (this.f24956f != 0) {
                                                m5146E(0.0f);
                                            }
                                            return true;
                                        }
                                        if (this.f24942R0 != null) {
                                            this.f24942R0 = null;
                                            obtain2.setAction(3);
                                            super.dispatchTouchEvent(obtain2);
                                        }
                                        obtain2.recycle();
                                        i7 = i;
                                    } else {
                                        this.f24974o = f6;
                                        this.f24970m = f6;
                                        this.f24960h = 0;
                                        abstractC6189e = this.f24920G0;
                                        enumC6192b2 = EnumC6192b.PullUpToLoad;
                                    }
                                    abstractC6189e.mo5105f(enumC6192b2);
                                    enumC6192b3 = this.f24924I0;
                                    if (!enumC6192b3.isHeader) {
                                    }
                                    if (this.f24942R0 != null) {
                                    }
                                    obtain2.recycle();
                                    i7 = i;
                                }
                                m5146E(i7);
                                return true;
                            } else if (this.f24938P0 && f10 > this.f24954e && this.f24956f < 0) {
                                this.f24938P0 = false;
                            }
                        }
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    this.f24913C.addMovement(motionEvent);
                    this.f24913C.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f24996z);
                    this.f24909A = (int) this.f24913C.getYVelocity();
                    m5131T(0.0f);
                    this.f24913C.clear();
                    this.f24978q = 'n';
                    MotionEvent motionEvent2 = this.f24942R0;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                        this.f24942R0 = null;
                        long eventTime2 = motionEvent.getEventTime();
                        MotionEvent obtain3 = MotionEvent.obtain(eventTime2, eventTime2, actionMasked, this.f24968l, f6, 0);
                        super.dispatchTouchEvent(obtain3);
                        obtain3.recycle();
                    }
                    m5144G();
                    if (this.f24980r) {
                        this.f24980r = false;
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
        AbstractC6186b abstractC6186b = this.f24916D0;
        View view2 = abstractC6186b != null ? abstractC6186b.getView() : null;
        AbstractC6185a abstractC6185a = this.f24912B0;
        if (abstractC6185a != null && abstractC6185a.getView() == view) {
            if (!m5148C(this.f24921H) || (!this.f24935O && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int max = Math.max(view2.getTop() + view2.getPaddingTop() + this.f24956f, view.getTop());
                int i = this.f24928K0;
                if (i != 0 && (paint2 = this.f24917E0) != null) {
                    paint2.setColor(i);
                    if (this.f24912B0.getSpinnerStyle().f25066i) {
                        max = view.getBottom();
                    } else if (this.f24912B0.getSpinnerStyle() == C6193c.f25058a) {
                        max = view.getBottom() + this.f24956f;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), max, this.f24917E0);
                }
                if ((this.f24925J && this.f24912B0.getSpinnerStyle() == C6193c.f25060c) || this.f24912B0.getSpinnerStyle().f25066i) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        AbstractC6185a abstractC6185a2 = this.f24914C0;
        if (abstractC6185a2 != null && abstractC6185a2.getView() == view) {
            if (!m5148C(this.f24923I) || (!this.f24935O && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int min = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.f24956f, view.getBottom());
                int i2 = this.f24930L0;
                if (i2 != 0 && (paint = this.f24917E0) != null) {
                    paint.setColor(i2);
                    if (this.f24914C0.getSpinnerStyle().f25066i) {
                        min = view.getTop();
                    } else if (this.f24914C0.getSpinnerStyle() == C6193c.f25058a) {
                        min = view.getTop() + this.f24956f;
                    }
                    canvas.drawRect(0.0f, min, getWidth(), view.getBottom(), this.f24917E0);
                }
                if ((this.f24927K && this.f24914C0.getSpinnerStyle() == C6193c.f25060c) || this.f24914C0.getSpinnerStyle().f25066i) {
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
        return new C6183l(getContext(), attributeSet);
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6190f
    public ViewGroup getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f24977p0.m21611a();
    }

    public AbstractC6187c getRefreshFooter() {
        AbstractC6185a abstractC6185a = this.f24914C0;
        if (abstractC6185a instanceof AbstractC6187c) {
            return (AbstractC6187c) abstractC6185a;
        }
        return null;
    }

    public AbstractC6188d getRefreshHeader() {
        AbstractC6185a abstractC6185a = this.f24912B0;
        if (abstractC6185a instanceof AbstractC6188d) {
            return (AbstractC6188d) abstractC6185a;
        }
        return null;
    }

    public EnumC6192b getState() {
        return this.f24922H0;
    }

    /* renamed from: i */
    protected ValueAnimator m5124i(int i, int i2, Interpolator interpolator, int i3) {
        if (this.f24956f != i) {
            ValueAnimator valueAnimator = this.f24946T0;
            if (valueAnimator != null) {
                valueAnimator.setDuration(0L);
                this.f24946T0.cancel();
                this.f24946T0 = null;
            }
            this.f24944S0 = null;
            ValueAnimator ofInt = ValueAnimator.ofInt(this.f24956f, i);
            this.f24946T0 = ofInt;
            ofInt.setDuration(i3);
            this.f24946T0.setInterpolator(interpolator);
            this.f24946T0.addListener(new C6171d());
            this.f24946T0.addUpdateListener(new C6172e());
            this.f24946T0.setStartDelay(i2);
            this.f24946T0.start();
            return this.f24946T0;
        }
        return null;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f24949W && (this.f24939Q || this.f24921H || this.f24923I);
    }

    /* renamed from: j */
    protected void m5123j(float f) {
        RunnableC6181j runnableC6181j;
        EnumC6192b enumC6192b;
        if (this.f24946T0 == null) {
            if (f > 0.0f && ((enumC6192b = this.f24922H0) == EnumC6192b.Refreshing || enumC6192b == EnumC6192b.TwoLevel)) {
                runnableC6181j = new RunnableC6181j(f, this.f24979q0);
            } else if (f < 0.0f && (this.f24922H0 == EnumC6192b.Loading || ((this.f24933N && this.f24952c0 && this.f24953d0 && m5148C(this.f24923I)) || (this.f24941R && !this.f24952c0 && m5148C(this.f24923I) && this.f24922H0 != EnumC6192b.Refreshing)))) {
                runnableC6181j = new RunnableC6181j(f, -this.f24983s0);
            } else if (this.f24956f != 0 || !this.f24937P) {
                return;
            } else {
                runnableC6181j = new RunnableC6181j(f, 0);
            }
            this.f24944S0 = runnableC6181j;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        AbstractC6185a abstractC6185a;
        AbstractC6199c abstractC6199c;
        super.onAttachedToWindow();
        boolean z = true;
        this.f24936O0 = true;
        if (!isInEditMode()) {
            if (this.f24912B0 == null && (abstractC6199c = f24906b) != null) {
                AbstractC6188d m5100a = abstractC6199c.m5100a(getContext(), this);
                if (m5100a == null) {
                    throw new RuntimeException("DefaultRefreshHeaderCreator can not return null");
                }
                m5133R(m5100a);
            }
            if (this.f24914C0 == null) {
                AbstractC6198b abstractC6198b = f24905a;
                if (abstractC6198b != null) {
                    AbstractC6187c m5101a = abstractC6198b.m5101a(getContext(), this);
                    if (m5101a == null) {
                        throw new RuntimeException("DefaultRefreshFooterCreator can not return null");
                    }
                    m5135P(m5101a);
                }
            } else {
                if (!this.f24923I && this.f24955e0) {
                    z = false;
                }
                this.f24923I = z;
            }
            if (this.f24916D0 == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    AbstractC6185a abstractC6185a2 = this.f24912B0;
                    if ((abstractC6185a2 == null || childAt != abstractC6185a2.getView()) && ((abstractC6185a = this.f24914C0) == null || childAt != abstractC6185a.getView())) {
                        this.f24916D0 = new C6211a(childAt);
                    }
                }
            }
            if (this.f24916D0 == null) {
                int m5084c = animationInterpolatorC6209b.m5084c(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(C6195b.f25068a);
                super.addView(textView, 0, new C6183l(-1, -1));
                C6211a c6211a = new C6211a(textView);
                this.f24916D0 = c6211a;
                c6211a.getView().setPadding(m5084c, m5084c, m5084c, m5084c);
            }
            View findViewById = findViewById(this.f24986u);
            View findViewById2 = findViewById(this.f24988v);
            this.f24916D0.mo5064a(this.f24967k0);
            this.f24916D0.mo5059f(this.f24948V);
            this.f24916D0.mo5061d(this.f24920G0, findViewById, findViewById2);
            if (this.f24956f != 0) {
                m5145F(EnumC6192b.None);
                AbstractC6186b abstractC6186b = this.f24916D0;
                this.f24956f = 0;
                abstractC6186b.mo5060e(0, this.f24990w, this.f24992x);
            }
        }
        int[] iArr = this.f24919G;
        if (iArr != null) {
            AbstractC6185a abstractC6185a3 = this.f24912B0;
            if (abstractC6185a3 != null) {
                abstractC6185a3.setPrimaryColors(iArr);
            }
            AbstractC6185a abstractC6185a4 = this.f24914C0;
            if (abstractC6185a4 != null) {
                abstractC6185a4.setPrimaryColors(this.f24919G);
            }
        }
        AbstractC6186b abstractC6186b2 = this.f24916D0;
        if (abstractC6186b2 != null) {
            super.bringChildToFront(abstractC6186b2.getView());
        }
        AbstractC6185a abstractC6185a5 = this.f24912B0;
        if (abstractC6185a5 != null && abstractC6185a5.getSpinnerStyle().f25065h) {
            super.bringChildToFront(this.f24912B0.getView());
        }
        AbstractC6185a abstractC6185a6 = this.f24914C0;
        if (abstractC6185a6 == null || !abstractC6185a6.getSpinnerStyle().f25065h) {
            return;
        }
        super.bringChildToFront(this.f24914C0.getView());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f24936O0 = false;
        this.f24955e0 = true;
        this.f24944S0 = null;
        ValueAnimator valueAnimator = this.f24946T0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f24946T0.removeAllUpdateListeners();
            this.f24946T0.setDuration(0L);
            this.f24946T0.cancel();
            this.f24946T0 = null;
        }
        AbstractC6185a abstractC6185a = this.f24912B0;
        if (abstractC6185a != null && this.f24922H0 == EnumC6192b.Refreshing) {
            abstractC6185a.mo5071g(this, false);
        }
        AbstractC6185a abstractC6185a2 = this.f24914C0;
        if (abstractC6185a2 != null && this.f24922H0 == EnumC6192b.Loading) {
            abstractC6185a2.mo5071g(this, false);
        }
        if (this.f24956f != 0) {
            this.f24920G0.mo5107d(0, true);
        }
        EnumC6192b enumC6192b = this.f24922H0;
        EnumC6192b enumC6192b2 = EnumC6192b.None;
        if (enumC6192b != enumC6192b2) {
            m5145F(enumC6192b2);
        }
        Handler handler = this.f24918F0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f24938P0 = false;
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
                if (animationInterpolatorC6209b.m5082e(childAt) && (c < 2 || i4 == 1)) {
                    i5 = i4;
                    c = 2;
                } else if (!(childAt instanceof AbstractC6185a) && c < 1) {
                    c = i4 > 0 ? (char) 1 : (char) 0;
                    i5 = i4;
                }
                i4++;
            }
            if (i5 >= 0) {
                this.f24916D0 = new C6211a(super.getChildAt(i5));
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
                    if (i3 == i2 || (i3 != i && i2 == -1 && this.f24912B0 == null && (childAt2 instanceof AbstractC6188d))) {
                        this.f24912B0 = childAt2 instanceof AbstractC6188d ? (AbstractC6188d) childAt2 : new RefreshHeaderWrapper(childAt2);
                    } else if (i3 == i || (i == -1 && (childAt2 instanceof AbstractC6187c))) {
                        this.f24923I = this.f24923I || !this.f24955e0;
                        this.f24914C0 = childAt2 instanceof AbstractC6187c ? (AbstractC6187c) childAt2 : new RefreshFooterWrapper(childAt2);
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
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(C6194a.f25067a))) {
                AbstractC6186b abstractC6186b = this.f24916D0;
                boolean z2 = true;
                if (abstractC6186b != null && abstractC6186b.getView() == childAt) {
                    boolean z3 = isInEditMode() && this.f24935O && m5148C(this.f24921H) && this.f24912B0 != null;
                    View view = this.f24916D0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f24908d;
                    int i7 = marginLayoutParams.leftMargin + paddingLeft;
                    int i8 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i7;
                    int measuredHeight = view.getMeasuredHeight() + i8;
                    if (z3 && m5147D(this.f24929L, this.f24912B0)) {
                        int i9 = this.f24979q0;
                        i8 += i9;
                        measuredHeight += i9;
                    }
                    view.layout(i7, i8, measuredWidth, measuredHeight);
                }
                AbstractC6185a abstractC6185a = this.f24912B0;
                if (abstractC6185a != null && abstractC6185a.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.f24935O && m5148C(this.f24921H);
                    View view2 = this.f24912B0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f24908d;
                    int i10 = marginLayoutParams2.leftMargin;
                    int i11 = marginLayoutParams2.topMargin + this.f24987u0;
                    int measuredWidth2 = view2.getMeasuredWidth() + i10;
                    int measuredHeight2 = view2.getMeasuredHeight() + i11;
                    if (!z4 && this.f24912B0.getSpinnerStyle() == C6193c.f25058a) {
                        int i12 = this.f24979q0;
                        i11 -= i12;
                        measuredHeight2 -= i12;
                    }
                    view2.layout(i10, i11, measuredWidth2, measuredHeight2);
                }
                AbstractC6185a abstractC6185a2 = this.f24914C0;
                if (abstractC6185a2 != null && abstractC6185a2.getView() == childAt) {
                    if (!isInEditMode() || !this.f24935O || !m5148C(this.f24923I)) {
                        z2 = false;
                    }
                    View view3 = this.f24914C0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f24908d;
                    C6193c spinnerStyle = this.f24914C0.getSpinnerStyle();
                    int i13 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.f24989v0;
                    if (this.f24952c0 && this.f24953d0 && this.f24933N && this.f24916D0 != null && this.f24914C0.getSpinnerStyle() == C6193c.f25058a && m5148C(this.f24923I)) {
                        View view4 = this.f24916D0.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == C6193c.f25062e) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.f24989v0;
                    } else {
                        if (z2 || spinnerStyle == C6193c.f25061d || spinnerStyle == C6193c.f25060c) {
                            i5 = this.f24983s0;
                        } else if (spinnerStyle.f25066i && this.f24956f < 0) {
                            i5 = Math.max(m5148C(this.f24923I) ? -this.f24956f : 0, 0);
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
        C6191a c6191a;
        int i6;
        int i7;
        boolean z = isInEditMode() && this.f24935O;
        int childCount = super.getChildCount();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < childCount) {
            View childAt = super.getChildAt(i8);
            if (childAt.getVisibility() == 8 || "GONE".equals(childAt.getTag(C6194a.f25067a))) {
                i3 = childCount;
            } else {
                AbstractC6185a abstractC6185a = this.f24912B0;
                if (abstractC6185a == null || abstractC6185a.getView() != childAt) {
                    i3 = childCount;
                } else {
                    View view = this.f24912B0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f24908d;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                    int i11 = this.f24979q0;
                    C6191a c6191a2 = this.f24981r0;
                    i3 = childCount;
                    if (c6191a2.f25056n < C6191a.f25049g.f25056n) {
                        int i12 = layoutParams.height;
                        if (i12 > 0) {
                            int i13 = i12 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                            C6191a c6191a3 = C6191a.f25047e;
                            if (c6191a2.m5103a(c6191a3)) {
                                this.f24979q0 = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                this.f24981r0 = c6191a3;
                            }
                            i11 = i13;
                        } else if (i12 == -2 && (this.f24912B0.getSpinnerStyle() != C6193c.f25062e || !this.f24981r0.f25057o)) {
                            int max = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                            view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE));
                            int measuredHeight = view.getMeasuredHeight();
                            if (measuredHeight > 0) {
                                if (measuredHeight != max) {
                                    C6191a c6191a4 = this.f24981r0;
                                    C6191a c6191a5 = C6191a.f25045c;
                                    if (c6191a4.m5103a(c6191a5)) {
                                        this.f24979q0 = measuredHeight + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                        this.f24981r0 = c6191a5;
                                    }
                                }
                                i11 = -1;
                            }
                        }
                    }
                    if (this.f24912B0.getSpinnerStyle() == C6193c.f25062e) {
                        i11 = View.MeasureSpec.getSize(i2);
                        i7 = -1;
                        i6 = 0;
                    } else {
                        if (!this.f24912B0.getSpinnerStyle().f25066i || z) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            i11 = Math.max(0, m5148C(this.f24921H) ? this.f24956f : 0);
                        }
                        i7 = -1;
                    }
                    if (i11 != i7) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((i11 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, i6), 1073741824));
                    }
                    C6191a c6191a6 = this.f24981r0;
                    if (!c6191a6.f25057o) {
                        float f = this.f24991w0;
                        if (f < 10.0f) {
                            f *= this.f24979q0;
                        }
                        this.f24981r0 = c6191a6.m5102b();
                        this.f24912B0.mo5069j(this.f24920G0, this.f24979q0, (int) f);
                    }
                    if (z && m5148C(this.f24921H)) {
                        i9 += view.getMeasuredWidth();
                        i10 += view.getMeasuredHeight();
                    }
                }
                AbstractC6185a abstractC6185a2 = this.f24914C0;
                if (abstractC6185a2 != null && abstractC6185a2.getView() == childAt) {
                    View view2 = this.f24914C0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f24908d;
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width);
                    int i14 = this.f24983s0;
                    C6191a c6191a7 = this.f24985t0;
                    if (c6191a7.f25056n < C6191a.f25049g.f25056n) {
                        int i15 = layoutParams2.height;
                        if (i15 > 0) {
                            i14 = marginLayoutParams2.bottomMargin + i15 + marginLayoutParams2.topMargin;
                            C6191a c6191a8 = C6191a.f25047e;
                            if (c6191a7.m5103a(c6191a8)) {
                                this.f24983s0 = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                this.f24985t0 = c6191a8;
                            }
                        } else if (i15 == -2 && (this.f24914C0.getSpinnerStyle() != C6193c.f25062e || !this.f24985t0.f25057o)) {
                            int max2 = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(max2, Integer.MIN_VALUE));
                            int measuredHeight2 = view2.getMeasuredHeight();
                            if (measuredHeight2 > 0) {
                                if (measuredHeight2 != max2) {
                                    C6191a c6191a9 = this.f24985t0;
                                    C6191a c6191a10 = C6191a.f25045c;
                                    if (c6191a9.m5103a(c6191a10)) {
                                        this.f24983s0 = measuredHeight2 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                        this.f24985t0 = c6191a10;
                                    }
                                }
                                i4 = -1;
                                if (this.f24914C0.getSpinnerStyle() != C6193c.f25062e) {
                                    i4 = View.MeasureSpec.getSize(i2);
                                } else if (this.f24914C0.getSpinnerStyle().f25066i && !z) {
                                    i5 = 0;
                                    i4 = Math.max(0, m5148C(this.f24923I) ? -this.f24956f : 0);
                                    if (i4 != -1) {
                                        view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((i4 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i5), 1073741824));
                                    }
                                    c6191a = this.f24985t0;
                                    if (!c6191a.f25057o) {
                                        float f2 = this.f24993x0;
                                        if (f2 < 10.0f) {
                                            f2 *= this.f24983s0;
                                        }
                                        this.f24985t0 = c6191a.m5102b();
                                        this.f24914C0.mo5069j(this.f24920G0, this.f24983s0, (int) f2);
                                    }
                                    if (z && m5148C(this.f24923I)) {
                                        i9 += view2.getMeasuredWidth();
                                        i10 += view2.getMeasuredHeight();
                                    }
                                }
                                i5 = 0;
                                if (i4 != -1) {
                                }
                                c6191a = this.f24985t0;
                                if (!c6191a.f25057o) {
                                }
                                if (z) {
                                    i9 += view2.getMeasuredWidth();
                                    i10 += view2.getMeasuredHeight();
                                }
                            }
                        }
                    }
                    i4 = i14;
                    if (this.f24914C0.getSpinnerStyle() != C6193c.f25062e) {
                    }
                    i5 = 0;
                    if (i4 != -1) {
                    }
                    c6191a = this.f24985t0;
                    if (!c6191a.f25057o) {
                    }
                    if (z) {
                    }
                }
                AbstractC6186b abstractC6186b = this.f24916D0;
                if (abstractC6186b != null && abstractC6186b.getView() == childAt) {
                    View view3 = this.f24916D0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f24908d;
                    view3.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin + ((!z || !(this.f24912B0 != null && m5148C(this.f24921H) && m5147D(this.f24929L, this.f24912B0))) ? 0 : this.f24979q0) + ((!z || !(this.f24914C0 != null && m5148C(this.f24923I) && m5147D(this.f24931M, this.f24914C0))) ? 0 : this.f24983s0), layoutParams3.height));
                    i9 += view3.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
                    i10 += view3.getMeasuredHeight() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
                }
            }
            i8++;
            childCount = i3;
        }
        super.setMeasuredDimension(View.resolveSize(Math.max(i9 + getPaddingLeft() + getPaddingRight(), super.getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(i10 + getPaddingTop() + getPaddingBottom(), super.getSuggestedMinimumHeight()), i2));
        this.f24972n = getMeasuredWidth() / 2.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1142o
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.f24975o0.m21635a(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1142o
    public boolean onNestedPreFling(View view, float f, float f2) {
        return (this.f24938P0 && f2 > 0.0f) || m5131T(-f2) || this.f24975o0.m21634b(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1142o
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        int i3 = this.f24969l0;
        int i4 = 0;
        if (i2 * i3 > 0) {
            if (Math.abs(i2) > Math.abs(this.f24969l0)) {
                int i5 = this.f24969l0;
                this.f24969l0 = 0;
                i4 = i5;
            } else {
                this.f24969l0 -= i2;
                i4 = i2;
            }
            m5146E(this.f24969l0);
        } else if (i2 > 0 && this.f24938P0) {
            int i6 = i3 - i2;
            this.f24969l0 = i6;
            m5146E(i6);
            i4 = i2;
        }
        this.f24975o0.m21633c(i, i2 - i4, iArr, null);
        iArr[1] = iArr[1] + i4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1142o
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        AbstractC6206j abstractC6206j;
        ViewParent parent;
        AbstractC6206j abstractC6206j2;
        boolean m21630f = this.f24975o0.m21630f(i, i2, i3, i4, this.f24973n0);
        int i5 = i4 + this.f24973n0[1];
        if ((i5 < 0 && ((this.f24921H || this.f24939Q) && (this.f24969l0 != 0 || (abstractC6206j2 = this.f24967k0) == null || abstractC6206j2.mo5066a(this.f24916D0.getView())))) || (i5 > 0 && ((this.f24923I || this.f24939Q) && (this.f24969l0 != 0 || (abstractC6206j = this.f24967k0) == null || abstractC6206j.mo5065b(this.f24916D0.getView()))))) {
            EnumC6192b enumC6192b = this.f24924I0;
            if (enumC6192b == EnumC6192b.None || enumC6192b.isOpening) {
                this.f24920G0.mo5105f(i5 > 0 ? EnumC6192b.PullUpToLoad : EnumC6192b.PullDownToRefresh);
                if (!m21630f && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i6 = this.f24969l0 - i5;
            this.f24969l0 = i6;
            m5146E(i6);
        }
        if (!this.f24938P0 || i2 >= 0) {
            return;
        }
        this.f24938P0 = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1142o
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f24977p0.m21610b(view, view2, i);
        this.f24975o0.m21621o(i & 2);
        this.f24969l0 = this.f24956f;
        this.f24971m0 = true;
        m5149B(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1142o
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) && (this.f24939Q || this.f24921H || this.f24923I);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1142o
    public void onStopNestedScroll(View view) {
        this.f24977p0.m21608d(view);
        this.f24971m0 = false;
        this.f24969l0 = 0;
        m5144G();
        this.f24975o0.m21619q();
    }

    /* renamed from: p */
    public boolean m5122p() {
        return m5121q(this.f24936O0 ? 0 : 400, this.f24964j, (this.f24991w0 + this.f24995y0) / 2.0f, false);
    }

    /* renamed from: q */
    public boolean m5121q(int i, int i2, float f, boolean z) {
        if (this.f24922H0 != EnumC6192b.None || !m5148C(this.f24921H)) {
            return false;
        }
        RunnableC6178i runnableC6178i = new RunnableC6178i(f, i2, z);
        setViceState(EnumC6192b.Refreshing);
        if (i > 0) {
            this.f24918F0.postDelayed(runnableC6178i, i);
            return true;
        }
        runnableC6178i.run();
        return true;
    }

    /* renamed from: r */
    public AbstractC6190f m5120r() {
        return m5117u(true);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        View mo5055j = this.f24916D0.mo5055j();
        if ((Build.VERSION.SDK_INT >= 21 || !(mo5055j instanceof AbsListView)) && C1150w.m21563T(mo5055j)) {
            this.f24984t = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: s */
    public AbstractC6190f m5119s(int i) {
        return m5118t(i, true, false);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f24949W = z;
        this.f24975o0.m21623m(z);
    }

    protected void setStateDirectLoading(boolean z) {
        EnumC6192b enumC6192b = this.f24922H0;
        EnumC6192b enumC6192b2 = EnumC6192b.Loading;
        if (enumC6192b != enumC6192b2) {
            this.f24926J0 = System.currentTimeMillis();
            this.f24938P0 = true;
            m5145F(enumC6192b2);
            AbstractC6201e abstractC6201e = this.f24963i0;
            if (abstractC6201e != null) {
                if (z) {
                    abstractC6201e.mo5098p(this);
                }
            } else if (this.f24965j0 == null) {
                m5119s(GSYVideoView.CHANGE_DELAY_TIME);
            }
            AbstractC6185a abstractC6185a = this.f24914C0;
            if (abstractC6185a != null) {
                float f = this.f24993x0;
                if (f < 10.0f) {
                    f *= this.f24983s0;
                }
                abstractC6185a.mo5067o(this, this.f24983s0, (int) f);
            }
            AbstractC6202f abstractC6202f = this.f24965j0;
            if (abstractC6202f == null || !(this.f24914C0 instanceof AbstractC6187c)) {
                return;
            }
            if (z) {
                abstractC6202f.mo5098p(this);
            }
            float f2 = this.f24993x0;
            if (f2 < 10.0f) {
                f2 *= this.f24983s0;
            }
            this.f24965j0.m5091v((AbstractC6187c) this.f24914C0, this.f24983s0, (int) f2);
        }
    }

    protected void setStateLoading(boolean z) {
        C6169b c6169b = new C6169b(z);
        m5145F(EnumC6192b.LoadReleased);
        ValueAnimator mo5109b = this.f24920G0.mo5109b(-this.f24983s0);
        if (mo5109b != null) {
            mo5109b.addListener(c6169b);
        }
        AbstractC6185a abstractC6185a = this.f24914C0;
        if (abstractC6185a != null) {
            float f = this.f24993x0;
            if (f < 10.0f) {
                f *= this.f24983s0;
            }
            abstractC6185a.mo5075a(this, this.f24983s0, (int) f);
        }
        AbstractC6202f abstractC6202f = this.f24965j0;
        if (abstractC6202f != null) {
            AbstractC6185a abstractC6185a2 = this.f24914C0;
            if (abstractC6185a2 instanceof AbstractC6187c) {
                float f2 = this.f24993x0;
                if (f2 < 10.0f) {
                    f2 *= this.f24983s0;
                }
                abstractC6202f.m5090y((AbstractC6187c) abstractC6185a2, this.f24983s0, (int) f2);
            }
        }
        if (mo5109b == null) {
            c6169b.onAnimationEnd(null);
        }
    }

    protected void setStateRefreshing(boolean z) {
        C6170c c6170c = new C6170c(z);
        m5145F(EnumC6192b.RefreshReleased);
        ValueAnimator mo5109b = this.f24920G0.mo5109b(this.f24979q0);
        if (mo5109b != null) {
            mo5109b.addListener(c6170c);
        }
        AbstractC6185a abstractC6185a = this.f24912B0;
        if (abstractC6185a != null) {
            float f = this.f24991w0;
            if (f < 10.0f) {
                f *= this.f24979q0;
            }
            abstractC6185a.mo5075a(this, this.f24979q0, (int) f);
        }
        AbstractC6202f abstractC6202f = this.f24965j0;
        if (abstractC6202f != null) {
            AbstractC6185a abstractC6185a2 = this.f24912B0;
            if (abstractC6185a2 instanceof AbstractC6188d) {
                float f2 = this.f24991w0;
                if (f2 < 10.0f) {
                    f2 *= this.f24979q0;
                }
                abstractC6202f.m5093l((AbstractC6188d) abstractC6185a2, this.f24979q0, (int) f2);
            }
        }
        if (mo5109b == null) {
            c6170c.onAnimationEnd(null);
        }
    }

    protected void setViceState(EnumC6192b enumC6192b) {
        EnumC6192b enumC6192b2 = this.f24922H0;
        if (enumC6192b2.isDragging && enumC6192b2.isHeader != enumC6192b.isHeader) {
            m5145F(EnumC6192b.None);
        }
        if (this.f24924I0 != enumC6192b) {
            this.f24924I0 = enumC6192b;
        }
    }

    /* renamed from: t */
    public AbstractC6190f m5118t(int i, boolean z, boolean z2) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        RunnableC6175h runnableC6175h = new RunnableC6175h(i2, z2, z);
        if (i3 > 0) {
            this.f24918F0.postDelayed(runnableC6175h, i3);
        } else {
            runnableC6175h.run();
        }
        return this;
    }

    /* renamed from: u */
    public AbstractC6190f m5117u(boolean z) {
        return m5118t(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f24926J0))), (int) IjkMediaCodecInfo.RANK_SECURE) << 16 : 0, z, false);
    }

    /* renamed from: v */
    public AbstractC6190f m5116v() {
        return m5118t(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f24926J0))), (int) IjkMediaCodecInfo.RANK_SECURE) << 16, true, true);
    }

    /* renamed from: w */
    public AbstractC6190f m5115w() {
        return m5112z(true);
    }

    /* renamed from: x */
    public AbstractC6190f m5114x(int i) {
        return m5113y(i, true, Boolean.FALSE);
    }

    /* renamed from: y */
    public AbstractC6190f m5113y(int i, boolean z, Boolean bool) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        RunnableC6174g runnableC6174g = new RunnableC6174g(i2, bool, z);
        if (i3 > 0) {
            this.f24918F0.postDelayed(runnableC6174g, i3);
        } else {
            runnableC6174g.run();
        }
        return this;
    }

    /* renamed from: z */
    public AbstractC6190f m5112z(boolean z) {
        return z ? m5113y(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f24926J0))), (int) IjkMediaCodecInfo.RANK_SECURE) << 16, true, Boolean.FALSE) : m5113y(0, false, null);
    }
}
