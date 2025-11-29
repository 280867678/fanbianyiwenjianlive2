package androidx.p013b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.b.f */
/* loaded from: classes.dex */
public class LongSparseArray<E> implements Cloneable {

    /* renamed from: a */
    private static final Object f1799a = new Object();

    /* renamed from: b */
    private boolean f1800b;

    /* renamed from: c */
    private long[] f1801c;

    /* renamed from: d */
    private Object[] f1802d;

    /* renamed from: e */
    private int f1803e;

    public LongSparseArray() {
        this(10);
    }

    public LongSparseArray(int i) {
        this.f1800b = false;
        if (i == 0) {
            this.f1801c = ContainerHelpers.f1797b;
            this.f1802d = ContainerHelpers.f1798c;
            return;
        }
        int b = ContainerHelpers.m37347b(i);
        this.f1801c = new long[b];
        this.f1802d = new Object[b];
    }

    /* renamed from: a */
    public LongSparseArray<E> clone() {
        try {
            LongSparseArray<E> fVar = (LongSparseArray) super.clone();
            fVar.f1801c = (long[]) this.f1801c.clone();
            fVar.f1802d = (Object[]) this.f1802d.clone();
            return fVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Nullable
    /* renamed from: a */
    public E m37342a(long j) {
        return m37341a(j, (long) null);
    }

    /* renamed from: a */
    public E m37341a(long j, E e) {
        int a = ContainerHelpers.m37348a(this.f1801c, this.f1803e, j);
        if (a >= 0) {
            Object[] objArr = this.f1802d;
            if (objArr[a] != f1799a) {
                return (E) objArr[a];
            }
        }
        return e;
    }

    @Deprecated
    /* renamed from: b */
    public void m37335b(long j) {
        m37330c(j);
    }

    /* renamed from: c */
    public void m37330c(long j) {
        int a = ContainerHelpers.m37348a(this.f1801c, this.f1803e, j);
        if (a >= 0) {
            Object[] objArr = this.f1802d;
            Object obj = objArr[a];
            Object obj2 = f1799a;
            if (obj != obj2) {
                objArr[a] = obj2;
                this.f1800b = true;
            }
        }
    }

    /* renamed from: b */
    public boolean m37334b(long j, Object obj) {
        int d = m37327d(j);
        if (d < 0) {
            return false;
        }
        E c = m37331c(d);
        if (obj != c && (obj == null || !obj.equals(c))) {
            return false;
        }
        m37344a(d);
        return true;
    }

    /* renamed from: a */
    public void m37344a(int i) {
        Object[] objArr = this.f1802d;
        Object obj = objArr[i];
        Object obj2 = f1799a;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.f1800b = true;
        }
    }

    @Nullable
    /* renamed from: c */
    public E m37329c(long j, E e) {
        int d = m37327d(j);
        if (d < 0) {
            return null;
        }
        Object[] objArr = this.f1802d;
        E e2 = (E) objArr[d];
        objArr[d] = e;
        return e2;
    }

    /* renamed from: a */
    public boolean m37340a(long j, E e, E e2) {
        int d = m37327d(j);
        if (d < 0) {
            return false;
        }
        Object obj = this.f1802d[d];
        if (obj != e && (e == null || !e.equals(obj))) {
            return false;
        }
        this.f1802d[d] = e2;
        return true;
    }

    /* renamed from: e */
    private void m37325e() {
        int i = this.f1803e;
        long[] jArr = this.f1801c;
        Object[] objArr = this.f1802d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f1799a) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f1800b = false;
        this.f1803e = i2;
    }

