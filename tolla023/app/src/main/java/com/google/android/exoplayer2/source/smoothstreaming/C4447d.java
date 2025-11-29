package com.google.android.exoplayer2.source.smoothstreaming;

import com.google.android.exoplayer2.source.smoothstreaming.AbstractC4445c;
import com.google.android.exoplayer2.source.smoothstreaming.p326e.C4448a;
import com.google.android.exoplayer2.upstream.AbstractC4582e0;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.AbstractC4596g0;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import java.util.ArrayList;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2548v1;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1867w;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1871y;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2283q;
import p063c.p120j.p121a.p122a.p153m2.C2286r0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p153m2.p155v0.C2310h;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2441h;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.d */
/* loaded from: classes.dex */
final class C4447d implements AbstractC2233b0, AbstractC2277o0.AbstractC2278a<C2310h<AbstractC4445c>> {

    /* renamed from: a */
    private final AbstractC4445c.AbstractC4446a f16717a;

    /* renamed from: b */
    private final AbstractC4612l0 f16718b;

    /* renamed from: c */
    private final AbstractC4596g0 f16719c;

    /* renamed from: d */
    private final AbstractC1871y f16720d;

    /* renamed from: e */
    private final AbstractC1867w.C1868a f16721e;

    /* renamed from: f */
    private final AbstractC4582e0 f16722f;

    /* renamed from: g */
    private final AbstractC2246g0.C2247a f16723g;

    /* renamed from: h */
    private final AbstractC4584f f16724h;

    /* renamed from: i */
    private final C2289s0 f16725i;

    /* renamed from: j */
    private final AbstractC2283q f16726j;

    /* renamed from: k */
    private AbstractC2233b0.AbstractC2234a f16727k;

    /* renamed from: l */
    private C4448a f16728l;

    /* renamed from: m */
    private C2310h<AbstractC4445c>[] f16729m;

    /* renamed from: n */
    private AbstractC2277o0 f16730n;

    public C4447d(C4448a c4448a, AbstractC4445c.AbstractC4446a abstractC4446a, AbstractC4612l0 abstractC4612l0, AbstractC2283q abstractC2283q, AbstractC1871y abstractC1871y, AbstractC1867w.C1868a c1868a, AbstractC4582e0 abstractC4582e0, AbstractC2246g0.C2247a c2247a, AbstractC4596g0 abstractC4596g0, AbstractC4584f abstractC4584f) {
        this.f16728l = c4448a;
        this.f16717a = abstractC4446a;
        this.f16718b = abstractC4612l0;
        this.f16719c = abstractC4596g0;
        this.f16720d = abstractC1871y;
        this.f16721e = c1868a;
        this.f16722f = abstractC4582e0;
        this.f16723g = c2247a;
        this.f16724h = abstractC4584f;
        this.f16726j = abstractC2283q;
        this.f16725i = m12630f(c4448a, abstractC1871y);
        C2310h<AbstractC4445c>[] m12626l = m12626l(0);
        this.f16729m = m12626l;
        this.f16730n = abstractC2283q.mo19273a(m12626l);
    }

    /* renamed from: a */
    private C2310h<AbstractC4445c> m12635a(AbstractC2441h abstractC2441h, long j) {
        int m19267C = this.f16725i.m19267C(abstractC2441h.mo18676a());
        return new C2310h<>(this.f16728l.f16736f[m19267C].f16742a, null, null, this.f16717a.mo12636a(this.f16719c, this.f16728l, m19267C, abstractC2441h, this.f16718b), this, this.f16724h, j, this.f16720d, this.f16721e, this.f16722f, this.f16723g);
    }

    /* renamed from: f */
    private static C2289s0 m12630f(C4448a c4448a, AbstractC1871y abstractC1871y) {
        C2286r0[] c2286r0Arr = new C2286r0[c4448a.f16736f.length];
        int i = 0;
        while (true) {
            C4448a.C4450b[] c4450bArr = c4448a.f16736f;
            if (i < c4450bArr.length) {
                C2545v0[] c2545v0Arr = c4450bArr[i].f16751j;
                C2545v0[] c2545v0Arr2 = new C2545v0[c2545v0Arr.length];
                for (int i2 = 0; i2 < c2545v0Arr.length; i2++) {
                    C2545v0 c2545v0 = c2545v0Arr[i2];
                    c2545v0Arr2[i2] = c2545v0.m18057C(abstractC1871y.mo20621b(c2545v0));
                }
                c2286r0Arr[i] = new C2286r0(c2545v0Arr2);
                i++;
            } else {
                return new C2289s0(c2286r0Arr);
            }
        }
    }

