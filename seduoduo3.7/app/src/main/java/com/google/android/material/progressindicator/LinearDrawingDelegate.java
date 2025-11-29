package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.android.material.color.MaterialColors;

/* loaded from: classes.dex */
public final class LinearDrawingDelegate extends DrawingDelegate<LinearProgressIndicatorSpec> {

    /* renamed from: c */
    public float f23264c = 300.0f;

    /* renamed from: d */
    public float f23265d;

    /* renamed from: e */
    public float f23266e;

    public LinearDrawingDelegate(@NonNull LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(linearProgressIndicatorSpec);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* renamed from: a */
    public int mo20310a() {
        return ((LinearProgressIndicatorSpec) this.f23257a).f23209a;
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* renamed from: b */
    public int mo20305b() {
        return -1;
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* renamed from: a */
    public void mo20309a(@NonNull Canvas canvas, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        Rect clipBounds = canvas.getClipBounds();
        this.f23264c = clipBounds.width();
        float f2 = ((LinearProgressIndicatorSpec) this.f23257a).f23209a;
        canvas.translate(clipBounds.left + (clipBounds.width() / 2.0f), clipBounds.top + (clipBounds.height() / 2.0f) + Math.max(0.0f, (clipBounds.height() - ((LinearProgressIndicatorSpec) this.f23257a).f23209a) / 2.0f));
        if (((LinearProgressIndicatorSpec) this.f23257a).f23288i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.f23258b.m20325f() && ((LinearProgressIndicatorSpec) this.f23257a).f23213e == 1) || (this.f23258b.m20326e() && ((LinearProgressIndicatorSpec) this.f23257a).f23214f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.f23258b.m20325f() || this.f23258b.m20326e()) {
            canvas.translate(0.0f, (((LinearProgressIndicatorSpec) this.f23257a).f23209a * (f - 1.0f)) / 2.0f);
        }
        float f3 = this.f23264c;
        canvas.clipRect((-f3) / 2.0f, (-f2) / 2.0f, f3 / 2.0f, f2 / 2.0f);
        S s = this.f23257a;
        this.f23265d = ((LinearProgressIndicatorSpec) s).f23209a * f;
        this.f23266e = ((LinearProgressIndicatorSpec) s).f23210b * f;
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* renamed from: a */
    public void mo20306a(@NonNull Canvas canvas, @NonNull Paint paint, @FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2, @ColorInt int i) {
        if (f != f2) {
            float f3 = this.f23264c;
            float f4 = this.f23266e;
            float f5 = ((-f3) / 2.0f) + f4 + ((f3 - (f4 * 2.0f)) * f);
            float f6 = ((-f3) / 2.0f) + f4 + ((f3 - (f4 * 2.0f)) * f2);
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            paint.setColor(i);
            float f7 = this.f23265d;
            canvas.drawRect(f5, (-f7) / 2.0f, f6, f7 / 2.0f, paint);
            float f8 = this.f23266e;
            RectF rectF = new RectF(-f8, -f8, f8, f8);
            m20307a(canvas, paint, this.f23265d, this.f23266e, f5, true, rectF);
            m20307a(canvas, paint, this.f23265d, this.f23266e, f6, false, rectF);
        }
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* renamed from: a */
    public void mo20308a(@NonNull Canvas canvas, @NonNull Paint paint) {
        int a = MaterialColors.m21060a(((LinearProgressIndicatorSpec) this.f23257a).f23212d, this.f23258b.getAlpha());
        float f = ((-this.f23264c) / 2.0f) + this.f23266e;
        float f2 = -f;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(a);
        float f3 = this.f23265d;
        canvas.drawRect(f, (-f3) / 2.0f, f2, f3 / 2.0f, paint);
        float f4 = this.f23266e;
        RectF rectF = new RectF(-f4, -f4, f4, f4);
        m20307a(canvas, paint, this.f23265d, this.f23266e, f, true, rectF);
        m20307a(canvas, paint, this.f23265d, this.f23266e, f2, false, rectF);
    }

    /* renamed from: a */
    public static void m20307a(Canvas canvas, Paint paint, float f, float f2, float f3, boolean z, RectF rectF) {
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
}
