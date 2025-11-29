package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.util.a;

/* compiled from: SinglePeriodAdTimeline.java */
/* loaded from: classes.dex */
final class b extends p {

    /* renamed from: c  reason: collision with root package name */
    private final AdPlaybackState f5082c;

    public b(a0 a0Var, AdPlaybackState adPlaybackState) {
        super(a0Var);
        boolean z = false;
        a.b(a0Var.a() == 1);
        a.b(a0Var.b() == 1 ? true : z);
        this.f5082c = adPlaybackState;
    }

    @Override // com.google.android.exoplayer2.source.p, com.google.android.exoplayer2.a0
    public a0.b a(int i, a0.b bVar, boolean z) {
        this.f5280b.a(i, bVar, z);
        bVar.a(bVar.f4444a, bVar.f4445b, bVar.f4446c, bVar.f4447d, bVar.f(), this.f5082c);
        return bVar;
    }

    @Override // com.google.android.exoplayer2.source.p, com.google.android.exoplayer2.a0
    public a0.c a(int i, a0.c cVar, boolean z, long j) {
        a0.c a2 = super.a(i, cVar, z, j);
        if (a2.i == C.f4435b) {
            a2.i = this.f5082c.e;
        }
        return a2;
    }
}
