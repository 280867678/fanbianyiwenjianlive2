package com.scwang.smart.refresh.classics;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import p063c.p247m.p248a.p249a.AbstractC3150a;

/* renamed from: com.scwang.smart.refresh.classics.a */
/* loaded from: classes.dex */
public class C6130a extends AbstractC3150a {

    /* renamed from: b */
    private int f22643b = 0;

    /* renamed from: c */
    private int f22644c = 0;

    /* renamed from: d */
    private Path f22645d = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (this.f22643b != width || this.f22644c != height) {
            this.f22645d.reset();
            float f = (width * 30) / 225;
            float f2 = f * 0.70710677f;
            float f3 = f / 0.70710677f;
            float f4 = width;
            float f5 = f4 / 2.0f;
            float f6 = height;
            this.f22645d.moveTo(f5, f6);
            float f7 = f6 / 2.0f;
            this.f22645d.lineTo(0.0f, f7);
            float f8 = f7 - f2;
            this.f22645d.lineTo(f2, f8);
            float f9 = f / 2.0f;
            float f10 = f5 - f9;
            float f11 = (f6 - f3) - f9;
            this.f22645d.lineTo(f10, f11);
            this.f22645d.lineTo(f10, 0.0f);
            float f12 = f5 + f9;
            this.f22645d.lineTo(f12, 0.0f);
            this.f22645d.lineTo(f12, f11);
            this.f22645d.lineTo(f4 - f2, f8);
            this.f22645d.lineTo(f4, f7);
            this.f22645d.close();
            this.f22643b = width;
            this.f22644c = height;
        }
        canvas.drawPath(this.f22645d, this.f13191a);
    }
}
