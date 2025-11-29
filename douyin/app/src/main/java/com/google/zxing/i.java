package com.google.zxing;

/* compiled from: RGBLuminanceSource.java */
/* loaded from: classes.dex */
public final class i extends e {

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f7414c;

    /* renamed from: d  reason: collision with root package name */
    private final int f7415d;
    private final int e;
    private final int f;
    private final int g;

    public i(int i, int i2, int[] iArr) {
        super(i, i2);
        this.f7415d = i;
        this.e = i2;
        this.f = 0;
        this.g = 0;
        int i3 = i * i2;
        this.f7414c = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = iArr[i4];
            this.f7414c[i4] = (byte) (((((i5 >> 16) & 255) + ((i5 >> 7) & 510)) + (i5 & 255)) / 4);
        }
    }

    @Override // com.google.zxing.e
    public byte[] a(int i, byte[] bArr) {
        if (i < 0 || i >= a()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i)));
        }
        int c2 = c();
        if (bArr == null || bArr.length < c2) {
            bArr = new byte[c2];
        }
        System.arraycopy(this.f7414c, ((i + this.g) * this.f7415d) + this.f, bArr, 0, c2);
        return bArr;
    }

    @Override // com.google.zxing.e
    public byte[] b() {
        int c2 = c();
        int a2 = a();
        if (c2 == this.f7415d && a2 == this.e) {
            return this.f7414c;
        }
        int i = c2 * a2;
        byte[] bArr = new byte[i];
        int i2 = this.g;
        int i3 = this.f7415d;
        int i4 = (i2 * i3) + this.f;
        if (c2 == i3) {
            System.arraycopy(this.f7414c, i4, bArr, 0, i);
            return bArr;
        }
        for (int i5 = 0; i5 < a2; i5++) {
            System.arraycopy(this.f7414c, i4, bArr, i5 * c2, c2);
            i4 += this.f7415d;
        }
        return bArr;
    }

    @Override // com.google.zxing.e
    public boolean e() {
        return true;
    }

    @Override // com.google.zxing.e
    public e a(int i, int i2, int i3, int i4) {
        return new i(this.f7414c, this.f7415d, this.e, this.f + i, this.g + i2, i3, i4);
    }

    private i(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6) {
        super(i5, i6);
        if (i5 + i3 > i || i6 + i4 > i2) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f7414c = bArr;
        this.f7415d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
    }
}
