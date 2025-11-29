package com.airbnb.lottie.model.content;

import com.airbnb.lottie.p053d.C2516b;
import com.airbnb.lottie.p053d.C2519e;

/* renamed from: com.airbnb.lottie.model.content.c */
/* loaded from: classes2.dex */
public class C2580c {

    /* renamed from: a */
    private final float[] f4998a;

    /* renamed from: b */
    private final int[] f4999b;

    public C2580c(float[] fArr, int[] iArr) {
        this.f4998a = fArr;
        this.f4999b = iArr;
    }

    /* renamed from: a */
    public float[] m67322a() {
        return this.f4998a;
    }

    /* renamed from: b */
    public int[] m67320b() {
        return this.f4999b;
    }

    /* renamed from: c */
    public int m67319c() {
        return this.f4999b.length;
    }

    /* renamed from: a */
    public void m67321a(C2580c cVar, C2580c cVar2, float f) {
        if (cVar.f4999b.length == cVar2.f4999b.length) {
            for (int i = 0; i < cVar.f4999b.length; i++) {
                this.f4998a[i] = C2519e.m67543a(cVar.f4998a[i], cVar2.f4998a[i], f);
                this.f4999b[i] = C2516b.m67571a(f, cVar.f4999b[i], cVar2.f4999b[i]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + cVar.f4999b.length + " vs " + cVar2.f4999b.length + ")");
    }
}
