package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.math.MathUtils;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.google.android.material.resources.CancelableFontCallback;
import com.google.android.material.resources.TextAppearance;

/* loaded from: classes.dex */
public final class CollapsingTextHelper {

    /* renamed from: a */
    public static final boolean f22952a;
    @NonNull

    /* renamed from: b */
    public static final Paint f22953b;

    /* renamed from: A */
    public Typeface f22954A;

    /* renamed from: B */
    public CancelableFontCallback f22955B;

    /* renamed from: C */
    public CancelableFontCallback f22956C;
    @Nullable

    /* renamed from: D */
    public CharSequence f22957D;
    @Nullable

    /* renamed from: E */
    public CharSequence f22958E;

    /* renamed from: F */
    public boolean f22959F;

    /* renamed from: H */
    public boolean f22961H;
    @Nullable

    /* renamed from: I */
    public Bitmap f22962I;

    /* renamed from: J */
    public Paint f22963J;

    /* renamed from: K */
    public float f22964K;

    /* renamed from: L */
    public float f22965L;

    /* renamed from: M */
    public int[] f22966M;

    /* renamed from: N */
    public boolean f22967N;

    /* renamed from: Q */
    public TimeInterpolator f22970Q;

    /* renamed from: R */
    public TimeInterpolator f22971R;

    /* renamed from: S */
    public float f22972S;

    /* renamed from: T */
    public float f22973T;

    /* renamed from: U */
    public float f22974U;

    /* renamed from: V */
    public ColorStateList f22975V;

    /* renamed from: W */
    public float f22976W;

    /* renamed from: X */
    public float f22977X;

    /* renamed from: Y */
    public float f22978Y;

    /* renamed from: Z */
    public ColorStateList f22979Z;

    /* renamed from: aa */
    public float f22980aa;

    /* renamed from: ba */
    public float f22981ba;

    /* renamed from: c */
    public final View f22982c;

    /* renamed from: ca */
    public StaticLayout f22983ca;

    /* renamed from: d */
    public boolean f22984d;

    /* renamed from: da */
    public float f22985da;

    /* renamed from: e */
    public float f22986e;

    /* renamed from: ea */
    public float f22987ea;

    /* renamed from: f */
    public boolean f22988f;

    /* renamed from: fa */
    public float f22989fa;

    /* renamed from: g */
    public float f22990g;

    /* renamed from: ga */
    public CharSequence f22991ga;

    /* renamed from: i */
    public int f22994i;

    /* renamed from: q */
    public ColorStateList f23005q;

    /* renamed from: r */
    public ColorStateList f23006r;

    /* renamed from: s */
    public float f23007s;

    /* renamed from: t */
    public float f23008t;

    /* renamed from: u */
    public float f23009u;

    /* renamed from: v */
    public float f23010v;

    /* renamed from: w */
    public float f23011w;

    /* renamed from: x */
    public float f23012x;

    /* renamed from: y */
    public Typeface f23013y;

    /* renamed from: z */
    public Typeface f23014z;

    /* renamed from: m */
    public int f23001m = 16;

    /* renamed from: n */
    public int f23002n = 16;

    /* renamed from: o */
    public float f23003o = 15.0f;

    /* renamed from: p */
    public float f23004p = 15.0f;

    /* renamed from: G */
    public boolean f22960G = true;

    /* renamed from: ha */
    public int f22993ha = 1;

    /* renamed from: ia */
    public float f22995ia = 0.0f;

    /* renamed from: ja */
    public float f22997ja = 1.0f;

    /* renamed from: ka */
    public int f22999ka = StaticLayoutBuilderCompat.f23078a;
    @NonNull

    /* renamed from: O */
    public final TextPaint f22968O = new TextPaint(129);
    @NonNull

    /* renamed from: P */
    public final TextPaint f22969P = new TextPaint(this.f22968O);
    @NonNull

    /* renamed from: k */
    public final Rect f22998k = new Rect();
    @NonNull

    /* renamed from: j */
    public final Rect f22996j = new Rect();
    @NonNull

    /* renamed from: l */
    public final RectF f23000l = new RectF();

    /* renamed from: h */
    public float f22992h = m20636c();

    static {
        f22952a = Build.VERSION.SDK_INT < 18;
        f22953b = null;
        Paint paint = f22953b;
        if (paint != null) {
            paint.setAntiAlias(true);
            f22953b.setColor(-65281);
        }
    }

