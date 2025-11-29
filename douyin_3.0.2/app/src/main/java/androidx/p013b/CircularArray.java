package androidx.p013b;

/* renamed from: androidx.b.c */
/* loaded from: classes.dex */
public final class CircularArray<E> {

    /* renamed from: a */
    private E[] f1788a;

    /* renamed from: b */
    private int f1789b;

    /* renamed from: c */
    private int f1790c;

    /* renamed from: d */
    private int f1791d;

    /* renamed from: h */
    private void m37365h() {
        E[] eArr = this.f1788a;
        int length = eArr.length;
        int i = this.f1789b;
        int i2 = length - i;
        int i3 = length << 1;
        if (i3 >= 0) {
            Object[] objArr = new Object[i3];
            System.arraycopy(eArr, i, objArr, 0, i2);
            System.arraycopy(this.f1788a, 0, objArr, i2, this.f1789b);
            this.f1788a = (E[]) objArr;
            this.f1789b = 0;
            this.f1790c = length;
            this.f1791d = i3 - 1;
            return;
        }
        throw new RuntimeException("Max array capacity exceeded");
    }

    public CircularArray() {
        this(8);
    }

    public CircularArray(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        } else if (i <= 1073741824) {
            i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
            this.f1791d = i - 1;
            this.f1788a = (E[]) new Object[i];
        } else {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
    }

    /* renamed from: a */
    public void m37375a(E e) {
        this.f1789b = (this.f1789b - 1) & this.f1791d;
        E[] eArr = this.f1788a;
        int i = this.f1789b;
        eArr[i] = e;
        if (i == this.f1790c) {
            m37365h();
        }
    }

    /* renamed from: b */
    public void m37372b(E e) {
        E[] eArr = this.f1788a;
        int i = this.f1790c;
        eArr[i] = e;
        this.f1790c = this.f1791d & (i + 1);
        if (this.f1790c == this.f1789b) {
            m37365h();
        }
    }

    /* renamed from: a */
    public E m37377a() {
        int i = this.f1789b;
        if (i != this.f1790c) {
            E[] eArr = this.f1788a;
            E e = eArr[i];
            eArr[i] = null;
            this.f1789b = (i + 1) & this.f1791d;
            return e;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: b */
    public E m37374b() {
        int i = this.f1789b;
        int i2 = this.f1790c;
        if (i != i2) {
            int i3 = this.f1791d & (i2 - 1);
            E[] eArr = this.f1788a;
            E e = eArr[i3];
            eArr[i3] = null;
            this.f1790c = i3;
            return e;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: c */
    public void m37371c() {
        m37376a(m37367f());
    }

    /* renamed from: a */
    public void m37376a(int i) {
        if (i > 0) {
            if (i <= m37367f()) {
                int length = this.f1788a.length;
                int i2 = this.f1789b;
                if (i < length - i2) {
                    length = i2 + i;
                }
                for (int i3 = this.f1789b; i3 < length; i3++) {
                    this.f1788a[i3] = null;
                }
                int i4 = this.f1789b;
                int i5 = length - i4;
                int i6 = i - i5;
                this.f1789b = this.f1791d & (i4 + i5);
                if (i6 > 0) {
                    for (int i7 = 0; i7 < i6; i7++) {
                        this.f1788a[i7] = null;
                    }
                    this.f1789b = i6;
                    return;
                }
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: b */
    public void m37373b(int i) {
        int i2;
        if (i > 0) {
            if (i <= m37367f()) {
                int i3 = 0;
                int i4 = this.f1790c;
                if (i < i4) {
                    i3 = i4 - i;
                }
                int i5 = i3;
                while (true) {
                    i2 = this.f1790c;
                    if (i5 >= i2) {
                        break;
                    }
                    this.f1788a[i5] = null;
                    i5++;
                }
                int i6 = i2 - i3;
                int i7 = i - i6;
                this.f1790c = i2 - i6;
                if (i7 > 0) {
                    this.f1790c = this.f1788a.length;
                    int i8 = this.f1790c - i7;
                    for (int i9 = i8; i9 < this.f1790c; i9++) {
                        this.f1788a[i9] = null;
                    }
                    this.f1790c = i8;
                    return;
                }
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: d */
    public E m37369d() {
        int i = this.f1789b;
        if (i != this.f1790c) {
            return this.f1788a[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: e */
    public E m37368e() {
        int i = this.f1789b;
        int i2 = this.f1790c;
        if (i != i2) {
            return this.f1788a[(i2 - 1) & this.f1791d];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: c */
    public E m37370c(int i) {
        if (i < 0 || i >= m37367f()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.f1788a[this.f1791d & (this.f1789b + i)];
    }

    /* renamed from: f */
    public int m37367f() {
        return (this.f1790c - this.f1789b) & this.f1791d;
    }

    /* renamed from: g */
    public boolean m37366g() {
        return this.f1789b == this.f1790c;
    }
}
