package androidx.collection;

import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class LongSparseArray<E> implements Cloneable {

    /* renamed from: a */
    public static final Object f1540a = new Object();

    /* renamed from: b */
    public boolean f1541b;

    /* renamed from: c */
    public long[] f1542c;

    /* renamed from: d */
    public Object[] f1543d;

    /* renamed from: e */
    public int f1544e;

    public LongSparseArray() {
        this(10);
    }

    /* renamed from: a */
    public long m41469a(int i) {
        if (this.f1541b) {
            m41463c();
        }
        return this.f1542c[i];
    }

    @Nullable
    /* renamed from: b */
    public E m41465b(long j) {
        return m41464b(j, null);
    }

    /* renamed from: c */
    public final void m41463c() {
        int i = this.f1544e;
        long[] jArr = this.f1542c;
        Object[] objArr = this.f1543d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f1540a) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f1541b = false;
        this.f1544e = i2;
    }

    /* renamed from: d */
    public void m41458d(long j) {
        int a = ContainerHelpers.m41473a(this.f1542c, this.f1544e, j);
        if (a >= 0) {
            Object[] objArr = this.f1543d;
            Object obj = objArr[a];
            Object obj2 = f1540a;
            if (obj != obj2) {
                objArr[a] = obj2;
                this.f1541b = true;
            }
        }
    }

    /* renamed from: e */
    public int m41457e() {
        if (this.f1541b) {
            m41463c();
        }
        return this.f1544e;
    }

    public String toString() {
        if (m41457e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1544e * 28);
        sb.append('{');
        for (int i = 0; i < this.f1544e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m41469a(i));
            sb.append('=');
            E c = m41462c(i);
            if (c != this) {
                sb.append(c);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public LongSparseArray(int i) {
        this.f1541b = false;
        if (i == 0) {
            this.f1542c = ContainerHelpers.f1538b;
            this.f1543d = ContainerHelpers.f1539c;
            return;
        }
        int c = ContainerHelpers.m41471c(i);
        this.f1542c = new long[c];
        this.f1543d = new Object[c];
    }

    /* renamed from: b */
    public E m41464b(long j, E e) {
        int a = ContainerHelpers.m41473a(this.f1542c, this.f1544e, j);
        if (a >= 0) {
            Object[] objArr = this.f1543d;
            if (objArr[a] != f1540a) {
                return (E) objArr[a];
            }
        }
        return e;
    }

    public LongSparseArray<E> clone() {
        try {
            LongSparseArray<E> longSparseArray = (LongSparseArray) super.clone();
            longSparseArray.f1542c = (long[]) this.f1542c.clone();
            longSparseArray.f1543d = (Object[]) this.f1543d.clone();
            return longSparseArray;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    public boolean m41468a(long j) {
        return m41461c(j) >= 0;
    }

    /* renamed from: a */
    public void m41470a() {
        int i = this.f1544e;
        Object[] objArr = this.f1543d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f1544e = 0;
        this.f1541b = false;
    }

    /* renamed from: b */
    public void m41466b(int i) {
        Object[] objArr = this.f1543d;
        Object obj = objArr[i];
        Object obj2 = f1540a;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.f1541b = true;
        }
    }

    /* renamed from: d */
    public boolean m41459d() {
        return m41457e() == 0;
    }

    /* renamed from: a */
    public void m41467a(long j, E e) {
        int i = this.f1544e;
        if (i == 0 || j > this.f1542c[i - 1]) {
            if (this.f1541b && this.f1544e >= this.f1542c.length) {
                m41463c();
            }
            int i2 = this.f1544e;
            if (i2 >= this.f1542c.length) {
                int c = ContainerHelpers.m41471c(i2 + 1);
                long[] jArr = new long[c];
                Object[] objArr = new Object[c];
                long[] jArr2 = this.f1542c;
                System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
                Object[] objArr2 = this.f1543d;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f1542c = jArr;
                this.f1543d = objArr;
            }
            this.f1542c[i2] = j;
            this.f1543d[i2] = e;
            this.f1544e = i2 + 1;
            return;
        }
        m41460c(j, e);
    }

    /* renamed from: c */
    public void m41460c(long j, E e) {
        int a = ContainerHelpers.m41473a(this.f1542c, this.f1544e, j);
        if (a >= 0) {
            this.f1543d[a] = e;
            return;
        }
        int i = ~a;
        if (i < this.f1544e) {
            Object[] objArr = this.f1543d;
            if (objArr[i] == f1540a) {
                this.f1542c[i] = j;
                objArr[i] = e;
                return;
            }
        }
        if (this.f1541b && this.f1544e >= this.f1542c.length) {
            m41463c();
            i = ~ContainerHelpers.m41473a(this.f1542c, this.f1544e, j);
        }
        int i2 = this.f1544e;
        if (i2 >= this.f1542c.length) {
            int c = ContainerHelpers.m41471c(i2 + 1);
            long[] jArr = new long[c];
            Object[] objArr2 = new Object[c];
            long[] jArr2 = this.f1542c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f1543d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f1542c = jArr;
            this.f1543d = objArr2;
        }
        int i3 = this.f1544e;
        if (i3 - i != 0) {
            long[] jArr3 = this.f1542c;
            int i4 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i4, i3 - i);
            Object[] objArr4 = this.f1543d;
            System.arraycopy(objArr4, i, objArr4, i4, this.f1544e - i);
        }
        this.f1542c[i] = j;
        this.f1543d[i] = e;
        this.f1544e++;
    }

    /* renamed from: c */
    public E m41462c(int i) {
        if (this.f1541b) {
            m41463c();
        }
        return (E) this.f1543d[i];
    }

    /* renamed from: c */
    public int m41461c(long j) {
        if (this.f1541b) {
            m41463c();
        }
        return ContainerHelpers.m41473a(this.f1542c, this.f1544e, j);
    }
}
