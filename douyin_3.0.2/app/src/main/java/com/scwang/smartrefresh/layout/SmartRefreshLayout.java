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
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.vectordrawable.p058a.p059a.animationInterpolatorC1050g;
import com.scwang.smartrefresh.layout.constant.DimensionStatus;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
import com.scwang.smartrefresh.layout.header.BezierRadarHeader;
import com.scwang.smartrefresh.layout.impl.RefreshContentWrapper;
import com.scwang.smartrefresh.layout.p288a.DefaultRefreshFooterCreator;
import com.scwang.smartrefresh.layout.p288a.DefaultRefreshHeaderCreator;
import com.scwang.smartrefresh.layout.p288a.DefaultRefreshInitializer;
import com.scwang.smartrefresh.layout.p288a.RefreshContent;
import com.scwang.smartrefresh.layout.p288a.RefreshFooter;
import com.scwang.smartrefresh.layout.p288a.RefreshHeader;
import com.scwang.smartrefresh.layout.p288a.RefreshInternal;
import com.scwang.smartrefresh.layout.p288a.RefreshKernel;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p288a.ScrollBoundaryDecider;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnMultiPurposeListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshLoadMoreListener;
import com.scwang.smartrefresh.layout.p290c.DelayedRunnable;
import com.scwang.smartrefresh.layout.p290c.DensityUtil;
import com.scwang.smartrefresh.layout.p290c.SmartUtil;
import com.scwang.smartrefresh.layout.p290c.ViscousFluidInterpolator;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes2.dex */
public class SmartRefreshLayout extends ViewGroup implements NestedScrollingParent, RefreshLayout {

    /* renamed from: aG */
    protected static DefaultRefreshFooterCreator f29676aG;

    /* renamed from: aH */
    protected static DefaultRefreshHeaderCreator f29677aH;

    /* renamed from: aI */
    protected static DefaultRefreshInitializer f29678aI;

    /* renamed from: A */
    protected boolean f29679A;

    /* renamed from: B */
    protected boolean f29680B;

    /* renamed from: C */
    protected boolean f29681C;

    /* renamed from: D */
    protected boolean f29682D;

    /* renamed from: E */
    protected boolean f29683E;

    /* renamed from: F */
    protected boolean f29684F;

    /* renamed from: G */
    protected boolean f29685G;

    /* renamed from: H */
    protected boolean f29686H;

    /* renamed from: I */
    protected boolean f29687I;

    /* renamed from: J */
    protected boolean f29688J;

    /* renamed from: K */
    protected boolean f29689K;

    /* renamed from: L */
    protected boolean f29690L;

    /* renamed from: M */
    protected boolean f29691M;

    /* renamed from: N */
    protected boolean f29692N;

    /* renamed from: O */
    protected boolean f29693O;

    /* renamed from: P */
    protected boolean f29694P;

    /* renamed from: Q */
    protected boolean f29695Q;

    /* renamed from: R */
    protected boolean f29696R;

    /* renamed from: S */
    protected boolean f29697S;

    /* renamed from: T */
    protected boolean f29698T;

    /* renamed from: U */
    protected boolean f29699U;

    /* renamed from: V */
    protected OnRefreshListener f29700V;

    /* renamed from: W */
    protected OnLoadMoreListener f29701W;

    /* renamed from: a */
    protected int f29702a;

    /* renamed from: aA */
    protected long f29703aA;

    /* renamed from: aB */
    protected int f29704aB;

    /* renamed from: aC */
    protected int f29705aC;

    /* renamed from: aD */
    protected boolean f29706aD;

    /* renamed from: aE */
    protected boolean f29707aE;

    /* renamed from: aF */
    protected boolean f29708aF;

    /* renamed from: aJ */
    protected boolean f29709aJ;

    /* renamed from: aK */
    protected MotionEvent f29710aK;

    /* renamed from: aL */
    protected Runnable f29711aL;

    /* renamed from: aM */
    protected ValueAnimator f29712aM;

    /* renamed from: aa */
    protected OnMultiPurposeListener f29713aa;

    /* renamed from: ab */
    protected ScrollBoundaryDecider f29714ab;

    /* renamed from: ac */
    protected int f29715ac;

    /* renamed from: ad */
    protected boolean f29716ad;

    /* renamed from: ae */
    protected int[] f29717ae;

    /* renamed from: af */
    protected NestedScrollingChildHelper f29718af;

    /* renamed from: ag */
    protected NestedScrollingParentHelper f29719ag;

    /* renamed from: ah */
    protected int f29720ah;

    /* renamed from: ai */
    protected DimensionStatus f29721ai;

    /* renamed from: aj */
    protected int f29722aj;

    /* renamed from: ak */
    protected DimensionStatus f29723ak;

    /* renamed from: al */
    protected int f29724al;

    /* renamed from: am */
    protected int f29725am;

    /* renamed from: an */
    protected float f29726an;

    /* renamed from: ao */
    protected float f29727ao;

    /* renamed from: ap */
    protected float f29728ap;

    /* renamed from: aq */
    protected float f29729aq;

    /* renamed from: ar */
    protected RefreshInternal f29730ar;

    /* renamed from: as */
    protected RefreshInternal f29731as;

    /* renamed from: at */
    protected RefreshContent f29732at;

    /* renamed from: au */
    protected Paint f29733au;

    /* renamed from: av */
    protected Handler f29734av;

    /* renamed from: aw */
    protected RefreshKernel f29735aw;

    /* renamed from: ax */
    protected List<DelayedRunnable> f29736ax;

    /* renamed from: ay */
    protected RefreshState f29737ay;

    /* renamed from: az */
    protected RefreshState f29738az;

    /* renamed from: b */
    protected int f29739b;

    /* renamed from: c */
    protected int f29740c;

    /* renamed from: d */
    protected int f29741d;

    /* renamed from: e */
    protected int f29742e;

    /* renamed from: f */
    protected int f29743f;

    /* renamed from: g */
    protected int f29744g;

    /* renamed from: h */
    protected float f29745h;

    /* renamed from: i */
    protected float f29746i;

    /* renamed from: j */
    protected float f29747j;

    /* renamed from: k */
    protected float f29748k;

    /* renamed from: l */
    protected float f29749l;

    /* renamed from: m */
    protected char f29750m;

    /* renamed from: n */
    protected boolean f29751n;

    /* renamed from: o */
    protected boolean f29752o;

    /* renamed from: p */
    protected int f29753p;

    /* renamed from: q */
    protected int f29754q;

    /* renamed from: r */
    protected int f29755r;

    /* renamed from: s */
    protected int f29756s;

    /* renamed from: t */
    protected int f29757t;

    /* renamed from: u */
    protected int f29758u;

    /* renamed from: v */
    protected int f29759v;

    /* renamed from: w */
    protected Scroller f29760w;

    /* renamed from: x */
    protected VelocityTracker f29761x;

    /* renamed from: y */
    protected Interpolator f29762y;

