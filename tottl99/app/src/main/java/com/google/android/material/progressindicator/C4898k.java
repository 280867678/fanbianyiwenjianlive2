package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import p063c.p118i.p119a.p166b.p171p.C2559a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.k */
/* loaded from: classes.dex */
public final class C4898k extends AbstractC4895h<C4905n> {

    /* renamed from: c */
    private float f19039c = 300.0f;

    /* renamed from: d */
    private float f19040d;

    /* renamed from: e */
    private float f19041e;

    public C4898k(C4905n c4905n) {
        super(c4905n);
    }

    /* renamed from: h */
    private static void m21892h(Canvas canvas, Paint paint, float f, float f2, float f3, boolean z, RectF rectF) {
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

    @Override // com.google.android.material.progressindicator.AbstractC4895h
    /* renamed from: a */
    public void mo17686a(Canvas canvas, float f) {
        Rect clipBounds = canvas.getClipBounds();
        this.f19039c = clipBounds.width();
        float f2 = ((C4905n) this.f19032a).f18981a;
        canvas.translate(clipBounds.width() / 2.0f, (clipBounds.height() / 2.0f) + Math.max(0.0f, (clipBounds.height() - ((C4905n) this.f19032a).f18981a) / 2.0f));
        if (((C4905n) this.f19032a).f19064i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.f19033b.mo17718j() && ((C4905n) this.f19032a).f18985e == 1) || (this.f19033b.mo17716i() && ((C4905n) this.f19032a).f18986f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.f19033b.mo17718j() || this.f19033b.mo17716i()) {
            canvas.translate(0.0f, (((C4905n) this.f19032a).f18981a * (f - 1.0f)) / 2.0f);
        }
        float f3 = this.f19039c;
        canvas.clipRect((-f3) / 2.0f, (-f2) / 2.0f, f3 / 2.0f, f2 / 2.0f);
        S s = this.f19032a;
        this.f19040d = ((C4905n) s).f18981a * f;
        this.f19041e = ((C4905n) s).f18982b * f;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4895h
    /* renamed from: b */
    public void mo17687b(Canvas canvas, Paint paint, float f, float f2, int i) {
        if (f == f2) {
            return;
        }
        float f3 = this.f19039c;
        float f4 = this.f19041e;
        float f5 = ((-f3) / 2.0f) + f4 + ((f3 - (f4 * 2.0f)) * f);
        float f6 = ((-f3) / 2.0f) + f4 + ((f3 - (f4 * 2.0f)) * f2);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i);
        float f7 = this.f19040d;
        canvas.drawRect(f5, (-f7) / 2.0f, f6, f7 / 2.0f, paint);
        float f8 = this.f19041e;
        RectF rectF = new RectF(-f8, -f8, f8, f8);
        m21892h(canvas, paint, this.f19040d, this.f19041e, f5, true, rectF);
        m21892h(canvas, paint, this.f19040d, this.f19041e, f6, false, rectF);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4895h
    /* renamed from: c */
    public void mo17688c(Canvas canvas, Paint paint) {
        int m12738a = C2559a.m12738a(((C4905n) this.f19032a).f18984d, this.f19033b.getAlpha());
        float f = ((-this.f19039c) / 2.0f) + this.f19041e;
        float f2 = -f;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(m12738a);
        float f3 = this.f19040d;
        canvas.drawRect(f, (-f3) / 2.0f, f2, f3 / 2.0f, paint);
        float f4 = this.f19041e;
        RectF rectF = new RectF(-f4, -f4, f4, f4);
        m21892h(canvas, paint, this.f19040d, this.f19041e, f, true, rectF);
        m21892h(canvas, paint, this.f19040d, this.f19041e, f2, false, rectF);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4895h
    /* renamed from: d */
    public int mo17689d() {
        return ((C4905n) this.f19032a).f18981a;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4895h
    /* renamed from: e */
    public int mo17690e() {
        return -1;
    }
}
