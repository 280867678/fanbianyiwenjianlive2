package com.tencent.smtt.sdk.p034ui.dialog.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.c */
/* loaded from: classes4.dex */
public class C2658c extends Drawable {

    /* renamed from: a */
    public float f1908a;

    /* renamed from: b */
    public float f1909b;

    /* renamed from: c */
    public float f1910c;

    /* renamed from: d */
    public float f1911d;

    /* renamed from: e */
    public Path f1912e;

    /* renamed from: f */
    public Paint f1913f;

    /* renamed from: g */
    public RectF f1914g = new RectF();

    public C2658c(int i, float f, float f2, float f3, float f4) {
        this.f1908a = f;
        this.f1909b = f2;
        this.f1911d = f3;
        this.f1910c = f4;
        Paint paint = new Paint();
        this.f1913f = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f1913f.setAntiAlias(true);
        this.f1913f.setColor(i);
    }

    /* renamed from: a */
    public void m367a(int i, int i2) {
        RectF rectF = this.f1914g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = i;
        rectF.bottom = i2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f1912e == null) {
            this.f1912e = new Path();
        }
        this.f1912e.reset();
        Path path = this.f1912e;
        RectF rectF = this.f1914g;
        float f = this.f1908a;
        float f2 = this.f1909b;
        float f3 = this.f1911d;
        float f4 = this.f1910c;
        path.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CCW);
        this.f1912e.close();
        canvas.drawPath(this.f1912e, this.f1913f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f1913f.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1913f.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