    /* renamed from: l */
    private static C2310h<AbstractC4445c>[] m12626l(int i) {
        return new C2310h[i];
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: b */
    public long mo12634b() {
        return this.f16730n.mo12634b();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: c */
    public boolean mo12633c(long j) {
        return this.f16730n.mo12633c(j);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: d */
    public boolean mo12632d() {
        return this.f16730n.mo12632d();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: e */
    public long mo12631e(long j, C2548v1 c2548v1) {
        C2310h<AbstractC4445c>[] c2310hArr;
        for (C2310h<AbstractC4445c> c2310h : this.f16729m) {
            if (c2310h.f9729a == 2) {
                return c2310h.m19217e(j, c2548v1);
            }
        }
        return j;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: g */
    public long mo12629g() {
        return this.f16730n.mo12629g();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: h */
    public void mo12628h(long j) {
        this.f16730n.mo12628h(j);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: m */
    public void mo12625m() {
        this.f16719c.mo12118a();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: n */
    public long mo12624n(long j) {
        for (C2310h<AbstractC4445c> c2310h : this.f16729m) {
            c2310h.m19219R(j);
        }
        return j;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0.AbstractC2278a
    /* renamed from: o */
    public void mo12627i(C2310h<AbstractC4445c> c2310h) {
        this.f16727k.mo12627i(this);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: p */
    public long mo12622p() {
        return -9223372036854775807L;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: q */
    public void mo12621q(AbstractC2233b0.AbstractC2234a abstractC2234a, long j) {
        this.f16727k = abstractC2234a;
        abstractC2234a.mo18110k(this);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: r */
    public long mo12620r(AbstractC2441h[] abstractC2441hArr, boolean[] zArr, AbstractC2273n0[] abstractC2273n0Arr, boolean[] zArr2, long j) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < abstractC2441hArr.length; i++) {
            if (abstractC2273n0Arr[i] != null) {
                C2310h c2310h = (C2310h) abstractC2273n0Arr[i];
                if (abstractC2441hArr[i] == null || !zArr[i]) {
                    c2310h.m19222O();
                    abstractC2273n0Arr[i] = null;
                } else {
                    ((AbstractC4445c) c2310h.m19233D()).mo12638b(abstractC2441hArr[i]);
                    arrayList.add(c2310h);
                }
            }
            if (abstractC2273n0Arr[i] == null && abstractC2441hArr[i] != null) {
                C2310h<AbstractC4445c> m12635a = m12635a(abstractC2441hArr[i], j);
                arrayList.add(m12635a);
                abstractC2273n0Arr[i] = m12635a;
                zArr2[i] = true;
            }
        }
        C2310h<AbstractC4445c>[] m12626l = m12626l(arrayList.size());
        this.f16729m = m12626l;
        arrayList.toArray(m12626l);
        this.f16730n = this.f16726j.mo19273a(this.f16729m);
        return j;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: s */
    public C2289s0 mo12619s() {
        return this.f16725i;
    }

    /* renamed from: t */
    public void m12618t() {
        for (C2310h<AbstractC4445c> c2310h : this.f16729m) {
            c2310h.m19222O();
        }
        this.f16727k = null;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: u */
    public void mo12617u(long j, boolean z) {
        for (C2310h<AbstractC4445c> c2310h : this.f16729m) {
            c2310h.m19215u(j, z);
        }
    }

    /* renamed from: v */
    public void m12616v(C4448a c4448a) {
        this.f16728l = c4448a;
        for (C2310h<AbstractC4445c> c2310h : this.f16729m) {
            c2310h.m19233D().mo12637d(c4448a);
        }
        this.f16727k.mo12627i(this);
    }
}
