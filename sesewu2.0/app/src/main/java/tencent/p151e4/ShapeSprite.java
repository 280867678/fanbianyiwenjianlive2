package tencent.p151e4;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;

/* renamed from: tencent.e4.e */
/* loaded from: classes.dex */
public abstract class ShapeSprite extends Sprite {

    /* renamed from: B */
    public Paint f8206B;

    /* renamed from: C */
    public int f8207C;

    /* renamed from: D */
    public int f8208D = -1;

    public ShapeSprite() {
        m8948i();
        Paint paint = new Paint();
        this.f8206B = paint;
        paint.setAntiAlias(true);
        this.f8206B.setColor(this.f8207C);
    }

    @Override // tencent.p151e4.Sprite
    /* renamed from: b */
    public final void mo8942b(Canvas canvas) {
        this.f8206B.setColor(this.f8207C);
        mo8949h(canvas, this.f8206B);
    }

    @Override // tencent.p151e4.Sprite
    /* renamed from: c */
    public int mo8941c() {
        return this.f8208D;
    }

    @Override // tencent.p151e4.Sprite
    /* renamed from: e */
    public void mo8940e(int i) {
        this.f8208D = i;
        m8948i();
    }

    /* renamed from: h */
    public abstract void mo8949h(Canvas canvas, Paint paint);

    /* renamed from: i */
    public final void m8948i() {
        int i = this.f8232o;
        int i2 = this.f8208D;
        this.f8207C = ((((i2 >>> 24) * (i + (i >> 7))) >> 8) << 24) | ((i2 << 8) >>> 8);
    }

    @Override // tencent.p151e4.Sprite, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f8232o = i;
        m8948i();
    }

    @Override // tencent.p151e4.Sprite, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f8206B.setColorFilter(colorFilter);
    }
}
