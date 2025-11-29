package com.alipay.sdk.p081c;

import com.alipay.sdk.util.C2788e;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.sdk.c.b */
/* loaded from: classes2.dex */
public class C2752b {
    /* renamed from: a */
    public static String m66731a(String str, String str2) {
        return m66732a(1, str, str2);
    }

    /* renamed from: b */
    public static String m66730b(String str, String str2) {
        return m66732a(2, str, str2);
    }

    /* renamed from: a */
    public static String m66732a(int i, String str, String str2) {
        byte[] bArr;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(i, secretKeySpec);
            if (i == 2) {
                bArr = C2751a.m66737a(str);
            } else {
                bArr = str.getBytes("UTF-8");
            }
            byte[] doFinal = cipher.doFinal(bArr);
            if (i == 2) {
                return new String(doFinal);
            }
            return C2751a.m66736a(doFinal);
        } catch (Exception e) {
            C2788e.m66577a(e);
            return null;
        }
    }
}
