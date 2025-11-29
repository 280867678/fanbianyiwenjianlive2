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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.lody.virtual.remote.InstalledAppInfo;
import com.scwang.smart.refresh.layout.api.RefreshComponent;
import com.scwang.smart.refresh.layout.api.RefreshContent;
import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.DimensionStatus;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;
import com.scwang.smart.refresh.layout.kernel.C4627R;
import com.scwang.smart.refresh.layout.listener.DefaultRefreshFooterCreator;
import com.scwang.smart.refresh.layout.listener.DefaultRefreshHeaderCreator;
import com.scwang.smart.refresh.layout.listener.DefaultRefreshInitializer;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnMultiListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.scwang.smart.refresh.layout.listener.ScrollBoundaryDecider;
import com.scwang.smart.refresh.layout.util.SmartUtil;
import com.scwang.smart.refresh.layout.wrapper.RefreshContentWrapper;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.tencent.smtt.sdk.TbsListener;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes2.dex */
public class SmartRefreshLayout extends ViewGroup implements RefreshLayout, NestedScrollingParent {

    /* renamed from: a */
    public static DefaultRefreshFooterCreator f32704a;

    /* renamed from: b */
    public static DefaultRefreshHeaderCreator f32705b;

    /* renamed from: c */
    public static DefaultRefreshInitializer f32706c;

    /* renamed from: d */
    public static ViewGroup.MarginLayoutParams f32707d = new ViewGroup.MarginLayoutParams(-1, -1);

    /* renamed from: A */
    public int f32708A;

    /* renamed from: Aa */
    public RefreshComponent f32709Aa;

    /* renamed from: B */
    public Scroller f32710B;

    /* renamed from: Ba */
    public RefreshContent f32711Ba;

    /* renamed from: C */
    public VelocityTracker f32712C;

    /* renamed from: Ca */
    public Paint f32713Ca;

    /* renamed from: D */
    public Interpolator f32714D;

    /* renamed from: Da */
    public Handler f32715Da;

    /* renamed from: E */
    public int[] f32716E;

    /* renamed from: Ea */
    public RefreshKernel f32717Ea;

    /* renamed from: F */
    public boolean f32718F;

    /* renamed from: Fa */
    public RefreshState f32719Fa;

    /* renamed from: G */
    public boolean f32720G;

    /* renamed from: Ga */
    public RefreshState f32721Ga;

    /* renamed from: H */
    public boolean f32722H;

    /* renamed from: Ha */
    public long f32723Ha;

    /* renamed from: I */
    public boolean f32724I;

    /* renamed from: Ia */
    public int f32725Ia;

    /* renamed from: J */
    public boolean f32726J;

    /* renamed from: Ja */
    public int f32727Ja;

    /* renamed from: K */
    public boolean f32728K;

    /* renamed from: Ka */
    public boolean f32729Ka;

    /* renamed from: L */
    public boolean f32730L;

    /* renamed from: La */
    public boolean f32731La;

    /* renamed from: M */
    public boolean f32732M;

    /* renamed from: Ma */
    public boolean f32733Ma;

    /* renamed from: N */
    public boolean f32734N;

    /* renamed from: Na */
    public boolean f32735Na;

    /* renamed from: O */
    public boolean f32736O;

    /* renamed from: Oa */
    public boolean f32737Oa;

    /* renamed from: P */
    public boolean f32738P;

    /* renamed from: Pa */
    public MotionEvent f32739Pa;

    /* renamed from: Q */
    public boolean f32740Q;

    /* renamed from: Qa */
    public Runnable f32741Qa;

    /* renamed from: R */
    public boolean f32742R;

    /* renamed from: Ra */
    public ValueAnimator f32743Ra;

    /* renamed from: S */
    public boolean f32744S;

    /* renamed from: T */
    public boolean f32745T;

    /* renamed from: U */
    public boolean f32746U;

    /* renamed from: V */
    public boolean f32747V;

    /* renamed from: W */
    public boolean f32748W;

    /* renamed from: aa */
    public boolean f32749aa;

    /* renamed from: ba */
    public boolean f32750ba;

    /* renamed from: ca */
    public boolean f32751ca;

    /* renamed from: da */
    public boolean f32752da;

    /* renamed from: e */
    public int f32753e;

    /* renamed from: ea */
    public boolean f32754ea;

    /* renamed from: f */
    public int f32755f;

    /* renamed from: fa */
    public OnRefreshListener f32756fa;

    /* renamed from: g */
    public int f32757g;

    /* renamed from: ga */
    public OnLoadMoreListener f32758ga;

    /* renamed from: h */
    public int f32759h;

    /* renamed from: ha */
    public OnMultiListener f32760ha;

    /* renamed from: i */
    public int f32761i;

    /* renamed from: ia */
    public ScrollBoundaryDecider f32762ia;

    /* renamed from: j */
    public int f32763j;

    /* renamed from: ja */
    public int f32764ja;

    /* renamed from: k */
    public int f32765k;

    /* renamed from: ka */
    public boolean f32766ka;

    /* renamed from: l */
    public float f32767l;

    /* renamed from: la */
    public int[] f32768la;

    /* renamed from: m */
    public float f32769m;

    /* renamed from: ma */
    public NestedScrollingChildHelper f32770ma;

    /* renamed from: n */
    public float f32771n;

    /* renamed from: na */
    public NestedScrollingParentHelper f32772na;

    /* renamed from: o */
    public float f32773o;

    /* renamed from: oa */
    public int f32774oa;

    /* renamed from: p */
    public float f32775p;

    /* renamed from: pa */
    public DimensionStatus f32776pa;

    /* renamed from: q */
    public char f32777q;

    /* renamed from: qa */
    public int f32778qa;

    /* renamed from: r */
    public boolean f32779r;

    /* renamed from: ra */
    public DimensionStatus f32780ra;

    /* renamed from: s */
    public boolean f32781s;

    /* renamed from: sa */
    public int f32782sa;

    /* renamed from: t */
    public boolean f32783t;

    /* renamed from: ta */
    public int f32784ta;

    /* renamed from: u */
    public int f32785u;

    /* renamed from: ua */
    public float f32786ua;

    /* renamed from: v */
    public int f32787v;

    /* renamed from: va */
    public float f32788va;

    /* renamed from: w */
    public int f32789w;

    /* renamed from: wa */
    public float f32790wa;

    /* renamed from: x */
    public int f32791x;

    /* renamed from: xa */
    public float f32792xa;

    /* renamed from: y */
    public int f32793y;

    /* renamed from: ya */
    public float f32794ya;

    /* renamed from: z */
    public int f32795z;

    /* renamed from: za */
    public RefreshComponent f32796za;

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$10 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C461110 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f32798a = new int[RefreshState.values().length];

