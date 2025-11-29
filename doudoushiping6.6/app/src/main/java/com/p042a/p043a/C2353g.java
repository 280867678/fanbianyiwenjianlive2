package com.p042a.p043a;

import com.p042a.p043a.p044a.AbstractC2068aj;
import com.p042a.p043a.p044a.AbstractC2078am;
import com.p042a.p043a.p044a.AbstractC2102be;
import com.p042a.p043a.p044a.AbstractC2138m;
import com.p042a.p043a.p044a.AbstractC2156s;
import com.p042a.p043a.p044a.AbstractC2157t;
import com.p042a.p043a.p044a.AbstractC2161u;
import com.p042a.p043a.p044a.AbstractC2164v;
import com.p042a.p043a.p044a.AbstractC2171w;
import com.p042a.p043a.p044a.AbstractC2174x;
import com.p042a.p043a.p044a.AbstractC2175y;
import com.p042a.p043a.p044a.AbstractC2176z;
import com.p042a.p043a.p045b.C2222b;
import com.p042a.p043a.p046c.C2249f;
import com.p042a.p043a.p047d.C2259aa;
import com.p042a.p043a.p047d.C2260ab;
import com.p042a.p043a.p047d.C2261ac;
import com.p042a.p043a.p047d.C2262ad;
import com.p042a.p043a.p047d.C2263ae;
import com.p042a.p043a.p047d.C2264af;
import com.p042a.p043a.p047d.C2265ag;
import com.p042a.p043a.p047d.C2266ah;
import com.p042a.p043a.p047d.C2267ai;
import com.p042a.p043a.p047d.C2268aj;
import com.p042a.p043a.p047d.C2269ak;
import com.p042a.p043a.p047d.C2270al;
import com.p042a.p043a.p047d.C2271am;
import com.p042a.p043a.p047d.C2272an;
import com.p042a.p043a.p047d.C2273ao;
import com.p042a.p043a.p047d.C2345u;
import com.p042a.p043a.p047d.C2346v;
import com.p042a.p043a.p047d.C2347w;
import com.p042a.p043a.p047d.C2348x;
import com.p042a.p043a.p047d.C2349y;
import com.p042a.p043a.p047d.C2350z;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.g */
/* loaded from: classes2.dex */
public final class C2353g {

    /* renamed from: a */
    private static final C2353g f4432a = new C2353g(new C2249f.AbstractC2251b() { // from class: com.a.a.g.1
        @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
        /* renamed from: a */
        public int mo68056a() {
            return 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }
    });

    /* renamed from: c */
    private static final AbstractC2102be<Integer> f4433c = new AbstractC2102be<Integer>() { // from class: com.a.a.g.4
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo68053a(Integer num) {
            return num.intValue();
        }
    };

    /* renamed from: b */
    private final C2249f.AbstractC2251b f4434b;

    /* renamed from: a */
    public static C2353g m68103a() {
        return f4432a;
    }

    /* renamed from: a */
    public static C2353g m68086a(C2249f.AbstractC2251b bVar) {
        C2363i.m67994b(bVar);
        return new C2353g(bVar);
    }

    /* renamed from: a */
    public static C2353g m68083a(int... iArr) {
        C2363i.m67994b(iArr);
        if (iArr.length == 0) {
            return m68103a();
        }
        return new C2353g(new C2345u(iArr));
    }

    /* renamed from: a */
    public static C2353g m68102a(int i) {
        return new C2353g(new C2345u(new int[]{i}));
    }

    /* renamed from: a */
    public static C2353g m68101a(int i, int i2) {
        if (i >= i2) {
            return m68103a();
        }
        return m68080b(i, i2 - 1);
    }

    /* renamed from: b */
    public static C2353g m68080b(int i, int i2) {
        if (i > i2) {
            return m68103a();
        }
        if (i == i2) {
            return m68102a(i);
        }
        return new C2353g(new C2266ah(i, i2));
    }

    /* renamed from: a */
    public static C2353g m68090a(AbstractC2171w wVar) {
        C2363i.m67994b(wVar);
        return new C2353g(new C2350z(wVar));
    }

    /* renamed from: a */
    public static C2353g m68098a(int i, AbstractC2176z zVar) {
        C2363i.m67994b(zVar);
        return new C2353g(new C2259aa(i, zVar));
    }

