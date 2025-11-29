package com.airbnb.lottie.p048a.p050b;

import com.airbnb.lottie.p053d.C2516b;
import com.airbnb.lottie.p054e.C2523a;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.b.b */
/* loaded from: classes2.dex */
public class C2454b extends AbstractC2458f<Integer> {
    public C2454b(List<C2523a<Integer>> list) {
        super(list);
    }

    /* renamed from: b */
    public Integer mo67665a(C2523a<Integer> aVar, float f) {
        if (aVar.f4805a == null || aVar.f4806b == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int intValue = aVar.f4805a.intValue();
        int intValue2 = aVar.f4806b.intValue();
        if (this.f4722b != null) {
            return (Integer) this.f4722b.m67499a(aVar.f4808d, aVar.f4809e.floatValue(), Integer.valueOf(intValue), Integer.valueOf(intValue2), f, m67695c(), m67694f());
        }
        return Integer.valueOf(C2516b.m67571a(f, intValue, intValue2));
    }
}
