package com.scwang.smart.refresh.classics;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import p063c.p247m.p248a.p249a.AbstractC3168a;

/* renamed from: com.scwang.smart.refresh.classics.a */
/* loaded from: classes.dex */
public class C6157a extends AbstractC3168a {

    /* renamed from: b */
    private int f24795b = 0;

    /* renamed from: c */
    private int f24796c = 0;

    /* renamed from: d */
    private Path f24797d = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (this.f24795b != width || this.f24796c != height) {
            this.f24797d.reset();
            float f = (width * 30) / 225;
            float f2 = f * 0.70710677f;
            float f3 = f / 0.70710677f;
            float f4 = width;
            float f5 = f4 / 2.0f;
            float f6 = height;
            this.f24797d.moveTo(f5, f6);
            float f7 = f6 / 2.0f;
            this.f24797d.lineTo(0.0f, f7);
            float f8 = f7 - f2;
            this.f24797d.lineTo(f2, f8);
            float f9 = f / 2.0f;
            float f10 = f5 - f9;
            float f11 = (f6 - f3) - f9;
            this.f24797d.lineTo(f10, f11);
            this.f24797d.lineTo(f10, 0.0f);
            float f12 = f5 + f9;
            this.f24797d.lineTo(f12, 0.0f);
            this.f24797d.lineTo(f12, f11);
            this.f24797d.lineTo(f4 - f2, f8);
            this.f24797d.lineTo(f4, f7);
            this.f24797d.close();
            this.f24795b = width;
            this.f24796c = height;
        }
        canvas.drawPath(this.f24797d, this.f13197a);
    }
}
