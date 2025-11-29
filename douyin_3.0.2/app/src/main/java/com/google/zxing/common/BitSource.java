package com.google.zxing.common;

/* renamed from: com.google.zxing.common.c */
/* loaded from: classes.dex */
public final class BitSource {

    /* renamed from: a */
    private final byte[] f23871a;

    /* renamed from: b */
    private int f23872b;

    /* renamed from: c */
    private int f23873c;

    public BitSource(byte[] bArr) {
        this.f23871a = bArr;
    }

    /* renamed from: a */
    public int m13083a() {
        return this.f23873c;
    }

    /* renamed from: b */
    public int m13081b() {
        return this.f23872b;
    }

    /* renamed from: a */
    public int m13082a(int i) {
        int i2;
        if (i <= 0 || i > 32 || i > m13080c()) {
            throw new IllegalArgumentException(String.valueOf(i));
        }
        int i3 = this.f23873c;
        if (i3 > 0) {
            int i4 = 8 - i3;
            int i5 = i < i4 ? i : i4;
            int i6 = i4 - i5;
            byte[] bArr = this.f23871a;
            int i7 = this.f23872b;
            i2 = (((255 >> (8 - i5)) << i6) & bArr[i7]) >> i6;
            i -= i5;
            this.f23873c += i5;
            if (this.f23873c == 8) {
                this.f23873c = 0;
                this.f23872b = i7 + 1;
            }
        } else {
            i2 = 0;
        }
        if (i <= 0) {
            return i2;
        }
        while (i >= 8) {
            byte[] bArr2 = this.f23871a;
            int i8 = this.f23872b;
            i2 = (i2 << 8) | (bArr2[i8] & 255);
            this.f23872b = i8 + 1;
            i -= 8;
        }
        if (i <= 0) {
            return i2;
        }
        int i9 = 8 - i;
        int i10 = (i2 << i) | ((((255 >> i9) << i9) & this.f23871a[this.f23872b]) >> i9);
        this.f23873c += i;
        return i10;
    }

    /* renamed from: c */
    public int m13080c() {
        return ((this.f23871a.length - this.f23872b) * 8) - this.f23873c;
    }
}
