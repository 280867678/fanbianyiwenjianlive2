package tencent.p643u;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import tencent.p643u.MapCollections;

/* compiled from: ArraySet.java */
/* renamed from: tencent.u.c */
/* loaded from: classes.dex */
public final class C5537c<E> implements Collection<E>, Set<E> {

    /* renamed from: e */
    public static final int[] f20891e = new int[0];

    /* renamed from: f */
    public static final Object[] f20892f = new Object[0];

    /* renamed from: g */
    public static Object[] f20893g;

    /* renamed from: h */
    public static int f20894h;

    /* renamed from: i */
    public static Object[] f20895i;

    /* renamed from: j */
    public static int f20896j;

    /* renamed from: a */
    public int[] f20897a;

    /* renamed from: b */
    public Object[] f20898b;

    /* renamed from: c */
    public int f20899c;

    /* renamed from: d */
    public MapCollections<E, E> f20900d;

    public C5537c() {
        this(0);
    }

    /* renamed from: g */
    public static void m3276g(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C5537c.class) {
                if (f20896j < 10) {
                    objArr[0] = f20895i;
                    objArr[1] = iArr;
                    for (int i2 = i - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f20895i = objArr;
                    f20896j++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (C5537c.class) {
                if (f20894h < 10) {
                    objArr[0] = f20893g;
                    objArr[1] = iArr;
                    for (int i3 = i - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f20893g = objArr;
                    f20894h++;
                }
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int i2;
        if (e == null) {
            i2 = m3274i();
            i = 0;
        } else {
            int hashCode = e.hashCode();
            i = hashCode;
            i2 = m3275h(e, hashCode);
        }
        if (i2 >= 0) {
            return false;
        }
        int i3 = ~i2;
        int i4 = this.f20899c;
        int[] iArr = this.f20897a;
        if (i4 >= iArr.length) {
            int i5 = 4;
            if (i4 >= 8) {
                i5 = (i4 >> 1) + i4;
            } else if (i4 >= 4) {
                i5 = 8;
            }
            Object[] objArr = this.f20898b;
            m3277f(i5);
            int[] iArr2 = this.f20897a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f20898b, 0, objArr.length);
            }
            m3276g(iArr, objArr, this.f20899c);
        }
        int i6 = this.f20899c;
        if (i3 < i6) {
            int[] iArr3 = this.f20897a;
            int i7 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i7, i6 - i3);
            Object[] objArr2 = this.f20898b;
            System.arraycopy(objArr2, i3, objArr2, i7, this.f20899c - i3);
        }
        this.f20897a[i3] = i;
        this.f20898b[i3] = e;
        this.f20899c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size() + this.f20899c;
        int[] iArr = this.f20897a;
        boolean z = false;
        if (iArr.length < size) {
            Object[] objArr = this.f20898b;
            m3277f(size);
            int i = this.f20899c;
            if (i > 0) {
                System.arraycopy(iArr, 0, this.f20897a, 0, i);
                System.arraycopy(objArr, 0, this.f20898b, 0, this.f20899c);
            }
            m3276g(iArr, objArr, this.f20899c);
        }
        for (E e : collection) {
            z |= add(e);
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.f20899c;
        if (i != 0) {
            m3276g(this.f20897a, this.f20898b, i);
            this.f20897a = f20891e;
            this.f20898b = f20892f;
            this.f20899c = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f20899c != set.size()) {
                return false;
            }
            for (int i = 0; i < this.f20899c; i++) {
                try {
                    if (!set.contains(this.f20898b[i])) {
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
    public final void m3277f(int i) {
        if (i == 8) {
            synchronized (C5537c.class) {
                Object[] objArr = f20895i;
                if (objArr != null) {
                    this.f20898b = objArr;
                    f20895i = (Object[]) objArr[0];
                    this.f20897a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f20896j--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (C5537c.class) {
                Object[] objArr2 = f20893g;
                if (objArr2 != null) {
                    this.f20898b = objArr2;
                    f20893g = (Object[]) objArr2[0];
                    this.f20897a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f20894h--;
                    return;
                }
            }
        }
        this.f20897a = new int[i];
        this.f20898b = new Object[i];
    }

    /* renamed from: h */
    public final int m3275h(Object obj, int i) {
        int i2 = this.f20899c;
        if (i2 == 0) {
            return -1;
        }
        int a = ContainerHelpers.m3272a(this.f20897a, i2, i);
        if (a < 0 || obj.equals(this.f20898b[a])) {
            return a;
        }
        int i3 = a + 1;
        while (i3 < i2 && this.f20897a[i3] == i) {
            if (obj.equals(this.f20898b[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a - 1; i4 >= 0 && this.f20897a[i4] == i; i4--) {
            if (obj.equals(this.f20898b[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f20897a;
        int i = this.f20899c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    /* renamed from: i */
    public final int m3274i() {
        int i = this.f20899c;
        if (i == 0) {
            return -1;
        }
        int a = ContainerHelpers.m3272a(this.f20897a, i, 0);
        if (a < 0 || this.f20898b[a] == null) {
            return a;
        }
        int i2 = a + 1;
        while (i2 < i && this.f20897a[i2] == 0) {
            if (this.f20898b[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = a - 1; i3 >= 0 && this.f20897a[i3] == 0; i3--) {
            if (this.f20898b[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public int indexOf(Object obj) {
        return obj == null ? m3274i() : m3275h(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f20899c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        if (this.f20900d == null) {
            this.f20900d = new ArraySet(this);
        }
        MapCollections<E, E> gVar = this.f20900d;
        if (gVar.f20918b == null) {
            gVar.f20918b = new MapCollections.C5541c();
        }
        return gVar.f20918b.iterator();
    }

    /* renamed from: j */
    public E m3273j(int i) {
        Object[] objArr = this.f20898b;
        E e = (E) objArr[i];
        int i2 = this.f20899c;
        if (i2 <= 1) {
            m3276g(this.f20897a, objArr, i2);
            this.f20897a = f20891e;
            this.f20898b = f20892f;
            this.f20899c = 0;
        } else {
            int[] iArr = this.f20897a;
            int i3 = 8;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                int i4 = i2 - 1;
                this.f20899c = i4;
                if (i < i4) {
                    int i5 = i + 1;
                    System.arraycopy(iArr, i5, iArr, i, i4 - i);
                    Object[] objArr2 = this.f20898b;
                    System.arraycopy(objArr2, i5, objArr2, i, this.f20899c - i);
                }
                this.f20898b[this.f20899c] = null;
            } else {
                if (i2 > 8) {
                    i3 = i2 + (i2 >> 1);
                }
                m3277f(i3);
                this.f20899c--;
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.f20897a, 0, i);
                    System.arraycopy(objArr, 0, this.f20898b, 0, i);
                }
                int i6 = this.f20899c;
                if (i < i6) {
                    int i7 = i + 1;
                    System.arraycopy(iArr, i7, this.f20897a, i, i6 - i);
                    System.arraycopy(objArr, i7, this.f20898b, i, this.f20899c - i);
                }
            }
        }
        return e;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        m3273j(indexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= remove(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.f20899c - 1; i >= 0; i--) {
            if (!collection.contains(this.f20898b[i])) {
                m3273j(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f20899c;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.f20899c;
        Object[] objArr = new Object[i];
        System.arraycopy(this.f20898b, 0, objArr, 0, i);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f20899c * 14);
        sb.append('{');
        for (int i = 0; i < this.f20899c; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Object obj = this.f20898b[i];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public C5537c(int i) {
        if (i == 0) {
            this.f20897a = f20891e;
            this.f20898b = f20892f;
        } else {
            m3277f(i);
        }
        this.f20899c = 0;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f20899c) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f20899c));
        }
        System.arraycopy(this.f20898b, 0, tArr, 0, this.f20899c);
        int length = tArr.length;
        int i = this.f20899c;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }
}
