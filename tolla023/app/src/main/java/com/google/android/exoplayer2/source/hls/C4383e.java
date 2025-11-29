package com.google.android.exoplayer2.source.hls;

import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p131i2.p137j0.C1947f;
import p063c.p120j.p121a.p122a.p131i2.p138k0.C1971i;
import p063c.p120j.p121a.p122a.p131i2.p141n0.C2019f;
import p063c.p120j.p121a.p122a.p131i2.p141n0.C2024h;
import p063c.p120j.p121a.p122a.p131i2.p141n0.C2025h0;
import p063c.p120j.p121a.p122a.p131i2.p141n0.C2034j;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;

/* renamed from: com.google.android.exoplayer2.source.hls.e */
/* loaded from: classes.dex */
public final class C4383e implements AbstractC4398n {

    /* renamed from: a */
    private static final C2083x f16348a = new C2083x();

    /* renamed from: b */
    final AbstractC1941j f16349b;

    /* renamed from: c */
    private final C2545v0 f16350c;

    /* renamed from: d */
    private final C2491m0 f16351d;

    public C4383e(AbstractC1941j abstractC1941j, C2545v0 c2545v0, C2491m0 c2491m0) {
        this.f16349b = abstractC1941j;
        this.f16350c = c2545v0;
        this.f16351d = c2491m0;
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4398n
    /* renamed from: a */
    public boolean mo12869a(AbstractC1952k abstractC1952k) {
        return this.f16349b.mo12767g(abstractC1952k, f16348a) == 0;
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4398n
    /* renamed from: b */
    public void mo12868b(AbstractC1986l abstractC1986l) {
        this.f16349b.mo12771b(abstractC1986l);
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4398n
    /* renamed from: c */
    public void mo12867c() {
        this.f16349b.mo12770c(0L, 0L);
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4398n
    /* renamed from: d */
    public boolean mo12866d() {
        AbstractC1941j abstractC1941j = this.f16349b;
        return (abstractC1941j instanceof C2034j) || (abstractC1941j instanceof C2019f) || (abstractC1941j instanceof C2024h) || (abstractC1941j instanceof C1947f);
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4398n
    /* renamed from: e */
    public boolean mo12865e() {
        AbstractC1941j abstractC1941j = this.f16349b;
        return (abstractC1941j instanceof C2025h0) || (abstractC1941j instanceof C1971i);
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4398n
    /* renamed from: f */
    public AbstractC4398n mo12864f() {
        AbstractC1941j c1947f;
        C2469f.m18566f(!mo12865e());
        AbstractC1941j abstractC1941j = this.f16349b;
        if (abstractC1941j instanceof C4412u) {
            c1947f = new C4412u(this.f16350c.f10687c, this.f16351d);
        } else if (abstractC1941j instanceof C2034j) {
            c1947f = new C2034j();
        } else if (abstractC1941j instanceof C2019f) {
            c1947f = new C2019f();
        } else if (abstractC1941j instanceof C2024h) {
            c1947f = new C2024h();
        } else if (!(abstractC1941j instanceof C1947f)) {
            String simpleName = this.f16349b.getClass().getSimpleName();
            throw new IllegalStateException(simpleName.length() != 0 ? "Unexpected extractor type for recreation: ".concat(simpleName) : new String("Unexpected extractor type for recreation: "));
        } else {
            c1947f = new C1947f();
        }
        return new C4383e(c1947f, this.f16350c, this.f16351d);
    }
}
