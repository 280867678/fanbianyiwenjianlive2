package com.airbnb.lottie.p048a.p050b;

import com.airbnb.lottie.p053d.C2519e;
import com.airbnb.lottie.p054e.C2523a;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.b.e */
/* loaded from: classes2.dex */
public class C2457e extends AbstractC2458f<Integer> {
    public C2457e(List<C2523a<Integer>> list) {
        super(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Integer mo67665a(C2523a<Integer> aVar, float f) {
        if (aVar.f4805a == null || aVar.f4806b == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        } else if (this.f4722b != null) {
            return (Integer) this.f4722b.m67499a(aVar.f4808d, aVar.f4809e.floatValue(), aVar.f4805a, aVar.f4806b, f, m67695c(), m67694f());
        } else {
            return Integer.valueOf(C2519e.m67541a(aVar.f4805a.intValue(), aVar.f4806b.intValue(), f));
        }
    }
}
