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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* renamed from: e */
    public static final int f1128e = 0;

    /* renamed from: f */
    public static final int f1129f = 1;

    /* renamed from: g */
    public static final int f1130g = 0;

    /* renamed from: h */
    public static final int f1131h = 1;

    /* renamed from: i */
    public static final int f1132i = 2;

    /* renamed from: j */
    public static final int f1133j = 4;

    /* renamed from: q */
    private static final int f1134q = 4;

    /* renamed from: r */
    private static final int f1135r = 0;

    /* renamed from: s */
    private static final int f1136s = 1;

    /* renamed from: t */
    private static final int f1137t = 2;

    /* renamed from: u */
    private static final int f1138u = 3;

    /* renamed from: v */
    private static final String f1139v = "androidx.appcompat.widget.LinearLayoutCompat";

    /* renamed from: A */
    private int f1140A;

    /* renamed from: a */
    private boolean f1141a;

    /* renamed from: b */
    private int f1142b;

    /* renamed from: c */
    private int f1143c;

    /* renamed from: d */
    private int f1144d;

    /* renamed from: k */
    private int f1145k;

    /* renamed from: l */
    private int f1146l;

    /* renamed from: m */
    private float f1147m;

    /* renamed from: n */
    private boolean f1148n;

    /* renamed from: o */
    private int[] f1149o;

    /* renamed from: p */
    private int[] f1150p;

    /* renamed from: w */
    private Drawable f1151w;

    /* renamed from: x */
    private int f1152x;

    /* renamed from: y */
    private int f1153y;

    /* renamed from: z */
    private int f1154z;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface DividerMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface OrientationMode {
    }

    /* renamed from: a */
    int m42977a(View view) {
        return 0;
    }

    /* renamed from: a */
    int m42976a(View view, int i) {
        return 0;
    }

    /* renamed from: b */
    int m42967b(View view) {
        return 0;
    }

    /* renamed from: d */
    int m42963d(int i) {
        return 0;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(@NonNull Context context) {
        this(context, null);
    }

    public LinearLayoutCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1141a = true;
        this.f1142b = -1;
        this.f1143c = 0;
        this.f1145k = 8388659;
        TintTypedArray a = TintTypedArray.m42708a(context, attributeSet, C0060R.styleable.LinearLayoutCompat, i, 0);
        ViewCompat.m39072a(this, context, C0060R.styleable.LinearLayoutCompat, attributeSet, a.m42719a(), i, 0);
        int a2 = a.m42716a(C0060R.styleable.LinearLayoutCompat_android_orientation, -1);
        if (a2 >= 0) {
            setOrientation(a2);
        }
        int a3 = a.m42716a(C0060R.styleable.LinearLayoutCompat_android_gravity, -1);
        if (a3 >= 0) {
            setGravity(a3);
        }
        boolean a4 = a.m42711a(C0060R.styleable.LinearLayoutCompat_android_baselineAligned, true);
        if (!a4) {
            setBaselineAligned(a4);
        }
        this.f1147m = a.m42717a(C0060R.styleable.LinearLayoutCompat_android_weightSum, -1.0f);
        this.f1142b = a.m42716a(C0060R.styleable.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
        this.f1148n = a.m42711a(C0060R.styleable.LinearLayoutCompat_measureWithLargestChild, false);
        setDividerDrawable(a.m42718a(C0060R.styleable.LinearLayoutCompat_divider));
        this.f1154z = a.m42716a(C0060R.styleable.LinearLayoutCompat_showDividers, 0);
        this.f1140A = a.m42695e(C0060R.styleable.LinearLayoutCompat_dividerPadding, 0);
        a.m42694f();
    }

    public void setShowDividers(int i) {
        if (i != this.f1154z) {
            requestLayout();
        }
        this.f1154z = i;
    }

    public int getShowDividers() {
        return this.f1154z;
    }

    public Drawable getDividerDrawable() {
        return this.f1151w;
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable != this.f1151w) {
            this.f1151w = drawable;
            boolean z = false;
            if (drawable != null) {
                this.f1152x = drawable.getIntrinsicWidth();
                this.f1153y = drawable.getIntrinsicHeight();
            } else {
                this.f1152x = 0;
                this.f1153y = 0;
            }
            if (drawable == null) {
                z = true;
            }
            setWillNotDraw(z);
            requestLayout();
        }
    }

    public void setDividerPadding(int i) {
        this.f1140A = i;
    }

    public int getDividerPadding() {
        return this.f1140A;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int getDividerWidth() {
        return this.f1152x;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f1151w != null) {
            if (this.f1144d == 1) {
                m42979a(canvas);
            } else {
                m42970b(canvas);
            }
        }
    }

    /* renamed from: a */
    void m42979a(Canvas canvas) {
        int i;
        int virtualChildCount = getVirtualChildCount();
        for (int i2 = 0; i2 < virtualChildCount; i2++) {
            View b = m42973b(i2);
            if (!(b == null || b.getVisibility() == 8 || !m42965c(i2))) {
                m42978a(canvas, (b.getTop() - ((LayoutParams) b.getLayoutParams()).topMargin) - this.f1153y);
            }
        }
        if (m42965c(virtualChildCount)) {
            View b2 = m42973b(virtualChildCount - 1);
            if (b2 == null) {
                i = (getHeight() - getPaddingBottom()) - this.f1153y;
            } else {
                i = b2.getBottom() + ((LayoutParams) b2.getLayoutParams()).bottomMargin;
            }
            m42978a(canvas, i);
        }
    }

    /* renamed from: b */
    void m42970b(Canvas canvas) {
        int i;
        int i2;
        int virtualChildCount = getVirtualChildCount();
        boolean a = ViewUtils.m42660a(this);
        for (int i3 = 0; i3 < virtualChildCount; i3++) {
            View b = m42973b(i3);
            if (!(b == null || b.getVisibility() == 8 || !m42965c(i3))) {
                LayoutParams layoutParams = (LayoutParams) b.getLayoutParams();
                if (a) {
                    i2 = b.getRight() + layoutParams.rightMargin;
                } else {
                    i2 = (b.getLeft() - layoutParams.leftMargin) - this.f1152x;
                }
                m42969b(canvas, i2);
            }
        }
        if (m42965c(virtualChildCount)) {
            View b2 = m42973b(virtualChildCount - 1);
            if (b2 != null) {
                LayoutParams layoutParams2 = (LayoutParams) b2.getLayoutParams();
                if (a) {
                    i = (b2.getLeft() - layoutParams2.leftMargin) - this.f1152x;
                } else {
                    i = b2.getRight() + layoutParams2.rightMargin;
                }
            } else if (a) {
                i = getPaddingLeft();
            } else {
                i = (getWidth() - getPaddingRight()) - this.f1152x;
            }
            m42969b(canvas, i);
        }
    }

    /* renamed from: a */
    void m42978a(Canvas canvas, int i) {
        this.f1151w.setBounds(getPaddingLeft() + this.f1140A, i, (getWidth() - getPaddingRight()) - this.f1140A, this.f1153y + i);
        this.f1151w.draw(canvas);
    }

    /* renamed from: b */
    void m42969b(Canvas canvas, int i) {
        this.f1151w.setBounds(i, getPaddingTop() + this.f1140A, this.f1152x + i, (getHeight() - getPaddingBottom()) - this.f1140A);
        this.f1151w.draw(canvas);
    }

    /* renamed from: k */
    public boolean m42960k() {
        return this.f1141a;
    }

    public void setBaselineAligned(boolean z) {
        this.f1141a = z;
    }

    /* renamed from: l */
    public boolean m42959l() {
        return this.f1148n;
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.f1148n = z;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.f1142b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.f1142b;
        if (childCount > i2) {
            View childAt = getChildAt(i2);
            int baseline = childAt.getBaseline();
            if (baseline != -1) {
                int i3 = this.f1143c;
                if (this.f1144d == 1 && (i = this.f1145k & 112) != 48) {
                    if (i == 16) {
                        i3 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f1146l) / 2;
                    } else if (i == 80) {
                        i3 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f1146l;
                    }
                }
                return i3 + ((LayoutParams) childAt.getLayoutParams()).topMargin + baseline;
            } else if (this.f1142b == 0) {
                return -1;
            } else {
                throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            }
        } else {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
    }

    public int getBaselineAlignedChildIndex() {
        return this.f1142b;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i < 0 || i >= getChildCount()) {
            throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
        }
        this.f1142b = i;
    }

    /* renamed from: b */
    View m42973b(int i) {
        return getChildAt(i);
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f1147m;
    }

    public void setWeightSum(float f) {
        this.f1147m = Math.max(0.0f, f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f1144d == 1) {
            m42981a(i, i2);
        } else {
            m42972b(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: c */
    public boolean m42965c(int i) {
        if (i == 0) {
            return (this.f1154z & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.f1154z & 4) != 0;
        }
        if ((this.f1154z & 2) == 0) {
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
    void m42981a(int r34, int r35) {
        /*
            Method dump skipped, instructions count: 926
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m42981a(int, int):void");
    }

    /* renamed from: c */
    private void m42964c(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View b = m42973b(i3);
            if (b.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) b.getLayoutParams();
                if (layoutParams.width == -1) {
                    int i4 = layoutParams.height;
                    layoutParams.height = b.getMeasuredHeight();
                    measureChildWithMargins(b, makeMeasureSpec, 0, i2, 0);
                    layoutParams.height = i4;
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
    void m42972b(int r39, int r40) {
        /*
            Method dump skipped, instructions count: 1341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m42972b(int, int):void");
    }

    /* renamed from: d */
    private void m42962d(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View b = m42973b(i3);
            if (b.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) b.getLayoutParams();
                if (layoutParams.height == -1) {
                    int i4 = layoutParams.width;
                    layoutParams.width = b.getMeasuredWidth();
                    measureChildWithMargins(b, i2, 0, makeMeasureSpec, 0);
                    layoutParams.width = i4;
                }
            }
        }
    }

    /* renamed from: a */
    void m42974a(View view, int i, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f1144d == 1) {
            m42980a(i, i2, i3, i4);
        } else {
            m42971b(i, i2, i3, i4);
        }
    }

    /* renamed from: a */
    void m42980a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int paddingLeft = getPaddingLeft();
        int i7 = i3 - i;
        int paddingRight = i7 - getPaddingRight();
        int paddingRight2 = (i7 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i8 = this.f1145k;
        int i9 = i8 & 112;
        int i10 = i8 & GravityCompat.f5499d;
        if (i9 != 16) {
            i5 = i9 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.f1146l;
        } else {
            i5 = getPaddingTop() + (((i4 - i2) - this.f1146l) / 2);
        }
        int i11 = 0;
        while (i11 < virtualChildCount) {
            View b = m42973b(i11);
            if (b == null) {
                i5 += m42963d(i11);
            } else if (b.getVisibility() != 8) {
                int measuredWidth = b.getMeasuredWidth();
                int measuredHeight = b.getMeasuredHeight();
                LayoutParams layoutParams = (LayoutParams) b.getLayoutParams();
                i10 = layoutParams.f1156h;
                if (i10 < 0) {
                }
                int a = GravityCompat.m38406a(i10, ViewCompat.m38953p(this)) & 7;
                if (a == 1) {
                    i6 = ((((paddingRight2 - measuredWidth) / 2) + paddingLeft) + layoutParams.leftMargin) - layoutParams.rightMargin;
                } else if (a != 5) {
                    i6 = layoutParams.leftMargin + paddingLeft;
                } else {
                    i6 = (paddingRight - measuredWidth) - layoutParams.rightMargin;
                }
                if (m42965c(i11)) {
                    i5 += this.f1153y;
                }
                int i12 = i5 + layoutParams.topMargin;
                m42975a(b, i6, i12 + m42977a(b), measuredWidth, measuredHeight);
                i5 = i12 + measuredHeight + layoutParams.bottomMargin + m42967b(b);
                i11 += m42976a(b, i11);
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
    void m42971b(int r25, int r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m42971b(int, int, int, int):void");
    }

    /* renamed from: a */
    private void m42975a(View view, int i, int i2, int i3, int i4) {
        view.layout(i, i2, i3 + i, i4 + i2);
    }

    public void setOrientation(int i) {
        if (this.f1144d != i) {
            this.f1144d = i;
            requestLayout();
        }
    }

    public int getOrientation() {
        return this.f1144d;
    }

    public void setGravity(int i) {
        if (this.f1145k != i) {
            if ((8388615 & i) == 0) {
                i |= GravityCompat.f5497b;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f1145k = i;
            requestLayout();
        }
    }

    public int getGravity() {
        return this.f1145k;
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & GravityCompat.f5499d;
        int i3 = this.f1145k;
        if ((8388615 & i3) != i2) {
            this.f1145k = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.f1145k;
        if ((i3 & 112) != i2) {
            this.f1145k = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    /* renamed from: b */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public LayoutParams generateDefaultLayoutParams() {
        int i = this.f1144d;
        if (i == 0) {
            return new LayoutParams(-2, -2);
        }
        if (i == 1) {
            return new LayoutParams(-1, -2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(f1139v);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(f1139v);
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: g */
        public float f1155g;

        /* renamed from: h */
        public int f1156h;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1156h = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0060R.styleable.LinearLayoutCompat_Layout);
            this.f1155g = obtainStyledAttributes.getFloat(C0060R.styleable.LinearLayoutCompat_Layout_android_layout_weight, 0.0f);
            this.f1156h = obtainStyledAttributes.getInt(C0060R.styleable.LinearLayoutCompat_Layout_android_layout_gravity, -1);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f1156h = -1;
            this.f1155g = 0.0f;
        }

        public LayoutParams(int i, int i2, float f) {
            super(i, i2);
            this.f1156h = -1;
            this.f1155g = f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1156h = -1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1156h = -1;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f1156h = -1;
            this.f1155g = layoutParams.f1155g;
            this.f1156h = layoutParams.f1156h;
        }
    }
}
