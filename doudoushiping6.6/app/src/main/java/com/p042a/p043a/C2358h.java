package com.p042a.p043a;

import com.p042a.p043a.p044a.AbstractC2044aa;
import com.p042a.p043a.p044a.AbstractC2045ab;
import com.p042a.p043a.p044a.AbstractC2049ac;
import com.p042a.p043a.p044a.AbstractC2052ad;
import com.p042a.p043a.p044a.AbstractC2059ae;
import com.p042a.p043a.p044a.AbstractC2062af;
import com.p042a.p043a.p044a.AbstractC2063ag;
import com.p042a.p043a.p044a.AbstractC2064ah;
import com.p042a.p043a.p044a.AbstractC2069ak;
import com.p042a.p043a.p044a.AbstractC2078am;
import com.p042a.p043a.p044a.AbstractC2103bf;
import com.p042a.p043a.p044a.AbstractC2138m;
import com.p042a.p043a.p045b.C2222b;
import com.p042a.p043a.p046c.C2249f;
import com.p042a.p043a.p047d.C2274ap;
import com.p042a.p043a.p047d.C2275aq;
import com.p042a.p043a.p047d.C2276ar;
import com.p042a.p043a.p047d.C2277as;
import com.p042a.p043a.p047d.C2278at;
import com.p042a.p043a.p047d.C2279au;
import com.p042a.p043a.p047d.C2280av;
import com.p042a.p043a.p047d.C2281aw;
import com.p042a.p043a.p047d.C2282ax;
import com.p042a.p043a.p047d.C2283ay;
import com.p042a.p043a.p047d.C2284az;
import com.p042a.p043a.p047d.C2286ba;
import com.p042a.p043a.p047d.C2287bb;
import com.p042a.p043a.p047d.C2288bc;
import com.p042a.p043a.p047d.C2289bd;
import com.p042a.p043a.p047d.C2290be;
import com.p042a.p043a.p047d.C2291bf;
import com.p042a.p043a.p047d.C2292bg;
import com.p042a.p043a.p047d.C2293bh;
import com.p042a.p043a.p047d.C2294bi;
import com.p042a.p043a.p047d.C2295bj;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.h */
/* loaded from: classes2.dex */
public final class C2358h {

    /* renamed from: a */
    private static final C2358h f4437a = new C2358h(new C2249f.AbstractC2252c() { // from class: com.a.a.h.1
        @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
        /* renamed from: a */
        public long mo68005a() {
            return 0L;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }
    });

    /* renamed from: c */
    private static final AbstractC2103bf<Long> f4438c = new AbstractC2103bf<Long>() { // from class: com.a.a.h.4
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public long mo68002a(Long l) {
            return l.longValue();
        }
    };

    /* renamed from: b */
    private final C2249f.AbstractC2252c f4439b;

    /* renamed from: a */
    public static C2358h m68052a() {
        return f4437a;
    }

    /* renamed from: a */
    public static C2358h m68035a(C2249f.AbstractC2252c cVar) {
        C2363i.m67994b(cVar);
        return new C2358h(cVar);
    }

    /* renamed from: a */
    public static C2358h m68032a(long... jArr) {
        C2363i.m67994b(jArr);
        if (jArr.length == 0) {
            return m68052a();
        }
        return new C2358h(new C2274ap(jArr));
    }

    /* renamed from: a */
    public static C2358h m68050a(long j) {
        return new C2358h(new C2274ap(new long[]{j}));
    }

    /* renamed from: a */
    public static C2358h m68049a(long j, long j2) {
        if (j >= j2) {
            return m68052a();
        }
        return m68029b(j, j2 - 1);
    }

    /* renamed from: b */
    public static C2358h m68029b(long j, long j2) {
        if (j > j2) {
            return m68052a();
        }
        if (j == j2) {
            return m68050a(j);
        }
        return new C2358h(new C2288bc(j, j2));
    }

    /* renamed from: a */
    public static C2358h m68041a(AbstractC2059ae aeVar) {
        C2363i.m67994b(aeVar);
        return new C2358h(new C2279au(aeVar));
    }

    /* renamed from: a */
    public static C2358h m68046a(long j, AbstractC2064ah ahVar) {
        C2363i.m67994b(ahVar);
        return new C2358h(new C2280av(j, ahVar));
    }

