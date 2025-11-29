package p392d.p393a.p400r.p411h;

/* renamed from: d.a.r.h.f */
/* loaded from: classes2.dex */
public final class C7058f<T> {

    /* renamed from: a */
    final float f29011a;

    /* renamed from: b */
    int f29012b;

    /* renamed from: c */
    int f29013c;

    /* renamed from: d */
    int f29014d;

    /* renamed from: e */
    T[] f29015e;

    public C7058f() {
        this(16, 0.75f);
    }

    public C7058f(int i, float f) {
        this.f29011a = f;
        int m2293a = C7059g.m2293a(i);
        this.f29012b = m2293a - 1;
        this.f29014d = (int) (f * m2293a);
        this.f29015e = (T[]) new Object[m2293a];
    }

    /* renamed from: c */
    static int m2297c(int i) {
        int i2 = i * (-1640531527);
        return i2 ^ (i2 >>> 16);
    }

    /* renamed from: a */
    public boolean m2299a(T t) {
        T t2;
        T[] tArr = this.f29015e;
        int i = this.f29012b;
        int m2297c = m2297c(t.hashCode()) & i;
        T t3 = tArr[m2297c];
        if (t3 != null) {
            if (t3.equals(t)) {
                return false;
            }
            do {
                m2297c = (m2297c + 1) & i;
                t2 = tArr[m2297c];
                if (t2 == null) {
                }
            } while (!t2.equals(t));
            return false;
        }
        tArr[m2297c] = t;
        int i2 = this.f29013c + 1;
        this.f29013c = i2;
        if (i2 >= this.f29014d) {
            m2296d();
        }
        return true;
    }

    /* renamed from: b */
    public Object[] m2298b() {
        return this.f29015e;
    }

    /* renamed from: d */
    void m2296d() {
        T[] tArr = this.f29015e;
        int length = tArr.length;
        int i = length << 1;
        int i2 = i - 1;
        T[] tArr2 = (T[]) new Object[i];
        int i3 = this.f29013c;
        while (true) {
            int i4 = i3 - 1;
            if (i3 == 0) {
                this.f29012b = i2;
                this.f29014d = (int) (i * this.f29011a);
                this.f29015e = tArr2;
                return;
            }
            do {
                length--;
            } while (tArr[length] == null);
            int m2297c = m2297c(tArr[length].hashCode()) & i2;
            if (tArr2[m2297c] != null) {
                do {
                    m2297c = (m2297c + 1) & i2;
                } while (tArr2[m2297c] != null);
            }
            tArr2[m2297c] = tArr[length];
            i3 = i4;
        }
    }

    /* renamed from: e */
    public boolean m2295e(T t) {
        T t2;
        T[] tArr = this.f29015e;
        int i = this.f29012b;
        int m2297c = m2297c(t.hashCode()) & i;
        T t3 = tArr[m2297c];
        if (t3 == null) {
            return false;
        }
        if (t3.equals(t)) {
            return m2294f(m2297c, tArr, i);
        }
        do {
            m2297c = (m2297c + 1) & i;
            t2 = tArr[m2297c];
            if (t2 == null) {
                return false;
            }
        } while (!t2.equals(t));
        return m2294f(m2297c, tArr, i);
    }

    /* renamed from: f */
    boolean m2294f(int i, T[] tArr, int i2) {
        int i3;
        T t;
        this.f29013c--;
        while (true) {
            int i4 = i + 1;
            while (true) {
                i3 = i4 & i2;
                t = tArr[i3];
                if (t == null) {
                    tArr[i] = null;
                    return true;
                }
                int m2297c = m2297c(t.hashCode()) & i2;
                if (i > i3) {
                    if (i >= m2297c && m2297c > i3) {
                        break;
                    }
                    i4 = i3 + 1;
                } else if (i < m2297c && m2297c <= i3) {
                    i4 = i3 + 1;
                }
            }
            tArr[i] = t;
            i = i3;
        }
    }
}
