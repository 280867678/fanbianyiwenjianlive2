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
import androidx.core.view.p034a.AccessibilityNodeInfoCompat;
import androidx.core.view.p034a.AccessibilityRecordCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.alipay.sdk.util.C1705g;
import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements ScrollingView, NestedScrollingChild3, NestedScrollingParent3 {

    /* renamed from: B */
    private static final C0647a f5611B = new C0647a();

    /* renamed from: C */
    private static final int[] f5612C = {16843130};

    /* renamed from: a */
    static final int f5613a = 250;

    /* renamed from: b */
    static final float f5614b = 0.5f;

    /* renamed from: c */
    private static final String f5615c = "NestedScrollView";

    /* renamed from: d */
    private static final int f5616d = 250;

    /* renamed from: z */
    private static final int f5617z = -1;

    /* renamed from: A */
    private SavedState f5618A;

    /* renamed from: D */
    private final NestedScrollingParentHelper f5619D;

    /* renamed from: E */
    private final NestedScrollingChildHelper f5620E;

    /* renamed from: F */
    private float f5621F;

    /* renamed from: G */
    private AbstractC0648b f5622G;

    /* renamed from: e */
    private long f5623e;

    /* renamed from: f */
    private final Rect f5624f;

    /* renamed from: g */
    private OverScroller f5625g;

    /* renamed from: h */
    private EdgeEffect f5626h;

    /* renamed from: i */
    private EdgeEffect f5627i;

    /* renamed from: j */
    private int f5628j;

    /* renamed from: k */
    private boolean f5629k;

    /* renamed from: l */
    private boolean f5630l;

    /* renamed from: m */
    private View f5631m;

    /* renamed from: n */
    private boolean f5632n;

    /* renamed from: o */
    private VelocityTracker f5633o;

    /* renamed from: p */
    private boolean f5634p;

    /* renamed from: q */
    private boolean f5635q;

    /* renamed from: r */
    private int f5636r;

    /* renamed from: s */
    private int f5637s;

    /* renamed from: t */
    private int f5638t;

    /* renamed from: u */
    private int f5639u;

    /* renamed from: v */
    private final int[] f5640v;

    /* renamed from: w */
    private final int[] f5641w;

    /* renamed from: x */
    private int f5642x;

    /* renamed from: y */
    private int f5643y;

    /* renamed from: androidx.core.widget.NestedScrollView$b */
    /* loaded from: classes.dex */
    public interface AbstractC0648b {
        /* renamed from: a */
        void mo38268a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4);
    }

    /* renamed from: d */
    private static int m38278d(int i, int i2, int i3) {
        if (i2 >= i3 || i < 0) {
            return 0;
        }
        return i2 + i > i3 ? i3 - i2 : i;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public boolean mo38294a(@NonNull View view, @NonNull View view2, int i, int i2) {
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
        this.f5624f = new Rect();
        this.f5629k = true;
        this.f5630l = false;
        this.f5631m = null;
        this.f5632n = false;
        this.f5635q = true;
        this.f5639u = -1;
        this.f5640v = new int[2];
        this.f5641w = new int[2];
        m38284c();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f5612C, i, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f5619D = new NestedScrollingParentHelper(this);
        this.f5620E = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        ViewCompat.m39058a(this, f5611B);
    }

    @Override // androidx.core.view.NestedScrollingChild3
    public void dispatchNestedScroll(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, @NonNull int[] iArr2) {
        this.f5620E.m38337a(i, i2, i3, i4, iArr, i5, iArr2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int i, int i2) {
        return this.f5620E.m38340a(i, i2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int i) {
        this.f5620E.m38327c(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean hasNestedScrollingParent(int i) {
        return this.f5620E.m38341a(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.f5620E.m38338a(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.f5620E.m38335a(i, i2, iArr, iArr2, i3);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.f5620E.m38332a(z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.f5620E.m38344a();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int i) {
        return startNestedScroll(i, 0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f5620E.m38339a(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return dispatchNestedPreScroll(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f5620E.m38342a(f, f2, z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f5620E.m38343a(f, f2);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* renamed from: a */
    public void mo38297a(@NonNull View view, int i, int i2, int i3, int i4, int i5, @NonNull int[] iArr) {
        m38306a(i4, i5, iArr);
    }

    /* renamed from: a */
    private void m38306a(int i, int i2, @Nullable int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f5620E.m38337a(0, scrollY2, 0, i - scrollY2, null, i2, iArr);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: b */
    public void mo38285b(@NonNull View view, @NonNull View view2, int i, int i2) {
        this.f5619D.m38319a(view, view2, i, i2);
        startNestedScroll(2, i2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo38300a(@NonNull View view, int i) {
        this.f5619D.m38321a(view, i);
        stopNestedScroll(i);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo38298a(@NonNull View view, int i, int i2, int i3, int i4, int i5) {
        m38306a(i4, i5, (int[]) null);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo38296a(@NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
        dispatchNestedPreScroll(i, i2, iArr, null, i3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i) {
        return mo38294a(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i) {
        mo38285b(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(@NonNull View view) {
        mo38300a(view, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4) {
        m38306a(i4, 0, (int[]) null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(@NonNull View view, int i, int i2, @NonNull int[] iArr) {
        mo38296a(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        m38279d((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f5619D.m38323a();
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
    private void m38284c() {
        this.f5625g = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f5636r = viewConfiguration.getScaledTouchSlop();
        this.f5637s = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f5638t = viewConfiguration.getScaledMaximumFlingVelocity();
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

    public void setOnScrollChangeListener(@Nullable AbstractC0648b bVar) {
        this.f5622G = bVar;
    }

    /* renamed from: d */
    private boolean m38280d() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    /* renamed from: a */
    public boolean m38313a() {
        return this.f5634p;
    }

    public void setFillViewport(boolean z) {
        if (z != this.f5634p) {
            this.f5634p = z;
            requestLayout();
        }
    }

    /* renamed from: b */
    public boolean m38291b() {
        return this.f5635q;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.f5635q = z;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        AbstractC0648b bVar = this.f5622G;
        if (bVar != null) {
            bVar.mo38268a(this, i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f5634p && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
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
        return super.dispatchKeyEvent(keyEvent) || m38303a(keyEvent);
    }

    /* renamed from: a */
    public boolean m38303a(@NonNull KeyEvent keyEvent) {
        this.f5624f.setEmpty();
        boolean d = m38280d();
        int i = TsExtractor.f16806n;
        if (!d) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View findFocus = findFocus();
            if (findFocus == this) {
                findFocus = null;
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, TsExtractor.f16806n);
            return (findNextFocus == null || findNextFocus == this || !findNextFocus.requestFocus(TsExtractor.f16806n)) ? false : true;
        } else if (keyEvent.getAction() != 0) {
            return false;
        } else {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 62) {
                switch (keyCode) {
                    case 19:
                        if (!keyEvent.isAltPressed()) {
                            return m38283c(33);
                        }
                        return m38290b(33);
                    case 20:
                        if (!keyEvent.isAltPressed()) {
                            return m38283c(TsExtractor.f16806n);
                        }
                        return m38290b(TsExtractor.f16806n);
                    default:
                        return false;
                }
            } else {
                if (keyEvent.isShiftPressed()) {
                    i = 33;
                }
                m38312a(i);
                return false;
            }
        }
    }

    /* renamed from: c */
    private boolean m38282c(int i, int i2) {
        if (getChildCount() <= 0) {
            return false;
        }
        int scrollY = getScrollY();
        View childAt = getChildAt(0);
        return i2 >= childAt.getTop() - scrollY && i2 < childAt.getBottom() - scrollY && i >= childAt.getLeft() && i < childAt.getRight();
    }

    /* renamed from: e */
    private void m38277e() {
        VelocityTracker velocityTracker = this.f5633o;
        if (velocityTracker == null) {
            this.f5633o = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* renamed from: f */
    private void m38275f() {
        if (this.f5633o == null) {
            this.f5633o = VelocityTracker.obtain();
        }
    }

    /* renamed from: g */
    private void m38274g() {
        VelocityTracker velocityTracker = this.f5633o;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f5633o = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            m38274g();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 2 && this.f5632n) {
            return true;
        }
        int i = action & 255;
        if (i != 6) {
            switch (i) {
                case 0:
                    int y = (int) motionEvent.getY();
                    if (m38282c((int) motionEvent.getX(), y)) {
                        this.f5628j = y;
                        this.f5639u = motionEvent.getPointerId(0);
                        m38277e();
                        this.f5633o.addMovement(motionEvent);
                        this.f5625g.computeScrollOffset();
                        this.f5632n = !this.f5625g.isFinished();
                        startNestedScroll(2, 0);
                        break;
                    } else {
                        this.f5632n = false;
                        m38274g();
                        break;
                    }
                case 1:
                case 3:
                    this.f5632n = false;
                    this.f5639u = -1;
                    m38274g();
                    if (this.f5625g.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        ViewCompat.m38979h(this);
                    }
                    stopNestedScroll(0);
                    break;
                case 2:
                    int i2 = this.f5639u;
                    if (i2 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i2);
                        if (findPointerIndex != -1) {
                            int y2 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y2 - this.f5628j) > this.f5636r && (2 & getNestedScrollAxes()) == 0) {
                                this.f5632n = true;
                                this.f5628j = y2;
                                m38275f();
                                this.f5633o.addMovement(motionEvent);
                                this.f5642x = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                    break;
                                }
                            }
                        } else {
                            Log.e(f5615c, "Invalid pointerId=" + i2 + " in onInterceptTouchEvent");
                            break;
                        }
                    }
                    break;
            }
        } else {
            m38302a(motionEvent);
        }
        return this.f5632n;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        int i;
        int i2;
        m38275f();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f5642x = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(0.0f, this.f5642x);
        switch (actionMasked) {
            case 0:
                if (getChildCount() != 0) {
                    boolean z = !this.f5625g.isFinished();
                    this.f5632n = z;
                    if (z && (parent = getParent()) != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    if (!this.f5625g.isFinished()) {
                        m38273h();
                    }
                    this.f5628j = (int) motionEvent.getY();
                    this.f5639u = motionEvent.getPointerId(0);
                    startNestedScroll(2, 0);
                    break;
                } else {
                    return false;
                }
                break;
            case 1:
                VelocityTracker velocityTracker = this.f5633o;
                velocityTracker.computeCurrentVelocity(1000, this.f5638t);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f5639u);
                if (Math.abs(yVelocity) >= this.f5637s) {
                    int i3 = -yVelocity;
                    float f = i3;
                    if (!dispatchNestedPreFling(0.0f, f)) {
                        dispatchNestedFling(0.0f, f, true);
                        m38279d(i3);
                    }
                } else if (this.f5625g.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    ViewCompat.m38979h(this);
                }
                this.f5639u = -1;
                m38272i();
                break;
            case 2:
                int findPointerIndex = motionEvent.findPointerIndex(this.f5639u);
                if (findPointerIndex != -1) {
                    int y = (int) motionEvent.getY(findPointerIndex);
                    int i4 = this.f5628j - y;
                    if (this.f5632n || Math.abs(i4) <= this.f5636r) {
                        i = i4;
                    } else {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f5632n = true;
                        if (i4 > 0) {
                            i = i4 - this.f5636r;
                        } else {
                            i = i4 + this.f5636r;
                        }
                    }
                    if (this.f5632n) {
                        if (dispatchNestedPreScroll(0, i, this.f5641w, this.f5640v, 0)) {
                            i2 = i - this.f5641w[1];
                            this.f5642x += this.f5640v[1];
                        } else {
                            i2 = i;
                        }
                        this.f5628j = y - this.f5640v[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        int overScrollMode = getOverScrollMode();
                        boolean z2 = overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0);
                        if (m38309a(0, i2, 0, getScrollY(), 0, scrollRange, 0, 0, true) && !hasNestedScrollingParent(0)) {
                            this.f5633o.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        int[] iArr = this.f5641w;
                        iArr[1] = 0;
                        dispatchNestedScroll(0, scrollY2, 0, i2 - scrollY2, this.f5640v, 0, iArr);
                        int i5 = this.f5628j;
                        int[] iArr2 = this.f5640v;
                        this.f5628j = i5 - iArr2[1];
                        this.f5642x += iArr2[1];
                        if (z2) {
                            int i6 = i2 - this.f5641w[1];
                            m38271j();
                            int i7 = scrollY + i6;
                            if (i7 < 0) {
                                EdgeEffectCompat.m38182a(this.f5626h, i6 / getHeight(), motionEvent.getX(findPointerIndex) / getWidth());
                                if (!this.f5627i.isFinished()) {
                                    this.f5627i.onRelease();
                                }
                            } else if (i7 > scrollRange) {
                                EdgeEffectCompat.m38182a(this.f5627i, i6 / getHeight(), 1.0f - (motionEvent.getX(findPointerIndex) / getWidth()));
                                if (!this.f5626h.isFinished()) {
                                    this.f5626h.onRelease();
                                }
                            }
                            EdgeEffect edgeEffect = this.f5626h;
                            if (edgeEffect != null && (!edgeEffect.isFinished() || !this.f5627i.isFinished())) {
                                ViewCompat.m38979h(this);
                                break;
                            }
                        }
                    }
                } else {
                    Log.e(f5615c, "Invalid pointerId=" + this.f5639u + " in onTouchEvent");
                    break;
                }
                break;
            case 3:
                if (this.f5632n && getChildCount() > 0 && this.f5625g.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    ViewCompat.m38979h(this);
                }
                this.f5639u = -1;
                m38272i();
                break;
            case 5:
                int actionIndex = motionEvent.getActionIndex();
                this.f5628j = (int) motionEvent.getY(actionIndex);
                this.f5639u = motionEvent.getPointerId(actionIndex);
                break;
            case 6:
                m38302a(motionEvent);
                this.f5628j = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f5639u));
                break;
        }
        VelocityTracker velocityTracker2 = this.f5633o;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    /* renamed from: a */
    private void m38302a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f5639u) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f5628j = (int) motionEvent.getY(i);
            this.f5639u = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f5633o;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.f5632n) {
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
        if (this.f5621F == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                this.f5621F = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.f5621F;
    }

    @Override // android.view.View
    protected void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    /* renamed from: a */
    boolean m38309a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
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
        if (z3 && !hasNestedScrollingParent(1)) {
            this.f5625g.springBack(i13, i11, 0, 0, 0, getScrollRange());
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
    private View m38292a(boolean z, int i, int i2) {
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

    /* renamed from: a */
    public boolean m38312a(int i) {
        boolean z = i == 130;
        int height = getHeight();
        if (z) {
            this.f5624f.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                if (this.f5624f.top + height > bottom) {
                    this.f5624f.top = bottom - height;
                }
            }
        } else {
            this.f5624f.top = getScrollY() - height;
            if (this.f5624f.top < 0) {
                this.f5624f.top = 0;
            }
        }
        Rect rect = this.f5624f;
        rect.bottom = rect.top + height;
        return m38281c(i, this.f5624f.top, this.f5624f.bottom);
    }

    /* renamed from: b */
    public boolean m38290b(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.f5624f;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f5624f.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f5624f;
            rect2.top = rect2.bottom - height;
        }
        return m38281c(i, this.f5624f.top, this.f5624f.bottom);
    }

    /* renamed from: c */
    private boolean m38281c(int i, int i2, int i3) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z = false;
        boolean z2 = i == 33;
        View a = m38292a(z2, i2, i3);
        if (a == null) {
            a = this;
        }
        if (i2 < scrollY || i3 > i4) {
            m38276e(z2 ? i2 - scrollY : i3 - i4);
            z = true;
        }
        if (a != findFocus()) {
            a.requestFocus(i);
        }
        return z;
    }

    /* renamed from: c */
    public boolean m38283c(int i) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !m38299a(findNextFocus, maxScrollAmount, getHeight())) {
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
            m38276e(maxScrollAmount);
        } else {
            findNextFocus.getDrawingRect(this.f5624f);
            offsetDescendantRectToMyCoords(findNextFocus, this.f5624f);
            m38276e(m38305a(this.f5624f));
            findNextFocus.requestFocus(i);
        }
        if (findFocus == null || !findFocus.isFocused() || !m38301a(findFocus)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    /* renamed from: a */
    private boolean m38301a(View view) {
        return !m38299a(view, 0, getHeight());
    }

    /* renamed from: a */
    private boolean m38299a(View view, int i, int i2) {
        view.getDrawingRect(this.f5624f);
        offsetDescendantRectToMyCoords(view, this.f5624f);
        return this.f5624f.bottom + i >= getScrollY() && this.f5624f.top - i <= getScrollY() + i2;
    }

    /* renamed from: e */
    private void m38276e(int i) {
        if (i == 0) {
            return;
        }
        if (this.f5635q) {
            m38311a(0, i);
        } else {
            scrollBy(0, i);
        }
    }

    /* renamed from: a */
    public final void m38311a(int i, int i2) {
        m38287b(i, i2, ItemTouchHelper.AbstractC1034a.f7994b, false);
    }

    /* renamed from: a */
    public final void m38310a(int i, int i2, int i3) {
        m38287b(i, i2, i3, false);
    }

    /* renamed from: b */
    private void m38287b(int i, int i2, int i3, boolean z) {
        if (getChildCount() != 0) {
            if (AnimationUtils.currentAnimationTimeMillis() - this.f5623e > 250) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int scrollY = getScrollY();
                OverScroller overScroller = this.f5625g;
                int scrollX = getScrollX();
                overScroller.startScroll(scrollX, scrollY, 0, Math.max(0, Math.min(i2 + scrollY, Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom())))) - scrollY, i3);
                m38293a(z);
            } else {
                if (!this.f5625g.isFinished()) {
                    m38273h();
                }
                scrollBy(i, i2);
            }
            this.f5623e = AnimationUtils.currentAnimationTimeMillis();
        }
    }

    /* renamed from: b */
    public final void m38289b(int i, int i2) {
        m38308a(i, i2, ItemTouchHelper.AbstractC1034a.f7994b, false);
    }

    /* renamed from: b */
    public final void m38288b(int i, int i2, int i3) {
        m38308a(i, i2, i3, false);
    }

    /* renamed from: a */
    void m38307a(int i, int i2, boolean z) {
        m38308a(i, i2, ItemTouchHelper.AbstractC1034a.f7994b, z);
    }

    /* renamed from: a */
    void m38308a(int i, int i2, int i3, boolean z) {
        m38287b(i - getScrollX(), i2 - getScrollY(), i3, z);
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
        if (!this.f5625g.isFinished()) {
            this.f5625g.computeScrollOffset();
            int currY = this.f5625g.getCurrY();
            int i = currY - this.f5643y;
            this.f5643y = currY;
            int[] iArr = this.f5641w;
            boolean z = false;
            iArr[1] = 0;
            dispatchNestedPreScroll(0, i, iArr, null, 1);
            int i2 = i - this.f5641w[1];
            int scrollRange = getScrollRange();
            if (i2 != 0) {
                int scrollY = getScrollY();
                m38309a(0, i2, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
                int scrollY2 = getScrollY() - scrollY;
                int i3 = i2 - scrollY2;
                int[] iArr2 = this.f5641w;
                iArr2[1] = 0;
                dispatchNestedScroll(0, scrollY2, 0, i3, this.f5640v, 1, iArr2);
                i2 = i3 - this.f5641w[1];
            }
            if (i2 != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    z = true;
                }
                if (z) {
                    m38271j();
                    if (i2 < 0) {
                        if (this.f5626h.isFinished()) {
                            this.f5626h.onAbsorb((int) this.f5625g.getCurrVelocity());
                        }
                    } else if (this.f5627i.isFinished()) {
                        this.f5627i.onAbsorb((int) this.f5625g.getCurrVelocity());
                    }
                }
                m38273h();
            }
            if (!this.f5625g.isFinished()) {
                ViewCompat.m38979h(this);
            } else {
                stopNestedScroll(1);
            }
        }
    }

    /* renamed from: a */
    private void m38293a(boolean z) {
        if (z) {
            startNestedScroll(2, 1);
        } else {
            stopNestedScroll(1);
        }
        this.f5643y = getScrollY();
        ViewCompat.m38979h(this);
    }

    /* renamed from: h */
    private void m38273h() {
        this.f5625g.abortAnimation();
        stopNestedScroll(1);
    }

    /* renamed from: b */
    private void m38286b(View view) {
        view.getDrawingRect(this.f5624f);
        offsetDescendantRectToMyCoords(view, this.f5624f);
        int a = m38305a(this.f5624f);
        if (a != 0) {
            scrollBy(0, a);
        }
    }

    /* renamed from: a */
    private boolean m38304a(Rect rect, boolean z) {
        int a = m38305a(rect);
        boolean z2 = a != 0;
        if (z2) {
            if (z) {
                scrollBy(0, a);
            } else {
                m38311a(0, a);
            }
        }
        return z2;
    }

    /* renamed from: a */
    protected int m38305a(Rect rect) {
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
        if (!this.f5629k) {
            m38286b(view2);
        } else {
            this.f5631m = view2;
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        View view;
        if (i == 2) {
            i = TsExtractor.f16806n;
        } else if (i == 1) {
            i = 33;
        }
        if (rect == null) {
            view = FocusFinder.getInstance().findNextFocus(this, null, i);
        } else {
            view = FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        }
        if (view != null && !m38301a(view)) {
            return view.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return m38304a(rect, z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f5629k = true;
        super.requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        this.f5629k = false;
        View view = this.f5631m;
        if (view != null && m38295a(view, this)) {
            m38286b(this.f5631m);
        }
        this.f5631m = null;
        if (!this.f5630l) {
            if (this.f5618A != null) {
                scrollTo(getScrollX(), this.f5618A.f5644a);
                this.f5618A = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i5 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int d = m38278d(scrollY, paddingTop, i5);
            if (d != scrollY) {
                scrollTo(getScrollX(), d);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f5630l = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5630l = false;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && m38299a(findFocus, 0, i4)) {
            findFocus.getDrawingRect(this.f5624f);
            offsetDescendantRectToMyCoords(findFocus, this.f5624f);
            m38276e(m38305a(this.f5624f));
        }
    }

    /* renamed from: a */
    private static boolean m38295a(View view, View view2) {
        if (view == view2) {
            return true;
        }
        ViewParent parent = view.getParent();
        return (parent instanceof ViewGroup) && m38295a((View) parent, view2);
    }

    /* renamed from: d */
    public void m38279d(int i) {
        if (getChildCount() > 0) {
            this.f5625g.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m38293a(true);
        }
    }

    /* renamed from: i */
    private void m38272i() {
        this.f5632n = false;
        m38274g();
        stopNestedScroll(0);
        EdgeEffect edgeEffect = this.f5626h;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            this.f5627i.onRelease();
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int d = m38278d(i, (getWidth() - getPaddingLeft()) - getPaddingRight(), childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
            int d2 = m38278d(i2, (getHeight() - getPaddingTop()) - getPaddingBottom(), childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
            if (d != getScrollX() || d2 != getScrollY()) {
                super.scrollTo(d, d2);
            }
        }
    }

    /* renamed from: j */
    private void m38271j() {
        if (getOverScrollMode() == 2) {
            this.f5626h = null;
            this.f5627i = null;
        } else if (this.f5626h == null) {
            Context context = getContext();
            this.f5626h = new EdgeEffect(context);
            this.f5627i = new EdgeEffect(context);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        if (this.f5626h != null) {
            int scrollY = getScrollY();
            int i2 = 0;
            if (!this.f5626h.isFinished()) {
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
                this.f5626h.setSize(width, height);
                if (this.f5626h.draw(canvas)) {
                    ViewCompat.m38979h(this);
                }
                canvas.restoreToCount(save);
            }
            if (!this.f5627i.isFinished()) {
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
                this.f5627i.setSize(width2, height2);
                if (this.f5627i.draw(canvas)) {
                    ViewCompat.m38979h(this);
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
        this.f5618A = savedState;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f5644a = getScrollY();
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
        public int f5644a;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f5644a = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f5644a);
        }

        @NonNull
        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f5644a + C1705g.f11538d;
        }
    }

    /* renamed from: androidx.core.widget.NestedScrollView$a */
    /* loaded from: classes.dex */
    static class C0647a extends AccessibilityDelegateCompat {
        C0647a() {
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
            if (i != 4096) {
                if (i == 8192 || i == 16908344) {
                    int max = Math.max(nestedScrollView.getScrollY() - ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (max == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.m38307a(0, max, true);
                    return true;
                } else if (i != 16908346) {
                    return false;
                }
            }
            int min = Math.min(nestedScrollView.getScrollY() + ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (min == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.m38307a(0, min, true);
            return true;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            int scrollRange;
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            dVar.m38822b((CharSequence) ScrollView.class.getName());
            if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                dVar.m38759l(true);
                if (nestedScrollView.getScrollY() > 0) {
                    dVar.m38847a(AccessibilityNodeInfoCompat.C0597a.f5313n);
                    dVar.m38847a(AccessibilityNodeInfoCompat.C0597a.f5324y);
                }
                if (nestedScrollView.getScrollY() < scrollRange) {
                    dVar.m38847a(AccessibilityNodeInfoCompat.C0597a.f5312m);
                    dVar.m38847a(AccessibilityNodeInfoCompat.C0597a.f5288A);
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
            AccessibilityRecordCompat.m38699a(accessibilityEvent, nestedScrollView.getScrollX());
            AccessibilityRecordCompat.m38691b(accessibilityEvent, nestedScrollView.getScrollRange());
        }
    }
}
