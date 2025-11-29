package com.google.zxing.datamatrix.encoder;

import java.util.Arrays;

/* renamed from: com.google.zxing.datamatrix.encoder.e */
/* loaded from: classes2.dex */
public class DefaultPlacement {

    /* renamed from: a */
    private final CharSequence f26206a;

    /* renamed from: b */
    private final int f26207b;

    /* renamed from: c */
    private final int f26208c;

    /* renamed from: d */
    private final byte[] f26209d;

    public DefaultPlacement(CharSequence charSequence, int i, int i2) {
        this.f26206a = charSequence;
        this.f26208c = i;
        this.f26207b = i2;
        this.f26209d = new byte[i * i2];
        Arrays.fill(this.f26209d, (byte) -1);
    }

    /* renamed from: a */
    final int m15357a() {
        return this.f26207b;
    }

    /* renamed from: b */
    final int m15351b() {
        return this.f26208c;
    }

    /* renamed from: c */
    final byte[] m15348c() {
        return this.f26209d;
    }

    /* renamed from: a */
    public final boolean m15355a(int i, int i2) {
        return this.f26209d[(i2 * this.f26208c) + i] == 1;
    }

    /* renamed from: a */
    private void m15352a(int i, int i2, boolean z) {
        this.f26209d[(i2 * this.f26208c) + i] = z ? (byte) 1 : (byte) 0;
    }

    /* renamed from: b */
    private boolean m15349b(int i, int i2) {
        return this.f26209d[(i2 * this.f26208c) + i] >= 0;
    }

    /* renamed from: d */
    public final void m15346d() {
        int i;
        int i2;
        int i3 = 4;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i3 == this.f26207b && i4 == 0) {
                i5++;
                m15356a(i5);
            }
            if (i3 == this.f26207b - 2 && i4 == 0 && this.f26208c % 4 != 0) {
                i5++;
                m15350b(i5);
            }
            if (i3 == this.f26207b - 2 && i4 == 0 && this.f26208c % 8 == 4) {
                i5++;
                m15347c(i5);
            }
            if (i3 == this.f26207b + 4 && i4 == 2 && this.f26208c % 8 == 0) {
                i5++;
                m15345d(i5);
            }
            do {
                if (i3 < this.f26207b && i4 >= 0 && !m15349b(i4, i3)) {
                    i5++;
                    m15354a(i3, i4, i5);
                }
                i3 -= 2;
                i4 += 2;
                if (i3 < 0) {
                    break;
                }
            } while (i4 < this.f26208c);
            int i6 = i3 + 1;
            int i7 = i4 + 3;
            do {
                if (i6 >= 0 && i7 < this.f26208c && !m15349b(i7, i6)) {
                    i5++;
                    m15354a(i6, i7, i5);
                }
                i6 += 2;
                i7 -= 2;
                if (i6 >= this.f26207b) {
                    break;
                }
            } while (i7 >= 0);
            i3 = i6 + 3;
            i4 = i7 + 1;
            i = this.f26207b;
            if (i3 >= i && i4 >= (i2 = this.f26208c)) {
                break;
            }
        }
        if (!m15349b(i2 - 1, i - 1)) {
            m15352a(this.f26208c - 1, this.f26207b - 1, true);
            m15352a(this.f26208c - 2, this.f26207b - 2, true);
        }
    }

    /* renamed from: a */
    private void m15353a(int i, int i2, int i3, int i4) {
        if (i < 0) {
            int i5 = this.f26207b;
            i += i5;
            i2 += 4 - ((i5 + 4) % 8);
        }
        if (i2 < 0) {
            int i6 = this.f26208c;
            i2 += i6;
            i += 4 - ((i6 + 4) % 8);
        }
        boolean z = true;
        if ((this.f26206a.charAt(i3) & (1 << (8 - i4))) == 0) {
            z = false;
        }
        m15352a(i2, i, z);
    }

    /* renamed from: a */
    private void m15354a(int i, int i2, int i3) {
        int i4 = i - 2;
        int i5 = i2 - 2;
        m15353a(i4, i5, i3, 1);
        int i6 = i2 - 1;
        m15353a(i4, i6, i3, 2);
        int i7 = i - 1;
        m15353a(i7, i5, i3, 3);
        m15353a(i7, i6, i3, 4);
        m15353a(i7, i2, i3, 5);
        m15353a(i, i5, i3, 6);
        m15353a(i, i6, i3, 7);
        m15353a(i, i2, i3, 8);
    }

    /* renamed from: a */
    private void m15356a(int i) {
        m15353a(this.f26207b - 1, 0, i, 1);
        m15353a(this.f26207b - 1, 1, i, 2);
        m15353a(this.f26207b - 1, 2, i, 3);
        m15353a(0, this.f26208c - 2, i, 4);
        m15353a(0, this.f26208c - 1, i, 5);
        m15353a(1, this.f26208c - 1, i, 6);
        m15353a(2, this.f26208c - 1, i, 7);
        m15353a(3, this.f26208c - 1, i, 8);
    }

    /* renamed from: b */
    private void m15350b(int i) {
        m15353a(this.f26207b - 3, 0, i, 1);
        m15353a(this.f26207b - 2, 0, i, 2);
        m15353a(this.f26207b - 1, 0, i, 3);
        m15353a(0, this.f26208c - 4, i, 4);
        m15353a(0, this.f26208c - 3, i, 5);
        m15353a(0, this.f26208c - 2, i, 6);
        m15353a(0, this.f26208c - 1, i, 7);
        m15353a(1, this.f26208c - 1, i, 8);
    }

    /* renamed from: c */
    private void m15347c(int i) {
        m15353a(this.f26207b - 3, 0, i, 1);
        m15353a(this.f26207b - 2, 0, i, 2);
        m15353a(this.f26207b - 1, 0, i, 3);
        m15353a(0, this.f26208c - 2, i, 4);
        m15353a(0, this.f26208c - 1, i, 5);
        m15353a(1, this.f26208c - 1, i, 6);
        m15353a(2, this.f26208c - 1, i, 7);
        m15353a(3, this.f26208c - 1, i, 8);
    }

    /* renamed from: d */
    private void m15345d(int i) {
        m15353a(this.f26207b - 1, 0, i, 1);
        m15353a(this.f26207b - 1, this.f26208c - 1, i, 2);
        m15353a(0, this.f26208c - 3, i, 3);
        m15353a(0, this.f26208c - 2, i, 4);
        m15353a(0, this.f26208c - 1, i, 5);
        m15353a(1, this.f26208c - 3, i, 6);
        m15353a(1, this.f26208c - 2, i, 7);
        m15353a(1, this.f26208c - 1, i, 8);
    }
}
