package com.google.android.exoplayer2.source.hls;

import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p129i2.p135j0.C1905f;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1929i;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1977f;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1982h;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1983h0;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1992j;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;

/* renamed from: com.google.android.exoplayer2.source.hls.e */
/* loaded from: classes.dex */
public final class C4288e implements AbstractC4303n {

    /* renamed from: a */
    private static final C2041x f16162a = new C2041x();

    /* renamed from: b */
    final AbstractC1899j f16163b;

    /* renamed from: c */
    private final C2503v0 f16164c;

    /* renamed from: d */
    private final C2449m0 f16165d;

    public C4288e(AbstractC1899j abstractC1899j, C2503v0 c2503v0, C2449m0 c2449m0) {
        this.f16163b = abstractC1899j;
        this.f16164c = c2503v0;
        this.f16165d = c2449m0;
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4303n
    /* renamed from: a */
    public boolean mo15181a(AbstractC1910k abstractC1910k) {
        return this.f16163b.mo7639g(abstractC1910k, f16162a) == 0;
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4303n
    /* renamed from: b */
    public void mo15182b(AbstractC1944l abstractC1944l) {
        this.f16163b.mo7636b(abstractC1944l);
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4303n
    /* renamed from: c */
    public void mo15183c() {
        this.f16163b.mo7637c(0L, 0L);
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4303n
    /* renamed from: d */
    public boolean mo15184d() {
        AbstractC1899j abstractC1899j = this.f16163b;
        return (abstractC1899j instanceof C1992j) || (abstractC1899j instanceof C1977f) || (abstractC1899j instanceof C1982h) || (abstractC1899j instanceof C1905f);
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4303n
    /* renamed from: e */
    public boolean mo15185e() {
        AbstractC1899j abstractC1899j = this.f16163b;
        return (abstractC1899j instanceof C1983h0) || (abstractC1899j instanceof C1929i);
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4303n
    /* renamed from: f */
    public AbstractC4303n mo15186f() {
        AbstractC1899j c1905f;
        C2427f.m11767f(!mo15185e());
        AbstractC1899j abstractC1899j = this.f16163b;
        if (abstractC1899j instanceof C4317u) {
            c1905f = new C4317u(this.f16164c.f10653c, this.f16165d);
        } else if (abstractC1899j instanceof C1992j) {
            c1905f = new C1992j();
        } else if (abstractC1899j instanceof C1977f) {
            c1905f = new C1977f();
        } else if (abstractC1899j instanceof C1982h) {
            c1905f = new C1982h();
        } else if (!(abstractC1899j instanceof C1905f)) {
            String simpleName = this.f16163b.getClass().getSimpleName();
            throw new IllegalStateException(simpleName.length() != 0 ? "Unexpected extractor type for recreation: ".concat(simpleName) : new String("Unexpected extractor type for recreation: "));
        } else {
            c1905f = new C1905f();
        }
        return new C4288e(c1905f, this.f16164c, this.f16165d);
    }
}
