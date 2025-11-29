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
    private static final int f29573a = 0;

    /* renamed from: b */
    private static final int f29574b = 1;

    /* renamed from: c */
    private static final int f29575c = 2;

    /* renamed from: d */
    private static final int f29576d = -1;

    /* renamed from: e */
    private static final int f29577e = 0;

    /* renamed from: f */
    private static final byte f29578f = 38;

    /* renamed from: g */
    private static final int f29579g = 2;

    /* renamed from: h */
    private static final byte f29580h = 38;

    /* renamed from: i */
    private static final int f29581i = 8;

    /* renamed from: j */
    private static final int f29582j = -13388315;

    /* renamed from: k */
    private static final float f29583k = 0.0f;

    /* renamed from: l */
    private static final int f29584l = 1;

    /* renamed from: m */
    private static final byte f29585m = 32;

    /* renamed from: n */
    private static final float f29586n = 0.5f;

    /* renamed from: o */
    private static final boolean f29587o = false;

    /* renamed from: p */
    private static final boolean f29588p = false;

    /* renamed from: q */
    private static final boolean f29589q = false;

    /* renamed from: r */
    private static final int f29590r = 0;

    /* renamed from: s */
    private static final boolean f29591s = false;

    /* renamed from: A */
    private final boolean f29592A;

    /* renamed from: B */
    private final boolean f29593B;

    /* renamed from: C */
    private final int f29594C;

    /* renamed from: D */
    private final int f29595D;

    /* renamed from: E */
    private final int f29596E;

    /* renamed from: F */
    private final float f29597F;

    /* renamed from: G */
    private final Paint f29598G;

    /* renamed from: H */
    private final int f29599H;

    /* renamed from: I */
    private final Paint f29600I;

    /* renamed from: J */
    private final float f29601J;

    /* renamed from: K */
    private final C5591a f29602K;

    /* renamed from: L */
    private final boolean f29603L;

    /* renamed from: M */
    private int f29604M;

    /* renamed from: N */
    private int f29605N;

    /* renamed from: O */
    private float f29606O;

    /* renamed from: P */
    private SmartTabIndicationInterpolator f29607P;

    /* renamed from: Q */
    private XSmartTabLayout.AbstractC5588f f29608Q;

    /* renamed from: t */
    private final int f29609t;

    /* renamed from: u */
    private final int f29610u;

    /* renamed from: v */
    private final int f29611v;

    /* renamed from: w */
    private final int f29612w;

    /* renamed from: x */
    private final Paint f29613x;

    /* renamed from: y */
    private final RectF f29614y = new RectF();

    /* renamed from: z */
    private final boolean f29615z;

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
        int a = m6089a(i3, (byte) 38);
        int i4 = (int) f2;
        int a2 = m6089a(i3, (byte) 38);
        int a3 = m6089a(i3, (byte) f29585m);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5572R.styleable.stl_SmartTabLayout);
        boolean z = obtainStyledAttributes.getBoolean(C5572R.styleable.stl_SmartTabLayout_stl_indicatorAlwaysInCenter, false);
        boolean z2 = obtainStyledAttributes.getBoolean(C5572R.styleable.stl_SmartTabLayout_stl_indicatorWithoutPadding, false);
        boolean z3 = obtainStyledAttributes.getBoolean(C5572R.styleable.stl_SmartTabLayout_stl_indicatorInFront, false);
        int i5 = obtainStyledAttributes.getInt(C5572R.styleable.stl_SmartTabLayout_stl_indicatorInterpolation, 0);
        int i6 = obtainStyledAttributes.getInt(C5572R.styleable.stl_SmartTabLayout_stl_indicatorGravity, 0);
        int color = obtainStyledAttributes.getColor(C5572R.styleable.stl_SmartTabLayout_stl_indicatorColor, f29582j);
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
        this.f29602K = new C5591a();
        this.f29602K.m6081a(iArr);
        this.f29602K.m6080b(iArr2);
        this.f29609t = dimensionPixelSize2;
        this.f29610u = color2;
        this.f29611v = dimensionPixelSize3;
        this.f29612w = color3;
        this.f29613x = new Paint(1);
        this.f29592A = z;
        this.f29615z = z2;
        this.f29593B = z3;
        this.f29594C = dimensionPixelSize;
        this.f29595D = layoutDimension;
        this.f29598G = new Paint(1);
        this.f29597F = dimension;
        this.f29596E = i6;
        this.f29601J = 0.5f;
        this.f29600I = new Paint(1);
        this.f29600I.setStrokeWidth(dimensionPixelSize4);
        this.f29599H = dimensionPixelSize4;
        this.f29603L = z4;
        this.f29607P = SmartTabIndicationInterpolator.m6079a(i5);
    }

    /* renamed from: a */
    private static int m6089a(int i, byte b) {
        return Color.argb((int) b, Color.red(i), Color.green(i), Color.blue(i));
    }

    /* renamed from: a */
    private static int m6087a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.rgb((int) ((Color.red(i) * f) + (Color.red(i2) * f2)), (int) ((Color.green(i) * f) + (Color.green(i2) * f2)), (int) ((Color.blue(i) * f) + (Color.blue(i2) * f2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIndicationInterpolator(SmartTabIndicationInterpolator bVar) {
        this.f29607P = bVar;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCustomTabColorizer(XSmartTabLayout.AbstractC5588f fVar) {
        this.f29608Q = fVar;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSelectedIndicatorColors(int... iArr) {
        this.f29608Q = null;
        this.f29602K.m6081a(iArr);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDividerColors(int... iArr) {
        this.f29608Q = null;
        this.f29602K.m6080b(iArr);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6088a(int i, float f) {
        this.f29605N = i;
        this.f29606O = f;
        if (f == 0.0f) {
            int i2 = this.f29604M;
            int i3 = this.f29605N;
            if (i2 != i3) {
                this.f29604M = i3;
            }
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m6090a() {
        return this.f29592A;
    }

    XSmartTabLayout.AbstractC5588f getTabColorizer() {
        XSmartTabLayout.AbstractC5588f fVar = this.f29608Q;
        return fVar != null ? fVar : (XSmartTabLayout.AbstractC5588f) this.f29602K;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        if (!this.f29603L) {
            m6086a(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f29603L) {
            m6086a(canvas);
        }
    }

    /* renamed from: a */
    private void m6086a(Canvas canvas) {
        int height = getHeight();
        int width = getWidth();
        int childCount = getChildCount();
        XSmartTabLayout.AbstractC5588f tabColorizer = getTabColorizer();
        boolean l = C5597d.m6044l(this);
        if (this.f29593B) {
            m6082b(canvas, 0, width);
            m6084a(canvas, 0, width, height);
        }
        if (childCount > 0) {
            View childAt = getChildAt(this.f29605N);
            int a = C5597d.m6056a(childAt, this.f29615z);
            int b = C5597d.m6054b(childAt, this.f29615z);
            if (!l) {
                a = b;
                b = a;
            }
            int a2 = tabColorizer.m6093a(this.f29605N);
            float f = this.f29594C;
            if (this.f29606O <= 0.0f || this.f29605N >= getChildCount() - 1) {
                a2 = a2;
            } else {
                int a3 = tabColorizer.m6093a(this.f29605N + 1);
                if (a2 != a3) {
                    a2 = m6087a(a3, a2, this.f29606O);
                }
                float a4 = this.f29607P.mo6078a(this.f29606O);
                float b2 = this.f29607P.mo6077b(this.f29606O);
                float c = this.f29607P.mo6076c(this.f29606O);
                View childAt2 = getChildAt(this.f29605N + 1);
                int a5 = C5597d.m6056a(childAt2, this.f29615z);
                int b3 = C5597d.m6054b(childAt2, this.f29615z);
                if (l) {
                    b = (int) ((b3 * b2) + ((1.0f - b2) * b));
                    a = (int) ((a5 * a4) + ((1.0f - a4) * a));
                } else {
                    b = (int) ((a5 * a4) + ((1.0f - a4) * b));
                    a = (int) ((b3 * b2) + ((1.0f - b2) * a));
                }
                f *= c;
            }
            m6083a(canvas, b, a, height, f, a2);
        }
        if (!this.f29593B) {
            m6082b(canvas, 0, width);
            m6084a(canvas, 0, getWidth(), height);
        }
        m6085a(canvas, height, childCount);
    }

    /* renamed from: a */
    private void m6085a(Canvas canvas, int i, int i2) {
        if (this.f29599H > 0) {
            int min = (int) (Math.min(Math.max(0.0f, this.f29601J), 1.0f) * i);
            XSmartTabLayout.AbstractC5588f tabColorizer = getTabColorizer();
            int i3 = (i - min) / 2;
            int i4 = min + i3;
            boolean l = C5597d.m6044l(this);
            for (int i5 = 0; i5 < i2 - 1; i5++) {
                View childAt = getChildAt(i5);
                int e = C5597d.m6051e(childAt);
                int j = C5597d.m6046j(childAt);
                int i6 = l ? e - j : e + j;
                this.f29600I.setColor(tabColorizer.m6092b(i5));
                float f = i6;
                canvas.drawLine(f, i3, f, i4, this.f29600I);
            }
        }
    }

    /* renamed from: a */
    private void m6083a(Canvas canvas, int i, int i2, int i3, float f, int i4) {
        float f2;
        float f3;
        int i5 = this.f29594C;
        if (i5 > 0 && this.f29595D != 0) {
            switch (this.f29596E) {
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
            this.f29598G.setColor(i4);
            if (this.f29595D == -1) {
                this.f29614y.set(i, f3, i2, f2);
            } else {
                float abs = (Math.abs(i - i2) - this.f29595D) / 2.0f;
                this.f29614y.set(i + abs, f3, i2 - abs, f2);
            }
            float f10 = this.f29597F;
            if (f10 > 0.0f) {
                canvas.drawRoundRect(this.f29614y, f10, f10, this.f29598G);
            } else {
                canvas.drawRect(this.f29614y, this.f29598G);
            }
        }
    }

    /* renamed from: b */
    private void m6082b(Canvas canvas, int i, int i2) {
        if (this.f29609t > 0) {
            this.f29613x.setColor(this.f29610u);
            canvas.drawRect(i, 0.0f, i2, this.f29609t, this.f29613x);
        }
    }

    /* renamed from: a */
    private void m6084a(Canvas canvas, int i, int i2, int i3) {
        if (this.f29611v > 0) {
            this.f29613x.setColor(this.f29612w);
            canvas.drawRect(i, i3 - this.f29611v, i2, i3, this.f29613x);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabStrip$a */
    /* loaded from: classes2.dex */
    public static class C5591a implements SmartTabLayout.AbstractC5580f {

        /* renamed from: a */
        private int[] f29616a;

        /* renamed from: b */
        private int[] f29617b;

        private C5591a() {
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabLayout.AbstractC5580f
        /* renamed from: a */
        public final int mo6061a(int i) {
            int[] iArr = this.f29616a;
            return iArr[i % iArr.length];
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabLayout.AbstractC5580f
        /* renamed from: b */
        public final int mo6059b(int i) {
            int[] iArr = this.f29617b;
            return iArr[i % iArr.length];
        }

        /* renamed from: a */
        void m6081a(int... iArr) {
            this.f29616a = iArr;
        }

        /* renamed from: b */
        void m6080b(int... iArr) {
            this.f29617b = iArr;
        }
    }
}
