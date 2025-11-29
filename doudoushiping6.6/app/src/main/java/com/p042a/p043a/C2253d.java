package com.p042a.p043a;

import com.p042a.p043a.p044a.AbstractC2067ai;
import com.p042a.p043a.p044a.AbstractC2078am;
import com.p042a.p043a.p044a.AbstractC2101bd;
import com.p042a.p043a.p044a.AbstractC2115e;
import com.p042a.p043a.p044a.AbstractC2116f;
import com.p042a.p043a.p044a.AbstractC2120g;
import com.p042a.p043a.p044a.AbstractC2123h;
import com.p042a.p043a.p044a.AbstractC2130i;
import com.p042a.p043a.p044a.AbstractC2133j;
import com.p042a.p043a.p044a.AbstractC2134k;
import com.p042a.p043a.p044a.AbstractC2135l;
import com.p042a.p043a.p044a.AbstractC2138m;
import com.p042a.p043a.p045b.C2222b;
import com.p042a.p043a.p046c.C2249f;
import com.p042a.p043a.p047d.C2258a;
import com.p042a.p043a.p047d.C2285b;
import com.p042a.p043a.p047d.C2312c;
import com.p042a.p043a.p047d.C2328d;
import com.p042a.p043a.p047d.C2329e;
import com.p042a.p043a.p047d.C2330f;
import com.p042a.p043a.p047d.C2331g;
import com.p042a.p043a.p047d.C2332h;
import com.p042a.p043a.p047d.C2333i;
import com.p042a.p043a.p047d.C2334j;
import com.p042a.p043a.p047d.C2335k;
import com.p042a.p043a.p047d.C2336l;
import com.p042a.p043a.p047d.C2337m;
import com.p042a.p043a.p047d.C2338n;
import com.p042a.p043a.p047d.C2339o;
import com.p042a.p043a.p047d.C2340p;
import com.p042a.p043a.p047d.C2341q;
import com.p042a.p043a.p047d.C2342r;
import com.p042a.p043a.p047d.C2343s;
import com.p042a.p043a.p047d.C2344t;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.d */
/* loaded from: classes2.dex */
public final class C2253d {

    /* renamed from: a */
    private static final C2253d f4192a = new C2253d(new C2249f.AbstractC2250a() { // from class: com.a.a.d.1
        @Override // com.p042a.p043a.p046c.C2249f.AbstractC2250a
        /* renamed from: a */
        public double mo68125a() {
            return 0.0d;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }
    });

    /* renamed from: c */
    private static final AbstractC2101bd<Double> f4193c = new AbstractC2101bd<Double>() { // from class: com.a.a.d.4
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public double mo68137a(Double d) {
            return d.doubleValue();
        }
    };

    /* renamed from: b */
    private final C2249f.AbstractC2250a f4194b;

    /* renamed from: a */
    public static C2253d m68185a() {
        return f4192a;
    }

    /* renamed from: a */
    public static C2253d m68168a(C2249f.AbstractC2250a aVar) {
        C2363i.m67994b(aVar);
        return new C2253d(aVar);
    }

    /* renamed from: a */
    public static C2253d m68165a(double... dArr) {
        C2363i.m67994b(dArr);
        if (dArr.length == 0) {
            return m68185a();
        }
        return new C2253d(new C2258a(dArr));
    }

    /* renamed from: a */
    public static C2253d m68184a(double d) {
        return new C2253d(new C2258a(new double[]{d}));
    }

    /* renamed from: a */
    public static C2253d m68173a(AbstractC2130i iVar) {
        C2363i.m67994b(iVar);
        return new C2253d(new C2330f(iVar));
    }

    /* renamed from: a */
    public static C2253d m68181a(double d, AbstractC2135l lVar) {
        C2363i.m67994b(lVar);
        return new C2253d(new C2331g(d, lVar));
    }

    /* renamed from: a */
    public static C2253d m68182a(double d, AbstractC2123h hVar, AbstractC2135l lVar) {
        C2363i.m67994b(hVar);
        return m68181a(d, lVar).m68156c(hVar);
    }

    /* renamed from: a */
    public static C2253d m68167a(C2253d dVar, C2253d dVar2) {
        C2363i.m67994b(dVar);
        C2363i.m67994b(dVar2);
        return new C2253d(new C2285b(dVar.f4194b, dVar2.f4194b));
    }

