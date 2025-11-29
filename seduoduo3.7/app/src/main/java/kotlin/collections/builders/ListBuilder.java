package kotlin.collections.builders;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.collections.AbstractList;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArrayDeque;
import kotlin.collections._ArraysJvm;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ListBuilder.kt */
/* loaded from: classes.dex */
public final class ListBuilder<E> extends AbstractMutableList<E> implements List<E>, RandomAccess, KMutableList {

    /* renamed from: a */
    public E[] f40350a;

    /* renamed from: b */
    public int f40351b;

    /* renamed from: c */
    public int f40352c;

    /* renamed from: d */
    public boolean f40353d;

    /* renamed from: e */
    public final ListBuilder<E> f40354e;

    /* renamed from: f */
    public final ListBuilder<E> f40355f;

    /* compiled from: ListBuilder.kt */
    /* loaded from: classes.dex */
    private static final class Itr<E> implements ListIterator<E>, KMutableListIterator {

        /* renamed from: a */
        public final ListBuilder<E> f40356a;

        /* renamed from: b */
        public int f40357b;

        /* renamed from: c */
        public int f40358c = -1;

        public Itr(@NotNull ListBuilder<E> list, int i) {
            Intrinsics.m3923c(list, "list");
            this.f40356a = list;
            this.f40357b = i;
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            ListBuilder<E> listBuilder = this.f40356a;
            int i = this.f40357b;
            this.f40357b = i + 1;
            listBuilder.add(i, e);
            this.f40358c = -1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f40357b < this.f40356a.f40352c;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f40357b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            if (this.f40357b < this.f40356a.f40352c) {
                int i = this.f40357b;
                this.f40357b = i + 1;
                this.f40358c = i;
                return (E) this.f40356a.f40350a[this.f40356a.f40351b + this.f40358c];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f40357b;
        }

        @Override // java.util.ListIterator
        public E previous() {
            int i = this.f40357b;
            if (i > 0) {
                this.f40357b = i - 1;
                this.f40358c = this.f40357b;
                return (E) this.f40356a.f40350a[this.f40356a.f40351b + this.f40358c];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f40357b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            if (this.f40358c != -1) {
                this.f40356a.remove(this.f40358c);
                this.f40357b = this.f40358c;
                this.f40358c = -1;
                return;
            }
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            if (this.f40358c != -1) {
                this.f40356a.set(this.f40358c, e);
                return;
            }
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
    }

    public ListBuilder(E[] eArr, int i, int i2, boolean z, ListBuilder<E> listBuilder, ListBuilder<E> listBuilder2) {
        this.f40350a = eArr;
        this.f40351b = i;
        this.f40352c = i2;
        this.f40353d = z;
        this.f40354e = listBuilder;
        this.f40355f = listBuilder2;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e) {
        m4118e();
        m4126a(this.f40351b + this.f40352c, (int) e);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@NotNull Collection<? extends E> elements) {
        Intrinsics.m3923c(elements, "elements");
        m4118e();
        int size = elements.size();
        m4125a(this.f40351b + this.f40352c, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m4118e();
        m4122b(this.f40351b, this.f40352c);
    }

    @Override // kotlin.collections.AbstractMutableList
    /* renamed from: d */
    public E mo4119d(int i) {
        m4118e();
        AbstractList.f40252a.m4314a(i, this.f40352c);
        return m4115g(this.f40351b + i);
    }

    /* renamed from: e */
    public final void m4117e(int i) {
        if (this.f40354e == null) {
            E[] eArr = this.f40350a;
            if (i > eArr.length) {
                this.f40350a = (E[]) ListBuilderKt.m4113a(this.f40350a, ArrayDeque.f40266b.m4277a(eArr.length, i));
                return;
            }
            return;
        }
        throw new IllegalStateException();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(@Nullable Object obj) {
        return obj == this || ((obj instanceof List) && m4124a((List) obj));
    }

    /* renamed from: f */
    public final void m4116f(int i) {
        m4117e(this.f40352c + i);
    }

    /* renamed from: g */
    public final E m4115g(int i) {
        ListBuilder<E> listBuilder = this.f40354e;
        if (listBuilder != null) {
            this.f40352c--;
            return listBuilder.m4115g(i);
        }
        E[] eArr = this.f40350a;
        E e = eArr[i];
        _ArraysJvm.m4270a(eArr, eArr, i, i + 1, this.f40351b + this.f40352c);
        ListBuilderKt.m4110b(this.f40350a, (this.f40351b + this.f40352c) - 1);
        this.f40352c--;
        return e;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        AbstractList.f40252a.m4314a(i, this.f40352c);
        return this.f40350a[this.f40351b + i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int d;
        d = ListBuilderKt.m4106d(this.f40350a, this.f40351b, this.f40352c);
        return d;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i = 0; i < this.f40352c; i++) {
            if (Intrinsics.m3933a(this.f40350a[this.f40351b + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f40352c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<E> iterator() {
        return new Itr(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i = this.f40352c - 1; i >= 0; i--) {
            if (Intrinsics.m3933a(this.f40350a[this.f40351b + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator() {
        return new Itr(this, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m4118e();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            remove(indexOf);
        }
        return indexOf >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.m3923c(elements, "elements");
        m4118e();
        return m4127a(this.f40351b, this.f40352c, elements, false) > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.m3923c(elements, "elements");
        m4118e();
        return m4127a(this.f40351b, this.f40352c, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i, E e) {
        m4118e();
        AbstractList.f40252a.m4314a(i, this.f40352c);
        E[] eArr = this.f40350a;
        int i2 = this.f40351b;
        E e2 = eArr[i2 + i];
        eArr[i2 + i] = e;
        return e2;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public List<E> subList(int i, int i2) {
        AbstractList.f40252a.m4313a(i, i2, this.f40352c);
        E[] eArr = this.f40350a;
        int i3 = this.f40351b + i;
        int i4 = i2 - i;
        boolean z = this.f40353d;
        ListBuilder<E> listBuilder = this.f40355f;
        return new ListBuilder(eArr, i3, i4, z, this, listBuilder != null ? listBuilder : this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] destination) {
        Intrinsics.m3923c(destination, "destination");
        int length = destination.length;
        int i = this.f40352c;
        if (length < i) {
            E[] eArr = this.f40350a;
            int i2 = this.f40351b;
            T[] tArr = (T[]) Arrays.copyOfRange(eArr, i2, i + i2, destination.getClass());
            Intrinsics.m3926b(tArr, "java.util.Arrays.copyOfR…h, destination.javaClass)");
            return tArr;
        }
        E[] eArr2 = this.f40350a;
        if (eArr2 != null) {
            int i3 = this.f40351b;
            _ArraysJvm.m4270a(eArr2, destination, 0, i3, i + i3);
            int length2 = destination.length;
            int i4 = this.f40352c;
            if (length2 > i4) {
                destination[i4] = null;
            }
            return destination;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Override // java.util.AbstractCollection
    @NotNull
    public String toString() {
        String e;
        e = ListBuilderKt.m4105e(this.f40350a, this.f40351b, this.f40352c);
        return e;
    }

    public ListBuilder() {
        this(10);
    }

    @Override // kotlin.collections.AbstractMutableList
    /* renamed from: a */
    public int mo4129a() {
        return this.f40352c;
    }

    /* renamed from: b */
    public final void m4122b(int i, int i2) {
        ListBuilder<E> listBuilder = this.f40354e;
        if (listBuilder != null) {
            listBuilder.m4122b(i, i2);
        } else {
            E[] eArr = this.f40350a;
            _ArraysJvm.m4270a(eArr, eArr, i, i + i2, this.f40352c);
            E[] eArr2 = this.f40350a;
            int i3 = this.f40352c;
            ListBuilderKt.m4107c(eArr2, i3 - i2, i3);
        }
        this.f40352c -= i2;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator(int i) {
        AbstractList.f40252a.m4310b(i, this.f40352c);
        return new Itr(this, i);
    }

    public ListBuilder(int i) {
        this(ListBuilderKt.m4114a(i), 0, 0, false, null, null);
    }

    /* renamed from: a */
    public final boolean m4124a(List<?> list) {
        boolean b;
        b = ListBuilderKt.m4108b(this.f40350a, this.f40351b, this.f40352c, list);
        return b;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, E e) {
        m4118e();
        AbstractList.f40252a.m4310b(i, this.f40352c);
        m4126a(this.f40351b + i, (int) e);
    }

    /* renamed from: a */
    public final void m4128a(int i, int i2) {
        m4116f(i2);
        E[] eArr = this.f40350a;
        _ArraysJvm.m4270a(eArr, eArr, i + i2, i, this.f40351b + this.f40352c);
        this.f40352c += i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, @NotNull Collection<? extends E> elements) {
        Intrinsics.m3923c(elements, "elements");
        m4118e();
        AbstractList.f40252a.m4310b(i, this.f40352c);
        int size = elements.size();
        m4125a(this.f40351b + i, elements, size);
        return size > 0;
    }

    /* renamed from: e */
    public final void m4118e() {
        ListBuilder<E> listBuilder;
        if (this.f40353d || ((listBuilder = this.f40355f) != null && listBuilder.f40353d)) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: a */
    public final void m4126a(int i, E e) {
        ListBuilder<E> listBuilder = this.f40354e;
        if (listBuilder != null) {
            listBuilder.m4126a(i, (int) e);
            this.f40350a = this.f40354e.f40350a;
            this.f40352c++;
            return;
        }
        m4128a(i, 1);
        this.f40350a[i] = e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public Object[] toArray() {
        E[] eArr = this.f40350a;
        int i = this.f40351b;
        Object[] a = _ArraysJvm.m4272a(eArr, i, this.f40352c + i);
        if (a != null) {
            return a;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
    }

    /* renamed from: a */
    public final void m4125a(int i, Collection<? extends E> collection, int i2) {
        ListBuilder<E> listBuilder = this.f40354e;
        if (listBuilder != null) {
            listBuilder.m4125a(i, collection, i2);
            this.f40350a = this.f40354e.f40350a;
            this.f40352c += i2;
            return;
        }
        m4128a(i, i2);
        Iterator<? extends E> it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.f40350a[i + i3] = it.next();
        }
    }

    /* renamed from: a */
    public final int m4127a(int i, int i2, Collection<? extends E> collection, boolean z) {
        ListBuilder<E> listBuilder = this.f40354e;
        if (listBuilder != null) {
            int a = listBuilder.m4127a(i, i2, collection, z);
            this.f40352c -= a;
            return a;
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i + i3;
            if (collection.contains(this.f40350a[i5]) == z) {
                E[] eArr = this.f40350a;
                i4++;
                i3++;
                eArr[i4 + i] = eArr[i5];
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        E[] eArr2 = this.f40350a;
        _ArraysJvm.m4270a(eArr2, eArr2, i + i4, i2 + i, this.f40352c);
        E[] eArr3 = this.f40350a;
        int i7 = this.f40352c;
        ListBuilderKt.m4107c(eArr3, i7 - i6, i7);
        this.f40352c -= i6;
        return i6;
    }
}
