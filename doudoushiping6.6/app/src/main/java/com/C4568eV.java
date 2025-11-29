package com;

import arm.l;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: ۢۖۢۖۖۖۢۢۢۢۖۖۢۖۖۢۢۢۢۖۖۖۢۢۖۢۢۢۢۢ */
/* renamed from: com.eV */
/* loaded from: classes6.dex */
public class C4568eV<K, V> {

    /* renamed from: d */
    public static Object[] f13283d;

    /* renamed from: e */
    public static int f13284e;

    /* renamed from: f */
    public static Object[] f13285f;

    /* renamed from: g */
    public static int f13286g;

    /* renamed from: a */
    public int[] f13287a = C5194gY.f15448a;

    /* renamed from: b */
    public Object[] f13288b = C5194gY.f15449b;

    /* renamed from: c */
    public int f13289c = 0;

    /* renamed from: a */
    public static void m55394a(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C4569eW.class) {
                if (f13286g < 10) {
                    objArr[0] = f13285f;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f13285f = objArr;
                    f13286g++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (C4569eW.class) {
                if (f13284e < 10) {
                    objArr[0] = f13283d;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f13283d = objArr;
                    f13284e++;
                }
            }
        }
    }

    /* renamed from: a */
    public int m55396a(Object obj) {
        return obj == null ? m55400a() : m55395a(obj, obj.hashCode());
    }

