package com;

import arm.k;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: ۢۖۖۖۢۢۢۖۖۢۢۖۖۢۢۖۢۖۖۖۖۖۖۢۖۖۢۢۖۖ */
/* renamed from: com.gr */
/* loaded from: classes6.dex */
public final class C7489gr<E> implements Collection<E>, Set<E> {

    /* renamed from: e */
    public static final int[] f24978e = new int[0];

    /* renamed from: f */
    public static final Object[] f24979f = new Object[0];

    /* renamed from: g */
    public static Object[] f24980g;

    /* renamed from: h */
    public static int f24981h;

    /* renamed from: i */
    public static Object[] f24982i;

    /* renamed from: j */
    public static int f24983j;

    /* renamed from: a */
    public int[] f24984a = f24978e;

    /* renamed from: b */
    public Object[] f24985b = f24979f;

    /* renamed from: c */
    public int f24986c = 0;

    /* renamed from: d */
    public k<E, E> f24987d;

    /* renamed from: a */
    public static void m45070a(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C7489gr.class) {
                if (f24983j < 10) {
                    objArr[0] = f24982i;
                    objArr[1] = iArr;
                    for (int i2 = i - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f24982i = objArr;
                    f24983j++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (C7489gr.class) {
                if (f24981h < 10) {
                    objArr[0] = f24980g;
                    objArr[1] = iArr;
                    for (int i3 = i - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f24980g = objArr;
                    f24981h++;
                }
            }
        }
    }

    /* renamed from: a */
    public final int m45074a() {
        int i = this.f24986c;
        if (i == 0) {
            return -1;
        }
        int a = C5194gY.m52367a(this.f24984a, i, 0);
        if (a < 0 || this.f24985b[a] == null) {
            return a;
        }
        int i2 = a + 1;
        while (i2 < i && this.f24984a[i2] == 0) {
            if (this.f24985b[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = a - 1; i3 >= 0 && this.f24984a[i3] == 0; i3--) {
            if (this.f24985b[i3] == null) {
                return i3;
            }
        }
        return i2 ^ (-1);
    }

    /* renamed from: a */
    public int m45072a(Object obj) {
        return obj == null ? m45074a() : m45071a(obj, obj.hashCode());
    }

    /* renamed from: a */
    public final int m45071a(Object obj, int i) {
        int i2 = this.f24986c;
        if (i2 == 0) {
            return -1;
        }
        int a = C5194gY.m52367a(this.f24984a, i2, i);
        if (a < 0 || obj.equals(this.f24985b[a])) {
            return a;
        }
        int i3 = a + 1;
        while (i3 < i2 && this.f24984a[i3] == i) {
            if (obj.equals(this.f24985b[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a - 1; i4 >= 0 && this.f24984a[i4] == i; i4--) {
            if (obj.equals(this.f24985b[i4])) {
                return i4;
            }
        }
        return i3 ^ (-1);
    }

    /* renamed from: a */
    public final void m45073a(int i) {
        if (i == 8) {
            synchronized (C7489gr.class) {
                if (f24982i != null) {
                    Object[] objArr = f24982i;
                    this.f24985b = objArr;
                    f24982i = (Object[]) objArr[0];
                    this.f24984a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f24983j--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (C7489gr.class) {
                if (f24980g != null) {
                    Object[] objArr2 = f24980g;
                    this.f24985b = objArr2;
                    f24980g = (Object[]) objArr2[0];
                    this.f24984a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f24981h--;
                    return;
                }
            }
        }
        this.f24984a = new int[i];
        this.f24985b = new Object[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int i2;
        if (e == null) {
            i2 = m45074a();
            i = 0;
        } else {
            int hashCode = e.hashCode();
            i2 = m45071a(e, hashCode);
            i = hashCode;
        }
        if (i2 >= 0) {
            return false;
        }
        int i3 = i2 ^ (-1);
        int i4 = this.f24986c;
        if (i4 >= this.f24984a.length) {
            int i5 = 4;
            if (i4 >= 8) {
                i5 = (i4 >> 1) + i4;
            } else if (i4 >= 4) {
                i5 = 8;
            }
            int[] iArr = this.f24984a;
            Object[] objArr = this.f24985b;
            m45073a(i5);
            int[] iArr2 = this.f24984a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f24985b, 0, objArr.length);
            }
            m45070a(iArr, objArr, this.f24986c);
        }
        int i6 = this.f24986c;
        if (i3 < i6) {
            int[] iArr3 = this.f24984a;
            int i7 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i7, i6 - i3);
            Object[] objArr2 = this.f24985b;
            System.arraycopy(objArr2, i3, objArr2, i7, this.f24986c - i3);
        }
        this.f24984a[i3] = i;
        this.f24985b[i3] = e;
        this.f24986c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size() + this.f24986c;
        int[] iArr = this.f24984a;
        boolean z = false;
        if (iArr.length < size) {
            Object[] objArr = this.f24985b;
            m45073a(size);
            int i = this.f24986c;
            if (i > 0) {
                System.arraycopy(iArr, 0, this.f24984a, 0, i);
                System.arraycopy(objArr, 0, this.f24985b, 0, this.f24986c);
            }
            m45070a(iArr, objArr, this.f24986c);
        }
        for (E e : collection) {
            z |= add(e);
        }
        return z;
    }

    /* renamed from: b */
    public E m45069b(int i) {
        Object[] objArr = this.f24985b;
        E e = (E) objArr[i];
        int i2 = this.f24986c;
        if (i2 <= 1) {
            m45070a(this.f24984a, objArr, i2);
            this.f24984a = f24978e;
            this.f24985b = f24979f;
            this.f24986c = 0;
        } else {
            int[] iArr = this.f24984a;
            int i3 = 8;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                int i4 = this.f24986c - 1;
                this.f24986c = i4;
                if (i < i4) {
                    int[] iArr2 = this.f24984a;
                    int i5 = i + 1;
                    System.arraycopy(iArr2, i5, iArr2, i, i4 - i);
                    Object[] objArr2 = this.f24985b;
                    System.arraycopy(objArr2, i5, objArr2, i, this.f24986c - i);
                }
                this.f24985b[this.f24986c] = null;
            } else {
                if (i2 > 8) {
                    i3 = i2 + (i2 >> 1);
                }
                int[] iArr3 = this.f24984a;
                Object[] objArr3 = this.f24985b;
                m45073a(i3);
                this.f24986c--;
                if (i > 0) {
                    System.arraycopy(iArr3, 0, this.f24984a, 0, i);
                    System.arraycopy(objArr3, 0, this.f24985b, 0, i);
                }
                int i6 = this.f24986c;
                if (i < i6) {
                    int i7 = i + 1;
                    System.arraycopy(iArr3, i7, this.f24984a, i, i6 - i);
                    System.arraycopy(objArr3, i7, this.f24985b, i, this.f24986c - i);
                }
            }
        }
        return e;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.f24986c;
        if (i != 0) {
            m45070a(this.f24984a, this.f24985b, i);
            this.f24984a = f24978e;
            this.f24985b = f24979f;
            this.f24986c = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return m45072a(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!contains(it2.next())) {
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
            if (this.f24986c != set.size()) {
                return false;
            }
            for (int i = 0; i < this.f24986c; i++) {
                try {
                    if (!set.contains(this.f24985b[i])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f24984a;
        int i = this.f24986c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f24986c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        if (this.f24987d == null) {
            this.f24987d = new C5167fy(this);
        }
        k<E, E> kVar = this.f24987d;
        if (kVar.f13257b == null) {
            kVar.f13257b = new C7552hD(kVar);
        }
        return kVar.f13257b.iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int a = m45072a(obj);
        if (a < 0) {
            return false;
        }
        m45069b(a);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z |= remove(it2.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.f24986c - 1; i >= 0; i--) {
            if (!collection.contains(this.f24985b[i])) {
                m45069b(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f24986c;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.f24986c;
        Object[] objArr = new Object[i];
        System.arraycopy(this.f24985b, 0, objArr, 0, i);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f24986c) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f24986c));
        }
        System.arraycopy(this.f24985b, 0, tArr, 0, this.f24986c);
        int length = tArr.length;
        int i = this.f24986c;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f24986c * 14);
        sb.append('{');
        for (int i = 0; i < this.f24986c; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Object obj = this.f24985b[i];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
