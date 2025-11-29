package com.amazonaws.mobile.auth.core.signin.p090ui;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: com.amazonaws.mobile.auth.core.signin.ui.SplitBackgroundDrawable */
/* loaded from: classes2.dex */
public class SplitBackgroundDrawable extends Drawable {

    /* renamed from: d */
    private static final int f6541d = -1;

    /* renamed from: a */
    private Paint f6542a;

    /* renamed from: b */
    private int f6543b;

    /* renamed from: c */
    private int f6544c;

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

    public SplitBackgroundDrawable(int i) {
        this.f6543b = -1;
        this.f6542a = new Paint();
        this.f6544c = -1;
        m65696a(i);
    }

    public SplitBackgroundDrawable(int i, int i2) {
        this.f6543b = -1;
        this.f6542a = new Paint();
        this.f6544c = i2;
        m65696a(i);
    }

    /* renamed from: a */
    public void m65696a(int i) {
        this.f6543b = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        this.f6542a.setColor(this.f6544c);
        float height = this.f6543b < bounds.height() ? this.f6543b : bounds.height();
        canvas.drawRect(0.0f, 0.0f, bounds.width(), height, this.f6542a);
        this.f6542a.setColor(-1);
        canvas.drawRect(0.0f, height, bounds.width(), bounds.height(), this.f6542a);
    }
}
