package com.p042a.p043a;

import com.p042a.p043a.p044a.AbstractC2041a;
import com.p042a.p043a.p044a.AbstractC2070al;
import com.p042a.p043a.p044a.AbstractC2078am;
import com.p042a.p043a.p044a.AbstractC2094b;
import com.p042a.p043a.p044a.AbstractC2101bd;
import com.p042a.p043a.p044a.AbstractC2102be;
import com.p042a.p043a.p044a.AbstractC2103bf;
import com.p042a.p043a.p044a.AbstractC2104bg;
import com.p042a.p043a.p044a.AbstractC2107c;
import com.p042a.p043a.p044a.AbstractC2111d;
import com.p042a.p043a.p044a.AbstractC2138m;
import com.p042a.p043a.p044a.AbstractC2143o;
import com.p042a.p043a.p044a.AbstractC2146p;
import com.p042a.p043a.p044a.AbstractC2150q;
import com.p042a.p043a.p044a.AbstractC2153r;
import com.p042a.p043a.p044a.AbstractC2161u;
import com.p042a.p043a.p045b.C2222b;
import com.p042a.p043a.p046c.C2241a;
import com.p042a.p043a.p046c.C2242b;
import com.p042a.p043a.p047d.C2296bk;
import com.p042a.p043a.p047d.C2297bl;
import com.p042a.p043a.p047d.C2298bm;
import com.p042a.p043a.p047d.C2299bn;
import com.p042a.p043a.p047d.C2300bo;
import com.p042a.p043a.p047d.C2301bp;
import com.p042a.p043a.p047d.C2302bq;
import com.p042a.p043a.p047d.C2303br;
import com.p042a.p043a.p047d.C2304bs;
import com.p042a.p043a.p047d.C2305bt;
import com.p042a.p043a.p047d.C2306bu;
import com.p042a.p043a.p047d.C2307bv;
import com.p042a.p043a.p047d.C2308bw;
import com.p042a.p043a.p047d.C2309bx;
import com.p042a.p043a.p047d.C2310by;
import com.p042a.p043a.p047d.C2311bz;
import com.p042a.p043a.p047d.C2313ca;
import com.p042a.p043a.p047d.C2314cb;
import com.p042a.p043a.p047d.C2315cc;
import com.p042a.p043a.p047d.C2316cd;
import com.p042a.p043a.p047d.C2317ce;
import com.p042a.p043a.p047d.C2318cf;
import com.p042a.p043a.p047d.C2319cg;
import com.p042a.p043a.p047d.C2320ch;
import com.p042a.p043a.p047d.C2321ci;
import com.p042a.p043a.p047d.C2322cj;
import com.p042a.p043a.p047d.C2323ck;
import com.p042a.p043a.p047d.C2324cl;
import com.p042a.p043a.p047d.C2325cm;
import com.p042a.p043a.p047d.C2326cn;
import com.p042a.p043a.p047d.C2327co;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.o */
/* loaded from: classes2.dex */
public class C2375o<T> {

    /* renamed from: b */
    private static final int f4470b = 0;

    /* renamed from: c */
    private static final int f4471c = 1;

    /* renamed from: d */
    private static final int f4472d = 2;

    /* renamed from: a */
    private final Iterator<? extends T> f4473a;

    /* renamed from: a */
    public static <T> C2375o<T> m67901a() {
        return m67874a((Iterable) Collections.emptyList());
    }

    /* renamed from: a */
    public static <K, V> C2375o<Map.Entry<K, V>> m67865a(Map<K, V> map) {
        C2363i.m67994b(map);
        return new C2375o<>(map.entrySet());
    }

    /* renamed from: a */
    public static <T> C2375o<T> m67867a(Iterator<? extends T> it2) {
        C2363i.m67994b(it2);
        return new C2375o<>(it2);
    }

