package tencent.p300is;

import tencent.p485or.C4209e;

/* renamed from: tencent.is.e */
/* loaded from: classes.dex */
public final class OpenHashSet<T> {

    /* renamed from: a */
    public int f10998a;

    /* renamed from: b */
    public int f10999b;

    /* renamed from: c */
    public int f11000c;

    /* renamed from: d */
    public T[] f11001d;

    public OpenHashSet(int i, float f) {
        int g = C4209e.m5272g(i);
        this.f10998a = g - 1;
        this.f11000c = (int) (f * g);
        this.f11001d = (T[]) new Object[g];
    }

    /* renamed from: b */
    public static int m8067b(int i) {
        int i2 = i * (-1640531527);
        return i2 ^ (i2 >>> 16);
    }

    /* renamed from: a */
    public boolean m8068a(T t) {
        T t2;
        T[] tArr = this.f11001d;
        int i = this.f10998a;
        int b = m8067b(t.hashCode()) & i;
        T t3 = tArr[b];
        if (t3 != null) {
            if (t3.equals(t)) {
                return false;
            }
            do {
                b = (b + 1) & i;
                t2 = tArr[b];
                if (t2 == null) {
                }
            } while (!t2.equals(t));
            return false;
        }
        tArr[b] = t;
        int i2 = this.f10999b + 1;
        this.f10999b = i2;
        if (i2 >= this.f11000c) {
            T[] tArr2 = this.f11001d;
            int length = tArr2.length;
            int i3 = length << 1;
            int i4 = i3 - 1;
            T[] tArr3 = (T[]) new Object[i3];
            while (true) {
                i2--;
                if (i2 == 0) {
                    break;
                }
                do {
                    length--;
                } while (tArr2[length] == null);
                int b2 = m8067b(tArr2[length].hashCode()) & i4;
                if (tArr3[b2] != null) {
                    do {
                        b2 = (b2 + 1) & i4;
                    } while (tArr3[b2] != null);
                }
                tArr3[b2] = tArr2[length];
            }
            this.f10998a = i4;
            this.f11000c = (int) (i3 * 0.75f);
            this.f11001d = tArr3;
        }
        return true;
    }

    /* renamed from: c */
    public boolean m8066c(int i, T[] tArr, int i2) {
        int i3;
        T t;
        this.f10999b--;
        while (true) {
            int i4 = i + 1;
            while (true) {
                i3 = i4 & i2;
                t = tArr[i3];
                if (t == null) {
                    tArr[i] = null;
                    return true;
                }
                int b = m8067b(t.hashCode()) & i2;
                if (i > i3) {
                    if (i >= b && b > i3) {
                        break;
                    }
                    i4 = i3 + 1;
                } else if (i < b && b <= i3) {
                    i4 = i3 + 1;
                }
            }
            tArr[i] = t;
            i = i3;
        }
    }
}
