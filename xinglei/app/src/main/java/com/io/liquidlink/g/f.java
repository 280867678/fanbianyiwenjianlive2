package com.io.liquidlink.g;

/* loaded from: classes6.dex */
class f {
    byte[] a;

    public f(byte[] bArr) {
        this.a = bArr;
    }

    public byte[] a() {
        byte[] bArr = this.a;
        byte[] bArr2 = new byte[bArr.length - 12];
        System.arraycopy(bArr, 12, bArr2, 0, bArr2.length);
        return bArr2;
    }
}
