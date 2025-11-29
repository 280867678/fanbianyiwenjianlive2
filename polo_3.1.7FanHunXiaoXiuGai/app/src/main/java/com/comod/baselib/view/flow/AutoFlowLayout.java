package com.comod.baselib.view.flow;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.comod.baselib.R$styleable;
import java.util.ArrayList;
import java.util.List;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p131a.p136e.p142d.FlowAdapter;

/* loaded from: classes.dex */
public class AutoFlowLayout<T> extends ViewGroup {

    /* renamed from: d */
    public boolean f1730d;

    /* renamed from: f */
    public int f1732f;

    /* renamed from: g */
    public int f1733g;

    /* renamed from: h */
    public AbstractC0912c f1734h;

    /* renamed from: j */
    public boolean f1736j;

    /* renamed from: l */
    public View f1738l;

    /* renamed from: n */
    public FlowAdapter<T> f1740n;

    /* renamed from: o */
    public float f1741o;

    /* renamed from: p */
    public float f1742p;

    /* renamed from: q */
    public int f1743q;

    /* renamed from: r */
    public int f1744r;

    /* renamed from: s */
    public boolean f1745s;

    /* renamed from: t */
    public boolean f1746t;

    /* renamed from: u */
    public float f1747u;

    /* renamed from: v */
    public int f1748v;

    /* renamed from: w */
    public boolean f1749w;

    /* renamed from: x */
    public AbstractC0913d f1750x;

    /* renamed from: b */
    public List<List<View>> f1728b = new ArrayList();

    /* renamed from: c */
    public List<Integer> f1729c = new ArrayList();

    /* renamed from: e */
    public List<Integer> f1731e = new ArrayList();

    /* renamed from: i */
    public int f1735i = -1;

    /* renamed from: k */
    public int f1737k = 10;

    /* renamed from: m */
    public List<View> f1739m = new ArrayList();

    /* renamed from: com.comod.baselib.view.flow.AutoFlowLayout$a */
    /* loaded from: classes.dex */
    public class View$OnLongClickListenerC0910a implements View.OnLongClickListener {

        /* renamed from: b */
        public final /* synthetic */ Integer f1751b;

        public View$OnLongClickListenerC0910a(Integer num) {
            this.f1751b = num;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (AutoFlowLayout.this.f1750x == null) {
                return false;
            }
            AutoFlowLayout.this.f1750x.m20013a(((Integer) (this.f1751b.intValue() == -1 ? view.getTag() : this.f1751b)).intValue(), view);
            return true;
        }
    }

    /* renamed from: com.comod.baselib.view.flow.AutoFlowLayout$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0911b implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ Integer f1753b;

        public View$OnClickListenerC0911b(Integer num) {
            this.f1753b = num;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AutoFlowLayout.this.f1736j) {
                if (AutoFlowLayout.this.f1739m.contains(view)) {
                    AutoFlowLayout.this.f1739m.remove(view);
                    view.setSelected(false);
                } else if (AutoFlowLayout.this.f1739m.size() >= AutoFlowLayout.this.f1737k) {
                    Context context = AutoFlowLayout.this.getContext();
                    ToastUtil.m9102c(context, "最多可选择" + AutoFlowLayout.this.f1737k + "个标签");
                    return;
                } else {
                    view.setSelected(true);
                    AutoFlowLayout.this.f1739m.add(view);
                    AutoFlowLayout.this.f1738l = view;
                }
            } else if (view.isSelected()) {
                view.setSelected(false);
            } else {
                if (AutoFlowLayout.this.f1738l != null) {
                    AutoFlowLayout.this.f1738l.setSelected(false);
                }
                view.setSelected(true);
                AutoFlowLayout.this.f1738l = view;
            }
            if (AutoFlowLayout.this.f1734h != null) {
                AutoFlowLayout.this.f1734h.mo9803a(((Integer) (this.f1753b.intValue() == -1 ? view.getTag() : this.f1753b)).intValue(), view);
            }
        }
    }

    /* renamed from: com.comod.baselib.view.flow.AutoFlowLayout$c */
    /* loaded from: classes.dex */
    public interface AbstractC0912c {
        /* renamed from: a */
        void mo9803a(int i, View view);
    }