    public CollapsingTextHelper(View view) {
        this.f22982c = view;
    }

    /* renamed from: A */
    public void m20673A() {
        m20637b(false);
    }

    /* renamed from: B */
    public final boolean m20672B() {
        return this.f22993ha > 1 && (!this.f22959F || this.f22988f) && !this.f22961H;
    }

    /* renamed from: a */
    public void m20661a(TimeInterpolator timeInterpolator) {
        this.f22970Q = timeInterpolator;
        m20673A();
    }

    /* renamed from: b */
    public void m20644b(TimeInterpolator timeInterpolator) {
        this.f22971R = timeInterpolator;
        m20673A();
    }

    /* renamed from: c */
    public void m20633c(ColorStateList colorStateList) {
        if (this.f23005q != colorStateList) {
            this.f23005q = colorStateList;
            m20673A();
        }
    }

    /* renamed from: d */
    public void m20628d(int i) {
        TextAppearance textAppearance = new TextAppearance(this.f22982c.getContext(), i);
        ColorStateList colorStateList = textAppearance.f23296a;
        if (colorStateList != null) {
            this.f23005q = colorStateList;
        }
        float f = textAppearance.f23309n;
        if (f != 0.0f) {
            this.f23003o = f;
        }
        ColorStateList colorStateList2 = textAppearance.f23299d;
        if (colorStateList2 != null) {
            this.f22979Z = colorStateList2;
        }
        this.f22977X = textAppearance.f23304i;
        this.f22978Y = textAppearance.f23305j;
        this.f22976W = textAppearance.f23306k;
        this.f22981ba = textAppearance.f23308m;
        CancelableFontCallback cancelableFontCallback = this.f22955B;
        if (cancelableFontCallback != null) {
            cancelableFontCallback.m20265a();
        }
        this.f22955B = new CancelableFontCallback(new CancelableFontCallback.ApplyFont() { // from class: com.google.android.material.internal.CollapsingTextHelper.2
            @Override // com.google.android.material.resources.CancelableFontCallback.ApplyFont
            /* renamed from: a */
            public void mo20263a(Typeface typeface) {
                CollapsingTextHelper.this.m20632c(typeface);
            }
        }, textAppearance.m20241b());
        textAppearance.m20246a(this.f22982c.getContext(), this.f22955B);
        m20673A();
    }

    /* renamed from: e */
    public void m20623e(int i) {
        if (this.f23001m != i) {
            this.f23001m = i;
            m20673A();
        }
    }

    /* renamed from: f */
    public final void m20620f(float f) {
        this.f22987ea = f;
        ViewCompat.m39662O(this.f22982c);
    }

    /* renamed from: g */
    public void m20617g(float f) {
        if (this.f23003o != f) {
            this.f23003o = f;
            m20673A();
        }
    }

    /* renamed from: h */
    public float m20615h() {
        m20653a(this.f22969P);
        return -this.f22969P.ascent();
    }

    /* renamed from: i */
    public void m20612i(float f) {
        this.f22990g = f;
        this.f22992h = m20636c();
    }

    @ColorInt
    /* renamed from: j */
    public int m20611j() {
        return m20660a(this.f23006r);
    }

    @ColorInt
    /* renamed from: k */
    public final int m20609k() {
        return m20660a(this.f23005q);
    }

    /* renamed from: l */
    public float m20607l() {
        m20639b(this.f22969P);
        return (-this.f22969P.ascent()) + this.f22969P.descent();
    }

    /* renamed from: m */
    public int m20605m() {
        return this.f23001m;
    }

    /* renamed from: n */
    public float m20604n() {
        m20639b(this.f22969P);
        return -this.f22969P.ascent();
    }

