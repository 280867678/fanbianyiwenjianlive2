package com.fanchen.imovie.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import us.ljj.vip01.C5413R;

/* loaded from: classes.dex */
public class FlowLayout extends ViewGroup implements View.OnClickListener {

    /* renamed from: a */
    public Context f12897a;

    /* renamed from: b */
    public int f12898b;

    /* renamed from: c */
    public int f12899c;

    /* renamed from: d */
    public List<View> f12900d;

    /* renamed from: e */
    public List<Integer> f12901e;

    /* renamed from: f */
    public OnFlowItemClick f12902f;

    /* loaded from: classes.dex */
    class BlankView extends View {
    }

    /* loaded from: classes.dex */
    public interface OnFlowItemClick {
        /* renamed from: a */
        <T> void m31497a(View view, T t, int i);
    }

    public FlowLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(super.generateDefaultLayoutParams());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        int childCount = getChildCount();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            } else if (view == getChildAt(i2)) {
                i = i2;
                break;
            } else {
                i2++;
            }
        }
        OnFlowItemClick onFlowItemClick = this.f12902f;
        if (onFlowItemClick != null) {
            onFlowItemClick.m31497a(view, tag, i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int i21 = i3 - i;
        this.f12898b = (i21 - paddingLeft) - paddingRight;
        int i22 = paddingRight + paddingLeft;
        this.f12901e.clear();
        int i23 = paddingLeft;
        int i24 = i22;
        int i25 = paddingTop;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        while (i26 < getChildCount()) {
            View childAt = getChildAt(i26);
            if (childAt.getVisibility() == 8) {
                i6 = i22;
                i5 = i26;
            } else {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                boolean z2 = layoutParams instanceof ViewGroup.MarginLayoutParams;
                if (z2) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i6 = i22;
                    int i29 = marginLayoutParams.leftMargin;
                    i5 = i26;
                    i12 = marginLayoutParams.rightMargin + i29;
                    int i30 = marginLayoutParams.topMargin;
                    i10 = marginLayoutParams.bottomMargin + i30;
                    i9 = i23 + i29;
                    i8 = i25 + i30;
                    i11 = i29 + i23 + measuredWidth;
                    i7 = i30 + i25 + measuredHeight;
                } else {
                    i6 = i22;
                    i5 = i26;
                    i11 = i23 + measuredWidth;
                    i7 = i25 + measuredHeight;
                    i9 = i23;
                    i8 = i25;
                    i10 = 0;
                    i12 = 0;
                }
                int i31 = i12 + measuredWidth;
                int i32 = i10 + measuredHeight;
                int i33 = i11;
                if (i24 + i31 > i21) {
                    this.f12901e.add(Integer.valueOf(i27));
                    i17 = i25 + i28 + this.f12899c;
                    if (z2) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                        int i34 = marginLayoutParams2.leftMargin;
                        i19 = paddingLeft + i34;
                        int i35 = marginLayoutParams2.topMargin;
                        i17 += i35;
                        i33 = i34 + paddingLeft + measuredWidth;
                        i20 = i35 + i17 + measuredHeight;
                        i13 = i6;
                        i15 = paddingLeft;
                        i14 = i17;
                    } else {
                        i33 = paddingLeft + measuredWidth;
                        i20 = i17 + measuredHeight;
                        i13 = i6;
                        i19 = paddingLeft;
                        i15 = i19;
                        i14 = i17;
                    }
                    i18 = i20;
                    i16 = 0;
                    i28 = 0;
                } else {
                    i15 = i23;
                    i14 = i25;
                    i13 = i24;
                    i17 = i8;
                    i18 = i7;
                    i16 = i27;
                    i19 = i9;
                }
                childAt.layout(i19, i17, i33, i18);
                i27 = i16 + 1;
                if (i32 > i28) {
                    i28 = i32;
                }
                i24 = i13 + i31;
                i23 = i15 + i31;
                i25 = i14;
            }
            i26 = i5 + 1;
            i22 = i6;
        }
        this.f12901e.add(Integer.valueOf(i27));
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        View view;
        int i3;
        int i4;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int i5 = paddingLeft + paddingRight;
        int i6 = paddingTop;
        int i7 = i5;
        int i8 = 0;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    view = childAt;
                    measureChildWithMargins(childAt, i, 0, i2, i6);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i4 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                    i3 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    view = childAt;
                    measureChild(view, i, i2);
                    i4 = 0;
                    i3 = 0;
                }
                int measuredWidth = i4 + view.getMeasuredWidth();
                int measuredHeight = i3 + view.getMeasuredHeight();
                if (i7 + measuredWidth > size) {
                    i6 += i8 + this.f12899c;
                    i7 = i5;
                    i8 = 0;
                }
                if (measuredHeight > i8) {
                    i8 = measuredHeight;
                }
                i7 += measuredWidth;
            }
        }
        if (mode != 1073741824) {
            size2 = i6 + i8 + paddingBottom;
        }
        setMeasuredDimension(size, size2);
    }

    public void setOnFlowItemClick(OnFlowItemClick onFlowItemClick) {
        this.f12902f = onFlowItemClick;
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f12899c = 0;
        this.f12900d = new ArrayList();
        this.f12901e = new ArrayList();
        this.f12897a = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5413R.styleable.FlowLayout);
        this.f12899c = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
    }
}
