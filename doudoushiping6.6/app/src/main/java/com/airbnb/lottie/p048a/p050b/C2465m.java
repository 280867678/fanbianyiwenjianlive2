package com.airbnb.lottie.p048a.p050b;

import android.graphics.PointF;
import com.airbnb.lottie.p054e.C2523a;
import java.util.Collections;

/* renamed from: com.airbnb.lottie.a.b.m */
/* loaded from: classes2.dex */
public class C2465m extends AbstractC2452a<PointF, PointF> {

    /* renamed from: c */
    private final PointF f4739c = new PointF();

    /* renamed from: d */
    private final AbstractC2452a<Float, Float> f4740d;

    /* renamed from: e */
    private final AbstractC2452a<Float, Float> f4741e;

    public C2465m(AbstractC2452a<Float, Float> aVar, AbstractC2452a<Float, Float> aVar2) {
        super(Collections.emptyList());
        this.f4740d = aVar;
        this.f4741e = aVar2;
        mo67678a(m67694f());
    }

    @Override // com.airbnb.lottie.p048a.p050b.AbstractC2452a
    /* renamed from: a */
    public void mo67678a(float f) {
        this.f4740d.mo67678a(f);
        this.f4741e.mo67678a(f);
        this.f4739c.set(this.f4740d.mo67662e().floatValue(), this.f4741e.mo67662e().floatValue());
        for (int i = 0; i < this.f4721a.size(); i++) {
            this.f4721a.get(i).mo67215a();
        }
    }

    /* renamed from: g */
    public PointF mo67662e() {
        return mo67665a(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public PointF mo67665a(C2523a<PointF> aVar, float f) {
        return this.f4739c;
    }
}
