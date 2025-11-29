package com.tencent.smtt.sdk.ui.dialog.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Path.Direction;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

public class c extends Drawable {
    private float a;
    private float b;
    private float c;
    private float d;
    private Path e;
    private Paint f = new Paint();
    private RectF g;

    public c(int i, float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.d = f3;
        this.c = f4;
        this.f.setStyle(Style.FILL);
        this.f.setAntiAlias(true);
        this.f.setColor(i);
        this.g = new RectF();
    }

    public void a(int i, int i2) {
        RectF rectF = this.g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = (float) i;
        rectF.bottom = (float) i2;
    }

    public void draw(Canvas canvas) {
        if (this.e == null) {
            this.e = new Path();
        }
        this.e.reset();
        Path path = this.e;
        RectF rectF = this.g;
        r2 = new float[8];
        float f = this.a;
        r2[0] = f;
        r2[1] = f;
        f = this.b;
        r2[2] = f;
        r2[3] = f;
        f = this.d;
        r2[4] = f;
        r2[5] = f;
        f = this.c;
        r2[6] = f;
        r2[7] = f;
        path.addRoundRect(rectF, r2, Direction.CCW);
        this.e.close();
        canvas.drawPath(this.e, this.f);
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int i) {
        this.f.setAlpha(i);
        invalidateSelf();
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
