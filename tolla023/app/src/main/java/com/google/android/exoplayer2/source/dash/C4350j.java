package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.source.dash.p324l.C4360e;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2550w0;
import p063c.p120j.p121a.p122a.p126e2.C1790f;
import p063c.p120j.p121a.p122a.p144k2.p146j.C2151c;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.source.dash.j */
/* loaded from: classes.dex */
final class C4350j implements AbstractC2273n0 {

    /* renamed from: a */
    private final C2545v0 f16195a;

    /* renamed from: c */
    private long[] f16197c;

    /* renamed from: d */
    private boolean f16198d;

    /* renamed from: e */
    private C4360e f16199e;

    /* renamed from: f */
    private boolean f16200f;

    /* renamed from: g */
    private int f16201g;

    /* renamed from: b */
    private final C2151c f16196b = new C2151c();

    /* renamed from: h */
    private long f16202h = -9223372036854775807L;

    public C4350j(C4360e c4360e, C2545v0 c2545v0, boolean z) {
        this.f16195a = c2545v0;
        this.f16199e = c4360e;
        this.f16197c = c4360e.f16255b;
        m13068d(c4360e, z);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
    /* renamed from: a */
    public void mo12854a() {
    }

    /* renamed from: b */
    public String m13070b() {
        return this.f16199e.m12967a();
    }

    /* renamed from: c */
    public void m13069c(long j) {
        boolean z = true;
        int m18404d = C2500p0.m18404d(this.f16197c, j, true, false);
        this.f16201g = m18404d;
        if (!this.f16198d || m18404d != this.f16197c.length) {
            z = false;
        }
        if (!z) {
            j = -9223372036854775807L;
        }
        this.f16202h = j;
    }

    /* renamed from: d */
    public void m13068d(C4360e c4360e, boolean z) {
        int i = this.f16201g;
        long j = i == 0 ? -9223372036854775807L : this.f16197c[i - 1];
        this.f16198d = z;
        this.f16199e = c4360e;
        long[] jArr = c4360e.f16255b;
        this.f16197c = jArr;
        long j2 = this.f16202h;
        if (j2 != -9223372036854775807L) {
            m13069c(j2);
        } else if (j == -9223372036854775807L) {
        } else {
            this.f16201g = C2500p0.m18404d(jArr, j, false, false);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
    /* renamed from: f */
    public int mo12850f(C2550w0 c2550w0, C1790f c1790f, boolean z) {
        if (z || !this.f16200f) {
            c2550w0.f10750b = this.f16195a;
            this.f16200f = true;
            return -5;
        }
        int i = this.f16201g;
        if (i == this.f16197c.length) {
            if (this.f16198d) {
                return -3;
            }
            c1790f.m20848m(4);
            return -4;
        }
        this.f16201g = i + 1;
        byte[] m19626a = this.f16196b.m19626a(this.f16199e.f16254a[i]);
        c1790f.m20838o(m19626a.length);
        c1790f.f7757c.put(m19626a);
        c1790f.f7759e = this.f16197c[i];
        c1790f.m20848m(1);
        return -4;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
    /* renamed from: i */
    public int mo12849i(long j) {
        int max = Math.max(this.f16201g, C2500p0.m18404d(this.f16197c, j, true, false));
        int i = max - this.f16201g;
        this.f16201g = max;
        return i;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
    public boolean isReady() {
        return true;
    }
}
