package com.scwang.smartrefresh.layout.internal;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.support.annotation.NonNull;

/* compiled from: ArrowDrawable.java */
/* loaded from: classes2.dex */
public class a extends b {
    private int b = 0;
    private int c = 0;
    private Path d = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (!(this.b == width && this.c == height)) {
            int i = (width * 30) / 225;
            this.d.reset();
            double d = i;
            float sin = (float) (Math.sin(0.7853981633974483d) * d);
            int i2 = width / 2;
            float f = height;
            this.d.moveTo(i2, f);
            float f2 = height / 2;
            this.d.lineTo(0.0f, f2);
            float f3 = f2 - sin;
            this.d.lineTo(sin, f3);
            int i3 = i / 2;
            float f4 = i2 - i3;
            float sin2 = (f - ((float) (d / Math.sin(0.7853981633974483d)))) - i3;
            this.d.lineTo(f4, sin2);
            this.d.lineTo(f4, 0.0f);
            float f5 = i2 + i3;
            this.d.lineTo(f5, 0.0f);
            this.d.lineTo(f5, sin2);
            float f6 = width;
            this.d.lineTo(f6 - sin, f3);
            this.d.lineTo(f6, f2);
            this.d.close();
            this.b = width;
            this.c = height;
        }
        canvas.drawPath(this.d, this.a);
    }
}
