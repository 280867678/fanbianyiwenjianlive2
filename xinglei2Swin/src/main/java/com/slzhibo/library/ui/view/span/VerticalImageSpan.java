package com.slzhibo.library.ui.view.span;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.FontMetricsInt;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

public class VerticalImageSpan extends ImageSpan {
    public VerticalImageSpan(Drawable drawable) {
        super(drawable);
    }

    public VerticalImageSpan(Context context, Bitmap bitmap) {
        super(context, bitmap);
    }

    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, FontMetricsInt fontMetricsInt) {
        charSequence = getDrawable().getBounds();
        if (fontMetricsInt != null) {
            paint = paint.getFontMetricsInt();
            i = paint.bottom - paint.top;
            paint = (charSequence.bottom - charSequence.top) / 2;
            i /= 4;
            i2 = paint - i;
            paint = -(paint + i);
            fontMetricsInt.ascent = paint;
            fontMetricsInt.top = paint;
            fontMetricsInt.bottom = i2;
            fontMetricsInt.descent = i2;
        }
        return charSequence.right;
    }

    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        try {
            charSequence = getDrawable();
            canvas.save();
            canvas.translate(f, (float) ((((i5 - i3) - charSequence.getBounds().bottom) / 2) + i3));
            charSequence.draw(canvas);
            canvas.restore();
        } catch (Canvas canvas2) {
            canvas2.printStackTrace();
        }
    }
}
