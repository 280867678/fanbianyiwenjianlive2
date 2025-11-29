package androidx.p013b;

/* renamed from: androidx.b.d */
/* loaded from: classes.dex */
public final class CircularIntArray {

    /* renamed from: a */
    private int[] f1792a;

    /* renamed from: b */
    private int f1793b;

    /* renamed from: c */
    private int f1794c;

    /* renamed from: d */
    private int f1795d;

    /* renamed from: h */
    private void m37352h() {
        int[] iArr = this.f1792a;
        int length = iArr.length;
        int i = this.f1793b;
        int i2 = length - i;
        int i3 = length << 1;
        if (i3 >= 0) {
            int[] iArr2 = new int[i3];
            System.arraycopy(iArr, i, iArr2, 0, i2);
            System.arraycopy(this.f1792a, 0, iArr2, i2, this.f1793b);
            this.f1792a = iArr2;
            this.f1793b = 0;
            this.f1794c = length;
            this.f1795d = i3 - 1;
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
            this.f1795d = i - 1;
            this.f1792a = new int[i];
        } else {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
    }

    /* renamed from: a */
    public void m37363a(int i) {
        this.f1793b = (this.f1793b - 1) & this.f1795d;
        int[] iArr = this.f1792a;
        int i2 = this.f1793b;
        iArr[i2] = i;
        if (i2 == this.f1794c) {
            m37352h();
        }
    }

    /* renamed from: b */
    public void m37361b(int i) {
        int[] iArr = this.f1792a;
        int i2 = this.f1794c;
        iArr[i2] = i;
        this.f1794c = this.f1795d & (i2 + 1);
        if (this.f1794c == this.f1793b) {
            m37352h();
        }
    }

    /* renamed from: a */
    public int m37364a() {
        int i = this.f1793b;
        if (i != this.f1794c) {
            int i2 = this.f1792a[i];
            this.f1793b = (i + 1) & this.f1795d;
            return i2;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: b */
    public int m37362b() {
        int i = this.f1793b;
        int i2 = this.f1794c;
        if (i != i2) {
            int i3 = this.f1795d & (i2 - 1);
            int i4 = this.f1792a[i3];
            this.f1794c = i3;
            return i4;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: c */
    public void m37360c() {
        this.f1794c = this.f1793b;
    }

    /* renamed from: c */
    public void m37359c(int i) {
        if (i > 0) {
            if (i <= m37354f()) {
                this.f1793b = this.f1795d & (this.f1793b + i);
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: d */
    public void m37357d(int i) {
        if (i > 0) {
            if (i <= m37354f()) {
                this.f1794c = this.f1795d & (this.f1794c - i);
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: d */
    public int m37358d() {
        int i = this.f1793b;
        if (i != this.f1794c) {
            return this.f1792a[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: e */
    public int m37356e() {
        int i = this.f1793b;
        int i2 = this.f1794c;
        if (i != i2) {
            return this.f1792a[(i2 - 1) & this.f1795d];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: e */
    public int m37355e(int i) {
        if (i < 0 || i >= m37354f()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.f1792a[this.f1795d & (this.f1793b + i)];
    }

    /* renamed from: f */
    public int m37354f() {
        return (this.f1794c - this.f1793b) & this.f1795d;
    }

    /* renamed from: g */
    public boolean m37353g() {
        return this.f1793b == this.f1794c;
    }
}
