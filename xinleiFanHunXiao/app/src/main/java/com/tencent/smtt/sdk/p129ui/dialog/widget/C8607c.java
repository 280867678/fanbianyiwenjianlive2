package com.tencent.smtt.sdk.p129ui.dialog.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.c */
/* loaded from: classes12.dex */
public class C8607c extends Drawable {

    /* renamed from: a */
    private float f3939a;

    /* renamed from: b */
    private float f3940b;

    /* renamed from: c */
    private float f3941c;

    /* renamed from: d */
    private float f3942d;

    /* renamed from: e */
    private Path f3943e;

    /* renamed from: f */
    private Paint f3944f = new Paint();

    /* renamed from: g */
    private RectF f3945g = new RectF();

    public C8607c(int i, float f, float f2, float f3, float f4) {
        this.f3939a = f;
        this.f3940b = f2;
        this.f3942d = f3;
        this.f3941c = f4;
        this.f3944f.setStyle(Paint.Style.FILL);
        this.f3944f.setAntiAlias(true);
        this.f3944f.setColor(i);
    }

    /* renamed from: a */
    public void m658a(int i, int i2) {
        RectF rectF = this.f3945g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = i;
        rectF.bottom = i2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f3943e == null) {
            this.f3943e = new Path();
        }
        this.f3943e.reset();
        Path path = this.f3943e;
        RectF rectF = this.f3945g;
        float f = this.f3939a;
        float f2 = this.f3940b;
        float f3 = this.f3942d;
        float f4 = this.f3941c;
        path.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CCW);
        this.f3943e.close();
        canvas.drawPath(this.f3943e, this.f3944f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f3944f.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3944f.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
