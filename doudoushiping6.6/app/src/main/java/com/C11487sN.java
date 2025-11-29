package com;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.dingding.video.R;

/* compiled from: ۢۖۖۢۢۖۖۢۢۢۖۖۖۖۢۢۖۖۢۢۢۢۖۖۖۖۢۖۢۖ */
@TargetApi(9)
/* renamed from: com.sN */
/* loaded from: classes6.dex */
public class C11487sN extends Drawable {

    /* renamed from: q */
    public static final double f39305q = Math.cos(Math.toRadians(45.0d));

    /* renamed from: r */
    public static AbstractC11448rb f39306r;

    /* renamed from: c */
    public Paint f39309c;

    /* renamed from: d */
    public Paint f39310d;

    /* renamed from: f */
    public float f39312f;

    /* renamed from: g */
    public Path f39313g;

    /* renamed from: h */
    public float f39314h;

    /* renamed from: i */
    public float f39315i;

    /* renamed from: j */
    public float f39316j;

    /* renamed from: k */
    public ColorStateList f39317k;

    /* renamed from: l */
    public boolean f39318l = true;

    /* renamed from: o */
    public boolean f39321o = true;

    /* renamed from: p */
    public boolean f39322p = false;

    /* renamed from: m */
    public final int f39319m = R.array.fq_achieve_wear_center_menu;

    /* renamed from: n */
    public final int f39320n = R.array.banned_text;

    /* renamed from: a */
    public final int f39307a = 1;

    /* renamed from: b */
    public Paint f39308b = new Paint(5);

    /* renamed from: e */
    public final RectF f39311e = new RectF();

    public C11487sN(ColorStateList colorStateList, float f, float f2, float f3) {
        m33448a(colorStateList);
        Paint paint = new Paint(5);
        this.f39309c = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f39312f = (int) (f + 0.5f);
        Paint paint2 = new Paint(this.f39309c);
        this.f39310d = paint2;
        paint2.setAntiAlias(false);
        m33450a(f2, f3);
    }

    /* renamed from: a */
    public static float m33449a(float f, float f2, boolean z) {
        if (!z) {
            return f;
        }
        double d = f;
        double d2 = f2;
        Double.isNaN(d2);
        Double.isNaN(d);
        return (float) (((1.0d - f39305q) * d2) + d);
    }

    /* renamed from: b */
    public static float m33447b(float f, float f2, boolean z) {
        float f3 = f * 1.5f;
        if (!z) {
            return f3;
        }
        double d = f3;
        double d2 = f2;
        Double.isNaN(d2);
        Double.isNaN(d);
        return (float) (((1.0d - f39305q) * d2) + d);
    }

