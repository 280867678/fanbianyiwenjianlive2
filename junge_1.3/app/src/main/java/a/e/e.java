package a.e;

/* loaded from: classes.dex */
public class e<E> implements Cloneable {

    /* renamed from: f  reason: collision with root package name */
    public static final Object f569f = new Object();

    /* renamed from: b  reason: collision with root package name */
    public boolean f570b = false;

    /* renamed from: c  reason: collision with root package name */
    public long[] f571c;

    /* renamed from: d  reason: collision with root package name */
    public Object[] f572d;

    /* renamed from: e  reason: collision with root package name */
    public int f573e;

    public e() {
        int f2 = d.f(10);
        this.f571c = new long[f2];
        this.f572d = new Object[f2];
    }

    public void a(long j, E e2) {
        int i = this.f573e;
        if (i == 0 || j > this.f571c[i - 1]) {
            if (this.f570b && i >= this.f571c.length) {
                d();
            }
            int i2 = this.f573e;
            if (i2 >= this.f571c.length) {
                int f2 = d.f(i2 + 1);
                long[] jArr = new long[f2];
                Object[] objArr = new Object[f2];
                long[] jArr2 = this.f571c;
                System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
                Object[] objArr2 = this.f572d;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f571c = jArr;
                this.f572d = objArr;
            }
            this.f571c[i2] = j;
            this.f572d[i2] = e2;
            this.f573e = i2 + 1;
            return;
        }
        g(j, e2);
    }

    public void b() {
        int i = this.f573e;
        Object[] objArr = this.f572d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f573e = 0;
        this.f570b = false;
    }

    /* renamed from: c */
    public e<E> clone() {
        try {
            e<E> eVar = (e) super.clone();
            eVar.f571c = (long[]) this.f571c.clone();
            eVar.f572d = (Object[]) this.f572d.clone();
            return eVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public final void d() {
        int i = this.f573e;
        long[] jArr = this.f571c;
        Object[] objArr = this.f572d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f569f) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f570b = false;
        this.f573e = i2;
    }

    public E e(long j) {
        return f(j, null);
    }

    public E f(long j, E e2) {
        int b2 = d.b(this.f571c, this.f573e, j);
        if (b2 >= 0) {
            Object[] objArr = this.f572d;
            if (objArr[b2] != f569f) {
                return (E) objArr[b2];
            }
        }
        return e2;
    }

    public void g(long j, E e2) {
        int b2 = d.b(this.f571c, this.f573e, j);
        if (b2 >= 0) {
            this.f572d[b2] = e2;
            return;
        }
        int i = b2 ^ (-1);
        int i2 = this.f573e;
        if (i < i2) {
            Object[] objArr = this.f572d;
            if (objArr[i] == f569f) {
                this.f571c[i] = j;
                objArr[i] = e2;
                return;
            }
        }
        if (this.f570b && i2 >= this.f571c.length) {
            d();
            i = d.b(this.f571c, this.f573e, j) ^ (-1);
        }
        int i3 = this.f573e;
        if (i3 >= this.f571c.length) {
            int f2 = d.f(i3 + 1);
            long[] jArr = new long[f2];
            Object[] objArr2 = new Object[f2];
            long[] jArr2 = this.f571c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f572d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f571c = jArr;
            this.f572d = objArr2;
        }
        int i4 = this.f573e;
        if (i4 - i != 0) {
            long[] jArr3 = this.f571c;
            int i5 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i5, i4 - i);
            Object[] objArr4 = this.f572d;
            System.arraycopy(objArr4, i, objArr4, i5, this.f573e - i);
        }
        this.f571c[i] = j;
        this.f572d[i] = e2;
        this.f573e++;
    }

    public int h() {
        if (this.f570b) {
            d();
        }
        return this.f573e;
    }

    public E i(int i) {
        if (this.f570b) {
            d();
        }
        return (E) this.f572d[i];
    }

    public String toString() {
        if (h() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f573e * 28);
        sb.append('{');
        for (int i = 0; i < this.f573e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            if (this.f570b) {
                d();
            }
            sb.append(this.f571c[i]);
            sb.append('=');
            E i2 = i(i);
            if (i2 != this) {
                sb.append(i2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
