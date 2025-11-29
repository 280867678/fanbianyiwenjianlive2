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
    private static final int f29631a = 0;

    /* renamed from: b */
    private static final int f29632b = 1;

    /* renamed from: c */
    private static final int f29633c = 2;

    /* renamed from: d */
    private static final int f29634d = -1;

    /* renamed from: e */
    private static final int f29635e = 0;

    /* renamed from: f */
    private static final byte f29636f = 38;

    /* renamed from: g */
    private static final int f29637g = 2;

    /* renamed from: h */
    private static final byte f29638h = 38;

    /* renamed from: i */
    private static final int f29639i = 8;

    /* renamed from: j */
    private static final int f29640j = -13388315;

    /* renamed from: k */
    private static final float f29641k = 0.0f;

    /* renamed from: l */
    private static final int f29642l = 1;

    /* renamed from: m */
    private static final byte f29643m = 32;

    /* renamed from: n */
    private static final float f29644n = 0.5f;

    /* renamed from: o */
    private static final boolean f29645o = false;

    /* renamed from: p */
    private static final boolean f29646p = false;

    /* renamed from: q */
    private static final boolean f29647q = false;

    /* renamed from: r */
    private static final int f29648r = 0;

    /* renamed from: s */
    private static final boolean f29649s = false;

    /* renamed from: A */
    private final boolean f29650A;

    /* renamed from: B */
    private final boolean f29651B;

    /* renamed from: C */
    private final int f29652C;

    /* renamed from: D */
    private final int f29653D;

    /* renamed from: E */
    private final int f29654E;

    /* renamed from: F */
    private final float f29655F;

    /* renamed from: G */
    private final Paint f29656G;

    /* renamed from: H */
    private final int f29657H;

    /* renamed from: I */
    private final Paint f29658I;

    /* renamed from: J */
    private final float f29659J;

    /* renamed from: K */
    private final C5596a f29660K;

    /* renamed from: L */
    private final boolean f29661L;

    /* renamed from: M */
    private int f29662M;

    /* renamed from: N */
    private int f29663N;

    /* renamed from: O */
    private float f29664O;

    /* renamed from: P */
    private SmartTabIndicationInterpolator f29665P;

    /* renamed from: Q */
    private SmartTabLayout.AbstractC5580f f29666Q;

    /* renamed from: t */
    private final int f29667t;

    /* renamed from: u */
    private final int f29668u;

    /* renamed from: v */
    private final int f29669v;

    /* renamed from: w */
    private final int f29670w;

    /* renamed from: x */
    private final Paint f29671x;

    /* renamed from: y */
    private final RectF f29672y = new RectF();

    /* renamed from: z */
    private final boolean f29673z;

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
        int a = m6074a(i3, (byte) 38);
        int i4 = (int) f2;
        int a2 = m6074a(i3, (byte) 38);
        int a3 = m6074a(i3, (byte) f29643m);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5572R.styleable.stl_SmartTabLayout);
        boolean z = obtainStyledAttributes.getBoolean(C5572R.styleable.stl_SmartTabLayout_stl_indicatorAlwaysInCenter, false);
        boolean z2 = obtainStyledAttributes.getBoolean(C5572R.styleable.stl_SmartTabLayout_stl_indicatorWithoutPadding, false);
        boolean z3 = obtainStyledAttributes.getBoolean(C5572R.styleable.stl_SmartTabLayout_stl_indicatorInFront, false);
        int i5 = obtainStyledAttributes.getInt(C5572R.styleable.stl_SmartTabLayout_stl_indicatorInterpolation, 0);
        int i6 = obtainStyledAttributes.getInt(C5572R.styleable.stl_SmartTabLayout_stl_indicatorGravity, 0);
        int color = obtainStyledAttributes.getColor(C5572R.styleable.stl_SmartTabLayout_stl_indicatorColor, f29640j);
        int resourceId = obtainStyledAttributes.getResourceId(C5572R.styleable.stl_SmartTabLayout_stl_indicatorColors, -1);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C5572R.styleable.stl_SmartTabLayout_stl_indicatorThickness, (int) (8.0f * f));
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(C5572R.styleable.stl_SmartTabLayout_stl_indicatorWidth, -1);
        float dimension = obtainStyledAttributes.getDimension(C5572R.styleable.stl_SmartTabLayout_stl_indicatorCornerRadius, f2);
        int color2 = obtainStyledAttributes.getColor(C5572R.styleable.stl_SmartTabLayout_stl_overlineColor, a);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(C5572R.styleable.stl_SmartTabLayout_stl_overlineThickness, i4);
        int color3 = obtainStyledAttributes.getColor(C5572R.styleable.stl_SmartTabLayout_stl_underlineColor, a2);
        int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(C5572R.styleable.stl_SmartTabLayout_stl_underlineThickness, (int) (2.0f * f));
        int color4 = obtainStyledAttributes.getColor(C5572R.styleable.stl_SmartTabLayout_stl_dividerColor, a3);
        int resourceId2 = obtainStyledAttributes.getResourceId(C5572R.styleable.stl_SmartTabLayout_stl_dividerColors, -1);
        int dimensionPixelSize4 = obtainStyledAttributes.getDimensionPixelSize(C5572R.styleable.stl_SmartTabLayout_stl_dividerThickness, (int) (f * 1.0f));
        boolean z4 = obtainStyledAttributes.getBoolean(C5572R.styleable.stl_SmartTabLayout_stl_drawDecorationAfterTab, false);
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
        this.f29660K = new C5596a();
        this.f29660K.m6060a(iArr);
        this.f29660K.m6058b(iArr2);
        this.f29667t = dimensionPixelSize2;
        this.f29668u = color2;
        this.f29669v = dimensionPixelSize3;
        this.f29670w = color3;
        this.f29671x = new Paint(1);
        this.f29650A = z;
        this.f29673z = z2;
        this.f29651B = z3;
        this.f29652C = dimensionPixelSize;
        this.f29653D = layoutDimension;
        this.f29656G = new Paint(1);
        this.f29655F = dimension;
        this.f29654E = i6;
        this.f29659J = 0.5f;
        this.f29658I = new Paint(1);
        this.f29658I.setStrokeWidth(dimensionPixelSize4);
        this.f29657H = dimensionPixelSize4;
        this.f29661L = z4;
        this.f29665P = SmartTabIndicationInterpolator.m6079a(i5);
    }

    /* renamed from: a */
    private static int m6074a(int i, byte b) {
        return Color.argb((int) b, Color.red(i), Color.green(i), Color.blue(i));
    }

    /* renamed from: a */
    private static int m6072a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.rgb((int) ((Color.red(i) * f) + (Color.red(i2) * f2)), (int) ((Color.green(i) * f) + (Color.green(i2) * f2)), (int) ((Color.blue(i) * f) + (Color.blue(i2) * f2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6066a(SmartTabIndicationInterpolator bVar) {
        this.f29665P = bVar;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6067a(SmartTabLayout.AbstractC5580f fVar) {
        this.f29666Q = fVar;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6065a(int... iArr) {
        this.f29666Q = null;
        this.f29660K.m6060a(iArr);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m6062b(int... iArr) {
        this.f29666Q = null;
        this.f29660K.m6058b(iArr);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6073a(int i, float f) {
        this.f29663N = i;
        this.f29664O = f;
        if (f == 0.0f) {
            int i2 = this.f29662M;
            int i3 = this.f29663N;
            if (i2 != i3) {
                this.f29662M = i3;
            }
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m6075a() {
        return this.f29650A;
    }

    /* renamed from: b */
    SmartTabLayout.AbstractC5580f m6064b() {
        SmartTabLayout.AbstractC5580f fVar = this.f29666Q;
        return fVar != null ? fVar : this.f29660K;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        if (!this.f29661L) {
            m6071a(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f29661L) {
            m6071a(canvas);
        }
    }

    /* renamed from: a */
    private void m6071a(Canvas canvas) {
        int height = getHeight();
        int width = getWidth();
        int childCount = getChildCount();
        SmartTabLayout.AbstractC5580f b = m6064b();
        boolean l = C5597d.m6044l(this);
        if (this.f29651B) {
            m6063b(canvas, 0, width);
            m6069a(canvas, 0, width, height);
        }
        if (childCount > 0) {
            View childAt = getChildAt(this.f29663N);
            int a = C5597d.m6056a(childAt, this.f29673z);
            int b2 = C5597d.m6054b(childAt, this.f29673z);
            if (!l) {
                a = b2;
                b2 = a;
            }
            int a2 = b.mo6061a(this.f29663N);
            float f = this.f29652C;
            if (this.f29664O <= 0.0f || this.f29663N >= getChildCount() - 1) {
                a2 = a2;
            } else {
                int a3 = b.mo6061a(this.f29663N + 1);
                if (a2 != a3) {
                    a2 = m6072a(a3, a2, this.f29664O);
                }
                float a4 = this.f29665P.mo6078a(this.f29664O);
                float b3 = this.f29665P.mo6077b(this.f29664O);
                float c = this.f29665P.mo6076c(this.f29664O);
                View childAt2 = getChildAt(this.f29663N + 1);
                int a5 = C5597d.m6056a(childAt2, this.f29673z);
                int b4 = C5597d.m6054b(childAt2, this.f29673z);
                if (l) {
                    b2 = (int) ((b4 * b3) + ((1.0f - b3) * b2));
                    a = (int) ((a5 * a4) + ((1.0f - a4) * a));
                } else {
                    b2 = (int) ((a5 * a4) + ((1.0f - a4) * b2));
                    a = (int) ((b4 * b3) + ((1.0f - b3) * a));
                }
                f *= c;
            }
            m6068a(canvas, b2, a, height, f, a2);
        }
        if (!this.f29651B) {
            m6063b(canvas, 0, width);
            m6069a(canvas, 0, getWidth(), height);
        }
        m6070a(canvas, height, childCount);
    }

    /* renamed from: a */
    private void m6070a(Canvas canvas, int i, int i2) {
        if (this.f29657H > 0) {
            int min = (int) (Math.min(Math.max(0.0f, this.f29659J), 1.0f) * i);
            SmartTabLayout.AbstractC5580f b = m6064b();
            int i3 = (i - min) / 2;
            int i4 = min + i3;
            boolean l = C5597d.m6044l(this);
            for (int i5 = 0; i5 < i2 - 1; i5++) {
                View childAt = getChildAt(i5);
                int e = C5597d.m6051e(childAt);
                int j = C5597d.m6046j(childAt);
                int i6 = l ? e - j : e + j;
                this.f29658I.setColor(b.mo6059b(i5));
                float f = i6;
                canvas.drawLine(f, i3, f, i4, this.f29658I);
            }
        }
    }

    /* renamed from: a */
    private void m6068a(Canvas canvas, int i, int i2, int i3, float f, int i4) {
        float f2;
        float f3;
        int i5 = this.f29652C;
        if (i5 > 0 && this.f29653D != 0) {
            switch (this.f29654E) {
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
            this.f29656G.setColor(i4);
            if (this.f29653D == -1) {
                this.f29672y.set(i, f3, i2, f2);
            } else {
                float abs = (Math.abs(i - i2) - this.f29653D) / 2.0f;
                this.f29672y.set(i + abs, f3, i2 - abs, f2);
            }
            float f10 = this.f29655F;
            if (f10 > 0.0f) {
                canvas.drawRoundRect(this.f29672y, f10, f10, this.f29656G);
            } else {
                canvas.drawRect(this.f29672y, this.f29656G);
            }
        }
    }

    /* renamed from: b */
    private void m6063b(Canvas canvas, int i, int i2) {
        if (this.f29667t > 0) {
            this.f29671x.setColor(this.f29668u);
            canvas.drawRect(i, 0.0f, i2, this.f29667t, this.f29671x);
        }
    }

    /* renamed from: a */
    private void m6069a(Canvas canvas, int i, int i2, int i3) {
        if (this.f29669v > 0) {
            this.f29671x.setColor(this.f29670w);
            canvas.drawRect(i, i3 - this.f29669v, i2, i3, this.f29671x);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SmartTabStrip.java */
    /* renamed from: com.ogaclejapan.smarttablayout.c$a */
    /* loaded from: classes2.dex */
    public static class C5596a implements SmartTabLayout.AbstractC5580f {

        /* renamed from: a */
        private int[] f29674a;

        /* renamed from: b */
        private int[] f29675b;

        private C5596a() {
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabLayout.AbstractC5580f
        /* renamed from: a */
        public final int mo6061a(int i) {
            int[] iArr = this.f29674a;
            return iArr[i % iArr.length];
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabLayout.AbstractC5580f
        /* renamed from: b */
        public final int mo6059b(int i) {
            int[] iArr = this.f29675b;
            return iArr[i % iArr.length];
        }

        /* renamed from: a */
        void m6060a(int... iArr) {
            this.f29674a = iArr;
        }

        /* renamed from: b */
        void m6058b(int... iArr) {
            this.f29675b = iArr;
        }
    }
}
