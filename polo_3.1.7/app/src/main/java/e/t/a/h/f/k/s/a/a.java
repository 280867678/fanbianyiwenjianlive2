package e.t.a.h.f.k.s.a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: FastBitmapDrawable.java */
/* loaded from: classes2.dex */
public class a extends Drawable implements b {

    /* renamed from: b  reason: collision with root package name */
    public Bitmap f13577b;

    /* renamed from: c  reason: collision with root package name */
    public Paint f13578c;

    /* renamed from: d  reason: collision with root package name */
    public int f13579d;

    /* renamed from: e  reason: collision with root package name */
    public int f13580e;

    public a(Bitmap bitmap) {
        this.f13577b = bitmap;
        Bitmap bitmap2 = this.f13577b;
        if (bitmap2 != null) {
            this.f13579d = bitmap2.getWidth();
            this.f13580e = this.f13577b.getHeight();
        } else {
            this.f13579d = 0;
            this.f13580e = 0;
        }
        this.f13578c = new Paint();
        this.f13578c.setDither(true);
        this.f13578c.setFilterBitmap(true);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f13577b;
        if (bitmap != null && !bitmap.isRecycled()) {
            Rect bounds = getBounds();
            if (!bounds.isEmpty()) {
                canvas.drawBitmap(this.f13577b, (Rect) null, bounds, this.f13578c);
            } else {
                canvas.drawBitmap(this.f13577b, 0.0f, 0.0f, this.f13578c);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f13580e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f13579d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f13580e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f13579d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        this.f13578c.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f13578c.setColorFilter(colorFilter);
    }
}
