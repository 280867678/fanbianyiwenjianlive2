package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.primitives.Ints;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;

/* loaded from: classes2.dex */
public final class Iterators {

    /* renamed from: com.google.common.collect.Iterators$10 */
    /* loaded from: classes2.dex */
    public final class C359710 extends UnmodifiableIterator<T> {

        /* renamed from: a */
        public final /* synthetic */ Enumeration f25124a;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f25124a.hasMoreElements();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // java.util.Iterator
        public T next() {
            return this.f25124a.nextElement();
        }
    }

    /* renamed from: com.google.common.collect.Iterators$11 */
    /* loaded from: classes2.dex */
    public final class C359811 implements Enumeration<T> {

        /* renamed from: a */
        public final /* synthetic */ Iterator f25125a;

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f25125a.hasNext();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // java.util.Enumeration
        public T nextElement() {
            return this.f25125a.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class ArrayItr<T> extends AbstractIndexedListIterator<T> {

        /* renamed from: c */
        public static final UnmodifiableListIterator<Object> f25142c = new ArrayItr(new Object[0], 0, 0, 0);

        /* renamed from: d */
        public final T[] f25143d;

        /* renamed from: e */
        public final int f25144e;

        public ArrayItr(T[] tArr, int i, int i2, int i3) {
            super(i2, i3);
            this.f25143d = tArr;
            this.f25144e = i;
        }

        @Override // com.google.common.collect.AbstractIndexedListIterator
        /* renamed from: a */
        public T mo17732a(int i) {
            return this.f25143d[this.f25144e + i];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class ConcatenatedIterator<T> implements Iterator<T> {

        /* renamed from: a */
        public Iterator<? extends T> f25145a;

        /* renamed from: b */
        public Iterator<? extends T> f25146b = Iterators.m18289a();

        /* renamed from: c */
        public Iterator<? extends Iterator<? extends T>> f25147c;

        /* renamed from: d */
        public Deque<Iterator<? extends Iterator<? extends T>>> f25148d;

        public ConcatenatedIterator(Iterator<? extends Iterator<? extends T>> it) {
            Preconditions.m19035a(it);
            this.f25147c = it;
        }

        /* renamed from: a */
        public final Iterator<? extends Iterator<? extends T>> m18250a() {
            while (true) {
                Iterator<? extends Iterator<? extends T>> it = this.f25147c;
                if (it != null && it.hasNext()) {
                    return this.f25147c;
                }
                Deque<Iterator<? extends Iterator<? extends T>>> deque = this.f25148d;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.f25147c = this.f25148d.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (true) {
                Iterator<? extends T> it = this.f25146b;
                Preconditions.m19035a(it);
                if (it.hasNext()) {
                    return true;
                }
                this.f25147c = m18250a();
                Iterator<? extends Iterator<? extends T>> it2 = this.f25147c;
                if (it2 == null) {
                    return false;
                }
                this.f25146b = it2.next();
                Iterator<? extends T> it3 = this.f25146b;
                if (it3 instanceof ConcatenatedIterator) {
                    ConcatenatedIterator concatenatedIterator = (ConcatenatedIterator) it3;
                    this.f25146b = concatenatedIterator.f25146b;
                    if (this.f25148d == null) {
                        this.f25148d = new ArrayDeque();
                    }
                    this.f25148d.addFirst(this.f25147c);
                    if (concatenatedIterator.f25148d != null) {
                        while (!concatenatedIterator.f25148d.isEmpty()) {
                            this.f25148d.addFirst(concatenatedIterator.f25148d.removeLast());
                        }
                    }
                    this.f25147c = concatenatedIterator.f25147c;
                }
            }
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                Iterator<? extends T> it = this.f25146b;
                this.f25145a = it;
                return it.next();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.m18681a(this.f25145a != null);
            this.f25145a.remove();
            this.f25145a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum EmptyModifiableIterator implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.m18681a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class MergingIterator<T> extends UnmodifiableIterator<T> {

        /* renamed from: a */
        public final Queue<PeekingIterator<T>> f25151a;

        public MergingIterator(Iterable<? extends Iterator<? extends T>> iterable, final Comparator<? super T> comparator) {
            this.f25151a = new PriorityQueue(2, new Comparator<PeekingIterator<T>>() { // from class: com.google.common.collect.Iterators.MergingIterator.1
                /* renamed from: a */
                public int compare(PeekingIterator<T> peekingIterator, PeekingIterator<T> peekingIterator2) {
                    return comparator.compare(peekingIterator.peek(), peekingIterator2.peek());
                }
            });
            for (Iterator<? extends T> it : iterable) {
                if (it.hasNext()) {
                    this.f25151a.add(Iterators.m18255f(it));
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f25151a.isEmpty();
        }

        @Override // java.util.Iterator
        public T next() {
            PeekingIterator<T> remove = this.f25151a.remove();
            T next = remove.next();
            if (remove.hasNext()) {
                this.f25151a.add(remove);
            }
            return next;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class PeekingImpl<E> implements PeekingIterator<E> {

        /* renamed from: a */
        public final Iterator<? extends E> f25153a;

        /* renamed from: b */
        public boolean f25154b;

        /* renamed from: c */
        public E f25155c;

        public PeekingImpl(Iterator<? extends E> it) {
            Preconditions.m19035a(it);
            this.f25153a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f25154b || this.f25153a.hasNext();
        }

        @Override // com.google.common.collect.PeekingIterator, java.util.Iterator
        public E next() {
            if (!this.f25154b) {
                return this.f25153a.next();
            }
            E e = this.f25155c;
            this.f25154b = false;
            this.f25155c = null;
            return e;
        }

        @Override // com.google.common.collect.PeekingIterator
        public E peek() {
            if (!this.f25154b) {
                this.f25155c = this.f25153a.next();
                this.f25154b = true;
            }
            return this.f25155c;
        }

        @Override // java.util.Iterator
        public void remove() {
            Preconditions.m19018b(!this.f25154b, "Can't remove after you've peeked at next");
            this.f25153a.remove();
        }
    }

    /* renamed from: a */
    public static <T> UnmodifiableIterator<T> m18289a() {
        return m18273b();
    }

    /* renamed from: b */
    public static <T> UnmodifiableListIterator<T> m18273b() {
        return (UnmodifiableListIterator<T>) ArrayItr.f25142c;
    }

    /* renamed from: c */
    public static <T> Iterator<T> m18265c() {
        return EmptyModifiableIterator.INSTANCE;
    }

    /* renamed from: d */
    public static <T> UnmodifiableIterator<List<T>> m18259d(Iterator<T> it, int i) {
        return m18282a((Iterator) it, i, false);
    }

    /* renamed from: e */
    public static <T> boolean m18256e(Iterator<T> it, Predicate<? super T> predicate) {
        Preconditions.m19035a(predicate);
        boolean z = false;
        while (it.hasNext()) {
            if (predicate.apply(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    /* renamed from: f */
    public static <T> PeekingIterator<T> m18255f(Iterator<? extends T> it) {
        if (it instanceof PeekingImpl) {
            return (PeekingImpl) it;
        }
        return new PeekingImpl(it);
    }

    /* renamed from: g */
    public static <T> T m18254g(Iterator<T> it) {
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        it.remove();
        return next;
    }

    /* renamed from: h */
    public static int m18253h(Iterator<?> it) {
        long j = 0;
        while (it.hasNext()) {
            it.next();
            j++;
        }
        return Ints.m17124b(j);
    }

    /* renamed from: i */
    public static String m18252i(Iterator<?> it) {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            z = false;
            sb.append(it.next());
        }
        sb.append(']');
        return sb.toString();
    }

    /* renamed from: j */
    public static <T> UnmodifiableIterator<T> m18251j(final Iterator<? extends T> it) {
        Preconditions.m19035a(it);
        if (it instanceof UnmodifiableIterator) {
            return (UnmodifiableIterator) it;
        }
        return new UnmodifiableIterator<T>() { // from class: com.google.common.collect.Iterators.1
            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
            @Override // java.util.Iterator
            public T next() {
                return it.next();
            }
        };
    }

    /* renamed from: a */
    public static boolean m18278a(Iterator<?> it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m18268b(Iterator<?> it, Collection<?> collection) {
        Preconditions.m19035a(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    /* renamed from: c */
    public static <T> Iterator<T> m18264c(Iterator<? extends Iterator<? extends T>> it) {
        return new ConcatenatedIterator(it);
    }

    /* renamed from: d */
    public static <T> int m18258d(Iterator<T> it, Predicate<? super T> predicate) {
        Preconditions.m19034a(predicate, "predicate");
        int i = 0;
        while (it.hasNext()) {
            if (predicate.apply(it.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: c */
    public static <T> UnmodifiableIterator<List<T>> m18263c(Iterator<T> it, int i) {
        return m18282a((Iterator) it, i, true);
    }

    /* renamed from: c */
    public static <T> T m18262c(Iterator<T> it, Predicate<? super T> predicate) {
        Preconditions.m19035a(it);
        Preconditions.m19035a(predicate);
        while (it.hasNext()) {
            T next = it.next();
            if (predicate.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    /* renamed from: e */
    public static <T> T m18257e(Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* renamed from: a */
    public static boolean m18277a(Iterator<?> it, Collection<?> collection) {
        Preconditions.m19035a(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0006  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m18267b(java.util.Iterator<?> r3, java.util.Iterator<?> r4) {
        /*
        L0:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1d
            boolean r0 = r4.hasNext()
            r1 = 0
            if (r0 != 0) goto Le
            return r1
        Le:
            java.lang.Object r0 = r3.next()
            java.lang.Object r2 = r4.next()
            boolean r0 = com.google.common.base.Objects.m19052a(r0, r2)
            if (r0 != 0) goto L0
            return r1
        L1d:
            boolean r3 = r4.hasNext()
            r3 = r3 ^ 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.Iterators.m18267b(java.util.Iterator, java.util.Iterator):boolean");
    }

    /* renamed from: d */
    public static <T> Iterator<T> m18260d(final Iterator<T> it) {
        Preconditions.m19035a(it);
        return new UnmodifiableIterator<T>() { // from class: com.google.common.collect.Iterators.8
            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
            @Override // java.util.Iterator
            public T next() {
                ?? next = it.next();
                it.remove();
                return next;
            }

            public String toString() {
                return "Iterators.consumingIterator(...)";
            }
        };
    }

    /* renamed from: a */
    public static <T> boolean m18285a(Collection<T> collection, Iterator<? extends T> it) {
        Preconditions.m19035a(collection);
        Preconditions.m19035a(it);
        boolean z = false;
        while (it.hasNext()) {
            z |= collection.add(it.next());
        }
        return z;
    }

    /* renamed from: c */
    public static <T> T m18261c(Iterator<? extends T> it, T t) {
        return it.hasNext() ? it.next() : t;
    }

    /* renamed from: b */
    public static <T> UnmodifiableIterator<T> m18270b(final Iterator<T> it, final Predicate<? super T> predicate) {
        Preconditions.m19035a(it);
        Preconditions.m19035a(predicate);
        return new AbstractIterator<T>() { // from class: com.google.common.collect.Iterators.5
            /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: a */
            public T mo17275a() {
                while (it.hasNext()) {
                    ?? next = it.next();
                    if (predicate.apply(next)) {
                        return next;
                    }
                }
                return m18746c();
            }
        };
    }

    /* renamed from: a */
    public static <T> Iterator<T> m18288a(final Iterable<T> iterable) {
        Preconditions.m19035a(iterable);
        return new Iterator<T>() { // from class: com.google.common.collect.Iterators.2

            /* renamed from: a */
            public Iterator<T> f25126a = Iterators.m18265c();

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f25126a.hasNext() || iterable.iterator().hasNext();
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
            @Override // java.util.Iterator
            public T next() {
                if (!this.f25126a.hasNext()) {
                    this.f25126a = iterable.iterator();
                    if (!this.f25126a.hasNext()) {
                        throw new NoSuchElementException();
                    }
                }
                return this.f25126a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f25126a.remove();
            }
        };
    }

    /* renamed from: b */
    public static <T> T m18269b(Iterator<? extends T> it, T t) {
        return it.hasNext() ? (T) m18257e(it) : t;
    }

    /* renamed from: a */
    public static <T> Iterator<T> m18275a(final T... tArr) {
        return new UnmodifiableIterator<T>() { // from class: com.google.common.collect.Iterators.3

            /* renamed from: a */
            public int f25128a = 0;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f25128a < tArr.length;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Iterator
            public T next() {
                if (hasNext()) {
                    Object[] objArr = tArr;
                    int i = this.f25128a;
                    T t = objArr[i];
                    objArr[i] = 0;
                    this.f25128a = i + 1;
                    return t;
                }
                throw new NoSuchElementException();
            }
        };
    }

    /* renamed from: b */
    public static <T> Iterator<T> m18271b(final Iterator<T> it, final int i) {
        Preconditions.m19035a(it);
        Preconditions.m19031a(i >= 0, "limit is negative");
        return new Iterator<T>() { // from class: com.google.common.collect.Iterators.7

            /* renamed from: a */
            public int f25136a;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f25136a < i && it.hasNext();
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
            @Override // java.util.Iterator
            public T next() {
                if (hasNext()) {
                    this.f25136a++;
                    return it.next();
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                it.remove();
            }
        };
    }

    /* renamed from: a */
    public static <T> Iterator<T> m18276a(Iterator<? extends T> it, Iterator<? extends T> it2) {
        Preconditions.m19035a(it);
        Preconditions.m19035a(it2);
        return m18264c(m18275a((Object[]) new Iterator[]{it, it2}));
    }

    /* renamed from: b */
    public static void m18272b(Iterator<?> it) {
        Preconditions.m19035a(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    /* renamed from: a */
    public static <T> UnmodifiableIterator<List<T>> m18282a(final Iterator<T> it, final int i, final boolean z) {
        Preconditions.m19035a(it);
        Preconditions.m19032a(i > 0);
        return new UnmodifiableIterator<List<T>>() { // from class: com.google.common.collect.Iterators.4
            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            public List<T> next() {
                if (hasNext()) {
                    Object[] objArr = new Object[i];
                    int i2 = 0;
                    while (i2 < i && it.hasNext()) {
                        objArr[i2] = it.next();
                        i2++;
                    }
                    for (int i3 = i2; i3 < i; i3++) {
                        objArr[i3] = null;
                    }
                    List<T> unmodifiableList = Collections.unmodifiableList(Arrays.asList(objArr));
                    return (z || i2 == i) ? unmodifiableList : unmodifiableList.subList(0, i2);
                }
                throw new NoSuchElementException();
            }
        };
    }

    /* renamed from: a */
    public static <T> boolean m18280a(Iterator<T> it, Predicate<? super T> predicate) {
        return m18258d(it, predicate) != -1;
    }

    @SafeVarargs
    /* renamed from: b */
    public static <T> UnmodifiableIterator<T> m18266b(T... tArr) {
        return m18274a(tArr, 0, tArr.length, 0);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    /* renamed from: a */
    public static <T> T m18279a(Iterator<? extends T> it, Predicate<? super T> predicate, T t) {
        Preconditions.m19035a(it);
        Preconditions.m19035a(predicate);
        while (it.hasNext()) {
            T next = it.next();
            if (predicate.apply(next)) {
                return next;
            }
        }
        return t;
    }

    /* renamed from: a */
    public static <F, T> Iterator<T> m18281a(Iterator<F> it, final Function<? super F, ? extends T> function) {
        Preconditions.m19035a(function);
        return new TransformedIterator<F, T>(it) { // from class: com.google.common.collect.Iterators.6
            /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
            @Override // com.google.common.collect.TransformedIterator
            /* renamed from: a */
            public T mo17646a(F f) {
                return function.apply(f);
            }
        };
    }

    /* renamed from: a */
    public static int m18283a(Iterator<?> it, int i) {
        Preconditions.m19035a(it);
        int i2 = 0;
        Preconditions.m19031a(i >= 0, "numberToAdvance must be nonnegative");
        while (i2 < i && it.hasNext()) {
            it.next();
            i2++;
        }
        return i2;
    }

    /* renamed from: a */
    public static <T> UnmodifiableListIterator<T> m18274a(T[] tArr, int i, int i2, int i3) {
        Preconditions.m19032a(i2 >= 0);
        Preconditions.m19021b(i, i + i2, tArr.length);
        Preconditions.m19022b(i3, i2);
        if (i2 == 0) {
            return m18273b();
        }
        return new ArrayItr(tArr, i, i2, i3);
    }

    /* renamed from: a */
    public static <T> UnmodifiableIterator<T> m18286a(final T t) {
        return new UnmodifiableIterator<T>() { // from class: com.google.common.collect.Iterators.9

            /* renamed from: a */
            public boolean f25140a;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return !this.f25140a;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
            @Override // java.util.Iterator
            public T next() {
                if (!this.f25140a) {
                    this.f25140a = true;
                    return t;
                }
                throw new NoSuchElementException();
            }
        };
    }

    @Beta
    /* renamed from: a */
    public static <T> UnmodifiableIterator<T> m18287a(Iterable<? extends Iterator<? extends T>> iterable, Comparator<? super T> comparator) {
        Preconditions.m19034a(iterable, "iterators");
        Preconditions.m19034a(comparator, "comparator");
        return new MergingIterator(iterable, comparator);
    }

    /* renamed from: a */
    public static <T> ListIterator<T> m18284a(Iterator<T> it) {
        return (ListIterator) it;
    }
}
