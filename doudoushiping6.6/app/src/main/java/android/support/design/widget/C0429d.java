package android.support.design.widget;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.support.annotation.AbstractC0237k;
import android.support.p019v4.math.MathUtils;
import android.support.p019v4.text.TextDirectionHeuristicsCompat;
import android.support.p019v4.view.GravityCompat;
import android.support.p019v4.view.ViewCompat;
import android.support.p022v7.appcompat.C0865R;
import android.support.p022v7.widget.TintTypedArray;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Interpolator;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.design.widget.d */
/* loaded from: classes3.dex */
public final class C0429d {

    /* renamed from: a */
    private static final boolean f1492a;

    /* renamed from: b */
    private static final boolean f1493b = false;

    /* renamed from: c */
    private static final Paint f1494c;

    /* renamed from: A */
    private boolean f1495A;

    /* renamed from: B */
    private boolean f1496B;

    /* renamed from: C */
    private Bitmap f1497C;

    /* renamed from: D */
    private Paint f1498D;

    /* renamed from: E */
    private float f1499E;

    /* renamed from: F */
    private float f1500F;

    /* renamed from: G */
    private float f1501G;

    /* renamed from: H */
    private float f1502H;

    /* renamed from: I */
    private int[] f1503I;

    /* renamed from: J */
    private boolean f1504J;

    /* renamed from: L */
    private Interpolator f1506L;

    /* renamed from: M */
    private Interpolator f1507M;

    /* renamed from: N */
    private float f1508N;

    /* renamed from: O */
    private float f1509O;

    /* renamed from: P */
    private float f1510P;

    /* renamed from: Q */
    private int f1511Q;

    /* renamed from: R */
    private float f1512R;

    /* renamed from: S */
    private float f1513S;

    /* renamed from: T */
    private float f1514T;

    /* renamed from: U */
    private int f1515U;

    /* renamed from: d */
    private final View f1516d;

    /* renamed from: e */
    private boolean f1517e;

    /* renamed from: f */
    private float f1518f;

    /* renamed from: n */
    private ColorStateList f1526n;

    /* renamed from: o */
    private ColorStateList f1527o;

    /* renamed from: p */
    private float f1528p;

    /* renamed from: q */
    private float f1529q;

    /* renamed from: r */
    private float f1530r;

    /* renamed from: s */
    private float f1531s;

    /* renamed from: t */
    private float f1532t;

    /* renamed from: u */
    private float f1533u;

    /* renamed from: v */
    private Typeface f1534v;

    /* renamed from: w */
    private Typeface f1535w;

    /* renamed from: x */
    private Typeface f1536x;

    /* renamed from: y */
    private CharSequence f1537y;

    /* renamed from: z */
    private CharSequence f1538z;

    /* renamed from: j */
    private int f1522j = 16;

    /* renamed from: k */
    private int f1523k = 16;

    /* renamed from: l */
    private float f1524l = 15.0f;

    /* renamed from: m */
    private float f1525m = 15.0f;

    /* renamed from: K */
    private final TextPaint f1505K = new TextPaint(129);

    /* renamed from: h */
    private final Rect f1520h = new Rect();

    /* renamed from: g */
    private final Rect f1519g = new Rect();

    /* renamed from: i */
    private final RectF f1521i = new RectF();

    static {
        f1492a = Build.VERSION.SDK_INT < 18;
        f1494c = null;
        Paint paint = f1494c;
        if (paint != null) {
            paint.setAntiAlias(true);
            f1494c.setColor(-65281);
        }
    }

