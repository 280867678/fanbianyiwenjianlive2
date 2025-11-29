package p006b.p020d;

/* renamed from: b.d.d */
/* loaded from: classes.dex */
public class C0939d<E> implements Cloneable {

    /* renamed from: a */
    private static final Object f4889a = new Object();

    /* renamed from: b */
    private boolean f4890b;

    /* renamed from: c */
    private long[] f4891c;

    /* renamed from: d */
    private Object[] f4892d;

    /* renamed from: e */
    private int f4893e;

    public C0939d() {
        this(10);
    }

    public C0939d(int i) {
        this.f4890b = false;
        if (i == 0) {
            this.f4891c = C0938c.f4887b;
            this.f4892d = C0938c.f4888c;
            return;
        }
        int m23622f = C0938c.m23622f(i);
        this.f4891c = new long[m23622f];
        this.f4892d = new Object[m23622f];
    }

    /* renamed from: d */
    private void m23618d() {
        int i = this.f4893e;
        long[] jArr = this.f4891c;
        Object[] objArr = this.f4892d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f4889a) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f4890b = false;
        this.f4893e = i2;
    }

    /* renamed from: a */
    public void m23621a(long j, E e) {
        int i = this.f4893e;
        if (i != 0 && j <= this.f4891c[i - 1]) {
            m23613i(j, e);
            return;
        }
        if (this.f4890b && i >= this.f4891c.length) {
            m23618d();
        }
        int i2 = this.f4893e;
        if (i2 >= this.f4891c.length) {
            int m23622f = C0938c.m23622f(i2 + 1);
            long[] jArr = new long[m23622f];
            Object[] objArr = new Object[m23622f];
            long[] jArr2 = this.f4891c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f4892d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f4891c = jArr;
            this.f4892d = objArr;
        }
        this.f4891c[i2] = j;
        this.f4892d[i2] = e;
        this.f4893e = i2 + 1;
    }

    /* renamed from: b */
    public void m23620b() {
        int i = this.f4893e;
        Object[] objArr = this.f4892d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f4893e = 0;
        this.f4890b = false;
    }

    /* renamed from: c */
    public C0939d<E> clone() {
        try {
            C0939d<E> c0939d = (C0939d) super.clone();
            c0939d.f4891c = (long[]) this.f4891c.clone();
            c0939d.f4892d = (Object[]) this.f4892d.clone();
            return c0939d;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: e */
    public E m23617e(long j) {
        return m23616f(j, null);
    }

    /* renamed from: f */
    public E m23616f(long j, E e) {
        int m23626b = C0938c.m23626b(this.f4891c, this.f4893e, j);
        if (m23626b >= 0) {
            Object[] objArr = this.f4892d;
            if (objArr[m23626b] != f4889a) {
                return (E) objArr[m23626b];
            }
        }
        return e;
    }

    /* renamed from: g */
    public int m23615g(long j) {
        if (this.f4890b) {
            m23618d();
        }
        return C0938c.m23626b(this.f4891c, this.f4893e, j);
    }

    /* renamed from: h */
    public long m23614h(int i) {
        if (this.f4890b) {
            m23618d();
        }
        return this.f4891c[i];
    }

    /* renamed from: i */
    public void m23613i(long j, E e) {
        int m23626b = C0938c.m23626b(this.f4891c, this.f4893e, j);
        if (m23626b >= 0) {
            this.f4892d[m23626b] = e;
            return;
        }
        int i = ~m23626b;
        int i2 = this.f4893e;
        if (i < i2) {
            Object[] objArr = this.f4892d;
            if (objArr[i] == f4889a) {
                this.f4891c[i] = j;
                objArr[i] = e;
                return;
            }
        }
        if (this.f4890b && i2 >= this.f4891c.length) {
            m23618d();
            i = ~C0938c.m23626b(this.f4891c, this.f4893e, j);
        }
        int i3 = this.f4893e;
        if (i3 >= this.f4891c.length) {
            int m23622f = C0938c.m23622f(i3 + 1);
            long[] jArr = new long[m23622f];
            Object[] objArr2 = new Object[m23622f];
            long[] jArr2 = this.f4891c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f4892d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f4891c = jArr;
            this.f4892d = objArr2;
        }
        int i4 = this.f4893e;
        if (i4 - i != 0) {
            long[] jArr3 = this.f4891c;
            int i5 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i5, i4 - i);
            Object[] objArr4 = this.f4892d;
            System.arraycopy(objArr4, i, objArr4, i5, this.f4893e - i);
        }
        this.f4891c[i] = j;
        this.f4892d[i] = e;
        this.f4893e++;
    }

    /* renamed from: j */
    public void m23612j(long j) {
        int m23626b = C0938c.m23626b(this.f4891c, this.f4893e, j);
        if (m23626b >= 0) {
            Object[] objArr = this.f4892d;
            Object obj = objArr[m23626b];
            Object obj2 = f4889a;
            if (obj == obj2) {
                return;
            }
            objArr[m23626b] = obj2;
            this.f4890b = true;
        }
    }

    /* renamed from: k */
    public void m23611k(int i) {
        Object[] objArr = this.f4892d;
        Object obj = objArr[i];
        Object obj2 = f4889a;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.f4890b = true;
        }
    }

    /* renamed from: l */
    public int m23610l() {
        if (this.f4890b) {
            m23618d();
        }
        return this.f4893e;
    }

    /* renamed from: m */
    public E m23609m(int i) {
        if (this.f4890b) {
            m23618d();
        }
        return (E) this.f4892d[i];
    }

    public String toString() {
        if (m23610l() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4893e * 28);
        sb.append('{');
        for (int i = 0; i < this.f4893e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m23614h(i));
            sb.append('=');
            E m23609m = m23609m(i);
            if (m23609m != this) {
                sb.append(m23609m);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
