package com.airbnb.lottie.p054e;

import android.support.annotation.AbstractC0208af;
import com.airbnb.lottie.p053d.C2519e;

/* renamed from: com.airbnb.lottie.e.g */
/* loaded from: classes2.dex */
public class C2529g extends C2532j<Float> {
    public C2529g() {
    }

    public C2529g(@AbstractC0208af Float f) {
        super(f);
    }

    /* renamed from: b */
    public Float mo67397a(C2524b<Float> bVar) {
        return Float.valueOf(C2519e.m67543a(bVar.m67514c().floatValue(), bVar.m67513d().floatValue(), bVar.m67511f()) + m67504c(bVar).floatValue());
    }

    /* renamed from: c */
    public Float m67504c(C2524b<Float> bVar) {
        if (this.f4829d != 0) {
            return (Float) this.f4829d;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }
}