    /* renamed from: a */
    public static <T> C2375o<T> m67874a(Iterable<? extends T> iterable) {
        C2363i.m67994b(iterable);
        return new C2375o<>(iterable);
    }

    /* renamed from: a */
    public static <T> C2375o<T> m67864a(T... tArr) {
        C2363i.m67994b(tArr);
        if (tArr.length == 0) {
            return m67901a();
        }
        return new C2375o<>(new C2296bk(tArr));
    }

    /* renamed from: a */
    public static <T> C2375o<T> m67873a(T t) {
        return t == null ? m67901a() : m67864a(t);
    }

    /* renamed from: b */
    public static <T> C2375o<T> m67852b(Iterable<? extends T> iterable) {
        return iterable == null ? m67901a() : m67874a((Iterable) iterable);
    }

    /* renamed from: a */
    public static C2375o<Integer> m67899a(int i, int i2) {
        return C2353g.m68101a(i, i2).m68073c();
    }

    /* renamed from: a */
    public static C2375o<Long> m67893a(long j, long j2) {
        return C2358h.m68049a(j, j2).m68023c();
    }

    /* renamed from: b */
    public static C2375o<Integer> m67861b(int i, int i2) {
        return C2353g.m68080b(i, i2).m68073c();
    }

    /* renamed from: b */
    public static C2375o<Long> m67858b(long j, long j2) {
        return C2358h.m68029b(j, j2).m68023c();
    }

    /* renamed from: a */
    public static <T> C2375o<T> m67890a(AbstractC2078am<T> amVar) {
        C2363i.m67994b(amVar);
        return new C2375o<>(new C2308bw(amVar));
    }

    /* renamed from: a */
    public static <T> C2375o<T> m67870a(T t, AbstractC2104bg<T> bgVar) {
        C2363i.m67994b(bgVar);
        return new C2375o<>(new C2309bx(t, bgVar));
    }

    /* renamed from: a */
    public static <T> C2375o<T> m67872a(T t, AbstractC2070al<? super T> alVar, AbstractC2104bg<T> bgVar) {
        C2363i.m67994b(alVar);
        return m67870a(t, bgVar).m67846c(alVar);
    }

    /* renamed from: a */
    public static <T> C2375o<T> m67877a(C2375o<? extends T> oVar, C2375o<? extends T> oVar2) {
        C2363i.m67994b(oVar);
        C2363i.m67994b(oVar2);
        return new C2375o<>(new C2298bm(((C2375o) oVar).f4473a, ((C2375o) oVar2).f4473a));
    }

    /* renamed from: a */
    public static <F, S, R> C2375o<R> m67876a(C2375o<? extends F> oVar, C2375o<? extends S> oVar2, AbstractC2094b<? super F, ? super S, ? extends R> bVar) {
        C2363i.m67994b(oVar);
        C2363i.m67994b(oVar2);
        return m67866a(((C2375o) oVar).f4473a, ((C2375o) oVar2).f4473a, bVar);
    }

    /* renamed from: a */
    public static <F, S, R> C2375o<R> m67866a(Iterator<? extends F> it2, Iterator<? extends S> it3, AbstractC2094b<? super F, ? super S, ? extends R> bVar) {
        C2363i.m67994b(it2);
        C2363i.m67994b(it3);
        return new C2375o<>(new C2327co(it2, it3, bVar));
    }

    private C2375o(Iterator<? extends T> it2) {
        this.f4473a = it2;
    }

    private C2375o(Iterable<? extends T> iterable) {
        this(new C2242b(iterable));
    }

    @Deprecated
    /* renamed from: b */
    public Iterator<? extends T> m67863b() {
        return this.f4473a;
    }

    /* renamed from: c */
    public Iterator<? extends T> m67849c() {
        return this.f4473a;
    }

    /* renamed from: a */
    public <R> R m67883a(AbstractC2138m<C2375o<T>, R> mVar) {
        C2363i.m67994b(mVar);
        return mVar.mo61126a(this);
    }

