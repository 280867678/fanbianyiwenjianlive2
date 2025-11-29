package com.airbnb.lottie.model.p055a;

import android.graphics.PointF;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p048a.p050b.C2465m;

/* renamed from: com.airbnb.lottie.model.a.i */
/* loaded from: classes2.dex */
public class C2568i implements AbstractC2572m<PointF, PointF> {

    /* renamed from: a */
    private final C2561b f4929a;

    /* renamed from: b */
    private final C2561b f4930b;

    public C2568i(C2561b bVar, C2561b bVar2) {
        this.f4929a = bVar;
        this.f4930b = bVar2;
    }

    @Override // com.airbnb.lottie.model.p055a.AbstractC2572m
    /* renamed from: a */
    public AbstractC2452a<PointF, PointF> mo67358a() {
        return new C2465m(this.f4929a.mo67358a(), this.f4930b.mo67358a());
    }
}
