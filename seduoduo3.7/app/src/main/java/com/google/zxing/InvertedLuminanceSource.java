package com.google.zxing;

/* loaded from: classes2.dex */
public final class InvertedLuminanceSource extends LuminanceSource {

    /* renamed from: c */
    public final LuminanceSource f27999c;

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public byte[] mo15148a(int i, byte[] bArr) {
        byte[] a = this.f27999c.mo15148a(i, bArr);
        int c = m15150c();
        for (int i2 = 0; i2 < c; i2++) {
            a[i2] = (byte) (255 - (a[i2] & 255));
        }
        return a;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: b */
    public byte[] mo15147b() {
        byte[] b = this.f27999c.mo15147b();
        int c = m15150c() * m15151a();
        byte[] bArr = new byte[c];
        for (int i = 0; i < c; i++) {
            bArr[i] = (byte) (255 - (b[i] & 255));
        }
        return bArr;
    }
}
