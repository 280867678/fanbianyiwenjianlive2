package com.alipay.sdk.encrypt;

import com.alipay.sdk.util.C0986c;
import com.bumptech.glide.load.Key;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.sdk.encrypt.b */
public class C0958b {
    /* renamed from: a */
    public static String m1189a(String str, String str2) {
        return m1188a(1, str, str2);
    }

    /* renamed from: b */
    public static String m1190b(String str, String str2) {
        return m1188a(2, str, str2);
    }

    /* renamed from: a */
    public static String m1188a(int i, String str, String str2) {
        byte[] bArr;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "DES");
            Cipher instance = Cipher.getInstance("DES");
            instance.init(i, secretKeySpec);
            if (i == 2) {
                bArr = C0957a.m1185a(str);
            } else {
                bArr = str.getBytes(Key.STRING_CHARSET_NAME);
            }
            byte[] doFinal = instance.doFinal(bArr);
            if (i == 2) {
                return new String(doFinal);
            }
            return C0957a.m1183a(doFinal);
        } catch (Exception e) {
            C0986c.m1317a(e);
            return null;
        }
    }
}
