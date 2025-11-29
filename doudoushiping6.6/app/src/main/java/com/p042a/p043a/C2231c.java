package com.p042a.p043a;

import com.p042a.p043a.p044a.AbstractC2101bd;
import com.p042a.p043a.p044a.AbstractC2102be;
import com.p042a.p043a.p044a.AbstractC2103bf;
import com.p042a.p043a.p044a.AbstractC2138m;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: com.a.a.c */
/* loaded from: classes2.dex */
public final class C2231c<T> implements Comparator<T> {

    /* renamed from: a */
    private static final C2231c<Comparable<Object>> f4160a = new C2231c<>(new Comparator<Comparable<Object>>() { // from class: com.a.a.c.1
        /* renamed from: a */
        public int compare(Comparable<Object> comparable, Comparable<Object> comparable2) {
            return comparable.compareTo(comparable2);
        }
    });

    /* renamed from: b */
    private static final C2231c<Comparable<Object>> f4161b = new C2231c<>(Collections.reverseOrder());

    /* renamed from: c */
    private final Comparator<? super T> f4162c;

    /* renamed from: a */
    public static <T extends Comparable<? super T>> C2231c<T> m68215a() {
        return (C2231c<T>) f4160a;
    }

    /* renamed from: b */
    public static <T extends Comparable<? super T>> C2231c<T> m68205b() {
        return (C2231c<T>) f4161b;
    }

    /* renamed from: a */
    public static <T> Comparator<T> m68208a(Comparator<T> comparator) {
        return Collections.reverseOrder(comparator);
    }

    /* renamed from: a */
    public static <T> Comparator<T> m68207a(final Comparator<? super T> comparator, final Comparator<? super T> comparator2) {
        C2363i.m67994b(comparator);
        C2363i.m67994b(comparator2);
        return new Comparator<T>() { // from class: com.a.a.c.2
            @Override // java.util.Comparator
            public int compare(T t, T t2) {
                int compare = comparator.compare(t, t2);
                return compare != 0 ? compare : comparator2.compare(t, t2);
            }
        };
    }

