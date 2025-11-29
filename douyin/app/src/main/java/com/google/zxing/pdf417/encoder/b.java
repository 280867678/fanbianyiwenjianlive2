package com.google.zxing.pdf417.encoder;

/* compiled from: BarcodeRow.java */
/* loaded from: classes2.dex */
final class b {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7487a;

    /* renamed from: b  reason: collision with root package name */
    private int f7488b = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(int i) {
        this.f7487a = new byte[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, byte b2) {
        this.f7487a[i] = b2;
    }

    private void a(int i, boolean z) {
        this.f7487a[i] = z ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.f7488b;
            this.f7488b = i3 + 1;
            a(i3, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] a(int i) {
        byte[] bArr = new byte[this.f7487a.length * i];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = this.f7487a[i2 / i];
        }
        return bArr;
    }
}
