package com.alipay.sdk.p203d;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.sdk.d.b */
/* loaded from: classes.dex */
public final class C1898b {
    /* renamed from: a */
    public static String m16444a(int i, String str, String str2) {
        byte[] bArr;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "DES");
            Cipher instance = Cipher.getInstance("DES");
            instance.init(i, secretKeySpec);
            if (i == 2) {
                bArr = C1897a.m16447a(str);
            } else {
                bArr = str.getBytes("UTF-8");
            }
            byte[] doFinal = instance.doFinal(bArr);
            if (i == 2) {
                return new String(doFinal);
            }
            return C1897a.m16446a(doFinal);
        } catch (Exception unused) {
            return null;
        }
    }
}
