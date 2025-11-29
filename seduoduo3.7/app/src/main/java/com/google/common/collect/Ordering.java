package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Function;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class Ordering<T> implements Comparator<T> {

    @VisibleForTesting
    /* loaded from: classes2.dex */
    static class ArbitraryOrdering extends Ordering<Object> {

        /* renamed from: a */
        public final AtomicInteger f25439a = new AtomicInteger(0);

        /* renamed from: b */
        public final ConcurrentMap<Object, Integer> f25440b = Platform.m17837a(new MapMaker()).m18176f();

        /* renamed from: a */
        public final Integer m17841a(Object obj) {
            Integer num = this.f25440b.get(obj);
            if (num != null) {
                return num;
            }
            Integer valueOf = Integer.valueOf(this.f25439a.getAndIncrement());
            Integer putIfAbsent = this.f25440b.putIfAbsent(obj, valueOf);
            return putIfAbsent != null ? putIfAbsent : valueOf;
        }

        /* renamed from: b */
        public int m17840b(Object obj) {
            return System.identityHashCode(obj);
        }

        @Override // com.google.common.collect.Ordering, java.util.Comparator
        public int compare(Object obj, Object obj2) {
            if (obj == obj2) {
                return 0;
            }
            if (obj == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            int b = m17840b(obj);
            int b2 = m17840b(obj2);
            if (b != b2) {
                return b < b2 ? -1 : 1;
            }
            int compareTo = m17841a(obj).compareTo(m17841a(obj2));
            if (compareTo != 0) {
                return compareTo;
            }
            throw new AssertionError();
        }

        public String toString() {
            return "Ordering.arbitrary()";
        }
    }

    /* loaded from: classes2.dex */
    private static class ArbitraryOrderingHolder {

        /* renamed from: a */
        public static final Ordering<Object> f25441a = new ArbitraryOrdering();
    }

    @VisibleForTesting
    /* loaded from: classes2.dex */
    static class IncomparableValueException extends ClassCastException {

        /* renamed from: a */
        public final Object f25442a;

        public IncomparableValueException(Object obj) {
            super("Cannot compare value: " + obj);
            this.f25442a = obj;
        }
    }

    /* renamed from: a */
    public static <T> Ordering<T> m17846a(Comparator<T> comparator) {
        return comparator instanceof Ordering ? (Ordering) comparator : new ComparatorOrdering(comparator);
    }

    /* renamed from: b */
    public static <C extends Comparable> Ordering<C> m17845b() {
        return NaturalOrdering.f25421a;
    }

    /* renamed from: c */
    public <S extends T> Ordering<S> mo17844c() {
        return new NullsFirstOrdering(this);
    }

    @Override // java.util.Comparator
    public abstract int compare(T t, T t2);

    /* renamed from: d */
    public <S extends T> Ordering<S> mo17843d() {
        return new NullsLastOrdering(this);
    }

    /* renamed from: e */
    public <T2 extends T> Ordering<Map.Entry<T2, ?>> m17842e() {
        return (Ordering<Map.Entry<T2, ?>>) m17848a(Maps.m18074a());
    }

    /* renamed from: f */
    public <S extends T> Ordering<S> mo17753f() {
        return new ReverseOrdering(this);
    }

    /* renamed from: a */
    public <F> Ordering<F> m17848a(Function<F, ? extends T> function) {
        return new ByFunctionOrdering(function, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public <E extends T> E mo17754b(E e, E e2) {
        return compare(e, e2) <= 0 ? e : e2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <E extends T> E mo17755a(E e, E e2) {
        return compare(e, e2) >= 0 ? e : e2;
    }

    /* renamed from: a */
    public <E extends T> ImmutableList<E> mo17847a(Iterable<E> iterable) {
        return ImmutableList.m18420a((Comparator) this, (Iterable) iterable);
    }
}
