package androidx.p013b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* renamed from: androidx.b.i */
/* loaded from: classes.dex */
public class SimpleArrayMap<K, V> {

    /* renamed from: a */
    private static final boolean f1827a = false;
    @Nullable

    /* renamed from: b */
    static Object[] f1828b = null;

    /* renamed from: c */
    static int f1829c = 0;
    @Nullable

    /* renamed from: d */
    static Object[] f1830d = null;

    /* renamed from: e */
    static int f1831e = 0;

    /* renamed from: i */
    private static final String f1832i = "ArrayMap";

    /* renamed from: j */
    private static final boolean f1833j = true;

    /* renamed from: k */
    private static final int f1834k = 4;

    /* renamed from: l */
    private static final int f1835l = 10;

    /* renamed from: f */
    int[] f1836f;

    /* renamed from: g */
    Object[] f1837g;

    /* renamed from: h */
    int f1838h;

    /* renamed from: a */
    private static int m37281a(int[] iArr, int i, int i2) {
        try {
            return ContainerHelpers.m37349a(iArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: a */
    int m37282a(Object obj, int i) {
        int i2 = this.f1838h;
        if (i2 == 0) {
            return -1;
        }
        int a = m37281a(this.f1836f, i2, i);
        if (a < 0 || obj.equals(this.f1837g[a << 1])) {
            return a;
        }
        int i3 = a + 1;
        while (i3 < i2 && this.f1836f[i3] == i) {
            if (obj.equals(this.f1837g[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a - 1; i4 >= 0 && this.f1836f[i4] == i; i4--) {
            if (obj.equals(this.f1837g[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    /* renamed from: a */
    int m37285a() {
        int i = this.f1838h;
        if (i == 0) {
            return -1;
        }
        int a = m37281a(this.f1836f, i, 0);
        if (a < 0 || this.f1837g[a << 1] == null) {
            return a;
        }
        int i2 = a + 1;
        while (i2 < i && this.f1836f[i2] == 0) {
            if (this.f1837g[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = a - 1; i3 >= 0 && this.f1836f[i3] == 0; i3--) {
            if (this.f1837g[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    /* renamed from: e */
    private void m37276e(int i) {
        if (i == 8) {
            synchronized (SimpleArrayMap.class) {
                if (f1830d != null) {
                    Object[] objArr = f1830d;
                    this.f1837g = objArr;
                    f1830d = (Object[]) objArr[0];
                    this.f1836f = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f1831e--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (SimpleArrayMap.class) {
                if (f1828b != null) {
                    Object[] objArr2 = f1828b;
                    this.f1837g = objArr2;
                    f1828b = (Object[]) objArr2[0];
                    this.f1836f = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f1829c--;
                    return;
                }
            }
        }
        this.f1836f = new int[i];
        this.f1837g = new Object[i << 1];
    }

    /* renamed from: a */
    private static void m37280a(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (SimpleArrayMap.class) {
                if (f1831e < 10) {
                    objArr[0] = f1830d;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f1830d = objArr;
                    f1831e++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (SimpleArrayMap.class) {
                if (f1829c < 10) {
                    objArr[0] = f1828b;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f1828b = objArr;
                    f1829c++;
                }
            }
        }
    }

    public SimpleArrayMap() {
        this.f1836f = ContainerHelpers.f1796a;
        this.f1837g = ContainerHelpers.f1798c;
        this.f1838h = 0;
    }

    public SimpleArrayMap(int i) {
        if (i == 0) {
            this.f1836f = ContainerHelpers.f1796a;
            this.f1837g = ContainerHelpers.f1798c;
        } else {
            m37276e(i);
        }
        this.f1838h = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleArrayMap(SimpleArrayMap<K, V> iVar) {
        this();
        if (iVar != 0) {
            mo24222a((SimpleArrayMap) iVar);
        }
    }

    public void clear() {
        int i = this.f1838h;
        if (i > 0) {
            int[] iArr = this.f1836f;
            Object[] objArr = this.f1837g;
            this.f1836f = ContainerHelpers.f1796a;
            this.f1837g = ContainerHelpers.f1798c;
            this.f1838h = 0;
            m37280a(iArr, objArr, i);
        }
        if (this.f1838h > 0) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: a */
    public void m37284a(int i) {
        int i2 = this.f1838h;
        int[] iArr = this.f1836f;
        if (iArr.length < i) {
            Object[] objArr = this.f1837g;
            m37276e(i);
            if (this.f1838h > 0) {
                System.arraycopy(iArr, 0, this.f1836f, 0, i2);
                System.arraycopy(objArr, 0, this.f1837g, 0, i2 << 1);
            }
            m37280a(iArr, objArr, i2);
        }
        if (this.f1838h != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(@Nullable Object obj) {
        return m37283a(obj) >= 0;
    }

    /* renamed from: a */
    public int m37283a(@Nullable Object obj) {
        return obj == null ? m37285a() : m37282a(obj, obj.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m37278b(Object obj) {
        int i = this.f1838h * 2;
        Object[] objArr = this.f1837g;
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
        return m37278b(obj) >= 0;
    }

    @Nullable
    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v) {
        int a = m37283a(obj);
        return a >= 0 ? (V) this.f1837g[(a << 1) + 1] : v;
    }

    /* renamed from: b */
    public K m37279b(int i) {
        return (K) this.f1837g[i << 1];
    }

    /* renamed from: c */
    public V m37277c(int i) {
        return (V) this.f1837g[(i << 1) + 1];
    }

    /* renamed from: a */
    public V mo24223a(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f1837g;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    public boolean isEmpty() {
        return this.f1838h <= 0;
    }

    @Nullable
    public V put(K k, V v) {
        int i;
        int i2;
        int i3 = this.f1838h;
        if (k == null) {
            i2 = m37285a();
            i = 0;
        } else {
            int hashCode = k.hashCode();
            i = hashCode;
            i2 = m37282a(k, hashCode);
        }
        if (i2 >= 0) {
            int i4 = (i2 << 1) + 1;
            Object[] objArr = this.f1837g;
            V v2 = (V) objArr[i4];
            objArr[i4] = v;
            return v2;
        }
        int i5 = ~i2;
        if (i3 >= this.f1836f.length) {
            int i6 = 4;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 >= 4) {
                i6 = 8;
            }
            int[] iArr = this.f1836f;
            Object[] objArr2 = this.f1837g;
            m37276e(i6);
            if (i3 == this.f1838h) {
                int[] iArr2 = this.f1836f;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.f1837g, 0, objArr2.length);
                }
                m37280a(iArr, objArr2, i3);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i5 < i3) {
            int[] iArr3 = this.f1836f;
            int i7 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i7, i3 - i5);
            Object[] objArr3 = this.f1837g;
            System.arraycopy(objArr3, i5 << 1, objArr3, i7 << 1, (this.f1838h - i5) << 1);
        }
        int i8 = this.f1838h;
        if (i3 == i8) {
            int[] iArr4 = this.f1836f;
            if (i5 < iArr4.length) {
                iArr4[i5] = i;
                Object[] objArr4 = this.f1837g;
                int i9 = i5 << 1;
                objArr4[i9] = k;
                objArr4[i9 + 1] = v;
                this.f1838h = i8 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void mo24222a(@NonNull SimpleArrayMap<? extends K, ? extends V> iVar) {
        int i = iVar.f1838h;
        m37284a(this.f1838h + i);
        if (this.f1838h != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(iVar.m37279b(i2), iVar.m37277c(i2));
            }
        } else if (i > 0) {
            System.arraycopy(iVar.f1836f, 0, this.f1836f, 0, i);
            System.arraycopy(iVar.f1837g, 0, this.f1837g, 0, i << 1);
            this.f1838h = i;
        }
    }

    @Nullable
    public V putIfAbsent(K k, V v) {
        V v2 = get(k);
        return v2 == null ? put(k, v) : v2;
    }

    @Nullable
    public V remove(Object obj) {
        int a = m37283a(obj);
        if (a >= 0) {
            return mo24221d(a);
        }
        return null;
    }

    public boolean remove(Object obj, Object obj2) {
        int a = m37283a(obj);
        if (a < 0) {
            return false;
        }
        V c = m37277c(a);
        if (obj2 != c && (obj2 == null || !obj2.equals(c))) {
            return false;
        }
        mo24221d(a);
        return true;
    }

    /* renamed from: d */
    public V mo24221d(int i) {
        int i2;
        Object[] objArr = this.f1837g;
        int i3 = i << 1;
        V v = (V) objArr[i3 + 1];
        int i4 = this.f1838h;
        if (i4 <= 1) {
            m37280a(this.f1836f, objArr, i4);
            this.f1836f = ContainerHelpers.f1796a;
            this.f1837g = ContainerHelpers.f1798c;
            i2 = 0;
        } else {
            i2 = i4 - 1;
            int[] iArr = this.f1836f;
            int i5 = 8;
            if (iArr.length <= 8 || i4 >= iArr.length / 3) {
                if (i < i2) {
                    int[] iArr2 = this.f1836f;
                    int i6 = i + 1;
                    int i7 = i2 - i;
                    System.arraycopy(iArr2, i6, iArr2, i, i7);
                    Object[] objArr2 = this.f1837g;
                    System.arraycopy(objArr2, i6 << 1, objArr2, i3, i7 << 1);
                }
                Object[] objArr3 = this.f1837g;
                int i8 = i2 << 1;
                objArr3[i8] = null;
                objArr3[i8 + 1] = null;
            } else {
                if (i4 > 8) {
                    i5 = i4 + (i4 >> 1);
                }
                int[] iArr3 = this.f1836f;
                Object[] objArr4 = this.f1837g;
                m37276e(i5);
                if (i4 == this.f1838h) {
                    if (i > 0) {
                        System.arraycopy(iArr3, 0, this.f1836f, 0, i);
                        System.arraycopy(objArr4, 0, this.f1837g, 0, i3);
                    }
                    if (i < i2) {
                        int i9 = i + 1;
                        int i10 = i2 - i;
                        System.arraycopy(iArr3, i9, this.f1836f, i, i10);
                        System.arraycopy(objArr4, i9 << 1, this.f1837g, i3, i10 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
        }
        if (i4 == this.f1838h) {
            this.f1838h = i2;
            return v;
        }
        throw new ConcurrentModificationException();
    }

    @Nullable
    public V replace(K k, V v) {
        int a = m37283a(k);
        if (a >= 0) {
            return mo24223a(a, (int) v);
        }
        return null;
    }

    public boolean replace(K k, V v, V v2) {
        int a = m37283a(k);
        if (a < 0) {
            return false;
        }
        V c = m37277c(a);
        if (c != v && (v == null || !v.equals(c))) {
            return false;
        }
        mo24223a(a, (int) v2);
        return true;
    }

    public int size() {
        return this.f1838h;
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
            for (int i = 0; i < this.f1838h; i++) {
                try {
                    K b = m37279b(i);
                    V c = m37277c(i);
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
            for (int i2 = 0; i2 < this.f1838h; i2++) {
                try {
                    K b2 = m37279b(i2);
                    V c2 = m37277c(i2);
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
        int[] iArr = this.f1836f;
        Object[] objArr = this.f1837g;
        int i = this.f1838h;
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
        StringBuilder sb = new StringBuilder(this.f1838h * 28);
        sb.append('{');
        for (int i = 0; i < this.f1838h; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K b = m37279b(i);
            if (b != this) {
                sb.append(b);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V c = m37277c(i);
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
