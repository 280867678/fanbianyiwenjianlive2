package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.source.dash.p319l.C4287e;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2526w0;
import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p142k2.p144j.C2127c;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.source.dash.j */
/* loaded from: classes.dex */
final class C4277j implements AbstractC2249n0 {

    /* renamed from: a */
    private final C2521v0 f16022a;

    /* renamed from: c */
    private long[] f16024c;

    /* renamed from: d */
    private boolean f16025d;

    /* renamed from: e */
    private C4287e f16026e;

    /* renamed from: f */
    private boolean f16027f;

    /* renamed from: g */
    private int f16028g;

    /* renamed from: b */
    private final C2127c f16023b = new C2127c();

    /* renamed from: h */
    private long f16029h = -9223372036854775807L;

    public C4277j(C4287e c4287e, C2521v0 c2521v0, boolean z) {
        this.f16022a = c2521v0;
        this.f16026e = c4287e;
        this.f16024c = c4287e.f16082b;
        m12158d(c4287e, z);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
    /* renamed from: a */
    public void mo11944a() {
    }

    /* renamed from: b */
    public String m12160b() {
        return this.f16026e.m12057a();
    }

    /* renamed from: c */
    public void m12159c(long j) {
        boolean z = true;
        int m17397d = C2476p0.m17397d(this.f16024c, j, true, false);
        this.f16028g = m17397d;
        if (!this.f16025d || m17397d != this.f16024c.length) {
            z = false;
        }
        if (!z) {
            j = -9223372036854775807L;
        }
        this.f16029h = j;
    }

    /* renamed from: d */
    public void m12158d(C4287e c4287e, boolean z) {
        int i = this.f16028g;
        long j = i == 0 ? -9223372036854775807L : this.f16024c[i - 1];
        this.f16025d = z;
        this.f16026e = c4287e;
        long[] jArr = c4287e.f16082b;
        this.f16024c = jArr;
        long j2 = this.f16029h;
        if (j2 != -9223372036854775807L) {
            m12159c(j2);
        } else if (j == -9223372036854775807L) {
        } else {
            this.f16028g = C2476p0.m17397d(jArr, j, false, false);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
    /* renamed from: f */
    public int mo11940f(C2526w0 c2526w0, C1766f c1766f, boolean z) {
        if (z || !this.f16027f) {
            c2526w0.f10722b = this.f16022a;
            this.f16027f = true;
            return -5;
        }
        int i = this.f16028g;
        if (i == this.f16024c.length) {
            if (this.f16025d) {
                return -3;
            }
            c1766f.m19841m(4);
            return -4;
        }
        this.f16028g = i + 1;
        byte[] m18619a = this.f16023b.m18619a(this.f16026e.f16081a[i]);
        c1766f.m19831o(m18619a.length);
        c1766f.f7729c.put(m18619a);
        c1766f.f7731e = this.f16024c[i];
        c1766f.m19841m(1);
        return -4;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
    /* renamed from: i */
    public int mo11939i(long j) {
        int max = Math.max(this.f16028g, C2476p0.m17397d(this.f16024c, j, true, false));
        int i = max - this.f16028g;
        this.f16028g = max;
        return i;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
    public boolean isReady() {
        return true;
    }
}
