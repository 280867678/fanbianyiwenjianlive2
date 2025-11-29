package com.google.android.material.p229h;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.appcompat.graphics.drawable.DrawableWrapper;
import androidx.core.content.ContextCompat;
import com.google.android.material.C4209R;

/* renamed from: com.google.android.material.h.a */
/* loaded from: classes.dex */
public class ShadowDrawableWrapper extends DrawableWrapper {

    /* renamed from: a */
    static final double f24303a = Math.cos(Math.toRadians(45.0d));

    /* renamed from: b */
    static final float f24304b = 1.5f;

    /* renamed from: c */
    static final float f24305c = 0.25f;

    /* renamed from: d */
    static final float f24306d = 0.5f;

    /* renamed from: e */
    static final float f24307e = 1.0f;

    /* renamed from: i */
    float f24311i;

    /* renamed from: j */
    Path f24312j;

    /* renamed from: k */
    float f24313k;

    /* renamed from: l */
    float f24314l;

    /* renamed from: m */
    float f24315m;

    /* renamed from: n */
    float f24316n;

    /* renamed from: p */
    private final int f24318p;

    /* renamed from: q */
    private final int f24319q;

    /* renamed from: r */
    private final int f24320r;

    /* renamed from: t */
    private float f24322t;

    /* renamed from: o */
    private boolean f24317o = true;

    /* renamed from: s */
    private boolean f24321s = true;

    /* renamed from: u */
    private boolean f24323u = false;

    /* renamed from: f */
    final Paint f24308f = new Paint(5);

    /* renamed from: h */
    final RectF f24310h = new RectF();

    /* renamed from: g */
    final Paint f24309g = new Paint(this.f24308f);

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public ShadowDrawableWrapper(Context context, Drawable drawable, float f, float f2, float f3) {
        super(drawable);
        this.f24318p = ContextCompat.m39724c(context, C4209R.color.design_fab_shadow_start_color);
        this.f24319q = ContextCompat.m39724c(context, C4209R.color.design_fab_shadow_mid_color);
        this.f24320r = ContextCompat.m39724c(context, C4209R.color.design_fab_shadow_end_color);
        this.f24308f.setStyle(Paint.Style.FILL);
        this.f24311i = Math.round(f);
        this.f24309g.setAntiAlias(false);
        m17445a(f2, f3);
    }

    /* renamed from: e */
    private static int m17432e(float f) {
        int round = Math.round(f);
        return round % 2 == 1 ? round - 1 : round;
    }

    /* renamed from: a */
    public void m17441a(boolean z) {
        this.f24321s = z;
        invalidateSelf();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        this.f24308f.setAlpha(i);
        this.f24309g.setAlpha(i);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f24317o = true;
    }

