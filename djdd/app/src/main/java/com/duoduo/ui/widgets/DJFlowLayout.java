package com.duoduo.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.duoduo.dj.App;
import com.duoduo.util.j;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class DJFlowLayout extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    private float f4434a;

    /* renamed from: b  reason: collision with root package name */
    private float f4435b;

    public DJFlowLayout(Context context) {
        this(context, null);
    }

    /* renamed from: ًٌٌٍٍٍٍَََُُُُِِْْٕٖٕٜٕٙٓٙٔٔٙٙٝٙٞٞٔٛٚ٘ٔٛ  reason: not valid java name and contains not printable characters */
    private static String m3549(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29188));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38600));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43036));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌَََُُِِْْْٕٜٝٔٚٙ٘ٛٚٚٞٓ٘ٓٚٔٚٛٛٞٙٚٗ٘ٞ  reason: not valid java name and contains not printable characters */
    private static int m3550(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 967312628;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int childCount = getChildCount();
        int i7 = paddingLeft;
        int i8 = paddingTop;
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (!(childAt == null || childAt.getVisibility() == 8)) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                i9 = Math.max(measuredHeight, i9);
                if (i7 + measuredWidth + paddingRight > i6) {
                    i8 = (int) (i8 + this.f4434a + i9);
                    i7 = paddingLeft;
                    i9 = measuredHeight;
                }
                childAt.layout(i7, i8, i7 + measuredWidth, measuredHeight + i8);
                i7 = (int) (i7 + measuredWidth + this.f4435b);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        int i4 = 0;
        int resolveSize = ViewGroup.resolveSize(0, i2);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int i5 = paddingLeft;
        int i6 = paddingTop;
        int i7 = 0;
        for (int childCount = getChildCount(); i4 < childCount; childCount = childCount) {
            View childAt = getChildAt(i4);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            childAt.measure(ViewGroup.getChildMeasureSpec(i2, paddingLeft + paddingRight, layoutParams.width), ViewGroup.getChildMeasureSpec(i3, paddingTop + paddingBottom, layoutParams.height));
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            i7 = Math.max(measuredHeight, i7);
            if (i5 + measuredWidth + paddingRight > resolveSize) {
                i5 = (int) (measuredWidth + paddingLeft + this.f4435b);
                i6 = (int) (i6 + this.f4434a + i7);
                i7 = measuredHeight;
            } else {
                i5 = (int) (i5 + measuredWidth + this.f4435b);
            }
            i4++;
        }
        setMeasuredDimension(resolveSize, ViewGroup.resolveSize(i6 + i7 + paddingBottom, i3));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public void setmHorizontalSpacing(float f2) {
        this.f4435b = j.a(f2, App.d());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public void setmVerticalSpacing(float f2) {
        this.f4434a = j.a(f2, App.d());
    }

    public DJFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.content.Context, com.duoduo.dj.App] */
    public DJFlowLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4434a = !isInEditMode() ? j.a(14.0f, App.d()) : 14.0f;
        this.f4435b = !isInEditMode() ? j.a(19.0f, App.d()) : 19.0f;
    }
}
