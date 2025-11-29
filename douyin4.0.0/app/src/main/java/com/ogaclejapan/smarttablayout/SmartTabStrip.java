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

/* renamed from: com.ogaclejapan.smarttablayout.c */
/* loaded from: classes2.dex */
class SmartTabStrip extends LinearLayout {

    /* renamed from: a */
    private static final int f33264a = 0;

    /* renamed from: b */
    private static final int f33265b = 1;

    /* renamed from: c */
    private static final int f33266c = 2;

    /* renamed from: d */
    private static final int f33267d = -1;

    /* renamed from: e */
    private static final int f33268e = 0;

    /* renamed from: f */
    private static final byte f33269f = 38;

    /* renamed from: g */
    private static final int f33270g = 2;

    /* renamed from: h */
    private static final byte f33271h = 38;

    /* renamed from: i */
    private static final int f33272i = 8;

    /* renamed from: j */
    private static final int f33273j = -13388315;

    /* renamed from: k */
    private static final float f33274k = 0.0f;

    /* renamed from: l */
    private static final int f33275l = 1;

    /* renamed from: m */
    private static final byte f33276m = 32;

    /* renamed from: n */
    private static final float f33277n = 0.5f;

    /* renamed from: o */
    private static final boolean f33278o = false;

    /* renamed from: p */
    private static final boolean f33279p = false;

    /* renamed from: q */
    private static final boolean f33280q = false;

    /* renamed from: r */
    private static final int f33281r = 0;

    /* renamed from: s */
    private static final boolean f33282s = false;

    /* renamed from: A */
    private final boolean f33283A;

    /* renamed from: B */
    private final boolean f33284B;

    /* renamed from: C */
    private final int f33285C;

    /* renamed from: D */
    private final int f33286D;

    /* renamed from: E */
    private final int f33287E;

    /* renamed from: F */
    private final float f33288F;

    /* renamed from: G */
    private final Paint f33289G;

    /* renamed from: H */
    private final int f33290H;

    /* renamed from: I */
    private final Paint f33291I;

    /* renamed from: J */
    private final float f33292J;

    /* renamed from: K */
    private final C6666a f33293K;

    /* renamed from: L */
    private final boolean f33294L;

    /* renamed from: M */
    private int f33295M;

    /* renamed from: N */
    private int f33296N;

    /* renamed from: O */
    private float f33297O;

    /* renamed from: P */
    private SmartTabIndicationInterpolator f33298P;

    /* renamed from: Q */
    private SmartTabLayout.AbstractC6650f f33299Q;

    /* renamed from: t */
    private final int f33300t;

    /* renamed from: u */
    private final int f33301u;

    /* renamed from: v */
    private final int f33302v;

    /* renamed from: w */
    private final int f33303w;

    /* renamed from: x */
    private final Paint f33304x;

    /* renamed from: y */
    private final RectF f33305y = new RectF();

