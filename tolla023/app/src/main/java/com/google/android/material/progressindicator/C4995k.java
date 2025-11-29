package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import p063c.p120j.p121a.p168b.p173p.C2601a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.k */
/* loaded from: classes.dex */
public final class C4995k extends AbstractC4992h<C5002n> {

    /* renamed from: c */
    private float f19225c = 300.0f;

    /* renamed from: d */
    private float f19226d;

    /* renamed from: e */
    private float f19227e;

    public C4995k(C5002n c5002n) {
        super(c5002n);
    }

    /* renamed from: h */
    private static void m10079h(Canvas canvas, Paint paint, float f, float f2, float f3, boolean z, RectF rectF) {
        canvas.save();
        canvas.translate(f3, 0.0f);
        if (!z) {
            canvas.rotate(180.0f);
        }
        float f4 = ((-f) / 2.0f) + f2;
        float f5 = (f / 2.0f) - f2;
        canvas.drawRect(-f2, f4, 0.0f, f5, paint);
        canvas.save();
        canvas.translate(0.0f, f4);
        canvas.drawArc(rectF, 180.0f, 90.0f, true, paint);
        canvas.restore();
        canvas.translate(0.0f, f5);
        canvas.drawArc(rectF, 180.0f, -90.0f, true, paint);
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4992h
    /* renamed from: a */
    public void mo10084a(Canvas canvas, float f) {
        Rect clipBounds = canvas.getClipBounds();
        this.f19225c = clipBounds.width();
        float f2 = ((C5002n) this.f19218a).f19167a;
        canvas.translate(clipBounds.width() / 2.0f, (clipBounds.height() / 2.0f) + Math.max(0.0f, (clipBounds.height() - ((C5002n) this.f19218a).f19167a) / 2.0f));
        if (((C5002n) this.f19218a).f19250i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.f19219b.mo10095j() && ((C5002n) this.f19218a).f19171e == 1) || (this.f19219b.mo10096i() && ((C5002n) this.f19218a).f19172f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.f19219b.mo10095j() || this.f19219b.mo10096i()) {
            canvas.translate(0.0f, (((C5002n) this.f19218a).f19167a * (f - 1.0f)) / 2.0f);
        }
        float f3 = this.f19225c;
        canvas.clipRect((-f3) / 2.0f, (-f2) / 2.0f, f3 / 2.0f, f2 / 2.0f);
        S s = this.f19218a;
        this.f19226d = ((C5002n) s).f19167a * f;
        this.f19227e = ((C5002n) s).f19168b * f;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4992h
    /* renamed from: b */
    public void mo10083b(Canvas canvas, Paint paint, float f, float f2, int i) {
        if (f == f2) {
            return;
        }
        float f3 = this.f19225c;
        float f4 = this.f19227e;
        float f5 = ((-f3) / 2.0f) + f4 + ((f3 - (f4 * 2.0f)) * f);
        float f6 = ((-f3) / 2.0f) + f4 + ((f3 - (f4 * 2.0f)) * f2);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i);
        float f7 = this.f19226d;
        canvas.drawRect(f5, (-f7) / 2.0f, f6, f7 / 2.0f, paint);
        float f8 = this.f19227e;
        RectF rectF = new RectF(-f8, -f8, f8, f8);
        m10079h(canvas, paint, this.f19226d, this.f19227e, f5, true, rectF);
        m10079h(canvas, paint, this.f19226d, this.f19227e, f6, false, rectF);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4992h
    /* renamed from: c */
    public void mo10082c(Canvas canvas, Paint paint) {
        int m17685a = C2601a.m17685a(((C5002n) this.f19218a).f19170d, this.f19219b.getAlpha());
        float f = ((-this.f19225c) / 2.0f) + this.f19227e;
        float f2 = -f;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(m17685a);
        float f3 = this.f19226d;
        canvas.drawRect(f, (-f3) / 2.0f, f2, f3 / 2.0f, paint);
        float f4 = this.f19227e;
        RectF rectF = new RectF(-f4, -f4, f4, f4);
        m10079h(canvas, paint, this.f19226d, this.f19227e, f, true, rectF);
        m10079h(canvas, paint, this.f19226d, this.f19227e, f2, false, rectF);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4992h
    /* renamed from: d */
    public int mo10081d() {
        return ((C5002n) this.f19218a).f19167a;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4992h
    /* renamed from: e */
    public int mo10080e() {
        return -1;
    }
}
