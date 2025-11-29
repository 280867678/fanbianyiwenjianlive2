package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2423d0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: com.google.android.exoplayer2.upstream.i0 */
/* loaded from: classes.dex */
public final class C4510i0 implements AbstractC4554o {

    /* renamed from: b */
    private final AbstractC4554o f17386b;

    /* renamed from: c */
    private final C2423d0 f17387c;

    /* renamed from: d */
    private final int f17388d;

    public C4510i0(AbstractC4554o abstractC4554o, C2423d0 c2423d0, int i) {
        this.f17386b = (AbstractC4554o) C2427f.m11766e(abstractC4554o);
        this.f17387c = (C2423d0) C2427f.m11766e(c2423d0);
        this.f17388d = i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    public long mo7588a(C4558r c4558r) {
        this.f17387c.mo8905b(this.f17388d);
        return this.f17386b.mo7588a(c4558r);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        this.f17386b.close();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: d */
    public void mo8484d(AbstractC4517l0 abstractC4517l0) {
        C2427f.m11766e(abstractC4517l0);
        this.f17386b.mo8484d(abstractC4517l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: j */
    public Map<String, List<String>> mo8485j() {
        return this.f17386b.mo8485j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        return this.f17386b.mo7590n();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        this.f17387c.mo8905b(this.f17388d);
        return this.f17386b.read(bArr, i, i2);
    }
}
