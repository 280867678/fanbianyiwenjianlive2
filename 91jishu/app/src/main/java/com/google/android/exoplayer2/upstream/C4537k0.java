package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: com.google.android.exoplayer2.upstream.k0 */
/* loaded from: classes.dex */
public final class C4537k0 implements AbstractC4576o {

    /* renamed from: b */
    private final AbstractC4576o f17412b;

    /* renamed from: c */
    private final AbstractC4540m f17413c;

    /* renamed from: d */
    private boolean f17414d;

    /* renamed from: e */
    private long f17415e;

    public C4537k0(AbstractC4576o abstractC4576o, AbstractC4540m abstractC4540m) {
        this.f17412b = (AbstractC4576o) C2445f.m17560e(abstractC4576o);
        this.f17413c = (AbstractC4540m) C2445f.m17560e(abstractC4540m);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    public long mo7225a(C4580r c4580r) {
        long mo7225a = this.f17412b.mo7225a(c4580r);
        this.f17415e = mo7225a;
        if (mo7225a == 0) {
            return 0L;
        }
        if (c4580r.f17548h == -1 && mo7225a != -1) {
            c4580r = c4580r.m11019f(0L, mo7225a);
        }
        this.f17414d = true;
        this.f17413c.mo11183a(c4580r);
        return this.f17415e;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        try {
            this.f17412b.close();
        } finally {
            if (this.f17414d) {
                this.f17414d = false;
                this.f17413c.close();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: d */
    public void mo10947d(AbstractC4539l0 abstractC4539l0) {
        C2445f.m17560e(abstractC4539l0);
        this.f17412b.mo10947d(abstractC4539l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: j */
    public Map<String, List<String>> mo7224j() {
        return this.f17412b.mo7224j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        return this.f17412b.mo7223n();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        if (this.f17415e == 0) {
            return -1;
        }
        int read = this.f17412b.read(bArr, i, i2);
        if (read > 0) {
            this.f17413c.write(bArr, i, read);
            long j = this.f17415e;
            if (j != -1) {
                this.f17415e = j - read;
            }
        }
        return read;
    }
}
