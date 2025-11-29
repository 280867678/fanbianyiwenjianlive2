package com.tencent.smtt.sdk.p378ui.dialog.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.c */
/* loaded from: classes2.dex */
public class C4864c extends Drawable {

    /* renamed from: a */
    public float f33710a;

    /* renamed from: b */
    public float f33711b;

    /* renamed from: c */
    public float f33712c;

    /* renamed from: d */
    public float f33713d;

    /* renamed from: e */
    public Path f33714e;

    /* renamed from: f */
    public Paint f33715f = new Paint();

    /* renamed from: g */
    public RectF f33716g = new RectF();

    public C4864c(int i, float f, float f2, float f3, float f4) {
        this.f33710a = f;
        this.f33711b = f2;
        this.f33713d = f3;
        this.f33712c = f4;
        this.f33715f.setStyle(Paint.Style.FILL);
        this.f33715f.setAntiAlias(true);
        this.f33715f.setColor(i);
    }

    /* renamed from: a */
    public void m7738a(int i, int i2) {
        RectF rectF = this.f33716g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = i;
        rectF.bottom = i2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f33714e == null) {
            this.f33714e = new Path();
        }
        this.f33714e.reset();
        Path path = this.f33714e;
        RectF rectF = this.f33716g;
        float f = this.f33710a;
        float f2 = this.f33711b;
        float f3 = this.f33713d;
        float f4 = this.f33712c;
        path.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CCW);
        this.f33714e.close();
        canvas.drawPath(this.f33714e, this.f33715f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f33715f.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f33715f.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
