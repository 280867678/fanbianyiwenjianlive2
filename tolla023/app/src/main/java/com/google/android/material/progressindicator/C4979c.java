package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import p063c.p120j.p121a.p168b.p173p.C2601a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.c */
/* loaded from: classes.dex */
public final class C4979c extends AbstractC4992h<C4985e> {

    /* renamed from: c */
    private int f19173c = 1;

    /* renamed from: d */
    private float f19174d;

    /* renamed from: e */
    private float f19175e;

    /* renamed from: f */
    private float f19176f;

    public C4979c(C4985e c4985e) {
        super(c4985e);
    }

    /* renamed from: h */
    private void m10147h(Canvas canvas, Paint paint, float f, float f2, float f3, boolean z, RectF rectF) {
        float f4 = z ? -1.0f : 1.0f;
        canvas.save();
        canvas.rotate(f3);
        float f5 = f / 2.0f;
        float f6 = f4 * f2;
        canvas.drawRect((this.f19176f - f5) + f2, Math.min(0.0f, this.f19173c * f6), (this.f19176f + f5) - f2, Math.max(0.0f, f6 * this.f19173c), paint);
        canvas.translate((this.f19176f - f5) + f2, 0.0f);
        canvas.drawArc(rectF, 180.0f, (-f4) * 90.0f * this.f19173c, true, paint);
        canvas.translate(f - (f2 * 2.0f), 0.0f);
        canvas.drawArc(rectF, 0.0f, f4 * 90.0f * this.f19173c, true, paint);
        canvas.restore();
    }

    /* renamed from: i */
    private int m10146i() {
        S s = this.f19218a;
        return ((C4985e) s).f19192g + (((C4985e) s).f19193h * 2);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4992h
    /* renamed from: a */
    public void mo10084a(Canvas canvas, float f) {
        float f2;
        S s = this.f19218a;
        float f3 = (((C4985e) s).f19192g / 2.0f) + ((C4985e) s).f19193h;
        canvas.translate(f3, f3);
        canvas.rotate(-90.0f);
        float f4 = -f3;
        canvas.clipRect(f4, f4, f3, f3);
        S s2 = this.f19218a;
        this.f19173c = ((C4985e) s2).f19194i == 0 ? 1 : -1;
        this.f19174d = ((C4985e) s2).f19167a * f;
        this.f19175e = ((C4985e) s2).f19168b * f;
        this.f19176f = (((C4985e) s2).f19192g - ((C4985e) s2).f19167a) / 2.0f;
        if ((this.f19219b.mo10095j() && ((C4985e) this.f19218a).f19171e == 2) || (this.f19219b.mo10096i() && ((C4985e) this.f19218a).f19172f == 1)) {
            f2 = this.f19176f + (((1.0f - f) * ((C4985e) this.f19218a).f19167a) / 2.0f);
        } else if ((!this.f19219b.mo10095j() || ((C4985e) this.f19218a).f19171e != 1) && (!this.f19219b.mo10096i() || ((C4985e) this.f19218a).f19172f != 2)) {
            return;
        } else {
            f2 = this.f19176f - (((1.0f - f) * ((C4985e) this.f19218a).f19167a) / 2.0f);
        }
        this.f19176f = f2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4992h
    /* renamed from: b */
    public void mo10083b(Canvas canvas, Paint paint, float f, float f2, int i) {
        if (f == f2) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStrokeWidth(this.f19174d);
        int i2 = this.f19173c;
        float f3 = f * 360.0f * i2;
        float f4 = (f2 >= f ? f2 - f : (f2 + 1.0f) - f) * 360.0f * i2;
        float f5 = this.f19176f;
        canvas.drawArc(new RectF(-f5, -f5, f5, f5), f3, f4, false, paint);
        if (this.f19175e <= 0.0f || Math.abs(f4) >= 360.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        float f6 = this.f19175e;
        RectF rectF = new RectF(-f6, -f6, f6, f6);
        m10147h(canvas, paint, this.f19174d, this.f19175e, f3, true, rectF);
        m10147h(canvas, paint, this.f19174d, this.f19175e, f3 + f4, false, rectF);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4992h
    /* renamed from: c */
    public void mo10082c(Canvas canvas, Paint paint) {
        int m17685a = C2601a.m17685a(((C4985e) this.f19218a).f19170d, this.f19219b.getAlpha());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(m17685a);
        paint.setStrokeWidth(this.f19174d);
        float f = this.f19176f;
        canvas.drawArc(new RectF(-f, -f, f, f), 0.0f, 360.0f, false, paint);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4992h
    /* renamed from: d */
    public int mo10081d() {
        return m10146i();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4992h
    /* renamed from: e */
    public int mo10080e() {
        return m10146i();
    }
}
