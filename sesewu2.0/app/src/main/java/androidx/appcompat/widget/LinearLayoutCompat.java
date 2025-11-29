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
import android.widget.LinearLayout;
import com.umeng.commonsdk.statistics.UMErrorCode;
import tencent.p271i.C2348b;
import tencent.p333k.AppCompatResources;
import tencent.p458o0.ViewCompat;
import tencent.p488p.C4242o0;
import tencent.p583s1.outline;

/* loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* renamed from: a */
    public boolean f310a;

    /* renamed from: b */
    public int f311b;

    /* renamed from: c */
    public int f312c;

    /* renamed from: d */
    public int f313d;

    /* renamed from: e */
    public int f314e;

    /* renamed from: f */
    public int f315f;

    /* renamed from: g */
    public float f316g;

    /* renamed from: h */
    public boolean f317h;

    /* renamed from: i */
    public int[] f318i;

    /* renamed from: j */
    public int[] f319j;

    /* renamed from: k */
    public Drawable f320k;

    /* renamed from: l */
    public int f321l;

    /* renamed from: m */
    public int f322m;

    /* renamed from: n */
    public int f323n;

    /* renamed from: o */
    public int f324o;

    /* renamed from: androidx.appcompat.widget.LinearLayoutCompat$a */
    /* loaded from: classes.dex */
    public static class C0055a extends LinearLayout.LayoutParams {
        public C0055a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0055a(int i, int i2) {
            super(i, i2);
        }

        public C0055a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public LinearLayoutCompat(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0055a;
    }

    /* renamed from: f */
    public void m12502f(Canvas canvas, int i) {
        this.f320k.setBounds(getPaddingLeft() + this.f324o, i, (getWidth() - getPaddingRight()) - this.f324o, this.f322m + i);
        this.f320k.draw(canvas);
    }

    /* renamed from: g */
    public void m12501g(Canvas canvas, int i) {
        this.f320k.setBounds(i, getPaddingTop() + this.f324o, this.f321l + i, (getHeight() - getPaddingBottom()) - this.f324o);
        this.f320k.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.f311b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.f311b;
        if (childCount > i2) {
            View childAt = getChildAt(i2);
            int baseline = childAt.getBaseline();
            if (baseline != -1) {
                int i3 = this.f312c;
                if (this.f313d == 1 && (i = this.f314e & UMErrorCode.E_UM_BE_DEFLATE_FAILED) != 48) {
                    if (i == 16) {
                        i3 = outline.m3593x(((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom(), this.f315f, 2, i3);
                    } else if (i == 80) {
                        i3 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f315f;
                    }
                }
                return i3 + ((LinearLayout.LayoutParams) ((C0055a) childAt.getLayoutParams())).topMargin + baseline;
            } else if (this.f311b == 0) {
                return -1;
            } else {
                throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            }
        } else {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
    }

    public int getBaselineAlignedChildIndex() {
        return this.f311b;
    }

    public Drawable getDividerDrawable() {
        return this.f320k;
    }

    public int getDividerPadding() {
        return this.f324o;
    }

    public int getDividerWidth() {
        return this.f321l;
    }

    public int getGravity() {
        return this.f314e;
    }

    public int getOrientation() {
        return this.f313d;
    }

    public int getShowDividers() {
        return this.f323n;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f316g;
    }

    /* renamed from: h */
    public C0055a generateDefaultLayoutParams() {
        int i = this.f313d;
        if (i == 0) {
            return new C0055a(-2, -2);
        }
        if (i == 1) {
            return new C0055a(-1, -2);
        }
        return null;
    }

    /* renamed from: i */
    public C0055a generateLayoutParams(AttributeSet attributeSet) {
        return new C0055a(getContext(), attributeSet);
    }

    /* renamed from: j */
    public C0055a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0055a(layoutParams);
    }

    /* renamed from: k */
    public int m12497k() {
        return 0;
    }

    /* renamed from: l */
    public int m12496l() {
        return 0;
    }

    /* renamed from: m */
    public int m12495m() {
        return 0;
    }

    /* renamed from: n */
    public boolean m12494n(int i) {
        if (i == 0) {
            return (this.f323n & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.f323n & 4) != 0;
        }
        if ((this.f323n & 2) == 0) {
            return false;
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (getChildAt(i2).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: o */
    public void m12493o(View view, int i, int i2, int i3, int i4) {
        measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (this.f320k != null) {
            int i6 = 0;
            if (this.f313d == 1) {
                int virtualChildCount = getVirtualChildCount();
                while (i6 < virtualChildCount) {
                    View childAt = getChildAt(i6);
                    if (!(childAt == null || childAt.getVisibility() == 8 || !m12494n(i6))) {
                        m12502f(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((C0055a) childAt.getLayoutParams())).topMargin) - this.f322m);
                    }
                    i6++;
                }
                if (m12494n(virtualChildCount)) {
                    View childAt2 = getChildAt(virtualChildCount - 1);
                    if (childAt2 == null) {
                        i5 = (getHeight() - getPaddingBottom()) - this.f322m;
                    } else {
                        i5 = childAt2.getBottom() + ((LinearLayout.LayoutParams) ((C0055a) childAt2.getLayoutParams())).bottomMargin;
                    }
                    m12502f(canvas, i5);
                    return;
                }
                return;
            }
            int virtualChildCount2 = getVirtualChildCount();
            boolean b = C4242o0.m5130b(this);
            while (i6 < virtualChildCount2) {
                View childAt3 = getChildAt(i6);
                if (!(childAt3 == null || childAt3.getVisibility() == 8 || !m12494n(i6))) {
                    C0055a aVar = (C0055a) childAt3.getLayoutParams();
                    if (b) {
                        i4 = childAt3.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin;
                    } else {
                        i4 = (childAt3.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.f321l;
                    }
                    m12501g(canvas, i4);
                }
                i6++;
            }
            if (m12494n(virtualChildCount2)) {
                View childAt4 = getChildAt(virtualChildCount2 - 1);
                if (childAt4 != null) {
                    C0055a aVar2 = (C0055a) childAt4.getLayoutParams();
                    if (b) {
                        i3 = childAt4.getLeft() - ((LinearLayout.LayoutParams) aVar2).leftMargin;
                        i2 = this.f321l;
                        i = i3 - i2;
                        m12501g(canvas, i);
                    }
                    i = childAt4.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                    m12501g(canvas, i);
                } else if (b) {
                    i = getPaddingLeft();
                    m12501g(canvas, i);
                } else {
                    i3 = getWidth() - getPaddingRight();
                    i2 = this.f321l;
                    i = i3 - i2;
                    m12501g(canvas, i);
                }
            }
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

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b7  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x08ab  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:430:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r39, int r40) {
        /*
            Method dump skipped, instructions count: 2323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.onMeasure(int, int):void");
    }

    /* renamed from: p */
    public int m12492p() {
        return 0;
    }

    public void setBaselineAligned(boolean z) {
        this.f310a = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i < 0 || i >= getChildCount()) {
            StringBuilder T = outline.m3646T("base aligned child index out of range (0, ");
            T.append(getChildCount());
            T.append(")");
            throw new IllegalArgumentException(T.toString());
        }
        this.f311b = i;
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable != this.f320k) {
            this.f320k = drawable;
            boolean z = false;
            if (drawable != null) {
                this.f321l = drawable.getIntrinsicWidth();
                this.f322m = drawable.getIntrinsicHeight();
            } else {
                this.f321l = 0;
                this.f322m = 0;
            }
            if (drawable == null) {
                z = true;
            }
            setWillNotDraw(z);
            requestLayout();
        }
    }

    public void setDividerPadding(int i) {
        this.f324o = i;
    }

    public void setGravity(int i) {
        if (this.f314e != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & UMErrorCode.E_UM_BE_DEFLATE_FAILED) == 0) {
                i |= 48;
            }
            this.f314e = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.f314e;
        if ((8388615 & i3) != i2) {
            this.f314e = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.f317h = z;
    }

    public void setOrientation(int i) {
        if (this.f313d != i) {
            this.f313d = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.f323n) {
            requestLayout();
        }
        this.f323n = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        int i3 = this.f314e;
        if ((i3 & UMErrorCode.E_UM_BE_DEFLATE_FAILED) != i2) {
            this.f314e = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.f316g = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Drawable drawable;
        int resourceId;
        this.f310a = true;
        this.f311b = -1;
        this.f312c = 0;
        this.f314e = 8388659;
        int[] iArr = C2348b.f10453n;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        ViewCompat.m6523p(this, context, iArr, attributeSet, obtainStyledAttributes, i, 0);
        int i2 = obtainStyledAttributes.getInt(1, -1);
        if (i2 >= 0) {
            setOrientation(i2);
        }
        int i3 = obtainStyledAttributes.getInt(0, -1);
        if (i3 >= 0) {
            setGravity(i3);
        }
        boolean z = obtainStyledAttributes.getBoolean(2, true);
        if (!z) {
            setBaselineAligned(z);
        }
        this.f316g = obtainStyledAttributes.getFloat(4, -1.0f);
        this.f311b = obtainStyledAttributes.getInt(3, -1);
        this.f317h = obtainStyledAttributes.getBoolean(7, false);
        if (!obtainStyledAttributes.hasValue(5) || (resourceId = obtainStyledAttributes.getResourceId(5, 0)) == 0) {
            drawable = obtainStyledAttributes.getDrawable(5);
        } else {
            drawable = AppCompatResources.m7561a(context, resourceId);
        }
        setDividerDrawable(drawable);
        this.f323n = obtainStyledAttributes.getInt(8, 0);
        this.f324o = obtainStyledAttributes.getDimensionPixelSize(6, 0);
        obtainStyledAttributes.recycle();
    }
}
