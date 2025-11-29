package com.google.android.material.p209h;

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
import com.google.android.material.C3846R;

/* renamed from: com.google.android.material.h.a */
/* loaded from: classes.dex */
public class ShadowDrawableWrapper extends DrawableWrapper {

    /* renamed from: a */
    static final double f22277a = Math.cos(Math.toRadians(45.0d));

    /* renamed from: b */
    static final float f22278b = 1.5f;

    /* renamed from: c */
    static final float f22279c = 0.25f;

    /* renamed from: d */
    static final float f22280d = 0.5f;

    /* renamed from: e */
    static final float f22281e = 1.0f;

    /* renamed from: i */
    float f22285i;

    /* renamed from: j */
    Path f22286j;

    /* renamed from: k */
    float f22287k;

    /* renamed from: l */
    float f22288l;

    /* renamed from: m */
    float f22289m;

    /* renamed from: n */
    float f22290n;

    /* renamed from: p */
    private final int f22292p;

    /* renamed from: q */
    private final int f22293q;

    /* renamed from: r */
    private final int f22294r;

    /* renamed from: t */
    private float f22296t;

    /* renamed from: o */
    private boolean f22291o = true;

    /* renamed from: s */
    private boolean f22295s = true;

    /* renamed from: u */
    private boolean f22297u = false;

    /* renamed from: f */
    final Paint f22282f = new Paint(5);

    /* renamed from: h */
    final RectF f22284h = new RectF();

    /* renamed from: g */
    final Paint f22283g = new Paint(this.f22282f);

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public ShadowDrawableWrapper(Context context, Drawable drawable, float f, float f2, float f3) {
        super(drawable);
        this.f22292p = ContextCompat.m35928c(context, C3846R.color.design_fab_shadow_start_color);
        this.f22293q = ContextCompat.m35928c(context, C3846R.color.design_fab_shadow_mid_color);
        this.f22294r = ContextCompat.m35928c(context, C3846R.color.design_fab_shadow_end_color);
        this.f22282f.setStyle(Paint.Style.FILL);
        this.f22285i = Math.round(f);
        this.f22283g.setAntiAlias(false);
        m14860a(f2, f3);
    }

    /* renamed from: e */
    private static int m14847e(float f) {
        int round = Math.round(f);
        return round % 2 == 1 ? round - 1 : round;
    }

    /* renamed from: a */
    public void m14856a(boolean z) {
        this.f22295s = z;
        invalidateSelf();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        this.f22282f.setAlpha(i);
        this.f22283g.setAlpha(i);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f22291o = true;
    }

