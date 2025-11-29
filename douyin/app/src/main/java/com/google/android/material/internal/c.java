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
import androidx.appcompat.R;
import androidx.appcompat.widget.f0;
import androidx.core.f.a;
import androidx.core.h.f;
import androidx.core.view.ViewCompat;
import androidx.core.view.h;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;

/* compiled from: CollapsingTextHelper.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public final class c {
    private static final boolean T;
    private static final boolean U = false;
    private static final Paint V;
    private Paint A;
    private float B;
    private float C;
    private float D;
    private float E;
    private int[] F;
    private boolean G;
    private TimeInterpolator J;
    private TimeInterpolator K;
    private float L;
    private float M;
    private float N;
    private int O;
    private float P;
    private float Q;
    private float R;
    private int S;

    /* renamed from: a  reason: collision with root package name */
    private final View f6906a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f6907b;

    /* renamed from: c  reason: collision with root package name */
    private float f6908c;
    private ColorStateList k;
    private ColorStateList l;
    private float m;
    private float n;
    private float o;
    private float p;
    private float q;
    private float r;
    private Typeface s;
    private Typeface t;
    private Typeface u;
    private CharSequence v;
    private CharSequence w;
    private boolean x;
    private boolean y;
    private Bitmap z;
    private int g = 16;
    private int h = 16;
    private float i = 15.0f;
    private float j = 15.0f;
    private final TextPaint H = new TextPaint((int) TsExtractor.x);
    private final TextPaint I = new TextPaint(this.H);
    private final Rect e = new Rect();

    /* renamed from: d  reason: collision with root package name */
    private final Rect f6909d = new Rect();
    private final RectF f = new RectF();

    static {
        T = Build.VERSION.SDK_INT < 18;
        V = null;
        Paint paint = V;
        if (paint != null) {
            paint.setAntiAlias(true);
            V.setColor(-65281);
        }
    }

    public c(View view) {
        this.f6906a = view;
    }

    private Typeface e(int i) {
        TypedArray obtainStyledAttributes = this.f6906a.getContext().obtainStyledAttributes(i, new int[]{16843692});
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

    private void q() {
        float f = this.E;
        e(this.j);
        CharSequence charSequence = this.w;
        float f2 = 0.0f;
        float measureText = charSequence != null ? this.H.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        int a2 = h.a(this.h, this.x ? 1 : 0);
        int i = a2 & 112;
        if (i == 48) {
            this.n = this.e.top - this.H.ascent();
        } else if (i != 80) {
            this.n = this.e.centerY() + (((this.H.descent() - this.H.ascent()) / 2.0f) - this.H.descent());
        } else {
            this.n = this.e.bottom;
        }
        int i2 = a2 & h.f1107d;
        if (i2 == 1) {
            this.p = this.e.centerX() - (measureText / 2.0f);
        } else if (i2 != 5) {
            this.p = this.e.left;
        } else {
            this.p = this.e.right - measureText;
        }
        e(this.i);
        CharSequence charSequence2 = this.w;
        if (charSequence2 != null) {
            f2 = this.H.measureText(charSequence2, 0, charSequence2.length());
        }
        int a3 = h.a(this.g, this.x ? 1 : 0);
        int i3 = a3 & 112;
        if (i3 == 48) {
            this.m = this.f6909d.top - this.H.ascent();
        } else if (i3 != 80) {
            this.m = this.f6909d.centerY() + (((this.H.descent() - this.H.ascent()) / 2.0f) - this.H.descent());
        } else {
            this.m = this.f6909d.bottom;
        }
        int i4 = a3 & h.f1107d;
        if (i4 == 1) {
            this.o = this.f6909d.centerX() - (f2 / 2.0f);
        } else if (i4 != 5) {
            this.o = this.f6909d.left;
        } else {
            this.o = this.f6909d.right - f2;
        }
        s();
        g(f);
    }

    private void r() {
        d(this.f6908c);
    }

    private void s() {
        Bitmap bitmap = this.z;
        if (bitmap != null) {
            bitmap.recycle();
            this.z = null;
        }
    }

    private void t() {
        if (this.z == null && !this.f6909d.isEmpty() && !TextUtils.isEmpty(this.w)) {
            d(0.0f);
            this.B = this.H.ascent();
            this.C = this.H.descent();
            TextPaint textPaint = this.H;
            CharSequence charSequence = this.w;
            int round = Math.round(textPaint.measureText(charSequence, 0, charSequence.length()));
            int round2 = Math.round(this.C - this.B);
            if (round > 0 && round2 > 0) {
                this.z = Bitmap.createBitmap(round, round2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(this.z);
                CharSequence charSequence2 = this.w;
                canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, round2 - this.H.descent(), this.H);
                if (this.A == null) {
                    this.A = new Paint(3);
                }
            }
        }
    }

    @ColorInt
    private int u() {
        int[] iArr = this.F;
        if (iArr != null) {
            return this.k.getColorForState(iArr, 0);
        }
        return this.k.getDefaultColor();
    }

    public void a(TimeInterpolator timeInterpolator) {
        this.J = timeInterpolator;
        p();
    }

    public void b(TimeInterpolator timeInterpolator) {
        this.K = timeInterpolator;
        p();
    }

    public int c() {
        return this.h;
    }

    public float d() {
        a(this.I);
        return -this.I.ascent();
    }

    public Typeface f() {
        Typeface typeface = this.s;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    @ColorInt
    @VisibleForTesting
    public int g() {
        int[] iArr = this.F;
        if (iArr != null) {
            return this.l.getColorForState(iArr, 0);
        }
        return this.l.getDefaultColor();
    }

    public ColorStateList h() {
        return this.k;
    }

    public int i() {
        return this.g;
    }

    public float j() {
        return this.i;
    }

    public Typeface k() {
        Typeface typeface = this.t;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public float l() {
        return this.f6908c;
    }

    public CharSequence m() {
        return this.v;
    }

    public final boolean n() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.l;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.k) != null && colorStateList.isStateful());
    }

    void o() {
        this.f6907b = this.e.width() > 0 && this.e.height() > 0 && this.f6909d.width() > 0 && this.f6909d.height() > 0;
    }

    public void p() {
        if (this.f6906a.getHeight() > 0 && this.f6906a.getWidth() > 0) {
            q();
            r();
        }
    }

    private void f(float f) {
        this.f.left = a(this.f6909d.left, this.e.left, f, this.J);
        this.f.top = a(this.m, this.n, f, this.J);
        this.f.right = a(this.f6909d.right, this.e.right, f, this.J);
        this.f.bottom = a(this.f6909d.bottom, this.e.bottom, f, this.J);
    }

    public void c(int i) {
        f0 a2 = f0.a(this.f6906a.getContext(), i, R.styleable.TextAppearance);
        if (a2.j(R.styleable.TextAppearance_android_textColor)) {
            this.k = a2.a(R.styleable.TextAppearance_android_textColor);
        }
        if (a2.j(R.styleable.TextAppearance_android_textSize)) {
            this.i = a2.c(R.styleable.TextAppearance_android_textSize, (int) this.i);
        }
        this.S = a2.d(R.styleable.TextAppearance_android_shadowColor, 0);
        this.Q = a2.b(R.styleable.TextAppearance_android_shadowDx, 0.0f);
        this.R = a2.b(R.styleable.TextAppearance_android_shadowDy, 0.0f);
        this.P = a2.b(R.styleable.TextAppearance_android_shadowRadius, 0.0f);
        a2.g();
        if (Build.VERSION.SDK_INT >= 16) {
            this.t = e(i);
        }
        p();
    }

    public void a(float f) {
        if (this.j != f) {
            this.j = f;
            p();
        }
    }

    public void b(float f) {
        if (this.i != f) {
            this.i = f;
            p();
        }
    }

    public void d(int i) {
        if (this.g != i) {
            this.g = i;
            p();
        }
    }

    private void g(float f) {
        e(f);
        this.y = T && this.D != 1.0f;
        if (this.y) {
            t();
        }
        ViewCompat.x0(this.f6906a);
    }

    private void d(float f) {
        f(f);
        this.q = a(this.o, this.p, f, this.J);
        this.r = a(this.m, this.n, f, this.J);
        g(a(this.i, this.j, f, this.K));
        if (this.l != this.k) {
            this.H.setColor(a(u(), g(), f));
        } else {
            this.H.setColor(g());
        }
        this.H.setShadowLayer(a(this.P, this.L, f, (TimeInterpolator) null), a(this.Q, this.M, f, (TimeInterpolator) null), a(this.R, this.N, f, (TimeInterpolator) null), a(this.S, this.O, f));
        ViewCompat.x0(this.f6906a);
    }

    public void a(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            p();
        }
    }

    public void b(ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            p();
        }
    }

    public float e() {
        return this.j;
    }

    private void e(float f) {
        boolean z;
        float f2;
        if (this.v != null) {
            float width = this.e.width();
            float width2 = this.f6909d.width();
            boolean z2 = true;
            if (a(f, this.j)) {
                float f3 = this.j;
                this.D = 1.0f;
                Typeface typeface = this.u;
                Typeface typeface2 = this.s;
                if (typeface != typeface2) {
                    this.u = typeface2;
                    z = true;
                } else {
                    z = false;
                }
                f2 = f3;
            } else {
                f2 = this.i;
                Typeface typeface3 = this.u;
                Typeface typeface4 = this.t;
                if (typeface3 != typeface4) {
                    this.u = typeface4;
                    z = true;
                } else {
                    z = false;
                }
                if (a(f, this.i)) {
                    this.D = 1.0f;
                } else {
                    this.D = f / this.i;
                }
                float f4 = this.j / this.i;
                width = width2 * f4 > width ? Math.min(width / f4, width2) : width2;
            }
            if (width > 0.0f) {
                z = this.E != f2 || this.G || z;
                this.E = f2;
                this.G = false;
            }
            if (this.w == null || z) {
                this.H.setTextSize(this.E);
                this.H.setTypeface(this.u);
                TextPaint textPaint = this.H;
                if (this.D == 1.0f) {
                    z2 = false;
                }
                textPaint.setLinearText(z2);
                CharSequence ellipsize = TextUtils.ellipsize(this.v, this.H, width, TextUtils.TruncateAt.END);
                if (!TextUtils.equals(ellipsize, this.w)) {
                    this.w = ellipsize;
                    this.x = b(this.w);
                }
            }
        }
    }

    public void a(int i, int i2, int i3, int i4) {
        if (!a(this.e, i, i2, i3, i4)) {
            this.e.set(i, i2, i3, i4);
            this.G = true;
            o();
        }
    }

    public void b(int i, int i2, int i3, int i4) {
        if (!a(this.f6909d, i, i2, i3, i4)) {
            this.f6909d.set(i, i2, i3, i4);
            this.G = true;
            o();
        }
    }

    public float a() {
        if (this.v == null) {
            return 0.0f;
        }
        a(this.I);
        TextPaint textPaint = this.I;
        CharSequence charSequence = this.v;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    public void b(int i) {
        if (this.h != i) {
            this.h = i;
            p();
        }
    }

    public void a(RectF rectF) {
        boolean b2 = b(this.v);
        Rect rect = this.e;
        rectF.left = !b2 ? rect.left : rect.right - a();
        Rect rect2 = this.e;
        rectF.top = rect2.top;
        rectF.right = !b2 ? rectF.left + a() : rect2.right;
        rectF.bottom = this.e.top + d();
    }

    public void b(Typeface typeface) {
        if (this.t != typeface) {
            this.t = typeface;
            p();
        }
    }

    private boolean b(CharSequence charSequence) {
        boolean z = true;
        if (ViewCompat.y(this.f6906a) != 1) {
            z = false;
        }
        return (z ? f.f960d : f.f959c).a(charSequence, 0, charSequence.length());
    }

    private void a(TextPaint textPaint) {
        textPaint.setTextSize(this.j);
        textPaint.setTypeface(this.s);
    }

    public ColorStateList b() {
        return this.l;
    }

    public void c(Typeface typeface) {
        this.t = typeface;
        this.s = typeface;
        p();
    }

    public void a(int i) {
        f0 a2 = f0.a(this.f6906a.getContext(), i, R.styleable.TextAppearance);
        if (a2.j(R.styleable.TextAppearance_android_textColor)) {
            this.l = a2.a(R.styleable.TextAppearance_android_textColor);
        }
        if (a2.j(R.styleable.TextAppearance_android_textSize)) {
            this.j = a2.c(R.styleable.TextAppearance_android_textSize, (int) this.j);
        }
        this.O = a2.d(R.styleable.TextAppearance_android_shadowColor, 0);
        this.M = a2.b(R.styleable.TextAppearance_android_shadowDx, 0.0f);
        this.N = a2.b(R.styleable.TextAppearance_android_shadowDy, 0.0f);
        this.L = a2.b(R.styleable.TextAppearance_android_shadowRadius, 0.0f);
        a2.g();
        if (Build.VERSION.SDK_INT >= 16) {
            this.s = e(i);
        }
        p();
    }

    public void c(float f) {
        float a2 = a.a(f, 0.0f, 1.0f);
        if (a2 != this.f6908c) {
            this.f6908c = a2;
            r();
        }
    }

    public void a(Typeface typeface) {
        if (this.s != typeface) {
            this.s = typeface;
            p();
        }
    }

    public final boolean a(int[] iArr) {
        this.F = iArr;
        if (!n()) {
            return false;
        }
        p();
        return true;
    }

    public void a(Canvas canvas) {
        float f;
        int save = canvas.save();
        if (this.w != null && this.f6907b) {
            float f2 = this.q;
            float f3 = this.r;
            boolean z = this.y && this.z != null;
            if (z) {
                f = this.B * this.D;
            } else {
                f = this.H.ascent() * this.D;
                this.H.descent();
            }
            if (z) {
                f3 += f;
            }
            float f4 = this.D;
            if (f4 != 1.0f) {
                canvas.scale(f4, f4, f2, f3);
            }
            if (z) {
                canvas.drawBitmap(this.z, f2, f3, this.A);
            } else {
                CharSequence charSequence = this.w;
                canvas.drawText(charSequence, 0, charSequence.length(), f2, f3, this.H);
            }
        }
        canvas.restoreToCount(save);
    }

    public void a(CharSequence charSequence) {
        if (charSequence == null || !charSequence.equals(this.v)) {
            this.v = charSequence;
            this.w = null;
            s();
            p();
        }
    }

    private static boolean a(float f, float f2) {
        return Math.abs(f - f2) < 0.001f;
    }

    private static int a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    private static float a(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return com.google.android.material.a.a.a(f, f2, f3);
    }

    private static boolean a(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }
}
