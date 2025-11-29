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
import androidx.core.p029f.MathUtils;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;
import com.google.android.material.p222a.C4213a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.internal.c */
/* loaded from: classes.dex */
public final class CollapsingTextHelper {

    /* renamed from: a */
    private static final boolean f24435a;

    /* renamed from: b */
    private static final boolean f24436b = false;

    /* renamed from: c */
    private static final Paint f24437c;

    /* renamed from: A */
    private boolean f24438A;

    /* renamed from: B */
    private boolean f24439B;

    /* renamed from: C */
    private Bitmap f24440C;

    /* renamed from: D */
    private Paint f24441D;

    /* renamed from: E */
    private float f24442E;

    /* renamed from: F */
    private float f24443F;

    /* renamed from: G */
    private float f24444G;

    /* renamed from: H */
    private float f24445H;

    /* renamed from: I */
    private int[] f24446I;

    /* renamed from: J */
    private boolean f24447J;

    /* renamed from: M */
    private TimeInterpolator f24450M;

    /* renamed from: N */
    private TimeInterpolator f24451N;

    /* renamed from: O */
    private float f24452O;

    /* renamed from: P */
    private float f24453P;

    /* renamed from: Q */
    private float f24454Q;

    /* renamed from: R */
    private int f24455R;

    /* renamed from: S */
    private float f24456S;

    /* renamed from: T */
    private float f24457T;

    /* renamed from: U */
    private float f24458U;

    /* renamed from: V */
    private int f24459V;

    /* renamed from: d */
    private final View f24460d;

    /* renamed from: e */
    private boolean f24461e;

    /* renamed from: f */
    private float f24462f;

    /* renamed from: n */
    private ColorStateList f24470n;

    /* renamed from: o */
    private ColorStateList f24471o;

    /* renamed from: p */
    private float f24472p;

    /* renamed from: q */
    private float f24473q;

    /* renamed from: r */
    private float f24474r;

    /* renamed from: s */
    private float f24475s;

    /* renamed from: t */
    private float f24476t;

    /* renamed from: u */
    private float f24477u;

    /* renamed from: v */
    private Typeface f24478v;

    /* renamed from: w */
    private Typeface f24479w;

    /* renamed from: x */
    private Typeface f24480x;

    /* renamed from: y */
    private CharSequence f24481y;

    /* renamed from: z */
    private CharSequence f24482z;

    /* renamed from: j */
    private int f24466j = 16;

    /* renamed from: k */
    private int f24467k = 16;

    /* renamed from: l */
    private float f24468l = 15.0f;

    /* renamed from: m */
    private float f24469m = 15.0f;

    /* renamed from: K */
    private final TextPaint f24448K = new TextPaint((int) TsExtractor.f16804l);

    /* renamed from: L */
    private final TextPaint f24449L = new TextPaint(this.f24448K);

    /* renamed from: h */
    private final Rect f24464h = new Rect();

    /* renamed from: g */
    private final Rect f24463g = new Rect();

    /* renamed from: i */
    private final RectF f24465i = new RectF();

    static {
        f24435a = Build.VERSION.SDK_INT < 18;
        f24437c = null;
        Paint paint = f24437c;
        if (paint != null) {
            paint.setAntiAlias(true);
            f24437c.setColor(-65281);
        }
    }

    public CollapsingTextHelper(View view) {
        this.f24460d = view;
    }

    /* renamed from: a */
    public void m17329a(TimeInterpolator timeInterpolator) {
        this.f24451N = timeInterpolator;
        m17293m();
    }

    /* renamed from: b */
    public void m17316b(TimeInterpolator timeInterpolator) {
        this.f24450M = timeInterpolator;
        m17293m();
    }

    /* renamed from: a */
    public void m17335a(float f) {
        if (this.f24468l != f) {
            this.f24468l = f;
            m17293m();
        }
    }

    /* renamed from: b */
    public void m17319b(float f) {
        if (this.f24469m != f) {
            this.f24469m = f;
            m17293m();
        }
    }

    /* renamed from: a */
    public void m17328a(ColorStateList colorStateList) {
        if (this.f24471o != colorStateList) {
            this.f24471o = colorStateList;
            m17293m();
        }
    }

