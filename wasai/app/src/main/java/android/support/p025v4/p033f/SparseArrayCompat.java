package android.support.p025v4.p033f;

/* renamed from: android.support.v4.f.n */
/* loaded from: classes.dex */
public class SparseArrayCompat<E> implements Cloneable {

    /* renamed from: a */
    private static final Object f2090a = new Object();

    /* renamed from: b */
    private boolean f2091b;

    /* renamed from: c */
    private int[] f2092c;

    /* renamed from: d */
    private Object[] f2093d;

    /* renamed from: e */
    private int f2094e;

    public SparseArrayCompat() {
        this(10);
    }

    public SparseArrayCompat(int i) {
        this.f2091b = false;
        if (i == 0) {
            this.f2092c = ContainerHelpers.f2045a;
            this.f2093d = ContainerHelpers.f2047c;
        } else {
            int a = ContainerHelpers.m24317a(i);
            this.f2092c = new int[a];
            this.f2093d = new Object[a];
        }
        this.f2094e = 0;
    }

    /* renamed from: a */
    public SparseArrayCompat<E> clone() {
        try {
            SparseArrayCompat<E> nVar = (SparseArrayCompat) super.clone();
            nVar.f2092c = (int[]) this.f2092c.clone();
            nVar.f2093d = (Object[]) this.f2093d.clone();
            return nVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    public E m24252a(int i) {
        return m24251a(i, null);
    }

    /* renamed from: a */
    public E m24251a(int i, E e) {
        int a = ContainerHelpers.m24315a(this.f2092c, this.f2094e, i);
        if (a >= 0) {
            Object[] objArr = this.f2093d;
            if (objArr[a] != f2090a) {
                return (E) objArr[a];
            }
        }
        return e;
    }

    /* renamed from: b */
    public void m24249b(int i) {
        int a = ContainerHelpers.m24315a(this.f2092c, this.f2094e, i);
        if (a >= 0) {
            Object[] objArr = this.f2093d;
            Object obj = objArr[a];
            Object obj2 = f2090a;
            if (obj != obj2) {
                objArr[a] = obj2;
                this.f2091b = true;
            }
        }
    }

    /* renamed from: c */
    public void m24246c(int i) {
        m24249b(i);
    }

    /* renamed from: d */
    private void m24244d() {
        int i = this.f2094e;
        int[] iArr = this.f2092c;
        Object[] objArr = this.f2093d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f2090a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f2091b = false;
        this.f2094e = i2;
    }

    /* renamed from: b */
    public void m24248b(int i, E e) {
        int a = ContainerHelpers.m24315a(this.f2092c, this.f2094e, i);
        if (a >= 0) {
            this.f2093d[a] = e;
            return;
        }
        int i2 = ~a;
        if (i2 < this.f2094e) {
            Object[] objArr = this.f2093d;
            if (objArr[i2] == f2090a) {
                this.f2092c[i2] = i;
                objArr[i2] = e;
                return;
            }
        }
        if (this.f2091b && this.f2094e >= this.f2092c.length) {
            m24244d();
            i2 = ~ContainerHelpers.m24315a(this.f2092c, this.f2094e, i);
        }
        int i3 = this.f2094e;
        if (i3 >= this.f2092c.length) {
            int a2 = ContainerHelpers.m24317a(i3 + 1);
            int[] iArr = new int[a2];
            Object[] objArr2 = new Object[a2];
            int[] iArr2 = this.f2092c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f2093d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f2092c = iArr;
            this.f2093d = objArr2;
        }
        int i4 = this.f2094e;
        if (i4 - i2 != 0) {
            int[] iArr3 = this.f2092c;
            int i5 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i5, i4 - i2);
            Object[] objArr4 = this.f2093d;
            System.arraycopy(objArr4, i2, objArr4, i5, this.f2094e - i2);
        }
        this.f2092c[i2] = i;
        this.f2093d[i2] = e;
        this.f2094e++;
    }

    /* renamed from: b */
    public int m24250b() {
        if (this.f2091b) {
            m24244d();
        }
        return this.f2094e;
    }

    /* renamed from: d */
    public int m24243d(int i) {
        if (this.f2091b) {
            m24244d();
        }
        return this.f2092c[i];
    }

    /* renamed from: e */
    public E m24242e(int i) {
        if (this.f2091b) {
            m24244d();
        }
        return (E) this.f2093d[i];
    }

    /* renamed from: f */
    public int m24241f(int i) {
        if (this.f2091b) {
            m24244d();
        }
        return ContainerHelpers.m24315a(this.f2092c, this.f2094e, i);
    }

    /* renamed from: c */
    public void m24247c() {
        int i = this.f2094e;
        Object[] objArr = this.f2093d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f2094e = 0;
        this.f2091b = false;
    }

    /* renamed from: c */
    public void m24245c(int i, E e) {
        int i2 = this.f2094e;
        if (i2 == 0 || i > this.f2092c[i2 - 1]) {
            if (this.f2091b && this.f2094e >= this.f2092c.length) {
                m24244d();
            }
            int i3 = this.f2094e;
            if (i3 >= this.f2092c.length) {
                int a = ContainerHelpers.m24317a(i3 + 1);
                int[] iArr = new int[a];
                Object[] objArr = new Object[a];
                int[] iArr2 = this.f2092c;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                Object[] objArr2 = this.f2093d;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f2092c = iArr;
                this.f2093d = objArr;
            }
            this.f2092c[i3] = i;
            this.f2093d[i3] = e;
            this.f2094e = i3 + 1;
            return;
        }
        m24248b(i, e);
    }

    public String toString() {
        if (m24250b() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f2094e * 28);
        sb.append('{');
        for (int i = 0; i < this.f2094e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m24243d(i));
            sb.append('=');
            E e = m24242e(i);
            if (e != this) {
                sb.append(e);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
