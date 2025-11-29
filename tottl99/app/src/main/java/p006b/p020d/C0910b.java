package p006b.p020d;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: b.d.b */
/* loaded from: classes.dex */
public final class C0910b<E> implements Collection<E>, Set<E> {

    /* renamed from: a */
    private static final int[] f4884a = new int[0];

    /* renamed from: b */
    private static final Object[] f4885b = new Object[0];

    /* renamed from: c */
    private static Object[] f4886c;

    /* renamed from: d */
    private static int f4887d;

    /* renamed from: e */
    private static Object[] f4888e;

    /* renamed from: f */
    private static int f4889f;

    /* renamed from: g */
    private int[] f4890g;

    /* renamed from: h */
    Object[] f4891h;

    /* renamed from: i */
    int f4892i;

    /* renamed from: j */
    private AbstractC0915f<E, E> f4893j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.d.b$a */
    /* loaded from: classes.dex */
    public class C0911a extends AbstractC0915f<E, E> {
        C0911a() {
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: a */
        protected void mo5260a() {
            C0910b.this.clear();
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: b */
        protected Object mo5261b(int i, int i2) {
            return C0910b.this.f4891h[i];
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: c */
        protected Map<E, E> mo5262c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: d */
        protected int mo5263d() {
            return C0910b.this.f4892i;
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: e */
        protected int mo5264e(Object obj) {
            return C0910b.this.indexOf(obj);
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: f */
        protected int mo5265f(Object obj) {
            return C0910b.this.indexOf(obj);
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: g */
        protected void mo5266g(E e, E e2) {
            C0910b.this.add(e);
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: h */
        protected void mo5267h(int i) {
            C0910b.this.mo5276h(i);
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: i */
        protected E mo5268i(int i, E e) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public C0910b() {
        this(0);
    }

    public C0910b(int i) {
        if (i == 0) {
            this.f4890g = f4884a;
            this.f4891h = f4885b;
        } else {
            m5072b(i);
        }
        this.f4892i = 0;
    }

    /* renamed from: b */
    private void m5072b(int i) {
        if (i == 8) {
            synchronized (C0910b.class) {
                Object[] objArr = f4888e;
                if (objArr != null) {
                    this.f4891h = objArr;
                    f4888e = (Object[]) objArr[0];
                    this.f4890g = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f4889f--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (C0910b.class) {
                Object[] objArr2 = f4886c;
                if (objArr2 != null) {
                    this.f4891h = objArr2;
                    f4886c = (Object[]) objArr2[0];
                    this.f4890g = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f4887d--;
                    return;
                }
            }
        }
        this.f4890g = new int[i];
        this.f4891h = new Object[i];
    }

    /* renamed from: d */
    private static void m5073d(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C0910b.class) {
                if (f4889f < 10) {
                    objArr[0] = f4888e;
                    objArr[1] = iArr;
                    for (int i2 = i - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f4888e = objArr;
                    f4889f++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (C0910b.class) {
                if (f4887d < 10) {
                    objArr[0] = f4886c;
                    objArr[1] = iArr;
                    for (int i3 = i - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f4886c = objArr;
                    f4887d++;
                }
            }
        }
    }

    /* renamed from: e */
    private AbstractC0915f<E, E> m5074e() {
        if (this.f4893j == null) {
            this.f4893j = new C0911a();
        }
        return this.f4893j;
    }

    /* renamed from: f */
    private int m5075f(Object obj, int i) {
        int i2 = this.f4892i;
        if (i2 == 0) {
            return -1;
        }
        int m5089a = C0912c.m5089a(this.f4890g, i2, i);
        if (m5089a < 0 || obj.equals(this.f4891h[m5089a])) {
            return m5089a;
        }
        int i3 = m5089a + 1;
        while (i3 < i2 && this.f4890g[i3] == i) {
            if (obj.equals(this.f4891h[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = m5089a - 1; i4 >= 0 && this.f4890g[i4] == i; i4--) {
            if (obj.equals(this.f4891h[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    /* renamed from: g */
    private int m5076g() {
        int i = this.f4892i;
        if (i == 0) {
            return -1;
        }
        int m5089a = C0912c.m5089a(this.f4890g, i, 0);
        if (m5089a < 0 || this.f4891h[m5089a] == null) {
            return m5089a;
        }
        int i2 = m5089a + 1;
        while (i2 < i && this.f4890g[i2] == 0) {
            if (this.f4891h[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = m5089a - 1; i3 >= 0 && this.f4890g[i3] == 0; i3--) {
            if (this.f4891h[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int m5075f;
        if (e == null) {
            m5075f = m5076g();
            i = 0;
        } else {
            int hashCode = e.hashCode();
            i = hashCode;
            m5075f = m5075f(e, hashCode);
        }
        if (m5075f >= 0) {
            return false;
        }
        int i2 = ~m5075f;
        int i3 = this.f4892i;
        int[] iArr = this.f4890g;
        if (i3 >= iArr.length) {
            int i4 = 4;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 >= 4) {
                i4 = 8;
            }
            Object[] objArr = this.f4891h;
            m5072b(i4);
            int[] iArr2 = this.f4890g;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f4891h, 0, objArr.length);
            }
            m5073d(iArr, objArr, this.f4892i);
        }
        int i5 = this.f4892i;
        if (i2 < i5) {
            int[] iArr3 = this.f4890g;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.f4891h;
            System.arraycopy(objArr2, i2, objArr2, i6, this.f4892i - i2);
        }
        this.f4890g[i2] = i;
        this.f4891h[i2] = e;
        this.f4892i++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        mo5271c(this.f4892i + collection.size());
        boolean z = false;
        for (E e : collection) {
            z |= add(e);
        }
        return z;
    }

    /* renamed from: c */
    public void mo5271c(int i) {
        int[] iArr = this.f4890g;
        if (iArr.length < i) {
            Object[] objArr = this.f4891h;
            m5072b(i);
            int i2 = this.f4892i;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.f4890g, 0, i2);
                System.arraycopy(objArr, 0, this.f4891h, 0, this.f4892i);
            }
            m5073d(iArr, objArr, this.f4892i);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.f4892i;
        if (i != 0) {
            m5073d(this.f4890g, this.f4891h, i);
            this.f4890g = f4884a;
            this.f4891h = f4885b;
            this.f4892i = 0;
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
            for (int i = 0; i < this.f4892i; i++) {
                try {
                    if (!set.contains(mo5278i(i))) {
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
    public E mo5276h(int i) {
        Object[] objArr = this.f4891h;
        E e = (E) objArr[i];
        int i2 = this.f4892i;
        if (i2 <= 1) {
            m5073d(this.f4890g, objArr, i2);
            this.f4890g = f4884a;
            this.f4891h = f4885b;
            this.f4892i = 0;
        } else {
            int[] iArr = this.f4890g;
            int i3 = 8;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                int i4 = i2 - 1;
                this.f4892i = i4;
                if (i < i4) {
                    int i5 = i + 1;
                    System.arraycopy(iArr, i5, iArr, i, i4 - i);
                    Object[] objArr2 = this.f4891h;
                    System.arraycopy(objArr2, i5, objArr2, i, this.f4892i - i);
                }
                this.f4891h[this.f4892i] = null;
            } else {
                if (i2 > 8) {
                    i3 = i2 + (i2 >> 1);
                }
                m5072b(i3);
                this.f4892i--;
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.f4890g, 0, i);
                    System.arraycopy(objArr, 0, this.f4891h, 0, i);
                }
                int i6 = this.f4892i;
                if (i < i6) {
                    int i7 = i + 1;
                    System.arraycopy(iArr, i7, this.f4890g, i, i6 - i);
                    System.arraycopy(objArr, i7, this.f4891h, i, this.f4892i - i);
                }
            }
        }
        return e;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f4890g;
        int i = this.f4892i;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    /* renamed from: i */
    public E mo5278i(int i) {
        return (E) this.f4891h[i];
    }

    public int indexOf(Object obj) {
        return obj == null ? m5076g() : m5075f(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f4892i <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return m5074e().mo5311m().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            mo5276h(indexOf);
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
        for (int i = this.f4892i - 1; i >= 0; i--) {
            if (!collection.contains(this.f4891h[i])) {
                mo5276h(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f4892i;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.f4892i;
        Object[] objArr = new Object[i];
        System.arraycopy(this.f4891h, 0, objArr, 0, i);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f4892i) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f4892i));
        }
        System.arraycopy(this.f4891h, 0, tArr, 0, this.f4892i);
        int length = tArr.length;
        int i = this.f4892i;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4892i * 14);
        sb.append('{');
        for (int i = 0; i < this.f4892i; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E mo5278i = mo5278i(i);
            if (mo5278i != this) {
                sb.append(mo5278i);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
