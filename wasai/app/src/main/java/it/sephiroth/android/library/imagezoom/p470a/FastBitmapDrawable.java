package it.sephiroth.android.library.imagezoom.p470a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: it.sephiroth.android.library.imagezoom.a.a */
/* loaded from: classes2.dex */
public class FastBitmapDrawable extends Drawable {

    /* renamed from: a */
    protected Bitmap f26393a;

    /* renamed from: b */
    protected Paint f26394b;

    /* renamed from: c */
    protected int f26395c;

    /* renamed from: d */
    protected int f26396d;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public FastBitmapDrawable(Bitmap bitmap) {
        this.f26393a = bitmap;
        Bitmap bitmap2 = this.f26393a;
        if (bitmap2 != null) {
            this.f26395c = bitmap2.getWidth();
            this.f26396d = this.f26393a.getHeight();
        } else {
            this.f26395c = 0;
            this.f26396d = 0;
        }
        this.f26394b = new Paint();
        this.f26394b.setDither(true);
        this.f26394b.setFilterBitmap(true);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f26393a;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(this.f26393a, 0.0f, 0.0f, this.f26394b);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f26394b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f26394b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f26395c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f26396d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f26395c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f26396d;
    }
}
