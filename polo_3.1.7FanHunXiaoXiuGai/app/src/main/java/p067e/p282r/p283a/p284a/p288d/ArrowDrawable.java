package p067e.p282r.p283a.p284a.p288d;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.support.annotation.NonNull;

/* renamed from: e.r.a.a.d.a */
/* loaded from: classes.dex */
public class ArrowDrawable extends PaintDrawable {

    /* renamed from: c */
    public int f17396c = 0;

    /* renamed from: d */
    public int f17397d = 0;

    /* renamed from: e */
    public Path f17398e = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (!(this.f17396c == width && this.f17397d == height)) {
            this.f17398e.reset();
            float f = (width * 30) / 225;
            float f2 = f * 0.70710677f;
            float f3 = f / 0.70710677f;
            float f4 = width;
            float f5 = f4 / 2.0f;
            float f6 = height;
            this.f17398e.moveTo(f5, f6);
            float f7 = f6 / 2.0f;
            this.f17398e.lineTo(0.0f, f7);
            float f8 = f7 - f2;
            this.f17398e.lineTo(f2, f8);
            float f9 = f / 2.0f;
            float f10 = f5 - f9;
            float f11 = (f6 - f3) - f9;
            this.f17398e.lineTo(f10, f11);
            this.f17398e.lineTo(f10, 0.0f);
            float f12 = f5 + f9;
            this.f17398e.lineTo(f12, 0.0f);
            this.f17398e.lineTo(f12, f11);
            this.f17398e.lineTo(f4 - f2, f8);
            this.f17398e.lineTo(f4, f7);
            this.f17398e.close();
            this.f17396c = width;
            this.f17397d = height;
        }
        canvas.drawPath(this.f17398e, this.f17399b);
    }
}
