package com.yalantis.ucrop.p391n;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: com.yalantis.ucrop.n.d */
/* loaded from: classes2.dex */
public class C6834d extends Drawable {

    /* renamed from: b */
    private Bitmap f25667b;

    /* renamed from: d */
    private int f25669d;

    /* renamed from: e */
    private int f25670e;

    /* renamed from: a */
    private final Paint f25666a = new Paint(2);

    /* renamed from: c */
    private int f25668c = 255;

    public C6834d(Bitmap bitmap) {
        mo24388b(bitmap);
    }

    /* renamed from: a */
    public Bitmap mo24387a() {
        return this.f25667b;
    }

    /* renamed from: b */
    public void mo24388b(Bitmap bitmap) {
        this.f25667b = bitmap;
        if (bitmap != null) {
            this.f25669d = bitmap.getWidth();
            this.f25670e = this.f25667b.getHeight();
            return;
        }
        this.f25670e = 0;
        this.f25669d = 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f25667b;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.drawBitmap(this.f25667b, (Rect) null, getBounds(), this.f25666a);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f25668c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f25670e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f25669d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f25670e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f25669d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f25668c = i;
        this.f25666a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f25666a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f25666a.setFilterBitmap(z);
    }
}
