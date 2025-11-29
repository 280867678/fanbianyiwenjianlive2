package com.io.liquidlink.g;

/* loaded from: classes3.dex */
class f {

    /* renamed from: a  reason: collision with root package name */
    byte[] f531a;

    public f(byte[] bArr) {
        this.f531a = bArr;
    }

    public byte[] a() {
        byte[] bArr = this.f531a;
        byte[] bArr2 = new byte[bArr.length - 12];
        System.arraycopy(bArr, 12, bArr2, 0, bArr2.length);
        return bArr2;
    }
}
