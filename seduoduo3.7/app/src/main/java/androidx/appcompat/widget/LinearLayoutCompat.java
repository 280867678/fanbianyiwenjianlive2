package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.C0072R;
import androidx.core.view.ViewCompat;
import com.lody.virtual.remote.InstalledAppInfo;
import com.lody.virtual.server.p371pm.installer.PackageHelper;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* renamed from: a */
    public boolean f1106a;

    /* renamed from: b */
    public int f1107b;

    /* renamed from: c */
    public int f1108c;

    /* renamed from: d */
    public int f1109d;

    /* renamed from: e */
    public int f1110e;

    /* renamed from: f */
    public int f1111f;

    /* renamed from: g */
    public float f1112g;

    /* renamed from: h */
    public boolean f1113h;

    /* renamed from: i */
    public int[] f1114i;

    /* renamed from: j */
    public int[] f1115j;

    /* renamed from: k */
    public Drawable f1116k;

    /* renamed from: l */
    public int f1117l;

    /* renamed from: m */
    public int f1118m;

    /* renamed from: n */
    public int f1119n;

    /* renamed from: o */
    public int f1120o;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface DividerMode {
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends LinearLayout.LayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface OrientationMode {
    }

    public LinearLayoutCompat(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public int m41888a(View view) {
        return 0;
    }

    /* renamed from: a */
    public int m41887a(View view, int i) {
        return 0;
    }

    /* renamed from: a */
    public void m41890a(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        int virtualChildCount = getVirtualChildCount();
        boolean a = ViewUtils.m41570a(this);
        for (int i5 = 0; i5 < virtualChildCount; i5++) {
            View a2 = m41893a(i5);
            if (!(a2 == null || a2.getVisibility() == 8 || !m41884b(i5))) {
                LayoutParams layoutParams = (LayoutParams) a2.getLayoutParams();
                if (a) {
                    i4 = a2.getRight() + ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                } else {
                    i4 = (a2.getLeft() - ((LinearLayout.LayoutParams) layoutParams).leftMargin) - this.f1117l;
                }
                m41880b(canvas, i4);
            }
        }
        if (m41884b(virtualChildCount)) {
            View a3 = m41893a(virtualChildCount - 1);
            if (a3 != null) {
                LayoutParams layoutParams2 = (LayoutParams) a3.getLayoutParams();
                if (a) {
                    i3 = a3.getLeft() - ((LinearLayout.LayoutParams) layoutParams2).leftMargin;
                    i2 = this.f1117l;
                    i = i3 - i2;
                    m41880b(canvas, i);
                }
                i = a3.getRight() + ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                m41880b(canvas, i);
            } else if (a) {
                i = getPaddingLeft();
                m41880b(canvas, i);
            } else {
                i3 = getWidth() - getPaddingRight();
                i2 = this.f1117l;
                i = i3 - i2;
                m41880b(canvas, i);
            }
        }
    }

    /* renamed from: b */
    public int m41879b(View view) {
        return 0;
    }

    /* renamed from: b */
    public void m41881b(Canvas canvas) {
        int i;
        int virtualChildCount = getVirtualChildCount();
        for (int i2 = 0; i2 < virtualChildCount; i2++) {
            View a = m41893a(i2);
            if (!(a == null || a.getVisibility() == 8 || !m41884b(i2))) {
                m41889a(canvas, (a.getTop() - ((LinearLayout.LayoutParams) ((LayoutParams) a.getLayoutParams())).topMargin) - this.f1118m);
            }
        }
        if (m41884b(virtualChildCount)) {
            View a2 = m41893a(virtualChildCount - 1);
            if (a2 == null) {
                i = (getHeight() - getPaddingBottom()) - this.f1118m;
            } else {
                i = a2.getBottom() + ((LinearLayout.LayoutParams) ((LayoutParams) a2.getLayoutParams())).bottomMargin;
            }
            m41889a(canvas, i);
        }
    }

    /* renamed from: c */
    public int m41878c(int i) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d5  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m41877c(int r39, int r40) {
        /*
            Method dump skipped, instructions count: 1300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m41877c(int, int):void");
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0330  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m41876d(int r34, int r35) {
        /*
            Method dump skipped, instructions count: 923
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m41876d(int, int):void");
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.f1107b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.f1107b;
        if (childCount > i2) {
            View childAt = getChildAt(i2);
            int baseline = childAt.getBaseline();
            if (baseline != -1) {
                int i3 = this.f1108c;
                if (this.f1109d == 1 && (i = this.f1110e & 112) != 48) {
                    if (i == 16) {
                        i3 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f1111f) / 2;
                    } else if (i == 80) {
                        i3 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f1111f;
                    }
                }
                return i3 + ((LinearLayout.LayoutParams) ((LayoutParams) childAt.getLayoutParams())).topMargin + baseline;
            } else if (this.f1107b == 0) {
                return -1;
            } else {
                throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            }
        } else {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
    }

    public int getBaselineAlignedChildIndex() {
        return this.f1107b;
    }

    public Drawable getDividerDrawable() {
        return this.f1116k;
    }

    public int getDividerPadding() {
        return this.f1120o;
    }

    public int getDividerWidth() {
        return this.f1117l;
    }

    public int getGravity() {
        return this.f1110e;
    }

    public int getOrientation() {
        return this.f1109d;
    }

    public int getShowDividers() {
        return this.f1119n;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f1112g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f1116k != null) {
            if (this.f1109d == 1) {
                m41881b(canvas);
            } else {
                m41890a(canvas);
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

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f1109d == 1) {
            m41882b(i, i2, i3, i4);
        } else {
            m41891a(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f1109d == 1) {
            m41876d(i, i2);
        } else {
            m41877c(i, i2);
        }
    }

    public void setBaselineAligned(boolean z) {
        this.f1106a = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i < 0 || i >= getChildCount()) {
            throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
        }
        this.f1107b = i;
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable != this.f1116k) {
            this.f1116k = drawable;
            boolean z = false;
            if (drawable != null) {
                this.f1117l = drawable.getIntrinsicWidth();
                this.f1118m = drawable.getIntrinsicHeight();
            } else {
                this.f1117l = 0;
                this.f1118m = 0;
            }
            if (drawable == null) {
                z = true;
            }
            setWillNotDraw(z);
            requestLayout();
        }
    }

    public void setDividerPadding(int i) {
        this.f1120o = i;
    }

    public void setGravity(int i) {
        if (this.f1110e != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f1110e = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.f1110e;
        if ((8388615 & i3) != i2) {
            this.f1110e = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.f1113h = z;
    }

    public void setOrientation(int i) {
        if (this.f1109d != i) {
            this.f1109d = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.f1119n) {
            requestLayout();
        }
        this.f1119n = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.f1110e;
        if ((i3 & 112) != i2) {
            this.f1110e = i2 | (i3 & PackageHelper.INSTALL_FAILED_NO_MATCHING_ABIS);
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.f1112g = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        int i = this.f1109d;
        if (i == 0) {
            return new LayoutParams(-2, -2);
        }
        if (i == 1) {
            return new LayoutParams(-1, -2);
        }
        return null;
    }

    public LinearLayoutCompat(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1106a = true;
        this.f1107b = -1;
        this.f1108c = 0;
        this.f1110e = 8388659;
        TintTypedArray a = TintTypedArray.m41679a(context, attributeSet, C0072R.styleable.LinearLayoutCompat, i, 0);
        ViewCompat.m39649a(this, context, C0072R.styleable.LinearLayoutCompat, attributeSet, a.m41687a(), i, 0);
        int d = a.m41671d(C0072R.styleable.LinearLayoutCompat_android_orientation, -1);
        if (d >= 0) {
            setOrientation(d);
        }
        int d2 = a.m41671d(C0072R.styleable.LinearLayoutCompat_android_gravity, -1);
        if (d2 >= 0) {
            setGravity(d2);
        }
        boolean a2 = a.m41682a(C0072R.styleable.LinearLayoutCompat_android_baselineAligned, true);
        if (!a2) {
            setBaselineAligned(a2);
        }
        this.f1112g = a.m41676b(C0072R.styleable.LinearLayoutCompat_android_weightSum, -1.0f);
        this.f1107b = a.m41671d(C0072R.styleable.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
        this.f1113h = a.m41682a(C0072R.styleable.LinearLayoutCompat_measureWithLargestChild, false);
        setDividerDrawable(a.m41677b(C0072R.styleable.LinearLayoutCompat_divider));
        this.f1119n = a.m41671d(C0072R.styleable.LinearLayoutCompat_showDividers, 0);
        this.f1120o = a.m41673c(C0072R.styleable.LinearLayoutCompat_dividerPadding, 0);
        a.m41678b();
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    /* renamed from: b */
    public void m41880b(Canvas canvas, int i) {
        this.f1116k.setBounds(i, getPaddingTop() + this.f1120o, this.f1117l + i, (getHeight() - getPaddingBottom()) - this.f1120o);
        this.f1116k.draw(canvas);
    }

    /* renamed from: a */
    public void m41889a(Canvas canvas, int i) {
        this.f1116k.setBounds(getPaddingLeft() + this.f1120o, i, (getWidth() - getPaddingRight()) - this.f1120o, this.f1118m + i);
        this.f1116k.draw(canvas);
    }

    /* renamed from: b */
    public boolean m41884b(int i) {
        if (i == 0) {
            return (this.f1119n & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.f1119n & 4) != 0;
        }
        if ((this.f1119n & 2) == 0) {
            return false;
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (getChildAt(i2).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public View m41893a(int i) {
        return getChildAt(i);
    }

    /* renamed from: a */
    public final void m41892a(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
        for (int i3 = 0; i3 < i; i3++) {
            View a = m41893a(i3);
            if (a.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) a.getLayoutParams();
                if (((LinearLayout.LayoutParams) layoutParams).height == -1) {
                    int i4 = ((LinearLayout.LayoutParams) layoutParams).width;
                    ((LinearLayout.LayoutParams) layoutParams).width = a.getMeasuredWidth();
                    measureChildWithMargins(a, i2, 0, makeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) layoutParams).width = i4;
                }
            }
        }
    }

    /* renamed from: b */
    public final void m41883b(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
        for (int i3 = 0; i3 < i; i3++) {
            View a = m41893a(i3);
            if (a.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) a.getLayoutParams();
                if (((LinearLayout.LayoutParams) layoutParams).width == -1) {
                    int i4 = ((LinearLayout.LayoutParams) layoutParams).height;
                    ((LinearLayout.LayoutParams) layoutParams).height = a.getMeasuredHeight();
                    measureChildWithMargins(a, makeMeasureSpec, 0, i2, 0);
                    ((LinearLayout.LayoutParams) layoutParams).height = i4;
                }
            }
        }
    }

    /* renamed from: a */
    public void m41885a(View view, int i, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m41882b(int r18, int r19, int r20, int r21) {
        /*
            r17 = this;
            r6 = r17
            int r7 = r17.getPaddingLeft()
            int r0 = r20 - r18
            int r1 = r17.getPaddingRight()
            int r8 = r0 - r1
            int r0 = r0 - r7
            int r1 = r17.getPaddingRight()
            int r9 = r0 - r1
            int r10 = r17.getVirtualChildCount()
            int r0 = r6.f1110e
            r1 = r0 & 112(0x70, float:1.57E-43)
            r2 = 8388615(0x800007, float:1.1754953E-38)
            r11 = r0 & r2
            r0 = 16
            if (r1 == r0) goto L3b
            r0 = 80
            if (r1 == r0) goto L2f
            int r0 = r17.getPaddingTop()
            goto L47
        L2f:
            int r0 = r17.getPaddingTop()
            int r0 = r0 + r21
            int r0 = r0 - r19
            int r1 = r6.f1111f
            int r0 = r0 - r1
            goto L47
        L3b:
            int r0 = r17.getPaddingTop()
            int r1 = r21 - r19
            int r2 = r6.f1111f
            int r1 = r1 - r2
            int r1 = r1 / 2
            int r0 = r0 + r1
        L47:
            r1 = 0
            r12 = 0
        L49:
            if (r12 >= r10) goto Lc9
            android.view.View r13 = r6.m41893a(r12)
            r14 = 1
            if (r13 != 0) goto L59
            int r1 = r6.m41878c(r12)
            int r0 = r0 + r1
            goto Lc6
        L59:
            int r1 = r13.getVisibility()
            r2 = 8
            if (r1 == r2) goto Lc6
            int r4 = r13.getMeasuredWidth()
            int r15 = r13.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r1 = r13.getLayoutParams()
            r5 = r1
            androidx.appcompat.widget.LinearLayoutCompat$LayoutParams r5 = (androidx.appcompat.widget.LinearLayoutCompat.LayoutParams) r5
            int r1 = r5.gravity
            if (r1 >= 0) goto L75
            r1 = r11
        L75:
            int r2 = androidx.core.view.ViewCompat.m39591r(r17)
            int r1 = androidx.core.view.GravityCompat.m39734a(r1, r2)
            r1 = r1 & 7
            if (r1 == r14) goto L8e
            r2 = 5
            if (r1 == r2) goto L89
            int r1 = r5.leftMargin
            int r1 = r1 + r7
        L87:
            r2 = r1
            goto L9a
        L89:
            int r1 = r8 - r4
            int r2 = r5.rightMargin
            goto L98
        L8e:
            int r1 = r9 - r4
            int r1 = r1 / 2
            int r1 = r1 + r7
            int r2 = r5.leftMargin
            int r1 = r1 + r2
            int r2 = r5.rightMargin
        L98:
            int r1 = r1 - r2
            goto L87
        L9a:
            boolean r1 = r6.m41884b(r12)
            if (r1 == 0) goto La3
            int r1 = r6.f1118m
            int r0 = r0 + r1
        La3:
            int r1 = r5.topMargin
            int r16 = r0 + r1
            int r0 = r6.m41888a(r13)
            int r3 = r16 + r0
            r0 = r17
            r1 = r13
            r14 = r5
            r5 = r15
            r0.m41886a(r1, r2, r3, r4, r5)
            int r0 = r14.bottomMargin
            int r15 = r15 + r0
            int r0 = r6.m41879b(r13)
            int r15 = r15 + r0
            int r16 = r16 + r15
            int r0 = r6.m41887a(r13, r12)
            int r12 = r12 + r0
            r0 = r16
        Lc6:
            r1 = 1
            int r12 = r12 + r1
            goto L49
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m41882b(int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fd  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m41891a(int r25, int r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m41891a(int, int, int, int):void");
    }

    /* renamed from: a */
    public final void m41886a(View view, int i, int i2, int i3, int i4) {
        view.layout(i, i2, i3 + i, i4 + i2);
    }
}
