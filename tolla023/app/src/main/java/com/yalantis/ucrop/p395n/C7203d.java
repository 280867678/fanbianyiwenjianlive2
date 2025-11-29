package com.yalantis.ucrop.p395n;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: com.yalantis.ucrop.n.d */
/* loaded from: classes2.dex */
public class C7203d extends Drawable {

    /* renamed from: b */
    private Bitmap f29274b;

    /* renamed from: d */
    private int f29276d;

    /* renamed from: e */
    private int f29277e;

    /* renamed from: a */
    private final Paint f29273a = new Paint(2);

    /* renamed from: c */
    private int f29275c = 255;

    public C7203d(Bitmap bitmap) {
        m2798b(bitmap);
    }

    /* renamed from: a */
    public Bitmap m2799a() {
        return this.f29274b;
    }

    /* renamed from: b */
    public void m2798b(Bitmap bitmap) {
        this.f29274b = bitmap;
        if (bitmap != null) {
            this.f29276d = bitmap.getWidth();
            this.f29277e = this.f29274b.getHeight();
            return;
        }
        this.f29277e = 0;
        this.f29276d = 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f29274b;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.drawBitmap(this.f29274b, (Rect) null, getBounds(), this.f29273a);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f29275c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f29277e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f29276d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f29277e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f29276d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f29275c = i;
        this.f29273a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f29273a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f29273a.setFilterBitmap(z);
    }
}
