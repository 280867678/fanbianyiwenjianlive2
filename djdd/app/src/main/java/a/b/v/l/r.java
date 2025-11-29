package a.b.v.l;

import a.b.a.g0;
import a.b.a.h0;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: SimpleArrayMap.java */
/* loaded from: classes.dex */
public class r<K, V> {

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f650d = false;

    /* renamed from: e  reason: collision with root package name */
    private static final String f651e = "ArrayMap";

    /* renamed from: f  reason: collision with root package name */
    private static final boolean f652f = true;

    /* renamed from: g  reason: collision with root package name */
    private static final int f653g = 4;

    /* renamed from: h  reason: collision with root package name */
    private static final int f654h = 10;
    @h0

    /* renamed from: i  reason: collision with root package name */
    static Object[] f655i;

    /* renamed from: j  reason: collision with root package name */
    static int f656j;
    @h0

    /* renamed from: k  reason: collision with root package name */
    static Object[] f657k;
    static int l;

    /* renamed from: a  reason: collision with root package name */
    int[] f658a;

    /* renamed from: b  reason: collision with root package name */
    Object[] f659b;

    /* renamed from: c  reason: collision with root package name */
    int f660c;

    public r() {
        this.f658a = g.f601a;
        this.f659b = g.f603c;
        this.f660c = 0;
    }

