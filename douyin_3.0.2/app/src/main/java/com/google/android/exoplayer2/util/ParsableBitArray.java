package com.google.android.exoplayer2.util;

import androidx.core.view.MotionEventCompat;

/* renamed from: com.google.android.exoplayer2.util.p */
/* loaded from: classes.dex */
public final class ParsableBitArray {

    /* renamed from: a */
    public byte[] f18478a;

    /* renamed from: b */
    private int f18479b;

    /* renamed from: c */
    private int f18480c;

    /* renamed from: d */
    private int f18481d;

    public ParsableBitArray() {
    }

    public ParsableBitArray(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public ParsableBitArray(byte[] bArr, int i) {
        this.f18478a = bArr;
        this.f18481d = i;
    }

    /* renamed from: a */
    public void m20219a(byte[] bArr) {
        m20218a(bArr, bArr.length);
    }

    /* renamed from: a */
    public void m20220a(ParsableByteArray qVar) {
        m20218a(qVar.f18482a, qVar.m20191c());
        m20222a(qVar.m20189d() * 8);
    }

    /* renamed from: a */
    public void m20218a(byte[] bArr, int i) {
        this.f18478a = bArr;
        this.f18479b = 0;
        this.f18480c = 0;
        this.f18481d = i;
    }

    /* renamed from: a */
    public int m20223a() {
        return ((this.f18481d - this.f18479b) * 8) - this.f18480c;
    }

    /* renamed from: b */
    public int m20216b() {
        return (this.f18479b * 8) + this.f18480c;
    }

    /* renamed from: c */
    public int m20213c() {
        Assertions.m20400b(this.f18480c == 0);
        return this.f18479b;
    }

    /* renamed from: a */
    public void m20222a(int i) {
        this.f18479b = i / 8;
        this.f18480c = i - (this.f18479b * 8);
        m20207g();
    }

    /* renamed from: d */
    public void m20211d() {
        int i = this.f18480c + 1;
        this.f18480c = i;
        if (i == 8) {
            this.f18480c = 0;
            this.f18479b++;
        }
        m20207g();
    }

    /* renamed from: b */
    public void m20215b(int i) {
        int i2 = i / 8;
        this.f18479b += i2;
        this.f18480c += i - (i2 * 8);
        int i3 = this.f18480c;
        if (i3 > 7) {
            this.f18479b++;
            this.f18480c = i3 - 8;
        }
        m20207g();
    }

    /* renamed from: e */
    public boolean m20209e() {
        boolean z = (this.f18478a[this.f18479b] & (128 >> this.f18480c)) != 0;
        m20211d();
        return z;
    }

    /* renamed from: c */
    public int m20212c(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.f18480c += i;
        int i3 = 0;
        while (true) {
            i2 = this.f18480c;
            if (i2 <= 8) {
                break;
            }
            this.f18480c = i2 - 8;
            byte[] bArr = this.f18478a;
            int i4 = this.f18479b;
            this.f18479b = i4 + 1;
            i3 |= (bArr[i4] & 255) << this.f18480c;
        }
        byte[] bArr2 = this.f18478a;
        int i5 = this.f18479b;
        int i6 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i5] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f18480c = 0;
            this.f18479b = i5 + 1;
        }
        m20207g();
        return i6;
    }

    /* renamed from: a */
    public void m20217a(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.f18478a;
            int i4 = this.f18479b;
            this.f18479b = i4 + 1;
            byte b = bArr2[i4];
            int i5 = this.f18480c;
            bArr[i] = (byte) (b << i5);
            bArr[i] = (byte) (((255 & bArr2[this.f18479b]) >> (8 - i5)) | bArr[i]);
            i++;
        }
        int i6 = i2 & 7;
        if (i6 != 0) {
            bArr[i3] = (byte) (bArr[i3] & (255 >> i6));
            int i7 = this.f18480c;
            if (i7 + i6 > 8) {
                int i8 = bArr[i3];
                byte[] bArr3 = this.f18478a;
                int i9 = this.f18479b;
                this.f18479b = i9 + 1;
                bArr[i3] = (byte) (i8 | ((bArr3[i9] & 255) << i7));
                this.f18480c = i7 - 8;
            }
            this.f18480c += i6;
            byte[] bArr4 = this.f18478a;
            int i10 = this.f18479b;
            int i11 = this.f18480c;
            bArr[i3] = (byte) (((byte) (((bArr4[i10] & 255) >> (8 - i11)) << (8 - i6))) | bArr[i3]);
            if (i11 == 8) {
                this.f18480c = 0;
                this.f18479b = i10 + 1;
            }
            m20207g();
        }
    }

    /* renamed from: f */
    public void m20208f() {
        if (this.f18480c != 0) {
            this.f18480c = 0;
            this.f18479b++;
            m20207g();
        }
    }

    /* renamed from: b */
    public void m20214b(byte[] bArr, int i, int i2) {
        Assertions.m20400b(this.f18480c == 0);
        System.arraycopy(this.f18478a, this.f18479b, bArr, i, i2);
        this.f18479b += i2;
        m20207g();
    }

    /* renamed from: d */
    public void m20210d(int i) {
        Assertions.m20400b(this.f18480c == 0);
        this.f18479b += i;
        m20207g();
    }

    /* renamed from: a */
    public void m20221a(int i, int i2) {
        if (i2 < 32) {
            i &= (1 << i2) - 1;
        }
        int min = Math.min(8 - this.f18480c, i2);
        int i3 = this.f18480c;
        int i4 = (8 - i3) - min;
        int i5 = (MotionEventCompat.f4142f >> i3) | ((1 << i4) - 1);
        byte[] bArr = this.f18478a;
        int i6 = this.f18479b;
        bArr[i6] = (byte) (i5 & bArr[i6]);
        int i7 = i2 - min;
        bArr[i6] = (byte) (((i >>> i7) << i4) | bArr[i6]);
        int i8 = i6 + 1;
        while (i7 > 8) {
            i8++;
            this.f18478a[i8] = (byte) (i >>> (i7 - 8));
            i7 -= 8;
        }
        int i9 = 8 - i7;
        byte[] bArr2 = this.f18478a;
        bArr2[i8] = (byte) (bArr2[i8] & ((1 << i9) - 1));
        bArr2[i8] = (byte) (((i & ((1 << i7) - 1)) << i9) | bArr2[i8]);
        m20215b(i2);
        m20207g();
    }

    /* renamed from: g */
    private void m20207g() {
        int i;
        int i2 = this.f18479b;
        Assertions.m20400b(i2 >= 0 && (i2 < (i = this.f18481d) || (i2 == i && this.f18480c == 0)));
    }
}
