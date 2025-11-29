package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes2.dex */
public abstract class ImmutableCollection<E> extends AbstractCollection<E> implements Serializable {

    /* renamed from: a */
    public static final Object[] f24998a = new Object[0];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class ArrayBasedBuilder<E> extends Builder<E> {

        /* renamed from: a */
        public Object[] f24999a;

        /* renamed from: b */
        public int f25000b = 0;

        /* renamed from: c */
        public boolean f25001c;

        public ArrayBasedBuilder(int i) {
            CollectPreconditions.m18684a(i, "initialCapacity");
            this.f24999a = new Object[i];
        }

        /* renamed from: a */
        public final void m18429a(int i) {
            Object[] objArr = this.f24999a;
            if (objArr.length < i) {
                this.f24999a = Arrays.copyOf(objArr, Builder.m18428a(objArr.length, i));
                this.f25001c = false;
            } else if (this.f25001c) {
                this.f24999a = (Object[]) objArr.clone();
                this.f25001c = false;
            }
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        /* renamed from: a */
        public ArrayBasedBuilder<E> mo18319a(E e) {
            Preconditions.m19035a(e);
            m18429a(this.f25000b + 1);
            Object[] objArr = this.f24999a;
            int i = this.f25000b;
            this.f25000b = i + 1;
            objArr[i] = e;
            return this;
        }
    }

    /* renamed from: a */
    public int mo17729a(Object[] objArr, int i) {
        UnmodifiableIterator<E> it = iterator();
        while (it.hasNext()) {
            i++;
            objArr[i] = it.next();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object obj);

    /* renamed from: e */
    public ImmutableList<E> mo17766e() {
        return isEmpty() ? ImmutableList.m18412o() : ImmutableList.m18418a(toArray());
    }

    /* renamed from: h */
    public Object[] mo17765h() {
        return null;
    }

    /* renamed from: i */
    public int mo17764i() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public abstract UnmodifiableIterator<E> iterator();

    /* renamed from: j */
    public int mo17763j() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: m */
    public abstract boolean mo17728m();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f24998a);
    }

    /* loaded from: classes2.dex */
    public static abstract class Builder<E> {
        /* renamed from: a */
        public static int m18428a(int i, int i2) {
            if (i2 >= 0) {
                int i3 = i + (i >> 1) + 1;
                if (i3 < i2) {
                    i3 = Integer.highestOneBit(i2 - 1) << 1;
                }
                if (i3 < 0) {
                    return Integer.MAX_VALUE;
                }
                return i3;
            }
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }

        /* renamed from: a */
        public abstract Builder<E> mo18319a(E e);

        /* renamed from: a */
        public Builder<E> mo18330a(Iterable<? extends E> iterable) {
            for (E e : iterable) {
                mo18319a((Builder<E>) e);
            }
            return this;
        }

        /* renamed from: a */
        public Builder<E> mo18318a(Iterator<? extends E> it) {
            while (it.hasNext()) {
                mo18319a((Builder<E>) it.next());
            }
            return this;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        Preconditions.m19035a(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] h = mo17765h();
            if (h != null) {
                return (T[]) Platform.m17835a(h, mo17763j(), mo17764i(), tArr);
            }
            tArr = (T[]) ObjectArrays.m17885b(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        mo17729a(tArr, 0);
        return tArr;
    }
}
