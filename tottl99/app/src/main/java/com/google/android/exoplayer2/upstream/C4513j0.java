package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: com.google.android.exoplayer2.upstream.j0 */
/* loaded from: classes.dex */
public final class C4513j0 implements AbstractC4554o {

    /* renamed from: b */
    private final AbstractC4554o f17395b;

    /* renamed from: c */
    private long f17396c;

    /* renamed from: d */
    private Uri f17397d = Uri.EMPTY;

    /* renamed from: e */
    private Map<String, List<String>> f17398e = Collections.emptyMap();

    public C4513j0(AbstractC4554o abstractC4554o) {
        this.f17395b = (AbstractC4554o) C2427f.m11766e(abstractC4554o);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    public long mo7588a(C4558r c4558r) {
        this.f17397d = c4558r.f17528a;
        this.f17398e = Collections.emptyMap();
        long mo7588a = this.f17395b.mo7588a(c4558r);
        this.f17397d = (Uri) C2427f.m11766e(mo7590n());
        this.f17398e = mo8485j();
        return mo7588a;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        this.f17395b.close();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: d */
    public void mo8484d(AbstractC4517l0 abstractC4517l0) {
        C2427f.m11766e(abstractC4517l0);
        this.f17395b.mo8484d(abstractC4517l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: j */
    public Map<String, List<String>> mo8485j() {
        return this.f17395b.mo8485j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        return this.f17395b.mo7590n();
    }

    /* renamed from: p */
    public long mo15757p() {
        return this.f17396c;
    }

    /* renamed from: q */
    public Uri mo15758q() {
        return this.f17397d;
    }

    /* renamed from: r */
    public Map<String, List<String>> mo15759r() {
        return this.f17398e;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        int read = this.f17395b.read(bArr, i, i2);
        if (read != -1) {
            this.f17396c += read;
        }
        return read;
    }

    /* renamed from: s */
    public void mo15760s() {
        this.f17396c = 0L;
    }
}
