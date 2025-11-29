package com.yalantis.ucrop.p310c;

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
    private Bitmap f31390b;

    /* renamed from: d */
    private int f31392d;

    /* renamed from: e */
    private int f31393e;

    /* renamed from: a */
    private final Paint f31389a = new Paint(2);

    /* renamed from: c */
    private int f31391c = 255;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public FastBitmapDrawable(Bitmap bitmap) {
        m4221a(bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f31390b;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(this.f31390b, (Rect) null, getBounds(), this.f31389a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f31389a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f31389a.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f31391c;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f31391c = i;
        this.f31389a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f31392d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f31393e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f31392d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f31393e;
    }

    /* renamed from: a */
    public Bitmap m4222a() {
        return this.f31390b;
    }

    /* renamed from: a */
    public void m4221a(Bitmap bitmap) {
        this.f31390b = bitmap;
        if (bitmap != null) {
            this.f31392d = this.f31390b.getWidth();
            this.f31393e = this.f31390b.getHeight();
            return;
        }
        this.f31393e = 0;
        this.f31392d = 0;
    }
}
