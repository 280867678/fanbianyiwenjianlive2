package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2441d0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: com.google.android.exoplayer2.upstream.i0 */
/* loaded from: classes.dex */
public final class C4532i0 implements AbstractC4576o {

    /* renamed from: b */
    private final AbstractC4576o f17399b;

    /* renamed from: c */
    private final C2441d0 f17400c;

    /* renamed from: d */
    private final int f17401d;

    public C4532i0(AbstractC4576o abstractC4576o, C2441d0 c2441d0, int i) {
        this.f17399b = (AbstractC4576o) C2445f.m17560e(abstractC4576o);
        this.f17400c = (C2441d0) C2445f.m17560e(c2441d0);
        this.f17401d = i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    public long mo7225a(C4580r c4580r) {
        this.f17400c.m17568b(this.f17401d);
        return this.f17399b.mo7225a(c4580r);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        this.f17399b.close();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: d */
    public void mo10947d(AbstractC4539l0 abstractC4539l0) {
        C2445f.m17560e(abstractC4539l0);
        this.f17399b.mo10947d(abstractC4539l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: j */
    public Map<String, List<String>> mo7224j() {
        return this.f17399b.mo7224j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        return this.f17399b.mo7223n();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        this.f17400c.m17568b(this.f17401d);
        return this.f17399b.read(bArr, i, i2);
    }
}
