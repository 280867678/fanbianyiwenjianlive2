package androidx.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import p006b.p028g.p038l.AbstractC1120k;
import p006b.p028g.p038l.AbstractC1123n;
import p006b.p028g.p038l.AbstractC1129t;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1121l;
import p006b.p028g.p038l.C1125p;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p028g.p038l.p039f0.C1106e;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements AbstractC1123n, AbstractC1120k, AbstractC1129t {

    /* renamed from: a */
    private static final C0482a f2845a = new C0482a();

    /* renamed from: b */
    private static final int[] f2846b = {16843130};

    /* renamed from: A */
    private float f2847A;

    /* renamed from: B */
    private AbstractC0483b f2848B;

    /* renamed from: c */
    private long f2849c;

    /* renamed from: d */
    private final Rect f2850d;

    /* renamed from: e */
    private OverScroller f2851e;

    /* renamed from: f */
    private EdgeEffect f2852f;

    /* renamed from: g */
    private EdgeEffect f2853g;

    /* renamed from: h */
    private int f2854h;

    /* renamed from: i */
    private boolean f2855i;

    /* renamed from: j */
    private boolean f2856j;

    /* renamed from: k */
    private View f2857k;

    /* renamed from: l */
    private boolean f2858l;

    /* renamed from: m */
    private VelocityTracker f2859m;

    /* renamed from: n */
    private boolean f2860n;

    /* renamed from: o */
    private boolean f2861o;

    /* renamed from: p */
    private int f2862p;

    /* renamed from: q */
    private int f2863q;

    /* renamed from: r */
    private int f2864r;

    /* renamed from: s */
    private int f2865s;

    /* renamed from: t */
    private final int[] f2866t;

    /* renamed from: u */
    private final int[] f2867u;

    /* renamed from: v */
    private int f2868v;

    /* renamed from: w */
    private int f2869w;

    /* renamed from: x */
    private C0484c f2870x;

    /* renamed from: y */
    private final C1125p f2871y;

    /* renamed from: z */
    private final C1121l f2872z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.widget.NestedScrollView$a */
    /* loaded from: classes.dex */
    public static class C0482a extends C1065a {
        C0482a() {
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: f */
        public void mo2822f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo2822f(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            C1106e.m6188a(accessibilityEvent, nestedScrollView.getScrollX());
            C1106e.m6189b(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            int scrollRange;
            super.mo2823g(view, c1098c);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            c1098c.mo6018c0(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            c1098c.mo6057y0(true);
            if (nestedScrollView.getScrollY() > 0) {
                c1098c.mo6015b(C1098c.C1099a.f5740n);
                c1098c.mo6015b(C1098c.C1099a.f5751y);
            }
            if (nestedScrollView.getScrollY() >= scrollRange) {
                return;
            }
            c1098c.mo6015b(C1098c.C1099a.f5739m);
            c1098c.mo6015b(C1098c.C1099a.f5716A);
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: j */
        public boolean mo2824j(View view, int i, Bundle bundle) {
            if (super.mo2824j(view, i, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            if (i != 4096) {
                if (i == 8192 || i == 16908344) {
                    int max = Math.max(nestedScrollView.getScrollY() - ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (max == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.mo2761O(0, max, true);
                    return true;
                } else if (i != 16908346) {
                    return false;
                }
            }
            int min = Math.min(nestedScrollView.getScrollY() + ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (min == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.mo2761O(0, min, true);
            return true;
        }
    }

    /* renamed from: androidx.core.widget.NestedScrollView$b */
    /* loaded from: classes.dex */
    public interface AbstractC0483b {
        /* renamed from: a */
        void mo168a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4);
    }

    /* renamed from: androidx.core.widget.NestedScrollView$c */
    /* loaded from: classes.dex */
    public static class C0484c extends View.BaseSavedState {
        public static final Parcelable.Creator<C0484c> CREATOR = new C0485a();

        /* renamed from: a */
        public int f2873a;

        /* renamed from: androidx.core.widget.NestedScrollView$c$a */
        /* loaded from: classes.dex */
        class C0485a implements Parcelable.Creator<C0484c> {
            C0485a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0484c createFromParcel(Parcel parcel) {
                return new C0484c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C0484c[] newArray(int i) {
                return new C0484c[i];
            }
        }

        C0484c(Parcel parcel) {
            super(parcel);
            this.f2873a = parcel.readInt();
        }

        C0484c(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f2873a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f2873a);
        }
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2850d = new Rect();
        this.f2855i = true;
        this.f2856j = false;
        this.f2857k = null;
        this.f2858l = false;
        this.f2861o = true;
        this.f2865s = -1;
        this.f2866t = new int[2];
        this.f2867u = new int[2];
        m2610x();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2846b, i, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f2871y = new C1125p(this);
        this.f2872z = new C1121l(this);
        setNestedScrollingEnabled(true);
        C1132w.m6319n0(this, f2845a);
    }

    /* renamed from: A */
    private static boolean m2591A(View view, View view2) {
        if (view == view2) {
            return true;
        }
        ViewParent parent = view.getParent();
        return (parent instanceof ViewGroup) && m2591A((View) parent, view2);
    }

    /* renamed from: B */
    private boolean m2592B(View view, int i, int i2) {
        view.getDrawingRect(this.f2850d);
        offsetDescendantRectToMyCoords(view, this.f2850d);
        return this.f2850d.bottom + i >= getScrollY() && this.f2850d.top - i <= getScrollY() + i2;
    }

    /* renamed from: C */
    private void m2593C(int i, int i2, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f2872z.mo6079e(0, scrollY2, 0, i - scrollY2, null, i2, iArr);
    }

    /* renamed from: D */
    private void m2594D(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f2865s) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f2854h = (int) motionEvent.getY(i);
            this.f2865s = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f2859m;
            if (velocityTracker == null) {
                return;
            }
            velocityTracker.clear();
        }
    }

    /* renamed from: G */
    private void m2595G() {
        VelocityTracker velocityTracker = this.f2859m;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f2859m = null;
        }
    }

    /* renamed from: H */
    private void m2596H(boolean z) {
        if (z) {
            mo2762P(2, 1);
        } else {
            mo2763Q(1);
        }
        this.f2869w = getScrollY();
        C1132w.m6299d0(this);
    }

    /* renamed from: I */
    private boolean m2597I(int i, int i2, int i3) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z = false;
        boolean z2 = i == 33;
        View m2607r = m2607r(z2, i2, i3);
        if (m2607r == null) {
            m2607r = this;
        }
        if (i2 < scrollY || i3 > i4) {
            m2604i(z2 ? i2 - scrollY : i3 - i4);
            z = true;
        }
        if (m2607r != findFocus()) {
            m2607r.requestFocus(i);
        }
        return z;
    }

    /* renamed from: J */
    private void m2598J(View view) {
        view.getDrawingRect(this.f2850d);
        offsetDescendantRectToMyCoords(view, this.f2850d);
        int mo2782f = mo2782f(this.f2850d);
        if (mo2782f != 0) {
            scrollBy(0, mo2782f);
        }
    }

    /* renamed from: K */
    private boolean m2599K(Rect rect, boolean z) {
        int mo2782f = mo2782f(rect);
        boolean z2 = mo2782f != 0;
        if (z2) {
            if (z) {
                scrollBy(0, mo2782f);
            } else {
                mo2759L(0, mo2782f);
            }
        }
        return z2;
    }

    /* renamed from: M */
    private void m2600M(int i, int i2, int i3, boolean z) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f2849c > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int scrollY = getScrollY();
            OverScroller overScroller = this.f2851e;
            int scrollX = getScrollX();
            overScroller.startScroll(scrollX, scrollY, 0, Math.max(0, Math.min(i2 + scrollY, Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom())))) - scrollY, i3);
            m2596H(z);
        } else {
            if (!this.f2851e.isFinished()) {
                m2601a();
            }
            scrollBy(i, i2);
        }
        this.f2849c = AnimationUtils.currentAnimationTimeMillis();
    }

    /* renamed from: a */
    private void m2601a() {
        this.f2851e.abortAnimation();
        mo2763Q(1);
    }

    /* renamed from: c */
    private boolean m2602c() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            return (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
        }
        return false;
    }

    /* renamed from: d */
    private static int m2603d(int i, int i2, int i3) {
        if (i2 >= i3 || i < 0) {
            return 0;
        }
        return i2 + i > i3 ? i3 - i2 : i;
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f2847A == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f2847A = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f2847A;
    }

    /* renamed from: i */
    private void m2604i(int i) {
        if (i != 0) {
            if (this.f2861o) {
                mo2759L(0, i);
            } else {
                scrollBy(0, i);
            }
        }
    }

    /* renamed from: j */
    private void m2605j() {
        this.f2858l = false;
        m2595G();
        mo2763Q(0);
        EdgeEffect edgeEffect = this.f2852f;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            this.f2853g.onRelease();
        }
    }

    /* renamed from: p */
    private void m2606p() {
        if (getOverScrollMode() == 2) {
            this.f2852f = null;
            this.f2853g = null;
        } else if (this.f2852f != null) {
        } else {
            Context context = getContext();
            this.f2852f = new EdgeEffect(context);
            this.f2853g = new EdgeEffect(context);
        }
    }

    /* renamed from: r */
    private View m2607r(boolean z, int i, int i2) {
        ArrayList focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            View view2 = (View) focusables.get(i3);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i < bottom && top < i2) {
                boolean z3 = i < top && bottom < i2;
                if (view == null) {
                    view = view2;
                    z2 = z3;
                } else {
                    boolean z4 = (z && top < view.getTop()) || (!z && bottom > view.getBottom());
                    if (z2) {
                        if (z3) {
                            if (!z4) {
                            }
                            view = view2;
                        }
                    } else if (z3) {
                        view = view2;
                        z2 = true;
                    } else {
                        if (!z4) {
                        }
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    /* renamed from: v */
    private boolean m2608v(int i, int i2) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            return i2 >= childAt.getTop() - scrollY && i2 < childAt.getBottom() - scrollY && i >= childAt.getLeft() && i < childAt.getRight();
        }
        return false;
    }

    /* renamed from: w */
    private void m2609w() {
        VelocityTracker velocityTracker = this.f2859m;
        if (velocityTracker == null) {
            this.f2859m = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* renamed from: x */
    private void m2610x() {
        this.f2851e = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f2862p = viewConfiguration.getScaledTouchSlop();
        this.f2863q = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2864r = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    /* renamed from: y */
    private void m2611y() {
        if (this.f2859m == null) {
            this.f2859m = VelocityTracker.obtain();
        }
    }

    /* renamed from: z */
    private boolean m2612z(View view) {
        return !m2592B(view, 0, getHeight());
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005a  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean mo2757E(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        boolean z2;
        boolean z3;
        int overScrollMode = getOverScrollMode();
        boolean z4 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z5 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z6 = overScrollMode == 0 || (overScrollMode == 1 && z4);
        boolean z7 = overScrollMode == 0 || (overScrollMode == 1 && z5);
        int i9 = i3 + i;
        int i10 = !z6 ? 0 : i7;
        int i11 = i4 + i2;
        int i12 = !z7 ? 0 : i8;
        int i13 = -i10;
        int i14 = i10 + i5;
        int i15 = -i12;
        int i16 = i12 + i6;
        if (i9 > i14) {
            i9 = i14;
        } else if (i9 >= i13) {
            z2 = false;
            if (i11 <= i16) {
                i11 = i16;
            } else if (i11 >= i15) {
                z3 = false;
                if (z3 && !mo2821u(1)) {
                    this.f2851e.springBack(i9, i11, 0, 0, 0, getScrollRange());
                }
                onOverScrolled(i9, i11, z2, z3);
                return !z2 || z3;
            } else {
                i11 = i15;
            }
            z3 = true;
            if (z3) {
                this.f2851e.springBack(i9, i11, 0, 0, 0, getScrollRange());
            }
            onOverScrolled(i9, i11, z2, z3);
            if (!z2) {
            }
        } else {
            i9 = i13;
        }
        z2 = true;
        if (i11 <= i16) {
        }
        z3 = true;
        if (z3) {
        }
        onOverScrolled(i9, i11, z2, z3);
        if (!z2) {
        }
    }

    /* renamed from: F */
    public boolean mo2758F(int i) {
        boolean z = i == 130;
        int height = getHeight();
        if (z) {
            this.f2850d.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f2850d;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f2850d.top = getScrollY() - height;
            Rect rect2 = this.f2850d;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f2850d;
        int i2 = rect3.top;
        int i3 = height + i2;
        rect3.bottom = i3;
        return m2597I(i, i2, i3);
    }

    /* renamed from: L */
    public final void mo2759L(int i, int i2) {
        m2600M(i, i2, 250, false);
    }

    /* renamed from: N */
    void mo2760N(int i, int i2, int i3, boolean z) {
        m2600M(i - getScrollX(), i2 - getScrollY(), i3, z);
    }

    /* renamed from: O */
    void mo2761O(int i, int i2, boolean z) {
        mo2760N(i, i2, 250, z);
    }

    /* renamed from: P */
    public boolean mo2762P(int i, int i2) {
        return this.f2872z.mo6086p(i, i2);
    }

    /* renamed from: Q */
    public void mo2763Q(int i) {
        this.f2872z.mo6088r(i);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    /* renamed from: b */
    public boolean mo2768b(int i) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !m2592B(findNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m2604i(maxScrollAmount);
        } else {
            findNextFocus.getDrawingRect(this.f2850d);
            offsetDescendantRectToMyCoords(findNextFocus, this.f2850d);
            m2604i(mo2782f(this.f2850d));
            findNextFocus.requestFocus(i);
        }
        if (findFocus == null || !findFocus.isFocused() || !m2612z(findFocus)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        EdgeEffect edgeEffect;
        if (this.f2851e.isFinished()) {
            return;
        }
        this.f2851e.computeScrollOffset();
        int currY = this.f2851e.getCurrY();
        int i = currY - this.f2869w;
        this.f2869w = currY;
        int[] iArr = this.f2867u;
        boolean z = false;
        iArr[1] = 0;
        mo2783g(0, i, iArr, null, 1);
        int i2 = i - this.f2867u[1];
        int scrollRange = getScrollRange();
        if (i2 != 0) {
            int scrollY = getScrollY();
            mo2757E(0, i2, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i3 = i2 - scrollY2;
            int[] iArr2 = this.f2867u;
            iArr2[1] = 0;
            mo2789h(0, scrollY2, 0, i3, this.f2866t, 1, iArr2);
            i2 = i3 - this.f2867u[1];
        }
        if (i2 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                z = true;
            }
            if (z) {
                m2606p();
                if (i2 < 0) {
                    if (this.f2852f.isFinished()) {
                        edgeEffect = this.f2852f;
                        edgeEffect.onAbsorb((int) this.f2851e.getCurrVelocity());
                    }
                } else if (this.f2853g.isFinished()) {
                    edgeEffect = this.f2853g;
                    edgeEffect.onAbsorb((int) this.f2851e.getCurrVelocity());
                }
            }
            m2601a();
        }
        if (!this.f2851e.isFinished()) {
            C1132w.m6299d0(this);
        } else {
            mo2763Q(1);
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > max ? bottom + (scrollY - max) : bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || mo2806q(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f2872z.mo6075a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f2872z.mo6076b(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return mo2783g(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f2872z.mo6080f(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        if (this.f2852f != null) {
            int scrollY = getScrollY();
            int i = 0;
            if (!this.f2852f.isFinished()) {
                int save = canvas.save();
                int width = getWidth();
                int height = getHeight();
                int min = Math.min(0, scrollY);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 21 || getClipToPadding()) {
                    width -= getPaddingLeft() + getPaddingRight();
                    paddingLeft = getPaddingLeft() + 0;
                } else {
                    paddingLeft = 0;
                }
                if (i2 >= 21 && getClipToPadding()) {
                    height -= getPaddingTop() + getPaddingBottom();
                    min += getPaddingTop();
                }
                canvas.translate(paddingLeft, min);
                this.f2852f.setSize(width, height);
                if (this.f2852f.draw(canvas)) {
                    C1132w.m6299d0(this);
                }
                canvas.restoreToCount(save);
            }
            if (this.f2853g.isFinished()) {
                return;
            }
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int max = Math.max(getScrollRange(), scrollY) + height2;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 < 21 || getClipToPadding()) {
                width2 -= getPaddingLeft() + getPaddingRight();
                i = 0 + getPaddingLeft();
            }
            if (i3 >= 21 && getClipToPadding()) {
                height2 -= getPaddingTop() + getPaddingBottom();
                max -= getPaddingBottom();
            }
            canvas.translate(i - width2, max);
            canvas.rotate(180.0f, width2, 0.0f);
            this.f2853g.setSize(width2, height2);
            if (this.f2853g.draw(canvas)) {
                C1132w.m6299d0(this);
            }
            canvas.restoreToCount(save2);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1123n
    /* renamed from: e */
    public void mo927e(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        m2593C(i4, i5, iArr);
    }

    /* renamed from: f */
    protected int mo2782f(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i2 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i - verticalFadingEdgeLength : i;
        int i3 = rect.bottom;
        if (i3 > i2 && rect.top > scrollY) {
            return Math.min((rect.height() > height ? rect.top - scrollY : rect.bottom - i2) + 0, (childAt.getBottom() + layoutParams.bottomMargin) - i);
        } else if (rect.top >= scrollY || i3 >= i2) {
            return 0;
        } else {
            return Math.max(rect.height() > height ? 0 - (i2 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
        }
    }

    /* renamed from: g */
    public boolean mo2783g(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.f2872z.mo6078d(i, i2, iArr, iArr2, i3);
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom >= verticalFadingEdgeLength) {
            return 1.0f;
        }
        return bottom / verticalFadingEdgeLength;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f2871y.mo6089a();
    }

    int getScrollRange() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
        }
        return 0;
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY >= verticalFadingEdgeLength) {
            return 1.0f;
        }
        return scrollY / verticalFadingEdgeLength;
    }

    /* renamed from: h */
    public void mo2789h(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        this.f2872z.mo6079e(i, i2, i3, i4, iArr, i5, iArr2);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return mo2821u(0);
    }

    @Override // android.view.View, p006b.p028g.p038l.AbstractC1120k
    public boolean isNestedScrollingEnabled() {
        return this.f2872z.mo6083l();
    }

    @Override // p006b.p028g.p038l.AbstractC1122m
    /* renamed from: k */
    public void mo940k(View view, int i, int i2, int i3, int i4, int i5) {
        m2593C(i4, i5, null);
    }

    @Override // p006b.p028g.p038l.AbstractC1122m
    /* renamed from: l */
    public boolean mo941l(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // p006b.p028g.p038l.AbstractC1122m
    /* renamed from: m */
    public void mo942m(View view, View view2, int i, int i2) {
        this.f2871y.mo6091c(view, view2, i, i2);
        mo2762P(2, i2);
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i, int i2) {
        view.measure(FrameLayout.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(FrameLayout.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // p006b.p028g.p038l.AbstractC1122m
    /* renamed from: n */
    public void mo943n(View view, int i) {
        this.f2871y.mo6093e(view, i);
        mo2763Q(i);
    }

    @Override // p006b.p028g.p038l.AbstractC1122m
    /* renamed from: o */
    public void mo944o(View view, int i, int i2, int[] iArr, int i3) {
        mo2783g(i, i2, iArr, null, i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2856j = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.f2858l) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int verticalScrollFactorCompat = scrollY - ((int) (axisValue * getVerticalScrollFactorCompat()));
                if (verticalScrollFactorCompat < 0) {
                    scrollRange = 0;
                } else if (verticalScrollFactorCompat <= scrollRange) {
                    scrollRange = verticalScrollFactorCompat;
                }
                if (scrollRange != scrollY) {
                    super.scrollTo(getScrollX(), scrollRange);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 2 || !this.f2858l) {
            int i = action & 255;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int i2 = this.f2865s;
                        if (i2 != -1) {
                            int findPointerIndex = motionEvent.findPointerIndex(i2);
                            if (findPointerIndex == -1) {
                                Log.e("NestedScrollView", "Invalid pointerId=" + i2 + " in onInterceptTouchEvent");
                            } else {
                                int y = (int) motionEvent.getY(findPointerIndex);
                                if (Math.abs(y - this.f2854h) > this.f2862p && (2 & getNestedScrollAxes()) == 0) {
                                    this.f2858l = true;
                                    this.f2854h = y;
                                    m2611y();
                                    this.f2859m.addMovement(motionEvent);
                                    this.f2868v = 0;
                                    ViewParent parent = getParent();
                                    if (parent != null) {
                                        parent.requestDisallowInterceptTouchEvent(true);
                                    }
                                }
                            }
                        }
                    } else if (i != 3) {
                        if (i == 6) {
                            m2594D(motionEvent);
                        }
                    }
                }
                this.f2858l = false;
                this.f2865s = -1;
                m2595G();
                if (this.f2851e.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    C1132w.m6299d0(this);
                }
                mo2763Q(0);
            } else {
                int y2 = (int) motionEvent.getY();
                if (!m2608v((int) motionEvent.getX(), y2)) {
                    this.f2858l = false;
                    m2595G();
                } else {
                    this.f2854h = y2;
                    this.f2865s = motionEvent.getPointerId(0);
                    m2609w();
                    this.f2859m.addMovement(motionEvent);
                    this.f2851e.computeScrollOffset();
                    this.f2858l = !this.f2851e.isFinished();
                    mo2762P(2, 0);
                }
            }
            return this.f2858l;
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        this.f2855i = false;
        View view = this.f2857k;
        if (view != null && m2591A(view, this)) {
            m2598J(this.f2857k);
        }
        this.f2857k = null;
        if (!this.f2856j) {
            if (this.f2870x != null) {
                scrollTo(getScrollX(), this.f2870x.f2873a);
                this.f2870x = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i5 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int m2603d = m2603d(scrollY, paddingTop, i5);
            if (m2603d != scrollY) {
                scrollTo(getScrollX(), m2603d);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f2856j = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f2860n && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight >= measuredHeight2) {
                return;
            }
            childAt.measure(FrameLayout.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!z) {
            dispatchNestedFling(0.0f, f2, true);
            mo2811s((int) f2);
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        mo944o(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        m2593C(i4, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onNestedScrollAccepted(View view, View view2, int i) {
        mo942m(view, view2, i, 0);
    }

    @Override // android.view.View
    protected void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        View findNextFocus = rect == null ? focusFinder.findNextFocus(this, null, i) : focusFinder.findNextFocusFromRect(this, rect, i);
        if (findNextFocus != null && !m2612z(findNextFocus)) {
            return findNextFocus.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0484c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0484c c0484c = (C0484c) parcelable;
        super.onRestoreInstanceState(c0484c.getSuperState());
        this.f2870x = c0484c;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0484c c0484c = new C0484c(super.onSaveInstanceState());
        c0484c.f2873a = getScrollY();
        return c0484c;
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        AbstractC0483b abstractC0483b = this.f2848B;
        if (abstractC0483b != null) {
            abstractC0483b.mo168a(this, i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View findFocus = findFocus();
        if (findFocus == null || this == findFocus || !m2592B(findFocus, 0, i4)) {
            return;
        }
        findFocus.getDrawingRect(this.f2850d);
        offsetDescendantRectToMyCoords(findFocus, this.f2850d);
        m2604i(mo2782f(this.f2850d));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return mo941l(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onStopNestedScroll(View view) {
        mo943n(view, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
        if (r23.f2851e.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
        p006b.p028g.p038l.C1132w.m6299d0(r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0210, code lost:
        if (r23.f2851e.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) != false) goto L29;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        m2611y();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2868v = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(0.0f, this.f2868v);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f2859m;
                velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f2864r);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f2865s);
                if (Math.abs(yVelocity) >= this.f2863q) {
                    int i = -yVelocity;
                    float f = i;
                    if (!dispatchNestedPreFling(0.0f, f)) {
                        dispatchNestedFling(0.0f, f, true);
                        mo2811s(i);
                    }
                }
                this.f2865s = -1;
                m2605j();
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f2865s);
                if (findPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f2865s + " in onTouchEvent");
                } else {
                    int y = (int) motionEvent.getY(findPointerIndex);
                    int i2 = this.f2854h - y;
                    if (!this.f2858l && Math.abs(i2) > this.f2862p) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f2858l = true;
                        int i3 = this.f2862p;
                        i2 = i2 > 0 ? i2 - i3 : i2 + i3;
                    }
                    int i4 = i2;
                    if (this.f2858l) {
                        if (mo2783g(0, i4, this.f2867u, this.f2866t, 0)) {
                            i4 -= this.f2867u[1];
                            this.f2868v += this.f2866t[1];
                        }
                        int i5 = i4;
                        this.f2854h = y - this.f2866t[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        int overScrollMode = getOverScrollMode();
                        boolean z = overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0);
                        if (mo2757E(0, i5, 0, getScrollY(), 0, scrollRange, 0, 0, true) && !mo2821u(0)) {
                            this.f2859m.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        int[] iArr = this.f2867u;
                        iArr[1] = 0;
                        mo2789h(0, scrollY2, 0, i5 - scrollY2, this.f2866t, 0, iArr);
                        int i6 = this.f2854h;
                        int[] iArr2 = this.f2866t;
                        this.f2854h = i6 - iArr2[1];
                        this.f2868v += iArr2[1];
                        if (z) {
                            int i7 = i5 - this.f2867u[1];
                            m2606p();
                            int i8 = scrollY + i7;
                            if (i8 < 0) {
                                C0491d.m2679a(this.f2852f, i7 / getHeight(), motionEvent.getX(findPointerIndex) / getWidth());
                                if (!this.f2853g.isFinished()) {
                                    edgeEffect = this.f2853g;
                                    edgeEffect.onRelease();
                                }
                                edgeEffect2 = this.f2852f;
                                if (edgeEffect2 != null && (!edgeEffect2.isFinished() || !this.f2853g.isFinished())) {
                                    C1132w.m6299d0(this);
                                }
                            } else {
                                if (i8 > scrollRange) {
                                    C0491d.m2679a(this.f2853g, i7 / getHeight(), 1.0f - (motionEvent.getX(findPointerIndex) / getWidth()));
                                    if (!this.f2852f.isFinished()) {
                                        edgeEffect = this.f2852f;
                                        edgeEffect.onRelease();
                                    }
                                }
                                edgeEffect2 = this.f2852f;
                                if (edgeEffect2 != null) {
                                    C1132w.m6299d0(this);
                                }
                            }
                        }
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f2858l) {
                    if (getChildCount() > 0) {
                    }
                }
                this.f2865s = -1;
                m2605j();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f2854h = (int) motionEvent.getY(actionIndex);
                this.f2865s = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m2594D(motionEvent);
                this.f2854h = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f2865s));
            }
        } else if (getChildCount() == 0) {
            return false;
        } else {
            boolean z2 = !this.f2851e.isFinished();
            this.f2858l = z2;
            if (z2 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f2851e.isFinished()) {
                m2601a();
            }
            this.f2854h = (int) motionEvent.getY();
            this.f2865s = motionEvent.getPointerId(0);
            mo2762P(2, 0);
        }
        VelocityTracker velocityTracker2 = this.f2859m;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    /* renamed from: q */
    public boolean mo2806q(KeyEvent keyEvent) {
        this.f2850d.setEmpty();
        int i = 130;
        if (!m2602c()) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View findFocus = findFocus();
            if (findFocus == this) {
                findFocus = null;
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
            return (findNextFocus == null || findNextFocus == this || !findNextFocus.requestFocus(130)) ? false : true;
        } else if (keyEvent.getAction() != 0) {
            return false;
        } else {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                return !keyEvent.isAltPressed() ? mo2768b(33) : mo2820t(33);
            } else if (keyCode == 20) {
                return !keyEvent.isAltPressed() ? mo2768b(130) : mo2820t(130);
            } else if (keyCode != 62) {
                return false;
            } else {
                if (keyEvent.isShiftPressed()) {
                    i = 33;
                }
                mo2758F(i);
                return false;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f2855i) {
            m2598J(view2);
        } else {
            this.f2857k = view2;
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return m2599K(rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            m2595G();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f2855i = true;
        super.requestLayout();
    }

    /* renamed from: s */
    public void mo2811s(int i) {
        if (getChildCount() > 0) {
            this.f2851e.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, SubsamplingScaleImageView.TILE_SIZE_AUTO, 0, 0);
            m2596H(true);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int m2603d = m2603d(i, (getWidth() - getPaddingLeft()) - getPaddingRight(), childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
            int m2603d2 = m2603d(i2, (getHeight() - getPaddingTop()) - getPaddingBottom(), childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
            if (m2603d == getScrollX() && m2603d2 == getScrollY()) {
                return;
            }
            super.scrollTo(m2603d, m2603d2);
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.f2860n) {
            this.f2860n = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f2872z.mo6084m(z);
    }

    public void setOnScrollChangeListener(AbstractC0483b abstractC0483b) {
        this.f2848B = abstractC0483b;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.f2861o = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return mo2762P(i, 0);
    }

    @Override // android.view.View, p006b.p028g.p038l.AbstractC1120k
    public void stopNestedScroll() {
        mo2763Q(0);
    }

    /* renamed from: t */
    public boolean mo2820t(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.f2850d;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f2850d.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f2850d;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f2850d;
        return m2597I(i, rect3.top, rect3.bottom);
    }

    /* renamed from: u */
    public boolean mo2821u(int i) {
        return this.f2872z.mo6082k(i);
    }
}