    /* renamed from: a */
    public C2375o<T> m67892a(AbstractC2070al<? super T> alVar) {
        return new C2375o<>(new C2302bq(this.f4473a, alVar));
    }

    /* renamed from: a */
    public C2375o<T> m67880a(AbstractC2153r<? super T> rVar) {
        return m67896a(0, 1, rVar);
    }

    /* renamed from: a */
    public C2375o<T> m67896a(int i, int i2, AbstractC2153r<? super T> rVar) {
        return new C2375o<>(new C2303br(new C2241a(i, i2, this.f4473a), rVar));
    }

    /* renamed from: b */
    public C2375o<T> m67857b(AbstractC2070al<? super T> alVar) {
        return m67892a((AbstractC2070al) AbstractC2070al.C2071a.m68406a(alVar));
    }

    /* renamed from: a */
    public <TT> C2375o<TT> m67875a(final Class<TT> cls) {
        return m67892a((AbstractC2070al) new AbstractC2070al<T>() { // from class: com.a.a.o.1
            @Override // com.p042a.p043a.p044a.AbstractC2070al
            /* renamed from: a */
            public boolean mo61213a(T t) {
                return cls.isInstance(t);
            }
        });
    }

    /* renamed from: d */
    public C2375o<T> m67842d() {
        return m67892a((AbstractC2070al) AbstractC2070al.C2071a.m68407a());
    }

    /* renamed from: e */
    public C2375o<T> m67836e() {
        return m67857b(AbstractC2070al.C2071a.m68407a());
    }

    /* renamed from: b */
    public <R> C2375o<R> m67854b(AbstractC2138m<? super T, ? extends R> mVar) {
        return new C2375o<>(new C2311bz(this.f4473a, mVar));
    }

    /* renamed from: a */
    public <R> C2375o<R> m67881a(AbstractC2150q<? super T, ? extends R> qVar) {
        return m67897a(0, 1, qVar);
    }

    /* renamed from: a */
    public <R> C2375o<R> m67897a(int i, int i2, AbstractC2150q<? super T, ? extends R> qVar) {
        return new C2375o<>(new C2313ca(new C2241a(i, i2, this.f4473a), qVar));
    }

    /* renamed from: a */
    public C2353g m67886a(AbstractC2102be<? super T> beVar) {
        return C2353g.m68086a(new C2315cc(this.f4473a, beVar));
    }

    /* renamed from: a */
    public C2358h m67885a(AbstractC2103bf<? super T> bfVar) {
        return C2358h.m68035a(new C2316cd(this.f4473a, bfVar));
    }

    /* renamed from: a */
    public C2253d m67887a(AbstractC2101bd<? super T> bdVar) {
        return C2253d.m68168a(new C2314cb(this.f4473a, bdVar));
    }

    /* renamed from: c */
    public <R> C2375o<R> m67845c(AbstractC2138m<? super T, ? extends C2375o<? extends R>> mVar) {
        return new C2375o<>(new C2304bs(this.f4473a, mVar));
    }

    /* renamed from: d */
    public C2353g m67838d(AbstractC2138m<? super T, ? extends C2353g> mVar) {
        return C2353g.m68086a(new C2306bu(this.f4473a, mVar));
    }

    /* renamed from: e */
    public C2358h m67834e(AbstractC2138m<? super T, ? extends C2358h> mVar) {
        return C2358h.m68035a(new C2307bv(this.f4473a, mVar));
    }

    /* renamed from: f */
    public C2253d m67831f(AbstractC2138m<? super T, ? extends C2253d> mVar) {
        return C2253d.m68168a(new C2305bt(this.f4473a, mVar));
    }

    /* renamed from: f */
    public C2375o<C2352f<T>> m67833f() {
        return m67848c(0, 1);
    }

