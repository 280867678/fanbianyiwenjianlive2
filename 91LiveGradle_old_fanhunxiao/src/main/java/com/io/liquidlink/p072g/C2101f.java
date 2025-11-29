package com.io.liquidlink.p072g;

/* access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.g.f */
public class C2101f {

    /* renamed from: a */
    byte[] f1523a;

    public C2101f(byte[] bArr) {
        this.f1523a = bArr;
    }

    /* renamed from: a */
    public byte[] mo33486a() {
        byte[] bArr = this.f1523a;
        byte[] bArr2 = new byte[(bArr.length - 12)];
        System.arraycopy(bArr, 12, bArr2, 0, bArr2.length);
        return bArr2;
    }
}
