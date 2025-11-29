package com.alipay.sdk.encrypt;

import com.alipay.sdk.util.C1040c;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.sdk.encrypt.b */
/* loaded from: classes.dex */
public class C1010b {
    /* renamed from: a */
    public static String m2161a(String str, String str2) {
        return m2162a(1, str, str2);
    }

    /* renamed from: b */
    public static String m2160b(String str, String str2) {
        return m2162a(2, str, str2);
    }

    /* renamed from: a */
    public static String m2162a(int i, String str, String str2) {
        byte[] bArr;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "DES");
            Cipher instance = Cipher.getInstance("DES");
            instance.init(i, secretKeySpec);
            if (i == 2) {
                bArr = C1009a.m2167a(str);
            } else {
                bArr = str.getBytes("UTF-8");
            }
            byte[] doFinal = instance.doFinal(bArr);
            if (i == 2) {
                return new String(doFinal);
            }
            return C1009a.m2166a(doFinal);
        } catch (Exception e) {
            C1040c.m2031a(e);
            return null;
        }
    }
}
