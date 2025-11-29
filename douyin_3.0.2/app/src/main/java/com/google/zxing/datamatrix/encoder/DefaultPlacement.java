package com.google.zxing.datamatrix.encoder;

import java.util.Arrays;

/* renamed from: com.google.zxing.datamatrix.encoder.e */
/* loaded from: classes.dex */
public class DefaultPlacement {

    /* renamed from: a */
    private final CharSequence f24180a;

    /* renamed from: b */
    private final int f24181b;

    /* renamed from: c */
    private final int f24182c;

    /* renamed from: d */
    private final byte[] f24183d;

    public DefaultPlacement(CharSequence charSequence, int i, int i2) {
        this.f24180a = charSequence;
        this.f24182c = i;
        this.f24181b = i2;
        this.f24183d = new byte[i * i2];
        Arrays.fill(this.f24183d, (byte) -1);
    }

    /* renamed from: a */
    final int m12772a() {
        return this.f24181b;
    }

    /* renamed from: b */
    final int m12766b() {
        return this.f24182c;
    }

    /* renamed from: c */
    final byte[] m12763c() {
        return this.f24183d;
    }

    /* renamed from: a */
    public final boolean m12770a(int i, int i2) {
        return this.f24183d[(i2 * this.f24182c) + i] == 1;
    }

    /* renamed from: a */
    private void m12767a(int i, int i2, boolean z) {
        this.f24183d[(i2 * this.f24182c) + i] = z ? (byte) 1 : (byte) 0;
    }

    /* renamed from: b */
    private boolean m12764b(int i, int i2) {
        return this.f24183d[(i2 * this.f24182c) + i] >= 0;
    }

    /* renamed from: d */
    public final void m12761d() {
        int i;
        int i2;
        int i3 = 4;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i3 == this.f24181b && i4 == 0) {
                i5++;
                m12771a(i5);
            }
            if (i3 == this.f24181b - 2 && i4 == 0 && this.f24182c % 4 != 0) {
                i5++;
                m12765b(i5);
            }
            if (i3 == this.f24181b - 2 && i4 == 0 && this.f24182c % 8 == 4) {
                i5++;
                m12762c(i5);
            }
            if (i3 == this.f24181b + 4 && i4 == 2 && this.f24182c % 8 == 0) {
                i5++;
                m12760d(i5);
            }
            do {
                if (i3 < this.f24181b && i4 >= 0 && !m12764b(i4, i3)) {
                    i5++;
                    m12769a(i3, i4, i5);
                }
                i3 -= 2;
                i4 += 2;
                if (i3 < 0) {
                    break;
                }
            } while (i4 < this.f24182c);
            int i6 = i3 + 1;
            int i7 = i4 + 3;
            do {
                if (i6 >= 0 && i7 < this.f24182c && !m12764b(i7, i6)) {
                    i5++;
                    m12769a(i6, i7, i5);
                }
                i6 += 2;
                i7 -= 2;
                if (i6 >= this.f24181b) {
                    break;
                }
            } while (i7 >= 0);
            i3 = i6 + 3;
            i4 = i7 + 1;
            i = this.f24181b;
            if (i3 >= i && i4 >= (i2 = this.f24182c)) {
                break;
            }
        }
        if (!m12764b(i2 - 1, i - 1)) {
            m12767a(this.f24182c - 1, this.f24181b - 1, true);
            m12767a(this.f24182c - 2, this.f24181b - 2, true);
        }
    }

    /* renamed from: a */
    private void m12768a(int i, int i2, int i3, int i4) {
        if (i < 0) {
            int i5 = this.f24181b;
            i += i5;
            i2 += 4 - ((i5 + 4) % 8);
        }
        if (i2 < 0) {
            int i6 = this.f24182c;
            i2 += i6;
            i += 4 - ((i6 + 4) % 8);
        }
        boolean z = true;
        if ((this.f24180a.charAt(i3) & (1 << (8 - i4))) == 0) {
            z = false;
        }
        m12767a(i2, i, z);
    }

    /* renamed from: a */
    private void m12769a(int i, int i2, int i3) {
        int i4 = i - 2;
        int i5 = i2 - 2;
        m12768a(i4, i5, i3, 1);
        int i6 = i2 - 1;
        m12768a(i4, i6, i3, 2);
        int i7 = i - 1;
        m12768a(i7, i5, i3, 3);
        m12768a(i7, i6, i3, 4);
        m12768a(i7, i2, i3, 5);
        m12768a(i, i5, i3, 6);
        m12768a(i, i6, i3, 7);
        m12768a(i, i2, i3, 8);
    }

    /* renamed from: a */
    private void m12771a(int i) {
        m12768a(this.f24181b - 1, 0, i, 1);
        m12768a(this.f24181b - 1, 1, i, 2);
        m12768a(this.f24181b - 1, 2, i, 3);
        m12768a(0, this.f24182c - 2, i, 4);
        m12768a(0, this.f24182c - 1, i, 5);
        m12768a(1, this.f24182c - 1, i, 6);
        m12768a(2, this.f24182c - 1, i, 7);
        m12768a(3, this.f24182c - 1, i, 8);
    }

    /* renamed from: b */
    private void m12765b(int i) {
        m12768a(this.f24181b - 3, 0, i, 1);
        m12768a(this.f24181b - 2, 0, i, 2);
        m12768a(this.f24181b - 1, 0, i, 3);
        m12768a(0, this.f24182c - 4, i, 4);
        m12768a(0, this.f24182c - 3, i, 5);
        m12768a(0, this.f24182c - 2, i, 6);
        m12768a(0, this.f24182c - 1, i, 7);
        m12768a(1, this.f24182c - 1, i, 8);
    }

    /* renamed from: c */
    private void m12762c(int i) {
        m12768a(this.f24181b - 3, 0, i, 1);
        m12768a(this.f24181b - 2, 0, i, 2);
        m12768a(this.f24181b - 1, 0, i, 3);
        m12768a(0, this.f24182c - 2, i, 4);
        m12768a(0, this.f24182c - 1, i, 5);
        m12768a(1, this.f24182c - 1, i, 6);
        m12768a(2, this.f24182c - 1, i, 7);
        m12768a(3, this.f24182c - 1, i, 8);
    }

    /* renamed from: d */
    private void m12760d(int i) {
        m12768a(this.f24181b - 1, 0, i, 1);
        m12768a(this.f24181b - 1, this.f24182c - 1, i, 2);
        m12768a(0, this.f24182c - 3, i, 3);
        m12768a(0, this.f24182c - 2, i, 4);
        m12768a(0, this.f24182c - 1, i, 5);
        m12768a(1, this.f24182c - 3, i, 6);
        m12768a(1, this.f24182c - 2, i, 7);
        m12768a(1, this.f24182c - 1, i, 8);
    }
}