        static {
            try {
                f32798a[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32798a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32798a[RefreshState.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32798a[RefreshState.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32798a[RefreshState.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32798a[RefreshState.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f32798a[RefreshState.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f32798a[RefreshState.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f32798a[RefreshState.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f32798a[RefreshState.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f32798a[RefreshState.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f32798a[RefreshState.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$7 */
    /* loaded from: classes2.dex */
    public class RunnableC46177 implements Runnable {

        /* renamed from: a */
        public int f32804a = 0;

        /* renamed from: b */
        public final /* synthetic */ int f32805b;

        /* renamed from: c */
        public final /* synthetic */ boolean f32806c;

        /* renamed from: d */
        public final /* synthetic */ boolean f32807d;

        public RunnableC46177(int i, boolean z, boolean z2) {
            this.f32805b = i;
            this.f32806c = z;
            this.f32807d = z2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:46:0x00c4, code lost:
            if (r6.f32711Ba.mo8457c() != false) goto L48;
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
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.RunnableC46177.run():void");
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$9 */
    /* loaded from: classes2.dex */
    public class RunnableC46239 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ float f32812a;

        /* renamed from: b */
        public final /* synthetic */ int f32813b;

        /* renamed from: c */
        public final /* synthetic */ boolean f32814c;
        public final /* synthetic */ SmartRefreshLayout this$0;

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = this.this$0;
            if (smartRefreshLayout.f32721Ga == RefreshState.Loading) {
                ValueAnimator valueAnimator = smartRefreshLayout.f32743Ra;
                if (valueAnimator != null) {
                    valueAnimator.setDuration(0L);
                    this.this$0.f32743Ra.cancel();
                    this.this$0.f32743Ra = null;
                }
                SmartRefreshLayout smartRefreshLayout2 = this.this$0;
                smartRefreshLayout2.f32771n = smartRefreshLayout2.getMeasuredWidth() / 2.0f;
                this.this$0.f32717Ea.mo8513a(RefreshState.PullUpToLoad);
                SmartRefreshLayout smartRefreshLayout3 = this.this$0;
                int i = smartRefreshLayout3.f32778qa;
                float f = i == 0 ? smartRefreshLayout3.f32792xa : i;
                float f2 = this.f32812a;
                if (f2 < 10.0f) {
                    f2 *= f;
                }
                SmartRefreshLayout smartRefreshLayout4 = this.this$0;
                smartRefreshLayout4.f32743Ra = ValueAnimator.ofInt(smartRefreshLayout4.f32755f, -((int) f2));
                this.this$0.f32743Ra.setDuration(this.f32813b);
                this.this$0.f32743Ra.setInterpolator(new SmartUtil(SmartUtil.f32886a));
                this.this$0.f32743Ra.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smart.refresh.layout.SmartRefreshLayout.9.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        SmartRefreshLayout smartRefreshLayout5 = RunnableC46239.this.this$0;
                        if (smartRefreshLayout5.f32743Ra != null && smartRefreshLayout5.f32709Aa != null) {
                            smartRefreshLayout5.f32717Ea.mo8516a(((Integer) valueAnimator2.getAnimatedValue()).intValue(), true);
                        }
                    }
                });
                this.this$0.f32743Ra.addListener(new AnimatorListenerAdapter() { // from class: com.scwang.smart.refresh.layout.SmartRefreshLayout.9.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (animator == null || animator.getDuration() != 0) {
                            SmartRefreshLayout smartRefreshLayout5 = RunnableC46239.this.this$0;
                            smartRefreshLayout5.f32743Ra = null;
                            if (smartRefreshLayout5.f32709Aa != null) {
                                RefreshState refreshState = smartRefreshLayout5.f32719Fa;
                                RefreshState refreshState2 = RefreshState.ReleaseToLoad;
                                if (refreshState != refreshState2) {
                                    smartRefreshLayout5.f32717Ea.mo8513a(refreshState2);
                                }
                                RunnableC46239 r5 = RunnableC46239.this;
                                r5.this$0.setStateLoading(!r5.f32814c);
                                return;
                            }
                            smartRefreshLayout5.f32717Ea.mo8513a(RefreshState.None);
                        }
                    }
                });
                this.this$0.f32743Ra.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public class BounceRunnable implements Runnable {

        /* renamed from: c */
        public int f32817c;

        /* renamed from: f */
        public float f32820f;

        /* renamed from: a */
        public int f32815a = 0;

        /* renamed from: b */
        public int f32816b = 10;

        /* renamed from: e */
        public float f32819e = 0.0f;

        /* renamed from: d */
        public long f32818d = AnimationUtils.currentAnimationTimeMillis();

        public BounceRunnable(float f, int i) {
            this.f32820f = f;
            this.f32817c = i;
            SmartRefreshLayout.this.f32715Da.postDelayed(this, this.f32816b);
            if (f > 0.0f) {
                SmartRefreshLayout.this.f32717Ea.mo8513a(RefreshState.PullDownToRefresh);
            } else {
                SmartRefreshLayout.this.f32717Ea.mo8513a(RefreshState.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f32741Qa == this && !smartRefreshLayout.f32719Fa.f32868x) {
                if (Math.abs(smartRefreshLayout.f32755f) < Math.abs(this.f32817c)) {
                    this.f32815a = this.f32815a + 1;
                    this.f32820f = (float) (this.f32820f * Math.pow(0.949999988079071d, i * 2));
                } else if (this.f32817c != 0) {
                    this.f32815a = this.f32815a + 1;
                    this.f32820f = (float) (this.f32820f * Math.pow(0.44999998807907104d, i3 * 2));
                } else {
                    this.f32815a = this.f32815a + 1;
                    this.f32820f = (float) (this.f32820f * Math.pow(0.8500000238418579d, i2 * 2));
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float f = this.f32820f * ((((float) (currentAnimationTimeMillis - this.f32818d)) * 1.0f) / 1000.0f);
                if (Math.abs(f) >= 1.0f) {
                    this.f32818d = currentAnimationTimeMillis;
                    this.f32819e += f;
                    SmartRefreshLayout.this.m8535b(this.f32819e);
                    SmartRefreshLayout.this.f32715Da.postDelayed(this, this.f32816b);
                    return;
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                RefreshState refreshState = smartRefreshLayout2.f32721Ga;
                if (!refreshState.f32866v || !refreshState.f32863s) {
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    RefreshState refreshState2 = smartRefreshLayout3.f32721Ga;
                    if (refreshState2.f32866v && refreshState2.f32864t) {
                        smartRefreshLayout3.f32717Ea.mo8513a(RefreshState.PullUpCanceled);
                    }
                } else {
                    smartRefreshLayout2.f32717Ea.mo8513a(RefreshState.PullDownCanceled);
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                smartRefreshLayout4.f32741Qa = null;
                if (Math.abs(smartRefreshLayout4.f32755f) >= Math.abs(this.f32817c)) {
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    smartRefreshLayout5.m8547a(this.f32817c, 0, smartRefreshLayout5.f32714D, Math.min(Math.max((int) SmartUtil.m8479a(Math.abs(SmartRefreshLayout.this.f32755f - this.f32817c)), 30), 100) * 10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public class FlingRunnable implements Runnable {

        /* renamed from: a */
        public int f32821a;

        /* renamed from: d */
        public float f32824d;

        /* renamed from: b */
        public int f32822b = 0;

        /* renamed from: c */
        public int f32823c = 10;

        /* renamed from: e */
        public float f32825e = 0.98f;

        /* renamed from: f */
        public long f32826f = 0;

        /* renamed from: g */
        public long f32827g = AnimationUtils.currentAnimationTimeMillis();

        public FlingRunnable(float f) {
            this.f32824d = f;
            this.f32821a = SmartRefreshLayout.this.f32755f;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
            if (r0.f32755f >= (-r0.f32778qa)) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
            if (r0.f32755f > r0.f32774oa) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00ab, code lost:
            if (r0 < (-r1.f32778qa)) goto L48;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Runnable m8519a() {
            /*
                Method dump skipped, instructions count: 195
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.FlingRunnable.m8519a():java.lang.Runnable");
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f32741Qa == this && !smartRefreshLayout.f32719Fa.f32868x) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                this.f32824d = (float) (this.f32824d * Math.pow(this.f32825e, ((float) (currentAnimationTimeMillis - this.f32826f)) / (1000.0f / this.f32823c)));
                float f = this.f32824d * ((((float) (currentAnimationTimeMillis - this.f32827g)) * 1.0f) / 1000.0f);
                if (Math.abs(f) > 1.0f) {
                    this.f32827g = currentAnimationTimeMillis;
                    this.f32821a = (int) (this.f32821a + f);
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    int i = smartRefreshLayout2.f32755f;
                    int i2 = this.f32821a;
                    if (i * i2 > 0) {
                        smartRefreshLayout2.f32717Ea.mo8516a(i2, true);
                        SmartRefreshLayout.this.f32715Da.postDelayed(this, this.f32823c);
                        return;
                    }
                    smartRefreshLayout2.f32741Qa = null;
                    smartRefreshLayout2.f32717Ea.mo8516a(0, true);
                    SmartUtil.m8477a(SmartRefreshLayout.this.f32711Ba.mo8469a(), (int) (-this.f32824d));
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.f32735Na && f > 0.0f) {
                        smartRefreshLayout3.f32735Na = false;
                        return;
                    }
                    return;
                }
                SmartRefreshLayout.this.f32741Qa = null;
            }
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public static void setDefaultRefreshFooterCreator(@NonNull DefaultRefreshFooterCreator defaultRefreshFooterCreator) {
        f32704a = defaultRefreshFooterCreator;
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull DefaultRefreshHeaderCreator defaultRefreshHeaderCreator) {
        f32705b = defaultRefreshHeaderCreator;
    }

    public static void setDefaultRefreshInitializer(@NonNull DefaultRefreshInitializer defaultRefreshInitializer) {
        f32706c = defaultRefreshInitializer;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f32710B.getCurrY();
        if (this.f32710B.computeScrollOffset()) {
            int finalY = this.f32710B.getFinalY();
            if ((finalY >= 0 || ((!this.f32718F && !this.f32736O) || !this.f32711Ba.mo8458b())) && (finalY <= 0 || ((!this.f32720G && !this.f32736O) || !this.f32711Ba.mo8457c()))) {
                this.f32737Oa = true;
                invalidate();
                return;
            }
            if (this.f32737Oa) {
                m8550a(finalY > 0 ? -this.f32710B.getCurrVelocity() : this.f32710B.getCurrVelocity());
            }
            this.f32710B.forceFinished(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c6, code lost:
        if (r2.f32868x == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00cc, code lost:
        if (r22.f32719Fa.f32863s == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00da, code lost:
        if (r2.f32868x == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00e0, code lost:
        if (r22.f32719Fa.f32864t == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x010e, code lost:
        if (r6 != 3) goto L226;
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
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        RefreshContent refreshContent = this.f32711Ba;
        View view2 = refreshContent != null ? refreshContent.getView() : null;
        RefreshComponent refreshComponent = this.f32796za;
        if (refreshComponent != null && refreshComponent.getView() == view) {
            if (!m8527c(this.f32718F) || (!this.f32732M && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int max = Math.max(view2.getTop() + view2.getPaddingTop() + this.f32755f, view.getTop());
                int i = this.f32725Ia;
                if (!(i == 0 || (paint2 = this.f32713Ca) == null)) {
                    paint2.setColor(i);
                    if (this.f32796za.getSpinnerStyle().f32878i) {
                        max = view.getBottom();
                    } else if (this.f32796za.getSpinnerStyle() == SpinnerStyle.f32870a) {
                        max = view.getBottom() + this.f32755f;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), max, this.f32713Ca);
                }
                if ((this.f32722H && this.f32796za.getSpinnerStyle() == SpinnerStyle.f32872c) || this.f32796za.getSpinnerStyle().f32878i) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        RefreshComponent refreshComponent2 = this.f32709Aa;
        if (refreshComponent2 != null && refreshComponent2.getView() == view) {
            if (!m8527c(this.f32720G) || (!this.f32732M && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int min = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.f32755f, view.getBottom());
                int i2 = this.f32727Ja;
                if (!(i2 == 0 || (paint = this.f32713Ca) == null)) {
                    paint.setColor(i2);
                    if (this.f32709Aa.getSpinnerStyle().f32878i) {
                        min = view.getTop();
                    } else if (this.f32709Aa.getSpinnerStyle() == SpinnerStyle.f32870a) {
                        min = view.getTop() + this.f32755f;
                    }
                    canvas.drawRect(0.0f, min, getWidth(), view.getBottom(), this.f32713Ca);
                }
                if ((this.f32724I && this.f32709Aa.getSpinnerStyle() == SpinnerStyle.f32872c) || this.f32709Aa.getSpinnerStyle().f32878i) {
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
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshLayout
    @NonNull
    public ViewGroup getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f32772na.m39687a();
    }

    @Nullable
    public RefreshFooter getRefreshFooter() {
        RefreshComponent refreshComponent = this.f32709Aa;
        if (refreshComponent instanceof RefreshFooter) {
            return (RefreshFooter) refreshComponent;
        }
        return null;
    }

    @Nullable
    public RefreshHeader getRefreshHeader() {
        RefreshComponent refreshComponent = this.f32796za;
        if (refreshComponent instanceof RefreshHeader) {
            return (RefreshHeader) refreshComponent;
        }
        return null;
    }

    @NonNull
    public RefreshState getState() {
        return this.f32719Fa;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f32746U && (this.f32736O || this.f32718F || this.f32720G);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        RefreshComponent refreshComponent;
        DefaultRefreshHeaderCreator defaultRefreshHeaderCreator;
        super.onAttachedToWindow();
        boolean z = true;
        this.f32733Ma = true;
        if (!isInEditMode()) {
            if (this.f32796za == null && (defaultRefreshHeaderCreator = f32705b) != null) {
                RefreshHeader a = defaultRefreshHeaderCreator.m8505a(getContext(), this);
                if (a != null) {
                    m8541a(a);
                } else {
                    throw new RuntimeException("DefaultRefreshHeaderCreator can not return null");
                }
            }
            if (this.f32709Aa == null) {
                DefaultRefreshFooterCreator defaultRefreshFooterCreator = f32704a;
                if (defaultRefreshFooterCreator != null) {
                    RefreshFooter a2 = defaultRefreshFooterCreator.m8506a(getContext(), this);
                    if (a2 != null) {
                        m8543a(a2);
                    } else {
                        throw new RuntimeException("DefaultRefreshFooterCreator can not return null");
                    }
                }
            } else {
                if (!this.f32720G && this.f32751ca) {
                    z = false;
                }
                this.f32720G = z;
            }
            if (this.f32711Ba == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    RefreshComponent refreshComponent2 = this.f32796za;
                    if ((refreshComponent2 == null || childAt != refreshComponent2.getView()) && ((refreshComponent = this.f32709Aa) == null || childAt != refreshComponent.getView())) {
                        this.f32711Ba = new RefreshContentWrapper(childAt);
                    }
                }
            }
            if (this.f32711Ba == null) {
                int a3 = SmartUtil.m8480a(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(C4627R.string.srl_content_empty);
                super.addView(textView, 0, new LayoutParams(-1, -1));
                this.f32711Ba = new RefreshContentWrapper(textView);
                this.f32711Ba.getView().setPadding(a3, a3, a3, a3);
            }
            View findViewById = findViewById(this.f32785u);
            View findViewById2 = findViewById(this.f32787v);
            this.f32711Ba.mo8461a(this.f32762ia);
            this.f32711Ba.mo8460a(this.f32745T);
            this.f32711Ba.mo8462a(this.f32717Ea, findViewById, findViewById2);
            if (this.f32755f != 0) {
                m8539a(RefreshState.None);
                RefreshContent refreshContent = this.f32711Ba;
                this.f32755f = 0;
                refreshContent.mo8467a(0, this.f32789w, this.f32791x);
            }
        }
        int[] iArr = this.f32716E;
        if (iArr != null) {
            RefreshComponent refreshComponent3 = this.f32796za;
            if (refreshComponent3 != null) {
                refreshComponent3.setPrimaryColors(iArr);
            }
            RefreshComponent refreshComponent4 = this.f32709Aa;
            if (refreshComponent4 != null) {
                refreshComponent4.setPrimaryColors(this.f32716E);
            }
        }
        RefreshContent refreshContent2 = this.f32711Ba;
        if (refreshContent2 != null) {
            super.bringChildToFront(refreshContent2.getView());
        }
        RefreshComponent refreshComponent5 = this.f32796za;
        if (refreshComponent5 != null && refreshComponent5.getSpinnerStyle().f32877h) {
            super.bringChildToFront(this.f32796za.getView());
        }
        RefreshComponent refreshComponent6 = this.f32709Aa;
        if (refreshComponent6 != null && refreshComponent6.getSpinnerStyle().f32877h) {
            super.bringChildToFront(this.f32709Aa.getView());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f32733Ma = false;
        this.f32751ca = true;
        this.f32741Qa = null;
        ValueAnimator valueAnimator = this.f32743Ra;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f32743Ra.removeAllUpdateListeners();
            this.f32743Ra.setDuration(0L);
            this.f32743Ra.cancel();
            this.f32743Ra = null;
        }
        RefreshComponent refreshComponent = this.f32796za;
        if (refreshComponent != null && this.f32719Fa == RefreshState.Refreshing) {
            refreshComponent.mo8497a(this, false);
        }
        RefreshComponent refreshComponent2 = this.f32709Aa;
        if (refreshComponent2 != null && this.f32719Fa == RefreshState.Loading) {
            refreshComponent2.mo8497a(this, false);
        }
        if (this.f32755f != 0) {
            this.f32717Ea.mo8516a(0, true);
        }
        RefreshState refreshState = this.f32719Fa;
        RefreshState refreshState2 = RefreshState.None;
        if (refreshState != refreshState2) {
            m8539a(refreshState2);
        }
        Handler handler = this.f32715Da;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f32735Na = false;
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
            r4 = 0
            r5 = -1
            r6 = 0
        Lf:
            r7 = 2
            r8 = 1
            if (r4 >= r0) goto L33
            android.view.View r9 = super.getChildAt(r4)
            boolean r10 = com.scwang.smart.refresh.layout.util.SmartUtil.m8478a(r9)
            if (r10 == 0) goto L24
            if (r6 < r7) goto L21
            if (r4 != r8) goto L24
        L21:
            r5 = r4
            r6 = 2
            goto L30
        L24:
            boolean r7 = r9 instanceof com.scwang.smart.refresh.layout.api.RefreshComponent
            if (r7 != 0) goto L30
            if (r6 >= r8) goto L30
            if (r4 <= 0) goto L2d
            goto L2e
        L2d:
            r8 = 0
        L2e:
            r5 = r4
            r6 = r8
        L30:
            int r4 = r4 + 1
            goto Lf
        L33:
            if (r5 < 0) goto L4d
            com.scwang.smart.refresh.layout.wrapper.RefreshContentWrapper r4 = new com.scwang.smart.refresh.layout.wrapper.RefreshContentWrapper
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.f32711Ba = r4
            if (r5 != r8) goto L48
            if (r0 != r1) goto L46
            r1 = 0
            goto L4f
        L46:
            r1 = 0
            goto L4e
        L48:
            if (r0 != r7) goto L4d
            r1 = -1
            r7 = 1
            goto L4f
        L4d:
            r1 = -1
        L4e:
            r7 = -1
        L4f:
            r4 = 0
        L50:
            if (r4 >= r0) goto L9d
            android.view.View r5 = super.getChildAt(r4)
            if (r4 == r1) goto L8b
            if (r4 == r7) goto L65
            if (r1 != r2) goto L65
            com.scwang.smart.refresh.layout.api.RefreshComponent r6 = r11.f32796za
            if (r6 != 0) goto L65
            boolean r6 = r5 instanceof com.scwang.smart.refresh.layout.api.RefreshHeader
            if (r6 == 0) goto L65
            goto L8b
        L65:
            if (r4 == r7) goto L6d
            if (r7 != r2) goto L9a
            boolean r6 = r5 instanceof com.scwang.smart.refresh.layout.api.RefreshFooter
            if (r6 == 0) goto L9a
        L6d:
            boolean r6 = r11.f32720G
            if (r6 != 0) goto L78
            boolean r6 = r11.f32751ca
            if (r6 != 0) goto L76
            goto L78
        L76:
            r6 = 0
            goto L79
        L78:
            r6 = 1
        L79:
            r11.f32720G = r6
            boolean r6 = r5 instanceof com.scwang.smart.refresh.layout.api.RefreshFooter
            if (r6 == 0) goto L82
            com.scwang.smart.refresh.layout.api.RefreshFooter r5 = (com.scwang.smart.refresh.layout.api.RefreshFooter) r5
            goto L88
        L82:
            com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper r6 = new com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper
            r6.<init>(r5)
            r5 = r6
        L88:
            r11.f32709Aa = r5
            goto L9a
        L8b:
            boolean r6 = r5 instanceof com.scwang.smart.refresh.layout.api.RefreshHeader
            if (r6 == 0) goto L92
            com.scwang.smart.refresh.layout.api.RefreshHeader r5 = (com.scwang.smart.refresh.layout.api.RefreshHeader) r5
            goto L98
        L92:
            com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper r6 = new com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper
            r6.<init>(r5)
            r5 = r6
        L98:
            r11.f32796za = r5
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
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(C4627R.C4628id.srl_tag))) {
                RefreshContent refreshContent = this.f32711Ba;
                boolean z2 = true;
                if (refreshContent != null && refreshContent.getView() == childAt) {
                    boolean z3 = isInEditMode() && this.f32732M && m8527c(this.f32718F) && this.f32796za != null;
                    View view = this.f32711Ba.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f32707d;
                    int i7 = marginLayoutParams.leftMargin + paddingLeft;
                    int i8 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i7;
                    int measuredHeight = view.getMeasuredHeight() + i8;
                    if (z3 && m8537a(this.f32726J, this.f32796za)) {
                        int i9 = this.f32774oa;
                        i8 += i9;
                        measuredHeight += i9;
                    }
                    view.layout(i7, i8, measuredWidth, measuredHeight);
                }
                RefreshComponent refreshComponent = this.f32796za;
                if (refreshComponent != null && refreshComponent.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.f32732M && m8527c(this.f32718F);
                    View view2 = this.f32796za.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f32707d;
                    int i10 = marginLayoutParams2.leftMargin;
                    int i11 = marginLayoutParams2.topMargin + this.f32782sa;
                    int measuredWidth2 = view2.getMeasuredWidth() + i10;
                    int measuredHeight2 = view2.getMeasuredHeight() + i11;
                    if (!z4 && this.f32796za.getSpinnerStyle() == SpinnerStyle.f32870a) {
                        int i12 = this.f32774oa;
                        i11 -= i12;
                        measuredHeight2 -= i12;
                    }
                    view2.layout(i10, i11, measuredWidth2, measuredHeight2);
                }
                RefreshComponent refreshComponent2 = this.f32709Aa;
                if (refreshComponent2 != null && refreshComponent2.getView() == childAt) {
                    if (!isInEditMode() || !this.f32732M || !m8527c(this.f32720G)) {
                        z2 = false;
                    }
                    View view3 = this.f32709Aa.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f32707d;
                    SpinnerStyle spinnerStyle = this.f32709Aa.getSpinnerStyle();
                    int i13 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.f32784ta;
                    if (this.f32749aa && this.f32750ba && this.f32730L && this.f32711Ba != null && this.f32709Aa.getSpinnerStyle() == SpinnerStyle.f32870a && m8527c(this.f32720G)) {
                        View view4 = this.f32711Ba.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == SpinnerStyle.f32874e) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.f32784ta;
                    } else {
                        if (z2 || spinnerStyle == SpinnerStyle.f32873d || spinnerStyle == SpinnerStyle.f32872c) {
                            i5 = this.f32778qa;
                        } else if (spinnerStyle.f32878i && this.f32755f < 0) {
                            i5 = Math.max(m8527c(this.f32720G) ? -this.f32755f : 0, 0);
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
        int i7;
        boolean z = isInEditMode() && this.f32732M;
        int childCount = super.getChildCount();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < childCount) {
            View childAt = super.getChildAt(i8);
            if (childAt.getVisibility() == 8 || "GONE".equals(childAt.getTag(C4627R.C4628id.srl_tag))) {
                i3 = childCount;
            } else {
                RefreshComponent refreshComponent = this.f32796za;
                if (refreshComponent == null || refreshComponent.getView() != childAt) {
                    i3 = childCount;
                } else {
                    View view = this.f32796za.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f32707d;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                    int i11 = this.f32774oa;
                    DimensionStatus dimensionStatus = this.f32776pa;
                    i3 = childCount;
                    if (dimensionStatus.f32843n < DimensionStatus.f32836g.f32843n) {
                        int i12 = layoutParams.height;
                        if (i12 > 0) {
                            i11 = i12 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                            if (dimensionStatus.m8509a(DimensionStatus.f32834e)) {
                                this.f32774oa = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                this.f32776pa = DimensionStatus.f32834e;
                            }
                        } else if (i12 == -2 && (this.f32796za.getSpinnerStyle() != SpinnerStyle.f32874e || !this.f32776pa.f32844o)) {
                            int max = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                            view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE));
                            int measuredHeight = view.getMeasuredHeight();
                            if (measuredHeight > 0) {
                                if (measuredHeight != max && this.f32776pa.m8509a(DimensionStatus.f32832c)) {
                                    this.f32774oa = measuredHeight + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                    this.f32776pa = DimensionStatus.f32832c;
                                }
                                i11 = -1;
                            }
                        }
                    }
                    if (this.f32796za.getSpinnerStyle() == SpinnerStyle.f32874e) {
                        i11 = View.MeasureSpec.getSize(i2);
                        i7 = -1;
                        i6 = 0;
                    } else {
                        if (!this.f32796za.getSpinnerStyle().f32878i || z) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            i11 = Math.max(0, m8527c(this.f32718F) ? this.f32755f : 0);
                        }
                        i7 = -1;
                    }
                    if (i11 != i7) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((i11 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, i6), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
                    }
                    if (!this.f32776pa.f32844o) {
                        float f = this.f32786ua;
                        if (f < 10.0f) {
                            f *= this.f32774oa;
                        }
                        this.f32776pa = this.f32776pa.m8510a();
                        this.f32796za.mo8499a(this.f32717Ea, this.f32774oa, (int) f);
                    }
                    if (z && m8527c(this.f32718F)) {
                        i9 += view.getMeasuredWidth();
                        i10 += view.getMeasuredHeight();
                    }
                }
                RefreshComponent refreshComponent2 = this.f32709Aa;
                if (refreshComponent2 != null && refreshComponent2.getView() == childAt) {
                    View view2 = this.f32709Aa.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f32707d;
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width);
                    int i13 = this.f32778qa;
                    DimensionStatus dimensionStatus2 = this.f32780ra;
                    if (dimensionStatus2.f32843n < DimensionStatus.f32836g.f32843n) {
                        int i14 = layoutParams2.height;
                        if (i14 > 0) {
                            i13 = marginLayoutParams2.bottomMargin + i14 + marginLayoutParams2.topMargin;
                            if (dimensionStatus2.m8509a(DimensionStatus.f32834e)) {
                                this.f32778qa = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                this.f32780ra = DimensionStatus.f32834e;
                            }
                        } else if (i14 == -2 && (this.f32709Aa.getSpinnerStyle() != SpinnerStyle.f32874e || !this.f32780ra.f32844o)) {
                            int max2 = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(max2, Integer.MIN_VALUE));
                            int measuredHeight2 = view2.getMeasuredHeight();
                            if (measuredHeight2 > 0) {
                                if (measuredHeight2 != max2 && this.f32780ra.m8509a(DimensionStatus.f32832c)) {
                                    this.f32778qa = measuredHeight2 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                    this.f32780ra = DimensionStatus.f32832c;
                                }
                                i13 = -1;
                            }
                        }
                    }
                    if (this.f32709Aa.getSpinnerStyle() == SpinnerStyle.f32874e) {
                        i13 = View.MeasureSpec.getSize(i2);
                        i5 = -1;
                        i4 = 0;
                    } else {
                        if (!this.f32709Aa.getSpinnerStyle().f32878i || z) {
                            i4 = 0;
                        } else {
                            i4 = 0;
                            i13 = Math.max(0, m8527c(this.f32720G) ? -this.f32755f : 0);
                        }
                        i5 = -1;
                    }
                    if (i13 != i5) {
                        view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((i13 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i4), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
                    }
                    if (!this.f32780ra.f32844o) {
                        float f2 = this.f32788va;
                        if (f2 < 10.0f) {
                            f2 *= this.f32778qa;
                        }
                        this.f32780ra = this.f32780ra.m8510a();
                        this.f32709Aa.mo8499a(this.f32717Ea, this.f32778qa, (int) f2);
                    }
                    if (z && m8527c(this.f32720G)) {
                        i9 += view2.getMeasuredWidth();
                        i10 += view2.getMeasuredHeight();
                    }
                }
                RefreshContent refreshContent = this.f32711Ba;
                if (refreshContent != null && refreshContent.getView() == childAt) {
                    View view3 = this.f32711Ba.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f32707d;
                    view3.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin + ((!z || !(this.f32796za != null && m8527c(this.f32718F) && m8537a(this.f32726J, this.f32796za))) ? 0 : this.f32774oa) + ((!z || !(this.f32709Aa != null && m8527c(this.f32720G) && m8537a(this.f32728K, this.f32709Aa))) ? 0 : this.f32778qa), layoutParams3.height));
                    i9 += view3.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
                    i10 += view3.getMeasuredHeight() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
                }
            }
            i8++;
            childCount = i3;
        }
        super.setMeasuredDimension(View.resolveSize(Math.max(i9 + getPaddingLeft() + getPaddingRight(), super.getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(i10 + getPaddingTop() + getPaddingBottom(), super.getSuggestedMinimumHeight()), i2));
        this.f32771n = getMeasuredWidth() / 2.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View view, float f, float f2, boolean z) {
        return this.f32770ma.m39703a(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View view, float f, float f2) {
        return (this.f32735Na && f2 > 0.0f) || m8530c(-f2) || this.f32770ma.m39704a(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(@NonNull View view, int i, int i2, @NonNull int[] iArr) {
        int i3;
        int i4 = this.f32764ja;
        if (i2 * i4 > 0) {
            if (Math.abs(i2) > Math.abs(this.f32764ja)) {
                i3 = this.f32764ja;
                this.f32764ja = 0;
            } else {
                this.f32764ja -= i2;
                i3 = i2;
            }
            m8535b(this.f32764ja);
        } else if (i2 <= 0 || !this.f32735Na) {
            i3 = 0;
        } else {
            this.f32764ja = i4 - i2;
            m8535b(this.f32764ja);
            i3 = i2;
        }
        this.f32770ma.m39698a(i, i2 - i3, iArr, null);
        iArr[1] = iArr[1] + i3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4) {
        ViewParent parent;
        ScrollBoundaryDecider scrollBoundaryDecider;
        ScrollBoundaryDecider scrollBoundaryDecider2;
        boolean a = this.f32770ma.m39700a(i, i2, i3, i4, this.f32768la);
        int i5 = i4 + this.f32768la[1];
        if ((i5 < 0 && ((this.f32718F || this.f32736O) && (this.f32764ja != 0 || (scrollBoundaryDecider2 = this.f32762ia) == null || scrollBoundaryDecider2.mo8503a(this.f32711Ba.getView())))) || (i5 > 0 && ((this.f32720G || this.f32736O) && (this.f32764ja != 0 || (scrollBoundaryDecider = this.f32762ia) == null || scrollBoundaryDecider.mo8502b(this.f32711Ba.getView()))))) {
            RefreshState refreshState = this.f32721Ga;
            if (refreshState == RefreshState.None || refreshState.f32867w) {
                this.f32717Ea.mo8513a(i5 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
                if (!a && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i6 = this.f32764ja - i5;
            this.f32764ja = i6;
            m8535b(i6);
        }
        if (this.f32735Na && i2 < 0) {
            this.f32735Na = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i) {
        this.f32772na.m39684a(view, view2, i);
        this.f32770ma.m39690c(i & 2);
        this.f32764ja = this.f32755f;
        this.f32766ka = true;
        m8529c(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i) {
        return (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) && (this.f32736O || this.f32718F || this.f32720G);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(@NonNull View view) {
        this.f32772na.m39686a(view);
        this.f32766ka = false;
        this.f32764ja = 0;
        m8523e();
        this.f32770ma.m39689d();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        View a = this.f32711Ba.mo8469a();
        if ((Build.VERSION.SDK_INT >= 21 || !(a instanceof AbsListView)) && ViewCompat.m39665L(a)) {
            this.f32783t = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f32746U = z;
        this.f32770ma.m39695a(z);
    }

    public void setStateDirectLoading(boolean z) {
        if (this.f32719Fa != RefreshState.Loading) {
            this.f32723Ha = System.currentTimeMillis();
            this.f32735Na = true;
            m8539a(RefreshState.Loading);
            OnLoadMoreListener onLoadMoreListener = this.f32758ga;
            if (onLoadMoreListener != null) {
                if (z) {
                    onLoadMoreListener.mo8483b(this);
                }
            } else if (this.f32760ha == null) {
                m8549a(GSYVideoView.CHANGE_DELAY_TIME);
            }
            if (this.f32709Aa != null) {
                float f = this.f32788va;
                if (f < 10.0f) {
                    f *= this.f32778qa;
                }
                this.f32709Aa.mo8498a(this, this.f32778qa, (int) f);
            }
            OnMultiListener onMultiListener = this.f32760ha;
            if (onMultiListener != null && (this.f32709Aa instanceof RefreshFooter)) {
                if (z) {
                    onMultiListener.mo8483b(this);
                }
                float f2 = this.f32788va;
                if (f2 < 10.0f) {
                    f2 *= this.f32778qa;
                }
                this.f32760ha.mo8485b((RefreshFooter) this.f32709Aa, this.f32778qa, (int) f2);
            }
        }
    }

    public void setStateLoading(final boolean z) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smart.refresh.layout.SmartRefreshLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout.this.setStateDirectLoading(z);
                }
            }
        };
        m8539a(RefreshState.LoadReleased);
        ValueAnimator a = this.f32717Ea.mo8517a(-this.f32778qa);
        if (a != null) {
            a.addListener(animatorListenerAdapter);
        }
        if (this.f32709Aa != null) {
            float f = this.f32788va;
            if (f < 10.0f) {
                f *= this.f32778qa;
            }
            this.f32709Aa.mo8494b(this, this.f32778qa, (int) f);
        }
        if (this.f32760ha != null && (this.f32709Aa instanceof RefreshFooter)) {
            float f2 = this.f32788va;
            if (f2 < 10.0f) {
                f2 *= this.f32778qa;
            }
            this.f32760ha.mo8493a((RefreshFooter) this.f32709Aa, this.f32778qa, (int) f2);
        }
        if (a == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(final boolean z) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smart.refresh.layout.SmartRefreshLayout.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout.this.f32723Ha = System.currentTimeMillis();
                    SmartRefreshLayout.this.m8539a(RefreshState.Refreshing);
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    OnRefreshListener onRefreshListener = smartRefreshLayout.f32756fa;
                    if (onRefreshListener != null) {
                        if (z) {
                            onRefreshListener.mo8487a(smartRefreshLayout);
                        }
                    } else if (smartRefreshLayout.f32760ha == null) {
                        smartRefreshLayout.m8534b(3000);
                    }
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.f32796za != null) {
                        float f = smartRefreshLayout2.f32786ua;
                        if (f < 10.0f) {
                            f *= smartRefreshLayout2.f32774oa;
                        }
                        int i = (int) f;
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                        smartRefreshLayout3.f32796za.mo8498a(smartRefreshLayout3, smartRefreshLayout3.f32774oa, i);
                    }
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    OnMultiListener onMultiListener = smartRefreshLayout4.f32760ha;
                    if (onMultiListener != null && (smartRefreshLayout4.f32796za instanceof RefreshHeader)) {
                        if (z) {
                            onMultiListener.mo8487a(smartRefreshLayout4);
                        }
                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                        float f2 = smartRefreshLayout5.f32786ua;
                        if (f2 < 10.0f) {
                            f2 *= smartRefreshLayout5.f32774oa;
                        }
                        int i2 = (int) f2;
                        SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                        smartRefreshLayout6.f32760ha.mo8490a((RefreshHeader) smartRefreshLayout6.f32796za, smartRefreshLayout6.f32774oa, i2);
                    }
                }
            }
        };
        m8539a(RefreshState.RefreshReleased);
        ValueAnimator a = this.f32717Ea.mo8517a(this.f32774oa);
        if (a != null) {
            a.addListener(animatorListenerAdapter);
        }
        if (this.f32796za != null) {
            float f = this.f32786ua;
            if (f < 10.0f) {
                f *= this.f32774oa;
            }
            this.f32796za.mo8494b(this, this.f32774oa, (int) f);
        }
        if (this.f32760ha != null && (this.f32796za instanceof RefreshHeader)) {
            float f2 = this.f32786ua;
            if (f2 < 10.0f) {
                f2 *= this.f32774oa;
            }
            this.f32760ha.mo8484b((RefreshHeader) this.f32796za, this.f32774oa, (int) f2);
        }
        if (a == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    public void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.f32719Fa;
        if (refreshState2.f32866v && refreshState2.f32863s != refreshState.f32863s) {
            m8539a(RefreshState.None);
        }
        if (this.f32721Ga != refreshState) {
            this.f32721Ga = refreshState;
        }
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32761i = 300;
        this.f32763j = 300;
        this.f32775p = 0.5f;
        this.f32777q = 'n';
        this.f32785u = -1;
        this.f32787v = -1;
        this.f32789w = -1;
        this.f32791x = -1;
        this.f32718F = true;
        this.f32720G = false;
        this.f32722H = true;
        this.f32724I = true;
        this.f32726J = true;
        this.f32728K = true;
        this.f32730L = false;
        this.f32732M = true;
        this.f32734N = true;
        this.f32736O = false;
        this.f32738P = true;
        this.f32740Q = false;
        this.f32742R = true;
        this.f32744S = true;
        this.f32745T = true;
        this.f32746U = true;
        this.f32747V = false;
        this.f32748W = false;
        this.f32749aa = false;
        this.f32750ba = false;
        this.f32751ca = false;
        this.f32752da = false;
        this.f32754ea = false;
        this.f32768la = new int[2];
        this.f32770ma = new NestedScrollingChildHelper(this);
        this.f32772na = new NestedScrollingParentHelper(this);
        DimensionStatus dimensionStatus = DimensionStatus.f32830a;
        this.f32776pa = dimensionStatus;
        this.f32780ra = dimensionStatus;
        this.f32786ua = 2.5f;
        this.f32788va = 2.5f;
        this.f32790wa = 1.0f;
        this.f32792xa = 1.0f;
        this.f32794ya = 0.16666667f;
        this.f32717Ea = new RefreshKernelImpl();
        RefreshState refreshState = RefreshState.None;
        this.f32719Fa = refreshState;
        this.f32721Ga = refreshState;
        this.f32723Ha = 0L;
        this.f32725Ia = 0;
        this.f32727Ja = 0;
        this.f32735Na = false;
        this.f32737Oa = false;
        this.f32739Pa = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f32715Da = new Handler(Looper.getMainLooper());
        this.f32710B = new Scroller(context);
        this.f32712C = VelocityTracker.obtain();
        this.f32765k = context.getResources().getDisplayMetrics().heightPixels;
        this.f32714D = new SmartUtil(SmartUtil.f32886a);
        this.f32753e = viewConfiguration.getScaledTouchSlop();
        this.f32793y = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f32795z = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f32778qa = SmartUtil.m8480a(60.0f);
        this.f32774oa = SmartUtil.m8480a(100.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4627R.styleable.SmartRefreshLayout);
        if (!obtainStyledAttributes.hasValue(C4627R.styleable.SmartRefreshLayout_android_clipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!obtainStyledAttributes.hasValue(C4627R.styleable.SmartRefreshLayout_android_clipChildren)) {
            super.setClipChildren(false);
        }
        DefaultRefreshInitializer defaultRefreshInitializer = f32706c;
        if (defaultRefreshInitializer != null) {
            defaultRefreshInitializer.m8504a(context, this);
        }
        this.f32775p = obtainStyledAttributes.getFloat(C4627R.styleable.SmartRefreshLayout_srlDragRate, this.f32775p);
        this.f32786ua = obtainStyledAttributes.getFloat(C4627R.styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.f32786ua);
        this.f32788va = obtainStyledAttributes.getFloat(C4627R.styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.f32788va);
        this.f32790wa = obtainStyledAttributes.getFloat(C4627R.styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.f32790wa);
        this.f32792xa = obtainStyledAttributes.getFloat(C4627R.styleable.SmartRefreshLayout_srlFooterTriggerRate, this.f32792xa);
        this.f32718F = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnableRefresh, this.f32718F);
        this.f32763j = obtainStyledAttributes.getInt(C4627R.styleable.SmartRefreshLayout_srlReboundDuration, this.f32763j);
        this.f32720G = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnableLoadMore, this.f32720G);
        this.f32774oa = obtainStyledAttributes.getDimensionPixelOffset(C4627R.styleable.SmartRefreshLayout_srlHeaderHeight, this.f32774oa);
        this.f32778qa = obtainStyledAttributes.getDimensionPixelOffset(C4627R.styleable.SmartRefreshLayout_srlFooterHeight, this.f32778qa);
        this.f32782sa = obtainStyledAttributes.getDimensionPixelOffset(C4627R.styleable.SmartRefreshLayout_srlHeaderInsetStart, this.f32782sa);
        this.f32784ta = obtainStyledAttributes.getDimensionPixelOffset(C4627R.styleable.SmartRefreshLayout_srlFooterInsetStart, this.f32784ta);
        this.f32747V = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.f32747V);
        this.f32748W = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.f32748W);
        this.f32726J = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.f32726J);
        this.f32728K = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent, this.f32728K);
        this.f32732M = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.f32732M);
        this.f32738P = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.f32738P);
        this.f32734N = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.f32734N);
        this.f32740Q = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.f32740Q);
        this.f32742R = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.f32742R);
        this.f32744S = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.f32744S);
        this.f32745T = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.f32745T);
        this.f32730L = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.f32730L);
        this.f32730L = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, this.f32730L);
        this.f32722H = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.f32722H);
        this.f32724I = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.f32724I);
        this.f32736O = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.f32736O);
        this.f32785u = obtainStyledAttributes.getResourceId(C4627R.styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.f32785u);
        this.f32787v = obtainStyledAttributes.getResourceId(C4627R.styleable.SmartRefreshLayout_srlFixedFooterViewId, this.f32787v);
        this.f32789w = obtainStyledAttributes.getResourceId(C4627R.styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.f32789w);
        this.f32791x = obtainStyledAttributes.getResourceId(C4627R.styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.f32791x);
        this.f32746U = obtainStyledAttributes.getBoolean(C4627R.styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.f32746U);
        this.f32770ma.m39695a(this.f32746U);
        this.f32751ca = this.f32751ca || obtainStyledAttributes.hasValue(C4627R.styleable.SmartRefreshLayout_srlEnableLoadMore);
        this.f32752da = this.f32752da || obtainStyledAttributes.hasValue(C4627R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent);
        this.f32754ea = this.f32754ea || obtainStyledAttributes.hasValue(C4627R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent);
        this.f32776pa = obtainStyledAttributes.hasValue(C4627R.styleable.SmartRefreshLayout_srlHeaderHeight) ? DimensionStatus.f32836g : this.f32776pa;
        this.f32780ra = obtainStyledAttributes.hasValue(C4627R.styleable.SmartRefreshLayout_srlFooterHeight) ? DimensionStatus.f32836g : this.f32780ra;
        int color = obtainStyledAttributes.getColor(C4627R.styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = obtainStyledAttributes.getColor(C4627R.styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.f32716E = new int[]{color2, color};
            } else {
                this.f32716E = new int[]{color2};
            }
        } else if (color != 0) {
            this.f32716E = new int[]{0, color};
        }
        if (this.f32740Q && !this.f32751ca && !this.f32720G) {
            this.f32720G = true;
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public void m8539a(RefreshState refreshState) {
        RefreshState refreshState2 = this.f32719Fa;
        if (refreshState2 != refreshState) {
            this.f32719Fa = refreshState;
            this.f32721Ga = refreshState;
            RefreshComponent refreshComponent = this.f32796za;
            RefreshComponent refreshComponent2 = this.f32709Aa;
            OnMultiListener onMultiListener = this.f32760ha;
            if (refreshComponent != null) {
                refreshComponent.mo8486a(this, refreshState2, refreshState);
            }
            if (refreshComponent2 != null) {
                refreshComponent2.mo8486a(this, refreshState2, refreshState);
            }
            if (onMultiListener != null) {
                onMultiListener.mo8486a(this, refreshState2, refreshState);
            }
            if (refreshState == RefreshState.LoadFinish) {
                this.f32735Na = false;
            }
        } else if (this.f32721Ga != refreshState2) {
            this.f32721Ga = refreshState2;
        }
    }

    /* renamed from: b */
    public void m8535b(float f) {
        RefreshState refreshState;
        float f2 = (!this.f32766ka || this.f32745T || f >= 0.0f || this.f32711Ba.mo8457c()) ? f : 0.0f;
        if (f2 > this.f32765k * 5 && getTag() == null && getTag(C4627R.C4628id.srl_tag) == null) {
            float f3 = this.f32773o;
            int i = this.f32765k;
            if (f3 < i / 6.0f && this.f32771n < i / 16.0f) {
                Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                setTag(C4627R.C4628id.srl_tag, "你这么死拉，臣妾做不到啊！");
            }
        }
        if (this.f32719Fa == RefreshState.TwoLevel && f2 > 0.0f) {
            this.f32717Ea.mo8516a(Math.min((int) f2, getMeasuredHeight()), true);
        } else if (this.f32719Fa == RefreshState.Refreshing && f2 >= 0.0f) {
            int i2 = this.f32774oa;
            if (f2 < i2) {
                this.f32717Ea.mo8516a((int) f2, true);
            } else {
                float f4 = this.f32786ua;
                if (f4 < 10.0f) {
                    f4 *= i2;
                }
                double d = f4 - this.f32774oa;
                int max = Math.max((this.f32765k * 4) / 3, getHeight());
                int i3 = this.f32774oa;
                double d2 = max - i3;
                double max2 = Math.max(0.0f, (f2 - i3) * this.f32775p);
                double d3 = -max2;
                if (d2 == 0.0d) {
                    d2 = 1.0d;
                }
                this.f32717Ea.mo8516a(((int) Math.min(d * (1.0d - Math.pow(100.0d, d3 / d2)), max2)) + this.f32774oa, true);
            }
        } else if (f2 < 0.0f && (this.f32719Fa == RefreshState.Loading || ((this.f32730L && this.f32749aa && this.f32750ba && m8527c(this.f32720G)) || (this.f32738P && !this.f32749aa && m8527c(this.f32720G))))) {
            int i4 = this.f32778qa;
            if (f2 > (-i4)) {
                this.f32717Ea.mo8516a((int) f2, true);
            } else {
                float f5 = this.f32788va;
                if (f5 < 10.0f) {
                    f5 *= i4;
                }
                double d4 = f5 - this.f32778qa;
                int max3 = Math.max((this.f32765k * 4) / 3, getHeight());
                int i5 = this.f32778qa;
                double d5 = max3 - i5;
                double d6 = -Math.min(0.0f, (i5 + f2) * this.f32775p);
                double d7 = -d6;
                if (d5 == 0.0d) {
                    d5 = 1.0d;
                }
                this.f32717Ea.mo8516a(((int) (-Math.min(d4 * (1.0d - Math.pow(100.0d, d7 / d5)), d6))) - this.f32778qa, true);
            }
        } else if (f2 >= 0.0f) {
            float f6 = this.f32786ua;
            double d8 = f6 < 10.0f ? this.f32774oa * f6 : f6;
            double max4 = Math.max(this.f32765k / 2, getHeight());
            double max5 = Math.max(0.0f, this.f32775p * f2);
            double d9 = -max5;
            if (max4 == 0.0d) {
                max4 = 1.0d;
            }
            this.f32717Ea.mo8516a((int) Math.min(d8 * (1.0d - Math.pow(100.0d, d9 / max4)), max5), true);
        } else {
            float f7 = this.f32788va;
            double d10 = f7 < 10.0f ? this.f32778qa * f7 : f7;
            double max6 = Math.max(this.f32765k / 2, getHeight());
            double d11 = -Math.min(0.0f, this.f32775p * f2);
            double d12 = -d11;
            if (max6 == 0.0d) {
                max6 = 1.0d;
            }
            this.f32717Ea.mo8516a((int) (-Math.min(d10 * (1.0d - Math.pow(100.0d, d12 / max6)), d11)), true);
        }
        if (this.f32738P && !this.f32749aa && m8527c(this.f32720G) && f2 < 0.0f && (refreshState = this.f32719Fa) != RefreshState.Refreshing && refreshState != RefreshState.Loading && refreshState != RefreshState.LoadFinish) {
            if (this.f32748W) {
                this.f32741Qa = null;
                this.f32717Ea.mo8517a(-this.f32778qa);
            }
            setStateDirectLoading(false);
            this.f32715Da.postDelayed(new Runnable() { // from class: com.scwang.smart.refresh.layout.SmartRefreshLayout.5
                @Override // java.lang.Runnable
                public void run() {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    OnLoadMoreListener onLoadMoreListener = smartRefreshLayout.f32758ga;
                    if (onLoadMoreListener != null) {
                        onLoadMoreListener.mo8483b(smartRefreshLayout);
                    } else if (smartRefreshLayout.f32760ha == null) {
                        smartRefreshLayout.m8549a(GSYVideoView.CHANGE_DELAY_TIME);
                    }
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    OnMultiListener onMultiListener = smartRefreshLayout2.f32760ha;
                    if (onMultiListener != null) {
                        onMultiListener.mo8483b(smartRefreshLayout2);
                    }
                }
            }, this.f32763j);
        }
    }

    /* renamed from: c */
    public boolean m8530c(float f) {
        if (f == 0.0f) {
            f = this.f32708A;
        }
        if (Build.VERSION.SDK_INT > 27 && this.f32711Ba != null) {
            getScaleY();
            View view = this.f32711Ba.getView();
            if (getScaleY() == -1.0f && view.getScaleY() == -1.0f) {
                f = -f;
            }
        }
        if (Math.abs(f) > this.f32793y) {
            int i = this.f32755f;
            if (i * f < 0.0f) {
                RefreshState refreshState = this.f32719Fa;
                if (refreshState == RefreshState.Refreshing || refreshState == RefreshState.Loading || (i < 0 && this.f32749aa)) {
                    this.f32741Qa = new FlingRunnable(f).m8519a();
                    return true;
                } else if (this.f32719Fa.f32869y) {
                    return true;
                }
            }
            if ((f < 0.0f && ((this.f32734N && (this.f32720G || this.f32736O)) || ((this.f32719Fa == RefreshState.Loading && this.f32755f >= 0) || (this.f32738P && m8527c(this.f32720G))))) || (f > 0.0f && ((this.f32734N && this.f32718F) || this.f32736O || (this.f32719Fa == RefreshState.Refreshing && this.f32755f <= 0)))) {
                this.f32737Oa = false;
                this.f32710B.fling(0, 0, 0, (int) (-f), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.f32710B.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    /* renamed from: d */
    public RefreshLayout m8524d(boolean z) {
        this.f32718F = z;
        return this;
    }

    /* renamed from: e */
    public void m8523e() {
        RefreshState refreshState = this.f32719Fa;
        if (refreshState == RefreshState.TwoLevel) {
            if (this.f32708A > -1000 && this.f32755f > getHeight() / 2) {
                ValueAnimator a = this.f32717Ea.mo8517a(getHeight());
                if (a != null) {
                    a.setDuration(this.f32761i);
                }
            } else if (this.f32779r) {
                this.f32717Ea.mo8518a();
            }
        } else if (refreshState == RefreshState.Loading || (this.f32730L && this.f32749aa && this.f32750ba && this.f32755f < 0 && m8527c(this.f32720G))) {
            int i = this.f32755f;
            int i2 = this.f32778qa;
            if (i < (-i2)) {
                this.f32717Ea.mo8517a(-i2);
            } else if (i > 0) {
                this.f32717Ea.mo8517a(0);
            }
        } else {
            RefreshState refreshState2 = this.f32719Fa;
            if (refreshState2 == RefreshState.Refreshing) {
                int i3 = this.f32755f;
                int i4 = this.f32774oa;
                if (i3 > i4) {
                    this.f32717Ea.mo8517a(i4);
                } else if (i3 < 0) {
                    this.f32717Ea.mo8517a(0);
                }
            } else if (refreshState2 == RefreshState.PullDownToRefresh) {
                this.f32717Ea.mo8513a(RefreshState.PullDownCanceled);
            } else if (refreshState2 == RefreshState.PullUpToLoad) {
                this.f32717Ea.mo8513a(RefreshState.PullUpCanceled);
            } else if (refreshState2 == RefreshState.ReleaseToRefresh) {
                this.f32717Ea.mo8513a(RefreshState.Refreshing);
            } else if (refreshState2 == RefreshState.ReleaseToLoad) {
                this.f32717Ea.mo8513a(RefreshState.Loading);
            } else if (refreshState2 == RefreshState.ReleaseToTwoLevel) {
                this.f32717Ea.mo8513a(RefreshState.TwoLevelReleased);
            } else if (refreshState2 == RefreshState.RefreshReleased) {
                if (this.f32743Ra == null) {
                    this.f32717Ea.mo8517a(this.f32774oa);
                }
            } else if (refreshState2 == RefreshState.LoadReleased) {
                if (this.f32743Ra == null) {
                    this.f32717Ea.mo8517a(-this.f32778qa);
                }
            } else if (refreshState2 != RefreshState.LoadFinish && this.f32755f != 0) {
                this.f32717Ea.mo8517a(0);
            }
        }
    }

    /* renamed from: d */
    public RefreshLayout m8526d() {
        return m8546a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f32723Ha))), 300) << 16, true, Boolean.TRUE);
    }

    /* loaded from: classes2.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f32828a;

        /* renamed from: b */
        public SpinnerStyle f32829b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f32828a = 0;
            this.f32829b = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4627R.styleable.SmartRefreshLayout_Layout);
            this.f32828a = obtainStyledAttributes.getColor(C4627R.styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.f32828a);
            if (obtainStyledAttributes.hasValue(C4627R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle)) {
                this.f32829b = SpinnerStyle.f32875f[obtainStyledAttributes.getInt(C4627R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, SpinnerStyle.f32870a.f32876g)];
            }
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f32828a = 0;
            this.f32829b = null;
        }
    }

    /* renamed from: a */
    public boolean m8537a(boolean z, @Nullable RefreshComponent refreshComponent) {
        return z || this.f32740Q || refreshComponent == null || refreshComponent.getSpinnerStyle() == SpinnerStyle.f32872c;
    }

    /* renamed from: a */
    public ValueAnimator m8547a(int i, int i2, Interpolator interpolator, int i3) {
        if (this.f32755f == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.f32743Ra;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.f32743Ra.cancel();
            this.f32743Ra = null;
        }
        this.f32741Qa = null;
        this.f32743Ra = ValueAnimator.ofInt(this.f32755f, i);
        this.f32743Ra.setDuration(i3);
        this.f32743Ra.setInterpolator(interpolator);
        this.f32743Ra.addListener(new AnimatorListenerAdapter() { // from class: com.scwang.smart.refresh.layout.SmartRefreshLayout.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                RefreshState refreshState;
                RefreshState refreshState2;
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f32743Ra = null;
                    if (smartRefreshLayout.f32755f != 0 || (refreshState = smartRefreshLayout.f32719Fa) == (refreshState2 = RefreshState.None) || refreshState.f32867w || refreshState.f32866v) {
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        RefreshState refreshState3 = smartRefreshLayout2.f32719Fa;
                        if (refreshState3 != smartRefreshLayout2.f32721Ga) {
                            smartRefreshLayout2.setViceState(refreshState3);
                            return;
                        }
                        return;
                    }
                    smartRefreshLayout.m8539a(refreshState2);
                }
            }
        });
        this.f32743Ra.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smart.refresh.layout.SmartRefreshLayout.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                SmartRefreshLayout.this.f32717Ea.mo8516a(((Integer) valueAnimator2.getAnimatedValue()).intValue(), false);
            }
        });
        this.f32743Ra.setStartDelay(i2);
        this.f32743Ra.start();
        return this.f32743Ra;
    }

    /* renamed from: c */
    public boolean m8529c(int i) {
        if (i == 0) {
            if (this.f32743Ra != null) {
                RefreshState refreshState = this.f32719Fa;
                if (refreshState.f32868x || refreshState == RefreshState.TwoLevelReleased || refreshState == RefreshState.RefreshReleased || refreshState == RefreshState.LoadReleased) {
                    return true;
                }
                if (refreshState == RefreshState.PullDownCanceled) {
                    this.f32717Ea.mo8513a(RefreshState.PullDownToRefresh);
                } else if (refreshState == RefreshState.PullUpCanceled) {
                    this.f32717Ea.mo8513a(RefreshState.PullUpToLoad);
                }
                this.f32743Ra.setDuration(0L);
                this.f32743Ra.cancel();
                this.f32743Ra = null;
            }
            this.f32741Qa = null;
        }
        return this.f32743Ra != null;
    }

    /* renamed from: c */
    public boolean m8527c(boolean z) {
        return z && !this.f32740Q;
    }

    /* renamed from: c */
    public RefreshLayout m8531c() {
        return m8532b(true);
    }

    /* renamed from: a */
    public void m8550a(float f) {
        RefreshState refreshState;
        if (this.f32743Ra != null) {
            return;
        }
        if (f > 0.0f && ((refreshState = this.f32719Fa) == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel)) {
            this.f32741Qa = new BounceRunnable(f, this.f32774oa);
        } else if (f < 0.0f && (this.f32719Fa == RefreshState.Loading || ((this.f32730L && this.f32749aa && this.f32750ba && m8527c(this.f32720G)) || (this.f32738P && !this.f32749aa && m8527c(this.f32720G) && this.f32719Fa != RefreshState.Refreshing)))) {
            this.f32741Qa = new BounceRunnable(f, -this.f32778qa);
        } else if (this.f32755f == 0 && this.f32734N) {
            this.f32741Qa = new BounceRunnable(f, 0);
        }
    }

    /* renamed from: e */
    public RefreshLayout m8521e(boolean z) {
        if (this.f32719Fa == RefreshState.Refreshing && z) {
            m8526d();
        } else if (this.f32719Fa == RefreshState.Loading && z) {
            m8536b();
        } else if (this.f32749aa != z) {
            this.f32749aa = z;
            RefreshComponent refreshComponent = this.f32709Aa;
            if (refreshComponent instanceof RefreshFooter) {
                if (((RefreshFooter) refreshComponent).mo8496a(z)) {
                    this.f32750ba = true;
                    if (this.f32749aa && this.f32730L && this.f32755f > 0 && this.f32709Aa.getSpinnerStyle() == SpinnerStyle.f32870a && m8527c(this.f32720G) && m8537a(this.f32718F, this.f32796za)) {
                        this.f32709Aa.getView().setTranslationY(this.f32755f);
                    }
                } else {
                    this.f32750ba = false;
                    new RuntimeException("Footer:" + this.f32709Aa + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    /* loaded from: classes2.dex */
    public class RefreshKernelImpl implements RefreshKernel {

        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$RefreshKernelImpl$1 */
        /* loaded from: classes2.dex */
        public class C46261 extends AnimatorListenerAdapter {
            public final /* synthetic */ RefreshKernelImpl this$1;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout.this.f32717Ea.mo8513a(RefreshState.TwoLevel);
                }
            }
        }

        public RefreshKernelImpl() {
        }

        @Override // com.scwang.smart.refresh.layout.api.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo8513a(@NonNull RefreshState refreshState) {
            switch (C461110.f32798a[refreshState.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    RefreshState refreshState2 = smartRefreshLayout.f32719Fa;
                    RefreshState refreshState3 = RefreshState.None;
                    if (refreshState2 != refreshState3 && smartRefreshLayout.f32755f == 0) {
                        smartRefreshLayout.m8539a(refreshState3);
                        return null;
                    } else if (SmartRefreshLayout.this.f32755f == 0) {
                        return null;
                    } else {
                        mo8517a(0);
                        return null;
                    }
                case 2:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.f32719Fa.f32867w || !smartRefreshLayout2.m8527c(smartRefreshLayout2.f32718F)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.m8539a(RefreshState.PullDownToRefresh);
                    return null;
                case 3:
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.m8527c(smartRefreshLayout3.f32720G)) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        RefreshState refreshState4 = smartRefreshLayout4.f32719Fa;
                        if (!refreshState4.f32867w && !refreshState4.f32868x && (!smartRefreshLayout4.f32749aa || !smartRefreshLayout4.f32730L || !smartRefreshLayout4.f32750ba)) {
                            SmartRefreshLayout.this.m8539a(RefreshState.PullUpToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpToLoad);
                    return null;
                case 4:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (smartRefreshLayout5.f32719Fa.f32867w || !smartRefreshLayout5.m8527c(smartRefreshLayout5.f32718F)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownCanceled);
                        return null;
                    }
                    SmartRefreshLayout.this.m8539a(RefreshState.PullDownCanceled);
                    mo8513a(RefreshState.None);
                    return null;
                case 5:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.m8527c(smartRefreshLayout6.f32720G)) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout7.f32719Fa.f32867w && (!smartRefreshLayout7.f32749aa || !smartRefreshLayout7.f32730L || !smartRefreshLayout7.f32750ba)) {
                            SmartRefreshLayout.this.m8539a(RefreshState.PullUpCanceled);
                            mo8513a(RefreshState.None);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpCanceled);
                    return null;
                case 6:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.f32719Fa.f32867w || !smartRefreshLayout8.m8527c(smartRefreshLayout8.f32718F)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.m8539a(RefreshState.ReleaseToRefresh);
                    return null;
                case 7:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.m8527c(smartRefreshLayout9.f32720G)) {
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        RefreshState refreshState5 = smartRefreshLayout10.f32719Fa;
                        if (!refreshState5.f32867w && !refreshState5.f32868x && (!smartRefreshLayout10.f32749aa || !smartRefreshLayout10.f32730L || !smartRefreshLayout10.f32750ba)) {
                            SmartRefreshLayout.this.m8539a(RefreshState.ReleaseToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToLoad);
                    return null;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (smartRefreshLayout11.f32719Fa.f32867w || !smartRefreshLayout11.m8527c(smartRefreshLayout11.f32718F)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToTwoLevel);
                        return null;
                    }
                    SmartRefreshLayout.this.m8539a(RefreshState.ReleaseToTwoLevel);
                    return null;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (smartRefreshLayout12.f32719Fa.f32867w || !smartRefreshLayout12.m8527c(smartRefreshLayout12.f32718F)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.m8539a(RefreshState.RefreshReleased);
                    return null;
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (smartRefreshLayout13.f32719Fa.f32867w || !smartRefreshLayout13.m8527c(smartRefreshLayout13.f32720G)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.LoadReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.m8539a(RefreshState.LoadReleased);
                    return null;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    return null;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    return null;
                default:
                    SmartRefreshLayout.this.m8539a(refreshState);
                    return null;
            }
        }

        @Override // com.scwang.smart.refresh.layout.api.RefreshKernel
        @NonNull
        /* renamed from: b */
        public RefreshLayout mo8512b() {
            return SmartRefreshLayout.this;
        }

        @Override // com.scwang.smart.refresh.layout.api.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo8518a() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f32719Fa == RefreshState.TwoLevel) {
                smartRefreshLayout.f32717Ea.mo8513a(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.f32755f == 0) {
                    mo8516a(0, false);
                    SmartRefreshLayout.this.m8539a(RefreshState.None);
                } else {
                    mo8517a(0).setDuration(SmartRefreshLayout.this.f32761i);
                }
            }
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x00ce  */
        @Override // com.scwang.smart.refresh.layout.api.RefreshKernel
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.scwang.smart.refresh.layout.api.RefreshKernel mo8516a(int r19, boolean r20) {
            /*
                Method dump skipped, instructions count: 957
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.RefreshKernelImpl.mo8516a(int, boolean):com.scwang.smart.refresh.layout.api.RefreshKernel");
        }

        @Override // com.scwang.smart.refresh.layout.api.RefreshKernel
        /* renamed from: a */
        public ValueAnimator mo8517a(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.m8547a(i, 0, smartRefreshLayout.f32714D, smartRefreshLayout.f32763j);
        }

        @Override // com.scwang.smart.refresh.layout.api.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo8515a(@NonNull RefreshComponent refreshComponent, int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f32713Ca == null && i != 0) {
                smartRefreshLayout.f32713Ca = new Paint();
            }
            if (refreshComponent.equals(SmartRefreshLayout.this.f32796za)) {
                SmartRefreshLayout.this.f32725Ia = i;
            } else if (refreshComponent.equals(SmartRefreshLayout.this.f32709Aa)) {
                SmartRefreshLayout.this.f32727Ja = i;
            }
            return this;
        }

        @Override // com.scwang.smart.refresh.layout.api.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo8514a(@NonNull RefreshComponent refreshComponent, boolean z) {
            if (refreshComponent.equals(SmartRefreshLayout.this.f32796za)) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.f32752da) {
                    smartRefreshLayout.f32752da = true;
                    smartRefreshLayout.f32726J = z;
                }
            } else if (refreshComponent.equals(SmartRefreshLayout.this.f32709Aa)) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                if (!smartRefreshLayout2.f32754ea) {
                    smartRefreshLayout2.f32754ea = true;
                    smartRefreshLayout2.f32728K = z;
                }
            }
            return this;
        }
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshLayout
    /* renamed from: a */
    public RefreshLayout mo8511a(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    /* renamed from: a */
    public RefreshLayout m8541a(@NonNull RefreshHeader refreshHeader) {
        return m8540a(refreshHeader, 0, 0);
    }

    /* renamed from: a */
    public RefreshLayout m8540a(@NonNull RefreshHeader refreshHeader, int i, int i2) {
        RefreshComponent refreshComponent;
        RefreshComponent refreshComponent2 = this.f32796za;
        if (refreshComponent2 != null) {
            super.removeView(refreshComponent2.getView());
        }
        this.f32796za = refreshHeader;
        this.f32725Ia = 0;
        this.f32729Ka = false;
        this.f32776pa = DimensionStatus.f32830a;
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -2;
        }
        LayoutParams layoutParams = new LayoutParams(i, i2);
        ViewGroup.LayoutParams layoutParams2 = refreshHeader.getView().getLayoutParams();
        if (layoutParams2 instanceof LayoutParams) {
            layoutParams = (LayoutParams) layoutParams2;
        }
        if (this.f32796za.getSpinnerStyle().f32877h) {
            super.addView(this.f32796za.getView(), getChildCount(), layoutParams);
        } else {
            super.addView(this.f32796za.getView(), 0, layoutParams);
        }
        int[] iArr = this.f32716E;
        if (!(iArr == null || (refreshComponent = this.f32796za) == null)) {
            refreshComponent.setPrimaryColors(iArr);
        }
        return this;
    }

    /* renamed from: b */
    public RefreshLayout m8534b(int i) {
        return m8546a(i, true, Boolean.FALSE);
    }

    /* renamed from: b */
    public RefreshLayout m8532b(boolean z) {
        if (z) {
            return m8546a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f32723Ha))), 300) << 16, true, Boolean.FALSE);
        }
        return m8546a(0, false, (Boolean) null);
    }

    /* renamed from: b */
    public RefreshLayout m8536b() {
        return m8545a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f32723Ha))), 300) << 16, true, true);
    }

    /* renamed from: a */
    public RefreshLayout m8543a(@NonNull RefreshFooter refreshFooter) {
        return m8542a(refreshFooter, 0, 0);
    }

    /* renamed from: a */
    public RefreshLayout m8542a(@NonNull RefreshFooter refreshFooter, int i, int i2) {
        RefreshComponent refreshComponent;
        RefreshComponent refreshComponent2 = this.f32709Aa;
        if (refreshComponent2 != null) {
            super.removeView(refreshComponent2.getView());
        }
        this.f32709Aa = refreshFooter;
        this.f32735Na = false;
        this.f32727Ja = 0;
        this.f32750ba = false;
        this.f32731La = false;
        this.f32780ra = DimensionStatus.f32830a;
        this.f32720G = !this.f32751ca || this.f32720G;
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -2;
        }
        LayoutParams layoutParams = new LayoutParams(i, i2);
        ViewGroup.LayoutParams layoutParams2 = refreshFooter.getView().getLayoutParams();
        if (layoutParams2 instanceof LayoutParams) {
            layoutParams = (LayoutParams) layoutParams2;
        }
        if (this.f32709Aa.getSpinnerStyle().f32877h) {
            super.addView(this.f32709Aa.getView(), getChildCount(), layoutParams);
        } else {
            super.addView(this.f32709Aa.getView(), 0, layoutParams);
        }
        int[] iArr = this.f32716E;
        if (!(iArr == null || (refreshComponent = this.f32709Aa) == null)) {
            refreshComponent.setPrimaryColors(iArr);
        }
        return this;
    }

