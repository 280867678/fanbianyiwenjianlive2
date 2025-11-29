package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.Multiset;
import com.google.common.math.IntMath;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

@GwtIncompatible
/* loaded from: classes2.dex */
public abstract class ImmutableSortedMultiset<E> extends ImmutableSortedMultisetFauxverideShim<E> implements SortedMultiset<E> {

    /* renamed from: d */
    public transient ImmutableSortedMultiset<E> f25090d;

    /* loaded from: classes2.dex */
    private static final class SerializedForm<E> implements Serializable {
    }

    /* renamed from: a */
    public abstract ImmutableSortedMultiset<E> mo17524a(E e, BoundType boundType);

    /* renamed from: b */
    public abstract ImmutableSortedMultiset<E> mo17522b(E e, BoundType boundType);

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public final Comparator<? super E> comparator() {
        return mo17521f().comparator();
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.Multiset
    /* renamed from: f */
    public abstract ImmutableSortedSet<E> mo17521f();

    @Override // com.google.common.collect.SortedMultiset
    @Deprecated
    public final Multiset.Entry<E> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.SortedMultiset
    @Deprecated
    public final Multiset.Entry<E> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: g */
    public ImmutableSortedMultiset<E> mo17520g() {
        ImmutableSortedMultiset<E> immutableSortedMultiset = this.f25090d;
        if (immutableSortedMultiset == null) {
            immutableSortedMultiset = isEmpty() ? m18332a((Comparator) Ordering.m17846a(comparator()).mo17753f()) : new DescendingImmutableSortedMultiset<>(this);
            this.f25090d = immutableSortedMultiset;
        }
        return immutableSortedMultiset;
    }

    /* renamed from: a */
    public static <E> ImmutableSortedMultiset<E> m18332a(Comparator<? super E> comparator) {
        if (Ordering.m17845b().equals(comparator)) {
            return (ImmutableSortedMultiset<E>) RegularImmutableSortedMultiset.f25488f;
        }
        return new RegularImmutableSortedMultiset(comparator);
    }

    /* loaded from: classes2.dex */
    public static class Builder<E> extends ImmutableMultiset.Builder<E> {

        /* renamed from: d */
        public final Comparator<? super E> f25091d;
        @VisibleForTesting

        /* renamed from: e */
        public E[] f25092e;

        /* renamed from: f */
        public int[] f25093f;

        /* renamed from: g */
        public int f25094g;

        /* renamed from: h */
        public boolean f25095h;

        /* renamed from: b */
        public final void m18327b() {
            m18328a(false);
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = this.f25094g;
                if (i < i3) {
                    int[] iArr = this.f25093f;
                    if (iArr[i] > 0) {
                        E[] eArr = this.f25092e;
                        eArr[i2] = eArr[i];
                        iArr[i2] = iArr[i];
                        i2++;
                    }
                    i++;
                } else {
                    Arrays.fill(this.f25092e, i2, i3, (Object) null);
                    Arrays.fill(this.f25093f, i2, this.f25094g, 0);
                    this.f25094g = i2;
                    return;
                }
            }
        }

        /* renamed from: c */
        public final void m18326c() {
            int i = this.f25094g;
            E[] eArr = this.f25092e;
            if (i == eArr.length) {
                m18328a(true);
            } else if (this.f25095h) {
                this.f25092e = (E[]) Arrays.copyOf(eArr, eArr.length);
            }
            this.f25095h = false;
        }

        /* renamed from: a */
        public final void m18328a(boolean z) {
            int i = this.f25094g;
            if (i != 0) {
                E[] eArr = (E[]) Arrays.copyOf(this.f25092e, i);
                Arrays.sort(eArr, this.f25091d);
                int i2 = 1;
                for (int i3 = 1; i3 < eArr.length; i3++) {
                    if (this.f25091d.compare((Object) eArr[i2 - 1], (Object) eArr[i3]) < 0) {
                        eArr[i2] = eArr[i3];
                        i2++;
                    }
                }
                Arrays.fill(eArr, i2, this.f25094g, (Object) null);
                if (z) {
                    int i4 = i2 * 4;
                    int i5 = this.f25094g;
                    if (i4 > i5 * 3) {
                        eArr = (E[]) Arrays.copyOf(eArr, IntMath.m17235e(i5, (i5 / 2) + 1));
                    }
                }
                int[] iArr = new int[eArr.length];
                for (int i6 = 0; i6 < this.f25094g; i6++) {
                    int binarySearch = Arrays.binarySearch(eArr, 0, i2, this.f25092e[i6], this.f25091d);
                    int[] iArr2 = this.f25093f;
                    if (iArr2[i6] >= 0) {
                        iArr[binarySearch] = iArr[binarySearch] + iArr2[i6];
                    } else {
                        iArr[binarySearch] = ~iArr2[i6];
                    }
                }
                this.f25092e = eArr;
                this.f25093f = iArr;
                this.f25094g = i2;
            }
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder, com.google.common.collect.ImmutableCollection.Builder
        /* renamed from: a */
        public Builder<E> mo18319a(E e) {
            return mo18329a((Builder<E>) e, 1);
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder
        /* renamed from: a */
        public Builder<E> mo18329a(E e, int i) {
            Preconditions.m19035a(e);
            CollectPreconditions.m18684a(i, "occurrences");
            if (i == 0) {
                return this;
            }
            m18326c();
            E[] eArr = this.f25092e;
            int i2 = this.f25094g;
            eArr[i2] = e;
            this.f25093f[i2] = i;
            this.f25094g = i2 + 1;
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder, com.google.common.collect.ImmutableCollection.Builder
        /* renamed from: a */
        public Builder<E> mo18330a(Iterable<? extends E> iterable) {
            if (iterable instanceof Multiset) {
                for (Multiset.Entry<E> entry : ((Multiset) iterable).entrySet()) {
                    mo18329a((Builder<E>) entry.mo17603b(), entry.getCount());
                }
            } else {
                for (E e : iterable) {
                    mo18319a((Builder<E>) e);
                }
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder
        /* renamed from: a */
        public ImmutableSortedMultiset<E> mo18331a() {
            m18327b();
            int i = this.f25094g;
            if (i == 0) {
                return ImmutableSortedMultiset.m18332a((Comparator) this.f25091d);
            }
            RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) ImmutableSortedSet.m18324a(this.f25091d, i, this.f25092e);
            long[] jArr = new long[this.f25094g + 1];
            int i2 = 0;
            while (true) {
                int i3 = this.f25094g;
                if (i2 < i3) {
                    int i4 = i2 + 1;
                    jArr[i4] = jArr[i2] + this.f25093f[i2];
                    i2 = i4;
                } else {
                    this.f25095h = true;
                    return new RegularImmutableSortedMultiset(regularImmutableSortedSet, jArr, 0, i3);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: a */
    public ImmutableSortedMultiset<E> mo17523a(E e, BoundType boundType, E e2, BoundType boundType2) {
        Preconditions.m19024a(comparator().compare(e, e2) <= 0, "Expected lowerBound <= upperBound but %s > %s", e, e2);
        return mo17522b((ImmutableSortedMultiset<E>) e, boundType).mo17524a((ImmutableSortedMultiset<E>) e2, boundType2);
    }
}
