package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* loaded from: classes.dex */
public class SimpleArrayMap<K, V> {
    @Nullable

    /* renamed from: a */
    public static Object[] f1563a;

    /* renamed from: b */
    public static int f1564b;
    @Nullable

    /* renamed from: c */
    public static Object[] f1565c;

    /* renamed from: d */
    public static int f1566d;

    /* renamed from: e */
    public int[] f1567e;

    /* renamed from: f */
    public Object[] f1568f;

    /* renamed from: g */
    public int f1569g;

    public SimpleArrayMap() {
        this.f1567e = ContainerHelpers.f1537a;
        this.f1568f = ContainerHelpers.f1539c;
        this.f1569g = 0;
    }

    /* renamed from: a */
    public static int m41426a(int[] iArr, int i, int i2) {
        try {
            return ContainerHelpers.m41474a(iArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: b */
    public void m41424b(int i) {
        int i2 = this.f1569g;
        int[] iArr = this.f1567e;
        if (iArr.length < i) {
            Object[] objArr = this.f1568f;
            m41429a(i);
            if (this.f1569g > 0) {
                System.arraycopy(iArr, 0, this.f1567e, 0, i2);
                System.arraycopy(objArr, 0, this.f1568f, 0, i2 << 1);
            }
            m41425a(iArr, objArr, i2);
        }
        if (this.f1569g != i2) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: c */
    public K m41422c(int i) {
        return (K) this.f1568f[i << 1];
    }

    public void clear() {
        int i = this.f1569g;
        if (i > 0) {
            int[] iArr = this.f1567e;
            Object[] objArr = this.f1568f;
            this.f1567e = ContainerHelpers.f1537a;
            this.f1568f = ContainerHelpers.f1539c;
            this.f1569g = 0;
            m41425a(iArr, objArr, i);
        }
        if (this.f1569g > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(@Nullable Object obj) {
        return m41428a(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m41423b(obj) >= 0;
    }

    /* renamed from: d */
    public V mo32105d(int i) {
        int i2;
        Object[] objArr = this.f1568f;
        int i3 = i << 1;
        V v = (V) objArr[i3 + 1];
        int i4 = this.f1569g;
        if (i4 <= 1) {
            m41425a(this.f1567e, objArr, i4);
            this.f1567e = ContainerHelpers.f1537a;
            this.f1568f = ContainerHelpers.f1539c;
            i2 = 0;
        } else {
            i2 = i4 - 1;
            int[] iArr = this.f1567e;
            int i5 = 8;
            if (iArr.length <= 8 || i4 >= iArr.length / 3) {
                if (i < i2) {
                    int[] iArr2 = this.f1567e;
                    int i6 = i + 1;
                    int i7 = i2 - i;
                    System.arraycopy(iArr2, i6, iArr2, i, i7);
                    Object[] objArr2 = this.f1568f;
                    System.arraycopy(objArr2, i6 << 1, objArr2, i3, i7 << 1);
                }
                Object[] objArr3 = this.f1568f;
                int i8 = i2 << 1;
                objArr3[i8] = null;
                objArr3[i8 + 1] = null;
            } else {
                if (i4 > 8) {
                    i5 = i4 + (i4 >> 1);
                }
                int[] iArr3 = this.f1567e;
                Object[] objArr4 = this.f1568f;
                m41429a(i5);
                if (i4 == this.f1569g) {
                    if (i > 0) {
                        System.arraycopy(iArr3, 0, this.f1567e, 0, i);
                        System.arraycopy(objArr4, 0, this.f1568f, 0, i3);
                    }
                    if (i < i2) {
                        int i9 = i + 1;
                        int i10 = i2 - i;
                        System.arraycopy(iArr3, i9, this.f1567e, i, i10);
                        System.arraycopy(objArr4, i9 << 1, this.f1568f, i3, i10 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
        }
        if (i4 == this.f1569g) {
            this.f1569g = i2;
            return v;
        }
        throw new ConcurrentModificationException();
    }

    /* renamed from: e */
    public V m41421e(int i) {
        return (V) this.f1568f[(i << 1) + 1];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SimpleArrayMap) {
            SimpleArrayMap simpleArrayMap = (SimpleArrayMap) obj;
            if (size() != simpleArrayMap.size()) {
                return false;
            }
            for (int i = 0; i < this.f1569g; i++) {
                try {
                    K c = m41422c(i);
                    V e = m41421e(i);
                    Object obj2 = simpleArrayMap.get(c);
                    if (e == null) {
                        if (obj2 != null || !simpleArrayMap.containsKey(c)) {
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
            if (size() != map.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.f1569g; i2++) {
                try {
                    K c2 = m41422c(i2);
                    V e2 = m41421e(i2);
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

    @Nullable
    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v) {
        int a = m41428a(obj);
        return a >= 0 ? (V) this.f1568f[(a << 1) + 1] : v;
    }

    public int hashCode() {
        int[] iArr = this.f1567e;
        Object[] objArr = this.f1568f;
        int i = this.f1569g;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < i) {
            Object obj = objArr[i4];
            i3 += (obj == null ? 0 : obj.hashCode()) ^ iArr[i2];
            i2++;
            i4 += 2;
        }
        return i3;
    }

    public boolean isEmpty() {
        return this.f1569g <= 0;
    }

    @Nullable
    public V put(K k, V v) {
        int i;
        int i2;
        int i3 = this.f1569g;
        if (k == null) {
            i2 = m41430a();
            i = 0;
        } else {
            int hashCode = k.hashCode();
            i = hashCode;
            i2 = m41427a(k, hashCode);
        }
        if (i2 >= 0) {
            int i4 = (i2 << 1) + 1;
            Object[] objArr = this.f1568f;
            V v2 = (V) objArr[i4];
            objArr[i4] = v;
            return v2;
        }
        int i5 = ~i2;
        if (i3 >= this.f1567e.length) {
            int i6 = 4;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 >= 4) {
                i6 = 8;
            }
            int[] iArr = this.f1567e;
            Object[] objArr2 = this.f1568f;
            m41429a(i6);
            if (i3 == this.f1569g) {
                int[] iArr2 = this.f1567e;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.f1568f, 0, objArr2.length);
                }
                m41425a(iArr, objArr2, i3);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i5 < i3) {
            int[] iArr3 = this.f1567e;
            int i7 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i7, i3 - i5);
            Object[] objArr3 = this.f1568f;
            System.arraycopy(objArr3, i5 << 1, objArr3, i7 << 1, (this.f1569g - i5) << 1);
        }
        int i8 = this.f1569g;
        if (i3 == i8) {
            int[] iArr4 = this.f1567e;
            if (i5 < iArr4.length) {
                iArr4[i5] = i;
                Object[] objArr4 = this.f1568f;
                int i9 = i5 << 1;
                objArr4[i9] = k;
                objArr4[i9 + 1] = v;
                this.f1569g = i8 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Nullable
    public V putIfAbsent(K k, V v) {
        V v2 = get(k);
        return v2 == null ? put(k, v) : v2;
    }

    @Nullable
    public V remove(Object obj) {
        int a = m41428a(obj);
        if (a >= 0) {
            return mo32105d(a);
        }
        return null;
    }

    @Nullable
    public V replace(K k, V v) {
        int a = m41428a(k);
        if (a >= 0) {
            return mo32107a(a, (int) v);
        }
        return null;
    }

    public int size() {
        return this.f1569g;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1569g * 28);
        sb.append('{');
        for (int i = 0; i < this.f1569g; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K c = m41422c(i);
            if (c != this) {
                sb.append(c);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V e = m41421e(i);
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
    public int m41427a(Object obj, int i) {
        int i2 = this.f1569g;
        if (i2 == 0) {
            return -1;
        }
        int a = m41426a(this.f1567e, i2, i);
        if (a < 0 || obj.equals(this.f1568f[a << 1])) {
            return a;
        }
        int i3 = a + 1;
        while (i3 < i2 && this.f1567e[i3] == i) {
            if (obj.equals(this.f1568f[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a - 1; i4 >= 0 && this.f1567e[i4] == i; i4--) {
            if (obj.equals(this.f1568f[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public boolean remove(Object obj, Object obj2) {
        int a = m41428a(obj);
        if (a < 0) {
            return false;
        }
        V e = m41421e(a);
        if (obj2 != e && (obj2 == null || !obj2.equals(e))) {
            return false;
        }
        mo32105d(a);
        return true;
    }

    public boolean replace(K k, V v, V v2) {
        int a = m41428a(k);
        if (a < 0) {
            return false;
        }
        V e = m41421e(a);
        if (e != v && (v == null || !v.equals(e))) {
            return false;
        }
        mo32107a(a, (int) v2);
        return true;
    }

    public SimpleArrayMap(int i) {
        if (i == 0) {
            this.f1567e = ContainerHelpers.f1537a;
            this.f1568f = ContainerHelpers.f1539c;
        } else {
            m41429a(i);
        }
        this.f1569g = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleArrayMap(SimpleArrayMap<K, V> simpleArrayMap) {
        this();
        if (simpleArrayMap != 0) {
            mo32106a((SimpleArrayMap) simpleArrayMap);
        }
    }

    /* renamed from: a */
    public int m41430a() {
        int i = this.f1569g;
        if (i == 0) {
            return -1;
        }
        int a = m41426a(this.f1567e, i, 0);
        if (a < 0 || this.f1568f[a << 1] == null) {
            return a;
        }
        int i2 = a + 1;
        while (i2 < i && this.f1567e[i2] == 0) {
            if (this.f1568f[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = a - 1; i3 >= 0 && this.f1567e[i3] == 0; i3--) {
            if (this.f1568f[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    /* renamed from: b */
    public int m41423b(Object obj) {
        int i = this.f1569g * 2;
        Object[] objArr = this.f1568f;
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

    /* renamed from: a */
    public final void m41429a(int i) {
        if (i == 8) {
            synchronized (SimpleArrayMap.class) {
                if (f1565c != null) {
                    Object[] objArr = f1565c;
                    this.f1568f = objArr;
                    f1565c = (Object[]) objArr[0];
                    this.f1567e = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f1566d--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (SimpleArrayMap.class) {
                if (f1563a != null) {
                    Object[] objArr2 = f1563a;
                    this.f1568f = objArr2;
                    f1563a = (Object[]) objArr2[0];
                    this.f1567e = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f1564b--;
                    return;
                }
            }
        }
        this.f1567e = new int[i];
        this.f1568f = new Object[i << 1];
    }

    /* renamed from: a */
    public static void m41425a(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (SimpleArrayMap.class) {
                if (f1566d < 10) {
                    objArr[0] = f1565c;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f1565c = objArr;
                    f1566d++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (SimpleArrayMap.class) {
                if (f1564b < 10) {
                    objArr[0] = f1563a;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f1563a = objArr;
                    f1564b++;
                }
            }
        }
    }

    /* renamed from: a */
    public int m41428a(@Nullable Object obj) {
        return obj == null ? m41430a() : m41427a(obj, obj.hashCode());
    }

    /* renamed from: a */
    public V mo32107a(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f1568f;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    /* renamed from: a */
    public void mo32106a(@NonNull SimpleArrayMap<? extends K, ? extends V> simpleArrayMap) {
        int i = simpleArrayMap.f1569g;
        m41424b(this.f1569g + i);
        if (this.f1569g != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(simpleArrayMap.m41422c(i2), simpleArrayMap.m41421e(i2));
            }
        } else if (i > 0) {
            System.arraycopy(simpleArrayMap.f1567e, 0, this.f1567e, 0, i);
            System.arraycopy(simpleArrayMap.f1568f, 0, this.f1568f, 0, i << 1);
            this.f1569g = i;
        }
    }
}
