package a.b.v.l;

import a.b.a.g0;
import a.b.a.h0;

/* compiled from: SparseArrayCompat.java */
/* loaded from: classes.dex */
public class s<E> implements Cloneable {

    /* renamed from: e  reason: collision with root package name */
    private static final Object f661e = new Object();

    /* renamed from: a  reason: collision with root package name */
    private boolean f662a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f663b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f664c;

    /* renamed from: d  reason: collision with root package name */
    private int f665d;

    public s() {
        this(10);
    }

    private void d() {
        int i2 = this.f665d;
        int[] iArr = this.f663b;
        Object[] objArr = this.f664c;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (obj != f661e) {
                if (i4 != i3) {
                    iArr[i3] = iArr[i4];
                    objArr[i3] = obj;
                    objArr[i4] = null;
                }
                i3++;
            }
        }
        this.f662a = false;
        this.f665d = i3;
    }

    public void a(int i2, int i3) {
        int min = Math.min(this.f665d, i3 + i2);
        while (i2 < min) {
            g(i2);
            i2++;
        }
    }

    public E b(int i2, E e2) {
        int a2 = g.a(this.f663b, this.f665d, i2);
        if (a2 >= 0) {
            Object[] objArr = this.f664c;
            if (objArr[a2] != f661e) {
                return (E) objArr[a2];
            }
        }
        return e2;
    }

    @h0
    public E c(int i2) {
        return b(i2, null);
    }

    public int e(int i2) {
        if (this.f662a) {
            d();
        }
        return this.f663b[i2];
    }

    public void f(int i2) {
        b(i2);
    }

    public void g(int i2) {
        Object[] objArr = this.f664c;
        Object obj = objArr[i2];
        Object obj2 = f661e;
        if (obj != obj2) {
            objArr[i2] = obj2;
            this.f662a = true;
        }
    }

    public E h(int i2) {
        if (this.f662a) {
            d();
        }
        return (E) this.f664c[i2];
    }

    public String toString() {
        if (c() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f665d * 28);
        sb.append('{');
        for (int i2 = 0; i2 < this.f665d; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(e(i2));
            sb.append('=');
            E h2 = h(i2);
            if (h2 != this) {
                sb.append(h2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public s(int i2) {
        this.f662a = false;
        if (i2 == 0) {
            this.f663b = g.f601a;
            this.f664c = g.f603c;
        } else {
            int b2 = g.b(i2);
            this.f663b = new int[b2];
            this.f664c = new Object[b2];
        }
        this.f665d = 0;
    }

    public void c(int i2, E e2) {
        int a2 = g.a(this.f663b, this.f665d, i2);
        if (a2 >= 0) {
            this.f664c[a2] = e2;
            return;
        }
        int i3 = a2 ^ (-1);
        if (i3 < this.f665d) {
            Object[] objArr = this.f664c;
            if (objArr[i3] == f661e) {
                this.f663b[i3] = i2;
                objArr[i3] = e2;
                return;
            }
        }
        if (this.f662a && this.f665d >= this.f663b.length) {
            d();
            i3 = g.a(this.f663b, this.f665d, i2) ^ (-1);
        }
        int i4 = this.f665d;
        if (i4 >= this.f663b.length) {
            int b2 = g.b(i4 + 1);
            int[] iArr = new int[b2];
            Object[] objArr2 = new Object[b2];
            int[] iArr2 = this.f663b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f664c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f663b = iArr;
            this.f664c = objArr2;
        }
        int i5 = this.f665d;
        if (i5 - i3 != 0) {
            int[] iArr3 = this.f663b;
            int i6 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i6, i5 - i3);
            Object[] objArr4 = this.f664c;
            System.arraycopy(objArr4, i3, objArr4, i6, this.f665d - i3);
        }
        this.f663b[i3] = i2;
        this.f664c[i3] = e2;
        this.f665d++;
    }

    public s<E> clone() {
        try {
            s<E> sVar = (s) super.clone();
            sVar.f663b = (int[]) this.f663b.clone();
            sVar.f664c = (Object[]) this.f664c.clone();
            return sVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(@g0 s<? extends E> sVar) {
        int c2 = sVar.c();
        for (int i2 = 0; i2 < c2; i2++) {
            c(sVar.e(i2), sVar.h(i2));
        }
    }

    public void b(int i2) {
        int a2 = g.a(this.f663b, this.f665d, i2);
        if (a2 >= 0) {
            Object[] objArr = this.f664c;
            Object obj = objArr[a2];
            Object obj2 = f661e;
            if (obj != obj2) {
                objArr[a2] = obj2;
                this.f662a = true;
            }
        }
    }

    public boolean a(int i2) {
        return d(i2) >= 0;
    }

    public boolean a(E e2) {
        return b((s<E>) e2) >= 0;
    }

    public void a() {
        int i2 = this.f665d;
        Object[] objArr = this.f664c;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        this.f665d = 0;
        this.f662a = false;
    }

    public boolean b() {
        return c() == 0;
    }

    public int b(E e2) {
        if (this.f662a) {
            d();
        }
        for (int i2 = 0; i2 < this.f665d; i2++) {
            if (this.f664c[i2] == e2) {
                return i2;
            }
        }
        return -1;
    }

    public void d(int i2, E e2) {
        if (this.f662a) {
            d();
        }
        this.f664c[i2] = e2;
    }

    public void a(int i2, E e2) {
        int i3 = this.f665d;
        if (i3 == 0 || i2 > this.f663b[i3 - 1]) {
            if (this.f662a && this.f665d >= this.f663b.length) {
                d();
            }
            int i4 = this.f665d;
            if (i4 >= this.f663b.length) {
                int b2 = g.b(i4 + 1);
                int[] iArr = new int[b2];
                Object[] objArr = new Object[b2];
                int[] iArr2 = this.f663b;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                Object[] objArr2 = this.f664c;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f663b = iArr;
                this.f664c = objArr;
            }
            this.f663b[i4] = i2;
            this.f664c[i4] = e2;
            this.f665d = i4 + 1;
            return;
        }
        c(i2, e2);
    }

    public int d(int i2) {
        if (this.f662a) {
            d();
        }
        return g.a(this.f663b, this.f665d, i2);
    }

    public int c() {
        if (this.f662a) {
            d();
        }
        return this.f665d;
    }
}
