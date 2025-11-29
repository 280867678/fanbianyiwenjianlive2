package com.zzhoujay.markdown.style;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.BulletSpan;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class MarkDownBulletSpan extends BulletSpan {
    private static Path g;
    private static Path h;
    private final boolean a;
    private final int b;
    private final String c;
    private int d;
    private int e;
    private WeakReference<TextView> f;

    public MarkDownBulletSpan(int i, int i2, int i3, TextView textView) {
        super(40, i2);
        this.d = 0;
        this.d = i;
        if (i3 > 0) {
            int i4 = this.d;
            if (i4 == 1) {
                this.c = dp.b(i3);
            } else if (i4 >= 2) {
                this.c = dp.a(i3 - 1);
            } else {
                this.c = i3 + "";
            }
        } else {
            this.c = null;
        }
        this.a = true;
        this.b = i2;
        this.f = new WeakReference<>(textView);
    }

    @Override // android.text.style.BulletSpan, android.text.style.LeadingMarginSpan
    @TargetApi(11)
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        Path path;
        if (((Spanned) charSequence).getSpanStart(this) == i6) {
            int i8 = 0;
            if (this.a) {
                i8 = paint.getColor();
                paint.setColor(this.b);
            }
            if (this.c != null) {
                canvas.drawText(this.c + '.', ((i - paint.measureText(this.c)) + this.e) - 40.0f, i4, paint);
            } else {
                Paint.Style style = paint.getStyle();
                if (this.d == 1) {
                    paint.setStyle(Paint.Style.STROKE);
                } else {
                    paint.setStyle(Paint.Style.FILL);
                }
                if (canvas.isHardwareAccelerated()) {
                    if (this.d >= 2) {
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
                    canvas.translate((i + this.e) - 40, (i3 + i5) / 2.0f);
                    canvas.drawPath(path, paint);
                    canvas.restore();
                } else {
                    canvas.drawCircle((i + this.e) - 40, (i3 + i5) / 2.0f, 6.0f, paint);
                }
                paint.setStyle(style);
            }
            if (this.a) {
                paint.setColor(i8);
            }
        }
    }

    @Override // android.text.style.BulletSpan, android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        WeakReference<TextView> weakReference = this.f;
        TextView textView = weakReference != null ? weakReference.get() : null;
        if (this.c == null || textView == null) {
            this.e = ((this.d + 1) * 52) + 40;
        } else {
            this.e = (int) (((textView.getPaint().measureText(this.c) + 40.0f) * (this.d + 1)) + 40.0f);
        }
        return this.e;
    }

    public MarkDownBulletSpan(int i, int i2, int i3) {
        super(40, i2);
        this.d = 0;
        this.d = i;
        if (i3 <= 0) {
            this.c = null;
        } else if (i == 1) {
            this.c = dp.b(i3);
        } else if (i >= 2) {
            this.c = dp.a(i3 - 1);
        } else {
            this.c = i3 + "";
        }
        this.a = true;
        this.b = i2;
    }
}
