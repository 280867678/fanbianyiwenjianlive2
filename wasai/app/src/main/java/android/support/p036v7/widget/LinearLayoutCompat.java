package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.support.p025v4.view.GravityCompat;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: android.support.v7.widget.as */
/* loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* renamed from: a */
    private boolean f3941a;

    /* renamed from: b */
    private int f3942b;

    /* renamed from: c */
    private int f3943c;

    /* renamed from: d */
    private int f3944d;

    /* renamed from: e */
    private int f3945e;

    /* renamed from: f */
    private int f3946f;

    /* renamed from: g */
    private float f3947g;

    /* renamed from: h */
    private boolean f3948h;

    /* renamed from: i */
    private int[] f3949i;

    /* renamed from: j */
    private int[] f3950j;

    /* renamed from: k */
    private Drawable f3951k;

    /* renamed from: l */
    private int f3952l;

    /* renamed from: m */
    private int f3953m;

    /* renamed from: n */
    private int f3954n;

    /* renamed from: o */
    private int f3955o;

    /* renamed from: a */
    int m22237a(View view) {
        return 0;
    }

    /* renamed from: a */
    int m22236a(View view, int i) {
        return 0;
    }

    /* renamed from: b */
    int m22227b(View view) {
        return 0;
    }

    /* renamed from: d */
    int m22223d(int i) {
        return 0;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(Context context) {
        this(context, null);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3941a = true;
        this.f3942b = -1;
        this.f3943c = 0;
        this.f3945e = 8388659;
        TintTypedArray a = TintTypedArray.m22005a(context, attributeSet, C0512a.C0522j.LinearLayoutCompat, i, 0);
        int a2 = a.m22010a(C0512a.C0522j.LinearLayoutCompat_android_orientation, -1);
        if (a2 >= 0) {
            setOrientation(a2);
        }
        int a3 = a.m22010a(C0512a.C0522j.LinearLayoutCompat_android_gravity, -1);
        if (a3 >= 0) {
            setGravity(a3);
        }
        boolean a4 = a.m22008a(C0512a.C0522j.LinearLayoutCompat_android_baselineAligned, true);
        if (!a4) {
            setBaselineAligned(a4);
        }
        this.f3947g = a.m22011a(C0512a.C0522j.LinearLayoutCompat_android_weightSum, -1.0f);
        this.f3942b = a.m22010a(C0512a.C0522j.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
        this.f3948h = a.m22008a(C0512a.C0522j.LinearLayoutCompat_measureWithLargestChild, false);
        setDividerDrawable(a.m22012a(C0512a.C0522j.LinearLayoutCompat_divider));
        this.f3954n = a.m22010a(C0512a.C0522j.LinearLayoutCompat_showDividers, 0);
        this.f3955o = a.m21997e(C0512a.C0522j.LinearLayoutCompat_dividerPadding, 0);
        a.m22013a();
    }

    public void setShowDividers(int i) {
        if (i != this.f3954n) {
            requestLayout();
        }
        this.f3954n = i;
    }

    public int getShowDividers() {
        return this.f3954n;
    }

    public Drawable getDividerDrawable() {
        return this.f3951k;
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable != this.f3951k) {
            this.f3951k = drawable;
            boolean z = false;
            if (drawable != null) {
                this.f3952l = drawable.getIntrinsicWidth();
                this.f3953m = drawable.getIntrinsicHeight();
            } else {
                this.f3952l = 0;
                this.f3953m = 0;
            }
            if (drawable == null) {
                z = true;
            }
            setWillNotDraw(z);
            requestLayout();
        }
    }

    public void setDividerPadding(int i) {
        this.f3955o = i;
    }

    public int getDividerPadding() {
        return this.f3955o;
    }

    public int getDividerWidth() {
        return this.f3952l;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f3951k != null) {
            if (this.f3944d == 1) {
                m22239a(canvas);
            } else {
                m22230b(canvas);
            }
        }
    }

    /* renamed from: a */
    void m22239a(Canvas canvas) {
        int i;
        int virtualChildCount = getVirtualChildCount();
        for (int i2 = 0; i2 < virtualChildCount; i2++) {
            View b = m22233b(i2);
            if (!(b == null || b.getVisibility() == 8 || !m22225c(i2))) {
                m22238a(canvas, (b.getTop() - ((C0745a) b.getLayoutParams()).topMargin) - this.f3953m);
            }
        }
        if (m22225c(virtualChildCount)) {
            View b2 = m22233b(virtualChildCount - 1);
            if (b2 == null) {
                i = (getHeight() - getPaddingBottom()) - this.f3953m;
            } else {
                i = b2.getBottom() + ((C0745a) b2.getLayoutParams()).bottomMargin;
            }
            m22238a(canvas, i);
        }
    }

    /* renamed from: b */
    void m22230b(Canvas canvas) {
        int i;
        int i2;
        int virtualChildCount = getVirtualChildCount();
        boolean a = C0776by.m21893a(this);
        for (int i3 = 0; i3 < virtualChildCount; i3++) {
            View b = m22233b(i3);
            if (!(b == null || b.getVisibility() == 8 || !m22225c(i3))) {
                C0745a aVar = (C0745a) b.getLayoutParams();
                if (a) {
                    i2 = b.getRight() + aVar.rightMargin;
                } else {
                    i2 = (b.getLeft() - aVar.leftMargin) - this.f3952l;
                }
                m22229b(canvas, i2);
            }
        }
        if (m22225c(virtualChildCount)) {
            View b2 = m22233b(virtualChildCount - 1);
            if (b2 != null) {
                C0745a aVar2 = (C0745a) b2.getLayoutParams();
                if (a) {
                    i = (b2.getLeft() - aVar2.leftMargin) - this.f3952l;
                } else {
                    i = b2.getRight() + aVar2.rightMargin;
                }
            } else if (a) {
                i = getPaddingLeft();
            } else {
                i = (getWidth() - getPaddingRight()) - this.f3952l;
            }
            m22229b(canvas, i);
        }
    }

    /* renamed from: a */
    void m22238a(Canvas canvas, int i) {
        this.f3951k.setBounds(getPaddingLeft() + this.f3955o, i, (getWidth() - getPaddingRight()) - this.f3955o, this.f3953m + i);
        this.f3951k.draw(canvas);
    }

    /* renamed from: b */
    void m22229b(Canvas canvas, int i) {
        this.f3951k.setBounds(i, getPaddingTop() + this.f3955o, this.f3952l + i, (getHeight() - getPaddingBottom()) - this.f3955o);
        this.f3951k.draw(canvas);
    }

    public void setBaselineAligned(boolean z) {
        this.f3941a = z;
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.f3948h = z;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.f3942b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.f3942b;
        if (childCount > i2) {
            View childAt = getChildAt(i2);
            int baseline = childAt.getBaseline();
            if (baseline != -1) {
                int i3 = this.f3943c;
                if (this.f3944d == 1 && (i = this.f3945e & 112) != 48) {
                    if (i == 16) {
                        i3 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f3946f) / 2;
                    } else if (i == 80) {
                        i3 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f3946f;
                    }
                }
                return i3 + ((C0745a) childAt.getLayoutParams()).topMargin + baseline;
            } else if (this.f3942b == 0) {
                return -1;
            } else {
                throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            }
        } else {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
    }

    public int getBaselineAlignedChildIndex() {
        return this.f3942b;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i < 0 || i >= getChildCount()) {
            throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
        }
        this.f3942b = i;
    }

    /* renamed from: b */
    View m22233b(int i) {
        return getChildAt(i);
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f3947g;
    }

    public void setWeightSum(float f) {
        this.f3947g = Math.max(0.0f, f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f3944d == 1) {
            m22241a(i, i2);
        } else {
            m22232b(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public boolean m22225c(int i) {
        if (i == 0) {
            return (this.f3954n & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.f3954n & 4) != 0;
        }
        if ((this.f3954n & 2) == 0) {
            return false;
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (getChildAt(i2).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0333  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m22241a(int r34, int r35) {
        /*
            Method dump skipped, instructions count: 926
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.LinearLayoutCompat.m22241a(int, int):void");
    }

    /* renamed from: c */
    private void m22224c(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
        for (int i3 = 0; i3 < i; i3++) {
            View b = m22233b(i3);
            if (b.getVisibility() != 8) {
                C0745a aVar = (C0745a) b.getLayoutParams();
                if (aVar.width == -1) {
                    int i4 = aVar.height;
                    aVar.height = b.getMeasuredHeight();
                    measureChildWithMargins(b, makeMeasureSpec, 0, i2, 0);
                    aVar.height = i4;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e8  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m22232b(int r39, int r40) {
        /*
            Method dump skipped, instructions count: 1341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.LinearLayoutCompat.m22232b(int, int):void");
    }

    /* renamed from: d */
    private void m22222d(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
        for (int i3 = 0; i3 < i; i3++) {
            View b = m22233b(i3);
            if (b.getVisibility() != 8) {
                C0745a aVar = (C0745a) b.getLayoutParams();
                if (aVar.height == -1) {
                    int i4 = aVar.width;
                    aVar.width = b.getMeasuredWidth();
                    measureChildWithMargins(b, i2, 0, makeMeasureSpec, 0);
                    aVar.width = i4;
                }
            }
        }
    }

    /* renamed from: a */
    void m22234a(View view, int i, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f3944d == 1) {
            m22240a(i, i2, i3, i4);
        } else {
            m22231b(i, i2, i3, i4);
        }
    }

    /* renamed from: a */
    void m22240a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int paddingLeft = getPaddingLeft();
        int i7 = i3 - i;
        int paddingRight = i7 - getPaddingRight();
        int paddingRight2 = (i7 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i8 = this.f3945e;
        int i9 = i8 & 112;
        int i10 = i8 & 8388615;
        if (i9 != 16) {
            i5 = i9 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.f3946f;
        } else {
            i5 = getPaddingTop() + (((i4 - i2) - this.f3946f) / 2);
        }
        int i11 = 0;
        while (i11 < virtualChildCount) {
            View b = m22233b(i11);
            if (b == null) {
                i5 += m22223d(i11);
            } else if (b.getVisibility() != 8) {
                int measuredWidth = b.getMeasuredWidth();
                int measuredHeight = b.getMeasuredHeight();
                C0745a aVar = (C0745a) b.getLayoutParams();
                i10 = aVar.f3957h;
                if (i10 < 0) {
                }
                int a = GravityCompat.m23753a(i10, ViewCompat.m23671f(this)) & 7;
                if (a == 1) {
                    i6 = ((((paddingRight2 - measuredWidth) / 2) + paddingLeft) + aVar.leftMargin) - aVar.rightMargin;
                } else if (a != 5) {
                    i6 = aVar.leftMargin + paddingLeft;
                } else {
                    i6 = (paddingRight - measuredWidth) - aVar.rightMargin;
                }
                if (m22225c(i11)) {
                    i5 += this.f3953m;
                }
                int i12 = i5 + aVar.topMargin;
                m22235a(b, i6, i12 + m22237a(b), measuredWidth, measuredHeight);
                i5 = i12 + measuredHeight + aVar.bottomMargin + m22227b(b);
                i11 += m22236a(b, i11);
            }
            i11++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m22231b(int r25, int r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.LinearLayoutCompat.m22231b(int, int, int, int):void");
    }

    /* renamed from: a */
    private void m22235a(View view, int i, int i2, int i3, int i4) {
        view.layout(i, i2, i3 + i, i4 + i2);
    }

    public void setOrientation(int i) {
        if (this.f3944d != i) {
            this.f3944d = i;
            requestLayout();
        }
    }

    public int getOrientation() {
        return this.f3944d;
    }

    public void setGravity(int i) {
        if (this.f3945e != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f3945e = i;
            requestLayout();
        }
    }

    public int getGravity() {
        return this.f3945e;
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.f3945e;
        if ((8388615 & i3) != i2) {
            this.f3945e = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.f3945e;
        if ((i3 & 112) != i2) {
            this.f3945e = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    /* renamed from: b */
    public C0745a generateLayoutParams(AttributeSet attributeSet) {
        return new C0745a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public C0745a generateDefaultLayoutParams() {
        int i = this.f3944d;
        if (i == 0) {
            return new C0745a(-2, -2);
        }
        if (i == 1) {
            return new C0745a(-1, -2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C0745a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0745a(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0745a;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(LinearLayoutCompat.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(LinearLayoutCompat.class.getName());
    }

    /* compiled from: LinearLayoutCompat.java */
    /* renamed from: android.support.v7.widget.as$a */
    /* loaded from: classes.dex */
    public static class C0745a extends ViewGroup.MarginLayoutParams {

        /* renamed from: g */
        public float f3956g;

        /* renamed from: h */
        public int f3957h;

        public C0745a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3957h = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0512a.C0522j.LinearLayoutCompat_Layout);
            this.f3956g = obtainStyledAttributes.getFloat(C0512a.C0522j.LinearLayoutCompat_Layout_android_layout_weight, 0.0f);
            this.f3957h = obtainStyledAttributes.getInt(C0512a.C0522j.LinearLayoutCompat_Layout_android_layout_gravity, -1);
            obtainStyledAttributes.recycle();
        }

        public C0745a(int i, int i2) {
            super(i, i2);
            this.f3957h = -1;
            this.f3956g = 0.0f;
        }

        public C0745a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3957h = -1;
        }
    }
}
