package p006b.p020d;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: b.d.b */
/* loaded from: classes.dex */
public final class C0936b<E> implements Collection<E>, Set<E> {

    /* renamed from: a */
    private static final int[] f4875a = new int[0];

    /* renamed from: b */
    private static final Object[] f4876b = new Object[0];

    /* renamed from: c */
    private static Object[] f4877c;

    /* renamed from: d */
    private static int f4878d;

    /* renamed from: e */
    private static Object[] f4879e;

    /* renamed from: f */
    private static int f4880f;

    /* renamed from: g */
    private int[] f4881g;

    /* renamed from: h */
    Object[] f4882h;

    /* renamed from: i */
    int f4883i;

    /* renamed from: j */
    private AbstractC0941f<E, E> f4884j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.d.b$a */
    /* loaded from: classes.dex */
    public class C0937a extends AbstractC0941f<E, E> {
        C0937a() {
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: a */
        protected void mo23601a() {
            C0936b.this.clear();
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: b */
        protected Object mo23600b(int i, int i2) {
            return C0936b.this.f4882h[i];
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: c */
        protected Map<E, E> mo23599c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: d */
        protected int mo23598d() {
            return C0936b.this.f4883i;
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: e */
        protected int mo23597e(Object obj) {
            return C0936b.this.indexOf(obj);
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: f */
        protected int mo23596f(Object obj) {
            return C0936b.this.indexOf(obj);
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: g */
        protected void mo23595g(E e, E e2) {
            C0936b.this.add(e);
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: h */
        protected void mo23594h(int i) {
            C0936b.this.m23629h(i);
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: i */
        protected E mo23593i(int i, E e) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public C0936b() {
        this(0);
    }

    public C0936b(int i) {
        if (i == 0) {
            this.f4881g = f4875a;
            this.f4882h = f4876b;
        } else {
            m23635b(i);
        }
        this.f4883i = 0;
    }

    /* renamed from: b */
    private void m23635b(int i) {
        if (i == 8) {
            synchronized (C0936b.class) {
                Object[] objArr = f4879e;
                if (objArr != null) {
                    this.f4882h = objArr;
                    f4879e = (Object[]) objArr[0];
                    this.f4881g = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f4880f--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (C0936b.class) {
                Object[] objArr2 = f4877c;
                if (objArr2 != null) {
                    this.f4882h = objArr2;
                    f4877c = (Object[]) objArr2[0];
                    this.f4881g = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f4878d--;
                    return;
                }
            }
        }
        this.f4881g = new int[i];
        this.f4882h = new Object[i];
    }

    /* renamed from: d */
    private static void m23633d(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C0936b.class) {
                if (f4880f < 10) {
                    objArr[0] = f4879e;
                    objArr[1] = iArr;
                    for (int i2 = i - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f4879e = objArr;
                    f4880f++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (C0936b.class) {
                if (f4878d < 10) {
                    objArr[0] = f4877c;
                    objArr[1] = iArr;
                    for (int i3 = i - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f4877c = objArr;
                    f4878d++;
                }
            }
        }
    }

    /* renamed from: e */
    private AbstractC0941f<E, E> m23632e() {
        if (this.f4884j == null) {
            this.f4884j = new C0937a();
        }
        return this.f4884j;
    }

    /* renamed from: f */
    private int m23631f(Object obj, int i) {
        int i2 = this.f4883i;
        if (i2 == 0) {
            return -1;
        }
        int m23627a = C0938c.m23627a(this.f4881g, i2, i);
        if (m23627a < 0 || obj.equals(this.f4882h[m23627a])) {
            return m23627a;
        }
        int i3 = m23627a + 1;
        while (i3 < i2 && this.f4881g[i3] == i) {
            if (obj.equals(this.f4882h[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = m23627a - 1; i4 >= 0 && this.f4881g[i4] == i; i4--) {
            if (obj.equals(this.f4882h[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    /* renamed from: g */
    private int m23630g() {
        int i = this.f4883i;
        if (i == 0) {
            return -1;
        }
        int m23627a = C0938c.m23627a(this.f4881g, i, 0);
        if (m23627a < 0 || this.f4882h[m23627a] == null) {
            return m23627a;
        }
        int i2 = m23627a + 1;
        while (i2 < i && this.f4881g[i2] == 0) {
            if (this.f4882h[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = m23627a - 1; i3 >= 0 && this.f4881g[i3] == 0; i3--) {
            if (this.f4882h[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int m23631f;
        if (e == null) {
            m23631f = m23630g();
            i = 0;
        } else {
            int hashCode = e.hashCode();
            i = hashCode;
            m23631f = m23631f(e, hashCode);
        }
        if (m23631f >= 0) {
            return false;
        }
        int i2 = ~m23631f;
        int i3 = this.f4883i;
        int[] iArr = this.f4881g;
        if (i3 >= iArr.length) {
            int i4 = 4;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 >= 4) {
                i4 = 8;
            }
            Object[] objArr = this.f4882h;
            m23635b(i4);
            int[] iArr2 = this.f4881g;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f4882h, 0, objArr.length);
            }
            m23633d(iArr, objArr, this.f4883i);
        }
        int i5 = this.f4883i;
        if (i2 < i5) {
            int[] iArr3 = this.f4881g;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.f4882h;
            System.arraycopy(objArr2, i2, objArr2, i6, this.f4883i - i2);
        }
        this.f4881g[i2] = i;
        this.f4882h[i2] = e;
        this.f4883i++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        m23634c(this.f4883i + collection.size());
        boolean z = false;
        for (E e : collection) {
            z |= add(e);
        }
        return z;
    }

    /* renamed from: c */
    public void m23634c(int i) {
        int[] iArr = this.f4881g;
        if (iArr.length < i) {
            Object[] objArr = this.f4882h;
            m23635b(i);
            int i2 = this.f4883i;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.f4881g, 0, i2);
                System.arraycopy(objArr, 0, this.f4882h, 0, this.f4883i);
            }
            m23633d(iArr, objArr, this.f4883i);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.f4883i;
        if (i != 0) {
            m23633d(this.f4881g, this.f4882h, i);
            this.f4881g = f4875a;
            this.f4882h = f4876b;
            this.f4883i = 0;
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
            for (int i = 0; i < this.f4883i; i++) {
                try {
                    if (!set.contains(m23628i(i))) {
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
    public E m23629h(int i) {
        Object[] objArr = this.f4882h;
        E e = (E) objArr[i];
        int i2 = this.f4883i;
        if (i2 <= 1) {
            m23633d(this.f4881g, objArr, i2);
            this.f4881g = f4875a;
            this.f4882h = f4876b;
            this.f4883i = 0;
        } else {
            int[] iArr = this.f4881g;
            int i3 = 8;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                int i4 = i2 - 1;
                this.f4883i = i4;
                if (i < i4) {
                    int i5 = i + 1;
                    System.arraycopy(iArr, i5, iArr, i, i4 - i);
                    Object[] objArr2 = this.f4882h;
                    System.arraycopy(objArr2, i5, objArr2, i, this.f4883i - i);
                }
                this.f4882h[this.f4883i] = null;
            } else {
                if (i2 > 8) {
                    i3 = i2 + (i2 >> 1);
                }
                m23635b(i3);
                this.f4883i--;
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.f4881g, 0, i);
                    System.arraycopy(objArr, 0, this.f4882h, 0, i);
                }
                int i6 = this.f4883i;
                if (i < i6) {
                    int i7 = i + 1;
                    System.arraycopy(iArr, i7, this.f4881g, i, i6 - i);
                    System.arraycopy(objArr, i7, this.f4882h, i, this.f4883i - i);
                }
            }
        }
        return e;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f4881g;
        int i = this.f4883i;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    /* renamed from: i */
    public E m23628i(int i) {
        return (E) this.f4882h[i];
    }

    public int indexOf(Object obj) {
        return obj == null ? m23630g() : m23631f(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f4883i <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return m23632e().m23589m().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            m23629h(indexOf);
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
        for (int i = this.f4883i - 1; i >= 0; i--) {
            if (!collection.contains(this.f4882h[i])) {
                m23629h(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f4883i;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.f4883i;
        Object[] objArr = new Object[i];
        System.arraycopy(this.f4882h, 0, objArr, 0, i);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f4883i) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f4883i));
        }
        System.arraycopy(this.f4882h, 0, tArr, 0, this.f4883i);
        int length = tArr.length;
        int i = this.f4883i;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4883i * 14);
        sb.append('{');
        for (int i = 0; i < this.f4883i; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E m23628i = m23628i(i);
            if (m23628i != this) {
                sb.append(m23628i);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
