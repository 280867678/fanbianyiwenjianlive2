package e.r.a.a.d;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.support.annotation.NonNull;

/* compiled from: ArrowDrawable.java */
/* loaded from: classes.dex */
public class a extends b {

    /* renamed from: c  reason: collision with root package name */
    public int f11641c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f11642d = 0;

    /* renamed from: e  reason: collision with root package name */
    public Path f11643e = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (!(this.f11641c == width && this.f11642d == height)) {
            this.f11643e.reset();
            float f2 = (width * 30) / 225;
            float f3 = f2 * 0.70710677f;
            float f4 = f2 / 0.70710677f;
            float f5 = width;
            float f6 = f5 / 2.0f;
            float f7 = height;
            this.f11643e.moveTo(f6, f7);
            float f8 = f7 / 2.0f;
            this.f11643e.lineTo(0.0f, f8);
            float f9 = f8 - f3;
            this.f11643e.lineTo(f3, f9);
            float f10 = f2 / 2.0f;
            float f11 = f6 - f10;
            float f12 = (f7 - f4) - f10;
            this.f11643e.lineTo(f11, f12);
            this.f11643e.lineTo(f11, 0.0f);
            float f13 = f6 + f10;
            this.f11643e.lineTo(f13, 0.0f);
            this.f11643e.lineTo(f13, f12);
            this.f11643e.lineTo(f5 - f3, f9);
            this.f11643e.lineTo(f5, f8);
            this.f11643e.close();
            this.f11641c = width;
            this.f11642d = height;
        }
        canvas.drawPath(this.f11643e, this.f11644b);
    }
}
