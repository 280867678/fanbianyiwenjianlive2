package com.niming.weipa.p298ui.hot_video.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.shapes.Shape;

/* renamed from: com.niming.weipa.ui.hot_video.widget.a */
/* loaded from: classes2.dex */
public class ColorsShape extends Shape {

    /* renamed from: a */
    private float f30972a;

    /* renamed from: b */
    private int[] f30973b;

    public ColorsShape(float f, int[] iArr) {
        this.f30972a = f;
        this.f30973b = iArr;
    }

    /* renamed from: a */
    public float m8837a() {
        return this.f30972a;
    }

    /* renamed from: a */
    public void m8836a(float f) {
        this.f30972a = f;
    }

    /* renamed from: b */
    public int[] m8834b() {
        return this.f30973b;
    }

    /* renamed from: a */
    public void m8835a(int[] iArr) {
        this.f30973b = iArr;
    }

    @Override // android.graphics.drawable.shapes.Shape
    public void draw(Canvas canvas, Paint paint) {
        float length = 1.0f / this.f30973b.length;
        paint.setStrokeWidth(this.f30972a);
        int i = 0;
        for (int i2 : this.f30973b) {
            paint.setColor(i2);
            i++;
            canvas.drawLine(i * length * getWidth(), getHeight() / 2.0f, i * length * getWidth(), getHeight() / 2.0f, paint);
        }
    }
}
