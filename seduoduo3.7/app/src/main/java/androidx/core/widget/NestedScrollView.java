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
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import com.lody.virtual.remote.InstalledAppInfo;
import com.lody.virtual.remote.VParceledListSlice;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements NestedScrollingParent3, NestedScrollingChild3, ScrollingView {

    /* renamed from: a */
    public static final AccessibilityDelegate f3805a = new AccessibilityDelegate();

    /* renamed from: b */
    public static final int[] f3806b = {16843130};

    /* renamed from: A */
    public float f3807A;

    /* renamed from: B */
    public OnScrollChangeListener f3808B;

    /* renamed from: c */
    public long f3809c;

    /* renamed from: d */
    public final Rect f3810d;

    /* renamed from: e */
    public OverScroller f3811e;

    /* renamed from: f */
    public EdgeEffect f3812f;

    /* renamed from: g */
    public EdgeEffect f3813g;

    /* renamed from: h */
    public int f3814h;

    /* renamed from: i */
    public boolean f3815i;

    /* renamed from: j */
    public boolean f3816j;

    /* renamed from: k */
    public View f3817k;

    /* renamed from: l */
    public boolean f3818l;

    /* renamed from: m */
    public VelocityTracker f3819m;

    /* renamed from: n */
    public boolean f3820n;

    /* renamed from: o */
    public boolean f3821o;

    /* renamed from: p */
    public int f3822p;

    /* renamed from: q */
    public int f3823q;

    /* renamed from: r */
    public int f3824r;

    /* renamed from: s */
    public int f3825s;

    /* renamed from: t */
    public final int[] f3826t;

    /* renamed from: u */
    public final int[] f3827u;

    /* renamed from: v */
    public int f3828v;

    /* renamed from: w */
    public int f3829w;

    /* renamed from: x */
    public SavedState f3830x;

    /* renamed from: y */
    public final NestedScrollingParentHelper f3831y;

    /* renamed from: z */
    public final NestedScrollingChildHelper f3832z;

    /* loaded from: classes.dex */
    public interface OnScrollChangeListener {
        /* renamed from: a */
        void mo39207a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.core.widget.NestedScrollView.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        public int f3833a;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f3833a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f3833a);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f3833a = parcel.readInt();
        }
    }

    public NestedScrollView(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public static int m39247a(int i, int i2, int i3) {
        if (i2 >= i3 || i < 0) {
            return 0;
        }
        return i2 + i > i3 ? i3 - i2 : i;
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f3807A == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                this.f3807A = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.f3807A;
    }

    /* renamed from: a */
    public void m39245a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, @NonNull int[] iArr2) {
        this.f3832z.m39699a(i, i2, i3, i4, iArr, i5, iArr2);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    /* renamed from: b */
    public final boolean m39226b() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: b */
    public boolean mo39220b(@NonNull View view, @NonNull View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    /* renamed from: c */
    public boolean m39217c(int i, int i2) {
        return this.f3832z.m39701a(i, i2);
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
        if (!this.f3811e.isFinished()) {
            this.f3811e.computeScrollOffset();
            int currY = this.f3811e.getCurrY();
            int i = currY - this.f3829w;
            this.f3829w = currY;
            int[] iArr = this.f3827u;
            boolean z = false;
            iArr[1] = 0;
            m39241a(0, i, iArr, (int[]) null, 1);
            int i2 = i - this.f3827u[1];
            int scrollRange = getScrollRange();
            if (i2 != 0) {
                int scrollY = getScrollY();
                m39246a(0, i2, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
                int scrollY2 = getScrollY() - scrollY;
                int i3 = i2 - scrollY2;
                int[] iArr2 = this.f3827u;
                iArr2[1] = 0;
                m39245a(0, scrollY2, 0, i3, this.f3826t, 1, iArr2);
                i2 = i3 - this.f3827u[1];
            }
            if (i2 != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    z = true;
                }
                if (z) {
                    m39216d();
                    if (i2 < 0) {
                        if (this.f3812f.isFinished()) {
                            this.f3812f.onAbsorb((int) this.f3811e.getCurrVelocity());
                        }
                    } else if (this.f3813g.isFinished()) {
                        this.f3813g.onAbsorb((int) this.f3811e.getCurrVelocity());
                    }
                }
                m39250a();
            }
            if (!this.f3811e.isFinished()) {
                ViewCompat.m39662O(this);
            } else {
                m39209g(1);
            }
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

    /* renamed from: d */
    public boolean m39215d(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.f3810d;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f3810d.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f3810d;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f3810d;
        return m39223b(i, rect3.top, rect3.bottom);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m39238a(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f3832z.m39703a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f3832z.m39704a(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return m39241a(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f3832z.m39700a(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        if (this.f3812f != null) {
            int scrollY = getScrollY();
            int i2 = 0;
            if (!this.f3812f.isFinished()) {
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
                this.f3812f.setSize(width, height);
                if (this.f3812f.draw(canvas)) {
                    ViewCompat.m39662O(this);
                }
                canvas.restoreToCount(save);
            }
            if (!this.f3813g.isFinished()) {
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
                this.f3813g.setSize(width2, height2);
                if (this.f3813g.draw(canvas)) {
                    ViewCompat.m39662O(this);
                }
                canvas.restoreToCount(save2);
            }
        }
    }

    /* renamed from: e */
    public boolean m39213e(int i) {
        return this.f3832z.m39693b(i);
    }

    /* renamed from: f */
    public final void m39212f() {
        this.f3811e = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f3822p = viewConfiguration.getScaledTouchSlop();
        this.f3823q = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3824r = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    /* renamed from: g */
    public void m39209g(int i) {
        this.f3832z.m39688d(i);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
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

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f3831y.m39687a();
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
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

    /* renamed from: h */
    public final void m39208h() {
        VelocityTracker velocityTracker = this.f3819m;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3819m = null;
        }
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return m39213e(0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.f3832z.m39691c();
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i, int i2) {
        view.measure(FrameLayout.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(FrameLayout.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3816j = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.f3818l) {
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

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 2 && this.f3818l) {
            return true;
        }
        int i = action & 255;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    int i2 = this.f3825s;
                    if (i2 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i2);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i2 + " in onInterceptTouchEvent");
                        } else {
                            int y = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y - this.f3814h) > this.f3822p && (2 & getNestedScrollAxes()) == 0) {
                                this.f3818l = true;
                                this.f3814h = y;
                                m39210g();
                                this.f3819m.addMovement(motionEvent);
                                this.f3828v = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                } else if (i != 3) {
                    if (i == 6) {
                        m39237a(motionEvent);
                    }
                }
            }
            this.f3818l = false;
            this.f3825s = -1;
            m39208h();
            if (this.f3811e.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                ViewCompat.m39662O(this);
            }
            m39209g(0);
        } else {
            int y2 = (int) motionEvent.getY();
            if (!m39248a((int) motionEvent.getX(), y2)) {
                this.f3818l = false;
                m39208h();
            } else {
                this.f3814h = y2;
                this.f3825s = motionEvent.getPointerId(0);
                m39214e();
                this.f3819m.addMovement(motionEvent);
                this.f3811e.computeScrollOffset();
                this.f3818l = !this.f3811e.isFinished();
                m39217c(2, 0);
            }
        }
        return this.f3818l;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        this.f3815i = false;
        View view = this.f3817k;
        if (view != null && m39230a(view, this)) {
            m39221b(this.f3817k);
        }
        this.f3817k = null;
        if (!this.f3816j) {
            if (this.f3830x != null) {
                scrollTo(getScrollX(), this.f3830x.f3833a);
                this.f3830x = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i5 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int a = m39247a(scrollY, paddingTop, i5);
            if (a != scrollY) {
                scrollTo(getScrollX(), a);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f3816j = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f3820n && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(FrameLayout.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        m39218c((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(@NonNull View view, int i, int i2, @NonNull int[] iArr) {
        mo39231a(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4) {
        m39242a(i4, 0, (int[]) null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i) {
        mo39229a(view, view2, i, 0);
    }

    @Override // android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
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
        if (view != null && !m39236a(view)) {
            return view.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f3830x = savedState;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f3833a = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        OnScrollChangeListener onScrollChangeListener = this.f3808B;
        if (onScrollChangeListener != null) {
            onScrollChangeListener.mo39207a(this, i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && m39234a(findFocus, 0, i4)) {
            findFocus.getDrawingRect(this.f3810d);
            offsetDescendantRectToMyCoords(findFocus, this.f3810d);
            m39225b(m39240a(this.f3810d));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i) {
        return mo39220b(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(@NonNull View view) {
        mo39235a(view, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        m39210g();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3828v = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(0.0f, this.f3828v);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f3819m;
                velocityTracker.computeCurrentVelocity(1000, this.f3824r);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f3825s);
                if (Math.abs(yVelocity) >= this.f3823q) {
                    int i = -yVelocity;
                    float f = i;
                    if (!dispatchNestedPreFling(0.0f, f)) {
                        dispatchNestedFling(0.0f, f, true);
                        m39218c(i);
                    }
                } else if (this.f3811e.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    ViewCompat.m39662O(this);
                }
                this.f3825s = -1;
                m39219c();
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f3825s);
                if (findPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f3825s + " in onTouchEvent");
                } else {
                    int y = (int) motionEvent.getY(findPointerIndex);
                    int i2 = this.f3814h - y;
                    if (!this.f3818l && Math.abs(i2) > this.f3822p) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f3818l = true;
                        i2 = i2 > 0 ? i2 - this.f3822p : i2 + this.f3822p;
                    }
                    int i3 = i2;
                    if (this.f3818l) {
                        if (m39241a(0, i3, this.f3827u, this.f3826t, 0)) {
                            i3 -= this.f3827u[1];
                            this.f3828v += this.f3826t[1];
                        }
                        int i4 = i3;
                        this.f3814h = y - this.f3826t[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        int overScrollMode = getOverScrollMode();
                        boolean z = overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0);
                        if (m39246a(0, i4, 0, getScrollY(), 0, scrollRange, 0, 0, true) && !m39213e(0)) {
                            this.f3819m.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        int[] iArr = this.f3827u;
                        iArr[1] = 0;
                        m39245a(0, scrollY2, 0, i4 - scrollY2, this.f3826t, 0, iArr);
                        int i5 = this.f3814h;
                        int[] iArr2 = this.f3826t;
                        this.f3814h = i5 - iArr2[1];
                        this.f3828v += iArr2[1];
                        if (z) {
                            int i6 = i4 - this.f3827u[1];
                            m39216d();
                            int i7 = scrollY + i6;
                            if (i7 < 0) {
                                EdgeEffectCompat.m39260a(this.f3812f, i6 / getHeight(), motionEvent.getX(findPointerIndex) / getWidth());
                                if (!this.f3813g.isFinished()) {
                                    this.f3813g.onRelease();
                                }
                            } else if (i7 > scrollRange) {
                                EdgeEffectCompat.m39260a(this.f3813g, i6 / getHeight(), 1.0f - (motionEvent.getX(findPointerIndex) / getWidth()));
                                if (!this.f3812f.isFinished()) {
                                    this.f3812f.onRelease();
                                }
                            }
                            EdgeEffect edgeEffect = this.f3812f;
                            if (edgeEffect != null && (!edgeEffect.isFinished() || !this.f3813g.isFinished())) {
                                ViewCompat.m39662O(this);
                            }
                        }
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f3818l && getChildCount() > 0 && this.f3811e.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    ViewCompat.m39662O(this);
                }
                this.f3825s = -1;
                m39219c();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f3814h = (int) motionEvent.getY(actionIndex);
                this.f3825s = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m39237a(motionEvent);
                this.f3814h = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f3825s));
            }
        } else if (getChildCount() == 0) {
            return false;
        } else {
            boolean z2 = !this.f3811e.isFinished();
            this.f3818l = z2;
            if (z2 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f3811e.isFinished()) {
                m39250a();
            }
            this.f3814h = (int) motionEvent.getY();
            this.f3825s = motionEvent.getPointerId(0);
            m39217c(2, 0);
        }
        VelocityTracker velocityTracker2 = this.f3819m;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f3815i) {
            m39221b(view2);
        } else {
            this.f3817k = view2;
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return m39239a(rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            m39208h();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f3815i = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int a = m39247a(i, (getWidth() - getPaddingLeft()) - getPaddingRight(), childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
            int a2 = m39247a(i2, (getHeight() - getPaddingTop()) - getPaddingBottom(), childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
            if (a != getScrollX() || a2 != getScrollY()) {
                super.scrollTo(a, a2);
            }
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.f3820n) {
            this.f3820n = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f3832z.m39695a(z);
    }

    public void setOnScrollChangeListener(@Nullable OnScrollChangeListener onScrollChangeListener) {
        this.f3808B = onScrollChangeListener;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.f3821o = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return m39217c(i, 0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        m39209g(0);
    }

    public NestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public boolean m39241a(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.f3832z.m39697a(i, i2, iArr, iArr2, i3);
    }

    /* renamed from: c */
    public void m39218c(int i) {
        if (getChildCount() > 0) {
            this.f3811e.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m39228a(true);
        }
    }

    /* renamed from: e */
    public final void m39214e() {
        VelocityTracker velocityTracker = this.f3819m;
        if (velocityTracker == null) {
            this.f3819m = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* renamed from: g */
    public final void m39210g() {
        if (this.f3819m == null) {
            this.f3819m = VelocityTracker.obtain();
        }
    }

    public NestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3810d = new Rect();
        this.f3815i = true;
        this.f3816j = false;
        this.f3817k = null;
        this.f3818l = false;
        this.f3821o = true;
        this.f3825s = -1;
        this.f3826t = new int[2];
        this.f3827u = new int[2];
        m39212f();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3806b, i, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f3831y = new NestedScrollingParentHelper(this);
        this.f3832z = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        ViewCompat.m39642a(this, f3805a);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* renamed from: a */
    public void mo39232a(@NonNull View view, int i, int i2, int i3, int i4, int i5, @NonNull int[] iArr) {
        m39242a(i4, i5, iArr);
    }

    /* renamed from: a */
    public final void m39242a(int i, int i2, @Nullable int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f3832z.m39699a(0, scrollY2, 0, i - scrollY2, null, i2, iArr);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    /* renamed from: c */
    public final void m39219c() {
        this.f3818l = false;
        m39208h();
        m39209g(0);
        EdgeEffect edgeEffect = this.f3812f;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            this.f3813g.onRelease();
        }
    }

    /* renamed from: b */
    public final boolean m39223b(int i, int i2, int i3) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z = false;
        boolean z2 = i == 33;
        View a = m39227a(z2, i2, i3);
        if (a == null) {
            a = this;
        }
        if (i2 < scrollY || i3 > i4) {
            m39225b(z2 ? i2 - scrollY : i3 - i4);
            z = true;
        }
        if (a != findFocus()) {
            a.requestFocus(i);
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39229a(@NonNull View view, @NonNull View view2, int i, int i2) {
        this.f3831y.m39683a(view, view2, i, i2);
        m39217c(2, i2);
    }

    /* renamed from: f */
    public boolean m39211f(int i) {
        boolean z = i == 130;
        int height = getHeight();
        if (z) {
            this.f3810d.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f3810d;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f3810d.top = getScrollY() - height;
            Rect rect2 = this.f3810d;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f3810d;
        int i2 = rect3.top;
        rect3.bottom = height + i2;
        return m39223b(i, i2, rect3.bottom);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    /* renamed from: d */
    public final void m39216d() {
        if (getOverScrollMode() == 2) {
            this.f3812f = null;
            this.f3813g = null;
        } else if (this.f3812f == null) {
            Context context = getContext();
            this.f3812f = new EdgeEffect(context);
            this.f3813g = new EdgeEffect(context);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39235a(@NonNull View view, int i) {
        this.f3831y.m39685a(view, i);
        m39209g(i);
    }

    /* renamed from: b */
    public final void m39225b(int i) {
        if (i == 0) {
            return;
        }
        if (this.f3821o) {
            m39224b(0, i);
        } else {
            scrollBy(0, i);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39233a(@NonNull View view, int i, int i2, int i3, int i4, int i5) {
        m39242a(i4, i5, (int[]) null);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39231a(@NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
        m39241a(i, i2, iArr, (int[]) null, i3);
    }

    /* renamed from: b */
    public final void m39224b(int i, int i2) {
        m39244a(i, i2, 250, false);
    }

    /* loaded from: classes.dex */
    static class AccessibilityDelegate extends AccessibilityDelegateCompat {
        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public boolean mo19877a(View view, int i, Bundle bundle) {
            if (super.mo19877a(view, i, bundle)) {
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
                    nestedScrollView.m39243a(0, max, true);
                    return true;
                } else if (i != 16908346) {
                    return false;
                }
            }
            int min = Math.min(nestedScrollView.getScrollY() + ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (min == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.m39243a(0, min, true);
            return true;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: b */
        public void mo20675b(View view, AccessibilityEvent accessibilityEvent) {
            super.mo20675b(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            AccessibilityRecordCompat.m39337a(accessibilityEvent, nestedScrollView.getScrollX());
            AccessibilityRecordCompat.m39335b(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo19505a(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            int scrollRange;
            super.mo19505a(view, accessibilityNodeInfoCompat);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityNodeInfoCompat.m39409b((CharSequence) ScrollView.class.getName());
            if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                accessibilityNodeInfoCompat.m39365m(true);
                if (nestedScrollView.getScrollY() > 0) {
                    accessibilityNodeInfoCompat.m39423a(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3731n);
                    accessibilityNodeInfoCompat.m39423a(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3742y);
                }
                if (nestedScrollView.getScrollY() < scrollRange) {
                    accessibilityNodeInfoCompat.m39423a(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3730m);
                    accessibilityNodeInfoCompat.m39423a(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3705A);
                }
            }
        }
    }

    /* renamed from: a */
    public boolean m39238a(@NonNull KeyEvent keyEvent) {
        this.f3810d.setEmpty();
        int i = 130;
        if (!m39226b()) {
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
            if (keyCode != 19) {
                if (keyCode != 20) {
                    if (keyCode != 62) {
                        return false;
                    }
                    if (keyEvent.isShiftPressed()) {
                        i = 33;
                    }
                    m39211f(i);
                    return false;
                } else if (!keyEvent.isAltPressed()) {
                    return m39249a(130);
                } else {
                    return m39215d(130);
                }
            } else if (!keyEvent.isAltPressed()) {
                return m39249a(33);
            } else {
                return m39215d(33);
            }
        }
    }

    /* renamed from: b */
    public void m39222b(int i, int i2, int i3, boolean z) {
        m39244a(i - getScrollX(), i2 - getScrollY(), i3, z);
    }

    /* renamed from: b */
    public final void m39221b(View view) {
        view.getDrawingRect(this.f3810d);
        offsetDescendantRectToMyCoords(view, this.f3810d);
        int a = m39240a(this.f3810d);
        if (a != 0) {
            scrollBy(0, a);
        }
    }

    /* renamed from: a */
    public final boolean m39248a(int i, int i2) {
        if (getChildCount() <= 0) {
            return false;
        }
        int scrollY = getScrollY();
        View childAt = getChildAt(0);
        return i2 >= childAt.getTop() - scrollY && i2 < childAt.getBottom() - scrollY && i >= childAt.getLeft() && i < childAt.getRight();
    }

    /* renamed from: a */
    public final void m39237a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3825s) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f3814h = (int) motionEvent.getY(i);
            this.f3825s = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f3819m;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083 A[ADDED_TO_REGION] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m39246a(int r13, int r14, int r15, int r16, int r17, int r18, int r19, int r20, boolean r21) {
        /*
            r12 = this;
            r0 = r12
            int r1 = r12.getOverScrollMode()
            int r2 = r12.computeHorizontalScrollRange()
            int r3 = r12.computeHorizontalScrollExtent()
            r4 = 0
            r5 = 1
            if (r2 <= r3) goto L13
            r2 = 1
            goto L14
        L13:
            r2 = 0
        L14:
            int r3 = r12.computeVerticalScrollRange()
            int r6 = r12.computeVerticalScrollExtent()
            if (r3 <= r6) goto L20
            r3 = 1
            goto L21
        L20:
            r3 = 0
        L21:
            if (r1 == 0) goto L2a
            if (r1 != r5) goto L28
            if (r2 == 0) goto L28
            goto L2a
        L28:
            r2 = 0
            goto L2b
        L2a:
            r2 = 1
        L2b:
            if (r1 == 0) goto L34
            if (r1 != r5) goto L32
            if (r3 == 0) goto L32
            goto L34
        L32:
            r1 = 0
            goto L35
        L34:
            r1 = 1
        L35:
            int r3 = r15 + r13
            if (r2 != 0) goto L3b
            r2 = 0
            goto L3d
        L3b:
            r2 = r19
        L3d:
            int r6 = r16 + r14
            if (r1 != 0) goto L43
            r1 = 0
            goto L45
        L43:
            r1 = r20
        L45:
            int r7 = -r2
            int r2 = r2 + r17
            int r8 = -r1
            int r1 = r1 + r18
            if (r3 <= r2) goto L50
            r7 = r2
        L4e:
            r2 = 1
            goto L55
        L50:
            if (r3 >= r7) goto L53
            goto L4e
        L53:
            r7 = r3
            r2 = 0
        L55:
            if (r6 <= r1) goto L5a
            r6 = r1
        L58:
            r1 = 1
            goto L5f
        L5a:
            if (r6 >= r8) goto L5e
            r6 = r8
            goto L58
        L5e:
            r1 = 0
        L5f:
            if (r1 == 0) goto L7e
            boolean r3 = r12.m39213e(r5)
            if (r3 != 0) goto L7e
            android.widget.OverScroller r3 = r0.f3811e
            r8 = 0
            r9 = 0
            r10 = 0
            int r11 = r12.getScrollRange()
            r13 = r3
            r14 = r7
            r15 = r6
            r16 = r8
            r17 = r9
            r18 = r10
            r19 = r11
            r13.springBack(r14, r15, r16, r17, r18, r19)
        L7e:
            r12.onOverScrolled(r7, r6, r2, r1)
            if (r2 != 0) goto L85
            if (r1 == 0) goto L86
        L85:
            r4 = 1
        L86:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.m39246a(int, int, int, int, int, int, int, int, boolean):boolean");
    }

    /* renamed from: a */
    public final View m39227a(boolean z, int i, int i2) {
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

    /* renamed from: a */
    public boolean m39249a(int i) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !m39234a(findNextFocus, maxScrollAmount, getHeight())) {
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
            m39225b(maxScrollAmount);
        } else {
            findNextFocus.getDrawingRect(this.f3810d);
            offsetDescendantRectToMyCoords(findNextFocus, this.f3810d);
            m39225b(m39240a(this.f3810d));
            findNextFocus.requestFocus(i);
        }
        if (findFocus == null || !findFocus.isFocused() || !m39236a(findFocus)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(VParceledListSlice.MAX_FIRST_IPC_SIZE);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    /* renamed from: a */
    public final boolean m39236a(View view) {
        return !m39234a(view, 0, getHeight());
    }

    /* renamed from: a */
    public final boolean m39234a(View view, int i, int i2) {
        view.getDrawingRect(this.f3810d);
        offsetDescendantRectToMyCoords(view, this.f3810d);
        return this.f3810d.bottom + i >= getScrollY() && this.f3810d.top - i <= getScrollY() + i2;
    }

    /* renamed from: a */
    public final void m39244a(int i, int i2, int i3, boolean z) {
        if (getChildCount() != 0) {
            if (AnimationUtils.currentAnimationTimeMillis() - this.f3809c > 250) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int scrollY = getScrollY();
                OverScroller overScroller = this.f3811e;
                int scrollX = getScrollX();
                overScroller.startScroll(scrollX, scrollY, 0, Math.max(0, Math.min(i2 + scrollY, Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom())))) - scrollY, i3);
                m39228a(z);
            } else {
                if (!this.f3811e.isFinished()) {
                    m39250a();
                }
                scrollBy(i, i2);
            }
            this.f3809c = AnimationUtils.currentAnimationTimeMillis();
        }
    }

    /* renamed from: a */
    public void m39243a(int i, int i2, boolean z) {
        m39222b(i, i2, 250, z);
    }

    /* renamed from: a */
    public final void m39228a(boolean z) {
        if (z) {
            m39217c(2, 1);
        } else {
            m39209g(1);
        }
        this.f3829w = getScrollY();
        ViewCompat.m39662O(this);
    }

    /* renamed from: a */
    public final void m39250a() {
        this.f3811e.abortAnimation();
        m39209g(1);
    }

    /* renamed from: a */
    public final boolean m39239a(Rect rect, boolean z) {
        int a = m39240a(rect);
        boolean z2 = a != 0;
        if (z2) {
            if (z) {
                scrollBy(0, a);
            } else {
                m39224b(0, a);
            }
        }
        return z2;
    }

    /* renamed from: a */
    public int m39240a(Rect rect) {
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
                i2 = rect.top - scrollY;
            } else {
                i2 = rect.bottom - i4;
            }
            return Math.min(i2 + 0, (childAt.getBottom() + layoutParams.bottomMargin) - i3);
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

    /* renamed from: a */
    public static boolean m39230a(View view, View view2) {
        if (view == view2) {
            return true;
        }
        ViewParent parent = view.getParent();
        return (parent instanceof ViewGroup) && m39230a((View) parent, view2);
    }
}
