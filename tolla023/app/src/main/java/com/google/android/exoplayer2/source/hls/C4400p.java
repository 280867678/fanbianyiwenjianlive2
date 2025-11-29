package com.google.android.exoplayer2.source.hls;

import p063c.p120j.p121a.p122a.C2550w0;
import p063c.p120j.p121a.p122a.p126e2.C1790f;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.hls.p */
/* loaded from: classes.dex */
public final class C4400p implements AbstractC2273n0 {

    /* renamed from: a */
    private final int f16441a;

    /* renamed from: b */
    private final C4401q f16442b;

    /* renamed from: c */
    private int f16443c = -1;

    public C4400p(C4401q c4401q, int i) {
        this.f16442b = c4401q;
        this.f16441a = i;
    }

    /* renamed from: c */
    private boolean m12852c() {
        int i = this.f16443c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
    /* renamed from: a */
    public void mo12854a() {
        int i = this.f16443c;
        if (i != -2) {
            if (i == -1) {
                this.f16442b.m12829T();
                return;
            } else if (i == -3) {
                return;
            } else {
                this.f16442b.m12828U(i);
                return;
            }
        }
        throw new C4410s(this.f16442b.m12801s().m19265n(this.f16441a).m19271n(0).f10696l);
    }

    /* renamed from: b */
    public void m12853b() {
        C2469f.m18571a(this.f16443c == -1);
        this.f16443c = this.f16442b.m12798w(this.f16441a);
    }

    /* renamed from: d */
    public void m12851d() {
        if (this.f16443c != -1) {
            this.f16442b.m12803o0(this.f16441a);
            this.f16443c = -1;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
    /* renamed from: f */
    public int mo12850f(C2550w0 c2550w0, C1790f c1790f, boolean z) {
        if (this.f16443c == -3) {
            c1790f.m20855e(4);
            return -4;
        } else if (!m12852c()) {
            return -3;
        } else {
            return this.f16442b.m12818d0(this.f16443c, c2550w0, c1790f, z);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
    /* renamed from: i */
    public int mo12849i(long j) {
        if (m12852c()) {
            return this.f16442b.m12805n0(this.f16443c, j);
        }
        return 0;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
    public boolean isReady() {
        return this.f16443c == -3 || (m12852c() && this.f16442b.m12834O(this.f16443c));
    }
}
