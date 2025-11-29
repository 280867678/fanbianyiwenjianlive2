package com.github.ybq.android.spinkit.sprite;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;

/* loaded from: classes.dex */
public abstract class ShapeSprite extends Sprite {

    /* renamed from: E */
    public Paint f13261E = new Paint();

    /* renamed from: F */
    public int f13262F;

    /* renamed from: G */
    public int f13263G;

    public ShapeSprite() {
        mo31191b(-1);
        this.f13261E.setAntiAlias(true);
        this.f13261E.setColor(this.f13262F);
    }

    @Override // com.github.ybq.android.spinkit.sprite.Sprite
    /* renamed from: a */
    public int mo31193a() {
        return this.f13263G;
    }

    /* renamed from: a */
    public abstract void mo31250a(Canvas canvas, Paint paint);

    @Override // com.github.ybq.android.spinkit.sprite.Sprite
    /* renamed from: b */
    public void mo31191b(int i) {
        this.f13263G = i;
        m31249r();
    }

    /* renamed from: r */
    public final void m31249r() {
        int alpha = getAlpha();
        int i = this.f13263G;
        this.f13262F = ((((i >>> 24) * (alpha + (alpha >> 7))) >> 8) << 24) | ((i << 8) >>> 8);
    }

    @Override // com.github.ybq.android.spinkit.sprite.Sprite, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        m31249r();
    }

    @Override // com.github.ybq.android.spinkit.sprite.Sprite, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f13261E.setColorFilter(colorFilter);
    }

    @Override // com.github.ybq.android.spinkit.sprite.Sprite
    /* renamed from: a */
    public final void mo31192a(Canvas canvas) {
        this.f13261E.setColor(this.f13262F);
        mo31250a(canvas, this.f13261E);
    }
}
