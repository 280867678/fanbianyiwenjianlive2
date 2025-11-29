package tencent.p643u;

/* renamed from: tencent.u.e */
/* loaded from: classes.dex */
public class LongSparseArray<E> implements Cloneable {

    /* renamed from: e */
    public static final Object f20904e = new Object();

    /* renamed from: a */
    public boolean f20905a = false;

    /* renamed from: b */
    public long[] f20906b;

    /* renamed from: c */
    public Object[] f20907c;

    /* renamed from: d */
    public int f20908d;

    public LongSparseArray() {
        int f = ContainerHelpers.m3267f(10);
        this.f20906b = new long[f];
        this.f20907c = new Object[f];
    }

    /* renamed from: a */
    public void m3266a() {
        int i = this.f20908d;
        Object[] objArr = this.f20907c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f20908d = 0;
        this.f20905a = false;
    }

    /* renamed from: b */
    public LongSparseArray<E> clone() {
        try {
            LongSparseArray<E> eVar = (LongSparseArray) super.clone();
            eVar.f20906b = (long[]) this.f20906b.clone();
            eVar.f20907c = (Object[]) this.f20907c.clone();
            return eVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: c */
    public boolean m3264c(long j) {
        if (this.f20905a) {
            m3263d();
        }
        return ContainerHelpers.m3271b(this.f20906b, this.f20908d, j) >= 0;
    }

    /* renamed from: d */
    public final void m3263d() {
        int i = this.f20908d;
        long[] jArr = this.f20906b;
        Object[] objArr = this.f20907c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f20904e) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f20905a = false;
        this.f20908d = i2;
    }

    /* renamed from: e */
    public E m3262e(long j) {
        return m3261f(j, null);
    }

    /* renamed from: f */
    public E m3261f(long j, E e) {
        int b = ContainerHelpers.m3271b(this.f20906b, this.f20908d, j);
        if (b >= 0) {
            Object[] objArr = this.f20907c;
            if (objArr[b] != f20904e) {
                return (E) objArr[b];
            }
        }
        return e;
    }

    /* renamed from: g */
    public boolean m3260g() {
        return m3256k() == 0;
    }

    /* renamed from: h */
    public long m3259h(int i) {
        if (this.f20905a) {
            m3263d();
        }
        return this.f20906b[i];
    }

    /* renamed from: i */
    public void m3258i(long j, E e) {
        int b = ContainerHelpers.m3271b(this.f20906b, this.f20908d, j);
        if (b >= 0) {
            this.f20907c[b] = e;
            return;
        }
        int i = ~b;
        int i2 = this.f20908d;
        if (i < i2) {
            Object[] objArr = this.f20907c;
            if (objArr[i] == f20904e) {
                this.f20906b[i] = j;
                objArr[i] = e;
                return;
            }
        }
        if (this.f20905a && i2 >= this.f20906b.length) {
            m3263d();
            i = ~ContainerHelpers.m3271b(this.f20906b, this.f20908d, j);
        }
        int i3 = this.f20908d;
        if (i3 >= this.f20906b.length) {
            int f = ContainerHelpers.m3267f(i3 + 1);
            long[] jArr = new long[f];
            Object[] objArr2 = new Object[f];
            long[] jArr2 = this.f20906b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f20907c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f20906b = jArr;
            this.f20907c = objArr2;
        }
        int i4 = this.f20908d;
        if (i4 - i != 0) {
            long[] jArr3 = this.f20906b;
            int i5 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i5, i4 - i);
            Object[] objArr4 = this.f20907c;
            System.arraycopy(objArr4, i, objArr4, i5, this.f20908d - i);
        }
        this.f20906b[i] = j;
        this.f20907c[i] = e;
        this.f20908d++;
    }

    /* renamed from: j */
    public void m3257j(long j) {
        int b = ContainerHelpers.m3271b(this.f20906b, this.f20908d, j);
        if (b >= 0) {
            Object[] objArr = this.f20907c;
            Object obj = objArr[b];
            Object obj2 = f20904e;
            if (obj != obj2) {
                objArr[b] = obj2;
                this.f20905a = true;
            }
        }
    }

    /* renamed from: k */
    public int m3256k() {
        if (this.f20905a) {
            m3263d();
        }
        return this.f20908d;
    }

    /* renamed from: l */
    public E m3255l(int i) {
        if (this.f20905a) {
            m3263d();
        }
        return (E) this.f20907c[i];
    }

    public String toString() {
        if (m3256k() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f20908d * 28);
        sb.append('{');
        for (int i = 0; i < this.f20908d; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m3259h(i));
            sb.append('=');
            E l = m3255l(i);
            if (l != this) {
                sb.append(l);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
