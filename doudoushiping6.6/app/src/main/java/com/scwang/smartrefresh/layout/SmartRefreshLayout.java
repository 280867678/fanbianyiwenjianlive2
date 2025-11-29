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
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0239m;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.view.NestedScrollingChildHelper;
import android.support.p019v4.view.NestedScrollingParent;
import android.support.p019v4.view.NestedScrollingParentHelper;
import android.support.p019v4.view.ViewCompat;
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
import com.scwang.smartrefresh.layout.constant.C11548a;
import com.scwang.smartrefresh.layout.constant.C11549b;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
import com.scwang.smartrefresh.layout.header.BezierRadarHeader;
import com.scwang.smartrefresh.layout.impl.C11555a;
import com.scwang.smartrefresh.layout.p316a.AbstractC11527a;
import com.scwang.smartrefresh.layout.p316a.AbstractC11528b;
import com.scwang.smartrefresh.layout.p316a.AbstractC11529c;
import com.scwang.smartrefresh.layout.p316a.AbstractC11531e;
import com.scwang.smartrefresh.layout.p316a.AbstractC11532f;
import com.scwang.smartrefresh.layout.p316a.AbstractC11533g;
import com.scwang.smartrefresh.layout.p316a.AbstractC11534h;
import com.scwang.smartrefresh.layout.p316a.AbstractC11535i;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p316a.AbstractC11537k;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.scwang.smartrefresh.layout.p317b.AbstractC11540c;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.scwang.smartrefresh.layout.p318c.animationInterpolatorC11547b;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes4.dex */
public class SmartRefreshLayout extends ViewGroup implements NestedScrollingParent, AbstractC11536j {

    /* renamed from: aJ */
    protected static AbstractC11527a f39344aJ;

    /* renamed from: aK */
    protected static AbstractC11528b f39345aK;

    /* renamed from: aL */
    protected static AbstractC11529c f39346aL;

    /* renamed from: aM */
    protected static ViewGroup.MarginLayoutParams f39347aM = new ViewGroup.MarginLayoutParams(-1, -1);

    /* renamed from: A */
    protected int[] f39348A;

    /* renamed from: B */
    protected boolean f39349B;

    /* renamed from: C */
    protected boolean f39350C;

    /* renamed from: D */
    protected boolean f39351D;

    /* renamed from: E */
    protected boolean f39352E;

    /* renamed from: F */
    protected boolean f39353F;

    /* renamed from: G */
    protected boolean f39354G;

    /* renamed from: H */
    protected boolean f39355H;

    /* renamed from: I */
    protected boolean f39356I;

    /* renamed from: J */
    protected boolean f39357J;

    /* renamed from: K */
    protected boolean f39358K;

    /* renamed from: L */
    protected boolean f39359L;

    /* renamed from: M */
    protected boolean f39360M;

    /* renamed from: N */
    protected boolean f39361N;

    /* renamed from: O */
    protected boolean f39362O;

    /* renamed from: P */
    protected boolean f39363P;

    /* renamed from: Q */
    protected boolean f39364Q;

    /* renamed from: R */
    protected boolean f39365R;

    /* renamed from: S */
    protected boolean f39366S;

    /* renamed from: T */
    protected boolean f39367T;

    /* renamed from: U */
    protected boolean f39368U;

    /* renamed from: V */
    protected boolean f39369V;

    /* renamed from: W */
    protected boolean f39370W;

    /* renamed from: a */
    protected int f39371a;

    /* renamed from: aA */
    protected RefreshState f39372aA;

    /* renamed from: aB */
    protected RefreshState f39373aB;

    /* renamed from: aC */
    protected long f39374aC;

    /* renamed from: aD */
    protected int f39375aD;

    /* renamed from: aE */
    protected int f39376aE;

    /* renamed from: aF */
    protected boolean f39377aF;

    /* renamed from: aG */
    protected boolean f39378aG;

    /* renamed from: aH */
    protected boolean f39379aH;

    /* renamed from: aI */
    protected boolean f39380aI;

    /* renamed from: aN */
    protected boolean f39381aN;

    /* renamed from: aO */
    protected MotionEvent f39382aO;

    /* renamed from: aP */
    protected Runnable f39383aP;

    /* renamed from: aQ */
    protected ValueAnimator f39384aQ;

    /* renamed from: aa */
    protected boolean f39385aa;

    /* renamed from: ab */
    protected AbstractC11541d f39386ab;

    /* renamed from: ac */
    protected AbstractC11539b f39387ac;

    /* renamed from: ad */
    protected AbstractC11540c f39388ad;

    /* renamed from: ae */
    protected AbstractC11537k f39389ae;

    /* renamed from: af */
    protected int f39390af;

    /* renamed from: ag */
    protected boolean f39391ag;

    /* renamed from: ah */
    protected int[] f39392ah;

    /* renamed from: ai */
    protected NestedScrollingChildHelper f39393ai;

    /* renamed from: aj */
    protected NestedScrollingParentHelper f39394aj;

    /* renamed from: ak */
    protected int f39395ak;

    /* renamed from: al */
    protected C11548a f39396al;

    /* renamed from: am */
    protected int f39397am;

    /* renamed from: an */
    protected C11548a f39398an;

    /* renamed from: ao */
    protected int f39399ao;

    /* renamed from: ap */
    protected int f39400ap;

    /* renamed from: aq */
    protected float f39401aq;

    /* renamed from: ar */
    protected float f39402ar;

    /* renamed from: as */
    protected float f39403as;

    /* renamed from: at */
    protected float f39404at;

    /* renamed from: au */
    protected AbstractC11534h f39405au;

    /* renamed from: av */
    protected AbstractC11534h f39406av;

    /* renamed from: aw */
    protected AbstractC11531e f39407aw;

    /* renamed from: ax */
    protected Paint f39408ax;

    /* renamed from: ay */
    protected Handler f39409ay;

    /* renamed from: az */
    protected AbstractC11535i f39410az;

    /* renamed from: b */
    protected int f39411b;

    /* renamed from: c */
    protected int f39412c;

    /* renamed from: d */
    protected int f39413d;

    /* renamed from: e */
    protected int f39414e;

    /* renamed from: f */
    protected int f39415f;

    /* renamed from: g */
    protected int f39416g;

    /* renamed from: h */
    protected float f39417h;

    /* renamed from: i */
    protected float f39418i;

    /* renamed from: j */
    protected float f39419j;

    /* renamed from: k */
    protected float f39420k;

    /* renamed from: l */
    protected float f39421l;

    /* renamed from: m */
    protected char f39422m;

    /* renamed from: n */
    protected boolean f39423n;

    /* renamed from: o */
    protected boolean f39424o;

    /* renamed from: p */
    protected boolean f39425p;

    /* renamed from: q */
    protected int f39426q;

    /* renamed from: r */
    protected int f39427r;

    /* renamed from: s */
    protected int f39428s;

    /* renamed from: t */
    protected int f39429t;

    /* renamed from: u */
    protected int f39430u;

    /* renamed from: v */
    protected int f39431v;

    /* renamed from: w */
    protected int f39432w;

    /* renamed from: x */
    protected Scroller f39433x;

    /* renamed from: y */
    protected VelocityTracker f39434y;

