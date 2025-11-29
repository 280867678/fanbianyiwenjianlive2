package b.b;

/* compiled from: CircularArray.java */
/* loaded from: classes.dex */
public final class c<E> {

    /* renamed from: a  reason: collision with root package name */
    private E[] f2433a;

    /* renamed from: b  reason: collision with root package name */
    private int f2434b;

    /* renamed from: c  reason: collision with root package name */
    private int f2435c;

    /* renamed from: d  reason: collision with root package name */
    private int f2436d;

    public c() {
        this(8);
    }

    private void h() {
        E[] eArr = this.f2433a;
        int length = eArr.length;
        int i = this.f2434b;
        int i2 = length - i;
        int i3 = length << 1;
        if (i3 >= 0) {
            E[] eArr2 = (E[]) new Object[i3];
            System.arraycopy(eArr, i, eArr2, 0, i2);
            System.arraycopy(this.f2433a, 0, eArr2, i2, this.f2434b);
            this.f2433a = eArr2;
            this.f2434b = 0;
            this.f2435c = length;
            this.f2436d = i3 - 1;
            return;
        }
        throw new RuntimeException("Max array capacity exceeded");
    }

    public void a(E e) {
        this.f2434b = (this.f2434b - 1) & this.f2436d;
        E[] eArr = this.f2433a;
        int i = this.f2434b;
        eArr[i] = e;
        if (i == this.f2435c) {
            h();
        }
    }

    public void b(E e) {
        E[] eArr = this.f2433a;
        int i = this.f2435c;
        eArr[i] = e;
        this.f2435c = this.f2436d & (i + 1);
        if (this.f2435c == this.f2434b) {
            h();
        }
    }

    public void c(int i) {
        if (i > 0) {
            if (i <= g()) {
                int length = this.f2433a.length;
                int i2 = this.f2434b;
                if (i < length - i2) {
                    length = i2 + i;
                }
                for (int i3 = this.f2434b; i3 < length; i3++) {
                    this.f2433a[i3] = null;
                }
                int i4 = this.f2434b;
                int i5 = length - i4;
                int i6 = i - i5;
                this.f2434b = this.f2436d & (i4 + i5);
                if (i6 > 0) {
                    for (int i7 = 0; i7 < i6; i7++) {
                        this.f2433a[i7] = null;
                    }
                    this.f2434b = i6;
                    return;
                }
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public boolean d() {
        return this.f2434b == this.f2435c;
    }

    public E e() {
        int i = this.f2434b;
        if (i != this.f2435c) {
            E[] eArr = this.f2433a;
            E e = eArr[i];
            eArr[i] = null;
            this.f2434b = (i + 1) & this.f2436d;
            return e;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public E f() {
        int i = this.f2434b;
        int i2 = this.f2435c;
        if (i != i2) {
            int i3 = this.f2436d & (i2 - 1);
            E[] eArr = this.f2433a;
            E e = eArr[i3];
            eArr[i3] = null;
            this.f2435c = i3;
            return e;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public int g() {
        return (this.f2435c - this.f2434b) & this.f2436d;
    }

    public c(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        } else if (i <= 1073741824) {
            i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
            this.f2436d = i - 1;
            this.f2433a = (E[]) new Object[i];
        } else {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
    }

    public void a() {
        c(g());
    }

    public void b(int i) {
        int i2;
        if (i > 0) {
            if (i <= g()) {
                int i3 = 0;
                int i4 = this.f2435c;
                if (i < i4) {
                    i3 = i4 - i;
                }
                int i5 = i3;
                while (true) {
                    i2 = this.f2435c;
                    if (i5 >= i2) {
                        break;
                    }
                    this.f2433a[i5] = null;
                    i5++;
                }
                int i6 = i2 - i3;
                int i7 = i - i6;
                this.f2435c = i2 - i6;
                if (i7 > 0) {
                    this.f2435c = this.f2433a.length;
                    int i8 = this.f2435c - i7;
                    for (int i9 = i8; i9 < this.f2435c; i9++) {
                        this.f2433a[i9] = null;
                    }
                    this.f2435c = i8;
                    return;
                }
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public E a(int i) {
        if (i < 0 || i >= g()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.f2433a[this.f2436d & (this.f2434b + i)];
    }

    public E c() {
        int i = this.f2434b;
        int i2 = this.f2435c;
        if (i != i2) {
            return this.f2433a[(i2 - 1) & this.f2436d];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public E b() {
        int i = this.f2434b;
        if (i != this.f2435c) {
            return this.f2433a[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }
}
