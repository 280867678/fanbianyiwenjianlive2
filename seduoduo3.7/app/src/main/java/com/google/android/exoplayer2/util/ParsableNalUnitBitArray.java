package com.google.android.exoplayer2.util;

/* loaded from: classes.dex */
public final class ParsableNalUnitBitArray {

    /* renamed from: a */
    public byte[] f19527a;

    /* renamed from: b */
    public int f19528b;

    /* renamed from: c */
    public int f19529c;

    /* renamed from: d */
    public int f19530d;

    public ParsableNalUnitBitArray(byte[] bArr, int i, int i2) {
        m25475a(bArr, i, i2);
    }

    /* renamed from: a */
    public void m25475a(byte[] bArr, int i, int i2) {
        this.f19527a = bArr;
        this.f19529c = i;
        this.f19528b = i2;
        this.f19530d = 0;
        m25477a();
    }

    /* renamed from: b */
    public int m25473b(int i) {
        int i2;
        int i3;
        this.f19530d += i;
        int i4 = 0;
        while (true) {
            i2 = this.f19530d;
            i3 = 2;
            if (i2 <= 8) {
                break;
            }
            this.f19530d = i2 - 8;
            byte[] bArr = this.f19527a;
            int i5 = this.f19529c;
            i4 |= (bArr[i5] & 255) << this.f19530d;
            if (!m25471c(i5 + 1)) {
                i3 = 1;
            }
            this.f19529c = i5 + i3;
        }
        byte[] bArr2 = this.f19527a;
        int i6 = this.f19529c;
        int i7 = ((-1) >>> (32 - i)) & (i4 | ((bArr2[i6] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f19530d = 0;
            if (!m25471c(i6 + 1)) {
                i3 = 1;
            }
            this.f19529c = i6 + i3;
        }
        m25477a();
        return i7;
    }

    /* renamed from: c */
    public boolean m25472c() {
        boolean z = (this.f19527a[this.f19529c] & (128 >> this.f19530d)) != 0;
        m25466g();
        return z;
    }

    /* renamed from: d */
    public void m25469d(int i) {
        int i2 = this.f19529c;
        int i3 = i / 8;
        this.f19529c = i2 + i3;
        this.f19530d += i - (i3 * 8);
        int i4 = this.f19530d;
        if (i4 > 7) {
            this.f19529c++;
            this.f19530d = i4 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.f19529c) {
                m25477a();
                return;
            } else if (m25471c(i2)) {
                this.f19529c++;
                i2 += 2;
            }
        }
    }

    /* renamed from: e */
    public int m25468e() {
        int d = m25470d();
        return (d % 2 == 0 ? -1 : 1) * ((d + 1) / 2);
    }

    /* renamed from: f */
    public int m25467f() {
        return m25470d();
    }

    /* renamed from: g */
    public void m25466g() {
        int i = 1;
        int i2 = this.f19530d + 1;
        this.f19530d = i2;
        if (i2 == 8) {
            this.f19530d = 0;
            int i3 = this.f19529c;
            if (m25471c(i3 + 1)) {
                i = 2;
            }
            this.f19529c = i3 + i;
        }
        m25477a();
    }

    /* renamed from: c */
    public final boolean m25471c(int i) {
        if (2 <= i && i < this.f19528b) {
            byte[] bArr = this.f19527a;
            if (bArr[i] == 3 && bArr[i - 2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m25476a(int i) {
        int i2 = this.f19529c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.f19530d + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.f19528b) {
                break;
            } else if (m25471c(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.f19528b;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    /* renamed from: b */
    public boolean m25474b() {
        int i = this.f19529c;
        int i2 = this.f19530d;
        int i3 = 0;
        while (this.f19529c < this.f19528b && !m25472c()) {
            i3++;
        }
        boolean z = this.f19529c == this.f19528b;
        this.f19529c = i;
        this.f19530d = i2;
        return !z && m25476a((i3 * 2) + 1);
    }

    /* renamed from: a */
    public final void m25477a() {
        int i;
        int i2 = this.f19529c;
        Assertions.m25710b(i2 >= 0 && (i2 < (i = this.f19528b) || (i2 == i && this.f19530d == 0)));
    }

    /* renamed from: d */
    public final int m25470d() {
        int i = 0;
        int i2 = 0;
        while (!m25472c()) {
            i2++;
        }
        int i3 = (1 << i2) - 1;
        if (i2 > 0) {
            i = m25473b(i2);
        }
        return i3 + i;
    }
}