    /* renamed from: c */
    public C2375o<C2352f<T>> m67848c(int i, int i2) {
        return (C2375o<C2352f<T>>) m67897a(i, i2, (AbstractC2150q<T, C2352f<T>>) new AbstractC2150q<T, C2352f<T>>() { // from class: com.a.a.o.2
            /* renamed from: a */
            public C2352f<T> mo67816b(int i3, T t) {
                return new C2352f<>(i3, t);
            }
        });
    }

    /* renamed from: g */
    public C2375o<T> m67830g() {
        return new C2375o<>(new C2299bn(this.f4473a));
    }

    /* renamed from: h */
    public C2375o<T> m67827h() {
        return m67868a((Comparator) new Comparator<T>() { // from class: com.a.a.o.3
            @Override // java.util.Comparator
            public int compare(T t, T t2) {
                return ((Comparable) t).compareTo((Comparable) t2);
            }
        });
    }

    /* renamed from: a */
    public C2375o<T> m67868a(Comparator<? super T> comparator) {
        return new C2375o<>(new C2322cj(this.f4473a, comparator));
    }

    /* renamed from: g */
    public <R extends Comparable<? super R>> C2375o<T> m67828g(AbstractC2138m<? super T, ? extends R> mVar) {
        return m67868a((Comparator) C2231c.m68211a(mVar));
    }

    /* renamed from: h */
    public <K> C2375o<Map.Entry<K, List<T>>> m67825h(AbstractC2138m<? super T, ? extends K> mVar) {
        return m67865a((Map) m67878a((AbstractC2040a<? super T, A, Object>) C2179b.m68299c(mVar)));
    }

    /* renamed from: i */
    public <K> C2375o<List<T>> m67823i(AbstractC2138m<? super T, ? extends K> mVar) {
        return new C2375o<>(new C2297bl(this.f4473a, mVar));
    }

    /* renamed from: a */
    public C2375o<T> m67900a(int i) {
        if (i > 0) {
            return i == 1 ? this : (C2375o<T>) m67841d(1, i).m67854b(new AbstractC2138m<List<T>, T>() { // from class: com.a.a.o.4
                @Override // com.p042a.p043a.p044a.AbstractC2138m
                /* renamed from: a */
                public /* bridge */ /* synthetic */ Object mo61126a(Object obj) {
                    return m67815a((List<Object>) obj);
                }

                /* renamed from: a */
                public T m67815a(List<T> list) {
                    return list.get(0);
                }
            });
        }
        throw new IllegalArgumentException("stepWidth cannot be zero or negative");
    }

    /* renamed from: b */
    public C2375o<List<T>> m67862b(int i) {
        return m67841d(i, 1);
    }

    /* renamed from: d */
    public C2375o<List<T>> m67841d(int i, int i2) {
        if (i <= 0) {
            throw new IllegalArgumentException("windowSize cannot be zero or negative");
        } else if (i2 > 0) {
            return new C2375o<>(new C2321ci(this.f4473a, i, i2));
        } else {
            throw new IllegalArgumentException("stepWidth cannot be zero or negative");
        }
    }

    /* renamed from: a */
    public C2375o<T> m67884a(AbstractC2111d<? super T> dVar) {
        return new C2375o<>(new C2317ce(this.f4473a, dVar));
    }

    /* renamed from: a */
    public C2375o<T> m67888a(AbstractC2094b<T, T, T> bVar) {
        C2363i.m67994b(bVar);
        return new C2375o<>(new C2318cf(this.f4473a, bVar));
    }

    /* renamed from: a */
    public <R> C2375o<R> m67871a(R r, AbstractC2094b<? super R, ? super T, ? extends R> bVar) {
        C2363i.m67994b(bVar);
        return new C2375o<>(new C2319cg(this.f4473a, r, bVar));
    }

    /* renamed from: c */
    public C2375o<T> m67846c(AbstractC2070al<? super T> alVar) {
        return new C2375o<>(new C2325cm(this.f4473a, alVar));
    }

