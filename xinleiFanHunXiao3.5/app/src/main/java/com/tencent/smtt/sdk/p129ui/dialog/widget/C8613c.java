package com.tencent.smtt.sdk.p129ui.dialog.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.c */
/* loaded from: classes9.dex */
public class C8613c extends Drawable {

    /* renamed from: a */
    private float f3937a;

    /* renamed from: b */
    private float f3938b;

    /* renamed from: c */
    private float f3939c;

    /* renamed from: d */
    private float f3940d;

    /* renamed from: e */
    private Path f3941e;

    /* renamed from: f */
    private Paint f3942f = new Paint();

    /* renamed from: g */
    private RectF f3943g = new RectF();

    public C8613c(int i, float f, float f2, float f3, float f4) {
        this.f3937a = f;
        this.f3938b = f2;
        this.f3940d = f3;
        this.f3939c = f4;
        this.f3942f.setStyle(Paint.Style.FILL);
        this.f3942f.setAntiAlias(true);
        this.f3942f.setColor(i);
    }

    /* renamed from: a */
    public void m531a(int i, int i2) {
        RectF rectF = this.f3943g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = i;
        rectF.bottom = i2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f3941e == null) {
            this.f3941e = new Path();
        }
        this.f3941e.reset();
        Path path = this.f3941e;
        RectF rectF = this.f3943g;
        float f = this.f3937a;
        float f2 = this.f3938b;
        float f3 = this.f3940d;
        float f4 = this.f3939c;
        path.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CCW);
        this.f3941e.close();
        canvas.drawPath(this.f3941e, this.f3942f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f3942f.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3942f.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
