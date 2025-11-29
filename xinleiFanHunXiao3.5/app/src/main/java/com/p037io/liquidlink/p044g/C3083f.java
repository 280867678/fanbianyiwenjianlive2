package com.p037io.liquidlink.p044g;

/* renamed from: com.io.liquidlink.g.f */
/* loaded from: classes7.dex */
class C3083f {

    /* renamed from: a */
    byte[] f1361a;

    public C3083f(byte[] bArr) {
        this.f1361a = bArr;
    }

    /* renamed from: a */
    public byte[] m1339a() {
        byte[] bArr = this.f1361a;
        byte[] bArr2 = new byte[bArr.length - 12];
        System.arraycopy(bArr, 12, bArr2, 0, bArr2.length);
        return bArr2;
    }
}
