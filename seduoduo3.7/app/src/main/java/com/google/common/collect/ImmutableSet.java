package com.google.common.collect;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.lody.virtual.remote.InstalledAppInfo;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* loaded from: classes2.dex */
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {

    /* renamed from: b */
    public transient ImmutableList<E> f25074b;

    /* loaded from: classes2.dex */
    private static class SerializedForm implements Serializable {
    }

    /* renamed from: b */
    public static <E> ImmutableSet<E> m18359b(E e) {
        return new SingletonImmutableSet(e);
    }

    /* renamed from: b */
    public static boolean m18361b(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    @VisibleForTesting
    /* renamed from: d */
    public static int m18358d(int i) {
        int max = Math.max(i, 2);
        boolean z = true;
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1) << 1;
            while (highestOneBit * 0.7d < max) {
                highestOneBit <<= 1;
            }
            return highestOneBit;
        }
        if (max >= 1073741824) {
            z = false;
        }
        Preconditions.m19031a(z, "collection too large");
        return InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
    }

    /* renamed from: n */
    public static <E> Builder<E> m18357n() {
        return new Builder<>();
    }

    /* renamed from: q */
    public static <E> ImmutableSet<E> m18356q() {
        return RegularImmutableSet.f25481c;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: e */
    public ImmutableList<E> mo17766e() {
        ImmutableList<E> immutableList = this.f25074b;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> o = mo17727o();
        this.f25074b = o;
        return o;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableSet) || !mo17726p() || !((ImmutableSet) obj).mo17726p() || hashCode() == obj.hashCode()) {
            return Sets.m17744a(this, obj);
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return Sets.m17746a((Set<?>) this);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    /* renamed from: o */
    public ImmutableList<E> mo17727o() {
        return ImmutableList.m18418a(toArray());
    }

    /* renamed from: p */
    public boolean mo17726p() {
        return false;
    }

    /* loaded from: classes2.dex */
    public static class Builder<E> extends ImmutableCollection.ArrayBasedBuilder<E> {
        @VisibleForTesting

        /* renamed from: d */
        public Object[] f25075d;

        /* renamed from: e */
        public int f25076e;

        public Builder() {
            super(4);
        }

        /* renamed from: b */
        public final void m18355b(E e) {
            int length = this.f25075d.length - 1;
            int hashCode = e.hashCode();
            int a = Hashing.m18434a(hashCode);
            while (true) {
                int i = a & length;
                Object[] objArr = this.f25075d;
                Object obj = objArr[i];
                if (obj == null) {
                    objArr[i] = e;
                    this.f25076e += hashCode;
                    super.mo18319a((Builder<E>) e);
                    return;
                } else if (!obj.equals(e)) {
                    a = i + 1;
                } else {
                    return;
                }
            }
        }

        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        /* renamed from: a */
        public Builder<E> mo18319a(E e) {
            Preconditions.m19035a(e);
            if (this.f25075d == null || ImmutableSet.m18358d(this.f25000b) > this.f25075d.length) {
                this.f25075d = null;
                super.mo18319a((Builder<E>) e);
                return this;
            }
            m18355b(e);
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        /* renamed from: a */
        public Builder<E> mo18318a(Iterator<? extends E> it) {
            Preconditions.m19035a(it);
            while (it.hasNext()) {
                mo18319a((Builder<E>) it.next());
            }
            return this;
        }

        /* renamed from: a */
        public ImmutableSet<E> mo18320a() {
            ImmutableSet<E> immutableSet;
            int i = this.f25000b;
            if (i == 0) {
                return ImmutableSet.m18356q();
            }
            if (i == 1) {
                return ImmutableSet.m18359b(this.f24999a[0]);
            }
            if (this.f25075d == null || ImmutableSet.m18358d(i) != this.f25075d.length) {
                immutableSet = ImmutableSet.m18360b(this.f25000b, this.f24999a);
                this.f25000b = immutableSet.size();
            } else {
                Object[] copyOf = ImmutableSet.m18361b(this.f25000b, this.f24999a.length) ? Arrays.copyOf(this.f24999a, this.f25000b) : this.f24999a;
                int i2 = this.f25076e;
                Object[] objArr = this.f25075d;
                immutableSet = new RegularImmutableSet<>(copyOf, i2, objArr, objArr.length - 1, this.f25000b);
            }
            this.f25001c = true;
            this.f25075d = null;
            return immutableSet;
        }
    }

    /* renamed from: b */
    public static <E> ImmutableSet<E> m18360b(int i, Object... objArr) {
        if (i == 0) {
            return m18356q();
        }
        if (i == 1) {
            return m18359b(objArr[0]);
        }
        int d = m18358d(i);
        Object[] objArr2 = new Object[d];
        int i2 = d - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj = objArr[i5];
            ObjectArrays.m17892a(obj, i5);
            int hashCode = obj.hashCode();
            int a = Hashing.m18434a(hashCode);
            while (true) {
                int i6 = a & i2;
                Object obj2 = objArr2[i6];
                if (obj2 == null) {
                    i4++;
                    objArr[i4] = obj;
                    objArr2[i6] = obj;
                    i3 += hashCode;
                    break;
                } else if (obj2.equals(obj)) {
                    break;
                } else {
                    a++;
                }
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            return new SingletonImmutableSet(objArr[0], i3);
        }
        if (m18358d(i4) < d / 2) {
            return m18360b(i4, objArr);
        }
        if (m18361b(i4, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new RegularImmutableSet(objArr, i3, objArr2, i2, i4);
    }

    /* renamed from: a */
    public static <E> ImmutableSet<E> m18366a(E e, E e2) {
        return m18360b(2, e, e2);
    }

    /* renamed from: a */
    public static <E> ImmutableSet<E> m18365a(E e, E e2, E e3) {
        return m18360b(3, e, e2, e3);
    }

    /* renamed from: a */
    public static <E> ImmutableSet<E> m18364a(Collection<? extends E> collection) {
        if ((collection instanceof ImmutableSet) && !(collection instanceof SortedSet)) {
            ImmutableSet<E> immutableSet = (ImmutableSet) collection;
            if (!immutableSet.mo17728m()) {
                return immutableSet;
            }
        }
        Object[] array = collection.toArray();
        return m18360b(array.length, array);
    }

    /* renamed from: a */
    public static <E> ImmutableSet<E> m18367a(Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return m18364a((Collection) iterable);
        }
        return m18363a(iterable.iterator());
    }

    /* renamed from: a */
    public static <E> ImmutableSet<E> m18363a(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return m18356q();
        }
        E next = it.next();
        if (!it.hasNext()) {
            return m18359b(next);
        }
        return new Builder().mo18319a((Builder) next).mo18318a((Iterator) it).mo18320a();
    }

    /* renamed from: a */
    public static <E> ImmutableSet<E> m18362a(E[] eArr) {
        int length = eArr.length;
        if (length == 0) {
            return m18356q();
        }
        if (length != 1) {
            return m18360b(eArr.length, (Object[]) eArr.clone());
        }
        return m18359b(eArr[0]);
    }
}
