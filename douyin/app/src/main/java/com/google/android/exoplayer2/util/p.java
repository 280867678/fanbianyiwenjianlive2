package com.google.android.exoplayer2.util;

/* compiled from: ParsableBitArray.java */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f5679a;

    /* renamed from: b  reason: collision with root package name */
    private int f5680b;

    /* renamed from: c  reason: collision with root package name */
    private int f5681c;

    /* renamed from: d  reason: collision with root package name */
    private int f5682d;

    public p() {
    }

    private void g() {
        int i;
        int i2 = this.f5680b;
        a.b(i2 >= 0 && (i2 < (i = this.f5682d) || (i2 == i && this.f5681c == 0)));
    }

    public void a(byte[] bArr) {
        a(bArr, bArr.length);
    }

    public void b(int i) {
        this.f5680b = i / 8;
        this.f5681c = i - (this.f5680b * 8);
        g();
    }

    public int c() {
        a.b(this.f5681c == 0);
        return this.f5680b;
    }

    public int d() {
        return (this.f5680b * 8) + this.f5681c;
    }

    public boolean e() {
        boolean z = (this.f5679a[this.f5680b] & (128 >> this.f5681c)) != 0;
        f();
        return z;
    }

    public void f() {
        int i = this.f5681c + 1;
        this.f5681c = i;
        if (i == 8) {
            this.f5681c = 0;
            this.f5680b++;
        }
        g();
    }

    public p(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public void a(q qVar) {
        a(qVar.f5683a, qVar.d());
        b(qVar.c() * 8);
    }

    public void d(int i) {
        a.b(this.f5681c == 0);
        this.f5680b += i;
        g();
    }

    public p(byte[] bArr, int i) {
        this.f5679a = bArr;
        this.f5682d = i;
    }

    public void c(int i) {
        int i2 = i / 8;
        this.f5680b += i2;
        this.f5681c += i - (i2 * 8);
        int i3 = this.f5681c;
        if (i3 > 7) {
            this.f5680b++;
            this.f5681c = i3 - 8;
        }
        g();
    }

    public void a(byte[] bArr, int i) {
        this.f5679a = bArr;
        this.f5680b = 0;
        this.f5681c = 0;
        this.f5682d = i;
    }

    public void b() {
        if (this.f5681c != 0) {
            this.f5681c = 0;
            this.f5680b++;
            g();
        }
    }

    public int a() {
        return ((this.f5682d - this.f5680b) * 8) - this.f5681c;
    }

    public void b(byte[] bArr, int i, int i2) {
        a.b(this.f5681c == 0);
        System.arraycopy(this.f5679a, this.f5680b, bArr, i, i2);
        this.f5680b += i2;
        g();
    }

    public int a(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.f5681c += i;
        int i3 = 0;
        while (true) {
            i2 = this.f5681c;
            if (i2 <= 8) {
                break;
            }
            this.f5681c = i2 - 8;
            byte[] bArr = this.f5679a;
            int i4 = this.f5680b;
            this.f5680b = i4 + 1;
            i3 |= (bArr[i4] & 255) << this.f5681c;
        }
        byte[] bArr2 = this.f5679a;
        int i5 = this.f5680b;
        int i6 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i5] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f5681c = 0;
            this.f5680b = i5 + 1;
        }
        g();
        return i6;
    }

    public void a(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.f5679a;
            int i4 = this.f5680b;
            this.f5680b = i4 + 1;
            byte b2 = bArr2[i4];
            int i5 = this.f5681c;
            bArr[i] = (byte) (b2 << i5);
            bArr[i] = (byte) (((255 & bArr2[this.f5680b]) >> (8 - i5)) | bArr[i]);
            i++;
        }
        int i6 = i2 & 7;
        if (i6 != 0) {
            bArr[i3] = (byte) (bArr[i3] & (255 >> i6));
            int i7 = this.f5681c;
            if (i7 + i6 > 8) {
                int i8 = bArr[i3];
                byte[] bArr3 = this.f5679a;
                int i9 = this.f5680b;
                this.f5680b = i9 + 1;
                bArr[i3] = (byte) (i8 | ((bArr3[i9] & 255) << i7));
                this.f5681c = i7 - 8;
            }
            this.f5681c += i6;
            byte[] bArr4 = this.f5679a;
            int i10 = this.f5680b;
            int i11 = this.f5681c;
            bArr[i3] = (byte) (((byte) (((bArr4[i10] & 255) >> (8 - i11)) << (8 - i6))) | bArr[i3]);
            if (i11 == 8) {
                this.f5681c = 0;
                this.f5680b = i10 + 1;
            }
            g();
        }
    }

    public void a(int i, int i2) {
        if (i2 < 32) {
            i &= (1 << i2) - 1;
        }
        int min = Math.min(8 - this.f5681c, i2);
        int i3 = this.f5681c;
        int i4 = (8 - i3) - min;
        int i5 = (androidx.core.view.p.f >> i3) | ((1 << i4) - 1);
        byte[] bArr = this.f5679a;
        int i6 = this.f5680b;
        bArr[i6] = (byte) (i5 & bArr[i6]);
        int i7 = i2 - min;
        bArr[i6] = (byte) (((i >>> i7) << i4) | bArr[i6]);
        int i8 = i6 + 1;
        while (i7 > 8) {
            i8++;
            this.f5679a[i8] = (byte) (i >>> (i7 - 8));
            i7 -= 8;
        }
        int i9 = 8 - i7;
        byte[] bArr2 = this.f5679a;
        bArr2[i8] = (byte) (bArr2[i8] & ((1 << i9) - 1));
        bArr2[i8] = (byte) (((i & ((1 << i7) - 1)) << i9) | bArr2[i8]);
        c(i2);
        g();
    }
}
