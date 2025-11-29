package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.r */
/* loaded from: classes.dex */
public final class ParsableNalUnitBitArray {

    /* renamed from: a */
    private byte[] f20511a;

    /* renamed from: b */
    private int f20512b;

    /* renamed from: c */
    private int f20513c;

    /* renamed from: d */
    private int f20514d;

    public ParsableNalUnitBitArray(byte[] bArr, int i, int i2) {
        m22746a(bArr, i, i2);
    }

    /* renamed from: a */
    public void m22746a(byte[] bArr, int i, int i2) {
        this.f20511a = bArr;
        this.f20513c = i;
        this.f20512b = i2;
        this.f20514d = 0;
        m22737g();
    }

    /* renamed from: a */
    public void m22748a() {
        int i = 1;
        int i2 = this.f20514d + 1;
        this.f20514d = i2;
        if (i2 == 8) {
            this.f20514d = 0;
            int i3 = this.f20513c;
            if (m22740d(i3 + 1)) {
                i = 2;
            }
            this.f20513c = i3 + i;
        }
        m22737g();
    }

    /* renamed from: a */
    public void m22747a(int i) {
        int i2 = this.f20513c;
        int i3 = i / 8;
        this.f20513c = i2 + i3;
        this.f20514d += i - (i3 * 8);
        int i4 = this.f20514d;
        if (i4 > 7) {
            this.f20513c++;
            this.f20514d = i4 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.f20513c) {
                m22737g();
                return;
            } else if (m22740d(i2)) {
                this.f20513c++;
                i2 += 2;
            }
        }
    }

    /* renamed from: b */
    public boolean m22744b(int i) {
        int i2 = this.f20513c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.f20514d + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.f20512b) {
                break;
            } else if (m22740d(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.f20512b;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    /* renamed from: b */
    public boolean m22745b() {
        boolean z = (this.f20511a[this.f20513c] & (128 >> this.f20514d)) != 0;
        m22748a();
        return z;
    }

    /* renamed from: c */
    public int m22742c(int i) {
        int i2;
        int i3;
        this.f20514d += i;
        int i4 = 0;
        while (true) {
            i2 = this.f20514d;
            i3 = 2;
            if (i2 <= 8) {
                break;
            }
            this.f20514d = i2 - 8;
            byte[] bArr = this.f20511a;
            int i5 = this.f20513c;
            i4 |= (bArr[i5] & 255) << this.f20514d;
            if (!m22740d(i5 + 1)) {
                i3 = 1;
            }
            this.f20513c = i5 + i3;
        }
        byte[] bArr2 = this.f20511a;
        int i6 = this.f20513c;
        int i7 = ((-1) >>> (32 - i)) & (i4 | ((bArr2[i6] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f20514d = 0;
            if (!m22740d(i6 + 1)) {
                i3 = 1;
            }
            this.f20513c = i6 + i3;
        }
        m22737g();
        return i7;
    }

    /* renamed from: c */
    public boolean m22743c() {
        int i = this.f20513c;
        int i2 = this.f20514d;
        int i3 = 0;
        while (this.f20513c < this.f20512b && !m22745b()) {
            i3++;
        }
        boolean z = this.f20513c == this.f20512b;
        this.f20513c = i;
        this.f20514d = i2;
        return !z && m22744b((i3 * 2) + 1);
    }

    /* renamed from: d */
    public int m22741d() {
        return m22738f();
    }

    /* renamed from: e */
    public int m22739e() {
        int f = m22738f();
        return (f % 2 == 0 ? -1 : 1) * ((f + 1) / 2);
    }

    /* renamed from: f */
    private int m22738f() {
        int i = 0;
        int i2 = 0;
        while (!m22745b()) {
            i2++;
        }
        int i3 = (1 << i2) - 1;
        if (i2 > 0) {
            i = m22742c(i2);
        }
        return i3 + i;
    }

    /* renamed from: d */
    private boolean m22740d(int i) {
        if (2 <= i && i < this.f20512b) {
            byte[] bArr = this.f20511a;
            if (bArr[i] == 3 && bArr[i - 2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    private void m22737g() {
        int i;
        int i2 = this.f20513c;
        Assertions.m22985b(i2 >= 0 && (i2 < (i = this.f20512b) || (i2 == i && this.f20514d == 0)));
    }
}
