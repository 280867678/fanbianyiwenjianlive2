package androidx.p013b;

/* renamed from: androidx.b.d */
/* loaded from: classes.dex */
public final class CircularIntArray {

    /* renamed from: a */
    private int[] f1784a;

    /* renamed from: b */
    private int f1785b;

    /* renamed from: c */
    private int f1786c;

    /* renamed from: d */
    private int f1787d;

    /* renamed from: h */
    private void m42274h() {
        int[] iArr = this.f1784a;
        int length = iArr.length;
        int i = this.f1785b;
        int i2 = length - i;
        int i3 = length << 1;
        if (i3 >= 0) {
            int[] iArr2 = new int[i3];
            System.arraycopy(iArr, i, iArr2, 0, i2);
            System.arraycopy(this.f1784a, 0, iArr2, i2, this.f1785b);
            this.f1784a = iArr2;
            this.f1785b = 0;
            this.f1786c = length;
            this.f1787d = i3 - 1;
            return;
        }
        throw new RuntimeException("Max array capacity exceeded");
    }

    public CircularIntArray() {
        this(8);
    }

    public CircularIntArray(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        } else if (i <= 1073741824) {
            i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
            this.f1787d = i - 1;
            this.f1784a = new int[i];
        } else {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
    }

    /* renamed from: a */
    public void m42285a(int i) {
        this.f1785b = (this.f1785b - 1) & this.f1787d;
        int[] iArr = this.f1784a;
        int i2 = this.f1785b;
        iArr[i2] = i;
        if (i2 == this.f1786c) {
            m42274h();
        }
    }

    /* renamed from: b */
    public void m42283b(int i) {
        int[] iArr = this.f1784a;
        int i2 = this.f1786c;
        iArr[i2] = i;
        this.f1786c = this.f1787d & (i2 + 1);
        if (this.f1786c == this.f1785b) {
            m42274h();
        }
    }

    /* renamed from: a */
    public int m42286a() {
        int i = this.f1785b;
        if (i != this.f1786c) {
            int i2 = this.f1784a[i];
            this.f1785b = (i + 1) & this.f1787d;
            return i2;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: b */
    public int m42284b() {
        int i = this.f1785b;
        int i2 = this.f1786c;
        if (i != i2) {
            int i3 = this.f1787d & (i2 - 1);
            int i4 = this.f1784a[i3];
            this.f1786c = i3;
            return i4;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: c */
    public void m42282c() {
        this.f1786c = this.f1785b;
    }

    /* renamed from: c */
    public void m42281c(int i) {
        if (i > 0) {
            if (i <= m42276f()) {
                this.f1785b = this.f1787d & (this.f1785b + i);
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: d */
    public void m42279d(int i) {
        if (i > 0) {
            if (i <= m42276f()) {
                this.f1786c = this.f1787d & (this.f1786c - i);
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: d */
    public int m42280d() {
        int i = this.f1785b;
        if (i != this.f1786c) {
            return this.f1784a[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: e */
    public int m42278e() {
        int i = this.f1785b;
        int i2 = this.f1786c;
        if (i != i2) {
            return this.f1784a[(i2 - 1) & this.f1787d];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: e */
    public int m42277e(int i) {
        if (i < 0 || i >= m42276f()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.f1784a[this.f1787d & (this.f1785b + i)];
    }

    /* renamed from: f */
    public int m42276f() {
        return (this.f1786c - this.f1785b) & this.f1787d;
    }

    /* renamed from: g */
    public boolean m42275g() {
        return this.f1785b == this.f1786c;
    }
}
