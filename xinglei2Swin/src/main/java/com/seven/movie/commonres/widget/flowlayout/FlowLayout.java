package com.seven.movie.commonres.widget.flowlayout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.core.text.TextUtilsCompat;
import com.seven.movie.commonres.R$styleable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class FlowLayout extends ViewGroup {
    private static final int CENTER = 0;
    private static final int LEFT = -1;
    private static final int RIGHT = 1;
    private static final String TAG = "FlowLayout";
    private List<View> lineViews;
    protected List<List<View>> mAllViews;
    private int mGravity;
    protected List<Integer> mLineHeight;
    protected List<Integer> mLineWidth;

    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mAllViews = new ArrayList();
        this.mLineHeight = new ArrayList();
        this.mLineWidth = new ArrayList();
        this.lineViews = new ArrayList();
        context = context.obtainStyledAttributes(attributeSet, R$styleable.TagFlowLayout);
        this.mGravity = context.getInt(R$styleable.TagFlowLayout_tag_gravity, -1);
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            if (this.mGravity == -1) {
                this.mGravity = 1;
            } else {
                this.mGravity = -1;
            }
        }
        context.recycle();
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlowLayout(Context context) {
        this(context, null);
    }

    protected void onMeasure(int i, int i2) {
        int i3;
        ViewGroup viewGroup = this;
        int size = MeasureSpec.getSize(i);
        int mode = MeasureSpec.getMode(i);
        int size2 = MeasureSpec.getSize(i2);
        int mode2 = MeasureSpec.getMode(i2);
        int childCount = getChildCount();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i4 < childCount) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() == 8) {
                if (i4 == childCount - 1) {
                    i5 = Math.max(i6, i5);
                    i8 += i7;
                }
                int i9 = i;
                int i10 = i2;
                i3 = size2;
            } else {
                measureChild(childAt, i, i2);
                MarginLayoutParams marginLayoutParams = (MarginLayoutParams) childAt.getLayoutParams();
                i3 = size2;
                int measuredWidth = (childAt.getMeasuredWidth() + marginLayoutParams.leftMargin) + marginLayoutParams.rightMargin;
                size2 = (childAt.getMeasuredHeight() + marginLayoutParams.topMargin) + marginLayoutParams.bottomMargin;
                int i11 = i6 + measuredWidth;
                if (i11 > (size - getPaddingLeft()) - getPaddingRight()) {
                    i5 = Math.max(i5, i6);
                    i8 += i7;
                } else {
                    size2 = Math.max(i7, size2);
                    measuredWidth = i11;
                }
                if (i4 == childCount - 1) {
                    i5 = Math.max(measuredWidth, i5);
                    i8 += size2;
                }
                i7 = size2;
                i6 = measuredWidth;
            }
            i4++;
            size2 = i3;
        }
        i3 = size2;
        if (mode != 1073741824) {
            size = getPaddingRight() + (i5 + getPaddingLeft());
        }
        if (mode2 == 1073741824) {
            size2 = i3;
        } else {
            size2 = (i8 + getPaddingTop()) + getPaddingBottom();
        }
        setMeasuredDimension(size, size2);
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth;
        int measuredHeight;
        this.mAllViews.clear();
        this.mLineHeight.clear();
        this.mLineWidth.clear();
        this.lineViews.clear();
        z = getWidth();
        i = getChildCount();
        i4 = 0;
        int i5 = 0;
        for (i3 = 0; i3 < i; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                MarginLayoutParams marginLayoutParams = (MarginLayoutParams) childAt.getLayoutParams();
                measuredWidth = childAt.getMeasuredWidth();
                measuredHeight = childAt.getMeasuredHeight();
                if (((measuredWidth + i5) + marginLayoutParams.leftMargin) + marginLayoutParams.rightMargin > (z - getPaddingLeft()) - getPaddingRight()) {
                    this.mLineHeight.add(Integer.valueOf(i4));
                    this.mAllViews.add(this.lineViews);
                    this.mLineWidth.add(Integer.valueOf(i5));
                    i4 = (marginLayoutParams.topMargin + measuredHeight) + marginLayoutParams.bottomMargin;
                    this.lineViews = new ArrayList();
                    i5 = 0;
                }
                i5 += (measuredWidth + marginLayoutParams.leftMargin) + marginLayoutParams.rightMargin;
                i4 = Math.max(i4, (measuredHeight + marginLayoutParams.topMargin) + marginLayoutParams.bottomMargin);
                this.lineViews.add(childAt);
            }
        }
        this.mLineHeight.add(Integer.valueOf(i4));
        this.mLineWidth.add(Integer.valueOf(i5));
        this.mAllViews.add(this.lineViews);
        i = getPaddingLeft();
        i3 = getPaddingTop();
        i4 = this.mAllViews.size();
        i5 = i3;
        i3 = i;
        i = 0;
        while (i < i4) {
            this.lineViews = (List) this.mAllViews.get(i);
            int intValue = ((Integer) this.mLineHeight.get(i)).intValue();
            measuredWidth = ((Integer) this.mLineWidth.get(i)).intValue();
            measuredHeight = this.mGravity;
            if (measuredHeight == -1) {
                i3 = getPaddingLeft();
            } else if (measuredHeight == 0) {
                i3 = ((z - measuredWidth) / 2) + getPaddingLeft();
            } else if (measuredHeight == 1) {
                i3 = (z - (measuredWidth + getPaddingLeft())) - getPaddingRight();
                Collections.reverse(this.lineViews);
            }
            measuredWidth = i3;
            for (i3 = 0; i3 < this.lineViews.size(); i3++) {
                View view = (View) this.lineViews.get(i3);
                if (view.getVisibility() != 8) {
                    MarginLayoutParams marginLayoutParams2 = (MarginLayoutParams) view.getLayoutParams();
                    int i6 = marginLayoutParams2.leftMargin + measuredWidth;
                    int i7 = marginLayoutParams2.topMargin + i5;
                    view.layout(i6, i7, view.getMeasuredWidth() + i6, view.getMeasuredHeight() + i7);
                    measuredWidth += (view.getMeasuredWidth() + marginLayoutParams2.leftMargin) + marginLayoutParams2.rightMargin;
                }
            }
            i5 += intValue;
            i++;
            i3 = measuredWidth;
        }
    }

    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new MarginLayoutParams(getContext(), attributeSet);
    }

    protected LayoutParams generateDefaultLayoutParams() {
        return new MarginLayoutParams(-2, -2);
    }

    protected LayoutParams generateLayoutParams(LayoutParams layoutParams) {
        return new MarginLayoutParams(layoutParams);
    }
}
