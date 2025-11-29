package a.e;

/* loaded from: classes.dex */
public class i<E> implements Cloneable {

    /* renamed from: f  reason: collision with root package name */
    public static final Object f602f = new Object();

    /* renamed from: b  reason: collision with root package name */
    public boolean f603b;

    /* renamed from: c  reason: collision with root package name */
    public int[] f604c;

    /* renamed from: d  reason: collision with root package name */
    public Object[] f605d;

    /* renamed from: e  reason: collision with root package name */
    public int f606e;

    public i() {
        this(10);
    }

    public i(int i) {
        this.f603b = false;
        if (i == 0) {
            this.f604c = d.f566a;
            this.f605d = d.f568c;
            return;
        }
        int e2 = d.e(i);
        this.f604c = new int[e2];
        this.f605d = new Object[e2];
    }

    public void a(int i, E e2) {
        int i2 = this.f606e;
        if (i2 == 0 || i > this.f604c[i2 - 1]) {
            if (this.f603b && i2 >= this.f604c.length) {
                c();
            }
            int i3 = this.f606e;
            if (i3 >= this.f604c.length) {
                int e3 = d.e(i3 + 1);
                int[] iArr = new int[e3];
                Object[] objArr = new Object[e3];
                int[] iArr2 = this.f604c;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                Object[] objArr2 = this.f605d;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f604c = iArr;
                this.f605d = objArr;
            }
            this.f604c[i3] = i;
            this.f605d[i3] = e2;
            this.f606e = i3 + 1;
            return;
        }
        g(i, e2);
    }

    /* renamed from: b */
    public i<E> clone() {
        try {
            i<E> iVar = (i) super.clone();
            iVar.f604c = (int[]) this.f604c.clone();
            iVar.f605d = (Object[]) this.f605d.clone();
            return iVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public final void c() {
        int i = this.f606e;
        int[] iArr = this.f604c;
        Object[] objArr = this.f605d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f602f) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f603b = false;
        this.f606e = i2;
    }

    public E d(int i) {
        return e(i, null);
    }

    public E e(int i, E e2) {
        int a2 = d.a(this.f604c, this.f606e, i);
        if (a2 >= 0) {
            Object[] objArr = this.f605d;
            if (objArr[a2] != f602f) {
                return (E) objArr[a2];
            }
        }
        return e2;
    }

    public int f(int i) {
        if (this.f603b) {
            c();
        }
        return this.f604c[i];
    }

    public void g(int i, E e2) {
        int a2 = d.a(this.f604c, this.f606e, i);
        if (a2 >= 0) {
            this.f605d[a2] = e2;
            return;
        }
        int i2 = a2 ^ (-1);
        int i3 = this.f606e;
        if (i2 < i3) {
            Object[] objArr = this.f605d;
            if (objArr[i2] == f602f) {
                this.f604c[i2] = i;
                objArr[i2] = e2;
                return;
            }
        }
        if (this.f603b && i3 >= this.f604c.length) {
            c();
            i2 = d.a(this.f604c, this.f606e, i) ^ (-1);
        }
        int i4 = this.f606e;
        if (i4 >= this.f604c.length) {
            int e3 = d.e(i4 + 1);
            int[] iArr = new int[e3];
            Object[] objArr2 = new Object[e3];
            int[] iArr2 = this.f604c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f605d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f604c = iArr;
            this.f605d = objArr2;
        }
        int i5 = this.f606e;
        if (i5 - i2 != 0) {
            int[] iArr3 = this.f604c;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr4 = this.f605d;
            System.arraycopy(objArr4, i2, objArr4, i6, this.f606e - i2);
        }
        this.f604c[i2] = i;
        this.f605d[i2] = e2;
        this.f606e++;
    }

    public void h(int i) {
        int a2 = d.a(this.f604c, this.f606e, i);
        if (a2 >= 0) {
            Object[] objArr = this.f605d;
            Object obj = objArr[a2];
            Object obj2 = f602f;
            if (obj != obj2) {
                objArr[a2] = obj2;
                this.f603b = true;
            }
        }
    }

    public int i() {
        if (this.f603b) {
            c();
        }
        return this.f606e;
    }

    public E j(int i) {
        if (this.f603b) {
            c();
        }
        return (E) this.f605d[i];
    }

    public String toString() {
        if (i() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f606e * 28);
        sb.append('{');
        for (int i = 0; i < this.f606e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(f(i));
            sb.append('=');
            E j = j(i);
            if (j != this) {
                sb.append(j);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
