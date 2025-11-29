package com.niming.weipa.ui.hot_video.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.shapes.Shape;

/* compiled from: ColorsShape.java */
/* loaded from: classes2.dex */
public class a extends Shape {
    private float o0;
    private int[] p0;

    public a(float f, int[] iArr) {
        this.o0 = f;
        this.p0 = iArr;
    }

    public void a(float f) {
        this.o0 = f;
    }

    public int[] c() {
        return this.p0;
    }

    public float d() {
        return this.o0;
    }

    @Override // android.graphics.drawable.shapes.Shape
    public void draw(Canvas canvas, Paint paint) {
        float length = 1.0f / this.p0.length;
        paint.setStrokeWidth(this.o0);
        int i = 0;
        for (int i2 : this.p0) {
            paint.setColor(i2);
            i++;
            canvas.drawLine(i * length * getWidth(), getHeight() / 2.0f, i * length * getWidth(), getHeight() / 2.0f, paint);
        }
    }

    public void a(int[] iArr) {
        this.p0 = iArr;
    }
}
