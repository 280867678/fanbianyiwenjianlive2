package androidx.p013b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.b.f */
/* loaded from: classes.dex */
public class LongSparseArray<E> implements Cloneable {

    /* renamed from: a */
    private static final Object f1791a = new Object();

    /* renamed from: b */
    private boolean f1792b;

    /* renamed from: c */
    private long[] f1793c;

    /* renamed from: d */
    private Object[] f1794d;

    /* renamed from: e */
    private int f1795e;

    public LongSparseArray() {
        this(10);
    }

    public LongSparseArray(int i) {
        this.f1792b = false;
        if (i == 0) {
            this.f1793c = ContainerHelpers.f1789b;
            this.f1794d = ContainerHelpers.f1790c;
            return;
        }
        int b = ContainerHelpers.m42269b(i);
        this.f1793c = new long[b];
        this.f1794d = new Object[b];
    }

    /* renamed from: a */
    public LongSparseArray<E> clone() {
        try {
            LongSparseArray<E> fVar = (LongSparseArray) super.clone();
            fVar.f1793c = (long[]) this.f1793c.clone();
            fVar.f1794d = (Object[]) this.f1794d.clone();
            return fVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Nullable
    /* renamed from: a */
    public E m42264a(long j) {
        return m42263a(j, (long) null);
    }

    /* renamed from: a */
    public E m42263a(long j, E e) {
        int a = ContainerHelpers.m42270a(this.f1793c, this.f1795e, j);
        if (a >= 0) {
            Object[] objArr = this.f1794d;
            if (objArr[a] != f1791a) {
                return (E) objArr[a];
            }
        }
        return e;
    }

    @Deprecated
    /* renamed from: b */
    public void m42257b(long j) {
        m42252c(j);
    }

    /* renamed from: c */
    public void m42252c(long j) {
        int a = ContainerHelpers.m42270a(this.f1793c, this.f1795e, j);
        if (a >= 0) {
            Object[] objArr = this.f1794d;
            Object obj = objArr[a];
            Object obj2 = f1791a;
            if (obj != obj2) {
                objArr[a] = obj2;
                this.f1792b = true;
            }
        }
    }

    /* renamed from: b */
    public boolean m42256b(long j, Object obj) {
        int d = m42249d(j);
        if (d < 0) {
            return false;
        }
        E c = m42253c(d);
        if (obj != c && (obj == null || !obj.equals(c))) {
            return false;
        }
        m42266a(d);
        return true;
    }

    /* renamed from: a */
    public void m42266a(int i) {
        Object[] objArr = this.f1794d;
        Object obj = objArr[i];
        Object obj2 = f1791a;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.f1792b = true;
        }
    }

    @Nullable
    /* renamed from: c */
    public E m42251c(long j, E e) {
        int d = m42249d(j);
        if (d < 0) {
            return null;
        }
        Object[] objArr = this.f1794d;
        E e2 = (E) objArr[d];
        objArr[d] = e;
        return e2;
    }

    /* renamed from: a */
    public boolean m42262a(long j, E e, E e2) {
        int d = m42249d(j);
        if (d < 0) {
            return false;
        }
        Object obj = this.f1794d[d];
        if (obj != e && (e == null || !e.equals(obj))) {
            return false;
        }
        this.f1794d[d] = e2;
        return true;
    }

    /* renamed from: e */
    private void m42247e() {
        int i = this.f1795e;
        long[] jArr = this.f1793c;
        Object[] objArr = this.f1794d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f1791a) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f1792b = false;
        this.f1795e = i2;
    }