    /* renamed from: a */
    public void m33450a(float f, float f2) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f + ". Must be >= 0");
        } else if (f2 >= 0.0f) {
            int i = (int) (f + 0.5f);
            if (i % 2 == 1) {
                i--;
            }
            float f3 = i;
            int i2 = (int) (f2 + 0.5f);
            if (i2 % 2 == 1) {
                i2--;
            }
            float f4 = i2;
            if (f3 > f4) {
                if (!this.f39322p) {
                    this.f39322p = true;
                }
                f3 = f4;
            }
            if (this.f39316j != f3 || this.f39314h != f4) {
                this.f39316j = f3;
                this.f39314h = f4;
                this.f39315i = (int) ((f3 * 1.5f) + this.f39307a + 0.5f);
                this.f39318l = true;
                invalidateSelf();
            }
        } else {
            throw new IllegalArgumentException("Invalid max shadow size " + f2 + ". Must be >= 0");
        }
    }

    /* renamed from: a */
    public final void m33448a(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f39317k = colorStateList;
        this.f39308b.setColor(colorStateList.getColorForState(getState(), this.f39317k.getDefaultColor()));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        if (this.f39318l) {
            Rect bounds = getBounds();
            float f = this.f39314h;
            float f2 = 1.5f * f;
            this.f39311e.set(bounds.left + f, bounds.top + f2, bounds.right - f, bounds.bottom - f2);
            float f3 = this.f39312f;
            float f4 = -f3;
            RectF rectF = new RectF(f4, f4, f3, f3);
            RectF rectF2 = new RectF(rectF);
            float f5 = -this.f39315i;
            rectF2.inset(f5, f5);
            Path path = this.f39313g;
            if (path == null) {
                this.f39313g = new Path();
            } else {
                path.reset();
            }
            this.f39313g.setFillType(Path.FillType.EVEN_ODD);
            this.f39313g.moveTo(-this.f39312f, 0.0f);
            this.f39313g.rLineTo(-this.f39315i, 0.0f);
            this.f39313g.arcTo(rectF2, 180.0f, 90.0f, false);
            this.f39313g.arcTo(rectF, 270.0f, -90.0f, false);
            this.f39313g.close();
            float f6 = this.f39312f;
            float f7 = f6 / (this.f39315i + f6);
            Paint paint = this.f39309c;
            float f8 = this.f39312f + this.f39315i;
            int i2 = this.f39319m;
            paint.setShader(new RadialGradient(0.0f, 0.0f, f8, new int[]{i2, i2, this.f39320n}, new float[]{0.0f, f7, 1.0f}, Shader.TileMode.CLAMP));
            Paint paint2 = this.f39310d;
            float f9 = -this.f39312f;
            float f10 = this.f39315i;
            float f11 = f9 + f10;
            float f12 = f9 - f10;
            int i3 = this.f39319m;
            paint2.setShader(new LinearGradient(0.0f, f11, 0.0f, f12, new int[]{i3, i3, this.f39320n}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
            this.f39310d.setAntiAlias(false);
            this.f39318l = false;
        }
        canvas.translate(0.0f, this.f39316j / 2.0f);
        float f13 = this.f39312f;
        float f14 = (-f13) - this.f39315i;
        float f15 = (this.f39316j / 2.0f) + f13 + this.f39307a;
        float f16 = f15 * 2.0f;
        boolean z = this.f39311e.width() - f16 > 0.0f;
        boolean z2 = this.f39311e.height() - f16 > 0.0f;
        int save = canvas.save();
        RectF rectF3 = this.f39311e;
        canvas.translate(rectF3.left + f15, rectF3.top + f15);
        canvas.drawPath(this.f39313g, this.f39309c);
        if (z) {
            i = save;
            canvas.drawRect(0.0f, f14, this.f39311e.width() - f16, -this.f39312f, this.f39310d);
        } else {
            i = save;
        }
        canvas.restoreToCount(i);
        int save2 = canvas.save();
        RectF rectF4 = this.f39311e;
        canvas.translate(rectF4.right - f15, rectF4.bottom - f15);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f39313g, this.f39309c);
        if (z) {
            canvas.drawRect(0.0f, f14, this.f39311e.width() - f16, (-this.f39312f) + this.f39315i, this.f39310d);
        }
        canvas.restoreToCount(save2);
        int save3 = canvas.save();
        RectF rectF5 = this.f39311e;
        canvas.translate(rectF5.left + f15, rectF5.bottom - f15);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f39313g, this.f39309c);
        if (z2) {
            canvas.drawRect(0.0f, f14, this.f39311e.height() - f16, -this.f39312f, this.f39310d);
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        RectF rectF6 = this.f39311e;
        canvas.translate(rectF6.right - f15, rectF6.top + f15);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f39313g, this.f39309c);
        if (z2) {
            canvas.drawRect(0.0f, f14, this.f39311e.height() - f16, -this.f39312f, this.f39310d);
        }
        canvas.restoreToCount(save4);
        canvas.translate(0.0f, (-this.f39316j) / 2.0f);
        f39306r.mo33535a(canvas, this.f39311e, this.f39312f, this.f39308b);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil(m33447b(this.f39314h, this.f39312f, this.f39321o));
        int ceil2 = (int) Math.ceil(m33449a(this.f39314h, this.f39312f, this.f39321o));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f39317k;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f39318l = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f39317k;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.f39308b.getColor() == colorForState) {
            return false;
        }
        this.f39308b.setColor(colorForState);
        this.f39318l = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f39308b.setAlpha(i);
        this.f39309c.setAlpha(i);
        this.f39310d.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f39308b.setColorFilter(colorFilter);
    }
}
