package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.p167p2.C2465d0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: com.google.android.exoplayer2.upstream.i0 */
/* loaded from: classes.dex */
public final class C4605i0 implements AbstractC4649o {

    /* renamed from: b */
    private final AbstractC4649o f17572b;

    /* renamed from: c */
    private final C2465d0 f17573c;

    /* renamed from: d */
    private final int f17574d;

    public C4605i0(AbstractC4649o abstractC4649o, C2465d0 c2465d0, int i) {
        this.f17572b = (AbstractC4649o) C2469f.m18567e(abstractC4649o);
        this.f17573c = (C2465d0) C2469f.m18567e(c2465d0);
        this.f17574d = i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    public long mo7986a(C4653r c4653r) {
        this.f17573c.m18575b(this.f17574d);
        return this.f17572b.mo7986a(c4653r);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        this.f17572b.close();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: d */
    public void mo11857d(AbstractC4612l0 abstractC4612l0) {
        C2469f.m18567e(abstractC4612l0);
        this.f17572b.mo11857d(abstractC4612l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: j */
    public Map<String, List<String>> mo7985j() {
        return this.f17572b.mo7985j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        return this.f17572b.mo7984n();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        this.f17573c.m18575b(this.f17574d);
        return this.f17572b.read(bArr, i, i2);
    }
}
