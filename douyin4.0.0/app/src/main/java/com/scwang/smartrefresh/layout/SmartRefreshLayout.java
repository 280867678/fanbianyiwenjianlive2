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
import com.scwang.smartrefresh.layout.constant.DimensionStatus;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
import com.scwang.smartrefresh.layout.header.BezierRadarHeader;
import com.scwang.smartrefresh.layout.impl.RefreshContentWrapper;
import com.scwang.smartrefresh.layout.p317a.DefaultRefreshFooterCreator;
import com.scwang.smartrefresh.layout.p317a.DefaultRefreshHeaderCreator;
import com.scwang.smartrefresh.layout.p317a.DefaultRefreshInitializer;
import com.scwang.smartrefresh.layout.p317a.RefreshContent;
import com.scwang.smartrefresh.layout.p317a.RefreshFooter;
import com.scwang.smartrefresh.layout.p317a.RefreshHeader;
import com.scwang.smartrefresh.layout.p317a.RefreshInternal;
import com.scwang.smartrefresh.layout.p317a.RefreshKernel;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p317a.ScrollBoundaryDecider;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnMultiPurposeListener;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.scwang.smartrefresh.layout.p318b.OnRefreshLoadMoreListener;
import com.scwang.smartrefresh.layout.p319c.C6692b;
import com.scwang.smartrefresh.layout.p319c.DelayedRunnable;
import com.scwang.smartrefresh.layout.p319c.SmartUtil;
import com.scwang.smartrefresh.layout.p319c.ViscousFluidInterpolator;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes2.dex */
public class SmartRefreshLayout extends ViewGroup implements NestedScrollingParent, RefreshLayout {

    /* renamed from: aG */
    protected static DefaultRefreshFooterCreator f33309aG;

    /* renamed from: aH */
    protected static DefaultRefreshHeaderCreator f33310aH;

    /* renamed from: aI */
    protected static DefaultRefreshInitializer f33311aI;

    /* renamed from: A */
    protected boolean f33312A;

    /* renamed from: B */
    protected boolean f33313B;

    /* renamed from: C */
    protected boolean f33314C;

    /* renamed from: D */
    protected boolean f33315D;

    /* renamed from: E */
    protected boolean f33316E;

    /* renamed from: F */
    protected boolean f33317F;

    /* renamed from: G */
    protected boolean f33318G;

    /* renamed from: H */
    protected boolean f33319H;

    /* renamed from: I */
    protected boolean f33320I;

    /* renamed from: J */
    protected boolean f33321J;

    /* renamed from: K */
    protected boolean f33322K;

    /* renamed from: L */
    protected boolean f33323L;

    /* renamed from: M */
    protected boolean f33324M;

    /* renamed from: N */
    protected boolean f33325N;

    /* renamed from: O */
    protected boolean f33326O;

    /* renamed from: P */
    protected boolean f33327P;

    /* renamed from: Q */
    protected boolean f33328Q;

    /* renamed from: R */
    protected boolean f33329R;

    /* renamed from: S */
    protected boolean f33330S;

    /* renamed from: T */
    protected boolean f33331T;

    /* renamed from: U */
    protected boolean f33332U;

    /* renamed from: V */
    protected OnRefreshListener f33333V;

    /* renamed from: W */
    protected AbstractC6691b f33334W;

    /* renamed from: a */
    protected int f33335a;

    /* renamed from: aA */
    protected long f33336aA;

    /* renamed from: aB */
    protected int f33337aB;

    /* renamed from: aC */
    protected int f33338aC;

    /* renamed from: aD */
    protected boolean f33339aD;

    /* renamed from: aE */
    protected boolean f33340aE;

    /* renamed from: aF */
    protected boolean f33341aF;

    /* renamed from: aJ */
    protected boolean f33342aJ;

    /* renamed from: aK */
    protected MotionEvent f33343aK;

    /* renamed from: aL */
    protected Runnable f33344aL;

    /* renamed from: aM */
    protected ValueAnimator f33345aM;

    /* renamed from: aa */
    protected OnMultiPurposeListener f33346aa;

    /* renamed from: ab */
    protected ScrollBoundaryDecider f33347ab;

    /* renamed from: ac */
    protected int f33348ac;

    /* renamed from: ad */
    protected boolean f33349ad;

    /* renamed from: ae */
    protected int[] f33350ae;

    /* renamed from: af */
    protected NestedScrollingChildHelper f33351af;

    /* renamed from: ag */
    protected NestedScrollingParentHelper f33352ag;

    /* renamed from: ah */
    protected int f33353ah;

    /* renamed from: ai */
    protected DimensionStatus f33354ai;

    /* renamed from: aj */
    protected int f33355aj;

    /* renamed from: ak */
    protected DimensionStatus f33356ak;

    /* renamed from: al */
    protected int f33357al;

    /* renamed from: am */
    protected int f33358am;

    /* renamed from: an */
    protected float f33359an;

    /* renamed from: ao */
    protected float f33360ao;

    /* renamed from: ap */
    protected float f33361ap;

    /* renamed from: aq */
    protected float f33362aq;

    /* renamed from: ar */
    protected RefreshInternal f33363ar;

    /* renamed from: as */
    protected RefreshInternal f33364as;

    /* renamed from: at */
    protected RefreshContent f33365at;

    /* renamed from: au */
    protected Paint f33366au;

    /* renamed from: av */
    protected Handler f33367av;

    /* renamed from: aw */
    protected RefreshKernel f33368aw;

    /* renamed from: ax */
    protected List<DelayedRunnable> f33369ax;

    /* renamed from: ay */
    protected RefreshState f33370ay;

    /* renamed from: az */
    protected RefreshState f33371az;

    /* renamed from: b */
    protected int f33372b;

    /* renamed from: c */
    protected int f33373c;

    /* renamed from: d */
    protected int f33374d;

    /* renamed from: e */
    protected int f33375e;

    /* renamed from: f */
    protected int f33376f;

    /* renamed from: g */
    protected int f33377g;

    /* renamed from: h */
    protected float f33378h;

    /* renamed from: i */
    protected float f33379i;

    /* renamed from: j */
    protected float f33380j;

    /* renamed from: k */
    protected float f33381k;

    /* renamed from: l */
    protected float f33382l;

    /* renamed from: m */
    protected char f33383m;

    /* renamed from: n */
    protected boolean f33384n;

    /* renamed from: o */
    protected boolean f33385o;

    /* renamed from: p */
    protected int f33386p;

    /* renamed from: q */
    protected int f33387q;

    /* renamed from: r */
    protected int f33388r;

    /* renamed from: s */
    protected int f33389s;

    /* renamed from: t */
    protected int f33390t;

    /* renamed from: u */
    protected int f33391u;

    /* renamed from: v */
    protected int f33392v;

    /* renamed from: w */
    protected Scroller f33393w;

    /* renamed from: x */
    protected VelocityTracker f33394x;

    /* renamed from: y */
    protected Interpolator f33395y;

