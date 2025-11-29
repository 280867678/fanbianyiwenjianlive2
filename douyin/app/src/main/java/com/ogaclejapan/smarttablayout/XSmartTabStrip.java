package com.ogaclejapan.smarttablayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.ogaclejapan.smarttablayout.XSmartTabLayout;

/* loaded from: classes2.dex */
public class XSmartTabStrip extends LinearLayout {
    private static final int M0 = 0;
    private static final int N0 = 1;
    private static final int O0 = 2;
    private static final int P0 = -1;
    private static final int Q0 = 0;
    private static final byte R0 = 38;
    private static final int S0 = 2;
    private static final byte T0 = 38;
    private static final int U0 = 8;
    private static final int V0 = -13388315;
    private static final float W0 = 0.0f;
    private static final int X0 = 1;
    private static final byte Y0 = 32;
    private static final float Z0 = 0.5f;
    private static final boolean a1 = false;
    private static final boolean b1 = false;
    private static final boolean c1 = false;
    private static final int d1 = 0;
    private static final boolean e1 = false;
    private final float A0;
    private final Paint B0;
    private final int C0;
    private final Paint D0;
    private final float E0;
    private final b F0;
    private final boolean G0;
    private int H0;
    private int I0;
    private float J0;
    private com.ogaclejapan.smarttablayout.b K0;
    private XSmartTabLayout.g L0;
    private final int o0;
    private final int p0;
    private final int q0;
    private final int r0;
    private final Paint s0;
    private final RectF t0 = new RectF();
    private final boolean u0;
    private final boolean v0;
    private final boolean w0;
    private final int x0;
    private final int y0;
    private final int z0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class b implements SmartTabLayout.g {

        /* renamed from: a  reason: collision with root package name */
        private int[] f9406a;

        /* renamed from: b  reason: collision with root package name */
        private int[] f9407b;

        private b() {
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabLayout.g
        public final int a(int i) {
            int[] iArr = this.f9406a;
            return iArr[i % iArr.length];
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabLayout.g
        public final int b(int i) {
            int[] iArr = this.f9407b;
            return iArr[i % iArr.length];
        }

        void a(int... iArr) {
            this.f9407b = iArr;
        }

        void b(int... iArr) {
            this.f9406a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public XSmartTabStrip(Context context, AttributeSet attributeSet) {
        super(context);
        int[] iArr;
        int i;
        int[] iArr2;
        setWillNotDraw(false);
        float f = getResources().getDisplayMetrics().density;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16842800, typedValue, true);
        int i2 = typedValue.data;
        float f2 = 0.0f * f;
        int a2 = a(i2, (byte) 38);
        int i3 = (int) f2;
        int a3 = a(i2, (byte) 38);
        int a4 = a(i2, (byte) Y0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.stl_SmartTabLayout);
        boolean z = obtainStyledAttributes.getBoolean(R.styleable.stl_SmartTabLayout_stl_indicatorAlwaysInCenter, false);
        boolean z2 = obtainStyledAttributes.getBoolean(R.styleable.stl_SmartTabLayout_stl_indicatorWithoutPadding, false);
        boolean z3 = obtainStyledAttributes.getBoolean(R.styleable.stl_SmartTabLayout_stl_indicatorInFront, false);
        int i4 = obtainStyledAttributes.getInt(R.styleable.stl_SmartTabLayout_stl_indicatorInterpolation, 0);
        int i5 = obtainStyledAttributes.getInt(R.styleable.stl_SmartTabLayout_stl_indicatorGravity, 0);
        int color = obtainStyledAttributes.getColor(R.styleable.stl_SmartTabLayout_stl_indicatorColor, V0);
        int resourceId = obtainStyledAttributes.getResourceId(R.styleable.stl_SmartTabLayout_stl_indicatorColors, -1);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R.styleable.stl_SmartTabLayout_stl_indicatorThickness, (int) (8.0f * f));
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(R.styleable.stl_SmartTabLayout_stl_indicatorWidth, -1);
        float dimension = obtainStyledAttributes.getDimension(R.styleable.stl_SmartTabLayout_stl_indicatorCornerRadius, f2);
        int color2 = obtainStyledAttributes.getColor(R.styleable.stl_SmartTabLayout_stl_overlineColor, a2);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.stl_SmartTabLayout_stl_overlineThickness, i3);
        int color3 = obtainStyledAttributes.getColor(R.styleable.stl_SmartTabLayout_stl_underlineColor, a3);
        int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.stl_SmartTabLayout_stl_underlineThickness, (int) (2.0f * f));
        int color4 = obtainStyledAttributes.getColor(R.styleable.stl_SmartTabLayout_stl_dividerColor, a4);
        int resourceId2 = obtainStyledAttributes.getResourceId(R.styleable.stl_SmartTabLayout_stl_dividerColors, -1);
        int dimensionPixelSize4 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.stl_SmartTabLayout_stl_dividerThickness, (int) (f * 1.0f));
        boolean z4 = obtainStyledAttributes.getBoolean(R.styleable.stl_SmartTabLayout_stl_drawDecorationAfterTab, false);
        obtainStyledAttributes.recycle();
        if (resourceId == -1) {
            i = 1;
            iArr = new int[]{color};
        } else {
            i = 1;
            iArr = getResources().getIntArray(resourceId);
        }
        if (resourceId2 == -1) {
            iArr2 = new int[i];
            iArr2[0] = color4;
        } else {
            iArr2 = getResources().getIntArray(resourceId2);
        }
        this.F0 = new b();
        this.F0.b(iArr);
        this.F0.a(iArr2);
        this.o0 = dimensionPixelSize2;
        this.p0 = color2;
        this.q0 = dimensionPixelSize3;
        this.r0 = color3;
        this.s0 = new Paint(1);
        this.v0 = z;
        this.u0 = z2;
        this.w0 = z3;
        this.x0 = dimensionPixelSize;
        this.y0 = layoutDimension;
        this.B0 = new Paint(1);
        this.A0 = dimension;
        this.z0 = i5;
        this.E0 = 0.5f;
        this.D0 = new Paint(1);
        this.D0.setStrokeWidth(dimensionPixelSize4);
        this.C0 = dimensionPixelSize4;
        this.G0 = z4;
        this.K0 = com.ogaclejapan.smarttablayout.b.a(i4);
    }

    private static int a(int i, byte b2) {
        return Color.argb((int) b2, Color.red(i), Color.green(i), Color.blue(i));
    }

    private void b(Canvas canvas, int i, int i2) {
        if (this.C0 > 0) {
            int min = (int) (Math.min(Math.max(0.0f, this.E0), 1.0f) * i);
            XSmartTabLayout.g tabColorizer = getTabColorizer();
            int i3 = (i - min) / 2;
            int i4 = min + i3;
            boolean l = d.l(this);
            for (int i5 = 0; i5 < i2 - 1; i5++) {
                View childAt = getChildAt(i5);
                int a2 = d.a(childAt);
                int b2 = d.b(childAt);
                int i6 = l ? a2 - b2 : a2 + b2;
                this.D0.setColor(tabColorizer.b(i5));
                float f = i6;
                canvas.drawLine(f, i3, f, i4, this.D0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.G0) {
            a(canvas);
        }
    }

    XSmartTabLayout.g getTabColorizer() {
        XSmartTabLayout.g gVar = this.L0;
        return gVar != null ? gVar : (XSmartTabLayout.g) this.F0;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        if (!this.G0) {
            a(canvas);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCustomTabColorizer(XSmartTabLayout.g gVar) {
        this.L0 = gVar;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDividerColors(int... iArr) {
        this.L0 = null;
        this.F0.a(iArr);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIndicationInterpolator(com.ogaclejapan.smarttablayout.b bVar) {
        this.K0 = bVar;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSelectedIndicatorColors(int... iArr) {
        this.L0 = null;
        this.F0.b(iArr);
        invalidate();
    }

    private static int a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.rgb((int) ((Color.red(i) * f) + (Color.red(i2) * f2)), (int) ((Color.green(i) * f) + (Color.green(i2) * f2)), (int) ((Color.blue(i) * f) + (Color.blue(i2) * f2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, float f) {
        this.I0 = i;
        this.J0 = f;
        if (f == 0.0f) {
            int i2 = this.H0;
            int i3 = this.I0;
            if (i2 != i3) {
                this.H0 = i3;
            }
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return this.v0;
    }

    private void a(Canvas canvas) {
        int height = getHeight();
        int width = getWidth();
        int childCount = getChildCount();
        XSmartTabLayout.g tabColorizer = getTabColorizer();
        boolean l = d.l(this);
        if (this.w0) {
            a(canvas, 0, width);
            a(canvas, 0, width, height);
        }
        if (childCount > 0) {
            View childAt = getChildAt(this.I0);
            int b2 = d.b(childAt, this.u0);
            int a2 = d.a(childAt, this.u0);
            if (!l) {
                b2 = a2;
                a2 = b2;
            }
            int a3 = tabColorizer.a(this.I0);
            float f = this.x0;
            if (this.J0 > 0.0f && this.I0 < getChildCount() - 1) {
                int a4 = tabColorizer.a(this.I0 + 1);
                if (a3 != a4) {
                    a3 = a(a4, a3, this.J0);
                }
                float a5 = this.K0.a(this.J0);
                float b3 = this.K0.b(this.J0);
                float c2 = this.K0.c(this.J0);
                View childAt2 = getChildAt(this.I0 + 1);
                int b4 = d.b(childAt2, this.u0);
                int a6 = d.a(childAt2, this.u0);
                if (l) {
                    a2 = (int) ((a6 * b3) + ((1.0f - b3) * a2));
                    b2 = (int) ((b4 * a5) + ((1.0f - a5) * b2));
                } else {
                    a2 = (int) ((b4 * a5) + ((1.0f - a5) * a2));
                    b2 = (int) ((a6 * b3) + ((1.0f - b3) * b2));
                }
                f *= c2;
            }
            a(canvas, a2, b2, height, f, a3);
        }
        if (!this.w0) {
            a(canvas, 0, width);
            a(canvas, 0, getWidth(), height);
        }
        b(canvas, height, childCount);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(android.graphics.Canvas r5, int r6, int r7, int r8, float r9, int r10) {
        /*
            r4 = this;
            int r0 = r4.x0
            if (r0 <= 0) goto L_0x005d
            int r1 = r4.y0
            if (r1 != 0) goto L_0x0009
            goto L_0x005d
        L_0x0009:
            int r1 = r4.z0
            r2 = 1
            r3 = 1073741824(0x40000000, float:2.0)
            if (r1 == r2) goto L_0x001e
            r2 = 2
            if (r1 == r2) goto L_0x001c
            float r8 = (float) r8
            float r0 = (float) r0
            float r0 = r0 / r3
            float r8 = r8 - r0
        L_0x0017:
            float r9 = r9 / r3
            float r0 = r8 - r9
            float r8 = r8 + r9
            goto L_0x0021
        L_0x001c:
            float r8 = (float) r8
            goto L_0x001f
        L_0x001e:
            float r8 = (float) r0
        L_0x001f:
            float r8 = r8 / r3
            goto L_0x0017
        L_0x0021:
            android.graphics.Paint r9 = r4.B0
            r9.setColor(r10)
            int r9 = r4.y0
            r10 = -1
            if (r9 != r10) goto L_0x0033
            android.graphics.RectF r9 = r4.t0
            float r6 = (float) r6
            float r7 = (float) r7
            r9.set(r6, r0, r7, r8)
            goto L_0x0047
        L_0x0033:
            int r9 = r6 - r7
            int r9 = java.lang.Math.abs(r9)
            int r10 = r4.y0
            int r9 = r9 - r10
            float r9 = (float) r9
            float r9 = r9 / r3
            android.graphics.RectF r10 = r4.t0
            float r6 = (float) r6
            float r6 = r6 + r9
            float r7 = (float) r7
            float r7 = r7 - r9
            r10.set(r6, r0, r7, r8)
        L_0x0047:
            float r6 = r4.A0
            r7 = 0
            int r7 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r7 <= 0) goto L_0x0056
            android.graphics.RectF r7 = r4.t0
            android.graphics.Paint r8 = r4.B0
            r5.drawRoundRect(r7, r6, r6, r8)
            goto L_0x005d
        L_0x0056:
            android.graphics.RectF r6 = r4.t0
            android.graphics.Paint r7 = r4.B0
            r5.drawRect(r6, r7)
        L_0x005d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ogaclejapan.smarttablayout.XSmartTabStrip.a(android.graphics.Canvas, int, int, int, float, int):void");
    }

    private void a(Canvas canvas, int i, int i2) {
        if (this.o0 > 0) {
            this.s0.setColor(this.p0);
            canvas.drawRect(i, 0.0f, i2, this.o0, this.s0);
        }
    }

    private void a(Canvas canvas, int i, int i2, int i3) {
        if (this.q0 > 0) {
            this.s0.setColor(this.r0);
            canvas.drawRect(i, i3 - this.q0, i2, i3, this.s0);
        }
    }
}