    private static int a(int[] iArr, int i2, int i3) {
        try {
            return g.a(iArr, i2, i3);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private void e(int i2) {
        if (i2 == 8) {
            synchronized (a.class) {
                if (f657k != null) {
                    Object[] objArr = f657k;
                    this.f659b = objArr;
                    f657k = (Object[]) objArr[0];
                    this.f658a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    l--;
                    return;
                }
            }
        } else if (i2 == 4) {
            synchronized (a.class) {
                if (f655i != null) {
                    Object[] objArr2 = f655i;
                    this.f659b = objArr2;
                    f655i = (Object[]) objArr2[0];
                    this.f658a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f656j--;
                    return;
                }
            }
        }
        this.f658a = new int[i2];
        this.f659b = new Object[i2 << 1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(Object obj) {
        int i2 = this.f660c * 2;
        Object[] objArr = this.f659b;
        if (obj == null) {
            for (int i3 = 1; i3 < i2; i3 += 2) {
                if (objArr[i3] == null) {
                    return i3 >> 1;
                }
            }
            return -1;
        }
        for (int i4 = 1; i4 < i2; i4 += 2) {
            if (obj.equals(objArr[i4])) {
                return i4 >> 1;
            }
        }
        return -1;
    }

    public V c(int i2) {
        int i3;
        Object[] objArr = this.f659b;
        int i4 = i2 << 1;
        V v = (V) objArr[i4 + 1];
        int i5 = this.f660c;
        if (i5 <= 1) {
            a(this.f658a, objArr, i5);
            this.f658a = g.f601a;
            this.f659b = g.f603c;
            i3 = 0;
        } else {
            i3 = i5 - 1;
            int[] iArr = this.f658a;
            int i6 = 8;
            if (iArr.length <= 8 || i5 >= iArr.length / 3) {
                if (i2 < i3) {
                    int[] iArr2 = this.f658a;
                    int i7 = i2 + 1;
                    int i8 = i3 - i2;
                    System.arraycopy(iArr2, i7, iArr2, i2, i8);
                    Object[] objArr2 = this.f659b;
                    System.arraycopy(objArr2, i7 << 1, objArr2, i4, i8 << 1);
                }
                Object[] objArr3 = this.f659b;
                int i9 = i3 << 1;
                objArr3[i9] = null;
                objArr3[i9 + 1] = null;
            } else {
                if (i5 > 8) {
                    i6 = i5 + (i5 >> 1);
                }
                int[] iArr3 = this.f658a;
                Object[] objArr4 = this.f659b;
                e(i6);
                if (i5 == this.f660c) {
                    if (i2 > 0) {
                        System.arraycopy(iArr3, 0, this.f658a, 0, i2);
                        System.arraycopy(objArr4, 0, this.f659b, 0, i4);
                    }
                    if (i2 < i3) {
                        int i10 = i2 + 1;
                        int i11 = i3 - i2;
                        System.arraycopy(iArr3, i10, this.f658a, i2, i11);
                        System.arraycopy(objArr4, i10 << 1, this.f659b, i4, i11 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
        }
        if (i5 == this.f660c) {
            this.f660c = i3;
            return v;
        }
        throw new ConcurrentModificationException();
    }

    public void clear() {
        int i2 = this.f660c;
        if (i2 > 0) {
            int[] iArr = this.f658a;
            Object[] objArr = this.f659b;
            this.f658a = g.f601a;
            this.f659b = g.f603c;
            this.f660c = 0;
            a(iArr, objArr, i2);
        }
        if (this.f660c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(@h0 Object obj) {
        return a(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return b(obj) >= 0;
    }

    public V d(int i2) {
        return (V) this.f659b[(i2 << 1) + 1];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (size() != rVar.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.f660c; i2++) {
                try {
                    K b2 = b(i2);
                    V d2 = d(i2);
                    Object obj2 = rVar.get(b2);
                    if (d2 == null) {
                        if (obj2 != null || !rVar.containsKey(b2)) {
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
            for (int i3 = 0; i3 < this.f660c; i3++) {
                try {
                    K b3 = b(i3);
                    V d3 = d(i3);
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

    @h0
    public V get(Object obj) {
        int a2 = a(obj);
        if (a2 >= 0) {
            return (V) this.f659b[(a2 << 1) + 1];
        }
        return null;
    }

    public int hashCode() {
        int[] iArr = this.f658a;
        Object[] objArr = this.f659b;
        int i2 = this.f660c;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i3 < i2) {
            Object obj = objArr[i5];
            i4 += (obj == null ? 0 : obj.hashCode()) ^ iArr[i3];
            i3++;
            i5 += 2;
        }
        return i4;
    }

    public boolean isEmpty() {
        return this.f660c <= 0;
    }

    @h0
    public V put(K k2, V v) {
        int i2;
        int i3;
        int i4 = this.f660c;
        if (k2 == null) {
            i3 = a();
            i2 = 0;
        } else {
            int hashCode = k2.hashCode();
            i2 = hashCode;
            i3 = a(k2, hashCode);
        }
        if (i3 >= 0) {
            int i5 = (i3 << 1) + 1;
            Object[] objArr = this.f659b;
            V v2 = (V) objArr[i5];
            objArr[i5] = v;
            return v2;
        }
        int i6 = i3 ^ (-1);
        if (i4 >= this.f658a.length) {
            int i7 = 4;
            if (i4 >= 8) {
                i7 = (i4 >> 1) + i4;
            } else if (i4 >= 4) {
                i7 = 8;
            }
            int[] iArr = this.f658a;
            Object[] objArr2 = this.f659b;
            e(i7);
            if (i4 == this.f660c) {
                int[] iArr2 = this.f658a;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.f659b, 0, objArr2.length);
                }
                a(iArr, objArr2, i4);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i6 < i4) {
            int[] iArr3 = this.f658a;
            int i8 = i6 + 1;
            System.arraycopy(iArr3, i6, iArr3, i8, i4 - i6);
            Object[] objArr3 = this.f659b;
            System.arraycopy(objArr3, i6 << 1, objArr3, i8 << 1, (this.f660c - i6) << 1);
        }
        int i9 = this.f660c;
        if (i4 == i9) {
            int[] iArr4 = this.f658a;
            if (i6 < iArr4.length) {
                iArr4[i6] = i2;
                Object[] objArr4 = this.f659b;
                int i10 = i6 << 1;
                objArr4[i10] = k2;
                objArr4[i10 + 1] = v;
                this.f660c = i9 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    @h0
    public V remove(Object obj) {
        int a2 = a(obj);
        if (a2 >= 0) {
            return c(a2);
        }
        return null;
    }

    public int size() {
        return this.f660c;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f660c * 28);
        sb.append('{');
        for (int i2 = 0; i2 < this.f660c; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            K b2 = b(i2);
            if (b2 != this) {
                sb.append(b2);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V d2 = d(i2);
            if (d2 != this) {
                sb.append(d2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    int a(Object obj, int i2) {
        int i3 = this.f660c;
        if (i3 == 0) {
            return -1;
        }
        int a2 = a(this.f658a, i3, i2);
        if (a2 < 0 || obj.equals(this.f659b[a2 << 1])) {
            return a2;
        }
        int i4 = a2 + 1;
        while (i4 < i3 && this.f658a[i4] == i2) {
            if (obj.equals(this.f659b[i4 << 1])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = a2 - 1; i5 >= 0 && this.f658a[i5] == i2; i5--) {
            if (obj.equals(this.f659b[i5 << 1])) {
                return i5;
            }
        }
        return i4 ^ (-1);
    }

    public r(int i2) {
        if (i2 == 0) {
            this.f658a = g.f601a;
            this.f659b = g.f603c;
        } else {
            e(i2);
        }
        this.f660c = 0;
    }

    public K b(int i2) {
        return (K) this.f659b[i2 << 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r(r<K, V> rVar) {
        this();
        if (rVar != 0) {
            a((r) rVar);
        }
    }

    int a() {
        int i2 = this.f660c;
        if (i2 == 0) {
            return -1;
        }
        int a2 = a(this.f658a, i2, 0);
        if (a2 < 0 || this.f659b[a2 << 1] == null) {
            return a2;
        }
        int i3 = a2 + 1;
        while (i3 < i2 && this.f658a[i3] == 0) {
            if (this.f659b[i3 << 1] == null) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a2 - 1; i4 >= 0 && this.f658a[i4] == 0; i4--) {
            if (this.f659b[i4 << 1] == null) {
                return i4;
            }
        }
        return i3 ^ (-1);
    }

    private static void a(int[] iArr, Object[] objArr, int i2) {
        if (iArr.length == 8) {
            synchronized (a.class) {
                if (l < 10) {
                    objArr[0] = f657k;
                    objArr[1] = iArr;
                    for (int i3 = (i2 << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f657k = objArr;
                    l++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (a.class) {
                if (f656j < 10) {
                    objArr[0] = f655i;
                    objArr[1] = iArr;
                    for (int i4 = (i2 << 1) - 1; i4 >= 2; i4--) {
                        objArr[i4] = null;
                    }
                    f655i = objArr;
                    f656j++;
                }
            }
        }
    }

    public void a(int i2) {
        int i3 = this.f660c;
        int[] iArr = this.f658a;
        if (iArr.length < i2) {
            Object[] objArr = this.f659b;
            e(i2);
            if (this.f660c > 0) {
                System.arraycopy(iArr, 0, this.f658a, 0, i3);
                System.arraycopy(objArr, 0, this.f659b, 0, i3 << 1);
            }
            a(iArr, objArr, i3);
        }
        if (this.f660c != i3) {
            throw new ConcurrentModificationException();
        }
    }

    public int a(@h0 Object obj) {
        return obj == null ? a() : a(obj, obj.hashCode());
    }

    public V a(int i2, V v) {
        int i3 = (i2 << 1) + 1;
        Object[] objArr = this.f659b;
        V v2 = (V) objArr[i3];
        objArr[i3] = v;
        return v2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(@g0 r<? extends K, ? extends V> rVar) {
        int i2 = rVar.f660c;
        a(this.f660c + i2);
        if (this.f660c != 0) {
            for (int i3 = 0; i3 < i2; i3++) {
                put(rVar.b(i3), rVar.d(i3));
            }
        } else if (i2 > 0) {
            System.arraycopy(rVar.f658a, 0, this.f658a, 0, i2);
            System.arraycopy(rVar.f659b, 0, this.f659b, 0, i2 << 1);
            this.f660c = i2;
        }
    }
}