    /* renamed from: a */
    public static C2358h m68047a(long j, AbstractC2052ad adVar, AbstractC2064ah ahVar) {
        C2363i.m67994b(adVar);
        return m68046a(j, ahVar).m68021c(adVar);
    }

    /* renamed from: a */
    public static C2358h m68034a(C2358h hVar, C2358h hVar2) {
        C2363i.m67994b(hVar);
        C2363i.m67994b(hVar2);
        return new C2358h(new C2275aq(hVar.f4439b, hVar2.f4439b));
    }

    private C2358h(C2249f.AbstractC2252c cVar) {
        this.f4439b = cVar;
    }

    /* renamed from: b */
    public C2249f.AbstractC2252c m68031b() {
        return this.f4439b;
    }

    /* renamed from: a */
    public <R> R m68036a(AbstractC2138m<C2358h, R> mVar) {
        C2363i.m67994b(mVar);
        return mVar.mo61126a(this);
    }

    /* renamed from: c */
    public C2375o<Long> m68023c() {
        return C2375o.m67867a((Iterator) this.f4439b);
    }

    /* renamed from: a */
    public C2358h m68042a(AbstractC2052ad adVar) {
        return new C2358h(new C2277as(this.f4439b, adVar));
    }

    /* renamed from: b */
    public C2358h m68024b(AbstractC2052ad adVar) {
        return m68042a(AbstractC2052ad.C2053a.m68423a(adVar));
    }

    /* renamed from: a */
    public C2358h m68038a(AbstractC2064ah ahVar) {
        return new C2358h(new C2282ax(this.f4439b, ahVar));
    }

    /* renamed from: a */
    public <R> C2375o<R> m68043a(AbstractC2049ac<? extends R> acVar) {
        return C2375o.m67867a((Iterator) new C2286ba(this.f4439b, acVar));
    }

    /* renamed from: a */
    public C2353g m68039a(AbstractC2063ag agVar) {
        return C2353g.m68086a(new C2284az(this.f4439b, agVar));
    }

    /* renamed from: a */
    public C2253d m68040a(AbstractC2062af afVar) {
        return C2253d.m68168a(new C2283ay(this.f4439b, afVar));
    }

    /* renamed from: b */
    public C2358h m68025b(AbstractC2049ac<? extends C2358h> acVar) {
        return new C2358h(new C2278at(this.f4439b, acVar));
    }

    /* renamed from: d */
    public C2358h m68020d() {
        return m68023c().m67830g().m67885a(f4438c);
    }

    /* renamed from: e */
    public C2358h m68018e() {
        return new C2358h(new C2293bh(this.f4439b));
    }

    /* renamed from: a */
    public C2358h m68033a(Comparator<Long> comparator) {
        return m68023c().m67868a(comparator).m67885a(f4438c);
    }

    /* renamed from: a */
    public C2358h m68051a(int i) {
        if (i > 0) {
            return i == 1 ? this : new C2358h(new C2289bd(this.f4439b, i));
        }
        throw new IllegalArgumentException("stepWidth cannot be zero or negative");
    }

    /* renamed from: a */
    public C2358h m68044a(AbstractC2045ab abVar) {
        return new C2358h(new C2287bb(this.f4439b, abVar));
    }

    /* renamed from: a */
    public C2358h m68045a(AbstractC2044aa aaVar) {
        C2363i.m67994b(aaVar);
        return new C2358h(new C2290be(this.f4439b, aaVar));
    }

    /* renamed from: a */
    public C2358h m68048a(long j, AbstractC2044aa aaVar) {
        C2363i.m67994b(aaVar);
        return new C2358h(new C2291bf(this.f4439b, j, aaVar));
    }

    /* renamed from: c */
    public C2358h m68021c(AbstractC2052ad adVar) {
        return new C2358h(new C2295bj(this.f4439b, adVar));
    }

    /* renamed from: d */
    public C2358h m68019d(AbstractC2052ad adVar) {
        return new C2358h(new C2294bi(this.f4439b, adVar));
    }

    /* renamed from: e */
    public C2358h m68017e(AbstractC2052ad adVar) {
        return new C2358h(new C2276ar(this.f4439b, adVar));
    }

