package com.google.zxing.common;

/* renamed from: com.google.zxing.common.c */
/* loaded from: classes2.dex */
public final class BitSource {

    /* renamed from: a */
    private final byte[] f25897a;

    /* renamed from: b */
    private int f25898b;

    /* renamed from: c */
    private int f25899c;

    public BitSource(byte[] bArr) {
        this.f25897a = bArr;
    }

    /* renamed from: a */
    public int m15668a() {
        return this.f25899c;
    }

    /* renamed from: b */
    public int m15666b() {
        return this.f25898b;
    }

    /* renamed from: a */
    public int m15667a(int i) {
        int i2;
        if (i <= 0 || i > 32 || i > m15665c()) {
            throw new IllegalArgumentException(String.valueOf(i));
        }
        int i3 = this.f25899c;
        if (i3 > 0) {
            int i4 = 8 - i3;
            int i5 = i < i4 ? i : i4;
            int i6 = i4 - i5;
            byte[] bArr = this.f25897a;
            int i7 = this.f25898b;
            i2 = (((255 >> (8 - i5)) << i6) & bArr[i7]) >> i6;
            i -= i5;
            this.f25899c += i5;
            if (this.f25899c == 8) {
                this.f25899c = 0;
                this.f25898b = i7 + 1;
            }
        } else {
            i2 = 0;
        }
        if (i <= 0) {
            return i2;
        }
        while (i >= 8) {
            byte[] bArr2 = this.f25897a;
            int i8 = this.f25898b;
            i2 = (i2 << 8) | (bArr2[i8] & 255);
            this.f25898b = i8 + 1;
            i -= 8;
        }
        if (i <= 0) {
            return i2;
        }
        int i9 = 8 - i;
        int i10 = (i2 << i) | ((((255 >> i9) << i9) & this.f25897a[this.f25898b]) >> i9);
        this.f25899c += i;
        return i10;
    }

    /* renamed from: c */
    public int m15665c() {
        return ((this.f25897a.length - this.f25898b) * 8) - this.f25899c;
    }
}
