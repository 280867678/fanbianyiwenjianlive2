package com.google.android.exoplayer2.source.hls;

import android.util.SparseArray;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;

/* renamed from: com.google.android.exoplayer2.source.hls.t */
/* loaded from: classes.dex */
public final class C4316t {

    /* renamed from: a */
    private final SparseArray<C2449m0> f16327a = new SparseArray<>();

    /* renamed from: a */
    public C2449m0 mo15266a(int i) {
        C2449m0 c2449m0 = this.f16327a.get(i);
        if (c2449m0 == null) {
            C2449m0 c2449m02 = new C2449m0(Long.MAX_VALUE);
            this.f16327a.put(i, c2449m02);
            return c2449m02;
        }
        return c2449m0;
    }

    /* renamed from: b */
    public void mo15267b() {
        this.f16327a.clear();
    }
}
