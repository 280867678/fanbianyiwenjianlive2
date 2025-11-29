package com.google.android.exoplayer2.util;

/* compiled from: ParsableNalUnitBitArray.java */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f5686a;

    /* renamed from: b  reason: collision with root package name */
    private int f5687b;

    /* renamed from: c  reason: collision with root package name */
    private int f5688c;

    /* renamed from: d  reason: collision with root package name */
    private int f5689d;

    public r(byte[] bArr, int i, int i2) {
        a(bArr, i, i2);
    }

    private void f() {
        int i;
        int i2 = this.f5688c;
        a.b(i2 >= 0 && (i2 < (i = this.f5687b) || (i2 == i && this.f5689d == 0)));
    }

    private int g() {
        int i = 0;
        int i2 = 0;
        while (!b()) {
            i2++;
        }
        int i3 = (1 << i2) - 1;
        if (i2 > 0) {
            i = b(i2);
        }
        return i3 + i;
    }

    public void a(byte[] bArr, int i, int i2) {
        this.f5686a = bArr;
        this.f5688c = i;
        this.f5687b = i2;
        this.f5689d = 0;
        f();
    }

    public boolean b() {
        boolean z = (this.f5686a[this.f5688c] & (128 >> this.f5689d)) != 0;
        e();
        return z;
    }

    public void c(int i) {
        int i2 = this.f5688c;
        int i3 = i / 8;
        this.f5688c = i2 + i3;
        this.f5689d += i - (i3 * 8);
        int i4 = this.f5689d;
        if (i4 > 7) {
            this.f5688c++;
            this.f5689d = i4 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.f5688c) {
                f();
                return;
            } else if (d(i2)) {
                this.f5688c++;
                i2 += 2;
            }
        }
    }

    public int d() {
        return g();
    }

    public void e() {
        int i = 1;
        int i2 = this.f5689d + 1;
        this.f5689d = i2;
        if (i2 == 8) {
            this.f5689d = 0;
            int i3 = this.f5688c;
            if (d(i3 + 1)) {
                i = 2;
            }
            this.f5688c = i3 + i;
        }
        f();
    }

    private boolean d(int i) {
        if (2 <= i && i < this.f5687b) {
            byte[] bArr = this.f5686a;
            if (bArr[i] == 3 && bArr[i - 2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public int b(int i) {
        int i2;
        int i3;
        this.f5689d += i;
        int i4 = 0;
        while (true) {
            i2 = this.f5689d;
            i3 = 2;
            if (i2 <= 8) {
                break;
            }
            this.f5689d = i2 - 8;
            byte[] bArr = this.f5686a;
            int i5 = this.f5688c;
            i4 |= (bArr[i5] & 255) << this.f5689d;
            if (!d(i5 + 1)) {
                i3 = 1;
            }
            this.f5688c = i5 + i3;
        }
        byte[] bArr2 = this.f5686a;
        int i6 = this.f5688c;
        int i7 = ((-1) >>> (32 - i)) & (i4 | ((bArr2[i6] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f5689d = 0;
            if (!d(i6 + 1)) {
                i3 = 1;
            }
            this.f5688c = i6 + i3;
        }
        f();
        return i7;
    }

    public boolean a(int i) {
        int i2 = this.f5688c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.f5689d + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.f5687b) {
                break;
            } else if (d(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.f5687b;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    public boolean a() {
        int i = this.f5688c;
        int i2 = this.f5689d;
        int i3 = 0;
        while (this.f5688c < this.f5687b && !b()) {
            i3++;
        }
        boolean z = this.f5688c == this.f5687b;
        this.f5688c = i;
        this.f5689d = i2;
        return !z && a((i3 * 2) + 1);
    }

    public int c() {
        int g = g();
        return (g % 2 == 0 ? -1 : 1) * ((g + 1) / 2);
    }
}