    /* renamed from: com.comod.baselib.view.flow.AutoFlowLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC0913d {
        /* renamed from: a */
        void m20013a(int i, View view);
    }

    public AutoFlowLayout(Context context) {
        super(context);
    }

    /* renamed from: c */
    public final void m20018c(int i, int i2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f1745s && this.f1746t) {
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.f1747u);
            paint.setColor(this.f1748v);
            for (int i = 0; i < this.f1744r; i++) {
                int i2 = 0;
                while (true) {
                    int i3 = this.f1743q;
                    if (i2 < i3) {
                        View childAt = getChildAt((i3 * i) + i2);
                        if (i2 == this.f1743q - 1) {
                            if (i != this.f1744r - 1) {
                                canvas.drawLine(childAt.getLeft() - (this.f1741o / 2.0f), (this.f1742p / 2.0f) + childAt.getBottom(), childAt.getRight(), (this.f1742p / 2.0f) + childAt.getBottom(), paint);
                            }
                        } else if (i == this.f1744r - 1) {
                            canvas.drawLine((this.f1741o / 2.0f) + childAt.getRight(), childAt.getTop() - (this.f1742p / 2.0f), (this.f1741o / 2.0f) + childAt.getRight(), childAt.getBottom(), paint);
                        } else {
                            if (i2 == 0) {
                                canvas.drawLine(childAt.getLeft(), (this.f1742p / 2.0f) + childAt.getBottom(), (this.f1741o / 2.0f) + childAt.getRight(), (this.f1742p / 2.0f) + childAt.getBottom(), paint);
                            } else {
                                canvas.drawLine(childAt.getLeft() - (this.f1741o / 2.0f), (this.f1742p / 2.0f) + childAt.getBottom(), (this.f1741o / 2.0f) + childAt.getRight(), (this.f1742p / 2.0f) + childAt.getBottom(), paint);
                            }
                            if (i == 0) {
                                canvas.drawLine((this.f1741o / 2.0f) + childAt.getRight(), childAt.getTop(), (this.f1741o / 2.0f) + childAt.getRight(), (this.f1742p / 2.0f) + childAt.getBottom(), paint);
                            } else {
                                canvas.drawLine((this.f1741o / 2.0f) + childAt.getRight(), childAt.getTop() - (this.f1742p / 2.0f), (this.f1741o / 2.0f) + childAt.getRight(), (this.f1742p / 2.0f) + childAt.getBottom(), paint);
                            }
                        }
                        i2++;
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(super.generateDefaultLayoutParams());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public List<View> getCheckedViews() {
        if (this.f1736j) {
            return this.f1739m;
        }
        this.f1739m.add(this.f1738l);
        return this.f1739m;
    }

    public int getColumnNumbers() {
        return this.f1743q;
    }

    public int getCutLineColor() {
        return this.f1748v;
    }

    public float getCutLineWidth() {
        return this.f1747u;
    }

    public float getHorizontalSpace() {
        return this.f1741o;
    }

    public int getMaxLineNumbers() {
        return this.f1732f;
    }

    public int getRowNumbers() {
        return this.f1744r;
    }

    public View getSelectedView() {
        return this.f1738l;
    }

    public float getVerticalSpace() {
        return this.f1742p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f1745s) {
            m20019c();
        } else {
            m20022b();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f1745s) {
            m20021b(i, i2);
        } else {
            m20027a(i, i2);
        }
    }

    public void setAdapter(FlowAdapter<T> aVar) {
        this.f1740n = aVar;
        if (this.f1740n.m9018a() != 0) {
            for (int i = 0; i < this.f1740n.m9018a(); i++) {
                addView(this.f1740n.mo9017a(i));
            }
            requestLayout();
        }
    }

    public void setAllViews(List<View> list) {
        removeAllViews();
        if (!(list == null || list.size() == 0)) {
            for (int i = 0; i < list.size(); i++) {
                addView(list.get(i));
            }
            requestLayout();
        }
    }

    public void setColumnNumbers(int i) {
        this.f1743q = i;
        requestLayout();
    }

    public void setCutLine(boolean z) {
        this.f1746t = z;
        invalidate();
    }

    public void setCutLineColor(int i) {
        this.f1748v = i;
        invalidate();
    }

    public void setCutLineWidth(float f) {
        this.f1747u = f;
        invalidate();
    }

    public void setHorizontalSpace(int i) {
        this.f1741o = i;
        requestLayout();
    }

    public void setLineCenter(boolean z) {
        this.f1749w = z;
        requestLayout();
    }

    public void setMaxLines(int i) {
        this.f1732f = i;
        requestLayout();
    }

    public void setMultiChecked(boolean z) {
        this.f1736j = z;
    }

    public void setOnItemClickListener(AbstractC0912c cVar) {
        this.f1734h = cVar;
    }

    public void setOnLongItemClickListener(AbstractC0913d dVar) {
        this.f1750x = dVar;
    }

    public void setRowNumbers(int i) {
        this.f1744r = i;
        requestLayout();
    }

    public void setSingleLine(boolean z) {
        this.f1730d = z;
        requestLayout();
    }

    public void setVerticalSpace(int i) {
        this.f1742p = i;
        requestLayout();
    }

    public void setmMustCheckedNum(int i) {
        this.f1737k = i;
    }

    /* renamed from: b */
    public final void m20021b(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (this.f1744r == 0) {
            this.f1744r = getChildCount() % this.f1743q == 0 ? getChildCount() / this.f1743q : (getChildCount() / this.f1743q) + 1;
        }
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i3 = this.f1744r;
            if (i4 >= i3) {
                break;
            }
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int i10 = this.f1743q;
                if (i7 < i10) {
                    View childAt = getChildAt((i10 * i4) + i7);
                    if (childAt != null) {
                        mode2 = mode2;
                        mode = mode;
                        if (childAt.getVisibility() != 8) {
                            measureChild(childAt, i, i2);
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                            i8 += childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                            i9 = Math.max(i9, childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                        }
                    } else {
                        mode = mode;
                        mode2 = mode2;
                    }
                    i7++;
                }
            }
            i5 = Math.max(i8, i5);
            i6 += i9;
            i4++;
        }
        int i11 = (int) (i5 + (this.f1741o * (this.f1743q - 1)) + paddingLeft + paddingRight);
        size2 = (int) (i6 + (this.f1742p * (i3 - 1)) + paddingBottom + paddingTop);
        if (i11 > size) {
            i11 = size;
        }
        if (size2 > size2) {
            size2 = size2;
        }
        if (mode == 1073741824) {
            i11 = size;
        }
        if (mode2 != 1073741824) {
        }
        setMeasuredDimension(i11, size2);
    }

    /* renamed from: c */
    public final void m20019c() {
        int i;
        int i2;
        this.f1739m.clear();
        this.f1735i = -1;
        int width = getWidth();
        int height = getHeight();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getChildAt(0).getLayoutParams();
        float f = this.f1741o;
        int paddingLeft = (((int) ((((width - getPaddingLeft()) - getPaddingRight()) - (f * (i - 1))) / this.f1743q)) - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
        float f2 = this.f1742p;
        int paddingTop = (((int) ((((height - getPaddingTop()) - getPaddingBottom()) - (f2 * (i2 - 1))) / this.f1744r)) - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin;
        for (int i3 = 0; i3 < this.f1744r; i3++) {
            int i4 = 0;
            while (true) {
                int i5 = this.f1743q;
                if (i4 < i5) {
                    View childAt = getChildAt((i5 * i3) + i4);
                    if (childAt != null) {
                        this.f1735i++;
                        if (childAt.getVisibility() != 8) {
                            m20025a(childAt, (Integer) (-1));
                            int i6 = marginLayoutParams.leftMargin;
                            int paddingLeft2 = ((int) (getPaddingLeft() + (i4 * (paddingLeft + this.f1741o)))) + ((marginLayoutParams.rightMargin + i6) * i4) + i6;
                            int i7 = marginLayoutParams.topMargin;
                            int paddingTop2 = ((int) (getPaddingTop() + (i3 * (paddingTop + this.f1742p)))) + ((marginLayoutParams.bottomMargin + i7) * i3) + i7;
                            childAt.layout(paddingLeft2, paddingTop2, paddingLeft2 + paddingLeft, paddingTop + paddingTop2);
                        }
                    }
                    i4++;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public final void m20026a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AutoFlowLayout);
        this.f1730d = obtainStyledAttributes.getBoolean(R$styleable.AutoFlowLayout_singleLine, false);
        this.f1732f = obtainStyledAttributes.getInteger(R$styleable.AutoFlowLayout_maxLines, Integer.MAX_VALUE);
        this.f1736j = obtainStyledAttributes.getBoolean(R$styleable.AutoFlowLayout_multiChecked, false);
        this.f1741o = obtainStyledAttributes.getDimension(R$styleable.AutoFlowLayout_horizontalSpace, 0.0f);
        this.f1742p = obtainStyledAttributes.getDimension(R$styleable.AutoFlowLayout_verticalSpace, 0.0f);
        this.f1743q = obtainStyledAttributes.getInteger(R$styleable.AutoFlowLayout_columnNumbers, 0);
        this.f1744r = obtainStyledAttributes.getInteger(R$styleable.AutoFlowLayout_rowNumbers, 0);
        this.f1748v = obtainStyledAttributes.getColor(R$styleable.AutoFlowLayout_cutLineColor, getResources().getColor(17170432));
        this.f1747u = obtainStyledAttributes.getDimension(R$styleable.AutoFlowLayout_cutLineWidth, 1.0f);
        this.f1746t = obtainStyledAttributes.getBoolean(R$styleable.AutoFlowLayout_cutLine, false);
        this.f1749w = obtainStyledAttributes.getBoolean(R$styleable.AutoFlowLayout_lineCenter, false);
        if (this.f1743q != 0) {
            this.f1745s = true;
        }
        obtainStyledAttributes.recycle();
    }

    public AutoFlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m20026a(context, attributeSet);
    }

    public AutoFlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m20026a(context, attributeSet);
    }

    /* renamed from: a */
    public final void m20027a(int i, int i2) {
        int i3 = 0;
        this.f1733g = 0;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int childCount = getChildCount();
        int i4 = 0;
        size = 0;
        while (true) {
            if (i3 >= childCount) {
                paddingTop = size2;
                break;
            }
            View childAt = getChildAt(i3);
            measureChild(childAt, i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            paddingTop = size2;
            int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            int i5 = paddingLeft + measuredWidth;
            if (i5 > size) {
                size = Math.max(paddingLeft, measuredWidth);
                paddingTop += i4;
                this.f1733g++;
                if (this.f1733g >= this.f1732f) {
                    m20018c(i3 + 1, childCount);
                    break;
                } else if (this.f1730d) {
                    m20018c(i3 + 1, childCount);
                    break;
                } else {
                    i4 = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            } else {
                i4 = Math.max(i4, measuredHeight);
                paddingLeft = i5;
            }
            if (i3 == childCount - 1) {
                paddingTop += i4;
                size = Math.max(size, paddingLeft);
            }
            i3++;
            size2 = paddingTop;
        }
        if (mode != 1073741824) {
        }
        if (mode2 == 1073741824) {
        }
        setMeasuredDimension(size, paddingTop);
    }

    /* renamed from: b */
    public final void m20022b() {
        List<List<View>> list;
        this.f1735i = -1;
        this.f1733g = 0;
        this.f1728b.clear();
        this.f1731e.clear();
        this.f1729c.clear();
        this.f1739m.clear();
        int width = getWidth();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        ArrayList arrayList2 = arrayList;
        int i = paddingTop;
        int i2 = paddingLeft;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (marginLayoutParams.leftMargin + measuredWidth + marginLayoutParams.rightMargin + getPaddingRight() + i2 > width) {
                this.f1731e.add(Integer.valueOf(i));
                this.f1728b.add(arrayList2);
                this.f1729c.add(Integer.valueOf(marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + getPaddingRight() + i2));
                arrayList2 = new ArrayList();
                this.f1733g++;
                if (this.f1733g >= this.f1732f) {
                    m20018c(i3 + 1, childCount);
                } else if (this.f1730d) {
                    m20018c(i3 + 1, childCount);
                } else {
                    i2 = 0;
                }
                i2 = 0;
                break;
            }
            i2 += measuredWidth + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            i = Math.max(i, measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
            arrayList2.add(childAt);
        }
        this.f1731e.add(Integer.valueOf(i));
        this.f1728b.add(arrayList2);
        this.f1729c.add(Integer.valueOf(i2));
        int paddingLeft2 = getPaddingLeft();
        int paddingTop2 = getPaddingTop();
        int size = this.f1728b.size();
        if (this.f1728b.get(list.size() - 1).size() == 0) {
            size = this.f1728b.size() - 1;
        }
        int i4 = paddingTop2;
        int i5 = paddingLeft2;
        int i6 = 0;
        while (i6 < size) {
            List<View> list2 = this.f1728b.get(i6);
            int intValue = this.f1731e.get(i6).intValue();
            if (this.f1749w && this.f1729c.get(i6).intValue() < getWidth()) {
                i5 += (getWidth() - this.f1729c.get(i6).intValue()) / 2;
            }
            for (int i7 = 0; i7 < list2.size(); i7++) {
                View view = list2.get(i7);
                this.f1735i++;
                if (view.getVisibility() != 8) {
                    m20025a(view, (Integer) (-1));
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int i8 = marginLayoutParams2.leftMargin + i5;
                    int i9 = marginLayoutParams2.topMargin + i4;
                    view.layout(i8, i9, view.getMeasuredWidth() + i8, view.getMeasuredHeight() + i9);
                    i5 += view.getMeasuredWidth() + marginLayoutParams2.rightMargin + marginLayoutParams2.leftMargin;
                }
            }
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) getChildAt(0).getLayoutParams();
            int paddingLeft3 = getPaddingLeft();
            i4 += intValue + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
            i6++;
            i5 = paddingLeft3;
        }
    }

    /* renamed from: a */
    public final void m20025a(View view, Integer num) {
        if (view.getTag() == null) {
            view.setTag(Integer.valueOf(this.f1735i));
        }
        view.setOnLongClickListener(new View$OnLongClickListenerC0910a(num));
        view.setOnClickListener(new View$OnClickListenerC0911b(num));
    }

    /* renamed from: a */
    public boolean m20028a() {
        if (getChildCount() <= 0) {
            return false;
        }
        removeAllViews();
        return true;
    }
}
