package p006b.p020d;

/* renamed from: b.d.h */
/* loaded from: classes.dex */
public class C0922h<E> implements Cloneable {

    /* renamed from: a */
    private static final Object f4933a = new Object();

    /* renamed from: b */
    private boolean f4934b;

    /* renamed from: c */
    private int[] f4935c;

    /* renamed from: d */
    private Object[] f4936d;

    /* renamed from: e */
    private int f4937e;

    public C0922h() {
        this(10);
    }

    public C0922h(int i) {
        this.f4934b = false;
        if (i == 0) {
            this.f4935c = C0912c.f4895a;
            this.f4936d = C0912c.f4897c;
            return;
        }
        int m5093e = C0912c.m5093e(i);
        this.f4935c = new int[m5093e];
        this.f4936d = new Object[m5093e];
    }

    /* renamed from: d */
    private void m5148d() {
        int i = this.f4937e;
        int[] iArr = this.f4935c;
        Object[] objArr = this.f4936d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f4933a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f4934b = false;
        this.f4937e = i2;
    }

    /* renamed from: a */
    public void mo5398a(int i, E e) {
        int i2 = this.f4937e;
        if (i2 != 0 && i <= this.f4935c[i2 - 1]) {
            mo5407j(i, e);
            return;
        }
        if (this.f4934b && i2 >= this.f4935c.length) {
            m5148d();
        }
        int i3 = this.f4937e;
        if (i3 >= this.f4935c.length) {
            int m5093e = C0912c.m5093e(i3 + 1);
            int[] iArr = new int[m5093e];
            Object[] objArr = new Object[m5093e];
            int[] iArr2 = this.f4935c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f4936d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f4935c = iArr;
            this.f4936d = objArr;
        }
        this.f4935c[i3] = i;
        this.f4936d[i3] = e;
        this.f4937e = i3 + 1;
    }

    /* renamed from: b */
    public void mo5399b() {
        int i = this.f4937e;
        Object[] objArr = this.f4936d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f4937e = 0;
        this.f4934b = false;
    }

    /* renamed from: c */
    public C0922h<E> clone() {
        try {
            C0922h<E> c0922h = (C0922h) super.clone();
            c0922h.f4935c = (int[]) this.f4935c.clone();
            c0922h.f4936d = (Object[]) this.f4936d.clone();
            return c0922h;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: e */
    public E mo5402e(int i) {
        return mo5403f(i, null);
    }

    /* renamed from: f */
    public E mo5403f(int i, E e) {
        int m5089a = C0912c.m5089a(this.f4935c, this.f4937e, i);
        if (m5089a >= 0) {
            Object[] objArr = this.f4936d;
            if (objArr[m5089a] != f4933a) {
                return (E) objArr[m5089a];
            }
        }
        return e;
    }

    /* renamed from: g */
    public int mo5404g(int i) {
        if (this.f4934b) {
            m5148d();
        }
        return C0912c.m5089a(this.f4935c, this.f4937e, i);
    }

    /* renamed from: h */
    public int mo5405h(E e) {
        if (this.f4934b) {
            m5148d();
        }
        for (int i = 0; i < this.f4937e; i++) {
            if (this.f4936d[i] == e) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: i */
    public int mo5406i(int i) {
        if (this.f4934b) {
            m5148d();
        }
        return this.f4935c[i];
    }

    /* renamed from: j */
    public void mo5407j(int i, E e) {
        int m5089a = C0912c.m5089a(this.f4935c, this.f4937e, i);
        if (m5089a >= 0) {
            this.f4936d[m5089a] = e;
            return;
        }
        int i2 = ~m5089a;
        int i3 = this.f4937e;
        if (i2 < i3) {
            Object[] objArr = this.f4936d;
            if (objArr[i2] == f4933a) {
                this.f4935c[i2] = i;
                objArr[i2] = e;
                return;
            }
        }
        if (this.f4934b && i3 >= this.f4935c.length) {
            m5148d();
            i2 = ~C0912c.m5089a(this.f4935c, this.f4937e, i);
        }
        int i4 = this.f4937e;
        if (i4 >= this.f4935c.length) {
            int m5093e = C0912c.m5093e(i4 + 1);
            int[] iArr = new int[m5093e];
            Object[] objArr2 = new Object[m5093e];
            int[] iArr2 = this.f4935c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f4936d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f4935c = iArr;
            this.f4936d = objArr2;
        }
        int i5 = this.f4937e;
        if (i5 - i2 != 0) {
            int[] iArr3 = this.f4935c;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr4 = this.f4936d;
            System.arraycopy(objArr4, i2, objArr4, i6, this.f4937e - i2);
        }
        this.f4935c[i2] = i;
        this.f4936d[i2] = e;
        this.f4937e++;
    }

    /* renamed from: k */
    public void mo5408k(int i) {
        int m5089a = C0912c.m5089a(this.f4935c, this.f4937e, i);
        if (m5089a >= 0) {
            Object[] objArr = this.f4936d;
            Object obj = objArr[m5089a];
            Object obj2 = f4933a;
            if (obj == obj2) {
                return;
            }
            objArr[m5089a] = obj2;
            this.f4934b = true;
        }
    }

    /* renamed from: m */
    public int mo5409m() {
        if (this.f4934b) {
            m5148d();
        }
        return this.f4937e;
    }

    /* renamed from: n */
    public E mo5410n(int i) {
        if (this.f4934b) {
            m5148d();
        }
        return (E) this.f4936d[i];
    }

    public String toString() {
        if (mo5409m() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4937e * 28);
        sb.append('{');
        for (int i = 0; i < this.f4937e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(mo5406i(i));
            sb.append('=');
            E mo5410n = mo5410n(i);
            if (mo5410n != this) {
                sb.append(mo5410n);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
