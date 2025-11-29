package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.r */
/* loaded from: classes.dex */
public final class ParsableNalUnitBitArray {

    /* renamed from: a */
    private byte[] f18485a;

    /* renamed from: b */
    private int f18486b;

    /* renamed from: c */
    private int f18487c;

    /* renamed from: d */
    private int f18488d;

    public ParsableNalUnitBitArray(byte[] bArr, int i, int i2) {
        m20161a(bArr, i, i2);
    }

    /* renamed from: a */
    public void m20161a(byte[] bArr, int i, int i2) {
        this.f18485a = bArr;
        this.f18487c = i;
        this.f18486b = i2;
        this.f18488d = 0;
        m20152g();
    }

    /* renamed from: a */
    public void m20163a() {
        int i = 1;
        int i2 = this.f18488d + 1;
        this.f18488d = i2;
        if (i2 == 8) {
            this.f18488d = 0;
            int i3 = this.f18487c;
            if (m20155d(i3 + 1)) {
                i = 2;
            }
            this.f18487c = i3 + i;
        }
        m20152g();
    }

    /* renamed from: a */
    public void m20162a(int i) {
        int i2 = this.f18487c;
        int i3 = i / 8;
        this.f18487c = i2 + i3;
        this.f18488d += i - (i3 * 8);
        int i4 = this.f18488d;
        if (i4 > 7) {
            this.f18487c++;
            this.f18488d = i4 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.f18487c) {
                m20152g();
                return;
            } else if (m20155d(i2)) {
                this.f18487c++;
                i2 += 2;
            }
        }
    }

    /* renamed from: b */
    public boolean m20159b(int i) {
        int i2 = this.f18487c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.f18488d + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.f18486b) {
                break;
            } else if (m20155d(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.f18486b;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    /* renamed from: b */
    public boolean m20160b() {
        boolean z = (this.f18485a[this.f18487c] & (128 >> this.f18488d)) != 0;
        m20163a();
        return z;
    }

    /* renamed from: c */
    public int m20157c(int i) {
        int i2;
        int i3;
        this.f18488d += i;
        int i4 = 0;
        while (true) {
            i2 = this.f18488d;
            i3 = 2;
            if (i2 <= 8) {
                break;
            }
            this.f18488d = i2 - 8;
            byte[] bArr = this.f18485a;
            int i5 = this.f18487c;
            i4 |= (bArr[i5] & 255) << this.f18488d;
            if (!m20155d(i5 + 1)) {
                i3 = 1;
            }
            this.f18487c = i5 + i3;
        }
        byte[] bArr2 = this.f18485a;
        int i6 = this.f18487c;
        int i7 = ((-1) >>> (32 - i)) & (i4 | ((bArr2[i6] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f18488d = 0;
            if (!m20155d(i6 + 1)) {
                i3 = 1;
            }
            this.f18487c = i6 + i3;
        }
        m20152g();
        return i7;
    }

    /* renamed from: c */
    public boolean m20158c() {
        int i = this.f18487c;
        int i2 = this.f18488d;
        int i3 = 0;
        while (this.f18487c < this.f18486b && !m20160b()) {
            i3++;
        }
        boolean z = this.f18487c == this.f18486b;
        this.f18487c = i;
        this.f18488d = i2;
        return !z && m20159b((i3 * 2) + 1);
    }

    /* renamed from: d */
    public int m20156d() {
        return m20153f();
    }

    /* renamed from: e */
    public int m20154e() {
        int f = m20153f();
        return (f % 2 == 0 ? -1 : 1) * ((f + 1) / 2);
    }

    /* renamed from: f */
    private int m20153f() {
        int i = 0;
        int i2 = 0;
        while (!m20160b()) {
            i2++;
        }
        int i3 = (1 << i2) - 1;
        if (i2 > 0) {
            i = m20157c(i2);
        }
        return i3 + i;
    }

    /* renamed from: d */
    private boolean m20155d(int i) {
        if (2 <= i && i < this.f18486b) {
            byte[] bArr = this.f18485a;
            if (bArr[i] == 3 && bArr[i - 2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    private void m20152g() {
        int i;
        int i2 = this.f18487c;
        Assertions.m20400b(i2 >= 0 && (i2 < (i = this.f18486b) || (i2 == i && this.f18488d == 0)));
    }
}