    /* renamed from: b */
    public C2375o<T> m67853b(AbstractC2153r<? super T> rVar) {
        return m67860b(0, 1, rVar);
    }

    /* renamed from: b */
    public C2375o<T> m67860b(int i, int i2, AbstractC2153r<? super T> rVar) {
        return new C2375o<>(new C2326cn(new C2241a(i, i2, this.f4473a), rVar));
    }

    /* renamed from: d */
    public C2375o<T> m67839d(AbstractC2070al<? super T> alVar) {
        return new C2375o<>(new C2323ck(this.f4473a, alVar));
    }

    /* renamed from: c */
    public C2375o<T> m67844c(AbstractC2153r<? super T> rVar) {
        return m67847c(0, 1, rVar);
    }

    /* renamed from: c */
    public C2375o<T> m67847c(int i, int i2, AbstractC2153r<? super T> rVar) {
        return new C2375o<>(new C2324cl(new C2241a(i, i2, this.f4473a), rVar));
    }

    /* renamed from: e */
    public C2375o<T> m67835e(AbstractC2070al<? super T> alVar) {
        return new C2375o<>(new C2300bo(this.f4473a, alVar));
    }

    /* renamed from: d */
    public C2375o<T> m67837d(AbstractC2153r<? super T> rVar) {
        return m67840d(0, 1, rVar);
    }

    /* renamed from: d */
    public C2375o<T> m67840d(int i, int i2, AbstractC2153r<? super T> rVar) {
        return new C2375o<>(new C2301bp(new C2241a(i, i2, this.f4473a), rVar));
    }

