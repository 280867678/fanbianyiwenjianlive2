package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import p063c.p118i.p119a.p166b.p171p.C2577a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.k */
/* loaded from: classes.dex */
public final class C4922k extends AbstractC4919h<C4929n> {

    /* renamed from: c */
    private float f19052c = 300.0f;

    /* renamed from: d */
    private float f19053d;

    /* renamed from: e */
    private float f19054e;

    public C4922k(C4929n c4929n) {
        super(c4929n);
    }

    /* renamed from: h */
    private static void m9169h(Canvas canvas, Paint paint, float f, float f2, float f3, boolean z, RectF rectF) {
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

    @Override // com.google.android.material.progressindicator.AbstractC4919h
    /* renamed from: a */
    public void mo9174a(Canvas canvas, float f) {
        Rect clipBounds = canvas.getClipBounds();
        this.f19052c = clipBounds.width();
        float f2 = ((C4929n) this.f19045a).f18994a;
        canvas.translate(clipBounds.width() / 2.0f, (clipBounds.height() / 2.0f) + Math.max(0.0f, (clipBounds.height() - ((C4929n) this.f19045a).f18994a) / 2.0f));
        if (((C4929n) this.f19045a).f19077i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.f19046b.mo9185j() && ((C4929n) this.f19045a).f18998e == 1) || (this.f19046b.mo9186i() && ((C4929n) this.f19045a).f18999f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.f19046b.mo9185j() || this.f19046b.mo9186i()) {
            canvas.translate(0.0f, (((C4929n) this.f19045a).f18994a * (f - 1.0f)) / 2.0f);
        }
        float f3 = this.f19052c;
        canvas.clipRect((-f3) / 2.0f, (-f2) / 2.0f, f3 / 2.0f, f2 / 2.0f);
        S s = this.f19045a;
        this.f19053d = ((C4929n) s).f18994a * f;
        this.f19054e = ((C4929n) s).f18995b * f;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4919h
    /* renamed from: b */
    public void mo9173b(Canvas canvas, Paint paint, float f, float f2, int i) {
        if (f == f2) {
            return;
        }
        float f3 = this.f19052c;
        float f4 = this.f19054e;
        float f5 = ((-f3) / 2.0f) + f4 + ((f3 - (f4 * 2.0f)) * f);
        float f6 = ((-f3) / 2.0f) + f4 + ((f3 - (f4 * 2.0f)) * f2);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i);
        float f7 = this.f19053d;
        canvas.drawRect(f5, (-f7) / 2.0f, f6, f7 / 2.0f, paint);
        float f8 = this.f19054e;
        RectF rectF = new RectF(-f8, -f8, f8, f8);
        m9169h(canvas, paint, this.f19053d, this.f19054e, f5, true, rectF);
        m9169h(canvas, paint, this.f19053d, this.f19054e, f6, false, rectF);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4919h
    /* renamed from: c */
    public void mo9172c(Canvas canvas, Paint paint) {
        int m16678a = C2577a.m16678a(((C4929n) this.f19045a).f18997d, this.f19046b.getAlpha());
        float f = ((-this.f19052c) / 2.0f) + this.f19054e;
        float f2 = -f;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(m16678a);
        float f3 = this.f19053d;
        canvas.drawRect(f, (-f3) / 2.0f, f2, f3 / 2.0f, paint);
        float f4 = this.f19054e;
        RectF rectF = new RectF(-f4, -f4, f4, f4);
        m9169h(canvas, paint, this.f19053d, this.f19054e, f, true, rectF);
        m9169h(canvas, paint, this.f19053d, this.f19054e, f2, false, rectF);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4919h
    /* renamed from: d */
    public int mo9171d() {
        return ((C4929n) this.f19045a).f18994a;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4919h
    /* renamed from: e */
    public int mo9170e() {
        return -1;
    }
}
