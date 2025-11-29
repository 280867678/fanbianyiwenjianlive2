package androidx.p013b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.b.j */
/* loaded from: classes.dex */
public class SparseArrayCompat<E> implements Cloneable {

    /* renamed from: a */
    private static final Object f1831a = new Object();

    /* renamed from: b */
    private boolean f1832b;

    /* renamed from: c */
    private int[] f1833c;

    /* renamed from: d */
    private Object[] f1834d;

    /* renamed from: e */
    private int f1835e;

    public SparseArrayCompat() {
        this(10);
    }

    public SparseArrayCompat(int i) {
        this.f1832b = false;
        if (i == 0) {
            this.f1833c = ContainerHelpers.f1788a;
            this.f1834d = ContainerHelpers.f1790c;
            return;
        }
        int a = ContainerHelpers.m42273a(i);
        this.f1833c = new int[a];
        this.f1834d = new Object[a];
    }

    /* renamed from: a */
    public SparseArrayCompat<E> clone() {
        try {
            SparseArrayCompat<E> jVar = (SparseArrayCompat) super.clone();
            jVar.f1833c = (int[]) this.f1833c.clone();
            jVar.f1834d = (Object[]) this.f1834d.clone();
            return jVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Nullable
    /* renamed from: a */
    public E m42196a(int i) {
        return m42194a(i, (int) null);
    }

    /* renamed from: a */
    public E m42194a(int i, E e) {
        int a = ContainerHelpers.m42271a(this.f1833c, this.f1835e, i);
        if (a >= 0) {
            Object[] objArr = this.f1834d;
            if (objArr[a] != f1831a) {
                return (E) objArr[a];
            }
        }
        return e;
    }

    @Deprecated
    /* renamed from: b */
    public void m42189b(int i) {
        m42185c(i);
    }

    /* renamed from: c */
    public void m42185c(int i) {
        int a = ContainerHelpers.m42271a(this.f1833c, this.f1835e, i);
        if (a >= 0) {
            Object[] objArr = this.f1834d;
            Object obj = objArr[a];
            Object obj2 = f1831a;
            if (obj != obj2) {
                objArr[a] = obj2;
                this.f1832b = true;
            }
        }
    }

    /* renamed from: b */
    public boolean m42188b(int i, Object obj) {
        int g = m42175g(i);
        if (g < 0) {
            return false;
        }
        E f = m42177f(g);
        if (obj != f && (obj == null || !obj.equals(f))) {
            return false;
        }
        m42182d(g);
        return true;
    }

    /* renamed from: d */
    public void m42182d(int i) {
        Object[] objArr = this.f1834d;
        Object obj = objArr[i];
        Object obj2 = f1831a;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.f1832b = true;
        }
    }

    /* renamed from: a */
    public void m42195a(int i, int i2) {
        int min = Math.min(this.f1835e, i2 + i);
        while (i < min) {
            m42182d(i);
            i++;
        }
    }

    @Nullable
    /* renamed from: c */
    public E m42184c(int i, E e) {
        int g = m42175g(i);
        if (g < 0) {
            return null;
        }
        Object[] objArr = this.f1834d;
        E e2 = (E) objArr[g];
        objArr[g] = e;
        return e2;
    }

    /* renamed from: a */
    public boolean m42193a(int i, E e, E e2) {
        int g = m42175g(i);
        if (g < 0) {
            return false;
        }
        Object obj = this.f1834d[g];
        if (obj != e && (e == null || !e.equals(obj))) {
            return false;
        }
        this.f1834d[g] = e2;
        return true;
    }

    /* renamed from: e */
    private void m42180e() {
        int i = this.f1835e;
        int[] iArr = this.f1833c;
        Object[] objArr = this.f1834d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f1831a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f1832b = false;
        this.f1835e = i2;
    }

    /* renamed from: d */
    public void m42181d(int i, E e) {
        int a = ContainerHelpers.m42271a(this.f1833c, this.f1835e, i);
        if (a >= 0) {
            this.f1834d[a] = e;
            return;
        }
        int i2 = ~a;
        if (i2 < this.f1835e) {
            Object[] objArr = this.f1834d;
            if (objArr[i2] == f1831a) {
                this.f1833c[i2] = i;
                objArr[i2] = e;
                return;
            }
        }
        if (this.f1832b && this.f1835e >= this.f1833c.length) {
            m42180e();
            i2 = ~ContainerHelpers.m42271a(this.f1833c, this.f1835e, i);
        }
        int i3 = this.f1835e;
        if (i3 >= this.f1833c.length) {
            int a2 = ContainerHelpers.m42273a(i3 + 1);
            int[] iArr = new int[a2];
            Object[] objArr2 = new Object[a2];
            int[] iArr2 = this.f1833c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f1834d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f1833c = iArr;
            this.f1834d = objArr2;
        }
        int i4 = this.f1835e;
        if (i4 - i2 != 0) {
            int[] iArr3 = this.f1833c;
            int i5 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i5, i4 - i2);
            Object[] objArr4 = this.f1834d;
            System.arraycopy(objArr4, i2, objArr4, i5, this.f1835e - i2);
        }
        this.f1833c[i2] = i;
        this.f1834d[i2] = e;
        this.f1835e++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m42192a(@NonNull SparseArrayCompat<? extends E> jVar) {
        int b = jVar.m42190b();
        for (int i = 0; i < b; i++) {
            m42181d(jVar.m42179e(i), jVar.m42177f(i));
        }
    }

    @Nullable
    /* renamed from: e */
    public E m42178e(int i, E e) {
        E a = m42196a(i);
        if (a == null) {
            m42181d(i, e);
        }
        return a;
    }

    /* renamed from: b */
    public int m42190b() {
        if (this.f1832b) {
            m42180e();
        }
        return this.f1835e;
    }

    /* renamed from: c */
    public boolean m42186c() {
        return m42190b() == 0;
    }

    /* renamed from: e */
    public int m42179e(int i) {
        if (this.f1832b) {
            m42180e();
        }
        return this.f1833c[i];
    }

    /* renamed from: f */
    public E m42177f(int i) {
        if (this.f1832b) {
            m42180e();
        }
        return (E) this.f1834d[i];
    }

    /* renamed from: f */
    public void m42176f(int i, E e) {
        if (this.f1832b) {
            m42180e();
        }
        this.f1834d[i] = e;
    }

    /* renamed from: g */
    public int m42175g(int i) {
        if (this.f1832b) {
            m42180e();
        }
        return ContainerHelpers.m42271a(this.f1833c, this.f1835e, i);
    }

    /* renamed from: a */
    public int m42191a(E e) {
        if (this.f1832b) {
            m42180e();
        }
        for (int i = 0; i < this.f1835e; i++) {
            if (this.f1834d[i] == e) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: h */
    public boolean m42173h(int i) {
        return m42175g(i) >= 0;
    }

    /* renamed from: b */
    public boolean m42187b(E e) {
        return m42191a((SparseArrayCompat<E>) e) >= 0;
    }

    /* renamed from: d */
    public void m42183d() {
        int i = this.f1835e;
        Object[] objArr = this.f1834d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f1835e = 0;
        this.f1832b = false;
    }

    /* renamed from: g */
    public void m42174g(int i, E e) {
        int i2 = this.f1835e;
        if (i2 == 0 || i > this.f1833c[i2 - 1]) {
            if (this.f1832b && this.f1835e >= this.f1833c.length) {
                m42180e();
            }
            int i3 = this.f1835e;
            if (i3 >= this.f1833c.length) {
                int a = ContainerHelpers.m42273a(i3 + 1);
                int[] iArr = new int[a];
                Object[] objArr = new Object[a];
                int[] iArr2 = this.f1833c;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                Object[] objArr2 = this.f1834d;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f1833c = iArr;
                this.f1834d = objArr;
            }
            this.f1833c[i3] = i;
            this.f1834d[i3] = e;
            this.f1835e = i3 + 1;
            return;
        }
        m42181d(i, e);
    }

    public String toString() {
        if (m42190b() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1835e * 28);
        sb.append('{');
        for (int i = 0; i < this.f1835e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m42179e(i));
            sb.append('=');
            E f = m42177f(i);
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
