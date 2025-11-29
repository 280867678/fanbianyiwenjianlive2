package com.zhy.view.flowlayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.p019v4.text.TextUtilsCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* loaded from: classes5.dex */
public class FlowLayout extends ViewGroup {

    /* renamed from: d */
    private static final String f55554d = "FlowLayout";

    /* renamed from: e */
    private static final int f55555e = -1;

    /* renamed from: f */
    private static final int f55556f = 0;

    /* renamed from: g */
    private static final int f55557g = 1;

    /* renamed from: a */
    protected List<List<View>> f55558a;

    /* renamed from: b */
    protected List<Integer> f55559b;

    /* renamed from: c */
    protected List<Integer> f55560c;

    /* renamed from: h */
    private int f55561h;

    /* renamed from: i */
    private List<View> f55562i;

    /* renamed from: j */
    private int f55563j;

    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f55558a = new ArrayList();
        this.f55559b = new ArrayList();
        this.f55560c = new ArrayList();
        this.f55562i = new ArrayList();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C17445R.styleable.TagFlowLayout);
        this.f55561h = obtainStyledAttributes.getInt(C17445R.styleable.TagFlowLayout_tag_gravity, -1);
        this.f55563j = obtainStyledAttributes.getInt(C17445R.styleable.TagFlowLayout_max_line, -1);
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            if (this.f55561h == -1) {
                this.f55561h = 1;
            } else {
                this.f55561h = -1;
            }
        }
        obtainStyledAttributes.recycle();
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlowLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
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
                i3 = size2;
            } else {
                measureChild(childAt, i, i2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                i3 = size2;
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                int i9 = i6 + measuredWidth;
                if (i9 > (size - getPaddingLeft()) - getPaddingRight()) {
                    i5 = Math.max(i5, i6);
                    i8 += i7;
                } else {
                    measuredHeight = Math.max(i7, measuredHeight);
                    measuredWidth = i9;
                }
                if (i4 == childCount - 1) {
                    i5 = Math.max(measuredWidth, i5);
                    i8 += measuredHeight;
                }
                i7 = measuredHeight;
                i6 = measuredWidth;
            }
            i4++;
            size2 = i3;
        }
        int i10 = size2;
        if (mode != 1073741824) {
            size = getPaddingRight() + i5 + getPaddingLeft();
        }
        if (mode2 != 1073741824) {
            i10 = i8 + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f55558a.clear();
        this.f55559b.clear();
        this.f55560c.clear();
        this.f55562i.clear();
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
                    this.f55559b.add(Integer.valueOf(i5));
                    this.f55558a.add(this.f55562i);
                    this.f55560c.add(Integer.valueOf(i6));
                    i5 = marginLayoutParams.topMargin + measuredHeight + marginLayoutParams.bottomMargin;
                    this.f55562i = new ArrayList();
                    i6 = 0;
                }
                i6 += measuredWidth + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                i5 = Math.max(i5, measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                this.f55562i.add(childAt);
            }
        }
        this.f55559b.add(Integer.valueOf(i5));
        this.f55560c.add(Integer.valueOf(i6));
        this.f55558a.add(this.f55562i);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int size = this.f55558a.size();
        int i8 = this.f55563j;
        if (i8 != -1 && size > i8) {
            size = i8;
        }
        int i9 = paddingTop;
        int i10 = paddingLeft;
        int i11 = 0;
        while (i11 < size) {
            this.f55562i = this.f55558a.get(i11);
            int intValue = this.f55559b.get(i11).intValue();
            int intValue2 = this.f55560c.get(i11).intValue();
            int i12 = this.f55561h;
            if (i12 == -1) {
                i10 = getPaddingLeft();
            } else if (i12 == 0) {
                i10 = ((width - intValue2) / 2) + getPaddingLeft();
            } else if (i12 == 1) {
                i10 = (width - (intValue2 + getPaddingLeft())) - getPaddingRight();
                Collections.reverse(this.f55562i);
            }
            int i13 = i10;
            for (int i14 = 0; i14 < this.f55562i.size(); i14++) {
                View view = this.f55562i.get(i14);
                if (view.getVisibility() != 8) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int i15 = marginLayoutParams2.leftMargin + i13;
                    int i16 = marginLayoutParams2.topMargin + i9;
                    view.layout(i15, i16, view.getMeasuredWidth() + i15, i16 + view.getMeasuredHeight());
                    i13 += view.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
                }
            }
            i9 += intValue;
            i11++;
            i10 = i13;
        }
    }

    public void setMaxLine(int i) {
        if (this.f55563j < 0) {
            this.f55563j = 0;
        }
        this.f55563j = i;
        invalidate();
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
