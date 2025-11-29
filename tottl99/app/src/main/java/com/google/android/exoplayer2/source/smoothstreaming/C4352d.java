package com.google.android.exoplayer2.source.smoothstreaming;

import com.google.android.exoplayer2.source.smoothstreaming.AbstractC4350c;
import com.google.android.exoplayer2.source.smoothstreaming.p322e.C4353a;
import com.google.android.exoplayer2.upstream.AbstractC4487e0;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.AbstractC4501g0;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import java.util.ArrayList;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2506v1;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1825w;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1829y;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2241q;
import p063c.p118i.p119a.p120a.p151m2.C2244r0;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2268h;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.d */
/* loaded from: classes.dex */
final class C4352d implements AbstractC2191b0, AbstractC2235o0.AbstractC2236a<C2268h<AbstractC4350c>> {

    /* renamed from: a */
    private final AbstractC4350c.AbstractC4351a f16531a;

    /* renamed from: b */
    private final AbstractC4517l0 f16532b;

    /* renamed from: c */
    private final AbstractC4501g0 f16533c;

    /* renamed from: d */
    private final AbstractC1829y f16534d;

    /* renamed from: e */
    private final AbstractC1825w.C1826a f16535e;

    /* renamed from: f */
    private final AbstractC4487e0 f16536f;

    /* renamed from: g */
    private final AbstractC2204g0.C2205a f16537g;

    /* renamed from: h */
    private final AbstractC4489f f16538h;

    /* renamed from: i */
    private final C2247s0 f16539i;

    /* renamed from: j */
    private final AbstractC2241q f16540j;

    /* renamed from: k */
    private AbstractC2191b0.AbstractC2192a f16541k;

    /* renamed from: l */
    private C4353a f16542l;

    /* renamed from: m */
    private C2268h<AbstractC4350c>[] f16543m;

    /* renamed from: n */
    private AbstractC2235o0 f16544n;

    public C4352d(C4353a c4353a, AbstractC4350c.AbstractC4351a abstractC4351a, AbstractC4517l0 abstractC4517l0, AbstractC2241q abstractC2241q, AbstractC1829y abstractC1829y, AbstractC1825w.C1826a c1826a, AbstractC4487e0 abstractC4487e0, AbstractC2204g0.C2205a c2205a, AbstractC4501g0 abstractC4501g0, AbstractC4489f abstractC4489f) {
        this.f16542l = c4353a;
        this.f16531a = abstractC4351a;
        this.f16532b = abstractC4517l0;
        this.f16533c = abstractC4501g0;
        this.f16534d = abstractC1829y;
        this.f16535e = c1826a;
        this.f16536f = abstractC4487e0;
        this.f16537g = c2205a;
        this.f16538h = abstractC4489f;
        this.f16540j = abstractC2241q;
        this.f16539i = m18910f(c4353a, abstractC1829y);
        C2268h<AbstractC4350c>[] m18911l = m18911l(0);
        this.f16543m = m18911l;
        this.f16544n = abstractC2241q.mo8450a(m18911l);
    }

    /* renamed from: a */
    private C2268h<AbstractC4350c> m18909a(AbstractC2399h abstractC2399h, long j) {
        int mo8463C = this.f16539i.mo8463C(abstractC2399h.mo8742a());
        return new C2268h<>(this.f16542l.f16550f[mo8463C].f16556a, null, null, this.f16531a.mo15317a(this.f16533c, this.f16542l, mo8463C, abstractC2399h, this.f16532b), this, this.f16538h, j, this.f16534d, this.f16535e, this.f16536f, this.f16537g);
    }

    /* renamed from: f */
    private static C2247s0 m18910f(C4353a c4353a, AbstractC1829y abstractC1829y) {
        C2244r0[] c2244r0Arr = new C2244r0[c4353a.f16550f.length];
        int i = 0;
        while (true) {
            C4353a.C4355b[] c4355bArr = c4353a.f16550f;
            if (i < c4355bArr.length) {
                C2503v0[] c2503v0Arr = c4355bArr[i].f16565j;
                C2503v0[] c2503v0Arr2 = new C2503v0[c2503v0Arr.length];
                for (int i2 = 0; i2 < c2503v0Arr.length; i2++) {
                    C2503v0 c2503v0 = c2503v0Arr[i2];
                    c2503v0Arr2[i2] = c2503v0.mo9036C(abstractC1829y.mo7509b(c2503v0));
                }
                c2244r0Arr[i] = new C2244r0(c2503v0Arr2);
                i++;
            } else {
                return new C2247s0(c2244r0Arr);
            }
        }
    }

