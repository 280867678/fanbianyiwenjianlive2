package a.b.v.l;

/* compiled from: CircularArray.java */
/* loaded from: classes.dex */
public final class d<E> {

    /* renamed from: a  reason: collision with root package name */
    private E[] f593a;

    /* renamed from: b  reason: collision with root package name */
    private int f594b;

    /* renamed from: c  reason: collision with root package name */
    private int f595c;

    /* renamed from: d  reason: collision with root package name */
    private int f596d;

    public d() {
        this(8);
    }

    private void h() {
        E[] eArr = this.f593a;
        int length = eArr.length;
        int i2 = this.f594b;
        int i3 = length - i2;
        int i4 = length << 1;
        if (i4 >= 0) {
            E[] eArr2 = (E[]) new Object[i4];
            System.arraycopy(eArr, i2, eArr2, 0, i3);
            System.arraycopy(this.f593a, 0, eArr2, i3, this.f594b);
            this.f593a = eArr2;
            this.f594b = 0;
            this.f595c = length;
            this.f596d = i4 - 1;
            return;
        }
        throw new RuntimeException("Max array capacity exceeded");
    }

    public void a(E e2) {
        this.f594b = (this.f594b - 1) & this.f596d;
        E[] eArr = this.f593a;
        int i2 = this.f594b;
        eArr[i2] = e2;
        if (i2 == this.f595c) {
            h();
        }
    }

    public void b(E e2) {
        E[] eArr = this.f593a;
        int i2 = this.f595c;
        eArr[i2] = e2;
        this.f595c = this.f596d & (i2 + 1);
        if (this.f595c == this.f594b) {
            h();
        }
    }

    public void c(int i2) {
        if (i2 > 0) {
            if (i2 <= g()) {
                int length = this.f593a.length;
                int i3 = this.f594b;
                if (i2 < length - i3) {
                    length = i3 + i2;
                }
                for (int i4 = this.f594b; i4 < length; i4++) {
                    this.f593a[i4] = null;
                }
                int i5 = this.f594b;
                int i6 = length - i5;
                int i7 = i2 - i6;
                this.f594b = this.f596d & (i5 + i6);
                if (i7 > 0) {
                    for (int i8 = 0; i8 < i7; i8++) {
                        this.f593a[i8] = null;
                    }
                    this.f594b = i7;
                    return;
                }
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public boolean d() {
        return this.f594b == this.f595c;
    }

    public E e() {
        int i2 = this.f594b;
        if (i2 != this.f595c) {
            E[] eArr = this.f593a;
            E e2 = eArr[i2];
            eArr[i2] = null;
            this.f594b = (i2 + 1) & this.f596d;
            return e2;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public E f() {
        int i2 = this.f594b;
        int i3 = this.f595c;
        if (i2 != i3) {
            int i4 = this.f596d & (i3 - 1);
            E[] eArr = this.f593a;
            E e2 = eArr[i4];
            eArr[i4] = null;
            this.f595c = i4;
            return e2;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public int g() {
        return (this.f595c - this.f594b) & this.f596d;
    }

    public d(int i2) {
        if (i2 < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        } else if (i2 <= 1073741824) {
            i2 = Integer.bitCount(i2) != 1 ? Integer.highestOneBit(i2 - 1) << 1 : i2;
            this.f596d = i2 - 1;
            this.f593a = (E[]) new Object[i2];
        } else {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
    }

    public void a() {
        c(g());
    }

    public void b(int i2) {
        int i3;
        if (i2 > 0) {
            if (i2 <= g()) {
                int i4 = 0;
                int i5 = this.f595c;
                if (i2 < i5) {
                    i4 = i5 - i2;
                }
                int i6 = i4;
                while (true) {
                    i3 = this.f595c;
                    if (i6 >= i3) {
                        break;
                    }
                    this.f593a[i6] = null;
                    i6++;
                }
                int i7 = i3 - i4;
                int i8 = i2 - i7;
                this.f595c = i3 - i7;
                if (i8 > 0) {
                    this.f595c = this.f593a.length;
                    int i9 = this.f595c - i8;
                    for (int i10 = i9; i10 < this.f595c; i10++) {
                        this.f593a[i10] = null;
                    }
                    this.f595c = i9;
                    return;
                }
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public E a(int i2) {
        if (i2 < 0 || i2 >= g()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.f593a[this.f596d & (this.f594b + i2)];
    }

    public E c() {
        int i2 = this.f594b;
        int i3 = this.f595c;
        if (i2 != i3) {
            return this.f593a[(i3 - 1) & this.f596d];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public E b() {
        int i2 = this.f594b;
        if (i2 != this.f595c) {
            return this.f593a[i2];
        }
        throw new ArrayIndexOutOfBoundsException();
    }
}
