package com.duoduo.ui.widgets;

import android.content.Context;
import android.graphics.Paint;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class FlowLayout extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    private int f4477a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f4478b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f4479c = 8;

    /* renamed from: d  reason: collision with root package name */
    private int f4480d = 8;

    /* renamed from: e  reason: collision with root package name */
    private boolean f4481e = true;

    /* renamed from: f  reason: collision with root package name */
    private int f4482f = -1;

    public FlowLayout(Context context) {
        super(context);
    }

    /* renamed from: ًًًٌٌٍَُِِّْْٖٟٟٖٟٖٜٕٚٞ٘ٗٚٛٝٚٔ٘٘ٔٛٝٛٔٝٞٞ  reason: not valid java name and contains not printable characters */
    private static int m3577(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1690249355;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌََُُُِِِِِّّْْٖٟٟٕٟٟٕٟٛ٘ٔ٘ٓٙٞٛٔٙٚ٘ٝٞٛ  reason: not valid java name and contains not printable characters */
    private static String m3578(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14459));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47240));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33267));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        int childCount = getChildCount();
        if (childCount <= 0) {
            return 0;
        }
        if (childCount != 1) {
            return super.getSuggestedMinimumHeight();
        }
        Paint.FontMetrics fontMetrics = ((TextView) getChildAt(0)).getPaint().getFontMetrics();
        return ((int) Math.ceil(fontMetrics.descent - fontMetrics.top)) + 2;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        int childCount = getChildCount();
        if (childCount <= 0) {
            return 0;
        }
        TextPaint paint = ((TextView) getChildAt(0)).getPaint();
        int i2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            i2 = Math.max(i2, ((int) Layout.getDesiredWidth(((TextView) getChildAt(i3)).getText(), paint)) + 1);
        }
        return i2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int i8 = paddingLeft;
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                int paddingLeft2 = childAt.getPaddingLeft() + childAt.getPaddingRight();
                int paddingTop2 = childAt.getPaddingTop() + childAt.getPaddingBottom();
                i9 = Math.max(i9, childAt.getMeasuredHeight() + paddingTop2);
                int i11 = this.f4479c;
                int measuredWidth = childAt.getMeasuredWidth() + i8 + i11 + i11;
                int i12 = this.f4482f;
                if (i12 == -1 || i10 < i12) {
                    if (measuredWidth <= this.f4477a || i10 == 0) {
                        childAt.layout(i8, paddingTop, childAt.getMeasuredWidth() + i8 + paddingLeft2, childAt.getMeasuredHeight() + paddingTop + paddingTop2);
                        i7 = i8 + childAt.getMeasuredWidth() + paddingLeft2;
                        i6 = this.f4479c;
                    } else {
                        paddingTop = paddingTop + i9 + this.f4480d;
                        i9 = childAt.getMeasuredHeight() + paddingTop2;
                        int measuredWidth2 = childAt.getMeasuredWidth() + paddingLeft2;
                        int i13 = this.f4477a;
                        int i14 = this.f4479c;
                        if (measuredWidth2 > i13 - i14) {
                            measuredWidth2 = i13 - i14;
                            int paddingLeft3 = childAt.getPaddingLeft();
                            int paddingTop3 = childAt.getPaddingTop();
                            int paddingRight = childAt.getPaddingRight();
                            int paddingBottom = childAt.getPaddingBottom();
                            double d2 = paddingRight;
                            Double.isNaN(d2);
                            childAt.setPadding(paddingLeft3, paddingTop3, (int) (d2 * 1.5d), paddingBottom);
                        }
                        childAt.layout(getPaddingLeft(), paddingTop, measuredWidth2, childAt.getMeasuredHeight() + paddingTop + paddingTop2);
                        i7 = childAt.getMeasuredWidth() + paddingLeft2;
                        i6 = this.f4479c;
                    }
                    i8 = i7 + i6;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.f4481e = true;
        measureChildren(i2, i3);
        this.f4477a = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        this.f4478b = ((getMeasuredHeight() - getPaddingBottom()) - getPaddingTop()) - this.f4480d;
        int childCount = getChildCount();
        int i4 = this.f4477a;
        if (i4 != 0 && this.f4478b != 0 && childCount != 0) {
            this.f4482f = -1;
            int i5 = i4;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i6 < childCount) {
                View childAt = getChildAt(i6);
                int paddingBottom = childAt.getPaddingBottom() + childAt.getPaddingTop();
                int paddingLeft = childAt.getPaddingLeft() + childAt.getPaddingRight();
                i5 = ((i5 - childAt.getMeasuredWidth()) - this.f4479c) - paddingLeft;
                if (i5 >= 0) {
                    i8 = Math.max(i8, childAt.getMeasuredHeight() + paddingBottom);
                } else {
                    i5 = ((this.f4477a - childAt.getMeasuredWidth()) - this.f4479c) - paddingLeft;
                    i7 += i8 + this.f4480d;
                    i8 = childAt.getMeasuredHeight() + paddingBottom;
                    if (i7 + i8 > this.f4478b && this.f4481e) {
                        this.f4481e = false;
                        this.f4482f = i6;
                    }
                }
                i6++;
                i9 = paddingBottom;
            }
            setMeasuredDimension(View.MeasureSpec.getSize(i2), i7 + i8 + i9 + this.f4480d + 5);
        }
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