    /* renamed from: z */
    protected int[] f29763z;

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    @NonNull
    public SmartRefreshLayout getLayout() {
        return this;
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29742e = ItemTouchHelper.AbstractC0891a.f6705b;
        this.f29743f = ItemTouchHelper.AbstractC0891a.f6705b;
        this.f29749l = 0.5f;
        this.f29750m = 'n';
        this.f29753p = -1;
        this.f29754q = -1;
        this.f29755r = -1;
        this.f29756s = -1;
        this.f29679A = true;
        this.f29680B = false;
        this.f29681C = true;
        this.f29682D = true;
        this.f29683E = true;
        this.f29684F = true;
        this.f29685G = false;
        this.f29686H = true;
        this.f29687I = true;
        this.f29688J = false;
        this.f29689K = true;
        this.f29690L = false;
        this.f29691M = true;
        this.f29692N = true;
        this.f29693O = true;
        this.f29694P = false;
        this.f29695Q = false;
        this.f29696R = false;
        this.f29697S = false;
        this.f29698T = false;
        this.f29699U = false;
        this.f29717ae = new int[2];
        this.f29718af = new NestedScrollingChildHelper(this);
        this.f29719ag = new NestedScrollingParentHelper(this);
        this.f29721ai = DimensionStatus.DefaultUnNotify;
        this.f29723ak = DimensionStatus.DefaultUnNotify;
        this.f29726an = 2.5f;
        this.f29727ao = 2.5f;
        this.f29728ap = 1.0f;
        this.f29729aq = 1.0f;
        this.f29735aw = new C5618c();
        this.f29737ay = RefreshState.None;
        this.f29738az = RefreshState.None;
        this.f29703aA = 0L;
        this.f29704aB = 0;
        this.f29705aC = 0;
        this.f29708aF = false;
        this.f29709aJ = false;
        this.f29710aK = null;
        super.setClipToPadding(false);
        DensityUtil bVar = new DensityUtil();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f29760w = new Scroller(context);
        this.f29761x = VelocityTracker.obtain();
        this.f29744g = context.getResources().getDisplayMetrics().heightPixels;
        this.f29762y = new ViscousFluidInterpolator();
        this.f29702a = viewConfiguration.getScaledTouchSlop();
        this.f29757t = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f29758u = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f29722aj = bVar.m5883b(60.0f);
        this.f29720ah = bVar.m5883b(100.0f);
        this.f29718af.m34628a(true);
        DefaultRefreshInitializer cVar = f29678aI;
        if (cVar != null) {
            cVar.m5971a(context, this);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5598R.styleable.SmartRefreshLayout);
        this.f29718af.m34628a(obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.f29718af.m34640a()));
        this.f29749l = obtainStyledAttributes.getFloat(C5598R.styleable.SmartRefreshLayout_srlDragRate, this.f29749l);
        this.f29726an = obtainStyledAttributes.getFloat(C5598R.styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.f29726an);
        this.f29727ao = obtainStyledAttributes.getFloat(C5598R.styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.f29727ao);
        this.f29728ap = obtainStyledAttributes.getFloat(C5598R.styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.f29728ap);
        this.f29729aq = obtainStyledAttributes.getFloat(C5598R.styleable.SmartRefreshLayout_srlFooterTriggerRate, this.f29729aq);
        this.f29679A = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnableRefresh, this.f29679A);
        this.f29743f = obtainStyledAttributes.getInt(C5598R.styleable.SmartRefreshLayout_srlReboundDuration, this.f29743f);
        this.f29680B = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnableLoadMore, this.f29680B);
        this.f29720ah = obtainStyledAttributes.getDimensionPixelOffset(C5598R.styleable.SmartRefreshLayout_srlHeaderHeight, this.f29720ah);
        this.f29722aj = obtainStyledAttributes.getDimensionPixelOffset(C5598R.styleable.SmartRefreshLayout_srlFooterHeight, this.f29722aj);
        this.f29724al = obtainStyledAttributes.getDimensionPixelOffset(C5598R.styleable.SmartRefreshLayout_srlHeaderInsetStart, this.f29724al);
        this.f29725am = obtainStyledAttributes.getDimensionPixelOffset(C5598R.styleable.SmartRefreshLayout_srlFooterInsetStart, this.f29725am);
        this.f29694P = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.f29694P);
        this.f29695Q = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.f29695Q);
        this.f29683E = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.f29683E);
        this.f29684F = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent, this.f29684F);
        this.f29686H = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.f29686H);
        this.f29689K = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.f29689K);
        this.f29687I = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.f29687I);
        this.f29690L = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.f29690L);
        this.f29691M = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.f29691M);
        this.f29692N = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.f29692N);
        this.f29693O = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.f29693O);
        this.f29685G = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.f29685G);
        this.f29685G = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, this.f29685G);
        this.f29681C = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.f29681C);
        this.f29682D = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.f29682D);
        this.f29688J = obtainStyledAttributes.getBoolean(C5598R.styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.f29688J);
        this.f29753p = obtainStyledAttributes.getResourceId(C5598R.styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.f29753p);
        this.f29754q = obtainStyledAttributes.getResourceId(C5598R.styleable.SmartRefreshLayout_srlFixedFooterViewId, this.f29754q);
        this.f29755r = obtainStyledAttributes.getResourceId(C5598R.styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.f29755r);
        this.f29756s = obtainStyledAttributes.getResourceId(C5598R.styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.f29756s);
        this.f29697S = this.f29697S || obtainStyledAttributes.hasValue(C5598R.styleable.SmartRefreshLayout_srlEnableLoadMore);
        this.f29698T = this.f29698T || obtainStyledAttributes.hasValue(C5598R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent);
        this.f29699U = this.f29699U || obtainStyledAttributes.hasValue(C5598R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent);
        this.f29721ai = obtainStyledAttributes.hasValue(C5598R.styleable.SmartRefreshLayout_srlHeaderHeight) ? DimensionStatus.XmlLayoutUnNotify : this.f29721ai;
        this.f29723ak = obtainStyledAttributes.hasValue(C5598R.styleable.SmartRefreshLayout_srlFooterHeight) ? DimensionStatus.XmlLayoutUnNotify : this.f29723ak;
        int color = obtainStyledAttributes.getColor(C5598R.styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = obtainStyledAttributes.getColor(C5598R.styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.f29763z = new int[]{color2, color};
            } else {
                this.f29763z = new int[]{color2};
            }
        } else if (color != 0) {
            this.f29763z = new int[]{0, color};
        }
        if (this.f29690L && !obtainStyledAttributes.hasValue(C5598R.styleable.SmartRefreshLayout_srlEnableOverScrollDrag)) {
            this.f29688J = true;
        }
        if (this.f29688J && !this.f29697S && !this.f29680B) {
            this.f29680B = true;
        }
        obtainStyledAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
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
            boolean r10 = com.scwang.smartrefresh.layout.p290c.SmartUtil.m5868c(r9)
            if (r10 == 0) goto L_0x0024
            if (r6 < r7) goto L_0x0021
            if (r4 != r8) goto L_0x0024
        L_0x0021:
            r5 = r4
            r6 = 2
            goto L_0x0030
        L_0x0024:
            boolean r7 = r9 instanceof com.scwang.smartrefresh.layout.p288a.RefreshInternal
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
            com.scwang.smartrefresh.layout.impl.a r4 = new com.scwang.smartrefresh.layout.impl.a
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.f29732at = r4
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
            com.scwang.smartrefresh.layout.a.h r6 = r11.f29730ar
            if (r6 != 0) goto L_0x0066
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p288a.RefreshHeader
            if (r6 == 0) goto L_0x0066
            goto L_0x008c
        L_0x0066:
            if (r4 == r7) goto L_0x006e
            if (r7 != r2) goto L_0x009b
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p288a.RefreshFooter
            if (r6 == 0) goto L_0x009b
        L_0x006e:
            boolean r6 = r11.f29680B
            if (r6 != 0) goto L_0x0079
            boolean r6 = r11.f29697S
            if (r6 != 0) goto L_0x0077
            goto L_0x0079
        L_0x0077:
            r6 = 0
            goto L_0x007a
        L_0x0079:
            r6 = 1
        L_0x007a:
            r11.f29680B = r6
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p288a.RefreshFooter
            if (r6 == 0) goto L_0x0083
            com.scwang.smartrefresh.layout.a.f r5 = (com.scwang.smartrefresh.layout.p288a.RefreshFooter) r5
            goto L_0x0089
        L_0x0083:
            com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper r6 = new com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper
            r6.<init>(r5)
            r5 = r6
        L_0x0089:
            r11.f29731as = r5
            goto L_0x009b
        L_0x008c:
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p288a.RefreshHeader
            if (r6 == 0) goto L_0x0093
            com.scwang.smartrefresh.layout.a.g r5 = (com.scwang.smartrefresh.layout.p288a.RefreshHeader) r5
            goto L_0x0099
        L_0x0093:
            com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper r6 = new com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper
            r6.<init>(r5)
            r5 = r6
        L_0x0099:
            r11.f29730ar = r5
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
        RefreshInternal hVar;
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            if (this.f29734av == null) {
                this.f29734av = new Handler();
            }
            List<DelayedRunnable> list = this.f29736ax;
            View view = null;
            if (list != null) {
                for (DelayedRunnable aVar : list) {
                    this.f29734av.postDelayed(aVar, aVar.f29815a);
                }
                this.f29736ax.clear();
                this.f29736ax = null;
            }
            if (this.f29730ar == null) {
                DefaultRefreshHeaderCreator bVar = f29677aH;
                if (bVar != null) {
                    mo5933b(bVar.m5972a(getContext(), this));
                } else {
                    mo5933b(new BezierRadarHeader(getContext()));
                }
            }
            if (this.f29731as == null) {
                DefaultRefreshFooterCreator aVar2 = f29676aG;
                if (aVar2 != null) {
                    mo5935b(aVar2.m5973a(getContext(), this));
                } else {
                    boolean z = this.f29680B;
                    mo5935b(new BallPulseFooter(getContext()));
                    this.f29680B = z;
                }
            } else {
                this.f29680B = this.f29680B || !this.f29697S;
            }
            if (this.f29732at == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    RefreshInternal hVar2 = this.f29730ar;
                    if ((hVar2 == null || childAt != hVar2.getView()) && ((hVar = this.f29731as) == null || childAt != hVar.getView())) {
                        this.f29732at = new RefreshContentWrapper(childAt);
                    }
                }
            }
            if (this.f29732at == null) {
                int a = DensityUtil.m5885a(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(C5598R.string.srl_content_empty);
                super.addView(textView, -1, -1);
                this.f29732at = new RefreshContentWrapper(textView);
                this.f29732at.mo5834a().setPadding(a, a, a, a);
            }
            int i2 = this.f29753p;
            View findViewById = i2 > 0 ? findViewById(i2) : null;
            int i3 = this.f29754q;
            if (i3 > 0) {
                view = findViewById(i3);
            }
            this.f29732at.mo5826a(this.f29714ab);
            this.f29732at.mo5825a(this.f29693O);
            this.f29732at.mo5827a(this.f29735aw, findViewById, view);
            if (this.f29739b != 0) {
                mo6022a(RefreshState.None);
                RefreshContent eVar = this.f29732at;
                this.f29739b = 0;
                eVar.mo5832a(0, this.f29755r, this.f29756s);
            }
        }
        int[] iArr = this.f29763z;
        if (iArr != null) {
            RefreshInternal hVar3 = this.f29730ar;
            if (hVar3 != null) {
                hVar3.setPrimaryColors(iArr);
            }
            RefreshInternal hVar4 = this.f29731as;
            if (hVar4 != null) {
                hVar4.setPrimaryColors(this.f29763z);
            }
        }
        RefreshContent eVar2 = this.f29732at;
        if (eVar2 != null) {
            super.bringChildToFront(eVar2.mo5834a());
        }
        RefreshInternal hVar5 = this.f29730ar;
        if (!(hVar5 == null || hVar5.getSpinnerStyle() == SpinnerStyle.FixedBehind)) {
            super.bringChildToFront(this.f29730ar.getView());
        }
        RefreshInternal hVar6 = this.f29731as;
        if (!(hVar6 == null || hVar6.getSpinnerStyle() == SpinnerStyle.FixedBehind)) {
            super.bringChildToFront(this.f29731as.getView());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0120  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 770
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = super.getChildAt(i5);
            if (!(childAt.getVisibility() == 8 || childAt.getTag(C5598R.string.srl_component_falsify) == childAt)) {
                RefreshContent eVar = this.f29732at;
                boolean z2 = true;
                if (eVar != null && eVar.mo5834a() == childAt) {
                    boolean z3 = isInEditMode() && this.f29686H && m6020a(this.f29679A) && this.f29730ar != null;
                    View a = this.f29732at.mo5834a();
                    LayoutParams layoutParams = (LayoutParams) a.getLayoutParams();
                    int i6 = layoutParams.leftMargin + paddingLeft;
                    int i7 = layoutParams.topMargin + paddingTop;
                    int measuredWidth = a.getMeasuredWidth() + i6;
                    int measuredHeight = a.getMeasuredHeight() + i7;
                    if (z3 && m6019a(this.f29683E, this.f29730ar)) {
                        int i8 = this.f29720ah;
                        i7 += i8;
                        measuredHeight += i8;
                    }
                    a.layout(i6, i7, measuredWidth, measuredHeight);
                }
                RefreshInternal hVar = this.f29730ar;
                if (hVar != null && hVar.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.f29686H && m6020a(this.f29679A);
                    View view = this.f29730ar.getView();
                    LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                    int i9 = layoutParams2.leftMargin;
                    int i10 = layoutParams2.topMargin + this.f29724al;
                    int measuredWidth2 = view.getMeasuredWidth() + i9;
                    int measuredHeight2 = view.getMeasuredHeight() + i10;
                    if (!z4 && this.f29730ar.getSpinnerStyle() == SpinnerStyle.Translate) {
                        int i11 = this.f29720ah;
                        i10 -= i11;
                        measuredHeight2 -= i11;
                    }
                    view.layout(i9, i10, measuredWidth2, measuredHeight2);
                }
                RefreshInternal hVar2 = this.f29731as;
                if (hVar2 != null && hVar2.getView() == childAt) {
                    if (!isInEditMode() || !this.f29686H || !m6020a(this.f29680B)) {
                        z2 = false;
                    }
                    View view2 = this.f29731as.getView();
                    LayoutParams layoutParams3 = (LayoutParams) view2.getLayoutParams();
                    SpinnerStyle spinnerStyle = this.f29731as.getSpinnerStyle();
                    int i12 = layoutParams3.leftMargin;
                    int measuredHeight3 = (layoutParams3.topMargin + getMeasuredHeight()) - this.f29725am;
                    if (spinnerStyle == SpinnerStyle.MatchLayout) {
                        measuredHeight3 = layoutParams3.topMargin - this.f29725am;
                    } else if (z2 || spinnerStyle == SpinnerStyle.FixedFront || spinnerStyle == SpinnerStyle.FixedBehind) {
                        measuredHeight3 -= this.f29722aj;
                    } else if (spinnerStyle == SpinnerStyle.Scale && this.f29739b < 0) {
                        measuredHeight3 -= Math.max(m6020a(this.f29680B) ? -this.f29739b : 0, 0);
                    }
                    view2.layout(i12, measuredHeight3, view2.getMeasuredWidth() + i12, view2.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f29735aw.mo5967a(0, true);
        mo6022a(RefreshState.None);
        Handler handler = this.f29734av;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f29734av = null;
        }
        List<DelayedRunnable> list = this.f29736ax;
        if (list != null) {
            list.clear();
            this.f29736ax = null;
        }
        this.f29697S = true;
        this.f29711aL = null;
        ValueAnimator valueAnimator = this.f29712aM;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f29712aM.removeAllUpdateListeners();
            this.f29712aM.cancel();
            this.f29712aM = null;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        RefreshContent eVar = this.f29732at;
        View a = eVar != null ? eVar.mo5834a() : null;
        RefreshInternal hVar = this.f29730ar;
        if (hVar != null && hVar.getView() == view) {
            if (!m6020a(this.f29679A) || (!this.f29686H && isInEditMode())) {
                return true;
            }
            if (a != null) {
                int max = Math.max(a.getTop() + a.getPaddingTop() + this.f29739b, view.getTop());
                int i = this.f29704aB;
                if (!(i == 0 || (paint2 = this.f29733au) == null)) {
                    paint2.setColor(i);
                    if (this.f29730ar.getSpinnerStyle() == SpinnerStyle.Scale) {
                        max = view.getBottom();
                    } else if (this.f29730ar.getSpinnerStyle() == SpinnerStyle.Translate) {
                        max = view.getBottom() + this.f29739b;
                    }
                    canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), max, this.f29733au);
                }
                if (this.f29681C && this.f29730ar.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        RefreshInternal hVar2 = this.f29731as;
        if (hVar2 != null && hVar2.getView() == view) {
            if (!m6020a(this.f29680B) || (!this.f29686H && isInEditMode())) {
                return true;
            }
            if (a != null) {
                int min = Math.min((a.getBottom() - a.getPaddingBottom()) + this.f29739b, view.getBottom());
                int i2 = this.f29705aC;
                if (!(i2 == 0 || (paint = this.f29733au) == null)) {
                    paint.setColor(i2);
                    if (this.f29731as.getSpinnerStyle() == SpinnerStyle.Scale) {
                        min = view.getTop();
                    } else if (this.f29731as.getSpinnerStyle() == SpinnerStyle.Translate) {
                        min = view.getTop() + this.f29739b;
                    }
                    canvas.drawRect(view.getLeft(), min, view.getRight(), view.getBottom(), this.f29733au);
                }
                if (this.f29682D && this.f29731as.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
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
        this.f29760w.getCurrY();
        if (this.f29760w.computeScrollOffset()) {
            int finalY = this.f29760w.getFinalY();
            if ((finalY >= 0 || !this.f29679A || !this.f29732at.mo5822c()) && (finalY <= 0 || !this.f29680B || !this.f29732at.mo5821d())) {
                this.f29709aJ = true;
                invalidate();
                return;
            }
            if (this.f29709aJ) {
                if (Build.VERSION.SDK_INT >= 14) {
                    f = finalY > 0 ? -this.f29760w.getCurrVelocity() : this.f29760w.getCurrVelocity();
                } else {
                    f = ((this.f29760w.getCurrY() - finalY) * 1.0f) / Math.max(this.f29760w.getDuration() - this.f29760w.timePassed(), 1);
                }
                m6042a(f);
            }
            this.f29760w.forceFinished(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:202:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0304  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r23) {
        /*
            Method dump skipped, instructions count: 862
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: a */
    protected boolean m6021a(Float f) {
        float floatValue = f == null ? this.f29759v : f.floatValue();
        if (Math.abs(floatValue) > this.f29757t) {
            if (this.f29739b * floatValue < 0.0f) {
                if (this.f29737ay == RefreshState.Refreshing || this.f29737ay == RefreshState.Loading || (this.f29739b < 0 && this.f29696R)) {
                    this.f29711aL = new RunnableC5617b(floatValue).m5974a();
                    return true;
                } else if (this.f29737ay.isReleaseToOpening) {
                    return true;
                }
            }
            if ((floatValue < 0.0f && ((this.f29687I && this.f29680B) || ((this.f29737ay == RefreshState.Loading && this.f29739b >= 0) || (this.f29689K && m6020a(this.f29680B))))) || (floatValue > 0.0f && ((this.f29687I && this.f29679A) || (this.f29737ay == RefreshState.Refreshing && this.f29739b <= 0)))) {
                this.f29709aJ = false;
                this.f29760w.fling(0, 0, 0, (int) (-floatValue), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.f29760w.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    /* renamed from: a */
    protected boolean m6041a(int i) {
        if (i == 0) {
            if (this.f29712aM != null) {
                if (this.f29737ay.isFinishing || this.f29737ay == RefreshState.TwoLevelReleased) {
                    return true;
                }
                if (this.f29737ay == RefreshState.PullDownCanceled) {
                    this.f29735aw.mo5963a(RefreshState.PullDownToRefresh);
                } else if (this.f29737ay == RefreshState.PullUpCanceled) {
                    this.f29735aw.mo5963a(RefreshState.PullUpToLoad);
                }
                this.f29712aM.cancel();
                this.f29712aM = null;
            }
            this.f29711aL = null;
        }
        return this.f29712aM != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo6022a(RefreshState refreshState) {
        RefreshState refreshState2 = this.f29737ay;
        if (refreshState2 != refreshState) {
            this.f29737ay = refreshState;
            this.f29738az = refreshState;
            RefreshInternal hVar = this.f29730ar;
            RefreshInternal hVar2 = this.f29731as;
            OnMultiPurposeListener cVar = this.f29713aa;
            if (hVar != null) {
                hVar.mo5816a(this, refreshState2, refreshState);
            }
            if (hVar2 != null) {
                hVar2.mo5816a(this, refreshState2, refreshState);
            }
            if (cVar != null) {
                cVar.mo5816a(this, refreshState2, refreshState);
            }
        } else if (this.f29738az != refreshState2) {
            this.f29738az = refreshState2;
        }
    }

    protected void setStateDirectLoading(boolean z) {
        if (this.f29737ay != RefreshState.Loading) {
            this.f29703aA = System.currentTimeMillis();
            this.f29708aF = true;
            mo6022a(RefreshState.Loading);
            OnLoadMoreListener bVar = this.f29701W;
            if (bVar != null) {
                if (z) {
                    bVar.mo5889a(this);
                }
            } else if (this.f29713aa == null) {
                mo5921g(2000);
            }
            RefreshInternal hVar = this.f29731as;
            if (hVar != null) {
                int i = this.f29722aj;
                hVar.mo5806b(this, i, (int) (this.f29727ao * i));
            }
            OnMultiPurposeListener cVar = this.f29713aa;
            if (cVar != null && (this.f29731as instanceof RefreshFooter)) {
                if (cVar != null && z) {
                    cVar.mo5889a(this);
                }
                int i2 = this.f29722aj;
                this.f29713aa.mo5887b((RefreshFooter) this.f29731as, i2, (int) (this.f29727ao * i2));
            }
        }
    }

    /* renamed from: a */
    protected void m6043a() {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SmartRefreshLayout.this.setStateDirectLoading(true);
            }
        };
        mo6022a(RefreshState.LoadReleased);
        ValueAnimator a = this.f29735aw.mo5968a(-this.f29722aj);
        if (a != null) {
            a.addListener(animatorListenerAdapter);
        }
        RefreshInternal hVar = this.f29731as;
        if (hVar != null) {
            int i = this.f29722aj;
            hVar.mo5812a(this, i, (int) (this.f29727ao * i));
        }
        OnMultiPurposeListener cVar = this.f29713aa;
        if (cVar != null) {
            RefreshInternal hVar2 = this.f29731as;
            if (hVar2 instanceof RefreshFooter) {
                int i2 = this.f29722aj;
                cVar.mo5895a((RefreshFooter) hVar2, i2, (int) (this.f29727ao * i2));
            }
        }
        if (a == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    /* renamed from: b */
    protected void m6017b() {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SmartRefreshLayout.this.f29703aA = System.currentTimeMillis();
                SmartRefreshLayout.this.mo6022a(RefreshState.Refreshing);
                if (SmartRefreshLayout.this.f29700V != null) {
                    SmartRefreshLayout.this.f29700V.mo5888a_(SmartRefreshLayout.this);
                } else if (SmartRefreshLayout.this.f29713aa == null) {
                    SmartRefreshLayout.this.mo5920h(animationInterpolatorC1050g.f7625a);
                }
                if (SmartRefreshLayout.this.f29730ar != null) {
                    RefreshInternal hVar = SmartRefreshLayout.this.f29730ar;
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    hVar.mo5806b(smartRefreshLayout, smartRefreshLayout.f29720ah, (int) (SmartRefreshLayout.this.f29726an * SmartRefreshLayout.this.f29720ah));
                }
                if (SmartRefreshLayout.this.f29713aa != null && (SmartRefreshLayout.this.f29730ar instanceof RefreshHeader)) {
                    SmartRefreshLayout.this.f29713aa.mo5888a_(SmartRefreshLayout.this);
                    SmartRefreshLayout.this.f29713aa.mo5886b((RefreshHeader) SmartRefreshLayout.this.f29730ar, SmartRefreshLayout.this.f29720ah, (int) (SmartRefreshLayout.this.f29726an * SmartRefreshLayout.this.f29720ah));
                }
            }
        };
        mo6022a(RefreshState.RefreshReleased);
        ValueAnimator a = this.f29735aw.mo5968a(this.f29720ah);
        if (a != null) {
            a.addListener(animatorListenerAdapter);
        }
        RefreshInternal hVar = this.f29730ar;
        if (hVar != null) {
            int i = this.f29720ah;
            hVar.mo5812a(this, i, (int) (this.f29726an * i));
        }
        OnMultiPurposeListener cVar = this.f29713aa;
        if (cVar != null) {
            RefreshInternal hVar2 = this.f29730ar;
            if (hVar2 instanceof RefreshHeader) {
                int i2 = this.f29720ah;
                cVar.mo5892a((RefreshHeader) hVar2, i2, (int) (this.f29726an * i2));
            }
        }
        if (a == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    /* renamed from: c */
    protected void m6011c() {
        if (this.f29737ay != RefreshState.None && this.f29739b == 0) {
            mo6022a(RefreshState.None);
        }
        if (this.f29739b != 0) {
            this.f29735aw.mo5968a(0);
        }
    }

    protected void setViceState(RefreshState refreshState) {
        if (this.f29737ay.isDragging && this.f29737ay.isHeader != refreshState.isHeader) {
            mo6022a(RefreshState.None);
        }
        if (this.f29738az != refreshState) {
            this.f29738az = refreshState;
        }
    }

    /* renamed from: a */
    protected boolean m6019a(boolean z, RefreshInternal hVar) {
        return z || this.f29690L || hVar == null || hVar.getSpinnerStyle() == SpinnerStyle.FixedBehind;
    }

    /* renamed from: a */
    protected boolean m6020a(boolean z) {
        return z && !this.f29690L;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$b */
    /* loaded from: classes2.dex */
    public class RunnableC5617b implements Runnable {

        /* renamed from: a */
        int f29799a;

        /* renamed from: d */
        float f29802d;

        /* renamed from: b */
        int f29800b = 0;

        /* renamed from: c */
        int f29801c = 10;

        /* renamed from: e */
        float f29803e = 0.98f;

        /* renamed from: f */
        long f29804f = 0;

        /* renamed from: g */
        long f29805g = AnimationUtils.currentAnimationTimeMillis();

        RunnableC5617b(float f) {
            this.f29802d = f;
            this.f29799a = SmartRefreshLayout.this.f29739b;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
            if (r0.m6020a(r0.f29680B) != false) goto L_0x002e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
            if (r0.m6020a(r0.f29680B) != false) goto L_0x004c;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
            if (r10.f29806h.f29739b >= (-r10.f29806h.f29722aj)) goto L_0x0057;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
            if (r10.f29806h.f29739b > r10.f29806h.f29720ah) goto L_0x0069;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Runnable m5974a() {
            /*
                Method dump skipped, instructions count: 217
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.RunnableC5617b.m5974a():java.lang.Runnable");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SmartRefreshLayout.this.f29711aL == this && !SmartRefreshLayout.this.f29737ay.isFinishing) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                this.f29802d = (float) (this.f29802d * Math.pow(this.f29803e, (currentAnimationTimeMillis - this.f29804f) / (1000 / this.f29801c)));
                float f = this.f29802d * ((((float) (currentAnimationTimeMillis - this.f29805g)) * 1.0f) / 1000.0f);
                if (Math.abs(f) > 1.0f) {
                    this.f29805g = currentAnimationTimeMillis;
                    this.f29799a = (int) (this.f29799a + f);
                    if (SmartRefreshLayout.this.f29739b * this.f29799a > 0) {
                        SmartRefreshLayout.this.f29735aw.mo5967a(this.f29799a, true);
                        SmartRefreshLayout.this.postDelayed(this, this.f29801c);
                        return;
                    }
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f29711aL = null;
                    smartRefreshLayout.f29735aw.mo5967a(0, true);
                    SmartUtil.m5871a(SmartRefreshLayout.this.f29732at.mo5823b(), (int) (-this.f29802d));
                    if (SmartRefreshLayout.this.f29708aF && f > 0.0f) {
                        SmartRefreshLayout.this.f29708aF = false;
                        return;
                    }
                    return;
                }
                SmartRefreshLayout.this.f29711aL = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$a */
    /* loaded from: classes2.dex */
    public class RunnableC5616a implements Runnable {

        /* renamed from: c */
        int f29794c;

        /* renamed from: f */
        float f29797f;

        /* renamed from: a */
        int f29792a = 0;

        /* renamed from: b */
        int f29793b = 10;

        /* renamed from: e */
        float f29796e = 0.0f;

        /* renamed from: d */
        long f29795d = AnimationUtils.currentAnimationTimeMillis();

        RunnableC5616a(float f, int i) {
            this.f29797f = f;
            this.f29794c = i;
            SmartRefreshLayout.this.postDelayed(this, this.f29793b);
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            if (SmartRefreshLayout.this.f29711aL == this && !SmartRefreshLayout.this.f29737ay.isFinishing) {
                if (Math.abs(SmartRefreshLayout.this.f29739b) < Math.abs(this.f29794c)) {
                    this.f29792a = this.f29792a + 1;
                    this.f29797f = (float) (this.f29797f * Math.pow(0.949999988079071d, i * 2));
                } else if (this.f29794c != 0) {
                    this.f29792a = this.f29792a + 1;
                    this.f29797f = (float) (this.f29797f * Math.pow(0.44999998807907104d, i3 * 2));
                } else {
                    this.f29792a = this.f29792a + 1;
                    this.f29797f = (float) (this.f29797f * Math.pow(0.8500000238418579d, i2 * 2));
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float f = this.f29797f * ((((float) (currentAnimationTimeMillis - this.f29795d)) * 1.0f) / 1000.0f);
                if (Math.abs(f) >= 1.0f) {
                    this.f29795d = currentAnimationTimeMillis;
                    this.f29796e += f;
                    SmartRefreshLayout.this.m6016b(this.f29796e);
                    SmartRefreshLayout.this.postDelayed(this, this.f29793b);
                    return;
                }
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f29711aL = null;
                if (Math.abs(smartRefreshLayout.f29739b) >= Math.abs(this.f29794c)) {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    smartRefreshLayout2.m6040a(this.f29794c, 0, smartRefreshLayout2.f29762y, Math.min(Math.max((int) DensityUtil.m5884a(Math.abs(SmartRefreshLayout.this.f29739b - this.f29794c)), 30), 100) * 10);
                }
            }
        }
    }

    /* renamed from: a */
    protected ValueAnimator m6040a(int i, int i2, Interpolator interpolator, int i3) {
        if (this.f29739b == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.f29712aM;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f29711aL = null;
        this.f29712aM = ValueAnimator.ofInt(this.f29739b, i);
        this.f29712aM.setDuration(i3);
        this.f29712aM.setInterpolator(interpolator);
        this.f29712aM.addListener(new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f29712aM = null;
                if (smartRefreshLayout.f29739b == 0 && SmartRefreshLayout.this.f29737ay != RefreshState.None && !SmartRefreshLayout.this.f29737ay.isOpening) {
                    SmartRefreshLayout.this.mo6022a(RefreshState.None);
                } else if (SmartRefreshLayout.this.f29737ay != SmartRefreshLayout.this.f29738az) {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    smartRefreshLayout2.setViceState(smartRefreshLayout2.f29737ay);
                }
            }
        });
        this.f29712aM.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                SmartRefreshLayout.this.f29735aw.mo5967a(((Integer) valueAnimator2.getAnimatedValue()).intValue(), false);
            }
        });
        this.f29712aM.setStartDelay(i2);
        this.f29712aM.start();
        return this.f29712aM;
    }

    /* renamed from: a */
    protected void m6042a(float f) {
        if (this.f29712aM != null) {
            return;
        }
        if (f > 0.0f && (this.f29737ay == RefreshState.Refreshing || this.f29737ay == RefreshState.TwoLevel)) {
            this.f29711aL = new RunnableC5616a(f, this.f29720ah);
        } else if (f < 0.0f && (this.f29737ay == RefreshState.Loading || ((this.f29685G && this.f29696R && m6020a(this.f29680B)) || (this.f29689K && !this.f29696R && m6020a(this.f29680B) && this.f29737ay != RefreshState.Refreshing)))) {
            this.f29711aL = new RunnableC5616a(f, -this.f29722aj);
        } else if (this.f29739b == 0 && this.f29687I) {
            this.f29711aL = new RunnableC5616a(f, 0);
        }
    }

    /* renamed from: d */
    protected void m6006d() {
        if (this.f29737ay == RefreshState.TwoLevel) {
            if (this.f29759v > -1000 && this.f29739b > getMeasuredHeight() / 2) {
                ValueAnimator a = this.f29735aw.mo5968a(getMeasuredHeight());
                if (a != null) {
                    a.setDuration(this.f29742e);
                }
            } else if (this.f29751n) {
                this.f29735aw.mo5958c();
            }
        } else if (this.f29737ay == RefreshState.Loading || (this.f29685G && this.f29696R && this.f29739b < 0 && m6020a(this.f29680B))) {
            int i = this.f29739b;
            int i2 = this.f29722aj;
            if (i < (-i2)) {
                this.f29735aw.mo5968a(-i2);
            } else if (i > 0) {
                this.f29735aw.mo5968a(0);
            }
        } else if (this.f29737ay == RefreshState.Refreshing) {
            int i3 = this.f29739b;
            int i4 = this.f29720ah;
            if (i3 > i4) {
                this.f29735aw.mo5968a(i4);
            } else if (i3 < 0) {
                this.f29735aw.mo5968a(0);
            }
        } else if (this.f29737ay == RefreshState.PullDownToRefresh) {
            this.f29735aw.mo5963a(RefreshState.PullDownCanceled);
        } else if (this.f29737ay == RefreshState.PullUpToLoad) {
            this.f29735aw.mo5963a(RefreshState.PullUpCanceled);
        } else if (this.f29737ay == RefreshState.ReleaseToRefresh) {
            this.f29735aw.mo5963a(RefreshState.Refreshing);
        } else if (this.f29737ay == RefreshState.ReleaseToLoad) {
            this.f29735aw.mo5963a(RefreshState.Loading);
        } else if (this.f29737ay == RefreshState.ReleaseToTwoLevel) {
            this.f29735aw.mo5963a(RefreshState.TwoLevelReleased);
        } else if (this.f29737ay == RefreshState.RefreshReleased) {
            if (this.f29712aM == null) {
                this.f29735aw.mo5968a(this.f29720ah);
            }
        } else if (this.f29737ay == RefreshState.LoadReleased) {
            if (this.f29712aM == null) {
                this.f29735aw.mo5968a(-this.f29722aj);
            }
        } else if (this.f29739b != 0) {
            this.f29735aw.mo5968a(0);
        }
    }

    /* renamed from: b */
    protected void m6016b(float f) {
        float f2 = (!this.f29716ad || this.f29693O || f >= 0.0f || this.f29732at.mo5821d()) ? f : 0.0f;
        if (this.f29737ay == RefreshState.TwoLevel && f2 > 0.0f) {
            this.f29735aw.mo5967a(Math.min((int) f2, getMeasuredHeight()), true);
        } else if (this.f29737ay == RefreshState.Refreshing && f2 >= 0.0f) {
            int i = this.f29720ah;
            if (f2 < i) {
                this.f29735aw.mo5967a((int) f2, true);
            } else {
                double d = (this.f29726an - 1.0f) * i;
                int max = Math.max((this.f29744g * 4) / 3, getHeight());
                int i2 = this.f29720ah;
                double d2 = max - i2;
                double max2 = Math.max(0.0f, (f2 - i2) * this.f29749l);
                double d3 = -max2;
                if (d2 == 0.0d) {
                    d2 = 1.0d;
                }
                this.f29735aw.mo5967a(((int) Math.min(d * (1.0d - Math.pow(100.0d, d3 / d2)), max2)) + this.f29720ah, true);
            }
        } else if (f2 < 0.0f && (this.f29737ay == RefreshState.Loading || ((this.f29685G && this.f29696R && m6020a(this.f29680B)) || (this.f29689K && !this.f29696R && m6020a(this.f29680B))))) {
            int i3 = this.f29722aj;
            if (f2 > (-i3)) {
                this.f29735aw.mo5967a((int) f2, true);
            } else {
                double d4 = (this.f29727ao - 1.0f) * i3;
                int max3 = Math.max((this.f29744g * 4) / 3, getHeight());
                int i4 = this.f29722aj;
                double d5 = max3 - i4;
                double d6 = -Math.min(0.0f, (i4 + f2) * this.f29749l);
                double d7 = -d6;
                if (d5 == 0.0d) {
                    d5 = 1.0d;
                }
                this.f29735aw.mo5967a(((int) (-Math.min(d4 * (1.0d - Math.pow(100.0d, d7 / d5)), d6))) - this.f29722aj, true);
            }
        } else if (f2 >= 0.0f) {
            double d8 = this.f29726an * this.f29720ah;
            double max4 = Math.max(this.f29744g / 2, getHeight());
            double max5 = Math.max(0.0f, this.f29749l * f2);
            double d9 = -max5;
            if (max4 == 0.0d) {
                max4 = 1.0d;
            }
            this.f29735aw.mo5967a((int) Math.min(d8 * (1.0d - Math.pow(100.0d, d9 / max4)), max5), true);
        } else {
            double d10 = this.f29727ao * this.f29722aj;
            double max6 = Math.max(this.f29744g / 2, getHeight());
            double d11 = -Math.min(0.0f, this.f29749l * f2);
            double d12 = -d11;
            if (max6 == 0.0d) {
                max6 = 1.0d;
            }
            this.f29735aw.mo5967a((int) (-Math.min(d10 * (1.0d - Math.pow(100.0d, d12 / max6)), d11)), true);
        }
        if (this.f29689K && !this.f29696R && m6020a(this.f29680B) && f2 < 0.0f && this.f29737ay != RefreshState.Refreshing && this.f29737ay != RefreshState.Loading && this.f29737ay != RefreshState.LoadFinish) {
            if (this.f29695Q) {
                this.f29711aL = null;
                this.f29735aw.mo5968a(-this.f29722aj);
            }
            setStateDirectLoading(false);
            postDelayed(new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.6
                @Override // java.lang.Runnable
                public void run() {
                    if (SmartRefreshLayout.this.f29701W != null) {
                        SmartRefreshLayout.this.f29701W.mo5889a(SmartRefreshLayout.this);
                    } else if (SmartRefreshLayout.this.f29713aa == null) {
                        SmartRefreshLayout.this.mo5921g(2000);
                    }
                    OnMultiPurposeListener cVar = SmartRefreshLayout.this.f29713aa;
                    if (cVar != null) {
                        cVar.mo5889a(SmartRefreshLayout.this);
                    }
                }
            }, this.f29743f);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    /* renamed from: a */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* loaded from: classes2.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f29790a;

        /* renamed from: b */
        public SpinnerStyle f29791b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f29790a = 0;
            this.f29791b = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5598R.styleable.SmartRefreshLayout_Layout);
            this.f29790a = obtainStyledAttributes.getColor(C5598R.styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.f29790a);
            if (obtainStyledAttributes.hasValue(C5598R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle)) {
                this.f29791b = SpinnerStyle.values()[obtainStyledAttributes.getInt(C5598R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, SpinnerStyle.Translate.ordinal())];
            }
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f29790a = 0;
            this.f29791b = null;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f29790a = 0;
            this.f29791b = null;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f29790a = 0;
            this.f29791b = null;
        }
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f29719ag.m34619a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i) {
        return (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) && (this.f29679A || this.f29680B);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i) {
        this.f29719ag.m34616a(view, view2, i);
        this.f29718af.m34626b(i & 2);
        this.f29715ac = this.f29739b;
        this.f29716ad = true;
        m6041a(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(@NonNull View view, int i, int i2, @NonNull int[] iArr) {
        int i3;
        int i4 = this.f29715ac;
        if (i2 * i4 > 0) {
            if (Math.abs(i2) > Math.abs(this.f29715ac)) {
                i3 = this.f29715ac;
                this.f29715ac = 0;
            } else {
                this.f29715ac -= i2;
                i3 = i2;
            }
            m6016b(this.f29715ac);
        } else if (i2 <= 0 || !this.f29708aF) {
            i3 = 0;
        } else {
            this.f29715ac = i4 - i2;
            m6016b(this.f29715ac);
            i3 = i2;
        }
        this.f29718af.m34632a(i, i2 - i3, iArr, null);
        iArr[1] = iArr[1] + i3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4) {
        this.f29718af.m34635a(i, i2, i3, i4, this.f29717ae);
        int i5 = i4 + this.f29717ae[1];
        if (i5 != 0 && ((i5 < 0 && this.f29679A) || (i5 > 0 && this.f29680B))) {
            if (this.f29738az == RefreshState.None || this.f29738az.isOpening) {
                this.f29735aw.mo5963a(i5 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
            }
            int i6 = this.f29715ac - i5;
            this.f29715ac = i6;
            m6016b(i6);
        }
        if (this.f29708aF && i2 < 0) {
            this.f29708aF = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View view, float f, float f2) {
        return (this.f29708aF && f2 > 0.0f) || m6021a(Float.valueOf(-f2)) || this.f29718af.m34639a(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View view, float f, float f2, boolean z) {
        return this.f29718af.m34638a(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(@NonNull View view) {
        this.f29719ag.m34618a(view);
        this.f29716ad = false;
        this.f29715ac = 0;
        m6006d();
        this.f29718af.m34624c();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f29718af.m34628a(z);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f29718af.m34640a();
    }

    /* renamed from: c */
    public SmartRefreshLayout mo5900t(float f) {
        if (this.f29723ak.canReplaceWith(DimensionStatus.CodeExact)) {
            this.f29722aj = DensityUtil.m5885a(f);
            this.f29723ak = DimensionStatus.CodeExactUnNotify;
            RefreshInternal hVar = this.f29731as;
            if (hVar != null) {
                hVar.getView().requestLayout();
            }
        }
        return this;
    }

    /* renamed from: d */
    public SmartRefreshLayout mo5901s(float f) {
        if (this.f29721ai.canReplaceWith(DimensionStatus.CodeExact)) {
            this.f29720ah = DensityUtil.m5885a(f);
            this.f29721ai = DimensionStatus.CodeExactUnNotify;
            RefreshInternal hVar = this.f29730ar;
            if (hVar != null) {
                hVar.getView().requestLayout();
            }
        }
        return this;
    }

    /* renamed from: e */
    public SmartRefreshLayout mo5902r(float f) {
        this.f29724al = DensityUtil.m5885a(f);
        return this;
    }

    /* renamed from: f */
    public SmartRefreshLayout mo5904q(float f) {
        this.f29725am = DensityUtil.m5885a(f);
        return this;
    }

    /* renamed from: g */
    public SmartRefreshLayout mo5906p(float f) {
        this.f29749l = f;
        return this;
    }

    /* renamed from: h */
    public SmartRefreshLayout mo5908o(float f) {
        this.f29726an = f;
        RefreshInternal hVar = this.f29730ar;
        if (hVar == null || this.f29734av == null) {
            this.f29721ai = this.f29721ai.unNotify();
        } else {
            RefreshKernel iVar = this.f29735aw;
            int i = this.f29720ah;
            hVar.mo5813a(iVar, i, (int) (this.f29726an * i));
        }
        return this;
    }

    /* renamed from: i */
    public SmartRefreshLayout mo5911n(float f) {
        this.f29727ao = f;
        RefreshInternal hVar = this.f29731as;
        if (hVar == null || this.f29734av == null) {
            this.f29723ak = this.f29723ak.unNotify();
        } else {
            RefreshKernel iVar = this.f29735aw;
            int i = this.f29722aj;
            hVar.mo5813a(iVar, i, (int) (i * this.f29727ao));
        }
        return this;
    }

    /* renamed from: j */
    public SmartRefreshLayout mo5913m(float f) {
        this.f29728ap = f;
        return this;
    }

    /* renamed from: k */
    public SmartRefreshLayout mo5915l(float f) {
        this.f29729aq = f;
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5936b(@NonNull Interpolator interpolator) {
        this.f29762y = interpolator;
        return this;
    }

    /* renamed from: b */
    public SmartRefreshLayout mo5919i(int i) {
        this.f29743f = i;
        return this;
    }

    /* renamed from: b */
    public SmartRefreshLayout mo5944N(boolean z) {
        this.f29697S = true;
        this.f29680B = z;
        return this;
    }

    /* renamed from: c */
    public SmartRefreshLayout mo5943O(boolean z) {
        this.f29679A = z;
        return this;
    }

    /* renamed from: d */
    public SmartRefreshLayout mo5946L(boolean z) {
        this.f29683E = z;
        this.f29698T = true;
        return this;
    }

    /* renamed from: e */
    public SmartRefreshLayout mo5947K(boolean z) {
        this.f29684F = z;
        this.f29699U = true;
        return this;
    }

    /* renamed from: f */
    public SmartRefreshLayout mo5945M(boolean z) {
        this.f29689K = z;
        return this;
    }

    /* renamed from: g */
    public SmartRefreshLayout mo5948J(boolean z) {
        this.f29687I = z;
        return this;
    }

    /* renamed from: h */
    public SmartRefreshLayout mo5949I(boolean z) {
        this.f29690L = z;
        return this;
    }

    /* renamed from: i */
    public SmartRefreshLayout mo5950H(boolean z) {
        this.f29691M = z;
        return this;
    }

    /* renamed from: j */
    public SmartRefreshLayout mo5951G(boolean z) {
        this.f29692N = z;
        return this;
    }

    /* renamed from: k */
    public SmartRefreshLayout mo5952F(boolean z) {
        this.f29693O = z;
        RefreshContent eVar = this.f29732at;
        if (eVar != null) {
            eVar.mo5825a(z);
        }
        return this;
    }

    /* renamed from: l */
    public SmartRefreshLayout mo5953E(boolean z) {
        this.f29688J = z;
        return this;
    }

    @Deprecated
    /* renamed from: m */
    public SmartRefreshLayout mo5954D(boolean z) {
        this.f29685G = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    /* renamed from: n */
    public RefreshLayout mo5910n(boolean z) {
        this.f29685G = z;
        return this;
    }

    /* renamed from: o */
    public SmartRefreshLayout mo5955C(boolean z) {
        this.f29681C = z;
        return this;
    }

    /* renamed from: p */
    public SmartRefreshLayout mo5956B(boolean z) {
        this.f29682D = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    /* renamed from: q */
    public RefreshLayout mo5903q(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    /* renamed from: r */
    public SmartRefreshLayout mo5957A(boolean z) {
        this.f29694P = z;
        return this;
    }

    /* renamed from: s */
    public SmartRefreshLayout mo5896z(boolean z) {
        this.f29695Q = z;
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5933b(@NonNull RefreshHeader gVar) {
        return mo5932b(gVar, -1, -2);
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5932b(@NonNull RefreshHeader gVar, int i, int i2) {
        RefreshInternal hVar = this.f29730ar;
        if (hVar != null) {
            super.removeView(hVar.getView());
        }
        this.f29730ar = gVar;
        this.f29704aB = 0;
        this.f29706aD = false;
        this.f29721ai = this.f29721ai.unNotify();
        if (this.f29730ar.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
            super.addView(this.f29730ar.getView(), 0, new LayoutParams(i, i2));
        } else {
            super.addView(this.f29730ar.getView(), i, i2);
        }
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5935b(@NonNull RefreshFooter fVar) {
        return mo5934b(fVar, -1, -2);
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5934b(@NonNull RefreshFooter fVar, int i, int i2) {
        RefreshInternal hVar = this.f29731as;
        if (hVar != null) {
            super.removeView(hVar.getView());
        }
        this.f29731as = fVar;
        this.f29705aC = 0;
        this.f29707aE = false;
        this.f29723ak = this.f29723ak.unNotify();
        this.f29680B = !this.f29697S || this.f29680B;
        if (this.f29731as.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
            super.addView(this.f29731as.getView(), 0, new LayoutParams(i, i2));
        } else {
            super.addView(this.f29731as.getView(), i, i2);
        }
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5938b(@NonNull View view) {
        return mo5937b(view, -1, -1);
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5937b(@NonNull View view, int i, int i2) {
        RefreshContent eVar = this.f29732at;
        if (eVar != null) {
            super.removeView(eVar.mo5834a());
        }
        super.addView(view, 0, new LayoutParams(i, i2));
        RefreshInternal hVar = this.f29730ar;
        if (hVar == null || hVar.getSpinnerStyle() != SpinnerStyle.FixedBehind) {
            RefreshInternal hVar2 = this.f29731as;
            if (hVar2 != null && hVar2.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                super.bringChildToFront(view);
                RefreshInternal hVar3 = this.f29730ar;
                if (hVar3 != null && hVar3.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                    super.bringChildToFront(this.f29730ar.getView());
                }
            }
        } else {
            super.bringChildToFront(view);
            RefreshInternal hVar4 = this.f29731as;
            if (!(hVar4 == null || hVar4.getSpinnerStyle() == SpinnerStyle.FixedBehind)) {
                super.bringChildToFront(this.f29731as.getView());
            }
        }
        this.f29732at = new RefreshContentWrapper(view);
        if (this.f29734av != null) {
            int i3 = this.f29753p;
            View view2 = null;
            View findViewById = i3 > 0 ? findViewById(i3) : null;
            int i4 = this.f29754q;
            if (i4 > 0) {
                view2 = findViewById(i4);
            }
            this.f29732at.mo5826a(this.f29714ab);
            this.f29732at.mo5825a(this.f29693O);
            this.f29732at.mo5827a(this.f29735aw, findViewById, view2);
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    @Nullable
    public RefreshFooter getRefreshFooter() {
        RefreshInternal hVar = this.f29731as;
        if (hVar instanceof RefreshFooter) {
            return (RefreshFooter) hVar;
        }
        return null;
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    @Nullable
    public RefreshHeader getRefreshHeader() {
        RefreshInternal hVar = this.f29730ar;
        if (hVar instanceof RefreshHeader) {
            return (RefreshHeader) hVar;
        }
        return null;
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    @NonNull
    public RefreshState getState() {
        return this.f29737ay;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5928b(OnRefreshListener dVar) {
        this.f29700V = dVar;
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5930b(OnLoadMoreListener bVar) {
        this.f29701W = bVar;
        this.f29680B = this.f29680B || (!this.f29697S && bVar != null);
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5927b(OnRefreshLoadMoreListener eVar) {
        this.f29700V = eVar;
        this.f29701W = eVar;
        this.f29680B = this.f29680B || (!this.f29697S && eVar != null);
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5929b(OnMultiPurposeListener cVar) {
        this.f29713aa = cVar;
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5925d(@ColorInt int... iArr) {
        RefreshInternal hVar = this.f29730ar;
        if (hVar != null) {
            hVar.setPrimaryColors(iArr);
        }
        RefreshInternal hVar2 = this.f29731as;
        if (hVar2 != null) {
            hVar2.setPrimaryColors(iArr);
        }
        this.f29763z = iArr;
        return this;
    }

    /* renamed from: b */
    public SmartRefreshLayout mo5926c(@ColorRes int... iArr) {
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = SmartUtil.m5873a(getContext(), iArr[i]);
        }
        mo5925d(iArr2);
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5931b(ScrollBoundaryDecider kVar) {
        this.f29714ab = kVar;
        RefreshContent eVar = this.f29732at;
        if (eVar != null) {
            eVar.mo5826a(kVar);
        }
        return this;
    }

    @Deprecated
    /* renamed from: t */
    public SmartRefreshLayout mo5899w(boolean z) {
        if (this.f29737ay == RefreshState.Loading && z) {
            mo5907p();
        }
        this.f29696R = z;
        RefreshInternal hVar = this.f29731as;
        if ((hVar instanceof RefreshFooter) && !((RefreshFooter) hVar).mo5835a(z)) {
            PrintStream printStream = System.out;
            printStream.println("Footer:" + this.f29731as + " NoMoreData is not supported.(不支持NoMoreData，请使用ClassicsFooter或者自定义)");
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    /* renamed from: f */
    public RefreshLayout mo5923f() {
        this.f29696R = false;
        RefreshInternal hVar = this.f29731as;
        if ((hVar instanceof RefreshFooter) && !((RefreshFooter) hVar).mo5835a(false)) {
            PrintStream printStream = System.out;
            printStream.println("Footer:" + this.f29731as + " NoMoreData is not supported.(不支持NoMoreData，请使用ClassicsFooter或者自定义)");
        }
        return this;
    }

    /* renamed from: g */
    public SmartRefreshLayout mo5905q() {
        return mo5920h(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f29703aA))), (int) IjkMediaCodecInfo.f34387e));
    }

    /* renamed from: h */
    public SmartRefreshLayout mo5907p() {
        return mo5921g(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f29703aA))), (int) IjkMediaCodecInfo.f34387e));
    }

    /* renamed from: c */
    public SmartRefreshLayout mo5920h(int i) {
        return mo5940b(i, true);
    }

    /* renamed from: u */
    public SmartRefreshLayout mo5897y(boolean z) {
        long currentTimeMillis = System.currentTimeMillis() - this.f29703aA;
        int i = 0;
        if (z) {
            i = Math.min(Math.max(0, 300 - ((int) currentTimeMillis)), (int) IjkMediaCodecInfo.f34387e);
        }
        return mo5940b(i, z);
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5940b(int i, final boolean z) {
        if (this.f29737ay == RefreshState.Refreshing && z) {
            mo5923f();
        }
        postDelayed(new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.7
            @Override // java.lang.Runnable
            public void run() {
                if (SmartRefreshLayout.this.f29737ay == RefreshState.Refreshing && SmartRefreshLayout.this.f29730ar != null && SmartRefreshLayout.this.f29732at != null) {
                    SmartRefreshLayout.this.mo6022a(RefreshState.RefreshFinish);
                    int a = SmartRefreshLayout.this.f29730ar.mo5811a(SmartRefreshLayout.this, z);
                    if (SmartRefreshLayout.this.f29713aa != null && (SmartRefreshLayout.this.f29730ar instanceof RefreshHeader)) {
                        SmartRefreshLayout.this.f29713aa.mo5891a((RefreshHeader) SmartRefreshLayout.this.f29730ar, z);
                    }
                    if (a < Integer.MAX_VALUE) {
                        if (SmartRefreshLayout.this.f29751n || SmartRefreshLayout.this.f29716ad) {
                            if (SmartRefreshLayout.this.f29751n) {
                                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                                smartRefreshLayout.f29746i = smartRefreshLayout.f29748k;
                                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                                smartRefreshLayout2.f29741d = 0;
                                smartRefreshLayout2.f29751n = false;
                            }
                            long currentTimeMillis = System.currentTimeMillis();
                            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                            SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout3.f29747j, (SmartRefreshLayout.this.f29748k + SmartRefreshLayout.this.f29739b) - (SmartRefreshLayout.this.f29702a * 2), 0));
                            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                            SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout4.f29747j, SmartRefreshLayout.this.f29748k + SmartRefreshLayout.this.f29739b, 0));
                            if (SmartRefreshLayout.this.f29716ad) {
                                SmartRefreshLayout.this.f29715ac = 0;
                            }
                        }
                        if (SmartRefreshLayout.this.f29739b > 0) {
                            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
                            SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                            ValueAnimator a2 = smartRefreshLayout5.m6040a(0, a, smartRefreshLayout5.f29762y, SmartRefreshLayout.this.f29743f);
                            if (SmartRefreshLayout.this.f29692N) {
                                animatorUpdateListener = SmartRefreshLayout.this.f29732at.mo5833a(SmartRefreshLayout.this.f29739b);
                            }
                            if (a2 != null && animatorUpdateListener != null) {
                                a2.addUpdateListener(animatorUpdateListener);
                            }
                        } else if (SmartRefreshLayout.this.f29739b < 0) {
                            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                            smartRefreshLayout6.m6040a(0, a, smartRefreshLayout6.f29762y, SmartRefreshLayout.this.f29743f);
                        } else {
                            SmartRefreshLayout.this.f29735aw.mo5967a(0, false);
                            SmartRefreshLayout.this.m6011c();
                        }
                    }
                }
            }
        }, i <= 0 ? 1L : i);
        return this;
    }

    /* renamed from: d */
    public SmartRefreshLayout mo5921g(int i) {
        return mo5939b(i, true, false);
    }

    /* renamed from: v */
    public SmartRefreshLayout mo5898x(boolean z) {
        return mo5939b(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f29703aA))), (int) IjkMediaCodecInfo.f34387e) : 0, z, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$8 */
    /* loaded from: classes2.dex */
    public class RunnableC56108 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f29778a;

        /* renamed from: b */
        final /* synthetic */ boolean f29779b;

        RunnableC56108(boolean z, boolean z2) {
            this.f29778a = z;
            this.f29779b = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z = true;
            if (SmartRefreshLayout.this.f29737ay == RefreshState.Loading && SmartRefreshLayout.this.f29731as != null && SmartRefreshLayout.this.f29732at != null) {
                SmartRefreshLayout.this.mo6022a(RefreshState.LoadFinish);
                int a = SmartRefreshLayout.this.f29731as.mo5811a(SmartRefreshLayout.this, this.f29778a);
                if (SmartRefreshLayout.this.f29713aa != null && (SmartRefreshLayout.this.f29731as instanceof RefreshFooter)) {
                    SmartRefreshLayout.this.f29713aa.mo5894a((RefreshFooter) SmartRefreshLayout.this.f29731as, this.f29778a);
                }
                if (a < Integer.MAX_VALUE) {
                    if (!this.f29779b || !SmartRefreshLayout.this.f29685G || SmartRefreshLayout.this.f29739b >= 0 || !SmartRefreshLayout.this.f29732at.mo5821d()) {
                        z = false;
                    }
                    final int max = SmartRefreshLayout.this.f29739b - (z ? Math.max(SmartRefreshLayout.this.f29739b, -SmartRefreshLayout.this.f29722aj) : 0);
                    if (SmartRefreshLayout.this.f29751n || SmartRefreshLayout.this.f29716ad) {
                        if (SmartRefreshLayout.this.f29751n) {
                            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                            smartRefreshLayout.f29746i = smartRefreshLayout.f29748k;
                            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                            smartRefreshLayout2.f29751n = false;
                            smartRefreshLayout2.f29741d = smartRefreshLayout2.f29739b - max;
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                        float f = max;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout3.f29747j, SmartRefreshLayout.this.f29748k + f + (SmartRefreshLayout.this.f29702a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout4.f29747j, SmartRefreshLayout.this.f29748k + f, 0));
                        if (SmartRefreshLayout.this.f29716ad) {
                            SmartRefreshLayout.this.f29715ac = 0;
                        }
                    }
                    SmartRefreshLayout.this.postDelayed(new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ValueAnimator valueAnimator;
                            ValueAnimator.AnimatorUpdateListener a2 = (!SmartRefreshLayout.this.f29691M || max >= 0) ? null : SmartRefreshLayout.this.f29732at.mo5833a(SmartRefreshLayout.this.f29739b);
                            if (a2 != null) {
                                a2.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                            }
                            AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.8.1.1
                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationEnd(Animator animator) {
                                    SmartRefreshLayout.this.f29708aF = false;
                                    if (RunnableC56108.this.f29779b) {
                                        SmartRefreshLayout.this.mo5899w(true);
                                    }
                                    if (SmartRefreshLayout.this.f29737ay == RefreshState.LoadFinish) {
                                        SmartRefreshLayout.this.mo6022a(RefreshState.None);
                                    }
                                }
                            };
                            if (SmartRefreshLayout.this.f29739b > 0) {
                                valueAnimator = SmartRefreshLayout.this.f29735aw.mo5968a(0);
                            } else {
                                if (a2 != null || SmartRefreshLayout.this.f29739b == 0) {
                                    if (SmartRefreshLayout.this.f29712aM != null) {
                                        SmartRefreshLayout.this.f29712aM.cancel();
                                        SmartRefreshLayout.this.f29712aM = null;
                                    }
                                    SmartRefreshLayout.this.f29735aw.mo5967a(0, false);
                                    SmartRefreshLayout.this.m6011c();
                                } else if (!RunnableC56108.this.f29779b || !SmartRefreshLayout.this.f29685G) {
                                    valueAnimator = SmartRefreshLayout.this.f29735aw.mo5968a(0);
                                } else if (SmartRefreshLayout.this.f29739b >= (-SmartRefreshLayout.this.f29722aj)) {
                                    SmartRefreshLayout.this.mo6022a(RefreshState.None);
                                } else {
                                    valueAnimator = SmartRefreshLayout.this.f29735aw.mo5968a(-SmartRefreshLayout.this.f29722aj);
                                }
                                valueAnimator = null;
                            }
                            if (valueAnimator != null) {
                                valueAnimator.addListener(animatorListenerAdapter);
                            } else {
                                animatorListenerAdapter.onAnimationEnd(null);
                            }
                        }
                    }, SmartRefreshLayout.this.f29739b < 0 ? a : 0L);
                }
            } else if (this.f29779b) {
                SmartRefreshLayout.this.mo5899w(true);
            }
        }
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5939b(int i, boolean z, boolean z2) {
        postDelayed(new RunnableC56108(z, z2), i <= 0 ? 1L : i);
        return this;
    }

    /* renamed from: i */
    public SmartRefreshLayout mo5909o() {
        return mo5939b(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f29703aA))), (int) IjkMediaCodecInfo.f34387e), true, true);
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    /* renamed from: j */
    public RefreshLayout mo5918j() {
        if (this.f29737ay == RefreshState.Refreshing) {
            mo5905q();
        } else if (this.f29737ay == RefreshState.Loading) {
            mo5907p();
        } else if (this.f29739b != 0) {
            m6040a(0, 0, this.f29762y, this.f29743f);
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    /* renamed from: k */
    public boolean mo5917k() {
        int i = this.f29734av == null ? 400 : 0;
        int i2 = this.f29743f;
        int i3 = this.f29720ah;
        float f = ((this.f29726an / 2.0f) + 0.5f) * i3 * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return mo5942a(i, i2, f / i3, false);
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    @Deprecated
    /* renamed from: e */
    public boolean mo5924e(int i) {
        int i2 = this.f29743f;
        int i3 = this.f29720ah;
        float f = ((this.f29726an / 2.0f) + 0.5f) * i3 * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return mo5942a(i, i2, f / i3, false);
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    /* renamed from: l */
    public boolean mo5916l() {
        int i = this.f29734av == null ? 400 : 0;
        int i2 = this.f29743f;
        int i3 = this.f29720ah;
        float f = ((this.f29726an / 2.0f) + 0.5f) * i3 * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return mo5942a(i, i2, f / i3, true);
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    /* renamed from: a */
    public boolean mo5942a(int i, final int i2, final float f, final boolean z) {
        if (this.f29737ay != RefreshState.None || !m6020a(this.f29679A)) {
            return false;
        }
        Runnable runnable = new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.9
            @Override // java.lang.Runnable
            public void run() {
                if (SmartRefreshLayout.this.f29712aM != null) {
                    SmartRefreshLayout.this.f29712aM.cancel();
                }
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f29712aM = ValueAnimator.ofInt(smartRefreshLayout.f29739b, (int) (SmartRefreshLayout.this.f29720ah * f));
                SmartRefreshLayout.this.f29712aM.setDuration(i2);
                SmartRefreshLayout.this.f29712aM.setInterpolator(new DecelerateInterpolator());
                SmartRefreshLayout.this.f29712aM.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.9.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        SmartRefreshLayout.this.f29735aw.mo5967a(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                    }
                });
                SmartRefreshLayout.this.f29712aM.addListener(new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.9.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        SmartRefreshLayout.this.f29747j = smartRefreshLayout2.getMeasuredWidth() / 2;
                        SmartRefreshLayout.this.f29735aw.mo5963a(RefreshState.PullDownToRefresh);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        SmartRefreshLayout.this.f29712aM = null;
                        if (z) {
                            if (SmartRefreshLayout.this.f29737ay == RefreshState.ReleaseToRefresh) {
                                SmartRefreshLayout.this.f29735aw.mo5963a(RefreshState.PullDownToRefresh);
                            }
                        } else if (SmartRefreshLayout.this.f29737ay != RefreshState.ReleaseToRefresh) {
                            SmartRefreshLayout.this.f29735aw.mo5963a(RefreshState.ReleaseToRefresh);
                        }
                        SmartRefreshLayout.this.m6006d();
                    }
                });
                SmartRefreshLayout.this.f29712aM.start();
            }
        };
        if (i > 0) {
            postDelayed(runnable, i);
            return true;
        }
        runnable.run();
        return true;
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    /* renamed from: m */
    public boolean mo5914m() {
        int i = this.f29743f;
        int i2 = this.f29722aj;
        float f = i2 * ((this.f29727ao / 2.0f) + 0.5f) * 1.0f;
        if (i2 == 0) {
            i2 = 1;
        }
        return mo5941b(0, i, f / i2, false);
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    @Deprecated
    /* renamed from: f */
    public boolean mo5922f(int i) {
        int i2 = this.f29743f;
        int i3 = this.f29722aj;
        float f = i3 * ((this.f29727ao / 2.0f) + 0.5f) * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return mo5941b(i, i2, f / i3, false);
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    /* renamed from: n */
    public boolean mo5912n() {
        int i = this.f29743f;
        int i2 = this.f29722aj;
        float f = i2 * ((this.f29727ao / 2.0f) + 0.5f) * 1.0f;
        if (i2 == 0) {
            i2 = 1;
        }
        return mo5941b(0, i, f / i2, true);
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshLayout
    /* renamed from: b */
    public boolean mo5941b(int i, final int i2, final float f, final boolean z) {
        if (this.f29737ay != RefreshState.None || !m6020a(this.f29680B) || this.f29696R) {
            return false;
        }
        Runnable runnable = new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.10
            @Override // java.lang.Runnable
            public void run() {
                if (SmartRefreshLayout.this.f29712aM != null) {
                    SmartRefreshLayout.this.f29712aM.cancel();
                }
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f29712aM = ValueAnimator.ofInt(smartRefreshLayout.f29739b, -((int) (SmartRefreshLayout.this.f29722aj * f)));
                SmartRefreshLayout.this.f29712aM.setDuration(i2);
                SmartRefreshLayout.this.f29712aM.setInterpolator(new DecelerateInterpolator());
                SmartRefreshLayout.this.f29712aM.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.10.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        SmartRefreshLayout.this.f29735aw.mo5967a(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                    }
                });
                SmartRefreshLayout.this.f29712aM.addListener(new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.10.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        SmartRefreshLayout.this.f29747j = smartRefreshLayout2.getMeasuredWidth() / 2;
                        SmartRefreshLayout.this.f29735aw.mo5963a(RefreshState.PullUpToLoad);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        SmartRefreshLayout.this.f29712aM = null;
                        if (z) {
                            if (SmartRefreshLayout.this.f29737ay == RefreshState.ReleaseToLoad) {
                                SmartRefreshLayout.this.f29735aw.mo5963a(RefreshState.PullUpToLoad);
                            }
                        } else if (SmartRefreshLayout.this.f29737ay != RefreshState.ReleaseToLoad) {
                            SmartRefreshLayout.this.f29735aw.mo5963a(RefreshState.ReleaseToLoad);
                        }
                        if (SmartRefreshLayout.this.f29689K) {
                            SmartRefreshLayout.this.f29689K = false;
                            SmartRefreshLayout.this.m6006d();
                            SmartRefreshLayout.this.f29689K = true;
                            return;
                        }
                        SmartRefreshLayout.this.m6006d();
                    }
                });
                SmartRefreshLayout.this.f29712aM.start();
            }
        };
        if (i > 0) {
            postDelayed(runnable, i);
            return true;
        }
        runnable.run();
        return true;
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull DefaultRefreshHeaderCreator bVar) {
        f29677aH = bVar;
    }

    public static void setDefaultRefreshFooterCreator(@NonNull DefaultRefreshFooterCreator aVar) {
        f29676aG = aVar;
    }

    public static void setDefaultRefreshInitializer(@NonNull DefaultRefreshInitializer cVar) {
        f29678aI = cVar;
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$c */
    /* loaded from: classes2.dex */
    public class C5618c implements RefreshKernel {
        public C5618c() {
        }

        @Override // com.scwang.smartrefresh.layout.p288a.RefreshKernel
        @NonNull
        /* renamed from: a */
        public RefreshLayout mo5969a() {
            return SmartRefreshLayout.this;
        }

        @Override // com.scwang.smartrefresh.layout.p288a.RefreshKernel
        @NonNull
        /* renamed from: b */
        public RefreshContent mo5961b() {
            return SmartRefreshLayout.this.f29732at;
        }

        @Override // com.scwang.smartrefresh.layout.p288a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo5963a(@NonNull RefreshState refreshState) {
            switch (refreshState) {
                case None:
                    SmartRefreshLayout.this.m6011c();
                    return null;
                case PullDownToRefresh:
                    if (!SmartRefreshLayout.this.f29737ay.isOpening) {
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        if (smartRefreshLayout.m6020a(smartRefreshLayout.f29679A)) {
                            SmartRefreshLayout.this.mo6022a(RefreshState.PullDownToRefresh);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullDownToRefresh);
                    return null;
                case PullUpToLoad:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout2.m6020a(smartRefreshLayout2.f29680B) || SmartRefreshLayout.this.f29737ay.isOpening || SmartRefreshLayout.this.f29737ay.isFinishing || (SmartRefreshLayout.this.f29696R && SmartRefreshLayout.this.f29685G)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullUpToLoad);
                        return null;
                    }
                    SmartRefreshLayout.this.mo6022a(RefreshState.PullUpToLoad);
                    return null;
                case PullDownCanceled:
                    if (!SmartRefreshLayout.this.f29737ay.isOpening) {
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                        if (smartRefreshLayout3.m6020a(smartRefreshLayout3.f29679A)) {
                            SmartRefreshLayout.this.mo6022a(RefreshState.PullDownCanceled);
                            SmartRefreshLayout.this.m6011c();
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullDownCanceled);
                    return null;
                case PullUpCanceled:
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout4.m6020a(smartRefreshLayout4.f29680B) || SmartRefreshLayout.this.f29737ay.isOpening || (SmartRefreshLayout.this.f29696R && SmartRefreshLayout.this.f29685G)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullUpCanceled);
                        return null;
                    }
                    SmartRefreshLayout.this.mo6022a(RefreshState.PullUpCanceled);
                    SmartRefreshLayout.this.m6011c();
                    return null;
                case ReleaseToRefresh:
                    if (!SmartRefreshLayout.this.f29737ay.isOpening) {
                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                        if (smartRefreshLayout5.m6020a(smartRefreshLayout5.f29679A)) {
                            SmartRefreshLayout.this.mo6022a(RefreshState.ReleaseToRefresh);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToRefresh);
                    return null;
                case ReleaseToLoad:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout6.m6020a(smartRefreshLayout6.f29680B) || SmartRefreshLayout.this.f29737ay.isOpening || SmartRefreshLayout.this.f29737ay.isFinishing || (SmartRefreshLayout.this.f29696R && SmartRefreshLayout.this.f29685G)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToLoad);
                        return null;
                    }
                    SmartRefreshLayout.this.mo6022a(RefreshState.ReleaseToLoad);
                    return null;
                case ReleaseToTwoLevel:
                    if (!SmartRefreshLayout.this.f29737ay.isOpening) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (smartRefreshLayout7.m6020a(smartRefreshLayout7.f29679A)) {
                            SmartRefreshLayout.this.mo6022a(RefreshState.ReleaseToTwoLevel);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToTwoLevel);
                    return null;
                case RefreshReleased:
                    if (!SmartRefreshLayout.this.f29737ay.isOpening) {
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        if (smartRefreshLayout8.m6020a(smartRefreshLayout8.f29679A)) {
                            SmartRefreshLayout.this.mo6022a(RefreshState.RefreshReleased);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
                    return null;
                case LoadReleased:
                    if (!SmartRefreshLayout.this.f29737ay.isOpening) {
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        if (smartRefreshLayout9.m6020a(smartRefreshLayout9.f29680B)) {
                            SmartRefreshLayout.this.mo6022a(RefreshState.LoadReleased);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.LoadReleased);
                    return null;
                case Refreshing:
                    SmartRefreshLayout.this.m6017b();
                    return null;
                case Loading:
                    SmartRefreshLayout.this.m6043a();
                    return null;
                case RefreshFinish:
                    if (SmartRefreshLayout.this.f29737ay != RefreshState.Refreshing) {
                        return null;
                    }
                    SmartRefreshLayout.this.mo6022a(RefreshState.RefreshFinish);
                    return null;
                case LoadFinish:
                    if (SmartRefreshLayout.this.f29737ay != RefreshState.Loading) {
                        return null;
                    }
                    SmartRefreshLayout.this.mo6022a(RefreshState.LoadFinish);
                    return null;
                case TwoLevelReleased:
                    SmartRefreshLayout.this.mo6022a(RefreshState.TwoLevelReleased);
                    return null;
                case TwoLevelFinish:
                    SmartRefreshLayout.this.mo6022a(RefreshState.TwoLevelFinish);
                    return null;
                case TwoLevel:
                    SmartRefreshLayout.this.mo6022a(RefreshState.TwoLevel);
                    return null;
                default:
                    return null;
            }
        }

        @Override // com.scwang.smartrefresh.layout.p288a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo5962a(boolean z) {
            if (z) {
                AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.c.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        SmartRefreshLayout.this.f29735aw.mo5963a(RefreshState.TwoLevel);
                    }
                };
                ValueAnimator a = mo5968a(SmartRefreshLayout.this.getMeasuredHeight());
                if (a == null || a != SmartRefreshLayout.this.f29712aM) {
                    animatorListenerAdapter.onAnimationEnd(null);
                } else {
                    a.setDuration(SmartRefreshLayout.this.f29742e);
                    a.addListener(animatorListenerAdapter);
                }
            } else if (mo5968a(0) == null) {
                SmartRefreshLayout.this.mo6022a(RefreshState.None);
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p288a.RefreshKernel
        /* renamed from: c */
        public RefreshKernel mo5958c() {
            if (SmartRefreshLayout.this.f29737ay == RefreshState.TwoLevel) {
                SmartRefreshLayout.this.f29735aw.mo5963a(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.f29739b == 0) {
                    mo5967a(0, false);
                    SmartRefreshLayout.this.mo6022a(RefreshState.None);
                } else {
                    mo5968a(0).setDuration(SmartRefreshLayout.this.f29742e);
                }
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p288a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo5967a(int i, boolean z) {
            if (SmartRefreshLayout.this.f29739b == i && ((SmartRefreshLayout.this.f29730ar == null || !SmartRefreshLayout.this.f29730ar.mo5818a()) && (SmartRefreshLayout.this.f29731as == null || !SmartRefreshLayout.this.f29731as.mo5818a()))) {
                return this;
            }
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            int i2 = smartRefreshLayout.f29739b;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            smartRefreshLayout2.f29739b = i;
            if (z && (smartRefreshLayout2.f29738az.isDragging || SmartRefreshLayout.this.f29738az.isOpening)) {
                if (SmartRefreshLayout.this.f29739b > SmartRefreshLayout.this.f29720ah * SmartRefreshLayout.this.f29728ap) {
                    if (SmartRefreshLayout.this.f29737ay != RefreshState.ReleaseToTwoLevel) {
                        SmartRefreshLayout.this.f29735aw.mo5963a(RefreshState.ReleaseToRefresh);
                    }
                } else if ((-SmartRefreshLayout.this.f29739b) > SmartRefreshLayout.this.f29722aj * SmartRefreshLayout.this.f29729aq && !SmartRefreshLayout.this.f29696R) {
                    SmartRefreshLayout.this.f29735aw.mo5963a(RefreshState.ReleaseToLoad);
                } else if (SmartRefreshLayout.this.f29739b < 0 && !SmartRefreshLayout.this.f29696R) {
                    SmartRefreshLayout.this.f29735aw.mo5963a(RefreshState.PullUpToLoad);
                } else if (SmartRefreshLayout.this.f29739b > 0) {
                    SmartRefreshLayout.this.f29735aw.mo5963a(RefreshState.PullDownToRefresh);
                }
            }
            int i3 = 1;
            if (SmartRefreshLayout.this.f29732at != null) {
                Integer num = null;
                if (i >= 0 && SmartRefreshLayout.this.f29730ar != null) {
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.m6019a(smartRefreshLayout3.f29683E, SmartRefreshLayout.this.f29730ar)) {
                        num = Integer.valueOf(i);
                    } else if (i2 < 0) {
                        num = 0;
                    }
                }
                if (i <= 0 && SmartRefreshLayout.this.f29731as != null) {
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (smartRefreshLayout4.m6019a(smartRefreshLayout4.f29684F, SmartRefreshLayout.this.f29731as)) {
                        num = Integer.valueOf(i);
                    } else if (i2 > 0) {
                        num = 0;
                    }
                }
                if (num != null) {
                    SmartRefreshLayout.this.f29732at.mo5832a(num.intValue(), SmartRefreshLayout.this.f29755r, SmartRefreshLayout.this.f29756s);
                    boolean z2 = (SmartRefreshLayout.this.f29681C && SmartRefreshLayout.this.f29730ar != null && SmartRefreshLayout.this.f29730ar.getSpinnerStyle() == SpinnerStyle.FixedBehind) || SmartRefreshLayout.this.f29704aB != 0;
                    boolean z3 = (SmartRefreshLayout.this.f29682D && SmartRefreshLayout.this.f29731as != null && SmartRefreshLayout.this.f29731as.getSpinnerStyle() == SpinnerStyle.FixedBehind) || SmartRefreshLayout.this.f29705aC != 0;
                    if ((z2 && (num.intValue() >= 0 || i2 > 0)) || (z3 && (num.intValue() <= 0 || i2 < 0))) {
                        smartRefreshLayout.invalidate();
                    }
                }
            }
            if ((i >= 0 || i2 > 0) && SmartRefreshLayout.this.f29730ar != null) {
                int max = Math.max(i, 0);
                int i4 = SmartRefreshLayout.this.f29720ah;
                int i5 = (int) (SmartRefreshLayout.this.f29720ah * SmartRefreshLayout.this.f29726an);
                float f = (max * 1.0f) / (SmartRefreshLayout.this.f29720ah == 0 ? 1 : SmartRefreshLayout.this.f29720ah);
                SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                if (smartRefreshLayout5.m6020a(smartRefreshLayout5.f29679A) || (SmartRefreshLayout.this.f29737ay == RefreshState.RefreshFinish && !z)) {
                    if (i2 != SmartRefreshLayout.this.f29739b) {
                        if (SmartRefreshLayout.this.f29730ar.getSpinnerStyle() == SpinnerStyle.Translate) {
                            SmartRefreshLayout.this.f29730ar.getView().setTranslationY(SmartRefreshLayout.this.f29739b);
                            if (!(SmartRefreshLayout.this.f29704aB == 0 || SmartRefreshLayout.this.f29733au == null)) {
                                SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                                if (!smartRefreshLayout6.m6019a(smartRefreshLayout6.f29683E, SmartRefreshLayout.this.f29730ar)) {
                                    smartRefreshLayout.invalidate();
                                }
                            }
                        } else if (SmartRefreshLayout.this.f29730ar.getSpinnerStyle() == SpinnerStyle.Scale) {
                            SmartRefreshLayout.this.f29730ar.getView().requestLayout();
                        }
                        SmartRefreshLayout.this.f29730ar.mo5815a(z, f, max, i4, i5);
                    }
                    if (z && SmartRefreshLayout.this.f29730ar.mo5818a()) {
                        int i6 = (int) SmartRefreshLayout.this.f29747j;
                        int width = smartRefreshLayout.getWidth();
                        SmartRefreshLayout.this.f29730ar.mo5817a(SmartRefreshLayout.this.f29747j / (width == 0 ? 1 : width), i6, width);
                    }
                }
                if (!(i2 == SmartRefreshLayout.this.f29739b || SmartRefreshLayout.this.f29713aa == null || !(SmartRefreshLayout.this.f29730ar instanceof RefreshHeader))) {
                    SmartRefreshLayout.this.f29713aa.mo5890a((RefreshHeader) SmartRefreshLayout.this.f29730ar, z, f, max, i4, i5);
                }
            }
            if ((i <= 0 || i2 < 0) && SmartRefreshLayout.this.f29731as != null) {
                int i7 = -Math.min(i, 0);
                int i8 = SmartRefreshLayout.this.f29722aj;
                int i9 = (int) (SmartRefreshLayout.this.f29722aj * SmartRefreshLayout.this.f29727ao);
                float f2 = (i7 * 1.0f) / (SmartRefreshLayout.this.f29722aj == 0 ? 1 : SmartRefreshLayout.this.f29722aj);
                SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                if (smartRefreshLayout7.m6020a(smartRefreshLayout7.f29680B) || (SmartRefreshLayout.this.f29737ay == RefreshState.LoadFinish && !z)) {
                    if (i2 != SmartRefreshLayout.this.f29739b) {
                        if (SmartRefreshLayout.this.f29731as.getSpinnerStyle() == SpinnerStyle.Translate) {
                            SmartRefreshLayout.this.f29731as.getView().setTranslationY(SmartRefreshLayout.this.f29739b);
                            if (!(SmartRefreshLayout.this.f29705aC == 0 || SmartRefreshLayout.this.f29733au == null)) {
                                SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                                if (!smartRefreshLayout8.m6019a(smartRefreshLayout8.f29684F, SmartRefreshLayout.this.f29731as)) {
                                    smartRefreshLayout.invalidate();
                                }
                            }
                        } else if (SmartRefreshLayout.this.f29731as.getSpinnerStyle() == SpinnerStyle.Scale) {
                            SmartRefreshLayout.this.f29731as.getView().requestLayout();
                        }
                        SmartRefreshLayout.this.f29731as.mo5815a(z, f2, i7, i8, i9);
                    }
                    if (z && SmartRefreshLayout.this.f29731as.mo5818a()) {
                        int i10 = (int) SmartRefreshLayout.this.f29747j;
                        int width2 = smartRefreshLayout.getWidth();
                        float f3 = SmartRefreshLayout.this.f29747j;
                        if (width2 != 0) {
                            i3 = width2;
                        }
                        SmartRefreshLayout.this.f29731as.mo5817a(f3 / i3, i10, width2);
                    }
                }
                if (!(i2 == SmartRefreshLayout.this.f29739b || SmartRefreshLayout.this.f29713aa == null || !(SmartRefreshLayout.this.f29731as instanceof RefreshFooter))) {
                    SmartRefreshLayout.this.f29713aa.mo5893a((RefreshFooter) SmartRefreshLayout.this.f29731as, z, f2, i7, i8, i9);
                }
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p288a.RefreshKernel
        /* renamed from: a */
        public ValueAnimator mo5968a(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.m6040a(i, 0, smartRefreshLayout.f29762y, SmartRefreshLayout.this.f29743f);
        }

        @Override // com.scwang.smartrefresh.layout.p288a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo5965a(@NonNull RefreshInternal hVar, int i) {
            if (SmartRefreshLayout.this.f29733au == null && i != 0) {
                SmartRefreshLayout.this.f29733au = new Paint();
            }
            if (hVar.equals(SmartRefreshLayout.this.f29730ar)) {
                SmartRefreshLayout.this.f29704aB = i;
            } else if (hVar.equals(SmartRefreshLayout.this.f29731as)) {
                SmartRefreshLayout.this.f29705aC = i;
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p288a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo5964a(@NonNull RefreshInternal hVar, boolean z) {
            if (hVar.equals(SmartRefreshLayout.this.f29730ar)) {
                SmartRefreshLayout.this.f29706aD = z;
            } else if (hVar.equals(SmartRefreshLayout.this.f29731as)) {
                SmartRefreshLayout.this.f29707aE = z;
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p288a.RefreshKernel
        /* renamed from: b */
        public RefreshKernel mo5959b(@NonNull RefreshInternal hVar, boolean z) {
            if (hVar.equals(SmartRefreshLayout.this.f29730ar)) {
                if (!SmartRefreshLayout.this.f29698T) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f29698T = true;
                    smartRefreshLayout.f29683E = z;
                }
            } else if (hVar.equals(SmartRefreshLayout.this.f29731as) && !SmartRefreshLayout.this.f29699U) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                smartRefreshLayout2.f29699U = true;
                smartRefreshLayout2.f29684F = z;
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p288a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo5966a(@NonNull RefreshInternal hVar) {
            if (hVar.equals(SmartRefreshLayout.this.f29730ar)) {
                if (SmartRefreshLayout.this.f29721ai.notified) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f29721ai = smartRefreshLayout.f29721ai.unNotify();
                }
            } else if (hVar.equals(SmartRefreshLayout.this.f29731as) && SmartRefreshLayout.this.f29723ak.notified) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                smartRefreshLayout2.f29723ak = smartRefreshLayout2.f29723ak.unNotify();
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p288a.RefreshKernel
        /* renamed from: b */
        public RefreshKernel mo5960b(int i) {
            SmartRefreshLayout.this.f29742e = i;
            return this;
        }
    }

    @Override // android.view.View
    public boolean post(@NonNull Runnable runnable) {
        Handler handler = this.f29734av;
        if (handler != null) {
            return handler.post(new DelayedRunnable(runnable, 0L));
        }
        List<DelayedRunnable> list = this.f29736ax;
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f29736ax = list;
        this.f29736ax.add(new DelayedRunnable(runnable, 0L));
        return false;
    }

    @Override // android.view.View
    public boolean postDelayed(@NonNull Runnable runnable, long j) {
        if (j == 0) {
            new DelayedRunnable(runnable, 0L).run();
            return true;
        }
        Handler handler = this.f29734av;
        if (handler != null) {
            return handler.postDelayed(new DelayedRunnable(runnable, 0L), j);
        }
        List<DelayedRunnable> list = this.f29736ax;
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f29736ax = list;
        this.f29736ax.add(new DelayedRunnable(runnable, j));
        return false;
    }
}
