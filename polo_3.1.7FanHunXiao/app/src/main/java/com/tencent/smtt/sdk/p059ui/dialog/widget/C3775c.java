package com.tencent.smtt.sdk.p059ui.dialog.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.c */
/* loaded from: classes2.dex */
public class C3775c extends Drawable {

    /* renamed from: a */
    public float f11342a;

    /* renamed from: b */
    public float f11343b;

    /* renamed from: c */
    public float f11344c;

    /* renamed from: d */
    public float f11345d;

    /* renamed from: e */
    public Path f11346e;

    /* renamed from: f */
    public Paint f11347f = new Paint();

    /* renamed from: g */
    public RectF f11348g = new RectF();

    public C3775c(int i, float f, float f2, float f3, float f4) {
        this.f11342a = f;
        this.f11343b = f2;
        this.f11345d = f3;
        this.f11344c = f4;
        this.f11347f.setStyle(Paint.Style.FILL);
        this.f11347f.setAntiAlias(true);
        this.f11347f.setColor(i);
    }

    /* renamed from: a */
    public void m11471a(int i, int i2) {
        RectF rectF = this.f11348g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = i;
        rectF.bottom = i2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f11346e == null) {
            this.f11346e = new Path();
        }
        this.f11346e.reset();
        Path path = this.f11346e;
        RectF rectF = this.f11348g;
        float f = this.f11342a;
        float f2 = this.f11343b;
        float f3 = this.f11345d;
        float f4 = this.f11344c;
        path.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CCW);
        this.f11346e.close();
        canvas.drawPath(this.f11346e, this.f11347f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f11347f.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11347f.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
