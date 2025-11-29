package com.huxq17.floatball.libarary.menu;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import c.d.a.a.i.a;
import c.d.a.a.i.c;
import c.d.a.a.j.b;

/* loaded from: classes2.dex */
public class MenuLayout extends ViewGroup implements a {
    private static int z0;
    private int o0;
    private int p0;
    private float q0;
    private float r0;
    private int s0;
    private boolean t0;
    private boolean u0;
    private int v0;
    private int w0;
    private int x0;
    private c y0;

    public MenuLayout(Context context) {
        this(context, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
        if (r2 == 90.0f) goto L_0x001f;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f A[LOOP:0: B:15:0x002d->B:16:0x002f, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(int r10) {
        /*
            r9 = this;
            int r0 = r9.getChildCount()
            float r1 = r9.q0
            float r2 = r9.r0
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
            int r5 = r9.w0
            int r6 = r9.x0
            int r7 = r9.o0
            android.graphics.Rect r5 = a(r5, r6, r10, r1, r7)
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
        throw new UnsupportedOperationException("Method not decompiled: com.huxq17.floatball.libarary.menu.MenuLayout.b(int):void");
    }

    private boolean d() {
        int i = (int) (this.q0 / 90.0f);
        return i == 0 || i == 3;
    }

    private int getLayoutSize() {
        this.s0 = a(Math.abs(this.r0 - this.q0), getChildCount(), this.o0, this.p0, z0);
        return (this.s0 * 2) + this.o0 + this.p0 + 20;
    }

    private int getRadiusAndPadding() {
        return this.s0 + (this.p0 * 2);
    }

    public void a(int i) {
        int layoutSize = getLayoutSize();
        switch (i) {
            case 1:
                int i2 = layoutSize / 2;
                this.w0 = i2 - getRadiusAndPadding();
                this.x0 = i2 - getRadiusAndPadding();
                return;
            case 2:
                int i3 = layoutSize / 2;
                this.w0 = i3;
                this.x0 = i3 - getRadiusAndPadding();
                return;
            case 3:
                int i4 = layoutSize / 2;
                this.w0 = getRadiusAndPadding() + i4;
                this.x0 = i4 - getRadiusAndPadding();
                return;
            case 4:
                int i5 = layoutSize / 2;
                this.w0 = i5 - getRadiusAndPadding();
                this.x0 = i5;
                return;
            case 5:
                int i6 = layoutSize / 2;
                this.w0 = i6;
                this.x0 = i6;
                return;
            case 6:
                int i7 = layoutSize / 2;
                this.w0 = getRadiusAndPadding() + i7;
                this.x0 = i7;
                return;
            case 7:
                int i8 = layoutSize / 2;
                this.w0 = i8 - getRadiusAndPadding();
                this.x0 = i8 + getRadiusAndPadding();
                return;
            case 8:
                int i9 = layoutSize / 2;
                this.w0 = i9;
                this.x0 = i9 + getRadiusAndPadding();
                return;
            case 9:
                int i10 = layoutSize / 2;
                this.w0 = getRadiusAndPadding() + i10;
                this.x0 = i10 + getRadiusAndPadding();
                return;
            default:
                return;
        }
    }

    public boolean c() {
        return this.u0;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        return !d() ? (i - i2) - 1 : i2;
    }

    public int getChildSize() {
        return this.o0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!this.u0) {
            a(this.v0);
            b(0);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int layoutSize = getLayoutSize();
        setMeasuredDimension(layoutSize, layoutSize);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).measure(View.MeasureSpec.makeMeasureSpec(this.o0, 1073741824), View.MeasureSpec.makeMeasureSpec(this.o0, 1073741824));
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.u0) {
            super.requestLayout();
        }
    }

    public void setChildSize(int i) {
        this.o0 = i;
    }

    public void setExpand(boolean z) {
        this.t0 = z;
    }

    public MenuLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p0 = 5;
        this.t0 = false;
        this.u0 = false;
        this.v0 = 1;
        this.w0 = 0;
        this.x0 = 0;
        z0 = b.a(context, 65.0f);
        this.y0 = new c(this);
        setChildrenDrawingOrderEnabled(true);
    }

    public boolean b() {
        return this.t0;
    }

    private static int a(float f, int i, int i2, int i3, int i4) {
        if (i < 2) {
            return i4;
        }
        if (f != 360.0f) {
            i--;
        }
        return Math.max((int) (((i2 + i3) / 2) / Math.sin(Math.toRadians((f / i) / 2.0f))), i4);
    }

    private static Rect a(int i, int i2, int i3, float f, int i4) {
        double d2 = i3;
        double d3 = f;
        double cos = i + (Math.cos(Math.toRadians(d3)) * d2);
        double sin = i2 + (d2 * Math.sin(Math.toRadians(d3)));
        double d4 = i4 / 2;
        return new Rect((int) (cos - d4), (int) (sin - d4), (int) (cos + d4), (int) (sin + d4));
    }

    public void a(int i, int i2) {
        this.v0 = i;
        this.t0 = !this.t0;
        this.u0 = true;
        this.s0 = a(Math.abs(this.r0 - this.q0), getChildCount(), this.o0, this.p0, z0);
        this.y0.a(this.t0 ? 0 : this.s0, 0, this.t0 ? this.s0 : -this.s0, 0, i2);
    }

    @Override // c.d.a.a.i.a
    public void a(int i, int i2, int i3, int i4) {
        b(i3);
    }

    @Override // c.d.a.a.i.a
    public void a() {
        this.u0 = false;
        if (!this.t0) {
            ((FloatMenu) getParent()).c();
        }
    }

    public void a(float f, float f2, int i) {
        this.v0 = i;
        if (this.q0 != f || this.r0 != f2) {
            this.q0 = f;
            this.r0 = f2;
            a(i);
            requestLayout();
        }
    }

    public void a(float f, float f2) {
        a(f, f2, this.v0);
    }
}
