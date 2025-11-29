package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges._Ranges;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayDeque.kt */
/* loaded from: classes.dex */
public final class ArrayDeque<E> extends AbstractMutableList<E> {

    /* renamed from: c */
    public int f40267c;

    /* renamed from: d */
    public Object[] f40268d = f40265a;

    /* renamed from: e */
    public int f40269e;
    @NotNull

    /* renamed from: b */
    public static final Companion f40266b = new Companion(null);

    /* renamed from: a */
    public static final Object[] f40265a = new Object[0];

    /* compiled from: ArrayDeque.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        /* renamed from: a */
        public final int m4277a(int i, int i2) {
            int i3 = i + (i >> 1);
            if (i3 - i2 < 0) {
                i3 = i2;
            }
            return i3 - 2147483639 > 0 ? i2 > 2147483639 ? Integer.MAX_VALUE : 2147483639 : i3;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e) {
        addLast(e);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@NotNull Collection<? extends E> elements) {
        Intrinsics.m3923c(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        m4281g(size() + elements.size());
        m4290a(m4278j(this.f40267c + size()), elements);
        return true;
    }

    public final void addFirst(E e) {
        m4281g(size() + 1);
        this.f40267c = m4282f(this.f40267c);
        this.f40268d[this.f40267c] = e;
        this.f40269e = size() + 1;
    }

    public final void addLast(E e) {
        m4281g(size() + 1);
        this.f40268d[m4278j(this.f40267c + size())] = e;
        this.f40269e = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int j = m4278j(this.f40267c + size());
        int i = this.f40267c;
        if (i < j) {
            _ArraysJvm.m4271a(this.f40268d, (Object) null, i, j);
        } else if (!isEmpty()) {
            Object[] objArr = this.f40268d;
            _ArraysJvm.m4271a(objArr, (Object) null, this.f40267c, objArr.length);
            _ArraysJvm.m4271a(this.f40268d, (Object) null, 0, j);
        }
        this.f40267c = 0;
        this.f40269e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* renamed from: e */
    public final void m4283e(int i) {
        Object[] objArr = new Object[i];
        Object[] objArr2 = this.f40268d;
        _ArraysJvm.m4270a(objArr2, objArr, 0, this.f40267c, objArr2.length);
        Object[] objArr3 = this.f40268d;
        int length = objArr3.length;
        int i2 = this.f40267c;
        _ArraysJvm.m4270a(objArr3, objArr, length - i2, 0, i2);
        this.f40267c = 0;
        this.f40268d = objArr;
    }

    /* renamed from: f */
    public final int m4282f(int i) {
        return i == 0 ? _Arrays.m4229b(this.f40268d) : i - 1;
    }

    /* renamed from: g */
    public final void m4281g(int i) {
        if (i >= 0) {
            Object[] objArr = this.f40268d;
            if (i > objArr.length) {
                if (objArr == f40265a) {
                    this.f40268d = new Object[_Ranges.m3845a(i, 10)];
                } else {
                    m4283e(f40266b.m4277a(objArr.length, i));
                }
            }
        } else {
            throw new IllegalStateException("Deque is too big.");
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        AbstractList.f40252a.m4314a(i, size());
        return (E) this.f40268d[m4278j(this.f40267c + i)];
    }

    /* renamed from: h */
    public final int m4280h(int i) {
        if (i == _Arrays.m4229b(this.f40268d)) {
            return 0;
        }
        return i + 1;
    }

    /* renamed from: i */
    public final int m4279i(int i) {
        return i < 0 ? i + this.f40268d.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i;
        int j = m4278j(this.f40267c + size());
        int i2 = this.f40267c;
        if (i2 < j) {
            while (i2 < j) {
                if (Intrinsics.m3933a(obj, this.f40268d[i2])) {
                    i = this.f40267c;
                } else {
                    i2++;
                }
            }
            return -1;
        } else if (i2 < j) {
            return -1;
        } else {
            int length = this.f40268d.length;
            while (true) {
                if (i2 >= length) {
                    for (int i3 = 0; i3 < j; i3++) {
                        if (Intrinsics.m3933a(obj, this.f40268d[i3])) {
                            i2 = i3 + this.f40268d.length;
                            i = this.f40267c;
                        }
                    }
                    return -1;
                } else if (Intrinsics.m3933a(obj, this.f40268d[i2])) {
                    i = this.f40267c;
                    break;
                } else {
                    i2++;
                }
            }
        }
        return i2 - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    /* renamed from: j */
    public final int m4278j(int i) {
        Object[] objArr = this.f40268d;
        return i >= objArr.length ? i - objArr.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int b;
        int i;
        int j = m4278j(this.f40267c + size());
        int i2 = this.f40267c;
        if (i2 < j) {
            b = j - 1;
            if (b < i2) {
                return -1;
            }
            while (!Intrinsics.m3933a(obj, this.f40268d[b])) {
                if (b == i2) {
                    return -1;
                }
                b--;
            }
            i = this.f40267c;
        } else if (i2 <= j) {
            return -1;
        } else {
            int i3 = j - 1;
            while (true) {
                if (i3 < 0) {
                    b = _Arrays.m4229b(this.f40268d);
                    int i4 = this.f40267c;
                    if (b < i4) {
                        return -1;
                    }
                    while (!Intrinsics.m3933a(obj, this.f40268d[b])) {
                        if (b == i4) {
                            return -1;
                        }
                        b--;
                    }
                    i = this.f40267c;
                } else if (Intrinsics.m3933a(obj, this.f40268d[i3])) {
                    b = i3 + this.f40268d.length;
                    i = this.f40267c;
                    break;
                } else {
                    i3--;
                }
            }
        }
        return b - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.m3923c(elements, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty()) {
            if (!(this.f40268d.length == 0)) {
                int j = m4278j(this.f40267c + size());
                int i = this.f40267c;
                if (this.f40267c < j) {
                    for (int i2 = this.f40267c; i2 < j; i2++) {
                        Object obj = this.f40268d[i2];
                        if (!elements.contains(obj)) {
                            i++;
                            this.f40268d[i] = obj;
                        } else {
                            z = true;
                        }
                    }
                    _ArraysJvm.m4271a(this.f40268d, (Object) null, i, j);
                } else {
                    int length = this.f40268d.length;
                    boolean z2 = false;
                    for (int i3 = this.f40267c; i3 < length; i3++) {
                        Object obj2 = this.f40268d[i3];
                        this.f40268d[i3] = null;
                        if (!elements.contains(obj2)) {
                            i++;
                            this.f40268d[i] = obj2;
                        } else {
                            z2 = true;
                        }
                    }
                    i = m4278j(i);
                    for (int i4 = 0; i4 < j; i4++) {
                        Object obj3 = this.f40268d[i4];
                        this.f40268d[i4] = null;
                        if (!elements.contains(obj3)) {
                            this.f40268d[i] = obj3;
                            i = m4280h(i);
                        } else {
                            z2 = true;
                        }
                    }
                    z = z2;
                }
                if (z) {
                    this.f40269e = m4279i(i - this.f40267c);
                }
            }
        }
        return z;
    }

    public final E removeFirst() {
        if (!isEmpty()) {
            E e = (E) this.f40268d[this.f40267c];
            Object[] objArr = this.f40268d;
            int i = this.f40267c;
            objArr[i] = null;
            this.f40267c = m4280h(i);
            this.f40269e = size() - 1;
            return e;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final E removeLast() {
        if (!isEmpty()) {
            int j = m4278j(this.f40267c + CollectionsKt__CollectionsKt.m4211a((List) this));
            E e = (E) this.f40268d[j];
            this.f40268d[j] = null;
            this.f40269e = size() - 1;
            return e;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.m3923c(elements, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty()) {
            if (!(this.f40268d.length == 0)) {
                int j = m4278j(this.f40267c + size());
                int i = this.f40267c;
                if (this.f40267c < j) {
                    for (int i2 = this.f40267c; i2 < j; i2++) {
                        Object obj = this.f40268d[i2];
                        if (elements.contains(obj)) {
                            i++;
                            this.f40268d[i] = obj;
                        } else {
                            z = true;
                        }
                    }
                    _ArraysJvm.m4271a(this.f40268d, (Object) null, i, j);
                } else {
                    int length = this.f40268d.length;
                    boolean z2 = false;
                    for (int i3 = this.f40267c; i3 < length; i3++) {
                        Object obj2 = this.f40268d[i3];
                        this.f40268d[i3] = null;
                        if (elements.contains(obj2)) {
                            i++;
                            this.f40268d[i] = obj2;
                        } else {
                            z2 = true;
                        }
                    }
                    i = m4278j(i);
                    for (int i4 = 0; i4 < j; i4++) {
                        Object obj3 = this.f40268d[i4];
                        this.f40268d[i4] = null;
                        if (elements.contains(obj3)) {
                            this.f40268d[i] = obj3;
                            i = m4280h(i);
                        } else {
                            z2 = true;
                        }
                    }
                    z = z2;
                }
                if (z) {
                    this.f40269e = m4279i(i - this.f40267c);
                }
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i, E e) {
        AbstractList.f40252a.m4314a(i, size());
        int j = m4278j(this.f40267c + i);
        E e2 = (E) this.f40268d[j];
        this.f40268d[j] = e;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] array) {
        Intrinsics.m3923c(array, "array");
        if (array.length < size()) {
            array = (T[]) ArraysJVM.m4275a(array, size());
        }
        if (array != null) {
            int j = m4278j(this.f40267c + size());
            int i = this.f40267c;
            if (i < j) {
                _ArraysJvm.m4269a(this.f40268d, array, 0, i, j, 2, null);
            } else if (!isEmpty()) {
                Object[] objArr = this.f40268d;
                _ArraysJvm.m4270a(objArr, array, 0, this.f40267c, objArr.length);
                Object[] objArr2 = this.f40268d;
                _ArraysJvm.m4270a(objArr2, array, objArr2.length - this.f40267c, 0, j);
            }
            if (array.length > size()) {
                array[size()] = null;
            }
            if (array != null) {
                return array;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, E e) {
        AbstractList.f40252a.m4310b(i, size());
        if (i == size()) {
            addLast(e);
        } else if (i == 0) {
            addFirst(e);
        } else {
            m4281g(size() + 1);
            int j = m4278j(this.f40267c + i);
            if (i < ((size() + 1) >> 1)) {
                int f = m4282f(j);
                int f2 = m4282f(this.f40267c);
                int i2 = this.f40267c;
                if (f >= i2) {
                    Object[] objArr = this.f40268d;
                    objArr[f2] = objArr[i2];
                    _ArraysJvm.m4270a(objArr, objArr, i2, i2 + 1, f + 1);
                } else {
                    Object[] objArr2 = this.f40268d;
                    _ArraysJvm.m4270a(objArr2, objArr2, i2 - 1, i2, objArr2.length);
                    Object[] objArr3 = this.f40268d;
                    objArr3[objArr3.length - 1] = objArr3[0];
                    _ArraysJvm.m4270a(objArr3, objArr3, 0, 1, f + 1);
                }
                this.f40268d[f] = e;
                this.f40267c = f2;
            } else {
                int j2 = m4278j(this.f40267c + size());
                if (j < j2) {
                    Object[] objArr4 = this.f40268d;
                    _ArraysJvm.m4270a(objArr4, objArr4, j + 1, j, j2);
                } else {
                    Object[] objArr5 = this.f40268d;
                    _ArraysJvm.m4270a(objArr5, objArr5, 1, 0, j2);
                    Object[] objArr6 = this.f40268d;
                    objArr6[0] = objArr6[objArr6.length - 1];
                    _ArraysJvm.m4270a(objArr6, objArr6, j + 1, j, objArr6.length - 1);
                }
                this.f40268d[j] = e;
            }
            this.f40269e = size() + 1;
        }
    }

    @Override // kotlin.collections.AbstractMutableList
    /* renamed from: d */
    public E mo4119d(int i) {
        AbstractList.f40252a.m4314a(i, size());
        if (i == CollectionsKt__CollectionsKt.m4211a((List) this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        int j = m4278j(this.f40267c + i);
        E e = (E) this.f40268d[j];
        if (i < (size() >> 1)) {
            int i2 = this.f40267c;
            if (j >= i2) {
                Object[] objArr = this.f40268d;
                _ArraysJvm.m4270a(objArr, objArr, i2 + 1, i2, j);
            } else {
                Object[] objArr2 = this.f40268d;
                _ArraysJvm.m4270a(objArr2, objArr2, 1, 0, j);
                Object[] objArr3 = this.f40268d;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i3 = this.f40267c;
                _ArraysJvm.m4270a(objArr3, objArr3, i3 + 1, i3, objArr3.length - 1);
            }
            Object[] objArr4 = this.f40268d;
            int i4 = this.f40267c;
            objArr4[i4] = null;
            this.f40267c = m4280h(i4);
        } else {
            int j2 = m4278j(this.f40267c + CollectionsKt__CollectionsKt.m4211a((List) this));
            if (j <= j2) {
                Object[] objArr5 = this.f40268d;
                _ArraysJvm.m4270a(objArr5, objArr5, j, j + 1, j2 + 1);
            } else {
                Object[] objArr6 = this.f40268d;
                _ArraysJvm.m4270a(objArr6, objArr6, j, j + 1, objArr6.length);
                Object[] objArr7 = this.f40268d;
                objArr7[objArr7.length - 1] = objArr7[0];
                _ArraysJvm.m4270a(objArr7, objArr7, 0, 1, j2 + 1);
            }
            this.f40268d[j2] = null;
        }
        this.f40269e = size() - 1;
        return e;
    }

    @Override // kotlin.collections.AbstractMutableList
    /* renamed from: a */
    public int mo4129a() {
        return this.f40269e;
    }

    /* renamed from: a */
    public final void m4290a(int i, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.f40268d.length;
        while (i < length && it.hasNext()) {
            this.f40268d[i] = it.next();
            i++;
        }
        int i2 = this.f40267c;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.f40268d[i3] = it.next();
        }
        this.f40269e = size() + collection.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, @NotNull Collection<? extends E> elements) {
        Intrinsics.m3923c(elements, "elements");
        AbstractList.f40252a.m4310b(i, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(elements);
        }
        m4281g(size() + elements.size());
        int j = m4278j(this.f40267c + size());
        int j2 = m4278j(this.f40267c + i);
        int size = elements.size();
        if (i < ((size() + 1) >> 1)) {
            int i2 = this.f40267c;
            int i3 = i2 - size;
            if (j2 < i2) {
                Object[] objArr = this.f40268d;
                _ArraysJvm.m4270a(objArr, objArr, i3, i2, objArr.length);
                if (size >= j2) {
                    Object[] objArr2 = this.f40268d;
                    _ArraysJvm.m4270a(objArr2, objArr2, objArr2.length - size, 0, j2);
                } else {
                    Object[] objArr3 = this.f40268d;
                    _ArraysJvm.m4270a(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f40268d;
                    _ArraysJvm.m4270a(objArr4, objArr4, 0, size, j2);
                }
            } else if (i3 >= 0) {
                Object[] objArr5 = this.f40268d;
                _ArraysJvm.m4270a(objArr5, objArr5, i3, i2, j2);
            } else {
                Object[] objArr6 = this.f40268d;
                i3 += objArr6.length;
                int i4 = j2 - i2;
                int length = objArr6.length - i3;
                if (length >= i4) {
                    _ArraysJvm.m4270a(objArr6, objArr6, i3, i2, j2);
                } else {
                    _ArraysJvm.m4270a(objArr6, objArr6, i3, i2, i2 + length);
                    Object[] objArr7 = this.f40268d;
                    _ArraysJvm.m4270a(objArr7, objArr7, 0, this.f40267c + length, j2);
                }
            }
            this.f40267c = i3;
            m4290a(m4279i(j2 - size), elements);
        } else {
            int i5 = j2 + size;
            if (j2 < j) {
                int i6 = size + j;
                Object[] objArr8 = this.f40268d;
                if (i6 <= objArr8.length) {
                    _ArraysJvm.m4270a(objArr8, objArr8, i5, j2, j);
                } else if (i5 >= objArr8.length) {
                    _ArraysJvm.m4270a(objArr8, objArr8, i5 - objArr8.length, j2, j);
                } else {
                    int length2 = j - (i6 - objArr8.length);
                    _ArraysJvm.m4270a(objArr8, objArr8, 0, length2, j);
                    Object[] objArr9 = this.f40268d;
                    _ArraysJvm.m4270a(objArr9, objArr9, i5, j2, length2);
                }
            } else {
                Object[] objArr10 = this.f40268d;
                _ArraysJvm.m4270a(objArr10, objArr10, size, 0, j);
                Object[] objArr11 = this.f40268d;
                if (i5 >= objArr11.length) {
                    _ArraysJvm.m4270a(objArr11, objArr11, i5 - objArr11.length, j2, objArr11.length);
                } else {
                    _ArraysJvm.m4270a(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f40268d;
                    _ArraysJvm.m4270a(objArr12, objArr12, i5, j2, objArr12.length - size);
                }
            }
            m4290a(j2, elements);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
