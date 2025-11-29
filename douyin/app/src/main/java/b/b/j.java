package b.b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: SparseArrayCompat.java */
/* loaded from: classes.dex */
public class j<E> implements Cloneable {
    private static final Object s0 = new Object();
    private boolean o0;
    private int[] p0;
    private Object[] q0;
    private int r0;

    public j() {
        this(10);
    }

    public void a(int i, int i2) {
        int min = Math.min(this.r0, i2 + i);
        while (i < min) {
            g(i);
            i++;
        }
    }

    public E b(int i, E e) {
        int a2 = e.a(this.p0, this.r0, i);
        if (a2 >= 0) {
            Object[] objArr = this.q0;
            if (objArr[a2] != s0) {
                return (E) objArr[a2];
            }
        }
        return e;
    }

    @Nullable
    public E c(int i) {
        return b(i, null);
    }

    @Nullable
    public E d(int i, E e) {
        E c2 = c(i);
        if (c2 == null) {
            c(i, e);
        }
        return c2;
    }

    public boolean e(int i, Object obj) {
        int d2 = d(i);
        if (d2 < 0) {
            return false;
        }
        E h = h(d2);
        if (obj != h && (obj == null || !obj.equals(h))) {
            return false;
        }
        g(d2);
        return true;
    }

    public void f(int i) {
        int a2 = e.a(this.p0, this.r0, i);
        if (a2 >= 0) {
            Object[] objArr = this.q0;
            Object obj = objArr[a2];
            Object obj2 = s0;
            if (obj != obj2) {
                objArr[a2] = obj2;
                this.o0 = true;
            }
        }
    }

    public void g(int i) {
        Object[] objArr = this.q0;
        Object obj = objArr[i];
        Object obj2 = s0;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.o0 = true;
        }
    }

    public E h(int i) {
        if (this.o0) {
            f();
        }
        return (E) this.q0[i];
    }

    public String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.r0 * 28);
        sb.append('{');
        for (int i = 0; i < this.r0; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(e(i));
            sb.append('=');
            E h = h(i);
            if (h != this) {
                sb.append(h);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public j(int i) {
        this.o0 = false;
        if (i == 0) {
            this.p0 = e.f2441a;
            this.q0 = e.f2443c;
            return;
        }
        int b2 = e.b(i);
        this.p0 = new int[b2];
        this.q0 = new Object[b2];
    }

    public void c(int i, E e) {
        int a2 = e.a(this.p0, this.r0, i);
        if (a2 >= 0) {
            this.q0[a2] = e;
            return;
        }
        int i2 = ~a2;
        if (i2 < this.r0) {
            Object[] objArr = this.q0;
            if (objArr[i2] == s0) {
                this.p0[i2] = i;
                objArr[i2] = e;
                return;
            }
        }
        if (this.o0 && this.r0 >= this.p0.length) {
            f();
            i2 = ~e.a(this.p0, this.r0, i);
        }
        int i3 = this.r0;
        if (i3 >= this.p0.length) {
            int b2 = e.b(i3 + 1);
            int[] iArr = new int[b2];
            Object[] objArr2 = new Object[b2];
            int[] iArr2 = this.p0;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.q0;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.p0 = iArr;
            this.q0 = objArr2;
        }
        int i4 = this.r0;
        if (i4 - i2 != 0) {
            int[] iArr3 = this.p0;
            int i5 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i5, i4 - i2);
            Object[] objArr4 = this.q0;
            System.arraycopy(objArr4, i2, objArr4, i5, this.r0 - i2);
        }
        this.p0[i2] = i;
        this.q0[i2] = e;
        this.r0++;
    }

    public j<E> clone() {
        try {
            j<E> jVar = (j) super.clone();
            jVar.p0 = (int[]) this.p0.clone();
            jVar.q0 = (Object[]) this.q0.clone();
            return jVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public boolean a(int i, E e, E e2) {
        int d2 = d(i);
        if (d2 < 0) {
            return false;
        }
        Object obj = this.q0[d2];
        if (obj != e && (e == null || !e.equals(obj))) {
            return false;
        }
        this.q0[d2] = e2;
        return true;
    }

    public boolean d() {
        return e() == 0;
    }

    @Deprecated
    public void b(int i) {
        f(i);
    }

    public int d(int i) {
        if (this.o0) {
            f();
        }
        return e.a(this.p0, this.r0, i);
    }

    public void g(int i, E e) {
        if (this.o0) {
            f();
        }
        this.q0[i] = e;
    }

    public int b(E e) {
        if (this.o0) {
            f();
        }
        for (int i = 0; i < this.r0; i++) {
            if (this.q0[i] == e) {
                return i;
            }
        }
        return -1;
    }

    public int e() {
        if (this.o0) {
            f();
        }
        return this.r0;
    }

    @Nullable
    public E f(int i, E e) {
        int d2 = d(i);
        if (d2 < 0) {
            return null;
        }
        Object[] objArr = this.q0;
        E e2 = (E) objArr[d2];
        objArr[d2] = e;
        return e2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(@NonNull j<? extends E> jVar) {
        int e = jVar.e();
        for (int i = 0; i < e; i++) {
            c(jVar.e(i), jVar.h(i));
        }
    }

    private void f() {
        int i = this.r0;
        int[] iArr = this.p0;
        Object[] objArr = this.q0;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != s0) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.o0 = false;
        this.r0 = i2;
    }

    public int e(int i) {
        if (this.o0) {
            f();
        }
        return this.p0[i];
    }

    public boolean a(int i) {
        return d(i) >= 0;
    }

    public boolean a(E e) {
        return b((j<E>) e) >= 0;
    }

    public void a(int i, E e) {
        int i2 = this.r0;
        if (i2 == 0 || i > this.p0[i2 - 1]) {
            if (this.o0 && this.r0 >= this.p0.length) {
                f();
            }
            int i3 = this.r0;
            if (i3 >= this.p0.length) {
                int b2 = e.b(i3 + 1);
                int[] iArr = new int[b2];
                Object[] objArr = new Object[b2];
                int[] iArr2 = this.p0;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                Object[] objArr2 = this.q0;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.p0 = iArr;
                this.q0 = objArr;
            }
            this.p0[i3] = i;
            this.q0[i3] = e;
            this.r0 = i3 + 1;
            return;
        }
        c(i, e);
    }

    public void c() {
        int i = this.r0;
        Object[] objArr = this.q0;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.r0 = 0;
        this.o0 = false;
    }
}
