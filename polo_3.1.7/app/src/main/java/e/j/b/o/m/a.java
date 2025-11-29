package e.j.b.o.m;

import com.tencent.cos.xml.common.Constants;

/* compiled from: GenericGF.java */
/* loaded from: classes.dex */
public final class a {
    public static final a m;
    public static final a n;

    /* renamed from: a  reason: collision with root package name */
    public final int[] f11093a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f11094b;

    /* renamed from: c  reason: collision with root package name */
    public final b f11095c;

    /* renamed from: d  reason: collision with root package name */
    public final b f11096d;

    /* renamed from: e  reason: collision with root package name */
    public final int f11097e;

    /* renamed from: f  reason: collision with root package name */
    public final int f11098f;

    /* renamed from: g  reason: collision with root package name */
    public final int f11099g;

    /* renamed from: h  reason: collision with root package name */
    public static final a f11091h = new a(4201, 4096, 1);

    /* renamed from: i  reason: collision with root package name */
    public static final a f11092i = new a(1033, 1024, 1);
    public static final a j = new a(67, 64, 1);
    public static final a k = new a(19, 16, 1);
    public static final a l = new a(285, 256, 0);
    public static final a o = j;

    static {
        a aVar = new a(Constants.BUCKET_REDIRECT_STATUS_CODE, 256, 1);
        m = aVar;
        n = aVar;
    }

    public a(int i2, int i3, int i4) {
        this.f11098f = i2;
        this.f11097e = i3;
        this.f11099g = i4;
        this.f11093a = new int[i3];
        this.f11094b = new int[i3];
        int i5 = 1;
        for (int i6 = 0; i6 < i3; i6++) {
            this.f11093a[i6] = i5;
            i5 <<= 1;
            if (i5 >= i3) {
                i5 = (i5 ^ i2) & (i3 - 1);
            }
        }
        for (int i7 = 0; i7 < i3 - 1; i7++) {
            this.f11094b[this.f11093a[i7]] = i7;
        }
        this.f11095c = new b(this, new int[]{0});
        this.f11096d = new b(this, new int[]{1});
    }

    public static int c(int i2, int i3) {
        return i2 ^ i3;
    }

    public b a(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        } else if (i3 == 0) {
            return this.f11095c;
        } else {
            int[] iArr = new int[i2 + 1];
            iArr[0] = i3;
            return new b(this, iArr);
        }
    }

    public b b() {
        return this.f11096d;
    }

    public int c(int i2) {
        if (i2 != 0) {
            return this.f11094b[i2];
        }
        throw new IllegalArgumentException();
    }

    public b d() {
        return this.f11095c;
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f11098f) + ',' + this.f11097e + ')';
    }

    public int b(int i2) {
        if (i2 != 0) {
            return this.f11093a[(this.f11097e - this.f11094b[i2]) - 1];
        }
        throw new ArithmeticException();
    }

    public int c() {
        return this.f11097e;
    }

    public int b(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.f11093a;
        int[] iArr2 = this.f11094b;
        return iArr[(iArr2[i2] + iArr2[i3]) % (this.f11097e - 1)];
    }

    public int a(int i2) {
        return this.f11093a[i2];
    }

    public int a() {
        return this.f11099g;
    }
}