    private C2253d(C2249f.AbstractC2250a aVar) {
        this.f4194b = aVar;
    }

    /* renamed from: b */
    public C2249f.AbstractC2250a m68164b() {
        return this.f4194b;
    }

    /* renamed from: a */
    public <R> R m68169a(AbstractC2138m<C2253d, R> mVar) {
        C2363i.m67994b(mVar);
        return mVar.mo61126a(this);
    }

    /* renamed from: c */
    public C2375o<Double> m68157c() {
        return C2375o.m67867a((Iterator) this.f4194b);
    }

    /* renamed from: a */
    public C2253d m68174a(AbstractC2123h hVar) {
        return new C2253d(new C2328d(this.f4194b, hVar));
    }

    /* renamed from: b */
    public C2253d m68158b(AbstractC2123h hVar) {
        return m68174a(AbstractC2123h.C2124a.m68365a(hVar));
    }

    /* renamed from: a */
    public C2253d m68170a(AbstractC2135l lVar) {
        return new C2253d(new C2333i(this.f4194b, lVar));
    }

    /* renamed from: a */
    public <R> C2375o<R> m68175a(AbstractC2120g<? extends R> gVar) {
        return C2375o.m67867a((Iterator) new C2336l(this.f4194b, gVar));
    }

    /* renamed from: a */
    public C2353g m68172a(AbstractC2133j jVar) {
        return C2353g.m68086a(new C2334j(this.f4194b, jVar));
    }

    /* renamed from: a */
    public C2358h m68171a(AbstractC2134k kVar) {
        return C2358h.m68035a(new C2335k(this.f4194b, kVar));
    }

    /* renamed from: b */
    public C2253d m68159b(AbstractC2120g<? extends C2253d> gVar) {
        return new C2253d(new C2329e(this.f4194b, gVar));
    }

    /* renamed from: d */
    public C2253d m68155d() {
        return m68157c().m67830g().m67887a(f4193c);
    }

    /* renamed from: e */
    public C2253d m68153e() {
        return new C2253d(new C2342r(this.f4194b));
    }

    /* renamed from: a */
    public C2253d m68166a(Comparator<Double> comparator) {
        return m68157c().m67868a(comparator).m67887a(f4193c);
    }

    /* renamed from: a */
    public C2253d m68180a(int i) {
        if (i > 0) {
            return i == 1 ? this : new C2253d(new C2338n(this.f4194b, i));
        }
        throw new IllegalArgumentException("stepWidth cannot be zero or negative");
    }

    /* renamed from: a */
    public C2253d m68176a(AbstractC2116f fVar) {
        return new C2253d(new C2337m(this.f4194b, fVar));
    }

    /* renamed from: a */
    public C2253d m68177a(AbstractC2115e eVar) {
        C2363i.m67994b(eVar);
        return new C2253d(new C2339o(this.f4194b, eVar));
    }

    /* renamed from: a */
    public C2253d m68183a(double d, AbstractC2115e eVar) {
        C2363i.m67994b(eVar);
        return new C2253d(new C2340p(this.f4194b, d, eVar));
    }

    /* renamed from: c */
    public C2253d m68156c(AbstractC2123h hVar) {
        return new C2253d(new C2344t(this.f4194b, hVar));
    }

    /* renamed from: d */
    public C2253d m68154d(AbstractC2123h hVar) {
        return new C2253d(new C2343s(this.f4194b, hVar));
    }

    /* renamed from: e */
    public C2253d m68152e(AbstractC2123h hVar) {
        return new C2253d(new C2312c(this.f4194b, hVar));
    }