    /* renamed from: a */
    public void m14860a(float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            throw new IllegalArgumentException("invalid shadow size");
        }
        float e = m14847e(f);
        float e2 = m14847e(f2);
        if (e > e2) {
            if (!this.f22297u) {
                this.f22297u = true;
            }
            e = e2;
        }
        if (this.f22290n != e || this.f22288l != e2) {
            this.f22290n = e;
            this.f22288l = e2;
            this.f22289m = Math.round(e * f22278b);
            this.f22287k = e2;
            this.f22291o = true;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public void m14861a(float f) {
        m14860a(f, this.f22288l);
    }

    /* renamed from: b */
    public float m14855b() {
        return this.f22290n;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil(m14859a(this.f22288l, this.f22285i, this.f22295s));
        int ceil2 = (int) Math.ceil(m14853b(this.f22288l, this.f22285i, this.f22295s));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    /* renamed from: a */
    public static float m14859a(float f, float f2, boolean z) {
        return z ? (float) ((f * f22278b) + ((1.0d - f22277a) * f2)) : f * f22278b;
    }

    /* renamed from: b */
    public static float m14853b(float f, float f2, boolean z) {
        return z ? (float) (f + ((1.0d - f22277a) * f2)) : f;
    }

    /* renamed from: b */
    public void m14854b(float f) {
        float round = Math.round(f);
        if (this.f22285i != round) {
            this.f22285i = round;
            this.f22291o = true;
            invalidateSelf();
        }
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f22291o) {
            m14857a(getBounds());
            this.f22291o = false;
        }
        m14858a(canvas);
        super.draw(canvas);
    }

    /* renamed from: c */
    public final void m14851c(float f) {
        if (this.f22296t != f) {
            this.f22296t = f;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    private void m14858a(Canvas canvas) {
        float f;
        int i;
        int i2;
        float f2;
        float f3;
        float f4;
        int save = canvas.save();
        canvas.rotate(this.f22296t, this.f22284h.centerX(), this.f22284h.centerY());
        float f5 = this.f22285i;
        float f6 = (-f5) - this.f22289m;
        float f7 = f5 * 2.0f;
        boolean z = this.f22284h.width() - f7 > 0.0f;
        boolean z2 = this.f22284h.height() - f7 > 0.0f;
        float f8 = this.f22290n;
        float f9 = f5 / ((f8 - (0.5f * f8)) + f5);
        float f10 = f5 / ((f8 - (f22279c * f8)) + f5);
        float f11 = f5 / ((f8 - (f8 * 1.0f)) + f5);
        int save2 = canvas.save();
        canvas.translate(this.f22284h.left + f5, this.f22284h.top + f5);
        canvas.scale(f9, f10);
        canvas.drawPath(this.f22286j, this.f22282f);
        if (z) {
            canvas.scale(1.0f / f9, 1.0f);
            i2 = save2;
            f = f11;
            i = save;
            f2 = f10;
            canvas.drawRect(0.0f, f6, this.f22284h.width() - f7, -this.f22285i, this.f22283g);
        } else {
            i2 = save2;
            f = f11;
            i = save;
            f2 = f10;
        }
        canvas.restoreToCount(i2);
        int save3 = canvas.save();
        canvas.translate(this.f22284h.right - f5, this.f22284h.bottom - f5);
        canvas.scale(f9, f);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f22286j, this.f22282f);
        if (z) {
            canvas.scale(1.0f / f9, 1.0f);
            f3 = f2;
            f4 = f;
            canvas.drawRect(0.0f, f6, this.f22284h.width() - f7, (-this.f22285i) + this.f22289m, this.f22283g);
        } else {
            f3 = f2;
            f4 = f;
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        canvas.translate(this.f22284h.left + f5, this.f22284h.bottom - f5);
        canvas.scale(f9, f4);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f22286j, this.f22282f);
        if (z2) {
            canvas.scale(1.0f / f4, 1.0f);
            canvas.drawRect(0.0f, f6, this.f22284h.height() - f7, -this.f22285i, this.f22283g);
        }
        canvas.restoreToCount(save4);
        int save5 = canvas.save();
        canvas.translate(this.f22284h.right - f5, this.f22284h.top + f5);
        canvas.scale(f9, f3);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f22286j, this.f22282f);
        if (z2) {
            canvas.scale(1.0f / f3, 1.0f);
            canvas.drawRect(0.0f, f6, this.f22284h.height() - f7, -this.f22285i, this.f22283g);
        }
        canvas.restoreToCount(save5);
        canvas.restoreToCount(i);
    }

    /* renamed from: g */
    private void m14845g() {
        float f = this.f22285i;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.f22289m;
        rectF2.inset(-f2, -f2);
        Path path = this.f22286j;
        if (path == null) {
            this.f22286j = new Path();
        } else {
            path.reset();
        }
        this.f22286j.setFillType(Path.FillType.EVEN_ODD);
        this.f22286j.moveTo(-this.f22285i, 0.0f);
        this.f22286j.rLineTo(-this.f22289m, 0.0f);
        this.f22286j.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f22286j.arcTo(rectF, 270.0f, -90.0f, false);
        this.f22286j.close();
        float f3 = -rectF2.top;
        if (f3 > 0.0f) {
            float f4 = this.f22285i / f3;
            this.f22282f.setShader(new RadialGradient(0.0f, 0.0f, f3, new int[]{0, this.f22292p, this.f22293q, this.f22294r}, new float[]{0.0f, f4, ((1.0f - f4) / 2.0f) + f4, 1.0f}, Shader.TileMode.CLAMP));
        }
        this.f22283g.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF2.top, new int[]{this.f22292p, this.f22293q, this.f22294r}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f22283g.setAntiAlias(false);
    }

    /* renamed from: a */
    private void m14857a(Rect rect) {
        float f = this.f22288l * f22278b;
        this.f22284h.set(rect.left + this.f22288l, rect.top + f, rect.right - this.f22288l, rect.bottom - f);
        m38437a().setBounds((int) this.f22284h.left, (int) this.f22284h.top, (int) this.f22284h.right, (int) this.f22284h.bottom);
        m14845g();
    }

    /* renamed from: c */
    public float m14852c() {
        return this.f22285i;
    }

    /* renamed from: d */
    public void m14849d(float f) {
        m14860a(this.f22290n, f);
    }

    /* renamed from: d */
    public float m14850d() {
        return this.f22288l;
    }

    /* renamed from: e */
    public float m14848e() {
        float f = this.f22288l;
        return (Math.max(f, this.f22285i + (f / 2.0f)) * 2.0f) + (this.f22288l * 2.0f);
    }

    /* renamed from: f */
    public float m14846f() {
        float f = this.f22288l;
        return (Math.max(f, this.f22285i + ((f * f22278b) / 2.0f)) * 2.0f) + (this.f22288l * f22278b * 2.0f);
    }
}
