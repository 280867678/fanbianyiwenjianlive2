package androidx.p013b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* renamed from: androidx.b.i */
/* loaded from: classes.dex */
public class SimpleArrayMap<K, V> {

    /* renamed from: a */
    private static final boolean f1819a = false;
    @Nullable

    /* renamed from: b */
    static Object[] f1820b = null;

    /* renamed from: c */
    static int f1821c = 0;
    @Nullable

    /* renamed from: d */
    static Object[] f1822d = null;

    /* renamed from: e */
    static int f1823e = 0;

    /* renamed from: i */
    private static final String f1824i = "ArrayMap";

    /* renamed from: j */
    private static final boolean f1825j = true;

    /* renamed from: k */
    private static final int f1826k = 4;

    /* renamed from: l */
    private static final int f1827l = 10;

    /* renamed from: f */
    int[] f1828f;

    /* renamed from: g */
    Object[] f1829g;

    /* renamed from: h */
    int f1830h;

    /* renamed from: a */
    private static int m42203a(int[] iArr, int i, int i2) {
        try {
            return ContainerHelpers.m42271a(iArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: a */
    int m42204a(Object obj, int i) {
        int i2 = this.f1830h;
        if (i2 == 0) {
            return -1;
        }
        int a = m42203a(this.f1828f, i2, i);
        if (a < 0 || obj.equals(this.f1829g[a << 1])) {
            return a;
        }
        int i3 = a + 1;
        while (i3 < i2 && this.f1828f[i3] == i) {
            if (obj.equals(this.f1829g[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a - 1; i4 >= 0 && this.f1828f[i4] == i; i4--) {
            if (obj.equals(this.f1829g[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    /* renamed from: a */
    int m42207a() {
        int i = this.f1830h;
        if (i == 0) {
            return -1;
        }
        int a = m42203a(this.f1828f, i, 0);
        if (a < 0 || this.f1829g[a << 1] == null) {
            return a;
        }
        int i2 = a + 1;
        while (i2 < i && this.f1828f[i2] == 0) {
            if (this.f1829g[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = a - 1; i3 >= 0 && this.f1828f[i3] == 0; i3--) {
            if (this.f1829g[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    /* renamed from: e */
    private void m42198e(int i) {
        if (i == 8) {
            synchronized (SimpleArrayMap.class) {
                if (f1822d != null) {
                    Object[] objArr = f1822d;
                    this.f1829g = objArr;
                    f1822d = (Object[]) objArr[0];
                    this.f1828f = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f1823e--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (SimpleArrayMap.class) {
                if (f1820b != null) {
                    Object[] objArr2 = f1820b;
                    this.f1829g = objArr2;
                    f1820b = (Object[]) objArr2[0];
                    this.f1828f = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f1821c--;
                    return;
                }
            }
        }
        this.f1828f = new int[i];
        this.f1829g = new Object[i << 1];
    }

    /* renamed from: a */
    private static void m42202a(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (SimpleArrayMap.class) {
                if (f1823e < 10) {
                    objArr[0] = f1822d;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f1822d = objArr;
                    f1823e++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (SimpleArrayMap.class) {
                if (f1821c < 10) {
                    objArr[0] = f1820b;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f1820b = objArr;
                    f1821c++;
                }
            }
        }
    }

    public SimpleArrayMap() {
        this.f1828f = ContainerHelpers.f1788a;
        this.f1829g = ContainerHelpers.f1790c;
        this.f1830h = 0;
    }

    public SimpleArrayMap(int i) {
        if (i == 0) {
            this.f1828f = ContainerHelpers.f1788a;
            this.f1829g = ContainerHelpers.f1790c;
        } else {
            m42198e(i);
        }
        this.f1830h = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleArrayMap(SimpleArrayMap<K, V> iVar) {
        this();
        if (iVar != 0) {
            mo27355a((SimpleArrayMap) iVar);
        }
    }

    public void clear() {
        int i = this.f1830h;
        if (i > 0) {
            int[] iArr = this.f1828f;
            Object[] objArr = this.f1829g;
            this.f1828f = ContainerHelpers.f1788a;
            this.f1829g = ContainerHelpers.f1790c;
            this.f1830h = 0;
            m42202a(iArr, objArr, i);
        }
        if (this.f1830h > 0) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: a */
    public void m42206a(int i) {
        int i2 = this.f1830h;
        int[] iArr = this.f1828f;
        if (iArr.length < i) {
            Object[] objArr = this.f1829g;
            m42198e(i);
            if (this.f1830h > 0) {
                System.arraycopy(iArr, 0, this.f1828f, 0, i2);
                System.arraycopy(objArr, 0, this.f1829g, 0, i2 << 1);
            }
            m42202a(iArr, objArr, i2);
        }
        if (this.f1830h != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(@Nullable Object obj) {
        return m42205a(obj) >= 0;
    }

    /* renamed from: a */
    public int m42205a(@Nullable Object obj) {
        return obj == null ? m42207a() : m42204a(obj, obj.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m42200b(Object obj) {
        int i = this.f1830h * 2;
        Object[] objArr = this.f1829g;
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

    public boolean containsValue(Object obj) {
        return m42200b(obj) >= 0;
    }

    @Nullable
    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v) {
        int a = m42205a(obj);
        return a >= 0 ? (V) this.f1829g[(a << 1) + 1] : v;
    }

    /* renamed from: b */
    public K m42201b(int i) {
        return (K) this.f1829g[i << 1];
    }

    /* renamed from: c */
    public V m42199c(int i) {
        return (V) this.f1829g[(i << 1) + 1];
    }

    /* renamed from: a */
    public V mo27356a(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f1829g;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    public boolean isEmpty() {
        return this.f1830h <= 0;
    }

    @Nullable
    public V put(K k, V v) {
        int i;
        int i2;
        int i3 = this.f1830h;
        if (k == null) {
            i2 = m42207a();
            i = 0;
        } else {
            int hashCode = k.hashCode();
            i = hashCode;
            i2 = m42204a(k, hashCode);
        }
        if (i2 >= 0) {
            int i4 = (i2 << 1) + 1;
            Object[] objArr = this.f1829g;
            V v2 = (V) objArr[i4];
            objArr[i4] = v;
            return v2;
        }
        int i5 = ~i2;
        if (i3 >= this.f1828f.length) {
            int i6 = 4;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 >= 4) {
                i6 = 8;
            }
            int[] iArr = this.f1828f;
            Object[] objArr2 = this.f1829g;
            m42198e(i6);
            if (i3 == this.f1830h) {
                int[] iArr2 = this.f1828f;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.f1829g, 0, objArr2.length);
                }
                m42202a(iArr, objArr2, i3);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i5 < i3) {
            int[] iArr3 = this.f1828f;
            int i7 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i7, i3 - i5);
            Object[] objArr3 = this.f1829g;
            System.arraycopy(objArr3, i5 << 1, objArr3, i7 << 1, (this.f1830h - i5) << 1);
        }
        int i8 = this.f1830h;
        if (i3 == i8) {
            int[] iArr4 = this.f1828f;
            if (i5 < iArr4.length) {
                iArr4[i5] = i;
                Object[] objArr4 = this.f1829g;
                int i9 = i5 << 1;
                objArr4[i9] = k;
                objArr4[i9 + 1] = v;
                this.f1830h = i8 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void mo27355a(@NonNull SimpleArrayMap<? extends K, ? extends V> iVar) {
        int i = iVar.f1830h;
        m42206a(this.f1830h + i);
        if (this.f1830h != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(iVar.m42201b(i2), iVar.m42199c(i2));
            }
        } else if (i > 0) {
            System.arraycopy(iVar.f1828f, 0, this.f1828f, 0, i);
            System.arraycopy(iVar.f1829g, 0, this.f1829g, 0, i << 1);
            this.f1830h = i;
        }
    }

    @Nullable
    public V putIfAbsent(K k, V v) {
        V v2 = get(k);
        return v2 == null ? put(k, v) : v2;
    }

    @Nullable
    public V remove(Object obj) {
        int a = m42205a(obj);
        if (a >= 0) {
            return mo27354d(a);
        }
        return null;
    }

    public boolean remove(Object obj, Object obj2) {
        int a = m42205a(obj);
        if (a < 0) {
            return false;
        }
        V c = m42199c(a);
        if (obj2 != c && (obj2 == null || !obj2.equals(c))) {
            return false;
        }
        mo27354d(a);
        return true;
    }

    /* renamed from: d */
    public V mo27354d(int i) {
        int i2;
        Object[] objArr = this.f1829g;
        int i3 = i << 1;
        V v = (V) objArr[i3 + 1];
        int i4 = this.f1830h;
        if (i4 <= 1) {
            m42202a(this.f1828f, objArr, i4);
            this.f1828f = ContainerHelpers.f1788a;
            this.f1829g = ContainerHelpers.f1790c;
            i2 = 0;
        } else {
            i2 = i4 - 1;
            int[] iArr = this.f1828f;
            int i5 = 8;
            if (iArr.length <= 8 || i4 >= iArr.length / 3) {
                if (i < i2) {
                    int[] iArr2 = this.f1828f;
                    int i6 = i + 1;
                    int i7 = i2 - i;
                    System.arraycopy(iArr2, i6, iArr2, i, i7);
                    Object[] objArr2 = this.f1829g;
                    System.arraycopy(objArr2, i6 << 1, objArr2, i3, i7 << 1);
                }
                Object[] objArr3 = this.f1829g;
                int i8 = i2 << 1;
                objArr3[i8] = null;
                objArr3[i8 + 1] = null;
            } else {
                if (i4 > 8) {
                    i5 = i4 + (i4 >> 1);
                }
                int[] iArr3 = this.f1828f;
                Object[] objArr4 = this.f1829g;
                m42198e(i5);
                if (i4 == this.f1830h) {
                    if (i > 0) {
                        System.arraycopy(iArr3, 0, this.f1828f, 0, i);
                        System.arraycopy(objArr4, 0, this.f1829g, 0, i3);
                    }
                    if (i < i2) {
                        int i9 = i + 1;
                        int i10 = i2 - i;
                        System.arraycopy(iArr3, i9, this.f1828f, i, i10);
                        System.arraycopy(objArr4, i9 << 1, this.f1829g, i3, i10 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
        }
        if (i4 == this.f1830h) {
            this.f1830h = i2;
            return v;
        }
        throw new ConcurrentModificationException();
    }

    @Nullable
    public V replace(K k, V v) {
        int a = m42205a(k);
        if (a >= 0) {
            return mo27356a(a, (int) v);
        }
        return null;
    }

    public boolean replace(K k, V v, V v2) {
        int a = m42205a(k);
        if (a < 0) {
            return false;
        }
        V c = m42199c(a);
        if (c != v && (v == null || !v.equals(c))) {
            return false;
        }
        mo27356a(a, (int) v2);
        return true;
    }

    public int size() {
        return this.f1830h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SimpleArrayMap) {
            SimpleArrayMap iVar = (SimpleArrayMap) obj;
            if (size() != iVar.size()) {
                return false;
            }
            for (int i = 0; i < this.f1830h; i++) {
                try {
                    K b = m42201b(i);
                    V c = m42199c(i);
                    Object obj2 = iVar.get(b);
                    if (c == null) {
                        if (obj2 != null || !iVar.containsKey(b)) {
                            return false;
                        }
                    } else if (!c.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException unused) {
                    return false;
                } catch (NullPointerException unused2) {
                    return false;
                }
            }
            return true;
        } else if (!(obj instanceof Map)) {
            return false;
        } else {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.f1830h; i2++) {
                try {
                    K b2 = m42201b(i2);
                    V c2 = m42199c(i2);
                    Object obj3 = map.get(b2);
                    if (c2 == null) {
                        if (obj3 != null || !map.containsKey(b2)) {
                            return false;
                        }
                    } else if (!c2.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException unused3) {
                    return false;
                } catch (NullPointerException unused4) {
                    return false;
                }
            }
            return true;
        }
    }

    public int hashCode() {
        int[] iArr = this.f1828f;
        Object[] objArr = this.f1829g;
        int i = this.f1830h;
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

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1830h * 28);
        sb.append('{');
        for (int i = 0; i < this.f1830h; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K b = m42201b(i);
            if (b != this) {
                sb.append(b);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V c = m42199c(i);
            if (c != this) {
                sb.append(c);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
