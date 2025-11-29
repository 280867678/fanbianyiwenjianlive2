package com.tencent.smtt.sdk.p394ui.dialog.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.c */
/* loaded from: classes5.dex */
public class C13251c extends Drawable {

    /* renamed from: a */
    private float f46394a;

    /* renamed from: b */
    private float f46395b;

    /* renamed from: c */
    private float f46396c;

    /* renamed from: d */
    private float f46397d;

    /* renamed from: e */
    private Path f46398e;

    /* renamed from: f */
    private Paint f46399f = new Paint();

    /* renamed from: g */
    private RectF f46400g = new RectF();

    public C13251c(int i, float f, float f2, float f3, float f4) {
        this.f46394a = f;
        this.f46395b = f2;
        this.f46397d = f3;
        this.f46396c = f4;
        this.f46399f.setStyle(Paint.Style.FILL);
        this.f46399f.setAntiAlias(true);
        this.f46399f.setColor(i);
    }

    /* renamed from: a */
    public void m26732a(int i, int i2) {
        RectF rectF = this.f46400g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = i;
        rectF.bottom = i2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f46398e == null) {
            this.f46398e = new Path();
        }
        this.f46398e.reset();
        Path path = this.f46398e;
        RectF rectF = this.f46400g;
        float f = this.f46394a;
        float f2 = this.f46395b;
        float f3 = this.f46397d;
        float f4 = this.f46396c;
        path.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CCW);
        this.f46398e.close();
        canvas.drawPath(this.f46398e, this.f46399f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f46399f.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f46399f.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
