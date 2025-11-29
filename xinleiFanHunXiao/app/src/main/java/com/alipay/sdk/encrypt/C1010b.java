package com.alipay.sdk.encrypt;

import com.alipay.sdk.util.C1040c;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.sdk.encrypt.b */
/* loaded from: classes.dex */
public class C1010b {
    /* renamed from: a */
    public static String m2288a(String str, String str2) {
        return m2289a(1, str, str2);
    }

    /* renamed from: b */
    public static String m2287b(String str, String str2) {
        return m2289a(2, str, str2);
    }

    /* renamed from: a */
    public static String m2289a(int i, String str, String str2) {
        byte[] bArr;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(i, secretKeySpec);
            if (i == 2) {
                bArr = C1009a.m2294a(str);
            } else {
                bArr = str.getBytes("UTF-8");
            }
            byte[] doFinal = cipher.doFinal(bArr);
            if (i == 2) {
                return new String(doFinal);
            }
            return C1009a.m2293a(doFinal);
        } catch (Exception e) {
            C1040c.m2158a(e);
            return null;
        }
    }
}
