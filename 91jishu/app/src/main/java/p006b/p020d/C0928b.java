package p006b.p020d;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: b.d.b */
/* loaded from: classes.dex */
public final class C0928b<E> implements Collection<E>, Set<E> {

    /* renamed from: a */
    private static final int[] f4890a = new int[0];

    /* renamed from: b */
    private static final Object[] f4891b = new Object[0];

    /* renamed from: c */
    private static Object[] f4892c;

    /* renamed from: d */
    private static int f4893d;

    /* renamed from: e */
    private static Object[] f4894e;

    /* renamed from: f */
    private static int f4895f;

    /* renamed from: g */
    private int[] f4896g;

    /* renamed from: h */
    Object[] f4897h;

    /* renamed from: i */
    int f4898i;

    /* renamed from: j */
    private AbstractC0933f<E, E> f4899j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.d.b$a */
    /* loaded from: classes.dex */
    public class C0929a extends AbstractC0933f<E, E> {
        C0929a() {
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: a */
        protected void mo22556a() {
            C0928b.this.clear();
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: b */
        protected Object mo22555b(int i, int i2) {
            return C0928b.this.f4897h[i];
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: c */
        protected Map<E, E> mo22554c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: d */
        protected int mo22553d() {
            return C0928b.this.f4898i;
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: e */
        protected int mo22552e(Object obj) {
            return C0928b.this.indexOf(obj);
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: f */
        protected int mo22551f(Object obj) {
            return C0928b.this.indexOf(obj);
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: g */
        protected void mo22550g(E e, E e2) {
            C0928b.this.add(e);
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: h */
        protected void mo22549h(int i) {
            C0928b.this.m22584h(i);
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: i */
        protected E mo22548i(int i, E e) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public C0928b() {
        this(0);
    }

    public C0928b(int i) {
        if (i == 0) {
            this.f4896g = f4890a;
            this.f4897h = f4891b;
        } else {
            m22590b(i);
        }
        this.f4898i = 0;
    }

    /* renamed from: b */
    private void m22590b(int i) {
        if (i == 8) {
            synchronized (C0928b.class) {
                Object[] objArr = f4894e;
                if (objArr != null) {
                    this.f4897h = objArr;
                    f4894e = (Object[]) objArr[0];
                    this.f4896g = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f4895f--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (C0928b.class) {
                Object[] objArr2 = f4892c;
                if (objArr2 != null) {
                    this.f4897h = objArr2;
                    f4892c = (Object[]) objArr2[0];
                    this.f4896g = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f4893d--;
                    return;
                }
            }
        }
        this.f4896g = new int[i];
        this.f4897h = new Object[i];
    }

    /* renamed from: d */
    private static void m22588d(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C0928b.class) {
                if (f4895f < 10) {
                    objArr[0] = f4894e;
                    objArr[1] = iArr;
                    for (int i2 = i - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f4894e = objArr;
                    f4895f++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (C0928b.class) {
                if (f4893d < 10) {
                    objArr[0] = f4892c;
                    objArr[1] = iArr;
                    for (int i3 = i - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f4892c = objArr;
                    f4893d++;
                }
            }
        }
    }

    /* renamed from: e */
    private AbstractC0933f<E, E> m22587e() {
        if (this.f4899j == null) {
            this.f4899j = new C0929a();
        }
        return this.f4899j;
    }

    /* renamed from: f */
    private int m22586f(Object obj, int i) {
        int i2 = this.f4898i;
        if (i2 == 0) {
            return -1;
        }
        int m22582a = C0930c.m22582a(this.f4896g, i2, i);
        if (m22582a < 0 || obj.equals(this.f4897h[m22582a])) {
            return m22582a;
        }
        int i3 = m22582a + 1;
        while (i3 < i2 && this.f4896g[i3] == i) {
            if (obj.equals(this.f4897h[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = m22582a - 1; i4 >= 0 && this.f4896g[i4] == i; i4--) {
            if (obj.equals(this.f4897h[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    /* renamed from: g */
    private int m22585g() {
        int i = this.f4898i;
        if (i == 0) {
            return -1;
        }
        int m22582a = C0930c.m22582a(this.f4896g, i, 0);
        if (m22582a < 0 || this.f4897h[m22582a] == null) {
            return m22582a;
        }
        int i2 = m22582a + 1;
        while (i2 < i && this.f4896g[i2] == 0) {
            if (this.f4897h[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = m22582a - 1; i3 >= 0 && this.f4896g[i3] == 0; i3--) {
            if (this.f4897h[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int m22586f;
        if (e == null) {
            m22586f = m22585g();
            i = 0;
        } else {
            int hashCode = e.hashCode();
            i = hashCode;
            m22586f = m22586f(e, hashCode);
        }
        if (m22586f >= 0) {
            return false;
        }
        int i2 = ~m22586f;
        int i3 = this.f4898i;
        int[] iArr = this.f4896g;
        if (i3 >= iArr.length) {
            int i4 = 4;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 >= 4) {
                i4 = 8;
            }
            Object[] objArr = this.f4897h;
            m22590b(i4);
            int[] iArr2 = this.f4896g;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f4897h, 0, objArr.length);
            }
            m22588d(iArr, objArr, this.f4898i);
        }
        int i5 = this.f4898i;
        if (i2 < i5) {
            int[] iArr3 = this.f4896g;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.f4897h;
            System.arraycopy(objArr2, i2, objArr2, i6, this.f4898i - i2);
        }
        this.f4896g[i2] = i;
        this.f4897h[i2] = e;
        this.f4898i++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        m22589c(this.f4898i + collection.size());
        boolean z = false;
        for (E e : collection) {
            z |= add(e);
        }
        return z;
    }

    /* renamed from: c */
    public void m22589c(int i) {
        int[] iArr = this.f4896g;
        if (iArr.length < i) {
            Object[] objArr = this.f4897h;
            m22590b(i);
            int i2 = this.f4898i;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.f4896g, 0, i2);
                System.arraycopy(objArr, 0, this.f4897h, 0, this.f4898i);
            }
            m22588d(iArr, objArr, this.f4898i);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.f4898i;
        if (i != 0) {
            m22588d(this.f4896g, this.f4897h, i);
            this.f4896g = f4890a;
            this.f4897h = f4891b;
            this.f4898i = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i = 0; i < this.f4898i; i++) {
                try {
                    if (!set.contains(m22583i(i))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: h */
    public E m22584h(int i) {
        Object[] objArr = this.f4897h;
        E e = (E) objArr[i];
        int i2 = this.f4898i;
        if (i2 <= 1) {
            m22588d(this.f4896g, objArr, i2);
            this.f4896g = f4890a;
            this.f4897h = f4891b;
            this.f4898i = 0;
        } else {
            int[] iArr = this.f4896g;
            int i3 = 8;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                int i4 = i2 - 1;
                this.f4898i = i4;
                if (i < i4) {
                    int i5 = i + 1;
                    System.arraycopy(iArr, i5, iArr, i, i4 - i);
                    Object[] objArr2 = this.f4897h;
                    System.arraycopy(objArr2, i5, objArr2, i, this.f4898i - i);
                }
                this.f4897h[this.f4898i] = null;
            } else {
                if (i2 > 8) {
                    i3 = i2 + (i2 >> 1);
                }
                m22590b(i3);
                this.f4898i--;
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.f4896g, 0, i);
                    System.arraycopy(objArr, 0, this.f4897h, 0, i);
                }
                int i6 = this.f4898i;
                if (i < i6) {
                    int i7 = i + 1;
                    System.arraycopy(iArr, i7, this.f4896g, i, i6 - i);
                    System.arraycopy(objArr, i7, this.f4897h, i, this.f4898i - i);
                }
            }
        }
        return e;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f4896g;
        int i = this.f4898i;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    /* renamed from: i */
    public E m22583i(int i) {
        return (E) this.f4897h[i];
    }

    public int indexOf(Object obj) {
        return obj == null ? m22585g() : m22586f(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f4898i <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return m22587e().m22544m().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            m22584h(indexOf);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= remove(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.f4898i - 1; i >= 0; i--) {
            if (!collection.contains(this.f4897h[i])) {
                m22584h(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f4898i;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.f4898i;
        Object[] objArr = new Object[i];
        System.arraycopy(this.f4897h, 0, objArr, 0, i);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f4898i) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f4898i));
        }
        System.arraycopy(this.f4897h, 0, tArr, 0, this.f4898i);
        int length = tArr.length;
        int i = this.f4898i;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4898i * 14);
        sb.append('{');
        for (int i = 0; i < this.f4898i; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E m22583i = m22583i(i);
            if (m22583i != this) {
                sb.append(m22583i);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
