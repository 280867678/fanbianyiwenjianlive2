package com.scwang.smartrefresh.layout.internal;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.support.annotation.AbstractC0208af;

/* renamed from: com.scwang.smartrefresh.layout.internal.a */
/* loaded from: classes4.dex */
public class C11557a extends AbstractC11558b {

    /* renamed from: b */
    private int f39653b = 0;

    /* renamed from: c */
    private int f39654c = 0;

    /* renamed from: d */
    private Path f39655d = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(@AbstractC0208af Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (!(this.f39653b == width && this.f39654c == height)) {
            this.f39655d.reset();
            float f = (width * 30) / 225;
            float f2 = f * 0.70710677f;
            float f3 = f / 0.70710677f;
            float f4 = width;
            float f5 = f4 / 2.0f;
            float f6 = height;
            this.f39655d.moveTo(f5, f6);
            float f7 = f6 / 2.0f;
            this.f39655d.lineTo(0.0f, f7);
            float f8 = f7 - f2;
            this.f39655d.lineTo(f2, f8);
            float f9 = f / 2.0f;
            float f10 = f5 - f9;
            float f11 = (f6 - f3) - f9;
            this.f39655d.lineTo(f10, f11);
            this.f39655d.lineTo(f10, 0.0f);
            float f12 = f5 + f9;
            this.f39655d.lineTo(f12, 0.0f);
            this.f39655d.lineTo(f12, f11);
            this.f39655d.lineTo(f4 - f2, f8);
            this.f39655d.lineTo(f4, f7);
            this.f39655d.close();
            this.f39653b = width;
            this.f39654c = height;
        }
        canvas.drawPath(this.f39655d, this.f39656a);
    }
}