    /* renamed from: a */
    public int m55395a(Object obj, int i) {
        int i2 = this.f13289c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = C5194gY.m52367a(this.f13287a, i2, i);
            if (a < 0 || obj.equals(this.f13288b[a << 1])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && this.f13287a[i3] == i) {
                if (obj.equals(this.f13288b[i3 << 1])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && this.f13287a[i4] == i; i4--) {
                if (obj.equals(this.f13288b[i4 << 1])) {
                    return i4;
                }
            }
            return i3 ^ (-1);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: a */
    public V m55398a(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f13288b;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    /* renamed from: a */
    public final void m55399a(int i) {
        if (i == 8) {
            synchronized (C4569eW.class) {
                if (f13285f != null) {
                    Object[] objArr = f13285f;
                    this.f13288b = objArr;
                    f13285f = (Object[]) objArr[0];
                    this.f13287a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f13286g--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (C4569eW.class) {
                if (f13283d != null) {
                    Object[] objArr2 = f13283d;
                    this.f13288b = objArr2;
                    f13283d = (Object[]) objArr2[0];
                    this.f13287a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f13284e--;
                    return;
                }
            }
        }
        this.f13287a = new int[i];
        this.f13288b = new Object[i << 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m55397a(l<? extends K, ? extends V> lVar) {
        int i = lVar.f13289c;
        m55393b(this.f13289c + i);
        if (this.f13289c != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(lVar.m55391c(i2), lVar.m55389e(i2));
            }
        } else if (i > 0) {
            System.arraycopy(lVar.f13287a, 0, this.f13287a, 0, i);
            System.arraycopy(lVar.f13288b, 0, this.f13288b, 0, i << 1);
            this.f13289c = i;
        }
    }

    /* renamed from: b */
    public int m55392b(Object obj) {
        int i = this.f13289c * 2;
        Object[] objArr = this.f13288b;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public void m55393b(int i) {
        int i2 = this.f13289c;
        int[] iArr = this.f13287a;
        if (iArr.length < i) {
            Object[] objArr = this.f13288b;
            m55399a(i);
            if (this.f13289c > 0) {
                System.arraycopy(iArr, 0, this.f13287a, 0, i2);
                System.arraycopy(objArr, 0, this.f13288b, 0, i2 << 1);
            }
            m55394a(iArr, objArr, i2);
        }
        if (this.f13289c != i2) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: c */
    public K m55391c(int i) {
        return (K) this.f13288b[i << 1];
    }

    public void clear() {
        int i = this.f13289c;
        if (i > 0) {
            int[] iArr = this.f13287a;
            Object[] objArr = this.f13288b;
            this.f13287a = C5194gY.f15448a;
            this.f13288b = C5194gY.f15449b;
            this.f13289c = 0;
            m55394a(iArr, objArr, i);
        }
        if (this.f13289c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m55396a(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m55392b(obj) >= 0;
    }

    /* renamed from: d */
    public V m55390d(int i) {
        Object[] objArr = this.f13288b;
        int i2 = i << 1;
        V v = (V) objArr[i2 + 1];
        int i3 = this.f13289c;
        int i4 = 0;
        if (i3 <= 1) {
            m55394a(this.f13287a, objArr, i3);
            this.f13287a = C5194gY.f15448a;
            this.f13288b = C5194gY.f15449b;
        } else {
            int i5 = i3 - 1;
            int[] iArr = this.f13287a;
            int i6 = 8;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i < i5) {
                    int[] iArr2 = this.f13287a;
                    int i7 = i + 1;
                    int i8 = i5 - i;
                    System.arraycopy(iArr2, i7, iArr2, i, i8);
                    Object[] objArr2 = this.f13288b;
                    System.arraycopy(objArr2, i7 << 1, objArr2, i2, i8 << 1);
                }
                Object[] objArr3 = this.f13288b;
                int i9 = i5 << 1;
                objArr3[i9] = null;
                objArr3[i9 + 1] = null;
            } else {
                if (i3 > 8) {
                    i6 = i3 + (i3 >> 1);
                }
                int[] iArr3 = this.f13287a;
                Object[] objArr4 = this.f13288b;
                m55399a(i6);
                if (i3 == this.f13289c) {
                    if (i > 0) {
                        System.arraycopy(iArr3, 0, this.f13287a, 0, i);
                        System.arraycopy(objArr4, 0, this.f13288b, 0, i2);
                    }
                    if (i < i5) {
                        int i10 = i + 1;
                        int i11 = i5 - i;
                        System.arraycopy(iArr3, i10, this.f13287a, i, i11);
                        System.arraycopy(objArr4, i10 << 1, this.f13288b, i2, i11 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
            i4 = i5;
        }
        if (i3 == this.f13289c) {
            this.f13289c = i4;
            return v;
        }
        throw new ConcurrentModificationException();
    }

    /* renamed from: e */
    public V m55389e(int i) {
        return (V) this.f13288b[(i << 1) + 1];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4568eV) {
            C4568eV eVVar = (C4568eV) obj;
            if (this.f13289c != eVVar.f13289c) {
                return false;
            }
            for (int i = 0; i < this.f13289c; i++) {
                try {
                    K c = m55391c(i);
                    V e = m55389e(i);
                    Object obj2 = eVVar.get(c);
                    if (e == null) {
                        if (obj2 != null || !eVVar.containsKey(c)) {
                            return false;
                        }
                    } else if (!e.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f13289c != map.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.f13289c; i2++) {
                try {
                    K c2 = m55391c(i2);
                    V e2 = m55389e(i2);
                    Object obj3 = map.get(c2);
                    if (e2 == null) {
                        if (obj3 != null || !map.containsKey(c2)) {
                            return false;
                        }
                    } else if (!e2.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public V get(Object obj) {
        int a = m55396a(obj);
        if (a >= 0) {
            return (V) this.f13288b[(a << 1) + 1];
        }
        return null;
    }

    public int hashCode() {
        int[] iArr = this.f13287a;
        Object[] objArr = this.f13288b;
        int i = this.f13289c;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            i4 += (obj == null ? 0 : obj.hashCode()) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return i4;
    }

    public boolean isEmpty() {
        return this.f13289c <= 0;
    }

    public V put(K k, V v) {
        int i;
        int i2;
        int i3 = this.f13289c;
        if (k == null) {
            i2 = m55400a();
            i = 0;
        } else {
            int hashCode = k.hashCode();
            i2 = m55395a(k, hashCode);
            i = hashCode;
        }
        if (i2 >= 0) {
            int i4 = (i2 << 1) + 1;
            Object[] objArr = this.f13288b;
            V v2 = (V) objArr[i4];
            objArr[i4] = v;
            return v2;
        }
        int i5 = i2 ^ (-1);
        if (i3 >= this.f13287a.length) {
            int i6 = 4;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 >= 4) {
                i6 = 8;
            }
            int[] iArr = this.f13287a;
            Object[] objArr2 = this.f13288b;
            m55399a(i6);
            if (i3 == this.f13289c) {
                int[] iArr2 = this.f13287a;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.f13288b, 0, objArr2.length);
                }
                m55394a(iArr, objArr2, i3);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i5 < i3) {
            int[] iArr3 = this.f13287a;
            int i7 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i7, i3 - i5);
            Object[] objArr3 = this.f13288b;
            System.arraycopy(objArr3, i5 << 1, objArr3, i7 << 1, (this.f13289c - i5) << 1);
        }
        int i8 = this.f13289c;
        if (i3 == i8) {
            int[] iArr4 = this.f13287a;
            if (i5 < iArr4.length) {
                iArr4[i5] = i;
                Object[] objArr4 = this.f13288b;
                int i9 = i5 << 1;
                objArr4[i9] = k;
                objArr4[i9 + 1] = v;
                this.f13289c = i8 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public V remove(Object obj) {
        int a = m55396a(obj);
        if (a >= 0) {
            return m55390d(a);
        }
        return null;
    }

    public int size() {
        return this.f13289c;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f13289c * 28);
        sb.append('{');
        for (int i = 0; i < this.f13289c; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K c = m55391c(i);
            if (c != this) {
                sb.append(c);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V e = m55389e(i);
            if (e != this) {
                sb.append(e);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: a */
    public int m55400a() {
        int i = this.f13289c;
        if (i == 0) {
            return -1;
        }
        try {
            int a = C5194gY.m52367a(this.f13287a, i, 0);
            if (a < 0 || this.f13288b[a << 1] == null) {
                return a;
            }
            int i2 = a + 1;
            while (i2 < i && this.f13287a[i2] == 0) {
                if (this.f13288b[i2 << 1] == null) {
                    return i2;
                }
                i2++;
            }
            for (int i3 = a - 1; i3 >= 0 && this.f13287a[i3] == 0; i3--) {
                if (this.f13288b[i3 << 1] == null) {
                    return i3;
                }
            }
            return i2 ^ (-1);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
