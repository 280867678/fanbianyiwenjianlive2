package com.p037io.liquidlink.p044g;

/* renamed from: com.io.liquidlink.g.f */
/* loaded from: classes6.dex */
class C3085f {

    /* renamed from: a */
    byte[] f1361a;

    public C3085f(byte[] bArr) {
        this.f1361a = bArr;
    }

    /* renamed from: a */
    public byte[] m1466a() {
        byte[] bArr = this.f1361a;
        byte[] bArr2 = new byte[bArr.length - 12];
        System.arraycopy(bArr, 12, bArr2, 0, bArr2.length);
        return bArr2;
    }
}
