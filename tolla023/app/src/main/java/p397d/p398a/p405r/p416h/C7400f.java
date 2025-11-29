package p397d.p398a.p405r.p416h;

/* renamed from: d.a.r.h.f */
/* loaded from: classes2.dex */
public final class C7400f<T> {

    /* renamed from: a */
    final float f29769a;

    /* renamed from: b */
    int f29770b;

    /* renamed from: c */
    int f29771c;

    /* renamed from: d */
    int f29772d;

    /* renamed from: e */
    T[] f29773e;

    public C7400f() {
        this(16, 0.75f);
    }

    public C7400f(int i, float f) {
        this.f29769a = f;
        int m2422a = C7401g.m2422a(i);
        this.f29770b = m2422a - 1;
        this.f29772d = (int) (f * m2422a);
        this.f29773e = (T[]) new Object[m2422a];
    }

    /* renamed from: c */
    static int m2426c(int i) {
        int i2 = i * (-1640531527);
        return i2 ^ (i2 >>> 16);
    }

    /* renamed from: a */
    public boolean m2428a(T t) {
        T t2;
        T[] tArr = this.f29773e;
        int i = this.f29770b;
        int m2426c = m2426c(t.hashCode()) & i;
        T t3 = tArr[m2426c];
        if (t3 != null) {
            if (t3.equals(t)) {
                return false;
            }
            do {
                m2426c = (m2426c + 1) & i;
                t2 = tArr[m2426c];
                if (t2 == null) {
                }
            } while (!t2.equals(t));
            return false;
        }
        tArr[m2426c] = t;
        int i2 = this.f29771c + 1;
        this.f29771c = i2;
        if (i2 >= this.f29772d) {
            m2425d();
        }
        return true;
    }

    /* renamed from: b */
    public Object[] m2427b() {
        return this.f29773e;
    }

    /* renamed from: d */
    void m2425d() {
        T[] tArr = this.f29773e;
        int length = tArr.length;
        int i = length << 1;
        int i2 = i - 1;
        T[] tArr2 = (T[]) new Object[i];
        int i3 = this.f29771c;
        while (true) {
            int i4 = i3 - 1;
            if (i3 == 0) {
                this.f29770b = i2;
                this.f29772d = (int) (i * this.f29769a);
                this.f29773e = tArr2;
                return;
            }
            do {
                length--;
            } while (tArr[length] == null);
            int m2426c = m2426c(tArr[length].hashCode()) & i2;
            if (tArr2[m2426c] != null) {
                do {
                    m2426c = (m2426c + 1) & i2;
                } while (tArr2[m2426c] != null);
            }
            tArr2[m2426c] = tArr[length];
            i3 = i4;
        }
    }

    /* renamed from: e */
    public boolean m2424e(T t) {
        T t2;
        T[] tArr = this.f29773e;
        int i = this.f29770b;
        int m2426c = m2426c(t.hashCode()) & i;
        T t3 = tArr[m2426c];
        if (t3 == null) {
            return false;
        }
        if (t3.equals(t)) {
            return m2423f(m2426c, tArr, i);
        }
        do {
            m2426c = (m2426c + 1) & i;
            t2 = tArr[m2426c];
            if (t2 == null) {
                return false;
            }
        } while (!t2.equals(t));
        return m2423f(m2426c, tArr, i);
    }

    /* renamed from: f */
    boolean m2423f(int i, T[] tArr, int i2) {
        int i3;
        T t;
        this.f29771c--;
        while (true) {
            int i4 = i + 1;
            while (true) {
                i3 = i4 & i2;
                t = tArr[i3];
                if (t == null) {
                    tArr[i] = null;
                    return true;
                }
                int m2426c = m2426c(t.hashCode()) & i2;
                if (i > i3) {
                    if (i >= m2426c && m2426c > i3) {
                        break;
                    }
                    i4 = i3 + 1;
                } else if (i < m2426c && m2426c <= i3) {
                    i4 = i3 + 1;
                }
            }
            tArr[i] = t;
            i = i3;
        }
    }
}
