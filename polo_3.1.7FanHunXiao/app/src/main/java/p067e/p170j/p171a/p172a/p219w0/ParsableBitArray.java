package p067e.p170j.p171a.p172a.p219w0;

import com.flurry.android.Constants;

/* renamed from: e.j.a.a.w0.u */
/* loaded from: classes.dex */
public final class ParsableBitArray {

    /* renamed from: a */
    public byte[] f16470a;

    /* renamed from: b */
    public int f16471b;

    /* renamed from: c */
    public int f16472c;

    /* renamed from: d */
    public int f16473d;

    public ParsableBitArray() {
        this.f16470a = C4643i0.f16428f;
    }

    /* renamed from: a */
    public void m6145a(byte[] bArr) {
        m6144a(bArr, bArr.length);
    }

    /* renamed from: b */
    public int m6142b() {
        return ((this.f16473d - this.f16471b) * 8) - this.f16472c;
    }

    /* renamed from: c */
    public void m6138c(int i) {
        int i2 = i / 8;
        this.f16471b += i2;
        this.f16472c += i - (i2 * 8);
        int i3 = this.f16472c;
        if (i3 > 7) {
            this.f16471b++;
            this.f16472c = i3 - 8;
        }
        m6149a();
    }

    /* renamed from: d */
    public int m6137d() {
        Assertions.m6341b(this.f16472c == 0);
        return this.f16471b;
    }

    /* renamed from: e */
    public int m6135e() {
        return (this.f16471b * 8) + this.f16472c;
    }

    /* renamed from: f */
    public boolean m6134f() {
        boolean z = (this.f16470a[this.f16471b] & (128 >> this.f16472c)) != 0;
        m6133g();
        return z;
    }

    /* renamed from: g */
    public void m6133g() {
        int i = this.f16472c + 1;
        this.f16472c = i;
        if (i == 8) {
            this.f16472c = 0;
            this.f16471b++;
        }
        m6149a();
    }

    /* renamed from: a */
    public void m6146a(ParsableByteArray vVar) {
        m6144a(vVar.f16474a, vVar.m6118d());
        m6141b(vVar.m6120c() * 8);
    }

    /* renamed from: b */
    public void m6141b(int i) {
        this.f16471b = i / 8;
        this.f16472c = i - (this.f16471b * 8);
        m6149a();
    }

    public ParsableBitArray(byte[] bArr) {
        this(bArr, bArr.length);
    }

    /* renamed from: d */
    public void m6136d(int i) {
        Assertions.m6341b(this.f16472c == 0);
        this.f16471b += i;
        m6149a();
    }

    public ParsableBitArray(byte[] bArr, int i) {
        this.f16470a = bArr;
        this.f16473d = i;
    }

    /* renamed from: a */
    public void m6144a(byte[] bArr, int i) {
        this.f16470a = bArr;
        this.f16471b = 0;
        this.f16472c = 0;
        this.f16473d = i;
    }

    /* renamed from: b */
    public void m6140b(byte[] bArr, int i, int i2) {
        Assertions.m6341b(this.f16472c == 0);
        System.arraycopy(this.f16470a, this.f16471b, bArr, i, i2);
        this.f16471b += i2;
        m6149a();
    }

    /* renamed from: a */
    public int m6148a(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.f16472c += i;
        int i3 = 0;
        while (true) {
            i2 = this.f16472c;
            if (i2 <= 8) {
                break;
            }
            this.f16472c = i2 - 8;
            byte[] bArr = this.f16470a;
            int i4 = this.f16471b;
            this.f16471b = i4 + 1;
            i3 |= (bArr[i4] & Constants.UNKNOWN) << this.f16472c;
        }
        byte[] bArr2 = this.f16470a;
        int i5 = this.f16471b;
        int i6 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i5] & Constants.UNKNOWN) >> (8 - i2)));
        if (i2 == 8) {
            this.f16472c = 0;
            this.f16471b = i5 + 1;
        }
        m6149a();
        return i6;
    }

    /* renamed from: c */
    public void m6139c() {
        if (this.f16472c != 0) {
            this.f16472c = 0;
            this.f16471b++;
            m6149a();
        }
    }

    /* renamed from: a */
    public void m6143a(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.f16470a;
            int i4 = this.f16471b;
            this.f16471b = i4 + 1;
            byte b = bArr2[i4];
            int i5 = this.f16472c;
            bArr[i] = (byte) (b << i5);
            bArr[i] = (byte) (((255 & bArr2[this.f16471b]) >> (8 - i5)) | bArr[i]);
            i++;
        }
        int i6 = i2 & 7;
        if (i6 != 0) {
            bArr[i3] = (byte) (bArr[i3] & (255 >> i6));
            int i7 = this.f16472c;
            if (i7 + i6 > 8) {
                int i8 = bArr[i3];
                byte[] bArr3 = this.f16470a;
                int i9 = this.f16471b;
                this.f16471b = i9 + 1;
                bArr[i3] = (byte) (i8 | ((bArr3[i9] & Constants.UNKNOWN) << i7));
                this.f16472c = i7 - 8;
            }
            this.f16472c += i6;
            byte[] bArr4 = this.f16470a;
            int i10 = this.f16471b;
            int i11 = bArr4[i10] & Constants.UNKNOWN;
            int i12 = this.f16472c;
            bArr[i3] = (byte) (((byte) ((i11 >> (8 - i12)) << (8 - i6))) | bArr[i3]);
            if (i12 == 8) {
                this.f16472c = 0;
                this.f16471b = i10 + 1;
            }
            m6149a();
        }
    }

    /* renamed from: a */
    public void m6147a(int i, int i2) {
        if (i2 < 32) {
            i &= (1 << i2) - 1;
        }
        int min = Math.min(8 - this.f16472c, i2);
        int i3 = this.f16472c;
        int i4 = (8 - i3) - min;
        byte[] bArr = this.f16470a;
        int i5 = this.f16471b;
        bArr[i5] = (byte) (((65280 >> i3) | ((1 << i4) - 1)) & bArr[i5]);
        int i6 = i2 - min;
        bArr[i5] = (byte) (((i >>> i6) << i4) | bArr[i5]);
        int i7 = i5 + 1;
        while (i6 > 8) {
            i7++;
            this.f16470a[i7] = (byte) (i >>> (i6 - 8));
            i6 -= 8;
        }
        int i8 = 8 - i6;
        byte[] bArr2 = this.f16470a;
        bArr2[i7] = (byte) (bArr2[i7] & ((1 << i8) - 1));
        bArr2[i7] = (byte) (((i & ((1 << i6) - 1)) << i8) | bArr2[i7]);
        m6138c(i2);
        m6149a();
    }

    /* renamed from: a */
    public final void m6149a() {
        int i;
        int i2 = this.f16471b;
        Assertions.m6341b(i2 >= 0 && (i2 < (i = this.f16473d) || (i2 == i && this.f16472c == 0)));
    }
}
