package com.scwang.smartrefresh.layout.internal;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import androidx.annotation.NonNull;

/* compiled from: ArrowDrawable.java */
/* loaded from: classes2.dex */
public class a extends b {
    private int p0 = 0;
    private int q0 = 0;
    private Path r0 = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (!(this.p0 == width && this.q0 == height)) {
            int i = (width * 30) / 225;
            this.r0.reset();
            double d2 = i;
            float sin = (float) (Math.sin(0.7853981633974483d) * d2);
            int i2 = width / 2;
            float f = height;
            this.r0.moveTo(i2, f);
            float f2 = height / 2;
            this.r0.lineTo(0.0f, f2);
            float f3 = f2 - sin;
            this.r0.lineTo(sin, f3);
            int i3 = i / 2;
            float f4 = i2 - i3;
            float sin2 = (f - ((float) (d2 / Math.sin(0.7853981633974483d)))) - i3;
            this.r0.lineTo(f4, sin2);
            this.r0.lineTo(f4, 0.0f);
            float f5 = i2 + i3;
            this.r0.lineTo(f5, 0.0f);
            this.r0.lineTo(f5, sin2);
            float f6 = width;
            this.r0.lineTo(f6 - sin, f3);
            this.r0.lineTo(f6, f2);
            this.r0.close();
            this.p0 = width;
            this.q0 = height;
        }
        canvas.drawPath(this.r0, this.o0);
    }
}
