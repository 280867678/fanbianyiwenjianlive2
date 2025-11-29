package tencent.p435n8;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.n8.o */
/* loaded from: classes.dex */
public final class LinearDrawingDelegate extends DrawingDelegate<LinearProgressIndicatorSpec> {

    /* renamed from: c */
    public float f14721c = 300.0f;

    /* renamed from: d */
    public float f14722d;

    /* renamed from: e */
    public float f14723e;

    public LinearDrawingDelegate(LinearProgressIndicatorSpec tVar) {
        super(tVar);
    }

    /* renamed from: f */
    public static void m6802f(Canvas canvas, Paint paint, float f, float f2, float f3, boolean z, RectF rectF) {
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

    @Override // tencent.p435n8.DrawingDelegate
    /* renamed from: a */
    public void mo6807a(Canvas canvas, float f) {
        Rect clipBounds = canvas.getClipBounds();
        this.f14721c = clipBounds.width();
        float f2 = ((LinearProgressIndicatorSpec) this.f14714a).f14671a;
        canvas.translate((clipBounds.width() / 2.0f) + clipBounds.left, Math.max(0.0f, (clipBounds.height() - ((LinearProgressIndicatorSpec) this.f14714a).f14671a) / 2.0f) + (clipBounds.height() / 2.0f) + clipBounds.top);
        if (((LinearProgressIndicatorSpec) this.f14714a).f14744i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.f14715b.m6813f() && ((LinearProgressIndicatorSpec) this.f14714a).f14675e == 1) || (this.f14715b.m6814e() && ((LinearProgressIndicatorSpec) this.f14714a).f14676f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.f14715b.m6813f() || this.f14715b.m6814e()) {
            canvas.translate(0.0f, ((f - 1.0f) * ((LinearProgressIndicatorSpec) this.f14714a).f14671a) / 2.0f);
        }
        float f3 = this.f14721c;
        canvas.clipRect((-f3) / 2.0f, (-f2) / 2.0f, f3 / 2.0f, f2 / 2.0f);
        S s = this.f14714a;
        this.f14722d = ((LinearProgressIndicatorSpec) s).f14671a * f;
        this.f14723e = ((LinearProgressIndicatorSpec) s).f14672b * f;
    }

    @Override // tencent.p435n8.DrawingDelegate
    /* renamed from: b */
    public void mo6806b(Canvas canvas, Paint paint, float f, float f2, int i) {
        if (f != f2) {
            float f3 = this.f14721c;
            float f4 = this.f14723e;
            float f5 = ((-f3) / 2.0f) + f4;
            float f6 = f3 - (f4 * 2.0f);
            float f7 = (f * f6) + f5;
            float f8 = (f6 * f2) + f5;
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            paint.setColor(i);
            float f9 = this.f14722d;
            canvas.drawRect(f7, (-f9) / 2.0f, f8, f9 / 2.0f, paint);
            float f10 = this.f14723e;
            float f11 = -f10;
            RectF rectF = new RectF(f11, f11, f10, f10);
            m6802f(canvas, paint, this.f14722d, this.f14723e, f7, true, rectF);
            m6802f(canvas, paint, this.f14722d, this.f14723e, f8, false, rectF);
        }
    }

    @Override // tencent.p435n8.DrawingDelegate
    /* renamed from: c */
    public void mo6805c(Canvas canvas, Paint paint) {
        int q = AnimatorSetCompat.m2322q(((LinearProgressIndicatorSpec) this.f14714a).f14674d, this.f14715b.f14713j);
        float f = ((-this.f14721c) / 2.0f) + this.f14723e;
        float f2 = -f;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(q);
        float f3 = this.f14722d;
        canvas.drawRect(f, (-f3) / 2.0f, f2, f3 / 2.0f, paint);
        float f4 = this.f14723e;
        float f5 = -f4;
        RectF rectF = new RectF(f5, f5, f4, f4);
        m6802f(canvas, paint, this.f14722d, this.f14723e, f, true, rectF);
        m6802f(canvas, paint, this.f14722d, this.f14723e, f2, false, rectF);
    }

    @Override // tencent.p435n8.DrawingDelegate
    /* renamed from: d */
    public int mo6804d() {
        return ((LinearProgressIndicatorSpec) this.f14714a).f14671a;
    }

    @Override // tencent.p435n8.DrawingDelegate
    /* renamed from: e */
    public int mo6803e() {
        return -1;
    }
}
