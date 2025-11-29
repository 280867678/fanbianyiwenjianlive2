package com.google.zxing.pdf417.encoder;

/* renamed from: com.google.zxing.pdf417.encoder.b */
/* loaded from: classes4.dex */
final class C7192b {

    /* renamed from: a */
    private final byte[] f23726a;

    /* renamed from: b */
    private int f23727b = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7192b(int i) {
        this.f23726a = new byte[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m46185a(int i, byte b) {
        this.f23726a[i] = b;
    }

    /* renamed from: a */
    private void m46184a(int i, boolean z) {
        this.f23726a[i] = z ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m46183a(boolean z, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.f23727b;
            this.f23727b = i3 + 1;
            m46184a(i3, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] m46186a(int i) {
        byte[] bArr = new byte[this.f23726a.length * i];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = this.f23726a[i2 / i];
        }
        return bArr;
    }
}