    public C0429d(View view) {
        this.f1516d = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71260a(Interpolator interpolator) {
        this.f1507M = interpolator;
        m71233j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m71251b(Interpolator interpolator) {
        this.f1506L = interpolator;
        m71233j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71271a(float f) {
        if (this.f1524l != f) {
            this.f1524l = f;
            m71233j();
        }
    }

    /* renamed from: b */
    void m71256b(float f) {
        if (this.f1525m != f) {
            this.f1525m = f;
            m71233j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71265a(ColorStateList colorStateList) {
        if (this.f1527o != colorStateList) {
            this.f1527o = colorStateList;
            m71233j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m71253b(ColorStateList colorStateList) {
        if (this.f1526n != colorStateList) {
            this.f1526n = colorStateList;
            m71233j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71266a(int i, int i2, int i3, int i4) {
        if (!m71263a(this.f1519g, i, i2, i3, i4)) {
            this.f1519g.set(i, i2, i3, i4);
            this.f1504J = true;
            m71272a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m71254b(int i, int i2, int i3, int i4) {
        if (!m71263a(this.f1520h, i, i2, i3, i4)) {
            this.f1520h.set(i, i2, i3, i4);
            this.f1504J = true;
            m71272a();
        }
    }

    /* renamed from: a */
    void m71272a() {
        this.f1517e = this.f1520h.width() > 0 && this.f1520h.height() > 0 && this.f1519g.width() > 0 && this.f1519g.height() > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71268a(int i) {
        if (this.f1522j != i) {
            this.f1522j = i;
            m71233j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m71257b() {
        return this.f1522j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m71255b(int i) {
        if (this.f1523k != i) {
            this.f1523k = i;
            m71233j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m71249c() {
        return this.f1523k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m71247c(int i) {
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(this.f1516d.getContext(), i, C0865R.styleable.TextAppearance);
        if (obtainStyledAttributes.hasValue(C0865R.styleable.TextAppearance_android_textColor)) {
            this.f1527o = obtainStyledAttributes.getColorStateList(C0865R.styleable.TextAppearance_android_textColor);
        }
        if (obtainStyledAttributes.hasValue(C0865R.styleable.TextAppearance_android_textSize)) {
            this.f1525m = obtainStyledAttributes.getDimensionPixelSize(C0865R.styleable.TextAppearance_android_textSize, (int) this.f1525m);
        }
        this.f1511Q = obtainStyledAttributes.getInt(C0865R.styleable.TextAppearance_android_shadowColor, 0);
        this.f1509O = obtainStyledAttributes.getFloat(C0865R.styleable.TextAppearance_android_shadowDx, 0.0f);
        this.f1510P = obtainStyledAttributes.getFloat(C0865R.styleable.TextAppearance_android_shadowDy, 0.0f);
        this.f1508N = obtainStyledAttributes.getFloat(C0865R.styleable.TextAppearance_android_shadowRadius, 0.0f);
        obtainStyledAttributes.recycle();
        if (Build.VERSION.SDK_INT >= 16) {
            this.f1534v = m71240e(i);
        }
        m71233j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m71243d(int i) {
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(this.f1516d.getContext(), i, C0865R.styleable.TextAppearance);
        if (obtainStyledAttributes.hasValue(C0865R.styleable.TextAppearance_android_textColor)) {
            this.f1526n = obtainStyledAttributes.getColorStateList(C0865R.styleable.TextAppearance_android_textColor);
        }
        if (obtainStyledAttributes.hasValue(C0865R.styleable.TextAppearance_android_textSize)) {
            this.f1524l = obtainStyledAttributes.getDimensionPixelSize(C0865R.styleable.TextAppearance_android_textSize, (int) this.f1524l);
        }
        this.f1515U = obtainStyledAttributes.getInt(C0865R.styleable.TextAppearance_android_shadowColor, 0);
        this.f1513S = obtainStyledAttributes.getFloat(C0865R.styleable.TextAppearance_android_shadowDx, 0.0f);
        this.f1514T = obtainStyledAttributes.getFloat(C0865R.styleable.TextAppearance_android_shadowDy, 0.0f);
        this.f1512R = obtainStyledAttributes.getFloat(C0865R.styleable.TextAppearance_android_shadowRadius, 0.0f);
        obtainStyledAttributes.recycle();
        if (Build.VERSION.SDK_INT >= 16) {
            this.f1535w = m71240e(i);
        }
        m71233j();
    }

    /* renamed from: e */
    private Typeface m71240e(int i) {
        TypedArray obtainStyledAttributes = this.f1516d.getContext().obtainStyledAttributes(i, new int[]{16843692});
        try {
            String string = obtainStyledAttributes.getString(0);
            if (string != null) {
                return Typeface.create(string, 0);
            }
            obtainStyledAttributes.recycle();
            return null;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71262a(Typeface typeface) {
        if (m71261a(this.f1534v, typeface)) {
            this.f1534v = typeface;
            m71233j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m71252b(Typeface typeface) {
        if (m71261a(this.f1535w, typeface)) {
            this.f1535w = typeface;
            m71233j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m71246c(Typeface typeface) {
        this.f1535w = typeface;
        this.f1534v = typeface;
        m71233j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public Typeface m71245d() {
        Typeface typeface = this.f1534v;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public Typeface m71242e() {
        Typeface typeface = this.f1535w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m71248c(float f) {
        float clamp = MathUtils.clamp(f, 0.0f, 1.0f);
        if (clamp != this.f1518f) {
            this.f1518f = clamp;
            m71229n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m71258a(int[] iArr) {
        this.f1503I = iArr;
        if (!m71239f()) {
            return false;
        }
        m71233j();
        return true;
    }

    /* renamed from: f */
    final boolean m71239f() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f1527o;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f1526n) != null && colorStateList.isStateful());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public float m71237g() {
        return this.f1518f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public float m71235h() {
        return this.f1525m;
    }

    /* renamed from: i */
    float m71234i() {
        return this.f1524l;
    }

    /* renamed from: n */
    private void m71229n() {
        m71244d(this.f1518f);
    }

    /* renamed from: d */
    private void m71244d(float f) {
        m71241e(f);
        this.f1532t = m71269a(this.f1530r, this.f1531s, f, this.f1506L);
        this.f1533u = m71269a(this.f1528p, this.f1529q, f, this.f1506L);
        m71238f(m71269a(this.f1524l, this.f1525m, f, this.f1507M));
        if (this.f1527o != this.f1526n) {
            this.f1505K.setColor(m71267a(m71228o(), m71227p(), f));
        } else {
            this.f1505K.setColor(m71227p());
        }
        this.f1505K.setShadowLayer(m71269a(this.f1512R, this.f1508N, f, (Interpolator) null), m71269a(this.f1513S, this.f1509O, f, (Interpolator) null), m71269a(this.f1514T, this.f1510P, f, (Interpolator) null), m71267a(this.f1515U, this.f1511Q, f));
        ViewCompat.postInvalidateOnAnimation(this.f1516d);
    }

    @AbstractC0237k
    /* renamed from: o */
    private int m71228o() {
        int[] iArr = this.f1503I;
        if (iArr != null) {
            return this.f1526n.getColorForState(iArr, 0);
        }
        return this.f1526n.getDefaultColor();
    }

    @AbstractC0237k
    /* renamed from: p */
    private int m71227p() {
        int[] iArr = this.f1503I;
        if (iArr != null) {
            return this.f1527o.getColorForState(iArr, 0);
        }
        return this.f1527o.getDefaultColor();
    }

    /* renamed from: q */
    private void m71226q() {
        float f = this.f1502H;
        m71236g(this.f1525m);
        CharSequence charSequence = this.f1538z;
        float f2 = 0.0f;
        float measureText = charSequence != null ? this.f1505K.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        int absoluteGravity = GravityCompat.getAbsoluteGravity(this.f1523k, this.f1495A ? 1 : 0);
        int i = absoluteGravity & 112;
        if (i == 48) {
            this.f1529q = this.f1520h.top - this.f1505K.ascent();
        } else if (i != 80) {
            this.f1529q = this.f1520h.centerY() + (((this.f1505K.descent() - this.f1505K.ascent()) / 2.0f) - this.f1505K.descent());
        } else {
            this.f1529q = this.f1520h.bottom;
        }
        int i2 = absoluteGravity & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (i2 == 1) {
            this.f1531s = this.f1520h.centerX() - (measureText / 2.0f);
        } else if (i2 != 5) {
            this.f1531s = this.f1520h.left;
        } else {
            this.f1531s = this.f1520h.right - measureText;
        }
        m71236g(this.f1524l);
        CharSequence charSequence2 = this.f1538z;
        if (charSequence2 != null) {
            f2 = this.f1505K.measureText(charSequence2, 0, charSequence2.length());
        }
        int absoluteGravity2 = GravityCompat.getAbsoluteGravity(this.f1522j, this.f1495A ? 1 : 0);
        int i3 = absoluteGravity2 & 112;
        if (i3 == 48) {
            this.f1528p = this.f1519g.top - this.f1505K.ascent();
        } else if (i3 != 80) {
            this.f1528p = this.f1519g.centerY() + (((this.f1505K.descent() - this.f1505K.ascent()) / 2.0f) - this.f1505K.descent());
        } else {
            this.f1528p = this.f1519g.bottom;
        }
        int i4 = absoluteGravity2 & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (i4 == 1) {
            this.f1530r = this.f1519g.centerX() - (f2 / 2.0f);
        } else if (i4 != 5) {
            this.f1530r = this.f1519g.left;
        } else {
            this.f1530r = this.f1519g.right - f2;
        }
        m71224s();
        m71238f(f);
    }

    /* renamed from: e */
    private void m71241e(float f) {
        this.f1521i.left = m71269a(this.f1519g.left, this.f1520h.left, f, this.f1506L);
        this.f1521i.top = m71269a(this.f1528p, this.f1529q, f, this.f1506L);
        this.f1521i.right = m71269a(this.f1519g.right, this.f1520h.right, f, this.f1506L);
        this.f1521i.bottom = m71269a(this.f1519g.bottom, this.f1520h.bottom, f, this.f1506L);
    }

    /* renamed from: a */
    public void m71264a(Canvas canvas) {
        float f;
        int save = canvas.save();
        if (this.f1538z != null && this.f1517e) {
            float f2 = this.f1532t;
            float f3 = this.f1533u;
            boolean z = this.f1496B && this.f1497C != null;
            if (z) {
                f = this.f1499E * this.f1501G;
                float f4 = this.f1500F;
            } else {
                f = this.f1505K.ascent() * this.f1501G;
                this.f1505K.descent();
                float f5 = this.f1501G;
            }
            if (z) {
                f3 += f;
            }
            float f6 = f3;
            float f7 = this.f1501G;
            if (f7 != 1.0f) {
                canvas.scale(f7, f7, f2, f6);
            }
            if (z) {
                canvas.drawBitmap(this.f1497C, f2, f6, this.f1498D);
            } else {
                CharSequence charSequence = this.f1538z;
                canvas.drawText(charSequence, 0, charSequence.length(), f2, f6, this.f1505K);
            }
        }
        canvas.restoreToCount(save);
    }

    /* renamed from: b */
    private boolean m71250b(CharSequence charSequence) {
        boolean z = true;
        if (ViewCompat.getLayoutDirection(this.f1516d) != 1) {
            z = false;
        }
        return (z ? TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL : TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR).isRtl(charSequence, 0, charSequence.length());
    }

    /* renamed from: f */
    private void m71238f(float f) {
        m71236g(f);
        this.f1496B = f1492a && this.f1501G != 1.0f;
        if (this.f1496B) {
            m71225r();
        }
        ViewCompat.postInvalidateOnAnimation(this.f1516d);
    }

    /* renamed from: a */
    private boolean m71261a(Typeface typeface, Typeface typeface2) {
        return (typeface != null && !typeface.equals(typeface2)) || (typeface == null && typeface2 != null);
    }

    /* renamed from: g */
    private void m71236g(float f) {
        boolean z;
        float f2;
        boolean z2;
        if (this.f1537y != null) {
            float width = this.f1520h.width();
            float width2 = this.f1519g.width();
            boolean z3 = true;
            if (m71270a(f, this.f1525m)) {
                float f3 = this.f1525m;
                this.f1501G = 1.0f;
                if (m71261a(this.f1536x, this.f1534v)) {
                    this.f1536x = this.f1534v;
                    z2 = true;
                } else {
                    z2 = false;
                }
                f2 = f3;
                z = z2;
            } else {
                f2 = this.f1524l;
                if (m71261a(this.f1536x, this.f1535w)) {
                    this.f1536x = this.f1535w;
                    z = true;
                } else {
                    z = false;
                }
                if (m71270a(f, this.f1524l)) {
                    this.f1501G = 1.0f;
                } else {
                    this.f1501G = f / this.f1524l;
                }
                float f4 = this.f1525m / this.f1524l;
                width = width2 * f4 > width ? Math.min(width / f4, width2) : width2;
            }
            if (width > 0.0f) {
                z = this.f1502H != f2 || this.f1504J || z;
                this.f1502H = f2;
                this.f1504J = false;
            }
            if (this.f1538z == null || z) {
                this.f1505K.setTextSize(this.f1502H);
                this.f1505K.setTypeface(this.f1536x);
                TextPaint textPaint = this.f1505K;
                if (this.f1501G == 1.0f) {
                    z3 = false;
                }
                textPaint.setLinearText(z3);
                CharSequence ellipsize = TextUtils.ellipsize(this.f1537y, this.f1505K, width, TextUtils.TruncateAt.END);
                if (!TextUtils.equals(ellipsize, this.f1538z)) {
                    this.f1538z = ellipsize;
                    this.f1495A = m71250b(this.f1538z);
                }
            }
        }
    }

    /* renamed from: r */
    private void m71225r() {
        if (this.f1497C == null && !this.f1519g.isEmpty() && !TextUtils.isEmpty(this.f1538z)) {
            m71244d(0.0f);
            this.f1499E = this.f1505K.ascent();
            this.f1500F = this.f1505K.descent();
            TextPaint textPaint = this.f1505K;
            CharSequence charSequence = this.f1538z;
            int round = Math.round(textPaint.measureText(charSequence, 0, charSequence.length()));
            int round2 = Math.round(this.f1500F - this.f1499E);
            if (round > 0 && round2 > 0) {
                this.f1497C = Bitmap.createBitmap(round, round2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(this.f1497C);
                CharSequence charSequence2 = this.f1538z;
                canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, round2 - this.f1505K.descent(), this.f1505K);
                if (this.f1498D == null) {
                    this.f1498D = new Paint(3);
                }
            }
        }
    }

    /* renamed from: j */
    public void m71233j() {
        if (this.f1516d.getHeight() > 0 && this.f1516d.getWidth() > 0) {
            m71226q();
            m71229n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71259a(CharSequence charSequence) {
        if (charSequence == null || !charSequence.equals(this.f1537y)) {
            this.f1537y = charSequence;
            this.f1538z = null;
            m71224s();
            m71233j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public CharSequence m71232k() {
        return this.f1537y;
    }

    /* renamed from: s */
    private void m71224s() {
        Bitmap bitmap = this.f1497C;
        if (bitmap != null) {
            bitmap.recycle();
            this.f1497C = null;
        }
    }

    /* renamed from: a */
    private static boolean m71270a(float f, float f2) {
        return Math.abs(f - f2) < 0.001f;
    }

    /* renamed from: l */
    ColorStateList m71231l() {
        return this.f1526n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public ColorStateList m71230m() {
        return this.f1527o;
    }

    /* renamed from: a */
    private static int m71267a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    /* renamed from: a */
    private static float m71269a(float f, float f2, float f3, Interpolator interpolator) {
        if (interpolator != null) {
            f3 = interpolator.getInterpolation(f3);
        }
        return C0426a.m71279a(f, f2, f3);
    }

    /* renamed from: a */
    private static boolean m71263a(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }
}
