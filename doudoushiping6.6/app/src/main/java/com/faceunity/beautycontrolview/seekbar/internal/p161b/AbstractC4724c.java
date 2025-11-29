package com.faceunity.beautycontrolview.seekbar.internal.p161b;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;

/* renamed from: com.faceunity.beautycontrolview.seekbar.internal.b.c */
/* loaded from: classes4.dex */
public abstract class AbstractC4724c extends Drawable {

    /* renamed from: a */
    private ColorStateList f13843a;

    /* renamed from: c */
    private int f13845c;

    /* renamed from: d */
    private int f13846d = 255;

    /* renamed from: b */
    private final Paint f13844b = new Paint(1);

    /* renamed from: a */
    abstract void mo54922a(Canvas canvas, Paint paint);

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public AbstractC4724c(@AbstractC0208af ColorStateList colorStateList) {
        m54927b(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f13843a.isStateful() || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return m54929a(iArr) || super.setState(iArr);
    }

    /* renamed from: a */
    private boolean m54929a(int[] iArr) {
        int colorForState = this.f13843a.getColorForState(iArr, this.f13845c);
        if (colorForState == this.f13845c) {
            return false;
        }
        this.f13845c = colorForState;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f13844b.setColor(this.f13845c);
        this.f13844b.setAlpha(m54928b(Color.alpha(this.f13845c)));
        mo54922a(canvas, this.f13844b);
    }

    /* renamed from: b */
    public void m54927b(@AbstractC0208af ColorStateList colorStateList) {
        this.f13843a = colorStateList;
        this.f13845c = colorStateList.getDefaultColor();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f13846d = i;
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m54928b(int i) {
        int i2 = this.f13846d;
        return (i * (i2 + (i2 >> 7))) >> 8;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f13846d;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f13844b.setColorFilter(colorFilter);
    }
}