    /* renamed from: a */
    public C2253d m68179a(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("maxSize cannot be negative");
        } else if (j == 0) {
            return m68185a();
        } else {
            return new C2253d(new C2332h(this.f4194b, j));
        }
    }

    /* renamed from: b */
    public C2253d m68162b(long j) {
        if (j >= 0) {
            return j == 0 ? this : new C2253d(new C2341q(this.f4194b, j));
        }
        throw new IllegalArgumentException("n cannot be negative");
    }

    /* renamed from: b */
    public void m68160b(AbstractC2116f fVar) {
        while (this.f4194b.hasNext()) {
            fVar.mo68247a(this.f4194b.mo68125a());
        }
    }

    /* renamed from: b */
    public double m68163b(double d, AbstractC2115e eVar) {
        while (this.f4194b.hasNext()) {
            d = eVar.mo68139a(d, this.f4194b.mo68125a());
        }
        return d;
    }

    /* renamed from: b */
    public C2365k m68161b(AbstractC2115e eVar) {
        boolean z = false;
        double d = 0.0d;
        while (this.f4194b.hasNext()) {
            double a = this.f4194b.mo68125a();
            if (!z) {
                z = true;
                d = a;
            } else {
                d = eVar.mo68139a(d, a);
            }
        }
        return z ? C2365k.m67970a(d) : C2365k.m67971a();
    }

    /* renamed from: f */
    public double[] m68151f() {
        return C2222b.m68253a(this.f4194b);
    }

    /* renamed from: a */
    public <R> R m68178a(AbstractC2078am<R> amVar, AbstractC2067ai<R> aiVar) {
        R b = amVar.mo68267b();
        while (this.f4194b.hasNext()) {
            aiVar.m68410a(b, this.f4194b.mo68125a());
        }
        return b;
    }

    /* renamed from: g */
    public double m68149g() {
        double d = 0.0d;
        while (this.f4194b.hasNext()) {
            d += this.f4194b.mo68125a();
        }
        return d;
    }

    /* renamed from: h */
    public C2365k m68147h() {
        return m68161b(new AbstractC2115e() { // from class: com.a.a.d.2
            @Override // com.p042a.p043a.p044a.AbstractC2115e
            /* renamed from: a */
            public double mo68139a(double d, double d2) {
                return Math.min(d, d2);
            }
        });
    }

    /* renamed from: i */
    public C2365k m68145i() {
        return m68161b(new AbstractC2115e() { // from class: com.a.a.d.3
            @Override // com.p042a.p043a.p044a.AbstractC2115e
            /* renamed from: a */
            public double mo68139a(double d, double d2) {
                return Math.max(d, d2);
            }
        });
    }

    /* renamed from: j */
    public long m68144j() {
        long j = 0;
        while (this.f4194b.hasNext()) {
            this.f4194b.mo68125a();
            j++;
        }
        return j;
    }

    /* renamed from: k */
    public C2365k m68143k() {
        double d = 0.0d;
        long j = 0;
        while (this.f4194b.hasNext()) {
            d += this.f4194b.mo68125a();
            j++;
        }
        if (j == 0) {
            return C2365k.m67971a();
        }
        double d2 = j;
        Double.isNaN(d2);
        return C2365k.m67970a(d / d2);
    }

    /* renamed from: f */
    public boolean m68150f(AbstractC2123h hVar) {
        while (this.f4194b.hasNext()) {
            if (hVar.mo68361a(this.f4194b.mo68125a())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public boolean m68148g(AbstractC2123h hVar) {
        while (this.f4194b.hasNext()) {
            if (!hVar.mo68361a(this.f4194b.mo68125a())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public boolean m68146h(AbstractC2123h hVar) {
        while (this.f4194b.hasNext()) {
            if (hVar.mo68361a(this.f4194b.mo68125a())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: l */
    public C2365k m68142l() {
        if (this.f4194b.hasNext()) {
            return C2365k.m67970a(this.f4194b.mo68125a());
        }
        return C2365k.m67971a();
    }

    /* renamed from: m */
    public double m68141m() {
        if (this.f4194b.hasNext()) {
            double a = this.f4194b.mo68125a();
            if (!this.f4194b.hasNext()) {
                return a;
            }
            throw new IllegalStateException("DoubleStream contains more than one element");
        }
        throw new NoSuchElementException("DoubleStream contains no element");
    }

    /* renamed from: n */
    public C2365k m68140n() {
        if (!this.f4194b.hasNext()) {
            return C2365k.m67971a();
        }
        double a = this.f4194b.mo68125a();
        if (!this.f4194b.hasNext()) {
            return C2365k.m67970a(a);
        }
        throw new IllegalStateException("DoubleStream contains more than one element");
    }
}
