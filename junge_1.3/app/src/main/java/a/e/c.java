package a.e;

import a.e.g;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class c<E> implements Collection<E>, Set<E> {

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f560f = new int[0];

    /* renamed from: g  reason: collision with root package name */
    public static final Object[] f561g = new Object[0];
    public static Object[] h;
    public static int i;
    public static Object[] j;
    public static int k;

    /* renamed from: b  reason: collision with root package name */
    public int[] f562b = f560f;

    /* renamed from: c  reason: collision with root package name */
    public Object[] f563c = f561g;

    /* renamed from: d  reason: collision with root package name */
    public int f564d = 0;

    /* renamed from: e  reason: collision with root package name */
    public g<E, E> f565e;

    public static void b(int[] iArr, Object[] objArr, int i2) {
        if (iArr.length == 8) {
            synchronized (c.class) {
                if (k < 10) {
                    objArr[0] = j;
                    objArr[1] = iArr;
                    for (int i3 = i2 - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    j = objArr;
                    k++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (c.class) {
                if (i < 10) {
                    objArr[0] = h;
                    objArr[1] = iArr;
                    for (int i4 = i2 - 1; i4 >= 2; i4--) {
                        objArr[i4] = null;
                    }
                    h = objArr;
                    i++;
                }
            }
        }
    }

    public final void a(int i2) {
        if (i2 == 8) {
            synchronized (c.class) {
                Object[] objArr = j;
                if (objArr != null) {
                    this.f563c = objArr;
                    j = (Object[]) objArr[0];
                    this.f562b = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    k--;
                    return;
                }
            }
        } else if (i2 == 4) {
            synchronized (c.class) {
                Object[] objArr2 = h;
                if (objArr2 != null) {
                    this.f563c = objArr2;
                    h = (Object[]) objArr2[0];
                    this.f562b = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    i--;
                    return;
                }
            }
        }
        this.f562b = new int[i2];
        this.f563c = new Object[i2];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e2) {
        int i2;
        int i3;
        if (e2 == null) {
            i3 = d();
            i2 = 0;
        } else {
            int hashCode = e2.hashCode();
            i3 = c(e2, hashCode);
            i2 = hashCode;
        }
        if (i3 >= 0) {
            return false;
        }
        int i4 = i3 ^ (-1);
        int i5 = this.f564d;
        int[] iArr = this.f562b;
        if (i5 >= iArr.length) {
            int i6 = 4;
            if (i5 >= 8) {
                i6 = (i5 >> 1) + i5;
            } else if (i5 >= 4) {
                i6 = 8;
            }
            Object[] objArr = this.f563c;
            a(i6);
            int[] iArr2 = this.f562b;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f563c, 0, objArr.length);
            }
            b(iArr, objArr, this.f564d);
        }
        int i7 = this.f564d;
        if (i4 < i7) {
            int[] iArr3 = this.f562b;
            int i8 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i8, i7 - i4);
            Object[] objArr2 = this.f563c;
            System.arraycopy(objArr2, i4, objArr2, i8, this.f564d - i4);
        }
        this.f562b[i4] = i2;
        this.f563c[i4] = e2;
        this.f564d++;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size() + this.f564d;
        int[] iArr = this.f562b;
        boolean z = false;
        if (iArr.length < size) {
            Object[] objArr = this.f563c;
            a(size);
            int i2 = this.f564d;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.f562b, 0, i2);
                System.arraycopy(objArr, 0, this.f563c, 0, this.f564d);
            }
            b(iArr, objArr, this.f564d);
        }
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            z |= add(it.next());
        }
        return z;
    }

    public final int c(Object obj, int i2) {
        int i3 = this.f564d;
        if (i3 == 0) {
            return -1;
        }
        int a2 = d.a(this.f562b, i3, i2);
        if (a2 < 0 || obj.equals(this.f563c[a2])) {
            return a2;
        }
        int i4 = a2 + 1;
        while (i4 < i3 && this.f562b[i4] == i2) {
            if (obj.equals(this.f563c[i4])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = a2 - 1; i5 >= 0 && this.f562b[i5] == i2; i5--) {
            if (obj.equals(this.f563c[i5])) {
                return i5;
            }
        }
        return i4 ^ (-1);
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i2 = this.f564d;
        if (i2 != 0) {
            b(this.f562b, this.f563c, i2);
            this.f562b = f560f;
            this.f563c = f561g;
            this.f564d = 0;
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

    public final int d() {
        int i2 = this.f564d;
        if (i2 == 0) {
            return -1;
        }
        int a2 = d.a(this.f562b, i2, 0);
        if (a2 < 0 || this.f563c[a2] == null) {
            return a2;
        }
        int i3 = a2 + 1;
        while (i3 < i2 && this.f562b[i3] == 0) {
            if (this.f563c[i3] == null) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a2 - 1; i4 >= 0 && this.f562b[i4] == 0; i4--) {
            if (this.f563c[i4] == null) {
                return i4;
            }
        }
        return i3 ^ (-1);
    }

    public E e(int i2) {
        Object[] objArr = this.f563c;
        E e2 = (E) objArr[i2];
        int i3 = this.f564d;
        if (i3 <= 1) {
            b(this.f562b, objArr, i3);
            this.f562b = f560f;
            this.f563c = f561g;
            this.f564d = 0;
        } else {
            int[] iArr = this.f562b;
            int i4 = 8;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                int i5 = i3 - 1;
                this.f564d = i5;
                if (i2 < i5) {
                    int i6 = i2 + 1;
                    System.arraycopy(iArr, i6, iArr, i2, i5 - i2);
                    Object[] objArr2 = this.f563c;
                    System.arraycopy(objArr2, i6, objArr2, i2, this.f564d - i2);
                }
                this.f563c[this.f564d] = null;
            } else {
                if (i3 > 8) {
                    i4 = i3 + (i3 >> 1);
                }
                a(i4);
                this.f564d--;
                if (i2 > 0) {
                    System.arraycopy(iArr, 0, this.f562b, 0, i2);
                    System.arraycopy(objArr, 0, this.f563c, 0, i2);
                }
                int i7 = this.f564d;
                if (i2 < i7) {
                    int i8 = i2 + 1;
                    System.arraycopy(iArr, i8, this.f562b, i2, i7 - i2);
                    System.arraycopy(objArr, i8, this.f563c, i2, this.f564d - i2);
                }
            }
        }
        return e2;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f564d != set.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.f564d; i2++) {
                try {
                    if (!set.contains(this.f563c[i2])) {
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
        int[] iArr = this.f562b;
        int i2 = this.f564d;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += iArr[i4];
        }
        return i3;
    }

    public int indexOf(Object obj) {
        return obj == null ? d() : c(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f564d <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        if (this.f565e == null) {
            this.f565e = new b(this);
        }
        g<E, E> gVar = this.f565e;
        if (gVar.f582b == null) {
            gVar.f582b = new g.c();
        }
        return gVar.f582b.iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        e(indexOf);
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
        for (int i2 = this.f564d - 1; i2 >= 0; i2--) {
            if (!collection.contains(this.f563c[i2])) {
                e(i2);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f564d;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i2 = this.f564d;
        Object[] objArr = new Object[i2];
        System.arraycopy(this.f563c, 0, objArr, 0, i2);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f564d) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f564d));
        }
        System.arraycopy(this.f563c, 0, tArr, 0, this.f564d);
        int length = tArr.length;
        int i2 = this.f564d;
        if (length > i2) {
            tArr[i2] = null;
        }
        return tArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f564d * 14);
        sb.append('{');
        for (int i2 = 0; i2 < this.f564d; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.f563c[i2];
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
