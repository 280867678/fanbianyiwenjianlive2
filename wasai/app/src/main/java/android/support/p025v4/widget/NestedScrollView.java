package android.support.p025v4.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p025v4.view.AccessibilityDelegateCompat;
import android.support.p025v4.view.NestedScrollingChild2;
import android.support.p025v4.view.NestedScrollingChildHelper;
import android.support.p025v4.view.NestedScrollingParent2;
import android.support.p025v4.view.NestedScrollingParentHelper;
import android.support.p025v4.view.ScrollingView;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.p034a.AccessibilityNodeInfoCompat;
import android.support.p025v4.view.p034a.AccessibilityRecordCompat;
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
import com.p416ut.device.AidConstants;
import com.tencent.imsdk.TIMImageElem;
import com.zhihu.matisse.filter.Filter;
import java.util.ArrayList;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: android.support.v4.widget.NestedScrollView */
/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements NestedScrollingChild2, NestedScrollingParent2, ScrollingView {

    /* renamed from: w */
    private static final C0492a f2475w = new C0492a();

    /* renamed from: x */
    private static final int[] f2476x = {16843130};

    /* renamed from: A */
    private float f2477A;

    /* renamed from: B */
    private AbstractC0493b f2478B;

    /* renamed from: a */
    private long f2479a;

    /* renamed from: b */
    private final Rect f2480b;

    /* renamed from: c */
    private OverScroller f2481c;

    /* renamed from: d */
    private EdgeEffect f2482d;

    /* renamed from: e */
    private EdgeEffect f2483e;

    /* renamed from: f */
    private int f2484f;

    /* renamed from: g */
    private boolean f2485g;

    /* renamed from: h */
    private boolean f2486h;

    /* renamed from: i */
    private View f2487i;

    /* renamed from: j */
    private boolean f2488j;

    /* renamed from: k */
    private VelocityTracker f2489k;

    /* renamed from: l */
    private boolean f2490l;

    /* renamed from: m */
    private boolean f2491m;

    /* renamed from: n */
    private int f2492n;

    /* renamed from: o */
    private int f2493o;

    /* renamed from: p */
    private int f2494p;

    /* renamed from: q */
    private int f2495q;

    /* renamed from: r */
    private final int[] f2496r;

    /* renamed from: s */
    private final int[] f2497s;

    /* renamed from: t */
    private int f2498t;

    /* renamed from: u */
    private int f2499u;

    /* renamed from: v */
    private C0494c f2500v;

    /* renamed from: y */
    private final NestedScrollingParentHelper f2501y;

    /* renamed from: z */
    private final NestedScrollingChildHelper f2502z;

    /* renamed from: android.support.v4.widget.NestedScrollView$b */
    /* loaded from: classes.dex */
    public interface AbstractC0493b {
        /* renamed from: a */
        void mo23364a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4);
    }

    /* renamed from: b */
    private static int m23594b(int i, int i2, int i3) {
        if (i2 >= i3 || i < 0) {
            return 0;
        }
        return i2 + i > i3 ? i3 - i2 : i;
    }

    @Override // android.support.p025v4.view.NestedScrollingParent2
    /* renamed from: a */
    public boolean mo23599a(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2480b = new Rect();
        this.f2485g = true;
        this.f2486h = false;
        this.f2487i = null;
        this.f2488j = false;
        this.f2491m = true;
        this.f2495q = -1;
        this.f2496r = new int[2];
        this.f2497s = new int[2];
        m23615a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2476x, i, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f2501y = new NestedScrollingParentHelper(this);
        this.f2502z = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        ViewCompat.m23690a(this, f2475w);
    }

    /* renamed from: a */
    public boolean m23613a(int i, int i2) {
        return this.f2502z.m23726a(i, i2);
    }

    @Override // android.support.p025v4.view.NestedScrollingChild2
    public void stopNestedScroll(int i) {
        this.f2502z.m23716c(i);
    }

    /* renamed from: a */
    public boolean m23614a(int i) {
        return this.f2502z.m23727a(i);
    }

    /* renamed from: a */
    public boolean m23610a(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.f2502z.m23724a(i, i2, i3, i4, iArr, i5);
    }

    /* renamed from: a */
    public boolean m23609a(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.f2502z.m23722a(i, i2, iArr, iArr2, i3);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f2502z.m23720a(z);
    }

    @Override // android.view.View, android.support.p025v4.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.f2502z.m23730a();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return m23613a(i, 0);
    }

    @Override // android.view.View, android.support.p025v4.view.NestedScrollingChild
    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return m23614a(0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return m23610a(i, i2, i3, i4, iArr, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return m23609a(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f2502z.m23728a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f2502z.m23729a(f, f2);
    }

    @Override // android.support.p025v4.view.NestedScrollingParent2
    /* renamed from: b */
    public void mo23592b(View view, View view2, int i, int i2) {
        this.f2501y.m23710a(view, view2, i, i2);
        m23613a(2, i2);
    }

    @Override // android.support.p025v4.view.NestedScrollingParent2
    /* renamed from: c */
    public void mo23588c(View view, int i) {
        this.f2501y.m23712a(view, i);
        stopNestedScroll(i);
    }

    @Override // android.support.p025v4.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo23602a(View view, int i, int i2, int i3, int i4, int i5) {
        int scrollY = getScrollY();
        scrollBy(0, i4);
        int scrollY2 = getScrollY() - scrollY;
        m23610a(0, scrollY2, 0, i4 - scrollY2, (int[]) null, i5);
    }

    @Override // android.support.p025v4.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo23601a(View view, int i, int i2, int[] iArr, int i3) {
        m23609a(i, i2, iArr, (int[]) null, i3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return mo23599a(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        mo23592b(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        mo23588c(view, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        mo23602a(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        mo23601a(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        m23579g((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f2501y.m23714a();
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

    /* renamed from: a */
    private void m23615a() {
        this.f2481c = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(NTLMConstants.FLAG_TARGET_TYPE_SHARE);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f2492n = viewConfiguration.getScaledTouchSlop();
        this.f2493o = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2494p = viewConfiguration.getScaledMaximumFlingVelocity();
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

    public void setOnScrollChangeListener(AbstractC0493b bVar) {
        this.f2478B = bVar;
    }

    /* renamed from: b */
    private boolean m23597b() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public void setFillViewport(boolean z) {
        if (z != this.f2490l) {
            this.f2490l = z;
            requestLayout();
        }
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.f2491m = z;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        AbstractC0493b bVar = this.f2478B;
        if (bVar != null) {
            bVar.mo23364a(this, i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f2490l && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m23606a(keyEvent);
    }

    /* renamed from: a */
    public boolean m23606a(KeyEvent keyEvent) {
        this.f2480b.setEmpty();
        int i = 130;
        if (!m23597b()) {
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
            if (keyCode != 62) {
                switch (keyCode) {
                    case 19:
                        if (!keyEvent.isAltPressed()) {
                            return m23586d(33);
                        }
                        return m23590c(33);
                    case 20:
                        if (!keyEvent.isAltPressed()) {
                            return m23586d(130);
                        }
                        return m23590c(130);
                    default:
                        return false;
                }
            } else {
                if (keyEvent.isShiftPressed()) {
                    i = 33;
                }
                m23596b(i);
                return false;
            }
        }
    }

    /* renamed from: d */
    private boolean m23585d(int i, int i2) {
        if (getChildCount() <= 0) {
            return false;
        }
        int scrollY = getScrollY();
        View childAt = getChildAt(0);
        return i2 >= childAt.getTop() - scrollY && i2 < childAt.getBottom() - scrollY && i >= childAt.getLeft() && i < childAt.getRight();
    }

    /* renamed from: c */
    private void m23591c() {
        VelocityTracker velocityTracker = this.f2489k;
        if (velocityTracker == null) {
            this.f2489k = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* renamed from: d */
    private void m23587d() {
        if (this.f2489k == null) {
            this.f2489k = VelocityTracker.obtain();
        }
    }

    /* renamed from: e */
    private void m23584e() {
        VelocityTracker velocityTracker = this.f2489k;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f2489k = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            m23584e();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 2 && this.f2488j) {
            return true;
        }
        int i = action & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
        if (i != 6) {
            switch (i) {
                case 0:
                    int y = (int) motionEvent.getY();
                    if (m23585d((int) motionEvent.getX(), y)) {
                        this.f2484f = y;
                        this.f2495q = motionEvent.getPointerId(0);
                        m23591c();
                        this.f2489k.addMovement(motionEvent);
                        this.f2481c.computeScrollOffset();
                        this.f2488j = !this.f2481c.isFinished();
                        m23613a(2, 0);
                        break;
                    } else {
                        this.f2488j = false;
                        m23584e();
                        break;
                    }
                case 1:
                case 3:
                    this.f2488j = false;
                    this.f2495q = -1;
                    m23584e();
                    if (this.f2481c.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        ViewCompat.m23675d(this);
                    }
                    stopNestedScroll(0);
                    break;
                case 2:
                    int i2 = this.f2495q;
                    if (i2 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i2);
                        if (findPointerIndex != -1) {
                            int y2 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y2 - this.f2484f) > this.f2492n && (2 & getNestedScrollAxes()) == 0) {
                                this.f2488j = true;
                                this.f2484f = y2;
                                m23587d();
                                this.f2489k.addMovement(motionEvent);
                                this.f2498t = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                    break;
                                }
                            }
                        } else {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i2 + " in onInterceptTouchEvent");
                            break;
                        }
                    }
                    break;
            }
        } else {
            m23605a(motionEvent);
        }
        return this.f2488j;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        int i;
        int[] iArr;
        m23587d();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2498t = 0;
        }
        obtain.offsetLocation(0.0f, this.f2498t);
        switch (actionMasked) {
            case 0:
                if (getChildCount() != 0) {
                    boolean z = !this.f2481c.isFinished();
                    this.f2488j = z;
                    if (z && (parent = getParent()) != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    if (!this.f2481c.isFinished()) {
                        this.f2481c.abortAnimation();
                    }
                    this.f2484f = (int) motionEvent.getY();
                    this.f2495q = motionEvent.getPointerId(0);
                    m23613a(2, 0);
                    break;
                } else {
                    return false;
                }
            case 1:
                VelocityTracker velocityTracker = this.f2489k;
                velocityTracker.computeCurrentVelocity(AidConstants.EVENT_REQUEST_STARTED, this.f2494p);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f2495q);
                if (Math.abs(yVelocity) > this.f2493o) {
                    m23579g(-yVelocity);
                } else if (this.f2481c.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    ViewCompat.m23675d(this);
                }
                this.f2495q = -1;
                m23582f();
                break;
            case 2:
                int findPointerIndex = motionEvent.findPointerIndex(this.f2495q);
                if (findPointerIndex != -1) {
                    int y = (int) motionEvent.getY(findPointerIndex);
                    int i2 = this.f2484f - y;
                    if (m23609a(0, i2, this.f2497s, this.f2496r, 0)) {
                        i2 -= this.f2497s[1];
                        obtain.offsetLocation(0.0f, this.f2496r[1]);
                        this.f2498t += this.f2496r[1];
                    }
                    if (this.f2488j || Math.abs(i2) <= this.f2492n) {
                        i = i2;
                    } else {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f2488j = true;
                        if (i2 > 0) {
                            i = i2 - this.f2492n;
                        } else {
                            i = i2 + this.f2492n;
                        }
                    }
                    if (this.f2488j) {
                        this.f2484f = y - this.f2496r[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        int overScrollMode = getOverScrollMode();
                        boolean z2 = overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0);
                        if (m23611a(0, i, 0, getScrollY(), 0, scrollRange, 0, 0, true) && !m23614a(0)) {
                            this.f2489k.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        if (!m23610a(0, scrollY2, 0, i - scrollY2, this.f2496r, 0)) {
                            if (z2) {
                                m23580g();
                                int i3 = scrollY + i;
                                if (i3 < 0) {
                                    EdgeEffectCompat.m23481a(this.f2482d, i / getHeight(), motionEvent.getX(findPointerIndex) / getWidth());
                                    if (!this.f2483e.isFinished()) {
                                        this.f2483e.onRelease();
                                    }
                                } else if (i3 > scrollRange) {
                                    EdgeEffectCompat.m23481a(this.f2483e, i / getHeight(), 1.0f - (motionEvent.getX(findPointerIndex) / getWidth()));
                                    if (!this.f2482d.isFinished()) {
                                        this.f2482d.onRelease();
                                    }
                                }
                                EdgeEffect edgeEffect = this.f2482d;
                                if (edgeEffect != null && (!edgeEffect.isFinished() || !this.f2483e.isFinished())) {
                                    ViewCompat.m23675d(this);
                                    break;
                                }
                            }
                        } else {
                            this.f2484f = this.f2484f - this.f2496r[1];
                            obtain.offsetLocation(0.0f, iArr[1]);
                            this.f2498t += this.f2496r[1];
                            break;
                        }
                    }
                } else {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f2495q + " in onTouchEvent");
                    break;
                }
                break;
            case 3:
                if (this.f2488j && getChildCount() > 0 && this.f2481c.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    ViewCompat.m23675d(this);
                }
                this.f2495q = -1;
                m23582f();
                break;
            case 5:
                int actionIndex = motionEvent.getActionIndex();
                this.f2484f = (int) motionEvent.getY(actionIndex);
                this.f2495q = motionEvent.getPointerId(actionIndex);
                break;
            case 6:
                m23605a(motionEvent);
                this.f2484f = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f2495q));
                break;
        }
        VelocityTracker velocityTracker2 = this.f2489k;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    /* renamed from: a */
    private void m23605a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f2495q) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f2484f = (int) motionEvent.getY(i);
            this.f2495q = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f2489k;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.f2488j) {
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
        if (this.f2477A == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                this.f2477A = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.f2477A;
    }

    @Override // android.view.View
    protected void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    /* renamed from: a */
    boolean m23611a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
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
        if (z3 && !m23614a(1)) {
            this.f2481c.springBack(i13, i11, 0, 0, 0, getScrollRange());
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
    private View m23598a(boolean z, int i, int i2) {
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

    /* renamed from: b */
    public boolean m23596b(int i) {
        boolean z = i == 130;
        int height = getHeight();
        if (z) {
            this.f2480b.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                if (this.f2480b.top + height > bottom) {
                    this.f2480b.top = bottom - height;
                }
            }
        } else {
            this.f2480b.top = getScrollY() - height;
            if (this.f2480b.top < 0) {
                this.f2480b.top = 0;
            }
        }
        Rect rect = this.f2480b;
        rect.bottom = rect.top + height;
        return m23612a(i, this.f2480b.top, this.f2480b.bottom);
    }

    /* renamed from: c */
    public boolean m23590c(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.f2480b;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f2480b.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f2480b;
            rect2.top = rect2.bottom - height;
        }
        return m23612a(i, this.f2480b.top, this.f2480b.bottom);
    }

    /* renamed from: a */
    private boolean m23612a(int i, int i2, int i3) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z = false;
        boolean z2 = i == 33;
        View a = m23598a(z2, i2, i3);
        if (a == null) {
            a = this;
        }
        if (i2 < scrollY || i3 > i4) {
            m23581f(z2 ? i2 - scrollY : i3 - i4);
            z = true;
        }
        if (a != findFocus()) {
            a.requestFocus(i);
        }
        return z;
    }

    /* renamed from: d */
    public boolean m23586d(int i) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !m23603a(findNextFocus, maxScrollAmount, getHeight())) {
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
            m23581f(maxScrollAmount);
        } else {
            findNextFocus.getDrawingRect(this.f2480b);
            offsetDescendantRectToMyCoords(findNextFocus, this.f2480b);
            m23581f(m23608a(this.f2480b));
            findNextFocus.requestFocus(i);
        }
        if (findFocus == null || !findFocus.isFocused() || !m23604a(findFocus)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    /* renamed from: a */
    private boolean m23604a(View view) {
        return !m23603a(view, 0, getHeight());
    }

    /* renamed from: a */
    private boolean m23603a(View view, int i, int i2) {
        view.getDrawingRect(this.f2480b);
        offsetDescendantRectToMyCoords(view, this.f2480b);
        return this.f2480b.bottom + i >= getScrollY() && this.f2480b.top - i <= getScrollY() + i2;
    }

    /* renamed from: f */
    private void m23581f(int i) {
        if (i == 0) {
            return;
        }
        if (this.f2491m) {
            m23595b(0, i);
        } else {
            scrollBy(0, i);
        }
    }

    /* renamed from: b */
    public final void m23595b(int i, int i2) {
        if (getChildCount() != 0) {
            if (AnimationUtils.currentAnimationTimeMillis() - this.f2479a > 250) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int scrollY = getScrollY();
                this.f2499u = getScrollY();
                OverScroller overScroller = this.f2481c;
                int scrollX = getScrollX();
                overScroller.startScroll(scrollX, scrollY, 0, Math.max(0, Math.min(i2 + scrollY, Math.max(0, height - height2))) - scrollY);
                ViewCompat.m23675d(this);
            } else {
                if (!this.f2481c.isFinished()) {
                    this.f2481c.abortAnimation();
                }
                scrollBy(i, i2);
            }
            this.f2479a = AnimationUtils.currentAnimationTimeMillis();
        }
    }

    /* renamed from: c */
    public final void m23589c(int i, int i2) {
        m23595b(i - getScrollX(), i2 - getScrollY());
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

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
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
        int i;
        if (this.f2481c.computeScrollOffset()) {
            this.f2481c.getCurrX();
            int currY = this.f2481c.getCurrY();
            int i2 = currY - this.f2499u;
            int i3 = m23609a(0, i2, this.f2497s, (int[]) null, 1) ? i2 - this.f2497s[1] : i2;
            if (i3 != 0) {
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                m23611a(0, i3, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
                int scrollY2 = getScrollY() - scrollY;
                if (!m23610a(0, scrollY2, 0, i3 - scrollY2, (int[]) null, 1)) {
                    int overScrollMode = getOverScrollMode();
                    if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                        m23580g();
                        if (currY <= 0 && scrollY > 0) {
                            this.f2482d.onAbsorb((int) this.f2481c.getCurrVelocity());
                        } else if (currY >= scrollRange && scrollY < scrollRange) {
                            this.f2483e.onAbsorb((int) this.f2481c.getCurrVelocity());
                        }
                    }
                }
            }
            this.f2499u = currY;
            ViewCompat.m23675d(this);
            return;
        }
        if (m23614a(1)) {
            stopNestedScroll(1);
            i = 0;
        } else {
            i = 0;
        }
        this.f2499u = i;
    }

    /* renamed from: b */
    private void m23593b(View view) {
        view.getDrawingRect(this.f2480b);
        offsetDescendantRectToMyCoords(view, this.f2480b);
        int a = m23608a(this.f2480b);
        if (a != 0) {
            scrollBy(0, a);
        }
    }

    /* renamed from: a */
    private boolean m23607a(Rect rect, boolean z) {
        int a = m23608a(rect);
        boolean z2 = a != 0;
        if (z2) {
            if (z) {
                scrollBy(0, a);
            } else {
                m23595b(0, a);
            }
        }
        return z2;
    }

    /* renamed from: a */
    protected int m23608a(Rect rect) {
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
        if (!this.f2485g) {
            m23593b(view2);
        } else {
            this.f2487i = view2;
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        View view;
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        if (rect == null) {
            view = FocusFinder.getInstance().findNextFocus(this, null, i);
        } else {
            view = FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        }
        if (view != null && !m23604a(view)) {
            return view.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return m23607a(rect, z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f2485g = true;
        super.requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        this.f2485g = false;
        View view = this.f2487i;
        if (view != null && m23600a(view, this)) {
            m23593b(this.f2487i);
        }
        this.f2487i = null;
        if (!this.f2486h) {
            if (this.f2500v != null) {
                scrollTo(getScrollX(), this.f2500v.f2503a);
                this.f2500v = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i5 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int b = m23594b(scrollY, paddingTop, i5);
            if (b != scrollY) {
                scrollTo(getScrollX(), b);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f2486h = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2486h = false;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && m23603a(findFocus, 0, i4)) {
            findFocus.getDrawingRect(this.f2480b);
            offsetDescendantRectToMyCoords(findFocus, this.f2480b);
            m23581f(m23608a(this.f2480b));
        }
    }

    /* renamed from: a */
    private static boolean m23600a(View view, View view2) {
        if (view == view2) {
            return true;
        }
        ViewParent parent = view.getParent();
        return (parent instanceof ViewGroup) && m23600a((View) parent, view2);
    }

    /* renamed from: e */
    public void m23583e(int i) {
        if (getChildCount() > 0) {
            m23613a(2, 1);
            this.f2481c.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Filter.MAX, 0, 0);
            this.f2499u = getScrollY();
            ViewCompat.m23675d(this);
        }
    }

    /* renamed from: g */
    private void m23579g(int i) {
        int scrollY = getScrollY();
        boolean z = (scrollY > 0 || i > 0) && (scrollY < getScrollRange() || i < 0);
        float f = i;
        if (!dispatchNestedPreFling(0.0f, f)) {
            dispatchNestedFling(0.0f, f, z);
            m23583e(i);
        }
    }

    /* renamed from: f */
    private void m23582f() {
        this.f2488j = false;
        m23584e();
        stopNestedScroll(0);
        EdgeEffect edgeEffect = this.f2482d;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            this.f2483e.onRelease();
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int b = m23594b(i, (getWidth() - getPaddingLeft()) - getPaddingRight(), childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
            int b2 = m23594b(i2, (getHeight() - getPaddingTop()) - getPaddingBottom(), childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
            if (b != getScrollX() || b2 != getScrollY()) {
                super.scrollTo(b, b2);
            }
        }
    }

    /* renamed from: g */
    private void m23580g() {
        if (getOverScrollMode() == 2) {
            this.f2482d = null;
            this.f2483e = null;
        } else if (this.f2482d == null) {
            Context context = getContext();
            this.f2482d = new EdgeEffect(context);
            this.f2483e = new EdgeEffect(context);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        if (this.f2482d != null) {
            int scrollY = getScrollY();
            int i2 = 0;
            if (!this.f2482d.isFinished()) {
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
                this.f2482d.setSize(width, height);
                if (this.f2482d.draw(canvas)) {
                    ViewCompat.m23675d(this);
                }
                canvas.restoreToCount(save);
            }
            if (!this.f2483e.isFinished()) {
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
                this.f2483e.setSize(width2, height2);
                if (this.f2483e.draw(canvas)) {
                    ViewCompat.m23675d(this);
                }
                canvas.restoreToCount(save2);
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0494c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0494c cVar = (C0494c) parcelable;
        super.onRestoreInstanceState(cVar.getSuperState());
        this.f2500v = cVar;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0494c cVar = new C0494c(super.onSaveInstanceState());
        cVar.f2503a = getScrollY();
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.v4.widget.NestedScrollView$c */
    /* loaded from: classes.dex */
    public static class C0494c extends View.BaseSavedState {
        public static final Parcelable.Creator<C0494c> CREATOR = new Parcelable.Creator<C0494c>() { // from class: android.support.v4.widget.NestedScrollView.c.1
            /* renamed from: a */
            public C0494c createFromParcel(Parcel parcel) {
                return new C0494c(parcel);
            }

            /* renamed from: a */
            public C0494c[] newArray(int i) {
                return new C0494c[i];
            }
        };

        /* renamed from: a */
        public int f2503a;

        C0494c(Parcelable parcelable) {
            super(parcelable);
        }

        C0494c(Parcel parcel) {
            super(parcel);
            this.f2503a = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f2503a);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f2503a + "}";
        }
    }

    /* renamed from: android.support.v4.widget.NestedScrollView$a */
    /* loaded from: classes.dex */
    static class C0492a extends AccessibilityDelegateCompat {
        C0492a() {
        }

        @Override // android.support.p025v4.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public boolean mo3358a(View view, int i, Bundle bundle) {
            if (super.mo3358a(view, i, bundle)) {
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
                nestedScrollView.m23589c(0, min);
                return true;
            } else if (i != 8192) {
                return false;
            } else {
                int max = Math.max(nestedScrollView.getScrollY() - ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                if (max == nestedScrollView.getScrollY()) {
                    return false;
                }
                nestedScrollView.m23589c(0, max);
                return true;
            }
        }

        @Override // android.support.p025v4.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo3357a(View view, AccessibilityNodeInfoCompat cVar) {
            int scrollRange;
            super.mo3357a(view, cVar);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            cVar.m23810a((CharSequence) ScrollView.class.getName());
            if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                cVar.m23801c(true);
                if (nestedScrollView.getScrollY() > 0) {
                    cVar.m23814a(8192);
                }
                if (nestedScrollView.getScrollY() < scrollRange) {
                    cVar.m23814a(4096);
                }
            }
        }

        @Override // android.support.p025v4.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo3356a(View view, AccessibilityEvent accessibilityEvent) {
            super.mo3356a(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            AccessibilityRecordCompat.m23777a(accessibilityEvent, nestedScrollView.getScrollX());
            AccessibilityRecordCompat.m23774b(accessibilityEvent, nestedScrollView.getScrollRange());
        }
    }
}
