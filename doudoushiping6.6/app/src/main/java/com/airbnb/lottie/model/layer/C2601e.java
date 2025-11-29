package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.support.annotation.AbstractC0208af;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.C2591e;
import com.airbnb.lottie.model.content.C2587j;
import com.airbnb.lottie.p048a.p049a.C2432c;
import java.util.Collections;
import java.util.List;

/* renamed from: com.airbnb.lottie.model.layer.e */
/* loaded from: classes2.dex */
public class C2601e extends AbstractC2594a {

    /* renamed from: e */
    private final C2432c f5113e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2601e(C2537g gVar, Layer layer) {
        super(gVar, layer);
        this.f5113e = new C2432c(gVar, this, new C2587j("__container", layer.m67245n()));
        this.f5113e.mo67228a(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a
    /* renamed from: b */
    void mo67200b(@AbstractC0208af Canvas canvas, Matrix matrix, int i) {
        this.f5113e.mo67235a(canvas, matrix, i);
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a, com.airbnb.lottie.p048a.p049a.AbstractC2433d
    /* renamed from: a */
    public void mo67209a(RectF rectF, Matrix matrix) {
        super.mo67209a(rectF, matrix);
        this.f5113e.mo67209a(rectF, this.f5076a);
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC2594a
    /* renamed from: b */
    protected void mo67210b(C2591e eVar, int i, List<C2591e> list, C2591e eVar2) {
        this.f5113e.mo67232a(eVar, i, list, eVar2);
    }
}