    /* renamed from: l */
    private static C2268h<AbstractC4350c>[] m18911l(int i) {
        return new C2268h[i];
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: b */
    public long mo8279b() {
        return this.f16544n.mo8279b();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: c */
    public boolean mo8280c(long j) {
        return this.f16544n.mo8280c(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: d */
    public boolean mo8281d() {
        return this.f16544n.mo8281d();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: e */
    public long mo8282e(long j, C2506v1 c2506v1) {
        C2268h<AbstractC4350c>[] c2268hArr;
        for (C2268h<AbstractC4350c> c2268h : this.f16543m) {
            if (c2268h.f9695a == 2) {
                return c2268h.mo8513e(j, c2506v1);
            }
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: g */
    public long mo8283g() {
        return this.f16544n.mo8283g();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: h */
    public void mo8284h(long j) {
        this.f16544n.mo8284h(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: m */
    public void mo8285m() {
        this.f16533c.mo15042a();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: n */
    public long mo8286n(long j) {
        for (C2268h<AbstractC4350c> c2268h : this.f16543m) {
            c2268h.mo8511R(j);
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0.AbstractC2236a
    /* renamed from: o */
    public void mo8433i(C2268h<AbstractC4350c> c2268h) {
        this.f16541k.mo8433i(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: p */
    public long mo8287p() {
        return -9223372036854775807L;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: q */
    public void mo8288q(AbstractC2191b0.AbstractC2192a abstractC2192a, long j) {
        this.f16541k = abstractC2192a;
        abstractC2192a.mo8292k(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: r */
    public long mo8289r(AbstractC2399h[] abstractC2399hArr, boolean[] zArr, AbstractC2231n0[] abstractC2231n0Arr, boolean[] zArr2, long j) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < abstractC2399hArr.length; i++) {
            if (abstractC2231n0Arr[i] != null) {
                C2268h c2268h = (C2268h) abstractC2231n0Arr[i];
                if (abstractC2399hArr[i] == null || !zArr[i]) {
                    c2268h.mo8509O();
                    abstractC2231n0Arr[i] = null;
                } else {
                    ((AbstractC4350c) c2268h.mo8504D()).mo15315b(abstractC2399hArr[i]);
                    arrayList.add(c2268h);
                }
            }
            if (abstractC2231n0Arr[i] == null && abstractC2399hArr[i] != null) {
                C2268h<AbstractC4350c> m18909a = m18909a(abstractC2399hArr[i], j);
                arrayList.add(m18909a);
                abstractC2231n0Arr[i] = m18909a;
                zArr2[i] = true;
            }
        }
        C2268h<AbstractC4350c>[] m18911l = m18911l(arrayList.size());
        this.f16543m = m18911l;
        arrayList.toArray(m18911l);
        this.f16544n = this.f16540j.mo8450a(this.f16543m);
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: s */
    public C2247s0 mo8290s() {
        return this.f16539i;
    }

    /* renamed from: t */
    public void mo15319t() {
        for (C2268h<AbstractC4350c> c2268h : this.f16543m) {
            c2268h.mo8509O();
        }
        this.f16541k = null;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: u */
    public void mo8291u(long j, boolean z) {
        for (C2268h<AbstractC4350c> c2268h : this.f16543m) {
            c2268h.mo8514u(j, z);
        }
    }

    /* renamed from: v */
    public void mo15320v(C4353a c4353a) {
        this.f16542l = c4353a;
        for (C2268h<AbstractC4350c> c2268h : this.f16543m) {
            c2268h.mo8504D().mo15316d(c4353a);
        }
        this.f16541k.mo8433i(this);
    }
}
