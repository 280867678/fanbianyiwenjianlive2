package com.yalantis.ucrop.f;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: FastBitmapDrawable.java */
/* loaded from: classes2.dex */
public class d extends Drawable {

    /* renamed from: b  reason: collision with root package name */
    private Bitmap f9759b;

    /* renamed from: d  reason: collision with root package name */
    private int f9761d;
    private int e;

    /* renamed from: a  reason: collision with root package name */
    private final Paint f9758a = new Paint(2);

    /* renamed from: c  reason: collision with root package name */
    private int f9760c = 255;

    public d(Bitmap bitmap) {
        a(bitmap);
    }

    public Bitmap a() {
        return this.f9759b;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f9759b;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(this.f9759b, (Rect) null, getBounds(), this.f9758a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f9760c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f9761d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f9761d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f9760c = i;
        this.f9758a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f9758a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f9758a.setFilterBitmap(z);
    }

    public void a(Bitmap bitmap) {
        this.f9759b = bitmap;
        if (bitmap != null) {
            this.f9761d = this.f9759b.getWidth();
            this.e = this.f9759b.getHeight();
            return;
        }
        this.e = 0;
        this.f9761d = 0;
    }
}
