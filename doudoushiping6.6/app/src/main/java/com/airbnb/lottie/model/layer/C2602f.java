package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.AbstractC2552i;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p048a.p050b.C2468p;
import com.airbnb.lottie.p054e.C2532j;

/* renamed from: com.airbnb.lottie.model.layer.f */
/* loaded from: classes2.dex */
public class C2602f extends AbstractC2594a {

    /* renamed from: e */
    private final RectF f5114e = new RectF();

    /* renamed from: f */
    private final Paint f5115f = new Paint();

    /* renamed from: g */
    private final float[] f5116g = new float[8];

    /* renamed from: h */
    private final Path f5117h = new Path();

    /* renamed from: i */
    private final Layer f5118i;
    @AbstractC0209ag

    /* renamed from: j */
    private AbstractC2452a<ColorFilter, ColorFilter> f5119j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2602f(C2537g gVar, Layer layer) {
        super(gVar, layer);
        this.f5118i = layer;
        this.f5115f.setAlpha(0);
        this.f5115f.setStyle(Paint.Style.FILL);
        this.f5115f.setColor(layer.m67243p());
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a
    /* renamed from: b */
    public void mo67200b(Canvas canvas, Matrix matrix, int i) {
        int alpha = Color.alpha(this.f5118i.m67243p());
        if (alpha != 0) {
            int intValue = (int) ((i / 255.0f) * (((alpha / 255.0f) * this.f5079d.m67674a().mo67662e().intValue()) / 100.0f) * 255.0f);
            this.f5115f.setAlpha(intValue);
            AbstractC2452a<ColorFilter, ColorFilter> aVar = this.f5119j;
            if (aVar != null) {
                this.f5115f.setColorFilter(aVar.mo67662e());
            }
            if (intValue > 0) {
                float[] fArr = this.f5116g;
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = this.f5118i.m67241r();
                float[] fArr2 = this.f5116g;
                fArr2[3] = 0.0f;
                fArr2[4] = this.f5118i.m67241r();
                this.f5116g[5] = this.f5118i.m67242q();
                float[] fArr3 = this.f5116g;
                fArr3[6] = 0.0f;
                fArr3[7] = this.f5118i.m67242q();
                matrix.mapPoints(this.f5116g);
                this.f5117h.reset();
                Path path = this.f5117h;
                float[] fArr4 = this.f5116g;
                path.moveTo(fArr4[0], fArr4[1]);
                Path path2 = this.f5117h;
                float[] fArr5 = this.f5116g;
                path2.lineTo(fArr5[2], fArr5[3]);
                Path path3 = this.f5117h;
                float[] fArr6 = this.f5116g;
                path3.lineTo(fArr6[4], fArr6[5]);
                Path path4 = this.f5117h;
                float[] fArr7 = this.f5116g;
                path4.lineTo(fArr7[6], fArr7[7]);
                Path path5 = this.f5117h;
                float[] fArr8 = this.f5116g;
                path5.lineTo(fArr8[0], fArr8[1]);
                this.f5117h.close();
                canvas.drawPath(this.f5117h, this.f5115f);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a, com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67209a(RectF rectF, Matrix matrix) {
        super.mo67209a(rectF, matrix);
        this.f5114e.set(0.0f, 0.0f, this.f5118i.m67241r(), this.f5118i.m67242q());
        this.f5076a.mapRect(this.f5114e);
        rectF.set(this.f5114e);
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a, com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public <T> void mo67202a(T t, @AbstractC0209ag C2532j<T> jVar) {
        super.mo67202a((C2602f) t, (C2532j<C2602f>) jVar);
        if (t != AbstractC2552i.f4915x) {
            return;
        }
        if (jVar == null) {
            this.f5119j = null;
        } else {
            this.f5119j = new C2468p(jVar);
        }
    }
}
