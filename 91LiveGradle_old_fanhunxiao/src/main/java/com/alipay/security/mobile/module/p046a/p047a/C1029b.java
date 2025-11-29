package com.alipay.security.mobile.module.p046a.p047a;

import com.alipay.security.mobile.module.p046a.C1027a;
import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* renamed from: com.alipay.security.mobile.module.a.a.b */
public final class C1029b {
    /* renamed from: a */
    public static String m1476a(String str) {
        try {
            if (C1027a.m1466a(str)) {
                return null;
            }
            MessageDigest instance = MessageDigest.getInstance("SHA-1");
            instance.update(str.getBytes(Key.STRING_CHARSET_NAME));
            byte[] digest = instance.digest();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < digest.length; i++) {
                sb.append(String.format("%02x", Byte.valueOf(digest[i])));
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
