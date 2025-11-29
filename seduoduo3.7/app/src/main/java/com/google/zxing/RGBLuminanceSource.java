package com.google.zxing;

/* loaded from: classes2.dex */
public final class RGBLuminanceSource extends LuminanceSource {

    /* renamed from: c */
    public final byte[] f28009c;

    /* renamed from: d */
    public final int f28010d;

    /* renamed from: e */
    public final int f28011e;

    /* renamed from: f */
    public final int f28012f;

    /* renamed from: g */
    public final int f28013g;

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
        System.arraycopy(this.f28009c, ((i + this.f28013g) * this.f28010d) + this.f28012f, bArr, 0, c);
        return bArr;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: b */
    public byte[] mo15147b() {
        int c = m15150c();
        int a = m15151a();
        if (c == this.f28010d && a == this.f28011e) {
            return this.f28009c;
        }
        int i = c * a;
        byte[] bArr = new byte[i];
        int i2 = this.f28013g;
        int i3 = this.f28010d;
        int i4 = (i2 * i3) + this.f28012f;
        if (c == i3) {
            System.arraycopy(this.f28009c, i4, bArr, 0, i);
            return bArr;
        }
        byte[] bArr2 = this.f28009c;
        for (int i5 = 0; i5 < a; i5++) {
            System.arraycopy(bArr2, i4, bArr, i5 * c, c);
            i4 += this.f28010d;
        }
        return bArr;
    }
}