    /* renamed from: d */
    public void m37326d(long j, E e) {
        int a = ContainerHelpers.m37348a(this.f1801c, this.f1803e, j);
        if (a >= 0) {
            this.f1802d[a] = e;
            return;
        }
        int i = ~a;
        if (i < this.f1803e) {
            Object[] objArr = this.f1802d;
            if (objArr[i] == f1799a) {
                this.f1801c[i] = j;
                objArr[i] = e;
                return;
            }
        }
        if (this.f1800b && this.f1803e >= this.f1801c.length) {
            m37325e();
            i = ~ContainerHelpers.m37348a(this.f1801c, this.f1803e, j);
        }
        int i2 = this.f1803e;
        if (i2 >= this.f1801c.length) {
            int b = ContainerHelpers.m37347b(i2 + 1);
            long[] jArr = new long[b];
            Object[] objArr2 = new Object[b];
            long[] jArr2 = this.f1801c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f1802d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f1801c = jArr;
            this.f1802d = objArr2;
        }
        int i3 = this.f1803e;
        if (i3 - i != 0) {
            long[] jArr3 = this.f1801c;
            int i4 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i4, i3 - i);
            Object[] objArr4 = this.f1802d;
            System.arraycopy(objArr4, i, objArr4, i4, this.f1803e - i);
        }
        this.f1801c[i] = j;
        this.f1802d[i] = e;
        this.f1803e++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m37339a(@NonNull LongSparseArray<? extends E> fVar) {
        int b = fVar.m37337b();
        for (int i = 0; i < b; i++) {
            m37326d(fVar.m37336b(i), fVar.m37331c(i));
        }
    }

    @Nullable
    /* renamed from: e */
    public E m37323e(long j, E e) {
        E a = m37342a(j);
        if (a == null) {
            m37326d(j, e);
        }
        return a;
    }

    /* renamed from: b */
    public int m37337b() {
        if (this.f1800b) {
            m37325e();
        }
        return this.f1803e;
    }

    /* renamed from: c */
    public boolean m37332c() {
        return m37337b() == 0;
    }

    /* renamed from: b */
    public long m37336b(int i) {
        if (this.f1800b) {
            m37325e();
        }
        return this.f1801c[i];
    }

    /* renamed from: c */
    public E m37331c(int i) {
        if (this.f1800b) {
            m37325e();
        }
        return (E) this.f1802d[i];
    }

    /* renamed from: a */
    public void m37343a(int i, E e) {
        if (this.f1800b) {
            m37325e();
        }
        this.f1802d[i] = e;
    }

    /* renamed from: d */
    public int m37327d(long j) {
        if (this.f1800b) {
            m37325e();
        }
        return ContainerHelpers.m37348a(this.f1801c, this.f1803e, j);
    }

    /* renamed from: a */
    public int m37338a(E e) {
        if (this.f1800b) {
            m37325e();
        }
        for (int i = 0; i < this.f1803e; i++) {
            if (this.f1802d[i] == e) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: e */
    public boolean m37324e(long j) {
        return m37327d(j) >= 0;
    }

    /* renamed from: b */
    public boolean m37333b(E e) {
        return m37338a((LongSparseArray<E>) e) >= 0;
    }

    /* renamed from: d */
    public void m37328d() {
        int i = this.f1803e;
        Object[] objArr = this.f1802d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f1803e = 0;
        this.f1800b = false;
    }

    /* renamed from: f */
    public void m37322f(long j, E e) {
        int i = this.f1803e;
        if (i == 0 || j > this.f1801c[i - 1]) {
            if (this.f1800b && this.f1803e >= this.f1801c.length) {
                m37325e();
            }
            int i2 = this.f1803e;
            if (i2 >= this.f1801c.length) {
                int b = ContainerHelpers.m37347b(i2 + 1);
                long[] jArr = new long[b];
                Object[] objArr = new Object[b];
                long[] jArr2 = this.f1801c;
                System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
                Object[] objArr2 = this.f1802d;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f1801c = jArr;
                this.f1802d = objArr;
            }
            this.f1801c[i2] = j;
            this.f1802d[i2] = e;
            this.f1803e = i2 + 1;
            return;
        }
        m37326d(j, e);
    }

    public String toString() {
        if (m37337b() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1803e * 28);
        sb.append('{');
        for (int i = 0; i < this.f1803e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m37336b(i));
            sb.append('=');
            E c = m37331c(i);
            if (c != this) {
                sb.append(c);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
