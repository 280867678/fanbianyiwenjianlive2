package com.google.zxing.datamatrix.encoder;

import java.util.Arrays;

/* renamed from: com.google.zxing.datamatrix.encoder.e */
/* loaded from: classes4.dex */
public class C7091e {

    /* renamed from: a */
    private final CharSequence f23320a;

    /* renamed from: b */
    private final int f23321b;

    /* renamed from: c */
    private final int f23322c;

    /* renamed from: d */
    private final byte[] f23323d;

    public C7091e(CharSequence charSequence, int i, int i2) {
        this.f23320a = charSequence;
        this.f23322c = i;
        this.f23321b = i2;
        this.f23323d = new byte[i * i2];
        Arrays.fill(this.f23323d, (byte) -1);
    }

    /* renamed from: a */
    final int m46646a() {
        return this.f23321b;
    }

    /* renamed from: b */
    final int m46640b() {
        return this.f23322c;
    }

    /* renamed from: c */
    final byte[] m46637c() {
        return this.f23323d;
    }

    /* renamed from: a */
    public final boolean m46644a(int i, int i2) {
        return this.f23323d[(i2 * this.f23322c) + i] == 1;
    }

    /* renamed from: a */
    private void m46641a(int i, int i2, boolean z) {
        this.f23323d[(i2 * this.f23322c) + i] = z ? (byte) 1 : (byte) 0;
    }

    /* renamed from: b */
    private boolean m46638b(int i, int i2) {
        return this.f23323d[(i2 * this.f23322c) + i] < 0;
    }

    /* renamed from: d */
    public final void m46635d() {
        int i;
        int i2;
        int i3 = 4;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i3 == this.f23321b && i4 == 0) {
                i5++;
                m46645a(i5);
            }
            if (i3 == this.f23321b - 2 && i4 == 0 && this.f23322c % 4 != 0) {
                i5++;
                m46639b(i5);
            }
            if (i3 == this.f23321b - 2 && i4 == 0 && this.f23322c % 8 == 4) {
                i5++;
                m46636c(i5);
            }
            if (i3 == this.f23321b + 4 && i4 == 2 && this.f23322c % 8 == 0) {
                i5++;
                m46634d(i5);
            }
            do {
                if (i3 < this.f23321b && i4 >= 0 && m46638b(i4, i3)) {
                    i5++;
                    m46643a(i3, i4, i5);
                }
                i3 -= 2;
                i4 += 2;
                if (i3 < 0) {
                    break;
                }
            } while (i4 < this.f23322c);
            int i6 = i3 + 1;
            int i7 = i4 + 3;
            do {
                if (i6 >= 0 && i7 < this.f23322c && m46638b(i7, i6)) {
                    i5++;
                    m46643a(i6, i7, i5);
                }
                i6 += 2;
                i7 -= 2;
                if (i6 >= this.f23321b) {
                    break;
                }
            } while (i7 >= 0);
            i3 = i6 + 3;
            i4 = i7 + 1;
            i = this.f23321b;
            if (i3 >= i && i4 >= (i2 = this.f23322c)) {
                break;
            }
        }
        if (m46638b(i2 - 1, i - 1)) {
            m46641a(this.f23322c - 1, this.f23321b - 1, true);
            m46641a(this.f23322c - 2, this.f23321b - 2, true);
        }
    }

    /* renamed from: a */
    private void m46642a(int i, int i2, int i3, int i4) {
        if (i < 0) {
            int i5 = this.f23321b;
            i += i5;
            i2 += 4 - ((i5 + 4) % 8);
        }
        if (i2 < 0) {
            int i6 = this.f23322c;
            i2 += i6;
            i += 4 - ((i6 + 4) % 8);
        }
        boolean z = true;
        if ((this.f23320a.charAt(i3) & (1 << (8 - i4))) == 0) {
            z = false;
        }
        m46641a(i2, i, z);
    }

    /* renamed from: a */
    private void m46643a(int i, int i2, int i3) {
        int i4 = i - 2;
        int i5 = i2 - 2;
        m46642a(i4, i5, i3, 1);
        int i6 = i2 - 1;
        m46642a(i4, i6, i3, 2);
        int i7 = i - 1;
        m46642a(i7, i5, i3, 3);
        m46642a(i7, i6, i3, 4);
        m46642a(i7, i2, i3, 5);
        m46642a(i, i5, i3, 6);
        m46642a(i, i6, i3, 7);
        m46642a(i, i2, i3, 8);
    }

    /* renamed from: a */
    private void m46645a(int i) {
        m46642a(this.f23321b - 1, 0, i, 1);
        m46642a(this.f23321b - 1, 1, i, 2);
        m46642a(this.f23321b - 1, 2, i, 3);
        m46642a(0, this.f23322c - 2, i, 4);
        m46642a(0, this.f23322c - 1, i, 5);
        m46642a(1, this.f23322c - 1, i, 6);
        m46642a(2, this.f23322c - 1, i, 7);
        m46642a(3, this.f23322c - 1, i, 8);
    }

    /* renamed from: b */
    private void m46639b(int i) {
        m46642a(this.f23321b - 3, 0, i, 1);
        m46642a(this.f23321b - 2, 0, i, 2);
        m46642a(this.f23321b - 1, 0, i, 3);
        m46642a(0, this.f23322c - 4, i, 4);
        m46642a(0, this.f23322c - 3, i, 5);
        m46642a(0, this.f23322c - 2, i, 6);
        m46642a(0, this.f23322c - 1, i, 7);
        m46642a(1, this.f23322c - 1, i, 8);
    }

    /* renamed from: c */
    private void m46636c(int i) {
        m46642a(this.f23321b - 3, 0, i, 1);
        m46642a(this.f23321b - 2, 0, i, 2);
        m46642a(this.f23321b - 1, 0, i, 3);
        m46642a(0, this.f23322c - 2, i, 4);
        m46642a(0, this.f23322c - 1, i, 5);
        m46642a(1, this.f23322c - 1, i, 6);
        m46642a(2, this.f23322c - 1, i, 7);
        m46642a(3, this.f23322c - 1, i, 8);
    }

    /* renamed from: d */
    private void m46634d(int i) {
        m46642a(this.f23321b - 1, 0, i, 1);
        m46642a(this.f23321b - 1, this.f23322c - 1, i, 2);
        m46642a(0, this.f23322c - 3, i, 3);
        m46642a(0, this.f23322c - 2, i, 4);
        m46642a(0, this.f23322c - 1, i, 5);
        m46642a(1, this.f23322c - 3, i, 6);
        m46642a(1, this.f23322c - 2, i, 7);
        m46642a(1, this.f23322c - 1, i, 8);
    }
}
