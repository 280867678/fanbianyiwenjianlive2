package defpackage;

/* compiled from: GenericGF.java */
/* renamed from: fg  reason: default package */
/* loaded from: classes.dex */
public final class fg {
    public static final fg g = new fg(67, 64);
    public static final fg h = new fg(285, 256);
    public static final fg i = new fg(301, 256);
    private int[] a;
    private int[] b;
    private gg c;
    private final int d;
    private final int e;
    private boolean f = false;

    static {
        new fg(4201, 4096);
        new fg(1033, 1024);
        new fg(19, 16);
    }

    public fg(int i2, int i3) {
        this.e = i2;
        this.d = i3;
        if (i3 <= 0) {
            c();
        }
    }

    private void b() {
        if (!this.f) {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(int i2, int i3) {
        return i2 ^ i3;
    }

    private void c() {
        int i2 = this.d;
        this.a = new int[i2];
        this.b = new int[i2];
        int i3 = 0;
        int i4 = 1;
        while (true) {
            int i5 = this.d;
            if (i3 >= i5) {
                break;
            }
            this.a[i3] = i4;
            i4 <<= 1;
            if (i4 >= i5) {
                i4 = (i4 ^ this.e) & (i5 - 1);
            }
            i3++;
        }
        for (int i6 = 0; i6 < this.d - 1; i6++) {
            this.b[this.a[i6]] = i6;
        }
        this.c = new gg(this, new int[]{0});
        new gg(this, new int[]{1});
        this.f = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public gg a() {
        b();
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public gg a(int i2, int i3) {
        b();
        if (i2 < 0) {
            throw new IllegalArgumentException();
        } else if (i3 == 0) {
            return this.c;
        } else {
            int[] iArr = new int[i2 + 1];
            iArr[0] = i3;
            return new gg(this, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(int i2) {
        b();
        if (i2 != 0) {
            return this.a[(this.d - this.b[i2]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(int i2, int i3) {
        int i4;
        b();
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        if (i2 < 0 || i3 < 0 || i2 >= (i4 = this.d) || i3 >= i4) {
            i2++;
        }
        int[] iArr = this.b;
        int i5 = iArr[i2] + iArr[i3];
        int[] iArr2 = this.a;
        int i6 = this.d;
        return iArr2[(i5 % i6) + (i5 / i6)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i2) {
        b();
        return this.a[i2];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c(int i2) {
        b();
        if (i2 != 0) {
            return this.b[i2];
        }
        throw new IllegalArgumentException();
    }
}
