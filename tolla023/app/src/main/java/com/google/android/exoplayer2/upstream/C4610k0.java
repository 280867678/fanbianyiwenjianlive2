package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: com.google.android.exoplayer2.upstream.k0 */
/* loaded from: classes.dex */
public final class C4610k0 implements AbstractC4649o {

    /* renamed from: b */
    private final AbstractC4649o f17585b;

    /* renamed from: c */
    private final AbstractC4613m f17586c;

    /* renamed from: d */
    private boolean f17587d;

    /* renamed from: e */
    private long f17588e;

    public C4610k0(AbstractC4649o abstractC4649o, AbstractC4613m abstractC4613m) {
        this.f17585b = (AbstractC4649o) C2469f.m18567e(abstractC4649o);
        this.f17586c = (AbstractC4613m) C2469f.m18567e(abstractC4613m);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    public long mo7986a(C4653r c4653r) {
        long mo7986a = this.f17585b.mo7986a(c4653r);
        this.f17588e = mo7986a;
        if (mo7986a == 0) {
            return 0L;
        }
        if (c4653r.f17721h == -1 && mo7986a != -1) {
            c4653r = c4653r.m11929f(0L, mo7986a);
        }
        this.f17587d = true;
        this.f17586c.mo12093a(c4653r);
        return this.f17588e;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        try {
            this.f17585b.close();
        } finally {
            if (this.f17587d) {
                this.f17587d = false;
                this.f17586c.close();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: d */
    public void mo11857d(AbstractC4612l0 abstractC4612l0) {
        C2469f.m18567e(abstractC4612l0);
        this.f17585b.mo11857d(abstractC4612l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: j */
    public Map<String, List<String>> mo7985j() {
        return this.f17585b.mo7985j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        return this.f17585b.mo7984n();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        if (this.f17588e == 0) {
            return -1;
        }
        int read = this.f17585b.read(bArr, i, i2);
        if (read > 0) {
            this.f17586c.write(bArr, i, read);
            long j = this.f17588e;
            if (j != -1) {
                this.f17588e = j - read;
            }
        }
        return read;
    }
}
