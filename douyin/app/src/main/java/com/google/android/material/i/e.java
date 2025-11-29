package com.google.android.material.i;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.Experimental;

/* compiled from: MaterialShapeDrawable.java */
@Experimental("The shapes API is currently experimental and subject to change")
/* loaded from: classes.dex */
public class e extends Drawable implements androidx.core.graphics.drawable.e {
    @Nullable
    private h A0;
    private boolean B0;
    private boolean C0;
    private float D0;
    private int E0;
    private int F0;
    private int G0;
    private int H0;
    private float I0;
    private float J0;
    private Paint.Style K0;
    @Nullable
    private PorterDuffColorFilter L0;
    private PorterDuff.Mode M0;
    private ColorStateList N0;
    private final Paint o0;
    private final Matrix[] p0;
    private final Matrix[] q0;
    private final g[] r0;
    private final Matrix s0;
    private final Path t0;
    private final PointF u0;
    private final g v0;
    private final Region w0;
    private final Region x0;
    private final float[] y0;
    private final float[] z0;

    public e() {
        this(null);
    }

    private static int b(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    private void j() {
        ColorStateList colorStateList = this.N0;
        if (colorStateList == null || this.M0 == null) {
            this.L0 = null;
            return;
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        this.L0 = new PorterDuffColorFilter(colorForState, this.M0);
        if (this.C0) {
            this.E0 = colorForState;
        }
    }

    public void a(h hVar) {
        this.A0 = hVar;
        invalidateSelf();
    }

    public void b(int i) {
        this.F0 = i;
        invalidateSelf();
    }

    public void c(int i) {
        this.G0 = i;
        invalidateSelf();
    }

    public int d() {
        return this.F0;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.o0.setColorFilter(this.L0);
        int alpha = this.o0.getAlpha();
        this.o0.setAlpha(b(alpha, this.H0));
        this.o0.setStrokeWidth(this.J0);
        this.o0.setStyle(this.K0);
        int i = this.F0;
        if (i > 0 && this.B0) {
            this.o0.setShadowLayer(this.G0, 0.0f, i, this.E0);
        }
        if (this.A0 != null) {
            b(canvas.getWidth(), canvas.getHeight(), this.t0);
            canvas.drawPath(this.t0, this.o0);
        } else {
            canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.o0);
        }
        this.o0.setAlpha(alpha);
    }

    public int e() {
        return this.G0;
    }

    @Nullable
    public h f() {
        return this.A0;
    }

    public float g() {
        return this.J0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        Rect bounds = getBounds();
        this.w0.set(bounds);
        b(bounds.width(), bounds.height(), this.t0);
        this.x0.setPath(this.t0, this.w0);
        this.w0.op(this.x0, Region.Op.DIFFERENCE);
        return this.w0;
    }

    public ColorStateList h() {
        return this.N0;
    }

    public boolean i() {
        return this.B0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = 255) int i) {
        this.H0 = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.o0.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.e
    public void setTint(@ColorInt int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.e
    public void setTintList(ColorStateList colorStateList) {
        this.N0 = colorStateList;
        j();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.e
    public void setTintMode(PorterDuff.Mode mode) {
        this.M0 = mode;
        j();
        invalidateSelf();
    }

    public e(@Nullable h hVar) {
        this.o0 = new Paint();
        this.p0 = new Matrix[4];
        this.q0 = new Matrix[4];
        this.r0 = new g[4];
        this.s0 = new Matrix();
        this.t0 = new Path();
        this.u0 = new PointF();
        this.v0 = new g();
        this.w0 = new Region();
        this.x0 = new Region();
        this.y0 = new float[2];
        this.z0 = new float[2];
        this.A0 = null;
        this.B0 = false;
        this.C0 = false;
        this.D0 = 1.0f;
        this.E0 = ViewCompat.t;
        this.F0 = 5;
        this.G0 = 10;
        this.H0 = 255;
        this.I0 = 1.0f;
        this.J0 = 0.0f;
        this.K0 = Paint.Style.FILL_AND_STROKE;
        this.M0 = PorterDuff.Mode.SRC_IN;
        this.N0 = null;
        this.A0 = hVar;
        for (int i = 0; i < 4; i++) {
            this.p0[i] = new Matrix();
            this.q0[i] = new Matrix();
            this.r0[i] = new g();
        }
    }

    private void d(int i, int i2, int i3) {
        float[] fArr = this.y0;
        g[] gVarArr = this.r0;
        fArr[0] = gVarArr[i].f6881c;
        fArr[1] = gVarArr[i].f6882d;
        this.p0[i].mapPoints(fArr);
        float b2 = b(i, i2, i3);
        this.q0[i].reset();
        Matrix matrix = this.q0[i];
        float[] fArr2 = this.y0;
        matrix.setTranslate(fArr2[0], fArr2[1]);
        this.q0[i].preRotate((float) Math.toDegrees(b2));
    }

    private c e(int i) {
        if (i == 1) {
            return this.A0.e();
        }
        if (i == 2) {
            return this.A0.a();
        }
        if (i != 3) {
            return this.A0.f();
        }
        return this.A0.d();
    }

    public boolean a(int i, int i2) {
        return getTransparentRegion().contains(i, i2);
    }

    public void b(float f) {
        this.I0 = f;
        invalidateSelf();
    }

    public float c() {
        return this.I0;
    }

    public void a(boolean z) {
        this.B0 = z;
        invalidateSelf();
    }

    public void c(float f) {
        this.J0 = f;
        invalidateSelf();
    }

    public void b(boolean z) {
        this.C0 = z;
        invalidateSelf();
    }

    private void c(int i, int i2, int i3) {
        a(i, i2, i3, this.u0);
        d(i).a(a(i, i2, i3), this.D0, this.r0[i]);
        this.p0[i].reset();
        Matrix matrix = this.p0[i];
        PointF pointF = this.u0;
        matrix.setTranslate(pointF.x, pointF.y);
        this.p0[i].preRotate((float) Math.toDegrees(b(((i - 1) + 4) % 4, i2, i3) + 1.5707964f));
    }

    public float a() {
        return this.D0;
    }

    public void a(float f) {
        this.D0 = f;
        invalidateSelf();
    }

    public Paint.Style b() {
        return this.K0;
    }

    private void b(int i, Path path) {
        int i2 = (i + 1) % 4;
        float[] fArr = this.y0;
        g[] gVarArr = this.r0;
        fArr[0] = gVarArr[i].f6881c;
        fArr[1] = gVarArr[i].f6882d;
        this.p0[i].mapPoints(fArr);
        float[] fArr2 = this.z0;
        g[] gVarArr2 = this.r0;
        fArr2[0] = gVarArr2[i2].f6879a;
        fArr2[1] = gVarArr2[i2].f6880b;
        this.p0[i2].mapPoints(fArr2);
        float[] fArr3 = this.y0;
        float f = fArr3[0];
        float[] fArr4 = this.z0;
        this.v0.b(0.0f, 0.0f);
        e(i).a((float) Math.hypot(f - fArr4[0], fArr3[1] - fArr4[1]), this.D0, this.v0);
        this.v0.a(this.q0[i], path);
    }

    private a d(int i) {
        if (i == 1) {
            return this.A0.h();
        }
        if (i == 2) {
            return this.A0.c();
        }
        if (i != 3) {
            return this.A0.g();
        }
        return this.A0.b();
    }

    public void a(int i) {
        this.E0 = i;
        this.C0 = false;
        invalidateSelf();
    }

    public void a(Paint.Style style) {
        this.K0 = style;
        invalidateSelf();
    }

    public void a(int i, int i2, Path path) {
        path.rewind();
        if (this.A0 != null) {
            for (int i3 = 0; i3 < 4; i3++) {
                c(i3, i, i2);
                d(i3, i, i2);
            }
            for (int i4 = 0; i4 < 4; i4++) {
                a(i4, path);
                b(i4, path);
            }
            path.close();
        }
    }

    private float b(int i, int i2, int i3) {
        a(i, i2, i3, this.u0);
        PointF pointF = this.u0;
        float f = pointF.x;
        float f2 = pointF.y;
        a((i + 1) % 4, i2, i3, pointF);
        PointF pointF2 = this.u0;
        return (float) Math.atan2(pointF2.y - f2, pointF2.x - f);
    }

    private void a(int i, Path path) {
        float[] fArr = this.y0;
        g[] gVarArr = this.r0;
        fArr[0] = gVarArr[i].f6879a;
        fArr[1] = gVarArr[i].f6880b;
        this.p0[i].mapPoints(fArr);
        if (i == 0) {
            float[] fArr2 = this.y0;
            path.moveTo(fArr2[0], fArr2[1]);
        } else {
            float[] fArr3 = this.y0;
            path.lineTo(fArr3[0], fArr3[1]);
        }
        this.r0[i].a(this.p0[i], path);
    }

    private void a(int i, int i2, int i3, PointF pointF) {
        if (i == 1) {
            pointF.set(i2, 0.0f);
        } else if (i == 2) {
            pointF.set(i2, i3);
        } else if (i != 3) {
            pointF.set(0.0f, 0.0f);
        } else {
            pointF.set(0.0f, i3);
        }
    }

    private void b(int i, int i2, Path path) {
        a(i, i2, path);
        if (this.I0 != 1.0f) {
            this.s0.reset();
            Matrix matrix = this.s0;
            float f = this.I0;
            matrix.setScale(f, f, i / 2, i2 / 2);
            path.transform(this.s0);
        }
    }

    private float a(int i, int i2, int i3) {
        a(((i - 1) + 4) % 4, i2, i3, this.u0);
        PointF pointF = this.u0;
        float f = pointF.x;
        float f2 = pointF.y;
        a((i + 1) % 4, i2, i3, pointF);
        PointF pointF2 = this.u0;
        float f3 = pointF2.x;
        float f4 = pointF2.y;
        a(i, i2, i3, pointF2);
        PointF pointF3 = this.u0;
        float f5 = pointF3.x;
        float f6 = pointF3.y;
        float atan2 = ((float) Math.atan2(f2 - f6, f - f5)) - ((float) Math.atan2(f4 - f6, f3 - f5));
        return atan2 < 0.0f ? (float) (atan2 + 6.283185307179586d) : atan2;
    }
}
