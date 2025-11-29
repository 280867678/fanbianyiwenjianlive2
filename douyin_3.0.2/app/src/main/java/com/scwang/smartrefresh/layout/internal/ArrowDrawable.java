package com.scwang.smartrefresh.layout.internal;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import androidx.annotation.NonNull;

/* renamed from: com.scwang.smartrefresh.layout.internal.a */
/* loaded from: classes2.dex */
public class ArrowDrawable extends PaintDrawable {

    /* renamed from: b */
    private int f29956b = 0;

    /* renamed from: c */
    private int f29957c = 0;

    /* renamed from: d */
    private Path f29958d = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (!(this.f29956b == width && this.f29957c == height)) {
            int i = (width * 30) / 225;
            this.f29958d.reset();
            double d = i;
            float sin = (float) (Math.sin(0.7853981633974483d) * d);
            int i2 = width / 2;
            float f = height;
            this.f29958d.moveTo(i2, f);
            float f2 = height / 2;
            this.f29958d.lineTo(0.0f, f2);
            float f3 = f2 - sin;
            this.f29958d.lineTo(sin, f3);
            int i3 = i / 2;
            float f4 = i2 - i3;
            float sin2 = (f - ((float) (d / Math.sin(0.7853981633974483d)))) - i3;
            this.f29958d.lineTo(f4, sin2);
            this.f29958d.lineTo(f4, 0.0f);
            float f5 = i2 + i3;
            this.f29958d.lineTo(f5, 0.0f);
            this.f29958d.lineTo(f5, sin2);
            float f6 = width;
            this.f29958d.lineTo(f6 - sin, f3);
            this.f29958d.lineTo(f6, f2);
            this.f29958d.close();
            this.f29956b = width;
            this.f29957c = height;
        }
        canvas.drawPath(this.f29958d, this.f29959a);
    }
}
