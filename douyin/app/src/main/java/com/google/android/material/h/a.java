package com.google.android.material.h;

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
import androidx.appcompat.graphics.drawable.c;
import com.google.android.material.R;

/* compiled from: ShadowDrawableWrapper.java */
/* loaded from: classes.dex */
public class a extends c {
    static final double F0 = Math.cos(Math.toRadians(45.0d));
    static final float G0 = 1.5f;
    static final float H0 = 0.25f;
    static final float I0 = 0.5f;
    static final float J0 = 1.0f;
    private final int A0;
    private final int B0;
    private float D0;
    float s0;
    Path t0;
    float u0;
    float v0;
    float w0;
    float x0;
    private final int z0;
    private boolean y0 = true;
    private boolean C0 = true;
    private boolean E0 = false;
    final Paint p0 = new Paint(5);
    final RectF r0 = new RectF();
    final Paint q0 = new Paint(this.p0);

    public a(Context context, Drawable drawable, float f, float f2, float f3) {
        super(drawable);
        this.z0 = androidx.core.content.c.a(context, R.color.design_fab_shadow_start_color);
        this.A0 = androidx.core.content.c.a(context, R.color.design_fab_shadow_mid_color);
        this.B0 = androidx.core.content.c.a(context, R.color.design_fab_shadow_end_color);
        this.p0.setStyle(Paint.Style.FILL);
        this.s0 = Math.round(f);
        this.q0.setAntiAlias(false);
        a(f2, f3);
    }

    public static float b(float f, float f2, boolean z) {
        return z ? (float) ((f * G0) + ((1.0d - F0) * f2)) : f * G0;
    }

    private static int e(float f) {
        int round = Math.round(f);
        return round % 2 == 1 ? round - 1 : round;
    }

