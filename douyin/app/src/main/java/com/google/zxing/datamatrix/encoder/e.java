package com.google.zxing.datamatrix.encoder;

import java.util.Arrays;

/* compiled from: DefaultPlacement.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final CharSequence f7387a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7388b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7389c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f7390d;

    public e(CharSequence charSequence, int i, int i2) {
        this.f7387a = charSequence;
        this.f7389c = i;
        this.f7388b = i2;
        this.f7390d = new byte[i * i2];
        Arrays.fill(this.f7390d, (byte) -1);
    }

    final byte[] a() {
        return this.f7390d;
    }

    final int b() {
        return this.f7389c;
    }

    final int c() {
        return this.f7388b;
    }

    public final void d() {
        int i;
        int i2;
        int i3 = 4;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i3 == this.f7388b && i4 == 0) {
                i5++;
                a(i5);
            }
            if (i3 == this.f7388b - 2 && i4 == 0 && this.f7389c % 4 != 0) {
                i5++;
                b(i5);
            }
            if (i3 == this.f7388b - 2 && i4 == 0 && this.f7389c % 8 == 4) {
                i5++;
                c(i5);
            }
            if (i3 == this.f7388b + 4 && i4 == 2 && this.f7389c % 8 == 0) {
                i5++;
                d(i5);
            }
            do {
                if (i3 < this.f7388b && i4 >= 0 && !b(i4, i3)) {
                    i5++;
                    a(i3, i4, i5);
                }
                i3 -= 2;
                i4 += 2;
                if (i3 < 0) {
                    break;
                }
            } while (i4 < this.f7389c);
            int i6 = i3 + 1;
            int i7 = i4 + 3;
            do {
                if (i6 >= 0 && i7 < this.f7389c && !b(i7, i6)) {
                    i5++;
                    a(i6, i7, i5);
                }
                i6 += 2;
                i7 -= 2;
                if (i6 >= this.f7388b) {
                    break;
                }
            } while (i7 >= 0);
            i3 = i6 + 3;
            i4 = i7 + 1;
            i = this.f7388b;
            if (i3 >= i && i4 >= (i2 = this.f7389c)) {
                break;
            }
        }
        if (!b(i2 - 1, i - 1)) {
            a(this.f7389c - 1, this.f7388b - 1, true);
            a(this.f7389c - 2, this.f7388b - 2, true);
        }
    }

    private boolean b(int i, int i2) {
        return this.f7390d[(i2 * this.f7389c) + i] >= 0;
    }

    private void c(int i) {
        a(this.f7388b - 3, 0, i, 1);
        a(this.f7388b - 2, 0, i, 2);
        a(this.f7388b - 1, 0, i, 3);
        a(0, this.f7389c - 2, i, 4);
        a(0, this.f7389c - 1, i, 5);
        a(1, this.f7389c - 1, i, 6);
        a(2, this.f7389c - 1, i, 7);
        a(3, this.f7389c - 1, i, 8);
    }

    public final boolean a(int i, int i2) {
        return this.f7390d[(i2 * this.f7389c) + i] == 1;
    }

    private void a(int i, int i2, boolean z) {
        this.f7390d[(i2 * this.f7389c) + i] = z ? (byte) 1 : (byte) 0;
    }

    private void b(int i) {
        a(this.f7388b - 3, 0, i, 1);
        a(this.f7388b - 2, 0, i, 2);
        a(this.f7388b - 1, 0, i, 3);
        a(0, this.f7389c - 4, i, 4);
        a(0, this.f7389c - 3, i, 5);
        a(0, this.f7389c - 2, i, 6);
        a(0, this.f7389c - 1, i, 7);
        a(1, this.f7389c - 1, i, 8);
    }

    private void a(int i, int i2, int i3, int i4) {
        if (i < 0) {
            int i5 = this.f7388b;
            i += i5;
            i2 += 4 - ((i5 + 4) % 8);
        }
        if (i2 < 0) {
            int i6 = this.f7389c;
            i2 += i6;
            i += 4 - ((i6 + 4) % 8);
        }
        boolean z = true;
        if ((this.f7387a.charAt(i3) & (1 << (8 - i4))) == 0) {
            z = false;
        }
        a(i2, i, z);
    }

    private void a(int i, int i2, int i3) {
        int i4 = i - 2;
        int i5 = i2 - 2;
        a(i4, i5, i3, 1);
        int i6 = i2 - 1;
        a(i4, i6, i3, 2);
        int i7 = i - 1;
        a(i7, i5, i3, 3);
        a(i7, i6, i3, 4);
        a(i7, i2, i3, 5);
        a(i, i5, i3, 6);
        a(i, i6, i3, 7);
        a(i, i2, i3, 8);
    }

    private void a(int i) {
        a(this.f7388b - 1, 0, i, 1);
        a(this.f7388b - 1, 1, i, 2);
        a(this.f7388b - 1, 2, i, 3);
        a(0, this.f7389c - 2, i, 4);
        a(0, this.f7389c - 1, i, 5);
        a(1, this.f7389c - 1, i, 6);
        a(2, this.f7389c - 1, i, 7);
        a(3, this.f7389c - 1, i, 8);
    }

    private void d(int i) {
        a(this.f7388b - 1, 0, i, 1);
        a(this.f7388b - 1, this.f7389c - 1, i, 2);
        a(0, this.f7389c - 3, i, 3);
        a(0, this.f7389c - 2, i, 4);
        a(0, this.f7389c - 1, i, 5);
        a(1, this.f7389c - 3, i, 6);
        a(1, this.f7389c - 2, i, 7);
        a(1, this.f7389c - 1, i, 8);
    }
}
