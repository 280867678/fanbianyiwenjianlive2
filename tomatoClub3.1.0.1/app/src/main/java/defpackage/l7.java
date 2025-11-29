package defpackage;

/* renamed from: l7  reason: default package */
/* loaded from: classes.dex */
class l7 {
    byte[] a;

    public l7(byte[] bArr) {
        this.a = bArr;
    }

    public byte[] a() {
        byte[] bArr = this.a;
        byte[] bArr2 = new byte[bArr.length - 12];
        System.arraycopy(bArr, 12, bArr2, 0, bArr2.length);
        return bArr2;
    }
}
