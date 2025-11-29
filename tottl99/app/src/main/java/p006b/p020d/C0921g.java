package p006b.p020d;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* renamed from: b.d.g */
/* loaded from: classes.dex */
public class C0921g<K, V> {

    /* renamed from: a */
    static Object[] f4926a;

    /* renamed from: b */
    static int f4927b;

    /* renamed from: c */
    static Object[] f4928c;

    /* renamed from: d */
    static int f4929d;

    /* renamed from: e */
    int[] f4930e;

    /* renamed from: f */
    Object[] f4931f;

    /* renamed from: g */
    int f4932g;

    public C0921g() {
        this.f4930e = C0912c.f4895a;
        this.f4931f = C0912c.f4897c;
        this.f4932g = 0;
    }

    public C0921g(int i) {
        if (i == 0) {
            this.f4930e = C0912c.f4895a;
            this.f4931f = C0912c.f4897c;
        } else {
            m5135a(i);
        }
        this.f4932g = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0921g(C0921g<K, V> c0921g) {
        this();
        if (c0921g != 0) {
            mo5386j(c0921g);
        }
    }

    /* renamed from: a */
    private void m5135a(int i) {
        if (i == 8) {
            synchronized (C0921g.class) {
                Object[] objArr = f4928c;
                if (objArr != null) {
                    this.f4931f = objArr;
                    f4928c = (Object[]) objArr[0];
                    this.f4930e = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f4929d--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (C0921g.class) {
                Object[] objArr2 = f4926a;
                if (objArr2 != null) {
                    this.f4931f = objArr2;
                    f4926a = (Object[]) objArr2[0];
                    this.f4930e = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f4927b--;
                    return;
                }
            }
        }
        this.f4930e = new int[i];
        this.f4931f = new Object[i << 1];
    }

    /* renamed from: b */
    private static int m5136b(int[] iArr, int i, int i2) {
        try {
            return C0912c.m5089a(iArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: d */
    private static void m5137d(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C0921g.class) {
                if (f4929d < 10) {
                    objArr[0] = f4928c;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f4928c = objArr;
                    f4929d++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (C0921g.class) {
                if (f4927b < 10) {
                    objArr[0] = f4926a;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f4926a = objArr;
                    f4927b++;
                }
            }
        }
    }

    /* renamed from: c */
    public void mo5372c(int i) {
        int i2 = this.f4932g;
        int[] iArr = this.f4930e;
        if (iArr.length < i) {
            Object[] objArr = this.f4931f;
            m5135a(i);
            if (this.f4932g > 0) {
                System.arraycopy(iArr, 0, this.f4930e, 0, i2);
                System.arraycopy(objArr, 0, this.f4931f, 0, i2 << 1);
            }
            m5137d(iArr, objArr, i2);
        }
        if (this.f4932g == i2) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    public void clear() {
        int i = this.f4932g;
        if (i > 0) {
            int[] iArr = this.f4930e;
            Object[] objArr = this.f4931f;
            this.f4930e = C0912c.f4895a;
            this.f4931f = C0912c.f4897c;
            this.f4932g = 0;
            m5137d(iArr, objArr, i);
        }
        if (this.f4932g <= 0) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    public boolean containsKey(Object obj) {
        return mo5378f(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return mo5382h(obj) >= 0;
    }

    /* renamed from: e */
    int mo5376e(Object obj, int i) {
        int i2 = this.f4932g;
        if (i2 == 0) {
            return -1;
        }
        int m5136b = m5136b(this.f4930e, i2, i);
        if (m5136b < 0 || obj.equals(this.f4931f[m5136b << 1])) {
            return m5136b;
        }
        int i3 = m5136b + 1;
        while (i3 < i2 && this.f4930e[i3] == i) {
            if (obj.equals(this.f4931f[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = m5136b - 1; i4 >= 0 && this.f4930e[i4] == i; i4--) {
            if (obj.equals(this.f4931f[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0921g) {
            C0921g c0921g = (C0921g) obj;
            if (size() != c0921g.size()) {
                return false;
            }
            for (int i = 0; i < this.f4932g; i++) {
                try {
                    K mo5384i = mo5384i(i);
                    V mo5389m = mo5389m(i);
                    Object obj2 = c0921g.get(mo5384i);
                    if (mo5389m == null) {
                        if (obj2 != null || !c0921g.containsKey(mo5384i)) {
                            return false;
                        }
                    } else if (!mo5389m.equals(obj2)) {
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
            for (int i2 = 0; i2 < this.f4932g; i2++) {
                try {
                    K mo5384i2 = mo5384i(i2);
                    V mo5389m2 = mo5389m(i2);
                    Object obj3 = map.get(mo5384i2);
                    if (mo5389m2 == null) {
                        if (obj3 != null || !map.containsKey(mo5384i2)) {
                            return false;
                        }
                    } else if (!mo5389m2.equals(obj3)) {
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
    public int mo5378f(Object obj) {
        return obj == null ? mo5379g() : mo5376e(obj, obj.hashCode());
    }

    /* renamed from: g */
    int mo5379g() {
        int i = this.f4932g;
        if (i == 0) {
            return -1;
        }
        int m5136b = m5136b(this.f4930e, i, 0);
        if (m5136b < 0 || this.f4931f[m5136b << 1] == null) {
            return m5136b;
        }
        int i2 = m5136b + 1;
        while (i2 < i && this.f4930e[i2] == 0) {
            if (this.f4931f[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = m5136b - 1; i3 >= 0 && this.f4930e[i3] == 0; i3--) {
            if (this.f4931f[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v) {
        int mo5378f = mo5378f(obj);
        return mo5378f >= 0 ? (V) this.f4931f[(mo5378f << 1) + 1] : v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int mo5382h(Object obj) {
        int i = this.f4932g * 2;
        Object[] objArr = this.f4931f;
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
        int[] iArr = this.f4930e;
        Object[] objArr = this.f4931f;
        int i = this.f4932g;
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
    public K mo5384i(int i) {
        return (K) this.f4931f[i << 1];
    }

    public boolean isEmpty() {
        return this.f4932g <= 0;
    }

    /* renamed from: j */
    public void mo5386j(C0921g<? extends K, ? extends V> c0921g) {
        int i = c0921g.f4932g;
        mo5372c(this.f4932g + i);
        if (this.f4932g != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(c0921g.mo5384i(i2), c0921g.mo5389m(i2));
            }
        } else if (i > 0) {
            System.arraycopy(c0921g.f4930e, 0, this.f4930e, 0, i);
            System.arraycopy(c0921g.f4931f, 0, this.f4931f, 0, i << 1);
            this.f4932g = i;
        }
    }

    /* renamed from: k */
    public V mo5387k(int i) {
        Object[] objArr = this.f4931f;
        int i2 = i << 1;
        V v = (V) objArr[i2 + 1];
        int i3 = this.f4932g;
        int i4 = 0;
        if (i3 <= 1) {
            m5137d(this.f4930e, objArr, i3);
            this.f4930e = C0912c.f4895a;
            this.f4931f = C0912c.f4897c;
        } else {
            int i5 = i3 - 1;
            int[] iArr = this.f4930e;
            int i6 = 8;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i < i5) {
                    int i7 = i + 1;
                    int i8 = i5 - i;
                    System.arraycopy(iArr, i7, iArr, i, i8);
                    Object[] objArr2 = this.f4931f;
                    System.arraycopy(objArr2, i7 << 1, objArr2, i2, i8 << 1);
                }
                Object[] objArr3 = this.f4931f;
                int i9 = i5 << 1;
                objArr3[i9] = null;
                objArr3[i9 + 1] = null;
            } else {
                if (i3 > 8) {
                    i6 = i3 + (i3 >> 1);
                }
                m5135a(i6);
                if (i3 != this.f4932g) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.f4930e, 0, i);
                    System.arraycopy(objArr, 0, this.f4931f, 0, i2);
                }
                if (i < i5) {
                    int i10 = i + 1;
                    int i11 = i5 - i;
                    System.arraycopy(iArr, i10, this.f4930e, i, i11);
                    System.arraycopy(objArr, i10 << 1, this.f4931f, i2, i11 << 1);
                }
            }
            i4 = i5;
        }
        if (i3 == this.f4932g) {
            this.f4932g = i4;
            return v;
        }
        throw new ConcurrentModificationException();
    }

    /* renamed from: l */
    public V mo5388l(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f4931f;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    /* renamed from: m */
    public V mo5389m(int i) {
        return (V) this.f4931f[(i << 1) + 1];
    }

    public V put(K k, V v) {
        int i;
        int mo5376e;
        int i2 = this.f4932g;
        if (k == null) {
            mo5376e = mo5379g();
            i = 0;
        } else {
            int hashCode = k.hashCode();
            i = hashCode;
            mo5376e = mo5376e(k, hashCode);
        }
        if (mo5376e >= 0) {
            int i3 = (mo5376e << 1) + 1;
            Object[] objArr = this.f4931f;
            V v2 = (V) objArr[i3];
            objArr[i3] = v;
            return v2;
        }
        int i4 = ~mo5376e;
        int[] iArr = this.f4930e;
        if (i2 >= iArr.length) {
            int i5 = 4;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 >= 4) {
                i5 = 8;
            }
            Object[] objArr2 = this.f4931f;
            m5135a(i5);
            if (i2 != this.f4932g) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f4930e;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f4931f, 0, objArr2.length);
            }
            m5137d(iArr, objArr2, i2);
        }
        if (i4 < i2) {
            int[] iArr3 = this.f4930e;
            int i6 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i6, i2 - i4);
            Object[] objArr3 = this.f4931f;
            System.arraycopy(objArr3, i4 << 1, objArr3, i6 << 1, (this.f4932g - i4) << 1);
        }
        int i7 = this.f4932g;
        if (i2 == i7) {
            int[] iArr4 = this.f4930e;
            if (i4 < iArr4.length) {
                iArr4[i4] = i;
                Object[] objArr4 = this.f4931f;
                int i8 = i4 << 1;
                objArr4[i8] = k;
                objArr4[i8 + 1] = v;
                this.f4932g = i7 + 1;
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
        int mo5378f = mo5378f(obj);
        if (mo5378f >= 0) {
            return mo5387k(mo5378f);
        }
        return null;
    }

    public boolean remove(Object obj, Object obj2) {
        int mo5378f = mo5378f(obj);
        if (mo5378f >= 0) {
            V mo5389m = mo5389m(mo5378f);
            if (obj2 != mo5389m && (obj2 == null || !obj2.equals(mo5389m))) {
                return false;
            }
            mo5387k(mo5378f);
            return true;
        }
        return false;
    }

    public V replace(K k, V v) {
        int mo5378f = mo5378f(k);
        if (mo5378f >= 0) {
            return mo5388l(mo5378f, v);
        }
        return null;
    }

    public boolean replace(K k, V v, V v2) {
        int mo5378f = mo5378f(k);
        if (mo5378f >= 0) {
            V mo5389m = mo5389m(mo5378f);
            if (mo5389m != v && (v == null || !v.equals(mo5389m))) {
                return false;
            }
            mo5388l(mo5378f, v2);
            return true;
        }
        return false;
    }

    public int size() {
        return this.f4932g;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4932g * 28);
        sb.append('{');
        for (int i = 0; i < this.f4932g; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K mo5384i = mo5384i(i);
            if (mo5384i != this) {
                sb.append(mo5384i);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V mo5389m = mo5389m(i);
            if (mo5389m != this) {
                sb.append(mo5389m);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
