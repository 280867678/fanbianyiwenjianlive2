package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Collections2;
import com.google.common.math.IntMath;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class Sets {

    /* renamed from: com.google.common.collect.Sets$4 */
    /* loaded from: classes2.dex */
    public final class C36864 extends SetView<E> {

        /* renamed from: a */
        public final /* synthetic */ Set f25510a;

        /* renamed from: b */
        public final /* synthetic */ Set f25511b;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f25511b.contains(obj) ^ this.f25510a.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f25510a.equals(this.f25511b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int i = 0;
            for (Object obj : this.f25510a) {
                if (!this.f25511b.contains(obj)) {
                    i++;
                }
            }
            for (Object obj2 : this.f25511b) {
                if (!this.f25510a.contains(obj2)) {
                    i++;
                }
            }
            return i;
        }

        @Override // com.google.common.collect.Sets.SetView, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public UnmodifiableIterator<E> iterator() {
            final Iterator it = this.f25510a.iterator();
            final Iterator it2 = this.f25511b.iterator();
            return new AbstractIterator<E>() { // from class: com.google.common.collect.Sets.4.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v6, types: [E, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r0v8, types: [E, java.lang.Object] */
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: a */
                public E mo17275a() {
                    while (it.hasNext()) {
                        ?? next = it.next();
                        if (!C36864.this.f25511b.contains(next)) {
                            return next;
                        }
                    }
                    while (it2.hasNext()) {
                        ?? next2 = it2.next();
                        if (!C36864.this.f25510a.contains(next2)) {
                            return next2;
                        }
                    }
                    return m18746c();
                }
            };
        }
    }

    /* renamed from: com.google.common.collect.Sets$5 */
    /* loaded from: classes2.dex */
    public final class C36885 extends AbstractSet<Set<E>> {

        /* renamed from: a */
        public final /* synthetic */ int f25514a;

        /* renamed from: b */
        public final /* synthetic */ ImmutableMap f25515b;

        /* renamed from: com.google.common.collect.Sets$5$1 */
        /* loaded from: classes2.dex */
        public class C36891 extends AbstractIterator<Set<E>> {

            /* renamed from: c */
            public final BitSet f25516c;

            public C36891() {
                this.f25516c = new BitSet(C36885.this.f25515b.size());
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: a */
            public Set<E> mo17275a() {
                if (this.f25516c.isEmpty()) {
                    this.f25516c.set(0, C36885.this.f25514a);
                } else {
                    int nextSetBit = this.f25516c.nextSetBit(0);
                    int nextClearBit = this.f25516c.nextClearBit(nextSetBit);
                    if (nextClearBit == C36885.this.f25515b.size()) {
                        return (Set) m18746c();
                    }
                    int i = (nextClearBit - nextSetBit) - 1;
                    this.f25516c.set(0, i);
                    this.f25516c.clear(i, nextClearBit);
                    this.f25516c.set(nextClearBit);
                }
                final BitSet bitSet = (BitSet) this.f25516c.clone();
                return new AbstractSet<E>() { // from class: com.google.common.collect.Sets.5.1.1
                    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean contains(Object obj) {
                        Integer num = (Integer) C36885.this.f25515b.get(obj);
                        return num != null && bitSet.get(num.intValue());
                    }

                    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                    public Iterator<E> iterator() {
                        return new AbstractIterator<E>() { // from class: com.google.common.collect.Sets.5.1.1.1

                            /* renamed from: c */
                            public int f25518c = -1;

                            @Override // com.google.common.collect.AbstractIterator
                            /* renamed from: a */
                            public E mo17275a() {
                                this.f25518c = bitSet.nextSetBit(this.f25518c + 1);
                                if (this.f25518c == -1) {
                                    return m18746c();
                                }
                                return C36885.this.f25515b.keySet().mo17766e().get(this.f25518c);
                            }
                        };
                    }

                    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public int size() {
                        return C36885.this.f25514a;
                    }
                };
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Set)) {
                return false;
            }
            Set set = (Set) obj;
            return set.size() == this.f25514a && this.f25515b.keySet().containsAll(set);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Set<E>> iterator() {
            return new C36891();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IntMath.m17242a(this.f25515b.size(), this.f25514a);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "Sets.combinations(" + this.f25515b.keySet() + ", " + this.f25514a + ")";
        }
    }

    /* loaded from: classes2.dex */
    private static final class CartesianSet<E> extends ForwardingCollection<List<E>> implements Set<List<E>> {

        /* renamed from: a */
        public final transient ImmutableList<ImmutableSet<E>> f25519a;

        /* renamed from: b */
        public final transient CartesianList<E> f25520b;

        /* renamed from: com.google.common.collect.Sets$CartesianSet$1 */
        /* loaded from: classes2.dex */
        public final class C36921 extends ImmutableList<List<E>> {

            /* renamed from: c */
            public final /* synthetic */ ImmutableList f25521c;

            @Override // com.google.common.collect.ImmutableCollection
            /* renamed from: m */
            public boolean mo17728m() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return this.f25521c.size();
            }

            @Override // java.util.List
            public List<E> get(int i) {
                return ((ImmutableSet) this.f25521c.get(i)).mo17766e();
            }
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            if (obj instanceof CartesianSet) {
                return this.f25519a.equals(((CartesianSet) obj).f25519a);
            }
            return super.equals(obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            int i = 1;
            int size = size() - 1;
            for (int i2 = 0; i2 < this.f25519a.size(); i2++) {
                size = ~(~(size * 31));
            }
            UnmodifiableIterator<ImmutableSet<E>> it = this.f25519a.iterator();
            while (it.hasNext()) {
                ImmutableSet<E> next = it.next();
                i = ~(~((i * 31) + ((size() / next.size()) * next.hashCode())));
            }
            return ~(~(i + size));
        }

        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Collection<List<E>> mo16793q() {
            return this.f25520b;
        }
    }

    @GwtIncompatible
    /* loaded from: classes2.dex */
    static class DescendingSet<E> extends ForwardingNavigableSet<E> {

        /* renamed from: a */
        public final NavigableSet<E> f25522a;

        /* renamed from: a */
        public static <T> Ordering<T> m17734a(Comparator<T> comparator) {
            return Ordering.m17846a(comparator).mo17753f();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public E ceiling(E e) {
            return this.f25522a.floor(e);
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public Comparator<? super E> comparator() {
            Comparator<? super E> comparator = this.f25522a.comparator();
            if (comparator == null) {
                return Ordering.m17845b().mo17753f();
            }
            return m17734a(comparator);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return this.f25522a.iterator();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            return this.f25522a;
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public E first() {
            return this.f25522a.last();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public E floor(E e) {
            return this.f25522a.ceiling(e);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public NavigableSet<E> headSet(E e, boolean z) {
            return this.f25522a.tailSet(e, z).descendingSet();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public E higher(E e) {
            return this.f25522a.lower(e);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return this.f25522a.descendingIterator();
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public E last() {
            return this.f25522a.first();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public E lower(E e) {
            return this.f25522a.higher(e);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public E pollFirst() {
            return this.f25522a.pollLast();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public E pollLast() {
            return this.f25522a.pollFirst();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public NavigableSet<E> subSet(E e, boolean z, E e2, boolean z2) {
            return this.f25522a.subSet(e2, z2, e, z).descendingSet();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public NavigableSet<E> tailSet(E e, boolean z) {
            return this.f25522a.headSet(e, z).descendingSet();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return m18491r();
        }

        @Override // com.google.common.collect.ForwardingObject
        public String toString() {
            return m18490s();
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public SortedSet<E> headSet(E e) {
            return m18486c((DescendingSet<E>) e);
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public SortedSet<E> subSet(E e, E e2) {
            return m18487b(e, e2);
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public SortedSet<E> tailSet(E e) {
            return m18485d((DescendingSet<E>) e);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) m18494a(tArr);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public NavigableSet<E> mo16793q() {
            return this.f25522a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GwtIncompatible
    /* loaded from: classes2.dex */
    public static class FilteredNavigableSet<E> extends FilteredSortedSet<E> implements NavigableSet<E> {
        public FilteredNavigableSet(NavigableSet<E> navigableSet, Predicate<? super E> predicate) {
            super(navigableSet, predicate);
        }

        /* renamed from: a */
        public NavigableSet<E> m17733a() {
            return (NavigableSet) this.f24837a;
        }

        @Override // java.util.NavigableSet
        public E ceiling(E e) {
            return (E) Iterables.m18307a(m17733a().tailSet(e, true), this.f24838b, null);
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return Iterators.m18270b((Iterator) m17733a().descendingIterator(), (Predicate) this.f24838b);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            return Sets.m17747a((NavigableSet) m17733a().descendingSet(), (Predicate) this.f24838b);
        }

        @Override // java.util.NavigableSet
        public E floor(E e) {
            return (E) Iterators.m18279a((Iterator<? extends Object>) m17733a().headSet(e, true).descendingIterator(), (Predicate<? super Object>) this.f24838b, (Object) null);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(E e, boolean z) {
            return Sets.m17747a((NavigableSet) m17733a().headSet(e, z), (Predicate) this.f24838b);
        }

        @Override // java.util.NavigableSet
        public E higher(E e) {
            return (E) Iterables.m18307a(m17733a().tailSet(e, false), this.f24838b, null);
        }

        @Override // com.google.common.collect.Sets.FilteredSortedSet, java.util.SortedSet
        public E last() {
            return (E) Iterators.m18262c(m17733a().descendingIterator(), this.f24838b);
        }

        @Override // java.util.NavigableSet
        public E lower(E e) {
            return (E) Iterators.m18279a((Iterator<? extends Object>) m17733a().headSet(e, false).descendingIterator(), (Predicate<? super Object>) this.f24838b, (Object) null);
        }

        @Override // java.util.NavigableSet
        public E pollFirst() {
            return (E) Iterables.m18293c(m17733a(), this.f24838b);
        }

        @Override // java.util.NavigableSet
        public E pollLast() {
            return (E) Iterables.m18293c(m17733a().descendingSet(), this.f24838b);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(E e, boolean z, E e2, boolean z2) {
            return Sets.m17747a((NavigableSet) m17733a().subSet(e, z, e2, z2), (Predicate) this.f24838b);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(E e, boolean z) {
            return Sets.m17747a((NavigableSet) m17733a().tailSet(e, z), (Predicate) this.f24838b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class FilteredSet<E> extends Collections2.FilteredCollection<E> implements Set<E> {
        public FilteredSet(Set<E> set, Predicate<? super E> predicate) {
            super(set, predicate);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return Sets.m17744a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.m17746a((Set<?>) this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class FilteredSortedSet<E> extends FilteredSet<E> implements SortedSet<E> {
        public FilteredSortedSet(SortedSet<E> sortedSet, Predicate<? super E> predicate) {
            super(sortedSet, predicate);
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            return ((SortedSet) this.f24837a).comparator();
        }

        @Override // java.util.SortedSet
        public E first() {
            return (E) Iterators.m18262c(this.f24837a.iterator(), this.f24838b);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> headSet(E e) {
            return new FilteredSortedSet(((SortedSet) this.f24837a).headSet(e), this.f24838b);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [E, java.lang.Object] */
        public E last() {
            SortedSet sortedSet = (SortedSet) this.f24837a;
            while (true) {
                ?? r1 = (Object) sortedSet.last();
                if (this.f24838b.apply(r1)) {
                    return r1;
                }
                sortedSet = sortedSet.headSet(r1);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet<E> subSet(E e, E e2) {
            return new FilteredSortedSet(((SortedSet) this.f24837a).subSet(e, e2), this.f24838b);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> tailSet(E e) {
            return new FilteredSortedSet(((SortedSet) this.f24837a).tailSet(e), this.f24838b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class ImprovedAbstractSet<E> extends AbstractSet<E> {
        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return Sets.m17743a((Set<?>) this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            Preconditions.m19035a(collection);
            return super.retainAll(collection);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class PowerSet<E> extends AbstractSet<Set<E>> {

        /* renamed from: a */
        public final ImmutableMap<E, Integer> f25523a;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Set)) {
                return false;
            }
            return this.f25523a.keySet().containsAll((Set) obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            if (obj instanceof PowerSet) {
                return this.f25523a.equals(((PowerSet) obj).f25523a);
            }
            return super.equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return this.f25523a.keySet().hashCode() << (this.f25523a.size() - 1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Set<E>> iterator() {
            return new AbstractIndexedListIterator<Set<E>>(size()) { // from class: com.google.common.collect.Sets.PowerSet.1
                @Override // com.google.common.collect.AbstractIndexedListIterator
                /* renamed from: a */
                public Set<E> mo17732a(int i) {
                    return new SubSet(PowerSet.this.f25523a, i);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return 1 << this.f25523a.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "powerSet(" + this.f25523a + ")";
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class SetView<E> extends AbstractSet<E> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean add(E e) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public abstract UnmodifiableIterator<E> iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        public SetView() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class SubSet<E> extends AbstractSet<E> {

        /* renamed from: a */
        public final ImmutableMap<E, Integer> f25524a;

        /* renamed from: b */
        public final int f25525b;

        public SubSet(ImmutableMap<E, Integer> immutableMap, int i) {
            this.f25524a = immutableMap;
            this.f25525b = i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Integer num = this.f25524a.get(obj);
            if (num != null) {
                if (((1 << num.intValue()) & this.f25525b) != 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return new UnmodifiableIterator<E>() { // from class: com.google.common.collect.Sets.SubSet.1

                /* renamed from: a */
                public final ImmutableList<E> f25526a;

                /* renamed from: b */
                public int f25527b;

                {
                    this.f25526a = SubSet.this.f25524a.keySet().mo17766e();
                    this.f25527b = SubSet.this.f25525b;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.f25527b != 0;
                }

                @Override // java.util.Iterator
                public E next() {
                    int numberOfTrailingZeros = Integer.numberOfTrailingZeros(this.f25527b);
                    if (numberOfTrailingZeros != 32) {
                        this.f25527b &= ~(1 << numberOfTrailingZeros);
                        return this.f25526a.get(numberOfTrailingZeros);
                    }
                    throw new NoSuchElementException();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Integer.bitCount(this.f25525b);
        }
    }

    /* renamed from: a */
    public static <E> HashSet<E> m17750a(int i) {
        return new HashSet<>(Maps.m18073a(i));
    }

    /* renamed from: b */
    public static <E> HashSet<E> m17739b() {
        return new HashSet<>();
    }

    /* renamed from: c */
    public static <E> Set<E> m17737c() {
        return Collections.newSetFromMap(Maps.m18027d());
    }

    /* renamed from: d */
    public static <E> LinkedHashSet<E> m17735d() {
        return new LinkedHashSet<>();
    }

    /* renamed from: a */
    public static <E> Set<E> m17751a() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    /* renamed from: b */
    public static <E> SetView<E> m17738b(final Set<E> set, final Set<?> set2) {
        Preconditions.m19034a(set, "set1");
        Preconditions.m19034a(set2, "set2");
        return new SetView<E>() { // from class: com.google.common.collect.Sets.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return set.contains(obj) && set2.contains(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean containsAll(Collection<?> collection) {
                return set.containsAll(collection) && set2.containsAll(collection);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return Collections.disjoint(set2, set);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                int i = 0;
                for (Object obj : set) {
                    if (set2.contains(obj)) {
                        i++;
                    }
                }
                return i;
            }

            @Override // com.google.common.collect.Sets.SetView, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public UnmodifiableIterator<E> iterator() {
                return new AbstractIterator<E>() { // from class: com.google.common.collect.Sets.2.1

                    /* renamed from: c */
                    public final Iterator<E> f25506c;

                    {
                        this.f25506c = set.iterator();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v4, types: [E, java.lang.Object] */
                    @Override // com.google.common.collect.AbstractIterator
                    /* renamed from: a */
                    public E mo17275a() {
                        while (this.f25506c.hasNext()) {
                            ?? next = this.f25506c.next();
                            if (set2.contains(next)) {
                                return next;
                            }
                        }
                        return m18746c();
                    }
                };
            }
        };
    }

    /* renamed from: c */
    public static <E> SetView<E> m17736c(final Set<? extends E> set, final Set<? extends E> set2) {
        Preconditions.m19034a(set, "set1");
        Preconditions.m19034a(set2, "set2");
        return new SetView<E>() { // from class: com.google.common.collect.Sets.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return set.contains(obj) || set2.contains(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return set.isEmpty() && set2.isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                int size = set.size();
                for (Object obj : set2) {
                    if (!set.contains(obj)) {
                        size++;
                    }
                }
                return size;
            }

            @Override // com.google.common.collect.Sets.SetView, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public UnmodifiableIterator<E> iterator() {
                return new AbstractIterator<E>() { // from class: com.google.common.collect.Sets.1.1

                    /* renamed from: c */
                    public final Iterator<? extends E> f25502c;

                    /* renamed from: d */
                    public final Iterator<? extends E> f25503d;

                    {
                        this.f25502c = set.iterator();
                        this.f25503d = set2.iterator();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v6, types: [E, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r0v8, types: [E, java.lang.Object] */
                    @Override // com.google.common.collect.AbstractIterator
                    /* renamed from: a */
                    public E mo17275a() {
                        if (this.f25502c.hasNext()) {
                            return this.f25502c.next();
                        }
                        while (this.f25503d.hasNext()) {
                            ?? next = this.f25503d.next();
                            if (!set.contains(next)) {
                                return next;
                            }
                        }
                        return m18746c();
                    }
                };
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class UnmodifiableNavigableSet<E> extends ForwardingSortedSet<E> implements NavigableSet<E>, Serializable {

        /* renamed from: a */
        public final NavigableSet<E> f25528a;

        /* renamed from: b */
        public final SortedSet<E> f25529b;

        /* renamed from: c */
        public transient UnmodifiableNavigableSet<E> f25530c;

        public UnmodifiableNavigableSet(NavigableSet<E> navigableSet) {
            Preconditions.m19035a(navigableSet);
            this.f25528a = navigableSet;
            this.f25529b = Collections.unmodifiableSortedSet(navigableSet);
        }

        @Override // java.util.NavigableSet
        public E ceiling(E e) {
            return this.f25528a.ceiling(e);
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return Iterators.m18251j(this.f25528a.descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            UnmodifiableNavigableSet<E> unmodifiableNavigableSet = this.f25530c;
            if (unmodifiableNavigableSet != null) {
                return unmodifiableNavigableSet;
            }
            UnmodifiableNavigableSet<E> unmodifiableNavigableSet2 = new UnmodifiableNavigableSet<>(this.f25528a.descendingSet());
            this.f25530c = unmodifiableNavigableSet2;
            unmodifiableNavigableSet2.f25530c = this;
            return unmodifiableNavigableSet2;
        }

        @Override // java.util.NavigableSet
        public E floor(E e) {
            return this.f25528a.floor(e);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(E e, boolean z) {
            return Sets.m17748a((NavigableSet) this.f25528a.headSet(e, z));
        }

        @Override // java.util.NavigableSet
        public E higher(E e) {
            return this.f25528a.higher(e);
        }

        @Override // java.util.NavigableSet
        public E lower(E e) {
            return this.f25528a.lower(e);
        }

        @Override // java.util.NavigableSet
        public E pollFirst() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public E pollLast() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(E e, boolean z, E e2, boolean z2) {
            return Sets.m17748a((NavigableSet) this.f25528a.subSet(e, z, e2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(E e, boolean z) {
            return Sets.m17748a((NavigableSet) this.f25528a.tailSet(e, z));
        }

        @Override // com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public SortedSet<E> mo16793q() {
            return this.f25529b;
        }
    }

    /* renamed from: a */
    public static <E> LinkedHashSet<E> m17749a(Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return new LinkedHashSet<>(Collections2.m18678a(iterable));
        }
        LinkedHashSet<E> d = m17735d();
        Iterables.m18302a((Collection) d, (Iterable) iterable);
        return d;
    }

    /* renamed from: a */
    public static <E> SetView<E> m17741a(final Set<E> set, final Set<?> set2) {
        Preconditions.m19034a(set, "set1");
        Preconditions.m19034a(set2, "set2");
        return new SetView<E>() { // from class: com.google.common.collect.Sets.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return set.contains(obj) && !set2.contains(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return set2.containsAll(set);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                int i = 0;
                for (Object obj : set) {
                    if (!set2.contains(obj)) {
                        i++;
                    }
                }
                return i;
            }

            @Override // com.google.common.collect.Sets.SetView, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public UnmodifiableIterator<E> iterator() {
                return new AbstractIterator<E>() { // from class: com.google.common.collect.Sets.3.1

                    /* renamed from: c */
                    public final Iterator<E> f25509c;

                    {
                        this.f25509c = set.iterator();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v4, types: [E, java.lang.Object] */
                    @Override // com.google.common.collect.AbstractIterator
                    /* renamed from: a */
                    public E mo17275a() {
                        while (this.f25509c.hasNext()) {
                            ?? next = this.f25509c.next();
                            if (!set2.contains(next)) {
                                return next;
                            }
                        }
                        return m18746c();
                    }
                };
            }
        };
    }

    /* renamed from: a */
    public static <E> Set<E> m17745a(Set<E> set, Predicate<? super E> predicate) {
        if (set instanceof SortedSet) {
            return m17740a((SortedSet) set, (Predicate) predicate);
        }
        if (set instanceof FilteredSet) {
            FilteredSet filteredSet = (FilteredSet) set;
            return new FilteredSet((Set) filteredSet.f24837a, Predicates.m19009a(filteredSet.f24838b, predicate));
        }
        Preconditions.m19035a(set);
        Preconditions.m19035a(predicate);
        return new FilteredSet(set, predicate);
    }

    /* renamed from: a */
    public static <E> SortedSet<E> m17740a(SortedSet<E> sortedSet, Predicate<? super E> predicate) {
        if (sortedSet instanceof FilteredSet) {
            FilteredSet filteredSet = (FilteredSet) sortedSet;
            return new FilteredSortedSet((SortedSet) filteredSet.f24837a, Predicates.m19009a(filteredSet.f24838b, predicate));
        }
        Preconditions.m19035a(sortedSet);
        Preconditions.m19035a(predicate);
        return new FilteredSortedSet(sortedSet, predicate);
    }

    @GwtIncompatible
    /* renamed from: a */
    public static <E> NavigableSet<E> m17747a(NavigableSet<E> navigableSet, Predicate<? super E> predicate) {
        if (navigableSet instanceof FilteredSet) {
            FilteredSet filteredSet = (FilteredSet) navigableSet;
            return new FilteredNavigableSet((NavigableSet) filteredSet.f24837a, Predicates.m19009a(filteredSet.f24838b, predicate));
        }
        Preconditions.m19035a(navigableSet);
        Preconditions.m19035a(predicate);
        return new FilteredNavigableSet(navigableSet, predicate);
    }

    /* renamed from: a */
    public static int m17746a(Set<?> set) {
        Iterator<?> it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    /* renamed from: a */
    public static boolean m17744a(Set<?> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public static <E> NavigableSet<E> m17748a(NavigableSet<E> navigableSet) {
        return ((navigableSet instanceof ImmutableCollection) || (navigableSet instanceof UnmodifiableNavigableSet)) ? navigableSet : new UnmodifiableNavigableSet(navigableSet);
    }

    /* renamed from: a */
    public static boolean m17742a(Set<?> set, Iterator<?> it) {
        boolean z = false;
        while (it.hasNext()) {
            z |= set.remove(it.next());
        }
        return z;
    }

    /* renamed from: a */
    public static boolean m17743a(Set<?> set, Collection<?> collection) {
        Preconditions.m19035a(collection);
        if (collection instanceof Multiset) {
            collection = ((Multiset) collection).mo17521f();
        }
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            return m17742a(set, collection.iterator());
        }
        return Iterators.m18277a(set.iterator(), collection);
    }
}