    /* renamed from: a */
    public static <T, U> C2231c<T> m68210a(final AbstractC2138m<? super T, ? extends U> mVar, final Comparator<? super U> comparator) {
        C2363i.m67994b(mVar);
        C2363i.m67994b(comparator);
        return new C2231c<>(new Comparator<T>() { // from class: com.a.a.c.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public int compare(T t, T t2) {
                return comparator.compare(AbstractC2138m.this.mo61126a(t), AbstractC2138m.this.mo61126a(t2));
            }
        });
    }

    /* renamed from: a */
    public static <T, U extends Comparable<? super U>> C2231c<T> m68211a(final AbstractC2138m<? super T, ? extends U> mVar) {
        C2363i.m67994b(mVar);
        return new C2231c<>(new Comparator<T>() { // from class: com.a.a.c.4
            @Override // java.util.Comparator
            public int compare(T t, T t2) {
                return ((Comparable) AbstractC2138m.this.mo61126a(t)).compareTo((Comparable) AbstractC2138m.this.mo61126a(t2));
            }
        });
    }

    /* renamed from: a */
    public static <T> C2231c<T> m68213a(final AbstractC2102be<? super T> beVar) {
        C2363i.m67994b(beVar);
        return new C2231c<>(new Comparator<T>() { // from class: com.a.a.c.5
            @Override // java.util.Comparator
            public int compare(T t, T t2) {
                return C2363i.m68001a(AbstractC2102be.this.mo68053a(t), AbstractC2102be.this.mo68053a(t2));
            }
        });
    }

    /* renamed from: a */
    public static <T> C2231c<T> m68212a(final AbstractC2103bf<? super T> bfVar) {
        C2363i.m67994b(bfVar);
        return new C2231c<>(new Comparator<T>() { // from class: com.a.a.c.6
            @Override // java.util.Comparator
            public int compare(T t, T t2) {
                return C2363i.m68000a(AbstractC2103bf.this.mo68002a(t), AbstractC2103bf.this.mo68002a(t2));
            }
        });
    }

    /* renamed from: a */
    public static <T> C2231c<T> m68214a(final AbstractC2101bd<? super T> bdVar) {
        C2363i.m67994b(bdVar);
        return new C2231c<>(new Comparator<T>() { // from class: com.a.a.c.7
            @Override // java.util.Comparator
            public int compare(T t, T t2) {
                return Double.compare(AbstractC2101bd.this.mo68137a(t), AbstractC2101bd.this.mo68137a(t2));
            }
        });
    }

    /* renamed from: c */
    public static <T> C2231c<T> m68198c() {
        return m68206a(true, (Comparator) null);
    }

    /* renamed from: b */
    public static <T> C2231c<T> m68199b(Comparator<? super T> comparator) {
        return m68206a(true, (Comparator) comparator);
    }

    /* renamed from: d */
    public static <T> C2231c<T> m68196d() {
        return m68206a(false, (Comparator) null);
    }

    /* renamed from: c */
    public static <T> C2231c<T> m68197c(Comparator<? super T> comparator) {
        return m68206a(false, (Comparator) comparator);
    }

    /* renamed from: a */
    private static <T> C2231c<T> m68206a(final boolean z, final Comparator<? super T> comparator) {
        return new C2231c<>(new Comparator<T>() { // from class: com.a.a.c.8
            @Override // java.util.Comparator
            public int compare(T t, T t2) {
                if (t == null) {
                    if (t2 == null) {
                        return 0;
                    }
                    return z ? -1 : 1;
                } else if (t2 == null) {
                    return z ? 1 : -1;
                } else {
                    Comparator comparator2 = comparator;
                    if (comparator2 == null) {
                        return 0;
                    }
                    return comparator2.compare(t, t2);
                }
            }
        });
    }

    /* renamed from: d */
    public static <T> C2231c<T> m68195d(Comparator<T> comparator) {
        return new C2231c<>(comparator);
    }

    public C2231c(Comparator<? super T> comparator) {
        this.f4162c = comparator;
    }

    /* renamed from: e */
    public C2231c<T> reversed() {
        return new C2231c<>(Collections.reverseOrder(this.f4162c));
    }

    /* renamed from: e */
    public C2231c<T> thenComparing(final Comparator<? super T> comparator) {
        C2363i.m67994b(comparator);
        return new C2231c<>(new Comparator<T>() { // from class: com.a.a.c.9
            @Override // java.util.Comparator
            public int compare(T t, T t2) {
                int compare = C2231c.this.f4162c.compare(t, t2);
                return compare != 0 ? compare : comparator.compare(t, t2);
            }
        });
    }

    /* renamed from: b */
    public <U> C2231c<T> m68200b(AbstractC2138m<? super T, ? extends U> mVar, Comparator<? super U> comparator) {
        return thenComparing(m68210a(mVar, comparator));
    }

    /* renamed from: b */
    public <U extends Comparable<? super U>> C2231c<T> m68201b(AbstractC2138m<? super T, ? extends U> mVar) {
        return thenComparing(m68211a(mVar));
    }

    /* renamed from: b */
    public C2231c<T> m68203b(AbstractC2102be<? super T> beVar) {
        return thenComparing(m68213a(beVar));
    }

    /* renamed from: b */
    public C2231c<T> m68202b(AbstractC2103bf<? super T> bfVar) {
        return thenComparing(m68212a(bfVar));
    }

    /* renamed from: b */
    public C2231c<T> m68204b(AbstractC2101bd<? super T> bdVar) {
        return thenComparing(m68214a(bdVar));
    }

    /* renamed from: f */
    public Comparator<T> m68192f() {
        return (Comparator<? super T>) this.f4162c;
    }

    @Override // java.util.Comparator
    public int compare(T t, T t2) {
        return this.f4162c.compare(t, t2);
    }
}
