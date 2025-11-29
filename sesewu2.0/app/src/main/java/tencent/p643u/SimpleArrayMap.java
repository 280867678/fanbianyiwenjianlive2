package tencent.p643u;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* renamed from: tencent.u.h */
/* loaded from: classes.dex */
public class SimpleArrayMap<K, V> {

    /* renamed from: d */
    public static Object[] f20927d;

    /* renamed from: e */
    public static int f20928e;

    /* renamed from: f */
    public static Object[] f20929f;

    /* renamed from: g */
    public static int f20930g;

    /* renamed from: a */
    public int[] f20931a;

    /* renamed from: b */
    public Object[] f20932b;

    /* renamed from: c */
    public int f20933c;

    public SimpleArrayMap() {
        this.f20931a = ContainerHelpers.f20901a;
        this.f20932b = ContainerHelpers.f20903c;
        this.f20933c = 0;
    }

    /* renamed from: c */
    public static void m3235c(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (SimpleArrayMap.class) {
                if (f20930g < 10) {
                    objArr[0] = f20929f;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f20929f = objArr;
                    f20930g++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (SimpleArrayMap.class) {
                if (f20928e < 10) {
                    objArr[0] = f20927d;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f20927d = objArr;
                    f20928e++;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m3237a(int i) {
        if (i == 8) {
            synchronized (SimpleArrayMap.class) {
                Object[] objArr = f20929f;
                if (objArr != null) {
                    this.f20932b = objArr;
                    f20929f = (Object[]) objArr[0];
                    this.f20931a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f20930g--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (SimpleArrayMap.class) {
                Object[] objArr2 = f20927d;
                if (objArr2 != null) {
                    this.f20932b = objArr2;
                    f20927d = (Object[]) objArr2[0];
                    this.f20931a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f20928e--;
                    return;
                }
            }
        }
        this.f20931a = new int[i];
        this.f20932b = new Object[i << 1];
    }

    /* renamed from: b */
    public void m3236b(int i) {
        int i2 = this.f20933c;
        int[] iArr = this.f20931a;
        if (iArr.length < i) {
            Object[] objArr = this.f20932b;
            m3237a(i);
            if (this.f20933c > 0) {
                System.arraycopy(iArr, 0, this.f20931a, 0, i2);
                System.arraycopy(objArr, 0, this.f20932b, 0, i2 << 1);
            }
            m3235c(iArr, objArr, i2);
        }
        if (this.f20933c != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i = this.f20933c;
        if (i > 0) {
            int[] iArr = this.f20931a;
            Object[] objArr = this.f20932b;
            this.f20931a = ContainerHelpers.f20901a;
            this.f20932b = ContainerHelpers.f20903c;
            this.f20933c = 0;
            m3235c(iArr, objArr, i);
        }
        if (this.f20933c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m3233e(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m3231g(obj) >= 0;
    }

    /* renamed from: d */
    public int m3234d(Object obj, int i) {
        int i2 = this.f20933c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = ContainerHelpers.m3272a(this.f20931a, i2, i);
            if (a < 0 || obj.equals(this.f20932b[a << 1])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && this.f20931a[i3] == i) {
                if (obj.equals(this.f20932b[i3 << 1])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && this.f20931a[i4] == i; i4--) {
                if (obj.equals(this.f20932b[i4 << 1])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: e */
    public int m3233e(Object obj) {
        return obj == null ? m3232f() : m3234d(obj, obj.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SimpleArrayMap) {
            SimpleArrayMap hVar = (SimpleArrayMap) obj;
            if (this.f20933c != hVar.f20933c) {
                return false;
            }
            for (int i = 0; i < this.f20933c; i++) {
                try {
                    K h = m3230h(i);
                    V l = m3226l(i);
                    Object obj2 = hVar.get(h);
                    if (l == null) {
                        if (obj2 != null || !hVar.containsKey(h)) {
                            return false;
                        }
                    } else if (!l.equals(obj2)) {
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
            if (this.f20933c != map.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.f20933c; i2++) {
                try {
                    K h2 = m3230h(i2);
                    V l2 = m3226l(i2);
                    Object obj3 = map.get(h2);
                    if (l2 == null) {
                        if (obj3 != null || !map.containsKey(h2)) {
                            return false;
                        }
                    } else if (!l2.equals(obj3)) {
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
    public int m3232f() {
        int i = this.f20933c;
        if (i == 0) {
            return -1;
        }
        try {
            int a = ContainerHelpers.m3272a(this.f20931a, i, 0);
            if (a < 0 || this.f20932b[a << 1] == null) {
                return a;
            }
            int i2 = a + 1;
            while (i2 < i && this.f20931a[i2] == 0) {
                if (this.f20932b[i2 << 1] == null) {
                    return i2;
                }
                i2++;
            }
            for (int i3 = a - 1; i3 >= 0 && this.f20931a[i3] == 0; i3--) {
                if (this.f20932b[i3 << 1] == null) {
                    return i3;
                }
            }
            return ~i2;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: g */
    public int m3231g(Object obj) {
        int i = this.f20933c * 2;
        Object[] objArr = this.f20932b;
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

    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v) {
        int e = m3233e(obj);
        return e >= 0 ? (V) this.f20932b[(e << 1) + 1] : v;
    }

    /* renamed from: h */
    public K m3230h(int i) {
        return (K) this.f20932b[i << 1];
    }

    public int hashCode() {
        int[] iArr = this.f20931a;
        Object[] objArr = this.f20932b;
        int i = this.f20933c;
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
    public void mo3229i(SimpleArrayMap<? extends K, ? extends V> hVar) {
        int i = hVar.f20933c;
        m3236b(this.f20933c + i);
        if (this.f20933c != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(hVar.m3230h(i2), hVar.m3226l(i2));
            }
        } else if (i > 0) {
            System.arraycopy(hVar.f20931a, 0, this.f20931a, 0, i);
            System.arraycopy(hVar.f20932b, 0, this.f20932b, 0, i << 1);
            this.f20933c = i;
        }
    }

    public boolean isEmpty() {
        return this.f20933c <= 0;
    }

    /* renamed from: j */
    public V mo3228j(int i) {
        Object[] objArr = this.f20932b;
        int i2 = i << 1;
        V v = (V) objArr[i2 + 1];
        int i3 = this.f20933c;
        int i4 = 0;
        if (i3 <= 1) {
            m3235c(this.f20931a, objArr, i3);
            this.f20931a = ContainerHelpers.f20901a;
            this.f20932b = ContainerHelpers.f20903c;
        } else {
            int i5 = i3 - 1;
            int[] iArr = this.f20931a;
            int i6 = 8;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i < i5) {
                    int i7 = i + 1;
                    int i8 = i5 - i;
                    System.arraycopy(iArr, i7, iArr, i, i8);
                    Object[] objArr2 = this.f20932b;
                    System.arraycopy(objArr2, i7 << 1, objArr2, i2, i8 << 1);
                }
                Object[] objArr3 = this.f20932b;
                int i9 = i5 << 1;
                objArr3[i9] = null;
                objArr3[i9 + 1] = null;
            } else {
                if (i3 > 8) {
                    i6 = i3 + (i3 >> 1);
                }
                m3237a(i6);
                if (i3 == this.f20933c) {
                    if (i > 0) {
                        System.arraycopy(iArr, 0, this.f20931a, 0, i);
                        System.arraycopy(objArr, 0, this.f20932b, 0, i2);
                    }
                    if (i < i5) {
                        int i10 = i + 1;
                        int i11 = i5 - i;
                        System.arraycopy(iArr, i10, this.f20931a, i, i11);
                        System.arraycopy(objArr, i10 << 1, this.f20932b, i2, i11 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
            i4 = i5;
        }
        if (i3 == this.f20933c) {
            this.f20933c = i4;
            return v;
        }
        throw new ConcurrentModificationException();
    }

    /* renamed from: k */
    public V mo3227k(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f20932b;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    /* renamed from: l */
    public V m3226l(int i) {
        return (V) this.f20932b[(i << 1) + 1];
    }

    public V put(K k, V v) {
        int i;
        int i2;
        int i3 = this.f20933c;
        if (k == null) {
            i2 = m3232f();
            i = 0;
        } else {
            int hashCode = k.hashCode();
            i = hashCode;
            i2 = m3234d(k, hashCode);
        }
        if (i2 >= 0) {
            int i4 = (i2 << 1) + 1;
            Object[] objArr = this.f20932b;
            V v2 = (V) objArr[i4];
            objArr[i4] = v;
            return v2;
        }
        int i5 = ~i2;
        int[] iArr = this.f20931a;
        if (i3 >= iArr.length) {
            int i6 = 4;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 >= 4) {
                i6 = 8;
            }
            Object[] objArr2 = this.f20932b;
            m3237a(i6);
            if (i3 == this.f20933c) {
                int[] iArr2 = this.f20931a;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.f20932b, 0, objArr2.length);
                }
                m3235c(iArr, objArr2, i3);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i5 < i3) {
            int[] iArr3 = this.f20931a;
            int i7 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i7, i3 - i5);
            Object[] objArr3 = this.f20932b;
            System.arraycopy(objArr3, i5 << 1, objArr3, i7 << 1, (this.f20933c - i5) << 1);
        }
        int i8 = this.f20933c;
        if (i3 == i8) {
            int[] iArr4 = this.f20931a;
            if (i5 < iArr4.length) {
                iArr4[i5] = i;
                Object[] objArr4 = this.f20932b;
                int i9 = i5 << 1;
                objArr4[i9] = k;
                objArr4[i9 + 1] = v;
                this.f20933c = i8 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public V putIfAbsent(K k, V v) {
        V orDefault = getOrDefault(k, null);
        return orDefault == null ? put(k, v) : orDefault;
    }

    public V remove(Object obj) {
        int e = m3233e(obj);
        if (e >= 0) {
            return mo3228j(e);
        }
        return null;
    }

    public V replace(K k, V v) {
        int e = m3233e(k);
        if (e >= 0) {
            return mo3227k(e, v);
        }
        return null;
    }

    public int size() {
        return this.f20933c;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f20933c * 28);
        sb.append('{');
        for (int i = 0; i < this.f20933c; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K h = m3230h(i);
            if (h != this) {
                sb.append(h);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V l = m3226l(i);
            if (l != this) {
                sb.append(l);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public boolean remove(Object obj, Object obj2) {
        int e = m3233e(obj);
        if (e < 0) {
            return false;
        }
        V l = m3226l(e);
        if (obj2 != l && (obj2 == null || !obj2.equals(l))) {
            return false;
        }
        mo3228j(e);
        return true;
    }

    public boolean replace(K k, V v, V v2) {
        int e = m3233e(k);
        if (e < 0) {
            return false;
        }
        V l = m3226l(e);
        if (l != v && (v == null || !v.equals(l))) {
            return false;
        }
        mo3227k(e, v2);
        return true;
    }

    public SimpleArrayMap(int i) {
        if (i == 0) {
            this.f20931a = ContainerHelpers.f20901a;
            this.f20932b = ContainerHelpers.f20903c;
        } else {
            m3237a(i);
        }
        this.f20933c = 0;
    }
}