    /* renamed from: z */
    private final boolean f33306z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SmartTabStrip(Context context, AttributeSet attributeSet) {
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
        int a = m5995a(i3, (byte) 38);
        int i4 = (int) f2;
        int a2 = m5995a(i3, (byte) 38);
        int a3 = m5995a(i3, (byte) f33276m);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6640R.styleable.stl_SmartTabLayout);
        boolean z = obtainStyledAttributes.getBoolean(C6640R.styleable.stl_SmartTabLayout_stl_indicatorAlwaysInCenter, false);
        boolean z2 = obtainStyledAttributes.getBoolean(C6640R.styleable.stl_SmartTabLayout_stl_indicatorWithoutPadding, false);
        boolean z3 = obtainStyledAttributes.getBoolean(C6640R.styleable.stl_SmartTabLayout_stl_indicatorInFront, false);
        int i5 = obtainStyledAttributes.getInt(C6640R.styleable.stl_SmartTabLayout_stl_indicatorInterpolation, 0);
        int i6 = obtainStyledAttributes.getInt(C6640R.styleable.stl_SmartTabLayout_stl_indicatorGravity, 0);
        int color = obtainStyledAttributes.getColor(C6640R.styleable.stl_SmartTabLayout_stl_indicatorColor, f33273j);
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
        this.f33293K = new C6666a();
        this.f33293K.m5981a(iArr);
        this.f33293K.m5979b(iArr2);
        this.f33300t = dimensionPixelSize2;
        this.f33301u = color2;
        this.f33302v = dimensionPixelSize3;
        this.f33303w = color3;
        this.f33304x = new Paint(1);
        this.f33283A = z;
        this.f33306z = z2;
        this.f33284B = z3;
        this.f33285C = dimensionPixelSize;
        this.f33286D = layoutDimension;
        this.f33289G = new Paint(1);
        this.f33288F = dimension;
        this.f33287E = i6;
        this.f33292J = 0.5f;
        this.f33291I = new Paint(1);
        this.f33291I.setStrokeWidth(dimensionPixelSize4);
        this.f33290H = dimensionPixelSize4;
        this.f33294L = z4;
        this.f33298P = SmartTabIndicationInterpolator.m6000a(i5);
    }

    /* renamed from: a */
    private static int m5995a(int i, byte b) {
        return Color.argb((int) b, Color.red(i), Color.green(i), Color.blue(i));
    }

    /* renamed from: a */
    private static int m5993a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.rgb((int) ((Color.red(i) * f) + (Color.red(i2) * f2)), (int) ((Color.green(i) * f) + (Color.green(i2) * f2)), (int) ((Color.blue(i) * f) + (Color.blue(i2) * f2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m5987a(SmartTabIndicationInterpolator bVar) {
        this.f33298P = bVar;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m5988a(SmartTabLayout.AbstractC6650f fVar) {
        this.f33299Q = fVar;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m5986a(int... iArr) {
        this.f33299Q = null;
        this.f33293K.m5981a(iArr);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m5983b(int... iArr) {
        this.f33299Q = null;
        this.f33293K.m5979b(iArr);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m5994a(int i, float f) {
        this.f33296N = i;
        this.f33297O = f;
        if (f == 0.0f) {
            int i2 = this.f33295M;
            int i3 = this.f33296N;
            if (i2 != i3) {
                this.f33295M = i3;
            }
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m5996a() {
        return this.f33283A;
    }

    /* renamed from: b */
    SmartTabLayout.AbstractC6650f m5985b() {
        SmartTabLayout.AbstractC6650f fVar = this.f33299Q;
        return fVar != null ? fVar : this.f33293K;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        if (!this.f33294L) {
            m5992a(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f33294L) {
            m5992a(canvas);
        }
    }

    /* renamed from: a */
    private void m5992a(Canvas canvas) {
        int height = getHeight();
        int width = getWidth();
        int childCount = getChildCount();
        SmartTabLayout.AbstractC6650f b = m5985b();
        boolean l = C6667d.m5965l(this);
        if (this.f33284B) {
            m5984b(canvas, 0, width);
            m5990a(canvas, 0, width, height);
        }
        if (childCount > 0) {
            View childAt = getChildAt(this.f33296N);
            int a = C6667d.m5977a(childAt, this.f33306z);
            int b2 = C6667d.m5975b(childAt, this.f33306z);
            if (!l) {
                a = b2;
                b2 = a;
            }
            int a2 = b.mo5982a(this.f33296N);
            float f = this.f33285C;
            if (this.f33297O <= 0.0f || this.f33296N >= getChildCount() - 1) {
                a2 = a2;
            } else {
                int a3 = b.mo5982a(this.f33296N + 1);
                if (a2 != a3) {
                    a2 = m5993a(a3, a2, this.f33297O);
                }
                float a4 = this.f33298P.mo5999a(this.f33297O);
                float b3 = this.f33298P.mo5998b(this.f33297O);
                float c = this.f33298P.mo5997c(this.f33297O);
                View childAt2 = getChildAt(this.f33296N + 1);
                int a5 = C6667d.m5977a(childAt2, this.f33306z);
                int b4 = C6667d.m5975b(childAt2, this.f33306z);
                if (l) {
                    b2 = (int) ((b4 * b3) + ((1.0f - b3) * b2));
                    a = (int) ((a5 * a4) + ((1.0f - a4) * a));
                } else {
                    b2 = (int) ((a5 * a4) + ((1.0f - a4) * b2));
                    a = (int) ((b4 * b3) + ((1.0f - b3) * a));
                }
                f *= c;
            }
            m5989a(canvas, b2, a, height, f, a2);
        }
        if (!this.f33284B) {
            m5984b(canvas, 0, width);
            m5990a(canvas, 0, getWidth(), height);
        }
        m5991a(canvas, height, childCount);
    }

    /* renamed from: a */
    private void m5991a(Canvas canvas, int i, int i2) {
        if (this.f33290H > 0) {
            int min = (int) (Math.min(Math.max(0.0f, this.f33292J), 1.0f) * i);
            SmartTabLayout.AbstractC6650f b = m5985b();
            int i3 = (i - min) / 2;
            int i4 = min + i3;
            boolean l = C6667d.m5965l(this);
            for (int i5 = 0; i5 < i2 - 1; i5++) {
                View childAt = getChildAt(i5);
                int e = C6667d.m5972e(childAt);
                int j = C6667d.m5967j(childAt);
                int i6 = l ? e - j : e + j;
                this.f33291I.setColor(b.mo5980b(i5));
                float f = i6;
                canvas.drawLine(f, i3, f, i4, this.f33291I);
            }
        }
    }

    /* renamed from: a */
    private void m5989a(Canvas canvas, int i, int i2, int i3, float f, int i4) {
        float f2;
        float f3;
        int i5 = this.f33285C;
        if (i5 > 0 && this.f33286D != 0) {
            switch (this.f33287E) {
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
            this.f33289G.setColor(i4);
            if (this.f33286D == -1) {
                this.f33305y.set(i, f3, i2, f2);
            } else {
                float abs = (Math.abs(i - i2) - this.f33286D) / 2.0f;
                this.f33305y.set(i + abs, f3, i2 - abs, f2);
            }
            float f10 = this.f33288F;
            if (f10 > 0.0f) {
                canvas.drawRoundRect(this.f33305y, f10, f10, this.f33289G);
            } else {
                canvas.drawRect(this.f33305y, this.f33289G);
            }
        }
    }

    /* renamed from: b */
    private void m5984b(Canvas canvas, int i, int i2) {
        if (this.f33300t > 0) {
            this.f33304x.setColor(this.f33301u);
            canvas.drawRect(i, 0.0f, i2, this.f33300t, this.f33304x);
        }
    }

    /* renamed from: a */
    private void m5990a(Canvas canvas, int i, int i2, int i3) {
        if (this.f33302v > 0) {
            this.f33304x.setColor(this.f33303w);
            canvas.drawRect(i, i3 - this.f33302v, i2, i3, this.f33304x);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SmartTabStrip.java */
    /* renamed from: com.ogaclejapan.smarttablayout.c$a */
    /* loaded from: classes2.dex */
    public static class C6666a implements SmartTabLayout.AbstractC6650f {

        /* renamed from: a */
        private int[] f33307a;

        /* renamed from: b */
        private int[] f33308b;

        private C6666a() {
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabLayout.AbstractC6650f
        /* renamed from: a */
        public final int mo5982a(int i) {
            int[] iArr = this.f33307a;
            return iArr[i % iArr.length];
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabLayout.AbstractC6650f
        /* renamed from: b */
        public final int mo5980b(int i) {
            int[] iArr = this.f33308b;
            return iArr[i % iArr.length];
        }

        /* renamed from: a */
        void m5981a(int... iArr) {
            this.f33307a = iArr;
        }

        /* renamed from: b */
        void m5979b(int... iArr) {
            this.f33308b = iArr;
        }
    }
}
