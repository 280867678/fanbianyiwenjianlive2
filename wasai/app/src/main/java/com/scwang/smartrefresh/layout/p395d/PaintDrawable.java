package com.scwang.smartrefresh.layout.p395d;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: com.scwang.smartrefresh.layout.d.d */
/* loaded from: classes.dex */
public abstract class PaintDrawable extends Drawable {

    /* renamed from: a */
    protected Paint f17757a = new Paint();

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public PaintDrawable() {
        this.f17757a.setStyle(Paint.Style.FILL);
        this.f17757a.setAntiAlias(true);
        this.f17757a.setColor(-5592406);
    }

    /* renamed from: a */
    public void m6500a(int i) {
        this.f17757a.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f17757a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f17757a.setColorFilter(colorFilter);
    }
}
