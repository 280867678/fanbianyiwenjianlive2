package p067e.p170j.p171a.p172a.p219w0;

import com.flurry.android.Constants;

/* renamed from: e.j.a.a.w0.w */
/* loaded from: classes.dex */
public final class ParsableNalUnitBitArray {

    /* renamed from: a */
    public byte[] f16477a;

    /* renamed from: b */
    public int f16478b;

    /* renamed from: c */
    public int f16479c;

    /* renamed from: d */
    public int f16480d;

    public ParsableNalUnitBitArray(byte[] bArr, int i, int i2) {
        m6090a(bArr, i, i2);
    }

    /* renamed from: a */
    public void m6090a(byte[] bArr, int i, int i2) {
        this.f16477a = bArr;
        this.f16479c = i;
        this.f16478b = i2;
        this.f16480d = 0;
        m6092a();
    }

    /* renamed from: b */
    public int m6088b(int i) {
        int i2;
        int i3;
        this.f16480d += i;
        int i4 = 0;
        while (true) {
            i2 = this.f16480d;
            i3 = 2;
            if (i2 <= 8) {
                break;
            }
            this.f16480d = i2 - 8;
            byte[] bArr = this.f16477a;
            int i5 = this.f16479c;
            i4 |= (bArr[i5] & Constants.UNKNOWN) << this.f16480d;
            if (!m6086c(i5 + 1)) {
                i3 = 1;
            }
            this.f16479c = i5 + i3;
        }
        byte[] bArr2 = this.f16477a;
        int i6 = this.f16479c;
        int i7 = ((-1) >>> (32 - i)) & (i4 | ((bArr2[i6] & Constants.UNKNOWN) >> (8 - i2)));
        if (i2 == 8) {
            this.f16480d = 0;
            if (!m6086c(i6 + 1)) {
                i3 = 1;
            }
            this.f16479c = i6 + i3;
        }
        m6092a();
        return i7;
    }

    /* renamed from: c */
    public boolean m6087c() {
        boolean z = (this.f16477a[this.f16479c] & (128 >> this.f16480d)) != 0;
        m6081g();
        return z;
    }

    /* renamed from: d */
    public void m6084d(int i) {
        int i2 = this.f16479c;
        int i3 = i / 8;
        this.f16479c = i2 + i3;
        this.f16480d += i - (i3 * 8);
        int i4 = this.f16480d;
        if (i4 > 7) {
            this.f16479c++;
            this.f16480d = i4 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.f16479c) {
                m6092a();
                return;
            } else if (m6086c(i2)) {
                this.f16479c++;
                i2 += 2;
            }
        }
    }

    /* renamed from: e */
    public int m6083e() {
        int d = m6085d();
        return (d % 2 == 0 ? -1 : 1) * ((d + 1) / 2);
    }

    /* renamed from: f */
    public int m6082f() {
        return m6085d();
    }

    /* renamed from: g */
    public void m6081g() {
        int i = 1;
        int i2 = this.f16480d + 1;
        this.f16480d = i2;
        if (i2 == 8) {
            this.f16480d = 0;
            int i3 = this.f16479c;
            if (m6086c(i3 + 1)) {
                i = 2;
            }
            this.f16479c = i3 + i;
        }
        m6092a();
    }

    /* renamed from: c */
    public final boolean m6086c(int i) {
        if (2 <= i && i < this.f16478b) {
            byte[] bArr = this.f16477a;
            if (bArr[i] == 3 && bArr[i - 2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m6091a(int i) {
        int i2 = this.f16479c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.f16480d + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.f16478b) {
                break;
            } else if (m6086c(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.f16478b;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    /* renamed from: b */
    public boolean m6089b() {
        int i = this.f16479c;
        int i2 = this.f16480d;
        int i3 = 0;
        while (this.f16479c < this.f16478b && !m6087c()) {
            i3++;
        }
        boolean z = this.f16479c == this.f16478b;
        this.f16479c = i;
        this.f16480d = i2;
        return !z && m6091a((i3 * 2) + 1);
    }

    /* renamed from: a */
    public final void m6092a() {
        int i;
        int i2 = this.f16479c;
        Assertions.m6341b(i2 >= 0 && (i2 < (i = this.f16478b) || (i2 == i && this.f16480d == 0)));
    }

    /* renamed from: d */
    public final int m6085d() {
        int i = 0;
        int i2 = 0;
        while (!m6087c()) {
            i2++;
        }
        int i3 = (1 << i2) - 1;
        if (i2 > 0) {
            i = m6088b(i2);
        }
        return i3 + i;
    }
}