    /* renamed from: z */
    protected int[] f33396z;

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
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
        this.f33375e = ItemTouchHelper.AbstractC1034a.f7994b;
        this.f33376f = ItemTouchHelper.AbstractC1034a.f7994b;
        this.f33382l = 0.5f;
        this.f33383m = 'n';
        this.f33386p = -1;
        this.f33387q = -1;
        this.f33388r = -1;
        this.f33389s = -1;
        this.f33312A = true;
        this.f33313B = false;
        this.f33314C = true;
        this.f33315D = true;
        this.f33316E = true;
        this.f33317F = true;
        this.f33318G = false;
        this.f33319H = true;
        this.f33320I = true;
        this.f33321J = false;
        this.f33322K = true;
        this.f33323L = false;
        this.f33324M = true;
        this.f33325N = true;
        this.f33326O = true;
        this.f33327P = false;
        this.f33328Q = false;
        this.f33329R = false;
        this.f33330S = false;
        this.f33331T = false;
        this.f33332U = false;
        this.f33350ae = new int[2];
        this.f33351af = new NestedScrollingChildHelper(this);
        this.f33352ag = new NestedScrollingParentHelper(this);
        this.f33354ai = DimensionStatus.DefaultUnNotify;
        this.f33356ak = DimensionStatus.DefaultUnNotify;
        this.f33359an = 2.5f;
        this.f33360ao = 2.5f;
        this.f33361ap = 1.0f;
        this.f33362aq = 1.0f;
        this.f33368aw = new C6688c();
        this.f33370ay = RefreshState.None;
        this.f33371az = RefreshState.None;
        this.f33336aA = 0L;
        this.f33337aB = 0;
        this.f33338aC = 0;
        this.f33341aF = false;
        this.f33342aJ = false;
        this.f33343aK = null;
        super.setClipToPadding(false);
        C6692b bVar = new C6692b();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f33393w = new Scroller(context);
        this.f33394x = VelocityTracker.obtain();
        this.f33377g = context.getResources().getDisplayMetrics().heightPixels;
        this.f33395y = new ViscousFluidInterpolator();
        this.f33335a = viewConfiguration.getScaledTouchSlop();
        this.f33390t = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f33391u = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f33355aj = bVar.m5804b(60.0f);
        this.f33353ah = bVar.m5804b(100.0f);
        this.f33351af.m38332a(true);
        DefaultRefreshInitializer cVar = f33311aI;
        if (cVar != null) {
            cVar.m5892a(context, this);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6668R.styleable.SmartRefreshLayout);
        this.f33351af.m38332a(obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.f33351af.m38344a()));
        this.f33382l = obtainStyledAttributes.getFloat(C6668R.styleable.SmartRefreshLayout_srlDragRate, this.f33382l);
        this.f33359an = obtainStyledAttributes.getFloat(C6668R.styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.f33359an);
        this.f33360ao = obtainStyledAttributes.getFloat(C6668R.styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.f33360ao);
        this.f33361ap = obtainStyledAttributes.getFloat(C6668R.styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.f33361ap);
        this.f33362aq = obtainStyledAttributes.getFloat(C6668R.styleable.SmartRefreshLayout_srlFooterTriggerRate, this.f33362aq);
        this.f33312A = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnableRefresh, this.f33312A);
        this.f33376f = obtainStyledAttributes.getInt(C6668R.styleable.SmartRefreshLayout_srlReboundDuration, this.f33376f);
        this.f33313B = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnableLoadMore, this.f33313B);
        this.f33353ah = obtainStyledAttributes.getDimensionPixelOffset(C6668R.styleable.SmartRefreshLayout_srlHeaderHeight, this.f33353ah);
        this.f33355aj = obtainStyledAttributes.getDimensionPixelOffset(C6668R.styleable.SmartRefreshLayout_srlFooterHeight, this.f33355aj);
        this.f33357al = obtainStyledAttributes.getDimensionPixelOffset(C6668R.styleable.SmartRefreshLayout_srlHeaderInsetStart, this.f33357al);
        this.f33358am = obtainStyledAttributes.getDimensionPixelOffset(C6668R.styleable.SmartRefreshLayout_srlFooterInsetStart, this.f33358am);
        this.f33327P = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.f33327P);
        this.f33328Q = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.f33328Q);
        this.f33316E = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.f33316E);
        this.f33317F = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent, this.f33317F);
        this.f33319H = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.f33319H);
        this.f33322K = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.f33322K);
        this.f33320I = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.f33320I);
        this.f33323L = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.f33323L);
        this.f33324M = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.f33324M);
        this.f33325N = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.f33325N);
        this.f33326O = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.f33326O);
        this.f33318G = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.f33318G);
        this.f33318G = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, this.f33318G);
        this.f33314C = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.f33314C);
        this.f33315D = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.f33315D);
        this.f33321J = obtainStyledAttributes.getBoolean(C6668R.styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.f33321J);
        this.f33386p = obtainStyledAttributes.getResourceId(C6668R.styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.f33386p);
        this.f33387q = obtainStyledAttributes.getResourceId(C6668R.styleable.SmartRefreshLayout_srlFixedFooterViewId, this.f33387q);
        this.f33388r = obtainStyledAttributes.getResourceId(C6668R.styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.f33388r);
        this.f33389s = obtainStyledAttributes.getResourceId(C6668R.styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.f33389s);
        this.f33330S = this.f33330S || obtainStyledAttributes.hasValue(C6668R.styleable.SmartRefreshLayout_srlEnableLoadMore);
        this.f33331T = this.f33331T || obtainStyledAttributes.hasValue(C6668R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent);
        this.f33332U = this.f33332U || obtainStyledAttributes.hasValue(C6668R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent);
        this.f33354ai = obtainStyledAttributes.hasValue(C6668R.styleable.SmartRefreshLayout_srlHeaderHeight) ? DimensionStatus.XmlLayoutUnNotify : this.f33354ai;
        this.f33356ak = obtainStyledAttributes.hasValue(C6668R.styleable.SmartRefreshLayout_srlFooterHeight) ? DimensionStatus.XmlLayoutUnNotify : this.f33356ak;
        int color = obtainStyledAttributes.getColor(C6668R.styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = obtainStyledAttributes.getColor(C6668R.styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.f33396z = new int[]{color2, color};
            } else {
                this.f33396z = new int[]{color2};
            }
        } else if (color != 0) {
            this.f33396z = new int[]{0, color};
        }
        if (this.f33323L && !obtainStyledAttributes.hasValue(C6668R.styleable.SmartRefreshLayout_srlEnableOverScrollDrag)) {
            this.f33321J = true;
        }
        if (this.f33321J && !this.f33330S && !this.f33313B) {
            this.f33313B = true;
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
            boolean r10 = com.scwang.smartrefresh.layout.p319c.SmartUtil.m5789c(r9)
            if (r10 == 0) goto L_0x0024
            if (r6 < r7) goto L_0x0021
            if (r4 != r8) goto L_0x0024
        L_0x0021:
            r5 = r4
            r6 = 2
            goto L_0x0030
        L_0x0024:
            boolean r7 = r9 instanceof com.scwang.smartrefresh.layout.p317a.RefreshInternal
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
            r11.f33365at = r4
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
            com.scwang.smartrefresh.layout.a.h r6 = r11.f33363ar
            if (r6 != 0) goto L_0x0066
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p317a.RefreshHeader
            if (r6 == 0) goto L_0x0066
            goto L_0x008c
        L_0x0066:
            if (r4 == r7) goto L_0x006e
            if (r7 != r2) goto L_0x009b
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p317a.RefreshFooter
            if (r6 == 0) goto L_0x009b
        L_0x006e:
            boolean r6 = r11.f33313B
            if (r6 != 0) goto L_0x0079
            boolean r6 = r11.f33330S
            if (r6 != 0) goto L_0x0077
            goto L_0x0079
        L_0x0077:
            r6 = 0
            goto L_0x007a
        L_0x0079:
            r6 = 1
        L_0x007a:
            r11.f33313B = r6
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p317a.RefreshFooter
            if (r6 == 0) goto L_0x0083
            com.scwang.smartrefresh.layout.a.f r5 = (com.scwang.smartrefresh.layout.p317a.RefreshFooter) r5
            goto L_0x0089
        L_0x0083:
            com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper r6 = new com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper
            r6.<init>(r5)
            r5 = r6
        L_0x0089:
            r11.f33364as = r5
            goto L_0x009b
        L_0x008c:
            boolean r6 = r5 instanceof com.scwang.smartrefresh.layout.p317a.RefreshHeader
            if (r6 == 0) goto L_0x0093
            com.scwang.smartrefresh.layout.a.g r5 = (com.scwang.smartrefresh.layout.p317a.RefreshHeader) r5
            goto L_0x0099
        L_0x0093:
            com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper r6 = new com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper
            r6.<init>(r5)
            r5 = r6
        L_0x0099:
            r11.f33363ar = r5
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
            if (this.f33367av == null) {
                this.f33367av = new Handler();
            }
            List<DelayedRunnable> list = this.f33369ax;
            View view = null;
            if (list != null) {
                for (DelayedRunnable aVar : list) {
                    this.f33367av.postDelayed(aVar, aVar.f33448a);
                }
                this.f33369ax.clear();
                this.f33369ax = null;
            }
            if (this.f33363ar == null) {
                DefaultRefreshHeaderCreator bVar = f33310aH;
                if (bVar != null) {
                    mo5854b(bVar.m5893a(getContext(), this));
                } else {
                    mo5854b(new BezierRadarHeader(getContext()));
                }
            }
            if (this.f33364as == null) {
                DefaultRefreshFooterCreator aVar2 = f33309aG;
                if (aVar2 != null) {
                    mo5856b(aVar2.m5894a(getContext(), this));
                } else {
                    boolean z = this.f33313B;
                    mo5856b(new BallPulseFooter(getContext()));
                    this.f33313B = z;
                }
            } else {
                this.f33313B = this.f33313B || !this.f33330S;
            }
            if (this.f33365at == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    RefreshInternal hVar2 = this.f33363ar;
                    if ((hVar2 == null || childAt != hVar2.getView()) && ((hVar = this.f33364as) == null || childAt != hVar.getView())) {
                        this.f33365at = new RefreshContentWrapper(childAt);
                    }
                }
            }
            if (this.f33365at == null) {
                int a = C6692b.m5806a(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(C6668R.string.srl_content_empty);
                super.addView(textView, -1, -1);
                this.f33365at = new RefreshContentWrapper(textView);
                this.f33365at.mo5755a().setPadding(a, a, a, a);
            }
            int i2 = this.f33386p;
            View findViewById = i2 > 0 ? findViewById(i2) : null;
            int i3 = this.f33387q;
            if (i3 > 0) {
                view = findViewById(i3);
            }
            this.f33365at.mo5747a(this.f33347ab);
            this.f33365at.mo5746a(this.f33326O);
            this.f33365at.mo5748a(this.f33368aw, findViewById, view);
            if (this.f33372b != 0) {
                mo5943a(RefreshState.None);
                RefreshContent eVar = this.f33365at;
                this.f33372b = 0;
                eVar.mo5753a(0, this.f33388r, this.f33389s);
            }
        }
        int[] iArr = this.f33396z;
        if (iArr != null) {
            RefreshInternal hVar3 = this.f33363ar;
            if (hVar3 != null) {
                hVar3.setPrimaryColors(iArr);
            }
            RefreshInternal hVar4 = this.f33364as;
            if (hVar4 != null) {
                hVar4.setPrimaryColors(this.f33396z);
            }
        }
        RefreshContent eVar2 = this.f33365at;
        if (eVar2 != null) {
            super.bringChildToFront(eVar2.mo5755a());
        }
        RefreshInternal hVar5 = this.f33363ar;
        if (!(hVar5 == null || hVar5.getSpinnerStyle() == SpinnerStyle.FixedBehind)) {
            super.bringChildToFront(this.f33363ar.getView());
        }
        RefreshInternal hVar6 = this.f33364as;
        if (!(hVar6 == null || hVar6.getSpinnerStyle() == SpinnerStyle.FixedBehind)) {
            super.bringChildToFront(this.f33364as.getView());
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
            if (!(childAt.getVisibility() == 8 || childAt.getTag(C6668R.string.srl_component_falsify) == childAt)) {
                RefreshContent eVar = this.f33365at;
                boolean z2 = true;
                if (eVar != null && eVar.mo5755a() == childAt) {
                    boolean z3 = isInEditMode() && this.f33319H && m5941a(this.f33312A) && this.f33363ar != null;
                    View a = this.f33365at.mo5755a();
                    LayoutParams layoutParams = (LayoutParams) a.getLayoutParams();
                    int i6 = layoutParams.leftMargin + paddingLeft;
                    int i7 = layoutParams.topMargin + paddingTop;
                    int measuredWidth = a.getMeasuredWidth() + i6;
                    int measuredHeight = a.getMeasuredHeight() + i7;
                    if (z3 && m5940a(this.f33316E, this.f33363ar)) {
                        int i8 = this.f33353ah;
                        i7 += i8;
                        measuredHeight += i8;
                    }
                    a.layout(i6, i7, measuredWidth, measuredHeight);
                }
                RefreshInternal hVar = this.f33363ar;
                if (hVar != null && hVar.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.f33319H && m5941a(this.f33312A);
                    View view = this.f33363ar.getView();
                    LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                    int i9 = layoutParams2.leftMargin;
                    int i10 = layoutParams2.topMargin + this.f33357al;
                    int measuredWidth2 = view.getMeasuredWidth() + i9;
                    int measuredHeight2 = view.getMeasuredHeight() + i10;
                    if (!z4 && this.f33363ar.getSpinnerStyle() == SpinnerStyle.Translate) {
                        int i11 = this.f33353ah;
                        i10 -= i11;
                        measuredHeight2 -= i11;
                    }
                    view.layout(i9, i10, measuredWidth2, measuredHeight2);
                }
                RefreshInternal hVar2 = this.f33364as;
                if (hVar2 != null && hVar2.getView() == childAt) {
                    if (!isInEditMode() || !this.f33319H || !m5941a(this.f33313B)) {
                        z2 = false;
                    }
                    View view2 = this.f33364as.getView();
                    LayoutParams layoutParams3 = (LayoutParams) view2.getLayoutParams();
                    SpinnerStyle spinnerStyle = this.f33364as.getSpinnerStyle();
                    int i12 = layoutParams3.leftMargin;
                    int measuredHeight3 = (layoutParams3.topMargin + getMeasuredHeight()) - this.f33358am;
                    if (spinnerStyle == SpinnerStyle.MatchLayout) {
                        measuredHeight3 = layoutParams3.topMargin - this.f33358am;
                    } else if (z2 || spinnerStyle == SpinnerStyle.FixedFront || spinnerStyle == SpinnerStyle.FixedBehind) {
                        measuredHeight3 -= this.f33355aj;
                    } else if (spinnerStyle == SpinnerStyle.Scale && this.f33372b < 0) {
                        measuredHeight3 -= Math.max(m5941a(this.f33313B) ? -this.f33372b : 0, 0);
                    }
                    view2.layout(i12, measuredHeight3, view2.getMeasuredWidth() + i12, view2.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f33368aw.mo5888a(0, true);
        mo5943a(RefreshState.None);
        Handler handler = this.f33367av;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f33367av = null;
        }
        List<DelayedRunnable> list = this.f33369ax;
        if (list != null) {
            list.clear();
            this.f33369ax = null;
        }
        this.f33330S = true;
        this.f33344aL = null;
        ValueAnimator valueAnimator = this.f33345aM;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f33345aM.removeAllUpdateListeners();
            this.f33345aM.cancel();
            this.f33345aM = null;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        RefreshContent eVar = this.f33365at;
        View a = eVar != null ? eVar.mo5755a() : null;
        RefreshInternal hVar = this.f33363ar;
        if (hVar != null && hVar.getView() == view) {
            if (!m5941a(this.f33312A) || (!this.f33319H && isInEditMode())) {
                return true;
            }
            if (a != null) {
                int max = Math.max(a.getTop() + a.getPaddingTop() + this.f33372b, view.getTop());
                int i = this.f33337aB;
                if (!(i == 0 || (paint2 = this.f33366au) == null)) {
                    paint2.setColor(i);
                    if (this.f33363ar.getSpinnerStyle() == SpinnerStyle.Scale) {
                        max = view.getBottom();
                    } else if (this.f33363ar.getSpinnerStyle() == SpinnerStyle.Translate) {
                        max = view.getBottom() + this.f33372b;
                    }
                    canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), max, this.f33366au);
                }
                if (this.f33314C && this.f33363ar.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        RefreshInternal hVar2 = this.f33364as;
        if (hVar2 != null && hVar2.getView() == view) {
            if (!m5941a(this.f33313B) || (!this.f33319H && isInEditMode())) {
                return true;
            }
            if (a != null) {
                int min = Math.min((a.getBottom() - a.getPaddingBottom()) + this.f33372b, view.getBottom());
                int i2 = this.f33338aC;
                if (!(i2 == 0 || (paint = this.f33366au) == null)) {
                    paint.setColor(i2);
                    if (this.f33364as.getSpinnerStyle() == SpinnerStyle.Scale) {
                        min = view.getTop();
                    } else if (this.f33364as.getSpinnerStyle() == SpinnerStyle.Translate) {
                        min = view.getTop() + this.f33372b;
                    }
                    canvas.drawRect(view.getLeft(), min, view.getRight(), view.getBottom(), this.f33366au);
                }
                if (this.f33315D && this.f33364as.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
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
        this.f33393w.getCurrY();
        if (this.f33393w.computeScrollOffset()) {
            int finalY = this.f33393w.getFinalY();
            if ((finalY >= 0 || !this.f33312A || !this.f33365at.mo5743c()) && (finalY <= 0 || !this.f33313B || !this.f33365at.mo5742d())) {
                this.f33342aJ = true;
                invalidate();
                return;
            }
            if (this.f33342aJ) {
                if (Build.VERSION.SDK_INT >= 14) {
                    f = finalY > 0 ? -this.f33393w.getCurrVelocity() : this.f33393w.getCurrVelocity();
                } else {
                    f = ((this.f33393w.getCurrY() - finalY) * 1.0f) / Math.max(this.f33393w.getDuration() - this.f33393w.timePassed(), 1);
                }
                m5963a(f);
            }
            this.f33393w.forceFinished(true);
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
    protected boolean m5942a(Float f) {
        float floatValue = f == null ? this.f33392v : f.floatValue();
        if (Math.abs(floatValue) > this.f33390t) {
            if (this.f33372b * floatValue < 0.0f) {
                if (this.f33370ay == RefreshState.Refreshing || this.f33370ay == RefreshState.Loading || (this.f33372b < 0 && this.f33329R)) {
                    this.f33344aL = new RunnableC6687b(floatValue).m5895a();
                    return true;
                } else if (this.f33370ay.isReleaseToOpening) {
                    return true;
                }
            }
            if ((floatValue < 0.0f && ((this.f33320I && this.f33313B) || ((this.f33370ay == RefreshState.Loading && this.f33372b >= 0) || (this.f33322K && m5941a(this.f33313B))))) || (floatValue > 0.0f && ((this.f33320I && this.f33312A) || (this.f33370ay == RefreshState.Refreshing && this.f33372b <= 0)))) {
                this.f33342aJ = false;
                this.f33393w.fling(0, 0, 0, (int) (-floatValue), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.f33393w.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    /* renamed from: a */
    protected boolean m5962a(int i) {
        if (i == 0) {
            if (this.f33345aM != null) {
                if (this.f33370ay.isFinishing || this.f33370ay == RefreshState.TwoLevelReleased) {
                    return true;
                }
                if (this.f33370ay == RefreshState.PullDownCanceled) {
                    this.f33368aw.mo5884a(RefreshState.PullDownToRefresh);
                } else if (this.f33370ay == RefreshState.PullUpCanceled) {
                    this.f33368aw.mo5884a(RefreshState.PullUpToLoad);
                }
                this.f33345aM.cancel();
                this.f33345aM = null;
            }
            this.f33344aL = null;
        }
        return this.f33345aM != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo5943a(RefreshState refreshState) {
        RefreshState refreshState2 = this.f33370ay;
        if (refreshState2 != refreshState) {
            this.f33370ay = refreshState;
            this.f33371az = refreshState;
            RefreshInternal hVar = this.f33363ar;
            RefreshInternal hVar2 = this.f33364as;
            OnMultiPurposeListener cVar = this.f33346aa;
            if (hVar != null) {
                hVar.mo5737a(this, refreshState2, refreshState);
            }
            if (hVar2 != null) {
                hVar2.mo5737a(this, refreshState2, refreshState);
            }
            if (cVar != null) {
                cVar.mo5737a(this, refreshState2, refreshState);
            }
        } else if (this.f33371az != refreshState2) {
            this.f33371az = refreshState2;
        }
    }

    protected void setStateDirectLoading(boolean z) {
        if (this.f33370ay != RefreshState.Loading) {
            this.f33336aA = System.currentTimeMillis();
            this.f33341aF = true;
            mo5943a(RefreshState.Loading);
            AbstractC6691b bVar = this.f33334W;
            if (bVar != null) {
                if (z) {
                    bVar.mo5810a(this);
                }
            } else if (this.f33346aa == null) {
                mo5842g(2000);
            }
            RefreshInternal hVar = this.f33364as;
            if (hVar != null) {
                int i = this.f33355aj;
                hVar.mo5727b(this, i, (int) (this.f33360ao * i));
            }
            OnMultiPurposeListener cVar = this.f33346aa;
            if (cVar != null && (this.f33364as instanceof RefreshFooter)) {
                if (cVar != null && z) {
                    cVar.mo5810a(this);
                }
                int i2 = this.f33355aj;
                this.f33346aa.mo5808b((RefreshFooter) this.f33364as, i2, (int) (this.f33360ao * i2));
            }
        }
    }

    /* renamed from: a */
    protected void m5964a() {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SmartRefreshLayout.this.setStateDirectLoading(true);
            }
        };
        mo5943a(RefreshState.LoadReleased);
        ValueAnimator a = this.f33368aw.mo5889a(-this.f33355aj);
        if (a != null) {
            a.addListener(animatorListenerAdapter);
        }
        RefreshInternal hVar = this.f33364as;
        if (hVar != null) {
            int i = this.f33355aj;
            hVar.mo5733a(this, i, (int) (this.f33360ao * i));
        }
        OnMultiPurposeListener cVar = this.f33346aa;
        if (cVar != null) {
            RefreshInternal hVar2 = this.f33364as;
            if (hVar2 instanceof RefreshFooter) {
                int i2 = this.f33355aj;
                cVar.mo5816a((RefreshFooter) hVar2, i2, (int) (this.f33360ao * i2));
            }
        }
        if (a == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    /* renamed from: b */
    protected void m5938b() {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SmartRefreshLayout.this.f33336aA = System.currentTimeMillis();
                SmartRefreshLayout.this.mo5943a(RefreshState.Refreshing);
                if (SmartRefreshLayout.this.f33333V != null) {
                    SmartRefreshLayout.this.f33333V.mo5809a_(SmartRefreshLayout.this);
                } else if (SmartRefreshLayout.this.f33346aa == null) {
                    SmartRefreshLayout.this.mo5841h(3000);
                }
                if (SmartRefreshLayout.this.f33363ar != null) {
                    RefreshInternal hVar = SmartRefreshLayout.this.f33363ar;
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    hVar.mo5727b(smartRefreshLayout, smartRefreshLayout.f33353ah, (int) (SmartRefreshLayout.this.f33359an * SmartRefreshLayout.this.f33353ah));
                }
                if (SmartRefreshLayout.this.f33346aa != null && (SmartRefreshLayout.this.f33363ar instanceof RefreshHeader)) {
                    SmartRefreshLayout.this.f33346aa.mo5809a_(SmartRefreshLayout.this);
                    SmartRefreshLayout.this.f33346aa.mo5807b((RefreshHeader) SmartRefreshLayout.this.f33363ar, SmartRefreshLayout.this.f33353ah, (int) (SmartRefreshLayout.this.f33359an * SmartRefreshLayout.this.f33353ah));
                }
            }
        };
        mo5943a(RefreshState.RefreshReleased);
        ValueAnimator a = this.f33368aw.mo5889a(this.f33353ah);
        if (a != null) {
            a.addListener(animatorListenerAdapter);
        }
        RefreshInternal hVar = this.f33363ar;
        if (hVar != null) {
            int i = this.f33353ah;
            hVar.mo5733a(this, i, (int) (this.f33359an * i));
        }
        OnMultiPurposeListener cVar = this.f33346aa;
        if (cVar != null) {
            RefreshInternal hVar2 = this.f33363ar;
            if (hVar2 instanceof RefreshHeader) {
                int i2 = this.f33353ah;
                cVar.mo5813a((RefreshHeader) hVar2, i2, (int) (this.f33359an * i2));
            }
        }
        if (a == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    /* renamed from: c */
    protected void m5932c() {
        if (this.f33370ay != RefreshState.None && this.f33372b == 0) {
            mo5943a(RefreshState.None);
        }
        if (this.f33372b != 0) {
            this.f33368aw.mo5889a(0);
        }
    }

    protected void setViceState(RefreshState refreshState) {
        if (this.f33370ay.isDragging && this.f33370ay.isHeader != refreshState.isHeader) {
            mo5943a(RefreshState.None);
        }
        if (this.f33371az != refreshState) {
            this.f33371az = refreshState;
        }
    }

    /* renamed from: a */
    protected boolean m5940a(boolean z, RefreshInternal hVar) {
        return z || this.f33323L || hVar == null || hVar.getSpinnerStyle() == SpinnerStyle.FixedBehind;
    }

    /* renamed from: a */
    protected boolean m5941a(boolean z) {
        return z && !this.f33323L;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$b */
    /* loaded from: classes2.dex */
    public class RunnableC6687b implements Runnable {

        /* renamed from: a */
        int f33432a;

        /* renamed from: d */
        float f33435d;

        /* renamed from: b */
        int f33433b = 0;

        /* renamed from: c */
        int f33434c = 10;

        /* renamed from: e */
        float f33436e = 0.98f;

        /* renamed from: f */
        long f33437f = 0;

        /* renamed from: g */
        long f33438g = AnimationUtils.currentAnimationTimeMillis();

        RunnableC6687b(float f) {
            this.f33435d = f;
            this.f33432a = SmartRefreshLayout.this.f33372b;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
            if (r0.m5941a(r0.f33313B) != false) goto L_0x002e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
            if (r0.m5941a(r0.f33313B) != false) goto L_0x004c;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
            if (r10.f33439h.f33372b >= (-r10.f33439h.f33355aj)) goto L_0x0057;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
            if (r10.f33439h.f33372b > r10.f33439h.f33353ah) goto L_0x0069;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Runnable m5895a() {
            /*
                Method dump skipped, instructions count: 217
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.RunnableC6687b.m5895a():java.lang.Runnable");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SmartRefreshLayout.this.f33344aL == this && !SmartRefreshLayout.this.f33370ay.isFinishing) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                this.f33435d = (float) (this.f33435d * Math.pow(this.f33436e, (currentAnimationTimeMillis - this.f33437f) / (1000 / this.f33434c)));
                float f = this.f33435d * ((((float) (currentAnimationTimeMillis - this.f33438g)) * 1.0f) / 1000.0f);
                if (Math.abs(f) > 1.0f) {
                    this.f33438g = currentAnimationTimeMillis;
                    this.f33432a = (int) (this.f33432a + f);
                    if (SmartRefreshLayout.this.f33372b * this.f33432a > 0) {
                        SmartRefreshLayout.this.f33368aw.mo5888a(this.f33432a, true);
                        SmartRefreshLayout.this.postDelayed(this, this.f33434c);
                        return;
                    }
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f33344aL = null;
                    smartRefreshLayout.f33368aw.mo5888a(0, true);
                    SmartUtil.m5792a(SmartRefreshLayout.this.f33365at.mo5744b(), (int) (-this.f33435d));
                    if (SmartRefreshLayout.this.f33341aF && f > 0.0f) {
                        SmartRefreshLayout.this.f33341aF = false;
                        return;
                    }
                    return;
                }
                SmartRefreshLayout.this.f33344aL = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$a */
    /* loaded from: classes2.dex */
    public class RunnableC6686a implements Runnable {

        /* renamed from: c */
        int f33427c;

        /* renamed from: f */
        float f33430f;

        /* renamed from: a */
        int f33425a = 0;

        /* renamed from: b */
        int f33426b = 10;

        /* renamed from: e */
        float f33429e = 0.0f;

        /* renamed from: d */
        long f33428d = AnimationUtils.currentAnimationTimeMillis();

        RunnableC6686a(float f, int i) {
            this.f33430f = f;
            this.f33427c = i;
            SmartRefreshLayout.this.postDelayed(this, this.f33426b);
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            if (SmartRefreshLayout.this.f33344aL == this && !SmartRefreshLayout.this.f33370ay.isFinishing) {
                if (Math.abs(SmartRefreshLayout.this.f33372b) < Math.abs(this.f33427c)) {
                    this.f33425a = this.f33425a + 1;
                    this.f33430f = (float) (this.f33430f * Math.pow(0.949999988079071d, i * 2));
                } else if (this.f33427c != 0) {
                    this.f33425a = this.f33425a + 1;
                    this.f33430f = (float) (this.f33430f * Math.pow(0.44999998807907104d, i3 * 2));
                } else {
                    this.f33425a = this.f33425a + 1;
                    this.f33430f = (float) (this.f33430f * Math.pow(0.8500000238418579d, i2 * 2));
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float f = this.f33430f * ((((float) (currentAnimationTimeMillis - this.f33428d)) * 1.0f) / 1000.0f);
                if (Math.abs(f) >= 1.0f) {
                    this.f33428d = currentAnimationTimeMillis;
                    this.f33429e += f;
                    SmartRefreshLayout.this.m5937b(this.f33429e);
                    SmartRefreshLayout.this.postDelayed(this, this.f33426b);
                    return;
                }
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f33344aL = null;
                if (Math.abs(smartRefreshLayout.f33372b) >= Math.abs(this.f33427c)) {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    smartRefreshLayout2.m5961a(this.f33427c, 0, smartRefreshLayout2.f33395y, Math.min(Math.max((int) C6692b.m5805a(Math.abs(SmartRefreshLayout.this.f33372b - this.f33427c)), 30), 100) * 10);
                }
            }
        }
    }

    /* renamed from: a */
    protected ValueAnimator m5961a(int i, int i2, Interpolator interpolator, int i3) {
        if (this.f33372b == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.f33345aM;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f33344aL = null;
        this.f33345aM = ValueAnimator.ofInt(this.f33372b, i);
        this.f33345aM.setDuration(i3);
        this.f33345aM.setInterpolator(interpolator);
        this.f33345aM.addListener(new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f33345aM = null;
                if (smartRefreshLayout.f33372b == 0 && SmartRefreshLayout.this.f33370ay != RefreshState.None && !SmartRefreshLayout.this.f33370ay.isOpening) {
                    SmartRefreshLayout.this.mo5943a(RefreshState.None);
                } else if (SmartRefreshLayout.this.f33370ay != SmartRefreshLayout.this.f33371az) {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    smartRefreshLayout2.setViceState(smartRefreshLayout2.f33370ay);
                }
            }
        });
        this.f33345aM.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                SmartRefreshLayout.this.f33368aw.mo5888a(((Integer) valueAnimator2.getAnimatedValue()).intValue(), false);
            }
        });
        this.f33345aM.setStartDelay(i2);
        this.f33345aM.start();
        return this.f33345aM;
    }

    /* renamed from: a */
    protected void m5963a(float f) {
        if (this.f33345aM != null) {
            return;
        }
        if (f > 0.0f && (this.f33370ay == RefreshState.Refreshing || this.f33370ay == RefreshState.TwoLevel)) {
            this.f33344aL = new RunnableC6686a(f, this.f33353ah);
        } else if (f < 0.0f && (this.f33370ay == RefreshState.Loading || ((this.f33318G && this.f33329R && m5941a(this.f33313B)) || (this.f33322K && !this.f33329R && m5941a(this.f33313B) && this.f33370ay != RefreshState.Refreshing)))) {
            this.f33344aL = new RunnableC6686a(f, -this.f33355aj);
        } else if (this.f33372b == 0 && this.f33320I) {
            this.f33344aL = new RunnableC6686a(f, 0);
        }
    }

    /* renamed from: d */
    protected void m5927d() {
        if (this.f33370ay == RefreshState.TwoLevel) {
            if (this.f33392v > -1000 && this.f33372b > getMeasuredHeight() / 2) {
                ValueAnimator a = this.f33368aw.mo5889a(getMeasuredHeight());
                if (a != null) {
                    a.setDuration(this.f33375e);
                }
            } else if (this.f33384n) {
                this.f33368aw.mo5879c();
            }
        } else if (this.f33370ay == RefreshState.Loading || (this.f33318G && this.f33329R && this.f33372b < 0 && m5941a(this.f33313B))) {
            int i = this.f33372b;
            int i2 = this.f33355aj;
            if (i < (-i2)) {
                this.f33368aw.mo5889a(-i2);
            } else if (i > 0) {
                this.f33368aw.mo5889a(0);
            }
        } else if (this.f33370ay == RefreshState.Refreshing) {
            int i3 = this.f33372b;
            int i4 = this.f33353ah;
            if (i3 > i4) {
                this.f33368aw.mo5889a(i4);
            } else if (i3 < 0) {
                this.f33368aw.mo5889a(0);
            }
        } else if (this.f33370ay == RefreshState.PullDownToRefresh) {
            this.f33368aw.mo5884a(RefreshState.PullDownCanceled);
        } else if (this.f33370ay == RefreshState.PullUpToLoad) {
            this.f33368aw.mo5884a(RefreshState.PullUpCanceled);
        } else if (this.f33370ay == RefreshState.ReleaseToRefresh) {
            this.f33368aw.mo5884a(RefreshState.Refreshing);
        } else if (this.f33370ay == RefreshState.ReleaseToLoad) {
            this.f33368aw.mo5884a(RefreshState.Loading);
        } else if (this.f33370ay == RefreshState.ReleaseToTwoLevel) {
            this.f33368aw.mo5884a(RefreshState.TwoLevelReleased);
        } else if (this.f33370ay == RefreshState.RefreshReleased) {
            if (this.f33345aM == null) {
                this.f33368aw.mo5889a(this.f33353ah);
            }
        } else if (this.f33370ay == RefreshState.LoadReleased) {
            if (this.f33345aM == null) {
                this.f33368aw.mo5889a(-this.f33355aj);
            }
        } else if (this.f33372b != 0) {
            this.f33368aw.mo5889a(0);
        }
    }

    /* renamed from: b */
    protected void m5937b(float f) {
        float f2 = (!this.f33349ad || this.f33326O || f >= 0.0f || this.f33365at.mo5742d()) ? f : 0.0f;
        if (this.f33370ay == RefreshState.TwoLevel && f2 > 0.0f) {
            this.f33368aw.mo5888a(Math.min((int) f2, getMeasuredHeight()), true);
        } else if (this.f33370ay == RefreshState.Refreshing && f2 >= 0.0f) {
            int i = this.f33353ah;
            if (f2 < i) {
                this.f33368aw.mo5888a((int) f2, true);
            } else {
                double d = (this.f33359an - 1.0f) * i;
                int max = Math.max((this.f33377g * 4) / 3, getHeight());
                int i2 = this.f33353ah;
                double d2 = max - i2;
                double max2 = Math.max(0.0f, (f2 - i2) * this.f33382l);
                double d3 = -max2;
                if (d2 == 0.0d) {
                    d2 = 1.0d;
                }
                this.f33368aw.mo5888a(((int) Math.min(d * (1.0d - Math.pow(100.0d, d3 / d2)), max2)) + this.f33353ah, true);
            }
        } else if (f2 < 0.0f && (this.f33370ay == RefreshState.Loading || ((this.f33318G && this.f33329R && m5941a(this.f33313B)) || (this.f33322K && !this.f33329R && m5941a(this.f33313B))))) {
            int i3 = this.f33355aj;
            if (f2 > (-i3)) {
                this.f33368aw.mo5888a((int) f2, true);
            } else {
                double d4 = (this.f33360ao - 1.0f) * i3;
                int max3 = Math.max((this.f33377g * 4) / 3, getHeight());
                int i4 = this.f33355aj;
                double d5 = max3 - i4;
                double d6 = -Math.min(0.0f, (i4 + f2) * this.f33382l);
                double d7 = -d6;
                if (d5 == 0.0d) {
                    d5 = 1.0d;
                }
                this.f33368aw.mo5888a(((int) (-Math.min(d4 * (1.0d - Math.pow(100.0d, d7 / d5)), d6))) - this.f33355aj, true);
            }
        } else if (f2 >= 0.0f) {
            double d8 = this.f33359an * this.f33353ah;
            double max4 = Math.max(this.f33377g / 2, getHeight());
            double max5 = Math.max(0.0f, this.f33382l * f2);
            double d9 = -max5;
            if (max4 == 0.0d) {
                max4 = 1.0d;
            }
            this.f33368aw.mo5888a((int) Math.min(d8 * (1.0d - Math.pow(100.0d, d9 / max4)), max5), true);
        } else {
            double d10 = this.f33360ao * this.f33355aj;
            double max6 = Math.max(this.f33377g / 2, getHeight());
            double d11 = -Math.min(0.0f, this.f33382l * f2);
            double d12 = -d11;
            if (max6 == 0.0d) {
                max6 = 1.0d;
            }
            this.f33368aw.mo5888a((int) (-Math.min(d10 * (1.0d - Math.pow(100.0d, d12 / max6)), d11)), true);
        }
        if (this.f33322K && !this.f33329R && m5941a(this.f33313B) && f2 < 0.0f && this.f33370ay != RefreshState.Refreshing && this.f33370ay != RefreshState.Loading && this.f33370ay != RefreshState.LoadFinish) {
            if (this.f33328Q) {
                this.f33344aL = null;
                this.f33368aw.mo5889a(-this.f33355aj);
            }
            setStateDirectLoading(false);
            postDelayed(new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.6
                @Override // java.lang.Runnable
                public void run() {
                    if (SmartRefreshLayout.this.f33334W != null) {
                        SmartRefreshLayout.this.f33334W.mo5810a(SmartRefreshLayout.this);
                    } else if (SmartRefreshLayout.this.f33346aa == null) {
                        SmartRefreshLayout.this.mo5842g(2000);
                    }
                    OnMultiPurposeListener cVar = SmartRefreshLayout.this.f33346aa;
                    if (cVar != null) {
                        cVar.mo5810a(SmartRefreshLayout.this);
                    }
                }
            }, this.f33376f);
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
        public int f33423a;

        /* renamed from: b */
        public SpinnerStyle f33424b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f33423a = 0;
            this.f33424b = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6668R.styleable.SmartRefreshLayout_Layout);
            this.f33423a = obtainStyledAttributes.getColor(C6668R.styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.f33423a);
            if (obtainStyledAttributes.hasValue(C6668R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle)) {
                this.f33424b = SpinnerStyle.values()[obtainStyledAttributes.getInt(C6668R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, SpinnerStyle.Translate.ordinal())];
            }
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f33423a = 0;
            this.f33424b = null;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f33423a = 0;
            this.f33424b = null;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f33423a = 0;
            this.f33424b = null;
        }
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f33352ag.m38323a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i) {
        return (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) && (this.f33312A || this.f33313B);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i) {
        this.f33352ag.m38320a(view, view2, i);
        this.f33351af.m38330b(i & 2);
        this.f33348ac = this.f33372b;
        this.f33349ad = true;
        m5962a(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(@NonNull View view, int i, int i2, @NonNull int[] iArr) {
        int i3;
        int i4 = this.f33348ac;
        if (i2 * i4 > 0) {
            if (Math.abs(i2) > Math.abs(this.f33348ac)) {
                i3 = this.f33348ac;
                this.f33348ac = 0;
            } else {
                this.f33348ac -= i2;
                i3 = i2;
            }
            m5937b(this.f33348ac);
        } else if (i2 <= 0 || !this.f33341aF) {
            i3 = 0;
        } else {
            this.f33348ac = i4 - i2;
            m5937b(this.f33348ac);
            i3 = i2;
        }
        this.f33351af.m38336a(i, i2 - i3, iArr, null);
        iArr[1] = iArr[1] + i3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4) {
        this.f33351af.m38339a(i, i2, i3, i4, this.f33350ae);
        int i5 = i4 + this.f33350ae[1];
        if (i5 != 0 && ((i5 < 0 && this.f33312A) || (i5 > 0 && this.f33313B))) {
            if (this.f33371az == RefreshState.None || this.f33371az.isOpening) {
                this.f33368aw.mo5884a(i5 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
            }
            int i6 = this.f33348ac - i5;
            this.f33348ac = i6;
            m5937b(i6);
        }
        if (this.f33341aF && i2 < 0) {
            this.f33341aF = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View view, float f, float f2) {
        return (this.f33341aF && f2 > 0.0f) || m5942a(Float.valueOf(-f2)) || this.f33351af.m38343a(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View view, float f, float f2, boolean z) {
        return this.f33351af.m38342a(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(@NonNull View view) {
        this.f33352ag.m38322a(view);
        this.f33349ad = false;
        this.f33348ac = 0;
        m5927d();
        this.f33351af.m38328c();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f33351af.m38332a(z);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f33351af.m38344a();
    }

    /* renamed from: c */
    public SmartRefreshLayout mo5821t(float f) {
        if (this.f33356ak.canReplaceWith(DimensionStatus.CodeExact)) {
            this.f33355aj = C6692b.m5806a(f);
            this.f33356ak = DimensionStatus.CodeExactUnNotify;
            RefreshInternal hVar = this.f33364as;
            if (hVar != null) {
                hVar.getView().requestLayout();
            }
        }
        return this;
    }

    /* renamed from: d */
    public SmartRefreshLayout mo5822s(float f) {
        if (this.f33354ai.canReplaceWith(DimensionStatus.CodeExact)) {
            this.f33353ah = C6692b.m5806a(f);
            this.f33354ai = DimensionStatus.CodeExactUnNotify;
            RefreshInternal hVar = this.f33363ar;
            if (hVar != null) {
                hVar.getView().requestLayout();
            }
        }
        return this;
    }

    /* renamed from: e */
    public SmartRefreshLayout mo5823r(float f) {
        this.f33357al = C6692b.m5806a(f);
        return this;
    }

    /* renamed from: f */
    public SmartRefreshLayout mo5825q(float f) {
        this.f33358am = C6692b.m5806a(f);
        return this;
    }

    /* renamed from: g */
    public SmartRefreshLayout mo5827p(float f) {
        this.f33382l = f;
        return this;
    }

    /* renamed from: h */
    public SmartRefreshLayout mo5829o(float f) {
        this.f33359an = f;
        RefreshInternal hVar = this.f33363ar;
        if (hVar == null || this.f33367av == null) {
            this.f33354ai = this.f33354ai.unNotify();
        } else {
            RefreshKernel iVar = this.f33368aw;
            int i = this.f33353ah;
            hVar.mo5734a(iVar, i, (int) (this.f33359an * i));
        }
        return this;
    }

    /* renamed from: i */
    public SmartRefreshLayout mo5832n(float f) {
        this.f33360ao = f;
        RefreshInternal hVar = this.f33364as;
        if (hVar == null || this.f33367av == null) {
            this.f33356ak = this.f33356ak.unNotify();
        } else {
            RefreshKernel iVar = this.f33368aw;
            int i = this.f33355aj;
            hVar.mo5734a(iVar, i, (int) (i * this.f33360ao));
        }
        return this;
    }

    /* renamed from: j */
    public SmartRefreshLayout mo5834m(float f) {
        this.f33361ap = f;
        return this;
    }

    /* renamed from: k */
    public SmartRefreshLayout mo5836l(float f) {
        this.f33362aq = f;
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5857b(@NonNull Interpolator interpolator) {
        this.f33395y = interpolator;
        return this;
    }

    /* renamed from: b */
    public SmartRefreshLayout mo5840i(int i) {
        this.f33376f = i;
        return this;
    }

    /* renamed from: b */
    public SmartRefreshLayout mo5865N(boolean z) {
        this.f33330S = true;
        this.f33313B = z;
        return this;
    }

    /* renamed from: c */
    public SmartRefreshLayout mo5864O(boolean z) {
        this.f33312A = z;
        return this;
    }

    /* renamed from: d */
    public SmartRefreshLayout mo5867L(boolean z) {
        this.f33316E = z;
        this.f33331T = true;
        return this;
    }

    /* renamed from: e */
    public SmartRefreshLayout mo5868K(boolean z) {
        this.f33317F = z;
        this.f33332U = true;
        return this;
    }

    /* renamed from: f */
    public SmartRefreshLayout mo5866M(boolean z) {
        this.f33322K = z;
        return this;
    }

    /* renamed from: g */
    public SmartRefreshLayout mo5869J(boolean z) {
        this.f33320I = z;
        return this;
    }

    /* renamed from: h */
    public SmartRefreshLayout mo5870I(boolean z) {
        this.f33323L = z;
        return this;
    }

    /* renamed from: i */
    public SmartRefreshLayout mo5871H(boolean z) {
        this.f33324M = z;
        return this;
    }

    /* renamed from: j */
    public SmartRefreshLayout mo5872G(boolean z) {
        this.f33325N = z;
        return this;
    }

    /* renamed from: k */
    public SmartRefreshLayout mo5873F(boolean z) {
        this.f33326O = z;
        RefreshContent eVar = this.f33365at;
        if (eVar != null) {
            eVar.mo5746a(z);
        }
        return this;
    }

    /* renamed from: l */
    public SmartRefreshLayout mo5874E(boolean z) {
        this.f33321J = z;
        return this;
    }

    @Deprecated
    /* renamed from: m */
    public SmartRefreshLayout mo5875D(boolean z) {
        this.f33318G = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
    /* renamed from: n */
    public RefreshLayout mo5831n(boolean z) {
        this.f33318G = z;
        return this;
    }

    /* renamed from: o */
    public SmartRefreshLayout mo5876C(boolean z) {
        this.f33314C = z;
        return this;
    }

    /* renamed from: p */
    public SmartRefreshLayout mo5877B(boolean z) {
        this.f33315D = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
    /* renamed from: q */
    public RefreshLayout mo5824q(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    /* renamed from: r */
    public SmartRefreshLayout mo5878A(boolean z) {
        this.f33327P = z;
        return this;
    }

    /* renamed from: s */
    public SmartRefreshLayout mo5817z(boolean z) {
        this.f33328Q = z;
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5854b(@NonNull RefreshHeader gVar) {
        return mo5853b(gVar, -1, -2);
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5853b(@NonNull RefreshHeader gVar, int i, int i2) {
        RefreshInternal hVar = this.f33363ar;
        if (hVar != null) {
            super.removeView(hVar.getView());
        }
        this.f33363ar = gVar;
        this.f33337aB = 0;
        this.f33339aD = false;
        this.f33354ai = this.f33354ai.unNotify();
        if (this.f33363ar.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
            super.addView(this.f33363ar.getView(), 0, new LayoutParams(i, i2));
        } else {
            super.addView(this.f33363ar.getView(), i, i2);
        }
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5856b(@NonNull RefreshFooter fVar) {
        return mo5855b(fVar, -1, -2);
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5855b(@NonNull RefreshFooter fVar, int i, int i2) {
        RefreshInternal hVar = this.f33364as;
        if (hVar != null) {
            super.removeView(hVar.getView());
        }
        this.f33364as = fVar;
        this.f33338aC = 0;
        this.f33340aE = false;
        this.f33356ak = this.f33356ak.unNotify();
        this.f33313B = !this.f33330S || this.f33313B;
        if (this.f33364as.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
            super.addView(this.f33364as.getView(), 0, new LayoutParams(i, i2));
        } else {
            super.addView(this.f33364as.getView(), i, i2);
        }
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5859b(@NonNull View view) {
        return mo5858b(view, -1, -1);
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5858b(@NonNull View view, int i, int i2) {
        RefreshContent eVar = this.f33365at;
        if (eVar != null) {
            super.removeView(eVar.mo5755a());
        }
        super.addView(view, 0, new LayoutParams(i, i2));
        RefreshInternal hVar = this.f33363ar;
        if (hVar == null || hVar.getSpinnerStyle() != SpinnerStyle.FixedBehind) {
            RefreshInternal hVar2 = this.f33364as;
            if (hVar2 != null && hVar2.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                super.bringChildToFront(view);
                RefreshInternal hVar3 = this.f33363ar;
                if (hVar3 != null && hVar3.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                    super.bringChildToFront(this.f33363ar.getView());
                }
            }
        } else {
            super.bringChildToFront(view);
            RefreshInternal hVar4 = this.f33364as;
            if (!(hVar4 == null || hVar4.getSpinnerStyle() == SpinnerStyle.FixedBehind)) {
                super.bringChildToFront(this.f33364as.getView());
            }
        }
        this.f33365at = new RefreshContentWrapper(view);
        if (this.f33367av != null) {
            int i3 = this.f33386p;
            View view2 = null;
            View findViewById = i3 > 0 ? findViewById(i3) : null;
            int i4 = this.f33387q;
            if (i4 > 0) {
                view2 = findViewById(i4);
            }
            this.f33365at.mo5747a(this.f33347ab);
            this.f33365at.mo5746a(this.f33326O);
            this.f33365at.mo5748a(this.f33368aw, findViewById, view2);
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
    @Nullable
    public RefreshFooter getRefreshFooter() {
        RefreshInternal hVar = this.f33364as;
        if (hVar instanceof RefreshFooter) {
            return (RefreshFooter) hVar;
        }
        return null;
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
    @Nullable
    public RefreshHeader getRefreshHeader() {
        RefreshInternal hVar = this.f33363ar;
        if (hVar instanceof RefreshHeader) {
            return (RefreshHeader) hVar;
        }
        return null;
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
    @NonNull
    public RefreshState getState() {
        return this.f33370ay;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5849b(OnRefreshListener dVar) {
        this.f33333V = dVar;
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5851b(AbstractC6691b bVar) {
        this.f33334W = bVar;
        this.f33313B = this.f33313B || (!this.f33330S && bVar != null);
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5848b(OnRefreshLoadMoreListener eVar) {
        this.f33333V = eVar;
        this.f33334W = eVar;
        this.f33313B = this.f33313B || (!this.f33330S && eVar != null);
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5850b(OnMultiPurposeListener cVar) {
        this.f33346aa = cVar;
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5846d(@ColorInt int... iArr) {
        RefreshInternal hVar = this.f33363ar;
        if (hVar != null) {
            hVar.setPrimaryColors(iArr);
        }
        RefreshInternal hVar2 = this.f33364as;
        if (hVar2 != null) {
            hVar2.setPrimaryColors(iArr);
        }
        this.f33396z = iArr;
        return this;
    }

    /* renamed from: b */
    public SmartRefreshLayout mo5847c(@ColorRes int... iArr) {
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = SmartUtil.m5794a(getContext(), iArr[i]);
        }
        mo5846d(iArr2);
        return this;
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5852b(ScrollBoundaryDecider kVar) {
        this.f33347ab = kVar;
        RefreshContent eVar = this.f33365at;
        if (eVar != null) {
            eVar.mo5747a(kVar);
        }
        return this;
    }

    @Deprecated
    /* renamed from: t */
    public SmartRefreshLayout mo5820w(boolean z) {
        if (this.f33370ay == RefreshState.Loading && z) {
            mo5828p();
        }
        this.f33329R = z;
        RefreshInternal hVar = this.f33364as;
        if ((hVar instanceof RefreshFooter) && !((RefreshFooter) hVar).mo5756a(z)) {
            PrintStream printStream = System.out;
            printStream.println("Footer:" + this.f33364as + " NoMoreData is not supported.(不支持NoMoreData，请使用ClassicsFooter或者自定义)");
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
    /* renamed from: f */
    public RefreshLayout mo5844f() {
        this.f33329R = false;
        RefreshInternal hVar = this.f33364as;
        if ((hVar instanceof RefreshFooter) && !((RefreshFooter) hVar).mo5756a(false)) {
            PrintStream printStream = System.out;
            printStream.println("Footer:" + this.f33364as + " NoMoreData is not supported.(不支持NoMoreData，请使用ClassicsFooter或者自定义)");
        }
        return this;
    }

    /* renamed from: g */
    public SmartRefreshLayout mo5826q() {
        return mo5841h(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f33336aA))), (int) IjkMediaCodecInfo.f37905e));
    }

    /* renamed from: h */
    public SmartRefreshLayout mo5828p() {
        return mo5842g(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f33336aA))), (int) IjkMediaCodecInfo.f37905e));
    }

    /* renamed from: c */
    public SmartRefreshLayout mo5841h(int i) {
        return mo5861b(i, true);
    }

    /* renamed from: u */
    public SmartRefreshLayout mo5818y(boolean z) {
        long currentTimeMillis = System.currentTimeMillis() - this.f33336aA;
        int i = 0;
        if (z) {
            i = Math.min(Math.max(0, 300 - ((int) currentTimeMillis)), (int) IjkMediaCodecInfo.f37905e);
        }
        return mo5861b(i, z);
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5861b(int i, final boolean z) {
        if (this.f33370ay == RefreshState.Refreshing && z) {
            mo5844f();
        }
        postDelayed(new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.7
            @Override // java.lang.Runnable
            public void run() {
                if (SmartRefreshLayout.this.f33370ay == RefreshState.Refreshing && SmartRefreshLayout.this.f33363ar != null && SmartRefreshLayout.this.f33365at != null) {
                    SmartRefreshLayout.this.mo5943a(RefreshState.RefreshFinish);
                    int a = SmartRefreshLayout.this.f33363ar.mo5732a(SmartRefreshLayout.this, z);
                    if (SmartRefreshLayout.this.f33346aa != null && (SmartRefreshLayout.this.f33363ar instanceof RefreshHeader)) {
                        SmartRefreshLayout.this.f33346aa.mo5812a((RefreshHeader) SmartRefreshLayout.this.f33363ar, z);
                    }
                    if (a < Integer.MAX_VALUE) {
                        if (SmartRefreshLayout.this.f33384n || SmartRefreshLayout.this.f33349ad) {
                            if (SmartRefreshLayout.this.f33384n) {
                                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                                smartRefreshLayout.f33379i = smartRefreshLayout.f33381k;
                                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                                smartRefreshLayout2.f33374d = 0;
                                smartRefreshLayout2.f33384n = false;
                            }
                            long currentTimeMillis = System.currentTimeMillis();
                            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                            SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout3.f33380j, (SmartRefreshLayout.this.f33381k + SmartRefreshLayout.this.f33372b) - (SmartRefreshLayout.this.f33335a * 2), 0));
                            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                            SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout4.f33380j, SmartRefreshLayout.this.f33381k + SmartRefreshLayout.this.f33372b, 0));
                            if (SmartRefreshLayout.this.f33349ad) {
                                SmartRefreshLayout.this.f33348ac = 0;
                            }
                        }
                        if (SmartRefreshLayout.this.f33372b > 0) {
                            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
                            SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                            ValueAnimator a2 = smartRefreshLayout5.m5961a(0, a, smartRefreshLayout5.f33395y, SmartRefreshLayout.this.f33376f);
                            if (SmartRefreshLayout.this.f33325N) {
                                animatorUpdateListener = SmartRefreshLayout.this.f33365at.mo5754a(SmartRefreshLayout.this.f33372b);
                            }
                            if (a2 != null && animatorUpdateListener != null) {
                                a2.addUpdateListener(animatorUpdateListener);
                            }
                        } else if (SmartRefreshLayout.this.f33372b < 0) {
                            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                            smartRefreshLayout6.m5961a(0, a, smartRefreshLayout6.f33395y, SmartRefreshLayout.this.f33376f);
                        } else {
                            SmartRefreshLayout.this.f33368aw.mo5888a(0, false);
                            SmartRefreshLayout.this.m5932c();
                        }
                    }
                }
            }
        }, i <= 0 ? 1L : i);
        return this;
    }

    /* renamed from: d */
    public SmartRefreshLayout mo5842g(int i) {
        return mo5860b(i, true, false);
    }

    /* renamed from: v */
    public SmartRefreshLayout mo5819x(boolean z) {
        return mo5860b(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f33336aA))), (int) IjkMediaCodecInfo.f37905e) : 0, z, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$8 */
    /* loaded from: classes2.dex */
    public class RunnableC66808 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f33411a;

        /* renamed from: b */
        final /* synthetic */ boolean f33412b;

        RunnableC66808(boolean z, boolean z2) {
            this.f33411a = z;
            this.f33412b = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z = true;
            if (SmartRefreshLayout.this.f33370ay == RefreshState.Loading && SmartRefreshLayout.this.f33364as != null && SmartRefreshLayout.this.f33365at != null) {
                SmartRefreshLayout.this.mo5943a(RefreshState.LoadFinish);
                int a = SmartRefreshLayout.this.f33364as.mo5732a(SmartRefreshLayout.this, this.f33411a);
                if (SmartRefreshLayout.this.f33346aa != null && (SmartRefreshLayout.this.f33364as instanceof RefreshFooter)) {
                    SmartRefreshLayout.this.f33346aa.mo5815a((RefreshFooter) SmartRefreshLayout.this.f33364as, this.f33411a);
                }
                if (a < Integer.MAX_VALUE) {
                    if (!this.f33412b || !SmartRefreshLayout.this.f33318G || SmartRefreshLayout.this.f33372b >= 0 || !SmartRefreshLayout.this.f33365at.mo5742d()) {
                        z = false;
                    }
                    final int max = SmartRefreshLayout.this.f33372b - (z ? Math.max(SmartRefreshLayout.this.f33372b, -SmartRefreshLayout.this.f33355aj) : 0);
                    if (SmartRefreshLayout.this.f33384n || SmartRefreshLayout.this.f33349ad) {
                        if (SmartRefreshLayout.this.f33384n) {
                            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                            smartRefreshLayout.f33379i = smartRefreshLayout.f33381k;
                            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                            smartRefreshLayout2.f33384n = false;
                            smartRefreshLayout2.f33374d = smartRefreshLayout2.f33372b - max;
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                        float f = max;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout3.f33380j, SmartRefreshLayout.this.f33381k + f + (SmartRefreshLayout.this.f33335a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout4.f33380j, SmartRefreshLayout.this.f33381k + f, 0));
                        if (SmartRefreshLayout.this.f33349ad) {
                            SmartRefreshLayout.this.f33348ac = 0;
                        }
                    }
                    SmartRefreshLayout.this.postDelayed(new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ValueAnimator valueAnimator;
                            ValueAnimator.AnimatorUpdateListener a2 = (!SmartRefreshLayout.this.f33324M || max >= 0) ? null : SmartRefreshLayout.this.f33365at.mo5754a(SmartRefreshLayout.this.f33372b);
                            if (a2 != null) {
                                a2.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                            }
                            AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.8.1.1
                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationEnd(Animator animator) {
                                    SmartRefreshLayout.this.f33341aF = false;
                                    if (RunnableC66808.this.f33412b) {
                                        SmartRefreshLayout.this.mo5820w(true);
                                    }
                                    if (SmartRefreshLayout.this.f33370ay == RefreshState.LoadFinish) {
                                        SmartRefreshLayout.this.mo5943a(RefreshState.None);
                                    }
                                }
                            };
                            if (SmartRefreshLayout.this.f33372b > 0) {
                                valueAnimator = SmartRefreshLayout.this.f33368aw.mo5889a(0);
                            } else {
                                if (a2 != null || SmartRefreshLayout.this.f33372b == 0) {
                                    if (SmartRefreshLayout.this.f33345aM != null) {
                                        SmartRefreshLayout.this.f33345aM.cancel();
                                        SmartRefreshLayout.this.f33345aM = null;
                                    }
                                    SmartRefreshLayout.this.f33368aw.mo5888a(0, false);
                                    SmartRefreshLayout.this.m5932c();
                                } else if (!RunnableC66808.this.f33412b || !SmartRefreshLayout.this.f33318G) {
                                    valueAnimator = SmartRefreshLayout.this.f33368aw.mo5889a(0);
                                } else if (SmartRefreshLayout.this.f33372b >= (-SmartRefreshLayout.this.f33355aj)) {
                                    SmartRefreshLayout.this.mo5943a(RefreshState.None);
                                } else {
                                    valueAnimator = SmartRefreshLayout.this.f33368aw.mo5889a(-SmartRefreshLayout.this.f33355aj);
                                }
                                valueAnimator = null;
                            }
                            if (valueAnimator != null) {
                                valueAnimator.addListener(animatorListenerAdapter);
                            } else {
                                animatorListenerAdapter.onAnimationEnd(null);
                            }
                        }
                    }, SmartRefreshLayout.this.f33372b < 0 ? a : 0L);
                }
            } else if (this.f33412b) {
                SmartRefreshLayout.this.mo5820w(true);
            }
        }
    }

    /* renamed from: a */
    public SmartRefreshLayout mo5860b(int i, boolean z, boolean z2) {
        postDelayed(new RunnableC66808(z, z2), i <= 0 ? 1L : i);
        return this;
    }

    /* renamed from: i */
    public SmartRefreshLayout mo5830o() {
        return mo5860b(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f33336aA))), (int) IjkMediaCodecInfo.f37905e), true, true);
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
    /* renamed from: j */
    public RefreshLayout mo5839j() {
        if (this.f33370ay == RefreshState.Refreshing) {
            mo5826q();
        } else if (this.f33370ay == RefreshState.Loading) {
            mo5828p();
        } else if (this.f33372b != 0) {
            m5961a(0, 0, this.f33395y, this.f33376f);
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
    /* renamed from: k */
    public boolean mo5838k() {
        int i = this.f33367av == null ? 400 : 0;
        int i2 = this.f33376f;
        int i3 = this.f33353ah;
        float f = ((this.f33359an / 2.0f) + 0.5f) * i3 * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return mo5863a(i, i2, f / i3, false);
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
    @Deprecated
    /* renamed from: e */
    public boolean mo5845e(int i) {
        int i2 = this.f33376f;
        int i3 = this.f33353ah;
        float f = ((this.f33359an / 2.0f) + 0.5f) * i3 * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return mo5863a(i, i2, f / i3, false);
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
    /* renamed from: l */
    public boolean mo5837l() {
        int i = this.f33367av == null ? 400 : 0;
        int i2 = this.f33376f;
        int i3 = this.f33353ah;
        float f = ((this.f33359an / 2.0f) + 0.5f) * i3 * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return mo5863a(i, i2, f / i3, true);
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
    /* renamed from: a */
    public boolean mo5863a(int i, final int i2, final float f, final boolean z) {
        if (this.f33370ay != RefreshState.None || !m5941a(this.f33312A)) {
            return false;
        }
        Runnable runnable = new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.9
            @Override // java.lang.Runnable
            public void run() {
                if (SmartRefreshLayout.this.f33345aM != null) {
                    SmartRefreshLayout.this.f33345aM.cancel();
                }
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f33345aM = ValueAnimator.ofInt(smartRefreshLayout.f33372b, (int) (SmartRefreshLayout.this.f33353ah * f));
                SmartRefreshLayout.this.f33345aM.setDuration(i2);
                SmartRefreshLayout.this.f33345aM.setInterpolator(new DecelerateInterpolator());
                SmartRefreshLayout.this.f33345aM.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.9.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        SmartRefreshLayout.this.f33368aw.mo5888a(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                    }
                });
                SmartRefreshLayout.this.f33345aM.addListener(new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.9.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        SmartRefreshLayout.this.f33380j = smartRefreshLayout2.getMeasuredWidth() / 2;
                        SmartRefreshLayout.this.f33368aw.mo5884a(RefreshState.PullDownToRefresh);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        SmartRefreshLayout.this.f33345aM = null;
                        if (z) {
                            if (SmartRefreshLayout.this.f33370ay == RefreshState.ReleaseToRefresh) {
                                SmartRefreshLayout.this.f33368aw.mo5884a(RefreshState.PullDownToRefresh);
                            }
                        } else if (SmartRefreshLayout.this.f33370ay != RefreshState.ReleaseToRefresh) {
                            SmartRefreshLayout.this.f33368aw.mo5884a(RefreshState.ReleaseToRefresh);
                        }
                        SmartRefreshLayout.this.m5927d();
                    }
                });
                SmartRefreshLayout.this.f33345aM.start();
            }
        };
        if (i > 0) {
            postDelayed(runnable, i);
            return true;
        }
        runnable.run();
        return true;
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
    /* renamed from: m */
    public boolean mo5835m() {
        int i = this.f33376f;
        int i2 = this.f33355aj;
        float f = i2 * ((this.f33360ao / 2.0f) + 0.5f) * 1.0f;
        if (i2 == 0) {
            i2 = 1;
        }
        return mo5862b(0, i, f / i2, false);
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
    @Deprecated
    /* renamed from: f */
    public boolean mo5843f(int i) {
        int i2 = this.f33376f;
        int i3 = this.f33355aj;
        float f = i3 * ((this.f33360ao / 2.0f) + 0.5f) * 1.0f;
        if (i3 == 0) {
            i3 = 1;
        }
        return mo5862b(i, i2, f / i3, false);
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
    /* renamed from: n */
    public boolean mo5833n() {
        int i = this.f33376f;
        int i2 = this.f33355aj;
        float f = i2 * ((this.f33360ao / 2.0f) + 0.5f) * 1.0f;
        if (i2 == 0) {
            i2 = 1;
        }
        return mo5862b(0, i, f / i2, true);
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshLayout
    /* renamed from: b */
    public boolean mo5862b(int i, final int i2, final float f, final boolean z) {
        if (this.f33370ay != RefreshState.None || !m5941a(this.f33313B) || this.f33329R) {
            return false;
        }
        Runnable runnable = new Runnable() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.10
            @Override // java.lang.Runnable
            public void run() {
                if (SmartRefreshLayout.this.f33345aM != null) {
                    SmartRefreshLayout.this.f33345aM.cancel();
                }
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f33345aM = ValueAnimator.ofInt(smartRefreshLayout.f33372b, -((int) (SmartRefreshLayout.this.f33355aj * f)));
                SmartRefreshLayout.this.f33345aM.setDuration(i2);
                SmartRefreshLayout.this.f33345aM.setInterpolator(new DecelerateInterpolator());
                SmartRefreshLayout.this.f33345aM.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.10.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        SmartRefreshLayout.this.f33368aw.mo5888a(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                    }
                });
                SmartRefreshLayout.this.f33345aM.addListener(new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.10.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        SmartRefreshLayout.this.f33380j = smartRefreshLayout2.getMeasuredWidth() / 2;
                        SmartRefreshLayout.this.f33368aw.mo5884a(RefreshState.PullUpToLoad);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        SmartRefreshLayout.this.f33345aM = null;
                        if (z) {
                            if (SmartRefreshLayout.this.f33370ay == RefreshState.ReleaseToLoad) {
                                SmartRefreshLayout.this.f33368aw.mo5884a(RefreshState.PullUpToLoad);
                            }
                        } else if (SmartRefreshLayout.this.f33370ay != RefreshState.ReleaseToLoad) {
                            SmartRefreshLayout.this.f33368aw.mo5884a(RefreshState.ReleaseToLoad);
                        }
                        if (SmartRefreshLayout.this.f33322K) {
                            SmartRefreshLayout.this.f33322K = false;
                            SmartRefreshLayout.this.m5927d();
                            SmartRefreshLayout.this.f33322K = true;
                            return;
                        }
                        SmartRefreshLayout.this.m5927d();
                    }
                });
                SmartRefreshLayout.this.f33345aM.start();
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
        f33310aH = bVar;
    }

    public static void setDefaultRefreshFooterCreator(@NonNull DefaultRefreshFooterCreator aVar) {
        f33309aG = aVar;
    }

    public static void setDefaultRefreshInitializer(@NonNull DefaultRefreshInitializer cVar) {
        f33311aI = cVar;
    }

    /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$c */
    /* loaded from: classes2.dex */
    public class C6688c implements RefreshKernel {
        public C6688c() {
        }

        @Override // com.scwang.smartrefresh.layout.p317a.RefreshKernel
        @NonNull
        /* renamed from: a */
        public RefreshLayout mo5890a() {
            return SmartRefreshLayout.this;
        }

        @Override // com.scwang.smartrefresh.layout.p317a.RefreshKernel
        @NonNull
        /* renamed from: b */
        public RefreshContent mo5882b() {
            return SmartRefreshLayout.this.f33365at;
        }

        @Override // com.scwang.smartrefresh.layout.p317a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo5884a(@NonNull RefreshState refreshState) {
            switch (refreshState) {
                case None:
                    SmartRefreshLayout.this.m5932c();
                    return null;
                case PullDownToRefresh:
                    if (!SmartRefreshLayout.this.f33370ay.isOpening) {
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        if (smartRefreshLayout.m5941a(smartRefreshLayout.f33312A)) {
                            SmartRefreshLayout.this.mo5943a(RefreshState.PullDownToRefresh);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullDownToRefresh);
                    return null;
                case PullUpToLoad:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout2.m5941a(smartRefreshLayout2.f33313B) || SmartRefreshLayout.this.f33370ay.isOpening || SmartRefreshLayout.this.f33370ay.isFinishing || (SmartRefreshLayout.this.f33329R && SmartRefreshLayout.this.f33318G)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullUpToLoad);
                        return null;
                    }
                    SmartRefreshLayout.this.mo5943a(RefreshState.PullUpToLoad);
                    return null;
                case PullDownCanceled:
                    if (!SmartRefreshLayout.this.f33370ay.isOpening) {
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                        if (smartRefreshLayout3.m5941a(smartRefreshLayout3.f33312A)) {
                            SmartRefreshLayout.this.mo5943a(RefreshState.PullDownCanceled);
                            SmartRefreshLayout.this.m5932c();
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullDownCanceled);
                    return null;
                case PullUpCanceled:
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout4.m5941a(smartRefreshLayout4.f33313B) || SmartRefreshLayout.this.f33370ay.isOpening || (SmartRefreshLayout.this.f33329R && SmartRefreshLayout.this.f33318G)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullUpCanceled);
                        return null;
                    }
                    SmartRefreshLayout.this.mo5943a(RefreshState.PullUpCanceled);
                    SmartRefreshLayout.this.m5932c();
                    return null;
                case ReleaseToRefresh:
                    if (!SmartRefreshLayout.this.f33370ay.isOpening) {
                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                        if (smartRefreshLayout5.m5941a(smartRefreshLayout5.f33312A)) {
                            SmartRefreshLayout.this.mo5943a(RefreshState.ReleaseToRefresh);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToRefresh);
                    return null;
                case ReleaseToLoad:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout6.m5941a(smartRefreshLayout6.f33313B) || SmartRefreshLayout.this.f33370ay.isOpening || SmartRefreshLayout.this.f33370ay.isFinishing || (SmartRefreshLayout.this.f33329R && SmartRefreshLayout.this.f33318G)) {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToLoad);
                        return null;
                    }
                    SmartRefreshLayout.this.mo5943a(RefreshState.ReleaseToLoad);
                    return null;
                case ReleaseToTwoLevel:
                    if (!SmartRefreshLayout.this.f33370ay.isOpening) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (smartRefreshLayout7.m5941a(smartRefreshLayout7.f33312A)) {
                            SmartRefreshLayout.this.mo5943a(RefreshState.ReleaseToTwoLevel);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToTwoLevel);
                    return null;
                case RefreshReleased:
                    if (!SmartRefreshLayout.this.f33370ay.isOpening) {
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        if (smartRefreshLayout8.m5941a(smartRefreshLayout8.f33312A)) {
                            SmartRefreshLayout.this.mo5943a(RefreshState.RefreshReleased);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
                    return null;
                case LoadReleased:
                    if (!SmartRefreshLayout.this.f33370ay.isOpening) {
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        if (smartRefreshLayout9.m5941a(smartRefreshLayout9.f33313B)) {
                            SmartRefreshLayout.this.mo5943a(RefreshState.LoadReleased);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.LoadReleased);
                    return null;
                case Refreshing:
                    SmartRefreshLayout.this.m5938b();
                    return null;
                case Loading:
                    SmartRefreshLayout.this.m5964a();
                    return null;
                case RefreshFinish:
                    if (SmartRefreshLayout.this.f33370ay != RefreshState.Refreshing) {
                        return null;
                    }
                    SmartRefreshLayout.this.mo5943a(RefreshState.RefreshFinish);
                    return null;
                case LoadFinish:
                    if (SmartRefreshLayout.this.f33370ay != RefreshState.Loading) {
                        return null;
                    }
                    SmartRefreshLayout.this.mo5943a(RefreshState.LoadFinish);
                    return null;
                case TwoLevelReleased:
                    SmartRefreshLayout.this.mo5943a(RefreshState.TwoLevelReleased);
                    return null;
                case TwoLevelFinish:
                    SmartRefreshLayout.this.mo5943a(RefreshState.TwoLevelFinish);
                    return null;
                case TwoLevel:
                    SmartRefreshLayout.this.mo5943a(RefreshState.TwoLevel);
                    return null;
                default:
                    return null;
            }
        }

        @Override // com.scwang.smartrefresh.layout.p317a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo5883a(boolean z) {
            if (z) {
                AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.scwang.smartrefresh.layout.SmartRefreshLayout.c.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        SmartRefreshLayout.this.f33368aw.mo5884a(RefreshState.TwoLevel);
                    }
                };
                ValueAnimator a = mo5889a(SmartRefreshLayout.this.getMeasuredHeight());
                if (a == null || a != SmartRefreshLayout.this.f33345aM) {
                    animatorListenerAdapter.onAnimationEnd(null);
                } else {
                    a.setDuration(SmartRefreshLayout.this.f33375e);
                    a.addListener(animatorListenerAdapter);
                }
            } else if (mo5889a(0) == null) {
                SmartRefreshLayout.this.mo5943a(RefreshState.None);
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p317a.RefreshKernel
        /* renamed from: c */
        public RefreshKernel mo5879c() {
            if (SmartRefreshLayout.this.f33370ay == RefreshState.TwoLevel) {
                SmartRefreshLayout.this.f33368aw.mo5884a(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.f33372b == 0) {
                    mo5888a(0, false);
                    SmartRefreshLayout.this.mo5943a(RefreshState.None);
                } else {
                    mo5889a(0).setDuration(SmartRefreshLayout.this.f33375e);
                }
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p317a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo5888a(int i, boolean z) {
            if (SmartRefreshLayout.this.f33372b == i && ((SmartRefreshLayout.this.f33363ar == null || !SmartRefreshLayout.this.f33363ar.mo5739a()) && (SmartRefreshLayout.this.f33364as == null || !SmartRefreshLayout.this.f33364as.mo5739a()))) {
                return this;
            }
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            int i2 = smartRefreshLayout.f33372b;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            smartRefreshLayout2.f33372b = i;
            if (z && (smartRefreshLayout2.f33371az.isDragging || SmartRefreshLayout.this.f33371az.isOpening)) {
                if (SmartRefreshLayout.this.f33372b > SmartRefreshLayout.this.f33353ah * SmartRefreshLayout.this.f33361ap) {
                    if (SmartRefreshLayout.this.f33370ay != RefreshState.ReleaseToTwoLevel) {
                        SmartRefreshLayout.this.f33368aw.mo5884a(RefreshState.ReleaseToRefresh);
                    }
                } else if ((-SmartRefreshLayout.this.f33372b) > SmartRefreshLayout.this.f33355aj * SmartRefreshLayout.this.f33362aq && !SmartRefreshLayout.this.f33329R) {
                    SmartRefreshLayout.this.f33368aw.mo5884a(RefreshState.ReleaseToLoad);
                } else if (SmartRefreshLayout.this.f33372b < 0 && !SmartRefreshLayout.this.f33329R) {
                    SmartRefreshLayout.this.f33368aw.mo5884a(RefreshState.PullUpToLoad);
                } else if (SmartRefreshLayout.this.f33372b > 0) {
                    SmartRefreshLayout.this.f33368aw.mo5884a(RefreshState.PullDownToRefresh);
                }
            }
            int i3 = 1;
            if (SmartRefreshLayout.this.f33365at != null) {
                Integer num = null;
                if (i >= 0 && SmartRefreshLayout.this.f33363ar != null) {
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.m5940a(smartRefreshLayout3.f33316E, SmartRefreshLayout.this.f33363ar)) {
                        num = Integer.valueOf(i);
                    } else if (i2 < 0) {
                        num = 0;
                    }
                }
                if (i <= 0 && SmartRefreshLayout.this.f33364as != null) {
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (smartRefreshLayout4.m5940a(smartRefreshLayout4.f33317F, SmartRefreshLayout.this.f33364as)) {
                        num = Integer.valueOf(i);
                    } else if (i2 > 0) {
                        num = 0;
                    }
                }
                if (num != null) {
                    SmartRefreshLayout.this.f33365at.mo5753a(num.intValue(), SmartRefreshLayout.this.f33388r, SmartRefreshLayout.this.f33389s);
                    boolean z2 = (SmartRefreshLayout.this.f33314C && SmartRefreshLayout.this.f33363ar != null && SmartRefreshLayout.this.f33363ar.getSpinnerStyle() == SpinnerStyle.FixedBehind) || SmartRefreshLayout.this.f33337aB != 0;
                    boolean z3 = (SmartRefreshLayout.this.f33315D && SmartRefreshLayout.this.f33364as != null && SmartRefreshLayout.this.f33364as.getSpinnerStyle() == SpinnerStyle.FixedBehind) || SmartRefreshLayout.this.f33338aC != 0;
                    if ((z2 && (num.intValue() >= 0 || i2 > 0)) || (z3 && (num.intValue() <= 0 || i2 < 0))) {
                        smartRefreshLayout.invalidate();
                    }
                }
            }
            if ((i >= 0 || i2 > 0) && SmartRefreshLayout.this.f33363ar != null) {
                int max = Math.max(i, 0);
                int i4 = SmartRefreshLayout.this.f33353ah;
                int i5 = (int) (SmartRefreshLayout.this.f33353ah * SmartRefreshLayout.this.f33359an);
                float f = (max * 1.0f) / (SmartRefreshLayout.this.f33353ah == 0 ? 1 : SmartRefreshLayout.this.f33353ah);
                SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                if (smartRefreshLayout5.m5941a(smartRefreshLayout5.f33312A) || (SmartRefreshLayout.this.f33370ay == RefreshState.RefreshFinish && !z)) {
                    if (i2 != SmartRefreshLayout.this.f33372b) {
                        if (SmartRefreshLayout.this.f33363ar.getSpinnerStyle() == SpinnerStyle.Translate) {
                            SmartRefreshLayout.this.f33363ar.getView().setTranslationY(SmartRefreshLayout.this.f33372b);
                            if (!(SmartRefreshLayout.this.f33337aB == 0 || SmartRefreshLayout.this.f33366au == null)) {
                                SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                                if (!smartRefreshLayout6.m5940a(smartRefreshLayout6.f33316E, SmartRefreshLayout.this.f33363ar)) {
                                    smartRefreshLayout.invalidate();
                                }
                            }
                        } else if (SmartRefreshLayout.this.f33363ar.getSpinnerStyle() == SpinnerStyle.Scale) {
                            SmartRefreshLayout.this.f33363ar.getView().requestLayout();
                        }
                        SmartRefreshLayout.this.f33363ar.mo5736a(z, f, max, i4, i5);
                    }
                    if (z && SmartRefreshLayout.this.f33363ar.mo5739a()) {
                        int i6 = (int) SmartRefreshLayout.this.f33380j;
                        int width = smartRefreshLayout.getWidth();
                        SmartRefreshLayout.this.f33363ar.mo5738a(SmartRefreshLayout.this.f33380j / (width == 0 ? 1 : width), i6, width);
                    }
                }
                if (!(i2 == SmartRefreshLayout.this.f33372b || SmartRefreshLayout.this.f33346aa == null || !(SmartRefreshLayout.this.f33363ar instanceof RefreshHeader))) {
                    SmartRefreshLayout.this.f33346aa.mo5811a((RefreshHeader) SmartRefreshLayout.this.f33363ar, z, f, max, i4, i5);
                }
            }
            if ((i <= 0 || i2 < 0) && SmartRefreshLayout.this.f33364as != null) {
                int i7 = -Math.min(i, 0);
                int i8 = SmartRefreshLayout.this.f33355aj;
                int i9 = (int) (SmartRefreshLayout.this.f33355aj * SmartRefreshLayout.this.f33360ao);
                float f2 = (i7 * 1.0f) / (SmartRefreshLayout.this.f33355aj == 0 ? 1 : SmartRefreshLayout.this.f33355aj);
                SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                if (smartRefreshLayout7.m5941a(smartRefreshLayout7.f33313B) || (SmartRefreshLayout.this.f33370ay == RefreshState.LoadFinish && !z)) {
                    if (i2 != SmartRefreshLayout.this.f33372b) {
                        if (SmartRefreshLayout.this.f33364as.getSpinnerStyle() == SpinnerStyle.Translate) {
                            SmartRefreshLayout.this.f33364as.getView().setTranslationY(SmartRefreshLayout.this.f33372b);
                            if (!(SmartRefreshLayout.this.f33338aC == 0 || SmartRefreshLayout.this.f33366au == null)) {
                                SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                                if (!smartRefreshLayout8.m5940a(smartRefreshLayout8.f33317F, SmartRefreshLayout.this.f33364as)) {
                                    smartRefreshLayout.invalidate();
                                }
                            }
                        } else if (SmartRefreshLayout.this.f33364as.getSpinnerStyle() == SpinnerStyle.Scale) {
                            SmartRefreshLayout.this.f33364as.getView().requestLayout();
                        }
                        SmartRefreshLayout.this.f33364as.mo5736a(z, f2, i7, i8, i9);
                    }
                    if (z && SmartRefreshLayout.this.f33364as.mo5739a()) {
                        int i10 = (int) SmartRefreshLayout.this.f33380j;
                        int width2 = smartRefreshLayout.getWidth();
                        float f3 = SmartRefreshLayout.this.f33380j;
                        if (width2 != 0) {
                            i3 = width2;
                        }
                        SmartRefreshLayout.this.f33364as.mo5738a(f3 / i3, i10, width2);
                    }
                }
                if (!(i2 == SmartRefreshLayout.this.f33372b || SmartRefreshLayout.this.f33346aa == null || !(SmartRefreshLayout.this.f33364as instanceof RefreshFooter))) {
                    SmartRefreshLayout.this.f33346aa.mo5814a((RefreshFooter) SmartRefreshLayout.this.f33364as, z, f2, i7, i8, i9);
                }
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p317a.RefreshKernel
        /* renamed from: a */
        public ValueAnimator mo5889a(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.m5961a(i, 0, smartRefreshLayout.f33395y, SmartRefreshLayout.this.f33376f);
        }

        @Override // com.scwang.smartrefresh.layout.p317a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo5886a(@NonNull RefreshInternal hVar, int i) {
            if (SmartRefreshLayout.this.f33366au == null && i != 0) {
                SmartRefreshLayout.this.f33366au = new Paint();
            }
            if (hVar.equals(SmartRefreshLayout.this.f33363ar)) {
                SmartRefreshLayout.this.f33337aB = i;
            } else if (hVar.equals(SmartRefreshLayout.this.f33364as)) {
                SmartRefreshLayout.this.f33338aC = i;
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p317a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo5885a(@NonNull RefreshInternal hVar, boolean z) {
            if (hVar.equals(SmartRefreshLayout.this.f33363ar)) {
                SmartRefreshLayout.this.f33339aD = z;
            } else if (hVar.equals(SmartRefreshLayout.this.f33364as)) {
                SmartRefreshLayout.this.f33340aE = z;
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p317a.RefreshKernel
        /* renamed from: b */
        public RefreshKernel mo5880b(@NonNull RefreshInternal hVar, boolean z) {
            if (hVar.equals(SmartRefreshLayout.this.f33363ar)) {
                if (!SmartRefreshLayout.this.f33331T) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f33331T = true;
                    smartRefreshLayout.f33316E = z;
                }
            } else if (hVar.equals(SmartRefreshLayout.this.f33364as) && !SmartRefreshLayout.this.f33332U) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                smartRefreshLayout2.f33332U = true;
                smartRefreshLayout2.f33317F = z;
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p317a.RefreshKernel
        /* renamed from: a */
        public RefreshKernel mo5887a(@NonNull RefreshInternal hVar) {
            if (hVar.equals(SmartRefreshLayout.this.f33363ar)) {
                if (SmartRefreshLayout.this.f33354ai.notified) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f33354ai = smartRefreshLayout.f33354ai.unNotify();
                }
            } else if (hVar.equals(SmartRefreshLayout.this.f33364as) && SmartRefreshLayout.this.f33356ak.notified) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                smartRefreshLayout2.f33356ak = smartRefreshLayout2.f33356ak.unNotify();
            }
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.p317a.RefreshKernel
        /* renamed from: b */
        public RefreshKernel mo5881b(int i) {
            SmartRefreshLayout.this.f33375e = i;
            return this;
        }
    }

    @Override // android.view.View
    public boolean post(@NonNull Runnable runnable) {
        Handler handler = this.f33367av;
        if (handler != null) {
            return handler.post(new DelayedRunnable(runnable, 0L));
        }
        List<DelayedRunnable> list = this.f33369ax;
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f33369ax = list;
        this.f33369ax.add(new DelayedRunnable(runnable, 0L));
        return false;
    }

    @Override // android.view.View
    public boolean postDelayed(@NonNull Runnable runnable, long j) {
        if (j == 0) {
            new DelayedRunnable(runnable, 0L).run();
            return true;
        }
        Handler handler = this.f33367av;
        if (handler != null) {
            return handler.postDelayed(new DelayedRunnable(runnable, 0L), j);
        }
        List<DelayedRunnable> list = this.f33369ax;
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f33369ax = list;
        this.f33369ax.add(new DelayedRunnable(runnable, j));
        return false;
    }
}
