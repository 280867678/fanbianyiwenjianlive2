package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.C2537g;

/* renamed from: com.airbnb.lottie.model.layer.d */
/* loaded from: classes2.dex */
public class C2600d extends AbstractC2594a {
    @Override // com.airbnb.lottie.model.layer.AbstractC2594a
    /* renamed from: b */
    void mo67200b(Canvas canvas, Matrix matrix, int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2600d(C2537g gVar, Layer layer) {
        super(gVar, layer);
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a, com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67209a(RectF rectF, Matrix matrix) {
        super.mo67209a(rectF, matrix);
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
