package f.a.b0.i;

/* compiled from: OpenHashSet.java */
/* loaded from: classes2.dex */
public final class e<T> {

    /* renamed from: a  reason: collision with root package name */
    public final float f14496a;

    /* renamed from: b  reason: collision with root package name */
    public int f14497b;

    /* renamed from: c  reason: collision with root package name */
    public int f14498c;

    /* renamed from: d  reason: collision with root package name */
    public int f14499d;

    /* renamed from: e  reason: collision with root package name */
    public T[] f14500e;

    public e() {
        this(16, 0.75f);
    }

    public static int a(int i2) {
        int i3 = i2 * (-1640531527);
        return i3 ^ (i3 >>> 16);
    }

    public boolean a(T t) {
        T t2;
        T[] tArr = this.f14500e;
        int i2 = this.f14497b;
        int a2 = a(t.hashCode()) & i2;
        T t3 = tArr[a2];
        if (t3 != null) {
            if (t3.equals(t)) {
                return false;
            }
            do {
                a2 = (a2 + 1) & i2;
                t2 = tArr[a2];
                if (t2 == null) {
                }
            } while (!t2.equals(t));
            return false;
        }
        tArr[a2] = t;
        int i3 = this.f14498c + 1;
        this.f14498c = i3;
        if (i3 >= this.f14499d) {
            b();
        }
        return true;
    }

    public boolean b(T t) {
        T t2;
        T[] tArr = this.f14500e;
        int i2 = this.f14497b;
        int a2 = a(t.hashCode()) & i2;
        T t3 = tArr[a2];
        if (t3 == null) {
            return false;
        }
        if (t3.equals(t)) {
            return a(a2, tArr, i2);
        }
        do {
            a2 = (a2 + 1) & i2;
            t2 = tArr[a2];
            if (t2 == null) {
                return false;
            }
        } while (!t2.equals(t));
        return a(a2, tArr, i2);
    }

    public e(int i2, float f2) {
        this.f14496a = f2;
        int a2 = f.a(i2);
        this.f14497b = a2 - 1;
        this.f14499d = (int) (f2 * a2);
        this.f14500e = (T[]) new Object[a2];
    }

    public void b() {
        T[] tArr = this.f14500e;
        int length = tArr.length;
        int i2 = length << 1;
        int i3 = i2 - 1;
        T[] tArr2 = (T[]) new Object[i2];
        int i4 = this.f14498c;
        while (true) {
            i4--;
            if (i4 != 0) {
                do {
                    length--;
                } while (tArr[length] == null);
                int a2 = a(tArr[length].hashCode()) & i3;
                if (tArr2[a2] != null) {
                    do {
                        a2 = (a2 + 1) & i3;
                    } while (tArr2[a2] != null);
                }
                tArr2[a2] = tArr[length];
            } else {
                this.f14497b = i3;
                this.f14499d = (int) (i2 * this.f14496a);
                this.f14500e = tArr2;
                return;
            }
        }
    }

    public boolean a(int i2, T[] tArr, int i3) {
        int i4;
        T t;
        this.f14498c--;
        while (true) {
            int i5 = i2 + 1;
            while (true) {
                i4 = i5 & i3;
                t = tArr[i4];
                if (t == null) {
                    tArr[i2] = null;
                    return true;
                }
                int a2 = a(t.hashCode()) & i3;
                if (i2 > i4) {
                    if (i2 >= a2 && a2 > i4) {
                        break;
                    }
                    i5 = i4 + 1;
                } else if (i2 < a2 && a2 <= i4) {
                    i5 = i4 + 1;
                }
            }
            tArr[i2] = t;
            i2 = i4;
        }
    }

    public Object[] a() {
        return this.f14500e;
    }
}
