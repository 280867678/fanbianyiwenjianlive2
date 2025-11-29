package com.airbnb.lottie.model.p055a;

import android.graphics.PointF;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p048a.p050b.C2461i;
import com.airbnb.lottie.p048a.p050b.C2462j;
import com.airbnb.lottie.p054e.C2523a;
import java.util.Collections;
import java.util.List;

/* renamed from: com.airbnb.lottie.model.a.e */
/* loaded from: classes2.dex */
public class C2564e implements AbstractC2572m<PointF, PointF> {

    /* renamed from: a */
    private final List<C2523a<PointF>> f4928a;

    public C2564e() {
        this.f4928a = Collections.singletonList(new C2523a(new PointF(0.0f, 0.0f)));
    }

    public C2564e(List<C2523a<PointF>> list) {
        this.f4928a = list;
    }

    @Override // com.airbnb.lottie.model.p055a.AbstractC2572m
    /* renamed from: a */
    public AbstractC2452a<PointF, PointF> mo67358a() {
        if (this.f4928a.get(0).m67518d()) {
            return new C2462j(this.f4928a);
        }
        return new C2461i(this.f4928a);
    }
}
