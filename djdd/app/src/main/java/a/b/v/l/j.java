package a.b.v.l;

import a.b.a.g0;
import a.b.a.h0;

/* compiled from: LongSparseArray.java */
/* loaded from: classes.dex */
public class j<E> implements Cloneable {

    /* renamed from: e  reason: collision with root package name */
    private static final Object f606e = new Object();

    /* renamed from: a  reason: collision with root package name */
    private boolean f607a;

    /* renamed from: b  reason: collision with root package name */
    private long[] f608b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f609c;

    /* renamed from: d  reason: collision with root package name */
    private int f610d;

    public j() {
        this(10);
    }

    private void d() {
        int i2 = this.f610d;
        long[] jArr = this.f608b;
        Object[] objArr = this.f609c;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (obj != f606e) {
                if (i4 != i3) {
                    jArr[i3] = jArr[i4];
                    objArr[i3] = obj;
                    objArr[i4] = null;
                }
                i3++;
            }
        }
        this.f607a = false;
        this.f610d = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(@g0 j<? extends E> jVar) {
        int c2 = jVar.c();
        for (int i2 = 0; i2 < c2; i2++) {
            c(jVar.a(i2), jVar.c(i2));
        }
    }

    public E b(long j2, E e2) {
        int a2 = g.a(this.f608b, this.f610d, j2);
        if (a2 >= 0) {
            Object[] objArr = this.f609c;
            if (objArr[a2] != f606e) {
                return (E) objArr[a2];
            }
        }
        return e2;
    }

    @h0
    public E c(long j2) {
        return b(j2, null);
    }

    public void e(long j2) {
        b(j2);
    }

    public String toString() {
        if (c() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f610d * 28);
        sb.append('{');
        for (int i2 = 0; i2 < this.f610d; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(a(i2));
            sb.append('=');
            E c2 = c(i2);
            if (c2 != this) {
                sb.append(c2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public j(int i2) {
        this.f607a = false;
        if (i2 == 0) {
            this.f608b = g.f602b;
            this.f609c = g.f603c;
        } else {
            int c2 = g.c(i2);
            this.f608b = new long[c2];
            this.f609c = new Object[c2];
        }
        this.f610d = 0;
    }

    public void c(long j2, E e2) {
        int a2 = g.a(this.f608b, this.f610d, j2);
        if (a2 >= 0) {
            this.f609c[a2] = e2;
            return;
        }
        int i2 = a2 ^ (-1);
        if (i2 < this.f610d) {
            Object[] objArr = this.f609c;
            if (objArr[i2] == f606e) {
                this.f608b[i2] = j2;
                objArr[i2] = e2;
                return;
            }
        }
        if (this.f607a && this.f610d >= this.f608b.length) {
            d();
            i2 = g.a(this.f608b, this.f610d, j2) ^ (-1);
        }
        int i3 = this.f610d;
        if (i3 >= this.f608b.length) {
            int c2 = g.c(i3 + 1);
            long[] jArr = new long[c2];
            Object[] objArr2 = new Object[c2];
            long[] jArr2 = this.f608b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f609c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f608b = jArr;
            this.f609c = objArr2;
        }
        int i4 = this.f610d;
        if (i4 - i2 != 0) {
            long[] jArr3 = this.f608b;
            int i5 = i2 + 1;
            System.arraycopy(jArr3, i2, jArr3, i5, i4 - i2);
            Object[] objArr4 = this.f609c;
            System.arraycopy(objArr4, i2, objArr4, i5, this.f610d - i2);
        }
        this.f608b[i2] = j2;
        this.f609c[i2] = e2;
        this.f610d++;
    }

    public j<E> clone() {
        try {
            j<E> jVar = (j) super.clone();
            jVar.f608b = (long[]) this.f608b.clone();
            jVar.f609c = (Object[]) this.f609c.clone();
            return jVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public long a(int i2) {
        if (this.f607a) {
            d();
        }
        return this.f608b[i2];
    }

    public void b(long j2) {
        int a2 = g.a(this.f608b, this.f610d, j2);
        if (a2 >= 0) {
            Object[] objArr = this.f609c;
            Object obj = objArr[a2];
            Object obj2 = f606e;
            if (obj != obj2) {
                objArr[a2] = obj2;
                this.f607a = true;
            }
        }
    }

    public void a(int i2, E e2) {
        if (this.f607a) {
            d();
        }
        this.f609c[i2] = e2;
    }

    public void b(int i2) {
        Object[] objArr = this.f609c;
        Object obj = objArr[i2];
        Object obj2 = f606e;
        if (obj != obj2) {
            objArr[i2] = obj2;
            this.f607a = true;
        }
    }

    public boolean a(long j2) {
        return d(j2) >= 0;
    }

    public boolean a(E e2) {
        return b((j<E>) e2) >= 0;
    }

    public void a() {
        int i2 = this.f610d;
        Object[] objArr = this.f609c;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        this.f610d = 0;
        this.f607a = false;
    }

    public boolean b() {
        return c() == 0;
    }

    public int d(long j2) {
        if (this.f607a) {
            d();
        }
        return g.a(this.f608b, this.f610d, j2);
    }

    public int b(E e2) {
        if (this.f607a) {
            d();
        }
        for (int i2 = 0; i2 < this.f610d; i2++) {
            if (this.f609c[i2] == e2) {
                return i2;
            }
        }
        return -1;
    }

    public void a(long j2, E e2) {
        int i2 = this.f610d;
        if (i2 == 0 || j2 > this.f608b[i2 - 1]) {
            if (this.f607a && this.f610d >= this.f608b.length) {
                d();
            }
            int i3 = this.f610d;
            if (i3 >= this.f608b.length) {
                int c2 = g.c(i3 + 1);
                long[] jArr = new long[c2];
                Object[] objArr = new Object[c2];
                long[] jArr2 = this.f608b;
                System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
                Object[] objArr2 = this.f609c;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f608b = jArr;
                this.f609c = objArr;
            }
            this.f608b[i3] = j2;
            this.f609c[i3] = e2;
            this.f610d = i3 + 1;
            return;
        }
        c(j2, e2);
    }

    public int c() {
        if (this.f607a) {
            d();
        }
        return this.f610d;
    }

    public E c(int i2) {
        if (this.f607a) {
            d();
        }
        return (E) this.f609c[i2];
    }
}
