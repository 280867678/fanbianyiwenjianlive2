package tencent.p092c9;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import tencent.p092c9.ImmutableList;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.c9.p */
/* loaded from: classes.dex */
public abstract class ImmutableCollection<E> extends AbstractCollection<E> implements Serializable {

    /* renamed from: a */
    public static final Object[] f6739a = new Object[0];

    /* compiled from: ImmutableCollection.java */
    /* renamed from: tencent.c9.p$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1318a<E> extends AbstractC1319b<E> {

        /* renamed from: a */
        public Object[] f6740a;

        /* renamed from: b */
        public int f6741b = 0;

        /* renamed from: c */
        public boolean f6742c;

        public AbstractC1318a(int i) {
            AnimatorSetCompat.m2334k(i, "initialCapacity");
            this.f6740a = new Object[i];
        }
    }

    /* compiled from: ImmutableCollection.java */
    /* renamed from: tencent.c9.p$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1319b<E> {
        /* renamed from: a */
        public static int m9432a(int i, int i2) {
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
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean add(E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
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
    public abstract boolean contains(@NullableDecl Object obj);

    /* renamed from: f */
    public ImmutableList<E> mo9396f() {
        if (!isEmpty()) {
            return ImmutableList.m9430o(toArray());
        }
        AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
        return (ImmutableList<E>) RegularImmutableList.f6711e;
    }

    @CanIgnoreReturnValue
    /* renamed from: g */
    public int mo9390g(Object[] objArr, int i) {
        UnmodifiableIterator<E> m = iterator();
        while (m.hasNext()) {
            i++;
            objArr[i] = m.next();
        }
        return i;
    }

    /* renamed from: h */
    public Object[] mo9419h() {
        return null;
    }

    /* renamed from: i */
    public int mo9418i() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: j */
    public int mo9417j() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: l */
    public abstract boolean mo9389l();

    /* renamed from: m */
    public abstract UnmodifiableIterator<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f6739a);
    }

    public Object writeReplace() {
        return new ImmutableList.C1322c(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final <T> T[] toArray(T[] tArr) {
        Objects.requireNonNull(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] h = mo9419h();
            if (h != null) {
                return (T[]) Arrays.copyOfRange(h, mo9417j(), mo9418i(), tArr.getClass());
            }
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        mo9390g(tArr, 0);
        return tArr;
    }
}