    /* renamed from: b */
    public void m17315b(ColorStateList colorStateList) {
        if (this.f24470n != colorStateList) {
            this.f24470n = colorStateList;
            m17293m();
        }
    }

    /* renamed from: a */
    public void m17330a(int i, int i2, int i3, int i4) {
        if (!m17326a(this.f24463g, i, i2, i3, i4)) {
            this.f24463g.set(i, i2, i3, i4);
            this.f24447J = true;
            m17312c();
        }
    }

    /* renamed from: b */
    public void m17317b(int i, int i2, int i3, int i4) {
        if (!m17326a(this.f24464h, i, i2, i3, i4)) {
            this.f24464h.set(i, i2, i3, i4);
            this.f24447J = true;
            m17312c();
        }
    }

    /* renamed from: a */
    public float m17336a() {
        if (this.f24481y == null) {
            return 0.0f;
        }
        m17323a(this.f24449L);
        TextPaint textPaint = this.f24449L;
        CharSequence charSequence = this.f24481y;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: b */
    public float m17320b() {
        m17323a(this.f24449L);
        return -this.f24449L.ascent();
    }

    /* renamed from: a */
    public void m17325a(RectF rectF) {
        float f;
        boolean b = m17313b(this.f24481y);
        if (!b) {
            f = this.f24464h.left;
        } else {
            f = this.f24464h.right - m17336a();
        }
        rectF.left = f;
        rectF.top = this.f24464h.top;
        rectF.right = !b ? rectF.left + m17336a() : this.f24464h.right;
        rectF.bottom = this.f24464h.top + m17320b();
    }

    /* renamed from: a */
    private void m17323a(TextPaint textPaint) {
        textPaint.setTextSize(this.f24469m);
        textPaint.setTypeface(this.f24478v);
    }

    /* renamed from: c */
    void m17312c() {
        this.f24461e = this.f24464h.width() > 0 && this.f24464h.height() > 0 && this.f24463g.width() > 0 && this.f24463g.height() > 0;
    }

    /* renamed from: a */
    public void m17332a(int i) {
        if (this.f24466j != i) {
            this.f24466j = i;
            m17293m();
        }
    }

    /* renamed from: d */
    public int m17308d() {
        return this.f24466j;
    }

    /* renamed from: b */
    public void m17318b(int i) {
        if (this.f24467k != i) {
            this.f24467k = i;
            m17293m();
        }
    }

    /* renamed from: e */
    public int m17305e() {
        return this.f24467k;
    }

    /* renamed from: c */
    public void m17310c(int i) {
        TintTypedArray a = TintTypedArray.m42710a(this.f24460d.getContext(), i, C0060R.styleable.TextAppearance);
        if (a.m42686j(C0060R.styleable.TextAppearance_android_textColor)) {
            this.f24471o = a.m42690g(C0060R.styleable.TextAppearance_android_textColor);
        }
        if (a.m42686j(C0060R.styleable.TextAppearance_android_textSize)) {
            this.f24469m = a.m42695e(C0060R.styleable.TextAppearance_android_textSize, (int) this.f24469m);
        }
        this.f24455R = a.m42716a(C0060R.styleable.TextAppearance_android_shadowColor, 0);
        this.f24453P = a.m42717a(C0060R.styleable.TextAppearance_android_shadowDx, 0.0f);
        this.f24454Q = a.m42717a(C0060R.styleable.TextAppearance_android_shadowDy, 0.0f);
        this.f24452O = a.m42717a(C0060R.styleable.TextAppearance_android_shadowRadius, 0.0f);
        a.m42694f();
        if (Build.VERSION.SDK_INT >= 16) {
            this.f24478v = m17303e(i);
        }
        m17293m();
    }

    /* renamed from: d */
    public void m17306d(int i) {
        TintTypedArray a = TintTypedArray.m42710a(this.f24460d.getContext(), i, C0060R.styleable.TextAppearance);
        if (a.m42686j(C0060R.styleable.TextAppearance_android_textColor)) {
            this.f24470n = a.m42690g(C0060R.styleable.TextAppearance_android_textColor);
        }
        if (a.m42686j(C0060R.styleable.TextAppearance_android_textSize)) {
            this.f24468l = a.m42695e(C0060R.styleable.TextAppearance_android_textSize, (int) this.f24468l);
        }
        this.f24459V = a.m42716a(C0060R.styleable.TextAppearance_android_shadowColor, 0);
        this.f24457T = a.m42717a(C0060R.styleable.TextAppearance_android_shadowDx, 0.0f);
        this.f24458U = a.m42717a(C0060R.styleable.TextAppearance_android_shadowDy, 0.0f);
        this.f24456S = a.m42717a(C0060R.styleable.TextAppearance_android_shadowRadius, 0.0f);
        a.m42694f();
        if (Build.VERSION.SDK_INT >= 16) {
            this.f24479w = m17303e(i);
        }
        m17293m();
    }

    /* renamed from: e */
    private Typeface m17303e(int i) {
        TypedArray obtainStyledAttributes = this.f24460d.getContext().obtainStyledAttributes(i, new int[]{16843692});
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
    public void m17324a(Typeface typeface) {
        if (this.f24478v != typeface) {
            this.f24478v = typeface;
            m17293m();
        }
    }

    /* renamed from: b */
    public void m17314b(Typeface typeface) {
        if (this.f24479w != typeface) {
            this.f24479w = typeface;
            m17293m();
        }
    }

    /* renamed from: c */
    public void m17309c(Typeface typeface) {
        this.f24479w = typeface;
        this.f24478v = typeface;
        m17293m();
    }

    /* renamed from: f */
    public Typeface m17302f() {
        Typeface typeface = this.f24478v;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: g */
    public Typeface m17300g() {
        Typeface typeface = this.f24479w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: c */
    public void m17311c(float f) {
        float a = MathUtils.m39565a(f, 0.0f, 1.0f);
        if (a != this.f24462f) {
            this.f24462f = a;
            m17289q();
        }
    }

    /* renamed from: a */
    public final boolean m17321a(int[] iArr) {
        this.f24446I = iArr;
        if (!m17298h()) {
            return false;
        }
        m17293m();
        return true;
    }

    /* renamed from: h */
    public final boolean m17298h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f24471o;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f24470n) != null && colorStateList.isStateful());
    }

    /* renamed from: i */
    public float m17297i() {
        return this.f24462f;
    }

    /* renamed from: j */
    public float m17296j() {
        return this.f24469m;
    }

    /* renamed from: k */
    public float m17295k() {
        return this.f24468l;
    }

    /* renamed from: q */
    private void m17289q() {
        m17307d(this.f24462f);
    }

    /* renamed from: d */
    private void m17307d(float f) {
        m17304e(f);
        this.f24476t = m17333a(this.f24474r, this.f24475s, f, this.f24450M);
        this.f24477u = m17333a(this.f24472p, this.f24473q, f, this.f24450M);
        m17301f(m17333a(this.f24468l, this.f24469m, f, this.f24451N));
        if (this.f24471o != this.f24470n) {
            this.f24448K.setColor(m17331a(m17288r(), m17294l(), f));
        } else {
            this.f24448K.setColor(m17294l());
        }
        this.f24448K.setShadowLayer(m17333a(this.f24456S, this.f24452O, f, (TimeInterpolator) null), m17333a(this.f24457T, this.f24453P, f, (TimeInterpolator) null), m17333a(this.f24458U, this.f24454Q, f, (TimeInterpolator) null), m17331a(this.f24459V, this.f24455R, f));
        ViewCompat.m38979h(this.f24460d);
    }

    @ColorInt
    /* renamed from: r */
    private int m17288r() {
        int[] iArr = this.f24446I;
        if (iArr != null) {
            return this.f24470n.getColorForState(iArr, 0);
        }
        return this.f24470n.getDefaultColor();
    }

    @ColorInt
    @VisibleForTesting
    /* renamed from: l */
    public int m17294l() {
        int[] iArr = this.f24446I;
        if (iArr != null) {
            return this.f24471o.getColorForState(iArr, 0);
        }
        return this.f24471o.getDefaultColor();
    }

    /* renamed from: s */
    private void m17287s() {
        float f = this.f24445H;
        m17299g(this.f24469m);
        CharSequence charSequence = this.f24482z;
        float f2 = 0.0f;
        float measureText = charSequence != null ? this.f24448K.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        int a = GravityCompat.m38406a(this.f24467k, this.f24438A ? 1 : 0);
        int i = a & 112;
        if (i == 48) {
            this.f24473q = this.f24464h.top - this.f24448K.ascent();
        } else if (i != 80) {
            this.f24473q = this.f24464h.centerY() + (((this.f24448K.descent() - this.f24448K.ascent()) / 2.0f) - this.f24448K.descent());
        } else {
            this.f24473q = this.f24464h.bottom;
        }
        int i2 = a & GravityCompat.f5499d;
        if (i2 == 1) {
            this.f24475s = this.f24464h.centerX() - (measureText / 2.0f);
        } else if (i2 != 5) {
            this.f24475s = this.f24464h.left;
        } else {
            this.f24475s = this.f24464h.right - measureText;
        }
        m17299g(this.f24468l);
        CharSequence charSequence2 = this.f24482z;
        if (charSequence2 != null) {
            f2 = this.f24448K.measureText(charSequence2, 0, charSequence2.length());
        }
        int a2 = GravityCompat.m38406a(this.f24466j, this.f24438A ? 1 : 0);
        int i3 = a2 & 112;
        if (i3 == 48) {
            this.f24472p = this.f24463g.top - this.f24448K.ascent();
        } else if (i3 != 80) {
            this.f24472p = this.f24463g.centerY() + (((this.f24448K.descent() - this.f24448K.ascent()) / 2.0f) - this.f24448K.descent());
        } else {
            this.f24472p = this.f24463g.bottom;
        }
        int i4 = a2 & GravityCompat.f5499d;
        if (i4 == 1) {
            this.f24474r = this.f24463g.centerX() - (f2 / 2.0f);
        } else if (i4 != 5) {
            this.f24474r = this.f24463g.left;
        } else {
            this.f24474r = this.f24463g.right - f2;
        }
        m17285u();
        m17301f(f);
    }

    /* renamed from: e */
    private void m17304e(float f) {
        this.f24465i.left = m17333a(this.f24463g.left, this.f24464h.left, f, this.f24450M);
        this.f24465i.top = m17333a(this.f24472p, this.f24473q, f, this.f24450M);
        this.f24465i.right = m17333a(this.f24463g.right, this.f24464h.right, f, this.f24450M);
        this.f24465i.bottom = m17333a(this.f24463g.bottom, this.f24464h.bottom, f, this.f24450M);
    }

    /* renamed from: a */
    public void m17327a(Canvas canvas) {
        float f;
        int save = canvas.save();
        if (this.f24482z != null && this.f24461e) {
            float f2 = this.f24476t;
            float f3 = this.f24477u;
            boolean z = this.f24439B && this.f24440C != null;
            if (z) {
                f = this.f24442E * this.f24444G;
                float f4 = this.f24443F;
            } else {
                f = this.f24448K.ascent() * this.f24444G;
                this.f24448K.descent();
                float f5 = this.f24444G;
            }
            float f6 = z ? f3 + f : f3;
            float f7 = this.f24444G;
            if (f7 != 1.0f) {
                canvas.scale(f7, f7, f2, f6);
            }
            if (z) {
                canvas.drawBitmap(this.f24440C, f2, f6, this.f24441D);
            } else {
                CharSequence charSequence = this.f24482z;
                canvas.drawText(charSequence, 0, charSequence.length(), f2, f6, this.f24448K);
            }
        }
        canvas.restoreToCount(save);
    }

    /* renamed from: b */
    private boolean m17313b(CharSequence charSequence) {
        boolean z = true;
        if (ViewCompat.m38953p(this.f24460d) != 1) {
            z = false;
        }
        return (z ? TextDirectionHeuristicsCompat.f5092d : TextDirectionHeuristicsCompat.f5091c).mo39151a(charSequence, 0, charSequence.length());
    }

    /* renamed from: f */
    private void m17301f(float f) {
        m17299g(f);
        this.f24439B = f24435a && this.f24444G != 1.0f;
        if (this.f24439B) {
            m17286t();
        }
        ViewCompat.m38979h(this.f24460d);
    }

    /* renamed from: g */
    private void m17299g(float f) {
        boolean z;
        float f2;
        if (this.f24481y != null) {
            float width = this.f24464h.width();
            float width2 = this.f24463g.width();
            boolean z2 = true;
            if (m17334a(f, this.f24469m)) {
                float f3 = this.f24469m;
                this.f24444G = 1.0f;
                Typeface typeface = this.f24480x;
                Typeface typeface2 = this.f24478v;
                if (typeface != typeface2) {
                    this.f24480x = typeface2;
                    z = true;
                } else {
                    z = false;
                }
                f2 = f3;
            } else {
                f2 = this.f24468l;
                Typeface typeface3 = this.f24480x;
                Typeface typeface4 = this.f24479w;
                if (typeface3 != typeface4) {
                    this.f24480x = typeface4;
                    z = true;
                } else {
                    z = false;
                }
                if (m17334a(f, this.f24468l)) {
                    this.f24444G = 1.0f;
                } else {
                    this.f24444G = f / this.f24468l;
                }
                float f4 = this.f24469m / this.f24468l;
                width = width2 * f4 > width ? Math.min(width / f4, width2) : width2;
            }
            if (width > 0.0f) {
                z = this.f24445H != f2 || this.f24447J || z;
                this.f24445H = f2;
                this.f24447J = false;
            }
            if (this.f24482z == null || z) {
                this.f24448K.setTextSize(this.f24445H);
                this.f24448K.setTypeface(this.f24480x);
                TextPaint textPaint = this.f24448K;
                if (this.f24444G == 1.0f) {
                    z2 = false;
                }
                textPaint.setLinearText(z2);
                CharSequence ellipsize = TextUtils.ellipsize(this.f24481y, this.f24448K, width, TextUtils.TruncateAt.END);
                if (!TextUtils.equals(ellipsize, this.f24482z)) {
                    this.f24482z = ellipsize;
                    this.f24438A = m17313b(this.f24482z);
                }
            }
        }
    }

    /* renamed from: t */
    private void m17286t() {
        if (this.f24440C == null && !this.f24463g.isEmpty() && !TextUtils.isEmpty(this.f24482z)) {
            m17307d(0.0f);
            this.f24442E = this.f24448K.ascent();
            this.f24443F = this.f24448K.descent();
            TextPaint textPaint = this.f24448K;
            CharSequence charSequence = this.f24482z;
            int round = Math.round(textPaint.measureText(charSequence, 0, charSequence.length()));
            int round2 = Math.round(this.f24443F - this.f24442E);
            if (round > 0 && round2 > 0) {
                this.f24440C = Bitmap.createBitmap(round, round2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(this.f24440C);
                CharSequence charSequence2 = this.f24482z;
                canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, round2 - this.f24448K.descent(), this.f24448K);
                if (this.f24441D == null) {
                    this.f24441D = new Paint(3);
                }
            }
        }
    }

    /* renamed from: m */
    public void m17293m() {
        if (this.f24460d.getHeight() > 0 && this.f24460d.getWidth() > 0) {
            m17287s();
            m17289q();
        }
    }

    /* renamed from: a */
    public void m17322a(CharSequence charSequence) {
        if (charSequence == null || !charSequence.equals(this.f24481y)) {
            this.f24481y = charSequence;
            this.f24482z = null;
            m17285u();
            m17293m();
        }
    }

    /* renamed from: n */
    public CharSequence m17292n() {
        return this.f24481y;
    }

    /* renamed from: u */
    private void m17285u() {
        Bitmap bitmap = this.f24440C;
        if (bitmap != null) {
            bitmap.recycle();
            this.f24440C = null;
        }
    }

    /* renamed from: a */
    private static boolean m17334a(float f, float f2) {
        return Math.abs(f - f2) < 0.001f;
    }

    /* renamed from: o */
    public ColorStateList m17291o() {
        return this.f24470n;
    }

    /* renamed from: p */
    public ColorStateList m17290p() {
        return this.f24471o;
    }

    /* renamed from: a */
    private static int m17331a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    /* renamed from: a */
    private static float m17333a(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return C4213a.m18110a(f, f2, f3);
    }

    /* renamed from: a */
    private static boolean m17326a(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }
}
