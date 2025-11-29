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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;
import androidx.core.view.p031a.AccessibilityRecordCompat;
import com.alipay.sdk.util.C1493g;
import com.google.android.exoplayer2.extractor.p168ts.TsExtractor;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements ScrollingView, NestedScrollingChild3, NestedScrollingParent3 {

    /* renamed from: A */
    private static final C0513a f4207A = new C0513a();

    /* renamed from: B */
    private static final int[] f4208B = {16843130};

    /* renamed from: a */
    static final int f4209a = 250;

    /* renamed from: b */
    static final float f4210b = 0.5f;

    /* renamed from: c */
    private static final String f4211c = "NestedScrollView";

    /* renamed from: y */
    private static final int f4212y = -1;

    /* renamed from: C */
    private final NestedScrollingParentHelper f4213C;

    /* renamed from: D */
    private final NestedScrollingChildHelper f4214D;

    /* renamed from: E */
    private float f4215E;

    /* renamed from: F */
    private AbstractC0514b f4216F;

    /* renamed from: d */
    private long f4217d;

    /* renamed from: e */
    private final Rect f4218e;

    /* renamed from: f */
    private OverScroller f4219f;

    /* renamed from: g */
    private EdgeEffect f4220g;

    /* renamed from: h */
    private EdgeEffect f4221h;

    /* renamed from: i */
    private int f4222i;

    /* renamed from: j */
    private boolean f4223j;

    /* renamed from: k */
    private boolean f4224k;

    /* renamed from: l */
    private View f4225l;

    /* renamed from: m */
    private boolean f4226m;

    /* renamed from: n */
    private VelocityTracker f4227n;

    /* renamed from: o */
    private boolean f4228o;

    /* renamed from: p */
    private boolean f4229p;

    /* renamed from: q */
    private int f4230q;

    /* renamed from: r */
    private int f4231r;

    /* renamed from: s */
    private int f4232s;

    /* renamed from: t */
    private int f4233t;

    /* renamed from: u */
    private final int[] f4234u;

    /* renamed from: v */
    private final int[] f4235v;

    /* renamed from: w */
    private int f4236w;

    /* renamed from: x */
    private int f4237x;

    /* renamed from: z */
    private SavedState f4238z;

    /* renamed from: androidx.core.widget.NestedScrollView$b */
    /* loaded from: classes.dex */
    public interface AbstractC0514b {
        /* renamed from: a */
        void mo34564a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4);
    }

    /* renamed from: b */
    private static int m34584b(int i, int i2, int i3) {
        if (i2 >= i3 || i < 0) {
            return 0;
        }
        return i2 + i > i3 ? i3 - i2 : i;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public boolean mo34589a(@NonNull View view, @NonNull View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    public NestedScrollView(@NonNull Context context) {
        this(context, null);
    }

    public NestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4218e = new Rect();
        this.f4223j = true;
        this.f4224k = false;
        this.f4225l = null;
        this.f4226m = false;
        this.f4229p = true;
        this.f4233t = -1;
        this.f4234u = new int[2];
        this.f4235v = new int[2];
        m34581c();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f4208B, i, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f4213C = new NestedScrollingParentHelper(this);
        this.f4214D = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        ViewCompat.m35291a(this, f4207A);
    }

    @Override // androidx.core.view.NestedScrollingChild3
    /* renamed from: a */
    public void mo34602a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, @NonNull int[] iArr2) {
        this.f4214D.m34633a(i, i2, i3, i4, iArr, i5, iArr2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    /* renamed from: a */
    public boolean mo32992a(int i, int i2) {
        return this.f4214D.m34636a(i, i2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    /* renamed from: a */
    public void mo32993a(int i) {
        this.f4214D.m34623c(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    /* renamed from: b */
    public boolean mo32952b(int i) {
        return this.f4214D.m34637a(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    /* renamed from: a */
    public boolean mo32991a(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.f4214D.m34634a(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    /* renamed from: a */
    public boolean mo32985a(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.f4214D.m34631a(i, i2, iArr, iArr2, i3);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.f4214D.m34628a(z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.f4214D.m34640a();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int i) {
        return mo32992a(i, 0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        mo32993a(0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return mo32952b(0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f4214D.m34635a(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return mo32985a(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f4214D.m34638a(f, f2, z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f4214D.m34639a(f, f2);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* renamed from: a */
    public void mo34592a(@NonNull View view, int i, int i2, int i3, int i4, int i5, @NonNull int[] iArr) {
        m34601a(i4, i5, iArr);
    }

    /* renamed from: a */
    private void m34601a(int i, int i2, @Nullable int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f4214D.m34633a(0, scrollY2, 0, i - scrollY2, null, i2, iArr);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: b */
    public void mo34582b(@NonNull View view, @NonNull View view2, int i, int i2) {
        this.f4213C.m34615a(view, view2, i, i2);
        mo32992a(2, i2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo34595a(@NonNull View view, int i) {
        this.f4213C.m34617a(view, i);
        mo32993a(i);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo34593a(@NonNull View view, int i, int i2, int i3, int i4, int i5) {
        m34601a(i4, i5, (int[]) null);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo34591a(@NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
        mo32985a(i, i2, iArr, (int[]) null, i3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return mo34589a(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        mo34582b(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        mo34595a(view, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        m34601a(i4, 0, (int[]) null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        mo34591a(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        m34572f((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f4213C.m34619a();
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    /* renamed from: c */
    private void m34581c() {
        this.f4219f = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f4230q = viewConfiguration.getScaledTouchSlop();
        this.f4231r = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f4232s = viewConfiguration.getScaledMaximumFlingVelocity();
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

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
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

    public void setOnScrollChangeListener(@Nullable AbstractC0514b bVar) {
        this.f4216F = bVar;
    }

    /* renamed from: d */
    private boolean m34578d() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    /* renamed from: a */
    public boolean m34605a() {
        return this.f4228o;
    }

    public void setFillViewport(boolean z) {
        if (z != this.f4228o) {
            this.f4228o = z;
            requestLayout();
        }
    }

    /* renamed from: b */
    public boolean m34586b() {
        return this.f4229p;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.f4229p = z;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        AbstractC0514b bVar = this.f4216F;
        if (bVar != null) {
            bVar.mo34564a(this, i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f4228o && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m34598a(keyEvent);
    }

    /* renamed from: a */
    public boolean m34598a(@NonNull KeyEvent keyEvent) {
        this.f4218e.setEmpty();
        boolean d = m34578d();
        int i = TsExtractor.f14780n;
        if (!d) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View findFocus = findFocus();
            if (findFocus == this) {
                findFocus = null;
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, TsExtractor.f14780n);
            return (findNextFocus == null || findNextFocus == this || !findNextFocus.requestFocus(TsExtractor.f14780n)) ? false : true;
        } else if (keyEvent.getAction() != 0) {
            return false;
        } else {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 62) {
                switch (keyCode) {
                    case 19:
                        if (!keyEvent.isAltPressed()) {
                            return m34574e(33);
                        }
                        return m34577d(33);
                    case 20:
                        if (!keyEvent.isAltPressed()) {
                            return m34574e(TsExtractor.f14780n);
                        }
                        return m34577d(TsExtractor.f14780n);
                    default:
                        return false;
                }
            } else {
                if (keyEvent.isShiftPressed()) {
                    i = 33;
                }
                m34580c(i);
                return false;
            }
        }
    }

    /* renamed from: d */
    private boolean m34576d(int i, int i2) {
        if (getChildCount() <= 0) {
            return false;
        }
        int scrollY = getScrollY();
        View childAt = getChildAt(0);
        return i2 >= childAt.getTop() - scrollY && i2 < childAt.getBottom() - scrollY && i >= childAt.getLeft() && i < childAt.getRight();
    }

    /* renamed from: e */
    private void m34575e() {
        VelocityTracker velocityTracker = this.f4227n;
        if (velocityTracker == null) {
            this.f4227n = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* renamed from: f */
    private void m34573f() {
        if (this.f4227n == null) {
            this.f4227n = VelocityTracker.obtain();
        }
    }

    /* renamed from: g */
    private void m34571g() {
        VelocityTracker velocityTracker = this.f4227n;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f4227n = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            m34571g();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 2 && this.f4226m) {
            return true;
        }
        int i = action & 255;
        if (i != 6) {
            switch (i) {
                case 0:
                    int y = (int) motionEvent.getY();
                    if (m34576d((int) motionEvent.getX(), y)) {
                        this.f4222i = y;
                        this.f4233t = motionEvent.getPointerId(0);
                        m34575e();
                        this.f4227n.addMovement(motionEvent);
                        this.f4219f.computeScrollOffset();
                        this.f4226m = !this.f4219f.isFinished();
                        mo32992a(2, 0);
                        break;
                    } else {
                        this.f4226m = false;
                        m34571g();
                        break;
                    }
                case 1:
                case 3:
                    this.f4226m = false;
                    this.f4233t = -1;
                    m34571g();
                    if (this.f4219f.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        ViewCompat.m35217h(this);
                    }
                    mo32993a(0);
                    break;
                case 2:
                    int i2 = this.f4233t;
                    if (i2 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i2);
                        if (findPointerIndex != -1) {
                            int y2 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y2 - this.f4222i) > this.f4230q && (2 & getNestedScrollAxes()) == 0) {
                                this.f4226m = true;
                                this.f4222i = y2;
                                m34573f();
                                this.f4227n.addMovement(motionEvent);
                                this.f4236w = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                    break;
                                }
                            }
                        } else {
                            Log.e(f4211c, "Invalid pointerId=" + i2 + " in onInterceptTouchEvent");
                            break;
                        }
                    }
                    break;
            }
        } else {
            m34597a(motionEvent);
        }
        return this.f4226m;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        int i;
        m34573f();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f4236w = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(0.0f, this.f4236w);
        switch (actionMasked) {
            case 0:
                if (getChildCount() != 0) {
                    boolean z = !this.f4219f.isFinished();
                    this.f4226m = z;
                    if (z && (parent = getParent()) != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    if (!this.f4219f.isFinished()) {
                        m34569h();
                    }
                    this.f4222i = (int) motionEvent.getY();
                    this.f4233t = motionEvent.getPointerId(0);
                    mo32992a(2, 0);
                    break;
                } else {
                    return false;
                }
                break;
            case 1:
                VelocityTracker velocityTracker = this.f4227n;
                velocityTracker.computeCurrentVelocity(1000, this.f4232s);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f4233t);
                if (Math.abs(yVelocity) > this.f4231r) {
                    int i2 = -yVelocity;
                    float f = i2;
                    if (!dispatchNestedPreFling(0.0f, f)) {
                        dispatchNestedFling(0.0f, f, true);
                        m34572f(i2);
                    }
                } else if (this.f4219f.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    ViewCompat.m35217h(this);
                }
                this.f4233t = -1;
                m34568i();
                break;
            case 2:
                int findPointerIndex = motionEvent.findPointerIndex(this.f4233t);
                if (findPointerIndex != -1) {
                    int y = (int) motionEvent.getY(findPointerIndex);
                    int i3 = this.f4222i - y;
                    if (mo32985a(0, i3, this.f4235v, this.f4234u, 0)) {
                        i3 -= this.f4235v[1];
                        this.f4236w += this.f4234u[1];
                    }
                    if (this.f4226m || Math.abs(i3) <= this.f4230q) {
                        i = i3;
                    } else {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f4226m = true;
                        if (i3 > 0) {
                            i = i3 - this.f4230q;
                        } else {
                            i = i3 + this.f4230q;
                        }
                    }
                    if (this.f4226m) {
                        this.f4222i = y - this.f4234u[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        int overScrollMode = getOverScrollMode();
                        boolean z2 = overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0);
                        if (m34603a(0, i, 0, getScrollY(), 0, scrollRange, 0, 0, true) && !mo32952b(0)) {
                            this.f4227n.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        int[] iArr = this.f4235v;
                        iArr[1] = 0;
                        mo34602a(0, scrollY2, 0, i - scrollY2, this.f4234u, 0, iArr);
                        int i4 = this.f4222i;
                        int[] iArr2 = this.f4234u;
                        this.f4222i = i4 - iArr2[1];
                        this.f4236w += iArr2[1];
                        if (z2) {
                            int i5 = i - this.f4235v[1];
                            m34567j();
                            int i6 = scrollY + i5;
                            if (i6 < 0) {
                                EdgeEffectCompat.m34478a(this.f4220g, i5 / getHeight(), motionEvent.getX(findPointerIndex) / getWidth());
                                if (!this.f4221h.isFinished()) {
                                    this.f4221h.onRelease();
                                }
                            } else if (i6 > scrollRange) {
                                EdgeEffectCompat.m34478a(this.f4221h, i5 / getHeight(), 1.0f - (motionEvent.getX(findPointerIndex) / getWidth()));
                                if (!this.f4220g.isFinished()) {
                                    this.f4220g.onRelease();
                                }
                            }
                            EdgeEffect edgeEffect = this.f4220g;
                            if (edgeEffect != null && (!edgeEffect.isFinished() || !this.f4221h.isFinished())) {
                                ViewCompat.m35217h(this);
                                break;
                            }
                        }
                    }
                } else {
                    Log.e(f4211c, "Invalid pointerId=" + this.f4233t + " in onTouchEvent");
                    break;
                }
                break;
            case 3:
                if (this.f4226m && getChildCount() > 0 && this.f4219f.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    ViewCompat.m35217h(this);
                }
                this.f4233t = -1;
                m34568i();
                break;
            case 5:
                int actionIndex = motionEvent.getActionIndex();
                this.f4222i = (int) motionEvent.getY(actionIndex);
                this.f4233t = motionEvent.getPointerId(actionIndex);
                break;
            case 6:
                m34597a(motionEvent);
                this.f4222i = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f4233t));
                break;
        }
        VelocityTracker velocityTracker2 = this.f4227n;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    /* renamed from: a */
    private void m34597a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f4233t) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f4222i = (int) motionEvent.getY(i);
            this.f4233t = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f4227n;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.f4226m) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int verticalScrollFactorCompat = scrollY - ((int) (axisValue * getVerticalScrollFactorCompat()));
                if (verticalScrollFactorCompat < 0) {
                    verticalScrollFactorCompat = 0;
                } else if (verticalScrollFactorCompat > scrollRange) {
                    verticalScrollFactorCompat = scrollRange;
                }
                if (verticalScrollFactorCompat != scrollY) {
                    super.scrollTo(getScrollX(), verticalScrollFactorCompat);
                    return true;
                }
            }
        }
        return false;
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f4215E == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                this.f4215E = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.f4215E;
    }

    @Override // android.view.View
    protected void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    /* renamed from: a */
    boolean m34603a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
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
            i13 = i14;
            z2 = true;
        } else if (i9 < i13) {
            z2 = true;
        } else {
            i13 = i9;
            z2 = false;
        }
        if (i11 > i16) {
            i11 = i16;
            z3 = true;
        } else if (i11 < i15) {
            i11 = i15;
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && !mo32952b(1)) {
            this.f4219f.springBack(i13, i11, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i13, i11, z2, z3);
        return z2 || z3;
    }

    int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    /* renamed from: a */
    private View m34587a(boolean z, int i, int i2) {
        ArrayList focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            View view2 = (View) focusables.get(i3);
            int top2 = view2.getTop();
            int bottom = view2.getBottom();
            if (i < bottom && top2 < i2) {
                boolean z3 = i < top2 && bottom < i2;
                if (view == null) {
                    view = view2;
                    z2 = z3;
                } else {
                    boolean z4 = (z && top2 < view.getTop()) || (!z && bottom > view.getBottom());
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

    /* renamed from: c */
    public boolean m34580c(int i) {
        boolean z = i == 130;
        int height = getHeight();
        if (z) {
            this.f4218e.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                if (this.f4218e.top + height > bottom) {
                    this.f4218e.top = bottom - height;
                }
            }
        } else {
            this.f4218e.top = getScrollY() - height;
            if (this.f4218e.top < 0) {
                this.f4218e.top = 0;
            }
        }
        Rect rect = this.f4218e;
        rect.bottom = rect.top + height;
        return m34604a(i, this.f4218e.top, this.f4218e.bottom);
    }

    /* renamed from: d */
    public boolean m34577d(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.f4218e;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f4218e.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f4218e;
            rect2.top = rect2.bottom - height;
        }
        return m34604a(i, this.f4218e.top, this.f4218e.bottom);
    }

    /* renamed from: a */
    private boolean m34604a(int i, int i2, int i3) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z = false;
        boolean z2 = i == 33;
        View a = m34587a(z2, i2, i3);
        if (a == null) {
            a = this;
        }
        if (i2 < scrollY || i3 > i4) {
            m34570g(z2 ? i2 - scrollY : i3 - i4);
            z = true;
        }
        if (a != findFocus()) {
            a.requestFocus(i);
        }
        return z;
    }

    /* renamed from: e */
    public boolean m34574e(int i) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !m34594a(findNextFocus, maxScrollAmount, getHeight())) {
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
            m34570g(maxScrollAmount);
        } else {
            findNextFocus.getDrawingRect(this.f4218e);
            offsetDescendantRectToMyCoords(findNextFocus, this.f4218e);
            m34570g(m34600a(this.f4218e));
            findNextFocus.requestFocus(i);
        }
        if (findFocus == null || !findFocus.isFocused() || !m34596a(findFocus)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    /* renamed from: a */
    private boolean m34596a(View view) {
        return !m34594a(view, 0, getHeight());
    }

    /* renamed from: a */
    private boolean m34594a(View view, int i, int i2) {
        view.getDrawingRect(this.f4218e);
        offsetDescendantRectToMyCoords(view, this.f4218e);
        return this.f4218e.bottom + i >= getScrollY() && this.f4218e.top - i <= getScrollY() + i2;
    }

    /* renamed from: g */
    private void m34570g(int i) {
        if (i == 0) {
            return;
        }
        if (this.f4229p) {
            m34585b(0, i);
        } else {
            scrollBy(0, i);
        }
    }

    /* renamed from: b */
    public final void m34585b(int i, int i2) {
        if (getChildCount() != 0) {
            if (AnimationUtils.currentAnimationTimeMillis() - this.f4217d > 250) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int scrollY = getScrollY();
                OverScroller overScroller = this.f4219f;
                int scrollX = getScrollX();
                overScroller.startScroll(scrollX, scrollY, 0, Math.max(0, Math.min(i2 + scrollY, Math.max(0, height - height2))) - scrollY);
                m34588a(false);
            } else {
                if (!this.f4219f.isFinished()) {
                    m34569h();
                }
                scrollBy(i, i2);
            }
            this.f4217d = AnimationUtils.currentAnimationTimeMillis();
        }
    }

    /* renamed from: c */
    public final void m34579c(int i, int i2) {
        m34585b(i - getScrollX(), i2 - getScrollY());
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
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

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i, int i2) {
        view.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.f4219f.isFinished()) {
            this.f4219f.computeScrollOffset();
            int currY = this.f4219f.getCurrY();
            int i = currY - this.f4237x;
            this.f4237x = currY;
            int[] iArr = this.f4235v;
            boolean z = false;
            iArr[1] = 0;
            mo32985a(0, i, iArr, (int[]) null, 1);
            int i2 = i - this.f4235v[1];
            int scrollRange = getScrollRange();
            if (i2 != 0) {
                int scrollY = getScrollY();
                m34603a(0, i2, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
                int scrollY2 = getScrollY() - scrollY;
                int i3 = i2 - scrollY2;
                int[] iArr2 = this.f4235v;
                iArr2[1] = 0;
                mo34602a(0, scrollY2, 0, i3, this.f4234u, 1, iArr2);
                i2 = i3 - this.f4235v[1];
            }
            if (i2 != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    z = true;
                }
                if (z) {
                    m34567j();
                    if (i2 < 0) {
                        if (this.f4220g.isFinished()) {
                            this.f4220g.onAbsorb((int) this.f4219f.getCurrVelocity());
                        }
                    } else if (this.f4221h.isFinished()) {
                        this.f4221h.onAbsorb((int) this.f4219f.getCurrVelocity());
                    }
                }
                m34569h();
            }
            if (!this.f4219f.isFinished()) {
                ViewCompat.m35217h(this);
            }
        }
    }

    /* renamed from: a */
    private void m34588a(boolean z) {
        if (z) {
            mo32992a(2, 1);
        } else {
            mo32993a(1);
        }
        this.f4237x = getScrollY();
        ViewCompat.m35217h(this);
    }

    /* renamed from: h */
    private void m34569h() {
        this.f4219f.abortAnimation();
        mo32993a(1);
    }

    /* renamed from: b */
    private void m34583b(View view) {
        view.getDrawingRect(this.f4218e);
        offsetDescendantRectToMyCoords(view, this.f4218e);
        int a = m34600a(this.f4218e);
        if (a != 0) {
            scrollBy(0, a);
        }
    }

    /* renamed from: a */
    private boolean m34599a(Rect rect, boolean z) {
        int a = m34600a(rect);
        boolean z2 = a != 0;
        if (z2) {
            if (z) {
                scrollBy(0, a);
            } else {
                m34585b(0, a);
            }
        }
        return z2;
    }

    /* renamed from: a */
    protected int m34600a(Rect rect) {
        int i;
        int i2;
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i3 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i4 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i3 - verticalFadingEdgeLength : i3;
        if (rect.bottom > i4 && rect.top > scrollY) {
            if (rect.height() > height) {
                i2 = (rect.top - scrollY) + 0;
            } else {
                i2 = (rect.bottom - i4) + 0;
            }
            return Math.min(i2, (childAt.getBottom() + layoutParams.bottomMargin) - i3);
        } else if (rect.top >= scrollY || rect.bottom >= i4) {
            return 0;
        } else {
            if (rect.height() > height) {
                i = 0 - (i4 - rect.bottom);
            } else {
                i = 0 - (scrollY - rect.top);
            }
            return Math.max(i, -getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f4223j) {
            m34583b(view2);
        } else {
            this.f4225l = view2;
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        View view;
        if (i == 2) {
            i = TsExtractor.f14780n;
        } else if (i == 1) {
            i = 33;
        }
        if (rect == null) {
            view = FocusFinder.getInstance().findNextFocus(this, null, i);
        } else {
            view = FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        }
        if (view != null && !m34596a(view)) {
            return view.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return m34599a(rect, z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f4223j = true;
        super.requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        this.f4223j = false;
        View view = this.f4225l;
        if (view != null && m34590a(view, this)) {
            m34583b(this.f4225l);
        }
        this.f4225l = null;
        if (!this.f4224k) {
            if (this.f4238z != null) {
                scrollTo(getScrollX(), this.f4238z.f4239a);
                this.f4238z = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i5 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int b = m34584b(scrollY, paddingTop, i5);
            if (b != scrollY) {
                scrollTo(getScrollX(), b);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f4224k = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f4224k = false;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && m34594a(findFocus, 0, i4)) {
            findFocus.getDrawingRect(this.f4218e);
            offsetDescendantRectToMyCoords(findFocus, this.f4218e);
            m34570g(m34600a(this.f4218e));
        }
    }

    /* renamed from: a */
    private static boolean m34590a(View view, View view2) {
        if (view == view2) {
            return true;
        }
        ViewParent parent = view.getParent();
        return (parent instanceof ViewGroup) && m34590a((View) parent, view2);
    }

    /* renamed from: f */
    public void m34572f(int i) {
        if (getChildCount() > 0) {
            this.f4219f.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m34588a(true);
        }
    }

    /* renamed from: i */
    private void m34568i() {
        this.f4226m = false;
        m34571g();
        mo32993a(0);
        EdgeEffect edgeEffect = this.f4220g;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            this.f4221h.onRelease();
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int b = m34584b(i, (getWidth() - getPaddingLeft()) - getPaddingRight(), childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
            int b2 = m34584b(i2, (getHeight() - getPaddingTop()) - getPaddingBottom(), childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
            if (b != getScrollX() || b2 != getScrollY()) {
                super.scrollTo(b, b2);
            }
        }
    }

    /* renamed from: j */
    private void m34567j() {
        if (getOverScrollMode() == 2) {
            this.f4220g = null;
            this.f4221h = null;
        } else if (this.f4220g == null) {
            Context context = getContext();
            this.f4220g = new EdgeEffect(context);
            this.f4221h = new EdgeEffect(context);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        if (this.f4220g != null) {
            int scrollY = getScrollY();
            int i2 = 0;
            if (!this.f4220g.isFinished()) {
                int save = canvas.save();
                int width = getWidth();
                int height = getHeight();
                int min = Math.min(0, scrollY);
                if (Build.VERSION.SDK_INT < 21 || getClipToPadding()) {
                    width -= getPaddingLeft() + getPaddingRight();
                    i = getPaddingLeft() + 0;
                } else {
                    i = 0;
                }
                if (Build.VERSION.SDK_INT >= 21 && getClipToPadding()) {
                    height -= getPaddingTop() + getPaddingBottom();
                    min += getPaddingTop();
                }
                canvas.translate(i, min);
                this.f4220g.setSize(width, height);
                if (this.f4220g.draw(canvas)) {
                    ViewCompat.m35217h(this);
                }
                canvas.restoreToCount(save);
            }
            if (!this.f4221h.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = getHeight();
                int max = Math.max(getScrollRange(), scrollY) + height2;
                if (Build.VERSION.SDK_INT < 21 || getClipToPadding()) {
                    width2 -= getPaddingLeft() + getPaddingRight();
                    i2 = 0 + getPaddingLeft();
                }
                if (Build.VERSION.SDK_INT >= 21 && getClipToPadding()) {
                    height2 -= getPaddingTop() + getPaddingBottom();
                    max -= getPaddingBottom();
                }
                canvas.translate(i2 - width2, max);
                canvas.rotate(180.0f, width2, 0.0f);
                this.f4221h.setSize(width2, height2);
                if (this.f4221h.draw(canvas)) {
                    ViewCompat.m35217h(this);
                }
                canvas.restoreToCount(save2);
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f4238z = savedState;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4239a = getScrollY();
        return savedState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.core.widget.NestedScrollView.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        public int f4239a;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f4239a = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f4239a);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f4239a + C1493g.f10008d;
        }
    }

    /* renamed from: androidx.core.widget.NestedScrollView$a */
    /* loaded from: classes.dex */
    static class C0513a extends AccessibilityDelegateCompat {
        C0513a() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            if (i == 4096) {
                int min = Math.min(nestedScrollView.getScrollY() + ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                if (min == nestedScrollView.getScrollY()) {
                    return false;
                }
                nestedScrollView.m34579c(0, min);
                return true;
            } else if (i != 8192) {
                return false;
            } else {
                int max = Math.max(nestedScrollView.getScrollY() - ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                if (max == nestedScrollView.getScrollY()) {
                    return false;
                }
                nestedScrollView.m34579c(0, max);
                return true;
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            int scrollRange;
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            dVar.m35065b((CharSequence) ScrollView.class.getName());
            if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                dVar.m35001l(true);
                if (nestedScrollView.getScrollY() > 0) {
                    dVar.m35051d(8192);
                }
                if (nestedScrollView.getScrollY() < scrollRange) {
                    dVar.m35051d(4096);
                }
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            AccessibilityRecordCompat.m34944a(accessibilityEvent, nestedScrollView.getScrollX());
            AccessibilityRecordCompat.m34936b(accessibilityEvent, nestedScrollView.getScrollRange());
        }
    }
}
