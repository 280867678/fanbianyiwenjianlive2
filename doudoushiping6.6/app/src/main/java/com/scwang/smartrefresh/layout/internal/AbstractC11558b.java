package com.scwang.smartrefresh.layout.internal;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: com.scwang.smartrefresh.layout.internal.b */
/* loaded from: classes4.dex */
public abstract class AbstractC11558b extends Drawable {

    /* renamed from: a */
    protected Paint f39656a = new Paint();

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC11558b() {
        this.f39656a.setStyle(Paint.Style.FILL);
        this.f39656a.setAntiAlias(true);
        this.f39656a.setColor(-5592406);
    }

    /* renamed from: a */
    public void m33229a(int i) {
        this.f39656a.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f39656a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f39656a.setColorFilter(colorFilter);
    }
}
