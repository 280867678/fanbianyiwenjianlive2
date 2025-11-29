package io.reactivex.internal.util;

/* loaded from: classes2.dex */
public final class OpenHashSet<T> {

    /* renamed from: a */
    public final float f39832a;

    /* renamed from: b */
    public int f39833b;

    /* renamed from: c */
    public int f39834c;

    /* renamed from: d */
    public int f39835d;

    /* renamed from: e */
    public T[] f39836e;

    public OpenHashSet() {
        this(16, 0.75f);
    }

    /* renamed from: a */
    public static int m4646a(int i) {
        int i2 = i * (-1640531527);
        return i2 ^ (i2 >>> 16);
    }

    /* renamed from: a */
    public boolean m4644a(T t) {
        T t2;
        T[] tArr = this.f39836e;
        int i = this.f39833b;
        int a = m4646a(t.hashCode()) & i;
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
        int i2 = this.f39834c + 1;
        this.f39834c = i2;
        if (i2 >= this.f39835d) {
            m4643b();
        }
        return true;
    }

    /* renamed from: b */
    public boolean m4642b(T t) {
        T t2;
        T[] tArr = this.f39836e;
        int i = this.f39833b;
        int a = m4646a(t.hashCode()) & i;
        T t3 = tArr[a];
        if (t3 == null) {
            return false;
        }
        if (t3.equals(t)) {
            return m4645a(a, tArr, i);
        }
        do {
            a = (a + 1) & i;
            t2 = tArr[a];
            if (t2 == null) {
                return false;
            }
        } while (!t2.equals(t));
        return m4645a(a, tArr, i);
    }

    /* renamed from: c */
    public int m4641c() {
        return this.f39834c;
    }

    public OpenHashSet(int i) {
        this(i, 0.75f);
    }

    public OpenHashSet(int i, float f) {
        this.f39832a = f;
        int a = Pow2.m4640a(i);
        this.f39833b = a - 1;
        this.f39835d = (int) (f * a);
        this.f39836e = (T[]) new Object[a];
    }

    /* renamed from: b */
    public void m4643b() {
        T[] tArr = this.f39836e;
        int length = tArr.length;
        int i = length << 1;
        int i2 = i - 1;
        T[] tArr2 = (T[]) new Object[i];
        int i3 = this.f39834c;
        while (true) {
            i3--;
            if (i3 != 0) {
                do {
                    length--;
                } while (tArr[length] == null);
                int a = m4646a(tArr[length].hashCode()) & i2;
                if (tArr2[a] != null) {
                    do {
                        a = (a + 1) & i2;
                    } while (tArr2[a] != null);
                }
                tArr2[a] = tArr[length];
            } else {
                this.f39833b = i2;
                this.f39835d = (int) (i * this.f39832a);
                this.f39836e = tArr2;
                return;
            }
        }
    }

    /* renamed from: a */
    public boolean m4645a(int i, T[] tArr, int i2) {
        int i3;
        T t;
        this.f39834c--;
        while (true) {
            int i4 = i + 1;
            while (true) {
                i3 = i4 & i2;
                t = tArr[i3];
                if (t == null) {
                    tArr[i] = null;
                    return true;
                }
                int a = m4646a(t.hashCode()) & i2;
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
    public Object[] m4647a() {
        return this.f39836e;
    }
}
