package com.google.android.exoplayer2.source.hls;

import android.util.SparseArray;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;

/* renamed from: com.google.android.exoplayer2.source.hls.t */
/* loaded from: classes.dex */
public final class C4338t {

    /* renamed from: a */
    private final SparseArray<C2467m0> f16340a = new SparseArray<>();

    /* renamed from: a */
    public C2467m0 m11864a(int i) {
        C2467m0 c2467m0 = this.f16340a.get(i);
        if (c2467m0 == null) {
            C2467m0 c2467m02 = new C2467m0(Long.MAX_VALUE);
            this.f16340a.put(i, c2467m02);
            return c2467m02;
        }
        return c2467m0;
    }

    /* renamed from: b */
    public void m11863b() {
        this.f16340a.clear();
    }
}
