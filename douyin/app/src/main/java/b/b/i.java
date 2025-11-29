package b.b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: SimpleArrayMap.java */
/* loaded from: classes.dex */
public class i<K, V> {
    private static final boolean r0 = false;
    private static final String s0 = "ArrayMap";
    private static final boolean t0 = true;
    private static final int u0 = 4;
    private static final int v0 = 10;
    @Nullable
    static Object[] w0;
    static int x0;
    @Nullable
    static Object[] y0;
    static int z0;
    int[] o0;
    Object[] p0;
    int q0;

    public i() {
        this.o0 = e.f2441a;
        this.p0 = e.f2443c;
        this.q0 = 0;
    }

    private static int a(int[] iArr, int i, int i2) {
        try {
            return e.a(iArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private void e(int i) {
        if (i == 8) {
            synchronized (i.class) {
                if (y0 != null) {
                    Object[] objArr = y0;
                    this.p0 = objArr;
                    y0 = (Object[]) objArr[0];
                    this.o0 = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    z0--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (i.class) {
                if (w0 != null) {
                    Object[] objArr2 = w0;
                    this.p0 = objArr2;
                    w0 = (Object[]) objArr2[0];
                    this.o0 = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    x0--;
                    return;
                }
            }
        }
        this.o0 = new int[i];
        this.p0 = new Object[i << 1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(Object obj) {
        int i = this.q0 * 2;
        Object[] objArr = this.p0;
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

    public V c(int i) {
        int i2;
        Object[] objArr = this.p0;
        int i3 = i << 1;
        V v = (V) objArr[i3 + 1];
        int i4 = this.q0;
        if (i4 <= 1) {
            a(this.o0, objArr, i4);
            this.o0 = e.f2441a;
            this.p0 = e.f2443c;
            i2 = 0;
        } else {
            i2 = i4 - 1;
            int[] iArr = this.o0;
            int i5 = 8;
            if (iArr.length <= 8 || i4 >= iArr.length / 3) {
                if (i < i2) {
                    int[] iArr2 = this.o0;
                    int i6 = i + 1;
                    int i7 = i2 - i;
                    System.arraycopy(iArr2, i6, iArr2, i, i7);
                    Object[] objArr2 = this.p0;
                    System.arraycopy(objArr2, i6 << 1, objArr2, i3, i7 << 1);
                }
                Object[] objArr3 = this.p0;
                int i8 = i2 << 1;
                objArr3[i8] = null;
                objArr3[i8 + 1] = null;
            } else {
                if (i4 > 8) {
                    i5 = i4 + (i4 >> 1);
                }
                int[] iArr3 = this.o0;
                Object[] objArr4 = this.p0;
                e(i5);
                if (i4 == this.q0) {
                    if (i > 0) {
                        System.arraycopy(iArr3, 0, this.o0, 0, i);
                        System.arraycopy(objArr4, 0, this.p0, 0, i3);
                    }
                    if (i < i2) {
                        int i9 = i + 1;
                        int i10 = i2 - i;
                        System.arraycopy(iArr3, i9, this.o0, i, i10);
                        System.arraycopy(objArr4, i9 << 1, this.p0, i3, i10 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
        }
        if (i4 == this.q0) {
            this.q0 = i2;
            return v;
        }
        throw new ConcurrentModificationException();
    }

    public void clear() {
        int i = this.q0;
        if (i > 0) {
            int[] iArr = this.o0;
            Object[] objArr = this.p0;
            this.o0 = e.f2441a;
            this.p0 = e.f2443c;
            this.q0 = 0;
            a(iArr, objArr, i);
        }
        if (this.q0 > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(@Nullable Object obj) {
        return a(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return b(obj) >= 0;
    }

    public V d(int i) {
        return (V) this.p0[(i << 1) + 1];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (size() != iVar.size()) {
                return false;
            }
            for (int i = 0; i < this.q0; i++) {
                try {
                    K b2 = b(i);
                    V d2 = d(i);
                    Object obj2 = iVar.get(b2);
                    if (d2 == null) {
                        if (obj2 != null || !iVar.containsKey(b2)) {
                            return false;
                        }
                    } else if (!d2.equals(obj2)) {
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
            for (int i2 = 0; i2 < this.q0; i2++) {
                try {
                    K b3 = b(i2);
                    V d3 = d(i2);
                    Object obj3 = map.get(b3);
                    if (d3 == null) {
                        if (obj3 != null || !map.containsKey(b3)) {
                            return false;
                        }
                    } else if (!d3.equals(obj3)) {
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
        int a2 = a(obj);
        return a2 >= 0 ? (V) this.p0[(a2 << 1) + 1] : v;
    }

    public int hashCode() {
        int[] iArr = this.o0;
        Object[] objArr = this.p0;
        int i = this.q0;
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
        return this.q0 <= 0;
    }

    @Nullable
    public V put(K k, V v) {
        int i;
        int i2;
        int i3 = this.q0;
        if (k == null) {
            i2 = a();
            i = 0;
        } else {
            int hashCode = k.hashCode();
            i = hashCode;
            i2 = a(k, hashCode);
        }
        if (i2 >= 0) {
            int i4 = (i2 << 1) + 1;
            Object[] objArr = this.p0;
            V v2 = (V) objArr[i4];
            objArr[i4] = v;
            return v2;
        }
        int i5 = ~i2;
        if (i3 >= this.o0.length) {
            int i6 = 4;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 >= 4) {
                i6 = 8;
            }
            int[] iArr = this.o0;
            Object[] objArr2 = this.p0;
            e(i6);
            if (i3 == this.q0) {
                int[] iArr2 = this.o0;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.p0, 0, objArr2.length);
                }
                a(iArr, objArr2, i3);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i5 < i3) {
            int[] iArr3 = this.o0;
            int i7 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i7, i3 - i5);
            Object[] objArr3 = this.p0;
            System.arraycopy(objArr3, i5 << 1, objArr3, i7 << 1, (this.q0 - i5) << 1);
        }
        int i8 = this.q0;
        if (i3 == i8) {
            int[] iArr4 = this.o0;
            if (i5 < iArr4.length) {
                iArr4[i5] = i;
                Object[] objArr4 = this.p0;
                int i9 = i5 << 1;
                objArr4[i9] = k;
                objArr4[i9 + 1] = v;
                this.q0 = i8 + 1;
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
        int a2 = a(obj);
        if (a2 >= 0) {
            return c(a2);
        }
        return null;
    }

    @Nullable
    public V replace(K k, V v) {
        int a2 = a(k);
        if (a2 >= 0) {
            return a(a2, (int) v);
        }
        return null;
    }

    public int size() {
        return this.q0;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.q0 * 28);
        sb.append('{');
        for (int i = 0; i < this.q0; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K b2 = b(i);
            if (b2 != this) {
                sb.append(b2);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V d2 = d(i);
            if (d2 != this) {
                sb.append(d2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    int a(Object obj, int i) {
        int i2 = this.q0;
        if (i2 == 0) {
            return -1;
        }
        int a2 = a(this.o0, i2, i);
        if (a2 < 0 || obj.equals(this.p0[a2 << 1])) {
            return a2;
        }
        int i3 = a2 + 1;
        while (i3 < i2 && this.o0[i3] == i) {
            if (obj.equals(this.p0[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a2 - 1; i4 >= 0 && this.o0[i4] == i; i4--) {
            if (obj.equals(this.p0[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public boolean remove(Object obj, Object obj2) {
        int a2 = a(obj);
        if (a2 < 0) {
            return false;
        }
        V d2 = d(a2);
        if (obj2 != d2 && (obj2 == null || !obj2.equals(d2))) {
            return false;
        }
        c(a2);
        return true;
    }

    public boolean replace(K k, V v, V v2) {
        int a2 = a(k);
        if (a2 < 0) {
            return false;
        }
        V d2 = d(a2);
        if (d2 != v && (v == null || !v.equals(d2))) {
            return false;
        }
        a(a2, (int) v2);
        return true;
    }

    public i(int i) {
        if (i == 0) {
            this.o0 = e.f2441a;
            this.p0 = e.f2443c;
        } else {
            e(i);
        }
        this.q0 = 0;
    }

    public K b(int i) {
        return (K) this.p0[i << 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(i<K, V> iVar) {
        this();
        if (iVar != 0) {
            a((i) iVar);
        }
    }

    int a() {
        int i = this.q0;
        if (i == 0) {
            return -1;
        }
        int a2 = a(this.o0, i, 0);
        if (a2 < 0 || this.p0[a2 << 1] == null) {
            return a2;
        }
        int i2 = a2 + 1;
        while (i2 < i && this.o0[i2] == 0) {
            if (this.p0[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = a2 - 1; i3 >= 0 && this.o0[i3] == 0; i3--) {
            if (this.p0[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    private static void a(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (i.class) {
                if (z0 < 10) {
                    objArr[0] = y0;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    y0 = objArr;
                    z0++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (i.class) {
                if (x0 < 10) {
                    objArr[0] = w0;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    w0 = objArr;
                    x0++;
                }
            }
        }
    }

    public void a(int i) {
        int i2 = this.q0;
        int[] iArr = this.o0;
        if (iArr.length < i) {
            Object[] objArr = this.p0;
            e(i);
            if (this.q0 > 0) {
                System.arraycopy(iArr, 0, this.o0, 0, i2);
                System.arraycopy(objArr, 0, this.p0, 0, i2 << 1);
            }
            a(iArr, objArr, i2);
        }
        if (this.q0 != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public int a(@Nullable Object obj) {
        return obj == null ? a() : a(obj, obj.hashCode());
    }

    public V a(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.p0;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(@NonNull i<? extends K, ? extends V> iVar) {
        int i = iVar.q0;
        a(this.q0 + i);
        if (this.q0 != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(iVar.b(i2), iVar.d(i2));
            }
        } else if (i > 0) {
            System.arraycopy(iVar.o0, 0, this.o0, 0, i);
            System.arraycopy(iVar.p0, 0, this.p0, 0, i << 1);
            this.q0 = i;
        }
    }
}
