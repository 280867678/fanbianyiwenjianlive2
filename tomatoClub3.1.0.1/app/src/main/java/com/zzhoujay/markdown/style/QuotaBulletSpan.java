package com.zzhoujay.markdown.style;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.QuoteSpan;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class QuotaBulletSpan extends QuoteSpan {
    private static Path g;
    private static Path h;
    private final String a;
    private int b;
    private int c;
    private int d;
    private WeakReference<TextView> e;
    private int f;

    public QuotaBulletSpan(int i, int i2, int i3, int i4, int i5, TextView textView) {
        super(i3);
        this.b = 0;
        this.f = i;
        this.b = i2;
        if (i5 <= 0) {
            this.a = null;
        } else if (i2 == 1) {
            this.a = dp.b(i5);
        } else if (i2 >= 2) {
            this.a = dp.a(i5 - 1);
        } else {
            this.a = i5 + "";
        }
        this.c = i4;
        this.e = new WeakReference<>(textView);
    }

    @Override // android.text.style.QuoteSpan, android.text.style.LeadingMarginSpan
    @TargetApi(11)
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        Path path;
        Paint.Style style = paint.getStyle();
        int color = paint.getColor();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(getColor());
        for (int i8 = 0; i8 <= this.f; i8++) {
            int i9 = (i8 * 55) + i;
            canvas.drawRect(i9, i3, i9 + (i2 * 15), i5, paint);
        }
        paint.setStyle(style);
        paint.setColor(color);
        if (((Spanned) charSequence).getSpanStart(this) == i6) {
            int color2 = paint.getColor();
            paint.setColor(this.c);
            if (this.a != null) {
                canvas.drawText(this.a + '.', ((i - paint.measureText(this.a)) + this.d) - 40.0f, i4, paint);
            } else {
                Paint.Style style2 = paint.getStyle();
                if (this.b == 1) {
                    paint.setStyle(Paint.Style.STROKE);
                } else {
                    paint.setStyle(Paint.Style.FILL);
                }
                if (canvas.isHardwareAccelerated()) {
                    if (this.b >= 2) {
                        if (h == null) {
                            h = new Path();
                            h.addRect(-7.2000003f, -7.2000003f, 7.2000003f, 7.2000003f, Path.Direction.CW);
                        }
                        path = h;
                    } else {
                        if (g == null) {
                            g = new Path();
                            g.addCircle(0.0f, 0.0f, 7.2000003f, Path.Direction.CW);
                        }
                        path = g;
                    }
                    canvas.save();
                    canvas.translate((this.d + i) - 40, (i3 + i5) / 2.0f);
                    canvas.drawPath(path, paint);
                    canvas.restore();
                } else {
                    canvas.drawCircle((this.d + i) - 40, (i3 + i5) / 2.0f, 6.0f, paint);
                }
                paint.setStyle(style2);
            }
            paint.setColor(color2);
        }
    }

    @Override // android.text.style.QuoteSpan, android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        int i;
        if (this.e == null && (i = this.d) != 0) {
            return i;
        }
        TextView textView = this.e.get();
        if (this.a == null || textView == null) {
            this.d = ((this.b + 1) * 52) + 40;
        } else {
            this.d = (int) (((textView.getPaint().measureText(this.a) + 40.0f) * (this.b + 1)) + 40.0f);
        }
        this.d += (this.f + 1) * 55;
        return this.d;
    }
}
