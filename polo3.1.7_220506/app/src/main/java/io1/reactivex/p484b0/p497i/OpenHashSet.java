package io1.reactivex.p484b0.p497i;

/* renamed from: f.a.b0.i.e */
/* loaded from: classes2.dex */
public final class OpenHashSet<T> {

    /* renamed from: a */
    public final float f20765a;

    /* renamed from: b */
    public int f20766b;

    /* renamed from: c */
    public int f20767c;

    /* renamed from: d */
    public int f20768d;

    /* renamed from: e */
    public T[] f20769e;

    public OpenHashSet() {
        this(16, 0.75f);
    }

    /* renamed from: a */
    public static int m614a(int i) {
        int i2 = i * (-1640531527);
        return i2 ^ (i2 >>> 16);
    }

    /* renamed from: a */
    public boolean m612a(T t) {
        T t2;
        T[] tArr = this.f20769e;
        int i = this.f20766b;
        int a = m614a(t.hashCode()) & i;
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
        int i2 = this.f20767c + 1;
        this.f20767c = i2;
        if (i2 >= this.f20768d) {
            m611b();
        }
        return true;
    }

    /* renamed from: b */
    public boolean m610b(T t) {
        T t2;
        T[] tArr = this.f20769e;
        int i = this.f20766b;
        int a = m614a(t.hashCode()) & i;
        T t3 = tArr[a];
        if (t3 == null) {
            return false;
        }
        if (t3.equals(t)) {
            return m613a(a, tArr, i);
        }
        do {
            a = (a + 1) & i;
            t2 = tArr[a];
            if (t2 == null) {
                return false;
            }
        } while (!t2.equals(t));
        return m613a(a, tArr, i);
    }

    public OpenHashSet(int i, float f) {
        this.f20765a = f;
        int a = Pow2.m609a(i);
        this.f20766b = a - 1;
        this.f20768d = (int) (f * a);
        this.f20769e = (T[]) new Object[a];
    }

    /* renamed from: b */
    public void m611b() {
        T[] tArr = this.f20769e;
        int length = tArr.length;
        int i = length << 1;
        int i2 = i - 1;
        T[] tArr2 = (T[]) new Object[i];
        int i3 = this.f20767c;
        while (true) {
            i3--;
            if (i3 != 0) {
                do {
                    length--;
                } while (tArr[length] == null);
                int a = m614a(tArr[length].hashCode()) & i2;
                if (tArr2[a] != null) {
                    do {
                        a = (a + 1) & i2;
                    } while (tArr2[a] != null);
                }
                tArr2[a] = tArr[length];
            } else {
                this.f20766b = i2;
                this.f20768d = (int) (i * this.f20765a);
                this.f20769e = tArr2;
                return;
            }
        }
    }

    /* renamed from: a */
    public boolean m613a(int i, T[] tArr, int i2) {
        int i3;
        T t;
        this.f20767c--;
        while (true) {
            int i4 = i + 1;
            while (true) {
                i3 = i4 & i2;
                t = tArr[i3];
                if (t == null) {
                    tArr[i] = null;
                    return true;
                }
                int a = m614a(t.hashCode()) & i2;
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
    public Object[] m615a() {
        return this.f20769e;
    }
}
