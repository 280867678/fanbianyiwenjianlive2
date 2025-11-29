package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public abstract class ImmutableList<E> extends ImmutableCollection<E> implements List<E>, RandomAccess {

    /* renamed from: b */
    public static final UnmodifiableListIterator<Object> f25007b = new Itr(RegularImmutableList.f25461c, 0);

    /* loaded from: classes2.dex */
    public static final class Builder<E> extends ImmutableCollection.ArrayBasedBuilder<E> {
        public Builder() {
            this(4);
        }

        public Builder(int i) {
            super(i);
        }

        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        /* renamed from: a */
        public Builder<E> mo18319a(E e) {
            super.mo18319a((Builder<E>) e);
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        /* renamed from: a */
        public Builder<E> mo18318a(Iterator<? extends E> it) {
            super.mo18318a((Iterator) it);
            return this;
        }

        /* renamed from: a */
        public ImmutableList<E> m18411a() {
            this.f25001c = true;
            return ImmutableList.m18415b(this.f24999a, this.f25000b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class Itr<E> extends AbstractIndexedListIterator<E> {

        /* renamed from: c */
        public final ImmutableList<E> f25008c;

        public Itr(ImmutableList<E> immutableList, int i) {
            super(immutableList.size(), i);
            this.f25008c = immutableList;
        }

        @Override // com.google.common.collect.AbstractIndexedListIterator
        /* renamed from: a */
        public E mo17732a(int i) {
            return this.f25008c.get(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class ReverseImmutableList<E> extends ImmutableList<E> {

        /* renamed from: c */
        public final transient ImmutableList<E> f25009c;

        public ReverseImmutableList(ImmutableList<E> immutableList) {
            this.f25009c = immutableList;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f25009c.contains(obj);
        }

        /* renamed from: d */
        public final int m18410d(int i) {
            return (size() - 1) - i;
        }

        /* renamed from: e */
        public final int m18409e(int i) {
            return size() - i;
        }

        @Override // java.util.List
        public E get(int i) {
            Preconditions.m19038a(i, size());
            return this.f25009c.get(m18410d(i));
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(Object obj) {
            int lastIndexOf = this.f25009c.lastIndexOf(obj);
            if (lastIndexOf >= 0) {
                return m18410d(lastIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return ImmutableList.super.iterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(Object obj) {
            int indexOf = this.f25009c.indexOf(obj);
            if (indexOf >= 0) {
                return m18410d(indexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return ImmutableList.super.listIterator();
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return this.f25009c.mo17728m();
        }

        @Override // com.google.common.collect.ImmutableList
        /* renamed from: p */
        public ImmutableList<E> mo18408p() {
            return this.f25009c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f25009c.size();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return ImmutableList.super.listIterator(i);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList<E> subList(int i, int i2) {
            Preconditions.m19021b(i, i2, size());
            return this.f25009c.subList(m18409e(i2), m18409e(i)).mo18408p();
        }
    }

    /* loaded from: classes2.dex */
    static class SerializedForm implements Serializable {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class SubList extends ImmutableList<E> {

        /* renamed from: c */
        public final transient int f25010c;

        /* renamed from: d */
        public final transient int f25011d;

        public SubList(int i, int i2) {
            this.f25010c = i;
            this.f25011d = i2;
        }

        @Override // java.util.List
        public E get(int i) {
            Preconditions.m19038a(i, this.f25011d);
            return ImmutableList.this.get(i + this.f25010c);
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: h */
        public Object[] mo17765h() {
            return ImmutableList.this.mo17765h();
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: i */
        public int mo17764i() {
            return ImmutableList.this.mo17763j() + this.f25010c + this.f25011d;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return ImmutableList.super.iterator();
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: j */
        public int mo17763j() {
            return ImmutableList.this.mo17763j() + this.f25010c;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return ImmutableList.super.listIterator();
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f25011d;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return ImmutableList.super.listIterator(i);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList<E> subList(int i, int i2) {
            Preconditions.m19021b(i, i2, this.f25011d);
            ImmutableList immutableList = ImmutableList.this;
            int i3 = this.f25010c;
            return immutableList.subList(i + i3, i2 + i3);
        }
    }

    /* renamed from: a */
    public static <E> ImmutableList<E> m18425a(E e, E e2) {
        return m18416b(e, e2);
    }

    /* renamed from: b */
    public static <E> ImmutableList<E> m18417b(E e) {
        return m18416b(e);
    }

    /* renamed from: c */
    public static <E> ImmutableList<E> m18414c(E[] eArr) {
        if (eArr.length == 0) {
            return m18412o();
        }
        return m18416b((Object[]) eArr.clone());
    }

    /* renamed from: n */
    public static <E> Builder<E> m18413n() {
        return new Builder<>();
    }

    /* renamed from: o */
    public static <E> ImmutableList<E> m18412o() {
        return (ImmutableList<E>) RegularImmutableList.f25461c;
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: e */
    public final ImmutableList<E> mo17766e() {
        return this;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return Lists.m18195a(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~((i * 31) + get(i2).hashCode()));
        }
        return i;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return Lists.m18191b(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return Lists.m18188d(this, obj);
    }

    /* renamed from: p */
    public ImmutableList<E> mo18408p() {
        return size() <= 1 ? this : new ReverseImmutableList(this);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i, E e) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public static <E> ImmutableList<E> m18424a(E e, E e2, E e3) {
        return m18416b(e, e2, e3);
    }

    /* renamed from: b */
    public static <E> ImmutableList<E> m18416b(Object... objArr) {
        ObjectArrays.m17889a(objArr);
        return m18418a(objArr);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public UnmodifiableIterator<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public ImmutableList<E> subList(int i, int i2) {
        Preconditions.m19021b(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        if (i3 == 0) {
            return m18412o();
        }
        return m18427a(i, i2);
    }

    /* renamed from: a */
    public static <E> ImmutableList<E> m18423a(E e, E e2, E e3, E e4, E e5) {
        return m18416b(e, e2, e3, e4, e5);
    }

    /* renamed from: b */
    public static <E> ImmutableList<E> m18415b(Object[] objArr, int i) {
        if (i == 0) {
            return m18412o();
        }
        return new RegularImmutableList(objArr, i);
    }

    @Override // java.util.List
    public UnmodifiableListIterator<E> listIterator() {
        return listIterator(0);
    }

    /* renamed from: a */
    public static <E> ImmutableList<E> m18422a(E e, E e2, E e3, E e4, E e5, E e6) {
        return m18416b(e, e2, e3, e4, e5, e6);
    }

    @Override // java.util.List
    public UnmodifiableListIterator<E> listIterator(int i) {
        Preconditions.m19022b(i, size());
        if (isEmpty()) {
            return (UnmodifiableListIterator<E>) f25007b;
        }
        return new Itr(this, i);
    }

    /* renamed from: a */
    public static <E> ImmutableList<E> m18426a(Iterable<? extends E> iterable) {
        Preconditions.m19035a(iterable);
        if (iterable instanceof Collection) {
            return m18421a((Collection) iterable);
        }
        return m18419a(iterable.iterator());
    }

    /* renamed from: a */
    public static <E> ImmutableList<E> m18421a(Collection<? extends E> collection) {
        if (!(collection instanceof ImmutableCollection)) {
            return m18416b(collection.toArray());
        }
        ImmutableList<E> e = ((ImmutableCollection) collection).mo17766e();
        return e.mo17728m() ? m18418a(e.toArray()) : e;
    }

    /* renamed from: a */
    public static <E> ImmutableList<E> m18419a(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return m18412o();
        }
        E next = it.next();
        if (!it.hasNext()) {
            return m18417b(next);
        }
        return new Builder().mo18319a((Builder) next).mo18318a((Iterator) it).m18411a();
    }

    /* renamed from: a */
    public static <E> ImmutableList<E> m18420a(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        Preconditions.m19035a(comparator);
        Object[] c = Iterables.m18294c(iterable);
        ObjectArrays.m17889a(c);
        Arrays.sort(c, comparator);
        return m18418a(c);
    }

    /* renamed from: a */
    public static <E> ImmutableList<E> m18418a(Object[] objArr) {
        return m18415b(objArr, objArr.length);
    }

    /* renamed from: a */
    public ImmutableList<E> m18427a(int i, int i2) {
        return new SubList(i, i2 - i);
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: a */
    public int mo17729a(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }
}
