package tencent.p643u;

/* renamed from: tencent.u.i */
/* loaded from: classes.dex */
public class SparseArrayCompat<E> implements Cloneable {

    /* renamed from: d */
    public static final Object f20934d = new Object();

    /* renamed from: a */
    public int[] f20935a;

    /* renamed from: b */
    public Object[] f20936b;

    /* renamed from: c */
    public int f20937c;

    public SparseArrayCompat() {
        int e = ContainerHelpers.m3268e(10);
        this.f20935a = new int[e];
        this.f20936b = new Object[e];
    }

    /* renamed from: a */
    public void m3225a(int i, E e) {
        int i2 = this.f20937c;
        if (i2 == 0 || i > this.f20935a[i2 - 1]) {
            if (i2 >= this.f20935a.length) {
                int e2 = ContainerHelpers.m3268e(i2 + 1);
                int[] iArr = new int[e2];
                Object[] objArr = new Object[e2];
                int[] iArr2 = this.f20935a;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                Object[] objArr2 = this.f20936b;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f20935a = iArr;
                this.f20936b = objArr;
            }
            this.f20935a[i2] = i;
            this.f20936b[i2] = e;
            this.f20937c = i2 + 1;
            return;
        }
        m3220f(i, e);
    }

    /* renamed from: b */
    public SparseArrayCompat<E> clone() {
        try {
            SparseArrayCompat<E> iVar = (SparseArrayCompat) super.clone();
            iVar.f20935a = (int[]) this.f20935a.clone();
            iVar.f20936b = (Object[]) this.f20936b.clone();
            return iVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: c */
    public E m3223c(int i) {
        return m3222d(i, null);
    }

    /* renamed from: d */
    public E m3222d(int i, E e) {
        int a = ContainerHelpers.m3272a(this.f20935a, this.f20937c, i);
        if (a >= 0) {
            Object[] objArr = this.f20936b;
            if (objArr[a] != f20934d) {
                return (E) objArr[a];
            }
        }
        return e;
    }

    /* renamed from: e */
    public int m3221e(int i) {
        return this.f20935a[i];
    }

    /* renamed from: f */
    public void m3220f(int i, E e) {
        int a = ContainerHelpers.m3272a(this.f20935a, this.f20937c, i);
        if (a >= 0) {
            this.f20936b[a] = e;
            return;
        }
        int i2 = ~a;
        int i3 = this.f20937c;
        if (i2 < i3) {
            Object[] objArr = this.f20936b;
            if (objArr[i2] == f20934d) {
                this.f20935a[i2] = i;
                objArr[i2] = e;
                return;
            }
        }
        if (i3 >= this.f20935a.length) {
            int e2 = ContainerHelpers.m3268e(i3 + 1);
            int[] iArr = new int[e2];
            Object[] objArr2 = new Object[e2];
            int[] iArr2 = this.f20935a;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f20936b;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f20935a = iArr;
            this.f20936b = objArr2;
        }
        int i4 = this.f20937c - i2;
        if (i4 != 0) {
            int[] iArr3 = this.f20935a;
            int i5 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i5, i4);
            Object[] objArr4 = this.f20936b;
            System.arraycopy(objArr4, i2, objArr4, i5, this.f20937c - i2);
        }
        this.f20935a[i2] = i;
        this.f20936b[i2] = e;
        this.f20937c++;
    }

    /* renamed from: g */
    public int m3219g() {
        return this.f20937c;
    }

    /* renamed from: h */
    public E m3218h(int i) {
        return (E) this.f20936b[i];
    }

    public String toString() {
        if (m3219g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f20937c * 28);
        sb.append('{');
        for (int i = 0; i < this.f20937c; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m3221e(i));
            sb.append('=');
            E h = m3218h(i);
            if (h != this) {
                sb.append(h);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
