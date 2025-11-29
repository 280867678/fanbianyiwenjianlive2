package com.airbnb.lottie.p048a.p050b;

import com.airbnb.lottie.p053d.C2519e;
import com.airbnb.lottie.p054e.C2523a;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.b.c */
/* loaded from: classes2.dex */
public class C2455c extends AbstractC2458f<Float> {
    public C2455c(List<C2523a<Float>> list) {
        super(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Float mo67665a(C2523a<Float> aVar, float f) {
        if (aVar.f4805a == null || aVar.f4806b == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        } else if (this.f4722b != null) {
            return (Float) this.f4722b.m67499a(aVar.f4808d, aVar.f4809e.floatValue(), aVar.f4805a, aVar.f4806b, f, m67695c(), m67694f());
        } else {
            return Float.valueOf(C2519e.m67543a(aVar.f4805a.floatValue(), aVar.f4806b.floatValue(), f));
        }
    }
}
