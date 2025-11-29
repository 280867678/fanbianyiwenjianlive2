package com.niming.weipa.p274ui.hot_video.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.shapes.Shape;

/* renamed from: com.niming.weipa.ui.hot_video.widget.a */
/* loaded from: classes2.dex */
public class ColorsShape extends Shape {

    /* renamed from: a */
    private float f27961a;

    /* renamed from: b */
    private int[] f27962b;

    public ColorsShape(float f, int[] iArr) {
        this.f27961a = f;
        this.f27962b = iArr;
    }

    /* renamed from: a */
    public float m7834a() {
        return this.f27961a;
    }

    /* renamed from: a */
    public void m7833a(float f) {
        this.f27961a = f;
    }

    /* renamed from: b */
    public int[] m7831b() {
        return this.f27962b;
    }

    /* renamed from: a */
    public void m7832a(int[] iArr) {
        this.f27962b = iArr;
    }

    @Override // android.graphics.drawable.shapes.Shape
    public void draw(Canvas canvas, Paint paint) {
        float length = 1.0f / this.f27962b.length;
        paint.setStrokeWidth(this.f27961a);
        int i = 0;
        for (int i2 : this.f27962b) {
            paint.setColor(i2);
            i++;
            canvas.drawLine(i * length * getWidth(), getHeight() / 2.0f, i * length * getWidth(), getHeight() / 2.0f, paint);
        }
    }
}
