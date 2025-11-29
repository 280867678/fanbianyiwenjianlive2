package com.zhy.view.flowlayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.zhy.view.flowlayout.C6822b;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.zhy.view.flowlayout.a */
/* loaded from: classes2.dex */
public class FlowLayout extends ViewGroup {

    /* renamed from: a */
    protected List<List<View>> f26203a;

    /* renamed from: b */
    protected List<Integer> f26204b;

    /* renamed from: c */
    protected List<Integer> f26205c;

    /* renamed from: d */
    private int f26206d;

    /* renamed from: e */
    private List<View> f26207e;

    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26203a = new ArrayList();
        this.f26204b = new ArrayList();
        this.f26205c = new ArrayList();
        this.f26207e = new ArrayList();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6822b.C6823a.TagFlowLayout);
        this.f26206d = obtainStyledAttributes.getInt(C6822b.C6823a.TagFlowLayout_tag_gravity, -1);
        obtainStyledAttributes.recycle();
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i, i2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                size2 = size2;
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                int i8 = i4 + measuredWidth;
                if (i8 > (size - getPaddingLeft()) - getPaddingRight()) {
                    i3 = Math.max(i3, i4);
                    i6 += i5;
                } else {
                    measuredHeight = Math.max(i5, measuredHeight);
                    measuredWidth = i8;
                }
                if (i7 == childCount - 1) {
                    i3 = Math.max(measuredWidth, i3);
                    i6 += measuredHeight;
                    i5 = measuredHeight;
                    i4 = measuredWidth;
                } else {
                    i5 = measuredHeight;
                    i4 = measuredWidth;
                }
            } else if (i7 == childCount - 1) {
                i3 = Math.max(i4, i3);
                i6 += i5;
                size2 = size2;
            } else {
                size2 = size2;
            }
        }
        if (mode != 1073741824) {
            size = getPaddingRight() + i3 + getPaddingLeft();
        }
        setMeasuredDimension(size, mode2 == 1073741824 ? size2 : i6 + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f26203a.clear();
        this.f26204b.clear();
        this.f26205c.clear();
        this.f26207e.clear();
        int width = getWidth();
        int childCount = getChildCount();
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredWidth + i6 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin > (width - getPaddingLeft()) - getPaddingRight()) {
                    this.f26204b.add(Integer.valueOf(i5));
                    this.f26203a.add(this.f26207e);
                    this.f26205c.add(Integer.valueOf(i6));
                    i5 = marginLayoutParams.topMargin + measuredHeight + marginLayoutParams.bottomMargin;
                    this.f26207e = new ArrayList();
                    i6 = 0;
                }
                i6 += measuredWidth + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                i5 = Math.max(i5, measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                this.f26207e.add(childAt);
            }
        }
        this.f26204b.add(Integer.valueOf(i5));
        this.f26205c.add(Integer.valueOf(i6));
        this.f26203a.add(this.f26207e);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int size = this.f26203a.size();
        int i8 = paddingTop;
        int i9 = paddingLeft;
        int i10 = 0;
        while (i10 < size) {
            this.f26207e = this.f26203a.get(i10);
            int intValue = this.f26204b.get(i10).intValue();
            int intValue2 = this.f26205c.get(i10).intValue();
            switch (this.f26206d) {
                case -1:
                    i9 = getPaddingLeft();
                    break;
                case 0:
                    i9 = ((width - intValue2) / 2) + getPaddingLeft();
                    break;
                case 1:
                    i9 = (width - intValue2) + getPaddingLeft();
                    break;
            }
            for (int i11 = 0; i11 < this.f26207e.size(); i11++) {
                View view = this.f26207e.get(i11);
                if (view.getVisibility() != 8) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int i12 = marginLayoutParams2.leftMargin + i9;
                    int i13 = marginLayoutParams2.topMargin + i8;
                    view.layout(i12, i13, view.getMeasuredWidth() + i12, view.getMeasuredHeight() + i13);
                    i9 += view.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
                }
            }
            i8 += intValue;
            i10++;
            i9 = i9;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }
}