    /* renamed from: d */
    public void m42248d(long j, E e) {
        int a = ContainerHelpers.m42270a(this.f1793c, this.f1795e, j);
        if (a >= 0) {
            this.f1794d[a] = e;
            return;
        }
        int i = ~a;
        if (i < this.f1795e) {
            Object[] objArr = this.f1794d;
            if (objArr[i] == f1791a) {
                this.f1793c[i] = j;
                objArr[i] = e;
                return;
            }
        }
        if (this.f1792b && this.f1795e >= this.f1793c.length) {
            m42247e();
            i = ~ContainerHelpers.m42270a(this.f1793c, this.f1795e, j);
        }
        int i2 = this.f1795e;
        if (i2 >= this.f1793c.length) {
            int b = ContainerHelpers.m42269b(i2 + 1);
            long[] jArr = new long[b];
            Object[] objArr2 = new Object[b];
            long[] jArr2 = this.f1793c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f1794d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f1793c = jArr;
            this.f1794d = objArr2;
        }
        int i3 = this.f1795e;
        if (i3 - i != 0) {
            long[] jArr3 = this.f1793c;
            int i4 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i4, i3 - i);
            Object[] objArr4 = this.f1794d;
            System.arraycopy(objArr4, i, objArr4, i4, this.f1795e - i);
        }
        this.f1793c[i] = j;
        this.f1794d[i] = e;
        this.f1795e++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m42261a(@NonNull LongSparseArray<? extends E> fVar) {
        int b = fVar.m42259b();
        for (int i = 0; i < b; i++) {
            m42248d(fVar.m42258b(i), fVar.m42253c(i));
        }
    }

    @Nullable
    /* renamed from: e */
    public E m42245e(long j, E e) {
        E a = m42264a(j);
        if (a == null) {
            m42248d(j, e);
        }
        return a;
    }

    /* renamed from: b */
    public int m42259b() {
        if (this.f1792b) {
            m42247e();
        }
        return this.f1795e;
    }

    /* renamed from: c */
    public boolean m42254c() {
        return m42259b() == 0;
    }

    /* renamed from: b */
    public long m42258b(int i) {
        if (this.f1792b) {
            m42247e();
        }
        return this.f1793c[i];
    }

    /* renamed from: c */
    public E m42253c(int i) {
        if (this.f1792b) {
            m42247e();
        }
        return (E) this.f1794d[i];
    }

    /* renamed from: a */
    public void m42265a(int i, E e) {
        if (this.f1792b) {
            m42247e();
        }
        this.f1794d[i] = e;
    }

    /* renamed from: d */
    public int m42249d(long j) {
        if (this.f1792b) {
            m42247e();
        }
        return ContainerHelpers.m42270a(this.f1793c, this.f1795e, j);
    }

    /* renamed from: a */
    public int m42260a(E e) {
        if (this.f1792b) {
            m42247e();
        }
        for (int i = 0; i < this.f1795e; i++) {
            if (this.f1794d[i] == e) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: e */
    public boolean m42246e(long j) {
        return m42249d(j) >= 0;
    }

    /* renamed from: b */
    public boolean m42255b(E e) {
        return m42260a((LongSparseArray<E>) e) >= 0;
    }

    /* renamed from: d */
    public void m42250d() {
        int i = this.f1795e;
        Object[] objArr = this.f1794d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f1795e = 0;
        this.f1792b = false;
    }

    /* renamed from: f */
    public void m42244f(long j, E e) {
        int i = this.f1795e;
        if (i == 0 || j > this.f1793c[i - 1]) {
            if (this.f1792b && this.f1795e >= this.f1793c.length) {
                m42247e();
            }
            int i2 = this.f1795e;
            if (i2 >= this.f1793c.length) {
                int b = ContainerHelpers.m42269b(i2 + 1);
                long[] jArr = new long[b];
                Object[] objArr = new Object[b];
                long[] jArr2 = this.f1793c;
                System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
                Object[] objArr2 = this.f1794d;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f1793c = jArr;
                this.f1794d = objArr;
            }
            this.f1793c[i2] = j;
            this.f1794d[i2] = e;
            this.f1795e = i2 + 1;
            return;
        }
        m42248d(j, e);
    }

    public String toString() {
        if (m42259b() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1795e * 28);
        sb.append('{');
        for (int i = 0; i < this.f1795e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m42258b(i));
            sb.append('=');
            E c = m42253c(i);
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
