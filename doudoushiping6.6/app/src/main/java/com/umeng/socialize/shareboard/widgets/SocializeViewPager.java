package com.umeng.socialize.shareboard.widgets;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.umeng.socialize.shareboard.widgets.C16479e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes5.dex */
public class SocializeViewPager extends ViewGroup {

    /* renamed from: a */
    public static final int f51613a = 0;

    /* renamed from: b */
    public static final int f51616b = 1;

    /* renamed from: c */
    public static final int f51617c = 2;

    /* renamed from: e */
    private static final String f51619e = "ViewPager";

    /* renamed from: k */
    private static final int f51620k = -1;

    /* renamed from: p */
    private static final int f51621p = 2;

    /* renamed from: t */
    private static final int f51622t = 400;

    /* renamed from: u */
    private static final int f51623u = 25;

    /* renamed from: w */
    private static final int f51624w = 600;

    /* renamed from: x */
    private static final int f51625x = 1;

    /* renamed from: y */
    private static final int f51626y = 16;

    /* renamed from: z */
    private static final int f51627z = 1;

    /* renamed from: D */
    private int f51631D;

    /* renamed from: E */
    private AbstractC16473c f51632E;

    /* renamed from: F */
    private C16466b f51633F;

    /* renamed from: G */
    private int f51634G;

    /* renamed from: H */
    private boolean f51635H;

    /* renamed from: I */
    private boolean f51636I;

    /* renamed from: M */
    private int f51640M;

    /* renamed from: N */
    private int f51641N;

    /* renamed from: O */
    private float f51642O;

    /* renamed from: P */
    private float f51643P;

    /* renamed from: Q */
    private boolean f51644Q;

    /* renamed from: R */
    private List<OnPageChangeListener> f51645R;

    /* renamed from: S */
    private boolean f51646S;

    /* renamed from: T */
    private boolean f51647T;

    /* renamed from: U */
    private Scroller f51648U;

    /* renamed from: f */
    private float f51652f;

    /* renamed from: g */
    private float f51653g;

    /* renamed from: h */
    private float f51654h;

    /* renamed from: i */
    private float f51655i;

    /* renamed from: l */
    private VelocityTracker f51657l;

    /* renamed from: m */
    private int f51658m;

    /* renamed from: n */
    private int f51659n;

    /* renamed from: o */
    private int f51660o;

    /* renamed from: q */
    private int f51661q;

    /* renamed from: r */
    private boolean f51662r;

    /* renamed from: s */
    private boolean f51663s;

    /* renamed from: v */
    private int f51664v;

    /* renamed from: ab */
    private static final Comparator<C16465a> f51614ab = new Comparator<C16465a>() { // from class: com.umeng.socialize.shareboard.widgets.SocializeViewPager.2
        /* renamed from: a */
        public int compare(C16465a aVar, C16465a aVar2) {
            return aVar.f51674b - aVar2.f51674b;
        }
    };

