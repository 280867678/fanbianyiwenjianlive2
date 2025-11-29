package com.alipay.sdk.encrypt;

import com.alipay.sdk.util.c;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class b {
    public static String a(String str, String str2) {
        return a(1, str, str2);
    }

    public static String b(String str, String str2) {
        return a(2, str, str2);
    }

    public static String a(int i, String str, String str2) {
        String str3 = "DES";
        try {
            Key secretKeySpec = new SecretKeySpec(str2.getBytes(), str3);
            str2 = Cipher.getInstance(str3);
            str2.init(i, secretKeySpec);
            if (i == 2) {
                str = a.a(str);
            } else {
                str = str.getBytes("UTF-8");
            }
            byte[] doFinal = str2.doFinal(str);
            if (i == 2) {
                i = new String(doFinal);
            } else {
                i = a.a(doFinal);
            }
            return i;
        } catch (Throwable e) {
            c.a(e);
            return 0;
        }
    }
}
