package com.google.zxing.common;

/* renamed from: com.google.zxing.common.c */
/* loaded from: classes4.dex */
public final class C7062c {

    /* renamed from: a */
    private final byte[] f23225a;

    /* renamed from: b */
    private int f23226b;

    /* renamed from: c */
    private int f23227c;

    public C7062c(byte[] bArr) {
        this.f23225a = bArr;
    }

    /* renamed from: a */
    public int m46772a() {
        return this.f23227c;
    }

    /* renamed from: b */
    public int m46770b() {
        return this.f23226b;
    }

    /* renamed from: a */
    public int m46771a(int i) {
        int i2;
        if (i <= 0 || i > 32 || i > m46769c()) {
            throw new IllegalArgumentException(String.valueOf(i));
        }
        int i3 = this.f23227c;
        if (i3 > 0) {
            int i4 = 8 - i3;
            int i5 = i < i4 ? i : i4;
            int i6 = i4 - i5;
            byte[] bArr = this.f23225a;
            int i7 = this.f23226b;
            i2 = (((255 >> (8 - i5)) << i6) & bArr[i7]) >> i6;
            i -= i5;
            this.f23227c += i5;
            if (this.f23227c == 8) {
                this.f23227c = 0;
                this.f23226b = i7 + 1;
            }
        } else {
            i2 = 0;
        }
        if (i <= 0) {
            return i2;
        }
        while (i >= 8) {
            byte[] bArr2 = this.f23225a;
            int i8 = this.f23226b;
            i2 = (i2 << 8) | (bArr2[i8] & 255);
            this.f23226b = i8 + 1;
            i -= 8;
        }
        if (i <= 0) {
            return i2;
        }
        int i9 = 8 - i;
        int i10 = (i2 << i) | ((((255 >> i9) << i9) & this.f23225a[this.f23226b]) >> i9);
        this.f23227c += i;
        return i10;
    }

    /* renamed from: c */
    public int m46769c() {
        return ((this.f23225a.length - this.f23226b) * 8) - this.f23227c;
    }
}
