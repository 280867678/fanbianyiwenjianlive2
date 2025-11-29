package com.airbnb.lottie.model.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.AbstractC2552i;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p048a.p050b.C2468p;
import com.airbnb.lottie.p053d.C2520f;
import com.airbnb.lottie.p054e.C2532j;

/* renamed from: com.airbnb.lottie.model.layer.c */
/* loaded from: classes2.dex */
public class C2599c extends AbstractC2594a {

    /* renamed from: e */
    private final Paint f5109e = new Paint(3);

    /* renamed from: f */
    private final Rect f5110f = new Rect();

    /* renamed from: g */
    private final Rect f5111g = new Rect();
    @AbstractC0209ag

    /* renamed from: h */
    private AbstractC2452a<ColorFilter, ColorFilter> f5112h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2599c(C2537g gVar, Layer layer) {
        super(gVar, layer);
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a
    /* renamed from: b */
    public void mo67200b(@AbstractC0208af Canvas canvas, Matrix matrix, int i) {
        Bitmap f = m67211f();
        if (f != null) {
            float a = C2520f.m67533a();
            this.f5109e.setAlpha(i);
            AbstractC2452a<ColorFilter, ColorFilter> aVar = this.f5112h;
            if (aVar != null) {
                this.f5109e.setColorFilter(aVar.mo67662e());
            }
            canvas.save();
            canvas.concat(matrix);
            this.f5110f.set(0, 0, f.getWidth(), f.getHeight());
            this.f5111g.set(0, 0, (int) (f.getWidth() * a), (int) (f.getHeight() * a));
            canvas.drawBitmap(f, this.f5110f, this.f5111g, this.f5109e);
            canvas.restore();
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a, com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67209a(RectF rectF, Matrix matrix) {
        super.mo67209a(rectF, matrix);
        Bitmap f = m67211f();
        if (f != null) {
            rectF.set(rectF.left, rectF.top, Math.min(rectF.right, f.getWidth()), Math.min(rectF.bottom, f.getHeight()));
            this.f5076a.mapRect(rectF);
        }
    }

    @AbstractC0209ag
    /* renamed from: f */
    private Bitmap m67211f() {
        return this.f5077b.m67430b(this.f5078c.m67252g());
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a, com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public <T> void mo67202a(T t, @AbstractC0209ag C2532j<T> jVar) {
        super.mo67202a((C2599c) t, (C2532j<C2599c>) jVar);
        if (t != AbstractC2552i.f4915x) {
            return;
        }
        if (jVar == null) {
            this.f5112h = null;
        } else {
            this.f5112h = new C2468p(jVar);
        }
    }
}
