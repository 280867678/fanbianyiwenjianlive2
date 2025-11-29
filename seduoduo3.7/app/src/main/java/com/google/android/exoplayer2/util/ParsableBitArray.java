package com.google.android.exoplayer2.util;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class ParsableBitArray {

    /* renamed from: a */
    public byte[] f19520a;

    /* renamed from: b */
    public int f19521b;

    /* renamed from: c */
    public int f19522c;

    /* renamed from: d */
    public int f19523d;

    public ParsableBitArray() {
        this.f19520a = Util.f19582f;
    }

    /* renamed from: a */
    public void m25534a(byte[] bArr) {
        m25533a(bArr, bArr.length);
    }

    /* renamed from: b */
    public int m25531b() {
        return ((this.f19523d - this.f19521b) * 8) - this.f19522c;
    }

    /* renamed from: c */
    public void m25527c(int i) {
        this.f19521b = i / 8;
        this.f19522c = i - (this.f19521b * 8);
        m25539a();
    }

    /* renamed from: d */
    public int m25526d() {
        Assertions.m25710b(this.f19522c == 0);
        return this.f19521b;
    }

    /* renamed from: e */
    public int m25524e() {
        return (this.f19521b * 8) + this.f19522c;
    }

    /* renamed from: f */
    public boolean m25522f() {
        boolean z = (this.f19520a[this.f19521b] & (128 >> this.f19522c)) != 0;
        m25521g();
        return z;
    }

    /* renamed from: g */
    public void m25521g() {
        int i = this.f19522c + 1;
        this.f19522c = i;
        if (i == 8) {
            this.f19522c = 0;
            this.f19521b++;
        }
        m25539a();
    }

    /* renamed from: a */
    public void m25535a(ParsableByteArray parsableByteArray) {
        m25533a(parsableByteArray.m25506c(), parsableByteArray.m25502e());
        m25527c(parsableByteArray.m25504d() * 8);
    }

    /* renamed from: b */
    public long m25530b(int i) {
        return i <= 32 ? Util.m25267g(m25538a(i)) : Util.m25283c(m25538a(i - 32), m25538a(32));
    }

    /* renamed from: e */
    public void m25523e(int i) {
        Assertions.m25710b(this.f19522c == 0);
        this.f19521b += i;
        m25539a();
    }

    public ParsableBitArray(byte[] bArr) {
        this(bArr, bArr.length);
    }

    /* renamed from: d */
    public void m25525d(int i) {
        int i2 = i / 8;
        this.f19521b += i2;
        this.f19522c += i - (i2 * 8);
        int i3 = this.f19522c;
        if (i3 > 7) {
            this.f19521b++;
            this.f19522c = i3 - 8;
        }
        m25539a();
    }

    public ParsableBitArray(byte[] bArr, int i) {
        this.f19520a = bArr;
        this.f19523d = i;
    }

    /* renamed from: a */
    public void m25533a(byte[] bArr, int i) {
        this.f19520a = bArr;
        this.f19521b = 0;
        this.f19522c = 0;
        this.f19523d = i;
    }

    /* renamed from: b */
    public void m25529b(byte[] bArr, int i, int i2) {
        Assertions.m25710b(this.f19522c == 0);
        System.arraycopy(this.f19520a, this.f19521b, bArr, i, i2);
        this.f19521b += i2;
        m25539a();
    }

    /* renamed from: c */
    public void m25528c() {
        if (this.f19522c != 0) {
            this.f19522c = 0;
            this.f19521b++;
            m25539a();
        }
    }

    /* renamed from: a */
    public int m25538a(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.f19522c += i;
        int i3 = 0;
        while (true) {
            i2 = this.f19522c;
            if (i2 <= 8) {
                break;
            }
            this.f19522c = i2 - 8;
            byte[] bArr = this.f19520a;
            int i4 = this.f19521b;
            this.f19521b = i4 + 1;
            i3 |= (bArr[i4] & 255) << this.f19522c;
        }
        byte[] bArr2 = this.f19520a;
        int i5 = this.f19521b;
        int i6 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i5] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f19522c = 0;
            this.f19521b = i5 + 1;
        }
        m25539a();
        return i6;
    }

    /* renamed from: a */
    public void m25532a(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.f19520a;
            int i4 = this.f19521b;
            this.f19521b = i4 + 1;
            byte b = bArr2[i4];
            int i5 = this.f19522c;
            bArr[i] = (byte) (b << i5);
            bArr[i] = (byte) (((255 & bArr2[this.f19521b]) >> (8 - i5)) | bArr[i]);
            i++;
        }
        int i6 = i2 & 7;
        if (i6 != 0) {
            bArr[i3] = (byte) (bArr[i3] & (255 >> i6));
            int i7 = this.f19522c;
            if (i7 + i6 > 8) {
                int i8 = bArr[i3];
                byte[] bArr3 = this.f19520a;
                int i9 = this.f19521b;
                this.f19521b = i9 + 1;
                bArr[i3] = (byte) (i8 | ((bArr3[i9] & 255) << i7));
                this.f19522c = i7 - 8;
            }
            this.f19522c += i6;
            byte[] bArr4 = this.f19520a;
            int i10 = this.f19521b;
            int i11 = this.f19522c;
            bArr[i3] = (byte) (((byte) (((bArr4[i10] & 255) >> (8 - i11)) << (8 - i6))) | bArr[i3]);
            if (i11 == 8) {
                this.f19522c = 0;
                this.f19521b = i10 + 1;
            }
            m25539a();
        }
    }

    /* renamed from: a */
    public String m25536a(int i, Charset charset) {
        byte[] bArr = new byte[i];
        m25529b(bArr, 0, i);
        return new String(bArr, charset);
    }

    /* renamed from: a */
    public void m25537a(int i, int i2) {
        if (i2 < 32) {
            i &= (1 << i2) - 1;
        }
        int min = Math.min(8 - this.f19522c, i2);
        int i3 = this.f19522c;
        int i4 = (8 - i3) - min;
        byte[] bArr = this.f19520a;
        int i5 = this.f19521b;
        bArr[i5] = (byte) (((65280 >> i3) | ((1 << i4) - 1)) & bArr[i5]);
        int i6 = i2 - min;
        bArr[i5] = (byte) (((i >>> i6) << i4) | bArr[i5]);
        int i7 = i5 + 1;
        while (i6 > 8) {
            i7++;
            this.f19520a[i7] = (byte) (i >>> (i6 - 8));
            i6 -= 8;
        }
        int i8 = 8 - i6;
        byte[] bArr2 = this.f19520a;
        bArr2[i7] = (byte) (bArr2[i7] & ((1 << i8) - 1));
        bArr2[i7] = (byte) (((i & ((1 << i6) - 1)) << i8) | bArr2[i7]);
        m25525d(i2);
        m25539a();
    }

    /* renamed from: a */
    public final void m25539a() {
        int i;
        int i2 = this.f19521b;
        Assertions.m25710b(i2 >= 0 && (i2 < (i = this.f19523d) || (i2 == i && this.f19522c == 0)));
    }
}
