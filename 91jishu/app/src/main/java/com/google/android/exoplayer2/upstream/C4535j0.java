package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: com.google.android.exoplayer2.upstream.j0 */
/* loaded from: classes.dex */
public final class C4535j0 implements AbstractC4576o {

    /* renamed from: b */
    private final AbstractC4576o f17408b;

    /* renamed from: c */
    private long f17409c;

    /* renamed from: d */
    private Uri f17410d = Uri.EMPTY;

    /* renamed from: e */
    private Map<String, List<String>> f17411e = Collections.emptyMap();

    public C4535j0(AbstractC4576o abstractC4576o) {
        this.f17408b = (AbstractC4576o) C2445f.m17560e(abstractC4576o);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    public long mo7225a(C4580r c4580r) {
        this.f17410d = c4580r.f17541a;
        this.f17411e = Collections.emptyMap();
        long mo7225a = this.f17408b.mo7225a(c4580r);
        this.f17410d = (Uri) C2445f.m17560e(mo7223n());
        this.f17411e = mo7224j();
        return mo7225a;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        this.f17408b.close();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: d */
    public void mo10947d(AbstractC4539l0 abstractC4539l0) {
        C2445f.m17560e(abstractC4539l0);
        this.f17408b.mo10947d(abstractC4539l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: j */
    public Map<String, List<String>> mo7224j() {
        return this.f17408b.mo7224j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        return this.f17408b.mo7223n();
    }

    /* renamed from: p */
    public long m11188p() {
        return this.f17409c;
    }

    /* renamed from: q */
    public Uri m11187q() {
        return this.f17410d;
    }

    /* renamed from: r */
    public Map<String, List<String>> m11186r() {
        return this.f17411e;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        int read = this.f17408b.read(bArr, i, i2);
        if (read != -1) {
            this.f17409c += read;
        }
        return read;
    }

    /* renamed from: s */
    public void m11185s() {
        this.f17409c = 0L;
    }
}
