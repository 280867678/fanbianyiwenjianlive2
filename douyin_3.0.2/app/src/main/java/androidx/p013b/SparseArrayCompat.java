package androidx.p013b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.b.j */
/* loaded from: classes.dex */
public class SparseArrayCompat<E> implements Cloneable {

    /* renamed from: a */
    private static final Object f1839a = new Object();

    /* renamed from: b */
    private boolean f1840b;

    /* renamed from: c */
    private int[] f1841c;

    /* renamed from: d */
    private Object[] f1842d;

    /* renamed from: e */
    private int f1843e;

    public SparseArrayCompat() {
        this(10);
    }

    public SparseArrayCompat(int i) {
        this.f1840b = false;
        if (i == 0) {
            this.f1841c = ContainerHelpers.f1796a;
            this.f1842d = ContainerHelpers.f1798c;
            return;
        }
        int a = ContainerHelpers.m37351a(i);
        this.f1841c = new int[a];
        this.f1842d = new Object[a];
    }

    /* renamed from: a */
    public SparseArrayCompat<E> clone() {
        try {
            SparseArrayCompat<E> jVar = (SparseArrayCompat) super.clone();
            jVar.f1841c = (int[]) this.f1841c.clone();
            jVar.f1842d = (Object[]) this.f1842d.clone();
            return jVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Nullable
    /* renamed from: a */
    public E m37274a(int i) {
        return m37272a(i, (int) null);
    }

    /* renamed from: a */
    public E m37272a(int i, E e) {
        int a = ContainerHelpers.m37349a(this.f1841c, this.f1843e, i);
        if (a >= 0) {
            Object[] objArr = this.f1842d;
            if (objArr[a] != f1839a) {
                return (E) objArr[a];
            }
        }
        return e;
    }

    @Deprecated
    /* renamed from: b */
    public void m37267b(int i) {
        m37263c(i);
    }

    /* renamed from: c */
    public void m37263c(int i) {
        int a = ContainerHelpers.m37349a(this.f1841c, this.f1843e, i);
        if (a >= 0) {
            Object[] objArr = this.f1842d;
            Object obj = objArr[a];
            Object obj2 = f1839a;
            if (obj != obj2) {
                objArr[a] = obj2;
                this.f1840b = true;
            }
        }
    }

    /* renamed from: b */
    public boolean m37266b(int i, Object obj) {
        int g = m37253g(i);
        if (g < 0) {
            return false;
        }
        E f = m37255f(g);
        if (obj != f && (obj == null || !obj.equals(f))) {
            return false;
        }
        m37260d(g);
        return true;
    }

    /* renamed from: d */
    public void m37260d(int i) {
        Object[] objArr = this.f1842d;
        Object obj = objArr[i];
        Object obj2 = f1839a;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.f1840b = true;
        }
    }

    /* renamed from: a */
    public void m37273a(int i, int i2) {
        int min = Math.min(this.f1843e, i2 + i);
        while (i < min) {
            m37260d(i);
            i++;
        }
    }

    @Nullable
    /* renamed from: c */
    public E m37262c(int i, E e) {
        int g = m37253g(i);
        if (g < 0) {
            return null;
        }
        Object[] objArr = this.f1842d;
        E e2 = (E) objArr[g];
        objArr[g] = e;
        return e2;
    }

    /* renamed from: a */
    public boolean m37271a(int i, E e, E e2) {
        int g = m37253g(i);
        if (g < 0) {
            return false;
        }
        Object obj = this.f1842d[g];
        if (obj != e && (e == null || !e.equals(obj))) {
            return false;
        }
        this.f1842d[g] = e2;
        return true;
    }

    /* renamed from: e */
    private void m37258e() {
        int i = this.f1843e;
        int[] iArr = this.f1841c;
        Object[] objArr = this.f1842d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f1839a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f1840b = false;
        this.f1843e = i2;
    }

    /* renamed from: d */
    public void m37259d(int i, E e) {
        int a = ContainerHelpers.m37349a(this.f1841c, this.f1843e, i);
        if (a >= 0) {
            this.f1842d[a] = e;
            return;
        }
        int i2 = ~a;
        if (i2 < this.f1843e) {
            Object[] objArr = this.f1842d;
            if (objArr[i2] == f1839a) {
                this.f1841c[i2] = i;
                objArr[i2] = e;
                return;
            }
        }
        if (this.f1840b && this.f1843e >= this.f1841c.length) {
            m37258e();
            i2 = ~ContainerHelpers.m37349a(this.f1841c, this.f1843e, i);
        }
        int i3 = this.f1843e;
        if (i3 >= this.f1841c.length) {
            int a2 = ContainerHelpers.m37351a(i3 + 1);
            int[] iArr = new int[a2];
            Object[] objArr2 = new Object[a2];
            int[] iArr2 = this.f1841c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f1842d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f1841c = iArr;
            this.f1842d = objArr2;
        }
        int i4 = this.f1843e;
        if (i4 - i2 != 0) {
            int[] iArr3 = this.f1841c;
            int i5 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i5, i4 - i2);
            Object[] objArr4 = this.f1842d;
            System.arraycopy(objArr4, i2, objArr4, i5, this.f1843e - i2);
        }
        this.f1841c[i2] = i;
        this.f1842d[i2] = e;
        this.f1843e++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m37270a(@NonNull SparseArrayCompat<? extends E> jVar) {
        int b = jVar.m37268b();
        for (int i = 0; i < b; i++) {
            m37259d(jVar.m37257e(i), jVar.m37255f(i));
        }
    }

    @Nullable
    /* renamed from: e */
    public E m37256e(int i, E e) {
        E a = m37274a(i);
        if (a == null) {
            m37259d(i, e);
        }
        return a;
    }

    /* renamed from: b */
    public int m37268b() {
        if (this.f1840b) {
            m37258e();
        }
        return this.f1843e;
    }

    /* renamed from: c */
    public boolean m37264c() {
        return m37268b() == 0;
    }

    /* renamed from: e */
    public int m37257e(int i) {
        if (this.f1840b) {
            m37258e();
        }
        return this.f1841c[i];
    }

    /* renamed from: f */
    public E m37255f(int i) {
        if (this.f1840b) {
            m37258e();
        }
        return (E) this.f1842d[i];
    }

    /* renamed from: f */
    public void m37254f(int i, E e) {
        if (this.f1840b) {
            m37258e();
        }
        this.f1842d[i] = e;
    }

    /* renamed from: g */
    public int m37253g(int i) {
        if (this.f1840b) {
            m37258e();
        }
        return ContainerHelpers.m37349a(this.f1841c, this.f1843e, i);
    }

    /* renamed from: a */
    public int m37269a(E e) {
        if (this.f1840b) {
            m37258e();
        }
        for (int i = 0; i < this.f1843e; i++) {
            if (this.f1842d[i] == e) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: h */
    public boolean m37251h(int i) {
        return m37253g(i) >= 0;
    }

    /* renamed from: b */
    public boolean m37265b(E e) {
        return m37269a((SparseArrayCompat<E>) e) >= 0;
    }

    /* renamed from: d */
    public void m37261d() {
        int i = this.f1843e;
        Object[] objArr = this.f1842d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f1843e = 0;
        this.f1840b = false;
    }

    /* renamed from: g */
    public void m37252g(int i, E e) {
        int i2 = this.f1843e;
        if (i2 == 0 || i > this.f1841c[i2 - 1]) {
            if (this.f1840b && this.f1843e >= this.f1841c.length) {
                m37258e();
            }
            int i3 = this.f1843e;
            if (i3 >= this.f1841c.length) {
                int a = ContainerHelpers.m37351a(i3 + 1);
                int[] iArr = new int[a];
                Object[] objArr = new Object[a];
                int[] iArr2 = this.f1841c;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                Object[] objArr2 = this.f1842d;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f1841c = iArr;
                this.f1842d = objArr;
            }
            this.f1841c[i3] = i;
            this.f1842d[i3] = e;
            this.f1843e = i3 + 1;
            return;
        }
        m37259d(i, e);
    }

    public String toString() {
        if (m37268b() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1843e * 28);
        sb.append('{');
        for (int i = 0; i < this.f1843e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m37257e(i));
            sb.append('=');
            E f = m37255f(i);
            if (f != this) {
                sb.append(f);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
