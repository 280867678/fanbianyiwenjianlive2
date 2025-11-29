package android.support.p025v4.p033f;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* renamed from: android.support.v4.f.m */
/* loaded from: classes.dex */
public class SimpleArrayMap<K, V> {

    /* renamed from: b */
    static Object[] f2083b;

    /* renamed from: c */
    static int f2084c;

    /* renamed from: d */
    static Object[] f2085d;

    /* renamed from: e */
    static int f2086e;

    /* renamed from: f */
    int[] f2087f;

    /* renamed from: g */
    Object[] f2088g;

    /* renamed from: h */
    int f2089h;

    /* renamed from: a */
    private static int m24259a(int[] iArr, int i, int i2) {
        try {
            return ContainerHelpers.m24315a(iArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: a */
    int m24260a(Object obj, int i) {
        int i2 = this.f2089h;
        if (i2 == 0) {
            return -1;
        }
        int a = m24259a(this.f2087f, i2, i);
        if (a < 0 || obj.equals(this.f2088g[a << 1])) {
            return a;
        }
        int i3 = a + 1;
        while (i3 < i2 && this.f2087f[i3] == i) {
            if (obj.equals(this.f2088g[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a - 1; i4 >= 0 && this.f2087f[i4] == i; i4--) {
            if (obj.equals(this.f2088g[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    /* renamed from: a */
    int m24263a() {
        int i = this.f2089h;
        if (i == 0) {
            return -1;
        }
        int a = m24259a(this.f2087f, i, 0);
        if (a < 0 || this.f2088g[a << 1] == null) {
            return a;
        }
        int i2 = a + 1;
        while (i2 < i && this.f2087f[i2] == 0) {
            if (this.f2088g[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = a - 1; i3 >= 0 && this.f2087f[i3] == 0; i3--) {
            if (this.f2088g[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    /* renamed from: e */
    private void m24254e(int i) {
        if (i == 8) {
            synchronized (ArrayMap.class) {
                if (f2085d != null) {
                    Object[] objArr = f2085d;
                    this.f2088g = objArr;
                    f2085d = (Object[]) objArr[0];
                    this.f2087f = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f2086e--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (ArrayMap.class) {
                if (f2083b != null) {
                    Object[] objArr2 = f2083b;
                    this.f2088g = objArr2;
                    f2083b = (Object[]) objArr2[0];
                    this.f2087f = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f2084c--;
                    return;
                }
            }
        }
        this.f2087f = new int[i];
        this.f2088g = new Object[i << 1];
    }

    /* renamed from: a */
    private static void m24258a(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (ArrayMap.class) {
                if (f2086e < 10) {
                    objArr[0] = f2085d;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f2085d = objArr;
                    f2086e++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (ArrayMap.class) {
                if (f2084c < 10) {
                    objArr[0] = f2083b;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f2083b = objArr;
                    f2084c++;
                }
            }
        }
    }

    public SimpleArrayMap() {
        this.f2087f = ContainerHelpers.f2045a;
        this.f2088g = ContainerHelpers.f2047c;
        this.f2089h = 0;
    }

    public SimpleArrayMap(int i) {
        if (i == 0) {
            this.f2087f = ContainerHelpers.f2045a;
            this.f2088g = ContainerHelpers.f2047c;
        } else {
            m24254e(i);
        }
        this.f2089h = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleArrayMap(SimpleArrayMap<K, V> mVar) {
        this();
        if (mVar != 0) {
            mo11236a((SimpleArrayMap) mVar);
        }
    }

    public void clear() {
        int i = this.f2089h;
        if (i > 0) {
            int[] iArr = this.f2087f;
            Object[] objArr = this.f2088g;
            this.f2087f = ContainerHelpers.f2045a;
            this.f2088g = ContainerHelpers.f2047c;
            this.f2089h = 0;
            m24258a(iArr, objArr, i);
        }
        if (this.f2089h > 0) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: a */
    public void m24262a(int i) {
        int i2 = this.f2089h;
        int[] iArr = this.f2087f;
        if (iArr.length < i) {
            Object[] objArr = this.f2088g;
            m24254e(i);
            if (this.f2089h > 0) {
                System.arraycopy(iArr, 0, this.f2087f, 0, i2);
                System.arraycopy(objArr, 0, this.f2088g, 0, i2 << 1);
            }
            m24258a(iArr, objArr, i2);
        }
        if (this.f2089h != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m24261a(obj) >= 0;
    }

    /* renamed from: a */
    public int m24261a(Object obj) {
        return obj == null ? m24263a() : m24260a(obj, obj.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m24256b(Object obj) {
        int i = this.f2089h * 2;
        Object[] objArr = this.f2088g;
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
        return m24256b(obj) >= 0;
    }

    public V get(Object obj) {
        int a = m24261a(obj);
        if (a >= 0) {
            return (V) this.f2088g[(a << 1) + 1];
        }
        return null;
    }

    /* renamed from: b */
    public K m24257b(int i) {
        return (K) this.f2088g[i << 1];
    }

    /* renamed from: c */
    public V m24255c(int i) {
        return (V) this.f2088g[(i << 1) + 1];
    }

    /* renamed from: a */
    public V mo11237a(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f2088g;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    public boolean isEmpty() {
        return this.f2089h <= 0;
    }

    public V put(K k, V v) {
        int i;
        int i2;
        int i3 = this.f2089h;
        if (k == null) {
            i2 = m24263a();
            i = 0;
        } else {
            int hashCode = k.hashCode();
            i = hashCode;
            i2 = m24260a(k, hashCode);
        }
        if (i2 >= 0) {
            int i4 = (i2 << 1) + 1;
            Object[] objArr = this.f2088g;
            V v2 = (V) objArr[i4];
            objArr[i4] = v;
            return v2;
        }
        int i5 = ~i2;
        if (i3 >= this.f2087f.length) {
            int i6 = 4;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 >= 4) {
                i6 = 8;
            }
            int[] iArr = this.f2087f;
            Object[] objArr2 = this.f2088g;
            m24254e(i6);
            if (i3 == this.f2089h) {
                int[] iArr2 = this.f2087f;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.f2088g, 0, objArr2.length);
                }
                m24258a(iArr, objArr2, i3);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i5 < i3) {
            int[] iArr3 = this.f2087f;
            int i7 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i7, i3 - i5);
            Object[] objArr3 = this.f2088g;
            System.arraycopy(objArr3, i5 << 1, objArr3, i7 << 1, (this.f2089h - i5) << 1);
        }
        int i8 = this.f2089h;
        if (i3 == i8) {
            int[] iArr4 = this.f2087f;
            if (i5 < iArr4.length) {
                iArr4[i5] = i;
                Object[] objArr4 = this.f2088g;
                int i9 = i5 << 1;
                objArr4[i9] = k;
                objArr4[i9 + 1] = v;
                this.f2089h = i8 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void mo11236a(SimpleArrayMap<? extends K, ? extends V> mVar) {
        int i = mVar.f2089h;
        m24262a(this.f2089h + i);
        if (this.f2089h != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(mVar.m24257b(i2), mVar.m24255c(i2));
            }
        } else if (i > 0) {
            System.arraycopy(mVar.f2087f, 0, this.f2087f, 0, i);
            System.arraycopy(mVar.f2088g, 0, this.f2088g, 0, i << 1);
            this.f2089h = i;
        }
    }

    public V remove(Object obj) {
        int a = m24261a(obj);
        if (a >= 0) {
            return mo11235d(a);
        }
        return null;
    }

    /* renamed from: d */
    public V mo11235d(int i) {
        int i2;
        Object[] objArr = this.f2088g;
        int i3 = i << 1;
        V v = (V) objArr[i3 + 1];
        int i4 = this.f2089h;
        if (i4 <= 1) {
            m24258a(this.f2087f, objArr, i4);
            this.f2087f = ContainerHelpers.f2045a;
            this.f2088g = ContainerHelpers.f2047c;
            i2 = 0;
        } else {
            i2 = i4 - 1;
            int[] iArr = this.f2087f;
            int i5 = 8;
            if (iArr.length <= 8 || i4 >= iArr.length / 3) {
                if (i < i2) {
                    int[] iArr2 = this.f2087f;
                    int i6 = i + 1;
                    int i7 = i2 - i;
                    System.arraycopy(iArr2, i6, iArr2, i, i7);
                    Object[] objArr2 = this.f2088g;
                    System.arraycopy(objArr2, i6 << 1, objArr2, i3, i7 << 1);
                }
                Object[] objArr3 = this.f2088g;
                int i8 = i2 << 1;
                objArr3[i8] = null;
                objArr3[i8 + 1] = null;
            } else {
                if (i4 > 8) {
                    i5 = i4 + (i4 >> 1);
                }
                int[] iArr3 = this.f2087f;
                Object[] objArr4 = this.f2088g;
                m24254e(i5);
                if (i4 == this.f2089h) {
                    if (i > 0) {
                        System.arraycopy(iArr3, 0, this.f2087f, 0, i);
                        System.arraycopy(objArr4, 0, this.f2088g, 0, i3);
                    }
                    if (i < i2) {
                        int i9 = i + 1;
                        int i10 = i2 - i;
                        System.arraycopy(iArr3, i9, this.f2087f, i, i10);
                        System.arraycopy(objArr4, i9 << 1, this.f2088g, i3, i10 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
        }
        if (i4 == this.f2089h) {
            this.f2089h = i2;
            return v;
        }
        throw new ConcurrentModificationException();
    }

    public int size() {
        return this.f2089h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SimpleArrayMap) {
            SimpleArrayMap mVar = (SimpleArrayMap) obj;
            if (size() != mVar.size()) {
                return false;
            }
            for (int i = 0; i < this.f2089h; i++) {
                try {
                    K b = m24257b(i);
                    V c = m24255c(i);
                    Object obj2 = mVar.get(b);
                    if (c == null) {
                        if (obj2 != null || !mVar.containsKey(b)) {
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
            for (int i2 = 0; i2 < this.f2089h; i2++) {
                try {
                    K b2 = m24257b(i2);
                    V c2 = m24255c(i2);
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
        int[] iArr = this.f2087f;
        Object[] objArr = this.f2088g;
        int i = this.f2089h;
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
        StringBuilder sb = new StringBuilder(this.f2089h * 28);
        sb.append('{');
        for (int i = 0; i < this.f2089h; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K b = m24257b(i);
            if (b != this) {
                sb.append(b);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V c = m24255c(i);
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
