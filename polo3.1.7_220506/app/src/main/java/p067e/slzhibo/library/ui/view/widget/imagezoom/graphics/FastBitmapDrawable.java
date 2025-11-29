package p067e.slzhibo.library.ui.view.widget.imagezoom.graphics;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: e.t.a.h.f.k.s.a.a */
/* loaded from: classes2.dex */
public class FastBitmapDrawable extends Drawable implements IBitmapDrawable {

    /* renamed from: b */
    public Bitmap f19645b;

    /* renamed from: c */
    public Paint f19646c;

    /* renamed from: d */
    public int f19647d;

    /* renamed from: e */
    public int f19648e;

    public FastBitmapDrawable(Bitmap bitmap) {
        this.f19645b = bitmap;
        Bitmap bitmap2 = this.f19645b;
        if (bitmap2 != null) {
            this.f19647d = bitmap2.getWidth();
            this.f19648e = this.f19645b.getHeight();
        } else {
            this.f19647d = 0;
            this.f19648e = 0;
        }
        this.f19646c = new Paint();
        this.f19646c.setDither(true);
        this.f19646c.setFilterBitmap(true);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f19645b;
        if (bitmap != null && !bitmap.isRecycled()) {
            Rect bounds = getBounds();
            if (!bounds.isEmpty()) {
                canvas.drawBitmap(this.f19645b, (Rect) null, bounds, this.f19646c);
            } else {
                canvas.drawBitmap(this.f19645b, 0.0f, 0.0f, this.f19646c);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f19648e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f19647d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f19648e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f19647d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f19646c.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f19646c.setColorFilter(colorFilter);
    }
}
