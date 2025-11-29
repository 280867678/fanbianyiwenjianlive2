package com.scwang.smart.refresh.classics;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.scwang.smart.drawable.PaintDrawable;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes2.dex */
public class ArrowDrawable extends PaintDrawable {

    /* renamed from: b */
    public int f32596b = 0;

    /* renamed from: c */
    public int f32597c = 0;

    /* renamed from: d */
    public Path f32598d = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (!(this.f32596b == width && this.f32597c == height)) {
            int i = (width * 30) / TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR;
            this.f32598d.reset();
            float f = i;
            float f2 = f * 0.70710677f;
            float f3 = f / 0.70710677f;
            float f4 = width;
            float f5 = f4 / 2.0f;
            float f6 = height;
            this.f32598d.moveTo(f5, f6);
            float f7 = f6 / 2.0f;
            this.f32598d.lineTo(0.0f, f7);
            float f8 = f7 - f2;
            this.f32598d.lineTo(f2, f8);
            float f9 = f / 2.0f;
            float f10 = f5 - f9;
            float f11 = (f6 - f3) - f9;
            this.f32598d.lineTo(f10, f11);
            this.f32598d.lineTo(f10, 0.0f);
            float f12 = f5 + f9;
            this.f32598d.lineTo(f12, 0.0f);
            this.f32598d.lineTo(f12, f11);
            this.f32598d.lineTo(f4 - f2, f8);
            this.f32598d.lineTo(f4, f7);
            this.f32598d.close();
            this.f32596b = width;
            this.f32597c = height;
        }
        canvas.drawPath(this.f32598d, this.f32590a);
    }
}
