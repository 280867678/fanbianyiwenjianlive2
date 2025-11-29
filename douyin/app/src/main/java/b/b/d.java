package b.b;

/* compiled from: CircularIntArray.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private int[] f2437a;

    /* renamed from: b  reason: collision with root package name */
    private int f2438b;

    /* renamed from: c  reason: collision with root package name */
    private int f2439c;

    /* renamed from: d  reason: collision with root package name */
    private int f2440d;

    public d() {
        this(8);
    }

    private void h() {
        int[] iArr = this.f2437a;
        int length = iArr.length;
        int i = this.f2438b;
        int i2 = length - i;
        int i3 = length << 1;
        if (i3 >= 0) {
            int[] iArr2 = new int[i3];
            System.arraycopy(iArr, i, iArr2, 0, i2);
            System.arraycopy(this.f2437a, 0, iArr2, i2, this.f2438b);
            this.f2437a = iArr2;
            this.f2438b = 0;
            this.f2439c = length;
            this.f2440d = i3 - 1;
            return;
        }
        throw new RuntimeException("Max array capacity exceeded");
    }

    public void a(int i) {
        this.f2438b = (this.f2438b - 1) & this.f2440d;
        int[] iArr = this.f2437a;
        int i2 = this.f2438b;
        iArr[i2] = i;
        if (i2 == this.f2439c) {
            h();
        }
    }

    public void b(int i) {
        int[] iArr = this.f2437a;
        int i2 = this.f2439c;
        iArr[i2] = i;
        this.f2439c = this.f2440d & (i2 + 1);
        if (this.f2439c == this.f2438b) {
            h();
        }
    }

    public int c() {
        int i = this.f2438b;
        int i2 = this.f2439c;
        if (i != i2) {
            return this.f2437a[(i2 - 1) & this.f2440d];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public void d(int i) {
        if (i > 0) {
            if (i <= g()) {
                this.f2439c = this.f2440d & (this.f2439c - i);
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public int e() {
        int i = this.f2438b;
        if (i != this.f2439c) {
            int i2 = this.f2437a[i];
            this.f2438b = (i + 1) & this.f2440d;
            return i2;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public int f() {
        int i = this.f2438b;
        int i2 = this.f2439c;
        if (i != i2) {
            int i3 = this.f2440d & (i2 - 1);
            int i4 = this.f2437a[i3];
            this.f2439c = i3;
            return i4;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public int g() {
        return (this.f2439c - this.f2438b) & this.f2440d;
    }

    public d(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        } else if (i <= 1073741824) {
            i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
            this.f2440d = i - 1;
            this.f2437a = new int[i];
        } else {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
    }

    public int c(int i) {
        if (i < 0 || i >= g()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.f2437a[this.f2440d & (this.f2438b + i)];
    }

    public boolean d() {
        return this.f2438b == this.f2439c;
    }

    public void a() {
        this.f2439c = this.f2438b;
    }

    public int b() {
        int i = this.f2438b;
        if (i != this.f2439c) {
            return this.f2437a[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public void e(int i) {
        if (i > 0) {
            if (i <= g()) {
                this.f2438b = this.f2440d & (this.f2438b + i);
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }
}
