package com.tencent.smtt.sdk.p107ui.dialog.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.c */
public class C4712c extends Drawable {

    /* renamed from: a */
    private float f2687a;

    /* renamed from: b */
    private float f2688b;

    /* renamed from: c */
    private float f2689c;

    /* renamed from: d */
    private float f2690d;

    /* renamed from: e */
    private Path f2691e;

    /* renamed from: f */
    private Paint f2692f = new Paint();

    /* renamed from: g */
    private RectF f2693g;

    public C4712c(int i, float f, float f2, float f3, float f4) {
        this.f2687a = f;
        this.f2688b = f2;
        this.f2690d = f3;
        this.f2689c = f4;
        this.f2692f.setStyle(Paint.Style.FILL);
        this.f2692f.setAntiAlias(true);
        this.f2692f.setColor(i);
        this.f2693g = new RectF();
    }

    /* renamed from: a */
    public void mo52488a(int i, int i2) {
        RectF rectF = this.f2693g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = (float) i;
        rectF.bottom = (float) i2;
    }

    public void draw(Canvas canvas) {
        if (this.f2691e == null) {
            this.f2691e = new Path();
        }
        this.f2691e.reset();
        Path path = this.f2691e;
        RectF rectF = this.f2693g;
        float f = this.f2687a;
        float f2 = this.f2688b;
        float f3 = this.f2690d;
        float f4 = this.f2689c;
        path.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CCW);
        this.f2691e.close();
        canvas.drawPath(this.f2691e, this.f2692f);
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int i) {
        this.f2692f.setAlpha(i);
        invalidateSelf();
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f2692f.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
