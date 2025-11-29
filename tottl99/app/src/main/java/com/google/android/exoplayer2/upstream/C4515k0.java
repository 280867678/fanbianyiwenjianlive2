package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: com.google.android.exoplayer2.upstream.k0 */
/* loaded from: classes.dex */
public final class C4515k0 implements AbstractC4554o {

    /* renamed from: b */
    private final AbstractC4554o f17399b;

    /* renamed from: c */
    private final AbstractC4518m f17400c;

    /* renamed from: d */
    private boolean f17401d;

    /* renamed from: e */
    private long f17402e;

    public C4515k0(AbstractC4554o abstractC4554o, AbstractC4518m abstractC4518m) {
        this.f17399b = (AbstractC4554o) C2427f.m11766e(abstractC4554o);
        this.f17400c = (AbstractC4518m) C2427f.m11766e(abstractC4518m);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    public long mo7588a(C4558r c4558r) {
        long mo7588a = this.f17399b.mo7588a(c4558r);
        this.f17402e = mo7588a;
        if (mo7588a == 0) {
            return 0L;
        }
        if (c4558r.f17535h == -1 && mo7588a != -1) {
            c4558r = c4558r.mo15864f(0L, mo7588a);
        }
        this.f17401d = true;
        this.f17400c.mo15765a(c4558r);
        return this.f17402e;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        try {
            this.f17399b.close();
        } finally {
            if (this.f17401d) {
                this.f17401d = false;
                this.f17400c.close();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: d */
    public void mo8484d(AbstractC4517l0 abstractC4517l0) {
        C2427f.m11766e(abstractC4517l0);
        this.f17399b.mo8484d(abstractC4517l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: j */
    public Map<String, List<String>> mo8485j() {
        return this.f17399b.mo8485j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        return this.f17399b.mo7590n();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        if (this.f17402e == 0) {
            return -1;
        }
        int read = this.f17399b.read(bArr, i, i2);
        if (read > 0) {
            this.f17400c.write(bArr, i, read);
            long j = this.f17402e;
            if (j != -1) {
                this.f17402e = j - read;
            }
        }
        return read;
    }
}
