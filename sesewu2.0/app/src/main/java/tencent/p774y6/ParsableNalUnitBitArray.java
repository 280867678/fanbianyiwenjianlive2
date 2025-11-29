package tencent.p774y6;

import androidx.recyclerview.widget.RecyclerView;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.y6.c0 */
/* loaded from: classes.dex */
public final class ParsableNalUnitBitArray {

    /* renamed from: a */
    public byte[] f26288a;

    /* renamed from: b */
    public int f26289b;

    /* renamed from: c */
    public int f26290c;

    /* renamed from: d */
    public int f26291d = 0;

    public ParsableNalUnitBitArray(byte[] bArr, int i, int i2) {
        this.f26288a = bArr;
        this.f26290c = i;
        this.f26289b = i2;
        m704a();
    }

    /* renamed from: a */
    public final void m704a() {
        int i;
        int i2 = this.f26290c;
        C5817h0.m2426r(i2 >= 0 && (i2 < (i = this.f26289b) || (i2 == i && this.f26291d == 0)));
    }

    /* renamed from: b */
    public boolean m703b(int i) {
        int i2 = this.f26290c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.f26291d + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.f26289b) {
                break;
            } else if (m696i(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.f26289b;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    /* renamed from: c */
    public boolean m702c() {
        int i = this.f26290c;
        int i2 = this.f26291d;
        int i3 = 0;
        while (this.f26290c < this.f26289b && !m701d()) {
            i3++;
        }
        boolean z = this.f26290c == this.f26289b;
        this.f26290c = i;
        this.f26291d = i2;
        return !z && m703b((i3 * 2) + 1);
    }

    /* renamed from: d */
    public boolean m701d() {
        boolean z = (this.f26288a[this.f26290c] & (RecyclerView.AbstractC0155d0.FLAG_IGNORE >> this.f26291d)) != 0;
        m695j();
        return z;
    }

    /* renamed from: e */
    public int m700e(int i) {
        int i2;
        int i3;
        this.f26291d += i;
        int i4 = 0;
        while (true) {
            i2 = this.f26291d;
            i3 = 2;
            if (i2 <= 8) {
                break;
            }
            int i5 = i2 - 8;
            this.f26291d = i5;
            byte[] bArr = this.f26288a;
            int i6 = this.f26290c;
            i4 |= (bArr[i6] & 255) << i5;
            if (!m696i(i6 + 1)) {
                i3 = 1;
            }
            this.f26290c = i6 + i3;
        }
        byte[] bArr2 = this.f26288a;
        int i7 = this.f26290c;
        int i8 = ((-1) >>> (32 - i)) & (i4 | ((bArr2[i7] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f26291d = 0;
            if (!m696i(i7 + 1)) {
                i3 = 1;
            }
            this.f26290c = i7 + i3;
        }
        m704a();
        return i8;
    }

    /* renamed from: f */
    public final int m699f() {
        int i = 0;
        int i2 = 0;
        while (!m701d()) {
            i2++;
        }
        int i3 = (1 << i2) - 1;
        if (i2 > 0) {
            i = m700e(i2);
        }
        return i3 + i;
    }

    /* renamed from: g */
    public int m698g() {
        int f = m699f();
        return ((f + 1) / 2) * (f % 2 == 0 ? -1 : 1);
    }

    /* renamed from: h */
    public void m697h(byte[] bArr, int i, int i2) {
        this.f26288a = bArr;
        this.f26290c = i;
        this.f26289b = i2;
        this.f26291d = 0;
        m704a();
    }

    /* renamed from: i */
    public final boolean m696i(int i) {
        if (2 <= i && i < this.f26289b) {
            byte[] bArr = this.f26288a;
            if (bArr[i] == 3 && bArr[i - 2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public void m695j() {
        int i = 1;
        int i2 = this.f26291d + 1;
        this.f26291d = i2;
        if (i2 == 8) {
            this.f26291d = 0;
            int i3 = this.f26290c;
            if (m696i(i3 + 1)) {
                i = 2;
            }
            this.f26290c = i3 + i;
        }
        m704a();
    }

    /* renamed from: k */
    public void m694k(int i) {
        int i2 = this.f26290c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.f26290c = i4;
        int i5 = (i - (i3 * 8)) + this.f26291d;
        this.f26291d = i5;
        if (i5 > 7) {
            this.f26290c = i4 + 1;
            this.f26291d = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.f26290c) {
                m704a();
                return;
            } else if (m696i(i2)) {
                this.f26290c++;
                i2 += 2;
            }
        }
    }
}
