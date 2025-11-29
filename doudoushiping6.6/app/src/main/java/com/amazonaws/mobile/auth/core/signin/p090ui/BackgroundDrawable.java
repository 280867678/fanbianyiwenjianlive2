package com.amazonaws.mobile.auth.core.signin.p090ui;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: com.amazonaws.mobile.auth.core.signin.ui.BackgroundDrawable */
/* loaded from: classes2.dex */
public class BackgroundDrawable extends Drawable {

    /* renamed from: c */
    private static final int f6536c = -1;

    /* renamed from: a */
    private Paint f6537a;

    /* renamed from: b */
    private int f6538b;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public BackgroundDrawable() {
        this.f6537a = new Paint();
        this.f6538b = -1;
    }

    public BackgroundDrawable(int i) {
        this.f6537a = new Paint();
        this.f6538b = i;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        this.f6537a.setColor(this.f6538b);
        canvas.drawRect(0.0f, 0.0f, bounds.width(), bounds.height(), this.f6537a);
    }
}
