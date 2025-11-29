package com.google.android.exoplayer2.source.smoothstreaming;

import com.google.android.exoplayer2.source.smoothstreaming.AbstractC4372c;
import com.google.android.exoplayer2.source.smoothstreaming.p321e.C4375a;
import com.google.android.exoplayer2.upstream.AbstractC4509e0;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.AbstractC4523g0;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import java.util.ArrayList;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2524v1;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1843w;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1847y;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2259q;
import p063c.p118i.p119a.p120a.p151m2.C2262r0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p151m2.p153v0.C2286h;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2417h;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.d */
/* loaded from: classes.dex */
final class C4374d implements AbstractC2209b0, AbstractC2253o0.AbstractC2254a<C2286h<AbstractC4372c>> {

    /* renamed from: a */
    private final AbstractC4372c.AbstractC4373a f16544a;

    /* renamed from: b */
    private final AbstractC4539l0 f16545b;

    /* renamed from: c */
    private final AbstractC4523g0 f16546c;

    /* renamed from: d */
    private final AbstractC1847y f16547d;

    /* renamed from: e */
    private final AbstractC1843w.C1844a f16548e;

    /* renamed from: f */
    private final AbstractC4509e0 f16549f;

    /* renamed from: g */
    private final AbstractC2222g0.C2223a f16550g;

    /* renamed from: h */
    private final AbstractC4511f f16551h;

    /* renamed from: i */
    private final C2265s0 f16552i;

    /* renamed from: j */
    private final AbstractC2259q f16553j;

    /* renamed from: k */
    private AbstractC2209b0.AbstractC2210a f16554k;

    /* renamed from: l */
    private C4375a f16555l;

    /* renamed from: m */
    private C2286h<AbstractC4372c>[] f16556m;

    /* renamed from: n */
    private AbstractC2253o0 f16557n;

    public C4374d(C4375a c4375a, AbstractC4372c.AbstractC4373a abstractC4373a, AbstractC4539l0 abstractC4539l0, AbstractC2259q abstractC2259q, AbstractC1847y abstractC1847y, AbstractC1843w.C1844a c1844a, AbstractC4509e0 abstractC4509e0, AbstractC2222g0.C2223a c2223a, AbstractC4523g0 abstractC4523g0, AbstractC4511f abstractC4511f) {
        this.f16555l = c4375a;
        this.f16544a = abstractC4373a;
        this.f16545b = abstractC4539l0;
        this.f16546c = abstractC4523g0;
        this.f16547d = abstractC1847y;
        this.f16548e = c1844a;
        this.f16549f = abstractC4509e0;
        this.f16550g = c2223a;
        this.f16551h = abstractC4511f;
        this.f16553j = abstractC2259q;
        this.f16552i = m11720f(c4375a, abstractC1847y);
        C2286h<AbstractC4372c>[] m11716l = m11716l(0);
        this.f16556m = m11716l;
        this.f16557n = abstractC2259q.mo18266a(m11716l);
    }

    /* renamed from: a */
    private C2286h<AbstractC4372c> m11725a(AbstractC2417h abstractC2417h, long j) {
        int m18260C = this.f16552i.m18260C(abstractC2417h.mo17669a());
        return new C2286h<>(this.f16555l.f16563f[m18260C].f16569a, null, null, this.f16544a.mo11726a(this.f16546c, this.f16555l, m18260C, abstractC2417h, this.f16545b), this, this.f16551h, j, this.f16547d, this.f16548e, this.f16549f, this.f16550g);
    }

    /* renamed from: f */
    private static C2265s0 m11720f(C4375a c4375a, AbstractC1847y abstractC1847y) {
        C2262r0[] c2262r0Arr = new C2262r0[c4375a.f16563f.length];
        int i = 0;
        while (true) {
            C4375a.C4377b[] c4377bArr = c4375a.f16563f;
            if (i < c4377bArr.length) {
                C2521v0[] c2521v0Arr = c4377bArr[i].f16578j;
                C2521v0[] c2521v0Arr2 = new C2521v0[c2521v0Arr.length];
                for (int i2 = 0; i2 < c2521v0Arr.length; i2++) {
                    C2521v0 c2521v0 = c2521v0Arr[i2];
                    c2521v0Arr2[i2] = c2521v0.m17050C(abstractC1847y.mo19614b(c2521v0));
                }
                c2262r0Arr[i] = new C2262r0(c2521v0Arr2);
                i++;
            } else {
                return new C2265s0(c2262r0Arr);
            }
        }
    }

