package androidx.p013b;

/* renamed from: androidx.b.c */
/* loaded from: classes.dex */
public final class CircularArray<E> {

    /* renamed from: a */
    private E[] f1780a;

    /* renamed from: b */
    private int f1781b;

    /* renamed from: c */
    private int f1782c;

    /* renamed from: d */
    private int f1783d;

    /* renamed from: h */
    private void m42287h() {
        E[] eArr = this.f1780a;
        int length = eArr.length;
        int i = this.f1781b;
        int i2 = length - i;
        int i3 = length << 1;
        if (i3 >= 0) {
            Object[] objArr = new Object[i3];
            System.arraycopy(eArr, i, objArr, 0, i2);
            System.arraycopy(this.f1780a, 0, objArr, i2, this.f1781b);
            this.f1780a = (E[]) objArr;
            this.f1781b = 0;
            this.f1782c = length;
            this.f1783d = i3 - 1;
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
            this.f1783d = i - 1;
            this.f1780a = (E[]) new Object[i];
        } else {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
    }

    /* renamed from: a */
    public void m42297a(E e) {
        this.f1781b = (this.f1781b - 1) & this.f1783d;
        E[] eArr = this.f1780a;
        int i = this.f1781b;
        eArr[i] = e;
        if (i == this.f1782c) {
            m42287h();
        }
    }

    /* renamed from: b */
    public void m42294b(E e) {
        E[] eArr = this.f1780a;
        int i = this.f1782c;
        eArr[i] = e;
        this.f1782c = this.f1783d & (i + 1);
        if (this.f1782c == this.f1781b) {
            m42287h();
        }
    }

    /* renamed from: a */
    public E m42299a() {
        int i = this.f1781b;
        if (i != this.f1782c) {
            E[] eArr = this.f1780a;
            E e = eArr[i];
            eArr[i] = null;
            this.f1781b = (i + 1) & this.f1783d;
            return e;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: b */
    public E m42296b() {
        int i = this.f1781b;
        int i2 = this.f1782c;
        if (i != i2) {
            int i3 = this.f1783d & (i2 - 1);
            E[] eArr = this.f1780a;
            E e = eArr[i3];
            eArr[i3] = null;
            this.f1782c = i3;
            return e;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: c */
    public void m42293c() {
        m42298a(m42289f());
    }

    /* renamed from: a */
    public void m42298a(int i) {
        if (i > 0) {
            if (i <= m42289f()) {
                int length = this.f1780a.length;
                int i2 = this.f1781b;
                if (i < length - i2) {
                    length = i2 + i;
                }
                for (int i3 = this.f1781b; i3 < length; i3++) {
                    this.f1780a[i3] = null;
                }
                int i4 = this.f1781b;
                int i5 = length - i4;
                int i6 = i - i5;
                this.f1781b = this.f1783d & (i4 + i5);
                if (i6 > 0) {
                    for (int i7 = 0; i7 < i6; i7++) {
                        this.f1780a[i7] = null;
                    }
                    this.f1781b = i6;
                    return;
                }
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: b */
    public void m42295b(int i) {
        int i2;
        if (i > 0) {
            if (i <= m42289f()) {
                int i3 = 0;
                int i4 = this.f1782c;
                if (i < i4) {
                    i3 = i4 - i;
                }
                int i5 = i3;
                while (true) {
                    i2 = this.f1782c;
                    if (i5 >= i2) {
                        break;
                    }
                    this.f1780a[i5] = null;
                    i5++;
                }
                int i6 = i2 - i3;
                int i7 = i - i6;
                this.f1782c = i2 - i6;
                if (i7 > 0) {
                    this.f1782c = this.f1780a.length;
                    int i8 = this.f1782c - i7;
                    for (int i9 = i8; i9 < this.f1782c; i9++) {
                        this.f1780a[i9] = null;
                    }
                    this.f1782c = i8;
                    return;
                }
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: d */
    public E m42291d() {
        int i = this.f1781b;
        if (i != this.f1782c) {
            return this.f1780a[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: e */
    public E m42290e() {
        int i = this.f1781b;
        int i2 = this.f1782c;
        if (i != i2) {
            return this.f1780a[(i2 - 1) & this.f1783d];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: c */
    public E m42292c(int i) {
        if (i < 0 || i >= m42289f()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.f1780a[this.f1783d & (this.f1781b + i)];
    }

    /* renamed from: f */
    public int m42289f() {
        return (this.f1782c - this.f1781b) & this.f1783d;
    }

    /* renamed from: g */
    public boolean m42288g() {
        return this.f1781b == this.f1782c;
    }
}