    /* renamed from: o */
    public Typeface m20603o() {
        Typeface typeface = this.f23014z;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: p */
    public float m20602p() {
        return this.f22986e;
    }

    /* renamed from: q */
    public float m20601q() {
        return this.f22992h;
    }

    /* renamed from: r */
    public int m20600r() {
        return this.f22999ka;
    }

    /* renamed from: s */
    public int m20599s() {
        StaticLayout staticLayout = this.f22983ca;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    /* renamed from: t */
    public float m20598t() {
        return this.f22983ca.getSpacingAdd();
    }

    /* renamed from: u */
    public float m20597u() {
        return this.f22983ca.getSpacingMultiplier();
    }

    /* renamed from: v */
    public int m20596v() {
        return this.f22993ha;
    }

    @Nullable
    /* renamed from: w */
    public CharSequence m20595w() {
        return this.f22957D;
    }

    /* renamed from: x */
    public final boolean m20594x() {
        return ViewCompat.m39591r(this.f22982c) == 1;
    }

    /* renamed from: y */
    public final boolean m20593y() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f23006r;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f23005q) != null && colorStateList.isStateful());
    }

    /* renamed from: z */
    public void m20592z() {
        this.f22984d = this.f22998k.width() > 0 && this.f22998k.height() > 0 && this.f22996j.width() > 0 && this.f22996j.height() > 0;
    }

    /* renamed from: j */
    public final void m20610j(float f) {
        m20635c(f);
        this.f22961H = f22952a && this.f22964K != 1.0f;
        if (this.f22961H) {
            m20625e();
        }
        ViewCompat.m39662O(this.f22982c);
    }

    /* renamed from: k */
    public void m20608k(float f) {
        this.f22995ia = f;
    }

    /* renamed from: a */
    public void m20662a(int i, int i2, int i3, int i4) {
        if (!m20656a(this.f22998k, i, i2, i3, i4)) {
            this.f22998k.set(i, i2, i3, i4);
            this.f22967N = true;
            m20592z();
        }
    }

    /* renamed from: b */
    public void m20643b(ColorStateList colorStateList) {
        if (this.f23006r != colorStateList) {
            this.f23006r = colorStateList;
            m20673A();
        }
    }

    /* renamed from: f */
    public void m20619f(int i) {
        this.f22999ka = i;
    }

    /* renamed from: h */
    public void m20614h(float f) {
        float a = MathUtils.m39903a(f, 0.0f, 1.0f);
        if (a != this.f22986e) {
            this.f22986e = a;
            m20648b();
        }
    }

    /* renamed from: i */
    public Typeface m20613i() {
        Typeface typeface = this.f23013y;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: l */
    public void m20606l(@FloatRange(from = 0.0d) float f) {
        this.f22997ja = f;
    }

    /* renamed from: c */
    public void m20634c(int i) {
        this.f22994i = i;
    }

    /* renamed from: e */
    public void m20622e(Typeface typeface) {
        boolean b = m20640b(typeface);
        boolean d = m20627d(typeface);
        if (b || d) {
            m20673A();
        }
    }

    /* renamed from: f */
    public ColorStateList m20621f() {
        return this.f23006r;
    }

    /* renamed from: g */
    public int m20618g() {
        return this.f23002n;
    }

    /* renamed from: c */
    public final float m20636c() {
        float f = this.f22990g;
        return f + ((1.0f - f) * 0.5f);
    }

    /* renamed from: g */
    public void m20616g(int i) {
        if (i != this.f22993ha) {
            this.f22993ha = i;
            m20630d();
            m20673A();
        }
    }

    /* renamed from: b */
    public void m20645b(int i, int i2, int i3, int i4) {
        if (!m20656a(this.f22996j, i, i2, i3, i4)) {
            this.f22996j.set(i, i2, i3, i4);
            this.f22967N = true;
            m20592z();
        }
    }

    /* renamed from: c */
    public void m20631c(boolean z) {
        this.f22988f = z;
    }

    /* renamed from: a */
    public void m20657a(@NonNull Rect rect) {
        m20662a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: c */
    public void m20632c(Typeface typeface) {
        if (m20627d(typeface)) {
            m20673A();
        }
    }

    /* renamed from: e */
    public final void m20624e(float f) {
        this.f22985da = f;
        ViewCompat.m39662O(this.f22982c);
    }

    /* renamed from: a */
    public void m20655a(@NonNull RectF rectF, int i, int i2) {
        this.f22959F = m20652a(this.f22957D);
        rectF.left = m20664a(i, i2);
        rectF.top = this.f22998k.top;
        rectF.right = m20641b(rectF, i, i2);
        rectF.bottom = this.f22998k.top + m20615h();
    }

    /* renamed from: c */
    public final void m20635c(float f) {
        m20667a(f, false);
    }

    /* renamed from: e */
    public final void m20625e() {
        if (this.f22962I == null && !this.f22996j.isEmpty() && !TextUtils.isEmpty(this.f22958E)) {
            m20647b(0.0f);
            int width = this.f22983ca.getWidth();
            int height = this.f22983ca.getHeight();
            if (width > 0 && height > 0) {
                this.f22962I = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                this.f22983ca.draw(new Canvas(this.f22962I));
                if (this.f22963J == null) {
                    this.f22963J = new Paint(3);
                }
            }
        }
    }

    /* renamed from: b */
    public void m20642b(@NonNull Rect rect) {
        m20645b(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: b */
    public final float m20641b(@NonNull RectF rectF, int i, int i2) {
        if (i2 == 17 || (i2 & 7) == 1) {
            return (i / 2.0f) + (m20671a() / 2.0f);
        }
        return ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) ? this.f22959F ? rectF.left + m20671a() : this.f22998k.right : this.f22959F ? this.f22998k.right : rectF.left + m20671a();
    }

    /* renamed from: a */
    public final float m20664a(int i, int i2) {
        if (i2 == 17 || (i2 & 7) == 1) {
            return (i / 2.0f) - (m20671a() / 2.0f);
        }
        return ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) ? this.f22959F ? this.f22998k.left : this.f22998k.right - m20671a() : this.f22959F ? this.f22998k.right - m20671a() : this.f22998k.left;
    }

    /* renamed from: b */
    public final void m20639b(@NonNull TextPaint textPaint) {
        textPaint.setTextSize(this.f23003o);
        textPaint.setTypeface(this.f23014z);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.f22981ba);
        }
    }

    /* renamed from: a */
    public float m20671a() {
        if (this.f22957D == null) {
            return 0.0f;
        }
        m20653a(this.f22969P);
        TextPaint textPaint = this.f22969P;
        CharSequence charSequence = this.f22957D;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: b */
    public void m20646b(int i) {
        if (this.f23002n != i) {
            this.f23002n = i;
            m20673A();
        }
    }

    /* renamed from: d */
    public final boolean m20627d(Typeface typeface) {
        CancelableFontCallback cancelableFontCallback = this.f22955B;
        if (cancelableFontCallback != null) {
            cancelableFontCallback.m20265a();
        }
        if (this.f23014z == typeface) {
            return false;
        }
        this.f23014z = typeface;
        return true;
    }

    /* renamed from: a */
    public final void m20653a(@NonNull TextPaint textPaint) {
        textPaint.setTextSize(this.f23004p);
        textPaint.setTypeface(this.f23013y);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.f22980aa);
        }
    }

    /* renamed from: b */
    public final boolean m20640b(Typeface typeface) {
        CancelableFontCallback cancelableFontCallback = this.f22956C;
        if (cancelableFontCallback != null) {
            cancelableFontCallback.m20265a();
        }
        if (this.f23013y == typeface) {
            return false;
        }
        this.f23013y = typeface;
        return true;
    }

    /* renamed from: d */
    public void m20626d(boolean z) {
        this.f22960G = z;
    }

    /* renamed from: a */
    public void m20666a(int i) {
        TextAppearance textAppearance = new TextAppearance(this.f22982c.getContext(), i);
        ColorStateList colorStateList = textAppearance.f23296a;
        if (colorStateList != null) {
            this.f23006r = colorStateList;
        }
        float f = textAppearance.f23309n;
        if (f != 0.0f) {
            this.f23004p = f;
        }
        ColorStateList colorStateList2 = textAppearance.f23299d;
        if (colorStateList2 != null) {
            this.f22975V = colorStateList2;
        }
        this.f22973T = textAppearance.f23304i;
        this.f22974U = textAppearance.f23305j;
        this.f22972S = textAppearance.f23306k;
        this.f22980aa = textAppearance.f23308m;
        CancelableFontCallback cancelableFontCallback = this.f22956C;
        if (cancelableFontCallback != null) {
            cancelableFontCallback.m20265a();
        }
        this.f22956C = new CancelableFontCallback(new CancelableFontCallback.ApplyFont() { // from class: com.google.android.material.internal.CollapsingTextHelper.1
            @Override // com.google.android.material.resources.CancelableFontCallback.ApplyFont
            /* renamed from: a */
            public void mo20263a(Typeface typeface) {
                CollapsingTextHelper.this.m20654a(typeface);
            }
        }, textAppearance.m20241b());
        textAppearance.m20246a(this.f22982c.getContext(), this.f22956C);
        m20673A();
    }

    /* renamed from: d */
    public final void m20629d(float f) {
        if (this.f22988f) {
            this.f23000l.set(f < this.f22992h ? this.f22996j : this.f22998k);
            return;
        }
        this.f23000l.left = m20668a(this.f22996j.left, this.f22998k.left, f, this.f22970Q);
        this.f23000l.top = m20668a(this.f23007s, this.f23008t, f, this.f22970Q);
        this.f23000l.right = m20668a(this.f22996j.right, this.f22998k.right, f, this.f22970Q);
        this.f23000l.bottom = m20668a(this.f22996j.bottom, this.f22998k.bottom, f, this.f22970Q);
    }

    /* renamed from: b */
    public final void m20648b() {
        m20647b(this.f22986e);
    }

    /* renamed from: b */
    public final void m20647b(float f) {
        float f2;
        m20629d(f);
        if (!this.f22988f) {
            this.f23011w = m20668a(this.f23009u, this.f23010v, f, this.f22970Q);
            this.f23012x = m20668a(this.f23007s, this.f23008t, f, this.f22970Q);
            m20610j(m20668a(this.f23003o, this.f23004p, f, this.f22971R));
            f2 = f;
        } else if (f < this.f22992h) {
            this.f23011w = this.f23009u;
            this.f23012x = this.f23007s;
            m20610j(this.f23003o);
            f2 = 0.0f;
        } else {
            this.f23011w = this.f23010v;
            this.f23012x = this.f23008t - Math.max(0, this.f22994i);
            m20610j(this.f23004p);
            f2 = 1.0f;
        }
        m20624e(1.0f - m20668a(0.0f, 1.0f, 1.0f - f, AnimationUtils.f22133b));
        m20620f(m20668a(1.0f, 0.0f, f, AnimationUtils.f22133b));
        if (this.f23006r != this.f23005q) {
            this.f22968O.setColor(m20663a(m20609k(), m20611j(), f2));
        } else {
            this.f22968O.setColor(m20611j());
        }
        if (Build.VERSION.SDK_INT >= 21) {
            float f3 = this.f22980aa;
            float f4 = this.f22981ba;
            if (f3 != f4) {
                this.f22968O.setLetterSpacing(m20668a(f4, f3, f, AnimationUtils.f22133b));
            } else {
                this.f22968O.setLetterSpacing(f3);
            }
        }
        this.f22968O.setShadowLayer(m20668a(this.f22976W, this.f22972S, f, (TimeInterpolator) null), m20668a(this.f22977X, this.f22973T, f, (TimeInterpolator) null), m20668a(this.f22978Y, this.f22974U, f, (TimeInterpolator) null), m20663a(m20660a(this.f22979Z), m20660a(this.f22975V), f));
        if (this.f22988f) {
            this.f22968O.setAlpha((int) (m20670a(f) * 255.0f));
        }
        ViewCompat.m39662O(this.f22982c);
    }

    /* renamed from: d */
    public final void m20630d() {
        Bitmap bitmap = this.f22962I;
        if (bitmap != null) {
            bitmap.recycle();
            this.f22962I = null;
        }
    }

    /* renamed from: a */
    public void m20654a(Typeface typeface) {
        if (m20640b(typeface)) {
            m20673A();
        }
    }

    /* renamed from: a */
    public final boolean m20649a(int[] iArr) {
        this.f22966M = iArr;
        if (!m20593y()) {
            return false;
        }
        m20673A();
        return true;
    }

    /* renamed from: a */
    public final float m20670a(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        float f2 = this.f22992h;
        if (f <= f2) {
            return AnimationUtils.m21829a(1.0f, 0.0f, this.f22990g, f2, f);
        }
        return AnimationUtils.m21829a(0.0f, 1.0f, f2, 1.0f, f);
    }

    @ColorInt
    /* renamed from: a */
    public final int m20660a(@Nullable ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f22966M;
        if (iArr != null) {
            return colorStateList.getColorForState(iArr, 0);
        }
        return colorStateList.getDefaultColor();
    }

    /* renamed from: a */
    public final void m20650a(boolean z) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        float f = this.f22965L;
        m20667a(this.f23004p, z);
        CharSequence charSequence = this.f22958E;
        if (!(charSequence == null || (staticLayout2 = this.f22983ca) == null)) {
            this.f22991ga = TextUtils.ellipsize(charSequence, this.f22968O, staticLayout2.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.f22991ga;
        float f2 = 0.0f;
        float measureText = charSequence2 != null ? this.f22968O.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int a = GravityCompat.m39734a(this.f23002n, this.f22959F ? 1 : 0);
        int i = a & 112;
        if (i == 48) {
            this.f23008t = this.f22998k.top;
        } else if (i != 80) {
            this.f23008t = this.f22998k.centerY() - ((this.f22968O.descent() - this.f22968O.ascent()) / 2.0f);
        } else {
            this.f23008t = this.f22998k.bottom + this.f22968O.ascent();
        }
        int i2 = a & 8388615;
        if (i2 == 1) {
            this.f23010v = this.f22998k.centerX() - (measureText / 2.0f);
        } else if (i2 != 5) {
            this.f23010v = this.f22998k.left;
        } else {
            this.f23010v = this.f22998k.right - measureText;
        }
        m20667a(this.f23003o, z);
        float height = this.f22983ca != null ? staticLayout.getHeight() : 0.0f;
        CharSequence charSequence3 = this.f22958E;
        float measureText2 = charSequence3 != null ? this.f22968O.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        StaticLayout staticLayout3 = this.f22983ca;
        if (staticLayout3 != null && this.f22993ha > 1) {
            measureText2 = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.f22983ca;
        if (staticLayout4 != null) {
            f2 = this.f22993ha > 1 ? staticLayout4.getLineStart(0) : staticLayout4.getLineLeft(0);
        }
        this.f22989fa = f2;
        int a2 = GravityCompat.m39734a(this.f23001m, this.f22959F ? 1 : 0);
        int i3 = a2 & 112;
        if (i3 == 48) {
            this.f23007s = this.f22996j.top;
        } else if (i3 != 80) {
            this.f23007s = this.f22996j.centerY() - (height / 2.0f);
        } else {
            this.f23007s = (this.f22996j.bottom - height) + this.f22968O.descent();
        }
        int i4 = a2 & 8388615;
        if (i4 == 1) {
            this.f23009u = this.f22996j.centerX() - (measureText2 / 2.0f);
        } else if (i4 != 5) {
            this.f23009u = this.f22996j.left;
        } else {
            this.f23009u = this.f22996j.right - measureText2;
        }
        m20630d();
        m20610j(f);
    }

    /* renamed from: b */
    public void m20637b(boolean z) {
        if ((this.f22982c.getHeight() > 0 && this.f22982c.getWidth() > 0) || z) {
            m20650a(z);
            m20648b();
        }
    }

    /* renamed from: b */
    public void m20638b(@Nullable CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f22957D, charSequence)) {
            this.f22957D = charSequence;
            this.f22958E = null;
            m20630d();
            m20673A();
        }
    }

    /* renamed from: a */
    public void m20659a(@NonNull Canvas canvas) {
        int save = canvas.save();
        if (this.f22958E != null && this.f22984d) {
            boolean z = true;
            float lineStart = (this.f23011w + (this.f22993ha > 1 ? this.f22983ca.getLineStart(0) : this.f22983ca.getLineLeft(0))) - (this.f22989fa * 2.0f);
            this.f22968O.setTextSize(this.f22965L);
            float f = this.f23011w;
            float f2 = this.f23012x;
            if (!this.f22961H || this.f22962I == null) {
                z = false;
            }
            float f3 = this.f22964K;
            if (f3 != 1.0f && !this.f22988f) {
                canvas.scale(f3, f3, f, f2);
            }
            if (z) {
                canvas.drawBitmap(this.f22962I, f, f2, this.f22963J);
                canvas.restoreToCount(save);
                return;
            }
            if (!m20672B() || (this.f22988f && this.f22986e <= this.f22992h)) {
                canvas.translate(f, f2);
                this.f22983ca.draw(canvas);
            } else {
                m20658a(canvas, lineStart, f2);
            }
            canvas.restoreToCount(save);
        }
    }

    /* renamed from: a */
    public final void m20658a(@NonNull Canvas canvas, float f, float f2) {
        int alpha = this.f22968O.getAlpha();
        canvas.translate(f, f2);
        float f3 = alpha;
        this.f22968O.setAlpha((int) (this.f22987ea * f3));
        this.f22983ca.draw(canvas);
        this.f22968O.setAlpha((int) (this.f22985da * f3));
        int lineBaseline = this.f22983ca.getLineBaseline(0);
        CharSequence charSequence = this.f22991ga;
        float f4 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f4, this.f22968O);
        if (!this.f22988f) {
            String trim = this.f22991ga.toString().trim();
            if (trim.endsWith("…")) {
                trim = trim.substring(0, trim.length() - 1);
            }
            String str = trim;
            this.f22968O.setAlpha(alpha);
            canvas.drawText(str, 0, Math.min(this.f22983ca.getLineEnd(0), str.length()), 0.0f, f4, (Paint) this.f22968O);
        }
    }

    /* renamed from: a */
    public final boolean m20652a(@NonNull CharSequence charSequence) {
        boolean x = m20594x();
        return this.f22960G ? m20651a(charSequence, x) : x;
    }

    /* renamed from: a */
    public final boolean m20651a(@NonNull CharSequence charSequence, boolean z) {
        return (z ? TextDirectionHeuristicsCompat.f3489d : TextDirectionHeuristicsCompat.f3488c).isRtl(charSequence, 0, charSequence.length());
    }

    /* renamed from: a */
    public final void m20667a(float f, boolean z) {
        boolean z2;
        float f2;
        boolean z3;
        if (this.f22957D != null) {
            float width = this.f22998k.width();
            float width2 = this.f22996j.width();
            boolean z4 = false;
            int i = 1;
            if (m20669a(f, this.f23004p)) {
                float f3 = this.f23004p;
                this.f22964K = 1.0f;
                Typeface typeface = this.f22954A;
                Typeface typeface2 = this.f23013y;
                if (typeface != typeface2) {
                    this.f22954A = typeface2;
                    z3 = true;
                } else {
                    z3 = false;
                }
                f2 = f3;
                z2 = z3;
            } else {
                f2 = this.f23003o;
                Typeface typeface3 = this.f22954A;
                Typeface typeface4 = this.f23014z;
                if (typeface3 != typeface4) {
                    this.f22954A = typeface4;
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (m20669a(f, this.f23003o)) {
                    this.f22964K = 1.0f;
                } else {
                    this.f22964K = f / this.f23003o;
                }
                float f4 = this.f23004p / this.f23003o;
                width = (!z && width2 * f4 > width) ? Math.min(width / f4, width2) : width2;
            }
            if (width > 0.0f) {
                z2 = this.f22965L != f2 || this.f22967N || z2;
                this.f22965L = f2;
                this.f22967N = false;
            }
            if (this.f22958E == null || z2) {
                this.f22968O.setTextSize(this.f22965L);
                this.f22968O.setTypeface(this.f22954A);
                TextPaint textPaint = this.f22968O;
                if (this.f22964K != 1.0f) {
                    z4 = true;
                }
                textPaint.setLinearText(z4);
                this.f22959F = m20652a(this.f22957D);
                if (m20672B()) {
                    i = this.f22993ha;
                }
                this.f22983ca = m20665a(i, width, this.f22959F);
                this.f22958E = this.f22983ca.getText();
            }
        }
    }

    /* renamed from: a */
    public final StaticLayout m20665a(int i, float f, boolean z) {
        StaticLayout staticLayout;
        try {
            staticLayout = StaticLayoutBuilderCompat.m20520a(this.f22957D, this.f22968O, (int) f).m20521a(TextUtils.TruncateAt.END).m20516b(z).m20522a(Layout.Alignment.ALIGN_NORMAL).m20519a(false).m20517b(i).m20524a(this.f22995ia, this.f22997ja).m20523a(this.f22999ka).m20525a();
        } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException e) {
            Log.e("CollapsingTextHelper", e.getCause().getMessage(), e);
            staticLayout = null;
        }
        Preconditions.m39784a(staticLayout);
        return staticLayout;
    }

    /* renamed from: a */
    public static boolean m20669a(float f, float f2) {
        return Math.abs(f - f2) < 0.001f;
    }

    /* renamed from: a */
    public static int m20663a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    /* renamed from: a */
    public static float m20668a(float f, float f2, float f3, @Nullable TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return AnimationUtils.m21830a(f, f2, f3);
    }

    /* renamed from: a */
    public static boolean m20656a(@NonNull Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }
}
