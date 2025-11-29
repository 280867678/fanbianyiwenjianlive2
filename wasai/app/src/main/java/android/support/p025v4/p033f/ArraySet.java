package android.support.p025v4.p033f;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: android.support.v4.f.b */
/* loaded from: classes.dex */
public final class ArraySet<E> implements Collection<E>, Set<E> {

    /* renamed from: c */
    private static final int[] f2034c = new int[0];

    /* renamed from: d */
    private static final Object[] f2035d = new Object[0];

    /* renamed from: e */
    private static Object[] f2036e;

    /* renamed from: f */
    private static int f2037f;

    /* renamed from: g */
    private static Object[] f2038g;

    /* renamed from: h */
    private static int f2039h;

    /* renamed from: a */
    Object[] f2040a;

    /* renamed from: b */
    int f2041b;

    /* renamed from: i */
    private int[] f2042i;

    /* renamed from: j */
    private MapCollections<E, E> f2043j;

    /* renamed from: a */
    private int m24323a(Object obj, int i) {
        int i2 = this.f2041b;
        if (i2 == 0) {
            return -1;
        }
        int a = ContainerHelpers.m24315a(this.f2042i, i2, i);
        if (a < 0 || obj.equals(this.f2040a[a])) {
            return a;
        }
        int i3 = a + 1;
        while (i3 < i2 && this.f2042i[i3] == i) {
            if (obj.equals(this.f2040a[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a - 1; i4 >= 0 && this.f2042i[i4] == i; i4--) {
            if (obj.equals(this.f2040a[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    /* renamed from: a */
    private int m24326a() {
        int i = this.f2041b;
        if (i == 0) {
            return -1;
        }
        int a = ContainerHelpers.m24315a(this.f2042i, i, 0);
        if (a < 0 || this.f2040a[a] == null) {
            return a;
        }
        int i2 = a + 1;
        while (i2 < i && this.f2042i[i2] == 0) {
            if (this.f2040a[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = a - 1; i3 >= 0 && this.f2042i[i3] == 0; i3--) {
            if (this.f2040a[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    /* renamed from: d */
    private void m24318d(int i) {
        if (i == 8) {
            synchronized (ArraySet.class) {
                if (f2038g != null) {
                    Object[] objArr = f2038g;
                    this.f2040a = objArr;
                    f2038g = (Object[]) objArr[0];
                    this.f2042i = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f2039h--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (ArraySet.class) {
                if (f2036e != null) {
                    Object[] objArr2 = f2036e;
                    this.f2040a = objArr2;
                    f2036e = (Object[]) objArr2[0];
                    this.f2042i = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f2037f--;
                    return;
                }
            }
        }
        this.f2042i = new int[i];
        this.f2040a = new Object[i];
    }

    /* renamed from: a */
    private static void m24322a(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (ArraySet.class) {
                if (f2039h < 10) {
                    objArr[0] = f2038g;
                    objArr[1] = iArr;
                    for (int i2 = i - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f2038g = objArr;
                    f2039h++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (ArraySet.class) {
                if (f2037f < 10) {
                    objArr[0] = f2036e;
                    objArr[1] = iArr;
                    for (int i3 = i - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f2036e = objArr;
                    f2037f++;
                }
            }
        }
    }

    public ArraySet() {
        this(0);
    }

    public ArraySet(int i) {
        if (i == 0) {
            this.f2042i = f2034c;
            this.f2040a = f2035d;
        } else {
            m24318d(i);
        }
        this.f2041b = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArraySet(Collection<E> collection) {
        this();
        if (collection != 0) {
            addAll(collection);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.f2041b;
        if (i != 0) {
            m24322a(this.f2042i, this.f2040a, i);
            this.f2042i = f2034c;
            this.f2040a = f2035d;
            this.f2041b = 0;
        }
    }

    /* renamed from: a */
    public void m24325a(int i) {
        int[] iArr = this.f2042i;
        if (iArr.length < i) {
            Object[] objArr = this.f2040a;
            m24318d(i);
            int i2 = this.f2041b;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.f2042i, 0, i2);
                System.arraycopy(objArr, 0, this.f2040a, 0, this.f2041b);
            }
            m24322a(iArr, objArr, this.f2041b);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return m24324a(obj) >= 0;
    }

    /* renamed from: a */
    public int m24324a(Object obj) {
        return obj == null ? m24326a() : m24323a(obj, obj.hashCode());
    }

    /* renamed from: b */
    public E m24320b(int i) {
        return (E) this.f2040a[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f2041b <= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int i2;
        if (e == null) {
            i2 = m24326a();
            i = 0;
        } else {
            int hashCode = e.hashCode();
            i = hashCode;
            i2 = m24323a(e, hashCode);
        }
        if (i2 >= 0) {
            return false;
        }
        int i3 = ~i2;
        int i4 = this.f2041b;
        if (i4 >= this.f2042i.length) {
            int i5 = 4;
            if (i4 >= 8) {
                i5 = (i4 >> 1) + i4;
            } else if (i4 >= 4) {
                i5 = 8;
            }
            int[] iArr = this.f2042i;
            Object[] objArr = this.f2040a;
            m24318d(i5);
            int[] iArr2 = this.f2042i;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f2040a, 0, objArr.length);
            }
            m24322a(iArr, objArr, this.f2041b);
        }
        int i6 = this.f2041b;
        if (i3 < i6) {
            int[] iArr3 = this.f2042i;
            int i7 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i7, i6 - i3);
            Object[] objArr2 = this.f2040a;
            System.arraycopy(objArr2, i3, objArr2, i7, this.f2041b - i3);
        }
        this.f2042i[i3] = i;
        this.f2040a[i3] = e;
        this.f2041b++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int a = m24324a(obj);
        if (a < 0) {
            return false;
        }
        m24319c(a);
        return true;
    }

    /* renamed from: c */
    public E m24319c(int i) {
        Object[] objArr = this.f2040a;
        E e = (E) objArr[i];
        int i2 = this.f2041b;
        if (i2 <= 1) {
            m24322a(this.f2042i, objArr, i2);
            this.f2042i = f2034c;
            this.f2040a = f2035d;
            this.f2041b = 0;
        } else {
            int[] iArr = this.f2042i;
            int i3 = 8;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                this.f2041b--;
                int i4 = this.f2041b;
                if (i < i4) {
                    int[] iArr2 = this.f2042i;
                    int i5 = i + 1;
                    System.arraycopy(iArr2, i5, iArr2, i, i4 - i);
                    Object[] objArr2 = this.f2040a;
                    System.arraycopy(objArr2, i5, objArr2, i, this.f2041b - i);
                }
                this.f2040a[this.f2041b] = null;
            } else {
                if (i2 > 8) {
                    i3 = i2 + (i2 >> 1);
                }
                int[] iArr3 = this.f2042i;
                Object[] objArr3 = this.f2040a;
                m24318d(i3);
                this.f2041b--;
                if (i > 0) {
                    System.arraycopy(iArr3, 0, this.f2042i, 0, i);
                    System.arraycopy(objArr3, 0, this.f2040a, 0, i);
                }
                int i6 = this.f2041b;
                if (i < i6) {
                    int i7 = i + 1;
                    System.arraycopy(iArr3, i7, this.f2042i, i, i6 - i);
                    System.arraycopy(objArr3, i7, this.f2040a, i, this.f2041b - i);
                }
            }
        }
        return e;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f2041b;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.f2041b;
        Object[] objArr = new Object[i];
        System.arraycopy(this.f2040a, 0, objArr, 0, i);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f2041b) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f2041b));
        }
        System.arraycopy(this.f2040a, 0, tArr, 0, this.f2041b);
        int length = tArr.length;
        int i = this.f2041b;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        for (int i = 0; i < this.f2041b; i++) {
            try {
                if (!set.contains(m24320b(i))) {
                    return false;
                }
            } catch (ClassCastException unused) {
                return false;
            } catch (NullPointerException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f2042i;
        int i = this.f2041b;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f2041b * 14);
        sb.append('{');
        for (int i = 0; i < this.f2041b; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E b = m24320b(i);
            if (b != this) {
                sb.append(b);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: b */
    private MapCollections<E, E> m24321b() {
        if (this.f2043j == null) {
            this.f2043j = new MapCollections<E, E>() { // from class: android.support.v4.f.b.1
                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: a */
                protected int mo24289a() {
                    return ArraySet.this.f2041b;
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: a */
                protected Object mo24287a(int i, int i2) {
                    return ArraySet.this.f2040a[i];
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: a */
                protected int mo24285a(Object obj) {
                    return ArraySet.this.m24324a(obj);
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: b */
                protected int mo24278b(Object obj) {
                    return ArraySet.this.m24324a(obj);
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: b */
                protected Map<E, E> mo24280b() {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: a */
                protected void mo24284a(E e, E e2) {
                    ArraySet.this.add(e);
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: a */
                protected E mo24286a(int i, E e) {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: a */
                protected void mo24288a(int i) {
                    ArraySet.this.m24319c(i);
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: c */
                protected void mo24276c() {
                    ArraySet.this.clear();
                }
            };
        }
        return this.f2043j;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return m24321b().m24273e().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!contains(it2.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        m24325a(this.f2041b + collection.size());
        Iterator<? extends E> it2 = collection.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z |= add(it2.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z |= remove(it2.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.f2041b - 1; i >= 0; i--) {
            if (!collection.contains(this.f2040a[i])) {
                m24319c(i);
                z = true;
            }
        }
        return z;
    }
}
