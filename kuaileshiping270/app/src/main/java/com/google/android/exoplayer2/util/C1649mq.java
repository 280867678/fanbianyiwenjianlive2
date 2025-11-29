package com.google.android.exoplayer2.util;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import androidx.annotation.NonNull;

/* renamed from: com.google.android.exoplayer2.util.mq */
/* loaded from: classes3.dex */
public class C1649mq extends AbstractC1578kq {
    public int OooO0o0 = 0;
    public int OooO0o = 0;
    public final Path OooO0oO = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (!(this.OooO0o0 == width && this.OooO0o == height)) {
            this.OooO0oO.reset();
            float f = (width * 30) / 225;
            float f2 = f * 0.70710677f;
            float f3 = f / 0.70710677f;
            float f4 = width;
            float f5 = f4 / 2.0f;
            float f6 = height;
            this.OooO0oO.moveTo(f5, f6);
            float f7 = f6 / 2.0f;
            this.OooO0oO.lineTo(0.0f, f7);
            float f8 = f7 - f2;
            this.OooO0oO.lineTo(f2, f8);
            float f9 = f / 2.0f;
            float f10 = f5 - f9;
            float f11 = (f6 - f3) - f9;
            this.OooO0oO.lineTo(f10, f11);
            this.OooO0oO.lineTo(f10, 0.0f);
            float f12 = f5 + f9;
            this.OooO0oO.lineTo(f12, 0.0f);
            this.OooO0oO.lineTo(f12, f11);
            this.OooO0oO.lineTo(f4 - f2, f8);
            this.OooO0oO.lineTo(f4, f7);
            this.OooO0oO.close();
            this.OooO0o0 = width;
            this.OooO0o = height;
        }
        canvas.drawPath(this.OooO0oO, this.OooO0Oo);
    }
}
