package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class ArraySet<E> implements Collection<E>, Set<E> {

    /* renamed from: a */
    public static final int[] f1523a = new int[0];

    /* renamed from: b */
    public static final Object[] f1524b = new Object[0];
    @Nullable

    /* renamed from: c */
    public static Object[] f1525c;

    /* renamed from: d */
    public static int f1526d;
    @Nullable

    /* renamed from: e */
    public static Object[] f1527e;

    /* renamed from: f */
    public static int f1528f;

    /* renamed from: g */
    public int[] f1529g;

    /* renamed from: h */
    public Object[] f1530h;

    /* renamed from: i */
    public int f1531i;

    /* renamed from: j */
    public MapCollections<E, E> f1532j;

    public ArraySet() {
        this(0);
    }

    /* renamed from: a */
    public static void m41483a(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (ArraySet.class) {
                if (f1528f < 10) {
                    objArr[0] = f1527e;
                    objArr[1] = iArr;
                    for (int i2 = i - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f1527e = objArr;
                    f1528f++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (ArraySet.class) {
                if (f1526d < 10) {
                    objArr[0] = f1525c;
                    objArr[1] = iArr;
                    for (int i3 = i - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f1525c = objArr;
                    f1526d++;
                }
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(@Nullable E e) {
        int i;
        int i2;
        if (e == null) {
            i2 = m41480e();
            i = 0;
        } else {
            int hashCode = e.hashCode();
            i = hashCode;
            i2 = m41481d(e, hashCode);
        }
        if (i2 >= 0) {
            return false;
        }
        int i3 = ~i2;
        int i4 = this.f1531i;
        if (i4 >= this.f1529g.length) {
            int i5 = 4;
            if (i4 >= 8) {
                i5 = (i4 >> 1) + i4;
            } else if (i4 >= 4) {
                i5 = 8;
            }
            int[] iArr = this.f1529g;
            Object[] objArr = this.f1530h;
            m41482d(i5);
            int[] iArr2 = this.f1529g;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f1530h, 0, objArr.length);
            }
            m41483a(iArr, objArr, this.f1531i);
        }
        int i6 = this.f1531i;
        if (i3 < i6) {
            int[] iArr3 = this.f1529g;
            int i7 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i7, i6 - i3);
            Object[] objArr2 = this.f1530h;
            System.arraycopy(objArr2, i3, objArr2, i7, this.f1531i - i3);
        }
        this.f1529g[i3] = i;
        this.f1530h[i3] = e;
        this.f1531i++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(@NonNull Collection<? extends E> collection) {
        m41479e(this.f1531i + collection.size());
        boolean z = false;
        for (E e : collection) {
            z |= add(e);
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.f1531i;
        if (i != 0) {
            m41483a(this.f1529g, this.f1530h, i);
            this.f1529g = f1523a;
            this.f1530h = f1524b;
            this.f1531i = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(@Nullable Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(@NonNull Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public final int m41481d(Object obj, int i) {
        int i2 = this.f1531i;
        if (i2 == 0) {
            return -1;
        }
        int a = ContainerHelpers.m41474a(this.f1529g, i2, i);
        if (a < 0 || obj.equals(this.f1530h[a])) {
            return a;
        }
        int i3 = a + 1;
        while (i3 < i2 && this.f1529g[i3] == i) {
            if (obj.equals(this.f1530h[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a - 1; i4 >= 0 && this.f1529g[i4] == i; i4--) {
            if (obj.equals(this.f1530h[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    /* renamed from: e */
    public final int m41480e() {
        int i = this.f1531i;
        if (i == 0) {
            return -1;
        }
        int a = ContainerHelpers.m41474a(this.f1529g, i, 0);
        if (a < 0 || this.f1530h[a] == null) {
            return a;
        }
        int i2 = a + 1;
        while (i2 < i && this.f1529g[i2] == 0) {
            if (this.f1530h[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = a - 1; i3 >= 0 && this.f1529g[i3] == 0; i3--) {
            if (this.f1530h[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i = 0; i < this.f1531i; i++) {
                try {
                    if (!set.contains(m41477g(i))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public E m41478f(int i) {
        Object[] objArr = this.f1530h;
        E e = (E) objArr[i];
        int i2 = this.f1531i;
        if (i2 <= 1) {
            m41483a(this.f1529g, objArr, i2);
            this.f1529g = f1523a;
            this.f1530h = f1524b;
            this.f1531i = 0;
        } else {
            int[] iArr = this.f1529g;
            int i3 = 8;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                this.f1531i--;
                int i4 = this.f1531i;
                if (i < i4) {
                    int[] iArr2 = this.f1529g;
                    int i5 = i + 1;
                    System.arraycopy(iArr2, i5, iArr2, i, i4 - i);
                    Object[] objArr2 = this.f1530h;
                    System.arraycopy(objArr2, i5, objArr2, i, this.f1531i - i);
                }
                this.f1530h[this.f1531i] = null;
            } else {
                if (i2 > 8) {
                    i3 = i2 + (i2 >> 1);
                }
                int[] iArr3 = this.f1529g;
                Object[] objArr3 = this.f1530h;
                m41482d(i3);
                this.f1531i--;
                if (i > 0) {
                    System.arraycopy(iArr3, 0, this.f1529g, 0, i);
                    System.arraycopy(objArr3, 0, this.f1530h, 0, i);
                }
                int i6 = this.f1531i;
                if (i < i6) {
                    int i7 = i + 1;
                    System.arraycopy(iArr3, i7, this.f1529g, i, i6 - i);
                    System.arraycopy(objArr3, i7, this.f1530h, i, this.f1531i - i);
                }
            }
        }
        return e;
    }

    @Nullable
    /* renamed from: g */
    public E m41477g(int i) {
        return (E) this.f1530h[i];
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f1529g;
        int i = this.f1531i;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    public int indexOf(@Nullable Object obj) {
        return obj == null ? m41480e() : m41481d(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f1531i <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return m41484a().m41433e().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(@Nullable Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        m41478f(indexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(@NonNull Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= remove(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(@NonNull Collection<?> collection) {
        boolean z = false;
        for (int i = this.f1531i - 1; i >= 0; i--) {
            if (!collection.contains(this.f1530h[i])) {
                m41478f(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f1531i;
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public Object[] toArray() {
        int i = this.f1531i;
        Object[] objArr = new Object[i];
        System.arraycopy(this.f1530h, 0, objArr, 0, i);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1531i * 14);
        sb.append('{');
        for (int i = 0; i < this.f1531i; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E g = m41477g(i);
            if (g != this) {
                sb.append(g);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public ArraySet(int i) {
        if (i == 0) {
            this.f1529g = f1523a;
            this.f1530h = f1524b;
        } else {
            m41482d(i);
        }
        this.f1531i = 0;
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public <T> T[] toArray(@NonNull T[] tArr) {
        if (tArr.length < this.f1531i) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f1531i));
        }
        System.arraycopy(this.f1530h, 0, tArr, 0, this.f1531i);
        int length = tArr.length;
        int i = this.f1531i;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    /* renamed from: d */
    public final void m41482d(int i) {
        if (i == 8) {
            synchronized (ArraySet.class) {
                if (f1527e != null) {
                    Object[] objArr = f1527e;
                    this.f1530h = objArr;
                    f1527e = (Object[]) objArr[0];
                    this.f1529g = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f1528f--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (ArraySet.class) {
                if (f1525c != null) {
                    Object[] objArr2 = f1525c;
                    this.f1530h = objArr2;
                    f1525c = (Object[]) objArr2[0];
                    this.f1529g = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f1526d--;
                    return;
                }
            }
        }
        this.f1529g = new int[i];
        this.f1530h = new Object[i];
    }

    /* renamed from: e */
    public void m41479e(int i) {
        int[] iArr = this.f1529g;
        if (iArr.length < i) {
            Object[] objArr = this.f1530h;
            m41482d(i);
            int i2 = this.f1531i;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.f1529g, 0, i2);
                System.arraycopy(objArr, 0, this.f1530h, 0, this.f1531i);
            }
            m41483a(iArr, objArr, this.f1531i);
        }
    }

    /* renamed from: a */
    public final MapCollections<E, E> m41484a() {
        if (this.f1532j == null) {
            this.f1532j = new MapCollections<E, E>() { // from class: androidx.collection.ArraySet.1
                @Override // androidx.collection.MapCollections
                /* renamed from: a */
                public Object mo41447a(int i, int i2) {
                    return ArraySet.this.f1530h[i];
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: b */
                public int mo41438b(Object obj) {
                    return ArraySet.this.indexOf(obj);
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: c */
                public int mo41436c() {
                    return ArraySet.this.f1531i;
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: a */
                public int mo41445a(Object obj) {
                    return ArraySet.this.indexOf(obj);
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: b */
                public Map<E, E> mo41440b() {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: a */
                public void mo41444a(E e, E e2) {
                    ArraySet.this.add(e);
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: a */
                public E mo41446a(int i, E e) {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: a */
                public void mo41448a(int i) {
                    ArraySet.this.m41478f(i);
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: a */
                public void mo41449a() {
                    ArraySet.this.clear();
                }
            };
        }
        return this.f1532j;
    }
}
