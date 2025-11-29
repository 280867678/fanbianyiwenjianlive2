package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.Multiset;
import com.google.common.collect.Sets;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

@GwtCompatible
/* loaded from: classes2.dex */
public final class Multisets {

    /* renamed from: com.google.common.collect.Multisets$1 */
    /* loaded from: classes2.dex */
    public final class C36581 extends ViewMultiset<E> {

        /* renamed from: c */
        public final /* synthetic */ Multiset f25390c;

        /* renamed from: d */
        public final /* synthetic */ Multiset f25391d;

        @Override // com.google.common.collect.Multiset
        /* renamed from: a */
        public int mo17621a(Object obj) {
            return Math.max(this.f25390c.mo17621a(obj), this.f25391d.mo17621a(obj));
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public boolean contains(Object obj) {
            return this.f25390c.contains(obj) || this.f25391d.contains(obj);
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: e */
        public Set<E> mo17903e() {
            return Sets.m17736c(this.f25390c.mo17521f(), this.f25391d.mo17521f());
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f25390c.isEmpty() && this.f25391d.isEmpty();
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: j */
        public Iterator<E> mo17608j() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: m */
        public Iterator<Multiset.Entry<E>> mo17607m() {
            final Iterator it = this.f25390c.entrySet().iterator();
            final Iterator it2 = this.f25391d.entrySet().iterator();
            return new AbstractIterator<Multiset.Entry<E>>() { // from class: com.google.common.collect.Multisets.1.1
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: a */
                public Multiset.Entry<E> mo17275a() {
                    if (it.hasNext()) {
                        Multiset.Entry entry = (Multiset.Entry) it.next();
                        Object b = entry.mo17603b();
                        return Multisets.m17912a(b, Math.max(entry.getCount(), C36581.this.f25391d.mo17621a(b)));
                    }
                    while (it2.hasNext()) {
                        Multiset.Entry entry2 = (Multiset.Entry) it2.next();
                        Object b2 = entry2.mo17603b();
                        if (!C36581.this.f25390c.contains(b2)) {
                            return Multisets.m17912a(b2, entry2.getCount());
                        }
                    }
                    return (Multiset.Entry) m18746c();
                }
            };
        }
    }

    /* renamed from: com.google.common.collect.Multisets$2 */
    /* loaded from: classes2.dex */
    public final class C36602 extends ViewMultiset<E> {

        /* renamed from: c */
        public final /* synthetic */ Multiset f25394c;

        /* renamed from: d */
        public final /* synthetic */ Multiset f25395d;

        @Override // com.google.common.collect.Multiset
        /* renamed from: a */
        public int mo17621a(Object obj) {
            int a = this.f25394c.mo17621a(obj);
            if (a == 0) {
                return 0;
            }
            return Math.min(a, this.f25395d.mo17621a(obj));
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: e */
        public Set<E> mo17903e() {
            return Sets.m17738b(this.f25394c.mo17521f(), this.f25395d.mo17521f());
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: j */
        public Iterator<E> mo17608j() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: m */
        public Iterator<Multiset.Entry<E>> mo17607m() {
            final Iterator it = this.f25394c.entrySet().iterator();
            return new AbstractIterator<Multiset.Entry<E>>() { // from class: com.google.common.collect.Multisets.2.1
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: a */
                public Multiset.Entry<E> mo17275a() {
                    while (it.hasNext()) {
                        Multiset.Entry entry = (Multiset.Entry) it.next();
                        Object b = entry.mo17603b();
                        int min = Math.min(entry.getCount(), C36602.this.f25395d.mo17621a(b));
                        if (min > 0) {
                            return Multisets.m17912a(b, min);
                        }
                    }
                    return (Multiset.Entry) m18746c();
                }
            };
        }
    }

    /* renamed from: com.google.common.collect.Multisets$3 */
    /* loaded from: classes2.dex */
    public final class C36623 extends ViewMultiset<E> {

        /* renamed from: c */
        public final /* synthetic */ Multiset f25397c;

        /* renamed from: d */
        public final /* synthetic */ Multiset f25398d;

        @Override // com.google.common.collect.Multiset
        /* renamed from: a */
        public int mo17621a(Object obj) {
            return this.f25397c.mo17621a(obj) + this.f25398d.mo17621a(obj);
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public boolean contains(Object obj) {
            return this.f25397c.contains(obj) || this.f25398d.contains(obj);
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: e */
        public Set<E> mo17903e() {
            return Sets.m17736c(this.f25397c.mo17521f(), this.f25398d.mo17521f());
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f25397c.isEmpty() && this.f25398d.isEmpty();
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: j */
        public Iterator<E> mo17608j() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: m */
        public Iterator<Multiset.Entry<E>> mo17607m() {
            final Iterator it = this.f25397c.entrySet().iterator();
            final Iterator it2 = this.f25398d.entrySet().iterator();
            return new AbstractIterator<Multiset.Entry<E>>() { // from class: com.google.common.collect.Multisets.3.1
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: a */
                public Multiset.Entry<E> mo17275a() {
                    if (it.hasNext()) {
                        Multiset.Entry entry = (Multiset.Entry) it.next();
                        Object b = entry.mo17603b();
                        return Multisets.m17912a(b, entry.getCount() + C36623.this.f25398d.mo17621a(b));
                    }
                    while (it2.hasNext()) {
                        Multiset.Entry entry2 = (Multiset.Entry) it2.next();
                        Object b2 = entry2.mo17603b();
                        if (!C36623.this.f25397c.contains(b2)) {
                            return Multisets.m17912a(b2, entry2.getCount());
                        }
                    }
                    return (Multiset.Entry) m18746c();
                }
            };
        }

        @Override // com.google.common.collect.Multisets.ViewMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return IntMath.m17235e(this.f25397c.size(), this.f25398d.size());
        }
    }

    /* renamed from: com.google.common.collect.Multisets$4 */
    /* loaded from: classes2.dex */
    public final class C36644 extends ViewMultiset<E> {

        /* renamed from: c */
        public final /* synthetic */ Multiset f25401c;

        /* renamed from: d */
        public final /* synthetic */ Multiset f25402d;

        @Override // com.google.common.collect.Multiset
        /* renamed from: a */
        public int mo17621a(Object obj) {
            int a = this.f25401c.mo17621a(obj);
            if (a == 0) {
                return 0;
            }
            return Math.max(0, a - this.f25402d.mo17621a(obj));
        }

        @Override // com.google.common.collect.Multisets.ViewMultiset, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multisets.ViewMultiset, com.google.common.collect.AbstractMultiset
        /* renamed from: i */
        public int mo17609i() {
            return Iterators.m18253h(mo17607m());
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: j */
        public Iterator<E> mo17608j() {
            final Iterator it = this.f25401c.entrySet().iterator();
            return new AbstractIterator<E>() { // from class: com.google.common.collect.Multisets.4.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0, types: [E, java.lang.Object] */
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: a */
                public E mo17275a() {
                    while (it.hasNext()) {
                        Multiset.Entry entry = (Multiset.Entry) it.next();
                        ?? b = entry.mo17603b();
                        if (entry.getCount() > C36644.this.f25402d.mo17621a(b)) {
                            return b;
                        }
                    }
                    return m18746c();
                }
            };
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: m */
        public Iterator<Multiset.Entry<E>> mo17607m() {
            final Iterator it = this.f25401c.entrySet().iterator();
            return new AbstractIterator<Multiset.Entry<E>>() { // from class: com.google.common.collect.Multisets.4.2
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: a */
                public Multiset.Entry<E> mo17275a() {
                    while (it.hasNext()) {
                        Multiset.Entry entry = (Multiset.Entry) it.next();
                        Object b = entry.mo17603b();
                        int count = entry.getCount() - C36644.this.f25402d.mo17621a(b);
                        if (count > 0) {
                            return Multisets.m17912a(b, count);
                        }
                    }
                    return (Multiset.Entry) m18746c();
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class AbstractEntry<E> implements Multiset.Entry<E> {
        public boolean equals(Object obj) {
            if (!(obj instanceof Multiset.Entry)) {
                return false;
            }
            Multiset.Entry entry = (Multiset.Entry) obj;
            return getCount() == entry.getCount() && Objects.m19052a(mo17603b(), entry.mo17603b());
        }

        public int hashCode() {
            E b = mo17603b();
            return (b == null ? 0 : b.hashCode()) ^ getCount();
        }

        @Override // com.google.common.collect.Multiset.Entry
        public String toString() {
            String valueOf = String.valueOf(mo17603b());
            int count = getCount();
            if (count == 1) {
                return valueOf;
            }
            return valueOf + " x " + count;
        }
    }

    /* loaded from: classes2.dex */
    private static final class DecreasingCount implements Comparator<Multiset.Entry<?>> {

        /* renamed from: a */
        public static final DecreasingCount f25405a = new DecreasingCount();

        /* renamed from: a */
        public int compare(Multiset.Entry<?> entry, Multiset.Entry<?> entry2) {
            return entry2.getCount() - entry.getCount();
        }
    }

    /* loaded from: classes2.dex */
    static abstract class ElementSet<E> extends Sets.ImprovedAbstractSet<E> {
        /* renamed from: a */
        public abstract Multiset<E> mo17713a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo17713a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return mo17713a().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return mo17713a().containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo17713a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return mo17713a().mo17613b(obj, Integer.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo17713a().entrySet().size();
        }
    }

    /* loaded from: classes2.dex */
    static abstract class EntrySet<E> extends Sets.ImprovedAbstractSet<Multiset.Entry<E>> {
        /* renamed from: a */
        public abstract Multiset<E> mo17904a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo17904a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Multiset.Entry)) {
                return false;
            }
            Multiset.Entry entry = (Multiset.Entry) obj;
            return entry.getCount() > 0 && mo17904a().mo17621a(entry.mo17603b()) == entry.getCount();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof Multiset.Entry) {
                Multiset.Entry entry = (Multiset.Entry) obj;
                E e = (E) entry.mo17603b();
                int count = entry.getCount();
                if (count != 0) {
                    return mo17904a().mo17619a(e, count, 0);
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class FilteredMultiset<E> extends ViewMultiset<E> {

        /* renamed from: c */
        public final Multiset<E> f25406c;

        /* renamed from: d */
        public final Predicate<? super E> f25407d;

        @Override // com.google.common.collect.Multiset
        /* renamed from: a */
        public int mo17621a(Object obj) {
            int a = this.f25406c.mo17621a(obj);
            if (a <= 0 || !this.f25407d.apply(obj)) {
                return 0;
            }
            return a;
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        /* renamed from: b */
        public int mo17613b(Object obj, int i) {
            CollectPreconditions.m18684a(i, "occurrences");
            if (i == 0) {
                return mo17621a(obj);
            }
            if (contains(obj)) {
                return this.f25406c.mo17613b(obj, i);
            }
            return 0;
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        /* renamed from: c */
        public int mo17611c(E e, int i) {
            Preconditions.m19024a(this.f25407d.apply(e), "Element %s does not match predicate %s", e, this.f25407d);
            return this.f25406c.mo17611c(e, i);
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: e */
        public Set<E> mo17903e() {
            return Sets.m17745a(this.f25406c.mo17521f(), this.f25407d);
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: h */
        public Set<Multiset.Entry<E>> mo17902h() {
            return Sets.m17745a((Set) this.f25406c.entrySet(), (Predicate) new Predicate<Multiset.Entry<E>>() { // from class: com.google.common.collect.Multisets.FilteredMultiset.1
                /* renamed from: a */
                public boolean apply(Multiset.Entry<E> entry) {
                    return FilteredMultiset.this.f25407d.apply(entry.mo17603b());
                }
            });
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: j */
        public Iterator<E> mo17608j() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: m */
        public Iterator<Multiset.Entry<E>> mo17607m() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.Multisets.ViewMultiset, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
        public UnmodifiableIterator<E> iterator() {
            return Iterators.m18270b((Iterator) this.f25406c.iterator(), (Predicate) this.f25407d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class ImmutableEntry<E> extends AbstractEntry<E> implements Serializable {

        /* renamed from: a */
        public final E f25408a;

        /* renamed from: b */
        public final int f25409b;

        public ImmutableEntry(E e, int i) {
            this.f25408a = e;
            this.f25409b = i;
            CollectPreconditions.m18684a(i, "count");
        }

        @Override // com.google.common.collect.Multiset.Entry
        /* renamed from: b */
        public final E mo17603b() {
            return this.f25408a;
        }

        @Override // com.google.common.collect.Multiset.Entry
        public final int getCount() {
            return this.f25409b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class MultisetIteratorImpl<E> implements Iterator<E> {

        /* renamed from: a */
        public final Multiset<E> f25410a;

        /* renamed from: b */
        public final Iterator<Multiset.Entry<E>> f25411b;

        /* renamed from: c */
        public Multiset.Entry<E> f25412c;

        /* renamed from: d */
        public int f25413d;

        /* renamed from: e */
        public int f25414e;

        /* renamed from: f */
        public boolean f25415f;

        public MultisetIteratorImpl(Multiset<E> multiset, Iterator<Multiset.Entry<E>> it) {
            this.f25410a = multiset;
            this.f25411b = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f25413d > 0 || this.f25411b.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (hasNext()) {
                if (this.f25413d == 0) {
                    this.f25412c = this.f25411b.next();
                    int count = this.f25412c.getCount();
                    this.f25413d = count;
                    this.f25414e = count;
                }
                this.f25413d--;
                this.f25415f = true;
                return this.f25412c.mo17603b();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.m18681a(this.f25415f);
            if (this.f25414e == 1) {
                this.f25411b.remove();
            } else {
                this.f25410a.remove(this.f25412c.mo17603b());
            }
            this.f25414e--;
            this.f25415f = false;
        }
    }

    /* loaded from: classes2.dex */
    static class UnmodifiableMultiset<E> extends ForwardingMultiset<E> implements Serializable {

        /* renamed from: a */
        public final Multiset<? extends E> f25416a;

        /* renamed from: b */
        public transient Set<E> f25417b;

        /* renamed from: c */
        public transient Set<Multiset.Entry<E>> f25418c;

        public UnmodifiableMultiset(Multiset<? extends E> multiset) {
            this.f25416a = multiset;
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        /* renamed from: a */
        public int mo17620a(E e, int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
        public boolean add(E e) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        /* renamed from: b */
        public int mo17613b(Object obj, int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        /* renamed from: c */
        public int mo17611c(E e, int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public Set<Multiset.Entry<E>> entrySet() {
            Set<Multiset.Entry<E>> set = this.f25418c;
            if (set != null) {
                return set;
            }
            Set<Multiset.Entry<E>> unmodifiableSet = Collections.unmodifiableSet(this.f25416a.entrySet());
            this.f25418c = unmodifiableSet;
            return unmodifiableSet;
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        /* renamed from: f */
        public Set<E> mo17521f() {
            Set<E> set = this.f25417b;
            if (set != null) {
                return set;
            }
            Set<E> t = mo17519t();
            this.f25417b = t;
            return t;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return Iterators.m18251j(this.f25416a.iterator());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: t */
        public Set<E> mo17519t() {
            return Collections.unmodifiableSet(this.f25416a.mo17521f());
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        /* renamed from: a */
        public boolean mo17619a(E e, int i, int i2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Multiset<E> mo16793q() {
            return (Multiset<? extends E>) this.f25416a;
        }
    }

    /* loaded from: classes2.dex */
    private static abstract class ViewMultiset<E> extends AbstractMultiset<E> {
        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            mo17521f().clear();
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* renamed from: i */
        public int mo17609i() {
            return mo17521f().size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
        public Iterator<E> iterator() {
            return Multisets.m17921a((Multiset) this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return Multisets.m17910b((Multiset<?>) this);
        }
    }

    @Beta
    /* renamed from: a */
    public static <E> SortedMultiset<E> m17914a(SortedMultiset<E> sortedMultiset) {
        Preconditions.m19035a(sortedMultiset);
        return new UnmodifiableSortedMultiset(sortedMultiset);
    }

    /* renamed from: b */
    public static int m17908b(Iterable<?> iterable) {
        if (iterable instanceof Multiset) {
            return ((Multiset) iterable).mo17521f().size();
        }
        return 11;
    }

    /* renamed from: c */
    public static boolean m17907c(Multiset<?> multiset, Collection<?> collection) {
        Preconditions.m19035a(collection);
        if (collection instanceof Multiset) {
            collection = ((Multiset) collection).mo17521f();
        }
        return multiset.mo17521f().retainAll(collection);
    }

    /* renamed from: a */
    public static <E> Multiset.Entry<E> m17912a(E e, int i) {
        return new ImmutableEntry(e, i);
    }

    /* renamed from: a */
    public static boolean m17918a(Multiset<?> multiset, Object obj) {
        if (obj == multiset) {
            return true;
        }
        if (obj instanceof Multiset) {
            Multiset multiset2 = (Multiset) obj;
            if (multiset.size() == multiset2.size() && multiset.entrySet().size() == multiset2.entrySet().size()) {
                for (Multiset.Entry entry : multiset2.entrySet()) {
                    if (multiset.mo17621a(entry.mo17603b()) != entry.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m17909b(Multiset<?> multiset, Collection<?> collection) {
        if (collection instanceof Multiset) {
            collection = ((Multiset) collection).mo17521f();
        }
        return multiset.mo17521f().removeAll(collection);
    }

    /* renamed from: b */
    public static int m17910b(Multiset<?> multiset) {
        long j = 0;
        for (Multiset.Entry<?> entry : multiset.entrySet()) {
            j += entry.getCount();
        }
        return Ints.m17124b(j);
    }

    /* renamed from: a */
    public static <E> boolean m17915a(Multiset<E> multiset, Collection<? extends E> collection) {
        Preconditions.m19035a(multiset);
        Preconditions.m19035a(collection);
        if (collection instanceof Multiset) {
            return m17919a((Multiset) multiset, m17913a(collection));
        }
        if (collection.isEmpty()) {
            return false;
        }
        return Iterators.m18285a(multiset, collection.iterator());
    }

    /* renamed from: a */
    public static <E> boolean m17919a(Multiset<E> multiset, Multiset<? extends E> multiset2) {
        if (multiset2 instanceof AbstractMapBasedMultiset) {
            return m17920a((Multiset) multiset, (AbstractMapBasedMultiset) multiset2);
        }
        if (multiset2.isEmpty()) {
            return false;
        }
        for (Multiset.Entry<? extends E> entry : multiset2.entrySet()) {
            multiset.mo17611c(entry.mo17603b(), entry.getCount());
        }
        return true;
    }

    /* renamed from: a */
    public static <E> boolean m17920a(Multiset<E> multiset, AbstractMapBasedMultiset<? extends E> abstractMapBasedMultiset) {
        if (abstractMapBasedMultiset.isEmpty()) {
            return false;
        }
        abstractMapBasedMultiset.m18715a((Multiset<? super Object>) multiset);
        return true;
    }

    /* renamed from: a */
    public static <E> int m17917a(Multiset<E> multiset, E e, int i) {
        CollectPreconditions.m18684a(i, "count");
        int a = multiset.mo17621a(e);
        int i2 = i - a;
        if (i2 > 0) {
            multiset.mo17611c(e, i2);
        } else if (i2 < 0) {
            multiset.mo17613b(e, -i2);
        }
        return a;
    }

    /* renamed from: a */
    public static <E> boolean m17916a(Multiset<E> multiset, E e, int i, int i2) {
        CollectPreconditions.m18684a(i, "oldCount");
        CollectPreconditions.m18684a(i2, "newCount");
        if (multiset.mo17621a(e) != i) {
            return false;
        }
        multiset.mo17620a(e, i2);
        return true;
    }

    /* renamed from: a */
    public static <E> Iterator<E> m17911a(Iterator<Multiset.Entry<E>> it) {
        return new TransformedIterator<Multiset.Entry<E>, E>(it) { // from class: com.google.common.collect.Multisets.5
            @Override // com.google.common.collect.TransformedIterator
            /* renamed from: a */
            public /* bridge */ /* synthetic */ Object mo17646a(Object obj) {
                return m17906a((Multiset.Entry<Object>) obj);
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [E, java.lang.Object] */
            /* renamed from: a */
            public E m17906a(Multiset.Entry<E> entry) {
                return entry.mo17603b();
            }
        };
    }

    /* renamed from: a */
    public static <E> Iterator<E> m17921a(Multiset<E> multiset) {
        return new MultisetIteratorImpl(multiset, multiset.entrySet().iterator());
    }

    /* renamed from: a */
    public static <T> Multiset<T> m17913a(Iterable<T> iterable) {
        return (Multiset) iterable;
    }
}