    /* renamed from: a */
    public C2375o<T> m67894a(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("maxSize cannot be negative");
        } else if (j == 0) {
            return m67901a();
        } else {
            return new C2375o<>(new C2310by(this.f4473a, j));
        }
    }

    /* renamed from: b */
    public C2375o<T> m67859b(long j) {
        if (j >= 0) {
            return j == 0 ? this : new C2375o<>(new C2320ch(this.f4473a, j));
        }
        throw new IllegalArgumentException("n cannot be negative");
    }

    /* renamed from: b */
    public void m67855b(AbstractC2111d<? super T> dVar) {
        while (this.f4473a.hasNext()) {
            dVar.mo61113a((T) this.f4473a.next());
        }
    }

    /* renamed from: a */
    public void m67882a(AbstractC2146p<? super T> pVar) {
        m67898a(0, 1, pVar);
    }

    /* renamed from: a */
    public void m67898a(int i, int i2, AbstractC2146p<? super T> pVar) {
        while (this.f4473a.hasNext()) {
            pVar.mo68346a(i, (T) this.f4473a.next());
            i += i2;
        }
    }

    /* renamed from: b */
    public <R> R m67851b(R r, AbstractC2094b<? super R, ? super T, ? extends R> bVar) {
        while (this.f4473a.hasNext()) {
            r = bVar.mo68377a(r, (T) this.f4473a.next());
        }
        return r;
    }

    /* renamed from: a */
    public <R> R m67869a(R r, AbstractC2143o<? super R, ? super T, ? extends R> oVar) {
        return (R) m67895a(0, 1, r, oVar);
    }

    /* renamed from: a */
    public <R> R m67895a(int i, int i2, R r, AbstractC2143o<? super R, ? super T, ? extends R> oVar) {
        while (this.f4473a.hasNext()) {
            r = oVar.mo68349a(i, r, (T) this.f4473a.next());
            i += i2;
        }
        return r;
    }

    /* renamed from: b */
    public C2364j<T> m67856b(AbstractC2094b<T, T, T> bVar) {
        boolean z = false;
        T t = null;
        while (this.f4473a.hasNext()) {
            T next = this.f4473a.next();
            if (!z) {
                z = true;
                t = next;
            } else {
                t = bVar.mo68377a(t, next);
            }
        }
        return z ? C2364j.m67982a(t) : C2364j.m67992a();
    }

    /* renamed from: i */
    public Object[] m67824i() {
        return m67879a(new AbstractC2161u<Object[]>() { // from class: com.a.a.o.5
            /* renamed from: a */
            public Object[] mo67813b(int i) {
                return new Object[i];
            }
        });
    }

    /* renamed from: a */
    public <R> R[] m67879a(AbstractC2161u<R[]> uVar) {
        return (R[]) C2222b.m68249a(this.f4473a, uVar);
    }

    /* renamed from: j */
    public List<T> m67822j() {
        ArrayList arrayList = new ArrayList();
        while (this.f4473a.hasNext()) {
            arrayList.add(this.f4473a.next());
        }
        return arrayList;
    }

    /* renamed from: a */
    public <R> R m67889a(AbstractC2078am<R> amVar, AbstractC2041a<R, ? super T> aVar) {
        R b = amVar.mo68267b();
        while (this.f4473a.hasNext()) {
            aVar.mo68263a(b, (T) this.f4473a.next());
        }
        return b;
    }

    /* renamed from: a */
    public <R, A> R m67878a(AbstractC2040a<? super T, A, R> aVar) {
        A b = aVar.mo68260a().mo68267b();
        while (this.f4473a.hasNext()) {
            aVar.mo68255b().mo68263a(b, (T) this.f4473a.next());
        }
        if (aVar.mo68254c() != null) {
            return aVar.mo68254c().mo61126a(b);
        }
        return (R) C2179b.m68296e().mo61126a(b);
    }

    /* renamed from: b */
    public C2364j<T> m67850b(Comparator<? super T> comparator) {
        return m67856b(AbstractC2107c.C2108a.m68379a(comparator));
    }

    /* renamed from: c */
    public C2364j<T> m67843c(Comparator<? super T> comparator) {
        return m67856b(AbstractC2107c.C2108a.m68378b(comparator));
    }

    /* renamed from: k */
    public long m67821k() {
        long j = 0;
        while (this.f4473a.hasNext()) {
            this.f4473a.next();
            j++;
        }
        return j;
    }

    /* renamed from: f */
    public boolean m67832f(AbstractC2070al<? super T> alVar) {
        return m67891a(alVar, 0);
    }

    /* renamed from: g */
    public boolean m67829g(AbstractC2070al<? super T> alVar) {
        return m67891a(alVar, 1);
    }

    /* renamed from: h */
    public boolean m67826h(AbstractC2070al<? super T> alVar) {
        return m67891a(alVar, 2);
    }

    /* renamed from: l */
    public C2364j<T> m67820l() {
        if (this.f4473a.hasNext()) {
            return C2364j.m67982a(this.f4473a.next());
        }
        return C2364j.m67992a();
    }

    /* renamed from: m */
    public T m67819m() {
        if (this.f4473a.hasNext()) {
            T next = this.f4473a.next();
            if (!this.f4473a.hasNext()) {
                return next;
            }
            throw new IllegalStateException("Stream contains more than one element");
        }
        throw new NoSuchElementException("Stream contains no element");
    }

    /* renamed from: n */
    public C2364j<T> m67818n() {
        if (!this.f4473a.hasNext()) {
            return C2364j.m67992a();
        }
        T next = this.f4473a.next();
        if (!this.f4473a.hasNext()) {
            return C2364j.m67982a(next);
        }
        throw new IllegalStateException("Stream contains more than one element");
    }

    /* renamed from: a */
    private boolean m67891a(AbstractC2070al<? super T> alVar, int i) {
        boolean z = i == 0;
        boolean z2 = i == 1;
        while (this.f4473a.hasNext()) {
            boolean a = alVar.mo61213a((T) this.f4473a.next());
            if (a ^ z2) {
                return z && a;
            }
        }
        return !z;
    }
}
