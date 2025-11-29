package com.scwang.smartrefresh.layout.internal;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: com.scwang.smartrefresh.layout.internal.b */
/* loaded from: classes2.dex */
public abstract class PaintDrawable extends Drawable {

    /* renamed from: a */
    protected Paint f29959a = new Paint();

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public PaintDrawable() {
        this.f29959a.setStyle(Paint.Style.FILL);
        this.f29959a.setAntiAlias(true);
        this.f29959a.setColor(-5592406);
    }

    /* renamed from: a */
    public void m5794a(int i) {
        this.f29959a.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f29959a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f29959a.setColorFilter(colorFilter);
    }
}