    /* renamed from: a */
    public void m17445a(float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            throw new IllegalArgumentException("invalid shadow size");
        }
        float e = m17432e(f);
        float e2 = m17432e(f2);
        if (e > e2) {
            if (!this.f24323u) {
                this.f24323u = true;
            }
            e = e2;
        }
        if (this.f24316n != e || this.f24314l != e2) {
            this.f24316n = e;
            this.f24314l = e2;
            this.f24315m = Math.round(e * f24304b);
            this.f24313k = e2;
            this.f24317o = true;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public void m17446a(float f) {
        m17445a(f, this.f24314l);
    }

    /* renamed from: b */
    public float m17440b() {
        return this.f24316n;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil(m17444a(this.f24314l, this.f24311i, this.f24321s));
        int ceil2 = (int) Math.ceil(m17438b(this.f24314l, this.f24311i, this.f24321s));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    /* renamed from: a */
    public static float m17444a(float f, float f2, boolean z) {
        return z ? (float) ((f * f24304b) + ((1.0d - f24303a) * f2)) : f * f24304b;
    }

    /* renamed from: b */
    public static float m17438b(float f, float f2, boolean z) {
        return z ? (float) (f + ((1.0d - f24303a) * f2)) : f;
    }

    /* renamed from: b */
    public void m17439b(float f) {
        float round = Math.round(f);
        if (this.f24311i != round) {
            this.f24311i = round;
            this.f24317o = true;
            invalidateSelf();
        }
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f24317o) {
            m17442a(getBounds());
            this.f24317o = false;
        }
        m17443a(canvas);
        super.draw(canvas);
    }

    /* renamed from: c */
    public final void m17436c(float f) {
        if (this.f24322t != f) {
            this.f24322t = f;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    private void m17443a(Canvas canvas) {
        float f;
        int i;
        int i2;
        float f2;
        float f3;
        float f4;
        int save = canvas.save();
        canvas.rotate(this.f24322t, this.f24310h.centerX(), this.f24310h.centerY());
        float f5 = this.f24311i;
        float f6 = (-f5) - this.f24315m;
        float f7 = f5 * 2.0f;
        boolean z = this.f24310h.width() - f7 > 0.0f;
        boolean z2 = this.f24310h.height() - f7 > 0.0f;
        float f8 = this.f24316n;
        float f9 = f5 / ((f8 - (0.5f * f8)) + f5);
        float f10 = f5 / ((f8 - (f24305c * f8)) + f5);
        float f11 = f5 / ((f8 - (f8 * 1.0f)) + f5);
        int save2 = canvas.save();
        canvas.translate(this.f24310h.left + f5, this.f24310h.top + f5);
        canvas.scale(f9, f10);
        canvas.drawPath(this.f24312j, this.f24308f);
        if (z) {
            canvas.scale(1.0f / f9, 1.0f);
            i2 = save2;
            f = f11;
            i = save;
            f2 = f10;
            canvas.drawRect(0.0f, f6, this.f24310h.width() - f7, -this.f24311i, this.f24309g);
        } else {
            i2 = save2;
            f = f11;
            i = save;
            f2 = f10;
        }
        canvas.restoreToCount(i2);
        int save3 = canvas.save();
        canvas.translate(this.f24310h.right - f5, this.f24310h.bottom - f5);
        canvas.scale(f9, f);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f24312j, this.f24308f);
        if (z) {
            canvas.scale(1.0f / f9, 1.0f);
            f3 = f2;
            f4 = f;
            canvas.drawRect(0.0f, f6, this.f24310h.width() - f7, (-this.f24311i) + this.f24315m, this.f24309g);
        } else {
            f3 = f2;
            f4 = f;
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        canvas.translate(this.f24310h.left + f5, this.f24310h.bottom - f5);
        canvas.scale(f9, f4);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f24312j, this.f24308f);
        if (z2) {
            canvas.scale(1.0f / f4, 1.0f);
            canvas.drawRect(0.0f, f6, this.f24310h.height() - f7, -this.f24311i, this.f24309g);
        }
        canvas.restoreToCount(save4);
        int save5 = canvas.save();
        canvas.translate(this.f24310h.right - f5, this.f24310h.top + f5);
        canvas.scale(f9, f3);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f24312j, this.f24308f);
        if (z2) {
            canvas.scale(1.0f / f3, 1.0f);
            canvas.drawRect(0.0f, f6, this.f24310h.height() - f7, -this.f24311i, this.f24309g);
        }
        canvas.restoreToCount(save5);
        canvas.restoreToCount(i);
    }

    /* renamed from: g */
    private void m17430g() {
        float f = this.f24311i;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.f24315m;
        rectF2.inset(-f2, -f2);
        Path path = this.f24312j;
        if (path == null) {
            this.f24312j = new Path();
        } else {
            path.reset();
        }
        this.f24312j.setFillType(Path.FillType.EVEN_ODD);
        this.f24312j.moveTo(-this.f24311i, 0.0f);
        this.f24312j.rLineTo(-this.f24315m, 0.0f);
        this.f24312j.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f24312j.arcTo(rectF, 270.0f, -90.0f, false);
        this.f24312j.close();
        float f3 = -rectF2.top;
        if (f3 > 0.0f) {
            float f4 = this.f24311i / f3;
            this.f24308f.setShader(new RadialGradient(0.0f, 0.0f, f3, new int[]{0, this.f24318p, this.f24319q, this.f24320r}, new float[]{0.0f, f4, ((1.0f - f4) / 2.0f) + f4, 1.0f}, Shader.TileMode.CLAMP));
        }
        this.f24309g.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF2.top, new int[]{this.f24318p, this.f24319q, this.f24320r}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f24309g.setAntiAlias(false);
    }

    /* renamed from: a */
    private void m17442a(Rect rect) {
        float f = this.f24314l * f24304b;
        this.f24310h.set(rect.left + this.f24314l, rect.top + f, rect.right - this.f24314l, rect.bottom - f);
        m43361a().setBounds((int) this.f24310h.left, (int) this.f24310h.top, (int) this.f24310h.right, (int) this.f24310h.bottom);
        m17430g();
    }

    /* renamed from: c */
    public float m17437c() {
        return this.f24311i;
    }

    /* renamed from: d */
    public void m17434d(float f) {
        m17445a(this.f24316n, f);
    }

    /* renamed from: d */
    public float m17435d() {
        return this.f24314l;
    }

    /* renamed from: e */
    public float m17433e() {
        float f = this.f24314l;
        return (Math.max(f, this.f24311i + (f / 2.0f)) * 2.0f) + (this.f24314l * 2.0f);
    }

    /* renamed from: f */
    public float m17431f() {
        float f = this.f24314l;
        return (Math.max(f, this.f24311i + ((f * f24304b) / 2.0f)) * 2.0f) + (this.f24314l * f24304b * 2.0f);
    }
}
