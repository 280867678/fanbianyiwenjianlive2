package com.google.android.exoplayer2.source.hls;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.C6809aa;

/* renamed from: com.google.android.exoplayer2.source.hls.o */
/* loaded from: classes4.dex */
public final class C6501o {

    /* renamed from: a */
    private final SparseArray<C6809aa> f20577a = new SparseArray<>();

    /* renamed from: a */
    public C6809aa m49135a(int i) {
        C6809aa aaVar = this.f20577a.get(i);
        if (aaVar != null) {
            return aaVar;
        }
        C6809aa aaVar2 = new C6809aa(Long.MAX_VALUE);
        this.f20577a.put(i, aaVar2);
        return aaVar2;
    }

    /* renamed from: a */
    public void m49136a() {
        this.f20577a.clear();
    }
}
