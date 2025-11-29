package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import p063c.p118i.p119a.p166b.p171p.C2577a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.c */
/* loaded from: classes.dex */
public final class C4906c extends AbstractC4919h<C4912e> {

    /* renamed from: c */
    private int f19000c = 1;

    /* renamed from: d */
    private float f19001d;

    /* renamed from: e */
    private float f19002e;

    /* renamed from: f */
    private float f19003f;

    public C4906c(C4912e c4912e) {
        super(c4912e);
    }

    /* renamed from: h */
    private void m9237h(Canvas canvas, Paint paint, float f, float f2, float f3, boolean z, RectF rectF) {
        float f4 = z ? -1.0f : 1.0f;
        canvas.save();
        canvas.rotate(f3);
        float f5 = f / 2.0f;
        float f6 = f4 * f2;
        canvas.drawRect((this.f19003f - f5) + f2, Math.min(0.0f, this.f19000c * f6), (this.f19003f + f5) - f2, Math.max(0.0f, f6 * this.f19000c), paint);
        canvas.translate((this.f19003f - f5) + f2, 0.0f);
        canvas.drawArc(rectF, 180.0f, (-f4) * 90.0f * this.f19000c, true, paint);
        canvas.translate(f - (f2 * 2.0f), 0.0f);
        canvas.drawArc(rectF, 0.0f, f4 * 90.0f * this.f19000c, true, paint);
        canvas.restore();
    }

    /* renamed from: i */
    private int m9236i() {
        S s = this.f19045a;
        return ((C4912e) s).f19019g + (((C4912e) s).f19020h * 2);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4919h
    /* renamed from: a */
    public void mo9174a(Canvas canvas, float f) {
        float f2;
        S s = this.f19045a;
        float f3 = (((C4912e) s).f19019g / 2.0f) + ((C4912e) s).f19020h;
        canvas.translate(f3, f3);
        canvas.rotate(-90.0f);
        float f4 = -f3;
        canvas.clipRect(f4, f4, f3, f3);
        S s2 = this.f19045a;
        this.f19000c = ((C4912e) s2).f19021i == 0 ? 1 : -1;
        this.f19001d = ((C4912e) s2).f18994a * f;
        this.f19002e = ((C4912e) s2).f18995b * f;
        this.f19003f = (((C4912e) s2).f19019g - ((C4912e) s2).f18994a) / 2.0f;
        if ((this.f19046b.mo9185j() && ((C4912e) this.f19045a).f18998e == 2) || (this.f19046b.mo9186i() && ((C4912e) this.f19045a).f18999f == 1)) {
            f2 = this.f19003f + (((1.0f - f) * ((C4912e) this.f19045a).f18994a) / 2.0f);
        } else if ((!this.f19046b.mo9185j() || ((C4912e) this.f19045a).f18998e != 1) && (!this.f19046b.mo9186i() || ((C4912e) this.f19045a).f18999f != 2)) {
            return;
        } else {
            f2 = this.f19003f - (((1.0f - f) * ((C4912e) this.f19045a).f18994a) / 2.0f);
        }
        this.f19003f = f2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4919h
    /* renamed from: b */
    public void mo9173b(Canvas canvas, Paint paint, float f, float f2, int i) {
        if (f == f2) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStrokeWidth(this.f19001d);
        int i2 = this.f19000c;
        float f3 = f * 360.0f * i2;
        float f4 = (f2 >= f ? f2 - f : (f2 + 1.0f) - f) * 360.0f * i2;
        float f5 = this.f19003f;
        canvas.drawArc(new RectF(-f5, -f5, f5, f5), f3, f4, false, paint);
        if (this.f19002e <= 0.0f || Math.abs(f4) >= 360.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        float f6 = this.f19002e;
        RectF rectF = new RectF(-f6, -f6, f6, f6);
        m9237h(canvas, paint, this.f19001d, this.f19002e, f3, true, rectF);
        m9237h(canvas, paint, this.f19001d, this.f19002e, f3 + f4, false, rectF);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4919h
    /* renamed from: c */
    public void mo9172c(Canvas canvas, Paint paint) {
        int m16678a = C2577a.m16678a(((C4912e) this.f19045a).f18997d, this.f19046b.getAlpha());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(m16678a);
        paint.setStrokeWidth(this.f19001d);
        float f = this.f19003f;
        canvas.drawArc(new RectF(-f, -f, f, f), 0.0f, 360.0f, false, paint);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4919h
    /* renamed from: d */
    public int mo9171d() {
        return m9236i();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4919h
    /* renamed from: e */
    public int mo9170e() {
        return m9236i();
    }
}
