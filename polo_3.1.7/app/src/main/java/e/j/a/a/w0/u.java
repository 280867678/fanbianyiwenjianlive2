package e.j.a.a.w0;

import com.flurry.android.Constants;

/* compiled from: ParsableBitArray.java */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f10902a;

    /* renamed from: b  reason: collision with root package name */
    public int f10903b;

    /* renamed from: c  reason: collision with root package name */
    public int f10904c;

    /* renamed from: d  reason: collision with root package name */
    public int f10905d;

    public u() {
        this.f10902a = i0.f10865f;
    }

    public void a(byte[] bArr) {
        a(bArr, bArr.length);
    }

    public int b() {
        return ((this.f10905d - this.f10903b) * 8) - this.f10904c;
    }

    public void c(int i2) {
        int i3 = i2 / 8;
        this.f10903b += i3;
        this.f10904c += i2 - (i3 * 8);
        int i4 = this.f10904c;
        if (i4 > 7) {
            this.f10903b++;
            this.f10904c = i4 - 8;
        }
        a();
    }

    public int d() {
        e.b(this.f10904c == 0);
        return this.f10903b;
    }

    public int e() {
        return (this.f10903b * 8) + this.f10904c;
    }

    public boolean f() {
        boolean z = (this.f10902a[this.f10903b] & (128 >> this.f10904c)) != 0;
        g();
        return z;
    }

    public void g() {
        int i2 = this.f10904c + 1;
        this.f10904c = i2;
        if (i2 == 8) {
            this.f10904c = 0;
            this.f10903b++;
        }
        a();
    }

    public void a(v vVar) {
        a(vVar.f10906a, vVar.d());
        b(vVar.c() * 8);
    }

    public void b(int i2) {
        this.f10903b = i2 / 8;
        this.f10904c = i2 - (this.f10903b * 8);
        a();
    }

    public u(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public void d(int i2) {
        e.b(this.f10904c == 0);
        this.f10903b += i2;
        a();
    }

    public u(byte[] bArr, int i2) {
        this.f10902a = bArr;
        this.f10905d = i2;
    }

    public void a(byte[] bArr, int i2) {
        this.f10902a = bArr;
        this.f10903b = 0;
        this.f10904c = 0;
        this.f10905d = i2;
    }

    public void b(byte[] bArr, int i2, int i3) {
        e.b(this.f10904c == 0);
        System.arraycopy(this.f10902a, this.f10903b, bArr, i2, i3);
        this.f10903b += i3;
        a();
    }

    public int a(int i2) {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        this.f10904c += i2;
        int i4 = 0;
        while (true) {
            i3 = this.f10904c;
            if (i3 <= 8) {
                break;
            }
            this.f10904c = i3 - 8;
            byte[] bArr = this.f10902a;
            int i5 = this.f10903b;
            this.f10903b = i5 + 1;
            i4 |= (bArr[i5] & Constants.UNKNOWN) << this.f10904c;
        }
        byte[] bArr2 = this.f10902a;
        int i6 = this.f10903b;
        int i7 = ((-1) >>> (32 - i2)) & (i4 | ((bArr2[i6] & Constants.UNKNOWN) >> (8 - i3)));
        if (i3 == 8) {
            this.f10904c = 0;
            this.f10903b = i6 + 1;
        }
        a();
        return i7;
    }

    public void c() {
        if (this.f10904c != 0) {
            this.f10904c = 0;
            this.f10903b++;
            a();
        }
    }

    public void a(byte[] bArr, int i2, int i3) {
        int i4 = (i3 >> 3) + i2;
        while (i2 < i4) {
            byte[] bArr2 = this.f10902a;
            int i5 = this.f10903b;
            this.f10903b = i5 + 1;
            byte b2 = bArr2[i5];
            int i6 = this.f10904c;
            bArr[i2] = (byte) (b2 << i6);
            bArr[i2] = (byte) (((255 & bArr2[this.f10903b]) >> (8 - i6)) | bArr[i2]);
            i2++;
        }
        int i7 = i3 & 7;
        if (i7 != 0) {
            bArr[i4] = (byte) (bArr[i4] & (255 >> i7));
            int i8 = this.f10904c;
            if (i8 + i7 > 8) {
                int i9 = bArr[i4];
                byte[] bArr3 = this.f10902a;
                int i10 = this.f10903b;
                this.f10903b = i10 + 1;
                bArr[i4] = (byte) (i9 | ((bArr3[i10] & Constants.UNKNOWN) << i8));
                this.f10904c = i8 - 8;
            }
            this.f10904c += i7;
            byte[] bArr4 = this.f10902a;
            int i11 = this.f10903b;
            int i12 = bArr4[i11] & Constants.UNKNOWN;
            int i13 = this.f10904c;
            bArr[i4] = (byte) (((byte) ((i12 >> (8 - i13)) << (8 - i7))) | bArr[i4]);
            if (i13 == 8) {
                this.f10904c = 0;
                this.f10903b = i11 + 1;
            }
            a();
        }
    }

    public void a(int i2, int i3) {
        if (i3 < 32) {
            i2 &= (1 << i3) - 1;
        }
        int min = Math.min(8 - this.f10904c, i3);
        int i4 = this.f10904c;
        int i5 = (8 - i4) - min;
        byte[] bArr = this.f10902a;
        int i6 = this.f10903b;
        bArr[i6] = (byte) (((65280 >> i4) | ((1 << i5) - 1)) & bArr[i6]);
        int i7 = i3 - min;
        bArr[i6] = (byte) (((i2 >>> i7) << i5) | bArr[i6]);
        int i8 = i6 + 1;
        while (i7 > 8) {
            i8++;
            this.f10902a[i8] = (byte) (i2 >>> (i7 - 8));
            i7 -= 8;
        }
        int i9 = 8 - i7;
        byte[] bArr2 = this.f10902a;
        bArr2[i8] = (byte) (bArr2[i8] & ((1 << i9) - 1));
        bArr2[i8] = (byte) (((i2 & ((1 << i7) - 1)) << i9) | bArr2[i8]);
        c(i3);
        a();
    }

    public final void a() {
        int i2;
        int i3 = this.f10903b;
        e.b(i3 >= 0 && (i3 < (i2 = this.f10905d) || (i3 == i2 && this.f10904c == 0)));
    }
}
