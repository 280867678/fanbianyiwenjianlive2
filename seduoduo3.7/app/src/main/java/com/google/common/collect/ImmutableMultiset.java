package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.Multiset;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements Multiset<E> {

    /* renamed from: b */
    public transient ImmutableList<E> f25043b;

    /* renamed from: c */
    public transient ImmutableSet<Multiset.Entry<E>> f25044c;

    /* loaded from: classes2.dex */
    public static class Builder<E> extends ImmutableCollection.Builder<E> {

        /* renamed from: a */
        public ObjectCountHashMap<E> f25048a;

        /* renamed from: b */
        public boolean f25049b;

        /* renamed from: c */
        public boolean f25050c;

        public Builder() {
            this(4);
        }

        /* renamed from: b */
        public static <T> ObjectCountHashMap<T> m18383b(Iterable<T> iterable) {
            if (iterable instanceof RegularImmutableMultiset) {
                return (ObjectCountHashMap<E>) ((RegularImmutableMultiset) iterable).f25478e;
            }
            if (iterable instanceof AbstractMapBasedMultiset) {
                return (ObjectCountHashMap<E>) ((AbstractMapBasedMultiset) iterable).f24796c;
            }
            return null;
        }

        public Builder(int i) {
            this.f25049b = false;
            this.f25050c = false;
            this.f25048a = ObjectCountHashMap.m17884a(i);
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        /* renamed from: a */
        public Builder<E> mo18319a(E e) {
            return mo18329a((Builder<E>) e, 1);
        }

        /* renamed from: a */
        public Builder<E> mo18329a(E e, int i) {
            if (i == 0) {
                return this;
            }
            if (this.f25049b) {
                this.f25048a = new ObjectCountHashMap<>((ObjectCountHashMap<? extends E>) this.f25048a);
                this.f25050c = false;
            }
            this.f25049b = false;
            Preconditions.m19035a(e);
            ObjectCountHashMap<E> objectCountHashMap = this.f25048a;
            objectCountHashMap.m17880a((ObjectCountHashMap<E>) e, i + objectCountHashMap.m17881a(e));
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableCollection.Builder
        /* renamed from: a */
        public Builder<E> mo18330a(Iterable<? extends E> iterable) {
            if (iterable instanceof Multiset) {
                Multiset a = Multisets.m17913a(iterable);
                ObjectCountHashMap b = m18383b(a);
                if (b != null) {
                    ObjectCountHashMap<E> objectCountHashMap = this.f25048a;
                    objectCountHashMap.m17878b(Math.max(objectCountHashMap.m17869e(), b.m17869e()));
                    for (int c = b.mo17857c(); c >= 0; c = b.mo17852i(c)) {
                        mo18329a((Builder<E>) b.m17870d(c), b.m17868e(c));
                    }
                } else {
                    Set<Multiset.Entry<E>> entrySet = a.entrySet();
                    ObjectCountHashMap<E> objectCountHashMap2 = this.f25048a;
                    objectCountHashMap2.m17878b(Math.max(objectCountHashMap2.m17869e(), entrySet.size()));
                    for (Multiset.Entry<E> entry : a.entrySet()) {
                        mo18329a((Builder<E>) entry.mo17603b(), entry.getCount());
                    }
                }
            } else {
                super.mo18330a((Iterable) iterable);
            }
            return this;
        }

        /* renamed from: a */
        public ImmutableMultiset<E> mo18331a() {
            if (this.f25048a.m17869e() == 0) {
                return ImmutableMultiset.m18384o();
            }
            if (this.f25050c) {
                this.f25048a = new ObjectCountHashMap<>((ObjectCountHashMap<? extends E>) this.f25048a);
                this.f25050c = false;
            }
            this.f25049b = true;
            return new RegularImmutableMultiset(this.f25048a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class EntrySet extends IndexedImmutableSet<Multiset.Entry<E>> {
        public EntrySet() {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Multiset.Entry)) {
                return false;
            }
            Multiset.Entry entry = (Multiset.Entry) obj;
            return entry.getCount() > 0 && ImmutableMultiset.this.mo17621a(entry.mo17603b()) == entry.getCount();
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return ImmutableMultiset.this.mo17728m();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ImmutableMultiset.this.mo17521f().size();
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        public Multiset.Entry<E> get(int i) {
            return ImmutableMultiset.this.mo17775d(i);
        }
    }

    @GwtIncompatible
    /* loaded from: classes2.dex */
    static class EntrySetSerializedForm<E> implements Serializable {
    }

    /* renamed from: a */
    public static <E> ImmutableMultiset<E> m18386a(Iterable<? extends E> iterable) {
        if (iterable instanceof ImmutableMultiset) {
            ImmutableMultiset<E> immutableMultiset = (ImmutableMultiset) iterable;
            if (!immutableMultiset.mo17728m()) {
                return immutableMultiset;
            }
        }
        Builder builder = new Builder(Multisets.m17908b(iterable));
        builder.mo18330a((Iterable) iterable);
        return builder.mo18331a();
    }

    /* renamed from: o */
    public static <E> ImmutableMultiset<E> m18384o() {
        return RegularImmutableMultiset.f25477d;
    }

    @Override // com.google.common.collect.Multiset
    @Deprecated
    /* renamed from: b */
    public final int mo17613b(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multiset
    @Deprecated
    /* renamed from: c */
    public final int mo17611c(E e, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return mo17621a(obj) > 0;
    }

    /* renamed from: d */
    public abstract Multiset.Entry<E> mo17775d(int i);

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: e */
    public ImmutableList<E> mo17766e() {
        ImmutableList<E> immutableList = this.f25043b;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> e = super.mo17766e();
        this.f25043b = e;
        return e;
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public boolean equals(Object obj) {
        return Multisets.m17918a(this, obj);
    }

    /* renamed from: f */
    public abstract ImmutableSet<E> mo17521f();

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public int hashCode() {
        return Sets.m17746a((Set<?>) entrySet());
    }

    /* renamed from: n */
    public final ImmutableSet<Multiset.Entry<E>> m18385n() {
        return isEmpty() ? ImmutableSet.m18356q() : new EntrySet();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.Multiset
    public ImmutableSet<Multiset.Entry<E>> entrySet() {
        ImmutableSet<Multiset.Entry<E>> immutableSet = this.f25044c;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<Multiset.Entry<E>> n = m18385n();
        this.f25044c = n;
        return n;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public UnmodifiableIterator<E> iterator() {
        final UnmodifiableIterator<Multiset.Entry<E>> it = entrySet().iterator();
        return new UnmodifiableIterator<E>() { // from class: com.google.common.collect.ImmutableMultiset.1

            /* renamed from: a */
            public int f25045a;

            /* renamed from: b */
            public E f25046b;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f25045a > 0 || it.hasNext();
            }

            @Override // java.util.Iterator
            public E next() {
                if (this.f25045a <= 0) {
                    Multiset.Entry entry = (Multiset.Entry) it.next();
                    this.f25046b = (E) entry.mo17603b();
                    this.f25045a = entry.getCount();
                }
                this.f25045a--;
                return this.f25046b;
            }
        };
    }

    @Override // com.google.common.collect.Multiset
    @Deprecated
    /* renamed from: a */
    public final int mo17620a(E e, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multiset
    @Deprecated
    /* renamed from: a */
    public final boolean mo17619a(E e, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    @GwtIncompatible
    /* renamed from: a */
    public int mo17729a(Object[] objArr, int i) {
        UnmodifiableIterator<Multiset.Entry<E>> it = entrySet().iterator();
        while (it.hasNext()) {
            Multiset.Entry<E> next = it.next();
            Arrays.fill(objArr, i, next.getCount() + i, next.mo17603b());
            i += next.getCount();
        }
        return i;
    }
}
