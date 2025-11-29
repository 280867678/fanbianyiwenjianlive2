package androidx.collection;

import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class SparseArrayCompat<E> implements Cloneable {

    /* renamed from: a */
    public static final Object f1570a = new Object();

    /* renamed from: b */
    public boolean f1571b;

    /* renamed from: c */
    public int[] f1572c;

    /* renamed from: d */
    public Object[] f1573d;

    /* renamed from: e */
    public int f1574e;

    public SparseArrayCompat() {
        this(10);
    }

    @Nullable
    /* renamed from: a */
    public E m41419a(int i) {
        return m41415b(i, null);
    }

    /* renamed from: b */
    public E m41415b(int i, E e) {
        int a = ContainerHelpers.m41474a(this.f1572c, this.f1574e, i);
        if (a >= 0) {
            Object[] objArr = this.f1573d;
            if (objArr[a] != f1570a) {
                return (E) objArr[a];
            }
        }
        return e;
    }

    /* renamed from: c */
    public final void m41414c() {
        int i = this.f1574e;
        int[] iArr = this.f1572c;
        Object[] objArr = this.f1573d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f1570a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f1571b = false;
        this.f1574e = i2;
    }

    /* renamed from: d */
    public int m41411d() {
        if (this.f1571b) {
            m41414c();
        }
        return this.f1574e;
    }

    public String toString() {
        if (m41411d() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1574e * 28);
        sb.append('{');
        for (int i = 0; i < this.f1574e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m41416b(i));
            sb.append('=');
            E c = m41413c(i);
            if (c != this) {
                sb.append(c);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public SparseArrayCompat(int i) {
        this.f1571b = false;
        if (i == 0) {
            this.f1572c = ContainerHelpers.f1537a;
            this.f1573d = ContainerHelpers.f1539c;
            return;
        }
        int b = ContainerHelpers.m41472b(i);
        this.f1572c = new int[b];
        this.f1573d = new Object[b];
    }

    /* renamed from: a */
    public int m41417a(E e) {
        if (this.f1571b) {
            m41414c();
        }
        for (int i = 0; i < this.f1574e; i++) {
            if (this.f1573d[i] == e) {
                return i;
            }
        }
        return -1;
    }

    public SparseArrayCompat<E> clone() {
        try {
            SparseArrayCompat<E> sparseArrayCompat = (SparseArrayCompat) super.clone();
            sparseArrayCompat.f1572c = (int[]) this.f1572c.clone();
            sparseArrayCompat.f1573d = (Object[]) this.f1573d.clone();
            return sparseArrayCompat;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: b */
    public int m41416b(int i) {
        if (this.f1571b) {
            m41414c();
        }
        return this.f1572c[i];
    }

    /* renamed from: a */
    public void m41420a() {
        int i = this.f1574e;
        Object[] objArr = this.f1573d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f1574e = 0;
        this.f1571b = false;
    }

    /* renamed from: a */
    public void m41418a(int i, E e) {
        int i2 = this.f1574e;
        if (i2 == 0 || i > this.f1572c[i2 - 1]) {
            if (this.f1571b && this.f1574e >= this.f1572c.length) {
                m41414c();
            }
            int i3 = this.f1574e;
            if (i3 >= this.f1572c.length) {
                int b = ContainerHelpers.m41472b(i3 + 1);
                int[] iArr = new int[b];
                Object[] objArr = new Object[b];
                int[] iArr2 = this.f1572c;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                Object[] objArr2 = this.f1573d;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f1572c = iArr;
                this.f1573d = objArr;
            }
            this.f1572c[i3] = i;
            this.f1573d[i3] = e;
            this.f1574e = i3 + 1;
            return;
        }
        m41412c(i, e);
    }

    /* renamed from: c */
    public void m41412c(int i, E e) {
        int a = ContainerHelpers.m41474a(this.f1572c, this.f1574e, i);
        if (a >= 0) {
            this.f1573d[a] = e;
            return;
        }
        int i2 = ~a;
        if (i2 < this.f1574e) {
            Object[] objArr = this.f1573d;
            if (objArr[i2] == f1570a) {
                this.f1572c[i2] = i;
                objArr[i2] = e;
                return;
            }
        }
        if (this.f1571b && this.f1574e >= this.f1572c.length) {
            m41414c();
            i2 = ~ContainerHelpers.m41474a(this.f1572c, this.f1574e, i);
        }
        int i3 = this.f1574e;
        if (i3 >= this.f1572c.length) {
            int b = ContainerHelpers.m41472b(i3 + 1);
            int[] iArr = new int[b];
            Object[] objArr2 = new Object[b];
            int[] iArr2 = this.f1572c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f1573d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f1572c = iArr;
            this.f1573d = objArr2;
        }
        int i4 = this.f1574e;
        if (i4 - i2 != 0) {
            int[] iArr3 = this.f1572c;
            int i5 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i5, i4 - i2);
            Object[] objArr4 = this.f1573d;
            System.arraycopy(objArr4, i2, objArr4, i5, this.f1574e - i2);
        }
        this.f1572c[i2] = i;
        this.f1573d[i2] = e;
        this.f1574e++;
    }

    /* renamed from: c */
    public E m41413c(int i) {
        if (this.f1571b) {
            m41414c();
        }
        return (E) this.f1573d[i];
    }
}
