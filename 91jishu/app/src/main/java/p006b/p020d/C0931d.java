package p006b.p020d;

/* renamed from: b.d.d */
/* loaded from: classes.dex */
public class C0931d<E> implements Cloneable {

    /* renamed from: a */
    private static final Object f4904a = new Object();

    /* renamed from: b */
    private boolean f4905b;

    /* renamed from: c */
    private long[] f4906c;

    /* renamed from: d */
    private Object[] f4907d;

    /* renamed from: e */
    private int f4908e;

    public C0931d() {
        this(10);
    }

    public C0931d(int i) {
        this.f4905b = false;
        if (i == 0) {
            this.f4906c = C0930c.f4902b;
            this.f4907d = C0930c.f4903c;
            return;
        }
        int m22577f = C0930c.m22577f(i);
        this.f4906c = new long[m22577f];
        this.f4907d = new Object[m22577f];
    }

    /* renamed from: d */
    private void m22573d() {
        int i = this.f4908e;
        long[] jArr = this.f4906c;
        Object[] objArr = this.f4907d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f4904a) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f4905b = false;
        this.f4908e = i2;
    }

    /* renamed from: a */
    public void m22576a(long j, E e) {
        int i = this.f4908e;
        if (i != 0 && j <= this.f4906c[i - 1]) {
            m22568i(j, e);
            return;
        }
        if (this.f4905b && i >= this.f4906c.length) {
            m22573d();
        }
        int i2 = this.f4908e;
        if (i2 >= this.f4906c.length) {
            int m22577f = C0930c.m22577f(i2 + 1);
            long[] jArr = new long[m22577f];
            Object[] objArr = new Object[m22577f];
            long[] jArr2 = this.f4906c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f4907d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f4906c = jArr;
            this.f4907d = objArr;
        }
        this.f4906c[i2] = j;
        this.f4907d[i2] = e;
        this.f4908e = i2 + 1;
    }

    /* renamed from: b */
    public void m22575b() {
        int i = this.f4908e;
        Object[] objArr = this.f4907d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f4908e = 0;
        this.f4905b = false;
    }

    /* renamed from: c */
    public C0931d<E> clone() {
        try {
            C0931d<E> c0931d = (C0931d) super.clone();
            c0931d.f4906c = (long[]) this.f4906c.clone();
            c0931d.f4907d = (Object[]) this.f4907d.clone();
            return c0931d;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: e */
    public E m22572e(long j) {
        return m22571f(j, null);
    }

    /* renamed from: f */
    public E m22571f(long j, E e) {
        int m22581b = C0930c.m22581b(this.f4906c, this.f4908e, j);
        if (m22581b >= 0) {
            Object[] objArr = this.f4907d;
            if (objArr[m22581b] != f4904a) {
                return (E) objArr[m22581b];
            }
        }
        return e;
    }

    /* renamed from: g */
    public int m22570g(long j) {
        if (this.f4905b) {
            m22573d();
        }
        return C0930c.m22581b(this.f4906c, this.f4908e, j);
    }

    /* renamed from: h */
    public long m22569h(int i) {
        if (this.f4905b) {
            m22573d();
        }
        return this.f4906c[i];
    }

    /* renamed from: i */
    public void m22568i(long j, E e) {
        int m22581b = C0930c.m22581b(this.f4906c, this.f4908e, j);
        if (m22581b >= 0) {
            this.f4907d[m22581b] = e;
            return;
        }
        int i = ~m22581b;
        int i2 = this.f4908e;
        if (i < i2) {
            Object[] objArr = this.f4907d;
            if (objArr[i] == f4904a) {
                this.f4906c[i] = j;
                objArr[i] = e;
                return;
            }
        }
        if (this.f4905b && i2 >= this.f4906c.length) {
            m22573d();
            i = ~C0930c.m22581b(this.f4906c, this.f4908e, j);
        }
        int i3 = this.f4908e;
        if (i3 >= this.f4906c.length) {
            int m22577f = C0930c.m22577f(i3 + 1);
            long[] jArr = new long[m22577f];
            Object[] objArr2 = new Object[m22577f];
            long[] jArr2 = this.f4906c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f4907d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f4906c = jArr;
            this.f4907d = objArr2;
        }
        int i4 = this.f4908e;
        if (i4 - i != 0) {
            long[] jArr3 = this.f4906c;
            int i5 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i5, i4 - i);
            Object[] objArr4 = this.f4907d;
            System.arraycopy(objArr4, i, objArr4, i5, this.f4908e - i);
        }
        this.f4906c[i] = j;
        this.f4907d[i] = e;
        this.f4908e++;
    }

    /* renamed from: j */
    public void m22567j(long j) {
        int m22581b = C0930c.m22581b(this.f4906c, this.f4908e, j);
        if (m22581b >= 0) {
            Object[] objArr = this.f4907d;
            Object obj = objArr[m22581b];
            Object obj2 = f4904a;
            if (obj == obj2) {
                return;
            }
            objArr[m22581b] = obj2;
            this.f4905b = true;
        }
    }

    /* renamed from: k */
    public void m22566k(int i) {
        Object[] objArr = this.f4907d;
        Object obj = objArr[i];
        Object obj2 = f4904a;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.f4905b = true;
        }
    }

    /* renamed from: m */
    public int m22565m() {
        if (this.f4905b) {
            m22573d();
        }
        return this.f4908e;
    }

    /* renamed from: n */
    public E m22564n(int i) {
        if (this.f4905b) {
            m22573d();
        }
        return (E) this.f4907d[i];
    }

    public String toString() {
        if (m22565m() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4908e * 28);
        sb.append('{');
        for (int i = 0; i < this.f4908e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m22569h(i));
            sb.append('=');
            E m22564n = m22564n(i);
            if (m22564n != this) {
                sb.append(m22564n);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
