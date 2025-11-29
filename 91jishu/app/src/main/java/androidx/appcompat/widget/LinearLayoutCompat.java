package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import p006b.p007a.C0872j;
import p006b.p028g.p038l.C1101e;
import p006b.p028g.p038l.C1150w;

/* loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* renamed from: a */
    private boolean f832a;

    /* renamed from: b */
    private int f833b;

    /* renamed from: c */
    private int f834c;

    /* renamed from: d */
    private int f835d;

    /* renamed from: e */
    private int f836e;

    /* renamed from: f */
    private int f837f;

    /* renamed from: g */
    private float f838g;

    /* renamed from: h */
    private boolean f839h;

    /* renamed from: i */
    private int[] f840i;

    /* renamed from: j */
    private int[] f841j;

    /* renamed from: k */
    private Drawable f842k;

    /* renamed from: l */
    private int f843l;

    /* renamed from: m */
    private int f844m;

    /* renamed from: n */
    private int f845n;

    /* renamed from: o */
    private int f846o;

    /* renamed from: androidx.appcompat.widget.LinearLayoutCompat$a */
    /* loaded from: classes.dex */
    public static class C0183a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public float f847a;

        /* renamed from: b */
        public int f848b;

        public C0183a(int i, int i2) {
            super(i, i2);
            this.f848b = -1;
            this.f847a = 0.0f;
        }

        public C0183a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f848b = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0872j.f4611n1);
            this.f847a = obtainStyledAttributes.getFloat(C0872j.f4621p1, 0.0f);
            this.f848b = obtainStyledAttributes.getInt(C0872j.f4616o1, -1);
            obtainStyledAttributes.recycle();
        }

        public C0183a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f848b = -1;
        }
    }

    public LinearLayoutCompat(Context context) {
        this(context, null);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f832a = true;
        this.f833b = -1;
        this.f834c = 0;
        this.f836e = 8388659;
        int[] iArr = C0872j.f4561d1;
        C0242g0 m25700v = C0242g0.m25700v(context, attributeSet, iArr, i, 0);
        C1150w.m21533l0(this, context, iArr, attributeSet, m25700v.m25704r(), i, 0);
        int m25711k = m25700v.m25711k(C0872j.f4571f1, -1);
        if (m25711k >= 0) {
            setOrientation(m25711k);
        }
        int m25711k2 = m25700v.m25711k(C0872j.f4566e1, -1);
        if (m25711k2 >= 0) {
            setGravity(m25711k2);
        }
        boolean m25721a = m25700v.m25721a(C0872j.f4576g1, true);
        if (!m25721a) {
            setBaselineAligned(m25721a);
        }
        this.f838g = m25700v.m25713i(C0872j.f4586i1, -1.0f);
        this.f833b = m25700v.m25711k(C0872j.f4581h1, -1);
        this.f839h = m25700v.m25721a(C0872j.f4601l1, false);
        setDividerDrawable(m25700v.m25715g(C0872j.f4591j1));
        this.f845n = m25700v.m25711k(C0872j.f4606m1, 0);
        this.f846o = m25700v.m25716f(C0872j.f4596k1, 0);
        m25700v.m25699w();
    }

    /* renamed from: A */
    private void m25979A(View view, int i, int i2, int i3, int i4) {
        view.layout(i, i2, i3 + i, i4 + i2);
    }

    /* renamed from: k */
    private void m25974k(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View m25966s = m25966s(i3);
            if (m25966s.getVisibility() != 8) {
                C0183a c0183a = (C0183a) m25966s.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) c0183a).height == -1) {
                    int i4 = ((ViewGroup.MarginLayoutParams) c0183a).width;
                    ((ViewGroup.MarginLayoutParams) c0183a).width = m25966s.getMeasuredWidth();
                    measureChildWithMargins(m25966s, i2, 0, makeMeasureSpec, 0);
                    ((ViewGroup.MarginLayoutParams) c0183a).width = i4;
                }
            }
        }
    }

    /* renamed from: l */
    private void m25973l(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View m25966s = m25966s(i3);
            if (m25966s.getVisibility() != 8) {
                C0183a c0183a = (C0183a) m25966s.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) c0183a).width == -1) {
                    int i4 = ((ViewGroup.MarginLayoutParams) c0183a).height;
                    ((ViewGroup.MarginLayoutParams) c0183a).height = m25966s.getMeasuredHeight();
                    measureChildWithMargins(m25966s, makeMeasureSpec, 0, i2, 0);
                    ((ViewGroup.MarginLayoutParams) c0183a).height = i4;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0183a;
    }

    /* renamed from: g */
    void m25978g(Canvas canvas) {
        int right;
        int left;
        int i;
        int virtualChildCount = getVirtualChildCount();
        boolean m25642b = C0258m0.m25642b(this);
        for (int i2 = 0; i2 < virtualChildCount; i2++) {
            View m25966s = m25966s(i2);
            if (m25966s != null && m25966s.getVisibility() != 8 && m25964t(i2)) {
                C0183a c0183a = (C0183a) m25966s.getLayoutParams();
                m25975j(canvas, m25642b ? m25966s.getRight() + ((ViewGroup.MarginLayoutParams) c0183a).rightMargin : (m25966s.getLeft() - ((ViewGroup.MarginLayoutParams) c0183a).leftMargin) - this.f843l);
            }
        }
        if (m25964t(virtualChildCount)) {
            View m25966s2 = m25966s(virtualChildCount - 1);
            if (m25966s2 != null) {
                C0183a c0183a2 = (C0183a) m25966s2.getLayoutParams();
                if (m25642b) {
                    left = m25966s2.getLeft();
                    i = ((ViewGroup.MarginLayoutParams) c0183a2).leftMargin;
                    right = (left - i) - this.f843l;
                } else {
                    right = m25966s2.getRight() + ((ViewGroup.MarginLayoutParams) c0183a2).rightMargin;
                }
            } else if (m25642b) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                i = getPaddingRight();
                right = (left - i) - this.f843l;
            }
            m25975j(canvas, right);
        }
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.f833b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.f833b;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f833b != 0) {
                throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            }
            return -1;
        }
        int i3 = this.f834c;
        if (this.f835d == 1 && (i = this.f836e & 112) != 48) {
            if (i == 16) {
                i3 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f837f) / 2;
            } else if (i == 80) {
                i3 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f837f;
            }
        }
        return i3 + ((ViewGroup.MarginLayoutParams) ((C0183a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f833b;
    }

    public Drawable getDividerDrawable() {
        return this.f842k;
    }

    public int getDividerPadding() {
        return this.f846o;
    }

    public int getDividerWidth() {
        return this.f843l;
    }

    public int getGravity() {
        return this.f836e;
    }

    public int getOrientation() {
        return this.f835d;
    }

    public int getShowDividers() {
        return this.f845n;
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f838g;
    }

    /* renamed from: h */
    void m25977h(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i = 0; i < virtualChildCount; i++) {
            View m25966s = m25966s(i);
            if (m25966s != null && m25966s.getVisibility() != 8 && m25964t(i)) {
                m25976i(canvas, (m25966s.getTop() - ((ViewGroup.MarginLayoutParams) ((C0183a) m25966s.getLayoutParams())).topMargin) - this.f844m);
            }
        }
        if (m25964t(virtualChildCount)) {
            View m25966s2 = m25966s(virtualChildCount - 1);
            m25976i(canvas, m25966s2 == null ? (getHeight() - getPaddingBottom()) - this.f844m : m25966s2.getBottom() + ((ViewGroup.MarginLayoutParams) ((C0183a) m25966s2.getLayoutParams())).bottomMargin);
        }
    }

    /* renamed from: i */
    void m25976i(Canvas canvas, int i) {
        this.f842k.setBounds(getPaddingLeft() + this.f846o, i, (getWidth() - getPaddingRight()) - this.f846o, this.f844m + i);
        this.f842k.draw(canvas);
    }

    /* renamed from: j */
    void m25975j(Canvas canvas, int i) {
        this.f842k.setBounds(i, getPaddingTop() + this.f846o, this.f843l + i, (getHeight() - getPaddingBottom()) - this.f846o);
        this.f842k.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* renamed from: m */
    public C0183a generateDefaultLayoutParams() {
        int i = this.f835d;
        if (i == 0) {
            return new C0183a(-2, -2);
        }
        if (i != 1) {
            return null;
        }
        return new C0183a(-1, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: n */
    public C0183a generateLayoutParams(AttributeSet attributeSet) {
        return new C0183a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* renamed from: o */
    public C0183a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0183a(layoutParams);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f842k == null) {
            return;
        }
        if (this.f835d == 1) {
            m25977h(canvas);
        } else {
            m25978g(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f835d == 1) {
            m25962v(i, i2, i3, i4);
        } else {
            m25963u(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f835d == 1) {
            m25958z(i, i2);
        } else {
            m25960x(i, i2);
        }
    }

    /* renamed from: p */
    int m25969p(View view, int i) {
        return 0;
    }

    /* renamed from: q */
    int m25968q(View view) {
        return 0;
    }

    /* renamed from: r */
    int m25967r(View view) {
        return 0;
    }

    /* renamed from: s */
    View m25966s(int i) {
        return getChildAt(i);
    }

    public void setBaselineAligned(boolean z) {
        this.f832a = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.f833b = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f842k) {
            return;
        }
        this.f842k = drawable;
        boolean z = false;
        if (drawable != null) {
            this.f843l = drawable.getIntrinsicWidth();
            this.f844m = drawable.getIntrinsicHeight();
        } else {
            this.f843l = 0;
            this.f844m = 0;
        }
        if (drawable == null) {
            z = true;
        }
        setWillNotDraw(z);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.f846o = i;
    }

    public void setGravity(int i) {
        if (this.f836e != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f836e = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.f836e;
        if ((8388615 & i3) != i2) {
            this.f836e = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    /* renamed from: setMeasureWithLargestChildEnabled */
    public void m25965x9c1b269f(boolean z) {
        this.f839h = z;
    }

    public void setOrientation(int i) {
        if (this.f835d != i) {
            this.f835d = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.f845n) {
            requestLayout();
        }
        this.f845n = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.f836e;
        if ((i3 & 112) != i2) {
            this.f836e = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.f838g = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: t */
    public boolean m25964t(int i) {
        if (i == 0) {
            return (this.f845n & 1) != 0;
        } else if (i == getChildCount()) {
            return (this.f845n & 4) != 0;
        } else if ((this.f845n & 2) == 0) {
            return false;
        } else {
            for (int i2 = i - 1; i2 >= 0; i2--) {
                if (getChildAt(i2).getVisibility() != 8) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e3  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void m25963u(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean m25642b = C0258m0.m25642b(this);
        int paddingTop = getPaddingTop();
        int i14 = i4 - i2;
        int paddingBottom = i14 - getPaddingBottom();
        int paddingBottom2 = (i14 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i15 = this.f836e;
        int i16 = i15 & 112;
        boolean z = this.f832a;
        int[] iArr = this.f840i;
        int[] iArr2 = this.f841j;
        int m21797b = C1101e.m21797b(8388615 & i15, C1150w.m21599B(this));
        int paddingLeft = m21797b != 1 ? m21797b != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.f837f : getPaddingLeft() + (((i3 - i) - this.f837f) / 2);
        if (m25642b) {
            i5 = virtualChildCount - 1;
            i6 = -1;
        } else {
            i5 = 0;
            i6 = 1;
        }
        int i17 = 0;
        while (i17 < virtualChildCount) {
            int i18 = i5 + (i6 * i17);
            View m25966s = m25966s(i18);
            if (m25966s == null) {
                paddingLeft += m25959y(i18);
            } else if (m25966s.getVisibility() != 8) {
                int measuredWidth = m25966s.getMeasuredWidth();
                int measuredHeight = m25966s.getMeasuredHeight();
                C0183a c0183a = (C0183a) m25966s.getLayoutParams();
                int i19 = i17;
                if (z) {
                    i7 = virtualChildCount;
                    if (((ViewGroup.MarginLayoutParams) c0183a).height != -1) {
                        i8 = m25966s.getBaseline();
                        i9 = c0183a.f848b;
                        if (i9 < 0) {
                            i9 = i16;
                        }
                        i10 = i9 & 112;
                        i11 = i16;
                        if (i10 != 16) {
                            i12 = ((((paddingBottom2 - measuredHeight) / 2) + paddingTop) + ((ViewGroup.MarginLayoutParams) c0183a).topMargin) - ((ViewGroup.MarginLayoutParams) c0183a).bottomMargin;
                        } else if (i10 == 48) {
                            i12 = ((ViewGroup.MarginLayoutParams) c0183a).topMargin + paddingTop;
                            if (i8 != -1) {
                                i12 += iArr[1] - i8;
                            }
                        } else if (i10 != 80) {
                            i12 = paddingTop;
                        } else {
                            i12 = (paddingBottom - measuredHeight) - ((ViewGroup.MarginLayoutParams) c0183a).bottomMargin;
                            if (i8 != -1) {
                                i12 -= iArr2[2] - (m25966s.getMeasuredHeight() - i8);
                            }
                        }
                        if (m25964t(i18)) {
                            paddingLeft += this.f843l;
                        }
                        int i20 = ((ViewGroup.MarginLayoutParams) c0183a).leftMargin + paddingLeft;
                        i13 = paddingTop;
                        m25979A(m25966s, i20 + m25968q(m25966s), i12, measuredWidth, measuredHeight);
                        i17 = i19 + m25969p(m25966s, i18);
                        paddingLeft = i20 + measuredWidth + ((ViewGroup.MarginLayoutParams) c0183a).rightMargin + m25967r(m25966s);
                        i17++;
                        virtualChildCount = i7;
                        i16 = i11;
                        paddingTop = i13;
                    }
                } else {
                    i7 = virtualChildCount;
                }
                i8 = -1;
                i9 = c0183a.f848b;
                if (i9 < 0) {
                }
                i10 = i9 & 112;
                i11 = i16;
                if (i10 != 16) {
                }
                if (m25964t(i18)) {
                }
                int i202 = ((ViewGroup.MarginLayoutParams) c0183a).leftMargin + paddingLeft;
                i13 = paddingTop;
                m25979A(m25966s, i202 + m25968q(m25966s), i12, measuredWidth, measuredHeight);
                i17 = i19 + m25969p(m25966s, i18);
                paddingLeft = i202 + measuredWidth + ((ViewGroup.MarginLayoutParams) c0183a).rightMargin + m25967r(m25966s);
                i17++;
                virtualChildCount = i7;
                i16 = i11;
                paddingTop = i13;
            }
            i13 = paddingTop;
            i7 = virtualChildCount;
            i11 = i16;
            i17++;
            virtualChildCount = i7;
            i16 = i11;
            paddingTop = i13;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void m25962v(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int paddingLeft = getPaddingLeft();
        int i7 = i3 - i;
        int paddingRight = i7 - getPaddingRight();
        int paddingRight2 = (i7 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i8 = this.f836e;
        int i9 = i8 & 112;
        int i10 = i8 & 8388615;
        int paddingTop = i9 != 16 ? i9 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.f837f : getPaddingTop() + (((i4 - i2) - this.f837f) / 2);
        int i11 = 0;
        while (i11 < virtualChildCount) {
            View m25966s = m25966s(i11);
            if (m25966s == null) {
                paddingTop += m25959y(i11);
            } else if (m25966s.getVisibility() != 8) {
                int measuredWidth = m25966s.getMeasuredWidth();
                int measuredHeight = m25966s.getMeasuredHeight();
                C0183a c0183a = (C0183a) m25966s.getLayoutParams();
                int i12 = c0183a.f848b;
                if (i12 < 0) {
                    i12 = i10;
                }
                int m21797b = C1101e.m21797b(i12, C1150w.m21599B(this)) & 7;
                if (m21797b == 1) {
                    i5 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((ViewGroup.MarginLayoutParams) c0183a).leftMargin;
                } else if (m21797b != 5) {
                    i6 = ((ViewGroup.MarginLayoutParams) c0183a).leftMargin + paddingLeft;
                    int i13 = i6;
                    if (m25964t(i11)) {
                        paddingTop += this.f844m;
                    }
                    int i14 = paddingTop + ((ViewGroup.MarginLayoutParams) c0183a).topMargin;
                    m25979A(m25966s, i13, i14 + m25968q(m25966s), measuredWidth, measuredHeight);
                    i11 += m25969p(m25966s, i11);
                    paddingTop = i14 + measuredHeight + ((ViewGroup.MarginLayoutParams) c0183a).bottomMargin + m25967r(m25966s);
                } else {
                    i5 = paddingRight - measuredWidth;
                }
                i6 = i5 - ((ViewGroup.MarginLayoutParams) c0183a).rightMargin;
                int i132 = i6;
                if (m25964t(i11)) {
                }
                int i142 = paddingTop + ((ViewGroup.MarginLayoutParams) c0183a).topMargin;
                m25979A(m25966s, i132, i142 + m25968q(m25966s), measuredWidth, measuredHeight);
                i11 += m25969p(m25966s, i11);
                paddingTop = i142 + measuredHeight + ((ViewGroup.MarginLayoutParams) c0183a).bottomMargin + m25967r(m25966s);
            }
            i11++;
        }
    }

    /* renamed from: w */
    void m25961w(View view, int i, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x03a1, code lost:
        if (r8 > 0) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x03ae, code lost:
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03af, code lost:
        r14.measure(android.view.View.MeasureSpec.makeMeasureSpec(r8, r3), r0);
        r9 = android.view.View.combineMeasuredStates(r9, r14.getMeasuredState() & (-16777216));
        r0 = r0;
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x03ac, code lost:
        if (r8 < 0) goto L175;
     */
    /* JADX WARN: Removed duplicated region for block: B:198:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ce  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void m25960x(int i, int i2) {
        int[] iArr;
        int i3;
        int max;
        int i4;
        int i5;
        int max2;
        int i6;
        int i7;
        int i8;
        float f;
        int i9;
        boolean z;
        int baseline;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z2;
        boolean z3;
        View view;
        int max3;
        int i15;
        boolean z4;
        int measuredHeight;
        int m25969p;
        int baseline2;
        int i16;
        this.f837f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (this.f840i == null || this.f841j == null) {
            this.f840i = new int[4];
            this.f841j = new int[4];
        }
        int[] iArr2 = this.f840i;
        int[] iArr3 = this.f841j;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        boolean z5 = this.f832a;
        boolean z6 = this.f839h;
        int i17 = 1073741824;
        boolean z7 = mode == 1073741824;
        float f2 = 0.0f;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        boolean z8 = false;
        int i23 = 0;
        boolean z9 = true;
        boolean z10 = false;
        while (true) {
            iArr = iArr3;
            if (i18 >= virtualChildCount) {
                break;
            }
            View m25966s = m25966s(i18);
            if (m25966s == null) {
                this.f837f += m25959y(i18);
            } else if (m25966s.getVisibility() == 8) {
                i18 += m25969p(m25966s, i18);
            } else {
                if (m25964t(i18)) {
                    this.f837f += this.f843l;
                }
                C0183a c0183a = (C0183a) m25966s.getLayoutParams();
                float f3 = c0183a.f847a;
                float f4 = f2 + f3;
                if (mode == i17 && ((ViewGroup.MarginLayoutParams) c0183a).width == 0 && f3 > 0.0f) {
                    int i24 = this.f837f;
                    this.f837f = z7 ? i24 + ((ViewGroup.MarginLayoutParams) c0183a).leftMargin + ((ViewGroup.MarginLayoutParams) c0183a).rightMargin : Math.max(i24, ((ViewGroup.MarginLayoutParams) c0183a).leftMargin + i24 + ((ViewGroup.MarginLayoutParams) c0183a).rightMargin);
                    if (z5) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        m25966s.measure(makeMeasureSpec, makeMeasureSpec);
                        i14 = i18;
                        z2 = z6;
                        z3 = z5;
                        view = m25966s;
                    } else {
                        i14 = i18;
                        z2 = z6;
                        z3 = z5;
                        view = m25966s;
                        i15 = 1073741824;
                        z8 = true;
                        if (mode2 == i15 && ((ViewGroup.MarginLayoutParams) c0183a).height == -1) {
                            z4 = true;
                            z10 = true;
                        } else {
                            z4 = false;
                        }
                        int i25 = ((ViewGroup.MarginLayoutParams) c0183a).topMargin + ((ViewGroup.MarginLayoutParams) c0183a).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i25;
                        i23 = View.combineMeasuredStates(i23, view.getMeasuredState());
                        if (z3 && (baseline2 = view.getBaseline()) != -1) {
                            i16 = c0183a.f848b;
                            if (i16 < 0) {
                                i16 = this.f836e;
                            }
                            int i26 = (((i16 & 112) >> 4) & (-2)) >> 1;
                            iArr2[i26] = Math.max(iArr2[i26], baseline2);
                            iArr[i26] = Math.max(iArr[i26], measuredHeight - baseline2);
                        }
                        i20 = Math.max(i20, measuredHeight);
                        z9 = !z9 && ((ViewGroup.MarginLayoutParams) c0183a).height == -1;
                        if (c0183a.f847a <= 0.0f) {
                            if (!z4) {
                                i25 = measuredHeight;
                            }
                            i22 = Math.max(i22, i25);
                        } else {
                            int i27 = i22;
                            if (!z4) {
                                i25 = measuredHeight;
                            }
                            i21 = Math.max(i21, i25);
                            i22 = i27;
                        }
                        int i28 = i14;
                        m25969p = m25969p(view, i28) + i28;
                        f2 = f4;
                        i18 = m25969p + 1;
                        iArr3 = iArr;
                        z6 = z2;
                        z5 = z3;
                        i17 = 1073741824;
                    }
                } else {
                    if (((ViewGroup.MarginLayoutParams) c0183a).width != 0 || f3 <= 0.0f) {
                        i13 = Integer.MIN_VALUE;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c0183a).width = -2;
                        i13 = 0;
                    }
                    i14 = i18;
                    int i29 = i13;
                    z2 = z6;
                    z3 = z5;
                    m25961w(m25966s, i14, i, f4 == 0.0f ? this.f837f : 0, i2, 0);
                    if (i29 != Integer.MIN_VALUE) {
                        ((ViewGroup.MarginLayoutParams) c0183a).width = i29;
                    }
                    int measuredWidth = m25966s.getMeasuredWidth();
                    if (z7) {
                        view = m25966s;
                        max3 = this.f837f + ((ViewGroup.MarginLayoutParams) c0183a).leftMargin + measuredWidth + ((ViewGroup.MarginLayoutParams) c0183a).rightMargin + m25967r(view);
                    } else {
                        view = m25966s;
                        int i30 = this.f837f;
                        max3 = Math.max(i30, i30 + measuredWidth + ((ViewGroup.MarginLayoutParams) c0183a).leftMargin + ((ViewGroup.MarginLayoutParams) c0183a).rightMargin + m25967r(view));
                    }
                    this.f837f = max3;
                    if (z2) {
                        i19 = Math.max(measuredWidth, i19);
                    }
                }
                i15 = 1073741824;
                if (mode2 == i15) {
                }
                z4 = false;
                int i252 = ((ViewGroup.MarginLayoutParams) c0183a).topMargin + ((ViewGroup.MarginLayoutParams) c0183a).bottomMargin;
                measuredHeight = view.getMeasuredHeight() + i252;
                i23 = View.combineMeasuredStates(i23, view.getMeasuredState());
                if (z3) {
                    i16 = c0183a.f848b;
                    if (i16 < 0) {
                    }
                    int i262 = (((i16 & 112) >> 4) & (-2)) >> 1;
                    iArr2[i262] = Math.max(iArr2[i262], baseline2);
                    iArr[i262] = Math.max(iArr[i262], measuredHeight - baseline2);
                }
                i20 = Math.max(i20, measuredHeight);
                if (!z9) {
                }
                if (c0183a.f847a <= 0.0f) {
                }
                int i282 = i14;
                m25969p = m25969p(view, i282) + i282;
                f2 = f4;
                i18 = m25969p + 1;
                iArr3 = iArr;
                z6 = z2;
                z5 = z3;
                i17 = 1073741824;
            }
            m25969p = i18;
            z2 = z6;
            z3 = z5;
            i18 = m25969p + 1;
            iArr3 = iArr;
            z6 = z2;
            z5 = z3;
            i17 = 1073741824;
        }
        boolean z11 = z6;
        boolean z12 = z5;
        int i31 = i20;
        int i32 = i21;
        int i33 = i22;
        int i34 = i23;
        if (this.f837f > 0 && m25964t(virtualChildCount)) {
            this.f837f += this.f843l;
        }
        if (iArr2[1] == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) {
            max = i31;
            i3 = i34;
        } else {
            i3 = i34;
            max = Math.max(i31, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        }
        if (z11 && (mode == Integer.MIN_VALUE || mode == 0)) {
            this.f837f = 0;
            int i35 = 0;
            while (i35 < virtualChildCount) {
                View m25966s2 = m25966s(i35);
                if (m25966s2 == null) {
                    this.f837f += m25959y(i35);
                } else if (m25966s2.getVisibility() == 8) {
                    i35 += m25969p(m25966s2, i35);
                } else {
                    C0183a c0183a2 = (C0183a) m25966s2.getLayoutParams();
                    int i36 = this.f837f;
                    if (z7) {
                        this.f837f = i36 + ((ViewGroup.MarginLayoutParams) c0183a2).leftMargin + i19 + ((ViewGroup.MarginLayoutParams) c0183a2).rightMargin + m25967r(m25966s2);
                    } else {
                        i12 = max;
                        this.f837f = Math.max(i36, i36 + i19 + ((ViewGroup.MarginLayoutParams) c0183a2).leftMargin + ((ViewGroup.MarginLayoutParams) c0183a2).rightMargin + m25967r(m25966s2));
                        i35++;
                        max = i12;
                    }
                }
                i12 = max;
                i35++;
                max = i12;
            }
        }
        int i37 = max;
        int paddingLeft = this.f837f + getPaddingLeft() + getPaddingRight();
        this.f837f = paddingLeft;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, 0);
        int i38 = (16777215 & resolveSizeAndState) - this.f837f;
        if (z8 || (i38 != 0 && f2 > 0.0f)) {
            float f5 = this.f838g;
            if (f5 > 0.0f) {
                f2 = f5;
            }
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            this.f837f = 0;
            int i39 = i32;
            int i40 = i3;
            int i41 = -1;
            int i42 = 0;
            while (i42 < virtualChildCount) {
                View m25966s3 = m25966s(i42);
                if (m25966s3 == null || m25966s3.getVisibility() == 8) {
                    i7 = i38;
                    i8 = virtualChildCount;
                } else {
                    C0183a c0183a3 = (C0183a) m25966s3.getLayoutParams();
                    float f6 = c0183a3.f847a;
                    if (f6 > 0.0f) {
                        int i43 = (int) ((i38 * f6) / f2);
                        float f7 = f2 - f6;
                        int i44 = i38 - i43;
                        i8 = virtualChildCount;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) c0183a3).topMargin + ((ViewGroup.MarginLayoutParams) c0183a3).bottomMargin, ((ViewGroup.MarginLayoutParams) c0183a3).height);
                        if (((ViewGroup.MarginLayoutParams) c0183a3).width == 0) {
                            i11 = 1073741824;
                            if (mode == 1073741824) {
                            }
                        } else {
                            i11 = 1073741824;
                        }
                        i43 = m25966s3.getMeasuredWidth() + i43;
                    } else {
                        i7 = i38;
                        i8 = virtualChildCount;
                    }
                    int i45 = this.f837f;
                    if (z7) {
                        this.f837f = i45 + m25966s3.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0183a3).leftMargin + ((ViewGroup.MarginLayoutParams) c0183a3).rightMargin + m25967r(m25966s3);
                        f = f2;
                    } else {
                        f = f2;
                        this.f837f = Math.max(i45, m25966s3.getMeasuredWidth() + i45 + ((ViewGroup.MarginLayoutParams) c0183a3).leftMargin + ((ViewGroup.MarginLayoutParams) c0183a3).rightMargin + m25967r(m25966s3));
                    }
                    boolean z13 = mode2 != 1073741824 && ((ViewGroup.MarginLayoutParams) c0183a3).height == -1;
                    int i46 = ((ViewGroup.MarginLayoutParams) c0183a3).topMargin + ((ViewGroup.MarginLayoutParams) c0183a3).bottomMargin;
                    int measuredHeight2 = m25966s3.getMeasuredHeight() + i46;
                    i41 = Math.max(i41, measuredHeight2);
                    if (!z13) {
                        i46 = measuredHeight2;
                    }
                    int max4 = Math.max(i39, i46);
                    if (z9) {
                        i9 = -1;
                        if (((ViewGroup.MarginLayoutParams) c0183a3).height == -1) {
                            z = true;
                            if (z12 && (baseline = m25966s3.getBaseline()) != i9) {
                                i10 = c0183a3.f848b;
                                if (i10 < 0) {
                                    i10 = this.f836e;
                                }
                                int i47 = (((i10 & 112) >> 4) & (-2)) >> 1;
                                iArr2[i47] = Math.max(iArr2[i47], baseline);
                                iArr[i47] = Math.max(iArr[i47], measuredHeight2 - baseline);
                            }
                            z9 = z;
                            i39 = max4;
                            f2 = f;
                        }
                    } else {
                        i9 = -1;
                    }
                    z = false;
                    if (z12) {
                        i10 = c0183a3.f848b;
                        if (i10 < 0) {
                        }
                        int i472 = (((i10 & 112) >> 4) & (-2)) >> 1;
                        iArr2[i472] = Math.max(iArr2[i472], baseline);
                        iArr[i472] = Math.max(iArr[i472], measuredHeight2 - baseline);
                    }
                    z9 = z;
                    i39 = max4;
                    f2 = f;
                }
                i42++;
                i38 = i7;
                virtualChildCount = i8;
            }
            i4 = i2;
            i5 = virtualChildCount;
            this.f837f += getPaddingLeft() + getPaddingRight();
            max2 = (iArr2[1] == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) ? i41 : Math.max(i41, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
            i6 = i39;
            i3 = i40;
        } else {
            i6 = Math.max(i32, i33);
            if (z11 && mode != 1073741824) {
                for (int i48 = 0; i48 < virtualChildCount; i48++) {
                    View m25966s4 = m25966s(i48);
                    if (m25966s4 != null && m25966s4.getVisibility() != 8 && ((C0183a) m25966s4.getLayoutParams()).f847a > 0.0f) {
                        m25966s4.measure(View.MeasureSpec.makeMeasureSpec(i19, 1073741824), View.MeasureSpec.makeMeasureSpec(m25966s4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i4 = i2;
            i5 = virtualChildCount;
            max2 = i37;
        }
        if (z9 || mode2 == 1073741824) {
            i6 = max2;
        }
        setMeasuredDimension(resolveSizeAndState | (i3 & (-16777216)), View.resolveSizeAndState(Math.max(i6 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i4, i3 << 16));
        if (z10) {
            m25974k(i5, i);
        }
    }

    /* renamed from: y */
    int m25959y(int i) {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:148:0x02ce, code lost:
        if (r15 > 0) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02db, code lost:
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02dc, code lost:
        r13.measure(r0, android.view.View.MeasureSpec.makeMeasureSpec(r15, r10));
        r1 = android.view.View.combineMeasuredStates(r1, r13.getMeasuredState() & (-256));
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02d9, code lost:
        if (r15 < 0) goto L149;
     */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0319  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void m25958z(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        int i10;
        int max;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        View view;
        int max2;
        boolean z2;
        int max3;
        this.f837f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i19 = this.f833b;
        boolean z3 = this.f839h;
        float f = 0.0f;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        boolean z4 = false;
        boolean z5 = true;
        boolean z6 = false;
        while (true) {
            int i26 = 8;
            int i27 = i23;
            if (i25 >= virtualChildCount) {
                int i28 = i20;
                int i29 = i22;
                int i30 = i24;
                int i31 = virtualChildCount;
                int i32 = mode2;
                int i33 = i21;
                if (this.f837f > 0) {
                    i3 = i31;
                    if (m25964t(i3)) {
                        this.f837f += this.f844m;
                    }
                } else {
                    i3 = i31;
                }
                if (z3 && (i32 == Integer.MIN_VALUE || i32 == 0)) {
                    this.f837f = 0;
                    int i34 = 0;
                    while (i34 < i3) {
                        View m25966s = m25966s(i34);
                        if (m25966s == null) {
                            max = this.f837f + m25959y(i34);
                        } else if (m25966s.getVisibility() == i26) {
                            i34 += m25969p(m25966s, i34);
                            i34++;
                            i26 = 8;
                        } else {
                            C0183a c0183a = (C0183a) m25966s.getLayoutParams();
                            int i35 = this.f837f;
                            max = Math.max(i35, i35 + i29 + ((ViewGroup.MarginLayoutParams) c0183a).topMargin + ((ViewGroup.MarginLayoutParams) c0183a).bottomMargin + m25967r(m25966s));
                        }
                        this.f837f = max;
                        i34++;
                        i26 = 8;
                    }
                }
                int paddingTop = this.f837f + getPaddingTop() + getPaddingBottom();
                this.f837f = paddingTop;
                int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, 0);
                int i36 = (16777215 & resolveSizeAndState) - this.f837f;
                if (z4 || (i36 != 0 && f > 0.0f)) {
                    float f2 = this.f838g;
                    if (f2 > 0.0f) {
                        f = f2;
                    }
                    this.f837f = 0;
                    int i37 = i36;
                    int i38 = i30;
                    i4 = i28;
                    int i39 = 0;
                    while (i39 < i3) {
                        View m25966s2 = m25966s(i39);
                        if (m25966s2.getVisibility() == 8) {
                            i7 = i37;
                        } else {
                            C0183a c0183a2 = (C0183a) m25966s2.getLayoutParams();
                            float f3 = c0183a2.f847a;
                            if (f3 > 0.0f) {
                                int i40 = (int) ((i37 * f3) / f);
                                float f4 = f - f3;
                                i7 = i37 - i40;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) c0183a2).leftMargin + ((ViewGroup.MarginLayoutParams) c0183a2).rightMargin, ((ViewGroup.MarginLayoutParams) c0183a2).width);
                                if (((ViewGroup.MarginLayoutParams) c0183a2).height == 0) {
                                    i10 = 1073741824;
                                    if (i32 == 1073741824) {
                                    }
                                } else {
                                    i10 = 1073741824;
                                }
                                i40 = m25966s2.getMeasuredHeight() + i40;
                            } else {
                                i7 = i37;
                            }
                            int i41 = ((ViewGroup.MarginLayoutParams) c0183a2).leftMargin + ((ViewGroup.MarginLayoutParams) c0183a2).rightMargin;
                            int measuredWidth = m25966s2.getMeasuredWidth() + i41;
                            i33 = Math.max(i33, measuredWidth);
                            float f5 = f;
                            if (mode != 1073741824) {
                                i8 = i4;
                                i9 = -1;
                                if (((ViewGroup.MarginLayoutParams) c0183a2).width == -1) {
                                    z = true;
                                    if (!z) {
                                        i41 = measuredWidth;
                                    }
                                    int max4 = Math.max(i38, i41);
                                    boolean z7 = !z5 && ((ViewGroup.MarginLayoutParams) c0183a2).width == i9;
                                    int i42 = this.f837f;
                                    this.f837f = Math.max(i42, m25966s2.getMeasuredHeight() + i42 + ((ViewGroup.MarginLayoutParams) c0183a2).topMargin + ((ViewGroup.MarginLayoutParams) c0183a2).bottomMargin + m25967r(m25966s2));
                                    z5 = z7;
                                    i4 = i8;
                                    i38 = max4;
                                    f = f5;
                                }
                            } else {
                                i8 = i4;
                                i9 = -1;
                            }
                            z = false;
                            if (!z) {
                            }
                            int max42 = Math.max(i38, i41);
                            if (!z5) {
                            }
                            int i422 = this.f837f;
                            this.f837f = Math.max(i422, m25966s2.getMeasuredHeight() + i422 + ((ViewGroup.MarginLayoutParams) c0183a2).topMargin + ((ViewGroup.MarginLayoutParams) c0183a2).bottomMargin + m25967r(m25966s2));
                            z5 = z7;
                            i4 = i8;
                            i38 = max42;
                            f = f5;
                        }
                        i39++;
                        i37 = i7;
                    }
                    i5 = i;
                    this.f837f += getPaddingTop() + getPaddingBottom();
                    i6 = i38;
                } else {
                    i6 = Math.max(i30, i27);
                    if (z3 && i32 != 1073741824) {
                        for (int i43 = 0; i43 < i3; i43++) {
                            View m25966s3 = m25966s(i43);
                            if (m25966s3 != null && m25966s3.getVisibility() != 8 && ((C0183a) m25966s3.getLayoutParams()).f847a > 0.0f) {
                                m25966s3.measure(View.MeasureSpec.makeMeasureSpec(m25966s3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i29, 1073741824));
                            }
                        }
                    }
                    i5 = i;
                    i4 = i28;
                }
                if (z5 || mode == 1073741824) {
                    i6 = i33;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(i6 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i5, i4), resolveSizeAndState);
                if (!z6) {
                    return;
                }
                m25973l(i3, i2);
                return;
            }
            View m25966s4 = m25966s(i25);
            if (m25966s4 == null) {
                this.f837f += m25959y(i25);
                i14 = virtualChildCount;
                i15 = mode2;
                i23 = i27;
            } else {
                int i44 = i20;
                if (m25966s4.getVisibility() == 8) {
                    i25 += m25969p(m25966s4, i25);
                    i14 = virtualChildCount;
                    i23 = i27;
                    i20 = i44;
                    i15 = mode2;
                } else {
                    if (m25964t(i25)) {
                        this.f837f += this.f844m;
                    }
                    C0183a c0183a3 = (C0183a) m25966s4.getLayoutParams();
                    float f6 = c0183a3.f847a;
                    float f7 = f + f6;
                    if (mode2 == 1073741824 && ((ViewGroup.MarginLayoutParams) c0183a3).height == 0 && f6 > 0.0f) {
                        int i45 = this.f837f;
                        this.f837f = Math.max(i45, ((ViewGroup.MarginLayoutParams) c0183a3).topMargin + i45 + ((ViewGroup.MarginLayoutParams) c0183a3).bottomMargin);
                        max2 = i22;
                        view = m25966s4;
                        i17 = i24;
                        i12 = i44;
                        i13 = i21;
                        z4 = true;
                        i14 = virtualChildCount;
                        i15 = mode2;
                        i16 = i27;
                        i18 = i25;
                    } else {
                        int i46 = i21;
                        if (((ViewGroup.MarginLayoutParams) c0183a3).height != 0 || f6 <= 0.0f) {
                            i11 = Integer.MIN_VALUE;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c0183a3).height = -2;
                            i11 = 0;
                        }
                        i12 = i44;
                        int i47 = i11;
                        i13 = i46;
                        int i48 = i22;
                        i14 = virtualChildCount;
                        i15 = mode2;
                        i16 = i27;
                        i17 = i24;
                        i18 = i25;
                        m25961w(m25966s4, i25, i, 0, i2, f7 == 0.0f ? this.f837f : 0);
                        if (i47 != Integer.MIN_VALUE) {
                            ((ViewGroup.MarginLayoutParams) c0183a3).height = i47;
                        }
                        int measuredHeight = m25966s4.getMeasuredHeight();
                        int i49 = this.f837f;
                        view = m25966s4;
                        this.f837f = Math.max(i49, i49 + measuredHeight + ((ViewGroup.MarginLayoutParams) c0183a3).topMargin + ((ViewGroup.MarginLayoutParams) c0183a3).bottomMargin + m25967r(view));
                        max2 = z3 ? Math.max(measuredHeight, i48) : i48;
                    }
                    if (i19 >= 0 && i19 == i18 + 1) {
                        this.f834c = this.f837f;
                    }
                    if (i18 < i19 && c0183a3.f847a > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode == 1073741824 || ((ViewGroup.MarginLayoutParams) c0183a3).width != -1) {
                        z2 = false;
                    } else {
                        z2 = true;
                        z6 = true;
                    }
                    int i50 = ((ViewGroup.MarginLayoutParams) c0183a3).leftMargin + ((ViewGroup.MarginLayoutParams) c0183a3).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i50;
                    int max5 = Math.max(i13, measuredWidth2);
                    int combineMeasuredStates = View.combineMeasuredStates(i12, view.getMeasuredState());
                    z5 = z5 && ((ViewGroup.MarginLayoutParams) c0183a3).width == -1;
                    if (c0183a3.f847a > 0.0f) {
                        if (!z2) {
                            i50 = measuredWidth2;
                        }
                        i23 = Math.max(i16, i50);
                        max3 = i17;
                    } else {
                        if (!z2) {
                            i50 = measuredWidth2;
                        }
                        max3 = Math.max(i17, i50);
                        i23 = i16;
                    }
                    i22 = max2;
                    f = f7;
                    i24 = max3;
                    i20 = combineMeasuredStates;
                    i25 = m25969p(view, i18) + i18;
                    i21 = max5;
                }
            }
            i25++;
            mode2 = i15;
            virtualChildCount = i14;
        }
    }
}
