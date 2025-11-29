package com.huxq17.floatball.libarary.menu;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.huxq17.floatball.libarary.p266b.ICarrier;
import com.huxq17.floatball.libarary.p266b.ScrollRunner;
import com.huxq17.floatball.libarary.p267c.DensityUtil;

/* loaded from: classes2.dex */
public class MenuLayout extends ViewGroup implements ICarrier {

    /* renamed from: e */
    private static int f26681e;

    /* renamed from: a */
    private int f26682a;

    /* renamed from: b */
    private int f26683b;

    /* renamed from: c */
    private float f26684c;

    /* renamed from: d */
    private float f26685d;

    /* renamed from: f */
    private int f26686f;

    /* renamed from: g */
    private boolean f26687g;

    /* renamed from: h */
    private boolean f26688h;

    /* renamed from: i */
    private int f26689i;

    /* renamed from: j */
    private int f26690j;

    /* renamed from: k */
    private int f26691k;

    /* renamed from: l */
    private ScrollRunner f26692l;

    /* renamed from: a */
    public void m14666a(int i) {
        int layoutSize = getLayoutSize();
        switch (i) {
            case 1:
                int i2 = layoutSize / 2;
                this.f26690j = i2 - getRadiusAndPadding();
                this.f26691k = i2 - getRadiusAndPadding();
                return;
            case 2:
                int i3 = layoutSize / 2;
                this.f26690j = i3;
                this.f26691k = i3 - getRadiusAndPadding();
                return;
            case 3:
                int i4 = layoutSize / 2;
                this.f26690j = getRadiusAndPadding() + i4;
                this.f26691k = i4 - getRadiusAndPadding();
                return;
            case 4:
                int i5 = layoutSize / 2;
                this.f26690j = i5 - getRadiusAndPadding();
                this.f26691k = i5;
                return;
            case 5:
                int i6 = layoutSize / 2;
                this.f26690j = i6;
                this.f26691k = i6;
                return;
            case 6:
                int i7 = layoutSize / 2;
                this.f26690j = getRadiusAndPadding() + i7;
                this.f26691k = i7;
                return;
            case 7:
                int i8 = layoutSize / 2;
                this.f26690j = i8 - getRadiusAndPadding();
                this.f26691k = i8 + getRadiusAndPadding();
                return;
            case 8:
                int i9 = layoutSize / 2;
                this.f26690j = i9;
                this.f26691k = i9 + getRadiusAndPadding();
                return;
            case 9:
                int i10 = layoutSize / 2;
                this.f26690j = getRadiusAndPadding() + i10;
                this.f26691k = i10 + getRadiusAndPadding();
                return;
            default:
                return;
        }
    }

    private int getRadiusAndPadding() {
        return this.f26686f + (this.f26683b * 2);
    }

    public MenuLayout(Context context) {
        this(context, null);
    }

    public MenuLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26683b = 5;
        this.f26687g = false;
        this.f26688h = false;
        this.f26689i = 1;
        this.f26690j = 0;
        this.f26691k = 0;
        f26681e = DensityUtil.m14784a(context, 65.0f);
        this.f26692l = new ScrollRunner(this);
        setChildrenDrawingOrderEnabled(true);
    }

    /* renamed from: a */
    private static int m14667a(float f, int i, int i2, int i3, int i4) {
        if (i < 2) {
            return i4;
        }
        if (f != 360.0f) {
            i--;
        }
        return Math.max((int) (((i2 + i3) / 2) / Math.sin(Math.toRadians((f / i) / 2.0f))), i4);
    }

    /* renamed from: a */
    private static Rect m14664a(int i, int i2, int i3, float f, int i4) {
        double d = i3;
        double d2 = f;
        double cos = i + (Math.cos(Math.toRadians(d2)) * d);
        double sin = i2 + (d * Math.sin(Math.toRadians(d2)));
        double d3 = i4 / 2;
        return new Rect((int) (cos - d3), (int) (sin - d3), (int) (cos + d3), (int) (sin + d3));
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int layoutSize = getLayoutSize();
        setMeasuredDimension(layoutSize, layoutSize);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).measure(View.MeasureSpec.makeMeasureSpec(this.f26682a, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f26682a, 1073741824));
        }
    }

    private int getLayoutSize() {
        this.f26686f = m14667a(Math.abs(this.f26685d - this.f26684c), getChildCount(), this.f26682a, this.f26683b, f26681e);
        return (this.f26686f * 2) + this.f26682a + this.f26683b + 20;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!this.f26688h) {
            m14666a(this.f26689i);
            m14661b(0);
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        return !m14659d() ? (i - i2) - 1 : i2;
    }

    /* renamed from: d */
    private boolean m14659d() {
        int i = (int) (this.f26684c / 90.0f);
        return i == 0 || i == 3;
    }

    /* renamed from: b */
    private void m14661b(int i) {
        float f;
        int childCount = getChildCount();
        float f2 = this.f26684c;
        float abs = Math.abs(this.f26685d - f2);
        if (childCount == 1) {
            f = abs / (childCount + 1);
            f2 += f;
        } else if (childCount != 2) {
            f = abs / (abs == 360.0f ? childCount : childCount - 1);
        } else if (abs == 90.0f) {
            f = abs / (childCount - 1);
        } else {
            f = abs / (childCount + 1);
            f2 += f;
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            int childDrawingOrder = getChildDrawingOrder(childCount, i2);
            Rect a = m14664a(this.f26690j, this.f26691k, i, f2, this.f26682a);
            f2 += f;
            getChildAt(childDrawingOrder).layout(a.left, a.top, a.right, a.bottom);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f26688h) {
            super.requestLayout();
        }
    }

    /* renamed from: a */
    public void m14665a(int i, int i2) {
        this.f26689i = i;
        this.f26687g = !this.f26687g;
        this.f26688h = true;
        this.f26686f = m14667a(Math.abs(this.f26685d - this.f26684c), getChildCount(), this.f26682a, this.f26683b, f26681e);
        this.f26692l.m14813a(this.f26687g ? 0 : this.f26686f, 0, this.f26687g ? this.f26686f : -this.f26686f, 0, i2);
    }

    /* renamed from: a */
    public boolean m14670a() {
        return this.f26688h;
    }

    @Override // com.huxq17.floatball.libarary.p266b.ICarrier
    /* renamed from: a */
    public void mo14663a(int i, int i2, int i3, int i4) {
        m14661b(i3);
    }

    @Override // com.huxq17.floatball.libarary.p266b.ICarrier
    /* renamed from: b */
    public void mo14662b() {
        this.f26688h = false;
        if (!this.f26687g) {
            ((FloatMenu) getParent()).m14680b();
        }
    }

    /* renamed from: c */
    public boolean m14660c() {
        return this.f26687g;
    }

    /* renamed from: a */
    public void m14668a(float f, float f2, int i) {
        this.f26689i = i;
        if (this.f26684c != f || this.f26685d != f2) {
            this.f26684c = f;
            this.f26685d = f2;
            m14666a(i);
            requestLayout();
        }
    }

    /* renamed from: a */
    public void m14669a(float f, float f2) {
        m14668a(f, f2, this.f26689i);
    }

    public void setChildSize(int i) {
        this.f26682a = i;
    }

    public int getChildSize() {
        return this.f26682a;
    }

    public void setExpand(boolean z) {
        this.f26687g = z;
    }
}
