package com.google.zxing.common;

/* compiled from: BitSource.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7350a;

    /* renamed from: b  reason: collision with root package name */
    private int f7351b;

    /* renamed from: c  reason: collision with root package name */
    private int f7352c;

    public c(byte[] bArr) {
        this.f7350a = bArr;
    }

    public int a(int i) {
        int i2;
        if (i <= 0 || i > 32 || i > a()) {
            throw new IllegalArgumentException(String.valueOf(i));
        }
        int i3 = this.f7352c;
        if (i3 > 0) {
            int i4 = 8 - i3;
            int i5 = i < i4 ? i : i4;
            int i6 = i4 - i5;
            byte[] bArr = this.f7350a;
            int i7 = this.f7351b;
            i2 = (((255 >> (8 - i5)) << i6) & bArr[i7]) >> i6;
            i -= i5;
            this.f7352c += i5;
            if (this.f7352c == 8) {
                this.f7352c = 0;
                this.f7351b = i7 + 1;
            }
        } else {
            i2 = 0;
        }
        if (i <= 0) {
            return i2;
        }
        while (i >= 8) {
            byte[] bArr2 = this.f7350a;
            int i8 = this.f7351b;
            i2 = (i2 << 8) | (bArr2[i8] & 255);
            this.f7351b = i8 + 1;
            i -= 8;
        }
        if (i <= 0) {
            return i2;
        }
        int i9 = 8 - i;
        int i10 = (i2 << i) | ((((255 >> i9) << i9) & this.f7350a[this.f7351b]) >> i9);
        this.f7352c += i;
        return i10;
    }

    public int b() {
        return this.f7352c;
    }

    public int c() {
        return this.f7351b;
    }

    public int a() {
        return ((this.f7350a.length - this.f7351b) * 8) - this.f7352c;
    }
}
