package p006b.p020d;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* renamed from: b.d.g */
/* loaded from: classes.dex */
public class C0947g<K, V> {

    /* renamed from: a */
    static Object[] f4917a;

    /* renamed from: b */
    static int f4918b;

    /* renamed from: c */
    static Object[] f4919c;

    /* renamed from: d */
    static int f4920d;

    /* renamed from: e */
    int[] f4921e;

    /* renamed from: f */
    Object[] f4922f;

    /* renamed from: g */
    int f4923g;

    public C0947g() {
        this.f4921e = C0938c.f4886a;
        this.f4922f = C0938c.f4888c;
        this.f4923g = 0;
    }

    public C0947g(int i) {
        if (i == 0) {
            this.f4921e = C0938c.f4886a;
            this.f4922f = C0938c.f4888c;
        } else {
            m23581a(i);
        }
        this.f4923g = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0947g(C0947g<K, V> c0947g) {
        this();
        if (c0947g != 0) {
            mo13900j(c0947g);
        }
    }

    /* renamed from: a */
    private void m23581a(int i) {
        if (i == 8) {
            synchronized (C0947g.class) {
                Object[] objArr = f4919c;
                if (objArr != null) {
                    this.f4922f = objArr;
                    f4919c = (Object[]) objArr[0];
                    this.f4921e = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f4920d--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (C0947g.class) {
                Object[] objArr2 = f4917a;
                if (objArr2 != null) {
                    this.f4922f = objArr2;
                    f4917a = (Object[]) objArr2[0];
                    this.f4921e = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f4918b--;
                    return;
                }
            }
        }
        this.f4921e = new int[i];
        this.f4922f = new Object[i << 1];
    }

    /* renamed from: b */
    private static int m23580b(int[] iArr, int i, int i2) {
        try {
            return C0938c.m23627a(iArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: d */
    private static void m23578d(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C0947g.class) {
                if (f4920d < 10) {
                    objArr[0] = f4919c;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f4919c = objArr;
                    f4920d++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (C0947g.class) {
                if (f4918b < 10) {
                    objArr[0] = f4917a;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f4917a = objArr;
                    f4918b++;
                }
            }
        }
    }

    /* renamed from: c */
    public void m23579c(int i) {
        int i2 = this.f4923g;
        int[] iArr = this.f4921e;
        if (iArr.length < i) {
            Object[] objArr = this.f4922f;
            m23581a(i);
            if (this.f4923g > 0) {
                System.arraycopy(iArr, 0, this.f4921e, 0, i2);
                System.arraycopy(objArr, 0, this.f4922f, 0, i2 << 1);
            }
            m23578d(iArr, objArr, i2);
        }
        if (this.f4923g == i2) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    public void clear() {
        int i = this.f4923g;
        if (i > 0) {
            int[] iArr = this.f4921e;
            Object[] objArr = this.f4922f;
            this.f4921e = C0938c.f4886a;
            this.f4922f = C0938c.f4888c;
            this.f4923g = 0;
            m23578d(iArr, objArr, i);
        }
        if (this.f4923g <= 0) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    public boolean containsKey(Object obj) {
        return m23576f(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m23574h(obj) >= 0;
    }

    /* renamed from: e */
    int m23577e(Object obj, int i) {
        int i2 = this.f4923g;
        if (i2 == 0) {
            return -1;
        }
        int m23580b = m23580b(this.f4921e, i2, i);
        if (m23580b < 0 || obj.equals(this.f4922f[m23580b << 1])) {
            return m23580b;
        }
        int i3 = m23580b + 1;
        while (i3 < i2 && this.f4921e[i3] == i) {
            if (obj.equals(this.f4922f[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = m23580b - 1; i4 >= 0 && this.f4921e[i4] == i; i4--) {
            if (obj.equals(this.f4922f[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0947g) {
            C0947g c0947g = (C0947g) obj;
            if (size() != c0947g.size()) {
                return false;
            }
            for (int i = 0; i < this.f4923g; i++) {
                try {
                    K m23573i = m23573i(i);
                    V m23572m = m23572m(i);
                    Object obj2 = c0947g.get(m23573i);
                    if (m23572m == null) {
                        if (obj2 != null || !c0947g.containsKey(m23573i)) {
                            return false;
                        }
                    } else if (!m23572m.equals(obj2)) {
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
            for (int i2 = 0; i2 < this.f4923g; i2++) {
                try {
                    K m23573i2 = m23573i(i2);
                    V m23572m2 = m23572m(i2);
                    Object obj3 = map.get(m23573i2);
                    if (m23572m2 == null) {
                        if (obj3 != null || !map.containsKey(m23573i2)) {
                            return false;
                        }
                    } else if (!m23572m2.equals(obj3)) {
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
    public int m23576f(Object obj) {
        return obj == null ? m23575g() : m23577e(obj, obj.hashCode());
    }

    /* renamed from: g */
    int m23575g() {
        int i = this.f4923g;
        if (i == 0) {
            return -1;
        }
        int m23580b = m23580b(this.f4921e, i, 0);
        if (m23580b < 0 || this.f4922f[m23580b << 1] == null) {
            return m23580b;
        }
        int i2 = m23580b + 1;
        while (i2 < i && this.f4921e[i2] == 0) {
            if (this.f4922f[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = m23580b - 1; i3 >= 0 && this.f4921e[i3] == 0; i3--) {
            if (this.f4922f[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v) {
        int m23576f = m23576f(obj);
        return m23576f >= 0 ? (V) this.f4922f[(m23576f << 1) + 1] : v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m23574h(Object obj) {
        int i = this.f4923g * 2;
        Object[] objArr = this.f4922f;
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
        int[] iArr = this.f4921e;
        Object[] objArr = this.f4922f;
        int i = this.f4923g;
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
    public K m23573i(int i) {
        return (K) this.f4922f[i << 1];
    }

    public boolean isEmpty() {
        return this.f4923g <= 0;
    }

    /* renamed from: j */
    public void mo13900j(C0947g<? extends K, ? extends V> c0947g) {
        int i = c0947g.f4923g;
        m23579c(this.f4923g + i);
        if (this.f4923g != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(c0947g.m23573i(i2), c0947g.m23572m(i2));
            }
        } else if (i > 0) {
            System.arraycopy(c0947g.f4921e, 0, this.f4921e, 0, i);
            System.arraycopy(c0947g.f4922f, 0, this.f4922f, 0, i << 1);
            this.f4923g = i;
        }
    }

    /* renamed from: k */
    public V mo13899k(int i) {
        Object[] objArr = this.f4922f;
        int i2 = i << 1;
        V v = (V) objArr[i2 + 1];
        int i3 = this.f4923g;
        int i4 = 0;
        if (i3 <= 1) {
            m23578d(this.f4921e, objArr, i3);
            this.f4921e = C0938c.f4886a;
            this.f4922f = C0938c.f4888c;
        } else {
            int i5 = i3 - 1;
            int[] iArr = this.f4921e;
            int i6 = 8;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i < i5) {
                    int i7 = i + 1;
                    int i8 = i5 - i;
                    System.arraycopy(iArr, i7, iArr, i, i8);
                    Object[] objArr2 = this.f4922f;
                    System.arraycopy(objArr2, i7 << 1, objArr2, i2, i8 << 1);
                }
                Object[] objArr3 = this.f4922f;
                int i9 = i5 << 1;
                objArr3[i9] = null;
                objArr3[i9 + 1] = null;
            } else {
                if (i3 > 8) {
                    i6 = i3 + (i3 >> 1);
                }
                m23581a(i6);
                if (i3 != this.f4923g) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.f4921e, 0, i);
                    System.arraycopy(objArr, 0, this.f4922f, 0, i2);
                }
                if (i < i5) {
                    int i10 = i + 1;
                    int i11 = i5 - i;
                    System.arraycopy(iArr, i10, this.f4921e, i, i11);
                    System.arraycopy(objArr, i10 << 1, this.f4922f, i2, i11 << 1);
                }
            }
            i4 = i5;
        }
        if (i3 == this.f4923g) {
            this.f4923g = i4;
            return v;
        }
        throw new ConcurrentModificationException();
    }

    /* renamed from: l */
    public V mo13898l(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f4922f;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    /* renamed from: m */
    public V m23572m(int i) {
        return (V) this.f4922f[(i << 1) + 1];
    }

    public V put(K k, V v) {
        int i;
        int m23577e;
        int i2 = this.f4923g;
        if (k == null) {
            m23577e = m23575g();
            i = 0;
        } else {
            int hashCode = k.hashCode();
            i = hashCode;
            m23577e = m23577e(k, hashCode);
        }
        if (m23577e >= 0) {
            int i3 = (m23577e << 1) + 1;
            Object[] objArr = this.f4922f;
            V v2 = (V) objArr[i3];
            objArr[i3] = v;
            return v2;
        }
        int i4 = ~m23577e;
        int[] iArr = this.f4921e;
        if (i2 >= iArr.length) {
            int i5 = 4;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 >= 4) {
                i5 = 8;
            }
            Object[] objArr2 = this.f4922f;
            m23581a(i5);
            if (i2 != this.f4923g) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f4921e;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f4922f, 0, objArr2.length);
            }
            m23578d(iArr, objArr2, i2);
        }
        if (i4 < i2) {
            int[] iArr3 = this.f4921e;
            int i6 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i6, i2 - i4);
            Object[] objArr3 = this.f4922f;
            System.arraycopy(objArr3, i4 << 1, objArr3, i6 << 1, (this.f4923g - i4) << 1);
        }
        int i7 = this.f4923g;
        if (i2 == i7) {
            int[] iArr4 = this.f4921e;
            if (i4 < iArr4.length) {
                iArr4[i4] = i;
                Object[] objArr4 = this.f4922f;
                int i8 = i4 << 1;
                objArr4[i8] = k;
                objArr4[i8 + 1] = v;
                this.f4923g = i7 + 1;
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
        int m23576f = m23576f(obj);
        if (m23576f >= 0) {
            return mo13899k(m23576f);
        }
        return null;
    }

    public boolean remove(Object obj, Object obj2) {
        int m23576f = m23576f(obj);
        if (m23576f >= 0) {
            V m23572m = m23572m(m23576f);
            if (obj2 != m23572m && (obj2 == null || !obj2.equals(m23572m))) {
                return false;
            }
            mo13899k(m23576f);
            return true;
        }
        return false;
    }

    public V replace(K k, V v) {
        int m23576f = m23576f(k);
        if (m23576f >= 0) {
            return mo13898l(m23576f, v);
        }
        return null;
    }

    public boolean replace(K k, V v, V v2) {
        int m23576f = m23576f(k);
        if (m23576f >= 0) {
            V m23572m = m23572m(m23576f);
            if (m23572m != v && (v == null || !v.equals(m23572m))) {
                return false;
            }
            mo13898l(m23576f, v2);
            return true;
        }
        return false;
    }

    public int size() {
        return this.f4923g;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4923g * 28);
        sb.append('{');
        for (int i = 0; i < this.f4923g; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K m23573i = m23573i(i);
            if (m23573i != this) {
                sb.append(m23573i);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V m23572m = m23572m(i);
            if (m23572m != this) {
                sb.append(m23572m);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
