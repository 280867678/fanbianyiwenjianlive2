package android.support.p025v4.p033f;

/* renamed from: android.support.v4.f.f */
/* loaded from: classes.dex */
public class LongSparseArray<E> implements Cloneable {

    /* renamed from: a */
    private static final Object f2050a = new Object();

    /* renamed from: b */
    private boolean f2051b;

    /* renamed from: c */
    private long[] f2052c;

    /* renamed from: d */
    private Object[] f2053d;

    /* renamed from: e */
    private int f2054e;

    public LongSparseArray() {
        this(10);
    }

    public LongSparseArray(int i) {
        this.f2051b = false;
        if (i == 0) {
            this.f2052c = ContainerHelpers.f2046b;
            this.f2053d = ContainerHelpers.f2047c;
        } else {
            int b = ContainerHelpers.m24313b(i);
            this.f2052c = new long[b];
            this.f2053d = new Object[b];
        }
        this.f2054e = 0;
    }

    /* renamed from: a */
    public LongSparseArray<E> clone() {
        try {
            LongSparseArray<E> fVar = (LongSparseArray) super.clone();
            fVar.f2052c = (long[]) this.f2052c.clone();
            fVar.f2053d = (Object[]) this.f2053d.clone();
            return fVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    public E m24307a(long j) {
        return m24306a(j, null);
    }

    /* renamed from: a */
    public E m24306a(long j, E e) {
        int a = ContainerHelpers.m24314a(this.f2052c, this.f2054e, j);
        if (a >= 0) {
            Object[] objArr = this.f2053d;
            if (objArr[a] != f2050a) {
                return (E) objArr[a];
            }
        }
        return e;
    }

    /* renamed from: b */
    public void m24303b(long j) {
        int a = ContainerHelpers.m24314a(this.f2052c, this.f2054e, j);
        if (a >= 0) {
            Object[] objArr = this.f2053d;
            Object obj = objArr[a];
            Object obj2 = f2050a;
            if (obj != obj2) {
                objArr[a] = obj2;
                this.f2051b = true;
            }
        }
    }

    /* renamed from: a */
    public void m24308a(int i) {
        Object[] objArr = this.f2053d;
        Object obj = objArr[i];
        Object obj2 = f2050a;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.f2051b = true;
        }
    }

    /* renamed from: d */
    private void m24297d() {
        int i = this.f2054e;
        long[] jArr = this.f2052c;
        Object[] objArr = this.f2053d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f2050a) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f2051b = false;
        this.f2054e = i2;
    }

    /* renamed from: b */
    public void m24302b(long j, E e) {
        int a = ContainerHelpers.m24314a(this.f2052c, this.f2054e, j);
        if (a >= 0) {
            this.f2053d[a] = e;
            return;
        }
        int i = ~a;
        if (i < this.f2054e) {
            Object[] objArr = this.f2053d;
            if (objArr[i] == f2050a) {
                this.f2052c[i] = j;
                objArr[i] = e;
                return;
            }
        }
        if (this.f2051b && this.f2054e >= this.f2052c.length) {
            m24297d();
            i = ~ContainerHelpers.m24314a(this.f2052c, this.f2054e, j);
        }
        int i2 = this.f2054e;
        if (i2 >= this.f2052c.length) {
            int b = ContainerHelpers.m24313b(i2 + 1);
            long[] jArr = new long[b];
            Object[] objArr2 = new Object[b];
            long[] jArr2 = this.f2052c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f2053d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f2052c = jArr;
            this.f2053d = objArr2;
        }
        int i3 = this.f2054e;
        if (i3 - i != 0) {
            long[] jArr3 = this.f2052c;
            int i4 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i4, i3 - i);
            Object[] objArr4 = this.f2053d;
            System.arraycopy(objArr4, i, objArr4, i4, this.f2054e - i);
        }
        this.f2052c[i] = j;
        this.f2053d[i] = e;
        this.f2054e++;
    }

    /* renamed from: b */
    public int m24305b() {
        if (this.f2051b) {
            m24297d();
        }
        return this.f2054e;
    }

    /* renamed from: b */
    public long m24304b(int i) {
        if (this.f2051b) {
            m24297d();
        }
        return this.f2052c[i];
    }

    /* renamed from: c */
    public E m24300c(int i) {
        if (this.f2051b) {
            m24297d();
        }
        return (E) this.f2053d[i];
    }

    /* renamed from: c */
    public int m24299c(long j) {
        if (this.f2051b) {
            m24297d();
        }
        return ContainerHelpers.m24314a(this.f2052c, this.f2054e, j);
    }

    /* renamed from: c */
    public void m24301c() {
        int i = this.f2054e;
        Object[] objArr = this.f2053d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f2054e = 0;
        this.f2051b = false;
    }

    /* renamed from: c */
    public void m24298c(long j, E e) {
        int i = this.f2054e;
        if (i == 0 || j > this.f2052c[i - 1]) {
            if (this.f2051b && this.f2054e >= this.f2052c.length) {
                m24297d();
            }
            int i2 = this.f2054e;
            if (i2 >= this.f2052c.length) {
                int b = ContainerHelpers.m24313b(i2 + 1);
                long[] jArr = new long[b];
                Object[] objArr = new Object[b];
                long[] jArr2 = this.f2052c;
                System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
                Object[] objArr2 = this.f2053d;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f2052c = jArr;
                this.f2053d = objArr;
            }
            this.f2052c[i2] = j;
            this.f2053d[i2] = e;
            this.f2054e = i2 + 1;
            return;
        }
        m24302b(j, e);
    }

    public String toString() {
        if (m24305b() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f2054e * 28);
        sb.append('{');
        for (int i = 0; i < this.f2054e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m24304b(i));
            sb.append('=');
            E c = m24300c(i);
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
