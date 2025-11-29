package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import p063c.p118i.p119a.p166b.p171p.C2559a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.c */
/* loaded from: classes.dex */
public final class C4882c extends AbstractC4895h<C4888e> {

    /* renamed from: c */
    private int f18987c = 1;

    /* renamed from: d */
    private float f18988d;

    /* renamed from: e */
    private float f18989e;

    /* renamed from: f */
    private float f18990f;

    public C4882c(C4888e c4888e) {
        super(c4888e);
    }

    /* renamed from: h */
    private void m21792h(Canvas canvas, Paint paint, float f, float f2, float f3, boolean z, RectF rectF) {
        float f4 = z ? -1.0f : 1.0f;
        canvas.save();
        canvas.rotate(f3);
        float f5 = f / 2.0f;
        float f6 = f4 * f2;
        canvas.drawRect((this.f18990f - f5) + f2, Math.min(0.0f, this.f18987c * f6), (this.f18990f + f5) - f2, Math.max(0.0f, f6 * this.f18987c), paint);
        canvas.translate((this.f18990f - f5) + f2, 0.0f);
        canvas.drawArc(rectF, 180.0f, (-f4) * 90.0f * this.f18987c, true, paint);
        canvas.translate(f - (f2 * 2.0f), 0.0f);
        canvas.drawArc(rectF, 0.0f, f4 * 90.0f * this.f18987c, true, paint);
        canvas.restore();
    }

    /* renamed from: i */
    private int m21793i() {
        S s = this.f19032a;
        return ((C4888e) s).f19006g + (((C4888e) s).f19007h * 2);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4895h
    /* renamed from: a */
    public void mo17686a(Canvas canvas, float f) {
        float f2;
        S s = this.f19032a;
        float f3 = (((C4888e) s).f19006g / 2.0f) + ((C4888e) s).f19007h;
        canvas.translate(f3, f3);
        canvas.rotate(-90.0f);
        float f4 = -f3;
        canvas.clipRect(f4, f4, f3, f3);
        S s2 = this.f19032a;
        this.f18987c = ((C4888e) s2).f19008i == 0 ? 1 : -1;
        this.f18988d = ((C4888e) s2).f18981a * f;
        this.f18989e = ((C4888e) s2).f18982b * f;
        this.f18990f = (((C4888e) s2).f19006g - ((C4888e) s2).f18981a) / 2.0f;
        if ((this.f19033b.mo17718j() && ((C4888e) this.f19032a).f18985e == 2) || (this.f19033b.mo17716i() && ((C4888e) this.f19032a).f18986f == 1)) {
            f2 = this.f18990f + (((1.0f - f) * ((C4888e) this.f19032a).f18981a) / 2.0f);
        } else if ((!this.f19033b.mo17718j() || ((C4888e) this.f19032a).f18985e != 1) && (!this.f19033b.mo17716i() || ((C4888e) this.f19032a).f18986f != 2)) {
            return;
        } else {
            f2 = this.f18990f - (((1.0f - f) * ((C4888e) this.f19032a).f18981a) / 2.0f);
        }
        this.f18990f = f2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4895h
    /* renamed from: b */
    public void mo17687b(Canvas canvas, Paint paint, float f, float f2, int i) {
        if (f == f2) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStrokeWidth(this.f18988d);
        int i2 = this.f18987c;
        float f3 = f * 360.0f * i2;
        float f4 = (f2 >= f ? f2 - f : (f2 + 1.0f) - f) * 360.0f * i2;
        float f5 = this.f18990f;
        canvas.drawArc(new RectF(-f5, -f5, f5, f5), f3, f4, false, paint);
        if (this.f18989e <= 0.0f || Math.abs(f4) >= 360.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        float f6 = this.f18989e;
        RectF rectF = new RectF(-f6, -f6, f6, f6);
        m21792h(canvas, paint, this.f18988d, this.f18989e, f3, true, rectF);
        m21792h(canvas, paint, this.f18988d, this.f18989e, f3 + f4, false, rectF);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4895h
    /* renamed from: c */
    public void mo17688c(Canvas canvas, Paint paint) {
        int m12738a = C2559a.m12738a(((C4888e) this.f19032a).f18984d, this.f19033b.getAlpha());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(m12738a);
        paint.setStrokeWidth(this.f18988d);
        float f = this.f18990f;
        canvas.drawArc(new RectF(-f, -f, f, f), 0.0f, 360.0f, false, paint);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4895h
    /* renamed from: d */
    public int mo17689d() {
        return m21793i();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4895h
    /* renamed from: e */
    public int mo17690e() {
        return m21793i();
    }
}
