package com.yalantis.ucrop.p390n;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: com.yalantis.ucrop.n.d */
/* loaded from: classes2.dex */
public class C6861d extends Drawable {

    /* renamed from: b */
    private Bitmap f28516b;

    /* renamed from: d */
    private int f28518d;

    /* renamed from: e */
    private int f28519e;

    /* renamed from: a */
    private final Paint f28515a = new Paint(2);

    /* renamed from: c */
    private int f28517c = 255;

    public C6861d(Bitmap bitmap) {
        m2669b(bitmap);
    }

    /* renamed from: a */
    public Bitmap m2670a() {
        return this.f28516b;
    }

    /* renamed from: b */
    public void m2669b(Bitmap bitmap) {
        this.f28516b = bitmap;
        if (bitmap != null) {
            this.f28518d = bitmap.getWidth();
            this.f28519e = this.f28516b.getHeight();
            return;
        }
        this.f28519e = 0;
        this.f28518d = 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f28516b;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.drawBitmap(this.f28516b, (Rect) null, getBounds(), this.f28515a);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f28517c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f28519e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f28518d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f28519e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f28518d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f28517c = i;
        this.f28515a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f28515a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f28515a.setFilterBitmap(z);
    }
}
