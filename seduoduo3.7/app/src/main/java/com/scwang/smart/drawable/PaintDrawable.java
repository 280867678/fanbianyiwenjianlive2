package com.scwang.smart.drawable;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public abstract class PaintDrawable extends Drawable {

    /* renamed from: a */
    public Paint f32590a = new Paint();

    public PaintDrawable() {
        this.f32590a.setStyle(Paint.Style.FILL);
        this.f32590a.setAntiAlias(true);
        this.f32590a.setColor(-5592406);
    }

    /* renamed from: a */
    public void m8584a(int i) {
        this.f32590a.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f32590a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f32590a.setColorFilter(colorFilter);
    }
}
