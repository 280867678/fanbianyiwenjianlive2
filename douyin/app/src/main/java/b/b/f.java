package b.b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: LongSparseArray.java */
/* loaded from: classes.dex */
public class f<E> implements Cloneable {
    private static final Object s0 = new Object();
    private boolean o0;
    private long[] p0;
    private Object[] q0;
    private int r0;

    public f() {
        this(10);
    }

    public boolean a(long j, E e, E e2) {
        int d2 = d(j);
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

    public E b(long j, E e) {
        int a2 = e.a(this.p0, this.r0, j);
        if (a2 >= 0) {
            Object[] objArr = this.q0;
            if (objArr[a2] != s0) {
                return (E) objArr[a2];
            }
        }
        return e;
    }

    @Nullable
    public E c(long j) {
        return b(j, null);
    }

    @Nullable
    public E d(long j, E e) {
        E c2 = c(j);
        if (c2 == null) {
            c(j, e);
        }
        return c2;
    }

    public void e(long j) {
        int a2 = e.a(this.p0, this.r0, j);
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

    @Nullable
    public E f(long j, E e) {
        int d2 = d(j);
        if (d2 < 0) {
            return null;
        }
        Object[] objArr = this.q0;
        E e2 = (E) objArr[d2];
        objArr[d2] = e;
        return e2;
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
            sb.append(a(i));
            sb.append('=');
            E c2 = c(i);
            if (c2 != this) {
                sb.append(c2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public f(int i) {
        this.o0 = false;
        if (i == 0) {
            this.p0 = e.f2442b;
            this.q0 = e.f2443c;
            return;
        }
        int c2 = e.c(i);
        this.p0 = new long[c2];
        this.q0 = new Object[c2];
    }

    public void c(long j, E e) {
        int a2 = e.a(this.p0, this.r0, j);
        if (a2 >= 0) {
            this.q0[a2] = e;
            return;
        }
        int i = ~a2;
        if (i < this.r0) {
            Object[] objArr = this.q0;
            if (objArr[i] == s0) {
                this.p0[i] = j;
                objArr[i] = e;
                return;
            }
        }
        if (this.o0 && this.r0 >= this.p0.length) {
            f();
            i = ~e.a(this.p0, this.r0, j);
        }
        int i2 = this.r0;
        if (i2 >= this.p0.length) {
            int c2 = e.c(i2 + 1);
            long[] jArr = new long[c2];
            Object[] objArr2 = new Object[c2];
            long[] jArr2 = this.p0;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.q0;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.p0 = jArr;
            this.q0 = objArr2;
        }
        int i3 = this.r0;
        if (i3 - i != 0) {
            long[] jArr3 = this.p0;
            int i4 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i4, i3 - i);
            Object[] objArr4 = this.q0;
            System.arraycopy(objArr4, i, objArr4, i4, this.r0 - i);
        }
        this.p0[i] = j;
        this.q0[i] = e;
        this.r0++;
    }

    public f<E> clone() {
        try {
            f<E> fVar = (f) super.clone();
            fVar.p0 = (long[]) this.p0.clone();
            fVar.q0 = (Object[]) this.q0.clone();
            return fVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public boolean d() {
        return e() == 0;
    }

    private void f() {
        int i = this.r0;
        long[] jArr = this.p0;
        Object[] objArr = this.q0;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != s0) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.o0 = false;
        this.r0 = i2;
    }

    @Deprecated
    public void b(long j) {
        e(j);
    }

    public int d(long j) {
        if (this.o0) {
            f();
        }
        return e.a(this.p0, this.r0, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(@NonNull f<? extends E> fVar) {
        int e = fVar.e();
        for (int i = 0; i < e; i++) {
            c(fVar.a(i), fVar.c(i));
        }
    }

    public void b(int i) {
        Object[] objArr = this.q0;
        Object obj = objArr[i];
        Object obj2 = s0;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.o0 = true;
        }
    }

    public boolean e(long j, Object obj) {
        int d2 = d(j);
        if (d2 < 0) {
            return false;
        }
        E c2 = c(d2);
        if (obj != c2 && (obj == null || !obj.equals(c2))) {
            return false;
        }
        b(d2);
        return true;
    }

    public long a(int i) {
        if (this.o0) {
            f();
        }
        return this.p0[i];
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

    public void a(int i, E e) {
        if (this.o0) {
            f();
        }
        this.q0[i] = e;
    }

    public boolean a(long j) {
        return d(j) >= 0;
    }

    public boolean a(E e) {
        return b((f<E>) e) >= 0;
    }

    public void a(long j, E e) {
        int i = this.r0;
        if (i == 0 || j > this.p0[i - 1]) {
            if (this.o0 && this.r0 >= this.p0.length) {
                f();
            }
            int i2 = this.r0;
            if (i2 >= this.p0.length) {
                int c2 = e.c(i2 + 1);
                long[] jArr = new long[c2];
                Object[] objArr = new Object[c2];
                long[] jArr2 = this.p0;
                System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
                Object[] objArr2 = this.q0;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.p0 = jArr;
                this.q0 = objArr;
            }
            this.p0[i2] = j;
            this.q0[i2] = e;
            this.r0 = i2 + 1;
            return;
        }
        c(j, e);
    }

    public E c(int i) {
        if (this.o0) {
            f();
        }
        return (E) this.q0[i];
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
