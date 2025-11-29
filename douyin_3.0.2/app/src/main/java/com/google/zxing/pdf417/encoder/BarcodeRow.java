package com.google.zxing.pdf417.encoder;

/* renamed from: com.google.zxing.pdf417.encoder.b */
/* loaded from: classes.dex */
final class BarcodeRow {

    /* renamed from: a */
    private final byte[] f24376a;

    /* renamed from: b */
    private int f24377b = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BarcodeRow(int i) {
        this.f24376a = new byte[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m12493a(int i, byte b) {
        this.f24376a[i] = b;
    }

    /* renamed from: a */
    private void m12492a(int i, boolean z) {
        this.f24376a[i] = z ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m12491a(boolean z, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.f24377b;
            this.f24377b = i3 + 1;
            m12492a(i3, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] m12494a(int i) {
        byte[] bArr = new byte[this.f24376a.length * i];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = this.f24376a[i2 / i];
        }
        return bArr;
    }
}
