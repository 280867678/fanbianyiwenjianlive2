package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public final class Iterables {

    /* renamed from: com.google.common.collect.Iterables$1 */
    /* loaded from: classes2.dex */
    public final class C35851 extends FluentIterable<T> {

        /* renamed from: b */
        public final /* synthetic */ Iterable f25104b;

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.m18288a(this.f25104b);
        }

        @Override // com.google.common.collect.FluentIterable
        public String toString() {
            return this.f25104b.toString() + " (cycled)";
        }
    }

    /* renamed from: com.google.common.collect.Iterables$2 */
    /* loaded from: classes2.dex */
    public final class C35872 extends FluentIterable<List<T>> {

        /* renamed from: b */
        public final /* synthetic */ Iterable f25105b;

        /* renamed from: c */
        public final /* synthetic */ int f25106c;

        @Override // java.lang.Iterable
        public Iterator<List<T>> iterator() {
            return Iterators.m18259d(this.f25105b.iterator(), this.f25106c);
        }
    }

    /* renamed from: com.google.common.collect.Iterables$3 */
    /* loaded from: classes2.dex */
    public final class C35883 extends FluentIterable<List<T>> {

        /* renamed from: b */
        public final /* synthetic */ Iterable f25107b;

        /* renamed from: c */
        public final /* synthetic */ int f25108c;

        @Override // java.lang.Iterable
        public Iterator<List<T>> iterator() {
            return Iterators.m18263c(this.f25107b.iterator(), this.f25108c);
        }
    }

    /* renamed from: com.google.common.collect.Iterables$7 */
    /* loaded from: classes2.dex */
    public final class C35937 extends FluentIterable<T> {

        /* renamed from: b */
        public final /* synthetic */ Iterable f25117b;

        /* renamed from: c */
        public final /* synthetic */ int f25118c;

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.m18271b(this.f25117b.iterator(), this.f25118c);
        }
    }

    /* renamed from: com.google.common.collect.Iterables$8 */
    /* loaded from: classes2.dex */
    public final class C35948 extends FluentIterable<T> {

        /* renamed from: b */
        public final /* synthetic */ Iterable f25119b;

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            Iterable iterable = this.f25119b;
            return iterable instanceof Queue ? new ConsumingQueueIterator((Queue) iterable) : Iterators.m18260d(iterable.iterator());
        }

        @Override // com.google.common.collect.FluentIterable
        public String toString() {
            return "Iterables.consumingIterable(...)";
        }
    }

    /* renamed from: com.google.common.collect.Iterables$9 */
    /* loaded from: classes2.dex */
    public final class C35959 extends FluentIterable<T> {

        /* renamed from: b */
        public final /* synthetic */ Iterable f25120b;

        /* renamed from: c */
        public final /* synthetic */ Comparator f25121c;

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.m18287a(Iterables.m18309a(this.f25120b, Iterables.m18312a()), this.f25121c);
        }
    }

    /* loaded from: classes2.dex */
    private static final class UnmodifiableIterable<T> extends FluentIterable<T> {

        /* renamed from: b */
        public final Iterable<? extends T> f25122b;

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.m18251j(this.f25122b.iterator());
        }

        @Override // com.google.common.collect.FluentIterable
        public String toString() {
            return this.f25122b.toString();
        }
    }

    /* renamed from: a */
    public static <T> boolean m18300a(List<T> list, Predicate<? super T> predicate) {
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            T t = list.get(i);
            if (!predicate.apply(t)) {
                if (i > i2) {
                    try {
                        list.set(i2, t);
                    } catch (IllegalArgumentException unused) {
                        m18299a(list, predicate, i2, i);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        m18299a(list, predicate, i2, i);
                        return true;
                    }
                }
                i2++;
            }
            i++;
        }
        list.subList(i2, list.size()).clear();
        return i != i2;
    }

    @GwtIncompatible
    /* renamed from: b */
    public static <T> T[] m18296b(Iterable<? extends T> iterable, Class<T> cls) {
        return (T[]) m18303a((Iterable) iterable, ObjectArrays.m17894a((Class) cls, 0));
    }

    /* renamed from: c */
    public static <T> T m18293c(Iterable<T> iterable, Predicate<? super T> predicate) {
        Preconditions.m19035a(predicate);
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            T next = it.next();
            if (predicate.apply(next)) {
                it.remove();
                return next;
            }
        }
        return null;
    }

    /* renamed from: d */
    public static <T> boolean m18291d(Iterable<T> iterable, Predicate<? super T> predicate) {
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            return Iterators.m18256e(iterable.iterator(), predicate);
        }
        Preconditions.m19035a(predicate);
        return m18300a((List) iterable, (Predicate) predicate);
    }

    /* renamed from: b */
    public static <T> Iterable<T> m18297b(final Iterable<T> iterable, final Predicate<? super T> predicate) {
        Preconditions.m19035a(iterable);
        Preconditions.m19035a(predicate);
        return new FluentIterable<T>() { // from class: com.google.common.collect.Iterables.4
            @Override // java.lang.Iterable
            public Iterator<T> iterator() {
                return Iterators.m18270b(iterable.iterator(), predicate);
            }
        };
    }

    /* renamed from: d */
    public static String m18292d(Iterable<?> iterable) {
        return Iterators.m18252i(iterable.iterator());
    }

    /* renamed from: b */
    public static <T> T m18298b(Iterable<T> iterable) {
        if (!(iterable instanceof List)) {
            return (T) Iterators.m18257e(iterable.iterator());
        }
        List list = (List) iterable;
        if (!list.isEmpty()) {
            return (T) m18301a((List<Object>) list);
        }
        throw new NoSuchElementException();
    }

    /* renamed from: c */
    public static Object[] m18294c(Iterable<?> iterable) {
        return m18311a(iterable).toArray();
    }

    /* renamed from: a */
    public static <T> void m18299a(List<T> list, Predicate<? super T> predicate, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (predicate.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    /* renamed from: b */
    public static <T> T m18295b(Iterable<? extends T> iterable, T t) {
        if (iterable instanceof Collection) {
            if (Collections2.m18678a(iterable).isEmpty()) {
                return t;
            }
            if (iterable instanceof List) {
                return (T) m18301a((List<Object>) Lists.m18200a(iterable));
            }
        }
        return (T) Iterators.m18269b(iterable.iterator(), t);
    }

    /* renamed from: a */
    public static <T> T[] m18303a(Iterable<? extends T> iterable, T[] tArr) {
        return (T[]) m18311a(iterable).toArray(tArr);
    }

    /* renamed from: a */
    public static <E> Collection<E> m18311a(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : Lists.m18198a(iterable.iterator());
    }

    /* renamed from: a */
    public static <T> boolean m18302a(Collection<T> collection, Iterable<? extends T> iterable) {
        if (iterable instanceof Collection) {
            return collection.addAll(Collections2.m18678a(iterable));
        }
        Preconditions.m19035a(iterable);
        return Iterators.m18285a(collection, iterable.iterator());
    }

    /* renamed from: a */
    public static <T> Iterable<T> m18305a(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return FluentIterable.m18500a(iterable, iterable2);
    }

    @GwtIncompatible
    /* renamed from: a */
    public static <T> Iterable<T> m18306a(Iterable<?> iterable, Class<T> cls) {
        Preconditions.m19035a(iterable);
        Preconditions.m19035a(cls);
        return m18297b((Iterable) iterable, (Predicate) Predicates.m19008a((Class<?>) cls));
    }

    /* renamed from: a */
    public static <T> boolean m18308a(Iterable<T> iterable, Predicate<? super T> predicate) {
        return Iterators.m18280a(iterable.iterator(), predicate);
    }

    /* renamed from: a */
    public static <T> T m18307a(Iterable<? extends T> iterable, Predicate<? super T> predicate, T t) {
        return (T) Iterators.m18279a(iterable.iterator(), predicate, t);
    }

    /* renamed from: a */
    public static <F, T> Iterable<T> m18309a(final Iterable<F> iterable, final Function<? super F, ? extends T> function) {
        Preconditions.m19035a(iterable);
        Preconditions.m19035a(function);
        return new FluentIterable<T>() { // from class: com.google.common.collect.Iterables.5
            @Override // java.lang.Iterable
            public Iterator<T> iterator() {
                return Iterators.m18281a(iterable.iterator(), function);
            }
        };
    }

    /* renamed from: a */
    public static <T> T m18304a(Iterable<? extends T> iterable, T t) {
        return (T) Iterators.m18261c(iterable.iterator(), t);
    }

    /* renamed from: a */
    public static <T> T m18301a(List<T> list) {
        return list.get(list.size() - 1);
    }

    /* renamed from: a */
    public static <T> Iterable<T> m18310a(final Iterable<T> iterable, final int i) {
        Preconditions.m19035a(iterable);
        Preconditions.m19031a(i >= 0, "number to skip cannot be negative");
        return new FluentIterable<T>() { // from class: com.google.common.collect.Iterables.6
            @Override // java.lang.Iterable
            public Iterator<T> iterator() {
                Iterable iterable2 = iterable;
                if (iterable2 instanceof List) {
                    List list = (List) iterable2;
                    return list.subList(Math.min(list.size(), i), list.size()).iterator();
                }
                final Iterator it = iterable2.iterator();
                Iterators.m18283a(it, i);
                return new Iterator<T>() { // from class: com.google.common.collect.Iterables.6.1

                    /* renamed from: a */
                    public boolean f25115a = true;

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return it.hasNext();
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
                    @Override // java.util.Iterator
                    public T next() {
                        ?? next = it.next();
                        this.f25115a = false;
                        return next;
                    }

                    @Override // java.util.Iterator
                    public void remove() {
                        CollectPreconditions.m18681a(!this.f25115a);
                        it.remove();
                    }
                };
            }
        };
    }

    /* renamed from: a */
    public static <T> Function<Iterable<? extends T>, Iterator<? extends T>> m18312a() {
        return new Function<Iterable<? extends T>, Iterator<? extends T>>() { // from class: com.google.common.collect.Iterables.10
            /* renamed from: a */
            public Iterator<? extends T> apply(Iterable<? extends T> iterable) {
                return iterable.iterator();
            }
        };
    }
}
