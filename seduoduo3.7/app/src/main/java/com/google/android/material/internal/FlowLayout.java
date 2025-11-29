package com.google.android.material.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;

/* loaded from: classes.dex */
public class FlowLayout extends ViewGroup {

    /* renamed from: a */
    public int f23017a;

    /* renamed from: b */
    public int f23018b;

    /* renamed from: c */
    public boolean f23019c;

    /* renamed from: d */
    public int f23020d;

    public FlowLayout(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m20585a(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C3162R.styleable.FlowLayout, 0, 0);
        this.f23017a = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.FlowLayout_lineSpacing, 0);
        this.f23018b = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.FlowLayout_itemSpacing, 0);
        obtainStyledAttributes.recycle();
    }

    public int getItemSpacing() {
        return this.f23018b;
    }

    public int getLineSpacing() {
        return this.f23017a;
    }

    public int getRowCount() {
        return this.f23020d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        if (getChildCount() == 0) {
            this.f23020d = 0;
            return;
        }
        this.f23020d = 1;
        boolean z2 = ViewCompat.m39591r(this) == 1;
        int paddingRight = z2 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z2 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i7 = (i3 - i) - paddingLeft;
        int i8 = paddingRight;
        int i9 = paddingTop;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(C3162R.C3166id.row_index_key, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i5 = MarginLayoutParamsCompat.m39722b(marginLayoutParams);
                    i6 = MarginLayoutParamsCompat.m39724a(marginLayoutParams);
                } else {
                    i6 = 0;
                    i5 = 0;
                }
                int measuredWidth = i8 + i5 + childAt.getMeasuredWidth();
                if (!this.f23019c && measuredWidth > i7) {
                    i9 = paddingTop + this.f23017a;
                    this.f23020d++;
                    i8 = paddingRight;
                }
                childAt.setTag(C3162R.C3166id.row_index_key, Integer.valueOf(this.f23020d - 1));
                int i11 = i8 + i5;
                int measuredWidth2 = childAt.getMeasuredWidth() + i11;
                int measuredHeight = childAt.getMeasuredHeight() + i9;
                if (z2) {
                    childAt.layout(i7 - measuredWidth2, i9, (i7 - i8) - i5, measuredHeight);
                } else {
                    childAt.layout(i11, i9, measuredWidth2, measuredHeight);
                }
                i8 += i5 + i6 + childAt.getMeasuredWidth() + this.f23018b;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i5 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i5 - getPaddingRight();
        int i6 = paddingLeft;
        int i7 = paddingTop;
        int i8 = i7;
        int i9 = 0;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i, i2);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i4 = marginLayoutParams.leftMargin + 0;
                    i3 = marginLayoutParams.rightMargin + 0;
                } else {
                    i4 = 0;
                    i3 = 0;
                }
                int i11 = i6;
                if (i6 + i4 + childAt.getMeasuredWidth() > paddingRight && !mo20587a()) {
                    int paddingLeft2 = getPaddingLeft();
                    i8 = this.f23017a + i7;
                    i11 = paddingLeft2;
                }
                int measuredWidth = i11 + i4 + childAt.getMeasuredWidth();
                i7 = childAt.getMeasuredHeight() + i8;
                if (measuredWidth > i9) {
                    i9 = measuredWidth;
                }
                i6 = i11 + i4 + i3 + childAt.getMeasuredWidth() + this.f23018b;
                if (i10 == getChildCount() - 1) {
                    i9 += i3;
                }
            }
        }
        setMeasuredDimension(m20586a(size, mode, i9 + getPaddingRight()), m20586a(size2, mode2, i7 + getPaddingBottom()));
    }

    public void setItemSpacing(int i) {
        this.f23018b = i;
    }

    public void setLineSpacing(int i) {
        this.f23017a = i;
    }

    public void setSingleLine(boolean z) {
        this.f23019c = z;
    }

    public FlowLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlowLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23019c = false;
        m20585a(context, attributeSet);
    }

    /* renamed from: a */
    public boolean mo20587a() {
        return this.f23019c;
    }

    @TargetApi(21)
    public FlowLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f23019c = false;
        m20585a(context, attributeSet);
    }

    /* renamed from: a */
    public static int m20586a(int i, int i2, int i3) {
        if (i2 != Integer.MIN_VALUE) {
            return i2 != 1073741824 ? i3 : i;
        }
        return Math.min(i3, i);
    }

    /* renamed from: a */
    public int m20584a(@NonNull View view) {
        Object tag = view.getTag(C3162R.C3166id.row_index_key);
        if (!(tag instanceof Integer)) {
            return -1;
        }
        return ((Integer) tag).intValue();
    }
}
