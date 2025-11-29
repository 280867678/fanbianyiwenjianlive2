package com.google.android.material.internal;

import android.animation.TimeInterpolator;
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
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.C0060R;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.p026f.MathUtils;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.extractor.p168ts.TsExtractor;
import com.google.android.material.p202a.C3850a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.internal.c */
/* loaded from: classes.dex */
public final class CollapsingTextHelper {

    /* renamed from: a */
    private static final boolean f22409a;

    /* renamed from: b */
    private static final boolean f22410b = false;

    /* renamed from: c */
    private static final Paint f22411c;

    /* renamed from: A */
    private boolean f22412A;

    /* renamed from: B */
    private boolean f22413B;

    /* renamed from: C */
    private Bitmap f22414C;

    /* renamed from: D */
    private Paint f22415D;

    /* renamed from: E */
    private float f22416E;

    /* renamed from: F */
    private float f22417F;

    /* renamed from: G */
    private float f22418G;

    /* renamed from: H */
    private float f22419H;

    /* renamed from: I */
    private int[] f22420I;

    /* renamed from: J */
    private boolean f22421J;

    /* renamed from: M */
    private TimeInterpolator f22424M;

    /* renamed from: N */
    private TimeInterpolator f22425N;

    /* renamed from: O */
    private float f22426O;

    /* renamed from: P */
    private float f22427P;

    /* renamed from: Q */
    private float f22428Q;

    /* renamed from: R */
    private int f22429R;

    /* renamed from: S */
    private float f22430S;

    /* renamed from: T */
    private float f22431T;

    /* renamed from: U */
    private float f22432U;

    /* renamed from: V */
    private int f22433V;

    /* renamed from: d */
    private final View f22434d;

    /* renamed from: e */
    private boolean f22435e;

    /* renamed from: f */
    private float f22436f;

    /* renamed from: n */
    private ColorStateList f22444n;

    /* renamed from: o */
    private ColorStateList f22445o;

    /* renamed from: p */
    private float f22446p;

    /* renamed from: q */
    private float f22447q;

    /* renamed from: r */
    private float f22448r;

    /* renamed from: s */
    private float f22449s;

    /* renamed from: t */
    private float f22450t;

    /* renamed from: u */
    private float f22451u;

    /* renamed from: v */
    private Typeface f22452v;

    /* renamed from: w */
    private Typeface f22453w;

    /* renamed from: x */
    private Typeface f22454x;

    /* renamed from: y */
    private CharSequence f22455y;

    /* renamed from: z */
    private CharSequence f22456z;

    /* renamed from: j */
    private int f22440j = 16;

    /* renamed from: k */
    private int f22441k = 16;

    /* renamed from: l */
    private float f22442l = 15.0f;

    /* renamed from: m */
    private float f22443m = 15.0f;

    /* renamed from: K */
    private final TextPaint f22422K = new TextPaint((int) TsExtractor.f14778l);

    /* renamed from: L */
    private final TextPaint f22423L = new TextPaint(this.f22422K);

    /* renamed from: h */
    private final Rect f22438h = new Rect();

    /* renamed from: g */
    private final Rect f22437g = new Rect();

    /* renamed from: i */
    private final RectF f22439i = new RectF();

    static {
        f22409a = Build.VERSION.SDK_INT < 18;
        f22411c = null;
        Paint paint = f22411c;
        if (paint != null) {
            paint.setAntiAlias(true);
            f22411c.setColor(-65281);
        }
    }

    public CollapsingTextHelper(View view) {
        this.f22434d = view;
    }

    /* renamed from: a */
    public void m14744a(TimeInterpolator timeInterpolator) {
        this.f22425N = timeInterpolator;
        m14708m();
    }

    /* renamed from: b */
    public void m14731b(TimeInterpolator timeInterpolator) {
        this.f22424M = timeInterpolator;
        m14708m();
    }

    /* renamed from: a */
    public void m14750a(float f) {
        if (this.f22442l != f) {
            this.f22442l = f;
            m14708m();
        }
    }

    /* renamed from: b */
    public void m14734b(float f) {
        if (this.f22443m != f) {
            this.f22443m = f;
            m14708m();
        }
    }

