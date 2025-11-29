package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.android.material.color.MaterialColors;

/* loaded from: classes.dex */
public final class CircularDrawingDelegate extends DrawingDelegate<CircularProgressIndicatorSpec> {

    /* renamed from: c */
    public int f23215c = 1;

    /* renamed from: d */
    public float f23216d;

    /* renamed from: e */
    public float f23217e;

    /* renamed from: f */
    public float f23218f;

    public CircularDrawingDelegate(@NonNull CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(circularProgressIndicatorSpec);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* renamed from: a */
    public int mo20310a() {
        return m20373c();
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* renamed from: b */
    public int mo20305b() {
        return m20373c();
    }

    /* renamed from: c */
    public final int m20373c() {
        S s = this.f23257a;
        return ((CircularProgressIndicatorSpec) s).f23233g + (((CircularProgressIndicatorSpec) s).f23234h * 2);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* renamed from: a */
    public void mo20309a(@NonNull Canvas canvas, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        S s = this.f23257a;
        float f2 = (((CircularProgressIndicatorSpec) s).f23233g / 2.0f) + ((CircularProgressIndicatorSpec) s).f23234h;
        canvas.translate(f2, f2);
        canvas.rotate(-90.0f);
        float f3 = -f2;
        canvas.clipRect(f3, f3, f2, f2);
        this.f23215c = ((CircularProgressIndicatorSpec) this.f23257a).f23235i == 0 ? 1 : -1;
        S s2 = this.f23257a;
        this.f23216d = ((CircularProgressIndicatorSpec) s2).f23209a * f;
        this.f23217e = ((CircularProgressIndicatorSpec) s2).f23210b * f;
        this.f23218f = (((CircularProgressIndicatorSpec) s2).f23233g - ((CircularProgressIndicatorSpec) s2).f23209a) / 2.0f;
        if ((this.f23258b.m20325f() && ((CircularProgressIndicatorSpec) this.f23257a).f23213e == 2) || (this.f23258b.m20326e() && ((CircularProgressIndicatorSpec) this.f23257a).f23214f == 1)) {
            this.f23218f += ((1.0f - f) * ((CircularProgressIndicatorSpec) this.f23257a).f23209a) / 2.0f;
        } else if ((this.f23258b.m20325f() && ((CircularProgressIndicatorSpec) this.f23257a).f23213e == 1) || (this.f23258b.m20326e() && ((CircularProgressIndicatorSpec) this.f23257a).f23214f == 2)) {
            this.f23218f -= ((1.0f - f) * ((CircularProgressIndicatorSpec) this.f23257a).f23209a) / 2.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* renamed from: a */
    public void mo20306a(@NonNull Canvas canvas, @NonNull Paint paint, @FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2, @ColorInt int i) {
        if (f != f2) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.BUTT);
            paint.setAntiAlias(true);
            paint.setColor(i);
            paint.setStrokeWidth(this.f23216d);
            int i2 = this.f23215c;
            float f3 = f * 360.0f * i2;
            float f4 = (f2 >= f ? f2 - f : (f2 + 1.0f) - f) * 360.0f * i2;
            float f5 = this.f23218f;
            canvas.drawArc(new RectF(-f5, -f5, f5, f5), f3, f4, false, paint);
            if (this.f23217e > 0.0f && Math.abs(f4) < 360.0f) {
                paint.setStyle(Paint.Style.FILL);
                float f6 = this.f23217e;
                RectF rectF = new RectF(-f6, -f6, f6, f6);
                m20374a(canvas, paint, this.f23216d, this.f23217e, f3, true, rectF);
                m20374a(canvas, paint, this.f23216d, this.f23217e, f3 + f4, false, rectF);
            }
        }
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* renamed from: a */
    public void mo20308a(@NonNull Canvas canvas, @NonNull Paint paint) {
        int a = MaterialColors.m21060a(((CircularProgressIndicatorSpec) this.f23257a).f23212d, this.f23258b.getAlpha());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(a);
        paint.setStrokeWidth(this.f23216d);
        float f = this.f23218f;
        canvas.drawArc(new RectF(-f, -f, f, f), 0.0f, 360.0f, false, paint);
    }

    /* renamed from: a */
    public final void m20374a(Canvas canvas, Paint paint, float f, float f2, float f3, boolean z, RectF rectF) {
        float f4 = z ? -1.0f : 1.0f;
        canvas.save();
        canvas.rotate(f3);
        float f5 = f / 2.0f;
        float f6 = f4 * f2;
        canvas.drawRect((this.f23218f - f5) + f2, Math.min(0.0f, this.f23215c * f6), (this.f23218f + f5) - f2, Math.max(0.0f, f6 * this.f23215c), paint);
        canvas.translate((this.f23218f - f5) + f2, 0.0f);
        canvas.drawArc(rectF, 180.0f, (-f4) * 90.0f * this.f23215c, true, paint);
        canvas.translate(f - (f2 * 2.0f), 0.0f);
        canvas.drawArc(rectF, 0.0f, f4 * 90.0f * this.f23215c, true, paint);
        canvas.restore();
    }
}
