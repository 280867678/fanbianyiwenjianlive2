package com.zyp.cardview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

class YcCardViewJellybeanMr1 extends YcCardViewEclairMr1 {
    YcCardViewJellybeanMr1() {
    }

    public void initStatic() {
        YcRoundRectDrawableWithShadow.sRoundRectHelper = new RoundRectHelper() {
            public void drawRoundRect(Canvas canvas, RectF rectF, float f, Paint paint) {
                canvas.drawRoundRect(rectF, f, f, paint);
            }
        };
    }
}
