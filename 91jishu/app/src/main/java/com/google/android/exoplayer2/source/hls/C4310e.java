package com.google.android.exoplayer2.source.hls;

import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p129i2.p135j0.C1923f;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1947i;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1995f;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C2000h;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C2001h0;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C2010j;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;

/* renamed from: com.google.android.exoplayer2.source.hls.e */
/* loaded from: classes.dex */
public final class C4310e implements AbstractC4325n {

    /* renamed from: a */
    private static final C2059x f16175a = new C2059x();

    /* renamed from: b */
    final AbstractC1917j f16176b;

    /* renamed from: c */
    private final C2521v0 f16177c;

    /* renamed from: d */
    private final C2467m0 f16178d;

    public C4310e(AbstractC1917j abstractC1917j, C2521v0 c2521v0, C2467m0 c2467m0) {
        this.f16176b = abstractC1917j;
        this.f16177c = c2521v0;
        this.f16178d = c2467m0;
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4325n
    /* renamed from: a */
    public boolean mo11959a(AbstractC1928k abstractC1928k) {
        return this.f16176b.mo11857g(abstractC1928k, f16175a) == 0;
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4325n
    /* renamed from: b */
    public void mo11958b(AbstractC1962l abstractC1962l) {
        this.f16176b.mo11861b(abstractC1962l);
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4325n
    /* renamed from: c */
    public void mo11957c() {
        this.f16176b.mo11860c(0L, 0L);
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4325n
    /* renamed from: d */
    public boolean mo11956d() {
        AbstractC1917j abstractC1917j = this.f16176b;
        return (abstractC1917j instanceof C2010j) || (abstractC1917j instanceof C1995f) || (abstractC1917j instanceof C2000h) || (abstractC1917j instanceof C1923f);
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4325n
    /* renamed from: e */
    public boolean mo11955e() {
        AbstractC1917j abstractC1917j = this.f16176b;
        return (abstractC1917j instanceof C2001h0) || (abstractC1917j instanceof C1947i);
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4325n
    /* renamed from: f */
    public AbstractC4325n mo11954f() {
        AbstractC1917j c1923f;
        C2445f.m17559f(!mo11955e());
        AbstractC1917j abstractC1917j = this.f16176b;
        if (abstractC1917j instanceof C4339u) {
            c1923f = new C4339u(this.f16177c.f10659c, this.f16178d);
        } else if (abstractC1917j instanceof C2010j) {
            c1923f = new C2010j();
        } else if (abstractC1917j instanceof C1995f) {
            c1923f = new C1995f();
        } else if (abstractC1917j instanceof C2000h) {
            c1923f = new C2000h();
        } else if (!(abstractC1917j instanceof C1923f)) {
            String simpleName = this.f16176b.getClass().getSimpleName();
            throw new IllegalStateException(simpleName.length() != 0 ? "Unexpected extractor type for recreation: ".concat(simpleName) : new String("Unexpected extractor type for recreation: "));
        } else {
            c1923f = new C1923f();
        }
        return new C4310e(c1923f, this.f16177c, this.f16178d);
    }
}