    /* renamed from: a */
    public void m14743a(ColorStateList colorStateList) {
        if (this.f22445o != colorStateList) {
            this.f22445o = colorStateList;
            m14708m();
        }
    }

    /* renamed from: b */
    public void m14730b(ColorStateList colorStateList) {
        if (this.f22444n != colorStateList) {
            this.f22444n = colorStateList;
            m14708m();
        }
    }

    /* renamed from: a */
    public void m14745a(int i, int i2, int i3, int i4) {
        if (!m14741a(this.f22437g, i, i2, i3, i4)) {
            this.f22437g.set(i, i2, i3, i4);
            this.f22421J = true;
            m14727c();
        }
    }

    /* renamed from: b */
    public void m14732b(int i, int i2, int i3, int i4) {
        if (!m14741a(this.f22438h, i, i2, i3, i4)) {
            this.f22438h.set(i, i2, i3, i4);
            this.f22421J = true;
            m14727c();
        }
    }

    /* renamed from: a */
    public float m14751a() {
        if (this.f22455y == null) {
            return 0.0f;
        }
        m14738a(this.f22423L);
        TextPaint textPaint = this.f22423L;
        CharSequence charSequence = this.f22455y;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: b */
    public float m14735b() {
        m14738a(this.f22423L);
        return -this.f22423L.ascent();
    }

    /* renamed from: a */
    public void m14740a(RectF rectF) {
        float f;
        boolean b = m14728b(this.f22455y);
        if (!b) {
            f = this.f22438h.left;
        } else {
            f = this.f22438h.right - m14751a();
        }
        rectF.left = f;
        rectF.top = this.f22438h.top;
        rectF.right = !b ? rectF.left + m14751a() : this.f22438h.right;
        rectF.bottom = this.f22438h.top + m14735b();
    }

    /* renamed from: a */
    private void m14738a(TextPaint textPaint) {
        textPaint.setTextSize(this.f22443m);
        textPaint.setTypeface(this.f22452v);
    }

    /* renamed from: c */
    void m14727c() {
        this.f22435e = this.f22438h.width() > 0 && this.f22438h.height() > 0 && this.f22437g.width() > 0 && this.f22437g.height() > 0;
    }

    /* renamed from: a */
    public void m14747a(int i) {
        if (this.f22440j != i) {
            this.f22440j = i;
            m14708m();
        }
    }

    /* renamed from: d */
    public int m14723d() {
        return this.f22440j;
    }

    /* renamed from: b */
    public void m14733b(int i) {
        if (this.f22441k != i) {
            this.f22441k = i;
            m14708m();
        }
    }

    /* renamed from: e */
    public int m14720e() {
        return this.f22441k;
    }

    /* renamed from: c */
    public void m14725c(int i) {
        TintTypedArray a = TintTypedArray.m37789a(this.f22434d.getContext(), i, C0060R.styleable.TextAppearance);
        if (a.m37766j(C0060R.styleable.TextAppearance_android_textColor)) {
            this.f22445o = a.m37770g(C0060R.styleable.TextAppearance_android_textColor);
        }
        if (a.m37766j(C0060R.styleable.TextAppearance_android_textSize)) {
            this.f22443m = a.m37774e(C0060R.styleable.TextAppearance_android_textSize, (int) this.f22443m);
        }
        this.f22429R = a.m37795a(C0060R.styleable.TextAppearance_android_shadowColor, 0);
        this.f22427P = a.m37796a(C0060R.styleable.TextAppearance_android_shadowDx, 0.0f);
        this.f22428Q = a.m37796a(C0060R.styleable.TextAppearance_android_shadowDy, 0.0f);
        this.f22426O = a.m37796a(C0060R.styleable.TextAppearance_android_shadowRadius, 0.0f);
        a.m37776e();
        if (Build.VERSION.SDK_INT >= 16) {
            this.f22452v = m14718e(i);
        }
        m14708m();
    }

    /* renamed from: d */
    public void m14721d(int i) {
        TintTypedArray a = TintTypedArray.m37789a(this.f22434d.getContext(), i, C0060R.styleable.TextAppearance);
        if (a.m37766j(C0060R.styleable.TextAppearance_android_textColor)) {
            this.f22444n = a.m37770g(C0060R.styleable.TextAppearance_android_textColor);
        }
        if (a.m37766j(C0060R.styleable.TextAppearance_android_textSize)) {
            this.f22442l = a.m37774e(C0060R.styleable.TextAppearance_android_textSize, (int) this.f22442l);
        }
        this.f22433V = a.m37795a(C0060R.styleable.TextAppearance_android_shadowColor, 0);
        this.f22431T = a.m37796a(C0060R.styleable.TextAppearance_android_shadowDx, 0.0f);
        this.f22432U = a.m37796a(C0060R.styleable.TextAppearance_android_shadowDy, 0.0f);
        this.f22430S = a.m37796a(C0060R.styleable.TextAppearance_android_shadowRadius, 0.0f);
        a.m37776e();
        if (Build.VERSION.SDK_INT >= 16) {
            this.f22453w = m14718e(i);
        }
        m14708m();
    }

    /* renamed from: e */
    private Typeface m14718e(int i) {
        TypedArray obtainStyledAttributes = this.f22434d.getContext().obtainStyledAttributes(i, new int[]{16843692});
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

    /* renamed from: a */
    public void m14739a(Typeface typeface) {
        if (this.f22452v != typeface) {
            this.f22452v = typeface;
            m14708m();
        }
    }

    /* renamed from: b */
    public void m14729b(Typeface typeface) {
        if (this.f22453w != typeface) {
            this.f22453w = typeface;
            m14708m();
        }
    }

    /* renamed from: c */
    public void m14724c(Typeface typeface) {
        this.f22453w = typeface;
        this.f22452v = typeface;
        m14708m();
    }

    /* renamed from: f */
    public Typeface m14717f() {
        Typeface typeface = this.f22452v;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: g */
    public Typeface m14715g() {
        Typeface typeface = this.f22453w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: c */
    public void m14726c(float f) {
        float a = MathUtils.m35775a(f, 0.0f, 1.0f);
        if (a != this.f22436f) {
            this.f22436f = a;
            m14704q();
        }
    }

    /* renamed from: a */
    public final boolean m14736a(int[] iArr) {
        this.f22420I = iArr;
        if (!m14713h()) {
            return false;
        }
        m14708m();
        return true;
    }

    /* renamed from: h */
    public final boolean m14713h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f22445o;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f22444n) != null && colorStateList.isStateful());
    }

    /* renamed from: i */
    public float m14712i() {
        return this.f22436f;
    }

    /* renamed from: j */
    public float m14711j() {
        return this.f22443m;
    }

    /* renamed from: k */
    public float m14710k() {
        return this.f22442l;
    }

    /* renamed from: q */
    private void m14704q() {
        m14722d(this.f22436f);
    }

    /* renamed from: d */
    private void m14722d(float f) {
        m14719e(f);
        this.f22450t = m14748a(this.f22448r, this.f22449s, f, this.f22424M);
        this.f22451u = m14748a(this.f22446p, this.f22447q, f, this.f22424M);
        m14716f(m14748a(this.f22442l, this.f22443m, f, this.f22425N));
        if (this.f22445o != this.f22444n) {
            this.f22422K.setColor(m14746a(m14703r(), m14709l(), f));
        } else {
            this.f22422K.setColor(m14709l());
        }
        this.f22422K.setShadowLayer(m14748a(this.f22430S, this.f22426O, f, (TimeInterpolator) null), m14748a(this.f22431T, this.f22427P, f, (TimeInterpolator) null), m14748a(this.f22432U, this.f22428Q, f, (TimeInterpolator) null), m14746a(this.f22433V, this.f22429R, f));
        ViewCompat.m35217h(this.f22434d);
    }

    @ColorInt
    /* renamed from: r */
    private int m14703r() {
        int[] iArr = this.f22420I;
        if (iArr != null) {
            return this.f22444n.getColorForState(iArr, 0);
        }
        return this.f22444n.getDefaultColor();
    }

    @ColorInt
    @VisibleForTesting
    /* renamed from: l */
    public int m14709l() {
        int[] iArr = this.f22420I;
        if (iArr != null) {
            return this.f22445o.getColorForState(iArr, 0);
        }
        return this.f22445o.getDefaultColor();
    }

    /* renamed from: s */
    private void m14702s() {
        float f = this.f22419H;
        m14714g(this.f22443m);
        CharSequence charSequence = this.f22456z;
        float f2 = 0.0f;
        float measureText = charSequence != null ? this.f22422K.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        int a = GravityCompat.m34702a(this.f22441k, this.f22412A ? 1 : 0);
        int i = a & 112;
        if (i == 48) {
            this.f22447q = this.f22438h.top - this.f22422K.ascent();
        } else if (i != 80) {
            this.f22447q = this.f22438h.centerY() + (((this.f22422K.descent() - this.f22422K.ascent()) / 2.0f) - this.f22422K.descent());
        } else {
            this.f22447q = this.f22438h.bottom;
        }
        int i2 = a & GravityCompat.f4071d;
        if (i2 == 1) {
            this.f22449s = this.f22438h.centerX() - (measureText / 2.0f);
        } else if (i2 != 5) {
            this.f22449s = this.f22438h.left;
        } else {
            this.f22449s = this.f22438h.right - measureText;
        }
        m14714g(this.f22442l);
        CharSequence charSequence2 = this.f22456z;
        if (charSequence2 != null) {
            f2 = this.f22422K.measureText(charSequence2, 0, charSequence2.length());
        }
        int a2 = GravityCompat.m34702a(this.f22440j, this.f22412A ? 1 : 0);
        int i3 = a2 & 112;
        if (i3 == 48) {
            this.f22446p = this.f22437g.top - this.f22422K.ascent();
        } else if (i3 != 80) {
            this.f22446p = this.f22437g.centerY() + (((this.f22422K.descent() - this.f22422K.ascent()) / 2.0f) - this.f22422K.descent());
        } else {
            this.f22446p = this.f22437g.bottom;
        }
        int i4 = a2 & GravityCompat.f4071d;
        if (i4 == 1) {
            this.f22448r = this.f22437g.centerX() - (f2 / 2.0f);
        } else if (i4 != 5) {
            this.f22448r = this.f22437g.left;
        } else {
            this.f22448r = this.f22437g.right - f2;
        }
        m14700u();
        m14716f(f);
    }

    /* renamed from: e */
    private void m14719e(float f) {
        this.f22439i.left = m14748a(this.f22437g.left, this.f22438h.left, f, this.f22424M);
        this.f22439i.top = m14748a(this.f22446p, this.f22447q, f, this.f22424M);
        this.f22439i.right = m14748a(this.f22437g.right, this.f22438h.right, f, this.f22424M);
        this.f22439i.bottom = m14748a(this.f22437g.bottom, this.f22438h.bottom, f, this.f22424M);
    }

    /* renamed from: a */
    public void m14742a(Canvas canvas) {
        float f;
        int save = canvas.save();
        if (this.f22456z != null && this.f22435e) {
            float f2 = this.f22450t;
            float f3 = this.f22451u;
            boolean z = this.f22413B && this.f22414C != null;
            if (z) {
                f = this.f22416E * this.f22418G;
                float f4 = this.f22417F;
            } else {
                f = this.f22422K.ascent() * this.f22418G;
                this.f22422K.descent();
                float f5 = this.f22418G;
            }
            float f6 = z ? f3 + f : f3;
            float f7 = this.f22418G;
            if (f7 != 1.0f) {
                canvas.scale(f7, f7, f2, f6);
            }
            if (z) {
                canvas.drawBitmap(this.f22414C, f2, f6, this.f22415D);
            } else {
                CharSequence charSequence = this.f22456z;
                canvas.drawText(charSequence, 0, charSequence.length(), f2, f6, this.f22422K);
            }
        }
        canvas.restoreToCount(save);
    }

    /* renamed from: b */
    private boolean m14728b(CharSequence charSequence) {
        boolean z = true;
        if (ViewCompat.m35191p(this.f22434d) != 1) {
            z = false;
        }
        return (z ? TextDirectionHeuristicsCompat.f3712d : TextDirectionHeuristicsCompat.f3711c).mo35383a(charSequence, 0, charSequence.length());
    }

    /* renamed from: f */
    private void m14716f(float f) {
        m14714g(f);
        this.f22413B = f22409a && this.f22418G != 1.0f;
        if (this.f22413B) {
            m14701t();
        }
        ViewCompat.m35217h(this.f22434d);
    }

    /* renamed from: g */
    private void m14714g(float f) {
        boolean z;
        float f2;
        if (this.f22455y != null) {
            float width = this.f22438h.width();
            float width2 = this.f22437g.width();
            boolean z2 = true;
            if (m14749a(f, this.f22443m)) {
                float f3 = this.f22443m;
                this.f22418G = 1.0f;
                Typeface typeface = this.f22454x;
                Typeface typeface2 = this.f22452v;
                if (typeface != typeface2) {
                    this.f22454x = typeface2;
                    z = true;
                } else {
                    z = false;
                }
                f2 = f3;
            } else {
                f2 = this.f22442l;
                Typeface typeface3 = this.f22454x;
                Typeface typeface4 = this.f22453w;
                if (typeface3 != typeface4) {
                    this.f22454x = typeface4;
                    z = true;
                } else {
                    z = false;
                }
                if (m14749a(f, this.f22442l)) {
                    this.f22418G = 1.0f;
                } else {
                    this.f22418G = f / this.f22442l;
                }
                float f4 = this.f22443m / this.f22442l;
                width = width2 * f4 > width ? Math.min(width / f4, width2) : width2;
            }
            if (width > 0.0f) {
                z = this.f22419H != f2 || this.f22421J || z;
                this.f22419H = f2;
                this.f22421J = false;
            }
            if (this.f22456z == null || z) {
                this.f22422K.setTextSize(this.f22419H);
                this.f22422K.setTypeface(this.f22454x);
                TextPaint textPaint = this.f22422K;
                if (this.f22418G == 1.0f) {
                    z2 = false;
                }
                textPaint.setLinearText(z2);
                CharSequence ellipsize = TextUtils.ellipsize(this.f22455y, this.f22422K, width, TextUtils.TruncateAt.END);
                if (!TextUtils.equals(ellipsize, this.f22456z)) {
                    this.f22456z = ellipsize;
                    this.f22412A = m14728b(this.f22456z);
                }
            }
        }
    }

    /* renamed from: t */
    private void m14701t() {
        if (this.f22414C == null && !this.f22437g.isEmpty() && !TextUtils.isEmpty(this.f22456z)) {
            m14722d(0.0f);
            this.f22416E = this.f22422K.ascent();
            this.f22417F = this.f22422K.descent();
            TextPaint textPaint = this.f22422K;
            CharSequence charSequence = this.f22456z;
            int round = Math.round(textPaint.measureText(charSequence, 0, charSequence.length()));
            int round2 = Math.round(this.f22417F - this.f22416E);
            if (round > 0 && round2 > 0) {
                this.f22414C = Bitmap.createBitmap(round, round2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(this.f22414C);
                CharSequence charSequence2 = this.f22456z;
                canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, round2 - this.f22422K.descent(), this.f22422K);
                if (this.f22415D == null) {
                    this.f22415D = new Paint(3);
                }
            }
        }
    }

    /* renamed from: m */
    public void m14708m() {
        if (this.f22434d.getHeight() > 0 && this.f22434d.getWidth() > 0) {
            m14702s();
            m14704q();
        }
    }

    /* renamed from: a */
    public void m14737a(CharSequence charSequence) {
        if (charSequence == null || !charSequence.equals(this.f22455y)) {
            this.f22455y = charSequence;
            this.f22456z = null;
            m14700u();
            m14708m();
        }
    }

    /* renamed from: n */
    public CharSequence m14707n() {
        return this.f22455y;
    }

    /* renamed from: u */
    private void m14700u() {
        Bitmap bitmap = this.f22414C;
        if (bitmap != null) {
            bitmap.recycle();
            this.f22414C = null;
        }
    }

    /* renamed from: a */
    private static boolean m14749a(float f, float f2) {
        return Math.abs(f - f2) < 0.001f;
    }

    /* renamed from: o */
    public ColorStateList m14706o() {
        return this.f22444n;
    }

    /* renamed from: p */
    public ColorStateList m14705p() {
        return this.f22445o;
    }

    /* renamed from: a */
    private static int m14746a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    /* renamed from: a */
    private static float m14748a(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return C3850a.m15525a(f, f2, f3);
    }

    /* renamed from: a */
    private static boolean m14741a(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }
}