    /* renamed from: l */
    private static C2286h<AbstractC4372c>[] m11716l(int i) {
        return new C2286h[i];
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: b */
    public long mo11724b() {
        return this.f16557n.mo11724b();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: c */
    public boolean mo11723c(long j) {
        return this.f16557n.mo11723c(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: d */
    public boolean mo11722d() {
        return this.f16557n.mo11722d();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: e */
    public long mo11721e(long j, C2524v1 c2524v1) {
        C2286h<AbstractC4372c>[] c2286hArr;
        for (C2286h<AbstractC4372c> c2286h : this.f16556m) {
            if (c2286h.f9701a == 2) {
                return c2286h.m18210e(j, c2524v1);
            }
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: g */
    public long mo11719g() {
        return this.f16557n.mo11719g();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: h */
    public void mo11718h(long j) {
        this.f16557n.mo11718h(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: m */
    public void mo11715m() {
        this.f16546c.mo11208a();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: n */
    public long mo11714n(long j) {
        for (C2286h<AbstractC4372c> c2286h : this.f16556m) {
            c2286h.m18212R(j);
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0.AbstractC2254a
    /* renamed from: o */
    public void mo11717i(C2286h<AbstractC4372c> c2286h) {
        this.f16554k.mo11717i(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: p */
    public long mo11712p() {
        return -9223372036854775807L;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: q */
    public void mo11711q(AbstractC2209b0.AbstractC2210a abstractC2210a, long j) {
        this.f16554k = abstractC2210a;
        abstractC2210a.mo17103k(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: r */
    public long mo11710r(AbstractC2417h[] abstractC2417hArr, boolean[] zArr, AbstractC2249n0[] abstractC2249n0Arr, boolean[] zArr2, long j) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < abstractC2417hArr.length; i++) {
            if (abstractC2249n0Arr[i] != null) {
                C2286h c2286h = (C2286h) abstractC2249n0Arr[i];
                if (abstractC2417hArr[i] == null || !zArr[i]) {
                    c2286h.m18215O();
                    abstractC2249n0Arr[i] = null;
                } else {
                    ((AbstractC4372c) c2286h.m18226D()).mo11728b(abstractC2417hArr[i]);
                    arrayList.add(c2286h);
                }
            }
            if (abstractC2249n0Arr[i] == null && abstractC2417hArr[i] != null) {
                C2286h<AbstractC4372c> m11725a = m11725a(abstractC2417hArr[i], j);
                arrayList.add(m11725a);
                abstractC2249n0Arr[i] = m11725a;
                zArr2[i] = true;
            }
        }
        C2286h<AbstractC4372c>[] m11716l = m11716l(arrayList.size());
        this.f16556m = m11716l;
        arrayList.toArray(m11716l);
        this.f16557n = this.f16553j.mo18266a(this.f16556m);
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: s */
    public C2265s0 mo11709s() {
        return this.f16552i;
    }

    /* renamed from: t */
    public void m11708t() {
        for (C2286h<AbstractC4372c> c2286h : this.f16556m) {
            c2286h.m18215O();
        }
        this.f16554k = null;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: u */
    public void mo11707u(long j, boolean z) {
        for (C2286h<AbstractC4372c> c2286h : this.f16556m) {
            c2286h.m18208u(j, z);
        }
    }

    /* renamed from: v */
    public void m11706v(C4375a c4375a) {
        this.f16555l = c4375a;
        for (C2286h<AbstractC4372c> c2286h : this.f16556m) {
            c2286h.m18226D().mo11727d(c4375a);
        }
        this.f16554k.mo11717i(this);
    }
}
