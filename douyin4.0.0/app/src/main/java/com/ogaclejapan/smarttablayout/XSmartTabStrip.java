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

    /* renamed from: a */
    private static final int f33206a = 0;

    /* renamed from: b */
    private static final int f33207b = 1;

    /* renamed from: c */
    private static final int f33208c = 2;

    /* renamed from: d */
    private static final int f33209d = -1;

    /* renamed from: e */
    private static final int f33210e = 0;

    /* renamed from: f */
    private static final byte f33211f = 38;

    /* renamed from: g */
    private static final int f33212g = 2;

    /* renamed from: h */
    private static final byte f33213h = 38;

    /* renamed from: i */
    private static final int f33214i = 8;

    /* renamed from: j */
    private static final int f33215j = -13388315;

    /* renamed from: k */
    private static final float f33216k = 0.0f;

    /* renamed from: l */
    private static final int f33217l = 1;

    /* renamed from: m */
    private static final byte f33218m = 32;

    /* renamed from: n */
    private static final float f33219n = 0.5f;

    /* renamed from: o */
    private static final boolean f33220o = false;

    /* renamed from: p */
    private static final boolean f33221p = false;

    /* renamed from: q */
    private static final boolean f33222q = false;

    /* renamed from: r */
    private static final int f33223r = 0;

    /* renamed from: s */
    private static final boolean f33224s = false;

    /* renamed from: A */
    private final boolean f33225A;

    /* renamed from: B */
    private final boolean f33226B;

    /* renamed from: C */
    private final int f33227C;

    /* renamed from: D */
    private final int f33228D;

    /* renamed from: E */
    private final int f33229E;

    /* renamed from: F */
    private final float f33230F;

    /* renamed from: G */
    private final Paint f33231G;

    /* renamed from: H */
    private final int f33232H;

    /* renamed from: I */
    private final Paint f33233I;

    /* renamed from: J */
    private final float f33234J;

    /* renamed from: K */
    private final C6661a f33235K;

    /* renamed from: L */
    private final boolean f33236L;

    /* renamed from: M */
    private int f33237M;

    /* renamed from: N */
    private int f33238N;

    /* renamed from: O */
    private float f33239O;

    /* renamed from: P */
    private SmartTabIndicationInterpolator f33240P;

    /* renamed from: Q */
    private XSmartTabLayout.AbstractC6658f f33241Q;

    /* renamed from: t */
    private final int f33242t;

    /* renamed from: u */
    private final int f33243u;

    /* renamed from: v */
    private final int f33244v;

    /* renamed from: w */
    private final int f33245w;

    /* renamed from: x */
    private final Paint f33246x;

    /* renamed from: y */
    private final RectF f33247y = new RectF();

    /* renamed from: z */
    private final boolean f33248z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public XSmartTabStrip(Context context, AttributeSet attributeSet) {
        super(context);
        int[] iArr;
        int i;
        int i2;
        int[] iArr2;
        setWillNotDraw(false);
        float f = getResources().getDisplayMetrics().density;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16842800, typedValue, true);
        int i3 = typedValue.data;
        float f2 = 0.0f * f;
        int a = m6010a(i3, (byte) 38);
        int i4 = (int) f2;
        int a2 = m6010a(i3, (byte) 38);
        int a3 = m6010a(i3, (byte) f33218m);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6640R.styleable.stl_SmartTabLayout);
        boolean z = obtainStyledAttributes.getBoolean(C6640R.styleable.stl_SmartTabLayout_stl_indicatorAlwaysInCenter, false);
        boolean z2 = obtainStyledAttributes.getBoolean(C6640R.styleable.stl_SmartTabLayout_stl_indicatorWithoutPadding, false);
        boolean z3 = obtainStyledAttributes.getBoolean(C6640R.styleable.stl_SmartTabLayout_stl_indicatorInFront, false);
        int i5 = obtainStyledAttributes.getInt(C6640R.styleable.stl_SmartTabLayout_stl_indicatorInterpolation, 0);
        int i6 = obtainStyledAttributes.getInt(C6640R.styleable.stl_SmartTabLayout_stl_indicatorGravity, 0);
        int color = obtainStyledAttributes.getColor(C6640R.styleable.stl_SmartTabLayout_stl_indicatorColor, f33215j);
        int resourceId = obtainStyledAttributes.getResourceId(C6640R.styleable.stl_SmartTabLayout_stl_indicatorColors, -1);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C6640R.styleable.stl_SmartTabLayout_stl_indicatorThickness, (int) (8.0f * f));
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(C6640R.styleable.stl_SmartTabLayout_stl_indicatorWidth, -1);
        float dimension = obtainStyledAttributes.getDimension(C6640R.styleable.stl_SmartTabLayout_stl_indicatorCornerRadius, f2);
        int color2 = obtainStyledAttributes.getColor(C6640R.styleable.stl_SmartTabLayout_stl_overlineColor, a);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(C6640R.styleable.stl_SmartTabLayout_stl_overlineThickness, i4);
        int color3 = obtainStyledAttributes.getColor(C6640R.styleable.stl_SmartTabLayout_stl_underlineColor, a2);
        int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(C6640R.styleable.stl_SmartTabLayout_stl_underlineThickness, (int) (2.0f * f));
        int color4 = obtainStyledAttributes.getColor(C6640R.styleable.stl_SmartTabLayout_stl_dividerColor, a3);
        int resourceId2 = obtainStyledAttributes.getResourceId(C6640R.styleable.stl_SmartTabLayout_stl_dividerColors, -1);
        int dimensionPixelSize4 = obtainStyledAttributes.getDimensionPixelSize(C6640R.styleable.stl_SmartTabLayout_stl_dividerThickness, (int) (f * 1.0f));
        boolean z4 = obtainStyledAttributes.getBoolean(C6640R.styleable.stl_SmartTabLayout_stl_drawDecorationAfterTab, false);
        obtainStyledAttributes.recycle();
        if (resourceId == -1) {
            i = 1;
            iArr = new int[]{color};
            i2 = -1;
        } else {
            i = 1;
            iArr = getResources().getIntArray(resourceId);
            i2 = -1;
        }
        if (resourceId2 == i2) {
            iArr2 = new int[i];
            iArr2[0] = color4;
        } else {
            iArr2 = getResources().getIntArray(resourceId2);
        }
        this.f33235K = new C6661a();
        this.f33235K.m6002a(iArr);
        this.f33235K.m6001b(iArr2);
        this.f33242t = dimensionPixelSize2;
        this.f33243u = color2;
        this.f33244v = dimensionPixelSize3;
        this.f33245w = color3;
        this.f33246x = new Paint(1);
        this.f33225A = z;
        this.f33248z = z2;
        this.f33226B = z3;
        this.f33227C = dimensionPixelSize;
        this.f33228D = layoutDimension;
        this.f33231G = new Paint(1);
        this.f33230F = dimension;
        this.f33229E = i6;
        this.f33234J = 0.5f;
        this.f33233I = new Paint(1);
        this.f33233I.setStrokeWidth(dimensionPixelSize4);
        this.f33232H = dimensionPixelSize4;
        this.f33236L = z4;
        this.f33240P = SmartTabIndicationInterpolator.m6000a(i5);
    }

    /* renamed from: a */
    private static int m6010a(int i, byte b) {
        return Color.argb((int) b, Color.red(i), Color.green(i), Color.blue(i));
    }

    /* renamed from: a */
    private static int m6008a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.rgb((int) ((Color.red(i) * f) + (Color.red(i2) * f2)), (int) ((Color.green(i) * f) + (Color.green(i2) * f2)), (int) ((Color.blue(i) * f) + (Color.blue(i2) * f2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIndicationInterpolator(SmartTabIndicationInterpolator bVar) {
        this.f33240P = bVar;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCustomTabColorizer(XSmartTabLayout.AbstractC6658f fVar) {
        this.f33241Q = fVar;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSelectedIndicatorColors(int... iArr) {
        this.f33241Q = null;
        this.f33235K.m6002a(iArr);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDividerColors(int... iArr) {
        this.f33241Q = null;
        this.f33235K.m6001b(iArr);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6009a(int i, float f) {
        this.f33238N = i;
        this.f33239O = f;
        if (f == 0.0f) {
            int i2 = this.f33237M;
            int i3 = this.f33238N;
            if (i2 != i3) {
                this.f33237M = i3;
            }
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m6011a() {
        return this.f33225A;
    }

    XSmartTabLayout.AbstractC6658f getTabColorizer() {
        XSmartTabLayout.AbstractC6658f fVar = this.f33241Q;
        return fVar != null ? fVar : (XSmartTabLayout.AbstractC6658f) this.f33235K;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        if (!this.f33236L) {
            m6007a(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f33236L) {
            m6007a(canvas);
        }
    }

    /* renamed from: a */
    private void m6007a(Canvas canvas) {
        int height = getHeight();
        int width = getWidth();
        int childCount = getChildCount();
        XSmartTabLayout.AbstractC6658f tabColorizer = getTabColorizer();
        boolean l = C6667d.m5965l(this);
        if (this.f33226B) {
            m6003b(canvas, 0, width);
            m6005a(canvas, 0, width, height);
        }
        if (childCount > 0) {
            View childAt = getChildAt(this.f33238N);
            int a = C6667d.m5977a(childAt, this.f33248z);
            int b = C6667d.m5975b(childAt, this.f33248z);
            if (!l) {
                a = b;
                b = a;
            }
            int a2 = tabColorizer.m6014a(this.f33238N);
            float f = this.f33227C;
            if (this.f33239O <= 0.0f || this.f33238N >= getChildCount() - 1) {
                a2 = a2;
            } else {
                int a3 = tabColorizer.m6014a(this.f33238N + 1);
                if (a2 != a3) {
                    a2 = m6008a(a3, a2, this.f33239O);
                }
                float a4 = this.f33240P.mo5999a(this.f33239O);
                float b2 = this.f33240P.mo5998b(this.f33239O);
                float c = this.f33240P.mo5997c(this.f33239O);
                View childAt2 = getChildAt(this.f33238N + 1);
                int a5 = C6667d.m5977a(childAt2, this.f33248z);
                int b3 = C6667d.m5975b(childAt2, this.f33248z);
                if (l) {
                    b = (int) ((b3 * b2) + ((1.0f - b2) * b));
                    a = (int) ((a5 * a4) + ((1.0f - a4) * a));
                } else {
                    b = (int) ((a5 * a4) + ((1.0f - a4) * b));
                    a = (int) ((b3 * b2) + ((1.0f - b2) * a));
                }
                f *= c;
            }
            m6004a(canvas, b, a, height, f, a2);
        }
        if (!this.f33226B) {
            m6003b(canvas, 0, width);
            m6005a(canvas, 0, getWidth(), height);
        }
        m6006a(canvas, height, childCount);
    }

    /* renamed from: a */
    private void m6006a(Canvas canvas, int i, int i2) {
        if (this.f33232H > 0) {
            int min = (int) (Math.min(Math.max(0.0f, this.f33234J), 1.0f) * i);
            XSmartTabLayout.AbstractC6658f tabColorizer = getTabColorizer();
            int i3 = (i - min) / 2;
            int i4 = min + i3;
            boolean l = C6667d.m5965l(this);
            for (int i5 = 0; i5 < i2 - 1; i5++) {
                View childAt = getChildAt(i5);
                int e = C6667d.m5972e(childAt);
                int j = C6667d.m5967j(childAt);
                int i6 = l ? e - j : e + j;
                this.f33233I.setColor(tabColorizer.m6013b(i5));
                float f = i6;
                canvas.drawLine(f, i3, f, i4, this.f33233I);
            }
        }
    }

    /* renamed from: a */
    private void m6004a(Canvas canvas, int i, int i2, int i3, float f, int i4) {
        float f2;
        float f3;
        int i5 = this.f33227C;
        if (i5 > 0 && this.f33228D != 0) {
            switch (this.f33229E) {
                case 1:
                    float f4 = i5 / 2.0f;
                    float f5 = f / 2.0f;
                    f3 = f4 - f5;
                    f2 = f4 + f5;
                    break;
                case 2:
                    float f6 = i3 / 2.0f;
                    float f7 = f / 2.0f;
                    f3 = f6 - f7;
                    f2 = f6 + f7;
                    break;
                default:
                    float f8 = i3 - (i5 / 2.0f);
                    float f9 = f / 2.0f;
                    f3 = f8 - f9;
                    f2 = f8 + f9;
                    break;
            }
            this.f33231G.setColor(i4);
            if (this.f33228D == -1) {
                this.f33247y.set(i, f3, i2, f2);
            } else {
                float abs = (Math.abs(i - i2) - this.f33228D) / 2.0f;
                this.f33247y.set(i + abs, f3, i2 - abs, f2);
            }
            float f10 = this.f33230F;
            if (f10 > 0.0f) {
                canvas.drawRoundRect(this.f33247y, f10, f10, this.f33231G);
            } else {
                canvas.drawRect(this.f33247y, this.f33231G);
            }
        }
    }

    /* renamed from: b */
    private void m6003b(Canvas canvas, int i, int i2) {
        if (this.f33242t > 0) {
            this.f33246x.setColor(this.f33243u);
            canvas.drawRect(i, 0.0f, i2, this.f33242t, this.f33246x);
        }
    }

    /* renamed from: a */
    private void m6005a(Canvas canvas, int i, int i2, int i3) {
        if (this.f33244v > 0) {
            this.f33246x.setColor(this.f33245w);
            canvas.drawRect(i, i3 - this.f33244v, i2, i3, this.f33246x);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabStrip$a */
    /* loaded from: classes2.dex */
    public static class C6661a implements SmartTabLayout.AbstractC6650f {

        /* renamed from: a */
        private int[] f33249a;

        /* renamed from: b */
        private int[] f33250b;

        private C6661a() {
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabLayout.AbstractC6650f
        /* renamed from: a */
        public final int mo5982a(int i) {
            int[] iArr = this.f33249a;
            return iArr[i % iArr.length];
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabLayout.AbstractC6650f
        /* renamed from: b */
        public final int mo5980b(int i) {
            int[] iArr = this.f33250b;
            return iArr[i % iArr.length];
        }

        /* renamed from: a */
        void m6002a(int... iArr) {
            this.f33249a = iArr;
        }

        /* renamed from: b */
        void m6001b(int... iArr) {
            this.f33250b = iArr;
        }
    }
}