    /* renamed from: b */
    public C2358h m68030b(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("maxSize cannot be negative");
        } else if (j == 0) {
            return m68052a();
        } else {
            return new C2358h(new C2281aw(this.f4439b, j));
        }
    }

    /* renamed from: c */
    public C2358h m68022c(long j) {
        if (j >= 0) {
            return j == 0 ? this : new C2358h(new C2292bg(this.f4439b, j));
        }
        throw new IllegalArgumentException("n cannot be negative");
    }

    /* renamed from: b */
    public void m68026b(AbstractC2045ab abVar) {
        while (this.f4439b.hasNext()) {
            abVar.mo68234a(this.f4439b.mo68005a());
        }
    }

    /* renamed from: b */
    public long m68028b(long j, AbstractC2044aa aaVar) {
        while (this.f4439b.hasNext()) {
            j = aaVar.mo68004a(j, this.f4439b.mo68005a());
        }
        return j;
    }

    /* renamed from: b */
    public C2367m m68027b(AbstractC2044aa aaVar) {
        boolean z = false;
        long j = 0;
        while (this.f4439b.hasNext()) {
            long a = this.f4439b.mo68005a();
            if (!z) {
                z = true;
                j = a;
            } else {
                j = aaVar.mo68004a(j, a);
            }
        }
        return z ? C2367m.m67934a(j) : C2367m.m67935a();
    }

    /* renamed from: f */
    public long[] m68016f() {
        return C2222b.m68251a(this.f4439b);
    }

    /* renamed from: a */
    public <R> R m68037a(AbstractC2078am<R> amVar, AbstractC2069ak<R> akVar) {
        R b = amVar.mo68267b();
        while (this.f4439b.hasNext()) {
            akVar.m68408a(b, this.f4439b.mo68005a());
        }
        return b;
    }

    /* renamed from: g */
    public long m68014g() {
        long j = 0;
        while (this.f4439b.hasNext()) {
            j += this.f4439b.mo68005a();
        }
        return j;
    }

    /* renamed from: h */
    public C2367m m68012h() {
        return m68027b(new AbstractC2044aa() { // from class: com.a.a.h.2
            @Override // com.p042a.p043a.p044a.AbstractC2044aa
            /* renamed from: a */
            public long mo68004a(long j, long j2) {
                return Math.min(j, j2);
            }
        });
    }

    /* renamed from: i */
    public C2367m m68010i() {
        return m68027b(new AbstractC2044aa() { // from class: com.a.a.h.3
            @Override // com.p042a.p043a.p044a.AbstractC2044aa
            /* renamed from: a */
            public long mo68004a(long j, long j2) {
                return Math.max(j, j2);
            }
        });
    }

    /* renamed from: j */
    public long m68009j() {
        long j = 0;
        while (this.f4439b.hasNext()) {
            this.f4439b.mo68005a();
            j++;
        }
        return j;
    }

    /* renamed from: f */
    public boolean m68015f(AbstractC2052ad adVar) {
        while (this.f4439b.hasNext()) {
            if (adVar.mo68417a(this.f4439b.mo68005a())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public boolean m68013g(AbstractC2052ad adVar) {
        while (this.f4439b.hasNext()) {
            if (!adVar.mo68417a(this.f4439b.mo68005a())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public boolean m68011h(AbstractC2052ad adVar) {
        while (this.f4439b.hasNext()) {
            if (adVar.mo68417a(this.f4439b.mo68005a())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    public C2367m m68008k() {
        if (this.f4439b.hasNext()) {
            return C2367m.m67934a(this.f4439b.mo68005a());
        }
        return C2367m.m67935a();
    }

    /* renamed from: l */
    public long m68007l() {
        if (this.f4439b.hasNext()) {
            long a = this.f4439b.mo68005a();
            if (!this.f4439b.hasNext()) {
                return a;
            }
            throw new IllegalStateException("LongStream contains more than one element");
        }
        throw new NoSuchElementException("LongStream contains no element");
    }

    /* renamed from: m */
    public C2367m m68006m() {
        if (!this.f4439b.hasNext()) {
            return C2367m.m67935a();
        }
        long a = this.f4439b.mo68005a();
        if (!this.f4439b.hasNext()) {
            return C2367m.m67934a(a);
        }
        throw new IllegalStateException("LongStream contains more than one element");
    }
}
