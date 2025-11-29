package p393d.p394a.p401r.p412h;

/* renamed from: d.a.r.h.f */
/* loaded from: classes2.dex */
public final class C7031f<T> {

    /* renamed from: a */
    final float f26162a;

    /* renamed from: b */
    int f26163b;

    /* renamed from: c */
    int f26164c;

    /* renamed from: d */
    int f26165d;

    /* renamed from: e */
    T[] f26166e;

    public C7031f() {
        this(16, 0.75f);
    }

    public C7031f(int i, float f) {
        this.f26162a = f;
        int m30160a = C7032g.m30160a(i);
        this.f26163b = m30160a - 1;
        this.f26165d = (int) (f * m30160a);
        this.f26166e = (T[]) new Object[m30160a];
    }

    /* renamed from: c */
    static int m30154c(int i) {
        int i2 = i * (-1640531527);
        return i2 ^ (i2 >>> 16);
    }

    /* renamed from: a */
    public boolean mo24748a(T t) {
        T t2;
        T[] tArr = this.f26166e;
        int i = this.f26163b;
        int m30154c = m30154c(t.hashCode()) & i;
        T t3 = tArr[m30154c];
        if (t3 != null) {
            if (t3.equals(t)) {
                return false;
            }
            do {
                m30154c = (m30154c + 1) & i;
                t2 = tArr[m30154c];
                if (t2 == null) {
                }
            } while (!t2.equals(t));
            return false;
        }
        tArr[m30154c] = t;
        int i2 = this.f26164c + 1;
        this.f26164c = i2;
        if (i2 >= this.f26165d) {
            mo24750d();
        }
        return true;
    }

    /* renamed from: b */
    public Object[] mo24749b() {
        return this.f26166e;
    }

    /* renamed from: d */
    void mo24750d() {
        T[] tArr = this.f26166e;
        int length = tArr.length;
        int i = length << 1;
        int i2 = i - 1;
        T[] tArr2 = (T[]) new Object[i];
        int i3 = this.f26164c;
        while (true) {
            int i4 = i3 - 1;
            if (i3 == 0) {
                this.f26163b = i2;
                this.f26165d = (int) (i * this.f26162a);
                this.f26166e = tArr2;
                return;
            }
            do {
                length--;
            } while (tArr[length] == null);
            int m30154c = m30154c(tArr[length].hashCode()) & i2;
            if (tArr2[m30154c] != null) {
                do {
                    m30154c = (m30154c + 1) & i2;
                } while (tArr2[m30154c] != null);
            }
            tArr2[m30154c] = tArr[length];
            i3 = i4;
        }
    }

    /* renamed from: e */
    public boolean mo24751e(T t) {
        T t2;
        T[] tArr = this.f26166e;
        int i = this.f26163b;
        int m30154c = m30154c(t.hashCode()) & i;
        T t3 = tArr[m30154c];
        if (t3 == null) {
            return false;
        }
        if (t3.equals(t)) {
            return mo24752f(m30154c, tArr, i);
        }
        do {
            m30154c = (m30154c + 1) & i;
            t2 = tArr[m30154c];
            if (t2 == null) {
                return false;
            }
        } while (!t2.equals(t));
        return mo24752f(m30154c, tArr, i);
    }

    /* renamed from: f */
    boolean mo24752f(int i, T[] tArr, int i2) {
        int i3;
        T t;
        this.f26164c--;
        while (true) {
            int i4 = i + 1;
            while (true) {
                i3 = i4 & i2;
                t = tArr[i3];
                if (t == null) {
                    tArr[i] = null;
                    return true;
                }
                int m30154c = m30154c(t.hashCode()) & i2;
                if (i > i3) {
                    if (i >= m30154c && m30154c > i3) {
                        break;
                    }
                    i4 = i3 + 1;
                } else if (i < m30154c && m30154c <= i3) {
                    i4 = i3 + 1;
                }
            }
            tArr[i] = t;
            i = i3;
        }
    }
}
