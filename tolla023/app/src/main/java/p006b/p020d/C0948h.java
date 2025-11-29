package p006b.p020d;

/* renamed from: b.d.h */
/* loaded from: classes.dex */
public class C0948h<E> implements Cloneable {

    /* renamed from: a */
    private static final Object f4924a = new Object();

    /* renamed from: b */
    private boolean f4925b;

    /* renamed from: c */
    private int[] f4926c;

    /* renamed from: d */
    private Object[] f4927d;

    /* renamed from: e */
    private int f4928e;

    public C0948h() {
        this(10);
    }

    public C0948h(int i) {
        this.f4925b = false;
        if (i == 0) {
            this.f4926c = C0938c.f4886a;
            this.f4927d = C0938c.f4888c;
            return;
        }
        int m23623e = C0938c.m23623e(i);
        this.f4926c = new int[m23623e];
        this.f4927d = new Object[m23623e];
    }

    /* renamed from: d */
    private void m23568d() {
        int i = this.f4928e;
        int[] iArr = this.f4926c;
        Object[] objArr = this.f4927d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f4924a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f4925b = false;
        this.f4928e = i2;
    }

    /* renamed from: a */
    public void m23571a(int i, E e) {
        int i2 = this.f4928e;
        if (i2 != 0 && i <= this.f4926c[i2 - 1]) {
            m23562j(i, e);
            return;
        }
        if (this.f4925b && i2 >= this.f4926c.length) {
            m23568d();
        }
        int i3 = this.f4928e;
        if (i3 >= this.f4926c.length) {
            int m23623e = C0938c.m23623e(i3 + 1);
            int[] iArr = new int[m23623e];
            Object[] objArr = new Object[m23623e];
            int[] iArr2 = this.f4926c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f4927d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f4926c = iArr;
            this.f4927d = objArr;
        }
        this.f4926c[i3] = i;
        this.f4927d[i3] = e;
        this.f4928e = i3 + 1;
    }

    /* renamed from: b */
    public void m23570b() {
        int i = this.f4928e;
        Object[] objArr = this.f4927d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f4928e = 0;
        this.f4925b = false;
    }

    /* renamed from: c */
    public C0948h<E> clone() {
        try {
            C0948h<E> c0948h = (C0948h) super.clone();
            c0948h.f4926c = (int[]) this.f4926c.clone();
            c0948h.f4927d = (Object[]) this.f4927d.clone();
            return c0948h;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: e */
    public E m23567e(int i) {
        return m23566f(i, null);
    }

    /* renamed from: f */
    public E m23566f(int i, E e) {
        int m23627a = C0938c.m23627a(this.f4926c, this.f4928e, i);
        if (m23627a >= 0) {
            Object[] objArr = this.f4927d;
            if (objArr[m23627a] != f4924a) {
                return (E) objArr[m23627a];
            }
        }
        return e;
    }

    /* renamed from: g */
    public int m23565g(int i) {
        if (this.f4925b) {
            m23568d();
        }
        return C0938c.m23627a(this.f4926c, this.f4928e, i);
    }

    /* renamed from: h */
    public int m23564h(E e) {
        if (this.f4925b) {
            m23568d();
        }
        for (int i = 0; i < this.f4928e; i++) {
            if (this.f4927d[i] == e) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: i */
    public int m23563i(int i) {
        if (this.f4925b) {
            m23568d();
        }
        return this.f4926c[i];
    }

    /* renamed from: j */
    public void m23562j(int i, E e) {
        int m23627a = C0938c.m23627a(this.f4926c, this.f4928e, i);
        if (m23627a >= 0) {
            this.f4927d[m23627a] = e;
            return;
        }
        int i2 = ~m23627a;
        int i3 = this.f4928e;
        if (i2 < i3) {
            Object[] objArr = this.f4927d;
            if (objArr[i2] == f4924a) {
                this.f4926c[i2] = i;
                objArr[i2] = e;
                return;
            }
        }
        if (this.f4925b && i3 >= this.f4926c.length) {
            m23568d();
            i2 = ~C0938c.m23627a(this.f4926c, this.f4928e, i);
        }
        int i4 = this.f4928e;
        if (i4 >= this.f4926c.length) {
            int m23623e = C0938c.m23623e(i4 + 1);
            int[] iArr = new int[m23623e];
            Object[] objArr2 = new Object[m23623e];
            int[] iArr2 = this.f4926c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f4927d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f4926c = iArr;
            this.f4927d = objArr2;
        }
        int i5 = this.f4928e;
        if (i5 - i2 != 0) {
            int[] iArr3 = this.f4926c;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr4 = this.f4927d;
            System.arraycopy(objArr4, i2, objArr4, i6, this.f4928e - i2);
        }
        this.f4926c[i2] = i;
        this.f4927d[i2] = e;
        this.f4928e++;
    }

    /* renamed from: k */
    public void m23561k(int i) {
        int m23627a = C0938c.m23627a(this.f4926c, this.f4928e, i);
        if (m23627a >= 0) {
            Object[] objArr = this.f4927d;
            Object obj = objArr[m23627a];
            Object obj2 = f4924a;
            if (obj == obj2) {
                return;
            }
            objArr[m23627a] = obj2;
            this.f4925b = true;
        }
    }

    /* renamed from: l */
    public int m23560l() {
        if (this.f4925b) {
            m23568d();
        }
        return this.f4928e;
    }

    /* renamed from: m */
    public E m23559m(int i) {
        if (this.f4925b) {
            m23568d();
        }
        return (E) this.f4927d[i];
    }

    public String toString() {
        if (m23560l() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4928e * 28);
        sb.append('{');
        for (int i = 0; i < this.f4928e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m23563i(i));
            sb.append('=');
            E m23559m = m23559m(i);
            if (m23559m != this) {
                sb.append(m23559m);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