    /* renamed from: z */
    protected Interpolator f39435z;

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    @AbstractC0208af
    public ViewGroup getLayout() {
        return this;
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f39414e = 300;
        this.f39415f = 300;
        this.f39421l = 0.5f;
        this.f39422m = 'n';
        this.f39426q = -1;
        this.f39427r = -1;
        this.f39428s = -1;
        this.f39429t = -1;
        this.f39349B = true;
        this.f39350C = false;
        this.f39351D = true;
        this.f39352E = true;
        this.f39353F = true;
        this.f39354G = true;
        this.f39355H = false;
        this.f39356I = true;
        this.f39357J = true;
        this.f39358K = false;
        this.f39359L = true;
        this.f39360M = false;
        this.f39361N = true;
        this.f39362O = true;
        this.f39363P = true;
        this.f39364Q = true;
        this.f39365R = false;
        this.f39366S = false;
        this.f39367T = false;
        this.f39368U = false;
        this.f39369V = false;
        this.f39370W = false;
        this.f39385aa = false;
        this.f39392ah = new int[2];
        this.f39393ai = new NestedScrollingChildHelper(this);
        this.f39394aj = new NestedScrollingParentHelper(this);
        this.f39396al = C11548a.f39503a;
        this.f39398an = C11548a.f39503a;
        this.f39401aq = 2.5f;
        this.f39402ar = 2.5f;
        this.f39403as = 1.0f;
        this.f39404at = 1.0f;
        this.f39410az = new C11524c();
        this.f39372aA = RefreshState.None;
        this.f39373aB = RefreshState.None;
        this.f39374aC = 0L;
        this.f39375aD = 0;
        this.f39376aE = 0;
        this.f39380aI = false;
        this.f39381aN = false;
        this.f39382aO = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f39409ay = new Handler();
        this.f39433x = new Scroller(context);
        this.f39434y = VelocityTracker.obtain();
        this.f39416g = context.getResources().getDisplayMetrics().heightPixels;
        this.f39435z = new animationInterpolatorC11547b(animationInterpolatorC11547b.f39495a);
        this.f39371a = viewConfiguration.getScaledTouchSlop();
        this.f39430u = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f39431v = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f39397am = animationInterpolatorC11547b.m33316a(60.0f);
        this.f39395ak = animationInterpolatorC11547b.m33316a(100.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C11503R.styleable.SmartRefreshLayout);
        if (!obtainStyledAttributes.hasValue(C11503R.styleable.SmartRefreshLayout_android_clipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!obtainStyledAttributes.hasValue(C11503R.styleable.SmartRefreshLayout_android_clipChildren)) {
            super.setClipChildren(false);
        }
        AbstractC11529c cVar = f39346aL;
        if (cVar != null) {
            cVar.m33401a(context, this);
        }
        this.f39421l = obtainStyledAttributes.getFloat(C11503R.styleable.SmartRefreshLayout_srlDragRate, this.f39421l);
        this.f39401aq = obtainStyledAttributes.getFloat(C11503R.styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.f39401aq);
        this.f39402ar = obtainStyledAttributes.getFloat(C11503R.styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.f39402ar);
        this.f39403as = obtainStyledAttributes.getFloat(C11503R.styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.f39403as);
        this.f39404at = obtainStyledAttributes.getFloat(C11503R.styleable.SmartRefreshLayout_srlFooterTriggerRate, this.f39404at);
        this.f39349B = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnableRefresh, this.f39349B);
        this.f39415f = obtainStyledAttributes.getInt(C11503R.styleable.SmartRefreshLayout_srlReboundDuration, this.f39415f);
        this.f39350C = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnableLoadMore, this.f39350C);
        this.f39395ak = obtainStyledAttributes.getDimensionPixelOffset(C11503R.styleable.SmartRefreshLayout_srlHeaderHeight, this.f39395ak);
        this.f39397am = obtainStyledAttributes.getDimensionPixelOffset(C11503R.styleable.SmartRefreshLayout_srlFooterHeight, this.f39397am);
        this.f39399ao = obtainStyledAttributes.getDimensionPixelOffset(C11503R.styleable.SmartRefreshLayout_srlHeaderInsetStart, this.f39399ao);
        this.f39400ap = obtainStyledAttributes.getDimensionPixelOffset(C11503R.styleable.SmartRefreshLayout_srlFooterInsetStart, this.f39400ap);
        this.f39365R = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.f39365R);
        this.f39366S = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.f39366S);
        this.f39353F = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.f39353F);
        this.f39354G = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent, this.f39354G);
        this.f39356I = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.f39356I);
        this.f39359L = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.f39359L);
        this.f39357J = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.f39357J);
        this.f39360M = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.f39360M);
        this.f39361N = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.f39361N);
        this.f39362O = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.f39362O);
        this.f39363P = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.f39363P);
        this.f39355H = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.f39355H);
        this.f39355H = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, this.f39355H);
        this.f39351D = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.f39351D);
        this.f39352E = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.f39352E);
        this.f39358K = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.f39358K);
        this.f39426q = obtainStyledAttributes.getResourceId(C11503R.styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.f39426q);
        this.f39427r = obtainStyledAttributes.getResourceId(C11503R.styleable.SmartRefreshLayout_srlFixedFooterViewId, this.f39427r);
        this.f39428s = obtainStyledAttributes.getResourceId(C11503R.styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.f39428s);
        this.f39429t = obtainStyledAttributes.getResourceId(C11503R.styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.f39429t);
        this.f39364Q = obtainStyledAttributes.getBoolean(C11503R.styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.f39364Q);
        this.f39393ai.setNestedScrollingEnabled(this.f39364Q);
        this.f39369V = this.f39369V || obtainStyledAttributes.hasValue(C11503R.styleable.SmartRefreshLayout_srlEnableLoadMore);
        this.f39370W = this.f39370W || obtainStyledAttributes.hasValue(C11503R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent);
        this.f39385aa = this.f39385aa || obtainStyledAttributes.hasValue(C11503R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent);
        this.f39396al = obtainStyledAttributes.hasValue(C11503R.styleable.SmartRefreshLayout_srlHeaderHeight) ? C11548a.f39509g : this.f39396al;
        this.f39398an = obtainStyledAttributes.hasValue(C11503R.styleable.SmartRefreshLayout_srlFooterHeight) ? C11548a.f39509g : this.f39398an;
        int color = obtainStyledAttributes.getColor(C11503R.styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = obtainStyledAttributes.getColor(C11503R.styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.f39348A = new int[]{color2, color};
            } else {
                this.f39348A = new int[]{color2};
            }
        } else if (color != 0) {
            this.f39348A = new int[]{0, color};
        }
        if (this.f39360M && !this.f39369V && !this.f39350C) {
            this.f39350C = true;
        }
        obtainStyledAttributes.recycle();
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
            boolean r10 = com.scwang.smartrefresh.layout.p318c.animationInterpolatorC11547b.m33305c(r9)
            if (r10 == 0) goto L24
            if (r6 < r7) goto L21
            if (r4 != r8) goto L24
        L21:
            r5 = r4
            r6 = 2
            goto L30
        L24:
            boolean r7 = r9 instanceof com.scwang.smartrefresh.layout.p316a.AbstractC11534h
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
            com.scwang.smartrefresh.layout.impl.a r4 = new com.scwang.smartrefresh.layout.impl.a
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.f39407aw = r4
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
            com.scwang.smartrefresh.layout.a.h r6 = r11.f39405au
            if (r6 != 0) goto L65
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p316a.AbstractC11533g
            if (r6 == 0) goto L65
            goto L8b
        L65:
            if (r4 == r7) goto L6d
            if (r7 != r2) goto L9a
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p316a.AbstractC11532f
            if (r6 == 0) goto L9a
        L6d:
            boolean r6 = r11.f39350C
            if (r6 != 0) goto L78
            boolean r6 = r11.f39369V
            if (r6 != 0) goto L76
            goto L78
        L76:
            r6 = 0
            goto L79
        L78:
            r6 = 1
        L79:
            r11.f39350C = r6
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p316a.AbstractC11532f
            if (r6 == 0) goto L82
            com.scwang.smartrefresh.layout.a.f r5 = (com.scwang.smartrefresh.layout.p316a.AbstractC11532f) r5
            goto L88
        L82:
            com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper r6 = new com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper
            r6.<init>(r5)
            r5 = r6
        L88:
            r11.f39406av = r5
            goto L9a
        L8b:
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p316a.AbstractC11533g
            if (r6 == 0) goto L92
            com.scwang.smartrefresh.layout.a.g r5 = (com.scwang.smartrefresh.layout.p316a.AbstractC11533g) r5
            goto L98
        L92:
            com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper r6 = new com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper
            r6.<init>(r5)
            r5 = r6
        L98:
            r11.f39405au = r5
        L9a:
            int r4 = r4 + 1
            goto L50
        L9d:
            return
        L9e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "最多只支持3个子View，Most only support three sub view"
            r0.<init>(r1)
            goto La7
        La6:
            throw r0
        La7:
            goto La6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.onFinishInflate():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        AbstractC11534h hVar;
        super.onAttachedToWindow();
        boolean z = true;
        this.f39379aH = true;
        if (!isInEditMode()) {
            if (this.f39405au == null) {
                AbstractC11528b bVar = f39345aK;
                if (bVar != null) {
                    mo33379a(bVar.m33402a(getContext(), this));
                } else {
                    mo33379a(new BezierRadarHeader(getContext()));
                }
            }
            if (this.f39406av == null) {
                AbstractC11527a aVar = f39344aJ;
                if (aVar != null) {
                    mo33381a(aVar.m33403a(getContext(), this));
                } else {
                    boolean z2 = this.f39350C;
                    mo33381a(new BallPulseFooter(getContext()));
                    this.f39350C = z2;
                }
            } else {
                if (!this.f39350C && this.f39369V) {
                    z = false;
                }
                this.f39350C = z;
            }
            if (this.f39407aw == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    AbstractC11534h hVar2 = this.f39405au;
                    if ((hVar2 == null || childAt != hVar2.getView()) && ((hVar = this.f39406av) == null || childAt != hVar.getView())) {
                        this.f39407aw = new C11555a(childAt);
                    }
                }
            }
            if (this.f39407aw == null) {
                int a = animationInterpolatorC11547b.m33316a(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(C11503R.string.srl_content_empty);
                super.addView(textView, 0, new LayoutParams(-1, -1));
                this.f39407aw = new C11555a(textView);
                this.f39407aw.mo33270a().setPadding(a, a, a, a);
            }
            View findViewById = findViewById(this.f39426q);
            View findViewById2 = findViewById(this.f39427r);
            this.f39407aw.mo33262a(this.f39389ae);
            this.f39407aw.mo33261a(this.f39363P);
            this.f39407aw.mo33263a(this.f39410az, findViewById, findViewById2);
            if (this.f39411b != 0) {
                m33414a(RefreshState.None);
                AbstractC11531e eVar = this.f39407aw;
                this.f39411b = 0;
                eVar.mo33268a(0, this.f39428s, this.f39429t);
            }
        }
        int[] iArr = this.f39348A;
        if (iArr != null) {
            AbstractC11534h hVar3 = this.f39405au;
            if (hVar3 != null) {
                hVar3.setPrimaryColors(iArr);
            }
            AbstractC11534h hVar4 = this.f39406av;
            if (hVar4 != null) {
                hVar4.setPrimaryColors(this.f39348A);
            }
        }
        AbstractC11531e eVar2 = this.f39407aw;
        if (eVar2 != null) {
            super.bringChildToFront(eVar2.mo33270a());
        }
        AbstractC11534h hVar5 = this.f39405au;
        if (hVar5 != null && hVar5.getSpinnerStyle().f39525h) {
            super.bringChildToFront(this.f39405au.getView());
        }
        AbstractC11534h hVar6 = this.f39406av;
        if (hVar6 != null && hVar6.getSpinnerStyle().f39525h) {
            super.bringChildToFront(this.f39406av.getView());
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z = isInEditMode() && this.f39356I;
        int childCount = super.getChildCount();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = super.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt.getTag(C11503R.string.srl_component_falsify) != childAt) {
                AbstractC11534h hVar = this.f39405au;
                if (hVar != null && hVar.getView() == childAt) {
                    View view = this.f39405au.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f39347aM;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                    int i9 = this.f39395ak;
                    if (this.f39396al.f39516m < C11548a.f39509g.f39516m) {
                        if (layoutParams.height > 0) {
                            i9 = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                            if (this.f39396al.m33303a(C11548a.f39507e)) {
                                this.f39395ak = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                this.f39396al = C11548a.f39507e;
                            }
                        } else if (layoutParams.height == -2 && (this.f39405au.getSpinnerStyle() != C11549b.f39522e || !this.f39396al.f39517n)) {
                            int max = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                            view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE));
                            int measuredHeight = view.getMeasuredHeight();
                            if (measuredHeight > 0) {
                                if (measuredHeight != max && this.f39396al.m33303a(C11548a.f39505c)) {
                                    this.f39395ak = measuredHeight + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                    this.f39396al = C11548a.f39505c;
                                }
                                i9 = -1;
                            }
                        }
                    }
                    if (this.f39405au.getSpinnerStyle() == C11549b.f39522e) {
                        i9 = View.MeasureSpec.getSize(i2);
                        i6 = -1;
                        i5 = 0;
                    } else {
                        if (!this.f39405au.getSpinnerStyle().f39526i || z) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                            i9 = Math.max(0, m33413a(this.f39349B) ? this.f39411b : 0);
                        }
                        i6 = -1;
                    }
                    if (i9 != i6) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((i9 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, i5), 1073741824));
                    }
                    if (!this.f39396al.f39517n) {
                        this.f39396al = this.f39396al.m33302b();
                        AbstractC11534h hVar2 = this.f39405au;
                        AbstractC11535i iVar = this.f39410az;
                        int i10 = this.f39395ak;
                        hVar2.mo33248a(iVar, i10, (int) (this.f39401aq * i10));
                    }
                    if (z && m33413a(this.f39349B)) {
                        i7 += view.getMeasuredHeight();
                    }
                }
                AbstractC11534h hVar3 = this.f39406av;
                if (hVar3 != null && hVar3.getView() == childAt) {
                    View view2 = this.f39406av.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f39347aM;
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width);
                    int i11 = this.f39397am;
                    if (this.f39398an.f39516m < C11548a.f39509g.f39516m) {
                        if (layoutParams2.height > 0) {
                            i11 = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                            if (this.f39398an.m33303a(C11548a.f39507e)) {
                                this.f39397am = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                this.f39398an = C11548a.f39507e;
                            }
                        } else if (layoutParams2.height == -2 && (this.f39406av.getSpinnerStyle() != C11549b.f39522e || !this.f39398an.f39517n)) {
                            int max2 = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(max2, Integer.MIN_VALUE));
                            int measuredHeight2 = view2.getMeasuredHeight();
                            if (measuredHeight2 > 0) {
                                if (measuredHeight2 != max2 && this.f39398an.m33303a(C11548a.f39505c)) {
                                    this.f39397am = measuredHeight2 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                    this.f39398an = C11548a.f39505c;
                                }
                                i11 = -1;
                            }
                        }
                    }
                    if (this.f39406av.getSpinnerStyle() == C11549b.f39522e) {
                        i11 = View.MeasureSpec.getSize(i2);
                        i4 = -1;
                        i3 = 0;
                    } else {
                        if (!this.f39406av.getSpinnerStyle().f39526i || z) {
                            i3 = 0;
                        } else {
                            i3 = 0;
                            i11 = Math.max(0, m33413a(this.f39350C) ? -this.f39411b : 0);
                        }
                        i4 = -1;
                    }
                    if (i11 != i4) {
                        view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((i11 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i3), 1073741824));
                    }
                    if (!this.f39398an.f39517n) {
                        this.f39398an = this.f39398an.m33302b();
                        AbstractC11534h hVar4 = this.f39406av;
                        AbstractC11535i iVar2 = this.f39410az;
                        int i12 = this.f39397am;
                        hVar4.mo33248a(iVar2, i12, (int) (this.f39402ar * i12));
                    }
                    if (z && m33413a(this.f39350C)) {
                        i7 += view2.getMeasuredHeight();
                    }
                }
                AbstractC11531e eVar = this.f39407aw;
                if (eVar != null && eVar.mo33270a() == childAt) {
                    View a = this.f39407aw.mo33270a();
                    ViewGroup.LayoutParams layoutParams3 = a.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f39347aM;
                    a.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin + ((!z || !(this.f39405au != null && m33413a(this.f39349B) && m33412a(this.f39353F, this.f39405au))) ? 0 : this.f39395ak) + ((!z || !(this.f39406av != null && m33413a(this.f39350C) && m33412a(this.f39354G, this.f39406av))) ? 0 : this.f39397am), layoutParams3.height));
                    i7 += a.getMeasuredHeight();
                }
            }
        }
        super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i), View.resolveSize(i7, i2));
        this.f39419j = getMeasuredWidth() / 2.0f;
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
            if (!(childAt.getVisibility() == 8 || childAt.getTag(C11503R.string.srl_component_falsify) == childAt)) {
                AbstractC11531e eVar = this.f39407aw;
                boolean z2 = true;
                if (eVar != null && eVar.mo33270a() == childAt) {
                    boolean z3 = isInEditMode() && this.f39356I && m33413a(this.f39349B) && this.f39405au != null;
                    View a = this.f39407aw.mo33270a();
                    ViewGroup.LayoutParams layoutParams = a.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f39347aM;
                    int i7 = marginLayoutParams.leftMargin + paddingLeft;
                    int i8 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = a.getMeasuredWidth() + i7;
                    int measuredHeight = a.getMeasuredHeight() + i8;
                    if (z3 && m33412a(this.f39353F, this.f39405au)) {
                        int i9 = this.f39395ak;
                        i8 += i9;
                        measuredHeight += i9;
                    }
                    a.layout(i7, i8, measuredWidth, measuredHeight);
                }
                AbstractC11534h hVar = this.f39405au;
                if (hVar != null && hVar.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.f39356I && m33413a(this.f39349B);
                    View view = this.f39405au.getView();
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f39347aM;
                    int i10 = marginLayoutParams2.leftMargin;
                    int i11 = marginLayoutParams2.topMargin + this.f39399ao;
                    int measuredWidth2 = view.getMeasuredWidth() + i10;
                    int measuredHeight2 = view.getMeasuredHeight() + i11;
                    if (!z4 && this.f39405au.getSpinnerStyle() == C11549b.f39518a) {
                        int i12 = this.f39395ak;
                        i11 -= i12;
                        measuredHeight2 -= i12;
                    }
                    view.layout(i10, i11, measuredWidth2, measuredHeight2);
                }
                AbstractC11534h hVar2 = this.f39406av;
                if (hVar2 != null && hVar2.getView() == childAt) {
                    if (!isInEditMode() || !this.f39356I || !m33413a(this.f39350C)) {
                        z2 = false;
                    }
                    View view2 = this.f39406av.getView();
                    ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f39347aM;
                    C11549b spinnerStyle = this.f39406av.getSpinnerStyle();
                    int i13 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.f39400ap;
                    if (this.f39367T && this.f39368U && this.f39355H && this.f39407aw != null && this.f39406av.getSpinnerStyle() == C11549b.f39518a && m33413a(this.f39350C)) {
                        View a2 = this.f39407aw.mo33270a();
                        ViewGroup.LayoutParams layoutParams4 = a2.getLayoutParams();
                        measuredHeight3 = a2.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == C11549b.f39522e) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.f39400ap;
                    } else {
                        if (z2 || spinnerStyle == C11549b.f39521d || spinnerStyle == C11549b.f39520c) {
                            i5 = this.f39397am;
                        } else if (spinnerStyle.f39526i && this.f39411b < 0) {
                            i5 = Math.max(m33413a(this.f39350C) ? -this.f39411b : 0, 0);
                        }
                        measuredHeight3 -= i5;
                    }
                    view2.layout(i13, measuredHeight3, view2.getMeasuredWidth() + i13, view2.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f39379aH = false;
        this.f39410az.mo33397a(0, true);
        m33414a(RefreshState.None);
        Handler handler = this.f39409ay;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f39369V = true;
        this.f39383aP = null;
        ValueAnimator valueAnimator = this.f39384aQ;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f39384aQ.removeAllUpdateListeners();
            this.f39384aQ.setDuration(0L);
            this.f39384aQ.cancel();
            this.f39384aQ = null;
        }
        this.f39380aI = false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        AbstractC11531e eVar = this.f39407aw;
        View a = eVar != null ? eVar.mo33270a() : null;
        AbstractC11534h hVar = this.f39405au;
        if (hVar != null && hVar.getView() == view) {
            if (!m33413a(this.f39349B) || (!this.f39356I && isInEditMode())) {
                return true;
            }
            if (a != null) {
                int max = Math.max(a.getTop() + a.getPaddingTop() + this.f39411b, view.getTop());
                int i = this.f39375aD;
                if (!(i == 0 || (paint2 = this.f39408ax) == null)) {
                    paint2.setColor(i);
                    if (this.f39405au.getSpinnerStyle().f39526i) {
                        max = view.getBottom();
                    } else if (this.f39405au.getSpinnerStyle() == C11549b.f39518a) {
                        max = view.getBottom() + this.f39411b;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), max, this.f39408ax);
                }
                if ((this.f39351D && this.f39405au.getSpinnerStyle() == C11549b.f39520c) || this.f39405au.getSpinnerStyle().f39526i) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        AbstractC11534h hVar2 = this.f39406av;
        if (hVar2 != null && hVar2.getView() == view) {
            if (!m33413a(this.f39350C) || (!this.f39356I && isInEditMode())) {
                return true;
            }
            if (a != null) {
                int min = Math.min((a.getBottom() - a.getPaddingBottom()) + this.f39411b, view.getBottom());
                int i2 = this.f39376aE;
                if (!(i2 == 0 || (paint = this.f39408ax) == null)) {
                    paint.setColor(i2);
                    if (this.f39406av.getSpinnerStyle().f39526i) {
                        min = view.getTop();
                    } else if (this.f39406av.getSpinnerStyle() == C11549b.f39518a) {
                        min = view.getTop() + this.f39411b;
                    }
                    canvas.drawRect(0.0f, min, getWidth(), view.getBottom(), this.f39408ax);
                }
                if ((this.f39352E && this.f39406av.getSpinnerStyle() == C11549b.f39520c) || this.f39406av.getSpinnerStyle().f39526i) {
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
        this.f39433x.getCurrY();
        if (this.f39433x.computeScrollOffset()) {
            int finalY = this.f39433x.getFinalY();
            if ((finalY >= 0 || ((!this.f39349B && !this.f39358K) || !this.f39407aw.mo33258c())) && (finalY <= 0 || ((!this.f39350C && !this.f39358K) || !this.f39407aw.mo33257d()))) {
                this.f39381aN = true;
                invalidate();
                return;
            }
            if (this.f39381aN) {
                if (Build.VERSION.SDK_INT >= 14) {
                    f = finalY > 0 ? -this.f39433x.getCurrVelocity() : this.f39433x.getCurrVelocity();
                } else {
                    f = ((this.f39433x.getCurrY() - finalY) * 1.0f) / Math.max(this.f39433x.getDuration() - this.f39433x.timePassed(), 1);
                }
                m33411b(f);
            }
            this.f39433x.forceFinished(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0114, code lost:
        if (r6 != 3) goto L226;
     */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02bc  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r23) {
        /*
            Method dump skipped, instructions count: 887
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        View b = this.f39407aw.mo33259b();
        if ((Build.VERSION.SDK_INT >= 21 || !(b instanceof AbsListView)) && ViewCompat.isNestedScrollingEnabled(b)) {
            this.f39425p = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: a */
    protected boolean m33418a(float f) {
        if (f == 0.0f) {
            f = this.f39432w;
        }
        if (Build.VERSION.SDK_INT > 27 && this.f39407aw != null) {
            getScaleY();
            View a = this.f39407aw.mo33270a();
            if (getScaleY() == -1.0f && a.getScaleY() == -1.0f) {
                f = -f;
            }
        }
        if (Math.abs(f) > this.f39430u) {
            if (this.f39411b * f < 0.0f) {
                if (this.f39372aA == RefreshState.Refreshing || this.f39372aA == RefreshState.Loading || (this.f39411b < 0 && this.f39367T)) {
                    this.f39383aP = new RunnableC11523b(f).m33404a();
                    return true;
                } else if (this.f39372aA.isReleaseToOpening) {
                    return true;
                }
            }
            if ((f < 0.0f && ((this.f39357J && (this.f39350C || this.f39358K)) || ((this.f39372aA == RefreshState.Loading && this.f39411b >= 0) || (this.f39359L && m33413a(this.f39350C))))) || (f > 0.0f && ((this.f39357J && this.f39349B) || this.f39358K || (this.f39372aA == RefreshState.Refreshing && this.f39411b <= 0)))) {
                this.f39381aN = false;
                this.f39433x.fling(0, 0, 0, (int) (-f), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.f39433x.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    /* renamed from: a */
    protected boolean m33417a(int i) {
        if (i == 0) {
            if (this.f39384aQ != null) {
                if (this.f39372aA.isFinishing || this.f39372aA == RefreshState.TwoLevelReleased || this.f39372aA == RefreshState.RefreshReleased || this.f39372aA == RefreshState.LoadReleased) {
                    return true;
                }
                if (this.f39372aA == RefreshState.PullDownCanceled) {
                    this.f39410az.mo33393a(RefreshState.PullDownToRefresh);
                } else if (this.f39372aA == RefreshState.PullUpCanceled) {
                    this.f39410az.mo33393a(RefreshState.PullUpToLoad);
                }
                this.f39384aQ.setDuration(0L);
                this.f39384aQ.cancel();
                this.f39384aQ = null;
            }
            this.f39383aP = null;
        }
        return this.f39384aQ != null;
    }

    /* renamed from: a */
    protected void m33414a(RefreshState refreshState) {
        RefreshState refreshState2 = this.f39372aA;
        if (refreshState2 != refreshState) {
            this.f39372aA = refreshState;
            this.f39373aB = refreshState;
            AbstractC11534h hVar = this.f39405au;
            AbstractC11534h hVar2 = this.f39406av;
            AbstractC11540c cVar = this.f39388ad;
            if (hVar != null) {
                hVar.mo33252a(this, refreshState2, refreshState);
            }
            if (hVar2 != null) {
                hVar2.mo33252a(this, refreshState2, refreshState);
            }
            if (cVar != null) {
                cVar.mo33252a(this, refreshState2, refreshState);
            }
            if (refreshState == RefreshState.LoadFinish) {
                this.f39380aI = false;
            }
        } else if (this.f39373aB != refreshState2) {
            this.f39373aB = refreshState2;
        }
    }

    protected void setStateDirectLoading(boolean z) {
        if (this.f39372aA != RefreshState.Loading) {
            this.f39374aC = System.currentTimeMillis();
            this.f39380aI = true;
            m33414a(RefreshState.Loading);
            AbstractC11539b bVar = this.f39387ac;
            if (bVar != null) {
                if (z) {
                    bVar.onLoadMore(this);
                }
            } else if (this.f39388ad == null) {
                mo33361d(2000);
            }
            AbstractC11534h hVar = this.f39406av;
            if (hVar != null) {
                int i = this.f39397am;
                hVar.mo33241b(this, i, (int) (this.f39402ar * i));
            }
            AbstractC11540c cVar = this.f39388ad;
            if (cVar != null && (this.f39406av instanceof AbstractC11532f)) {
                if (z) {
                    cVar.onLoadMore(this);
                }
                int i2 = this.f39397am;
                this.f39388ad.mo33319b((AbstractC11532f) this.f39406av, i2, (int) (this.f39402ar * i2));
            }
        }
    }

    protected void setStateLoading(final boolean z) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout.this.setStateDirectLoading(z);
                }
            }
        };
        m33414a(RefreshState.LoadReleased);
        ValueAnimator a = this.f39410az.mo33398a(-this.f39397am);
        if (a != null) {
            a.addListener(animatorListenerAdapter);
        }
        AbstractC11534h hVar = this.f39406av;
        if (hVar != null) {
            int i = this.f39397am;
            hVar.mo33247a(this, i, (int) (this.f39402ar * i));
        }
        AbstractC11540c cVar = this.f39388ad;
        if (cVar != null) {
            AbstractC11534h hVar2 = this.f39406av;
            if (hVar2 instanceof AbstractC11532f) {
                int i2 = this.f39397am;
                cVar.mo33325a((AbstractC11532f) hVar2, i2, (int) (this.f39402ar * i2));
            }
        }
        if (a == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    protected void setStateRefreshing(final boolean z) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout.this.f39374aC = System.currentTimeMillis();
                    SmartRefreshLayout.this.m33414a(RefreshState.Refreshing);
                    if (SmartRefreshLayout.this.f39386ab != null) {
                        if (z) {
                            SmartRefreshLayout.this.f39386ab.onRefresh(SmartRefreshLayout.this);
                        }
                    } else if (SmartRefreshLayout.this.f39388ad == null) {
                        SmartRefreshLayout.this.mo33365c(3000);
                    }
                    if (SmartRefreshLayout.this.f39405au != null) {
                        AbstractC11534h hVar = SmartRefreshLayout.this.f39405au;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        hVar.mo33241b(smartRefreshLayout, smartRefreshLayout.f39395ak, (int) (SmartRefreshLayout.this.f39401aq * SmartRefreshLayout.this.f39395ak));
                    }
                    if (SmartRefreshLayout.this.f39388ad != null && (SmartRefreshLayout.this.f39405au instanceof AbstractC11533g)) {
                        if (z) {
                            SmartRefreshLayout.this.f39388ad.onRefresh(SmartRefreshLayout.this);
                        }
                        SmartRefreshLayout.this.f39388ad.mo33318b((AbstractC11533g) SmartRefreshLayout.this.f39405au, SmartRefreshLayout.this.f39395ak, (int) (SmartRefreshLayout.this.f39401aq * SmartRefreshLayout.this.f39395ak));
                    }
                }
            }
        };
        m33414a(RefreshState.RefreshReleased);
        ValueAnimator a = this.f39410az.mo33398a(this.f39395ak);
        if (a != null) {
            a.addListener(animatorListenerAdapter);
        }
        AbstractC11534h hVar = this.f39405au;
        if (hVar != null) {
            int i = this.f39395ak;
            hVar.mo33247a(this, i, (int) (this.f39401aq * i));
        }
        AbstractC11540c cVar = this.f39388ad;
        if (cVar != null) {
            AbstractC11534h hVar2 = this.f39405au;
            if (hVar2 instanceof AbstractC11533g) {
                int i2 = this.f39395ak;
                cVar.mo33322a((AbstractC11533g) hVar2, i2, (int) (this.f39401aq * i2));
            }
        }
        if (a == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    protected void setViceState(RefreshState refreshState) {
        if (this.f39372aA.isDragging && this.f39372aA.isHeader != refreshState.isHeader) {
            m33414a(RefreshState.None);
        }
        if (this.f39373aB != refreshState) {
            this.f39373aB = refreshState;
        }
    }

    /* renamed from: a */
    protected boolean m33412a(boolean z, AbstractC11534h hVar) {
        return z || this.f39360M || hVar == null || hVar.getSpinnerStyle() == C11549b.f39520c;
    }

    /* renamed from: a */
    protected boolean m33413a(boolean z) {
        return z && !this.f39360M;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$b */
    /* loaded from: classes4.dex */
    public class RunnableC11523b implements Runnable {

        /* renamed from: a */
        int f39478a;

        /* renamed from: d */
        float f39481d;

        /* renamed from: b */
        int f39479b = 0;

        /* renamed from: c */
        int f39480c = 10;

        /* renamed from: e */
        float f39482e = 0.98f;

        /* renamed from: f */
        long f39483f = 0;

        /* renamed from: g */
        long f39484g = AnimationUtils.currentAnimationTimeMillis();

        RunnableC11523b(float f) {
            this.f39481d = f;
            this.f39478a = SmartRefreshLayout.this.f39411b;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
            if (r0.m33413a(r0.f39350C) != false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
            if (r0.m33413a(r0.f39350C) != false) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
            if (r10.f39485h.f39411b >= (-r10.f39485h.f39397am)) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0073, code lost:
            if (r10.f39485h.f39411b > r10.f39485h.f39395ak) goto L33;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Runnable m33404a() {
            /*
                Method dump skipped, instructions count: 236
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.RunnableC11523b.m33404a():java.lang.Runnable");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SmartRefreshLayout.this.f39383aP == this && !SmartRefreshLayout.this.f39372aA.isFinishing) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                double d = this.f39481d;
                double pow = Math.pow(this.f39482e, ((float) (currentAnimationTimeMillis - this.f39483f)) / (1000.0f / this.f39480c));
                Double.isNaN(d);
                this.f39481d = (float) (d * pow);
                float f = this.f39481d * ((((float) (currentAnimationTimeMillis - this.f39484g)) * 1.0f) / 1000.0f);
                if (Math.abs(f) > 1.0f) {
                    this.f39484g = currentAnimationTimeMillis;
                    this.f39478a = (int) (this.f39478a + f);
                    if (SmartRefreshLayout.this.f39411b * this.f39478a > 0) {
                        SmartRefreshLayout.this.f39410az.mo33397a(this.f39478a, true);
                        SmartRefreshLayout.this.f39409ay.postDelayed(this, this.f39480c);
                        return;
                    }
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f39383aP = null;
                    smartRefreshLayout.f39410az.mo33397a(0, true);
                    animationInterpolatorC11547b.m33313a(SmartRefreshLayout.this.f39407aw.mo33259b(), (int) (-this.f39481d));
                    if (SmartRefreshLayout.this.f39380aI && f > 0.0f) {
                        SmartRefreshLayout.this.f39380aI = false;
                        return;
                    }
                    return;
                }
                SmartRefreshLayout.this.f39383aP = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$a */
    /* loaded from: classes4.dex */
    public class RunnableC11522a implements Runnable {

        /* renamed from: c */
        int f39473c;

        /* renamed from: f */
        float f39476f;

        /* renamed from: a */
        int f39471a = 0;

        /* renamed from: b */
        int f39472b = 10;

        /* renamed from: e */
        float f39475e = 0.0f;

        /* renamed from: d */
        long f39474d = AnimationUtils.currentAnimationTimeMillis();

        RunnableC11522a(float f, int i) {
            this.f39476f = f;
            this.f39473c = i;
            SmartRefreshLayout.this.f39409ay.postDelayed(this, this.f39472b);
            if (f > 0.0f) {
                SmartRefreshLayout.this.f39410az.mo33393a(RefreshState.PullDownToRefresh);
            } else {
                SmartRefreshLayout.this.f39410az.mo33393a(RefreshState.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            if (SmartRefreshLayout.this.f39383aP == this && !SmartRefreshLayout.this.f39372aA.isFinishing) {
                if (Math.abs(SmartRefreshLayout.this.f39411b) < Math.abs(this.f39473c)) {
                    double d = this.f39476f;
                    this.f39471a = this.f39471a + 1;
                    double pow = Math.pow(0.949999988079071d, i * 2);
                    Double.isNaN(d);
                    this.f39476f = (float) (d * pow);
                } else if (this.f39473c != 0) {
                    double d2 = this.f39476f;
                    this.f39471a = this.f39471a + 1;
                    double pow2 = Math.pow(0.44999998807907104d, i3 * 2);
                    Double.isNaN(d2);
                    this.f39476f = (float) (d2 * pow2);
                } else {
                    double d3 = this.f39476f;
                    this.f39471a = this.f39471a + 1;
                    double pow3 = Math.pow(0.8500000238418579d, i2 * 2);
                    Double.isNaN(d3);
                    this.f39476f = (float) (d3 * pow3);
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float f = this.f39476f * ((((float) (currentAnimationTimeMillis - this.f39474d)) * 1.0f) / 1000.0f);
                if (Math.abs(f) >= 1.0f) {
                    this.f39474d = currentAnimationTimeMillis;
                    this.f39475e += f;
                    SmartRefreshLayout.this.m33409c(this.f39475e);
                    SmartRefreshLayout.this.f39409ay.postDelayed(this, this.f39472b);
                    return;
                }
                if (SmartRefreshLayout.this.f39373aB.isDragging && SmartRefreshLayout.this.f39373aB.isHeader) {
                    SmartRefreshLayout.this.f39410az.mo33393a(RefreshState.PullDownCanceled);
                } else if (SmartRefreshLayout.this.f39373aB.isDragging && SmartRefreshLayout.this.f39373aB.isFooter) {
                    SmartRefreshLayout.this.f39410az.mo33393a(RefreshState.PullUpCanceled);
                }
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f39383aP = null;
                if (Math.abs(smartRefreshLayout.f39411b) >= Math.abs(this.f39473c)) {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    smartRefreshLayout2.m33416a(this.f39473c, 0, smartRefreshLayout2.f39435z, Math.min(Math.max((int) animationInterpolatorC11547b.m33315a(Math.abs(SmartRefreshLayout.this.f39411b - this.f39473c)), 30), 100) * 10);
                }
            }
        }
    }

    /* renamed from: a */
    protected ValueAnimator m33416a(int i, int i2, Interpolator interpolator, int i3) {
        if (this.f39411b == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.f39384aQ;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.f39384aQ.cancel();
            this.f39384aQ = null;
        }
        this.f39383aP = null;
        this.f39384aQ = ValueAnimator.ofInt(this.f39411b, i);
        this.f39384aQ.setDuration(i3);
        this.f39384aQ.setInterpolator(interpolator);
        this.f39384aQ.addListener(new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f39384aQ = null;
                    if (smartRefreshLayout.f39411b == 0 && SmartRefreshLayout.this.f39372aA != RefreshState.None && !SmartRefreshLayout.this.f39372aA.isOpening && !SmartRefreshLayout.this.f39372aA.isDragging) {
                        SmartRefreshLayout.this.m33414a(RefreshState.None);
                    } else if (SmartRefreshLayout.this.f39372aA != SmartRefreshLayout.this.f39373aB) {
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.setViceState(smartRefreshLayout2.f39372aA);
                    }
                }
            }
        });
        this.f39384aQ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                if (SmartRefreshLayout.this.f39384aQ != null) {
                    SmartRefreshLayout.this.f39410az.mo33397a(((Integer) valueAnimator2.getAnimatedValue()).intValue(), false);
                }
            }
        });
        this.f39384aQ.setStartDelay(i2);
        this.f39384aQ.start();
        return this.f39384aQ;
    }

    /* renamed from: b */
    protected void m33411b(float f) {
        if (this.f39384aQ != null) {
            return;
        }
        if (f > 0.0f && (this.f39372aA == RefreshState.Refreshing || this.f39372aA == RefreshState.TwoLevel)) {
            this.f39383aP = new RunnableC11522a(f, this.f39395ak);
        } else if (f < 0.0f && (this.f39372aA == RefreshState.Loading || ((this.f39355H && this.f39367T && this.f39368U && m33413a(this.f39350C)) || (this.f39359L && !this.f39367T && m33413a(this.f39350C) && this.f39372aA != RefreshState.Refreshing)))) {
            this.f39383aP = new RunnableC11522a(f, -this.f39397am);
        } else if (this.f39411b == 0 && this.f39357J) {
            this.f39383aP = new RunnableC11522a(f, 0);
        }
    }

    /* renamed from: a */
    protected void m33419a() {
        if (this.f39372aA == RefreshState.TwoLevel) {
            if (this.f39432w > -1000 && this.f39411b > getMeasuredHeight() / 2) {
                ValueAnimator a = this.f39410az.mo33398a(getMeasuredHeight());
                if (a != null) {
                    a.setDuration(this.f39414e);
                }
            } else if (this.f39423n) {
                this.f39410az.mo33388c();
            }
        } else if (this.f39372aA == RefreshState.Loading || (this.f39355H && this.f39367T && this.f39368U && this.f39411b < 0 && m33413a(this.f39350C))) {
            int i = this.f39411b;
            int i2 = this.f39397am;
            if (i < (-i2)) {
                this.f39410az.mo33398a(-i2);
            } else if (i > 0) {
                this.f39410az.mo33398a(0);
            }
        } else if (this.f39372aA == RefreshState.Refreshing) {
            int i3 = this.f39411b;
            int i4 = this.f39395ak;
            if (i3 > i4) {
                this.f39410az.mo33398a(i4);
            } else if (i3 < 0) {
                this.f39410az.mo33398a(0);
            }
        } else if (this.f39372aA == RefreshState.PullDownToRefresh) {
            this.f39410az.mo33393a(RefreshState.PullDownCanceled);
        } else if (this.f39372aA == RefreshState.PullUpToLoad) {
            this.f39410az.mo33393a(RefreshState.PullUpCanceled);
        } else if (this.f39372aA == RefreshState.ReleaseToRefresh) {
            this.f39410az.mo33393a(RefreshState.Refreshing);
        } else if (this.f39372aA == RefreshState.ReleaseToLoad) {
            this.f39410az.mo33393a(RefreshState.Loading);
        } else if (this.f39372aA == RefreshState.ReleaseToTwoLevel) {
            this.f39410az.mo33393a(RefreshState.TwoLevelReleased);
        } else if (this.f39372aA == RefreshState.RefreshReleased) {
            if (this.f39384aQ == null) {
                this.f39410az.mo33398a(this.f39395ak);
            }
        } else if (this.f39372aA == RefreshState.LoadReleased) {
            if (this.f39384aQ == null) {
                this.f39410az.mo33398a(-this.f39397am);
            }
        } else if (this.f39411b != 0) {
            this.f39410az.mo33398a(0);
        }
    }

    /* renamed from: c */
    protected void m33409c(float f) {
        float f2 = (!this.f39391ag || this.f39363P || f >= 0.0f || this.f39407aw.mo33257d()) ? f : 0.0f;
        if (f2 > this.f39416g * 5 && getTag() == null) {
            float f3 = this.f39420k;
            int i = this.f39416g;
            if (f3 < i / 6.0f && this.f39419j < i / 16.0f) {
                Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                setTag("你这么死拉，臣妾做不到啊！");
            }
        }
        if (this.f39372aA == RefreshState.TwoLevel && f2 > 0.0f) {
            this.f39410az.mo33397a(Math.min((int) f2, getMeasuredHeight()), true);
        } else if (this.f39372aA == RefreshState.Refreshing && f2 >= 0.0f) {
            int i2 = this.f39395ak;
            if (f2 < i2) {
                this.f39410az.mo33397a((int) f2, true);
            } else {
                double d = (this.f39401aq - 1.0f) * i2;
                int max = Math.max((this.f39416g * 4) / 3, getHeight());
                int i3 = this.f39395ak;
                double d2 = max - i3;
                double max2 = Math.max(0.0f, (f2 - i3) * this.f39421l);
                Double.isNaN(max2);
                double d3 = -max2;
                if (d2 == 0.0d) {
                    d2 = 1.0d;
                }
                Double.isNaN(d);
                this.f39410az.mo33397a(((int) Math.min(d * (1.0d - Math.pow(100.0d, d3 / d2)), max2)) + this.f39395ak, true);
            }
        } else if (f2 < 0.0f && (this.f39372aA == RefreshState.Loading || ((this.f39355H && this.f39367T && this.f39368U && m33413a(this.f39350C)) || (this.f39359L && !this.f39367T && m33413a(this.f39350C))))) {
            int i4 = this.f39397am;
            if (f2 > (-i4)) {
                this.f39410az.mo33397a((int) f2, true);
            } else {
                double d4 = (this.f39402ar - 1.0f) * i4;
                int max3 = Math.max((this.f39416g * 4) / 3, getHeight());
                int i5 = this.f39397am;
                double d5 = max3 - i5;
                double d6 = -Math.min(0.0f, (i5 + f2) * this.f39421l);
                Double.isNaN(d6);
                double d7 = -d6;
                if (d5 == 0.0d) {
                    d5 = 1.0d;
                }
                Double.isNaN(d4);
                this.f39410az.mo33397a(((int) (-Math.min(d4 * (1.0d - Math.pow(100.0d, d7 / d5)), d6))) - this.f39397am, true);
            }
        } else if (f2 >= 0.0f) {
            double d8 = this.f39401aq * this.f39395ak;
            double max4 = Math.max(this.f39416g / 2, getHeight());
            double max5 = Math.max(0.0f, this.f39421l * f2);
            Double.isNaN(max5);
            double d9 = -max5;
            if (max4 == 0.0d) {
                max4 = 1.0d;
            }
            Double.isNaN(d8);
            this.f39410az.mo33397a((int) Math.min(d8 * (1.0d - Math.pow(100.0d, d9 / max4)), max5), true);
        } else {
            double d10 = this.f39402ar * this.f39397am;
            double max6 = Math.max(this.f39416g / 2, getHeight());
            double d11 = -Math.min(0.0f, this.f39421l * f2);
            Double.isNaN(d11);
            double d12 = -d11;
            if (max6 == 0.0d) {
                max6 = 1.0d;
            }
            Double.isNaN(d10);
            this.f39410az.mo33397a((int) (-Math.min(d10 * (1.0d - Math.pow(100.0d, d12 / max6)), d11)), true);
        }
        if (this.f39359L && !this.f39367T && m33413a(this.f39350C) && f2 < 0.0f && this.f39372aA != RefreshState.Refreshing && this.f39372aA != RefreshState.Loading && this.f39372aA != RefreshState.LoadFinish) {
            if (this.f39366S) {
                this.f39383aP = null;
                this.f39410az.mo33398a(-this.f39397am);
            }
            setStateDirectLoading(false);
            this.f39409ay.postDelayed(new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.6
                @Override // java.lang.Runnable
                public void run() {
                    if (SmartRefreshLayout.this.f39387ac != null) {
                        SmartRefreshLayout.this.f39387ac.onLoadMore(SmartRefreshLayout.this);
                    } else if (SmartRefreshLayout.this.f39388ad == null) {
                        SmartRefreshLayout.this.mo33361d(2000);
                    }
                    AbstractC11540c cVar = SmartRefreshLayout.this.f39388ad;
                    if (cVar != null) {
                        cVar.onLoadMore(SmartRefreshLayout.this);
                    }
                }
            }, this.f39415f);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* loaded from: classes4.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f39469a;

        /* renamed from: b */
        public C11549b f39470b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f39469a = 0;
            this.f39470b = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C11503R.styleable.SmartRefreshLayout_Layout);
            this.f39469a = obtainStyledAttributes.getColor(C11503R.styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.f39469a);
            if (obtainStyledAttributes.hasValue(C11503R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle)) {
                this.f39470b = C11549b.f39523f[obtainStyledAttributes.getInt(C11503R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, C11549b.f39518a.f39524g)];
            }
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f39469a = 0;
            this.f39470b = null;
        }
    }

    @Override // android.view.ViewGroup, android.support.p019v4.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f39394aj.getNestedScrollAxes();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p019v4.view.NestedScrollingParent
    public boolean onStartNestedScroll(@AbstractC0208af View view, @AbstractC0208af View view2, int i) {
        return (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) && (this.f39358K || this.f39349B || this.f39350C);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p019v4.view.NestedScrollingParent
    public void onNestedScrollAccepted(@AbstractC0208af View view, @AbstractC0208af View view2, int i) {
        this.f39394aj.onNestedScrollAccepted(view, view2, i);
        this.f39393ai.startNestedScroll(i & 2);
        this.f39390af = this.f39411b;
        this.f39391ag = true;
        m33417a(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p019v4.view.NestedScrollingParent
    public void onNestedPreScroll(@AbstractC0208af View view, int i, int i2, @AbstractC0208af int[] iArr) {
        int i3;
        int i4 = this.f39390af;
        if (i2 * i4 > 0) {
            if (Math.abs(i2) > Math.abs(this.f39390af)) {
                i3 = this.f39390af;
                this.f39390af = 0;
            } else {
                this.f39390af -= i2;
                i3 = i2;
            }
            m33409c(this.f39390af);
        } else if (i2 <= 0 || !this.f39380aI) {
            i3 = 0;
        } else {
            this.f39390af = i4 - i2;
            m33409c(this.f39390af);
            i3 = i2;
        }
        this.f39393ai.dispatchNestedPreScroll(i, i2 - i3, iArr, null);
        iArr[1] = iArr[1] + i3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p019v4.view.NestedScrollingParent
    public void onNestedScroll(@AbstractC0208af View view, int i, int i2, int i3, int i4) {
        AbstractC11537k kVar;
        AbstractC11537k kVar2;
        boolean dispatchNestedScroll = this.f39393ai.dispatchNestedScroll(i, i2, i3, i4, this.f39392ah);
        int i5 = i4 + this.f39392ah[1];
        if ((i5 < 0 && ((this.f39349B || this.f39358K) && (this.f39390af != 0 || (kVar2 = this.f39389ae) == null || kVar2.mo33256a(this.f39407aw.mo33270a())))) || (i5 > 0 && ((this.f39350C || this.f39358K) && (this.f39390af != 0 || (kVar = this.f39389ae) == null || kVar.mo33255b(this.f39407aw.mo33270a()))))) {
            if (this.f39373aB == RefreshState.None || this.f39373aB.isOpening) {
                this.f39410az.mo33393a(i5 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
                if (!dispatchNestedScroll) {
                    ViewParent parent = getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            int i6 = this.f39390af - i5;
            this.f39390af = i6;
            m33409c(i6);
        }
        if (this.f39380aI && i2 < 0) {
            this.f39380aI = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p019v4.view.NestedScrollingParent
    public boolean onNestedPreFling(@AbstractC0208af View view, float f, float f2) {
        return (this.f39380aI && f2 > 0.0f) || m33418a(-f2) || this.f39393ai.dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p019v4.view.NestedScrollingParent
    public boolean onNestedFling(@AbstractC0208af View view, float f, float f2, boolean z) {
        return this.f39393ai.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p019v4.view.NestedScrollingParent
    public void onStopNestedScroll(@AbstractC0208af View view) {
        this.f39394aj.onStopNestedScroll(view);
        this.f39391ag = false;
        this.f39390af = 0;
        m33419a();
        this.f39393ai.stopNestedScroll();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f39364Q = z;
        this.f39393ai.setNestedScrollingEnabled(z);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f39364Q && (this.f39358K || this.f39349B || this.f39350C);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: d */
    public AbstractC11536j mo33362d(float f) {
        int a = animationInterpolatorC11547b.m33316a(f);
        if (a != this.f39395ak && this.f39396al.m33303a(C11548a.f39512j)) {
            this.f39395ak = a;
            if (this.f39405au == null || !this.f39379aH || !this.f39396al.f39517n) {
                this.f39396al = C11548a.f39511i;
            } else {
                C11549b spinnerStyle = this.f39405au.getSpinnerStyle();
                if (spinnerStyle != C11549b.f39522e && !spinnerStyle.f39526i) {
                    View view = this.f39405au.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f39347aM;
                    int i = 0;
                    view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((this.f39395ak - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                    int i2 = marginLayoutParams.leftMargin;
                    int i3 = marginLayoutParams.topMargin + this.f39399ao;
                    if (spinnerStyle == C11549b.f39518a) {
                        i = this.f39395ak;
                    }
                    int i4 = i3 - i;
                    view.layout(i2, i4, view.getMeasuredWidth() + i2, view.getMeasuredHeight() + i4);
                }
                this.f39396al = C11548a.f39512j;
                AbstractC11534h hVar = this.f39405au;
                AbstractC11535i iVar = this.f39410az;
                int i5 = this.f39395ak;
                hVar.mo33248a(iVar, i5, (int) (this.f39401aq * i5));
            }
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: e */
    public AbstractC11536j mo33358e(float f) {
        int a = animationInterpolatorC11547b.m33316a(f);
        if (a != this.f39397am && this.f39398an.m33303a(C11548a.f39512j)) {
            this.f39397am = a;
            if (this.f39406av == null || !this.f39379aH || !this.f39398an.f39517n) {
                this.f39398an = C11548a.f39511i;
            } else {
                C11549b spinnerStyle = this.f39406av.getSpinnerStyle();
                if (spinnerStyle != C11549b.f39522e && !spinnerStyle.f39526i) {
                    View view = this.f39406av.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f39347aM;
                    int i = 0;
                    view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((this.f39397am - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                    int i2 = marginLayoutParams.leftMargin;
                    int measuredHeight = (marginLayoutParams.topMargin + getMeasuredHeight()) - this.f39400ap;
                    if (spinnerStyle != C11549b.f39518a) {
                        i = this.f39397am;
                    }
                    int i3 = measuredHeight - i;
                    view.layout(i2, i3, view.getMeasuredWidth() + i2, view.getMeasuredHeight() + i3);
                }
                this.f39398an = C11548a.f39512j;
                AbstractC11534h hVar = this.f39406av;
                AbstractC11535i iVar = this.f39410az;
                int i4 = this.f39397am;
                hVar.mo33248a(iVar, i4, (int) (this.f39402ar * i4));
            }
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: f */
    public AbstractC11536j mo33354f(float f) {
        this.f39399ao = animationInterpolatorC11547b.m33316a(f);
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: g */
    public AbstractC11536j mo33351g(float f) {
        this.f39400ap = animationInterpolatorC11547b.m33316a(f);
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: h */
    public AbstractC11536j mo33348h(float f) {
        this.f39421l = f;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: i */
    public AbstractC11536j mo33345i(float f) {
        this.f39401aq = f;
        AbstractC11534h hVar = this.f39405au;
        if (hVar == null || !this.f39379aH) {
            this.f39396al = this.f39396al.m33304a();
        } else {
            AbstractC11535i iVar = this.f39410az;
            int i = this.f39395ak;
            hVar.mo33248a(iVar, i, (int) (this.f39401aq * i));
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: j */
    public AbstractC11536j mo33342j(float f) {
        this.f39402ar = f;
        AbstractC11534h hVar = this.f39406av;
        if (hVar == null || !this.f39379aH) {
            this.f39398an = this.f39398an.m33304a();
        } else {
            AbstractC11535i iVar = this.f39410az;
            int i = this.f39397am;
            hVar.mo33248a(iVar, i, (int) (i * this.f39402ar));
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: k */
    public AbstractC11536j mo33339k(float f) {
        this.f39403as = f;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: l */
    public AbstractC11536j mo33337l(float f) {
        this.f39404at = f;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public AbstractC11536j mo33382a(@AbstractC0208af Interpolator interpolator) {
        this.f39435z = interpolator;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: b */
    public AbstractC11536j mo33370b(int i) {
        this.f39415f = i;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: b */
    public AbstractC11536j mo33368b(boolean z) {
        this.f39369V = true;
        this.f39350C = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: c */
    public AbstractC11536j mo33364c(boolean z) {
        this.f39349B = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: d */
    public AbstractC11536j mo33360d(boolean z) {
        this.f39353F = z;
        this.f39370W = true;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: e */
    public AbstractC11536j mo33356e(boolean z) {
        this.f39354G = z;
        this.f39385aa = true;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: f */
    public AbstractC11536j mo33353f(boolean z) {
        this.f39359L = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: g */
    public AbstractC11536j mo33350g(boolean z) {
        this.f39357J = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: h */
    public AbstractC11536j mo33347h(boolean z) {
        this.f39360M = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: i */
    public AbstractC11536j mo33344i(boolean z) {
        this.f39361N = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: j */
    public AbstractC11536j mo33341j(boolean z) {
        this.f39362O = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: k */
    public AbstractC11536j mo33338k(boolean z) {
        this.f39363P = z;
        AbstractC11531e eVar = this.f39407aw;
        if (eVar != null) {
            eVar.mo33261a(z);
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: l */
    public AbstractC11536j mo33336l(boolean z) {
        this.f39358K = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    @Deprecated
    /* renamed from: m */
    public AbstractC11536j mo33335m(boolean z) {
        this.f39355H = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: n */
    public AbstractC11536j mo33334n(boolean z) {
        this.f39355H = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: o */
    public AbstractC11536j mo33333o(boolean z) {
        this.f39351D = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: p */
    public AbstractC11536j mo33332p(boolean z) {
        this.f39352E = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: q */
    public AbstractC11536j mo33331q(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: r */
    public AbstractC11536j mo33330r(boolean z) {
        this.f39365R = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: s */
    public AbstractC11536j mo33329s(boolean z) {
        this.f39366S = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public AbstractC11536j mo33379a(@AbstractC0208af AbstractC11533g gVar) {
        return mo33378a(gVar, 0, 0);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public AbstractC11536j mo33378a(@AbstractC0208af AbstractC11533g gVar, int i, int i2) {
        AbstractC11534h hVar;
        AbstractC11534h hVar2 = this.f39405au;
        if (hVar2 != null) {
            super.removeView(hVar2.getView());
        }
        this.f39405au = gVar;
        this.f39375aD = 0;
        this.f39377aF = false;
        this.f39396al = this.f39396al.m33304a();
        if (this.f39405au != null) {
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
            if (this.f39405au.getSpinnerStyle().f39525h) {
                super.addView(this.f39405au.getView(), getChildCount(), layoutParams);
            } else {
                super.addView(this.f39405au.getView(), 0, layoutParams);
            }
            int[] iArr = this.f39348A;
            if (!(iArr == null || (hVar = this.f39405au) == null)) {
                hVar.setPrimaryColors(iArr);
            }
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public AbstractC11536j mo33381a(@AbstractC0208af AbstractC11532f fVar) {
        return mo33380a(fVar, 0, 0);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public AbstractC11536j mo33380a(@AbstractC0208af AbstractC11532f fVar, int i, int i2) {
        AbstractC11534h hVar;
        AbstractC11534h hVar2 = this.f39406av;
        if (hVar2 != null) {
            super.removeView(hVar2.getView());
        }
        this.f39406av = fVar;
        this.f39380aI = false;
        this.f39376aE = 0;
        this.f39368U = false;
        this.f39378aG = false;
        this.f39398an = this.f39398an.m33304a();
        this.f39350C = !this.f39369V || this.f39350C;
        if (this.f39406av != null) {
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
            if (this.f39406av.getSpinnerStyle().f39525h) {
                super.addView(this.f39406av.getView(), getChildCount(), layoutParams);
            } else {
                super.addView(this.f39406av.getView(), 0, layoutParams);
            }
            int[] iArr = this.f39348A;
            if (!(iArr == null || (hVar = this.f39406av) == null)) {
                hVar.setPrimaryColors(iArr);
            }
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public AbstractC11536j mo33384a(@AbstractC0208af View view) {
        return mo33383a(view, 0, 0);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public AbstractC11536j mo33383a(@AbstractC0208af View view, int i, int i2) {
        AbstractC11531e eVar = this.f39407aw;
        if (eVar != null) {
            super.removeView(eVar.mo33270a());
        }
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -1;
        }
        LayoutParams layoutParams = new LayoutParams(i, i2);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 instanceof LayoutParams) {
            layoutParams = (LayoutParams) layoutParams2;
        }
        super.addView(view, getChildCount(), layoutParams);
        this.f39407aw = new C11555a(view);
        if (this.f39379aH) {
            View findViewById = findViewById(this.f39426q);
            View findViewById2 = findViewById(this.f39427r);
            this.f39407aw.mo33262a(this.f39389ae);
            this.f39407aw.mo33261a(this.f39363P);
            this.f39407aw.mo33263a(this.f39410az, findViewById, findViewById2);
        }
        AbstractC11534h hVar = this.f39405au;
        if (hVar != null && hVar.getSpinnerStyle().f39525h) {
            super.bringChildToFront(this.f39405au.getView());
        }
        AbstractC11534h hVar2 = this.f39406av;
        if (hVar2 != null && hVar2.getSpinnerStyle().f39525h) {
            super.bringChildToFront(this.f39406av.getView());
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    @AbstractC0209ag
    public AbstractC11532f getRefreshFooter() {
        AbstractC11534h hVar = this.f39406av;
        if (hVar instanceof AbstractC11532f) {
            return (AbstractC11532f) hVar;
        }
        return null;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    @AbstractC0209ag
    public AbstractC11533g getRefreshHeader() {
        AbstractC11534h hVar = this.f39405au;
        if (hVar instanceof AbstractC11533g) {
            return (AbstractC11533g) hVar;
        }
        return null;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    @AbstractC0208af
    public RefreshState getState() {
        return this.f39372aA;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public AbstractC11536j mo33374a(AbstractC11541d dVar) {
        this.f39386ab = dVar;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public AbstractC11536j mo33376a(AbstractC11539b bVar) {
        this.f39387ac = bVar;
        this.f39350C = this.f39350C || (!this.f39369V && bVar != null);
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public AbstractC11536j mo33373a(AbstractC11542e eVar) {
        this.f39386ab = eVar;
        this.f39387ac = eVar;
        this.f39350C = this.f39350C || (!this.f39369V && eVar != null);
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public AbstractC11536j mo33375a(AbstractC11540c cVar) {
        this.f39388ad = cVar;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public AbstractC11536j mo33372a(@AbstractC0237k int... iArr) {
        AbstractC11534h hVar = this.f39405au;
        if (hVar != null) {
            hVar.setPrimaryColors(iArr);
        }
        AbstractC11534h hVar2 = this.f39406av;
        if (hVar2 != null) {
            hVar2.setPrimaryColors(iArr);
        }
        this.f39348A = iArr;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: b */
    public AbstractC11536j mo33367b(@AbstractC0239m int... iArr) {
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = ContextCompat.getColor(getContext(), iArr[i]);
        }
        mo33372a(iArr2);
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public AbstractC11536j mo33377a(AbstractC11537k kVar) {
        this.f39389ae = kVar;
        AbstractC11531e eVar = this.f39407aw;
        if (eVar != null) {
            eVar.mo33262a(kVar);
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: t */
    public AbstractC11536j mo33328t(boolean z) {
        if (this.f39372aA == RefreshState.Refreshing && z) {
            mo33359e();
        } else if (this.f39372aA == RefreshState.Loading && z) {
            mo33355f();
        } else if (this.f39367T != z) {
            this.f39367T = z;
            AbstractC11534h hVar = this.f39406av;
            if (hVar instanceof AbstractC11532f) {
                if (((AbstractC11532f) hVar).mo33251a(z)) {
                    this.f39368U = true;
                    if (this.f39367T && this.f39355H && this.f39411b > 0 && this.f39406av.getSpinnerStyle() == C11549b.f39518a && m33413a(this.f39350C) && m33412a(this.f39349B, this.f39405au)) {
                        this.f39406av.getView().setTranslationY(this.f39411b);
                    }
                } else {
                    this.f39368U = false;
                    new RuntimeException("Footer:" + this.f39406av + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: b */
    public AbstractC11536j mo33371b() {
        return mo33328t(false);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: c */
    public AbstractC11536j mo33366c() {
        return mo33327u(true);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: d */
    public AbstractC11536j mo33363d() {
        return mo33326v(true);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: c */
    public AbstractC11536j mo33365c(int i) {
        return mo33386a(i, true, Boolean.FALSE);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: u */
    public AbstractC11536j mo33327u(boolean z) {
        if (z) {
            return mo33386a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f39374aC))), 300) << 16, true, Boolean.FALSE);
        }
        return mo33386a(0, false, (Boolean) null);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public AbstractC11536j mo33386a(int i, final boolean z, final Boolean bool) {
        final int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        Runnable runnable = new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.7

            /* renamed from: a */
            int f39450a = 0;

            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
                if (this.f39450a == 0) {
                    if (SmartRefreshLayout.this.f39372aA == RefreshState.None && SmartRefreshLayout.this.f39373aB == RefreshState.Refreshing) {
                        SmartRefreshLayout.this.f39373aB = RefreshState.None;
                    } else if (SmartRefreshLayout.this.f39384aQ != null && SmartRefreshLayout.this.f39372aA.isHeader && (SmartRefreshLayout.this.f39372aA.isDragging || SmartRefreshLayout.this.f39372aA == RefreshState.RefreshReleased)) {
                        SmartRefreshLayout.this.f39384aQ.setDuration(0L);
                        SmartRefreshLayout.this.f39384aQ.cancel();
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.f39384aQ = null;
                        if (smartRefreshLayout.f39410az.mo33398a(0) == null) {
                            SmartRefreshLayout.this.m33414a(RefreshState.None);
                        } else {
                            SmartRefreshLayout.this.m33414a(RefreshState.PullDownCanceled);
                        }
                    } else if (!(SmartRefreshLayout.this.f39372aA != RefreshState.Refreshing || SmartRefreshLayout.this.f39405au == null || SmartRefreshLayout.this.f39407aw == null)) {
                        this.f39450a++;
                        SmartRefreshLayout.this.f39409ay.postDelayed(this, i2);
                        SmartRefreshLayout.this.m33414a(RefreshState.RefreshFinish);
                        if (bool == Boolean.FALSE) {
                            SmartRefreshLayout.this.mo33328t(false);
                        }
                    }
                    if (bool == Boolean.TRUE) {
                        SmartRefreshLayout.this.mo33328t(true);
                        return;
                    }
                    return;
                }
                int a = SmartRefreshLayout.this.f39405au.mo33246a(SmartRefreshLayout.this, z);
                if (SmartRefreshLayout.this.f39388ad != null && (SmartRefreshLayout.this.f39405au instanceof AbstractC11533g)) {
                    SmartRefreshLayout.this.f39388ad.mo33321a((AbstractC11533g) SmartRefreshLayout.this.f39405au, z);
                }
                if (a < Integer.MAX_VALUE) {
                    if (SmartRefreshLayout.this.f39423n || SmartRefreshLayout.this.f39391ag) {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (SmartRefreshLayout.this.f39423n) {
                            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                            smartRefreshLayout2.f39418i = smartRefreshLayout2.f39420k;
                            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                            smartRefreshLayout3.f39413d = 0;
                            smartRefreshLayout3.f39423n = false;
                            SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout3.f39419j, (SmartRefreshLayout.this.f39420k + SmartRefreshLayout.this.f39411b) - (SmartRefreshLayout.this.f39371a * 2), 0));
                            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                            SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout4.f39419j, SmartRefreshLayout.this.f39420k + SmartRefreshLayout.this.f39411b, 0));
                        }
                        if (SmartRefreshLayout.this.f39391ag) {
                            SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                            smartRefreshLayout5.f39390af = 0;
                            SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout5.f39419j, SmartRefreshLayout.this.f39420k, 0));
                            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                            smartRefreshLayout6.f39391ag = false;
                            smartRefreshLayout6.f39413d = 0;
                        }
                    }
                    if (SmartRefreshLayout.this.f39411b > 0) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        ValueAnimator a2 = smartRefreshLayout7.m33416a(0, a, smartRefreshLayout7.f39435z, SmartRefreshLayout.this.f39415f);
                        if (SmartRefreshLayout.this.f39362O) {
                            animatorUpdateListener = SmartRefreshLayout.this.f39407aw.mo33269a(SmartRefreshLayout.this.f39411b);
                        }
                        if (a2 != null && animatorUpdateListener != null) {
                            a2.addUpdateListener(animatorUpdateListener);
                        }
                    } else if (SmartRefreshLayout.this.f39411b < 0) {
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        smartRefreshLayout8.m33416a(0, a, smartRefreshLayout8.f39435z, SmartRefreshLayout.this.f39415f);
                    } else {
                        SmartRefreshLayout.this.f39410az.mo33397a(0, false);
                        SmartRefreshLayout.this.f39410az.mo33393a(RefreshState.None);
                    }
                }
            }
        };
        if (i3 > 0) {
            this.f39409ay.postDelayed(runnable, i3);
        } else {
            runnable.run();
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: e */
    public AbstractC11536j mo33359e() {
        return mo33386a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f39374aC))), 300) << 16, true, Boolean.TRUE);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: d */
    public AbstractC11536j mo33361d(int i) {
        return mo33385a(i, true, false);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: v */
    public AbstractC11536j mo33326v(boolean z) {
        return mo33385a(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f39374aC))), 300) << 16 : 0, z, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$8 */
    /* loaded from: classes4.dex */
    public class RunnableC115168 implements Runnable {

        /* renamed from: a */
        int f39455a = 0;

        /* renamed from: b */
        final /* synthetic */ int f39456b;

        /* renamed from: c */
        final /* synthetic */ boolean f39457c;

        /* renamed from: d */
        final /* synthetic */ boolean f39458d;

        RunnableC115168(int i, boolean z, boolean z2) {
            this.f39456b = i;
            this.f39457c = z;
            this.f39458d = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z = true;
            if (this.f39455a == 0) {
                if (SmartRefreshLayout.this.f39372aA == RefreshState.None && SmartRefreshLayout.this.f39373aB == RefreshState.Loading) {
                    SmartRefreshLayout.this.f39373aB = RefreshState.None;
                } else if (SmartRefreshLayout.this.f39384aQ != null && ((SmartRefreshLayout.this.f39372aA.isDragging || SmartRefreshLayout.this.f39372aA == RefreshState.LoadReleased) && SmartRefreshLayout.this.f39372aA.isFooter)) {
                    SmartRefreshLayout.this.f39384aQ.setDuration(0L);
                    SmartRefreshLayout.this.f39384aQ.cancel();
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f39384aQ = null;
                    if (smartRefreshLayout.f39410az.mo33398a(0) == null) {
                        SmartRefreshLayout.this.m33414a(RefreshState.None);
                    } else {
                        SmartRefreshLayout.this.m33414a(RefreshState.PullUpCanceled);
                    }
                } else if (!(SmartRefreshLayout.this.f39372aA != RefreshState.Loading || SmartRefreshLayout.this.f39406av == null || SmartRefreshLayout.this.f39407aw == null)) {
                    this.f39455a++;
                    SmartRefreshLayout.this.f39409ay.postDelayed(this, this.f39456b);
                    SmartRefreshLayout.this.m33414a(RefreshState.LoadFinish);
                    return;
                }
                if (this.f39457c) {
                    SmartRefreshLayout.this.mo33328t(true);
                    return;
                }
                return;
            }
            int a = SmartRefreshLayout.this.f39406av.mo33246a(SmartRefreshLayout.this, this.f39458d);
            if (SmartRefreshLayout.this.f39388ad != null && (SmartRefreshLayout.this.f39406av instanceof AbstractC11532f)) {
                SmartRefreshLayout.this.f39388ad.mo33324a((AbstractC11532f) SmartRefreshLayout.this.f39406av, this.f39458d);
            }
            if (a < Integer.MAX_VALUE) {
                if (!this.f39457c || !SmartRefreshLayout.this.f39355H || SmartRefreshLayout.this.f39411b >= 0 || !SmartRefreshLayout.this.f39407aw.mo33257d()) {
                    z = false;
                }
                final int max = SmartRefreshLayout.this.f39411b - (z ? Math.max(SmartRefreshLayout.this.f39411b, -SmartRefreshLayout.this.f39397am) : 0);
                if (SmartRefreshLayout.this.f39423n || SmartRefreshLayout.this.f39391ag) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (SmartRefreshLayout.this.f39423n) {
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.f39418i = smartRefreshLayout2.f39420k;
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                        smartRefreshLayout3.f39413d = smartRefreshLayout3.f39411b - max;
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        smartRefreshLayout4.f39423n = false;
                        int i = smartRefreshLayout4.f39354G ? max : 0;
                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                        float f = i;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout5.f39419j, SmartRefreshLayout.this.f39420k + f + (SmartRefreshLayout.this.f39371a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout6.f39419j, SmartRefreshLayout.this.f39420k + f, 0));
                    }
                    if (SmartRefreshLayout.this.f39391ag) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        smartRefreshLayout7.f39390af = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout7.f39419j, SmartRefreshLayout.this.f39420k, 0));
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        smartRefreshLayout8.f39391ag = false;
                        smartRefreshLayout8.f39413d = 0;
                    }
                }
                SmartRefreshLayout.this.f39409ay.postDelayed(new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ValueAnimator.AnimatorUpdateListener animatorUpdateListener;
                        ValueAnimator valueAnimator;
                        if (!SmartRefreshLayout.this.f39361N || max >= 0) {
                            animatorUpdateListener = null;
                        } else {
                            animatorUpdateListener = SmartRefreshLayout.this.f39407aw.mo33269a(SmartRefreshLayout.this.f39411b);
                            if (animatorUpdateListener != null) {
                                animatorUpdateListener.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                            }
                        }
                        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.8.1.1
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animator) {
                                if (animator == null || animator.getDuration() != 0) {
                                    SmartRefreshLayout.this.f39380aI = false;
                                    if (RunnableC115168.this.f39457c) {
                                        SmartRefreshLayout.this.mo33328t(true);
                                    }
                                    if (SmartRefreshLayout.this.f39372aA == RefreshState.LoadFinish) {
                                        SmartRefreshLayout.this.m33414a(RefreshState.None);
                                    }
                                }
                            }
                        };
                        if (SmartRefreshLayout.this.f39411b > 0) {
                            valueAnimator = SmartRefreshLayout.this.f39410az.mo33398a(0);
                        } else {
                            if (animatorUpdateListener != null || SmartRefreshLayout.this.f39411b == 0) {
                                if (SmartRefreshLayout.this.f39384aQ != null) {
                                    SmartRefreshLayout.this.f39384aQ.setDuration(0L);
                                    SmartRefreshLayout.this.f39384aQ.cancel();
                                    SmartRefreshLayout.this.f39384aQ = null;
                                }
                                SmartRefreshLayout.this.f39410az.mo33397a(0, false);
                                SmartRefreshLayout.this.f39410az.mo33393a(RefreshState.None);
                            } else if (!RunnableC115168.this.f39457c || !SmartRefreshLayout.this.f39355H) {
                                valueAnimator = SmartRefreshLayout.this.f39410az.mo33398a(0);
                            } else if (SmartRefreshLayout.this.f39411b >= (-SmartRefreshLayout.this.f39397am)) {
                                SmartRefreshLayout.this.m33414a(RefreshState.None);
                            } else {
                                valueAnimator = SmartRefreshLayout.this.f39410az.mo33398a(-SmartRefreshLayout.this.f39397am);
                            }
                            valueAnimator = null;
                        }
                        if (valueAnimator != null) {
                            valueAnimator.addListener(animatorListenerAdapter);
                        } else {
                            animatorListenerAdapter.onAnimationEnd(null);
                        }
                    }
                }, SmartRefreshLayout.this.f39411b < 0 ? a : 0L);
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public AbstractC11536j mo33385a(int i, boolean z, boolean z2) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        RunnableC115168 r1 = new RunnableC115168(i2, z2, z);
        if (i3 > 0) {
            this.f39409ay.postDelayed(r1, i3);
        } else {
            r1.run();
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: f */
    public AbstractC11536j mo33355f() {
        return mo33385a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f39374aC))), 300) << 16, true, true);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: g */
    public AbstractC11536j mo33352g() {
        if (this.f39372aA == RefreshState.None && (this.f39373aB == RefreshState.Refreshing || this.f39373aB == RefreshState.Loading)) {
            this.f39373aB = RefreshState.None;
        }
        if (this.f39372aA == RefreshState.Refreshing) {
            mo33366c();
        } else if (this.f39372aA == RefreshState.Loading) {
            mo33363d();
        } else if (this.f39410az.mo33398a(0) == null) {
            m33414a(RefreshState.None);
        } else if (this.f39372aA.isHeader) {
            m33414a(RefreshState.PullDownCanceled);
        } else {
            m33414a(RefreshState.PullUpCanceled);
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: h */
    public boolean mo33349h() {
        int i = this.f39379aH ? 0 : 400;
        int i2 = this.f39415f;
        int i3 = this.f39395ak;
        float f = ((this.f39401aq / 2.0f) + 0.5f) * i3 * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return mo33387a(i, i2, f / i3, false);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    @Deprecated
    /* renamed from: e */
    public boolean mo33357e(int i) {
        int i2 = this.f39415f;
        int i3 = this.f39395ak;
        float f = ((this.f39401aq / 2.0f) + 0.5f) * i3 * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return mo33387a(i, i2, f / i3, false);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: i */
    public boolean mo33346i() {
        int i = this.f39379aH ? 0 : 400;
        int i2 = this.f39415f;
        int i3 = this.f39395ak;
        float f = ((this.f39401aq / 2.0f) + 0.5f) * i3 * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return mo33387a(i, i2, f / i3, true);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: a */
    public boolean mo33387a(int i, final int i2, final float f, final boolean z) {
        if (this.f39372aA != RefreshState.None || !m33413a(this.f39349B)) {
            return false;
        }
        Runnable runnable = new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.9
            @Override // java.lang.Runnable
            public void run() {
                if (SmartRefreshLayout.this.f39373aB == RefreshState.Refreshing) {
                    if (SmartRefreshLayout.this.f39384aQ != null) {
                        SmartRefreshLayout.this.f39384aQ.setDuration(0L);
                        SmartRefreshLayout.this.f39384aQ.cancel();
                        SmartRefreshLayout.this.f39384aQ = null;
                    }
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f39419j = smartRefreshLayout.getMeasuredWidth() / 2.0f;
                    SmartRefreshLayout.this.f39410az.mo33393a(RefreshState.PullDownToRefresh);
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    smartRefreshLayout2.f39384aQ = ValueAnimator.ofInt(smartRefreshLayout2.f39411b, (int) (SmartRefreshLayout.this.f39395ak * f));
                    SmartRefreshLayout.this.f39384aQ.setDuration(i2);
                    SmartRefreshLayout.this.f39384aQ.setInterpolator(new animationInterpolatorC11547b(animationInterpolatorC11547b.f39495a));
                    SmartRefreshLayout.this.f39384aQ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.9.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            if (SmartRefreshLayout.this.f39384aQ != null && SmartRefreshLayout.this.f39405au != null) {
                                SmartRefreshLayout.this.f39410az.mo33397a(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                            }
                        }
                    });
                    SmartRefreshLayout.this.f39384aQ.addListener(new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.9.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            if (animator == null || animator.getDuration() != 0) {
                                SmartRefreshLayout.this.f39384aQ = null;
                                if (SmartRefreshLayout.this.f39405au != null) {
                                    if (SmartRefreshLayout.this.f39372aA != RefreshState.ReleaseToRefresh) {
                                        SmartRefreshLayout.this.f39410az.mo33393a(RefreshState.ReleaseToRefresh);
                                    }
                                    SmartRefreshLayout.this.setStateRefreshing(!z);
                                    return;
                                }
                                SmartRefreshLayout.this.f39410az.mo33393a(RefreshState.None);
                            }
                        }
                    });
                    SmartRefreshLayout.this.f39384aQ.start();
                }
            }
        };
        setViceState(RefreshState.Refreshing);
        if (i > 0) {
            this.f39409ay.postDelayed(runnable, i);
            return true;
        }
        runnable.run();
        return true;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: j */
    public boolean mo33343j() {
        int i = this.f39415f;
        int i2 = this.f39397am;
        float f = i2 * ((this.f39402ar / 2.0f) + 0.5f) * 1.0f;
        if (i2 == 0) {
            i2 = 1;
        }
        return mo33369b(0, i, f / i2, false);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: k */
    public boolean mo33340k() {
        int i = this.f39415f;
        int i2 = this.f39397am;
        float f = i2 * ((this.f39402ar / 2.0f) + 0.5f) * 1.0f;
        if (i2 == 0) {
            i2 = 1;
        }
        return mo33369b(0, i, f / i2, true);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11536j
    /* renamed from: b */
    public boolean mo33369b(int i, final int i2, final float f, final boolean z) {
        if (this.f39372aA != RefreshState.None || !m33413a(this.f39350C) || this.f39367T) {
            return false;
        }
        Runnable runnable = new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.10
            @Override // java.lang.Runnable
            public void run() {
                if (SmartRefreshLayout.this.f39373aB == RefreshState.Loading) {
                    if (SmartRefreshLayout.this.f39384aQ != null) {
                        SmartRefreshLayout.this.f39384aQ.setDuration(0L);
                        SmartRefreshLayout.this.f39384aQ.cancel();
                        SmartRefreshLayout.this.f39384aQ = null;
                    }
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f39419j = smartRefreshLayout.getMeasuredWidth() / 2.0f;
                    SmartRefreshLayout.this.f39410az.mo33393a(RefreshState.PullUpToLoad);
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    smartRefreshLayout2.f39384aQ = ValueAnimator.ofInt(smartRefreshLayout2.f39411b, -((int) (SmartRefreshLayout.this.f39397am * f)));
                    SmartRefreshLayout.this.f39384aQ.setDuration(i2);
                    SmartRefreshLayout.this.f39384aQ.setInterpolator(new animationInterpolatorC11547b(animationInterpolatorC11547b.f39495a));
                    SmartRefreshLayout.this.f39384aQ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.10.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            if (SmartRefreshLayout.this.f39384aQ != null && SmartRefreshLayout.this.f39406av != null) {
                                SmartRefreshLayout.this.f39410az.mo33397a(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                            }
                        }
                    });
                    SmartRefreshLayout.this.f39384aQ.addListener(new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.10.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            if (animator == null || animator.getDuration() != 0) {
                                SmartRefreshLayout.this.f39384aQ = null;
                                if (SmartRefreshLayout.this.f39406av != null) {
                                    if (SmartRefreshLayout.this.f39372aA != RefreshState.ReleaseToLoad) {
                                        SmartRefreshLayout.this.f39410az.mo33393a(RefreshState.ReleaseToLoad);
                                    }
                                    SmartRefreshLayout.this.setStateLoading(!z);
                                    return;
                                }
                                SmartRefreshLayout.this.f39410az.mo33393a(RefreshState.None);
                            }
                        }
                    });
                    SmartRefreshLayout.this.f39384aQ.start();
                }
            }
        };
        setViceState(RefreshState.Loading);
        if (i > 0) {
            this.f39409ay.postDelayed(runnable, i);
            return true;
        }
        runnable.run();
        return true;
    }

    public static void setDefaultRefreshHeaderCreator(@AbstractC0208af AbstractC11528b bVar) {
        f39345aK = bVar;
    }

    public static void setDefaultRefreshFooterCreator(@AbstractC0208af AbstractC11527a aVar) {
        f39344aJ = aVar;
    }

    public static void setDefaultRefreshInitializer(@AbstractC0208af AbstractC11529c cVar) {
        f39346aL = cVar;
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$c */
    /* loaded from: classes4.dex */
    public class C11524c implements AbstractC11535i {
        public C11524c() {
        }

        @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11535i
        @AbstractC0208af
        /* renamed from: a */
        public AbstractC11536j mo33399a() {
            return SmartRefreshLayout.this;
        }

        @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11535i
        @AbstractC0208af
        /* renamed from: b */
        public AbstractC11531e mo33391b() {
            return SmartRefreshLayout.this.f39407aw;
        }

        @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11535i
        /* renamed from: a */
        public AbstractC11535i mo33393a(@AbstractC0208af RefreshState refreshState) {
            switch (refreshState) {
                case None:
                    if (SmartRefreshLayout.this.f39372aA != RefreshState.None && SmartRefreshLayout.this.f39411b == 0) {
                        SmartRefreshLayout.this.m33414a(RefreshState.None);
                        return null;
                    } else if (SmartRefreshLayout.this.f39411b == 0) {
                        return null;
                    } else {
                        mo33398a(0);
                        return null;
                    }
                case PullDownToRefresh:
                    if (!SmartRefreshLayout.this.f39372aA.isOpening) {
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        if (smartRefreshLayout.m33413a(smartRefreshLayout.f39349B)) {
                            SmartRefreshLayout.this.m33414a(RefreshState.PullDownToRefresh);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullDownToRefresh);
                    return null;
                case PullUpToLoad:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout2.m33413a(smartRefreshLayout2.f39350C) || SmartRefreshLayout.this.f39372aA.isOpening || SmartRefreshLayout.this.f39372aA.isFinishing || (SmartRefreshLayout.this.f39367T && SmartRefreshLayout.this.f39355H && SmartRefreshLayout.this.f39368U)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullUpToLoad);
                        return null;
                    }
                    SmartRefreshLayout.this.m33414a(RefreshState.PullUpToLoad);
                    return null;
                case PullDownCanceled:
                    if (!SmartRefreshLayout.this.f39372aA.isOpening) {
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                        if (smartRefreshLayout3.m33413a(smartRefreshLayout3.f39349B)) {
                            SmartRefreshLayout.this.m33414a(RefreshState.PullDownCanceled);
                            mo33393a(RefreshState.None);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullDownCanceled);
                    return null;
                case PullUpCanceled:
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout4.m33413a(smartRefreshLayout4.f39350C) || SmartRefreshLayout.this.f39372aA.isOpening || (SmartRefreshLayout.this.f39367T && SmartRefreshLayout.this.f39355H && SmartRefreshLayout.this.f39368U)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullUpCanceled);
                        return null;
                    }
                    SmartRefreshLayout.this.m33414a(RefreshState.PullUpCanceled);
                    mo33393a(RefreshState.None);
                    return null;
                case ReleaseToRefresh:
                    if (!SmartRefreshLayout.this.f39372aA.isOpening) {
                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                        if (smartRefreshLayout5.m33413a(smartRefreshLayout5.f39349B)) {
                            SmartRefreshLayout.this.m33414a(RefreshState.ReleaseToRefresh);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToRefresh);
                    return null;
                case ReleaseToLoad:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout6.m33413a(smartRefreshLayout6.f39350C) || SmartRefreshLayout.this.f39372aA.isOpening || SmartRefreshLayout.this.f39372aA.isFinishing || (SmartRefreshLayout.this.f39367T && SmartRefreshLayout.this.f39355H && SmartRefreshLayout.this.f39368U)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToLoad);
                        return null;
                    }
                    SmartRefreshLayout.this.m33414a(RefreshState.ReleaseToLoad);
                    return null;
                case ReleaseToTwoLevel:
                    if (!SmartRefreshLayout.this.f39372aA.isOpening) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (smartRefreshLayout7.m33413a(smartRefreshLayout7.f39349B)) {
                            SmartRefreshLayout.this.m33414a(RefreshState.ReleaseToTwoLevel);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToTwoLevel);
                    return null;
                case RefreshReleased:
                    if (!SmartRefreshLayout.this.f39372aA.isOpening) {
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        if (smartRefreshLayout8.m33413a(smartRefreshLayout8.f39349B)) {
                            SmartRefreshLayout.this.m33414a(RefreshState.RefreshReleased);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
                    return null;
                case LoadReleased:
                    if (!SmartRefreshLayout.this.f39372aA.isOpening) {
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        if (smartRefreshLayout9.m33413a(smartRefreshLayout9.f39350C)) {
                            SmartRefreshLayout.this.m33414a(RefreshState.LoadReleased);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.LoadReleased);
                    return null;
                case Refreshing:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    return null;
                case Loading:
                    SmartRefreshLayout.this.setStateLoading(true);
                    return null;
                default:
                    SmartRefreshLayout.this.m33414a(refreshState);
                    return null;
            }
        }

        @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11535i
        /* renamed from: a */
        public AbstractC11535i mo33392a(boolean z) {
            if (z) {
                AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.c.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (animator == null || animator.getDuration() != 0) {
                            SmartRefreshLayout.this.f39410az.mo33393a(RefreshState.TwoLevel);
                        }
                    }
                };
                ValueAnimator a = mo33398a(SmartRefreshLayout.this.getMeasuredHeight());
                if (a == null || a != SmartRefreshLayout.this.f39384aQ) {
                    animatorListenerAdapter.onAnimationEnd(null);
                } else {
                    a.setDuration(SmartRefreshLayout.this.f39414e);
                    a.addListener(animatorListenerAdapter);
                }
            } else if (mo33398a(0) == null) {
                SmartRefreshLayout.this.m33414a(RefreshState.None);
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11535i
        /* renamed from: c */
        public AbstractC11535i mo33388c() {
            if (SmartRefreshLayout.this.f39372aA == RefreshState.TwoLevel) {
                SmartRefreshLayout.this.f39410az.mo33393a(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.f39411b == 0) {
                    mo33397a(0, false);
                    SmartRefreshLayout.this.m33414a(RefreshState.None);
                } else {
                    mo33398a(0).setDuration(SmartRefreshLayout.this.f39414e);
                }
            }
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x00f0  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00f3  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00f9  */
        @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11535i
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.scwang.smartrefresh.layout.p316a.AbstractC11535i mo33397a(int r19, boolean r20) {
            /*
                Method dump skipped, instructions count: 1059
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.C11524c.mo33397a(int, boolean):com.scwang.smartrefresh.layout.a.i");
        }

        @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11535i
        /* renamed from: a */
        public ValueAnimator mo33398a(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.m33416a(i, 0, smartRefreshLayout.f39435z, SmartRefreshLayout.this.f39415f);
        }

        @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11535i
        /* renamed from: a */
        public AbstractC11535i mo33395a(@AbstractC0208af AbstractC11534h hVar, int i) {
            if (SmartRefreshLayout.this.f39408ax == null && i != 0) {
                SmartRefreshLayout.this.f39408ax = new Paint();
            }
            if (hVar.equals(SmartRefreshLayout.this.f39405au)) {
                SmartRefreshLayout.this.f39375aD = i;
            } else if (hVar.equals(SmartRefreshLayout.this.f39406av)) {
                SmartRefreshLayout.this.f39376aE = i;
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11535i
        /* renamed from: a */
        public AbstractC11535i mo33394a(@AbstractC0208af AbstractC11534h hVar, boolean z) {
            if (hVar.equals(SmartRefreshLayout.this.f39405au)) {
                SmartRefreshLayout.this.f39377aF = z;
            } else if (hVar.equals(SmartRefreshLayout.this.f39406av)) {
                SmartRefreshLayout.this.f39378aG = z;
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11535i
        /* renamed from: b */
        public AbstractC11535i mo33389b(@AbstractC0208af AbstractC11534h hVar, boolean z) {
            if (hVar.equals(SmartRefreshLayout.this.f39405au)) {
                if (!SmartRefreshLayout.this.f39370W) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f39370W = true;
                    smartRefreshLayout.f39353F = z;
                }
            } else if (hVar.equals(SmartRefreshLayout.this.f39406av) && !SmartRefreshLayout.this.f39385aa) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                smartRefreshLayout2.f39385aa = true;
                smartRefreshLayout2.f39354G = z;
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11535i
        /* renamed from: a */
        public AbstractC11535i mo33396a(@AbstractC0208af AbstractC11534h hVar) {
            if (hVar.equals(SmartRefreshLayout.this.f39405au)) {
                if (SmartRefreshLayout.this.f39396al.f39517n) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f39396al = smartRefreshLayout.f39396al.m33304a();
                }
            } else if (hVar.equals(SmartRefreshLayout.this.f39406av) && SmartRefreshLayout.this.f39398an.f39517n) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                smartRefreshLayout2.f39398an = smartRefreshLayout2.f39398an.m33304a();
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11535i
        /* renamed from: b */
        public AbstractC11535i mo33390b(int i) {
            SmartRefreshLayout.this.f39414e = i;
            return this;
        }
    }
}
