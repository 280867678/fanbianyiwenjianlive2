package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.s */
/* loaded from: classes4.dex */
public final class C6837s {

    /* renamed from: a */
    private byte[] f22636a;

    /* renamed from: b */
    private int f22637b;

    /* renamed from: c */
    private int f22638c;

    /* renamed from: d */
    private int f22639d;

    public C6837s(byte[] bArr, int i, int i2) {
        m47567a(bArr, i, i2);
    }

    /* renamed from: a */
    public void m47567a(byte[] bArr, int i, int i2) {
        this.f22636a = bArr;
        this.f22638c = i;
        this.f22637b = i2;
        this.f22639d = 0;
        m47558g();
    }

    /* renamed from: a */
    public void m47569a() {
        int i = 1;
        int i2 = this.f22639d + 1;
        this.f22639d = i2;
        if (i2 == 8) {
            this.f22639d = 0;
            int i3 = this.f22638c;
            if (m47561d(i3 + 1)) {
                i = 2;
            }
            this.f22638c = i3 + i;
        }
        m47558g();
    }

    /* renamed from: a */
    public void m47568a(int i) {
        int i2 = this.f22638c;
        int i3 = i / 8;
        this.f22638c = i2 + i3;
        this.f22639d += i - (i3 * 8);
        int i4 = this.f22639d;
        if (i4 > 7) {
            this.f22638c++;
            this.f22639d = i4 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.f22638c) {
                m47558g();
                return;
            } else if (m47561d(i2)) {
                this.f22638c++;
                i2 += 2;
            }
        }
    }

    /* renamed from: b */
    public boolean m47565b(int i) {
        int i2 = this.f22638c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.f22639d + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.f22637b) {
                break;
            } else if (m47561d(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.f22637b;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    /* renamed from: b */
    public boolean m47566b() {
        boolean z = (this.f22636a[this.f22638c] & (128 >> this.f22639d)) != 0;
        m47569a();
        return z;
    }

    /* renamed from: c */
    public int m47563c(int i) {
        int i2;
        int i3;
        this.f22639d += i;
        int i4 = 0;
        while (true) {
            i2 = this.f22639d;
            i3 = 2;
            if (i2 <= 8) {
                break;
            }
            this.f22639d = i2 - 8;
            byte[] bArr = this.f22636a;
            int i5 = this.f22638c;
            i4 |= (bArr[i5] & 255) << this.f22639d;
            if (!m47561d(i5 + 1)) {
                i3 = 1;
            }
            this.f22638c = i5 + i3;
        }
        byte[] bArr2 = this.f22636a;
        int i6 = this.f22638c;
        int i7 = ((-1) >>> (32 - i)) & (i4 | ((bArr2[i6] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f22639d = 0;
            if (!m47561d(i6 + 1)) {
                i3 = 1;
            }
            this.f22638c = i6 + i3;
        }
        m47558g();
        return i7;
    }

    /* renamed from: c */
    public boolean m47564c() {
        int i = this.f22638c;
        int i2 = this.f22639d;
        int i3 = 0;
        while (this.f22638c < this.f22637b && !m47566b()) {
            i3++;
        }
        boolean z = this.f22638c == this.f22637b;
        this.f22638c = i;
        this.f22639d = i2;
        return !z && m47565b((i3 * 2) + 1);
    }

    /* renamed from: d */
    public int m47562d() {
        return m47559f();
    }

    /* renamed from: e */
    public int m47560e() {
        int f = m47559f();
        return (f % 2 == 0 ? -1 : 1) * ((f + 1) / 2);
    }

    /* renamed from: f */
    private int m47559f() {
        int i = 0;
        int i2 = 0;
        while (!m47566b()) {
            i2++;
        }
        int i3 = (1 << i2) - 1;
        if (i2 > 0) {
            i = m47563c(i2);
        }
        return i3 + i;
    }

    /* renamed from: d */
    private boolean m47561d(int i) {
        if (2 <= i && i < this.f22637b) {
            byte[] bArr = this.f22636a;
            if (bArr[i] == 3 && bArr[i - 2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    private void m47558g() {
        int i;
        int i2 = this.f22638c;
        C6808a.m47822b(i2 >= 0 && (i2 < (i = this.f22637b) || (i2 == i && this.f22639d == 0)));
    }
}