    /* renamed from: a */
    public RefreshLayout m8538a(OnRefreshListener onRefreshListener) {
        this.f32756fa = onRefreshListener;
        return this;
    }

    /* renamed from: a */
    public RefreshLayout m8546a(int i, final boolean z, final Boolean bool) {
        final int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        Runnable runnable = new Runnable() { // from class: com.scwang.smart.refresh.layout.SmartRefreshLayout.6

            /* renamed from: a */
            public int f32800a = 0;

            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
                if (this.f32800a == 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    if (smartRefreshLayout.f32719Fa == RefreshState.None && smartRefreshLayout.f32721Ga == RefreshState.Refreshing) {
                        smartRefreshLayout.f32721Ga = RefreshState.None;
                    } else {
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.f32743Ra != null) {
                            RefreshState refreshState = smartRefreshLayout2.f32719Fa;
                            if (refreshState.f32863s && (refreshState.f32866v || refreshState == RefreshState.RefreshReleased)) {
                                SmartRefreshLayout.this.f32743Ra.setDuration(0L);
                                SmartRefreshLayout.this.f32743Ra.cancel();
                                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                                smartRefreshLayout3.f32743Ra = null;
                                if (smartRefreshLayout3.f32717Ea.mo8517a(0) == null) {
                                    SmartRefreshLayout.this.m8539a(RefreshState.None);
                                } else {
                                    SmartRefreshLayout.this.m8539a(RefreshState.PullDownCanceled);
                                }
                            }
                        }
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        if (!(smartRefreshLayout4.f32719Fa != RefreshState.Refreshing || smartRefreshLayout4.f32796za == null || smartRefreshLayout4.f32711Ba == null)) {
                            this.f32800a++;
                            smartRefreshLayout4.f32715Da.postDelayed(this, i2);
                            SmartRefreshLayout.this.m8539a(RefreshState.RefreshFinish);
                            if (bool == Boolean.FALSE) {
                                SmartRefreshLayout.this.m8521e(false);
                            }
                        }
                    }
                    if (bool == Boolean.TRUE) {
                        SmartRefreshLayout.this.m8521e(true);
                        return;
                    }
                    return;
                }
                SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                int a = smartRefreshLayout5.f32796za.mo8497a(smartRefreshLayout5, z);
                SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                OnMultiListener onMultiListener = smartRefreshLayout6.f32760ha;
                if (onMultiListener != null) {
                    RefreshComponent refreshComponent = smartRefreshLayout6.f32796za;
                    if (refreshComponent instanceof RefreshHeader) {
                        onMultiListener.mo8489a((RefreshHeader) refreshComponent, z);
                    }
                }
                if (a < Integer.MAX_VALUE) {
                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                    if (smartRefreshLayout7.f32779r || smartRefreshLayout7.f32766ka) {
                        long currentTimeMillis = System.currentTimeMillis();
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        if (smartRefreshLayout8.f32779r) {
                            float f = smartRefreshLayout8.f32773o;
                            smartRefreshLayout8.f32769m = f;
                            smartRefreshLayout8.f32759h = 0;
                            smartRefreshLayout8.f32779r = false;
                            SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout8.f32771n, (f + smartRefreshLayout8.f32755f) - (smartRefreshLayout8.f32753e * 2), 0));
                            SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                            SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout9.f32771n, smartRefreshLayout9.f32773o + smartRefreshLayout9.f32755f, 0));
                        }
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        if (smartRefreshLayout10.f32766ka) {
                            smartRefreshLayout10.f32764ja = 0;
                            SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout10.f32771n, smartRefreshLayout10.f32773o, 0));
                            SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                            smartRefreshLayout11.f32766ka = false;
                            smartRefreshLayout11.f32759h = 0;
                        }
                    }
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    int i4 = smartRefreshLayout12.f32755f;
                    if (i4 > 0) {
                        ValueAnimator a2 = smartRefreshLayout12.m8547a(0, a, smartRefreshLayout12.f32714D, smartRefreshLayout12.f32763j);
                        SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                        if (smartRefreshLayout13.f32744S) {
                            animatorUpdateListener = smartRefreshLayout13.f32711Ba.mo8468a(smartRefreshLayout13.f32755f);
                        }
                        if (a2 != null && animatorUpdateListener != null) {
                            a2.addUpdateListener(animatorUpdateListener);
                        }
                    } else if (i4 < 0) {
                        smartRefreshLayout12.m8547a(0, a, smartRefreshLayout12.f32714D, smartRefreshLayout12.f32763j);
                    } else {
                        smartRefreshLayout12.f32717Ea.mo8516a(0, false);
                        SmartRefreshLayout.this.f32717Ea.mo8513a(RefreshState.None);
                    }
                }
            }
        };
        if (i3 > 0) {
            this.f32715Da.postDelayed(runnable, i3);
        } else {
            runnable.run();
        }
        return this;
    }

    /* renamed from: a */
    public RefreshLayout m8549a(int i) {
        return m8545a(i, true, false);
    }

    /* renamed from: a */
    public RefreshLayout m8545a(int i, boolean z, boolean z2) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        RunnableC46177 r1 = new RunnableC46177(i2, z2, z);
        if (i3 > 0) {
            this.f32715Da.postDelayed(r1, i3);
        } else {
            r1.run();
        }
        return this;
    }

    /* renamed from: a */
    public boolean m8551a() {
        return m8548a(this.f32733Ma ? 0 : TbsListener.ErrorCode.INFO_CODE_BASE, this.f32763j, (this.f32786ua + this.f32790wa) / 2.0f, true);
    }

    /* renamed from: a */
    public boolean m8548a(int i, final int i2, final float f, final boolean z) {
        if (this.f32719Fa != RefreshState.None || !m8527c(this.f32718F)) {
            return false;
        }
        Runnable runnable = new Runnable() { // from class: com.scwang.smart.refresh.layout.SmartRefreshLayout.8
            @Override // java.lang.Runnable
            public void run() {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.f32721Ga == RefreshState.Refreshing) {
                    ValueAnimator valueAnimator = smartRefreshLayout.f32743Ra;
                    if (valueAnimator != null) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.f32743Ra.cancel();
                        SmartRefreshLayout.this.f32743Ra = null;
                    }
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    smartRefreshLayout2.f32771n = smartRefreshLayout2.getMeasuredWidth() / 2.0f;
                    SmartRefreshLayout.this.f32717Ea.mo8513a(RefreshState.PullDownToRefresh);
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    int i3 = smartRefreshLayout3.f32774oa;
                    float f2 = i3 == 0 ? smartRefreshLayout3.f32790wa : i3;
                    float f3 = f;
                    if (f3 < 10.0f) {
                        f3 *= f2;
                    }
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    smartRefreshLayout4.f32743Ra = ValueAnimator.ofInt(smartRefreshLayout4.f32755f, (int) f3);
                    SmartRefreshLayout.this.f32743Ra.setDuration(i2);
                    SmartRefreshLayout.this.f32743Ra.setInterpolator(new SmartUtil(SmartUtil.f32886a));
                    SmartRefreshLayout.this.f32743Ra.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smart.refresh.layout.SmartRefreshLayout.8.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                            if (smartRefreshLayout5.f32743Ra != null && smartRefreshLayout5.f32796za != null) {
                                smartRefreshLayout5.f32717Ea.mo8516a(((Integer) valueAnimator2.getAnimatedValue()).intValue(), true);
                            }
                        }
                    });
                    SmartRefreshLayout.this.f32743Ra.addListener(new AnimatorListenerAdapter() { // from class: com.scwang.smart.refresh.layout.SmartRefreshLayout.8.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            if (animator == null || animator.getDuration() != 0) {
                                SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                                smartRefreshLayout5.f32743Ra = null;
                                if (smartRefreshLayout5.f32796za != null) {
                                    RefreshState refreshState = smartRefreshLayout5.f32719Fa;
                                    RefreshState refreshState2 = RefreshState.ReleaseToRefresh;
                                    if (refreshState != refreshState2) {
                                        smartRefreshLayout5.f32717Ea.mo8513a(refreshState2);
                                    }
                                    RunnableC46208 r5 = RunnableC46208.this;
                                    SmartRefreshLayout.this.setStateRefreshing(!z);
                                    return;
                                }
                                smartRefreshLayout5.f32717Ea.mo8513a(RefreshState.None);
                            }
                        }
                    });
                    SmartRefreshLayout.this.f32743Ra.start();
                }
            }
        };
        setViceState(RefreshState.Refreshing);
        if (i > 0) {
            this.f32715Da.postDelayed(runnable, i);
            return true;
        }
        runnable.run();
        return true;
    }
}
