package tencent.p435n8;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.n8.c */
/* loaded from: classes.dex */
public final class CircularDrawingDelegate extends DrawingDelegate<CircularProgressIndicatorSpec> {

    /* renamed from: c */
    public int f14677c = 1;

    /* renamed from: d */
    public float f14678d;

    /* renamed from: e */
    public float f14679e;

    /* renamed from: f */
    public float f14680f;

    public CircularDrawingDelegate(CircularProgressIndicatorSpec gVar) {
        super(gVar);
    }

    @Override // tencent.p435n8.DrawingDelegate
    /* renamed from: a */
    public void mo6807a(Canvas canvas, float f) {
        S s;
        S s2 = this.f14714a;
        float f2 = (((CircularProgressIndicatorSpec) s2).f14694g / 2.0f) + ((CircularProgressIndicatorSpec) s2).f14695h;
        canvas.translate(f2, f2);
        canvas.rotate(-90.0f);
        float f3 = -f2;
        canvas.clipRect(f3, f3, f2, f2);
        this.f14677c = ((CircularProgressIndicatorSpec) this.f14714a).f14696i == 0 ? 1 : -1;
        this.f14678d = ((CircularProgressIndicatorSpec) s).f14671a * f;
        this.f14679e = ((CircularProgressIndicatorSpec) s).f14672b * f;
        this.f14680f = (((CircularProgressIndicatorSpec) s).f14694g - ((CircularProgressIndicatorSpec) s).f14671a) / 2.0f;
        if ((this.f14715b.m6813f() && ((CircularProgressIndicatorSpec) this.f14714a).f14675e == 2) || (this.f14715b.m6814e() && ((CircularProgressIndicatorSpec) this.f14714a).f14676f == 1)) {
            this.f14680f = (((1.0f - f) * ((CircularProgressIndicatorSpec) this.f14714a).f14671a) / 2.0f) + this.f14680f;
        } else if ((this.f14715b.m6813f() && ((CircularProgressIndicatorSpec) this.f14714a).f14675e == 1) || (this.f14715b.m6814e() && ((CircularProgressIndicatorSpec) this.f14714a).f14676f == 2)) {
            this.f14680f -= ((1.0f - f) * ((CircularProgressIndicatorSpec) this.f14714a).f14671a) / 2.0f;
        }
    }

    @Override // tencent.p435n8.DrawingDelegate
    /* renamed from: b */
    public void mo6806b(Canvas canvas, Paint paint, float f, float f2, int i) {
        if (f != f2) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.BUTT);
            paint.setAntiAlias(true);
            paint.setColor(i);
            paint.setStrokeWidth(this.f14678d);
            float f3 = this.f14677c;
            float f4 = f * 360.0f * f3;
            if (f2 < f) {
                f2 += 1.0f;
            }
            float f5 = (f2 - f) * 360.0f * f3;
            float f6 = this.f14680f;
            float f7 = -f6;
            canvas.drawArc(new RectF(f7, f7, f6, f6), f4, f5, false, paint);
            if (this.f14679e > 0.0f && Math.abs(f5) < 360.0f) {
                paint.setStyle(Paint.Style.FILL);
                float f8 = this.f14679e;
                float f9 = -f8;
                RectF rectF = new RectF(f9, f9, f8, f8);
                m6820f(canvas, paint, this.f14678d, this.f14679e, f4, true, rectF);
                m6820f(canvas, paint, this.f14678d, this.f14679e, f4 + f5, false, rectF);
            }
        }
    }

    @Override // tencent.p435n8.DrawingDelegate
    /* renamed from: c */
    public void mo6805c(Canvas canvas, Paint paint) {
        int q = AnimatorSetCompat.m2322q(((CircularProgressIndicatorSpec) this.f14714a).f14674d, this.f14715b.f14713j);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(q);
        paint.setStrokeWidth(this.f14678d);
        float f = this.f14680f;
        float f2 = -f;
        canvas.drawArc(new RectF(f2, f2, f, f), 0.0f, 360.0f, false, paint);
    }

    @Override // tencent.p435n8.DrawingDelegate
    /* renamed from: d */
    public int mo6804d() {
        CircularProgressIndicatorSpec gVar = (CircularProgressIndicatorSpec) this.f14714a;
        return (gVar.f14695h * 2) + gVar.f14694g;
    }

    @Override // tencent.p435n8.DrawingDelegate
    /* renamed from: e */
    public int mo6803e() {
        CircularProgressIndicatorSpec gVar = (CircularProgressIndicatorSpec) this.f14714a;
        return (gVar.f14695h * 2) + gVar.f14694g;
    }

    /* renamed from: f */
    public final void m6820f(Canvas canvas, Paint paint, float f, float f2, float f3, boolean z, RectF rectF) {
        float f4 = z ? -1.0f : 1.0f;
        canvas.save();
        canvas.rotate(f3);
        float f5 = f / 2.0f;
        float f6 = f4 * f2;
        canvas.drawRect((this.f14680f - f5) + f2, Math.min(0.0f, this.f14677c * f6), (this.f14680f + f5) - f2, Math.max(0.0f, f6 * this.f14677c), paint);
        canvas.translate((this.f14680f - f5) + f2, 0.0f);
        canvas.drawArc(rectF, 180.0f, (-f4) * 90.0f * this.f14677c, true, paint);
        canvas.translate(f - (f2 * 2.0f), 0.0f);
        canvas.drawArc(rectF, 0.0f, f4 * 90.0f * this.f14677c, true, paint);
        canvas.restore();
    }
}
