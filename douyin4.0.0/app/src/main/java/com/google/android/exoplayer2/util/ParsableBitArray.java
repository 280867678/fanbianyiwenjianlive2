package com.google.android.exoplayer2.util;

import androidx.core.view.MotionEventCompat;

/* renamed from: com.google.android.exoplayer2.util.p */
/* loaded from: classes.dex */
public final class ParsableBitArray {

    /* renamed from: a */
    public byte[] f20504a;

    /* renamed from: b */
    private int f20505b;

    /* renamed from: c */
    private int f20506c;

    /* renamed from: d */
    private int f20507d;

    public ParsableBitArray() {
    }

    public ParsableBitArray(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public ParsableBitArray(byte[] bArr, int i) {
        this.f20504a = bArr;
        this.f20507d = i;
    }

    /* renamed from: a */
    public void m22804a(byte[] bArr) {
        m22803a(bArr, bArr.length);
    }

    /* renamed from: a */
    public void m22805a(ParsableByteArray qVar) {
        m22803a(qVar.f20508a, qVar.m22776c());
        m22807a(qVar.m22774d() * 8);
    }

    /* renamed from: a */
    public void m22803a(byte[] bArr, int i) {
        this.f20504a = bArr;
        this.f20505b = 0;
        this.f20506c = 0;
        this.f20507d = i;
    }

    /* renamed from: a */
    public int m22808a() {
        return ((this.f20507d - this.f20505b) * 8) - this.f20506c;
    }

    /* renamed from: b */
    public int m22801b() {
        return (this.f20505b * 8) + this.f20506c;
    }

    /* renamed from: c */
    public int m22798c() {
        Assertions.m22985b(this.f20506c == 0);
        return this.f20505b;
    }

    /* renamed from: a */
    public void m22807a(int i) {
        this.f20505b = i / 8;
        this.f20506c = i - (this.f20505b * 8);
        m22792g();
    }

    /* renamed from: d */
    public void m22796d() {
        int i = this.f20506c + 1;
        this.f20506c = i;
        if (i == 8) {
            this.f20506c = 0;
            this.f20505b++;
        }
        m22792g();
    }

    /* renamed from: b */
    public void m22800b(int i) {
        int i2 = i / 8;
        this.f20505b += i2;
        this.f20506c += i - (i2 * 8);
        int i3 = this.f20506c;
        if (i3 > 7) {
            this.f20505b++;
            this.f20506c = i3 - 8;
        }
        m22792g();
    }

    /* renamed from: e */
    public boolean m22794e() {
        boolean z = (this.f20504a[this.f20505b] & (128 >> this.f20506c)) != 0;
        m22796d();
        return z;
    }

    /* renamed from: c */
    public int m22797c(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.f20506c += i;
        int i3 = 0;
        while (true) {
            i2 = this.f20506c;
            if (i2 <= 8) {
                break;
            }
            this.f20506c = i2 - 8;
            byte[] bArr = this.f20504a;
            int i4 = this.f20505b;
            this.f20505b = i4 + 1;
            i3 |= (bArr[i4] & 255) << this.f20506c;
        }
        byte[] bArr2 = this.f20504a;
        int i5 = this.f20505b;
        int i6 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i5] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f20506c = 0;
            this.f20505b = i5 + 1;
        }
        m22792g();
        return i6;
    }

    /* renamed from: a */
    public void m22802a(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.f20504a;
            int i4 = this.f20505b;
            this.f20505b = i4 + 1;
            byte b = bArr2[i4];
            int i5 = this.f20506c;
            bArr[i] = (byte) (b << i5);
            bArr[i] = (byte) (((255 & bArr2[this.f20505b]) >> (8 - i5)) | bArr[i]);
            i++;
        }
        int i6 = i2 & 7;
        if (i6 != 0) {
            bArr[i3] = (byte) (bArr[i3] & (255 >> i6));
            int i7 = this.f20506c;
            if (i7 + i6 > 8) {
                int i8 = bArr[i3];
                byte[] bArr3 = this.f20504a;
                int i9 = this.f20505b;
                this.f20505b = i9 + 1;
                bArr[i3] = (byte) (i8 | ((bArr3[i9] & 255) << i7));
                this.f20506c = i7 - 8;
            }
            this.f20506c += i6;
            byte[] bArr4 = this.f20504a;
            int i10 = this.f20505b;
            int i11 = this.f20506c;
            bArr[i3] = (byte) (((byte) (((bArr4[i10] & 255) >> (8 - i11)) << (8 - i6))) | bArr[i3]);
            if (i11 == 8) {
                this.f20506c = 0;
                this.f20505b = i10 + 1;
            }
            m22792g();
        }
    }

    /* renamed from: f */
    public void m22793f() {
        if (this.f20506c != 0) {
            this.f20506c = 0;
            this.f20505b++;
            m22792g();
        }
    }

    /* renamed from: b */
    public void m22799b(byte[] bArr, int i, int i2) {
        Assertions.m22985b(this.f20506c == 0);
        System.arraycopy(this.f20504a, this.f20505b, bArr, i, i2);
        this.f20505b += i2;
        m22792g();
    }

    /* renamed from: d */
    public void m22795d(int i) {
        Assertions.m22985b(this.f20506c == 0);
        this.f20505b += i;
        m22792g();
    }

    /* renamed from: a */
    public void m22806a(int i, int i2) {
        if (i2 < 32) {
            i &= (1 << i2) - 1;
        }
        int min = Math.min(8 - this.f20506c, i2);
        int i3 = this.f20506c;
        int i4 = (8 - i3) - min;
        int i5 = (MotionEventCompat.f5570f >> i3) | ((1 << i4) - 1);
        byte[] bArr = this.f20504a;
        int i6 = this.f20505b;
        bArr[i6] = (byte) (i5 & bArr[i6]);
        int i7 = i2 - min;
        bArr[i6] = (byte) (((i >>> i7) << i4) | bArr[i6]);
        int i8 = i6 + 1;
        while (i7 > 8) {
            i8++;
            this.f20504a[i8] = (byte) (i >>> (i7 - 8));
            i7 -= 8;
        }
        int i9 = 8 - i7;
        byte[] bArr2 = this.f20504a;
        bArr2[i8] = (byte) (bArr2[i8] & ((1 << i9) - 1));
        bArr2[i8] = (byte) (((i & ((1 << i7) - 1)) << i9) | bArr2[i8]);
        m22800b(i2);
        m22792g();
    }

    /* renamed from: g */
    private void m22792g() {
        int i;
        int i2 = this.f20505b;
        Assertions.m22985b(i2 >= 0 && (i2 < (i = this.f20507d) || (i2 == i && this.f20506c == 0)));
    }
}
