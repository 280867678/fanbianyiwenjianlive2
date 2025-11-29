package com.google.zxing.pdf417.encoder;

/* renamed from: com.google.zxing.pdf417.encoder.b */
/* loaded from: classes2.dex */
final class BarcodeRow {

    /* renamed from: a */
    private final byte[] f26402a;

    /* renamed from: b */
    private int f26403b = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BarcodeRow(int i) {
        this.f26402a = new byte[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15078a(int i, byte b) {
        this.f26402a[i] = b;
    }

    /* renamed from: a */
    private void m15077a(int i, boolean z) {
        this.f26402a[i] = z ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15076a(boolean z, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.f26403b;
            this.f26403b = i3 + 1;
            m15077a(i3, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] m15079a(int i) {
        byte[] bArr = new byte[this.f26402a.length * i];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = this.f26402a[i2 / i];
        }
        return bArr;
    }
}
