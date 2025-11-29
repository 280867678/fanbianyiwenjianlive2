package com.zzhoujay.markdown.style;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.QuoteSpan;

public class MarkDownQuoteSpan extends QuoteSpan {
    public int getLeadingMargin(boolean z) {
        return 55;
    }

    public MarkDownQuoteSpan() {
    }

    public MarkDownQuoteSpan(int i) {
        super(i);
    }

    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        Paint.Style style = paint.getStyle();
        int color = paint.getColor();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(getColor());
        canvas.drawRect((float) i, (float) i3, (float) (i + (i2 * 15)), (float) i5, paint);
        paint.setStyle(style);
        paint.setColor(color);
    }
}
