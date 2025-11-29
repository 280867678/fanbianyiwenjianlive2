package p067e.p170j.p222b.p226o.p228m;

import com.tencent.cos.xml.common.Constants;

/* renamed from: e.j.b.o.m.a */
/* loaded from: classes.dex */
public final class GenericGF {

    /* renamed from: m */
    public static final GenericGF f16718m;

    /* renamed from: n */
    public static final GenericGF f16719n;

    /* renamed from: a */
    public final int[] f16721a;

    /* renamed from: b */
    public final int[] f16722b;

    /* renamed from: c */
    public final GenericGFPoly f16723c;

    /* renamed from: d */
    public final GenericGFPoly f16724d;

    /* renamed from: e */
    public final int f16725e;

    /* renamed from: f */
    public final int f16726f;

    /* renamed from: g */
    public final int f16727g;

    /* renamed from: h */
    public static final GenericGF f16713h = new GenericGF(4201, 4096, 1);

    /* renamed from: i */
    public static final GenericGF f16714i = new GenericGF(1033, 1024, 1);

    /* renamed from: j */
    public static final GenericGF f16715j = new GenericGF(67, 64, 1);

    /* renamed from: k */
    public static final GenericGF f16716k = new GenericGF(19, 16, 1);

    /* renamed from: l */
    public static final GenericGF f16717l = new GenericGF(285, 256, 0);

    /* renamed from: o */
    public static final GenericGF f16720o = f16715j;

    static {
        GenericGF aVar = new GenericGF(Constants.BUCKET_REDIRECT_STATUS_CODE, 256, 1);
        f16718m = aVar;
        f16719n = aVar;
    }

    public GenericGF(int i, int i2, int i3) {
        this.f16726f = i;
        this.f16725e = i2;
        this.f16727g = i3;
        this.f16721a = new int[i2];
        this.f16722b = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.f16721a[i5] = i4;
            i4 <<= 1;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.f16722b[this.f16721a[i6]] = i6;
        }
        this.f16723c = new GenericGFPoly(this, new int[]{0});
        this.f16724d = new GenericGFPoly(this, new int[]{1});
    }

    /* renamed from: c */
    public static int m5754c(int i, int i2) {
        return i ^ i2;
    }

    /* renamed from: a */
    public GenericGFPoly m5760a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f16723c;
        } else {
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new GenericGFPoly(this, iArr);
        }
    }

    /* renamed from: b */
    public GenericGFPoly m5759b() {
        return this.f16724d;
    }

    /* renamed from: c */
    public int m5755c(int i) {
        if (i != 0) {
            return this.f16722b[i];
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: d */
    public GenericGFPoly m5753d() {
        return this.f16723c;
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f16726f) + ',' + this.f16725e + ')';
    }

    /* renamed from: b */
    public int m5758b(int i) {
        if (i != 0) {
            return this.f16721a[(this.f16725e - this.f16722b[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* renamed from: c */
    public int m5756c() {
        return this.f16725e;
    }

    /* renamed from: b */
    public int m5757b(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f16721a;
        int[] iArr2 = this.f16722b;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f16725e - 1)];
    }

    /* renamed from: a */
    public int m5761a(int i) {
        return this.f16721a[i];
    }

    /* renamed from: a */
    public int m5762a() {
        return this.f16727g;
    }
}
