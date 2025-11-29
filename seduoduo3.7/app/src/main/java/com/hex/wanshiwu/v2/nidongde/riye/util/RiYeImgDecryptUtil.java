package com.hex.wanshiwu.v2.nidongde.riye.util;

/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.util.RiYeImgDecryptUtil */
/* loaded from: classes2.dex */
public class RiYeImgDecryptUtil {
    /* renamed from: a */
    public static byte[] m11402a(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = (byte) (bArr[i] ^ ((byte) "s48d5155xxx@2xx222".charAt(i % 18)));
        }
        return bArr2;
    }
}
