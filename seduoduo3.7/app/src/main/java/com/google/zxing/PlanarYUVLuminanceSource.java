package com.google.zxing;

/* loaded from: classes2.dex */
public final class PlanarYUVLuminanceSource extends LuminanceSource {

    /* renamed from: c */
    public final byte[] f28004c;

    /* renamed from: d */
    public final int f28005d;

    /* renamed from: e */
    public final int f28006e;

    /* renamed from: f */
    public final int f28007f;

    /* renamed from: g */
    public final int f28008g;

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public byte[] mo15148a(int i, byte[] bArr) {
        if (i < 0 || i >= m15151a()) {
            throw new IllegalArgumentException("Requested row is outside the image: " + i);
        }
        int c = m15150c();
        if (bArr == null || bArr.length < c) {
            bArr = new byte[c];
        }
        System.arraycopy(this.f28004c, ((i + this.f28008g) * this.f28005d) + this.f28007f, bArr, 0, c);
        return bArr;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: b */
    public byte[] mo15147b() {
        int c = m15150c();
        int a = m15151a();
        if (c == this.f28005d && a == this.f28006e) {
            return this.f28004c;
        }
        int i = c * a;
        byte[] bArr = new byte[i];
        int i2 = this.f28008g;
        int i3 = this.f28005d;
        int i4 = (i2 * i3) + this.f28007f;
        if (c == i3) {
            System.arraycopy(this.f28004c, i4, bArr, 0, i);
            return bArr;
        }
        byte[] bArr2 = this.f28004c;
        for (int i5 = 0; i5 < a; i5++) {
            System.arraycopy(bArr2, i4, bArr, i5 * c, c);
            i4 += this.f28005d;
        }
        return bArr;
    }
}