    private void g() {
        float f = this.s0;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.w0;
        rectF2.inset(-f2, -f2);
        Path path = this.t0;
        if (path == null) {
            this.t0 = new Path();
        } else {
            path.reset();
        }
        this.t0.setFillType(Path.FillType.EVEN_ODD);
        this.t0.moveTo(-this.s0, 0.0f);
        this.t0.rLineTo(-this.w0, 0.0f);
        this.t0.arcTo(rectF2, 180.0f, 90.0f, false);
        this.t0.arcTo(rectF, 270.0f, -90.0f, false);
        this.t0.close();
        float f3 = -rectF2.top;
        if (f3 > 0.0f) {
            float f4 = this.s0 / f3;
            this.p0.setShader(new RadialGradient(0.0f, 0.0f, f3, new int[]{0, this.z0, this.A0, this.B0}, new float[]{0.0f, f4, ((1.0f - f4) / 2.0f) + f4, 1.0f}, Shader.TileMode.CLAMP));
        }
        this.q0.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF2.top, new int[]{this.z0, this.A0, this.B0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.q0.setAntiAlias(false);
    }

    public void a(boolean z) {
        this.C0 = z;
        invalidateSelf();
    }

    public final void c(float f) {
        if (this.D0 != f) {
            this.D0 = f;
            invalidateSelf();
        }
    }

    public void d(float f) {
        a(f, this.v0);
    }

    @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.y0) {
            a(getBounds());
            this.y0 = false;
        }
        a(canvas);
        super.draw(canvas);
    }

    public float f() {
        return this.x0;
    }

    @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil(b(this.v0, this.s0, this.C0));
        int ceil2 = (int) Math.ceil(a(this.v0, this.s0, this.C0));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.y0 = true;
    }

    @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        this.p0.setAlpha(i);
        this.q0.setAlpha(i);
    }

    public float b() {
        return this.s0;
    }

    public float d() {
        float f = this.v0;
        return (Math.max(f, this.s0 + ((f * G0) / 2.0f)) * 2.0f) + (this.v0 * G0 * 2.0f);
    }

    public void a(float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            throw new IllegalArgumentException("invalid shadow size");
        }
        float e = e(f);
        float e2 = e(f2);
        if (e > e2) {
            if (!this.E0) {
                this.E0 = true;
            }
            e = e2;
        }
        if (this.x0 != e || this.v0 != e2) {
            this.x0 = e;
            this.v0 = e2;
            this.w0 = Math.round(e * G0);
            this.u0 = e2;
            this.y0 = true;
            invalidateSelf();
        }
    }

    public void b(float f) {
        a(this.x0, f);
    }

    public float e() {
        float f = this.v0;
        return (Math.max(f, this.s0 + (f / 2.0f)) * 2.0f) + (this.v0 * 2.0f);
    }

    public float c() {
        return this.v0;
    }

    public static float a(float f, float f2, boolean z) {
        return z ? (float) (f + ((1.0d - F0) * f2)) : f;
    }

    public void a(float f) {
        float round = Math.round(f);
        if (this.s0 != round) {
            this.s0 = round;
            this.y0 = true;
            invalidateSelf();
        }
    }

    private void a(Canvas canvas) {
        float f;
        int i;
        int i2;
        float f2;
        float f3;
        float f4;
        int save = canvas.save();
        canvas.rotate(this.D0, this.r0.centerX(), this.r0.centerY());
        float f5 = this.s0;
        float f6 = (-f5) - this.w0;
        float f7 = f5 * 2.0f;
        boolean z = this.r0.width() - f7 > 0.0f;
        boolean z2 = this.r0.height() - f7 > 0.0f;
        float f8 = this.x0;
        float f9 = f5 / ((f8 - (0.5f * f8)) + f5);
        float f10 = f5 / ((f8 - (H0 * f8)) + f5);
        float f11 = f5 / ((f8 - (f8 * 1.0f)) + f5);
        int save2 = canvas.save();
        RectF rectF = this.r0;
        canvas.translate(rectF.left + f5, rectF.top + f5);
        canvas.scale(f9, f10);
        canvas.drawPath(this.t0, this.p0);
        if (z) {
            canvas.scale(1.0f / f9, 1.0f);
            i2 = save2;
            f = f11;
            i = save;
            f2 = f10;
            canvas.drawRect(0.0f, f6, this.r0.width() - f7, -this.s0, this.q0);
        } else {
            i2 = save2;
            f = f11;
            i = save;
            f2 = f10;
        }
        canvas.restoreToCount(i2);
        int save3 = canvas.save();
        RectF rectF2 = this.r0;
        canvas.translate(rectF2.right - f5, rectF2.bottom - f5);
        canvas.scale(f9, f);
        canvas.rotate(180.0f);
        canvas.drawPath(this.t0, this.p0);
        if (z) {
            canvas.scale(1.0f / f9, 1.0f);
            f3 = f2;
            f4 = f;
            canvas.drawRect(0.0f, f6, this.r0.width() - f7, (-this.s0) + this.w0, this.q0);
        } else {
            f3 = f2;
            f4 = f;
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        RectF rectF3 = this.r0;
        canvas.translate(rectF3.left + f5, rectF3.bottom - f5);
        canvas.scale(f9, f4);
        canvas.rotate(270.0f);
        canvas.drawPath(this.t0, this.p0);
        if (z2) {
            canvas.scale(1.0f / f4, 1.0f);
            canvas.drawRect(0.0f, f6, this.r0.height() - f7, -this.s0, this.q0);
        }
        canvas.restoreToCount(save4);
        int save5 = canvas.save();
        RectF rectF4 = this.r0;
        canvas.translate(rectF4.right - f5, rectF4.top + f5);
        canvas.scale(f9, f3);
        canvas.rotate(90.0f);
        canvas.drawPath(this.t0, this.p0);
        if (z2) {
            canvas.scale(1.0f / f3, 1.0f);
            canvas.drawRect(0.0f, f6, this.r0.height() - f7, -this.s0, this.q0);
        }
        canvas.restoreToCount(save5);
        canvas.restoreToCount(i);
    }

    private void a(Rect rect) {
        float f = this.v0;
        float f2 = G0 * f;
        this.r0.set(rect.left + f, rect.top + f2, rect.right - f, rect.bottom - f2);
        Drawable a2 = a();
        RectF rectF = this.r0;
        a2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        g();
    }
}
