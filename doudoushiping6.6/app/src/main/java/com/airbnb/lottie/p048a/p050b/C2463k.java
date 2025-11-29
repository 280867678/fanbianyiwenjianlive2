package com.airbnb.lottie.p048a.p050b;

import com.airbnb.lottie.p053d.C2519e;
import com.airbnb.lottie.p054e.C2523a;
import com.airbnb.lottie.p054e.C2533k;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.b.k */
/* loaded from: classes2.dex */
public class C2463k extends AbstractC2458f<C2533k> {
    public C2463k(List<C2523a<C2533k>> list) {
        super(list);
    }

    /* renamed from: b */
    public C2533k mo67665a(C2523a<C2533k> aVar, float f) {
        if (aVar.f4805a == null || aVar.f4806b == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C2533k kVar = aVar.f4805a;
        C2533k kVar2 = aVar.f4806b;
        if (this.f4722b != null) {
            return (C2533k) this.f4722b.m67499a(aVar.f4808d, aVar.f4809e.floatValue(), kVar, kVar2, f, m67695c(), m67694f());
        }
        return new C2533k(C2519e.m67543a(kVar.m67496a(), kVar2.m67496a(), f), C2519e.m67543a(kVar.m67495b(), kVar2.m67495b(), f));
    }
}
