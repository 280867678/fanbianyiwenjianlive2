package com.github.ybq.android.spinkit.p186b;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;

/* renamed from: com.github.ybq.android.spinkit.b.e */
/* loaded from: classes4.dex */
public abstract class AbstractC5863e extends AbstractC5864f {

    /* renamed from: m */
    private Paint f16913m = new Paint();

    /* renamed from: n */
    private int f16914n;

    /* renamed from: o */
    private int f16915o;

    /* renamed from: a */
    public abstract void mo51379a(Canvas canvas, Paint paint);

    public AbstractC5863e() {
        mo51320a(-1);
        this.f16913m.setAntiAlias(true);
        this.f16913m.setColor(this.f16914n);
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f
    /* renamed from: a */
    public void mo51320a(int i) {
        this.f16915o = i;
        m51377t();
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f
    /* renamed from: b */
    public int mo51318b() {
        return this.f16915o;
    }

    /* renamed from: c */
    public int m51378c() {
        return this.f16914n;
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        m51377t();
    }

    /* renamed from: t */
    private void m51377t() {
        int alpha = getAlpha();
        int i = this.f16915o;
        this.f16914n = ((((i >>> 24) * (alpha + (alpha >> 7))) >> 8) << 24) | ((i << 8) >>> 8);
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f16913m.setColorFilter(colorFilter);
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f
    /* renamed from: a_ */
    protected final void mo51319a_(Canvas canvas) {
        this.f16913m.setColor(this.f16914n);
        mo51379a(canvas, this.f16913m);
    }
}