    /* renamed from: ac */
    private static final Interpolator f51615ac = new Interpolator() { // from class: com.umeng.socialize.shareboard.widgets.SocializeViewPager.3
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: d */
    static final int[] f51618d = {16842931};

    /* renamed from: j */
    private int f51656j = -1;

    /* renamed from: A */
    private int f51628A = 1;

    /* renamed from: B */
    private List<C16465a> f51629B = new ArrayList();

    /* renamed from: C */
    private final C16465a f51630C = new C16465a();

    /* renamed from: J */
    private int f51637J = -1;

    /* renamed from: K */
    private Parcelable f51638K = null;

    /* renamed from: L */
    private ClassLoader f51639L = null;

    /* renamed from: V */
    private final Rect f51649V = new Rect();

    /* renamed from: W */
    private final Runnable f51650W = new Runnable() { // from class: com.umeng.socialize.shareboard.widgets.SocializeViewPager.1
        @Override // java.lang.Runnable
        public void run() {
            SocializeViewPager.this.setScrollState(0);
            SocializeViewPager.this.m22690i();
        }
    };

    /* renamed from: aa */
    private int f51651aa = 0;

    /* loaded from: classes5.dex */
    public interface OnPageChangeListener {
        /* renamed from: a */
        void mo22687a(int i);

        /* renamed from: a */
        void mo22686a(int i, float f, int i2);

        /* renamed from: b */
        void mo22685b(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.socialize.shareboard.widgets.SocializeViewPager$a */
    /* loaded from: classes5.dex */
    public static class C16465a {

        /* renamed from: a */
        Object f51673a;

        /* renamed from: b */
        int f51674b;

        /* renamed from: c */
        boolean f51675c;

        /* renamed from: d */
        float f51676d;

        C16465a() {
        }
    }

    public SocializeViewPager(Context context) {
        super(context);
        m22694f();
    }

    public SocializeViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m22694f();
    }

    public SocializeViewPager(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m22694f();
    }

    @TargetApi(21)
    public SocializeViewPager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m22694f();
    }

    /* renamed from: f */
    private void m22694f() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f51648U = new Scroller(context, f51615ac);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f51661q = viewConfiguration.getScaledPagingTouchSlop();
        this.f51658m = (int) (400.0f * f);
        this.f51659n = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f51660o = (int) (2.0f * f);
        this.f51664v = (int) (25.0f * f);
        this.f51640M = (int) (f * 16.0f);
        C16479e.m22652a(this, new C16479e.AbstractC16494l() { // from class: com.umeng.socialize.shareboard.widgets.SocializeViewPager.4
            @Override // com.umeng.socialize.shareboard.widgets.C16479e.AbstractC16494l
            /* renamed from: a */
            public C16497f mo22645a(View view, C16497f fVar) {
                C16497f a = C16479e.m22651a(view, fVar);
                if (a.m22627g()) {
                    return a;
                }
                Rect rect = SocializeViewPager.this.f51649V;
                rect.left = a.m22637a();
                rect.top = a.m22632b();
                rect.right = a.m22631c();
                rect.bottom = a.m22630d();
                int childCount = SocializeViewPager.this.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    C16497f b = C16479e.m22649b(SocializeViewPager.this.getChildAt(i), a);
                    rect.left = Math.min(b.m22637a(), rect.left);
                    rect.top = Math.min(b.m22632b(), rect.top);
                    rect.right = Math.min(b.m22631c(), rect.right);
                    rect.bottom = Math.min(b.m22630d(), rect.bottom);
                }
                return a.m22636a(rect.left, rect.top, rect.right, rect.bottom);
            }
        });
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            m22692g();
            return false;
        }
        if (action != 0) {
            if (this.f51662r) {
                return true;
            }
            if (this.f51663s) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f51654h = x;
            this.f51652f = x;
            float y = motionEvent.getY();
            this.f51655i = y;
            this.f51653g = y;
            this.f51656j = motionEvent.getPointerId(0);
            this.f51663s = false;
            this.f51647T = true;
            this.f51648U.computeScrollOffset();
            if (this.f51651aa != 2 || Math.abs(this.f51648U.getFinalX() - this.f51648U.getCurrX()) <= this.f51660o) {
                m22701b(false);
                this.f51662r = false;
            } else {
                this.f51648U.abortAnimation();
                this.f51635H = false;
                m22690i();
                this.f51662r = true;
                m22709a(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f51656j;
            if (i != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(findPointerIndex);
                float f = x2 - this.f51652f;
                float abs = Math.abs(f);
                float y2 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.f51655i);
                if (f == 0.0f || m22728a(this.f51652f, f) || !m22713a(this, false, (int) f, (int) x2, (int) y2)) {
                    if (abs > this.f51661q && abs * 0.5f > abs2) {
                        this.f51662r = true;
                        m22709a(true);
                        setScrollState(1);
                        this.f51652f = f > 0.0f ? this.f51654h + this.f51661q : this.f51654h - this.f51661q;
                        this.f51653g = y2;
                    } else if (abs2 > this.f51661q) {
                        this.f51663s = true;
                    }
                    if (this.f51662r && m22707b(x2)) {
                        C16479e.m22654a(this);
                    }
                } else {
                    this.f51652f = x2;
                    this.f51653g = y2;
                    this.f51663s = true;
                    return false;
                }
            }
        } else if (action == 6) {
            m22715a(motionEvent);
        }
        if (this.f51657l == null) {
            this.f51657l = VelocityTracker.obtain();
        }
        this.f51657l.addMovement(motionEvent);
        return this.f51662r;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC16473c cVar;
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (cVar = this.f51632E) == null || cVar.mo22677a() == 0) {
            return false;
        }
        if (this.f51657l == null) {
            this.f51657l = VelocityTracker.obtain();
        }
        this.f51657l.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f51648U.abortAnimation();
            this.f51635H = false;
            m22690i();
            float x = motionEvent.getX();
            this.f51654h = x;
            this.f51652f = x;
            float y = motionEvent.getY();
            this.f51655i = y;
            this.f51653g = y;
            this.f51656j = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.f51662r) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f51656j);
                    if (findPointerIndex == -1) {
                        z = m22692g();
                    } else {
                        float x2 = motionEvent.getX(findPointerIndex);
                        float abs = Math.abs(x2 - this.f51652f);
                        float y2 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y2 - this.f51653g);
                        if (abs > this.f51661q && abs > abs2) {
                            this.f51662r = true;
                            m22709a(true);
                            float f = this.f51654h;
                            this.f51652f = x2 - f > 0.0f ? f + this.f51661q : f - this.f51661q;
                            this.f51653g = y2;
                            setScrollState(1);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                if (this.f51662r) {
                    z = false | m22707b(motionEvent.getX(motionEvent.findPointerIndex(this.f51656j)));
                }
            } else if (action != 3) {
                if (action == 5) {
                    int a = C16472b.m22678a(motionEvent);
                    this.f51652f = motionEvent.getX(a);
                    this.f51656j = motionEvent.getPointerId(a);
                } else if (action == 6) {
                    m22715a(motionEvent);
                    this.f51652f = motionEvent.getX(motionEvent.findPointerIndex(this.f51656j));
                }
            } else if (this.f51662r) {
                m22721a(this.f51631D, true, 0, false);
                z = m22692g();
            }
        } else if (this.f51662r) {
            VelocityTracker velocityTracker = this.f51657l;
            velocityTracker.computeCurrentVelocity(1000, this.f51659n);
            int a2 = (int) C16474d.m22656a(velocityTracker, this.f51656j);
            this.f51635H = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            C16465a j = m22689j();
            m22719a(m22725a(j.f51674b, ((scrollX / clientWidth) - j.f51676d) / 1.0f, a2, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.f51656j)) - this.f51654h)), true, true, a2);
            z = m22692g();
        }
        if (z) {
            C16479e.m22654a(this);
        }
        return true;
    }

    /* renamed from: g */
    private boolean m22692g() {
        this.f51656j = -1;
        m22691h();
        return true;
    }

    /* renamed from: h */
    private void m22691h() {
        this.f51662r = false;
        this.f51663s = false;
        VelocityTracker velocityTracker = this.f51657l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f51657l = null;
        }
    }

    /* renamed from: a */
    private boolean m22728a(float f, float f2) {
        return (f < ((float) this.f51641N) && f2 > 0.0f) || (f > ((float) (getWidth() - this.f51641N)) && f2 < 0.0f);
    }

    /* renamed from: a */
    protected boolean m22713a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && m22713a(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && C16479e.m22653a(view, -i);
    }

    /* renamed from: a */
    private void m22709a(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: b */
    private boolean m22707b(float f) {
        boolean z;
        float f2 = this.f51652f - f;
        this.f51652f = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.f51642O * clientWidth;
        float f4 = this.f51643P * clientWidth;
        C16465a aVar = this.f51629B.get(0);
        List<C16465a> list = this.f51629B;
        boolean z2 = true;
        C16465a aVar2 = list.get(list.size() - 1);
        if (aVar.f51674b != 0) {
            f3 = aVar.f51676d * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (aVar2.f51674b != this.f51632E.mo22677a() - 1) {
            f4 = aVar2.f51676d * clientWidth;
            z2 = false;
        }
        if (scrollX < f3) {
            scrollX = f3;
        } else if (scrollX > f4) {
            scrollX = f4;
            z = z2;
        } else {
            z = false;
        }
        int i = (int) scrollX;
        this.f51652f += scrollX - i;
        scrollTo(i, getScrollY());
        m22697d(i);
        return z;
    }

    /* renamed from: a */
    private void m22715a(MotionEvent motionEvent) {
        int a = C16472b.m22678a(motionEvent);
        if (motionEvent.getPointerId(a) == this.f51656j) {
            int i = a == 0 ? 1 : 0;
            this.f51652f = motionEvent.getX(i);
            this.f51656j = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f51657l;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: a */
    private int m22725a(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f51664v || Math.abs(i2) <= this.f51658m) {
            i += (int) (f + (i >= this.f51631D ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f51629B.size() <= 0) {
            return i;
        }
        List<C16465a> list = this.f51629B;
        return Math.max(this.f51629B.get(0).f51674b, Math.min(i, list.get(list.size() - 1).f51674b));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f51636I = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f51650W);
        Scroller scroller = this.f51648U;
        if (scroller != null && !scroller.isFinished()) {
            this.f51648U.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        LayoutParams layoutParams;
        setMeasuredDimension(getDefaultSize(0, i), getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.f51641N = Math.min(measuredWidth / 10, this.f51640M);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824);
        this.f51644Q = true;
        m22690i();
        this.f51644Q = false;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt.getLayoutParams()) == null || !layoutParams.f51667a)) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft * 1, 1073741824), makeMeasureSpec);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            m22722a(i, i3, 0, 0);
        }
    }

    /* renamed from: a */
    private void m22722a(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.f51629B.isEmpty()) {
            C16465a b = m22706b(this.f51631D);
            int min = (int) ((b != null ? Math.min(b.f51676d, this.f51643P) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
            if (min != getScrollX()) {
                m22701b(false);
                scrollTo(min, getScrollY());
            }
        } else if (!this.f51648U.isFinished()) {
            this.f51648U.setFinalX(getCurrentItem() * getClientWidth());
        } else {
            scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C16465a a;
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int i7 = (i5 - paddingLeft) - paddingRight;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (!layoutParams.f51667a && (a = m22714a(childAt)) != null) {
                    float f = i7;
                    int i9 = ((int) (a.f51676d * f)) + paddingLeft;
                    if (layoutParams.f51670d) {
                        layoutParams.f51670d = false;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (f * layoutParams.f51669c), 1073741824), View.MeasureSpec.makeMeasureSpec((i6 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt.layout(i9, paddingTop, childAt.getMeasuredWidth() + i9, childAt.getMeasuredHeight() + paddingTop);
                }
            }
        }
        if (this.f51636I) {
            m22721a(this.f51631D, false, 0, false);
        }
        this.f51636I = false;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        layoutParams2.f51667a |= false;
        if (!this.f51644Q) {
            super.addView(view, i, layoutParams);
        } else if (layoutParams2 == null || !layoutParams2.f51667a) {
            layoutParams2.f51670d = true;
            addViewInLayout(view, i, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f51644Q) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m22690i() {
        m22699c(this.f51631D);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
        if (r8.f51674b == r17.f51631D) goto L26;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m22699c(int r18) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.socialize.shareboard.widgets.SocializeViewPager.m22699c(int):void");
    }

    /* renamed from: a */
    private void m22711a(C16465a aVar, int i, C16465a aVar2) {
        C16465a aVar3;
        C16465a aVar4;
        int a = this.f51632E.mo22677a();
        if (aVar2 != null) {
            int i2 = aVar2.f51674b;
            if (i2 < aVar.f51674b) {
                int i3 = 0;
                float f = aVar2.f51676d + 1.0f + 0.0f;
                while (true) {
                    i2++;
                    if (i2 > aVar.f51674b || i3 >= this.f51629B.size()) {
                        break;
                    }
                    C16465a aVar5 = this.f51629B.get(i3);
                    while (true) {
                        aVar4 = aVar5;
                        if (i2 <= aVar4.f51674b || i3 >= this.f51629B.size() - 1) {
                            break;
                        }
                        i3++;
                        aVar5 = this.f51629B.get(i3);
                    }
                    while (i2 < aVar4.f51674b) {
                        f += this.f51632E.m22664b(i2) + 0.0f;
                        i2++;
                    }
                    aVar4.f51676d = f;
                    f += 1.0f;
                }
            } else if (i2 > aVar.f51674b) {
                int size = this.f51629B.size() - 1;
                float f2 = aVar2.f51676d;
                while (true) {
                    i2--;
                    if (i2 < aVar.f51674b || size < 0) {
                        break;
                    }
                    C16465a aVar6 = this.f51629B.get(size);
                    while (true) {
                        aVar3 = aVar6;
                        if (i2 >= aVar3.f51674b || size <= 0) {
                            break;
                        }
                        size--;
                        aVar6 = this.f51629B.get(size);
                    }
                    while (i2 > aVar3.f51674b) {
                        f2 -= this.f51632E.m22664b(i2) + 0.0f;
                        i2--;
                    }
                    f2 -= 1.0f;
                    aVar3.f51676d = f2;
                }
            }
        }
        int size2 = this.f51629B.size();
        float f3 = aVar.f51676d;
        int i4 = aVar.f51674b - 1;
        this.f51642O = aVar.f51674b == 0 ? aVar.f51676d : -3.4028235E38f;
        int i5 = a - 1;
        this.f51643P = aVar.f51674b == i5 ? (aVar.f51676d + 1.0f) - 1.0f : Float.MAX_VALUE;
        int i6 = i - 1;
        while (i6 >= 0) {
            C16465a aVar7 = this.f51629B.get(i6);
            while (i4 > aVar7.f51674b) {
                i4--;
                f3 -= this.f51632E.m22664b(i4) + 0.0f;
            }
            f3 -= 1.0f;
            aVar7.f51676d = f3;
            if (aVar7.f51674b == 0) {
                this.f51642O = f3;
            }
            i6--;
            i4--;
        }
        float f4 = aVar.f51676d + 1.0f + 0.0f;
        int i7 = aVar.f51674b + 1;
        int i8 = i + 1;
        while (i8 < size2) {
            C16465a aVar8 = this.f51629B.get(i8);
            while (i7 < aVar8.f51674b) {
                i7++;
                f4 += this.f51632E.m22664b(i7) + 0.0f;
            }
            if (aVar8.f51674b == i5) {
                this.f51643P = (f4 + 1.0f) - 1.0f;
            }
            aVar8.f51676d = f4;
            f4 += 1.0f;
            i8++;
            i7++;
        }
    }

    public void setAdapter(AbstractC16473c cVar) {
        AbstractC16473c cVar2 = this.f51632E;
        if (cVar2 != null) {
            cVar2.m22657c(null);
            this.f51632E.m22669a((ViewGroup) this);
            for (int i = 0; i < this.f51629B.size(); i++) {
                C16465a aVar = this.f51629B.get(i);
                this.f51632E.mo22667a((ViewGroup) this, aVar.f51674b, aVar.f51673a);
            }
            this.f51632E.m22660b((ViewGroup) this);
            this.f51629B.clear();
            removeAllViews();
            this.f51631D = 0;
            scrollTo(0, 0);
        }
        this.f51632E = cVar;
        this.f51634G = 0;
        if (this.f51632E != null) {
            if (this.f51633F == null) {
                this.f51633F = new C16466b();
            }
            this.f51632E.m22657c(this.f51633F);
            this.f51635H = false;
            boolean z = this.f51636I;
            this.f51636I = true;
            this.f51634G = this.f51632E.mo22677a();
            if (this.f51637J >= 0) {
                this.f51632E.m22674a(this.f51638K, this.f51639L);
                m22720a(this.f51637J, false, true);
                this.f51637J = -1;
                this.f51638K = null;
                this.f51639L = null;
            } else if (!z) {
                m22690i();
            } else {
                requestLayout();
            }
        }
    }

    /* renamed from: com.umeng.socialize.shareboard.widgets.SocializeViewPager$b */
    /* loaded from: classes5.dex */
    private class C16466b extends DataSetObserver {
        C16466b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            SocializeViewPager.this.m22730a();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            SocializeViewPager.this.m22730a();
        }
    }

    /* renamed from: a */
    void m22730a() {
        int a = this.f51632E.mo22677a();
        this.f51634G = a;
        boolean z = this.f51629B.size() < (this.f51628A * 2) + 1 && this.f51629B.size() < a;
        int i = this.f51631D;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.f51629B.size()) {
            C16465a aVar = this.f51629B.get(i2);
            int a2 = this.f51632E.m22666a(aVar.f51673a);
            if (a2 != -1) {
                if (a2 == -2) {
                    this.f51629B.remove(i2);
                    i2--;
                    if (!z2) {
                        this.f51632E.m22669a((ViewGroup) this);
                        z2 = true;
                    }
                    this.f51632E.mo22667a((ViewGroup) this, aVar.f51674b, aVar.f51673a);
                    if (this.f51631D == aVar.f51674b) {
                        i = Math.max(0, Math.min(this.f51631D, a - 1));
                    }
                } else if (aVar.f51674b != a2) {
                    if (aVar.f51674b == this.f51631D) {
                        i = a2;
                    }
                    aVar.f51674b = a2;
                }
                z = true;
            }
            i2++;
        }
        if (z2) {
            this.f51632E.m22660b((ViewGroup) this);
        }
        Collections.sort(this.f51629B, f51614ab);
        if (z) {
            m22720a(i, false, true);
            requestLayout();
        }
    }

    public void setCurrentItem(int i) {
        this.f51635H = false;
        m22720a(i, !this.f51636I, false);
    }

    public void setCurrentItem(int i, boolean z) {
        this.f51635H = false;
        m22720a(i, z, false);
    }

    public int getCurrentItem() {
        return this.f51631D;
    }

    /* renamed from: a */
    void m22720a(int i, boolean z, boolean z2) {
        m22719a(i, z, z2, 0);
    }

    /* renamed from: a */
    void m22719a(int i, boolean z, boolean z2, int i2) {
        AbstractC16473c cVar = this.f51632E;
        if (cVar != null && cVar.mo22677a() > 0) {
            if (z2 || this.f51631D != i || this.f51629B.size() == 0) {
                boolean z3 = false;
                if (i < 0) {
                    i = 0;
                } else if (i >= this.f51632E.mo22677a()) {
                    i = this.f51632E.mo22677a() - 1;
                }
                int i3 = this.f51628A;
                int i4 = this.f51631D;
                if (i > i4 + i3 || i < i4 - i3) {
                    for (int i5 = 0; i5 < this.f51629B.size(); i5++) {
                        this.f51629B.get(i5).f51675c = true;
                    }
                }
                if (this.f51631D != i) {
                    z3 = true;
                }
                if (this.f51636I) {
                    this.f51631D = i;
                    if (z3) {
                        m22695e(i);
                    }
                    requestLayout();
                    return;
                }
                m22699c(i);
                m22721a(i, z, i2, z3);
            }
        }
    }

    /* renamed from: a */
    private void m22721a(int i, boolean z, int i2, boolean z2) {
        C16465a b = m22706b(i);
        int clientWidth = b != null ? (int) (getClientWidth() * Math.max(this.f51642O, Math.min(b.f51676d, this.f51643P))) : 0;
        if (z) {
            m22723a(clientWidth, 0, i2);
            if (z2) {
                m22695e(i);
                return;
            }
            return;
        }
        if (z2) {
            m22695e(i);
        }
        m22701b(false);
        scrollTo(clientWidth, 0);
        m22697d(clientWidth);
    }

    /* renamed from: a */
    void m22724a(int i, int i2) {
        m22723a(i, i2, 0);
    }

    /* renamed from: a */
    void m22723a(int i, int i2, int i3) {
        int i4;
        int i5;
        if (getChildCount() != 0) {
            Scroller scroller = this.f51648U;
            if (scroller != null && !scroller.isFinished()) {
                i4 = this.f51647T ? this.f51648U.getCurrX() : this.f51648U.getStartX();
                this.f51648U.abortAnimation();
            } else {
                i4 = getScrollX();
            }
            int i6 = i4;
            int scrollY = getScrollY();
            int i7 = i - i6;
            int i8 = i2 - scrollY;
            if (i7 == 0 && i8 == 0) {
                m22701b(false);
                m22690i();
                setScrollState(0);
                return;
            }
            setScrollState(2);
            int clientWidth = getClientWidth();
            int i9 = clientWidth / 2;
            float f = clientWidth;
            float f2 = i9;
            float a = f2 + (m22729a(Math.min(1.0f, (Math.abs(i7) * 1.0f) / f)) * f2);
            int abs = Math.abs(i3);
            if (abs > 0) {
                i5 = Math.round(Math.abs(a / abs) * 1000.0f) * 4;
            } else {
                i5 = (int) (((Math.abs(i7) / (f * this.f51632E.m22664b(this.f51631D))) + 1.0f) * 100.0f);
            }
            int min = Math.min(i5, 600);
            this.f51647T = false;
            this.f51648U.startScroll(i6, scrollY, i7, i8, min);
            C16479e.m22654a(this);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f51647T = true;
        if (this.f51648U.isFinished() || !this.f51648U.computeScrollOffset()) {
            m22701b(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f51648U.getCurrX();
        int currY = this.f51648U.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!m22697d(currX)) {
                this.f51648U.abortAnimation();
                scrollTo(0, currY);
            }
        }
        C16479e.m22654a(this);
    }

    /* renamed from: b */
    private void m22701b(boolean z) {
        boolean z2 = this.f51651aa == 2;
        if (z2 && (!this.f51648U.isFinished())) {
            this.f51648U.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f51648U.getCurrX();
            int currY = this.f51648U.getCurrY();
            if (!(scrollX == currX && scrollY == currY)) {
                scrollTo(currX, currY);
                if (currX != scrollX) {
                    m22697d(currX);
                }
            }
        }
        this.f51635H = false;
        boolean z3 = z2;
        for (int i = 0; i < this.f51629B.size(); i++) {
            C16465a aVar = this.f51629B.get(i);
            if (aVar.f51675c) {
                aVar.f51675c = false;
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            C16479e.m22650a(this, this.f51650W);
        } else {
            this.f51650W.run();
        }
    }

    /* renamed from: d */
    private boolean m22697d(int i) {
        if (this.f51629B.size() != 0) {
            C16465a j = m22689j();
            int clientWidth = getClientWidth();
            int i2 = j.f51674b;
            float f = clientWidth;
            float f2 = ((i / f) - j.f51676d) / 1.0f;
            this.f51646S = false;
            m22726a(i2, f2, (int) (f * f2));
            if (this.f51646S) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.f51636I) {
            return false;
        } else {
            this.f51646S = false;
            m22726a(0, 0.0f, 0);
            if (this.f51646S) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    /* renamed from: a */
    protected void m22726a(int i, float f, int i2) {
        m22705b(i, f, i2);
        this.f51646S = true;
    }

    /* renamed from: a */
    float m22729a(float f) {
        double d;
        Double.isNaN(f - 0.5f);
        return (float) Math.sin((float) (d * 0.4712389167638204d));
    }

    void setScrollState(int i) {
        if (this.f51651aa != i) {
            this.f51651aa = i;
            m22693f(i);
        }
    }

    /* renamed from: b */
    private void m22705b(int i, float f, int i2) {
        List<OnPageChangeListener> list = this.f51645R;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                OnPageChangeListener onPageChangeListener = this.f51645R.get(i3);
                if (onPageChangeListener != null) {
                    onPageChangeListener.mo22686a(i, f, i2);
                }
            }
        }
    }

    /* renamed from: e */
    private void m22695e(int i) {
        List<OnPageChangeListener> list = this.f51645R;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                OnPageChangeListener onPageChangeListener = this.f51645R.get(i2);
                if (onPageChangeListener != null) {
                    onPageChangeListener.mo22687a(i);
                }
            }
        }
    }

    /* renamed from: f */
    private void m22693f(int i) {
        List<OnPageChangeListener> list = this.f51645R;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                OnPageChangeListener onPageChangeListener = this.f51645R.get(i2);
                if (onPageChangeListener != null) {
                    onPageChangeListener.mo22685b(i);
                }
            }
        }
    }

    public void addOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        if (this.f51645R == null) {
            this.f51645R = new ArrayList();
        }
        this.f51645R.add(onPageChangeListener);
    }

    public void removeOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        List<OnPageChangeListener> list = this.f51645R;
        if (list != null) {
            list.remove(onPageChangeListener);
        }
    }

    /* renamed from: b */
    public void m22708b() {
        List<OnPageChangeListener> list = this.f51645R;
        if (list != null) {
            list.clear();
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C16465a a;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m22714a(childAt)) != null && a.f51674b == this.f51631D && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m22716a(keyEvent);
    }

    /* renamed from: a */
    public boolean m22716a(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return m22727a(17);
            }
            if (keyCode == 22) {
                return m22727a(66);
            }
            if (keyCode == 61 && Build.VERSION.SDK_INT >= 11) {
                if (C16467a.m22684a(keyEvent)) {
                    return m22727a(2);
                }
                if (C16467a.m22683a(keyEvent, 1)) {
                    return m22727a(1);
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m22727a(int i) {
        boolean requestFocus;
        boolean z;
        View findFocus = findFocus();
        boolean z2 = false;
        View view = null;
        if (findFocus != this) {
            if (findFocus != null) {
                ViewParent parent = findFocus.getParent();
                while (true) {
                    if (!(parent instanceof ViewGroup)) {
                        z = false;
                        break;
                    } else if (parent == this) {
                        z = true;
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
                if (!z) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(findFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = findFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e(f51619e, "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            }
            view = findFocus;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        if (findNextFocus != null && findNextFocus != view) {
            if (i == 17) {
                int i2 = m22718a(this.f51649V, findNextFocus).left;
                int i3 = m22718a(this.f51649V, view).left;
                if (view == null || i2 < i3) {
                    requestFocus = findNextFocus.requestFocus();
                } else {
                    requestFocus = m22700c();
                }
            } else if (i == 66) {
                int i4 = m22718a(this.f51649V, findNextFocus).left;
                int i5 = m22718a(this.f51649V, view).left;
                if (view == null || i4 > i5) {
                    requestFocus = findNextFocus.requestFocus();
                } else {
                    requestFocus = m22698d();
                }
            }
            z2 = requestFocus;
        } else if (i == 17 || i == 1) {
            z2 = m22700c();
        } else if (i == 66 || i == 2) {
            z2 = m22698d();
        }
        if (z2) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return z2;
    }

    /* renamed from: a */
    private Rect m22718a(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    /* renamed from: c */
    boolean m22700c() {
        int i = this.f51631D;
        if (i <= 0) {
            return false;
        }
        setCurrentItem(i - 1, true);
        return true;
    }

    /* renamed from: d */
    boolean m22698d() {
        AbstractC16473c cVar = this.f51632E;
        if (cVar == null || this.f51631D >= cVar.mo22677a() - 1) {
            return false;
        }
        setCurrentItem(this.f51631D + 1, true);
        return true;
    }

    /* renamed from: b */
    C16465a m22704b(int i, int i2) {
        C16465a aVar = new C16465a();
        aVar.f51674b = i;
        aVar.f51673a = this.f51632E.mo22668a((ViewGroup) this, i);
        if (i2 < 0 || i2 >= this.f51629B.size()) {
            this.f51629B.add(aVar);
        } else {
            this.f51629B.add(i2, aVar);
        }
        return aVar;
    }

    /* renamed from: a */
    C16465a m22714a(View view) {
        for (int i = 0; i < this.f51629B.size(); i++) {
            C16465a aVar = this.f51629B.get(i);
            if (this.f51632E.mo22670a(view, aVar.f51673a)) {
                return aVar;
            }
        }
        return null;
    }

    /* renamed from: b */
    C16465a m22703b(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return m22714a(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* renamed from: b */
    C16465a m22706b(int i) {
        for (int i2 = 0; i2 < this.f51629B.size(); i2++) {
            C16465a aVar = this.f51629B.get(i2);
            if (aVar.f51674b == i) {
                return aVar;
            }
        }
        return null;
    }

    /* renamed from: j */
    private C16465a m22689j() {
        int i;
        int clientWidth = getClientWidth();
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        C16465a aVar = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f = 0.0f;
        while (i2 < this.f51629B.size()) {
            C16465a aVar2 = this.f51629B.get(i2);
            if (!z && aVar2.f51674b != (i = i3 + 1)) {
                aVar2 = this.f51630C;
                aVar2.f51676d = f + 0.0f + 0.0f;
                aVar2.f51674b = i;
                i2--;
            }
            f = aVar2.f51676d;
            float f2 = 1.0f + f + 0.0f;
            if (!z && scrollX < f) {
                return aVar;
            }
            if (scrollX < f2 || i2 == this.f51629B.size() - 1) {
                return aVar2;
            }
            i3 = aVar2.f51674b;
            i2++;
            aVar = aVar2;
            z = false;
        }
        return aVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C16465a a;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (a = m22714a(childAt)) != null && a.f51674b == this.f51631D) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if (((i2 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) && arrayList != null) {
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        C16465a a;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m22714a(childAt)) != null && a.f51674b == this.f51631D) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C16465a a;
        int childCount = getChildCount();
        int i4 = -1;
        if ((i & 2) != 0) {
            i4 = childCount;
            i3 = 0;
            i2 = 1;
        } else {
            i3 = childCount - 1;
            i2 = -1;
        }
        while (i3 != i4) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (a = m22714a(childAt)) != null && a.f51674b == this.f51631D && childAt.requestFocus(i, rect)) {
                return true;
            }
            i3 += i2;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    /* renamed from: a */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    /* loaded from: classes5.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f51667a;

        /* renamed from: b */
        public int f51668b;

        /* renamed from: c */
        float f51669c = 0.0f;

        /* renamed from: d */
        boolean f51670d;

        /* renamed from: e */
        int f51671e;

        /* renamed from: f */
        int f51672f;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, SocializeViewPager.f51618d);
            this.f51668b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }
}
