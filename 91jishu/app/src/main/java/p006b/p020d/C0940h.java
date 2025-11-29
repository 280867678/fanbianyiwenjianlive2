package p006b.p020d;

/* renamed from: b.d.h */
/* loaded from: classes.dex */
public class C0940h<E> implements Cloneable {

    /* renamed from: a */
    private static final Object f4939a = new Object();

    /* renamed from: b */
    private boolean f4940b;

    /* renamed from: c */
    private int[] f4941c;

    /* renamed from: d */
    private Object[] f4942d;

    /* renamed from: e */
    private int f4943e;

    public C0940h() {
        this(10);
    }

    public C0940h(int i) {
        this.f4940b = false;
        if (i == 0) {
            this.f4941c = C0930c.f4901a;
            this.f4942d = C0930c.f4903c;
            return;
        }
        int m22578e = C0930c.m22578e(i);
        this.f4941c = new int[m22578e];
        this.f4942d = new Object[m22578e];
    }

    /* renamed from: d */
    private void m22523d() {
        int i = this.f4943e;
        int[] iArr = this.f4941c;
        Object[] objArr = this.f4942d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f4939a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f4940b = false;
        this.f4943e = i2;
    }

    /* renamed from: a */
    public void m22526a(int i, E e) {
        int i2 = this.f4943e;
        if (i2 != 0 && i <= this.f4941c[i2 - 1]) {
            m22517j(i, e);
            return;
        }
        if (this.f4940b && i2 >= this.f4941c.length) {
            m22523d();
        }
        int i3 = this.f4943e;
        if (i3 >= this.f4941c.length) {
            int m22578e = C0930c.m22578e(i3 + 1);
            int[] iArr = new int[m22578e];
            Object[] objArr = new Object[m22578e];
            int[] iArr2 = this.f4941c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f4942d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f4941c = iArr;
            this.f4942d = objArr;
        }
        this.f4941c[i3] = i;
        this.f4942d[i3] = e;
        this.f4943e = i3 + 1;
    }

    /* renamed from: b */
    public void m22525b() {
        int i = this.f4943e;
        Object[] objArr = this.f4942d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f4943e = 0;
        this.f4940b = false;
    }

    /* renamed from: c */
    public C0940h<E> clone() {
        try {
            C0940h<E> c0940h = (C0940h) super.clone();
            c0940h.f4941c = (int[]) this.f4941c.clone();
            c0940h.f4942d = (Object[]) this.f4942d.clone();
            return c0940h;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: e */
    public E m22522e(int i) {
        return m22521f(i, null);
    }

    /* renamed from: f */
    public E m22521f(int i, E e) {
        int m22582a = C0930c.m22582a(this.f4941c, this.f4943e, i);
        if (m22582a >= 0) {
            Object[] objArr = this.f4942d;
            if (objArr[m22582a] != f4939a) {
                return (E) objArr[m22582a];
            }
        }
        return e;
    }

    /* renamed from: g */
    public int m22520g(int i) {
        if (this.f4940b) {
            m22523d();
        }
        return C0930c.m22582a(this.f4941c, this.f4943e, i);
    }

    /* renamed from: h */
    public int m22519h(E e) {
        if (this.f4940b) {
            m22523d();
        }
        for (int i = 0; i < this.f4943e; i++) {
            if (this.f4942d[i] == e) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: i */
    public int m22518i(int i) {
        if (this.f4940b) {
            m22523d();
        }
        return this.f4941c[i];
    }

    /* renamed from: j */
    public void m22517j(int i, E e) {
        int m22582a = C0930c.m22582a(this.f4941c, this.f4943e, i);
        if (m22582a >= 0) {
            this.f4942d[m22582a] = e;
            return;
        }
        int i2 = ~m22582a;
        int i3 = this.f4943e;
        if (i2 < i3) {
            Object[] objArr = this.f4942d;
            if (objArr[i2] == f4939a) {
                this.f4941c[i2] = i;
                objArr[i2] = e;
                return;
            }
        }
        if (this.f4940b && i3 >= this.f4941c.length) {
            m22523d();
            i2 = ~C0930c.m22582a(this.f4941c, this.f4943e, i);
        }
        int i4 = this.f4943e;
        if (i4 >= this.f4941c.length) {
            int m22578e = C0930c.m22578e(i4 + 1);
            int[] iArr = new int[m22578e];
            Object[] objArr2 = new Object[m22578e];
            int[] iArr2 = this.f4941c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f4942d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f4941c = iArr;
            this.f4942d = objArr2;
        }
        int i5 = this.f4943e;
        if (i5 - i2 != 0) {
            int[] iArr3 = this.f4941c;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr4 = this.f4942d;
            System.arraycopy(objArr4, i2, objArr4, i6, this.f4943e - i2);
        }
        this.f4941c[i2] = i;
        this.f4942d[i2] = e;
        this.f4943e++;
    }

    /* renamed from: k */
    public void m22516k(int i) {
        int m22582a = C0930c.m22582a(this.f4941c, this.f4943e, i);
        if (m22582a >= 0) {
            Object[] objArr = this.f4942d;
            Object obj = objArr[m22582a];
            Object obj2 = f4939a;
            if (obj == obj2) {
                return;
            }
            objArr[m22582a] = obj2;
            this.f4940b = true;
        }
    }

    /* renamed from: m */
    public int m22515m() {
        if (this.f4940b) {
            m22523d();
        }
        return this.f4943e;
    }

    /* renamed from: n */
    public E m22514n(int i) {
        if (this.f4940b) {
            m22523d();
        }
        return (E) this.f4942d[i];
    }

    public String toString() {
        if (m22515m() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4943e * 28);
        sb.append('{');
        for (int i = 0; i < this.f4943e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m22518i(i));
            sb.append('=');
            E m22514n = m22514n(i);
            if (m22514n != this) {
                sb.append(m22514n);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
