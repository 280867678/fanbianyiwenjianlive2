package p006b.p020d;

/* renamed from: b.d.d */
/* loaded from: classes.dex */
public class C0913d<E> implements Cloneable {

    /* renamed from: a */
    private static final Object f4898a = new Object();

    /* renamed from: b */
    private boolean f4899b;

    /* renamed from: c */
    private long[] f4900c;

    /* renamed from: d */
    private Object[] f4901d;

    /* renamed from: e */
    private int f4902e;

    public C0913d() {
        this(10);
    }

    public C0913d(int i) {
        this.f4899b = false;
        if (i == 0) {
            this.f4900c = C0912c.f4896b;
            this.f4901d = C0912c.f4897c;
            return;
        }
        int m5094f = C0912c.m5094f(i);
        this.f4900c = new long[m5094f];
        this.f4901d = new Object[m5094f];
    }

    /* renamed from: d */
    private void m5095d() {
        int i = this.f4902e;
        long[] jArr = this.f4900c;
        Object[] objArr = this.f4901d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f4898a) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f4899b = false;
        this.f4902e = i2;
    }

    /* renamed from: a */
    public void mo5289a(long j, E e) {
        int i = this.f4902e;
        if (i != 0 && j <= this.f4900c[i - 1]) {
            mo5297i(j, e);
            return;
        }
        if (this.f4899b && i >= this.f4900c.length) {
            m5095d();
        }
        int i2 = this.f4902e;
        if (i2 >= this.f4900c.length) {
            int m5094f = C0912c.m5094f(i2 + 1);
            long[] jArr = new long[m5094f];
            Object[] objArr = new Object[m5094f];
            long[] jArr2 = this.f4900c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f4901d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f4900c = jArr;
            this.f4901d = objArr;
        }
        this.f4900c[i2] = j;
        this.f4901d[i2] = e;
        this.f4902e = i2 + 1;
    }

    /* renamed from: b */
    public void mo5290b() {
        int i = this.f4902e;
        Object[] objArr = this.f4901d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f4902e = 0;
        this.f4899b = false;
    }

    /* renamed from: c */
    public C0913d<E> clone() {
        try {
            C0913d<E> c0913d = (C0913d) super.clone();
            c0913d.f4900c = (long[]) this.f4900c.clone();
            c0913d.f4901d = (Object[]) this.f4901d.clone();
            return c0913d;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: e */
    public E mo5293e(long j) {
        return mo5294f(j, null);
    }

    /* renamed from: f */
    public E mo5294f(long j, E e) {
        int m5090b = C0912c.m5090b(this.f4900c, this.f4902e, j);
        if (m5090b >= 0) {
            Object[] objArr = this.f4901d;
            if (objArr[m5090b] != f4898a) {
                return (E) objArr[m5090b];
            }
        }
        return e;
    }

    /* renamed from: g */
    public int mo5295g(long j) {
        if (this.f4899b) {
            m5095d();
        }
        return C0912c.m5090b(this.f4900c, this.f4902e, j);
    }

    /* renamed from: h */
    public long mo5296h(int i) {
        if (this.f4899b) {
            m5095d();
        }
        return this.f4900c[i];
    }

    /* renamed from: i */
    public void mo5297i(long j, E e) {
        int m5090b = C0912c.m5090b(this.f4900c, this.f4902e, j);
        if (m5090b >= 0) {
            this.f4901d[m5090b] = e;
            return;
        }
        int i = ~m5090b;
        int i2 = this.f4902e;
        if (i < i2) {
            Object[] objArr = this.f4901d;
            if (objArr[i] == f4898a) {
                this.f4900c[i] = j;
                objArr[i] = e;
                return;
            }
        }
        if (this.f4899b && i2 >= this.f4900c.length) {
            m5095d();
            i = ~C0912c.m5090b(this.f4900c, this.f4902e, j);
        }
        int i3 = this.f4902e;
        if (i3 >= this.f4900c.length) {
            int m5094f = C0912c.m5094f(i3 + 1);
            long[] jArr = new long[m5094f];
            Object[] objArr2 = new Object[m5094f];
            long[] jArr2 = this.f4900c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f4901d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f4900c = jArr;
            this.f4901d = objArr2;
        }
        int i4 = this.f4902e;
        if (i4 - i != 0) {
            long[] jArr3 = this.f4900c;
            int i5 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i5, i4 - i);
            Object[] objArr4 = this.f4901d;
            System.arraycopy(objArr4, i, objArr4, i5, this.f4902e - i);
        }
        this.f4900c[i] = j;
        this.f4901d[i] = e;
        this.f4902e++;
    }

    /* renamed from: j */
    public void mo5298j(long j) {
        int m5090b = C0912c.m5090b(this.f4900c, this.f4902e, j);
        if (m5090b >= 0) {
            Object[] objArr = this.f4901d;
            Object obj = objArr[m5090b];
            Object obj2 = f4898a;
            if (obj == obj2) {
                return;
            }
            objArr[m5090b] = obj2;
            this.f4899b = true;
        }
    }

    /* renamed from: k */
    public void mo5299k(int i) {
        Object[] objArr = this.f4901d;
        Object obj = objArr[i];
        Object obj2 = f4898a;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.f4899b = true;
        }
    }

    /* renamed from: m */
    public int mo5300m() {
        if (this.f4899b) {
            m5095d();
        }
        return this.f4902e;
    }

    /* renamed from: n */
    public E mo5301n(int i) {
        if (this.f4899b) {
            m5095d();
        }
        return (E) this.f4901d[i];
    }

    public String toString() {
        if (mo5300m() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4902e * 28);
        sb.append('{');
        for (int i = 0; i < this.f4902e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(mo5296h(i));
            sb.append('=');
            E mo5301n = mo5301n(i);
            if (mo5301n != this) {
                sb.append(mo5301n);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
