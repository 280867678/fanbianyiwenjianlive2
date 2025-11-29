package com.google.android.exoplayer2.source.hls;

import android.util.SparseArray;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;

/* renamed from: com.google.android.exoplayer2.source.hls.t */
/* loaded from: classes.dex */
public final class C4411t {

    /* renamed from: a */
    private final SparseArray<C2491m0> f16513a = new SparseArray<>();

    /* renamed from: a */
    public C2491m0 m12774a(int i) {
        C2491m0 c2491m0 = this.f16513a.get(i);
        if (c2491m0 == null) {
            C2491m0 c2491m02 = new C2491m0(Long.MAX_VALUE);
            this.f16513a.put(i, c2491m02);
            return c2491m02;
        }
        return c2491m0;
    }

    /* renamed from: b */
    public void m12773b() {
        this.f16513a.clear();
    }
}
