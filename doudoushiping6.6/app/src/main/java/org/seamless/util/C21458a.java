package org.seamless.util;

/* renamed from: org.seamless.util.a */
/* loaded from: classes.dex */
public class C21458a {
    /* renamed from: a */
    public static byte[] m1437a(Byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = bArr[i].byteValue();
        }
        return bArr2;
    }

    /* renamed from: a */
    public static Byte[] m1438a(byte[] bArr) {
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = Byte.valueOf(bArr[i]);
        }
        return bArr2;
    }
}
