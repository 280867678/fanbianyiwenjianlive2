package io.reactivex.internal.util;

/* renamed from: io.reactivex.internal.util.k */
/* loaded from: classes3.dex */
public final class C18530k<T> {

    /* renamed from: f */
    private static final int f59003f = -1640531527;

    /* renamed from: a */
    final float f59004a;

    /* renamed from: b */
    int f59005b;

    /* renamed from: c */
    int f59006c;

    /* renamed from: d */
    int f59007d;

    /* renamed from: e */
    T[] f59008e;

    /* renamed from: a */
    static int m16545a(int i) {
        int i2 = i * f59003f;
        return i2 ^ (i2 >>> 16);
    }

    public C18530k() {
        this(16, 0.75f);
    }

    public C18530k(int i) {
        this(i, 0.75f);
    }

    public C18530k(int i, float f) {
        this.f59004a = f;
        int a = C18531l.m16539a(i);
        this.f59005b = a - 1;
        this.f59007d = (int) (f * a);
        this.f59008e = (T[]) new Object[a];
    }

    /* renamed from: a */
    public boolean m16543a(T t) {
        T t2;
        T[] tArr = this.f59008e;
        int i = this.f59005b;
        int a = m16545a(t.hashCode()) & i;
        T t3 = tArr[a];
        if (t3 != null) {
            if (t3.equals(t)) {
                return false;
            }
            do {
                a = (a + 1) & i;
                t2 = tArr[a];
                if (t2 == null) {
                }
            } while (!t2.equals(t));
            return false;
        }
        tArr[a] = t;
        int i2 = this.f59006c + 1;
        this.f59006c = i2;
        if (i2 >= this.f59007d) {
            m16546a();
        }
        return true;
    }

    /* renamed from: b */
    public boolean m16541b(T t) {
        T t2;
        T[] tArr = this.f59008e;
        int i = this.f59005b;
        int a = m16545a(t.hashCode()) & i;
        T t3 = tArr[a];
        if (t3 == null) {
            return false;
        }
        if (t3.equals(t)) {
            return m16544a(a, tArr, i);
        }
        do {
            a = (a + 1) & i;
            t2 = tArr[a];
            if (t2 == null) {
                return false;
            }
        } while (!t2.equals(t));
        return m16544a(a, tArr, i);
    }

    /* renamed from: a */
    boolean m16544a(int i, T[] tArr, int i2) {
        int i3;
        T t;
        this.f59006c--;
        while (true) {
            int i4 = i + 1;
            while (true) {
                i3 = i4 & i2;
                t = tArr[i3];
                if (t == null) {
                    tArr[i] = null;
                    return true;
                }
                int a = m16545a(t.hashCode()) & i2;
                if (i > i3) {
                    if (i >= a && a > i3) {
                        break;
                    }
                    i4 = i3 + 1;
                } else if (i < a && a <= i3) {
                    i4 = i3 + 1;
                }
            }
            tArr[i] = t;
            i = i3;
        }
    }

    /* renamed from: a */
    void m16546a() {
        T[] tArr = this.f59008e;
        int length = tArr.length;
        int i = length << 1;
        int i2 = i - 1;
        T[] tArr2 = (T[]) new Object[i];
        int i3 = this.f59006c;
        while (true) {
            i3--;
            if (i3 != 0) {
                do {
                    length--;
                } while (tArr[length] == null);
                int a = m16545a(tArr[length].hashCode()) & i2;
                if (tArr2[a] != null) {
                    do {
                        a = (a + 1) & i2;
                    } while (tArr2[a] != null);
                }
                tArr2[a] = tArr[length];
            } else {
                this.f59005b = i2;
                this.f59007d = (int) (i * this.f59004a);
                this.f59008e = tArr2;
                return;
            }
        }
    }

    /* renamed from: b */
    public Object[] m16542b() {
        return this.f59008e;
    }

    /* renamed from: c */
    public int m16540c() {
        return this.f59006c;
    }
}
