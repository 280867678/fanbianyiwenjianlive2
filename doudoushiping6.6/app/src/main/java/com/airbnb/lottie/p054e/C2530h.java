package com.airbnb.lottie.p054e;

import com.airbnb.lottie.p053d.C2519e;

/* renamed from: com.airbnb.lottie.e.h */
/* loaded from: classes2.dex */
public class C2530h extends C2532j<Integer> {
    /* renamed from: b */
    public Integer mo67397a(C2524b<Integer> bVar) {
        return Integer.valueOf(C2519e.m67541a(bVar.m67514c().intValue(), bVar.m67513d().intValue(), bVar.m67511f()) + m67502c(bVar).intValue());
    }

    /* renamed from: c */
    public Integer m67502c(C2524b<Integer> bVar) {
        if (this.f4829d != 0) {
            return (Integer) this.f4829d;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }
}
