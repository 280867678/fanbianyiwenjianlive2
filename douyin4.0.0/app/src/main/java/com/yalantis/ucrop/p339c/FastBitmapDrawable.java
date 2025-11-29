package com.yalantis.ucrop.p339c;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: com.yalantis.ucrop.c.d */
/* loaded from: classes2.dex */
public class FastBitmapDrawable extends Drawable {

    /* renamed from: b */
    private Bitmap f35016b;

    /* renamed from: d */
    private int f35018d;

    /* renamed from: e */
    private int f35019e;

    /* renamed from: a */
    private final Paint f35015a = new Paint(2);

    /* renamed from: c */
    private int f35017c = 255;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public FastBitmapDrawable(Bitmap bitmap) {
        m4148a(bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f35016b;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(this.f35016b, (Rect) null, getBounds(), this.f35015a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f35015a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f35015a.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f35017c;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f35017c = i;
        this.f35015a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f35018d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f35019e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f35018d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f35019e;
    }

    /* renamed from: a */
    public Bitmap m4149a() {
        return this.f35016b;
    }

    /* renamed from: a */
    public void m4148a(Bitmap bitmap) {
        this.f35016b = bitmap;
        if (bitmap != null) {
            this.f35018d = this.f35016b.getWidth();
            this.f35019e = this.f35016b.getHeight();
            return;
        }
        this.f35019e = 0;
        this.f35018d = 0;
    }
}
