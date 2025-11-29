package androidx.p013b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: androidx.b.b */
/* loaded from: classes.dex */
public final class ArraySet<E> implements Collection<E>, Set<E> {

    /* renamed from: c */
    private static final boolean f1765c = false;

    /* renamed from: d */
    private static final String f1766d = "ArraySet";

    /* renamed from: e */
    private static final int[] f1767e = new int[0];

    /* renamed from: f */
    private static final Object[] f1768f = new Object[0];

    /* renamed from: g */
    private static final int f1769g = 4;

    /* renamed from: h */
    private static final int f1770h = 10;
    @Nullable

    /* renamed from: i */
    private static Object[] f1771i;

    /* renamed from: j */
    private static int f1772j;
    @Nullable

    /* renamed from: k */
    private static Object[] f1773k;

    /* renamed from: l */
    private static int f1774l;

    /* renamed from: a */
    Object[] f1775a;

    /* renamed from: b */
    int f1776b;

    /* renamed from: m */
    private int[] f1777m;

    /* renamed from: n */
    private MapCollections<E, E> f1778n;

    /* renamed from: a */
    private int m42306a(Object obj, int i) {
        int i2 = this.f1776b;
        if (i2 == 0) {
            return -1;
        }
        int a = ContainerHelpers.m42271a(this.f1777m, i2, i);
        if (a < 0 || obj.equals(this.f1775a[a])) {
            return a;
        }
        int i3 = a + 1;
        while (i3 < i2 && this.f1777m[i3] == i) {
            if (obj.equals(this.f1775a[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a - 1; i4 >= 0 && this.f1777m[i4] == i; i4--) {
            if (obj.equals(this.f1775a[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    /* renamed from: a */
    private int m42310a() {
        int i = this.f1776b;
        if (i == 0) {
            return -1;
        }
        int a = ContainerHelpers.m42271a(this.f1777m, i, 0);
        if (a < 0 || this.f1775a[a] == null) {
            return a;
        }
        int i2 = a + 1;
        while (i2 < i && this.f1777m[i2] == 0) {
            if (this.f1775a[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = a - 1; i3 >= 0 && this.f1777m[i3] == 0; i3--) {
            if (this.f1775a[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    /* renamed from: d */
    private void m42300d(int i) {
        if (i == 8) {
            synchronized (ArraySet.class) {
                if (f1773k != null) {
                    Object[] objArr = f1773k;
                    this.f1775a = objArr;
                    f1773k = (Object[]) objArr[0];
                    this.f1777m = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f1774l--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (ArraySet.class) {
                if (f1771i != null) {
                    Object[] objArr2 = f1771i;
                    this.f1775a = objArr2;
                    f1771i = (Object[]) objArr2[0];
                    this.f1777m = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f1772j--;
                    return;
                }
            }
        }
        this.f1777m = new int[i];
        this.f1775a = new Object[i];
    }

    /* renamed from: a */
    private static void m42305a(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (ArraySet.class) {
                if (f1774l < 10) {
                    objArr[0] = f1773k;
                    objArr[1] = iArr;
                    for (int i2 = i - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f1773k = objArr;
                    f1774l++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (ArraySet.class) {
                if (f1772j < 10) {
                    objArr[0] = f1771i;
                    objArr[1] = iArr;
                    for (int i3 = i - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f1771i = objArr;
                    f1772j++;
                }
            }
        }
    }

    public ArraySet() {
        this(0);
    }

    public ArraySet(int i) {
        if (i == 0) {
            this.f1777m = f1767e;
            this.f1775a = f1768f;
        } else {
            m42300d(i);
        }
        this.f1776b = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArraySet(@Nullable ArraySet<E> bVar) {
        this();
        if (bVar != 0) {
            m42308a((ArraySet) bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArraySet(@Nullable Collection<E> collection) {
        this();
        if (collection != 0) {
            addAll(collection);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.f1776b;
        if (i != 0) {
            m42305a(this.f1777m, this.f1775a, i);
            this.f1777m = f1767e;
            this.f1775a = f1768f;
            this.f1776b = 0;
        }
    }

    /* renamed from: a */
    public void m42309a(int i) {
        int[] iArr = this.f1777m;
        if (iArr.length < i) {
            Object[] objArr = this.f1775a;
            m42300d(i);
            int i2 = this.f1776b;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.f1777m, 0, i2);
                System.arraycopy(objArr, 0, this.f1775a, 0, this.f1776b);
            }
            m42305a(iArr, objArr, this.f1776b);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(@Nullable Object obj) {
        return m42307a(obj) >= 0;
    }

    /* renamed from: a */
    public int m42307a(@Nullable Object obj) {
        return obj == null ? m42310a() : m42306a(obj, obj.hashCode());
    }

    @Nullable
    /* renamed from: b */
    public E m42303b(int i) {
        return (E) this.f1775a[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f1776b <= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(@Nullable E e) {
        int i;
        int i2;
        if (e == null) {
            i2 = m42310a();
            i = 0;
        } else {
            int hashCode = e.hashCode();
            i = hashCode;
            i2 = m42306a(e, hashCode);
        }
        if (i2 >= 0) {
            return false;
        }
        int i3 = ~i2;
        int i4 = this.f1776b;
        if (i4 >= this.f1777m.length) {
            int i5 = 4;
            if (i4 >= 8) {
                i5 = (i4 >> 1) + i4;
            } else if (i4 >= 4) {
                i5 = 8;
            }
            int[] iArr = this.f1777m;
            Object[] objArr = this.f1775a;
            m42300d(i5);
            int[] iArr2 = this.f1777m;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f1775a, 0, objArr.length);
            }
            m42305a(iArr, objArr, this.f1776b);
        }
        int i6 = this.f1776b;
        if (i3 < i6) {
            int[] iArr3 = this.f1777m;
            int i7 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i7, i6 - i3);
            Object[] objArr2 = this.f1775a;
            System.arraycopy(objArr2, i3, objArr2, i7, this.f1776b - i3);
        }
        this.f1777m[i3] = i;
        this.f1775a[i3] = e;
        this.f1776b++;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m42308a(@NonNull ArraySet<? extends E> bVar) {
        int i = bVar.f1776b;
        m42309a(this.f1776b + i);
        if (this.f1776b != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                add(bVar.m42303b(i2));
            }
        } else if (i > 0) {
            System.arraycopy(bVar.f1777m, 0, this.f1777m, 0, i);
            System.arraycopy(bVar.f1775a, 0, this.f1775a, 0, i);
            this.f1776b = i;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(@Nullable Object obj) {
        int a = m42307a(obj);
        if (a < 0) {
            return false;
        }
        m42301c(a);
        return true;
    }

    /* renamed from: c */
    public E m42301c(int i) {
        Object[] objArr = this.f1775a;
        E e = (E) objArr[i];
        int i2 = this.f1776b;
        if (i2 <= 1) {
            m42305a(this.f1777m, objArr, i2);
            this.f1777m = f1767e;
            this.f1775a = f1768f;
            this.f1776b = 0;
        } else {
            int[] iArr = this.f1777m;
            int i3 = 8;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                this.f1776b--;
                int i4 = this.f1776b;
                if (i < i4) {
                    int[] iArr2 = this.f1777m;
                    int i5 = i + 1;
                    System.arraycopy(iArr2, i5, iArr2, i, i4 - i);
                    Object[] objArr2 = this.f1775a;
                    System.arraycopy(objArr2, i5, objArr2, i, this.f1776b - i);
                }
                this.f1775a[this.f1776b] = null;
            } else {
                if (i2 > 8) {
                    i3 = i2 + (i2 >> 1);
                }
                int[] iArr3 = this.f1777m;
                Object[] objArr3 = this.f1775a;
                m42300d(i3);
                this.f1776b--;
                if (i > 0) {
                    System.arraycopy(iArr3, 0, this.f1777m, 0, i);
                    System.arraycopy(objArr3, 0, this.f1775a, 0, i);
                }
                int i6 = this.f1776b;
                if (i < i6) {
                    int i7 = i + 1;
                    System.arraycopy(iArr3, i7, this.f1777m, i, i6 - i);
                    System.arraycopy(objArr3, i7, this.f1775a, i, this.f1776b - i);
                }
            }
        }
        return e;
    }

    /* renamed from: b */
    public boolean m42302b(@NonNull ArraySet<? extends E> bVar) {
        int i = bVar.f1776b;
        int i2 = this.f1776b;
        for (int i3 = 0; i3 < i; i3++) {
            remove(bVar.m42303b(i3));
        }
        return i2 != this.f1776b;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f1776b;
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public Object[] toArray() {
        int i = this.f1776b;
        Object[] objArr = new Object[i];
        System.arraycopy(this.f1775a, 0, objArr, 0, i);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public <T> T[] toArray(@NonNull T[] tArr) {
        if (tArr.length < this.f1776b) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f1776b));
        }
        System.arraycopy(this.f1775a, 0, tArr, 0, this.f1776b);
        int length = tArr.length;
        int i = this.f1776b;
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
        for (int i = 0; i < this.f1776b; i++) {
            try {
                if (!set.contains(m42303b(i))) {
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
        int[] iArr = this.f1777m;
        int i = this.f1776b;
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
        StringBuilder sb = new StringBuilder(this.f1776b * 14);
        sb.append('{');
        for (int i = 0; i < this.f1776b; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E b = m42303b(i);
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
    private MapCollections<E, E> m42304b() {
        if (this.f1778n == null) {
            this.f1778n = new MapCollections<E, E>() { // from class: androidx.b.b.1
                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected int mo42227a() {
                    return ArraySet.this.f1776b;
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected Object mo42225a(int i, int i2) {
                    return ArraySet.this.f1775a[i];
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected int mo42223a(Object obj) {
                    return ArraySet.this.m42307a(obj);
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: b */
                protected int mo42216b(Object obj) {
                    return ArraySet.this.m42307a(obj);
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: b */
                protected Map<E, E> mo42218b() {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected void mo42222a(E e, E e2) {
                    ArraySet.this.add(e);
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected E mo42224a(int i, E e) {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected void mo42226a(int i) {
                    ArraySet.this.m42301c(i);
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: c */
                protected void mo42214c() {
                    ArraySet.this.clear();
                }
            };
        }
        return this.f1778n;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return m42304b().m42211e().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(@NonNull Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection, java.util.Set
    public boolean addAll(@NonNull Collection<? extends E> collection) {
        m42309a(this.f1776b + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= add(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(@NonNull Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= remove(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(@NonNull Collection<?> collection) {
        boolean z = false;
        for (int i = this.f1776b - 1; i >= 0; i--) {
            if (!collection.contains(this.f1775a[i])) {
                m42301c(i);
                z = true;
            }
        }
        return z;
    }
}
