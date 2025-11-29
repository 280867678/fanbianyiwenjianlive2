package com.zzhoujay.markdown.style;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.style.ReplacementSpan;

/* compiled from: CodeSpan.java */
/* loaded from: classes2.dex */
public class b extends ReplacementSpan {
    private Drawable a;
    private float b;
    private int c;

    public b(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(10.0f);
        this.a = gradientDrawable;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6 = (int) f;
        this.a.setBounds(i6, i3, this.c + i6, i5);
        this.a.draw(canvas);
        canvas.drawText(charSequence, i, i2, f + this.b, i4, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        this.b = paint.measureText("t");
        this.c = (int) (paint.measureText(charSequence, i, i2) + (this.b * 2.0f));
        return this.c;
    }
}
