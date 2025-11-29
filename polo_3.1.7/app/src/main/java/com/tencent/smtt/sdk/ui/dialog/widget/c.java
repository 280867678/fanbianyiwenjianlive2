package com.tencent.smtt.sdk.ui.dialog.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public class c extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public float f7214a;

    /* renamed from: b  reason: collision with root package name */
    public float f7215b;

    /* renamed from: c  reason: collision with root package name */
    public float f7216c;

    /* renamed from: d  reason: collision with root package name */
    public float f7217d;

    /* renamed from: e  reason: collision with root package name */
    public Path f7218e;

    /* renamed from: f  reason: collision with root package name */
    public Paint f7219f = new Paint();

    /* renamed from: g  reason: collision with root package name */
    public RectF f7220g = new RectF();

    public c(int i2, float f2, float f3, float f4, float f5) {
        this.f7214a = f2;
        this.f7215b = f3;
        this.f7217d = f4;
        this.f7216c = f5;
        this.f7219f.setStyle(Paint.Style.FILL);
        this.f7219f.setAntiAlias(true);
        this.f7219f.setColor(i2);
    }

    public void a(int i2, int i3) {
        RectF rectF = this.f7220g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = i2;
        rectF.bottom = i3;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f7218e == null) {
            this.f7218e = new Path();
        }
        this.f7218e.reset();
        Path path = this.f7218e;
        RectF rectF = this.f7220g;
        float f2 = this.f7214a;
        float f3 = this.f7215b;
        float f4 = this.f7217d;
        float f5 = this.f7216c;
        path.addRoundRect(rectF, new float[]{f2, f2, f3, f3, f4, f4, f5, f5}, Path.Direction.CCW);
        this.f7218e.close();
        canvas.drawPath(this.f7218e, this.f7219f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        this.f7219f.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f7219f.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