    /* renamed from: a */
    public static C2353g m68099a(int i, AbstractC2164v vVar, AbstractC2176z zVar) {
        C2363i.m67994b(vVar);
        return m68098a(i, zVar).m68072c(vVar);
    }

    /* renamed from: a */
    public static C2353g m68085a(C2353g gVar, C2353g gVar2) {
        C2363i.m67994b(gVar);
        C2363i.m67994b(gVar2);
        return new C2353g(new C2346v(gVar.f4434b, gVar2.f4434b));
    }

    private C2353g(C2249f.AbstractC2251b bVar) {
        this.f4434b = bVar;
    }

    /* renamed from: b */
    public C2249f.AbstractC2251b m68082b() {
        return this.f4434b;
    }

    /* renamed from: a */
    public <R> R m68095a(AbstractC2138m<C2353g, R> mVar) {
        C2363i.m67994b(mVar);
        return mVar.mo61126a(this);
    }

    /* renamed from: c */
    public C2375o<Integer> m68073c() {
        return C2375o.m67867a((Iterator) this.f4434b);
    }

    /* renamed from: a */
    public C2353g m68091a(AbstractC2164v vVar) {
        return new C2353g(new C2348x(this.f4434b, vVar));
    }

    /* renamed from: b */
    public C2353g m68074b(AbstractC2164v vVar) {
        return m68091a(AbstractC2164v.C2165a.m68335a(vVar));
    }

    /* renamed from: a */
    public C2353g m68087a(AbstractC2176z zVar) {
        return new C2353g(new C2261ac(this.f4434b, zVar));
    }

    /* renamed from: a */
    public <R> C2375o<R> m68092a(AbstractC2161u<? extends R> uVar) {
        return C2375o.m67867a((Iterator) new C2264af(this.f4434b, uVar));
    }

    /* renamed from: a */
    public C2358h m68088a(AbstractC2175y yVar) {
        return C2358h.m68035a(new C2263ae(this.f4434b, yVar));
    }

    /* renamed from: a */
    public C2253d m68089a(AbstractC2174x xVar) {
        return C2253d.m68168a(new C2262ad(this.f4434b, xVar));
    }

    /* renamed from: b */
    public C2353g m68075b(AbstractC2161u<? extends C2353g> uVar) {
        return new C2353g(new C2349y(this.f4434b, uVar));
    }

    /* renamed from: d */
    public C2353g m68071d() {
        return m68073c().m67830g().m67886a(f4433c);
    }

    /* renamed from: e */
    public C2353g m68069e() {
        return new C2353g(new C2271am(this.f4434b));
    }

    /* renamed from: a */
    public C2353g m68084a(Comparator<Integer> comparator) {
        return m68073c().m67868a(comparator).m67886a(f4433c);
    }

    /* renamed from: b */
    public C2353g m68081b(int i) {
        if (i > 0) {
            return i == 1 ? this : new C2353g(new C2267ai(this.f4434b, i));
        }
        throw new IllegalArgumentException("stepWidth cannot be zero or negative");
    }

    /* renamed from: a */
    public C2353g m68093a(AbstractC2157t tVar) {
        return new C2353g(new C2265ag(this.f4434b, tVar));
    }

    /* renamed from: a */
    public C2353g m68094a(AbstractC2156s sVar) {
        C2363i.m67994b(sVar);
        return new C2353g(new C2268aj(this.f4434b, sVar));
    }

    /* renamed from: a */
    public C2353g m68100a(int i, AbstractC2156s sVar) {
        C2363i.m67994b(sVar);
        return new C2353g(new C2269ak(this.f4434b, i, sVar));
    }

    /* renamed from: c */
    public C2353g m68072c(AbstractC2164v vVar) {
        return new C2353g(new C2273ao(this.f4434b, vVar));
    }

    /* renamed from: d */
    public C2353g m68070d(AbstractC2164v vVar) {
        return new C2353g(new C2272an(this.f4434b, vVar));
    }

    /* renamed from: e */
    public C2353g m68068e(AbstractC2164v vVar) {
        return new C2353g(new C2347w(this.f4434b, vVar));
    }

