package com.google.android.material.shadow;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.appcompat.graphics.drawable.DrawableWrapper;

@Deprecated
/* loaded from: classes.dex */
public class ShadowDrawableWrapper extends DrawableWrapper {

    /* renamed from: b */
    public static final double f23332b = Math.cos(Math.toRadians(45.0d));
    @NonNull

    /* renamed from: c */
    public final Paint f23333c;
    @NonNull

    /* renamed from: d */
    public final Paint f23334d;
    @NonNull

    /* renamed from: e */
    public final RectF f23335e;

    /* renamed from: f */
    public float f23336f;

    /* renamed from: g */
    public Path f23337g;

    /* renamed from: h */
    public float f23338h;

    /* renamed from: i */
    public float f23339i;

    /* renamed from: j */
    public float f23340j;

    /* renamed from: k */
    public boolean f23341k;

    /* renamed from: l */
    public final int f23342l;

    /* renamed from: m */
    public final int f23343m;

    /* renamed from: n */
    public final int f23344n;

    /* renamed from: o */
    public boolean f23345o;

    /* renamed from: p */
    public float f23346p;

    /* renamed from: a */
    public static float m20227a(float f, float f2, boolean z) {
        return z ? (float) (f + ((1.0d - f23332b) * f2)) : f;
    }

    /* renamed from: b */
    public static float m20223b(float f, float f2, boolean z) {
        return z ? (float) ((f * 1.5f) + ((1.0d - f23332b) * f2)) : f * 1.5f;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (this.f23341k) {
            m20225a(getBounds());
            this.f23341k = false;
        }
        m20226a(canvas);
        super.draw(canvas);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        int ceil = (int) Math.ceil(m20223b(this.f23338h, this.f23336f, this.f23345o));
        int ceil2 = (int) Math.ceil(m20227a(this.f23338h, this.f23336f, this.f23345o));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f23341k = true;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        this.f23333c.setAlpha(i);
        this.f23334d.setAlpha(i);
    }

    /* renamed from: a */
    public final void m20226a(@NonNull Canvas canvas) {
        float f;
        int i;
        int i2;
        float f2;
        float f3;
        float f4;
        int save = canvas.save();
        canvas.rotate(this.f23346p, this.f23335e.centerX(), this.f23335e.centerY());
        float f5 = this.f23336f;
        float f6 = (-f5) - this.f23339i;
        float f7 = f5 * 2.0f;
        boolean z = this.f23335e.width() - f7 > 0.0f;
        boolean z2 = this.f23335e.height() - f7 > 0.0f;
        float f8 = this.f23340j;
        float f9 = f5 / ((f8 - (0.5f * f8)) + f5);
        float f10 = f5 / ((f8 - (0.25f * f8)) + f5);
        float f11 = f5 / ((f8 - (f8 * 1.0f)) + f5);
        int save2 = canvas.save();
        RectF rectF = this.f23335e;
        canvas.translate(rectF.left + f5, rectF.top + f5);
        canvas.scale(f9, f10);
        canvas.drawPath(this.f23337g, this.f23333c);
        if (z) {
            canvas.scale(1.0f / f9, 1.0f);
            i2 = save2;
            f = f11;
            i = save;
            f2 = f10;
            canvas.drawRect(0.0f, f6, this.f23335e.width() - f7, -this.f23336f, this.f23334d);
        } else {
            i2 = save2;
            f = f11;
            i = save;
            f2 = f10;
        }
        canvas.restoreToCount(i2);
        int save3 = canvas.save();
        RectF rectF2 = this.f23335e;
        canvas.translate(rectF2.right - f5, rectF2.bottom - f5);
        float f12 = f;
        canvas.scale(f9, f12);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f23337g, this.f23333c);
        if (z) {
            canvas.scale(1.0f / f9, 1.0f);
            f3 = f2;
            f4 = f12;
            canvas.drawRect(0.0f, f6, this.f23335e.width() - f7, (-this.f23336f) + this.f23339i, this.f23334d);
        } else {
            f3 = f2;
            f4 = f12;
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        RectF rectF3 = this.f23335e;
        canvas.translate(rectF3.left + f5, rectF3.bottom - f5);
        canvas.scale(f9, f4);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f23337g, this.f23333c);
        if (z2) {
            canvas.scale(1.0f / f4, 1.0f);
            canvas.drawRect(0.0f, f6, this.f23335e.height() - f7, -this.f23336f, this.f23334d);
        }
        canvas.restoreToCount(save4);
        int save5 = canvas.save();
        RectF rectF4 = this.f23335e;
        canvas.translate(rectF4.right - f5, rectF4.top + f5);
        float f13 = f3;
        canvas.scale(f9, f13);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f23337g, this.f23333c);
        if (z2) {
            canvas.scale(1.0f / f13, 1.0f);
            canvas.drawRect(0.0f, f6, this.f23335e.height() - f7, -this.f23336f, this.f23334d);
        }
        canvas.restoreToCount(save5);
        canvas.restoreToCount(i);
    }

    /* renamed from: b */
    public final void m20224b() {
        float f = this.f23336f;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.f23339i;
        rectF2.inset(-f2, -f2);
        Path path = this.f23337g;
        if (path == null) {
            this.f23337g = new Path();
        } else {
            path.reset();
        }
        this.f23337g.setFillType(Path.FillType.EVEN_ODD);
        this.f23337g.moveTo(-this.f23336f, 0.0f);
        this.f23337g.rLineTo(-this.f23339i, 0.0f);
        this.f23337g.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f23337g.arcTo(rectF, 270.0f, -90.0f, false);
        this.f23337g.close();
        float f3 = -rectF2.top;
        if (f3 > 0.0f) {
            float f4 = this.f23336f / f3;
            this.f23333c.setShader(new RadialGradient(0.0f, 0.0f, f3, new int[]{0, this.f23342l, this.f23343m, this.f23344n}, new float[]{0.0f, f4, ((1.0f - f4) / 2.0f) + f4, 1.0f}, Shader.TileMode.CLAMP));
        }
        this.f23334d.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF2.top, new int[]{this.f23342l, this.f23343m, this.f23344n}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f23334d.setAntiAlias(false);
    }

    /* renamed from: a */
    public final void m20225a(@NonNull Rect rect) {
        float f = this.f23338h;
        float f2 = 1.5f * f;
        this.f23335e.set(rect.left + f, rect.top + f2, rect.right - f, rect.bottom - f2);
        Drawable a = m42414a();
        RectF rectF = this.f23335e;
        a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        m20224b();
    }
}
