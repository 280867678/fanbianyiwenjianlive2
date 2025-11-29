package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.math.IntMath;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

@GwtCompatible
/* loaded from: classes2.dex */
public final class Collections2 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class FilteredCollection<E> extends AbstractCollection<E> {

        /* renamed from: a */
        public final Collection<E> f24837a;

        /* renamed from: b */
        public final Predicate<? super E> f24838b;

        public FilteredCollection(Collection<E> collection, Predicate<? super E> predicate) {
            this.f24837a = collection;
            this.f24838b = predicate;
        }

        /* renamed from: a */
        public FilteredCollection<E> m18668a(Predicate<? super E> predicate) {
            return new FilteredCollection<>(this.f24837a, Predicates.m19009a(this.f24838b, predicate));
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(E e) {
            Preconditions.m19032a(this.f24838b.apply(e));
            return this.f24837a.add(e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends E> collection) {
            for (E e : collection) {
                Preconditions.m19032a(this.f24838b.apply(e));
            }
            return this.f24837a.addAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            Iterables.m18291d(this.f24837a, this.f24838b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (Collections2.m18674a((Collection<?>) this.f24837a, obj)) {
                return this.f24838b.apply(obj);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return Collections2.m18673a((Collection<?>) this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return !Iterables.m18308a((Iterable) this.f24837a, (Predicate) this.f24838b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<E> iterator() {
            return Iterators.m18270b((Iterator) this.f24837a.iterator(), (Predicate) this.f24838b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            return contains(obj) && this.f24837a.remove(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            Iterator<E> it = this.f24837a.iterator();
            boolean z = false;
            while (it.hasNext()) {
                E next = it.next();
                if (this.f24838b.apply(next) && collection.contains(next)) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            Iterator<E> it = this.f24837a.iterator();
            boolean z = false;
            while (it.hasNext()) {
                E next = it.next();
                if (this.f24838b.apply(next) && !collection.contains(next)) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i = 0;
            for (E e : this.f24837a) {
                if (this.f24838b.apply(e)) {
                    i++;
                }
            }
            return i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return Lists.m18198a(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) Lists.m18198a(iterator()).toArray(tArr);
        }
    }

    /* loaded from: classes2.dex */
    private static final class OrderedPermutationCollection<E> extends AbstractCollection<List<E>> {

        /* renamed from: a */
        public final ImmutableList<E> f24839a;

        /* renamed from: b */
        public final Comparator<? super E> f24840b;

        /* renamed from: c */
        public final int f24841c;

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof List)) {
                return false;
            }
            return Collections2.m18669b((List<?>) this.f24839a, (List<?>) obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<List<E>> iterator() {
            return new OrderedPermutationIterator(this.f24839a, this.f24840b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f24841c;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "orderedPermutationCollection(" + this.f24839a + ")";
        }
    }

    /* loaded from: classes2.dex */
    private static final class OrderedPermutationIterator<E> extends AbstractIterator<List<E>> {

        /* renamed from: c */
        public List<E> f24842c;

        /* renamed from: d */
        public final Comparator<? super E> f24843d;

        public OrderedPermutationIterator(List<E> list, Comparator<? super E> comparator) {
            this.f24842c = Lists.m18192b(list);
            this.f24843d = comparator;
        }

        /* renamed from: f */
        public void m18666f() {
            int g = m18665g();
            if (g == -1) {
                this.f24842c = null;
                return;
            }
            Collections.swap(this.f24842c, g, m18667a(g));
            Collections.reverse(this.f24842c.subList(g + 1, this.f24842c.size()));
        }

        /* renamed from: g */
        public int m18665g() {
            for (int size = this.f24842c.size() - 2; size >= 0; size--) {
                if (this.f24843d.compare((E) this.f24842c.get(size), (E) this.f24842c.get(size + 1)) < 0) {
                    return size;
                }
            }
            return -1;
        }

        @Override // com.google.common.collect.AbstractIterator
        /* renamed from: a */
        public List<E> mo17275a() {
            List<E> list = this.f24842c;
            if (list == null) {
                return m18746c();
            }
            ImmutableList a = ImmutableList.m18421a((Collection) list);
            m18666f();
            return a;
        }

        /* renamed from: a */
        public int m18667a(int i) {
            E e = this.f24842c.get(i);
            for (int size = this.f24842c.size() - 1; size > i; size--) {
                if (this.f24843d.compare(e, (E) this.f24842c.get(size)) < 0) {
                    return size;
                }
            }
            throw new AssertionError("this statement should be unreachable");
        }
    }

    /* loaded from: classes2.dex */
    private static final class PermutationCollection<E> extends AbstractCollection<List<E>> {

        /* renamed from: a */
        public final ImmutableList<E> f24844a;

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof List)) {
                return false;
            }
            return Collections2.m18669b((List<?>) this.f24844a, (List<?>) obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<List<E>> iterator() {
            return new PermutationIterator(this.f24844a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return IntMath.m17243a(this.f24844a.size());
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "permutations(" + this.f24844a + ")";
        }
    }

    /* loaded from: classes2.dex */
    private static class PermutationIterator<E> extends AbstractIterator<List<E>> {

        /* renamed from: c */
        public final List<E> f24845c;

        /* renamed from: d */
        public final int[] f24846d;

        /* renamed from: e */
        public final int[] f24847e;

        /* renamed from: f */
        public int f24848f = Integer.MAX_VALUE;

        public PermutationIterator(List<E> list) {
            this.f24845c = new ArrayList(list);
            int size = list.size();
            this.f24846d = new int[size];
            this.f24847e = new int[size];
            Arrays.fill(this.f24846d, 0);
            Arrays.fill(this.f24847e, 1);
        }

        /* renamed from: f */
        public void m18664f() {
            this.f24848f = this.f24845c.size() - 1;
            if (this.f24848f != -1) {
                int i = 0;
                while (true) {
                    int[] iArr = this.f24846d;
                    int i2 = this.f24848f;
                    int i3 = iArr[i2] + this.f24847e[i2];
                    if (i3 < 0) {
                        m18663g();
                    } else if (i3 != i2 + 1) {
                        Collections.swap(this.f24845c, (i2 - iArr[i2]) + i, (i2 - i3) + i);
                        this.f24846d[this.f24848f] = i3;
                        return;
                    } else if (i2 != 0) {
                        i++;
                        m18663g();
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: g */
        public void m18663g() {
            int[] iArr = this.f24847e;
            int i = this.f24848f;
            iArr[i] = -iArr[i];
            this.f24848f = i - 1;
        }

        @Override // com.google.common.collect.AbstractIterator
        /* renamed from: a */
        public List<E> mo17275a() {
            if (this.f24848f <= 0) {
                return m18746c();
            }
            ImmutableList a = ImmutableList.m18421a((Collection) this.f24845c);
            m18664f();
            return a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class TransformedCollection<F, T> extends AbstractCollection<T> {

        /* renamed from: a */
        public final Collection<F> f24849a;

        /* renamed from: b */
        public final Function<? super F, ? extends T> f24850b;

        public TransformedCollection(Collection<F> collection, Function<? super F, ? extends T> function) {
            Preconditions.m19035a(collection);
            this.f24849a = collection;
            Preconditions.m19035a(function);
            this.f24850b = function;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f24849a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f24849a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.m18281a(this.f24849a.iterator(), this.f24850b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f24849a.size();
        }
    }

    /* renamed from: b */
    public static boolean m18670b(Collection<?> collection, Object obj) {
        Preconditions.m19035a(collection);
        try {
            return collection.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static <E> Collection<E> m18675a(Collection<E> collection, Predicate<? super E> predicate) {
        if (collection instanceof FilteredCollection) {
            return ((FilteredCollection) collection).m18668a(predicate);
        }
        Preconditions.m19035a(collection);
        Preconditions.m19035a(predicate);
        return new FilteredCollection(collection, predicate);
    }

    /* renamed from: b */
    public static String m18671b(Collection<?> collection) {
        StringBuilder a = m18679a(collection.size());
        a.append('[');
        boolean z = true;
        for (Object obj : collection) {
            if (!z) {
                a.append(", ");
            }
            z = false;
            if (obj == collection) {
                a.append("(this Collection)");
            } else {
                a.append(obj);
            }
        }
        a.append(']');
        return a.toString();
    }

    /* renamed from: a */
    public static boolean m18674a(Collection<?> collection, Object obj) {
        Preconditions.m19035a(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static <F, T> Collection<T> m18676a(Collection<F> collection, Function<? super F, T> function) {
        return new TransformedCollection(collection, function);
    }

    /* renamed from: a */
    public static boolean m18673a(Collection<?> collection, Collection<?> collection2) {
        Iterator<?> it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m18669b(List<?> list, List<?> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        ObjectCountHashMap a = m18677a((Collection) list);
        ObjectCountHashMap a2 = m18677a((Collection) list2);
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (a.m17868e(i) != a2.m17881a(a.m17870d(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static StringBuilder m18679a(int i) {
        CollectPreconditions.m18684a(i, "size");
        return new StringBuilder((int) Math.min(i * 8, (long) IjkMediaMeta.AV_CH_STEREO_RIGHT));
    }

    /* renamed from: a */
    public static <T> Collection<T> m18678a(Iterable<T> iterable) {
        return (Collection) iterable;
    }

    /* renamed from: a */
    public static <E> ObjectCountHashMap<E> m18677a(Collection<E> collection) {
        ObjectCountHashMap<E> objectCountHashMap = new ObjectCountHashMap<>();
        for (E e : collection) {
            objectCountHashMap.m17880a((ObjectCountHashMap<E>) e, objectCountHashMap.m17881a(e) + 1);
        }
        return objectCountHashMap;
    }
}
