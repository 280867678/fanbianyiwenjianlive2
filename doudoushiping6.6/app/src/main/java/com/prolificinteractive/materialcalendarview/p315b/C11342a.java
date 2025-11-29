package com.prolificinteractive.materialcalendarview.p315b;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.LineBackgroundSpan;

/* renamed from: com.prolificinteractive.materialcalendarview.b.a */
/* loaded from: classes4.dex */
public class C11342a implements LineBackgroundSpan {

    /* renamed from: a */
    public static final float f38857a = 3.0f;

    /* renamed from: b */
    private final float f38858b;

    /* renamed from: c */
    private final int f38859c;

    public C11342a() {
        this.f38858b = 3.0f;
        this.f38859c = 0;
    }

    public C11342a(int i) {
        this.f38858b = 3.0f;
        this.f38859c = i;
    }

    public C11342a(float f) {
        this.f38858b = f;
        this.f38859c = 0;
    }

    public C11342a(float f, int i) {
        this.f38858b = f;
        this.f38859c = i;
    }

    @Override // android.text.style.LineBackgroundSpan
    public void drawBackground(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, int i8) {
        int color = paint.getColor();
        int i9 = this.f38859c;
        if (i9 != 0) {
            paint.setColor(i9);
        }
        float f = this.f38858b;
        canvas.drawCircle((i + i2) / 2, i5 + f, f, paint);
        paint.setColor(color);
    }
}
