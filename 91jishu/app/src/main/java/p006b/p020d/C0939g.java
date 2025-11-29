package p006b.p020d;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* renamed from: b.d.g */
/* loaded from: classes.dex */
public class C0939g<K, V> {

    /* renamed from: a */
    static Object[] f4932a;

    /* renamed from: b */
    static int f4933b;

    /* renamed from: c */
    static Object[] f4934c;

    /* renamed from: d */
    static int f4935d;

    /* renamed from: e */
    int[] f4936e;

    /* renamed from: f */
    Object[] f4937f;

    /* renamed from: g */
    int f4938g;

    public C0939g() {
        this.f4936e = C0930c.f4901a;
        this.f4937f = C0930c.f4903c;
        this.f4938g = 0;
    }

    public C0939g(int i) {
        if (i == 0) {
            this.f4936e = C0930c.f4901a;
            this.f4937f = C0930c.f4903c;
        } else {
            m22536a(i);
        }
        this.f4938g = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0939g(C0939g<K, V> c0939g) {
        this();
        if (c0939g != 0) {
            mo12989j(c0939g);
        }
    }

    /* renamed from: a */
    private void m22536a(int i) {
        if (i == 8) {
            synchronized (C0939g.class) {
                Object[] objArr = f4934c;
                if (objArr != null) {
                    this.f4937f = objArr;
                    f4934c = (Object[]) objArr[0];
                    this.f4936e = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f4935d--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (C0939g.class) {
                Object[] objArr2 = f4932a;
                if (objArr2 != null) {
                    this.f4937f = objArr2;
                    f4932a = (Object[]) objArr2[0];
                    this.f4936e = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f4933b--;
                    return;
                }
            }
        }
        this.f4936e = new int[i];
        this.f4937f = new Object[i << 1];
    }

    /* renamed from: b */
    private static int m22535b(int[] iArr, int i, int i2) {
        try {
            return C0930c.m22582a(iArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: d */
    private static void m22533d(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C0939g.class) {
                if (f4935d < 10) {
                    objArr[0] = f4934c;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f4934c = objArr;
                    f4935d++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (C0939g.class) {
                if (f4933b < 10) {
                    objArr[0] = f4932a;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f4932a = objArr;
                    f4933b++;
                }
            }
        }
    }

    /* renamed from: c */
    public void m22534c(int i) {
        int i2 = this.f4938g;
        int[] iArr = this.f4936e;
        if (iArr.length < i) {
            Object[] objArr = this.f4937f;
            m22536a(i);
            if (this.f4938g > 0) {
                System.arraycopy(iArr, 0, this.f4936e, 0, i2);
                System.arraycopy(objArr, 0, this.f4937f, 0, i2 << 1);
            }
            m22533d(iArr, objArr, i2);
        }
        if (this.f4938g == i2) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    public void clear() {
        int i = this.f4938g;
        if (i > 0) {
            int[] iArr = this.f4936e;
            Object[] objArr = this.f4937f;
            this.f4936e = C0930c.f4901a;
            this.f4937f = C0930c.f4903c;
            this.f4938g = 0;
            m22533d(iArr, objArr, i);
        }
        if (this.f4938g <= 0) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    public boolean containsKey(Object obj) {
        return m22531f(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m22529h(obj) >= 0;
    }

    /* renamed from: e */
    int m22532e(Object obj, int i) {
        int i2 = this.f4938g;
        if (i2 == 0) {
            return -1;
        }
        int m22535b = m22535b(this.f4936e, i2, i);
        if (m22535b < 0 || obj.equals(this.f4937f[m22535b << 1])) {
            return m22535b;
        }
        int i3 = m22535b + 1;
        while (i3 < i2 && this.f4936e[i3] == i) {
            if (obj.equals(this.f4937f[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = m22535b - 1; i4 >= 0 && this.f4936e[i4] == i; i4--) {
            if (obj.equals(this.f4937f[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0939g) {
            C0939g c0939g = (C0939g) obj;
            if (size() != c0939g.size()) {
                return false;
            }
            for (int i = 0; i < this.f4938g; i++) {
                try {
                    K m22528i = m22528i(i);
                    V m22527m = m22527m(i);
                    Object obj2 = c0939g.get(m22528i);
                    if (m22527m == null) {
                        if (obj2 != null || !c0939g.containsKey(m22528i)) {
                            return false;
                        }
                    } else if (!m22527m.equals(obj2)) {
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
            if (size() != map.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.f4938g; i2++) {
                try {
                    K m22528i2 = m22528i(i2);
                    V m22527m2 = m22527m(i2);
                    Object obj3 = map.get(m22528i2);
                    if (m22527m2 == null) {
                        if (obj3 != null || !map.containsKey(m22528i2)) {
                            return false;
                        }
                    } else if (!m22527m2.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public int m22531f(Object obj) {
        return obj == null ? m22530g() : m22532e(obj, obj.hashCode());
    }

    /* renamed from: g */
    int m22530g() {
        int i = this.f4938g;
        if (i == 0) {
            return -1;
        }
        int m22535b = m22535b(this.f4936e, i, 0);
        if (m22535b < 0 || this.f4937f[m22535b << 1] == null) {
            return m22535b;
        }
        int i2 = m22535b + 1;
        while (i2 < i && this.f4936e[i2] == 0) {
            if (this.f4937f[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = m22535b - 1; i3 >= 0 && this.f4936e[i3] == 0; i3--) {
            if (this.f4937f[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v) {
        int m22531f = m22531f(obj);
        return m22531f >= 0 ? (V) this.f4937f[(m22531f << 1) + 1] : v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m22529h(Object obj) {
        int i = this.f4938g * 2;
        Object[] objArr = this.f4937f;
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

    public int hashCode() {
        int[] iArr = this.f4936e;
        Object[] objArr = this.f4937f;
        int i = this.f4938g;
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

    /* renamed from: i */
    public K m22528i(int i) {
        return (K) this.f4937f[i << 1];
    }

    public boolean isEmpty() {
        return this.f4938g <= 0;
    }

    /* renamed from: j */
    public void mo12989j(C0939g<? extends K, ? extends V> c0939g) {
        int i = c0939g.f4938g;
        m22534c(this.f4938g + i);
        if (this.f4938g != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(c0939g.m22528i(i2), c0939g.m22527m(i2));
            }
        } else if (i > 0) {
            System.arraycopy(c0939g.f4936e, 0, this.f4936e, 0, i);
            System.arraycopy(c0939g.f4937f, 0, this.f4937f, 0, i << 1);
            this.f4938g = i;
        }
    }

    /* renamed from: k */
    public V mo12988k(int i) {
        Object[] objArr = this.f4937f;
        int i2 = i << 1;
        V v = (V) objArr[i2 + 1];
        int i3 = this.f4938g;
        int i4 = 0;
        if (i3 <= 1) {
            m22533d(this.f4936e, objArr, i3);
            this.f4936e = C0930c.f4901a;
            this.f4937f = C0930c.f4903c;
        } else {
            int i5 = i3 - 1;
            int[] iArr = this.f4936e;
            int i6 = 8;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i < i5) {
                    int i7 = i + 1;
                    int i8 = i5 - i;
                    System.arraycopy(iArr, i7, iArr, i, i8);
                    Object[] objArr2 = this.f4937f;
                    System.arraycopy(objArr2, i7 << 1, objArr2, i2, i8 << 1);
                }
                Object[] objArr3 = this.f4937f;
                int i9 = i5 << 1;
                objArr3[i9] = null;
                objArr3[i9 + 1] = null;
            } else {
                if (i3 > 8) {
                    i6 = i3 + (i3 >> 1);
                }
                m22536a(i6);
                if (i3 != this.f4938g) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.f4936e, 0, i);
                    System.arraycopy(objArr, 0, this.f4937f, 0, i2);
                }
                if (i < i5) {
                    int i10 = i + 1;
                    int i11 = i5 - i;
                    System.arraycopy(iArr, i10, this.f4936e, i, i11);
                    System.arraycopy(objArr, i10 << 1, this.f4937f, i2, i11 << 1);
                }
            }
            i4 = i5;
        }
        if (i3 == this.f4938g) {
            this.f4938g = i4;
            return v;
        }
        throw new ConcurrentModificationException();
    }

    /* renamed from: l */
    public V mo12987l(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f4937f;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    /* renamed from: m */
    public V m22527m(int i) {
        return (V) this.f4937f[(i << 1) + 1];
    }

    public V put(K k, V v) {
        int i;
        int m22532e;
        int i2 = this.f4938g;
        if (k == null) {
            m22532e = m22530g();
            i = 0;
        } else {
            int hashCode = k.hashCode();
            i = hashCode;
            m22532e = m22532e(k, hashCode);
        }
        if (m22532e >= 0) {
            int i3 = (m22532e << 1) + 1;
            Object[] objArr = this.f4937f;
            V v2 = (V) objArr[i3];
            objArr[i3] = v;
            return v2;
        }
        int i4 = ~m22532e;
        int[] iArr = this.f4936e;
        if (i2 >= iArr.length) {
            int i5 = 4;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 >= 4) {
                i5 = 8;
            }
            Object[] objArr2 = this.f4937f;
            m22536a(i5);
            if (i2 != this.f4938g) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f4936e;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f4937f, 0, objArr2.length);
            }
            m22533d(iArr, objArr2, i2);
        }
        if (i4 < i2) {
            int[] iArr3 = this.f4936e;
            int i6 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i6, i2 - i4);
            Object[] objArr3 = this.f4937f;
            System.arraycopy(objArr3, i4 << 1, objArr3, i6 << 1, (this.f4938g - i4) << 1);
        }
        int i7 = this.f4938g;
        if (i2 == i7) {
            int[] iArr4 = this.f4936e;
            if (i4 < iArr4.length) {
                iArr4[i4] = i;
                Object[] objArr4 = this.f4937f;
                int i8 = i4 << 1;
                objArr4[i8] = k;
                objArr4[i8 + 1] = v;
                this.f4938g = i7 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public V putIfAbsent(K k, V v) {
        V v2 = get(k);
        return v2 == null ? put(k, v) : v2;
    }

    public V remove(Object obj) {
        int m22531f = m22531f(obj);
        if (m22531f >= 0) {
            return mo12988k(m22531f);
        }
        return null;
    }

    public boolean remove(Object obj, Object obj2) {
        int m22531f = m22531f(obj);
        if (m22531f >= 0) {
            V m22527m = m22527m(m22531f);
            if (obj2 != m22527m && (obj2 == null || !obj2.equals(m22527m))) {
                return false;
            }
            mo12988k(m22531f);
            return true;
        }
        return false;
    }

    public V replace(K k, V v) {
        int m22531f = m22531f(k);
        if (m22531f >= 0) {
            return mo12987l(m22531f, v);
        }
        return null;
    }

    public boolean replace(K k, V v, V v2) {
        int m22531f = m22531f(k);
        if (m22531f >= 0) {
            V m22527m = m22527m(m22531f);
            if (m22527m != v && (v == null || !v.equals(m22527m))) {
                return false;
            }
            mo12987l(m22531f, v2);
            return true;
        }
        return false;
    }

    public int size() {
        return this.f4938g;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4938g * 28);
        sb.append('{');
        for (int i = 0; i < this.f4938g; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K m22528i = m22528i(i);
            if (m22528i != this) {
                sb.append(m22528i);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V m22527m = m22527m(i);
            if (m22527m != this) {
                sb.append(m22527m);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
