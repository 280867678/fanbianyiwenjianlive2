package com.comod.baselib.view.floatball.menu;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import p067e.p130f.p131a.p136e.p138c.p140e.ICarrier;
import p067e.p130f.p131a.p136e.p138c.p140e.ScrollRunner;
import p067e.p130f.p131a.p136e.p138c.p141f.C4331b;

/* loaded from: classes.dex */
public class MenuLayout extends ViewGroup implements ICarrier {

    /* renamed from: m */
    public static int f1716m;

    /* renamed from: b */
    public int f1717b;

    /* renamed from: c */
    public int f1718c;

    /* renamed from: d */
    public float f1719d;

    /* renamed from: e */
    public float f1720e;

    /* renamed from: f */
    public int f1721f;

    /* renamed from: g */
    public boolean f1722g;

    /* renamed from: h */
    public boolean f1723h;

    /* renamed from: i */
    public int f1724i;

    /* renamed from: j */
    public int f1725j;

    /* renamed from: k */
    public int f1726k;

    /* renamed from: l */
    public ScrollRunner f1727l;

    public MenuLayout(Context context) {
        this(context, null);
    }

    private int getLayoutSize() {
        this.f1721f = m20036a(Math.abs(this.f1720e - this.f1719d), getChildCount(), this.f1717b, this.f1718c, f1716m);
        return (this.f1721f * 2) + this.f1717b + this.f1718c + 20;
    }

    private int getRadiusAndPadding() {
        return this.f1721f + (this.f1718c * 2);
    }

