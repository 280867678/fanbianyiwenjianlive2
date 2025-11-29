package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: com.google.android.exoplayer2.upstream.j0 */
/* loaded from: classes.dex */
public final class C4608j0 implements AbstractC4649o {

    /* renamed from: b */
    private final AbstractC4649o f17581b;

    /* renamed from: c */
    private long f17582c;

    /* renamed from: d */
    private Uri f17583d = Uri.EMPTY;

    /* renamed from: e */
    private Map<String, List<String>> f17584e = Collections.emptyMap();

    public C4608j0(AbstractC4649o abstractC4649o) {
        this.f17581b = (AbstractC4649o) C2469f.m18567e(abstractC4649o);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    public long mo7986a(C4653r c4653r) {
        this.f17583d = c4653r.f17714a;
        this.f17584e = Collections.emptyMap();
        long mo7986a = this.f17581b.mo7986a(c4653r);
        this.f17583d = (Uri) C2469f.m18567e(mo7984n());
        this.f17584e = mo7985j();
        return mo7986a;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        this.f17581b.close();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: d */
    public void mo11857d(AbstractC4612l0 abstractC4612l0) {
        C2469f.m18567e(abstractC4612l0);
        this.f17581b.mo11857d(abstractC4612l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: j */
    public Map<String, List<String>> mo7985j() {
        return this.f17581b.mo7985j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        return this.f17581b.mo7984n();
    }

    /* renamed from: p */
    public long m12098p() {
        return this.f17582c;
    }

    /* renamed from: q */
    public Uri m12097q() {
        return this.f17583d;
    }

    /* renamed from: r */
    public Map<String, List<String>> m12096r() {
        return this.f17584e;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        int read = this.f17581b.read(bArr, i, i2);
        if (read != -1) {
            this.f17582c += read;
        }
        return read;
    }

    /* renamed from: s */
    public void m12095s() {
        this.f17582c = 0L;
    }
}
