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
import com.scwang.smart.refresh.layout.p356a.AbstractC6527a;
import com.scwang.smart.refresh.layout.p356a.AbstractC6528b;
import com.scwang.smart.refresh.layout.p356a.AbstractC6529c;
import com.scwang.smart.refresh.layout.p356a.AbstractC6530d;
import com.scwang.smart.refresh.layout.p356a.AbstractC6531e;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p357b.C6533a;
import com.scwang.smart.refresh.layout.p357b.C6535c;
import com.scwang.smart.refresh.layout.p357b.EnumC6534b;
import com.scwang.smart.refresh.layout.p358c.C6536a;
import com.scwang.smart.refresh.layout.p358c.C6537b;
import com.scwang.smart.refresh.layout.p358c.C6538c;
import com.scwang.smart.refresh.layout.p359d.AbstractC6540b;
import com.scwang.smart.refresh.layout.p359d.AbstractC6541c;
import com.scwang.smart.refresh.layout.p359d.AbstractC6542d;
import com.scwang.smart.refresh.layout.p359d.AbstractC6543e;
import com.scwang.smart.refresh.layout.p359d.AbstractC6544f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.scwang.smart.refresh.layout.p359d.AbstractC6548j;
import com.scwang.smart.refresh.layout.p360e.animationInterpolatorC6551b;
import com.scwang.smart.refresh.layout.wrapper.C6553a;
import com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper;
import com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import p006b.p028g.p038l.AbstractC1150o;
import p006b.p028g.p038l.C1147l;
import p006b.p028g.p038l.C1151p;
import p006b.p028g.p038l.C1158w;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public class SmartRefreshLayout extends ViewGroup implements AbstractC6532f, AbstractC1150o {

    /* renamed from: a */
    protected static AbstractC6540b f25663a;

    /* renamed from: b */
    protected static AbstractC6541c f25664b;

    /* renamed from: c */
    protected static AbstractC6542d f25665c;

    /* renamed from: d */
    protected static ViewGroup.MarginLayoutParams f25666d = new ViewGroup.MarginLayoutParams(-1, -1);

    /* renamed from: A */
    protected int f25667A;

    /* renamed from: A0 */
    protected float f25668A0;

    /* renamed from: B */
    protected Scroller f25669B;

    /* renamed from: B0 */
    protected AbstractC6527a f25670B0;

    /* renamed from: C */
    protected VelocityTracker f25671C;

    /* renamed from: C0 */
    protected AbstractC6527a f25672C0;

    /* renamed from: D */
    protected Interpolator f25673D;

    /* renamed from: D0 */
    protected AbstractC6528b f25674D0;

    /* renamed from: E0 */
    protected Paint f25675E0;

    /* renamed from: F0 */
    protected Handler f25676F0;

    /* renamed from: G */
    protected int[] f25677G;

    /* renamed from: G0 */
    protected AbstractC6531e f25678G0;

    /* renamed from: H */
    protected boolean f25679H;

    /* renamed from: H0 */
    protected EnumC6534b f25680H0;

    /* renamed from: I */
    protected boolean f25681I;

    /* renamed from: I0 */
    protected EnumC6534b f25682I0;

    /* renamed from: J */
    protected boolean f25683J;

    /* renamed from: J0 */
    protected long f25684J0;

    /* renamed from: K */
    protected boolean f25685K;

    /* renamed from: K0 */
    protected int f25686K0;

    /* renamed from: L */
    protected boolean f25687L;

    /* renamed from: L0 */
    protected int f25688L0;

    /* renamed from: M */
    protected boolean f25689M;

    /* renamed from: M0 */
    protected boolean f25690M0;

    /* renamed from: N */
    protected boolean f25691N;

    /* renamed from: N0 */
    protected boolean f25692N0;

    /* renamed from: O */
    protected boolean f25693O;

    /* renamed from: O0 */
    protected boolean f25694O0;

    /* renamed from: P */
    protected boolean f25695P;

    /* renamed from: P0 */
    protected boolean f25696P0;

    /* renamed from: Q */
    protected boolean f25697Q;

    /* renamed from: Q0 */
    protected boolean f25698Q0;

    /* renamed from: R */
    protected boolean f25699R;

    /* renamed from: R0 */
    protected MotionEvent f25700R0;

    /* renamed from: S */
    protected boolean f25701S;

    /* renamed from: S0 */
    protected Runnable f25702S0;

    /* renamed from: T */
    protected boolean f25703T;

    /* renamed from: T0 */
    protected ValueAnimator f25704T0;

    /* renamed from: U */
    protected boolean f25705U;

    /* renamed from: V */
    protected boolean f25706V;

    /* renamed from: W */
    protected boolean f25707W;

    /* renamed from: a0 */
    protected boolean f25708a0;

    /* renamed from: b0 */
    protected boolean f25709b0;

    /* renamed from: c0 */
    protected boolean f25710c0;

    /* renamed from: d0 */
    protected boolean f25711d0;

    /* renamed from: e */
    protected int f25712e;

    /* renamed from: e0 */
    protected boolean f25713e0;

    /* renamed from: f */
    protected int f25714f;

    /* renamed from: f0 */
    protected boolean f25715f0;

    /* renamed from: g */
    protected int f25716g;

    /* renamed from: g0 */
    protected boolean f25717g0;

    /* renamed from: h */
    protected int f25718h;

    /* renamed from: h0 */
    protected AbstractC6545g f25719h0;

    /* renamed from: i */
    protected int f25720i;

    /* renamed from: i0 */
    protected AbstractC6543e f25721i0;

    /* renamed from: j */
    protected int f25722j;

    /* renamed from: j0 */
    protected AbstractC6544f f25723j0;

    /* renamed from: k */
    protected int f25724k;

    /* renamed from: k0 */
    protected AbstractC6548j f25725k0;

    /* renamed from: l */
    protected float f25726l;

    /* renamed from: l0 */
    protected int f25727l0;

    /* renamed from: m */
    protected float f25728m;

    /* renamed from: m0 */
    protected boolean f25729m0;

    /* renamed from: n */
    protected float f25730n;

    /* renamed from: n0 */
    protected int[] f25731n0;

    /* renamed from: o */
    protected float f25732o;

    /* renamed from: o0 */
    protected C1147l f25733o0;

    /* renamed from: p */
    protected float f25734p;

    /* renamed from: p0 */
    protected C1151p f25735p0;

    /* renamed from: q */
    protected char f25736q;

    /* renamed from: q0 */
    protected int f25737q0;

    /* renamed from: r */
    protected boolean f25738r;

    /* renamed from: r0 */
    protected C6533a f25739r0;

    /* renamed from: s */
    protected boolean f25740s;

    /* renamed from: s0 */
    protected int f25741s0;

    /* renamed from: t */
    protected boolean f25742t;

    /* renamed from: t0 */
    protected C6533a f25743t0;

    /* renamed from: u */
    protected int f25744u;

    /* renamed from: u0 */
    protected int f25745u0;

    /* renamed from: v */
    protected int f25746v;

    /* renamed from: v0 */
    protected int f25747v0;

    /* renamed from: w */
    protected int f25748w;

    /* renamed from: w0 */
    protected float f25749w0;

    /* renamed from: x */
    protected int f25750x;

    /* renamed from: x0 */
    protected float f25751x0;

    /* renamed from: y */
    protected int f25752y;

    /* renamed from: y0 */
    protected float f25753y0;

    /* renamed from: z */
    protected int f25754z;

    /* renamed from: z0 */
    protected float f25755z0;

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C6510a {

        /* renamed from: a */
        static final /* synthetic */ int[] f25756a;

        static {
            int[] iArr = new int[EnumC6534b.values().length];
            f25756a = iArr;
            try {
                iArr[EnumC6534b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25756a[EnumC6534b.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25756a[EnumC6534b.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25756a[EnumC6534b.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25756a[EnumC6534b.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25756a[EnumC6534b.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25756a[EnumC6534b.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25756a[EnumC6534b.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f25756a[EnumC6534b.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f25756a[EnumC6534b.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f25756a[EnumC6534b.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f25756a[EnumC6534b.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$b */
    /* loaded from: classes.dex */
    public class C6511b extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f25757a;

        C6511b(boolean z) {
            SmartRefreshLayout.this = r1;
            this.f25757a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.f25757a);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$c */
    /* loaded from: classes.dex */
    public class C6512c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f25759a;

        C6512c(boolean z) {
            SmartRefreshLayout.this = r1;
            this.f25759a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.f25684J0 = System.currentTimeMillis();
                SmartRefreshLayout.this.m5272F(EnumC6534b.Refreshing);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                AbstractC6545g abstractC6545g = smartRefreshLayout.f25719h0;
                if (abstractC6545g != null) {
                    if (this.f25759a) {
                        abstractC6545g.mo5216p(smartRefreshLayout);
                    }
                } else if (smartRefreshLayout.f25723j0 == null) {
                    smartRefreshLayout.m5241x(3000);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                AbstractC6527a abstractC6527a = smartRefreshLayout2.f25670B0;
                if (abstractC6527a != null) {
                    float f = smartRefreshLayout2.f25749w0;
                    if (f < 10.0f) {
                        f *= smartRefreshLayout2.f25737q0;
                    }
                    abstractC6527a.mo5194j(smartRefreshLayout2, smartRefreshLayout2.f25737q0, (int) f);
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                AbstractC6544f abstractC6544f = smartRefreshLayout3.f25723j0;
                if (abstractC6544f == null || !(smartRefreshLayout3.f25670B0 instanceof AbstractC6530d)) {
                    return;
                }
                if (this.f25759a) {
                    abstractC6544f.mo5216p(smartRefreshLayout3);
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                float f2 = smartRefreshLayout4.f25749w0;
                if (f2 < 10.0f) {
                    f2 *= smartRefreshLayout4.f25737q0;
                }
                smartRefreshLayout4.f25723j0.m5219g((AbstractC6530d) smartRefreshLayout4.f25670B0, smartRefreshLayout4.f25737q0, (int) f2);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$d */
    /* loaded from: classes.dex */
    public class C6513d extends AnimatorListenerAdapter {
        C6513d() {
            SmartRefreshLayout.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            EnumC6534b enumC6534b;
            EnumC6534b enumC6534b2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f25704T0 = null;
                if (smartRefreshLayout.f25714f == 0 && (enumC6534b = smartRefreshLayout.f25680H0) != (enumC6534b2 = EnumC6534b.None) && !enumC6534b.isOpening && !enumC6534b.isDragging) {
                    smartRefreshLayout.m5272F(enumC6534b2);
                    return;
                }
                EnumC6534b enumC6534b3 = smartRefreshLayout.f25680H0;
                if (enumC6534b3 == smartRefreshLayout.f25682I0) {
                    return;
                }
                smartRefreshLayout.setViceState(enumC6534b3);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$e */
    /* loaded from: classes.dex */
    public class C6514e implements ValueAnimator.AnimatorUpdateListener {
        C6514e() {
            SmartRefreshLayout.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout.this.f25678G0.mo5234d(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$f */
    /* loaded from: classes.dex */
    public class RunnableC6515f implements Runnable {
        RunnableC6515f() {
            SmartRefreshLayout.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            AbstractC6543e abstractC6543e = smartRefreshLayout.f25721i0;
            if (abstractC6543e != null) {
                abstractC6543e.mo5225l(smartRefreshLayout);
            } else if (smartRefreshLayout.f25723j0 == null) {
                smartRefreshLayout.m5246s(GSYVideoView.CHANGE_DELAY_TIME);
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            AbstractC6544f abstractC6544f = smartRefreshLayout2.f25723j0;
            if (abstractC6544f != null) {
                abstractC6544f.mo5225l(smartRefreshLayout2);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$g */
    /* loaded from: classes.dex */
    public class RunnableC6516g implements Runnable {

        /* renamed from: a */
        int f25764a = 0;

        /* renamed from: b */
        final /* synthetic */ int f25765b;

        /* renamed from: c */
        final /* synthetic */ Boolean f25766c;

        /* renamed from: d */
        final /* synthetic */ boolean f25767d;

        RunnableC6516g(int i, Boolean bool, boolean z) {
            SmartRefreshLayout.this = r1;
            this.f25765b = i;
            this.f25766c = bool;
            this.f25767d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.f25764a;
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
            if (i == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                EnumC6534b enumC6534b = smartRefreshLayout.f25680H0;
                EnumC6534b enumC6534b2 = EnumC6534b.None;
                if (enumC6534b == enumC6534b2 && smartRefreshLayout.f25682I0 == EnumC6534b.Refreshing) {
                    smartRefreshLayout.f25682I0 = enumC6534b2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.f25704T0;
                    if (valueAnimator != null && enumC6534b.isHeader && (enumC6534b.isDragging || enumC6534b == EnumC6534b.RefreshReleased)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.f25704T0.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.f25704T0 = null;
                        if (smartRefreshLayout2.f25678G0.mo5236b(0) == null) {
                            SmartRefreshLayout.this.m5272F(enumC6534b2);
                        } else {
                            SmartRefreshLayout.this.m5272F(EnumC6534b.PullDownCanceled);
                        }
                    } else if (enumC6534b == EnumC6534b.Refreshing && smartRefreshLayout.f25670B0 != null && smartRefreshLayout.f25674D0 != null) {
                        this.f25764a = i + 1;
                        smartRefreshLayout.f25676F0.postDelayed(this, this.f25765b);
                        SmartRefreshLayout.this.m5272F(EnumC6534b.RefreshFinish);
                        if (this.f25766c == Boolean.FALSE) {
                            SmartRefreshLayout.this.m5266L(false);
                        }
                    }
                }
                if (this.f25766c != Boolean.TRUE) {
                    return;
                }
                SmartRefreshLayout.this.m5266L(true);
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int mo5198e = smartRefreshLayout3.f25670B0.mo5198e(smartRefreshLayout3, this.f25767d);
            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
            AbstractC6544f abstractC6544f = smartRefreshLayout4.f25723j0;
            if (abstractC6544f != null) {
                AbstractC6527a abstractC6527a = smartRefreshLayout4.f25670B0;
                if (abstractC6527a instanceof AbstractC6530d) {
                    abstractC6544f.m5217t((AbstractC6530d) abstractC6527a, this.f25767d);
                }
            }
            if (mo5198e >= Integer.MAX_VALUE) {
                return;
            }
            SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
            if (smartRefreshLayout5.f25738r || smartRefreshLayout5.f25729m0) {
                long currentTimeMillis = System.currentTimeMillis();
                SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                if (smartRefreshLayout6.f25738r) {
                    float f = smartRefreshLayout6.f25732o;
                    smartRefreshLayout6.f25728m = f;
                    smartRefreshLayout6.f25718h = 0;
                    smartRefreshLayout6.f25738r = false;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout6.f25730n, (f + smartRefreshLayout6.f25714f) - (smartRefreshLayout6.f25712e * 2), 0));
                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout7.f25730n, smartRefreshLayout7.f25732o + smartRefreshLayout7.f25714f, 0));
                }
                SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                if (smartRefreshLayout8.f25729m0) {
                    smartRefreshLayout8.f25727l0 = 0;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout8.f25730n, smartRefreshLayout8.f25732o, 0));
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    smartRefreshLayout9.f25729m0 = false;
                    smartRefreshLayout9.f25718h = 0;
                }
            }
            SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
            int i2 = smartRefreshLayout10.f25714f;
            if (i2 <= 0) {
                if (i2 < 0) {
                    smartRefreshLayout10.m5251i(0, mo5198e, smartRefreshLayout10.f25673D, smartRefreshLayout10.f25722j);
                    return;
                }
                smartRefreshLayout10.f25678G0.mo5234d(0, false);
                SmartRefreshLayout.this.f25678G0.mo5232f(EnumC6534b.None);
                return;
            }
            ValueAnimator m5251i = smartRefreshLayout10.m5251i(0, mo5198e, smartRefreshLayout10.f25673D, smartRefreshLayout10.f25722j);
            SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
            if (smartRefreshLayout11.f25705U) {
                animatorUpdateListener = smartRefreshLayout11.f25674D0.mo5185g(smartRefreshLayout11.f25714f);
            }
            if (m5251i == null || animatorUpdateListener == null) {
                return;
            }
            m5251i.addUpdateListener(animatorUpdateListener);
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h */
    /* loaded from: classes.dex */
    public class RunnableC6517h implements Runnable {

        /* renamed from: a */
        int f25769a = 0;

        /* renamed from: b */
        final /* synthetic */ int f25770b;

        /* renamed from: c */
        final /* synthetic */ boolean f25771c;

        /* renamed from: d */
        final /* synthetic */ boolean f25772d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a */
        /* loaded from: classes.dex */
        public class RunnableC6518a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ int f25774a;

            /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a$a */
            /* loaded from: classes.dex */
            class C6519a extends AnimatorListenerAdapter {
                C6519a() {
                    RunnableC6518a.this = r1;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (animator == null || animator.getDuration() != 0) {
                        RunnableC6517h runnableC6517h = RunnableC6517h.this;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.f25696P0 = false;
                        if (runnableC6517h.f25771c) {
                            smartRefreshLayout.m5266L(true);
                        }
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.f25680H0 != EnumC6534b.LoadFinish) {
                            return;
                        }
                        smartRefreshLayout2.m5272F(EnumC6534b.None);
                    }
                }
            }

            RunnableC6518a(int i) {
                RunnableC6517h.this = r1;
                this.f25774a = i;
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
                if (!smartRefreshLayout.f25703T || this.f25774a >= 0) {
                    animatorUpdateListener = null;
                } else {
                    animatorUpdateListener = smartRefreshLayout.f25674D0.mo5185g(smartRefreshLayout.f25714f);
                    if (animatorUpdateListener != null) {
                        animatorUpdateListener.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                }
                C6519a c6519a = new C6519a();
                RunnableC6517h runnableC6517h = RunnableC6517h.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i = smartRefreshLayout2.f25714f;
                if (i <= 0) {
                    if (animatorUpdateListener != null || i == 0) {
                        ValueAnimator valueAnimator2 = smartRefreshLayout2.f25704T0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.setDuration(0L);
                            SmartRefreshLayout.this.f25704T0.cancel();
                            SmartRefreshLayout.this.f25704T0 = null;
                        }
                        SmartRefreshLayout.this.f25678G0.mo5234d(0, false);
                        SmartRefreshLayout.this.f25678G0.mo5232f(EnumC6534b.None);
                    } else if (runnableC6517h.f25771c && smartRefreshLayout2.f25691N) {
                        int i2 = smartRefreshLayout2.f25741s0;
                        if (i < (-i2)) {
                            valueAnimator = smartRefreshLayout2.f25678G0.mo5236b(-i2);
                            if (valueAnimator != null) {
                                valueAnimator.addListener(c6519a);
                                return;
                            } else {
                                c6519a.onAnimationEnd(null);
                                return;
                            }
                        }
                        smartRefreshLayout2.m5272F(EnumC6534b.None);
                    }
                    valueAnimator = null;
                    if (valueAnimator != null) {
                    }
                }
                valueAnimator = smartRefreshLayout2.f25678G0.mo5236b(0);
                if (valueAnimator != null) {
                }
            }
        }

        RunnableC6517h(int i, boolean z, boolean z2) {
            SmartRefreshLayout.this = r1;
            this.f25770b = i;
            this.f25771c = z;
            this.f25772d = z2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x00b0, code lost:
            if (r6.f25674D0.mo5184h() != false) goto L49;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            int i = this.f25769a;
            long j = 0;
            boolean z = true;
            if (i == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                EnumC6534b enumC6534b = smartRefreshLayout.f25680H0;
                EnumC6534b enumC6534b2 = EnumC6534b.None;
                if (enumC6534b == enumC6534b2 && smartRefreshLayout.f25682I0 == EnumC6534b.Loading) {
                    smartRefreshLayout.f25682I0 = enumC6534b2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.f25704T0;
                    if (valueAnimator != null && ((enumC6534b.isDragging || enumC6534b == EnumC6534b.LoadReleased) && enumC6534b.isFooter)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.f25704T0.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.f25704T0 = null;
                        if (smartRefreshLayout2.f25678G0.mo5236b(0) == null) {
                            SmartRefreshLayout.this.m5272F(enumC6534b2);
                        } else {
                            SmartRefreshLayout.this.m5272F(EnumC6534b.PullUpCanceled);
                        }
                    } else if (enumC6534b == EnumC6534b.Loading && smartRefreshLayout.f25672C0 != null && smartRefreshLayout.f25674D0 != null) {
                        this.f25769a = i + 1;
                        smartRefreshLayout.f25676F0.postDelayed(this, this.f25770b);
                        SmartRefreshLayout.this.m5272F(EnumC6534b.LoadFinish);
                        return;
                    }
                }
                if (!this.f25771c) {
                    return;
                }
                SmartRefreshLayout.this.m5266L(true);
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int mo5198e = smartRefreshLayout3.f25672C0.mo5198e(smartRefreshLayout3, this.f25772d);
            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
            AbstractC6544f abstractC6544f = smartRefreshLayout4.f25723j0;
            if (abstractC6544f != null) {
                AbstractC6527a abstractC6527a = smartRefreshLayout4.f25672C0;
                if (abstractC6527a instanceof AbstractC6529c) {
                    abstractC6544f.m5224A((AbstractC6529c) abstractC6527a, this.f25772d);
                }
            }
            if (mo5198e >= Integer.MAX_VALUE) {
                return;
            }
            if (this.f25771c) {
                SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                if (smartRefreshLayout5.f25691N) {
                    if (smartRefreshLayout5.f25714f < 0) {
                    }
                }
            }
            z = false;
            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
            int i2 = smartRefreshLayout6.f25714f;
            int max = i2 - (z ? Math.max(i2, -smartRefreshLayout6.f25741s0) : 0);
            SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
            if (smartRefreshLayout7.f25738r || smartRefreshLayout7.f25729m0) {
                long currentTimeMillis = System.currentTimeMillis();
                SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                if (smartRefreshLayout8.f25738r) {
                    float f = smartRefreshLayout8.f25732o;
                    smartRefreshLayout8.f25728m = f;
                    smartRefreshLayout8.f25718h = smartRefreshLayout8.f25714f - max;
                    smartRefreshLayout8.f25738r = false;
                    float f2 = smartRefreshLayout8.f25689M ? max : 0;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout8.f25730n, f + f2 + (smartRefreshLayout8.f25712e * 2), 0));
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout9.f25730n, smartRefreshLayout9.f25732o + f2, 0));
                }
                SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                if (smartRefreshLayout10.f25729m0) {
                    smartRefreshLayout10.f25727l0 = 0;
                    SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout10.f25730n, smartRefreshLayout10.f25732o, 0));
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    smartRefreshLayout11.f25729m0 = false;
                    smartRefreshLayout11.f25718h = 0;
                }
            }
            Handler handler = SmartRefreshLayout.this.f25676F0;
            RunnableC6518a runnableC6518a = new RunnableC6518a(max);
            if (SmartRefreshLayout.this.f25714f < 0) {
                j = mo5198e;
            }
            handler.postDelayed(runnableC6518a, j);
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$i */
    /* loaded from: classes.dex */
    public class RunnableC6520i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ float f25777a;

        /* renamed from: b */
        final /* synthetic */ int f25778b;

        /* renamed from: c */
        final /* synthetic */ boolean f25779c;

        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$i$a */
        /* loaded from: classes.dex */
        class C6521a implements ValueAnimator.AnimatorUpdateListener {
            C6521a() {
                RunnableC6520i.this = r1;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.f25704T0 == null || smartRefreshLayout.f25670B0 == null) {
                    return;
                }
                smartRefreshLayout.f25678G0.mo5234d(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
            }
        }

        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$i$b */
        /* loaded from: classes.dex */
        class C6522b extends AnimatorListenerAdapter {
            C6522b() {
                RunnableC6520i.this = r1;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f25704T0 = null;
                    if (smartRefreshLayout.f25670B0 == null) {
                        smartRefreshLayout.f25678G0.mo5232f(EnumC6534b.None);
                        return;
                    }
                    EnumC6534b enumC6534b = smartRefreshLayout.f25680H0;
                    EnumC6534b enumC6534b2 = EnumC6534b.ReleaseToRefresh;
                    if (enumC6534b != enumC6534b2) {
                        smartRefreshLayout.f25678G0.mo5232f(enumC6534b2);
                    }
                    RunnableC6520i runnableC6520i = RunnableC6520i.this;
                    SmartRefreshLayout.this.setStateRefreshing(!runnableC6520i.f25779c);
                }
            }
        }

        RunnableC6520i(float f, int i, boolean z) {
            SmartRefreshLayout.this = r1;
            this.f25777a = f;
            this.f25778b = i;
            this.f25779c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f25682I0 != EnumC6534b.Refreshing) {
                return;
            }
            ValueAnimator valueAnimator = smartRefreshLayout.f25704T0;
            if (valueAnimator != null) {
                valueAnimator.setDuration(0L);
                SmartRefreshLayout.this.f25704T0.cancel();
                SmartRefreshLayout.this.f25704T0 = null;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            smartRefreshLayout2.f25730n = smartRefreshLayout2.getMeasuredWidth() / 2.0f;
            SmartRefreshLayout.this.f25678G0.mo5232f(EnumC6534b.PullDownToRefresh);
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int i = smartRefreshLayout3.f25737q0;
            float f = i == 0 ? smartRefreshLayout3.f25753y0 : i;
            float f2 = this.f25777a;
            if (f2 < 10.0f) {
                f2 *= f;
            }
            smartRefreshLayout3.f25704T0 = ValueAnimator.ofInt(smartRefreshLayout3.f25714f, (int) f2);
            SmartRefreshLayout.this.f25704T0.setDuration(this.f25778b);
            SmartRefreshLayout.this.f25704T0.setInterpolator(new animationInterpolatorC6551b(animationInterpolatorC6551b.f25869a));
            SmartRefreshLayout.this.f25704T0.addUpdateListener(new C6521a());
            SmartRefreshLayout.this.f25704T0.addListener(new C6522b());
            SmartRefreshLayout.this.f25704T0.start();
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$j */
    /* loaded from: classes.dex */
    public class RunnableC6523j implements Runnable {

        /* renamed from: c */
        int f25785c;

        /* renamed from: f */
        float f25788f;

        /* renamed from: a */
        int f25783a = 0;

        /* renamed from: b */
        int f25784b = 10;

        /* renamed from: e */
        float f25787e = 0.0f;

        /* renamed from: d */
        long f25786d = AnimationUtils.currentAnimationTimeMillis();

        RunnableC6523j(float f, int i) {
            SmartRefreshLayout.this = r4;
            this.f25788f = f;
            this.f25785c = i;
            r4.f25676F0.postDelayed(this, this.f25784b);
            r4.f25678G0.mo5232f(f > 0.0f ? EnumC6534b.PullDownToRefresh : EnumC6534b.PullUpToLoad);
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
            AbstractC6531e abstractC6531e;
            EnumC6534b enumC6534b;
            SmartRefreshLayout smartRefreshLayout;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            if (smartRefreshLayout2.f25702S0 != this || smartRefreshLayout2.f25680H0.isFinishing) {
                return;
            }
            if (Math.abs(smartRefreshLayout2.f25714f) < Math.abs(this.f25785c)) {
                d = this.f25788f;
                d2 = 0.949999988079071d;
            } else if (this.f25785c != 0) {
                d = this.f25788f;
                d2 = 0.44999998807907104d;
            } else {
                d = this.f25788f;
                d2 = 0.8500000238418579d;
            }
            this.f25783a = this.f25783a + 1;
            this.f25788f = (float) (d * Math.pow(d2, i * 2));
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f = this.f25788f * ((((float) (currentAnimationTimeMillis - this.f25786d)) * 1.0f) / 1000.0f);
            if (Math.abs(f) >= 1.0f) {
                this.f25786d = currentAnimationTimeMillis;
                float f2 = this.f25787e + f;
                this.f25787e = f2;
                SmartRefreshLayout.this.m5273E(f2);
                SmartRefreshLayout.this.f25676F0.postDelayed(this, this.f25784b);
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            EnumC6534b enumC6534b2 = smartRefreshLayout3.f25682I0;
            boolean z = enumC6534b2.isDragging;
            if (!z || !enumC6534b2.isHeader) {
                if (z && enumC6534b2.isFooter) {
                    abstractC6531e = smartRefreshLayout3.f25678G0;
                    enumC6534b = EnumC6534b.PullUpCanceled;
                }
                smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f25702S0 = null;
                if (Math.abs(smartRefreshLayout.f25714f) >= Math.abs(this.f25785c)) {
                    return;
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                smartRefreshLayout4.m5251i(this.f25785c, 0, smartRefreshLayout4.f25673D, Math.min(Math.max((int) animationInterpolatorC6551b.m5205i(Math.abs(SmartRefreshLayout.this.f25714f - this.f25785c)), 30), 100) * 10);
                return;
            }
            abstractC6531e = smartRefreshLayout3.f25678G0;
            enumC6534b = EnumC6534b.PullDownCanceled;
            abstractC6531e.mo5232f(enumC6534b);
            smartRefreshLayout = SmartRefreshLayout.this;
            smartRefreshLayout.f25702S0 = null;
            if (Math.abs(smartRefreshLayout.f25714f) >= Math.abs(this.f25785c)) {
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$k */
    /* loaded from: classes.dex */
    public class RunnableC6524k implements Runnable {

        /* renamed from: a */
        int f25790a;

        /* renamed from: d */
        float f25793d;

        /* renamed from: b */
        int f25791b = 0;

        /* renamed from: c */
        int f25792c = 10;

        /* renamed from: e */
        float f25794e = 0.98f;

        /* renamed from: f */
        long f25795f = 0;

        /* renamed from: g */
        long f25796g = AnimationUtils.currentAnimationTimeMillis();

        RunnableC6524k(float f) {
            SmartRefreshLayout.this = r3;
            this.f25793d = f;
            this.f25790a = r3.f25714f;
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x0057, code lost:
            if (r0.f25714f > r0.f25737q0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0049, code lost:
            if (r0.f25714f >= (-r0.f25741s0)) goto L45;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Runnable m5238a() {
            EnumC6534b enumC6534b;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            EnumC6534b enumC6534b2 = smartRefreshLayout.f25680H0;
            if (enumC6534b2.isFinishing) {
                return null;
            }
            if (smartRefreshLayout.f25714f != 0) {
                if (enumC6534b2.isOpening || (smartRefreshLayout.f25710c0 && smartRefreshLayout.f25691N && smartRefreshLayout.f25711d0 && smartRefreshLayout.m5275C(smartRefreshLayout.f25681I))) {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.f25680H0 == EnumC6534b.Loading || (smartRefreshLayout2.f25710c0 && smartRefreshLayout2.f25691N && smartRefreshLayout2.f25711d0 && smartRefreshLayout2.m5275C(smartRefreshLayout2.f25681I))) {
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    }
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (smartRefreshLayout4.f25680H0 == EnumC6534b.Refreshing) {
                    }
                }
                int i = 0;
                int i2 = SmartRefreshLayout.this.f25714f;
                float f = this.f25793d;
                int i3 = i2;
                while (true) {
                    if (i2 * i3 <= 0) {
                        break;
                    }
                    i++;
                    f = (float) (f * Math.pow(this.f25794e, (this.f25792c * i) / 10.0f));
                    float f2 = ((this.f25792c * 1.0f) / 1000.0f) * f;
                    if (Math.abs(f2) < 1.0f) {
                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                        EnumC6534b enumC6534b3 = smartRefreshLayout5.f25680H0;
                        if (!enumC6534b3.isOpening || ((enumC6534b3 == (enumC6534b = EnumC6534b.Refreshing) && i3 > smartRefreshLayout5.f25737q0) || (enumC6534b3 != enumC6534b && i3 < (-smartRefreshLayout5.f25741s0)))) {
                            return null;
                        }
                    } else {
                        i3 = (int) (i3 + f2);
                    }
                }
            }
            this.f25795f = AnimationUtils.currentAnimationTimeMillis();
            SmartRefreshLayout.this.f25676F0.postDelayed(this, this.f25792c);
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f25702S0 != this || smartRefreshLayout.f25680H0.isFinishing) {
                return;
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float pow = (float) (this.f25793d * Math.pow(this.f25794e, ((float) (currentAnimationTimeMillis - this.f25795f)) / (1000.0f / this.f25792c)));
            this.f25793d = pow;
            float f = pow * ((((float) (currentAnimationTimeMillis - this.f25796g)) * 1.0f) / 1000.0f);
            if (Math.abs(f) <= 1.0f) {
                SmartRefreshLayout.this.f25702S0 = null;
                return;
            }
            this.f25796g = currentAnimationTimeMillis;
            int i = (int) (this.f25790a + f);
            this.f25790a = i;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            if (smartRefreshLayout2.f25714f * i > 0) {
                smartRefreshLayout2.f25678G0.mo5234d(i, true);
                SmartRefreshLayout.this.f25676F0.postDelayed(this, this.f25792c);
                return;
            }
            smartRefreshLayout2.f25702S0 = null;
            smartRefreshLayout2.f25678G0.mo5234d(0, true);
            animationInterpolatorC6551b.m5210d(SmartRefreshLayout.this.f25674D0.mo5182j(), (int) (-this.f25793d));
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            if (!smartRefreshLayout3.f25696P0 || f <= 0.0f) {
                return;
            }
            smartRefreshLayout3.f25696P0 = false;
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$l */
    /* loaded from: classes.dex */
    public static class C6525l extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f25798a;

        /* renamed from: b */
        public C6535c f25799b;

        public C6525l(int i, int i2) {
            super(i, i2);
            this.f25798a = 0;
            this.f25799b = null;
        }

        public C6525l(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f25798a = 0;
            this.f25799b = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6538c.f25839M);
            this.f25798a = obtainStyledAttributes.getColor(C6538c.f25840N, this.f25798a);
            int i = C6538c.f25841O;
            if (obtainStyledAttributes.hasValue(i)) {
                this.f25799b = C6535c.f25821f[obtainStyledAttributes.getInt(i, C6535c.f25816a.f25822g)];
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$m */
    /* loaded from: classes.dex */
    public class C6526m implements AbstractC6531e {
        public C6526m() {
            SmartRefreshLayout.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6531e
        /* renamed from: a */
        public AbstractC6531e mo5237a() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f25680H0 == EnumC6534b.TwoLevel) {
                smartRefreshLayout.f25678G0.mo5232f(EnumC6534b.TwoLevelFinish);
                if (SmartRefreshLayout.this.f25714f == 0) {
                    mo5234d(0, false);
                    SmartRefreshLayout.this.m5272F(EnumC6534b.None);
                } else {
                    mo5236b(0).setDuration(SmartRefreshLayout.this.f25720i);
                }
            }
            return this;
        }

        @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6531e
        /* renamed from: b */
        public ValueAnimator mo5236b(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.m5251i(i, 0, smartRefreshLayout.f25673D, smartRefreshLayout.f25722j);
        }

        @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6531e
        /* renamed from: c */
        public AbstractC6532f mo5235c() {
            return SmartRefreshLayout.this;
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
        @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6531e
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public AbstractC6531e mo5234d(int i, boolean z) {
            int i2;
            int i3;
            AbstractC6544f abstractC6544f;
            AbstractC6544f abstractC6544f2;
            int i4;
            boolean z2;
            AbstractC6527a abstractC6527a;
            AbstractC6527a abstractC6527a2;
            AbstractC6531e abstractC6531e;
            EnumC6534b enumC6534b;
            AbstractC6527a abstractC6527a3;
            AbstractC6527a abstractC6527a4;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f25714f != i || (((abstractC6527a3 = smartRefreshLayout.f25670B0) != null && abstractC6527a3.mo5199d()) || ((abstractC6527a4 = SmartRefreshLayout.this.f25672C0) != null && abstractC6527a4.mo5199d()))) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i5 = smartRefreshLayout2.f25714f;
                smartRefreshLayout2.f25714f = i;
                if (z) {
                    EnumC6534b enumC6534b2 = smartRefreshLayout2.f25682I0;
                    if (enumC6534b2.isDragging || enumC6534b2.isOpening) {
                        float f = i;
                        float f2 = smartRefreshLayout2.f25753y0;
                        if (f2 < 10.0f) {
                            f2 *= smartRefreshLayout2.f25737q0;
                        }
                        if (f <= f2) {
                            float f3 = -i;
                            float f4 = smartRefreshLayout2.f25755z0;
                            if (f4 < 10.0f) {
                                f4 *= smartRefreshLayout2.f25741s0;
                            }
                            if (f3 > f4 && !smartRefreshLayout2.f25710c0) {
                                abstractC6531e = smartRefreshLayout2.f25678G0;
                                enumC6534b = EnumC6534b.ReleaseToLoad;
                            } else if (i < 0 && !smartRefreshLayout2.f25710c0) {
                                abstractC6531e = smartRefreshLayout2.f25678G0;
                                enumC6534b = EnumC6534b.PullUpToLoad;
                            } else if (i > 0) {
                                abstractC6531e = smartRefreshLayout2.f25678G0;
                                enumC6534b = EnumC6534b.PullDownToRefresh;
                            }
                            abstractC6531e.mo5232f(enumC6534b);
                        } else if (smartRefreshLayout2.f25680H0 != EnumC6534b.ReleaseToTwoLevel) {
                            abstractC6531e = smartRefreshLayout2.f25678G0;
                            enumC6534b = EnumC6534b.ReleaseToRefresh;
                            abstractC6531e.mo5232f(enumC6534b);
                        }
                    }
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                if (smartRefreshLayout3.f25674D0 != null) {
                    if (i >= 0) {
                        if (smartRefreshLayout3.m5274D(smartRefreshLayout3.f25687L, smartRefreshLayout3.f25670B0)) {
                            i4 = i;
                        } else if (i5 < 0) {
                            i4 = 0;
                        }
                        z2 = true;
                        if (i <= 0) {
                            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                            if (smartRefreshLayout4.m5274D(smartRefreshLayout4.f25689M, smartRefreshLayout4.f25672C0)) {
                                i4 = i;
                            } else if (i5 > 0) {
                                i4 = 0;
                            }
                            z2 = true;
                        }
                        if (z2) {
                            SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                            smartRefreshLayout5.f25674D0.mo5187e(i4, smartRefreshLayout5.f25748w, smartRefreshLayout5.f25750x);
                            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                            if (smartRefreshLayout6.f25710c0 && smartRefreshLayout6.f25711d0 && smartRefreshLayout6.f25691N) {
                                AbstractC6527a abstractC6527a5 = smartRefreshLayout6.f25672C0;
                                if ((abstractC6527a5 instanceof AbstractC6529c) && abstractC6527a5.getSpinnerStyle() == C6535c.f25816a) {
                                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                                    if (smartRefreshLayout7.m5275C(smartRefreshLayout7.f25681I)) {
                                        SmartRefreshLayout.this.f25672C0.getView().setTranslationY(Math.max(0, i4));
                                    }
                                }
                            }
                            SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                            boolean z3 = (smartRefreshLayout8.f25683J && (abstractC6527a2 = smartRefreshLayout8.f25670B0) != null && abstractC6527a2.getSpinnerStyle() == C6535c.f25818c) || SmartRefreshLayout.this.f25686K0 != 0;
                            SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                            boolean z4 = (smartRefreshLayout9.f25685K && (abstractC6527a = smartRefreshLayout9.f25672C0) != null && abstractC6527a.getSpinnerStyle() == C6535c.f25818c) || SmartRefreshLayout.this.f25688L0 != 0;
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
                if ((i >= 0 || i5 > 0) && SmartRefreshLayout.this.f25670B0 != null) {
                    int max = Math.max(i, 0);
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    int i6 = smartRefreshLayout10.f25737q0;
                    float f5 = smartRefreshLayout10.f25749w0;
                    if (f5 < 10.0f) {
                        f5 *= i6;
                    }
                    int i7 = (int) f5;
                    float f6 = max * 1.0f;
                    float f7 = smartRefreshLayout10.f25753y0;
                    if (f7 < 10.0f) {
                        f7 *= i6;
                    }
                    float f8 = f6 / f7;
                    if (smartRefreshLayout10.m5275C(smartRefreshLayout10.f25679H) || (SmartRefreshLayout.this.f25680H0 == EnumC6534b.RefreshFinish && !z)) {
                        SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                        if (i5 != smartRefreshLayout11.f25714f) {
                            if (smartRefreshLayout11.f25670B0.getSpinnerStyle() == C6535c.f25816a) {
                                SmartRefreshLayout.this.f25670B0.getView().setTranslationY(SmartRefreshLayout.this.f25714f);
                                SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                                if (smartRefreshLayout12.f25686K0 != 0 && smartRefreshLayout12.f25675E0 != null && !smartRefreshLayout12.m5274D(smartRefreshLayout12.f25687L, smartRefreshLayout12.f25670B0)) {
                                    smartRefreshLayout2.invalidate();
                                }
                            } else if (SmartRefreshLayout.this.f25670B0.getSpinnerStyle().f25824i) {
                                View view = SmartRefreshLayout.this.f25670B0.getView();
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : SmartRefreshLayout.f25666d;
                                view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((SmartRefreshLayout.this.f25714f - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                                int i8 = marginLayoutParams.leftMargin;
                                int i9 = marginLayoutParams.topMargin + SmartRefreshLayout.this.f25745u0;
                                view.layout(i8, i9, view.getMeasuredWidth() + i8, view.getMeasuredHeight() + i9);
                            }
                            i2 = i7;
                            i3 = i6;
                            SmartRefreshLayout.this.f25670B0.mo5197f(z, f8, max, i6, i2);
                        } else {
                            i2 = i7;
                            i3 = i6;
                        }
                        if (z && SmartRefreshLayout.this.f25670B0.mo5199d()) {
                            int i10 = (int) SmartRefreshLayout.this.f25730n;
                            int width = smartRefreshLayout2.getWidth();
                            SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                            smartRefreshLayout13.f25670B0.mo5200c(smartRefreshLayout13.f25730n / (width == 0 ? 1 : width), i10, width);
                        }
                    } else {
                        i2 = i7;
                        i3 = i6;
                    }
                    SmartRefreshLayout smartRefreshLayout14 = SmartRefreshLayout.this;
                    if (i5 != smartRefreshLayout14.f25714f && (abstractC6544f = smartRefreshLayout14.f25723j0) != null) {
                        AbstractC6527a abstractC6527a6 = smartRefreshLayout14.f25670B0;
                        if (abstractC6527a6 instanceof AbstractC6530d) {
                            abstractC6544f.m5218n((AbstractC6530d) abstractC6527a6, z, f8, max, i3, i2);
                        }
                    }
                }
                if ((i <= 0 || i5 < 0) && SmartRefreshLayout.this.f25672C0 != null) {
                    int i11 = -Math.min(i, 0);
                    SmartRefreshLayout smartRefreshLayout15 = SmartRefreshLayout.this;
                    int i12 = smartRefreshLayout15.f25741s0;
                    float f9 = smartRefreshLayout15.f25751x0;
                    if (f9 < 10.0f) {
                        f9 *= i12;
                    }
                    int i13 = (int) f9;
                    float f10 = i11 * 1.0f;
                    float f11 = smartRefreshLayout15.f25755z0;
                    if (f11 < 10.0f) {
                        f11 *= i12;
                    }
                    float f12 = f10 / f11;
                    if (smartRefreshLayout15.m5275C(smartRefreshLayout15.f25681I) || (SmartRefreshLayout.this.f25680H0 == EnumC6534b.LoadFinish && !z)) {
                        SmartRefreshLayout smartRefreshLayout16 = SmartRefreshLayout.this;
                        if (i5 != smartRefreshLayout16.f25714f) {
                            if (smartRefreshLayout16.f25672C0.getSpinnerStyle() == C6535c.f25816a) {
                                SmartRefreshLayout.this.f25672C0.getView().setTranslationY(SmartRefreshLayout.this.f25714f);
                                SmartRefreshLayout smartRefreshLayout17 = SmartRefreshLayout.this;
                                if (smartRefreshLayout17.f25688L0 != 0 && smartRefreshLayout17.f25675E0 != null && !smartRefreshLayout17.m5274D(smartRefreshLayout17.f25689M, smartRefreshLayout17.f25672C0)) {
                                    smartRefreshLayout2.invalidate();
                                }
                            } else if (SmartRefreshLayout.this.f25672C0.getSpinnerStyle().f25824i) {
                                View view2 = SmartRefreshLayout.this.f25672C0.getView();
                                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : SmartRefreshLayout.f25666d;
                                view2.measure(View.MeasureSpec.makeMeasureSpec(view2.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(((-SmartRefreshLayout.this.f25714f) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0), 1073741824));
                                int i14 = marginLayoutParams2.leftMargin;
                                int measuredHeight = (marginLayoutParams2.topMargin + smartRefreshLayout2.getMeasuredHeight()) - SmartRefreshLayout.this.f25747v0;
                                view2.layout(i14, measuredHeight - view2.getMeasuredHeight(), view2.getMeasuredWidth() + i14, measuredHeight);
                            }
                            SmartRefreshLayout.this.f25672C0.mo5197f(z, f12, i11, i12, i13);
                        }
                        if (z && SmartRefreshLayout.this.f25672C0.mo5199d()) {
                            int i15 = (int) SmartRefreshLayout.this.f25730n;
                            int width2 = smartRefreshLayout2.getWidth();
                            SmartRefreshLayout smartRefreshLayout18 = SmartRefreshLayout.this;
                            smartRefreshLayout18.f25672C0.mo5200c(smartRefreshLayout18.f25730n / (width2 == 0 ? 1 : width2), i15, width2);
                        }
                    }
                    SmartRefreshLayout smartRefreshLayout19 = SmartRefreshLayout.this;
                    if (i5 != smartRefreshLayout19.f25714f && (abstractC6544f2 = smartRefreshLayout19.f25723j0) != null) {
                        AbstractC6527a abstractC6527a7 = smartRefreshLayout19.f25672C0;
                        if (abstractC6527a7 instanceof AbstractC6529c) {
                            abstractC6544f2.m5222F((AbstractC6529c) abstractC6527a7, z, f12, i11, i12, i13);
                        }
                    }
                }
                return this;
            }
            return this;
        }

        @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6531e
        /* renamed from: e */
        public AbstractC6531e mo5233e(AbstractC6527a abstractC6527a, int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f25675E0 == null && i != 0) {
                smartRefreshLayout.f25675E0 = new Paint();
            }
            if (abstractC6527a.equals(SmartRefreshLayout.this.f25670B0)) {
                SmartRefreshLayout.this.f25686K0 = i;
            } else if (abstractC6527a.equals(SmartRefreshLayout.this.f25672C0)) {
                SmartRefreshLayout.this.f25688L0 = i;
            }
            return this;
        }

        @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6531e
        /* renamed from: f */
        public AbstractC6531e mo5232f(EnumC6534b enumC6534b) {
            SmartRefreshLayout smartRefreshLayout;
            EnumC6534b enumC6534b2;
            SmartRefreshLayout smartRefreshLayout2;
            EnumC6534b enumC6534b3;
            SmartRefreshLayout smartRefreshLayout3;
            EnumC6534b enumC6534b4;
            switch (C6510a.f25756a[enumC6534b.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    EnumC6534b enumC6534b5 = smartRefreshLayout4.f25680H0;
                    EnumC6534b enumC6534b6 = EnumC6534b.None;
                    if (enumC6534b5 != enumC6534b6 && smartRefreshLayout4.f25714f == 0) {
                        smartRefreshLayout4.m5272F(enumC6534b6);
                        return null;
                    } else if (smartRefreshLayout4.f25714f == 0) {
                        return null;
                    } else {
                        mo5236b(0);
                        return null;
                    }
                case 2:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (smartRefreshLayout5.f25680H0.isOpening || !smartRefreshLayout5.m5275C(smartRefreshLayout5.f25679H)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6534b2 = EnumC6534b.PullDownToRefresh;
                        smartRefreshLayout.setViceState(enumC6534b2);
                        return null;
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    enumC6534b3 = EnumC6534b.PullDownToRefresh;
                    smartRefreshLayout2.m5272F(enumC6534b3);
                    return null;
                case 3:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.m5275C(smartRefreshLayout6.f25681I)) {
                        smartRefreshLayout2 = SmartRefreshLayout.this;
                        EnumC6534b enumC6534b7 = smartRefreshLayout2.f25680H0;
                        if (!enumC6534b7.isOpening && !enumC6534b7.isFinishing && (!smartRefreshLayout2.f25710c0 || !smartRefreshLayout2.f25691N || !smartRefreshLayout2.f25711d0)) {
                            enumC6534b3 = EnumC6534b.PullUpToLoad;
                            smartRefreshLayout2.m5272F(enumC6534b3);
                            return null;
                        }
                    }
                    smartRefreshLayout = SmartRefreshLayout.this;
                    enumC6534b2 = EnumC6534b.PullUpToLoad;
                    smartRefreshLayout.setViceState(enumC6534b2);
                    return null;
                case 4:
                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                    if (smartRefreshLayout7.f25680H0.isOpening || !smartRefreshLayout7.m5275C(smartRefreshLayout7.f25679H)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6534b2 = EnumC6534b.PullDownCanceled;
                        smartRefreshLayout.setViceState(enumC6534b2);
                        return null;
                    }
                    smartRefreshLayout3 = SmartRefreshLayout.this;
                    enumC6534b4 = EnumC6534b.PullDownCanceled;
                    smartRefreshLayout3.m5272F(enumC6534b4);
                    mo5232f(EnumC6534b.None);
                    return null;
                case 5:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.m5275C(smartRefreshLayout8.f25681I)) {
                        smartRefreshLayout3 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout3.f25680H0.isOpening && (!smartRefreshLayout3.f25710c0 || !smartRefreshLayout3.f25691N || !smartRefreshLayout3.f25711d0)) {
                            enumC6534b4 = EnumC6534b.PullUpCanceled;
                            smartRefreshLayout3.m5272F(enumC6534b4);
                            mo5232f(EnumC6534b.None);
                            return null;
                        }
                    }
                    smartRefreshLayout = SmartRefreshLayout.this;
                    enumC6534b2 = EnumC6534b.PullUpCanceled;
                    smartRefreshLayout.setViceState(enumC6534b2);
                    return null;
                case 6:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.f25680H0.isOpening || !smartRefreshLayout9.m5275C(smartRefreshLayout9.f25679H)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6534b2 = EnumC6534b.ReleaseToRefresh;
                        smartRefreshLayout.setViceState(enumC6534b2);
                        return null;
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    enumC6534b3 = EnumC6534b.ReleaseToRefresh;
                    smartRefreshLayout2.m5272F(enumC6534b3);
                    return null;
                case 7:
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    if (smartRefreshLayout10.m5275C(smartRefreshLayout10.f25681I)) {
                        smartRefreshLayout2 = SmartRefreshLayout.this;
                        EnumC6534b enumC6534b8 = smartRefreshLayout2.f25680H0;
                        if (!enumC6534b8.isOpening && !enumC6534b8.isFinishing && (!smartRefreshLayout2.f25710c0 || !smartRefreshLayout2.f25691N || !smartRefreshLayout2.f25711d0)) {
                            enumC6534b3 = EnumC6534b.ReleaseToLoad;
                            smartRefreshLayout2.m5272F(enumC6534b3);
                            return null;
                        }
                    }
                    smartRefreshLayout = SmartRefreshLayout.this;
                    enumC6534b2 = EnumC6534b.ReleaseToLoad;
                    smartRefreshLayout.setViceState(enumC6534b2);
                    return null;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (smartRefreshLayout11.f25680H0.isOpening || !smartRefreshLayout11.m5275C(smartRefreshLayout11.f25679H)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6534b2 = EnumC6534b.ReleaseToTwoLevel;
                        smartRefreshLayout.setViceState(enumC6534b2);
                        return null;
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    enumC6534b3 = EnumC6534b.ReleaseToTwoLevel;
                    smartRefreshLayout2.m5272F(enumC6534b3);
                    return null;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (smartRefreshLayout12.f25680H0.isOpening || !smartRefreshLayout12.m5275C(smartRefreshLayout12.f25679H)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6534b2 = EnumC6534b.RefreshReleased;
                        smartRefreshLayout.setViceState(enumC6534b2);
                        return null;
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    enumC6534b3 = EnumC6534b.RefreshReleased;
                    smartRefreshLayout2.m5272F(enumC6534b3);
                    return null;
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (smartRefreshLayout13.f25680H0.isOpening || !smartRefreshLayout13.m5275C(smartRefreshLayout13.f25681I)) {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        enumC6534b2 = EnumC6534b.LoadReleased;
                        smartRefreshLayout.setViceState(enumC6534b2);
                        return null;
                    }
                    smartRefreshLayout2 = SmartRefreshLayout.this;
                    enumC6534b3 = EnumC6534b.LoadReleased;
                    smartRefreshLayout2.m5272F(enumC6534b3);
                    return null;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    return null;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    return null;
                default:
                    SmartRefreshLayout.this.m5272F(enumC6534b);
                    return null;
            }
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25720i = IjkMediaCodecInfo.RANK_SECURE;
        this.f25722j = IjkMediaCodecInfo.RANK_SECURE;
        this.f25734p = 0.5f;
        this.f25736q = 'n';
        this.f25744u = -1;
        this.f25746v = -1;
        this.f25748w = -1;
        this.f25750x = -1;
        this.f25679H = true;
        this.f25681I = false;
        this.f25683J = true;
        this.f25685K = true;
        this.f25687L = true;
        this.f25689M = true;
        this.f25691N = false;
        this.f25693O = true;
        this.f25695P = true;
        this.f25697Q = false;
        this.f25699R = true;
        this.f25701S = false;
        this.f25703T = true;
        this.f25705U = true;
        this.f25706V = true;
        this.f25707W = true;
        this.f25708a0 = false;
        this.f25709b0 = false;
        this.f25710c0 = false;
        this.f25711d0 = false;
        this.f25713e0 = false;
        this.f25715f0 = false;
        this.f25717g0 = false;
        this.f25731n0 = new int[2];
        this.f25733o0 = new C1147l(this);
        this.f25735p0 = new C1151p(this);
        C6533a c6533a = C6533a.f25801a;
        this.f25739r0 = c6533a;
        this.f25743t0 = c6533a;
        this.f25749w0 = 2.5f;
        this.f25751x0 = 2.5f;
        this.f25753y0 = 1.0f;
        this.f25755z0 = 1.0f;
        this.f25668A0 = 0.16666667f;
        this.f25678G0 = new C6526m();
        EnumC6534b enumC6534b = EnumC6534b.None;
        this.f25680H0 = enumC6534b;
        this.f25682I0 = enumC6534b;
        this.f25684J0 = 0L;
        this.f25686K0 = 0;
        this.f25688L0 = 0;
        this.f25696P0 = false;
        this.f25698Q0 = false;
        this.f25700R0 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f25676F0 = new Handler(Looper.getMainLooper());
        this.f25669B = new Scroller(context);
        this.f25671C = VelocityTracker.obtain();
        this.f25724k = context.getResources().getDisplayMetrics().heightPixels;
        this.f25673D = new animationInterpolatorC6551b(animationInterpolatorC6551b.f25869a);
        this.f25712e = viewConfiguration.getScaledTouchSlop();
        this.f25752y = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f25754z = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f25741s0 = animationInterpolatorC6551b.m5211c(60.0f);
        this.f25737q0 = animationInterpolatorC6551b.m5211c(100.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6538c.f25842a);
        if (!obtainStyledAttributes.hasValue(C6538c.f25844c)) {
            super.setClipToPadding(false);
        }
        if (!obtainStyledAttributes.hasValue(C6538c.f25843b)) {
            super.setClipChildren(false);
        }
        AbstractC6542d abstractC6542d = f25665c;
        if (abstractC6542d != null) {
            abstractC6542d.m5226a(context, this);
        }
        this.f25734p = obtainStyledAttributes.getFloat(C6538c.f25848g, this.f25734p);
        this.f25749w0 = obtainStyledAttributes.getFloat(C6538c.f25834H, this.f25749w0);
        this.f25751x0 = obtainStyledAttributes.getFloat(C6538c.f25829C, this.f25751x0);
        this.f25753y0 = obtainStyledAttributes.getFloat(C6538c.f25836J, this.f25753y0);
        this.f25755z0 = obtainStyledAttributes.getFloat(C6538c.f25831E, this.f25755z0);
        this.f25679H = obtainStyledAttributes.getBoolean(C6538c.f25863v, this.f25679H);
        this.f25722j = obtainStyledAttributes.getInt(C6538c.f25838L, this.f25722j);
        int i = C6538c.f25856o;
        this.f25681I = obtainStyledAttributes.getBoolean(i, this.f25681I);
        int i2 = C6538c.f25832F;
        this.f25737q0 = obtainStyledAttributes.getDimensionPixelOffset(i2, this.f25737q0);
        int i3 = C6538c.f25827A;
        this.f25741s0 = obtainStyledAttributes.getDimensionPixelOffset(i3, this.f25741s0);
        this.f25745u0 = obtainStyledAttributes.getDimensionPixelOffset(C6538c.f25833G, this.f25745u0);
        this.f25747v0 = obtainStyledAttributes.getDimensionPixelOffset(C6538c.f25828B, this.f25747v0);
        this.f25708a0 = obtainStyledAttributes.getBoolean(C6538c.f25847f, this.f25708a0);
        this.f25709b0 = obtainStyledAttributes.getBoolean(C6538c.f25846e, this.f25709b0);
        int i4 = C6538c.f25855n;
        this.f25687L = obtainStyledAttributes.getBoolean(i4, this.f25687L);
        int i5 = C6538c.f25854m;
        this.f25689M = obtainStyledAttributes.getBoolean(i5, this.f25689M);
        this.f25693O = obtainStyledAttributes.getBoolean(C6538c.f25861t, this.f25693O);
        this.f25699R = obtainStyledAttributes.getBoolean(C6538c.f25849h, this.f25699R);
        this.f25695P = obtainStyledAttributes.getBoolean(C6538c.f25859r, this.f25695P);
        this.f25701S = obtainStyledAttributes.getBoolean(C6538c.f25862u, this.f25701S);
        this.f25703T = obtainStyledAttributes.getBoolean(C6538c.f25864w, this.f25703T);
        this.f25705U = obtainStyledAttributes.getBoolean(C6538c.f25865x, this.f25705U);
        this.f25706V = obtainStyledAttributes.getBoolean(C6538c.f25857p, this.f25706V);
        boolean z = obtainStyledAttributes.getBoolean(C6538c.f25852k, this.f25691N);
        this.f25691N = z;
        this.f25691N = obtainStyledAttributes.getBoolean(C6538c.f25853l, z);
        this.f25683J = obtainStyledAttributes.getBoolean(C6538c.f25851j, this.f25683J);
        this.f25685K = obtainStyledAttributes.getBoolean(C6538c.f25850i, this.f25685K);
        this.f25697Q = obtainStyledAttributes.getBoolean(C6538c.f25860s, this.f25697Q);
        this.f25744u = obtainStyledAttributes.getResourceId(C6538c.f25867z, this.f25744u);
        this.f25746v = obtainStyledAttributes.getResourceId(C6538c.f25866y, this.f25746v);
        this.f25748w = obtainStyledAttributes.getResourceId(C6538c.f25835I, this.f25748w);
        this.f25750x = obtainStyledAttributes.getResourceId(C6538c.f25830D, this.f25750x);
        boolean z2 = obtainStyledAttributes.getBoolean(C6538c.f25858q, this.f25707W);
        this.f25707W = z2;
        this.f25733o0.m22668m(z2);
        this.f25713e0 = this.f25713e0 || obtainStyledAttributes.hasValue(i);
        this.f25715f0 = this.f25715f0 || obtainStyledAttributes.hasValue(i4);
        this.f25717g0 = this.f25717g0 || obtainStyledAttributes.hasValue(i5);
        this.f25739r0 = obtainStyledAttributes.hasValue(i2) ? C6533a.f25807g : this.f25739r0;
        this.f25743t0 = obtainStyledAttributes.hasValue(i3) ? C6533a.f25807g : this.f25743t0;
        int color = obtainStyledAttributes.getColor(C6538c.f25845d, 0);
        int color2 = obtainStyledAttributes.getColor(C6538c.f25837K, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.f25677G = new int[]{color2, color};
            } else {
                this.f25677G = new int[]{color2};
            }
        } else if (color != 0) {
            this.f25677G = new int[]{0, color};
        }
        if (this.f25701S && !this.f25713e0 && !this.f25681I) {
            this.f25681I = true;
        }
        obtainStyledAttributes.recycle();
    }

    public static void setDefaultRefreshFooterCreator(AbstractC6540b abstractC6540b) {
        f25663a = abstractC6540b;
    }

    public static void setDefaultRefreshHeaderCreator(AbstractC6541c abstractC6541c) {
        f25664b = abstractC6541c;
    }

    public static void setDefaultRefreshInitializer(AbstractC6542d abstractC6542d) {
        f25665c = abstractC6542d;
    }

    /* renamed from: A */
    public AbstractC6532f m5277A() {
        return m5240y(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f25684J0))), (int) IjkMediaCodecInfo.RANK_SECURE) << 16, true, Boolean.TRUE);
    }

    /* renamed from: B */
    protected boolean m5276B(int i) {
        AbstractC6531e abstractC6531e;
        EnumC6534b enumC6534b;
        if (i == 0) {
            if (this.f25704T0 != null) {
                EnumC6534b enumC6534b2 = this.f25680H0;
                if (enumC6534b2.isFinishing || enumC6534b2 == EnumC6534b.TwoLevelReleased || enumC6534b2 == EnumC6534b.RefreshReleased || enumC6534b2 == EnumC6534b.LoadReleased) {
                    return true;
                }
                if (enumC6534b2 == EnumC6534b.PullDownCanceled) {
                    abstractC6531e = this.f25678G0;
                    enumC6534b = EnumC6534b.PullDownToRefresh;
                } else {
                    if (enumC6534b2 == EnumC6534b.PullUpCanceled) {
                        abstractC6531e = this.f25678G0;
                        enumC6534b = EnumC6534b.PullUpToLoad;
                    }
                    this.f25704T0.setDuration(0L);
                    this.f25704T0.cancel();
                    this.f25704T0 = null;
                }
                abstractC6531e.mo5232f(enumC6534b);
                this.f25704T0.setDuration(0L);
                this.f25704T0.cancel();
                this.f25704T0 = null;
            }
            this.f25702S0 = null;
        }
        return this.f25704T0 != null;
    }

    /* renamed from: C */
    protected boolean m5275C(boolean z) {
        return z && !this.f25701S;
    }

    /* renamed from: D */
    protected boolean m5274D(boolean z, AbstractC6527a abstractC6527a) {
        return z || this.f25701S || abstractC6527a == null || abstractC6527a.getSpinnerStyle() == C6535c.f25818c;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m5273E(float f) {
        double d;
        AbstractC6531e abstractC6531e;
        int i;
        AbstractC6531e abstractC6531e2;
        int i2;
        EnumC6534b enumC6534b;
        float f2 = (!this.f25729m0 || this.f25706V || f >= 0.0f || this.f25674D0.mo5184h()) ? f : 0.0f;
        if (f2 > this.f25724k * 5 && getTag() == null) {
            int i3 = C6536a.f25825a;
            if (getTag(i3) == null) {
                float f3 = this.f25732o;
                int i4 = this.f25724k;
                if (f3 < i4 / 6.0f && this.f25730n < i4 / 16.0f) {
                    Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                    setTag(i3, "你这么死拉，臣妾做不到啊！");
                }
            }
        }
        EnumC6534b enumC6534b2 = this.f25680H0;
        if (enumC6534b2 != EnumC6534b.TwoLevel || f2 <= 0.0f) {
            if (enumC6534b2 == EnumC6534b.Refreshing && f2 >= 0.0f) {
                int i5 = this.f25737q0;
                if (f2 < i5) {
                    abstractC6531e2 = this.f25678G0;
                    i2 = (int) f2;
                } else {
                    float f4 = this.f25749w0;
                    if (f4 < 10.0f) {
                        f4 *= i5;
                    }
                    double d2 = f4 - i5;
                    int max = Math.max((this.f25724k * 4) / 3, getHeight());
                    int i6 = this.f25737q0;
                    double d3 = max - i6;
                    double max2 = Math.max(0.0f, (f2 - i6) * this.f25734p);
                    double d4 = -max2;
                    if (d3 == 0.0d) {
                        d3 = 1.0d;
                    }
                    double min = Math.min(d2 * (1.0d - Math.pow(100.0d, d4 / d3)), max2);
                    abstractC6531e = this.f25678G0;
                    i = ((int) min) + this.f25737q0;
                }
            } else if (f2 >= 0.0f || (enumC6534b2 != EnumC6534b.Loading && ((!this.f25691N || !this.f25710c0 || !this.f25711d0 || !m5275C(this.f25681I)) && (!this.f25699R || this.f25710c0 || !m5275C(this.f25681I))))) {
                if (f2 >= 0.0f) {
                    float f5 = this.f25749w0;
                    double d5 = f5 < 10.0f ? this.f25737q0 * f5 : f5;
                    double max3 = Math.max(this.f25724k / 2, getHeight());
                    double max4 = Math.max(0.0f, this.f25734p * f2);
                    double d6 = -max4;
                    if (max3 == 0.0d) {
                        max3 = 1.0d;
                    }
                    d = Math.min(d5 * (1.0d - Math.pow(100.0d, d6 / max3)), max4);
                } else {
                    float f6 = this.f25751x0;
                    double d7 = f6 < 10.0f ? this.f25741s0 * f6 : f6;
                    double max5 = Math.max(this.f25724k / 2, getHeight());
                    double d8 = -Math.min(0.0f, this.f25734p * f2);
                    d = -Math.min(d7 * (1.0d - Math.pow(100.0d, (-d8) / (max5 == 0.0d ? 1.0d : max5))), d8);
                }
                abstractC6531e = this.f25678G0;
                i = (int) d;
            } else {
                int i7 = this.f25741s0;
                if (f2 > (-i7)) {
                    this.f25678G0.mo5234d((int) f2, true);
                    if (this.f25699R || this.f25710c0 || !m5275C(this.f25681I) || f2 >= 0.0f || (enumC6534b = this.f25680H0) == EnumC6534b.Refreshing || enumC6534b == EnumC6534b.Loading || enumC6534b == EnumC6534b.LoadFinish) {
                        return;
                    }
                    if (this.f25709b0) {
                        this.f25702S0 = null;
                        this.f25678G0.mo5236b(-this.f25741s0);
                    }
                    setStateDirectLoading(false);
                    this.f25676F0.postDelayed(new RunnableC6515f(), this.f25722j);
                    return;
                }
                float f7 = this.f25751x0;
                if (f7 < 10.0f) {
                    f7 *= i7;
                }
                double d9 = f7 - i7;
                int max6 = Math.max((this.f25724k * 4) / 3, getHeight());
                int i8 = this.f25741s0;
                double d10 = max6 - i8;
                double d11 = -Math.min(0.0f, (i8 + f2) * this.f25734p);
                double d12 = -d11;
                if (d10 == 0.0d) {
                    d10 = 1.0d;
                }
                abstractC6531e = this.f25678G0;
                i = ((int) (-Math.min(d9 * (1.0d - Math.pow(100.0d, d12 / d10)), d11))) - this.f25741s0;
            }
            abstractC6531e.mo5234d(i, true);
            if (this.f25699R) {
                return;
            }
            return;
        }
        abstractC6531e2 = this.f25678G0;
        i2 = Math.min((int) f2, getMeasuredHeight());
        abstractC6531e2.mo5234d(i2, true);
        if (this.f25699R) {
        }
    }

    /* renamed from: F */
    protected void m5272F(EnumC6534b enumC6534b) {
        EnumC6534b enumC6534b2 = this.f25680H0;
        if (enumC6534b2 == enumC6534b) {
            if (this.f25682I0 == enumC6534b2) {
                return;
            }
            this.f25682I0 = enumC6534b2;
            return;
        }
        this.f25680H0 = enumC6534b;
        this.f25682I0 = enumC6534b;
        AbstractC6527a abstractC6527a = this.f25670B0;
        AbstractC6527a abstractC6527a2 = this.f25672C0;
        AbstractC6544f abstractC6544f = this.f25723j0;
        if (abstractC6527a != null) {
            abstractC6527a.mo5195i(this, enumC6534b2, enumC6534b);
        }
        if (abstractC6527a2 != null) {
            abstractC6527a2.mo5195i(this, enumC6534b2, enumC6534b);
        }
        if (abstractC6544f != null) {
            abstractC6544f.mo5195i(this, enumC6534b2, enumC6534b);
        }
        if (enumC6534b != EnumC6534b.LoadFinish) {
            return;
        }
        this.f25696P0 = false;
    }

    /* renamed from: G */
    protected void m5271G() {
        int i;
        AbstractC6531e abstractC6531e;
        int i2;
        AbstractC6531e abstractC6531e2;
        EnumC6534b enumC6534b = this.f25680H0;
        if (enumC6534b == EnumC6534b.TwoLevel) {
            if (this.f25667A <= -1000 || this.f25714f <= getHeight() / 2) {
                if (!this.f25738r) {
                    return;
                }
                this.f25678G0.mo5237a();
                return;
            }
            ValueAnimator mo5236b = this.f25678G0.mo5236b(getHeight());
            if (mo5236b == null) {
                return;
            }
            mo5236b.setDuration(this.f25720i);
            return;
        }
        EnumC6534b enumC6534b2 = EnumC6534b.Loading;
        if (enumC6534b == enumC6534b2 || (this.f25691N && this.f25710c0 && this.f25711d0 && this.f25714f < 0 && m5275C(this.f25681I))) {
            int i3 = this.f25714f;
            i = this.f25741s0;
            if (i3 >= (-i)) {
                if (i3 <= 0) {
                    return;
                }
                this.f25678G0.mo5236b(0);
                return;
            }
            abstractC6531e = this.f25678G0;
            i2 = -i;
        } else {
            EnumC6534b enumC6534b3 = this.f25680H0;
            EnumC6534b enumC6534b4 = EnumC6534b.Refreshing;
            if (enumC6534b3 != enumC6534b4) {
                if (enumC6534b3 == EnumC6534b.PullDownToRefresh) {
                    abstractC6531e2 = this.f25678G0;
                    enumC6534b2 = EnumC6534b.PullDownCanceled;
                } else if (enumC6534b3 == EnumC6534b.PullUpToLoad) {
                    abstractC6531e2 = this.f25678G0;
                    enumC6534b2 = EnumC6534b.PullUpCanceled;
                } else if (enumC6534b3 == EnumC6534b.ReleaseToRefresh) {
                    this.f25678G0.mo5232f(enumC6534b4);
                    return;
                } else if (enumC6534b3 == EnumC6534b.ReleaseToLoad) {
                    abstractC6531e2 = this.f25678G0;
                } else if (enumC6534b3 == EnumC6534b.ReleaseToTwoLevel) {
                    abstractC6531e2 = this.f25678G0;
                    enumC6534b2 = EnumC6534b.TwoLevelReleased;
                } else if (enumC6534b3 == EnumC6534b.RefreshReleased) {
                    if (this.f25704T0 != null) {
                        return;
                    }
                    abstractC6531e = this.f25678G0;
                    i2 = this.f25737q0;
                } else if (enumC6534b3 != EnumC6534b.LoadReleased) {
                    if (enumC6534b3 == EnumC6534b.LoadFinish || this.f25714f == 0) {
                        return;
                    }
                    this.f25678G0.mo5236b(0);
                    return;
                } else if (this.f25704T0 != null) {
                    return;
                } else {
                    abstractC6531e = this.f25678G0;
                    i = this.f25741s0;
                    i2 = -i;
                }
                abstractC6531e2.mo5232f(enumC6534b2);
                return;
            }
            int i4 = this.f25714f;
            i2 = this.f25737q0;
            if (i4 <= i2) {
                if (i4 >= 0) {
                    return;
                }
                this.f25678G0.mo5236b(0);
                return;
            }
            abstractC6531e = this.f25678G0;
        }
        abstractC6531e.mo5236b(i2);
    }

    /* renamed from: H */
    public AbstractC6532f m5270H(boolean z) {
        this.f25691N = z;
        return this;
    }

    /* renamed from: I */
    public AbstractC6532f m5269I(boolean z) {
        this.f25713e0 = true;
        this.f25681I = z;
        return this;
    }

    /* renamed from: J */
    public AbstractC6532f m5268J(boolean z) {
        this.f25706V = z;
        AbstractC6528b abstractC6528b = this.f25674D0;
        if (abstractC6528b != null) {
            abstractC6528b.mo5186f(z);
        }
        return this;
    }

    /* renamed from: K */
    public AbstractC6532f m5267K(boolean z) {
        this.f25679H = z;
        return this;
    }

    /* renamed from: L */
    public AbstractC6532f m5266L(boolean z) {
        EnumC6534b enumC6534b = this.f25680H0;
        if (enumC6534b == EnumC6534b.Refreshing && z) {
            m5277A();
        } else if (enumC6534b == EnumC6534b.Loading && z) {
            m5243v();
        } else if (this.f25710c0 != z) {
            this.f25710c0 = z;
            AbstractC6527a abstractC6527a = this.f25672C0;
            if (abstractC6527a instanceof AbstractC6529c) {
                if (((AbstractC6529c) abstractC6527a).mo5201b(z)) {
                    this.f25711d0 = true;
                    if (this.f25710c0 && this.f25691N && this.f25714f > 0 && this.f25672C0.getSpinnerStyle() == C6535c.f25816a && m5275C(this.f25681I) && m5274D(this.f25679H, this.f25670B0)) {
                        this.f25672C0.getView().setTranslationY(this.f25714f);
                    }
                } else {
                    this.f25711d0 = false;
                    new RuntimeException("Footer:" + this.f25672C0 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    /* renamed from: M */
    public AbstractC6532f m5265M(AbstractC6543e abstractC6543e) {
        this.f25721i0 = abstractC6543e;
        this.f25681I = this.f25681I || (!this.f25713e0 && abstractC6543e != null);
        return this;
    }

    /* renamed from: N */
    public AbstractC6532f m5264N(AbstractC6545g abstractC6545g) {
        this.f25719h0 = abstractC6545g;
        return this;
    }

    /* renamed from: O */
    public AbstractC6532f m5263O(AbstractC6546h abstractC6546h) {
        this.f25719h0 = abstractC6546h;
        this.f25721i0 = abstractC6546h;
        this.f25681I = this.f25681I || (!this.f25713e0 && abstractC6546h != null);
        return this;
    }

    /* renamed from: P */
    public AbstractC6532f m5262P(AbstractC6529c abstractC6529c) {
        return m5261Q(abstractC6529c, 0, 0);
    }

    /* renamed from: Q */
    public AbstractC6532f m5261Q(AbstractC6529c abstractC6529c, int i, int i2) {
        AbstractC6527a abstractC6527a;
        AbstractC6527a abstractC6527a2 = this.f25672C0;
        if (abstractC6527a2 != null) {
            super.removeView(abstractC6527a2.getView());
        }
        this.f25672C0 = abstractC6529c;
        this.f25696P0 = false;
        this.f25688L0 = 0;
        this.f25711d0 = false;
        this.f25692N0 = false;
        this.f25743t0 = C6533a.f25801a;
        this.f25681I = !this.f25713e0 || this.f25681I;
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -2;
        }
        C6525l c6525l = new C6525l(i, i2);
        ViewGroup.LayoutParams layoutParams = abstractC6529c.getView().getLayoutParams();
        if (layoutParams instanceof C6525l) {
            c6525l = (C6525l) layoutParams;
        }
        if (this.f25672C0.getSpinnerStyle().f25823h) {
            super.addView(this.f25672C0.getView(), getChildCount(), c6525l);
        } else {
            super.addView(this.f25672C0.getView(), 0, c6525l);
        }
        int[] iArr = this.f25677G;
        if (iArr != null && (abstractC6527a = this.f25672C0) != null) {
            abstractC6527a.setPrimaryColors(iArr);
        }
        return this;
    }

    /* renamed from: R */
    public AbstractC6532f m5260R(AbstractC6530d abstractC6530d) {
        return m5259S(abstractC6530d, 0, 0);
    }

    /* renamed from: S */
    public AbstractC6532f m5259S(AbstractC6530d abstractC6530d, int i, int i2) {
        AbstractC6527a abstractC6527a;
        AbstractC6527a abstractC6527a2 = this.f25670B0;
        if (abstractC6527a2 != null) {
            super.removeView(abstractC6527a2.getView());
        }
        this.f25670B0 = abstractC6530d;
        this.f25686K0 = 0;
        this.f25690M0 = false;
        this.f25739r0 = C6533a.f25801a;
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -2;
        }
        C6525l c6525l = new C6525l(i, i2);
        ViewGroup.LayoutParams layoutParams = abstractC6530d.getView().getLayoutParams();
        if (layoutParams instanceof C6525l) {
            c6525l = (C6525l) layoutParams;
        }
        if (this.f25670B0.getSpinnerStyle().f25823h) {
            super.addView(this.f25670B0.getView(), getChildCount(), c6525l);
        } else {
            super.addView(this.f25670B0.getView(), 0, c6525l);
        }
        int[] iArr = this.f25677G;
        if (iArr != null && (abstractC6527a = this.f25670B0) != null) {
            abstractC6527a.setPrimaryColors(iArr);
        }
        return this;
    }

    /* renamed from: T */
    protected boolean m5258T(float f) {
        if (f == 0.0f) {
            f = this.f25667A;
        }
        if (Build.VERSION.SDK_INT > 27 && this.f25674D0 != null) {
            getScaleY();
            View view = this.f25674D0.getView();
            if (getScaleY() == -1.0f && view.getScaleY() == -1.0f) {
                f = -f;
            }
        }
        if (Math.abs(f) > this.f25752y) {
            int i = this.f25714f;
            if (i * f < 0.0f) {
                EnumC6534b enumC6534b = this.f25680H0;
                if (enumC6534b == EnumC6534b.Refreshing || enumC6534b == EnumC6534b.Loading || (i < 0 && this.f25710c0)) {
                    this.f25702S0 = new RunnableC6524k(f).m5238a();
                    return true;
                } else if (enumC6534b.isReleaseToOpening) {
                    return true;
                }
            }
            if ((f < 0.0f && ((this.f25695P && (this.f25681I || this.f25697Q)) || ((this.f25680H0 == EnumC6534b.Loading && i >= 0) || (this.f25699R && m5275C(this.f25681I))))) || (f > 0.0f && ((this.f25695P && this.f25679H) || this.f25697Q || (this.f25680H0 == EnumC6534b.Refreshing && this.f25714f <= 0)))) {
                this.f25698Q0 = false;
                this.f25669B.fling(0, 0, 0, (int) (-f), 0, 0, -2147483647, SubsamplingScaleImageView.TILE_SIZE_AUTO);
                this.f25669B.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6532f
    /* renamed from: a */
    public AbstractC6532f mo5231a(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f25669B.getCurrY();
        if (this.f25669B.computeScrollOffset()) {
            int finalY = this.f25669B.getFinalY();
            if ((finalY >= 0 || ((!this.f25679H && !this.f25697Q) || !this.f25674D0.mo5190b())) && (finalY <= 0 || ((!this.f25681I && !this.f25697Q) || !this.f25674D0.mo5184h()))) {
                this.f25698Q0 = true;
                invalidate();
                return;
            }
            if (this.f25698Q0) {
                m5250j(finalY > 0 ? -this.f25669B.getCurrVelocity() : this.f25669B.getCurrVelocity());
            }
            this.f25669B.forceFinished(true);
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
        EnumC6534b enumC6534b;
        AbstractC6531e abstractC6531e;
        EnumC6534b enumC6534b2;
        EnumC6534b enumC6534b3;
        char c;
        float f;
        AbstractC6527a abstractC6527a;
        AbstractC6527a abstractC6527a2;
        AbstractC6527a abstractC6527a3;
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
        if ((actionMasked == 6 || actionMasked == 5) && this.f25738r) {
            this.f25728m += f6 - this.f25732o;
        }
        this.f25730n = f5;
        this.f25732o = f6;
        if (this.f25729m0) {
            int i4 = this.f25727l0;
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked == 2 && i4 == this.f25727l0) {
                int i5 = (int) this.f25730n;
                int width = getWidth();
                float f7 = this.f25730n;
                if (width != 0) {
                    i2 = width;
                }
                float f8 = f7 / i2;
                if (m5275C(this.f25679H) && this.f25714f > 0 && (abstractC6527a3 = this.f25670B0) != null && abstractC6527a3.mo5199d()) {
                    abstractC6527a2 = this.f25670B0;
                } else if (m5275C(this.f25681I) && this.f25714f < 0 && (abstractC6527a = this.f25672C0) != null && abstractC6527a.mo5199d()) {
                    abstractC6527a2 = this.f25672C0;
                }
                abstractC6527a2.mo5200c(f8, i5, width);
            }
            return dispatchTouchEvent;
        }
        if (isEnabled() && (this.f25679H || this.f25681I || this.f25697Q)) {
            if (this.f25690M0) {
                EnumC6534b enumC6534b4 = this.f25680H0;
                if (!enumC6534b4.isOpening) {
                }
            }
            if (this.f25692N0) {
                EnumC6534b enumC6534b5 = this.f25680H0;
                if (!enumC6534b5.isOpening) {
                }
            }
            if (!m5276B(actionMasked)) {
                EnumC6534b enumC6534b6 = this.f25680H0;
                if (!enumC6534b6.isFinishing && ((enumC6534b6 != (enumC6534b = EnumC6534b.Loading) || !this.f25709b0) && (enumC6534b6 != EnumC6534b.Refreshing || !this.f25708a0))) {
                    if (actionMasked == 0) {
                        this.f25667A = 0;
                        this.f25671C.addMovement(motionEvent);
                        this.f25669B.forceFinished(true);
                        this.f25726l = f5;
                        this.f25728m = f6;
                        this.f25716g = 0;
                        this.f25718h = this.f25714f;
                        this.f25738r = false;
                        this.f25742t = false;
                        this.f25740s = super.dispatchTouchEvent(motionEvent);
                        if (this.f25680H0 == EnumC6534b.TwoLevel && this.f25728m < getMeasuredHeight() * (1.0f - this.f25668A0)) {
                            this.f25736q = 'h';
                            return this.f25740s;
                        }
                        AbstractC6528b abstractC6528b = this.f25674D0;
                        if (abstractC6528b != null) {
                            abstractC6528b.mo5189c(motionEvent);
                        }
                        return true;
                    }
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            float f9 = f5 - this.f25726l;
                            float f10 = f6 - this.f25728m;
                            this.f25671C.addMovement(motionEvent);
                            if (!this.f25738r && !this.f25742t && (c = this.f25736q) != 'h' && this.f25674D0 != null) {
                                if (c == 'v' || (Math.abs(f10) >= this.f25712e && Math.abs(f9) < Math.abs(f10))) {
                                    this.f25736q = 'v';
                                    if (f10 <= 0.0f || (this.f25714f >= 0 && ((!this.f25697Q && !this.f25679H) || !this.f25674D0.mo5190b()))) {
                                        if (f10 < 0.0f && (this.f25714f > 0 || ((this.f25697Q || this.f25681I) && ((this.f25680H0 == enumC6534b && this.f25696P0) || this.f25674D0.mo5184h())))) {
                                            this.f25738r = true;
                                            f = this.f25712e + f6;
                                        }
                                        if (this.f25738r) {
                                            f10 = f6 - this.f25728m;
                                            if (this.f25740s) {
                                                motionEvent.setAction(3);
                                                super.dispatchTouchEvent(motionEvent);
                                            }
                                            AbstractC6531e abstractC6531e2 = this.f25678G0;
                                            int i6 = this.f25714f;
                                            abstractC6531e2.mo5232f((i6 > 0 || (i6 == 0 && f10 > 0.0f)) ? EnumC6534b.PullDownToRefresh : EnumC6534b.PullUpToLoad);
                                            ViewParent parent = getParent();
                                            if (parent instanceof ViewGroup) {
                                                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                                            }
                                        }
                                    } else {
                                        this.f25738r = true;
                                        f = f6 - this.f25712e;
                                    }
                                    this.f25728m = f;
                                    if (this.f25738r) {
                                    }
                                } else if (Math.abs(f9) >= this.f25712e && Math.abs(f9) > Math.abs(f10) && this.f25736q != 'v') {
                                    this.f25736q = 'h';
                                }
                            }
                            if (this.f25738r) {
                                int i7 = ((int) f10) + this.f25718h;
                                EnumC6534b enumC6534b7 = this.f25682I0;
                                if ((enumC6534b7.isHeader && (i7 < 0 || this.f25716g < 0)) || (enumC6534b7.isFooter && (i7 > 0 || this.f25716g > 0))) {
                                    this.f25716g = i7;
                                    long eventTime = motionEvent.getEventTime();
                                    if (this.f25700R0 == null) {
                                        MotionEvent obtain = MotionEvent.obtain(eventTime, eventTime, 0, this.f25726l + f9, this.f25728m, 0);
                                        this.f25700R0 = obtain;
                                        super.dispatchTouchEvent(obtain);
                                    }
                                    MotionEvent obtain2 = MotionEvent.obtain(eventTime, eventTime, 2, this.f25726l + f9, this.f25728m + i7, 0);
                                    super.dispatchTouchEvent(obtain2);
                                    if (this.f25696P0 && f10 > this.f25712e && this.f25714f < 0) {
                                        this.f25696P0 = false;
                                    }
                                    if (i7 > 0 && ((this.f25697Q || this.f25679H) && this.f25674D0.mo5190b())) {
                                        this.f25732o = f6;
                                        this.f25728m = f6;
                                        this.f25718h = 0;
                                        abstractC6531e = this.f25678G0;
                                        enumC6534b2 = EnumC6534b.PullDownToRefresh;
                                    } else if (i7 >= 0 || ((!this.f25697Q && !this.f25681I) || !this.f25674D0.mo5184h())) {
                                        i = i7;
                                        enumC6534b3 = this.f25682I0;
                                        if ((!enumC6534b3.isHeader && i < 0) || (enumC6534b3.isFooter && i > 0)) {
                                            if (this.f25714f != 0) {
                                                m5273E(0.0f);
                                            }
                                            return true;
                                        }
                                        if (this.f25700R0 != null) {
                                            this.f25700R0 = null;
                                            obtain2.setAction(3);
                                            super.dispatchTouchEvent(obtain2);
                                        }
                                        obtain2.recycle();
                                        i7 = i;
                                    } else {
                                        this.f25732o = f6;
                                        this.f25728m = f6;
                                        this.f25718h = 0;
                                        abstractC6531e = this.f25678G0;
                                        enumC6534b2 = EnumC6534b.PullUpToLoad;
                                    }
                                    abstractC6531e.mo5232f(enumC6534b2);
                                    enumC6534b3 = this.f25682I0;
                                    if (!enumC6534b3.isHeader) {
                                    }
                                    if (this.f25700R0 != null) {
                                    }
                                    obtain2.recycle();
                                    i7 = i;
                                }
                                m5273E(i7);
                                return true;
                            } else if (this.f25696P0 && f10 > this.f25712e && this.f25714f < 0) {
                                this.f25696P0 = false;
                            }
                        }
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    this.f25671C.addMovement(motionEvent);
                    this.f25671C.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f25754z);
                    this.f25667A = (int) this.f25671C.getYVelocity();
                    m5258T(0.0f);
                    this.f25671C.clear();
                    this.f25736q = 'n';
                    MotionEvent motionEvent2 = this.f25700R0;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                        this.f25700R0 = null;
                        long eventTime2 = motionEvent.getEventTime();
                        MotionEvent obtain3 = MotionEvent.obtain(eventTime2, eventTime2, actionMasked, this.f25726l, f6, 0);
                        super.dispatchTouchEvent(obtain3);
                        obtain3.recycle();
                    }
                    m5271G();
                    if (this.f25738r) {
                        this.f25738r = false;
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
        AbstractC6528b abstractC6528b = this.f25674D0;
        View view2 = abstractC6528b != null ? abstractC6528b.getView() : null;
        AbstractC6527a abstractC6527a = this.f25670B0;
        if (abstractC6527a != null && abstractC6527a.getView() == view) {
            if (!m5275C(this.f25679H) || (!this.f25693O && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int max = Math.max(view2.getTop() + view2.getPaddingTop() + this.f25714f, view.getTop());
                int i = this.f25686K0;
                if (i != 0 && (paint2 = this.f25675E0) != null) {
                    paint2.setColor(i);
                    if (this.f25670B0.getSpinnerStyle().f25824i) {
                        max = view.getBottom();
                    } else if (this.f25670B0.getSpinnerStyle() == C6535c.f25816a) {
                        max = view.getBottom() + this.f25714f;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), max, this.f25675E0);
                }
                if ((this.f25683J && this.f25670B0.getSpinnerStyle() == C6535c.f25818c) || this.f25670B0.getSpinnerStyle().f25824i) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        AbstractC6527a abstractC6527a2 = this.f25672C0;
        if (abstractC6527a2 != null && abstractC6527a2.getView() == view) {
            if (!m5275C(this.f25681I) || (!this.f25693O && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int min = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.f25714f, view.getBottom());
                int i2 = this.f25688L0;
                if (i2 != 0 && (paint = this.f25675E0) != null) {
                    paint.setColor(i2);
                    if (this.f25672C0.getSpinnerStyle().f25824i) {
                        min = view.getTop();
                    } else if (this.f25672C0.getSpinnerStyle() == C6535c.f25816a) {
                        min = view.getTop() + this.f25714f;
                    }
                    canvas.drawRect(0.0f, min, getWidth(), view.getBottom(), this.f25675E0);
                }
                if ((this.f25685K && this.f25672C0.getSpinnerStyle() == C6535c.f25818c) || this.f25672C0.getSpinnerStyle().f25824i) {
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
        return new C6525l(getContext(), attributeSet);
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6532f
    public ViewGroup getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f25735p0.m22656a();
    }

    public AbstractC6529c getRefreshFooter() {
        AbstractC6527a abstractC6527a = this.f25672C0;
        if (abstractC6527a instanceof AbstractC6529c) {
            return (AbstractC6529c) abstractC6527a;
        }
        return null;
    }

    public AbstractC6530d getRefreshHeader() {
        AbstractC6527a abstractC6527a = this.f25670B0;
        if (abstractC6527a instanceof AbstractC6530d) {
            return (AbstractC6530d) abstractC6527a;
        }
        return null;
    }

    public EnumC6534b getState() {
        return this.f25680H0;
    }

    /* renamed from: i */
    protected ValueAnimator m5251i(int i, int i2, Interpolator interpolator, int i3) {
        if (this.f25714f != i) {
            ValueAnimator valueAnimator = this.f25704T0;
            if (valueAnimator != null) {
                valueAnimator.setDuration(0L);
                this.f25704T0.cancel();
                this.f25704T0 = null;
            }
            this.f25702S0 = null;
            ValueAnimator ofInt = ValueAnimator.ofInt(this.f25714f, i);
            this.f25704T0 = ofInt;
            ofInt.setDuration(i3);
            this.f25704T0.setInterpolator(interpolator);
            this.f25704T0.addListener(new C6513d());
            this.f25704T0.addUpdateListener(new C6514e());
            this.f25704T0.setStartDelay(i2);
            this.f25704T0.start();
            return this.f25704T0;
        }
        return null;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f25707W && (this.f25697Q || this.f25679H || this.f25681I);
    }

    /* renamed from: j */
    protected void m5250j(float f) {
        RunnableC6523j runnableC6523j;
        EnumC6534b enumC6534b;
        if (this.f25704T0 == null) {
            if (f > 0.0f && ((enumC6534b = this.f25680H0) == EnumC6534b.Refreshing || enumC6534b == EnumC6534b.TwoLevel)) {
                runnableC6523j = new RunnableC6523j(f, this.f25737q0);
            } else if (f < 0.0f && (this.f25680H0 == EnumC6534b.Loading || ((this.f25691N && this.f25710c0 && this.f25711d0 && m5275C(this.f25681I)) || (this.f25699R && !this.f25710c0 && m5275C(this.f25681I) && this.f25680H0 != EnumC6534b.Refreshing)))) {
                runnableC6523j = new RunnableC6523j(f, -this.f25741s0);
            } else if (this.f25714f != 0 || !this.f25695P) {
                return;
            } else {
                runnableC6523j = new RunnableC6523j(f, 0);
            }
            this.f25702S0 = runnableC6523j;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        AbstractC6527a abstractC6527a;
        AbstractC6541c abstractC6541c;
        super.onAttachedToWindow();
        boolean z = true;
        this.f25694O0 = true;
        if (!isInEditMode()) {
            if (this.f25670B0 == null && (abstractC6541c = f25664b) != null) {
                AbstractC6530d m5227a = abstractC6541c.m5227a(getContext(), this);
                if (m5227a == null) {
                    throw new RuntimeException("DefaultRefreshHeaderCreator can not return null");
                }
                m5260R(m5227a);
            }
            if (this.f25672C0 == null) {
                AbstractC6540b abstractC6540b = f25663a;
                if (abstractC6540b != null) {
                    AbstractC6529c m5228a = abstractC6540b.m5228a(getContext(), this);
                    if (m5228a == null) {
                        throw new RuntimeException("DefaultRefreshFooterCreator can not return null");
                    }
                    m5262P(m5228a);
                }
            } else {
                if (!this.f25681I && this.f25713e0) {
                    z = false;
                }
                this.f25681I = z;
            }
            if (this.f25674D0 == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    AbstractC6527a abstractC6527a2 = this.f25670B0;
                    if ((abstractC6527a2 == null || childAt != abstractC6527a2.getView()) && ((abstractC6527a = this.f25672C0) == null || childAt != abstractC6527a.getView())) {
                        this.f25674D0 = new C6553a(childAt);
                    }
                }
            }
            if (this.f25674D0 == null) {
                int m5211c = animationInterpolatorC6551b.m5211c(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(C6537b.f25826a);
                super.addView(textView, 0, new C6525l(-1, -1));
                C6553a c6553a = new C6553a(textView);
                this.f25674D0 = c6553a;
                c6553a.getView().setPadding(m5211c, m5211c, m5211c, m5211c);
            }
            View findViewById = findViewById(this.f25744u);
            View findViewById2 = findViewById(this.f25746v);
            this.f25674D0.mo5191a(this.f25725k0);
            this.f25674D0.mo5186f(this.f25706V);
            this.f25674D0.mo5188d(this.f25678G0, findViewById, findViewById2);
            if (this.f25714f != 0) {
                m5272F(EnumC6534b.None);
                AbstractC6528b abstractC6528b = this.f25674D0;
                this.f25714f = 0;
                abstractC6528b.mo5187e(0, this.f25748w, this.f25750x);
            }
        }
        int[] iArr = this.f25677G;
        if (iArr != null) {
            AbstractC6527a abstractC6527a3 = this.f25670B0;
            if (abstractC6527a3 != null) {
                abstractC6527a3.setPrimaryColors(iArr);
            }
            AbstractC6527a abstractC6527a4 = this.f25672C0;
            if (abstractC6527a4 != null) {
                abstractC6527a4.setPrimaryColors(this.f25677G);
            }
        }
        AbstractC6528b abstractC6528b2 = this.f25674D0;
        if (abstractC6528b2 != null) {
            super.bringChildToFront(abstractC6528b2.getView());
        }
        AbstractC6527a abstractC6527a5 = this.f25670B0;
        if (abstractC6527a5 != null && abstractC6527a5.getSpinnerStyle().f25823h) {
            super.bringChildToFront(this.f25670B0.getView());
        }
        AbstractC6527a abstractC6527a6 = this.f25672C0;
        if (abstractC6527a6 == null || !abstractC6527a6.getSpinnerStyle().f25823h) {
            return;
        }
        super.bringChildToFront(this.f25672C0.getView());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f25694O0 = false;
        this.f25713e0 = true;
        this.f25702S0 = null;
        ValueAnimator valueAnimator = this.f25704T0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f25704T0.removeAllUpdateListeners();
            this.f25704T0.setDuration(0L);
            this.f25704T0.cancel();
            this.f25704T0 = null;
        }
        AbstractC6527a abstractC6527a = this.f25670B0;
        if (abstractC6527a != null && this.f25680H0 == EnumC6534b.Refreshing) {
            abstractC6527a.mo5198e(this, false);
        }
        AbstractC6527a abstractC6527a2 = this.f25672C0;
        if (abstractC6527a2 != null && this.f25680H0 == EnumC6534b.Loading) {
            abstractC6527a2.mo5198e(this, false);
        }
        if (this.f25714f != 0) {
            this.f25678G0.mo5234d(0, true);
        }
        EnumC6534b enumC6534b = this.f25680H0;
        EnumC6534b enumC6534b2 = EnumC6534b.None;
        if (enumC6534b != enumC6534b2) {
            m5272F(enumC6534b2);
        }
        Handler handler = this.f25676F0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f25696P0 = false;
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
                if (animationInterpolatorC6551b.m5209e(childAt) && (c < 2 || i4 == 1)) {
                    i5 = i4;
                    c = 2;
                } else if (!(childAt instanceof AbstractC6527a) && c < 1) {
                    c = i4 > 0 ? (char) 1 : (char) 0;
                    i5 = i4;
                }
                i4++;
            }
            if (i5 >= 0) {
                this.f25674D0 = new C6553a(super.getChildAt(i5));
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
                    if (i3 == i2 || (i3 != i && i2 == -1 && this.f25670B0 == null && (childAt2 instanceof AbstractC6530d))) {
                        this.f25670B0 = childAt2 instanceof AbstractC6530d ? (AbstractC6530d) childAt2 : new RefreshHeaderWrapper(childAt2);
                    } else if (i3 == i || (i == -1 && (childAt2 instanceof AbstractC6529c))) {
                        this.f25681I = this.f25681I || !this.f25713e0;
                        this.f25672C0 = childAt2 instanceof AbstractC6529c ? (AbstractC6529c) childAt2 : new RefreshFooterWrapper(childAt2);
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
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(C6536a.f25825a))) {
                AbstractC6528b abstractC6528b = this.f25674D0;
                boolean z2 = true;
                if (abstractC6528b != null && abstractC6528b.getView() == childAt) {
                    boolean z3 = isInEditMode() && this.f25693O && m5275C(this.f25679H) && this.f25670B0 != null;
                    View view = this.f25674D0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f25666d;
                    int i7 = marginLayoutParams.leftMargin + paddingLeft;
                    int i8 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i7;
                    int measuredHeight = view.getMeasuredHeight() + i8;
                    if (z3 && m5274D(this.f25687L, this.f25670B0)) {
                        int i9 = this.f25737q0;
                        i8 += i9;
                        measuredHeight += i9;
                    }
                    view.layout(i7, i8, measuredWidth, measuredHeight);
                }
                AbstractC6527a abstractC6527a = this.f25670B0;
                if (abstractC6527a != null && abstractC6527a.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.f25693O && m5275C(this.f25679H);
                    View view2 = this.f25670B0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f25666d;
                    int i10 = marginLayoutParams2.leftMargin;
                    int i11 = marginLayoutParams2.topMargin + this.f25745u0;
                    int measuredWidth2 = view2.getMeasuredWidth() + i10;
                    int measuredHeight2 = view2.getMeasuredHeight() + i11;
                    if (!z4 && this.f25670B0.getSpinnerStyle() == C6535c.f25816a) {
                        int i12 = this.f25737q0;
                        i11 -= i12;
                        measuredHeight2 -= i12;
                    }
                    view2.layout(i10, i11, measuredWidth2, measuredHeight2);
                }
                AbstractC6527a abstractC6527a2 = this.f25672C0;
                if (abstractC6527a2 != null && abstractC6527a2.getView() == childAt) {
                    if (!isInEditMode() || !this.f25693O || !m5275C(this.f25681I)) {
                        z2 = false;
                    }
                    View view3 = this.f25672C0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f25666d;
                    C6535c spinnerStyle = this.f25672C0.getSpinnerStyle();
                    int i13 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.f25747v0;
                    if (this.f25710c0 && this.f25711d0 && this.f25691N && this.f25674D0 != null && this.f25672C0.getSpinnerStyle() == C6535c.f25816a && m5275C(this.f25681I)) {
                        View view4 = this.f25674D0.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == C6535c.f25820e) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.f25747v0;
                    } else {
                        if (z2 || spinnerStyle == C6535c.f25819d || spinnerStyle == C6535c.f25818c) {
                            i5 = this.f25741s0;
                        } else if (spinnerStyle.f25824i && this.f25714f < 0) {
                            i5 = Math.max(m5275C(this.f25681I) ? -this.f25714f : 0, 0);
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
        C6533a c6533a;
        int i6;
        int i7;
        boolean z = isInEditMode() && this.f25693O;
        int childCount = super.getChildCount();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < childCount) {
            View childAt = super.getChildAt(i8);
            if (childAt.getVisibility() == 8 || "GONE".equals(childAt.getTag(C6536a.f25825a))) {
                i3 = childCount;
            } else {
                AbstractC6527a abstractC6527a = this.f25670B0;
                if (abstractC6527a == null || abstractC6527a.getView() != childAt) {
                    i3 = childCount;
                } else {
                    View view = this.f25670B0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f25666d;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                    int i11 = this.f25737q0;
                    C6533a c6533a2 = this.f25739r0;
                    i3 = childCount;
                    if (c6533a2.f25814n < C6533a.f25807g.f25814n) {
                        int i12 = layoutParams.height;
                        if (i12 > 0) {
                            int i13 = i12 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                            C6533a c6533a3 = C6533a.f25805e;
                            if (c6533a2.m5230a(c6533a3)) {
                                this.f25737q0 = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                this.f25739r0 = c6533a3;
                            }
                            i11 = i13;
                        } else if (i12 == -2 && (this.f25670B0.getSpinnerStyle() != C6535c.f25820e || !this.f25739r0.f25815o)) {
                            int max = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                            view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE));
                            int measuredHeight = view.getMeasuredHeight();
                            if (measuredHeight > 0) {
                                if (measuredHeight != max) {
                                    C6533a c6533a4 = this.f25739r0;
                                    C6533a c6533a5 = C6533a.f25803c;
                                    if (c6533a4.m5230a(c6533a5)) {
                                        this.f25737q0 = measuredHeight + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                        this.f25739r0 = c6533a5;
                                    }
                                }
                                i11 = -1;
                            }
                        }
                    }
                    if (this.f25670B0.getSpinnerStyle() == C6535c.f25820e) {
                        i11 = View.MeasureSpec.getSize(i2);
                        i7 = -1;
                        i6 = 0;
                    } else {
                        if (!this.f25670B0.getSpinnerStyle().f25824i || z) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            i11 = Math.max(0, m5275C(this.f25679H) ? this.f25714f : 0);
                        }
                        i7 = -1;
                    }
                    if (i11 != i7) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((i11 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, i6), 1073741824));
                    }
                    C6533a c6533a6 = this.f25739r0;
                    if (!c6533a6.f25815o) {
                        float f = this.f25749w0;
                        if (f < 10.0f) {
                            f *= this.f25737q0;
                        }
                        this.f25739r0 = c6533a6.m5229b();
                        this.f25670B0.mo5196h(this.f25678G0, this.f25737q0, (int) f);
                    }
                    if (z && m5275C(this.f25679H)) {
                        i9 += view.getMeasuredWidth();
                        i10 += view.getMeasuredHeight();
                    }
                }
                AbstractC6527a abstractC6527a2 = this.f25672C0;
                if (abstractC6527a2 != null && abstractC6527a2.getView() == childAt) {
                    View view2 = this.f25672C0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f25666d;
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width);
                    int i14 = this.f25741s0;
                    C6533a c6533a7 = this.f25743t0;
                    if (c6533a7.f25814n < C6533a.f25807g.f25814n) {
                        int i15 = layoutParams2.height;
                        if (i15 > 0) {
                            i14 = marginLayoutParams2.bottomMargin + i15 + marginLayoutParams2.topMargin;
                            C6533a c6533a8 = C6533a.f25805e;
                            if (c6533a7.m5230a(c6533a8)) {
                                this.f25741s0 = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                this.f25743t0 = c6533a8;
                            }
                        } else if (i15 == -2 && (this.f25672C0.getSpinnerStyle() != C6535c.f25820e || !this.f25743t0.f25815o)) {
                            int max2 = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(max2, Integer.MIN_VALUE));
                            int measuredHeight2 = view2.getMeasuredHeight();
                            if (measuredHeight2 > 0) {
                                if (measuredHeight2 != max2) {
                                    C6533a c6533a9 = this.f25743t0;
                                    C6533a c6533a10 = C6533a.f25803c;
                                    if (c6533a9.m5230a(c6533a10)) {
                                        this.f25741s0 = measuredHeight2 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                        this.f25743t0 = c6533a10;
                                    }
                                }
                                i4 = -1;
                                if (this.f25672C0.getSpinnerStyle() != C6535c.f25820e) {
                                    i4 = View.MeasureSpec.getSize(i2);
                                } else if (this.f25672C0.getSpinnerStyle().f25824i && !z) {
                                    i5 = 0;
                                    i4 = Math.max(0, m5275C(this.f25681I) ? -this.f25714f : 0);
                                    if (i4 != -1) {
                                        view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((i4 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i5), 1073741824));
                                    }
                                    c6533a = this.f25743t0;
                                    if (!c6533a.f25815o) {
                                        float f2 = this.f25751x0;
                                        if (f2 < 10.0f) {
                                            f2 *= this.f25741s0;
                                        }
                                        this.f25743t0 = c6533a.m5229b();
                                        this.f25672C0.mo5196h(this.f25678G0, this.f25741s0, (int) f2);
                                    }
                                    if (z && m5275C(this.f25681I)) {
                                        i9 += view2.getMeasuredWidth();
                                        i10 += view2.getMeasuredHeight();
                                    }
                                }
                                i5 = 0;
                                if (i4 != -1) {
                                }
                                c6533a = this.f25743t0;
                                if (!c6533a.f25815o) {
                                }
                                if (z) {
                                    i9 += view2.getMeasuredWidth();
                                    i10 += view2.getMeasuredHeight();
                                }
                            }
                        }
                    }
                    i4 = i14;
                    if (this.f25672C0.getSpinnerStyle() != C6535c.f25820e) {
                    }
                    i5 = 0;
                    if (i4 != -1) {
                    }
                    c6533a = this.f25743t0;
                    if (!c6533a.f25815o) {
                    }
                    if (z) {
                    }
                }
                AbstractC6528b abstractC6528b = this.f25674D0;
                if (abstractC6528b != null && abstractC6528b.getView() == childAt) {
                    View view3 = this.f25674D0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f25666d;
                    view3.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin + ((!z || !(this.f25670B0 != null && m5275C(this.f25679H) && m5274D(this.f25687L, this.f25670B0))) ? 0 : this.f25737q0) + ((!z || !(this.f25672C0 != null && m5275C(this.f25681I) && m5274D(this.f25689M, this.f25672C0))) ? 0 : this.f25741s0), layoutParams3.height));
                    i9 += view3.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
                    i10 += view3.getMeasuredHeight() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
                }
            }
            i8++;
            childCount = i3;
        }
        super.setMeasuredDimension(View.resolveSize(Math.max(i9 + getPaddingLeft() + getPaddingRight(), super.getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(i10 + getPaddingTop() + getPaddingBottom(), super.getSuggestedMinimumHeight()), i2));
        this.f25730n = getMeasuredWidth() / 2.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.f25733o0.m22680a(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public boolean onNestedPreFling(View view, float f, float f2) {
        return (this.f25696P0 && f2 > 0.0f) || m5258T(-f2) || this.f25733o0.m22679b(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        int i3 = this.f25727l0;
        int i4 = 0;
        if (i2 * i3 > 0) {
            if (Math.abs(i2) > Math.abs(this.f25727l0)) {
                int i5 = this.f25727l0;
                this.f25727l0 = 0;
                i4 = i5;
            } else {
                this.f25727l0 -= i2;
                i4 = i2;
            }
            m5273E(this.f25727l0);
        } else if (i2 > 0 && this.f25696P0) {
            int i6 = i3 - i2;
            this.f25727l0 = i6;
            m5273E(i6);
            i4 = i2;
        }
        this.f25733o0.m22678c(i, i2 - i4, iArr, null);
        iArr[1] = iArr[1] + i4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        AbstractC6548j abstractC6548j;
        ViewParent parent;
        AbstractC6548j abstractC6548j2;
        boolean m22675f = this.f25733o0.m22675f(i, i2, i3, i4, this.f25731n0);
        int i5 = i4 + this.f25731n0[1];
        if ((i5 < 0 && ((this.f25679H || this.f25697Q) && (this.f25727l0 != 0 || (abstractC6548j2 = this.f25725k0) == null || abstractC6548j2.mo5193a(this.f25674D0.getView())))) || (i5 > 0 && ((this.f25681I || this.f25697Q) && (this.f25727l0 != 0 || (abstractC6548j = this.f25725k0) == null || abstractC6548j.mo5192b(this.f25674D0.getView()))))) {
            EnumC6534b enumC6534b = this.f25682I0;
            if (enumC6534b == EnumC6534b.None || enumC6534b.isOpening) {
                this.f25678G0.mo5232f(i5 > 0 ? EnumC6534b.PullUpToLoad : EnumC6534b.PullDownToRefresh);
                if (!m22675f && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i6 = this.f25727l0 - i5;
            this.f25727l0 = i6;
            m5273E(i6);
        }
        if (!this.f25696P0 || i2 >= 0) {
            return;
        }
        this.f25696P0 = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f25735p0.m22655b(view, view2, i);
        this.f25733o0.m22666o(i & 2);
        this.f25727l0 = this.f25714f;
        this.f25729m0 = true;
        m5276B(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) && (this.f25697Q || this.f25679H || this.f25681I);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onStopNestedScroll(View view) {
        this.f25735p0.m22653d(view);
        this.f25729m0 = false;
        this.f25727l0 = 0;
        m5271G();
        this.f25733o0.m22664q();
    }

    /* renamed from: p */
    public boolean m5249p() {
        return m5248q(this.f25694O0 ? 0 : 400, this.f25722j, (this.f25749w0 + this.f25753y0) / 2.0f, false);
    }

    /* renamed from: q */
    public boolean m5248q(int i, int i2, float f, boolean z) {
        if (this.f25680H0 != EnumC6534b.None || !m5275C(this.f25679H)) {
            return false;
        }
        RunnableC6520i runnableC6520i = new RunnableC6520i(f, i2, z);
        setViceState(EnumC6534b.Refreshing);
        if (i > 0) {
            this.f25676F0.postDelayed(runnableC6520i, i);
            return true;
        }
        runnableC6520i.run();
        return true;
    }

    /* renamed from: r */
    public AbstractC6532f m5247r() {
        return m5244u(true);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        View mo5182j = this.f25674D0.mo5182j();
        if ((Build.VERSION.SDK_INT >= 21 || !(mo5182j instanceof AbsListView)) && C1158w.m22608T(mo5182j)) {
            this.f25742t = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: s */
    public AbstractC6532f m5246s(int i) {
        return m5245t(i, true, false);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f25707W = z;
        this.f25733o0.m22668m(z);
    }

    protected void setStateDirectLoading(boolean z) {
        EnumC6534b enumC6534b = this.f25680H0;
        EnumC6534b enumC6534b2 = EnumC6534b.Loading;
        if (enumC6534b != enumC6534b2) {
            this.f25684J0 = System.currentTimeMillis();
            this.f25696P0 = true;
            m5272F(enumC6534b2);
            AbstractC6543e abstractC6543e = this.f25721i0;
            if (abstractC6543e != null) {
                if (z) {
                    abstractC6543e.mo5225l(this);
                }
            } else if (this.f25723j0 == null) {
                m5246s(GSYVideoView.CHANGE_DELAY_TIME);
            }
            AbstractC6527a abstractC6527a = this.f25672C0;
            if (abstractC6527a != null) {
                float f = this.f25751x0;
                if (f < 10.0f) {
                    f *= this.f25741s0;
                }
                abstractC6527a.mo5194j(this, this.f25741s0, (int) f);
            }
            AbstractC6544f abstractC6544f = this.f25723j0;
            if (abstractC6544f == null || !(this.f25672C0 instanceof AbstractC6529c)) {
                return;
            }
            if (z) {
                abstractC6544f.mo5225l(this);
            }
            float f2 = this.f25751x0;
            if (f2 < 10.0f) {
                f2 *= this.f25741s0;
            }
            this.f25723j0.m5221N((AbstractC6529c) this.f25672C0, this.f25741s0, (int) f2);
        }
    }

    protected void setStateLoading(boolean z) {
        C6511b c6511b = new C6511b(z);
        m5272F(EnumC6534b.LoadReleased);
        ValueAnimator mo5236b = this.f25678G0.mo5236b(-this.f25741s0);
        if (mo5236b != null) {
            mo5236b.addListener(c6511b);
        }
        AbstractC6527a abstractC6527a = this.f25672C0;
        if (abstractC6527a != null) {
            float f = this.f25751x0;
            if (f < 10.0f) {
                f *= this.f25741s0;
            }
            abstractC6527a.mo5202a(this, this.f25741s0, (int) f);
        }
        AbstractC6544f abstractC6544f = this.f25723j0;
        if (abstractC6544f != null) {
            AbstractC6527a abstractC6527a2 = this.f25672C0;
            if (abstractC6527a2 instanceof AbstractC6529c) {
                float f2 = this.f25751x0;
                if (f2 < 10.0f) {
                    f2 *= this.f25741s0;
                }
                abstractC6544f.m5220R((AbstractC6529c) abstractC6527a2, this.f25741s0, (int) f2);
            }
        }
        if (mo5236b == null) {
            c6511b.onAnimationEnd(null);
        }
    }

    protected void setStateRefreshing(boolean z) {
        C6512c c6512c = new C6512c(z);
        m5272F(EnumC6534b.RefreshReleased);
        ValueAnimator mo5236b = this.f25678G0.mo5236b(this.f25737q0);
        if (mo5236b != null) {
            mo5236b.addListener(c6512c);
        }
        AbstractC6527a abstractC6527a = this.f25670B0;
        if (abstractC6527a != null) {
            float f = this.f25749w0;
            if (f < 10.0f) {
                f *= this.f25737q0;
            }
            abstractC6527a.mo5202a(this, this.f25737q0, (int) f);
        }
        AbstractC6544f abstractC6544f = this.f25723j0;
        if (abstractC6544f != null) {
            AbstractC6527a abstractC6527a2 = this.f25670B0;
            if (abstractC6527a2 instanceof AbstractC6530d) {
                float f2 = this.f25749w0;
                if (f2 < 10.0f) {
                    f2 *= this.f25737q0;
                }
                abstractC6544f.m5223B((AbstractC6530d) abstractC6527a2, this.f25737q0, (int) f2);
            }
        }
        if (mo5236b == null) {
            c6512c.onAnimationEnd(null);
        }
    }

    protected void setViceState(EnumC6534b enumC6534b) {
        EnumC6534b enumC6534b2 = this.f25680H0;
        if (enumC6534b2.isDragging && enumC6534b2.isHeader != enumC6534b.isHeader) {
            m5272F(EnumC6534b.None);
        }
        if (this.f25682I0 != enumC6534b) {
            this.f25682I0 = enumC6534b;
        }
    }

    /* renamed from: t */
    public AbstractC6532f m5245t(int i, boolean z, boolean z2) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        RunnableC6517h runnableC6517h = new RunnableC6517h(i2, z2, z);
        if (i3 > 0) {
            this.f25676F0.postDelayed(runnableC6517h, i3);
        } else {
            runnableC6517h.run();
        }
        return this;
    }

    /* renamed from: u */
    public AbstractC6532f m5244u(boolean z) {
        return m5245t(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f25684J0))), (int) IjkMediaCodecInfo.RANK_SECURE) << 16 : 0, z, false);
    }

    /* renamed from: v */
    public AbstractC6532f m5243v() {
        return m5245t(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f25684J0))), (int) IjkMediaCodecInfo.RANK_SECURE) << 16, true, true);
    }

    /* renamed from: w */
    public AbstractC6532f m5242w() {
        return m5239z(true);
    }

    /* renamed from: x */
    public AbstractC6532f m5241x(int i) {
        return m5240y(i, true, Boolean.FALSE);
    }

    /* renamed from: y */
    public AbstractC6532f m5240y(int i, boolean z, Boolean bool) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        RunnableC6516g runnableC6516g = new RunnableC6516g(i2, bool, z);
        if (i3 > 0) {
            this.f25676F0.postDelayed(runnableC6516g, i3);
        } else {
            runnableC6516g.run();
        }
        return this;
    }

    /* renamed from: z */
    public AbstractC6532f m5239z(boolean z) {
        return z ? m5240y(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f25684J0))), (int) IjkMediaCodecInfo.RANK_SECURE) << 16, true, Boolean.FALSE) : m5240y(0, false, null);
    }
}