    /* renamed from: a */
    public C2353g m68097a(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("maxSize cannot be negative");
        } else if (j == 0) {
            return m68103a();
        } else {
            return new C2353g(new C2260ab(this.f4434b, j));
        }
    }

    /* renamed from: b */
    public C2353g m68078b(long j) {
        if (j >= 0) {
            return j == 0 ? this : new C2353g(new C2270al(this.f4434b, j));
        }
        throw new IllegalArgumentException("n cannot be negative");
    }

    /* renamed from: b */
    public void m68076b(AbstractC2157t tVar) {
        while (this.f4434b.hasNext()) {
            tVar.mo68241a(this.f4434b.mo68056a());
        }
    }

    /* renamed from: b */
    public int m68079b(int i, AbstractC2156s sVar) {
        while (this.f4434b.hasNext()) {
            i = sVar.mo68055a(i, this.f4434b.mo68056a());
        }
        return i;
    }

    /* renamed from: b */
    public C2366l m68077b(AbstractC2156s sVar) {
        boolean z = false;
        int i = 0;
        while (this.f4434b.hasNext()) {
            int a = this.f4434b.mo68056a();
            if (!z) {
                z = true;
                i = a;
            } else {
                i = sVar.mo68055a(i, a);
            }
        }
        return z ? C2366l.m67952a(i) : C2366l.m67953a();
    }

    /* renamed from: f */
    public int[] m68067f() {
        return C2222b.m68252a(this.f4434b);
    }

    /* renamed from: a */
    public <R> R m68096a(AbstractC2078am<R> amVar, AbstractC2068aj<R> ajVar) {
        R b = amVar.mo68267b();
        while (this.f4434b.hasNext()) {
            ajVar.m68409a(b, this.f4434b.mo68056a());
        }
        return b;
    }

    /* renamed from: g */
    public int m68065g() {
        int i = 0;
        while (this.f4434b.hasNext()) {
            i += this.f4434b.mo68056a();
        }
        return i;
    }

    /* renamed from: h */
    public C2366l m68063h() {
        return m68077b(new AbstractC2156s() { // from class: com.a.a.g.2
            @Override // com.p042a.p043a.p044a.AbstractC2156s
            /* renamed from: a */
            public int mo68055a(int i, int i2) {
                return i < i2 ? i : i2;
            }
        });
    }

    /* renamed from: i */
    public C2366l m68061i() {
        return m68077b(new AbstractC2156s() { // from class: com.a.a.g.3
            @Override // com.p042a.p043a.p044a.AbstractC2156s
            /* renamed from: a */
            public int mo68055a(int i, int i2) {
                return i > i2 ? i : i2;
            }
        });
    }

    /* renamed from: j */
    public long m68060j() {
        long j = 0;
        while (this.f4434b.hasNext()) {
            this.f4434b.mo68056a();
            j++;
        }
        return j;
    }

    /* renamed from: f */
    public boolean m68066f(AbstractC2164v vVar) {
        while (this.f4434b.hasNext()) {
            if (vVar.mo68331a(this.f4434b.mo68056a())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public boolean m68064g(AbstractC2164v vVar) {
        while (this.f4434b.hasNext()) {
            if (!vVar.mo68331a(this.f4434b.mo68056a())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public boolean m68062h(AbstractC2164v vVar) {
        while (this.f4434b.hasNext()) {
            if (vVar.mo68331a(this.f4434b.mo68056a())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    public C2366l m68059k() {
        if (this.f4434b.hasNext()) {
            return C2366l.m67952a(this.f4434b.mo68056a());
        }
        return C2366l.m67953a();
    }

    /* renamed from: l */
    public int m68058l() {
        if (this.f4434b.hasNext()) {
            int a = this.f4434b.mo68056a();
            if (!this.f4434b.hasNext()) {
                return a;
            }
            throw new IllegalStateException("IntStream contains more than one element");
        }
        throw new NoSuchElementException("IntStream contains no element");
    }

    /* renamed from: m */
    public C2366l m68057m() {
        if (!this.f4434b.hasNext()) {
            return C2366l.m67953a();
        }
        int a = this.f4434b.mo68056a();
        if (!this.f4434b.hasNext()) {
            return C2366l.m67952a(a);
        }
        throw new IllegalStateException("IntStream contains more than one element");
    }
}
