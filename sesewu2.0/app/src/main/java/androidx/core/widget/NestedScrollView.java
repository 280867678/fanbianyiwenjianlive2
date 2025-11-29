package androidx.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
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
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p458o0.NestedScrollingChild;
import tencent.p458o0.NestedScrollingChildHelper;
import tencent.p458o0.NestedScrollingParent3;
import tencent.p458o0.NestedScrollingParentHelper;
import tencent.p458o0.ScrollingView;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p583s1.outline;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements NestedScrollingParent3, NestedScrollingChild, ScrollingView {

    /* renamed from: A */
    public static final C0120a f862A = new C0120a();

    /* renamed from: B */
    public static final int[] f863B = {16843130};

    /* renamed from: a */
    public long f864a;

    /* renamed from: b */
    public final Rect f865b;

    /* renamed from: c */
    public OverScroller f866c;

    /* renamed from: d */
    public EdgeEffect f867d;

    /* renamed from: e */
    public EdgeEffect f868e;

    /* renamed from: f */
    public int f869f;

    /* renamed from: g */
    public boolean f870g;

    /* renamed from: h */
    public boolean f871h;

    /* renamed from: i */
    public View f872i;

    /* renamed from: j */
    public boolean f873j;

    /* renamed from: k */
    public VelocityTracker f874k;

    /* renamed from: l */
    public boolean f875l;

    /* renamed from: m */
    public boolean f876m;

    /* renamed from: n */
    public int f877n;

    /* renamed from: o */
    public int f878o;

    /* renamed from: p */
    public int f879p;

    /* renamed from: q */
    public int f880q;

    /* renamed from: r */
    public final int[] f881r;

    /* renamed from: s */
    public final int[] f882s;

    /* renamed from: t */
    public int f883t;

    /* renamed from: u */
    public int f884u;

    /* renamed from: v */
    public C0122c f885v;

    /* renamed from: w */
    public final NestedScrollingParentHelper f886w;

    /* renamed from: x */
    public final NestedScrollingChildHelper f887x;

    /* renamed from: y */
    public float f888y;

    /* renamed from: z */
    public AbstractC0121b f889z;

    /* renamed from: androidx.core.widget.NestedScrollView$a */
    /* loaded from: classes.dex */
    public static class C0120a extends AccessibilityDelegateCompat {
        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: c */
        public void mo3216c(View view, AccessibilityEvent accessibilityEvent) {
            this.f15228a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setMaxScrollY(nestedScrollView.getScrollRange());
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: d */
        public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
            int scrollRange;
            this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            bVar.f16854a.setClassName(ScrollView.class.getName());
            if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                bVar.f16854a.setScrollable(true);
                if (nestedScrollView.getScrollY() > 0) {
                    bVar.m5059a(AccessibilityNodeInfoCompat.C4257a.f16861i);
                    bVar.m5059a(AccessibilityNodeInfoCompat.C4257a.f16865m);
                }
                if (nestedScrollView.getScrollY() < scrollRange) {
                    bVar.m5059a(AccessibilityNodeInfoCompat.C4257a.f16860h);
                    bVar.m5059a(AccessibilityNodeInfoCompat.C4257a.f16866n);
                }
            }
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: g */
        public boolean mo6604g(View view, int i, Bundle bundle) {
            if (super.mo6604g(view, i, bundle)) {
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
                    nestedScrollView.m12322B(0 - nestedScrollView.getScrollX(), max - nestedScrollView.getScrollY(), 250, true);
                    return true;
                } else if (i != 16908346) {
                    return false;
                }
            }
            int min = Math.min(nestedScrollView.getScrollY() + ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (min == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.m12322B(0 - nestedScrollView.getScrollX(), min - nestedScrollView.getScrollY(), 250, true);
            return true;
        }
    }

    /* renamed from: androidx.core.widget.NestedScrollView$b */
    /* loaded from: classes.dex */
    public interface AbstractC0121b {
        /* renamed from: a */
        void mo1982a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4);
    }

    /* renamed from: androidx.core.widget.NestedScrollView$c */
    /* loaded from: classes.dex */
    public static class C0122c extends View.BaseSavedState {
        public static final Parcelable.Creator<C0122c> CREATOR = new C0123a();

        /* renamed from: a */
        public int f890a;

        /* renamed from: androidx.core.widget.NestedScrollView$c$a */
        /* loaded from: classes.dex */
        public class C0123a implements Parcelable.Creator<C0122c> {
            @Override // android.os.Parcelable.Creator
            public C0122c createFromParcel(Parcel parcel) {
                return new C0122c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C0122c[] newArray(int i) {
                return new C0122c[i];
            }
        }

        public C0122c(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder T = outline.m3646T("HorizontalScrollView.SavedState{");
            T.append(Integer.toHexString(System.identityHashCode(this)));
            T.append(" scrollPosition=");
            return outline.m3656J(T, this.f890a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f890a);
        }

        public C0122c(Parcel parcel) {
            super(parcel);
            this.f890a = parcel.readInt();
        }
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public static int m12317d(int i, int i2, int i3) {
        if (i2 >= i3 || i < 0) {
            return 0;
        }
        return i2 + i > i3 ? i3 - i2 : i;
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f888y == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                this.f888y = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.f888y;
    }

    /* renamed from: s */
    public static boolean m12307s(View view, View view2) {
        if (view == view2) {
            return true;
        }
        ViewParent parent = view.getParent();
        return (parent instanceof ViewGroup) && m12307s((View) parent, view2);
    }

    /* renamed from: A */
    public final void m12323A(View view) {
        view.getDrawingRect(this.f865b);
        offsetDescendantRectToMyCoords(view, this.f865b);
        int e = m12316e(this.f865b);
        if (e != 0) {
            scrollBy(0, e);
        }
    }

    /* renamed from: B */
    public final void m12322B(int i, int i2, int i3, boolean z) {
        if (getChildCount() != 0) {
            if (AnimationUtils.currentAnimationTimeMillis() - this.f864a > 250) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int scrollY = getScrollY();
                OverScroller overScroller = this.f866c;
                int scrollX = getScrollX();
                overScroller.startScroll(scrollX, scrollY, 0, Math.max(0, Math.min(i2 + scrollY, Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom())))) - scrollY, i3);
                m12301y(z);
            } else {
                if (!this.f866c.isFinished()) {
                    m12319a();
                }
                scrollBy(i, i2);
            }
            this.f864a = AnimationUtils.currentAnimationTimeMillis();
        }
    }

    /* renamed from: C */
    public boolean m12321C(int i, int i2) {
        return this.f887x.m6551k(i, i2);
    }

    /* renamed from: D */
    public void m12320D(int i) {
        this.f887x.m6550l(i);
    }

    /* renamed from: a */
    public final void m12319a() {
        this.f866c.abortAnimation();
        this.f887x.m6550l(1);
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
    public boolean m12318b(int i) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !m12306t(findNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m12314g(maxScrollAmount);
        } else {
            findNextFocus.getDrawingRect(this.f865b);
            offsetDescendantRectToMyCoords(findNextFocus, this.f865b);
            m12314g(m12316e(this.f865b));
            findNextFocus.requestFocus(i);
        }
        if (findFocus != null && findFocus.isFocused() && (!m12306t(findFocus, 0, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: c */
    public void mo6549c(View view, View view2, int i, int i2) {
        NestedScrollingParentHelper kVar = this.f886w;
        if (i2 == 1) {
            kVar.f15279b = i;
        } else {
            kVar.f15278a = i;
        }
        m12321C(2, i2);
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
        if (!this.f866c.isFinished()) {
            this.f866c.computeScrollOffset();
            int currY = this.f866c.getCurrY();
            int i = currY - this.f884u;
            this.f884u = currY;
            int[] iArr = this.f882s;
            boolean z = false;
            iArr[1] = 0;
            m12315f(0, i, iArr, null, 1);
            int i2 = i - this.f882s[1];
            int scrollRange = getScrollRange();
            if (i2 != 0) {
                int scrollY = getScrollY();
                m12303w(0, i2, getScrollX(), scrollY, 0, scrollRange, 0, 0);
                int scrollY2 = getScrollY() - scrollY;
                int i3 = i2 - scrollY2;
                int[] iArr2 = this.f882s;
                iArr2[1] = 0;
                this.f887x.m6556f(0, scrollY2, 0, i3, this.f881r, 1, iArr2);
                i2 = i3 - this.f882s[1];
            }
            if (i2 != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    z = true;
                }
                if (z) {
                    m12312k();
                    if (i2 < 0) {
                        if (this.f867d.isFinished()) {
                            this.f867d.onAbsorb((int) this.f866c.getCurrVelocity());
                        }
                    } else if (this.f868e.isFinished()) {
                        this.f868e.onAbsorb((int) this.f866c.getCurrVelocity());
                    }
                }
                m12319a();
            }
            if (!this.f866c.isFinished()) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                postInvalidateOnAnimation();
                return;
            }
            this.f887x.m6550l(1);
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
        return super.dispatchKeyEvent(keyEvent) || m12311l(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f887x.m6561a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f887x.m6560b(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return m12315f(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f887x.m6557e(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        if (this.f867d != null) {
            int scrollY = getScrollY();
            int i2 = 0;
            if (!this.f867d.isFinished()) {
                int save = canvas.save();
                int width = getWidth();
                int height = getHeight();
                int min = Math.min(0, scrollY);
                if (getClipToPadding()) {
                    width -= getPaddingRight() + getPaddingLeft();
                    i = getPaddingLeft() + 0;
                } else {
                    i = 0;
                }
                if (getClipToPadding()) {
                    height -= getPaddingBottom() + getPaddingTop();
                    min += getPaddingTop();
                }
                canvas.translate(i, min);
                this.f867d.setSize(width, height);
                if (this.f867d.draw(canvas)) {
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    postInvalidateOnAnimation();
                }
                canvas.restoreToCount(save);
            }
            if (!this.f868e.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = getHeight();
                int max = Math.max(getScrollRange(), scrollY) + height2;
                if (getClipToPadding()) {
                    width2 -= getPaddingRight() + getPaddingLeft();
                    i2 = 0 + getPaddingLeft();
                }
                if (getClipToPadding()) {
                    height2 -= getPaddingBottom() + getPaddingTop();
                    max -= getPaddingBottom();
                }
                canvas.translate(i2 - width2, max);
                canvas.rotate(180.0f, width2, 0.0f);
                this.f868e.setSize(width2, height2);
                if (this.f868e.draw(canvas)) {
                    AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                    postInvalidateOnAnimation();
                }
                canvas.restoreToCount(save2);
            }
        }
    }

    /* renamed from: e */
    public int m12316e(Rect rect) {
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
        int i5 = rect.bottom;
        if (i5 > i4 && rect.top > scrollY) {
            if (rect.height() > height) {
                i2 = rect.top - scrollY;
            } else {
                i2 = rect.bottom - i4;
            }
            return Math.min(i2 + 0, (childAt.getBottom() + layoutParams.bottomMargin) - i3);
        } else if (rect.top >= scrollY || i5 >= i4) {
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

    /* renamed from: f */
    public boolean m12315f(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.f887x.m6558d(i, i2, iArr, iArr2, i3);
    }

    /* renamed from: g */
    public final void m12314g(int i) {
        if (i == 0) {
            return;
        }
        if (this.f876m) {
            m12322B(0, i, 250, false);
        } else {
            scrollBy(0, i);
        }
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
        return this.f886w.m6543a();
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
    public final void m12313h() {
        this.f873j = false;
        m12302x();
        this.f887x.m6550l(0);
        EdgeEffect edgeEffect = this.f867d;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            this.f868e.onRelease();
        }
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return m12308r(0);
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: i */
    public void mo6548i(View view, int i) {
        NestedScrollingParentHelper kVar = this.f886w;
        if (i == 1) {
            kVar.f15279b = 0;
        } else {
            kVar.f15278a = 0;
        }
        m12320D(i);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f887x.f15276d;
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: j */
    public void mo6547j(View view, int i, int i2, int[] iArr, int i3) {
        m12315f(i, i2, iArr, null, i3);
    }

    /* renamed from: k */
    public final void m12312k() {
        if (getOverScrollMode() == 2) {
            this.f867d = null;
            this.f868e = null;
        } else if (this.f867d == null) {
            Context context = getContext();
            this.f867d = new EdgeEffect(context);
            this.f868e = new EdgeEffect(context);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m12311l(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.m12311l(android.view.KeyEvent):boolean");
    }

    @Override // tencent.p458o0.NestedScrollingParent3
    /* renamed from: m */
    public void mo6544m(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        m12305u(i4, i5, iArr);
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(FrameLayout.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(FrameLayout.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: n */
    public void mo6546n(View view, int i, int i2, int i3, int i4, int i5) {
        m12305u(i4, i5, null);
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: o */
    public boolean mo6545o(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f871h = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.f873j) {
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

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00eb  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        this.f870g = false;
        View view = this.f872i;
        if (view != null && m12307s(view, this)) {
            m12323A(this.f872i);
        }
        this.f872i = null;
        if (!this.f871h) {
            if (this.f885v != null) {
                scrollTo(getScrollX(), this.f885v.f890a);
                this.f885v = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i5 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int d = m12317d(scrollY, paddingTop, i5);
            if (d != scrollY) {
                scrollTo(getScrollX(), d);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f871h = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f875l && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(FrameLayout.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        m12310p((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        m12315f(i, i2, iArr, null, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        m12305u(i4, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f886w.f15278a = i;
        m12321C(2, 0);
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
        if (view != null && !(true ^ m12306t(view, 0, getHeight()))) {
            return view.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0122c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0122c cVar = (C0122c) parcelable;
        super.onRestoreInstanceState(cVar.getSuperState());
        this.f885v = cVar;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0122c cVar = new C0122c(super.onSaveInstanceState());
        cVar.f890a = getScrollY();
        return cVar;
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        AbstractC0121b bVar = this.f889z;
        if (bVar != null) {
            bVar.mo1982a(this, i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && m12306t(findFocus, 0, i4)) {
            findFocus.getDrawingRect(this.f865b);
            offsetDescendantRectToMyCoords(findFocus, this.f865b);
            m12314g(m12316e(this.f865b));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return (i & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f886w.f15278a = 0;
        m12320D(0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        if (this.f874k == null) {
            this.f874k = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f883t = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(0.0f, this.f883t);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f874k;
                velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f879p);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f880q);
                if (Math.abs(yVelocity) >= this.f878o) {
                    int i = -yVelocity;
                    float f = i;
                    if (!dispatchNestedPreFling(0.0f, f)) {
                        dispatchNestedFling(0.0f, f, true);
                        m12310p(i);
                    }
                } else if (this.f866c.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    postInvalidateOnAnimation();
                }
                this.f880q = -1;
                m12313h();
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f880q);
                if (findPointerIndex == -1) {
                    StringBuilder T = outline.m3646T("Invalid pointerId=");
                    T.append(this.f880q);
                    T.append(" in onTouchEvent");
                    Log.e("NestedScrollView", T.toString());
                } else {
                    int y = (int) motionEvent.getY(findPointerIndex);
                    int i2 = this.f869f - y;
                    if (!this.f873j && Math.abs(i2) > this.f877n) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f873j = true;
                        i2 = i2 > 0 ? i2 - this.f877n : i2 + this.f877n;
                    }
                    int i3 = i2;
                    if (this.f873j) {
                        if (m12315f(0, i3, this.f882s, this.f881r, 0)) {
                            i3 -= this.f882s[1];
                            this.f883t += this.f881r[1];
                        }
                        int i4 = i3;
                        this.f869f = y - this.f881r[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        int overScrollMode = getOverScrollMode();
                        boolean z = overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0);
                        if (m12303w(0, i4, 0, getScrollY(), 0, scrollRange, 0, 0) && !m12308r(0)) {
                            this.f874k.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        int[] iArr = this.f882s;
                        iArr[1] = 0;
                        this.f887x.m6556f(0, scrollY2, 0, i4 - scrollY2, this.f881r, 0, iArr);
                        int i5 = this.f869f;
                        int[] iArr2 = this.f881r;
                        this.f869f = i5 - iArr2[1];
                        this.f883t += iArr2[1];
                        if (z) {
                            int i6 = i4 - this.f882s[1];
                            m12312k();
                            int i7 = scrollY + i6;
                            if (i7 < 0) {
                                this.f867d.onPull(i6 / getHeight(), motionEvent.getX(findPointerIndex) / getWidth());
                                if (!this.f868e.isFinished()) {
                                    this.f868e.onRelease();
                                }
                            } else if (i7 > scrollRange) {
                                this.f868e.onPull(i6 / getHeight(), 1.0f - (motionEvent.getX(findPointerIndex) / getWidth()));
                                if (!this.f867d.isFinished()) {
                                    this.f867d.onRelease();
                                }
                            }
                            EdgeEffect edgeEffect = this.f867d;
                            if (edgeEffect != null && (!edgeEffect.isFinished() || !this.f868e.isFinished())) {
                                AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                                postInvalidateOnAnimation();
                            }
                        }
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f873j && getChildCount() > 0 && this.f866c.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    AtomicInteger atomicInteger3 = ViewCompat.f15283a;
                    postInvalidateOnAnimation();
                }
                this.f880q = -1;
                m12313h();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f869f = (int) motionEvent.getY(actionIndex);
                this.f880q = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m12304v(motionEvent);
                this.f869f = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f880q));
            }
        } else if (getChildCount() == 0) {
            return false;
        } else {
            boolean z2 = !this.f866c.isFinished();
            this.f873j = z2;
            if (z2 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f866c.isFinished()) {
                m12319a();
            }
            this.f869f = (int) motionEvent.getY();
            this.f880q = motionEvent.getPointerId(0);
            m12321C(2, 0);
        }
        VelocityTracker velocityTracker2 = this.f874k;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    /* renamed from: p */
    public void m12310p(int i) {
        if (getChildCount() > 0) {
            this.f866c.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m12301y(true);
        }
    }

    /* renamed from: q */
    public boolean m12309q(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.f865b;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f865b.bottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            Rect rect2 = this.f865b;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f865b;
        return m12300z(i, rect3.top, rect3.bottom);
    }

    /* renamed from: r */
    public boolean m12308r(int i) {
        return this.f887x.m6555g(i) != null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f870g) {
            m12323A(view2);
        } else {
            this.f872i = view2;
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int e = m12316e(rect);
        boolean z2 = e != 0;
        if (z2) {
            if (z) {
                scrollBy(0, e);
            } else {
                m12322B(0, e, 250, false);
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            m12302x();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f870g = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int d = m12317d(i, (getWidth() - getPaddingLeft()) - getPaddingRight(), childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
            int d2 = m12317d(i2, (getHeight() - getPaddingTop()) - getPaddingBottom(), childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
            if (d != getScrollX() || d2 != getScrollY()) {
                super.scrollTo(d, d2);
            }
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.f875l) {
            this.f875l = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        NestedScrollingChildHelper gVar = this.f887x;
        if (gVar.f15276d) {
            View view = gVar.f15275c;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            view.stopNestedScroll();
        }
        gVar.f15276d = z;
    }

    public void setOnScrollChangeListener(AbstractC0121b bVar) {
        this.f889z = bVar;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.f876m = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return this.f887x.m6551k(i, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f887x.m6550l(0);
    }

    /* renamed from: t */
    public final boolean m12306t(View view, int i, int i2) {
        view.getDrawingRect(this.f865b);
        offsetDescendantRectToMyCoords(view, this.f865b);
        return this.f865b.bottom + i >= getScrollY() && this.f865b.top - i <= getScrollY() + i2;
    }

    /* renamed from: u */
    public final void m12305u(int i, int i2, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f887x.m6556f(0, scrollY2, 0, i - scrollY2, null, i2, iArr);
    }

    /* renamed from: v */
    public final void m12304v(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f880q) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f869f = (int) motionEvent.getY(i);
            this.f880q = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f874k;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: w */
    public boolean m12303w(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        boolean z2;
        int overScrollMode = getOverScrollMode();
        boolean z3 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z4 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z5 = overScrollMode == 0 || (overScrollMode == 1 && z3);
        boolean z6 = overScrollMode == 0 || (overScrollMode == 1 && z4);
        int i9 = i3 + i;
        int i10 = !z5 ? 0 : i7;
        int i11 = i4 + i2;
        int i12 = !z6 ? 0 : i8;
        int i13 = -i10;
        int i14 = i10 + i5;
        int i15 = -i12;
        int i16 = i12 + i6;
        if (i9 > i14) {
            i9 = i14;
            z = true;
        } else if (i9 < i13) {
            z = true;
            i9 = i13;
        } else {
            z = false;
        }
        if (i11 > i16) {
            i11 = i16;
            z2 = true;
        } else if (i11 < i15) {
            z2 = true;
            i11 = i15;
        } else {
            z2 = false;
        }
        if (z2 && !m12308r(1)) {
            this.f866c.springBack(i9, i11, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i9, i11, z, z2);
        return z || z2;
    }

    /* renamed from: x */
    public final void m12302x() {
        VelocityTracker velocityTracker = this.f874k;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f874k = null;
        }
    }

    /* renamed from: y */
    public final void m12301y(boolean z) {
        if (z) {
            m12321C(2, 1);
        } else {
            this.f887x.m6550l(1);
        }
        this.f884u = getScrollY();
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        postInvalidateOnAnimation();
    }

    /* renamed from: z */
    public final boolean m12300z(int i, int i2, int i3) {
        boolean z;
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z2 = i == 33;
        ArrayList focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z3 = false;
        for (int i5 = 0; i5 < size; i5++) {
            View view2 = (View) focusables.get(i5);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i2 < bottom && top < i3) {
                boolean z4 = i2 < top && bottom < i3;
                if (view == null) {
                    view = view2;
                    z3 = z4;
                } else {
                    boolean z5 = (z2 && top < view.getTop()) || (!z2 && bottom > view.getBottom());
                    if (z3) {
                        if (z4) {
                            if (!z5) {
                            }
                            view = view2;
                        }
                    } else if (z4) {
                        view = view2;
                        z3 = true;
                    } else {
                        if (!z5) {
                        }
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i2 < scrollY || i3 > i4) {
            m12314g(z2 ? i2 - scrollY : i3 - i4);
            z = true;
        } else {
            z = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i);
        }
        return z;
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f865b = new Rect();
        this.f870g = true;
        this.f871h = false;
        this.f872i = null;
        this.f873j = false;
        this.f876m = true;
        this.f880q = -1;
        this.f881r = new int[2];
        this.f882s = new int[2];
        this.f866c = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(NeuQuant.alpharadbias);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f877n = viewConfiguration.getScaledTouchSlop();
        this.f878o = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f879p = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f863B, i, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f886w = new NestedScrollingParentHelper();
        this.f887x = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        ViewCompat.m6522q(this, f862A);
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
}