    /* renamed from: a */
    public void m20035a(int i) {
        int layoutSize = getLayoutSize();
        switch (i) {
            case 1:
                int i2 = layoutSize / 2;
                this.f1725j = i2 - getRadiusAndPadding();
                this.f1726k = i2 - getRadiusAndPadding();
                return;
            case 2:
                int i3 = layoutSize / 2;
                this.f1725j = i3;
                this.f1726k = i3 - getRadiusAndPadding();
                return;
            case 3:
                int i4 = layoutSize / 2;
                this.f1725j = getRadiusAndPadding() + i4;
                this.f1726k = i4 - getRadiusAndPadding();
                return;
            case 4:
                int i5 = layoutSize / 2;
                this.f1725j = i5 - getRadiusAndPadding();
                this.f1726k = i5;
                return;
            case 5:
                int i6 = layoutSize / 2;
                this.f1725j = i6;
                this.f1726k = i6;
                return;
            case 6:
                int i7 = layoutSize / 2;
                this.f1725j = getRadiusAndPadding() + i7;
                this.f1726k = i7;
                return;
            case 7:
                int i8 = layoutSize / 2;
                this.f1725j = i8 - getRadiusAndPadding();
                this.f1726k = i8 + getRadiusAndPadding();
                return;
            case 8:
                int i9 = layoutSize / 2;
                this.f1725j = i9;
                this.f1726k = i9 + getRadiusAndPadding();
                return;
            case 9:
                int i10 = layoutSize / 2;
                this.f1725j = getRadiusAndPadding() + i10;
                this.f1726k = i10 + getRadiusAndPadding();
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
        if (r2 == 90.0f) goto L_0x001f;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f A[LOOP:0: B:15:0x002d->B:16:0x002f, LOOP_END] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m20031b(int r10) {
        /*
            r9 = this;
            int r0 = r9.getChildCount()
            float r1 = r9.f1719d
            float r2 = r9.f1720e
            float r2 = r2 - r1
            float r2 = java.lang.Math.abs(r2)
            r3 = 1
            if (r0 != r3) goto L_0x0016
        L_0x0010:
            int r3 = r0 + 1
            float r3 = (float) r3
            float r2 = r2 / r3
            float r1 = r1 + r2
            goto L_0x002c
        L_0x0016:
            r3 = 2
            if (r0 != r3) goto L_0x0024
            r3 = 1119092736(0x42b40000, float:90.0)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x0010
        L_0x001f:
            int r3 = r0 + (-1)
            float r3 = (float) r3
        L_0x0022:
            float r2 = r2 / r3
            goto L_0x002c
        L_0x0024:
            r3 = 1135869952(0x43b40000, float:360.0)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x001f
            float r3 = (float) r0
            goto L_0x0022
        L_0x002c:
            r3 = 0
        L_0x002d:
            if (r3 >= r0) goto L_0x0050
            int r4 = r9.getChildDrawingOrder(r0, r3)
            int r5 = r9.f1725j
            int r6 = r9.f1726k
            int r7 = r9.f1717b
            android.graphics.Rect r5 = m20033a(r5, r6, r10, r1, r7)
            float r1 = r1 + r2
            android.view.View r4 = r9.getChildAt(r4)
            int r6 = r5.left
            int r7 = r5.top
            int r8 = r5.right
            int r5 = r5.bottom
            r4.layout(r6, r7, r8, r5)
            int r3 = r3 + 1
            goto L_0x002d
        L_0x0050:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.comod.baselib.view.floatball.menu.MenuLayout.m20031b(int):void");
    }

    /* renamed from: c */
    public final boolean m20030c() {
        int i = (int) (this.f1719d / 90.0f);
        return i == 0 || i == 3;
    }

    /* renamed from: d */
    public boolean m20029d() {
        return this.f1723h;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        return !m20030c() ? (i - i2) - 1 : i2;
    }

    public int getChildSize() {
        return this.f1717b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!this.f1723h) {
            m20035a(this.f1724i);
            m20031b(0);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int layoutSize = getLayoutSize();
        setMeasuredDimension(layoutSize, layoutSize);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).measure(View.MeasureSpec.makeMeasureSpec(this.f1717b, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(this.f1717b, AntiCollisionHashMap.MAXIMUM_CAPACITY));
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f1723h) {
            super.requestLayout();
        }
    }

    public void setArc(float f, float f2, int i) {
        this.f1724i = i;
        if (this.f1719d != f || this.f1720e != f2) {
            this.f1719d = f;
            this.f1720e = f2;
            m20035a(i);
            requestLayout();
        }
    }

    public void setChildSize(int i) {
        this.f1717b = i;
    }

    public void setExpand(boolean z) {
        this.f1722g = z;
    }

    public MenuLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1718c = 5;
        this.f1722g = false;
        this.f1723h = false;
        this.f1724i = 1;
        this.f1725j = 0;
        this.f1726k = 0;
        f1716m = C4331b.m9026a(context, 65.0f);
        this.f1727l = new ScrollRunner(this);
        setChildrenDrawingOrderEnabled(true);
    }

    /* renamed from: b */
    public boolean m20032b() {
        return this.f1722g;
    }

    public void setArc(float f, float f2) {
        setArc(f, f2, this.f1724i);
    }

    /* renamed from: a */
    public static int m20036a(float f, int i, int i2, int i3, int i4) {
        if (i < 2) {
            return i4;
        }
        if (f != 360.0f) {
            i--;
        }
        double d = (i2 + i3) / 2;
        double sin = Math.sin(Math.toRadians((f / i) / 2.0f));
        Double.isNaN(d);
        return Math.max((int) (d / sin), i4);
    }

    /* renamed from: a */
    public static Rect m20033a(int i, int i2, int i3, float f, int i4) {
        double d = i;
        double d2 = i3;
        double d3 = f;
        double cos = Math.cos(Math.toRadians(d3));
        Double.isNaN(d2);
        Double.isNaN(d);
        double d4 = d + (cos * d2);
        double d5 = i2;
        double sin = Math.sin(Math.toRadians(d3));
        Double.isNaN(d2);
        Double.isNaN(d5);
        double d6 = d5 + (d2 * sin);
        double d7 = i4 / 2;
        Double.isNaN(d7);
        Double.isNaN(d7);
        Double.isNaN(d7);
        Double.isNaN(d7);
        return new Rect((int) (d4 - d7), (int) (d6 - d7), (int) (d4 + d7), (int) (d6 + d7));
    }

    /* renamed from: a */
    public void m20034a(int i, int i2) {
        this.f1724i = i;
        this.f1722g = !this.f1722g;
        this.f1723h = true;
        this.f1721f = m20036a(Math.abs(this.f1720e - this.f1719d), getChildCount(), this.f1717b, this.f1718c, f1716m);
        this.f1727l.m9030a(this.f1722g ? 0 : this.f1721f, 0, this.f1722g ? this.f1721f : -this.f1721f, 0, i2);
    }

    @Override // p067e.p130f.p131a.p136e.p138c.p140e.ICarrier
    /* renamed from: a */
    public void mo9036a(int i, int i2, int i3, int i4) {
        m20031b(i3);
    }

    @Override // p067e.p130f.p131a.p136e.p138c.p140e.ICarrier
    /* renamed from: a */
    public void mo9037a() {
        this.f1723h = false;
        if (!this.f1722g) {
            ((FloatMenu) getParent()).m20045b();
        }
    }
}
