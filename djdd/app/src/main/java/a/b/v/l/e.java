package a.b.v.l;

/* compiled from: CircularIntArray.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private int[] f597a;

    /* renamed from: b  reason: collision with root package name */
    private int f598b;

    /* renamed from: c  reason: collision with root package name */
    private int f599c;

    /* renamed from: d  reason: collision with root package name */
    private int f600d;

    public e() {
        this(8);
    }

    private void h() {
        int[] iArr = this.f597a;
        int length = iArr.length;
        int i2 = this.f598b;
        int i3 = length - i2;
        int i4 = length << 1;
        if (i4 >= 0) {
            int[] iArr2 = new int[i4];
            System.arraycopy(iArr, i2, iArr2, 0, i3);
            System.arraycopy(this.f597a, 0, iArr2, i3, this.f598b);
            this.f597a = iArr2;
            this.f598b = 0;
            this.f599c = length;
            this.f600d = i4 - 1;
            return;
        }
        throw new RuntimeException("Max array capacity exceeded");
    }

    public void a(int i2) {
        this.f598b = (this.f598b - 1) & this.f600d;
        int[] iArr = this.f597a;
        int i3 = this.f598b;
        iArr[i3] = i2;
        if (i3 == this.f599c) {
            h();
        }
    }

    public void b(int i2) {
        int[] iArr = this.f597a;
        int i3 = this.f599c;
        iArr[i3] = i2;
        this.f599c = this.f600d & (i3 + 1);
        if (this.f599c == this.f598b) {
            h();
        }
    }

    public int c() {
        int i2 = this.f598b;
        int i3 = this.f599c;
        if (i2 != i3) {
            return this.f597a[(i3 - 1) & this.f600d];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public void d(int i2) {
        if (i2 > 0) {
            if (i2 <= g()) {
                this.f599c = this.f600d & (this.f599c - i2);
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public int e() {
        int i2 = this.f598b;
        if (i2 != this.f599c) {
            int i3 = this.f597a[i2];
            this.f598b = (i2 + 1) & this.f600d;
            return i3;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public int f() {
        int i2 = this.f598b;
        int i3 = this.f599c;
        if (i2 != i3) {
            int i4 = this.f600d & (i3 - 1);
            int i5 = this.f597a[i4];
            this.f599c = i4;
            return i5;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public int g() {
        return (this.f599c - this.f598b) & this.f600d;
    }

    public e(int i2) {
        if (i2 < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        } else if (i2 <= 1073741824) {
            i2 = Integer.bitCount(i2) != 1 ? Integer.highestOneBit(i2 - 1) << 1 : i2;
            this.f600d = i2 - 1;
            this.f597a = new int[i2];
        } else {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
    }

    public int c(int i2) {
        if (i2 < 0 || i2 >= g()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.f597a[this.f600d & (this.f598b + i2)];
    }

    public boolean d() {
        return this.f598b == this.f599c;
    }

    public void a() {
        this.f599c = this.f598b;
    }

    public int b() {
        int i2 = this.f598b;
        if (i2 != this.f599c) {
            return this.f597a[i2];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public void e(int i2) {
        if (i2 > 0) {
            if (i2 <= g()) {
                this.f598b = this.f600d & (this.f598b + i2);
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }
}
