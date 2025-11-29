package tencent.p329jq;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import tencent.p298iq.PaintDrawable;

/* renamed from: tencent.jq.a */
/* loaded from: classes.dex */
public class ArrowDrawable extends PaintDrawable {

    /* renamed from: b */
    public int f12011b = 0;

    /* renamed from: c */
    public int f12012c = 0;

    /* renamed from: d */
    public Path f12013d = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (!(this.f12011b == width && this.f12012c == height)) {
            this.f12013d.reset();
            float f = (width * 30) / 225;
            float f2 = f * 0.70710677f;
            float f3 = f / 0.70710677f;
            float f4 = width;
            float f5 = f4 / 2.0f;
            float f6 = height;
            this.f12013d.moveTo(f5, f6);
            float f7 = f6 / 2.0f;
            this.f12013d.lineTo(0.0f, f7);
            float f8 = f7 - f2;
            this.f12013d.lineTo(f2, f8);
            float f9 = f / 2.0f;
            float f10 = f5 - f9;
            float f11 = (f6 - f3) - f9;
            this.f12013d.lineTo(f10, f11);
            this.f12013d.lineTo(f10, 0.0f);
            float f12 = f5 + f9;
            this.f12013d.lineTo(f12, 0.0f);
            this.f12013d.lineTo(f12, f11);
            this.f12013d.lineTo(f4 - f2, f8);
            this.f12013d.lineTo(f4, f7);
            this.f12013d.close();
            this.f12011b = width;
            this.f12012c = height;
        }
        canvas.drawPath(this.f12013d, this.f10966a);
    }
}
