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
import android.support.p025v4.view.NestedScrollingChildHelper;
import android.support.p025v4.view.NestedScrollingParent;
import android.support.p025v4.view.NestedScrollingParentHelper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import android.widget.TextView;
import com.p416ut.device.AidConstants;
import com.scwang.smartrefresh.layout.C3788a;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
import com.scwang.smartrefresh.layout.header.BezierRadarHeader;
import com.scwang.smartrefresh.layout.p392a.DefaultRefreshFooterCreator;
import com.scwang.smartrefresh.layout.p392a.DefaultRefreshHeaderCreator;
import com.scwang.smartrefresh.layout.p392a.DefaultRefreshInitializer;
import com.scwang.smartrefresh.layout.p392a.RefreshContent;
import com.scwang.smartrefresh.layout.p392a.RefreshFooter;
import com.scwang.smartrefresh.layout.p392a.RefreshHeader;
import com.scwang.smartrefresh.layout.p392a.RefreshInternal;
import com.scwang.smartrefresh.layout.p392a.RefreshKernel;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p392a.ScrollBoundaryDecider;
import com.scwang.smartrefresh.layout.p393b.DimensionStatus;
import com.scwang.smartrefresh.layout.p393b.RefreshState;
import com.scwang.smartrefresh.layout.p393b.SpinnerStyle;
import com.scwang.smartrefresh.layout.p394c.RefreshContentWrapper;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnMultiPurposeListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.scwang.smartrefresh.layout.p397f.DelayedRunnable;
import com.scwang.smartrefresh.layout.p397f.DensityUtil;
import com.scwang.smartrefresh.layout.p397f.ScrollBoundaryUtil;
import com.scwang.smartrefresh.layout.p397f.SmartUtil;
import com.scwang.smartrefresh.layout.p397f.ViscousFluidInterpolator;
import com.tencent.imsdk.TIMGroupMemberRoleType;
import com.zhihu.matisse.filter.Filter;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public class SmartRefreshLayout extends ViewGroup implements NestedScrollingParent, RefreshLayout {

    /* renamed from: aH */
    protected static DefaultRefreshFooterCreator f17557aH = new DefaultRefreshFooterCreator() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.1
        @Override // com.scwang.smartrefresh.layout.p392a.DefaultRefreshFooterCreator
        /* renamed from: a */
        public RefreshFooter mo6539a(Context context, RefreshLayout iVar) {
            return new BallPulseFooter(context);
        }
    };

    /* renamed from: aI */
    protected static DefaultRefreshHeaderCreator f17558aI = new DefaultRefreshHeaderCreator() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.4
        @Override // com.scwang.smartrefresh.layout.p392a.DefaultRefreshHeaderCreator
        /* renamed from: a */
        public RefreshHeader mo6538a(Context context, RefreshLayout iVar) {
            return new BezierRadarHeader(context);
        }
    };

    /* renamed from: aJ */
    protected static DefaultRefreshInitializer f17559aJ;

    /* renamed from: A */
    protected boolean f17560A;

    /* renamed from: B */
    protected boolean f17561B;

    /* renamed from: C */
    protected boolean f17562C;

    /* renamed from: D */
    protected boolean f17563D;

    /* renamed from: E */
    protected boolean f17564E;

    /* renamed from: F */
    protected boolean f17565F;

    /* renamed from: G */
    protected boolean f17566G;

    /* renamed from: H */
    protected boolean f17567H;

    /* renamed from: I */
    protected boolean f17568I;

    /* renamed from: J */
    protected boolean f17569J;

    /* renamed from: K */
    protected boolean f17570K;

    /* renamed from: L */
    protected boolean f17571L;

    /* renamed from: M */
    protected boolean f17572M;

    /* renamed from: N */
    protected boolean f17573N;

    /* renamed from: O */
    protected boolean f17574O;

    /* renamed from: P */
    protected boolean f17575P;

    /* renamed from: Q */
    protected boolean f17576Q;

    /* renamed from: R */
    protected boolean f17577R;

    /* renamed from: S */
    protected boolean f17578S;

    /* renamed from: T */
    protected boolean f17579T;

    /* renamed from: U */
    protected boolean f17580U;

    /* renamed from: V */
    protected boolean f17581V;

    /* renamed from: W */
    protected OnRefreshListener f17582W;

    /* renamed from: a */
    protected int f17583a;

    /* renamed from: aA */
    protected RefreshState f17584aA;

    /* renamed from: aB */
    protected long f17585aB;

    /* renamed from: aC */
    protected int f17586aC;

    /* renamed from: aD */
    protected int f17587aD;

    /* renamed from: aE */
    protected boolean f17588aE;

    /* renamed from: aF */
    protected boolean f17589aF;

    /* renamed from: aG */
    protected boolean f17590aG;

    /* renamed from: aK */
    protected boolean f17591aK;

    /* renamed from: aL */
    protected MotionEvent f17592aL;

    /* renamed from: aM */
    protected Runnable f17593aM;

    /* renamed from: aN */
    protected ValueAnimator f17594aN;

    /* renamed from: aa */
    protected OnLoadMoreListener f17595aa;

    /* renamed from: ab */
    protected OnMultiPurposeListener f17596ab;

    /* renamed from: ac */
    protected ScrollBoundaryDecider f17597ac;

    /* renamed from: ad */
    protected int f17598ad;

    /* renamed from: ae */
    protected boolean f17599ae;

    /* renamed from: af */
    protected int[] f17600af;

    /* renamed from: ag */
    protected NestedScrollingChildHelper f17601ag;

    /* renamed from: ah */
    protected NestedScrollingParentHelper f17602ah;

    /* renamed from: ai */
    protected int f17603ai;

    /* renamed from: aj */
    protected DimensionStatus f17604aj;

    /* renamed from: ak */
    protected int f17605ak;

    /* renamed from: al */
    protected DimensionStatus f17606al;

    /* renamed from: am */
    protected int f17607am;

    /* renamed from: an */
    protected int f17608an;

    /* renamed from: ao */
    protected float f17609ao;

    /* renamed from: ap */
    protected float f17610ap;

    /* renamed from: aq */
    protected float f17611aq;

    /* renamed from: ar */
    protected float f17612ar;

    /* renamed from: as */
    protected RefreshInternal f17613as;

    /* renamed from: at */
    protected RefreshInternal f17614at;

    /* renamed from: au */
    protected RefreshContent f17615au;

    /* renamed from: av */
    protected Paint f17616av;

    /* renamed from: aw */
    protected Handler f17617aw;

    /* renamed from: ax */
    protected RefreshKernel f17618ax;

    /* renamed from: ay */
    protected List<DelayedRunnable> f17619ay;

    /* renamed from: az */
    protected RefreshState f17620az;

    /* renamed from: b */
    protected int f17621b;

    /* renamed from: c */
    protected int f17622c;

    /* renamed from: d */
    protected int f17623d;

    /* renamed from: e */
    protected int f17624e;

    /* renamed from: f */
    protected int f17625f;

    /* renamed from: g */
    protected int f17626g;

    /* renamed from: h */
    protected float f17627h;

    /* renamed from: i */
    protected float f17628i;

    /* renamed from: j */
    protected float f17629j;

    /* renamed from: k */
    protected float f17630k;

    /* renamed from: l */
    protected float f17631l;

    /* renamed from: m */
    protected char f17632m;

    /* renamed from: n */
    protected boolean f17633n;

    /* renamed from: o */
    protected boolean f17634o;

    /* renamed from: p */
    protected int f17635p;

    /* renamed from: q */
    protected int f17636q;

    /* renamed from: r */
    protected int f17637r;

    /* renamed from: s */
    protected int f17638s;

    /* renamed from: t */
    protected int f17639t;

    /* renamed from: u */
    protected int f17640u;

    /* renamed from: v */
    protected int f17641v;

    /* renamed from: w */
    protected Scroller f17642w;

    /* renamed from: x */
    protected VelocityTracker f17643x;

    /* renamed from: y */
    protected Interpolator f17644y;

    /* renamed from: z */
    protected int[] f17645z;

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshLayout
    public SmartRefreshLayout getLayout() {
        return this;
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f17624e = 250;
        this.f17625f = 250;
        this.f17631l = 0.5f;
        this.f17632m = 'n';
        this.f17635p = -1;
        this.f17636q = -1;
        this.f17637r = -1;
        this.f17638s = -1;
        this.f17560A = true;
        this.f17561B = false;
        this.f17562C = true;
        this.f17563D = true;
        this.f17564E = true;
        this.f17565F = true;
        this.f17566G = false;
        this.f17567H = true;
        this.f17568I = true;
        this.f17569J = false;
        this.f17570K = true;
        this.f17571L = false;
        this.f17572M = true;
        this.f17573N = true;
        this.f17574O = true;
        this.f17575P = false;
        this.f17576Q = false;
        this.f17577R = false;
        this.f17578S = false;
        this.f17579T = false;
        this.f17580U = false;
        this.f17581V = false;
        this.f17600af = new int[2];
        this.f17601ag = new NestedScrollingChildHelper(this);
        this.f17602ah = new NestedScrollingParentHelper(this);
        this.f17604aj = DimensionStatus.DefaultUnNotify;
        this.f17606al = DimensionStatus.DefaultUnNotify;
        this.f17609ao = 2.5f;
        this.f17610ap = 2.5f;
        this.f17611aq = 1.0f;
        this.f17612ar = 1.0f;
        this.f17618ax = new C3787d();
        this.f17620az = RefreshState.None;
        this.f17584aA = RefreshState.None;
        this.f17585aB = 0L;
        this.f17586aC = 0;
        this.f17587aD = 0;
        this.f17590aG = false;
        this.f17591aK = false;
        this.f17592aL = null;
        super.setClipToPadding(false);
        DensityUtil bVar = new DensityUtil();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f17642w = new Scroller(context);
        this.f17643x = VelocityTracker.obtain();
        this.f17626g = context.getResources().getDisplayMetrics().heightPixels;
        this.f17644y = new ViscousFluidInterpolator();
        this.f17583a = viewConfiguration.getScaledTouchSlop();
        this.f17639t = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f17640u = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f17605ak = bVar.m6488b(60.0f);
        this.f17603ai = bVar.m6488b(100.0f);
        DefaultRefreshInitializer cVar = f17559aJ;
        if (cVar != null) {
            cVar.m6537a(context, this);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3788a.C3790b.SmartRefreshLayout);
        this.f17601ag.m23720a(obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnableNestedScrolling, this.f17601ag.m23730a()));
        this.f17631l = obtainStyledAttributes.getFloat(C3788a.C3790b.SmartRefreshLayout_srlDragRate, this.f17631l);
        this.f17609ao = obtainStyledAttributes.getFloat(C3788a.C3790b.SmartRefreshLayout_srlHeaderMaxDragRate, this.f17609ao);
        this.f17610ap = obtainStyledAttributes.getFloat(C3788a.C3790b.SmartRefreshLayout_srlFooterMaxDragRate, this.f17610ap);
        this.f17611aq = obtainStyledAttributes.getFloat(C3788a.C3790b.SmartRefreshLayout_srlHeaderTriggerRate, this.f17611aq);
        this.f17612ar = obtainStyledAttributes.getFloat(C3788a.C3790b.SmartRefreshLayout_srlFooterTriggerRate, this.f17612ar);
        this.f17560A = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnableRefresh, this.f17560A);
        this.f17625f = obtainStyledAttributes.getInt(C3788a.C3790b.SmartRefreshLayout_srlReboundDuration, this.f17625f);
        this.f17561B = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnableLoadMore, this.f17561B);
        this.f17603ai = obtainStyledAttributes.getDimensionPixelOffset(C3788a.C3790b.SmartRefreshLayout_srlHeaderHeight, this.f17603ai);
        this.f17605ak = obtainStyledAttributes.getDimensionPixelOffset(C3788a.C3790b.SmartRefreshLayout_srlFooterHeight, this.f17605ak);
        this.f17607am = obtainStyledAttributes.getDimensionPixelOffset(C3788a.C3790b.SmartRefreshLayout_srlHeaderInsetStart, this.f17607am);
        this.f17608an = obtainStyledAttributes.getDimensionPixelOffset(C3788a.C3790b.SmartRefreshLayout_srlFooterInsetStart, this.f17608an);
        this.f17575P = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlDisableContentWhenRefresh, this.f17575P);
        this.f17576Q = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlDisableContentWhenLoading, this.f17576Q);
        this.f17564E = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.f17564E);
        this.f17565F = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnableFooterTranslationContent, this.f17565F);
        this.f17567H = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnablePreviewInEditMode, this.f17567H);
        this.f17570K = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnableAutoLoadMore, this.f17570K);
        this.f17568I = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnableOverScrollBounce, this.f17568I);
        this.f17571L = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnablePureScrollMode, this.f17571L);
        this.f17572M = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.f17572M);
        this.f17573N = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.f17573N);
        this.f17574O = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.f17574O);
        this.f17566G = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.f17566G);
        this.f17562C = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.f17562C);
        this.f17563D = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.f17563D);
        this.f17569J = obtainStyledAttributes.getBoolean(C3788a.C3790b.SmartRefreshLayout_srlEnableOverScrollDrag, this.f17569J);
        this.f17635p = obtainStyledAttributes.getResourceId(C3788a.C3790b.SmartRefreshLayout_srlFixedHeaderViewId, this.f17635p);
        this.f17636q = obtainStyledAttributes.getResourceId(C3788a.C3790b.SmartRefreshLayout_srlFixedFooterViewId, this.f17636q);
        this.f17637r = obtainStyledAttributes.getResourceId(C3788a.C3790b.SmartRefreshLayout_srlHeaderTranslationViewId, this.f17637r);
        this.f17638s = obtainStyledAttributes.getResourceId(C3788a.C3790b.SmartRefreshLayout_srlFooterTranslationViewId, this.f17638s);
        if (this.f17571L && !obtainStyledAttributes.hasValue(C3788a.C3790b.SmartRefreshLayout_srlEnableOverScrollDrag)) {
            this.f17569J = true;
        }
        this.f17578S = obtainStyledAttributes.hasValue(C3788a.C3790b.SmartRefreshLayout_srlEnableLoadMore);
        this.f17580U = obtainStyledAttributes.hasValue(C3788a.C3790b.SmartRefreshLayout_srlEnableHeaderTranslationContent);
        this.f17579T = this.f17579T || obtainStyledAttributes.hasValue(C3788a.C3790b.SmartRefreshLayout_srlEnableNestedScrolling);
        this.f17604aj = obtainStyledAttributes.hasValue(C3788a.C3790b.SmartRefreshLayout_srlHeaderHeight) ? DimensionStatus.XmlLayoutUnNotify : this.f17604aj;
        this.f17606al = obtainStyledAttributes.hasValue(C3788a.C3790b.SmartRefreshLayout_srlFooterHeight) ? DimensionStatus.XmlLayoutUnNotify : this.f17606al;
        int color = obtainStyledAttributes.getColor(C3788a.C3790b.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = obtainStyledAttributes.getColor(C3788a.C3790b.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.f17645z = new int[]{color2, color};
            } else {
                this.f17645z = new int[]{color2};
            }
        } else if (color != 0) {
            this.f17645z = new int[]{0, color};
        }
        obtainStyledAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onFinishInflate() {
        /*
            r11 = this;
            super.onFinishInflate()
            int r0 = super.getChildCount()
            r1 = 3
            if (r0 > r1) goto L_0x009f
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
            boolean r10 = com.scwang.smartrefresh.layout.p397f.SmartUtil.m6475c(r9)
            if (r10 == 0) goto L_0x0024
            if (r6 < r7) goto L_0x0021
            if (r4 != r8) goto L_0x0024
        L_0x0021:
            r5 = r4
            r6 = 2
            goto L_0x0030
        L_0x0024:
            boolean r7 = r9 instanceof com.scwang.smartrefresh.layout.p392a.RefreshInternal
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
            if (r5 < 0) goto L_0x004e
            com.scwang.smartrefresh.layout.c.a r4 = new com.scwang.smartrefresh.layout.c.a
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.f17615au = r4
            if (r5 != r8) goto L_0x0049
            if (r0 != r1) goto L_0x0046
            r1 = 0
            goto L_0x0050
        L_0x0046:
            r1 = 0
            r7 = -1
            goto L_0x0050
        L_0x0049:
            if (r0 != r7) goto L_0x004e
            r1 = -1
            r7 = 1
            goto L_0x0050
        L_0x004e:
            r1 = -1
            r7 = -1
        L_0x0050:
            r4 = 0
        L_0x0051:
            if (r4 >= r0) goto L_0x009e
            android.view.View r5 = super.getChildAt(r4)
            if (r4 == r1) goto L_0x008c
            if (r4 == r7) goto L_0x0066
            if (r1 != r2) goto L_0x0066
            com.scwang.smartrefresh.layout.a.g r6 = r11.f17613as
            if (r6 != 0) goto L_0x0066
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p392a.RefreshHeader
            if (r6 == 0) goto L_0x0066
            goto L_0x008c
        L_0x0066:
            if (r4 == r7) goto L_0x006e
            if (r7 != r2) goto L_0x009b
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p392a.RefreshFooter
            if (r6 == 0) goto L_0x009b
        L_0x006e:
            boolean r6 = r11.f17561B
            if (r6 != 0) goto L_0x0079
            boolean r6 = r11.f17578S
            if (r6 != 0) goto L_0x0077
            goto L_0x0079
        L_0x0077:
            r6 = 0
            goto L_0x007a
        L_0x0079:
            r6 = 1
        L_0x007a:
            r11.f17561B = r6
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p392a.RefreshFooter
            if (r6 == 0) goto L_0x0083
            com.scwang.smartrefresh.layout.a.e r5 = (com.scwang.smartrefresh.layout.p392a.RefreshFooter) r5
            goto L_0x0089
        L_0x0083:
            com.scwang.smartrefresh.layout.c.b r6 = new com.scwang.smartrefresh.layout.c.b
            r6.<init>(r5)
            r5 = r6
        L_0x0089:
            r11.f17614at = r5
            goto L_0x009b
        L_0x008c:
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p392a.RefreshHeader
            if (r6 == 0) goto L_0x0093
            com.scwang.smartrefresh.layout.a.f r5 = (com.scwang.smartrefresh.layout.p392a.RefreshHeader) r5
            goto L_0x0099
        L_0x0093:
            com.scwang.smartrefresh.layout.c.c r6 = new com.scwang.smartrefresh.layout.c.c
            r6.<init>(r5)
            r5 = r6
        L_0x0099:
            r11.f17613as = r5
        L_0x009b:
            int r4 = r4 + 1
            goto L_0x0051
        L_0x009e:
            return
        L_0x009f:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "最多只支持3个子View，Most only support three sub view"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.onFinishInflate():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        RefreshInternal gVar;
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            if (this.f17617aw == null) {
                this.f17617aw = new Handler();
            }
            List<DelayedRunnable> list = this.f17619ay;
            View view = null;
            if (list != null) {
                for (DelayedRunnable aVar : list) {
                    this.f17617aw.postDelayed(aVar, aVar.f17763a);
                }
                this.f17619ay.clear();
                this.f17619ay = null;
            }
            if (this.f17613as == null) {
                m6568a(f17558aI.mo6538a(getContext(), this));
            }
            if (this.f17614at == null) {
                m6570a(f17557aH.mo6539a(getContext(), this));
            } else {
                this.f17561B = this.f17561B || !this.f17578S;
            }
            if (this.f17615au == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    RefreshInternal gVar2 = this.f17613as;
                    if ((gVar2 == null || childAt != gVar2.getView()) && ((gVar = this.f17614at) == null || childAt != gVar.getView())) {
                        this.f17615au = new RefreshContentWrapper(childAt);
                    }
                }
            }
            if (this.f17615au == null) {
                int a = DensityUtil.m6490a(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(C3788a.C3789a.srl_content_empty);
                super.addView(textView, -1, -1);
                this.f17615au = new RefreshContentWrapper(textView);
                this.f17615au.mo6518a().setPadding(a, a, a, a);
            }
            int i2 = this.f17635p;
            View findViewById = i2 > 0 ? findViewById(i2) : null;
            int i3 = this.f17636q;
            if (i3 > 0) {
                view = findViewById(i3);
            }
            this.f17615au.mo6510a(this.f17597ac);
            this.f17615au.mo6509a(this.f17574O);
            this.f17615au.mo6511a(this.f17618ax, findViewById, view);
            if (this.f17621b != 0) {
                m6566a(RefreshState.None);
                RefreshContent dVar = this.f17615au;
                this.f17621b = 0;
                dVar.mo6516a(0, this.f17637r, this.f17638s);
            }
            if (!this.f17579T && !isNestedScrollingEnabled()) {
                post(new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.5
                    @Override // java.lang.Runnable
                    public void run() {
                        for (ViewParent parent = SmartRefreshLayout.this.getParent(); parent != null; parent = ((View) parent).getParent()) {
                            if (parent instanceof NestedScrollingParent) {
                                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                                if (((NestedScrollingParent) parent).onStartNestedScroll(smartRefreshLayout, smartRefreshLayout, 2)) {
                                    SmartRefreshLayout.this.setNestedScrollingEnabled(true);
                                    SmartRefreshLayout.this.f17579T = false;
                                    return;
                                }
                            }
                            if (!(parent instanceof View)) {
                                return;
                            }
                        }
                    }
                });
            }
        }
        int[] iArr = this.f17645z;
        if (iArr != null) {
            RefreshInternal gVar3 = this.f17613as;
            if (gVar3 != null) {
                gVar3.setPrimaryColors(iArr);
            }
            RefreshInternal gVar4 = this.f17614at;
            if (gVar4 != null) {
                gVar4.setPrimaryColors(this.f17645z);
            }
        }
        RefreshContent dVar2 = this.f17615au;
        if (dVar2 != null) {
            super.bringChildToFront(dVar2.mo6518a());
        }
        RefreshInternal gVar5 = this.f17613as;
        if (!(gVar5 == null || gVar5.getSpinnerStyle() == SpinnerStyle.FixedBehind)) {
            super.bringChildToFront(this.f17613as.getView());
        }
        RefreshInternal gVar6 = this.f17614at;
        if (!(gVar6 == null || gVar6.getSpinnerStyle() == SpinnerStyle.FixedBehind)) {
            super.bringChildToFront(this.f17614at.getView());
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        RefreshInternal gVar;
        RefreshInternal gVar2;
        int i3;
        int i4;
        boolean z = isInEditMode() && this.f17567H;
        int childCount = super.getChildCount();
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = super.getChildAt(i6);
            RefreshInternal gVar3 = this.f17613as;
            if (gVar3 != null && gVar3.getView() == childAt) {
                View view = this.f17613as.getView();
                C3786c cVar = (C3786c) view.getLayoutParams();
                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, cVar.leftMargin + cVar.rightMargin, cVar.width);
                if (this.f17604aj.m6519b(DimensionStatus.XmlLayoutUnNotify)) {
                    view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((this.f17603ai - cVar.bottomMargin) - cVar.topMargin, 0), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                } else if (this.f17613as.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                    if (!this.f17604aj.f17696m) {
                        super.measureChild(view, childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((View.MeasureSpec.getSize(i2) - cVar.bottomMargin) - cVar.topMargin, 0), Integer.MIN_VALUE));
                        i4 = view.getMeasuredHeight();
                    } else {
                        i4 = 0;
                    }
                    view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((View.MeasureSpec.getSize(i2) - cVar.bottomMargin) - cVar.topMargin, 0), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                    if (i4 > 0 && i4 != view.getMeasuredHeight()) {
                        this.f17603ai = i4 + cVar.bottomMargin + cVar.topMargin;
                    }
                } else if (cVar.height > 0) {
                    if (this.f17604aj.m6521a(DimensionStatus.XmlExactUnNotify)) {
                        this.f17603ai = cVar.height + cVar.bottomMargin + cVar.topMargin;
                        this.f17604aj = DimensionStatus.XmlExactUnNotify;
                    }
                    view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(cVar.height, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                } else if (cVar.height == -2) {
                    view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((View.MeasureSpec.getSize(i2) - cVar.bottomMargin) - cVar.topMargin, 0), Integer.MIN_VALUE));
                    int measuredHeight = view.getMeasuredHeight();
                    if (measuredHeight > 0 && this.f17604aj.m6521a(DimensionStatus.XmlWrapUnNotify)) {
                        this.f17604aj = DimensionStatus.XmlWrapUnNotify;
                        this.f17603ai = view.getMeasuredHeight() + cVar.bottomMargin + cVar.topMargin;
                    } else if (measuredHeight <= 0) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((this.f17603ai - cVar.bottomMargin) - cVar.topMargin, 0), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                    }
                } else if (cVar.height == -1) {
                    view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((this.f17603ai - cVar.bottomMargin) - cVar.topMargin, 0), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                } else {
                    view.measure(childMeasureSpec, i2);
                }
                if (this.f17613as.getSpinnerStyle() == SpinnerStyle.Scale && !z) {
                    view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((Math.max(0, m6541k() ? this.f17621b : 0) - cVar.bottomMargin) - cVar.topMargin, 0), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                }
                if (!this.f17604aj.f17696m) {
                    this.f17604aj = this.f17604aj.m6520b();
                    RefreshInternal gVar4 = this.f17613as;
                    RefreshKernel hVar = this.f17618ax;
                    int i7 = this.f17603ai;
                    gVar4.mo6503a(hVar, i7, (int) (this.f17609ao * i7));
                }
                if (z && m6541k()) {
                    i5 += view.getMeasuredHeight();
                }
            }
            RefreshInternal gVar5 = this.f17614at;
            if (gVar5 != null && gVar5.getView() == childAt) {
                View view2 = this.f17614at.getView();
                C3786c cVar2 = (C3786c) view2.getLayoutParams();
                int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, cVar2.leftMargin + cVar2.rightMargin, cVar2.width);
                if (this.f17606al.m6519b(DimensionStatus.XmlLayoutUnNotify)) {
                    view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((this.f17605ak - cVar2.topMargin) - cVar2.bottomMargin, 0), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                } else if (this.f17614at.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                    if (!this.f17606al.f17696m) {
                        super.measureChild(view2, childMeasureSpec2, View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i2) - cVar2.topMargin) - cVar2.bottomMargin, Integer.MIN_VALUE));
                        i3 = view2.getMeasuredHeight();
                    } else {
                        i3 = 0;
                    }
                    view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i2) - cVar2.topMargin) - cVar2.bottomMargin, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                    if (i3 > 0 && i3 != view2.getMeasuredHeight()) {
                        this.f17603ai = i3 + cVar2.topMargin + cVar2.bottomMargin;
                    }
                } else if (cVar2.height > 0) {
                    if (this.f17606al.m6521a(DimensionStatus.XmlExactUnNotify)) {
                        this.f17605ak = cVar2.height + cVar2.topMargin + cVar2.bottomMargin;
                        this.f17606al = DimensionStatus.XmlExactUnNotify;
                    }
                    view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(cVar2.height, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                } else if (cVar2.height == -2) {
                    view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((View.MeasureSpec.getSize(i2) - cVar2.topMargin) - cVar2.bottomMargin, 0), Integer.MIN_VALUE));
                    int measuredHeight2 = view2.getMeasuredHeight();
                    if (measuredHeight2 > 0 && this.f17606al.m6521a(DimensionStatus.XmlWrapUnNotify)) {
                        this.f17606al = DimensionStatus.XmlWrapUnNotify;
                        this.f17605ak = view2.getMeasuredHeight() + cVar2.topMargin + cVar2.bottomMargin;
                    } else if (measuredHeight2 <= 0) {
                        view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((this.f17605ak - cVar2.topMargin) - cVar2.bottomMargin, 0), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                    }
                } else if (cVar2.height == -1) {
                    view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((this.f17605ak - cVar2.topMargin) - cVar2.bottomMargin, 0), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                } else {
                    view2.measure(childMeasureSpec2, i2);
                }
                if (this.f17614at.getSpinnerStyle() == SpinnerStyle.Scale && !z) {
                    view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((Math.max(0, this.f17561B ? -this.f17621b : 0) - cVar2.topMargin) - cVar2.bottomMargin, 0), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                }
                if (!this.f17606al.f17696m) {
                    this.f17606al = this.f17606al.m6520b();
                    RefreshInternal gVar6 = this.f17614at;
                    RefreshKernel hVar2 = this.f17618ax;
                    int i8 = this.f17605ak;
                    gVar6.mo6503a(hVar2, i8, (int) (this.f17610ap * i8));
                }
                if (z && mo6526l()) {
                    i5 += view2.getMeasuredHeight();
                }
            }
            RefreshContent dVar = this.f17615au;
            if (dVar != null && dVar.mo6518a() == childAt) {
                View a = this.f17615au.mo6518a();
                C3786c cVar3 = (C3786c) a.getLayoutParams();
                a.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + cVar3.leftMargin + cVar3.rightMargin, cVar3.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + cVar3.topMargin + cVar3.bottomMargin + ((!z || !m6541k() || (gVar2 = this.f17613as) == null || (!this.f17564E && gVar2.getSpinnerStyle() != SpinnerStyle.FixedBehind)) ? 0 : this.f17603ai) + ((!z || !mo6526l() || (gVar = this.f17614at) == null || (!this.f17565F && gVar.getSpinnerStyle() != SpinnerStyle.FixedBehind)) ? 0 : this.f17605ak), cVar3.height));
                i5 += a.getMeasuredHeight();
            }
        }
        super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i), View.resolveSize(i5, i2));
        this.f17629j = getMeasuredWidth() / 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = super.getChildAt(i5);
            RefreshContent dVar = this.f17615au;
            boolean z2 = true;
            if (dVar != null && dVar.mo6518a() == childAt) {
                boolean z3 = isInEditMode() && this.f17567H && m6541k() && this.f17613as != null;
                View a = this.f17615au.mo6518a();
                C3786c cVar = (C3786c) a.getLayoutParams();
                int i6 = cVar.leftMargin + paddingLeft;
                int i7 = cVar.topMargin + paddingTop;
                int measuredWidth = a.getMeasuredWidth() + i6;
                int measuredHeight = a.getMeasuredHeight() + i7;
                if (z3 && (this.f17564E || this.f17613as.getSpinnerStyle() == SpinnerStyle.FixedBehind)) {
                    int i8 = this.f17603ai;
                    i7 += i8;
                    measuredHeight += i8;
                }
                a.layout(i6, i7, measuredWidth, measuredHeight);
            }
            RefreshInternal gVar = this.f17613as;
            if (gVar != null && gVar.getView() == childAt) {
                boolean z4 = isInEditMode() && this.f17567H && m6541k();
                View view = this.f17613as.getView();
                C3786c cVar2 = (C3786c) view.getLayoutParams();
                int i9 = cVar2.leftMargin;
                int i10 = cVar2.topMargin + this.f17607am;
                int measuredWidth2 = view.getMeasuredWidth() + i9;
                int measuredHeight2 = view.getMeasuredHeight() + i10;
                if (!z4 && this.f17613as.getSpinnerStyle() == SpinnerStyle.Translate) {
                    int i11 = this.f17603ai;
                    i10 -= i11;
                    measuredHeight2 -= i11;
                }
                view.layout(i9, i10, measuredWidth2, measuredHeight2);
            }
            RefreshInternal gVar2 = this.f17614at;
            if (gVar2 != null && gVar2.getView() == childAt) {
                if (!isInEditMode() || !this.f17567H || !mo6526l()) {
                    z2 = false;
                }
                View view2 = this.f17614at.getView();
                C3786c cVar3 = (C3786c) view2.getLayoutParams();
                SpinnerStyle spinnerStyle = this.f17614at.getSpinnerStyle();
                int i12 = cVar3.leftMargin;
                int measuredHeight3 = (cVar3.topMargin + getMeasuredHeight()) - this.f17608an;
                if (z2 || spinnerStyle == SpinnerStyle.FixedFront || spinnerStyle == SpinnerStyle.FixedBehind) {
                    measuredHeight3 -= this.f17605ak;
                } else if (spinnerStyle == SpinnerStyle.Scale && this.f17621b < 0) {
                    measuredHeight3 -= Math.max(mo6526l() ? -this.f17621b : 0, 0);
                }
                view2.layout(i12, measuredHeight3, view2.getMeasuredWidth() + i12, view2.getMeasuredHeight() + measuredHeight3);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f17618ax.mo6534a(0, true);
        m6566a(RefreshState.None);
        Handler handler = this.f17617aw;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f17617aw = null;
        }
        List<DelayedRunnable> list = this.f17619ay;
        if (list != null) {
            list.clear();
            this.f17619ay = null;
        }
        this.f17578S = true;
        this.f17579T = true;
        this.f17593aM = null;
        ValueAnimator valueAnimator = this.f17594aN;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f17594aN.removeAllUpdateListeners();
            this.f17594aN.cancel();
            this.f17594aN = null;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        RefreshContent dVar = this.f17615au;
        View a = dVar != null ? dVar.mo6518a() : null;
        RefreshInternal gVar = this.f17613as;
        if (gVar != null && gVar.getView() == view) {
            if (!m6541k() || (!this.f17567H && isInEditMode())) {
                return true;
            }
            if (a != null) {
                int max = Math.max(a.getTop() + a.getPaddingTop() + this.f17621b, view.getTop());
                int i = this.f17586aC;
                if (!(i == 0 || (paint2 = this.f17616av) == null)) {
                    paint2.setColor(i);
                    if (this.f17613as.getSpinnerStyle() == SpinnerStyle.Scale) {
                        max = view.getBottom();
                    } else if (this.f17613as.getSpinnerStyle() == SpinnerStyle.Translate) {
                        max = view.getBottom() + this.f17621b;
                    }
                    canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), max, this.f17616av);
                }
                if (this.f17562C && this.f17613as.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        RefreshInternal gVar2 = this.f17614at;
        if (gVar2 != null && gVar2.getView() == view) {
            if (!mo6526l() || (!this.f17567H && isInEditMode())) {
                return true;
            }
            if (a != null) {
                int min = Math.min((a.getBottom() - a.getPaddingBottom()) + this.f17621b, view.getBottom());
                int i2 = this.f17587aD;
                if (!(i2 == 0 || (paint = this.f17616av) == null)) {
                    paint.setColor(i2);
                    if (this.f17614at.getSpinnerStyle() == SpinnerStyle.Scale) {
                        min = view.getTop();
                    } else if (this.f17614at.getSpinnerStyle() == SpinnerStyle.Translate) {
                        min = view.getTop() + this.f17621b;
                    }
                    canvas.drawRect(view.getLeft(), min, view.getRight(), view.getBottom(), this.f17616av);
                }
                if (this.f17563D && this.f17614at.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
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

    @Override // android.view.View
    public void computeScroll() {
        float f;
        this.f17642w.getCurrY();
        if (this.f17642w.computeScrollOffset()) {
            int finalY = this.f17642w.getFinalY();
            if ((finalY >= 0 || ((!this.f17569J && !m6541k()) || !this.f17615au.mo6507c())) && (finalY <= 0 || ((!this.f17569J && !mo6526l()) || !this.f17615au.mo6506d()))) {
                this.f17591aK = true;
                invalidate();
                return;
            }
            if (this.f17591aK) {
                if (Build.VERSION.SDK_INT >= 14) {
                    f = finalY > 0 ? -this.f17642w.getCurrVelocity() : this.f17642w.getCurrVelocity();
                } else {
                    f = ((this.f17642w.getCurrY() - finalY) * 1.0f) / Math.max(this.f17642w.getDuration() - this.f17642w.timePassed(), 1);
                }
                m6579a(f);
            }
            this.f17642w.forceFinished(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:210:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0323  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r23) {
        /*
            Method dump skipped, instructions count: 892
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: a */
    protected boolean m6563a(Float f) {
        float floatValue = f == null ? this.f17641v : f.floatValue();
        if (Math.abs(floatValue) > this.f17639t) {
            if (this.f17621b * floatValue < 0.0f) {
                if (!this.f17620az.f17718u) {
                    int i = this.f17621b;
                    if (i > this.f17603ai * this.f17611aq || (-i) > this.f17605ak * this.f17612ar) {
                        return true;
                    }
                } else if (!(this.f17620az == RefreshState.TwoLevel || this.f17620az == this.f17584aA)) {
                    this.f17593aM = new RunnableC3785b(floatValue).m6540a();
                    return true;
                }
            }
            if ((floatValue < 0.0f && ((this.f17568I && (this.f17569J || mo6526l())) || ((this.f17620az == RefreshState.Loading && this.f17621b >= 0) || (this.f17570K && mo6526l())))) || (floatValue > 0.0f && ((this.f17568I && (this.f17569J || m6541k())) || (this.f17620az == RefreshState.Refreshing && this.f17621b <= 0)))) {
                this.f17591aK = false;
                this.f17642w.fling(0, 0, 0, (int) (-floatValue), 0, 0, -2147483647, Filter.MAX);
                this.f17642w.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    /* renamed from: a */
    protected boolean m6578a(int i) {
        if (i == 0) {
            if (this.f17594aN != null) {
                if (this.f17620az.f17719v || this.f17620az == RefreshState.TwoLevelReleased) {
                    return true;
                }
                if (this.f17620az == RefreshState.PullDownCanceled) {
                    this.f17618ax.mo6532a(RefreshState.PullDownToRefresh);
                } else if (this.f17620az == RefreshState.PullUpCanceled) {
                    this.f17618ax.mo6532a(RefreshState.PullUpToLoad);
                }
                this.f17594aN.cancel();
                this.f17594aN = null;
            }
            this.f17593aM = null;
        }
        return this.f17594aN != null;
    }

    /* renamed from: a */
    protected void m6566a(RefreshState bVar) {
        RefreshState bVar2 = this.f17620az;
        if (bVar2 != bVar) {
            this.f17620az = bVar;
            this.f17584aA = bVar;
            RefreshInternal gVar = this.f17613as;
            RefreshInternal gVar2 = this.f17614at;
            OnMultiPurposeListener cVar = this.f17596ab;
            if (gVar != null) {
                gVar.mo6460a(this, bVar2, bVar);
            }
            if (gVar2 != null) {
                gVar2.mo6460a(this, bVar2, bVar);
            }
            if (cVar != null) {
                cVar.mo6460a(this, bVar2, bVar);
            }
        }
    }

    /* renamed from: a */
    protected void m6580a() {
        if (this.f17620az != RefreshState.Loading) {
            this.f17585aB = System.currentTimeMillis();
            this.f17590aG = true;
            m6566a(RefreshState.Loading);
            OnLoadMoreListener bVar = this.f17595aa;
            if (bVar != null) {
                bVar.mo4011a(this);
            } else if (this.f17596ab == null) {
                m6555c(2000);
            }
            RefreshInternal gVar = this.f17614at;
            if (gVar != null) {
                int i = this.f17605ak;
                gVar.mo6470b(this, i, (int) (this.f17610ap * i));
            }
            OnMultiPurposeListener cVar = this.f17596ab;
            if (cVar != null && (this.f17614at instanceof RefreshFooter)) {
                cVar.mo4011a(this);
                int i2 = this.f17605ak;
                this.f17596ab.m6492b((RefreshFooter) this.f17614at, i2, (int) (this.f17610ap * i2));
            }
        }
    }

    /* renamed from: b */
    protected void m6561b() {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SmartRefreshLayout.this.m6580a();
            }
        };
        m6566a(RefreshState.LoadReleased);
        ValueAnimator a = this.f17618ax.mo6535a(-this.f17605ak);
        if (a != null) {
            a.addListener(animatorListenerAdapter);
        }
        RefreshInternal gVar = this.f17614at;
        if (gVar != null) {
            int i = this.f17605ak;
            gVar.mo6461a(this, i, (int) (this.f17610ap * i));
        }
        OnMultiPurposeListener cVar = this.f17596ab;
        if (cVar != null) {
            RefreshInternal gVar2 = this.f17614at;
            if (gVar2 instanceof RefreshFooter) {
                int i2 = this.f17605ak;
                cVar.m6498a((RefreshFooter) gVar2, i2, (int) (this.f17610ap * i2));
            }
        }
        if (a == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    /* renamed from: c */
    protected void m6556c() {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SmartRefreshLayout.this.f17585aB = System.currentTimeMillis();
                SmartRefreshLayout.this.m6566a(RefreshState.Refreshing);
                if (SmartRefreshLayout.this.f17582W != null) {
                    SmartRefreshLayout.this.f17582W.mo4010b(SmartRefreshLayout.this);
                } else if (SmartRefreshLayout.this.f17596ab == null) {
                    SmartRefreshLayout.this.mo6530d(3000);
                }
                if (SmartRefreshLayout.this.f17613as != null) {
                    RefreshInternal gVar = SmartRefreshLayout.this.f17613as;
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    gVar.mo6470b(smartRefreshLayout, smartRefreshLayout.f17603ai, (int) (SmartRefreshLayout.this.f17609ao * SmartRefreshLayout.this.f17603ai));
                }
                if (SmartRefreshLayout.this.f17596ab != null && (SmartRefreshLayout.this.f17613as instanceof RefreshHeader)) {
                    SmartRefreshLayout.this.f17596ab.mo4010b(SmartRefreshLayout.this);
                    SmartRefreshLayout.this.f17596ab.m6491b((RefreshHeader) SmartRefreshLayout.this.f17613as, SmartRefreshLayout.this.f17603ai, (int) (SmartRefreshLayout.this.f17609ao * SmartRefreshLayout.this.f17603ai));
                }
            }
        };
        m6566a(RefreshState.RefreshReleased);
        ValueAnimator a = this.f17618ax.mo6535a(this.f17603ai);
        if (a != null) {
            a.addListener(animatorListenerAdapter);
        }
        RefreshInternal gVar = this.f17613as;
        if (gVar != null) {
            int i = this.f17603ai;
            gVar.mo6461a(this, i, (int) (this.f17609ao * i));
        }
        OnMultiPurposeListener cVar = this.f17596ab;
        if (cVar != null) {
            RefreshInternal gVar2 = this.f17613as;
            if (gVar2 instanceof RefreshHeader) {
                int i2 = this.f17603ai;
                cVar.m6495a((RefreshHeader) gVar2, i2, (int) (this.f17609ao * i2));
            }
        }
        if (a == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    /* renamed from: d */
    protected void m6552d() {
        if (this.f17620az != RefreshState.None && this.f17621b == 0) {
            m6566a(RefreshState.None);
        }
        if (this.f17621b != 0) {
            this.f17618ax.mo6535a(0);
        }
    }

    protected void setViceState(RefreshState bVar) {
        if (this.f17620az.f17717t && this.f17620az.f17715r != bVar.f17715r) {
            m6566a(RefreshState.None);
        }
        if (this.f17584aA != bVar) {
            this.f17584aA = bVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$b */
    /* loaded from: classes.dex */
    public class RunnableC3785b implements Runnable {

        /* renamed from: a */
        int f17672a;

        /* renamed from: d */
        float f17675d;

        /* renamed from: b */
        int f17673b = 0;

        /* renamed from: c */
        int f17674c = 10;

        /* renamed from: e */
        float f17676e = 0.98f;

        /* renamed from: f */
        long f17677f = 0;

        /* renamed from: g */
        long f17678g = AnimationUtils.currentAnimationTimeMillis();

        RunnableC3785b(float f) {
            this.f17675d = f;
            this.f17672a = SmartRefreshLayout.this.f17621b;
        }

        /* renamed from: a */
        public Runnable m6540a() {
            if (SmartRefreshLayout.this.f17620az.f17719v) {
                return null;
            }
            if (SmartRefreshLayout.this.f17621b != 0 && ((!SmartRefreshLayout.this.f17620az.f17718u && (!SmartRefreshLayout.this.f17577R || !SmartRefreshLayout.this.f17566G || !SmartRefreshLayout.this.mo6526l())) || (((SmartRefreshLayout.this.f17620az == RefreshState.Loading || (SmartRefreshLayout.this.f17577R && SmartRefreshLayout.this.f17566G && SmartRefreshLayout.this.mo6526l())) && SmartRefreshLayout.this.f17621b < (-SmartRefreshLayout.this.f17605ak)) || (SmartRefreshLayout.this.f17620az == RefreshState.Refreshing && SmartRefreshLayout.this.f17621b > SmartRefreshLayout.this.f17603ai)))) {
                int i = 0;
                int i2 = SmartRefreshLayout.this.f17621b;
                int i3 = SmartRefreshLayout.this.f17621b;
                float f = this.f17675d;
                while (true) {
                    if (i3 * i2 <= 0) {
                        break;
                    }
                    i++;
                    f = (float) (f * Math.pow(this.f17676e, (this.f17674c * i) / 10));
                    float f2 = ((this.f17674c * 1.0f) / 1000.0f) * f;
                    if (Math.abs(f2) >= 1.0f) {
                        i2 = (int) (i2 + f2);
                    } else if (!SmartRefreshLayout.this.f17620az.f17718u || ((SmartRefreshLayout.this.f17620az == RefreshState.Refreshing && i2 > SmartRefreshLayout.this.f17603ai) || (SmartRefreshLayout.this.f17620az != RefreshState.Refreshing && i2 < (-SmartRefreshLayout.this.f17605ak)))) {
                        return null;
                    }
                }
            }
            this.f17677f = AnimationUtils.currentAnimationTimeMillis();
            SmartRefreshLayout.this.postDelayed(this, this.f17674c);
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SmartRefreshLayout.this.f17593aM == this && !SmartRefreshLayout.this.f17620az.f17719v) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                this.f17675d = (float) (this.f17675d * Math.pow(this.f17676e, (currentAnimationTimeMillis - this.f17677f) / (AidConstants.EVENT_REQUEST_STARTED / this.f17674c)));
                float f = this.f17675d * ((((float) (currentAnimationTimeMillis - this.f17678g)) * 1.0f) / 1000.0f);
                if (Math.abs(f) > 1.0f) {
                    this.f17678g = currentAnimationTimeMillis;
                    this.f17672a = (int) (this.f17672a + f);
                    if (SmartRefreshLayout.this.f17621b * this.f17672a > 0) {
                        SmartRefreshLayout.this.f17618ax.mo6534a(this.f17672a, true);
                        SmartRefreshLayout.this.postDelayed(this, this.f17674c);
                        return;
                    }
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f17593aM = null;
                    smartRefreshLayout.f17618ax.mo6534a(0, true);
                    SmartUtil.m6478a(SmartRefreshLayout.this.f17615au.mo6508b(), (int) (-this.f17675d));
                    if (SmartRefreshLayout.this.f17590aG && f > 0.0f) {
                        SmartRefreshLayout.this.f17590aG = false;
                        return;
                    }
                    return;
                }
                SmartRefreshLayout.this.f17593aM = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$a */
    /* loaded from: classes.dex */
    public class RunnableC3784a implements Runnable {

        /* renamed from: c */
        int f17667c;

        /* renamed from: f */
        float f17670f;

        /* renamed from: a */
        int f17665a = 0;

        /* renamed from: b */
        int f17666b = 10;

        /* renamed from: e */
        float f17669e = 0.0f;

        /* renamed from: d */
        long f17668d = AnimationUtils.currentAnimationTimeMillis();

        RunnableC3784a(float f, int i) {
            this.f17670f = f;
            this.f17667c = i;
            SmartRefreshLayout.this.postDelayed(this, this.f17666b);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SmartRefreshLayout.this.f17593aM == this && !SmartRefreshLayout.this.f17620az.f17719v) {
                if (Math.abs(SmartRefreshLayout.this.f17621b) < Math.abs(this.f17667c)) {
                    int i = this.f17665a + 1;
                    this.f17665a = i;
                    this.f17670f = (float) (this.f17670f * Math.pow(0.949999988079071d, i));
                } else if (this.f17667c != 0) {
                    int i2 = this.f17665a + 1;
                    this.f17665a = i2;
                    this.f17670f = (float) (this.f17670f * Math.pow(0.44999998807907104d, i2));
                } else {
                    int i3 = this.f17665a + 1;
                    this.f17665a = i3;
                    this.f17670f = (float) (this.f17670f * Math.pow(0.8500000238418579d, i3));
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float f = this.f17670f * ((((float) (currentAnimationTimeMillis - this.f17668d)) * 1.0f) / 1000.0f);
                if (Math.abs(f) >= 1.0f) {
                    this.f17668d = currentAnimationTimeMillis;
                    this.f17669e += f;
                    SmartRefreshLayout.this.m6560b(this.f17669e);
                    SmartRefreshLayout.this.postDelayed(this, this.f17666b);
                    return;
                }
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f17593aM = null;
                if (Math.abs(smartRefreshLayout.f17621b) >= Math.abs(this.f17667c)) {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    smartRefreshLayout2.m6576a(this.f17667c, 0, smartRefreshLayout2.f17644y, Math.min(Math.max((int) DensityUtil.m6489a(Math.abs(SmartRefreshLayout.this.f17621b - this.f17667c)), 30), 100) * 10);
                }
            }
        }
    }

    /* renamed from: a */
    protected ValueAnimator m6576a(int i, int i2, Interpolator interpolator, int i3) {
        if (this.f17621b == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.f17594aN;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f17593aM = null;
        this.f17594aN = ValueAnimator.ofInt(this.f17621b, i);
        this.f17594aN.setDuration(i3);
        this.f17594aN.setInterpolator(interpolator);
        this.f17594aN.addListener(new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.8
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationEnd(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f17594aN = null;
                if (smartRefreshLayout.f17621b == 0) {
                    if (SmartRefreshLayout.this.f17620az != RefreshState.None && !SmartRefreshLayout.this.f17620az.f17718u) {
                        SmartRefreshLayout.this.m6566a(RefreshState.None);
                    }
                } else if (SmartRefreshLayout.this.f17620az != SmartRefreshLayout.this.f17584aA) {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    smartRefreshLayout2.setViceState(smartRefreshLayout2.f17620az);
                }
            }
        });
        this.f17594aN.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                SmartRefreshLayout.this.f17618ax.mo6534a(((Integer) valueAnimator2.getAnimatedValue()).intValue(), false);
            }
        });
        this.f17594aN.setStartDelay(i2);
        this.f17594aN.start();
        return this.f17594aN;
    }

    /* renamed from: a */
    protected void m6579a(float f) {
        if (this.f17594aN != null) {
            return;
        }
        if (f > 0.0f && (this.f17620az == RefreshState.Refreshing || this.f17620az == RefreshState.TwoLevel)) {
            this.f17593aM = new RunnableC3784a(f, this.f17603ai);
        } else if (f < 0.0f && (this.f17620az == RefreshState.Loading || ((this.f17566G && this.f17577R && mo6526l()) || (this.f17570K && !this.f17577R && mo6526l() && this.f17620az != RefreshState.Refreshing)))) {
            this.f17593aM = new RunnableC3784a(f, -this.f17605ak);
        } else if (this.f17621b == 0 && this.f17568I) {
            this.f17593aM = new RunnableC3784a(f, 0);
        }
    }

    /* renamed from: e */
    protected void m6549e() {
        if (this.f17620az == RefreshState.TwoLevel) {
            if (this.f17641v > -1000 && this.f17621b > getMeasuredHeight() / 2) {
                ValueAnimator a = this.f17618ax.mo6535a(getMeasuredHeight());
                if (a != null) {
                    a.setDuration(this.f17624e);
                }
            } else if (this.f17633n) {
                this.f17618ax.mo6531b();
            }
        } else if (this.f17620az == RefreshState.Loading || (this.f17566G && this.f17577R && this.f17621b < 0 && mo6526l())) {
            int i = this.f17621b;
            int i2 = this.f17605ak;
            if (i < (-i2)) {
                this.f17618ax.mo6535a(-i2);
            } else if (i > 0) {
                this.f17618ax.mo6535a(0);
            }
        } else if (this.f17620az == RefreshState.Refreshing) {
            int i3 = this.f17621b;
            int i4 = this.f17603ai;
            if (i3 > i4) {
                this.f17618ax.mo6535a(i4);
            } else if (i3 < 0) {
                this.f17618ax.mo6535a(0);
            }
        } else if (this.f17620az == RefreshState.PullDownToRefresh) {
            this.f17618ax.mo6532a(RefreshState.PullDownCanceled);
        } else if (this.f17620az == RefreshState.PullUpToLoad) {
            this.f17618ax.mo6532a(RefreshState.PullUpCanceled);
        } else if (this.f17620az == RefreshState.ReleaseToRefresh) {
            m6556c();
        } else if (this.f17620az == RefreshState.ReleaseToLoad) {
            m6561b();
        } else if (this.f17620az == RefreshState.ReleaseToTwoLevel) {
            this.f17618ax.mo6532a(RefreshState.TwoLevelReleased);
        } else if (this.f17621b != 0) {
            this.f17618ax.mo6535a(0);
        }
    }

    /* renamed from: b */
    protected void m6560b(float f) {
        if (this.f17620az == RefreshState.TwoLevel && f > 0.0f) {
            this.f17618ax.mo6534a(Math.min((int) f, getMeasuredHeight()), true);
        } else if (this.f17620az == RefreshState.Refreshing && f >= 0.0f) {
            int i = this.f17603ai;
            if (f < i) {
                this.f17618ax.mo6534a((int) f, true);
            } else {
                double d = (this.f17609ao - 1.0f) * i;
                int max = Math.max((this.f17626g * 4) / 3, getHeight());
                int i2 = this.f17603ai;
                double d2 = max - i2;
                double max2 = Math.max(0.0f, (f - i2) * this.f17631l);
                double d3 = -max2;
                if (d2 == 0.0d) {
                    d2 = 1.0d;
                }
                this.f17618ax.mo6534a(((int) Math.min(d * (1.0d - Math.pow(100.0d, d3 / d2)), max2)) + this.f17603ai, true);
            }
        } else if (f < 0.0f && (this.f17620az == RefreshState.Loading || ((this.f17566G && this.f17577R && mo6526l()) || (this.f17570K && !this.f17577R && mo6526l())))) {
            int i3 = this.f17605ak;
            if (f > (-i3)) {
                this.f17618ax.mo6534a((int) f, true);
            } else {
                double d4 = (this.f17610ap - 1.0f) * i3;
                int max3 = Math.max((this.f17626g * 4) / 3, getHeight());
                int i4 = this.f17605ak;
                double d5 = max3 - i4;
                double d6 = -Math.min(0.0f, (i4 + f) * this.f17631l);
                double d7 = -d6;
                if (d5 == 0.0d) {
                    d5 = 1.0d;
                }
                this.f17618ax.mo6534a(((int) (-Math.min(d4 * (1.0d - Math.pow(100.0d, d7 / d5)), d6))) - this.f17605ak, true);
            }
        } else if (f >= 0.0f) {
            double d8 = this.f17609ao * this.f17603ai;
            double max4 = Math.max(this.f17626g / 2, getHeight());
            double max5 = Math.max(0.0f, this.f17631l * f);
            double d9 = -max5;
            if (max4 == 0.0d) {
                max4 = 1.0d;
            }
            this.f17618ax.mo6534a((int) Math.min(d8 * (1.0d - Math.pow(100.0d, d9 / max4)), max5), true);
        } else {
            double d10 = this.f17610ap * this.f17605ak;
            double max6 = Math.max(this.f17626g / 2, getHeight());
            double d11 = -Math.min(0.0f, this.f17631l * f);
            double d12 = -d11;
            if (max6 == 0.0d) {
                max6 = 1.0d;
            }
            this.f17618ax.mo6534a((int) (-Math.min(d10 * (1.0d - Math.pow(100.0d, d12 / max6)), d11)), true);
        }
        if (this.f17570K && !this.f17577R && mo6526l() && f < 0.0f && this.f17620az != RefreshState.Refreshing && this.f17620az != RefreshState.Loading && this.f17620az != RefreshState.LoadFinish) {
            m6580a();
            if (this.f17576Q) {
                this.f17593aM = null;
                this.f17618ax.mo6535a(-this.f17605ak);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C3786c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public C3786c generateDefaultLayoutParams() {
        return new C3786c(-1, -1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C3786c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C3786c(layoutParams);
    }

    /* renamed from: a */
    public C3786c generateLayoutParams(AttributeSet attributeSet) {
        return new C3786c(getContext(), attributeSet);
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$c */
    /* loaded from: classes.dex */
    public static class C3786c extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f17680a;

        /* renamed from: b */
        public SpinnerStyle f17681b;

        public C3786c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f17680a = 0;
            this.f17681b = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3788a.C3790b.SmartRefreshLayout_Layout);
            this.f17680a = obtainStyledAttributes.getColor(C3788a.C3790b.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.f17680a);
            if (obtainStyledAttributes.hasValue(C3788a.C3790b.SmartRefreshLayout_Layout_layout_srlSpinnerStyle)) {
                this.f17681b = SpinnerStyle.values()[obtainStyledAttributes.getInt(C3788a.C3790b.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, SpinnerStyle.Translate.ordinal())];
            }
            obtainStyledAttributes.recycle();
        }

        public C3786c(int i, int i2) {
            super(i, i2);
            this.f17680a = 0;
            this.f17681b = null;
        }

        public C3786c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f17680a = 0;
            this.f17681b = null;
        }
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f17602ah.m23714a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) && (this.f17569J || m6541k() || mo6526l());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f17602ah.m23711a(view, view2, i);
        this.f17601ag.m23718b(i & 2);
        this.f17598ad = this.f17621b;
        this.f17599ae = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        int i3;
        int i4 = this.f17598ad;
        if (i2 * i4 > 0) {
            if (Math.abs(i2) > Math.abs(this.f17598ad)) {
                i3 = this.f17598ad;
                this.f17598ad = 0;
            } else {
                this.f17598ad -= i2;
                i3 = i2;
            }
            m6560b(this.f17598ad);
            if (this.f17584aA.f17718u || this.f17584aA == RefreshState.None) {
                if (this.f17621b > 0) {
                    this.f17618ax.mo6532a(RefreshState.PullDownToRefresh);
                } else {
                    this.f17618ax.mo6532a(RefreshState.PullUpToLoad);
                }
            }
        } else if (i2 <= 0 || !this.f17590aG) {
            i3 = 0;
        } else {
            this.f17598ad = i4 - i2;
            m6560b(this.f17598ad);
            i3 = i2;
        }
        this.f17601ag.m23723a(i, i2 - i3, iArr, null);
        iArr[1] = iArr[1] + i3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        this.f17601ag.m23725a(i, i2, i3, i4, this.f17600af);
        int i5 = i4 + this.f17600af[1];
        if (i5 == 0) {
            return;
        }
        if (this.f17569J || ((i5 < 0 && m6541k()) || (i5 > 0 && mo6526l()))) {
            if (this.f17584aA == RefreshState.None) {
                this.f17618ax.mo6532a(i5 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
            }
            int i6 = this.f17598ad - i5;
            this.f17598ad = i6;
            m6560b(i6);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return (this.f17590aG && f2 > 0.0f) || m6563a(Float.valueOf(-f2)) || this.f17601ag.m23729a(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.f17601ag.m23728a(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        this.f17602ah.m23713a(view);
        this.f17599ae = false;
        this.f17598ad = 0;
        m6549e();
        this.f17601ag.m23717c();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f17579T = true;
        this.f17601ag.m23720a(z);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f17601ag.m23730a();
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        View b = this.f17615au.mo6508b();
        return i < 0 ? this.f17569J || m6541k() || ScrollBoundaryUtil.m6484a(b) : i <= 0 || this.f17569J || mo6526l() || ScrollBoundaryUtil.m6480b(b);
    }

    /* renamed from: a */
    public SmartRefreshLayout mo6527i(boolean z) {
        this.f17578S = true;
        this.f17561B = z;
        return this;
    }

    /* renamed from: b */
    public SmartRefreshLayout m6557b(boolean z) {
        this.f17560A = z;
        return this;
    }

    /* renamed from: c */
    public SmartRefreshLayout m6553c(boolean z) {
        this.f17570K = z;
        return this;
    }

    /* renamed from: d */
    public SmartRefreshLayout m6550d(boolean z) {
        this.f17568I = z;
        return this;
    }

    /* renamed from: e */
    public SmartRefreshLayout m6548e(boolean z) {
        this.f17569J = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshLayout
    /* renamed from: f */
    public RefreshLayout mo6529f(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout m6568a(RefreshHeader fVar) {
        return m6567a(fVar, -1, -2);
    }

    /* renamed from: a */
    public SmartRefreshLayout m6567a(RefreshHeader fVar, int i, int i2) {
        RefreshInternal gVar = this.f17613as;
        if (gVar != null) {
            super.removeView(gVar.getView());
        }
        this.f17613as = fVar;
        this.f17586aC = 0;
        this.f17588aE = false;
        this.f17604aj = this.f17604aj.m6522a();
        if (fVar.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
            super.addView(this.f17613as.getView(), 0, new C3786c(i, i2));
        } else {
            super.addView(this.f17613as.getView(), i, i2);
        }
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout m6570a(RefreshFooter eVar) {
        return m6569a(eVar, -1, -2);
    }

    /* renamed from: a */
    public SmartRefreshLayout m6569a(RefreshFooter eVar, int i, int i2) {
        RefreshInternal gVar = this.f17614at;
        if (gVar != null) {
            super.removeView(gVar.getView());
        }
        this.f17614at = eVar;
        this.f17587aD = 0;
        this.f17589aF = false;
        this.f17606al = this.f17606al.m6522a();
        this.f17561B = !this.f17578S || this.f17561B;
        if (this.f17614at.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
            super.addView(this.f17614at.getView(), 0, new C3786c(i, i2));
        } else {
            super.addView(this.f17614at.getView(), i, i2);
        }
        return this;
    }

    public RefreshFooter getRefreshFooter() {
        RefreshInternal gVar = this.f17614at;
        if (gVar instanceof RefreshFooter) {
            return (RefreshFooter) gVar;
        }
        return null;
    }

    public RefreshHeader getRefreshHeader() {
        RefreshInternal gVar = this.f17613as;
        if (gVar instanceof RefreshHeader) {
            return (RefreshHeader) gVar;
        }
        return null;
    }

    public RefreshState getState() {
        return this.f17620az;
    }

    /* renamed from: a */
    public SmartRefreshLayout m6564a(OnRefreshListener dVar) {
        this.f17582W = dVar;
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout m6565a(OnLoadMoreListener bVar) {
        this.f17595aa = bVar;
        this.f17561B = this.f17561B || (!this.f17578S && bVar != null);
        return this;
    }

    /* renamed from: g */
    public SmartRefreshLayout mo6528h(boolean z) {
        this.f17577R = z;
        RefreshInternal gVar = this.f17614at;
        if ((gVar instanceof RefreshFooter) && !((RefreshFooter) gVar).mo6472a(z)) {
            PrintStream printStream = System.out;
            printStream.println("Footer:" + this.f17614at + " Prompt completion is not supported.(不支持提示完成)");
        }
        return this;
    }

    /* renamed from: g */
    public SmartRefreshLayout mo6523o() {
        return mo6530d(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f17585aB))), 300));
    }

    /* renamed from: h */
    public SmartRefreshLayout mo6524n() {
        return m6555c(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f17585aB))), 300));
    }

    /* renamed from: b */
    public SmartRefreshLayout mo6530d(int i) {
        return m6575a(i, true);
    }

    /* renamed from: a */
    public SmartRefreshLayout m6575a(int i, final boolean z) {
        postDelayed(new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.10
            @Override // java.lang.Runnable
            public void run() {
                if (SmartRefreshLayout.this.f17620az == RefreshState.Refreshing && SmartRefreshLayout.this.f17613as != null && SmartRefreshLayout.this.f17615au != null) {
                    if (z) {
                        SmartRefreshLayout.this.mo6528h(false);
                    }
                    SmartRefreshLayout.this.m6566a(RefreshState.RefreshFinish);
                    int a = SmartRefreshLayout.this.f17613as.mo6459a(SmartRefreshLayout.this, z);
                    if (SmartRefreshLayout.this.f17596ab != null && (SmartRefreshLayout.this.f17613as instanceof RefreshHeader)) {
                        SmartRefreshLayout.this.f17596ab.m6494a((RefreshHeader) SmartRefreshLayout.this.f17613as, z);
                    }
                    if (a < Integer.MAX_VALUE) {
                        if (SmartRefreshLayout.this.f17633n || SmartRefreshLayout.this.f17599ae) {
                            if (SmartRefreshLayout.this.f17633n) {
                                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                                smartRefreshLayout.f17628i = smartRefreshLayout.f17630k;
                                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                                smartRefreshLayout2.f17623d = 0;
                                smartRefreshLayout2.f17633n = false;
                            }
                            long currentTimeMillis = System.currentTimeMillis();
                            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                            SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout3.f17629j, (SmartRefreshLayout.this.f17630k + SmartRefreshLayout.this.f17621b) - (SmartRefreshLayout.this.f17583a * 2), 0));
                            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                            SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout4.f17629j, SmartRefreshLayout.this.f17630k + SmartRefreshLayout.this.f17621b, 0));
                            if (SmartRefreshLayout.this.f17599ae) {
                                SmartRefreshLayout.this.f17598ad = 0;
                            }
                        }
                        if (SmartRefreshLayout.this.f17621b > 0) {
                            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
                            SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                            ValueAnimator a2 = smartRefreshLayout5.m6576a(0, a, smartRefreshLayout5.f17644y, SmartRefreshLayout.this.f17625f);
                            if (SmartRefreshLayout.this.f17573N) {
                                animatorUpdateListener = SmartRefreshLayout.this.f17615au.mo6517a(SmartRefreshLayout.this.f17621b);
                            }
                            if (a2 != null && animatorUpdateListener != null) {
                                a2.addUpdateListener(animatorUpdateListener);
                            }
                        } else if (SmartRefreshLayout.this.f17621b < 0) {
                            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                            smartRefreshLayout6.m6576a(0, a, smartRefreshLayout6.f17644y, SmartRefreshLayout.this.f17625f);
                        } else {
                            SmartRefreshLayout.this.f17618ax.mo6534a(0, false);
                            SmartRefreshLayout.this.m6552d();
                        }
                    }
                }
            }
        }, i <= 0 ? 1L : i);
        return this;
    }

    /* renamed from: c */
    public SmartRefreshLayout m6555c(int i) {
        return m6574a(i, true, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$11 */
    /* loaded from: classes.dex */
    public class RunnableC377111 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f17648a;

        /* renamed from: b */
        final /* synthetic */ boolean f17649b;

        RunnableC377111(boolean z, boolean z2) {
            this.f17648a = z;
            this.f17649b = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z = true;
            if (SmartRefreshLayout.this.f17620az == RefreshState.Loading && SmartRefreshLayout.this.f17614at != null && SmartRefreshLayout.this.f17615au != null) {
                SmartRefreshLayout.this.m6566a(RefreshState.LoadFinish);
                int a = SmartRefreshLayout.this.f17614at.mo6459a(SmartRefreshLayout.this, this.f17648a);
                if (SmartRefreshLayout.this.f17596ab != null && (SmartRefreshLayout.this.f17614at instanceof RefreshFooter)) {
                    SmartRefreshLayout.this.f17596ab.m6497a((RefreshFooter) SmartRefreshLayout.this.f17614at, this.f17648a);
                }
                if (a < Integer.MAX_VALUE) {
                    if (!this.f17649b || !SmartRefreshLayout.this.f17566G || SmartRefreshLayout.this.f17621b >= 0 || !SmartRefreshLayout.this.f17615au.mo6506d()) {
                        z = false;
                    }
                    final int max = SmartRefreshLayout.this.f17621b - (z ? Math.max(SmartRefreshLayout.this.f17621b, -SmartRefreshLayout.this.f17605ak) : 0);
                    if (SmartRefreshLayout.this.f17633n || SmartRefreshLayout.this.f17599ae) {
                        if (SmartRefreshLayout.this.f17633n) {
                            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                            smartRefreshLayout.f17628i = smartRefreshLayout.f17630k;
                            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                            smartRefreshLayout2.f17633n = false;
                            smartRefreshLayout2.f17623d = smartRefreshLayout2.f17621b - max;
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                        float f = max;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout3.f17629j, SmartRefreshLayout.this.f17630k + f + (SmartRefreshLayout.this.f17583a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout4.f17629j, SmartRefreshLayout.this.f17630k + f, 0));
                        if (SmartRefreshLayout.this.f17599ae) {
                            SmartRefreshLayout.this.f17598ad = 0;
                        }
                    }
                    SmartRefreshLayout.this.postDelayed(new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.11.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ValueAnimator valueAnimator;
                            ValueAnimator.AnimatorUpdateListener a2 = (!SmartRefreshLayout.this.f17572M || max >= 0) ? null : SmartRefreshLayout.this.f17615au.mo6517a(SmartRefreshLayout.this.f17621b);
                            if (a2 != null) {
                                a2.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                            }
                            AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.11.1.1
                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationCancel(Animator animator) {
                                    super.onAnimationEnd(animator);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationEnd(Animator animator) {
                                    SmartRefreshLayout.this.f17590aG = false;
                                    if (RunnableC377111.this.f17649b) {
                                        SmartRefreshLayout.this.mo6528h(true);
                                    }
                                    if (SmartRefreshLayout.this.f17620az == RefreshState.LoadFinish) {
                                        SmartRefreshLayout.this.m6566a(RefreshState.None);
                                    }
                                }
                            };
                            if (SmartRefreshLayout.this.f17621b > 0) {
                                valueAnimator = SmartRefreshLayout.this.f17618ax.mo6535a(0);
                            } else {
                                if (a2 != null || SmartRefreshLayout.this.f17621b == 0) {
                                    if (SmartRefreshLayout.this.f17594aN != null) {
                                        SmartRefreshLayout.this.f17594aN.cancel();
                                        SmartRefreshLayout.this.f17594aN = null;
                                    }
                                    SmartRefreshLayout.this.f17618ax.mo6534a(0, false);
                                    SmartRefreshLayout.this.m6552d();
                                } else if (!RunnableC377111.this.f17649b || !SmartRefreshLayout.this.f17566G) {
                                    valueAnimator = SmartRefreshLayout.this.f17618ax.mo6535a(0);
                                } else if (SmartRefreshLayout.this.f17621b >= (-SmartRefreshLayout.this.f17605ak)) {
                                    SmartRefreshLayout.this.m6566a(RefreshState.None);
                                } else {
                                    valueAnimator = SmartRefreshLayout.this.f17618ax.mo6535a(-SmartRefreshLayout.this.f17605ak);
                                }
                                valueAnimator = null;
                            }
                            if (valueAnimator != null) {
                                valueAnimator.addListener(animatorListenerAdapter);
                            } else {
                                animatorListenerAdapter.onAnimationEnd(null);
                            }
                        }
                    }, SmartRefreshLayout.this.f17621b < 0 ? a : 0L);
                }
            } else if (this.f17649b) {
                SmartRefreshLayout.this.mo6528h(true);
            }
        }
    }

    /* renamed from: a */
    public SmartRefreshLayout m6574a(int i, boolean z, boolean z2) {
        postDelayed(new RunnableC377111(z, z2), i <= 0 ? 1L : i);
        return this;
    }

    /* renamed from: i */
    public SmartRefreshLayout mo6525m() {
        return m6574a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f17585aB))), 300), true, true);
    }

    /* renamed from: j */
    public boolean m6542j() {
        int i = this.f17617aw == null ? TIMGroupMemberRoleType.ROLE_TYPE_OWNER : 0;
        int i2 = this.f17625f;
        int i3 = this.f17603ai;
        float f = ((this.f17609ao / 2.0f) + 0.5f) * i3 * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return m6577a(i, i2, f / i3);
    }

    /* renamed from: a */
    public boolean m6577a(int i, final int i2, final float f) {
        if (this.f17620az != RefreshState.None || !m6541k()) {
            return false;
        }
        ValueAnimator valueAnimator = this.f17594aN;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Runnable runnable = new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.2
            @Override // java.lang.Runnable
            public void run() {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f17594aN = ValueAnimator.ofInt(smartRefreshLayout.f17621b, (int) (SmartRefreshLayout.this.f17603ai * f));
                SmartRefreshLayout.this.f17594aN.setDuration(i2);
                SmartRefreshLayout.this.f17594aN.setInterpolator(new DecelerateInterpolator());
                SmartRefreshLayout.this.f17594aN.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.2.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        SmartRefreshLayout.this.f17618ax.mo6534a(((Integer) valueAnimator2.getAnimatedValue()).intValue(), true);
                    }
                });
                SmartRefreshLayout.this.f17594aN.addListener(new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.2.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        SmartRefreshLayout.this.f17629j = smartRefreshLayout2.getMeasuredWidth() / 2;
                        SmartRefreshLayout.this.f17618ax.mo6532a(RefreshState.PullDownToRefresh);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        SmartRefreshLayout.this.f17594aN = null;
                        if (SmartRefreshLayout.this.f17620az != RefreshState.ReleaseToRefresh) {
                            SmartRefreshLayout.this.f17618ax.mo6532a(RefreshState.ReleaseToRefresh);
                        }
                        SmartRefreshLayout.this.m6549e();
                    }
                });
                SmartRefreshLayout.this.f17594aN.start();
            }
        };
        if (i > 0) {
            this.f17594aN = new ValueAnimator();
            postDelayed(runnable, i);
            return true;
        }
        runnable.run();
        return true;
    }

    /* renamed from: k */
    public boolean m6541k() {
        return this.f17560A && !this.f17571L;
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshLayout
    /* renamed from: l */
    public boolean mo6526l() {
        return this.f17561B && !this.f17571L;
    }

    public static void setDefaultRefreshHeaderCreator(DefaultRefreshHeaderCreator bVar) {
        f17558aI = bVar;
    }

    public static void setDefaultRefreshFooterCreator(DefaultRefreshFooterCreator aVar) {
        f17557aH = aVar;
    }

    public static void setDefaultRefreshInitializer(DefaultRefreshInitializer cVar) {
        f17559aJ = cVar;
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$d */
    /* loaded from: classes.dex */
    public class C3787d implements RefreshKernel {
        public C3787d() {
        }

        @Override // com.scwang.smartrefresh.layout.p392a.RefreshKernel
        /* renamed from: a */
        public RefreshLayout mo6536a() {
            return SmartRefreshLayout.this;
        }

        @Override // com.scwang.smartrefresh.layout.p392a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo6532a(RefreshState bVar) {
            switch (bVar) {
                case None:
                    SmartRefreshLayout.this.m6552d();
                    return null;
                case PullDownToRefresh:
                    if (SmartRefreshLayout.this.f17620az.f17718u || !SmartRefreshLayout.this.m6541k()) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.m6566a(RefreshState.PullDownToRefresh);
                    return null;
                case PullUpToLoad:
                    if (!SmartRefreshLayout.this.mo6526l() || SmartRefreshLayout.this.f17620az.f17718u || SmartRefreshLayout.this.f17620az.f17719v || (SmartRefreshLayout.this.f17577R && SmartRefreshLayout.this.f17566G)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullUpToLoad);
                        return null;
                    }
                    SmartRefreshLayout.this.m6566a(RefreshState.PullUpToLoad);
                    return null;
                case PullDownCanceled:
                    if (SmartRefreshLayout.this.f17620az.f17718u || !SmartRefreshLayout.this.m6541k()) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownCanceled);
                        return null;
                    }
                    SmartRefreshLayout.this.m6566a(RefreshState.PullDownCanceled);
                    SmartRefreshLayout.this.m6552d();
                    return null;
                case PullUpCanceled:
                    if (!SmartRefreshLayout.this.mo6526l() || SmartRefreshLayout.this.f17620az.f17718u || (SmartRefreshLayout.this.f17577R && SmartRefreshLayout.this.f17566G)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullUpCanceled);
                        return null;
                    }
                    SmartRefreshLayout.this.m6566a(RefreshState.PullUpCanceled);
                    SmartRefreshLayout.this.m6552d();
                    return null;
                case ReleaseToRefresh:
                    if (SmartRefreshLayout.this.f17620az.f17718u || !SmartRefreshLayout.this.m6541k()) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.m6566a(RefreshState.ReleaseToRefresh);
                    return null;
                case ReleaseToLoad:
                    if (!SmartRefreshLayout.this.mo6526l() || SmartRefreshLayout.this.f17620az.f17718u || SmartRefreshLayout.this.f17620az.f17719v || (SmartRefreshLayout.this.f17577R && SmartRefreshLayout.this.f17566G)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToLoad);
                        return null;
                    }
                    SmartRefreshLayout.this.m6566a(RefreshState.ReleaseToLoad);
                    return null;
                case ReleaseToTwoLevel:
                    if (SmartRefreshLayout.this.f17620az.f17718u || !SmartRefreshLayout.this.m6541k()) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToTwoLevel);
                        return null;
                    }
                    SmartRefreshLayout.this.m6566a(RefreshState.ReleaseToTwoLevel);
                    return null;
                case RefreshReleased:
                    if (SmartRefreshLayout.this.f17620az.f17718u || !SmartRefreshLayout.this.m6541k()) {
                        SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.m6566a(RefreshState.RefreshReleased);
                    return null;
                case LoadReleased:
                    if (SmartRefreshLayout.this.f17620az.f17718u || !SmartRefreshLayout.this.mo6526l()) {
                        SmartRefreshLayout.this.setViceState(RefreshState.LoadReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.m6566a(RefreshState.LoadReleased);
                    return null;
                case Refreshing:
                    SmartRefreshLayout.this.m6556c();
                    return null;
                case Loading:
                    SmartRefreshLayout.this.m6561b();
                    return null;
                case RefreshFinish:
                    if (SmartRefreshLayout.this.f17620az != RefreshState.Refreshing) {
                        return null;
                    }
                    SmartRefreshLayout.this.m6566a(RefreshState.RefreshFinish);
                    return null;
                case LoadFinish:
                    if (SmartRefreshLayout.this.f17620az != RefreshState.Loading) {
                        return null;
                    }
                    SmartRefreshLayout.this.m6566a(RefreshState.LoadFinish);
                    return null;
                case TwoLevelReleased:
                    SmartRefreshLayout.this.m6566a(RefreshState.TwoLevelReleased);
                    return null;
                case TwoLevelFinish:
                    SmartRefreshLayout.this.m6566a(RefreshState.TwoLevelFinish);
                    return null;
                case TwoLevel:
                    SmartRefreshLayout.this.m6566a(RefreshState.TwoLevel);
                    return null;
                default:
                    return null;
            }
        }

        @Override // com.scwang.smartrefresh.layout.p392a.RefreshKernel
        /* renamed from: b */
        public RefreshKernel mo6531b() {
            if (SmartRefreshLayout.this.f17620az == RefreshState.TwoLevel) {
                SmartRefreshLayout.this.f17618ax.mo6532a(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.f17621b == 0) {
                    mo6534a(0, false);
                    SmartRefreshLayout.this.m6566a(RefreshState.None);
                } else {
                    mo6535a(0).setDuration(SmartRefreshLayout.this.f17624e);
                }
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p392a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo6534a(int i, boolean z) {
            if (SmartRefreshLayout.this.f17621b == i && ((SmartRefreshLayout.this.f17613as == null || !SmartRefreshLayout.this.f17613as.mo6466a()) && (SmartRefreshLayout.this.f17614at == null || !SmartRefreshLayout.this.f17614at.mo6466a()))) {
                return this;
            }
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            int i2 = smartRefreshLayout.f17621b;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            smartRefreshLayout2.f17621b = i;
            if (z && smartRefreshLayout2.f17584aA.f17717t) {
                if (SmartRefreshLayout.this.f17621b > SmartRefreshLayout.this.f17603ai * SmartRefreshLayout.this.f17611aq) {
                    if (SmartRefreshLayout.this.f17620az != RefreshState.ReleaseToTwoLevel) {
                        SmartRefreshLayout.this.f17618ax.mo6532a(RefreshState.ReleaseToRefresh);
                    }
                } else if ((-SmartRefreshLayout.this.f17621b) > SmartRefreshLayout.this.f17605ak * SmartRefreshLayout.this.f17612ar && !SmartRefreshLayout.this.f17577R) {
                    SmartRefreshLayout.this.f17618ax.mo6532a(RefreshState.ReleaseToLoad);
                } else if (SmartRefreshLayout.this.f17621b < 0 && !SmartRefreshLayout.this.f17577R) {
                    SmartRefreshLayout.this.f17618ax.mo6532a(RefreshState.PullUpToLoad);
                } else if (SmartRefreshLayout.this.f17621b > 0) {
                    SmartRefreshLayout.this.f17618ax.mo6532a(RefreshState.PullDownToRefresh);
                }
            }
            int i3 = 1;
            if (SmartRefreshLayout.this.f17615au != null) {
                Integer num = null;
                if (i >= 0 && SmartRefreshLayout.this.f17613as != null) {
                    if (SmartRefreshLayout.this.f17564E || SmartRefreshLayout.this.f17613as.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                        num = Integer.valueOf(i);
                    } else if (i2 < 0) {
                        num = 0;
                    }
                }
                if (i <= 0 && SmartRefreshLayout.this.f17614at != null) {
                    if (SmartRefreshLayout.this.f17565F || SmartRefreshLayout.this.f17614at.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                        num = Integer.valueOf(i);
                    } else if (i2 > 0) {
                        num = 0;
                    }
                }
                if (num != null) {
                    SmartRefreshLayout.this.f17615au.mo6516a(num.intValue(), SmartRefreshLayout.this.f17637r, SmartRefreshLayout.this.f17638s);
                    boolean z2 = (SmartRefreshLayout.this.f17562C && SmartRefreshLayout.this.f17613as.getSpinnerStyle() == SpinnerStyle.FixedBehind) || SmartRefreshLayout.this.f17586aC != 0;
                    boolean z3 = (SmartRefreshLayout.this.f17563D && SmartRefreshLayout.this.f17614at.getSpinnerStyle() == SpinnerStyle.FixedBehind) || SmartRefreshLayout.this.f17587aD != 0;
                    if ((z2 && (num.intValue() >= 0 || i2 > 0)) || (z3 && (num.intValue() <= 0 || i2 < 0))) {
                        smartRefreshLayout.invalidate();
                    }
                }
            }
            if ((i >= 0 || i2 > 0) && SmartRefreshLayout.this.f17613as != null) {
                int max = Math.max(i, 0);
                int i4 = SmartRefreshLayout.this.f17603ai;
                int i5 = (int) (SmartRefreshLayout.this.f17603ai * SmartRefreshLayout.this.f17609ao);
                float f = (max * 1.0f) / (SmartRefreshLayout.this.f17603ai == 0 ? 1 : SmartRefreshLayout.this.f17603ai);
                if (SmartRefreshLayout.this.m6541k() || (SmartRefreshLayout.this.f17620az == RefreshState.RefreshFinish && !z)) {
                    if (i2 != SmartRefreshLayout.this.f17621b) {
                        if (SmartRefreshLayout.this.f17613as.getSpinnerStyle() == SpinnerStyle.Translate) {
                            SmartRefreshLayout.this.f17613as.getView().setTranslationY(SmartRefreshLayout.this.f17621b);
                            if (!(SmartRefreshLayout.this.f17586aC == 0 || SmartRefreshLayout.this.f17616av == null || SmartRefreshLayout.this.f17564E)) {
                                smartRefreshLayout.invalidate();
                            }
                        } else if (SmartRefreshLayout.this.f17613as.getSpinnerStyle() == SpinnerStyle.Scale) {
                            SmartRefreshLayout.this.f17613as.getView().requestLayout();
                        }
                        if (!z) {
                            SmartRefreshLayout.this.f17613as.mo6458a(false, f, max, i4, i5);
                        }
                    }
                    if (z) {
                        if (SmartRefreshLayout.this.f17613as.mo6466a()) {
                            int i6 = (int) SmartRefreshLayout.this.f17629j;
                            int width = smartRefreshLayout.getWidth();
                            SmartRefreshLayout.this.f17613as.mo6465a(SmartRefreshLayout.this.f17629j / (width == 0 ? 1 : width), i6, width);
                            SmartRefreshLayout.this.f17613as.mo6458a(true, f, max, i4, i5);
                        } else if (i2 != SmartRefreshLayout.this.f17621b) {
                            SmartRefreshLayout.this.f17613as.mo6458a(true, f, max, i4, i5);
                        }
                    }
                }
                if (!(i2 == SmartRefreshLayout.this.f17621b || SmartRefreshLayout.this.f17596ab == null || !(SmartRefreshLayout.this.f17613as instanceof RefreshHeader))) {
                    SmartRefreshLayout.this.f17596ab.m6493a((RefreshHeader) SmartRefreshLayout.this.f17613as, z, f, max, i4, i5);
                }
            }
            if ((i <= 0 || i2 < 0) && SmartRefreshLayout.this.f17614at != null) {
                int i7 = -Math.min(i, 0);
                int i8 = SmartRefreshLayout.this.f17605ak;
                int i9 = (int) (SmartRefreshLayout.this.f17605ak * SmartRefreshLayout.this.f17610ap);
                float f2 = (i7 * 1.0f) / (SmartRefreshLayout.this.f17605ak == 0 ? 1 : SmartRefreshLayout.this.f17605ak);
                if (SmartRefreshLayout.this.mo6526l() || (SmartRefreshLayout.this.f17620az == RefreshState.LoadFinish && !z)) {
                    if (i2 != SmartRefreshLayout.this.f17621b) {
                        if (SmartRefreshLayout.this.f17614at.getSpinnerStyle() == SpinnerStyle.Translate) {
                            SmartRefreshLayout.this.f17614at.getView().setTranslationY(SmartRefreshLayout.this.f17621b);
                            if (!(SmartRefreshLayout.this.f17587aD == 0 || SmartRefreshLayout.this.f17616av == null || SmartRefreshLayout.this.f17565F)) {
                                smartRefreshLayout.invalidate();
                            }
                        } else if (SmartRefreshLayout.this.f17614at.getSpinnerStyle() == SpinnerStyle.Scale) {
                            SmartRefreshLayout.this.f17614at.getView().requestLayout();
                        }
                        if (!z) {
                            SmartRefreshLayout.this.f17614at.mo6458a(false, f2, i7, i8, i9);
                        }
                    }
                    if (z) {
                        if (SmartRefreshLayout.this.f17614at.mo6466a()) {
                            int i10 = (int) SmartRefreshLayout.this.f17629j;
                            int width2 = smartRefreshLayout.getWidth();
                            float f3 = SmartRefreshLayout.this.f17629j;
                            if (width2 != 0) {
                                i3 = width2;
                            }
                            SmartRefreshLayout.this.f17614at.mo6465a(f3 / i3, i10, width2);
                            SmartRefreshLayout.this.f17614at.mo6458a(true, f2, i7, i8, i9);
                        } else if (i2 != SmartRefreshLayout.this.f17621b) {
                            SmartRefreshLayout.this.f17614at.mo6458a(true, f2, i7, i8, i9);
                        }
                    }
                }
                if (!(i2 == SmartRefreshLayout.this.f17621b || SmartRefreshLayout.this.f17596ab == null || !(SmartRefreshLayout.this.f17614at instanceof RefreshFooter))) {
                    SmartRefreshLayout.this.f17596ab.m6496a((RefreshFooter) SmartRefreshLayout.this.f17614at, z, f2, i7, i8, i9);
                }
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p392a.RefreshKernel
        /* renamed from: a */
        public ValueAnimator mo6535a(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.m6576a(i, 0, smartRefreshLayout.f17644y, SmartRefreshLayout.this.f17625f);
        }

        @Override // com.scwang.smartrefresh.layout.p392a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo6533a(RefreshInternal gVar, int i) {
            if (SmartRefreshLayout.this.f17616av == null && i != 0) {
                SmartRefreshLayout.this.f17616av = new Paint();
            }
            if (SmartRefreshLayout.this.f17613as != null && SmartRefreshLayout.this.f17613as.equals(gVar)) {
                SmartRefreshLayout.this.f17586aC = i;
            } else if (SmartRefreshLayout.this.f17614at != null && SmartRefreshLayout.this.f17614at.equals(gVar)) {
                SmartRefreshLayout.this.f17587aD = i;
            }
            return this;
        }
    }

    @Override // android.view.View
    public boolean post(Runnable runnable) {
        Handler handler = this.f17617aw;
        if (handler != null) {
            return handler.post(new DelayedRunnable(runnable, 0L));
        }
        List<DelayedRunnable> list = this.f17619ay;
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f17619ay = list;
        this.f17619ay.add(new DelayedRunnable(runnable, 0L));
        return false;
    }

    @Override // android.view.View
    public boolean postDelayed(Runnable runnable, long j) {
        if (j == 0) {
            new DelayedRunnable(runnable, 0L).run();
            return true;
        }
        Handler handler = this.f17617aw;
        if (handler != null) {
            return handler.postDelayed(new DelayedRunnable(runnable, 0L), j);
        }
        List<DelayedRunnable> list = this.f17619ay;
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f17619ay = list;
        this.f17619ay.add(new DelayedRunnable(runnable, j));
        return false;
    }
}
