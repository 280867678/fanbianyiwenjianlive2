package com.alipay.security.mobile.module.p017a.p018a;

import com.alipay.security.mobile.module.p017a.C1081a;
import java.security.MessageDigest;

/* renamed from: com.alipay.security.mobile.module.a.a.b */
/* loaded from: classes.dex */
public final class C1083b {
    /* renamed from: a */
    public static String m1879a(String str) {
        try {
            if (C1081a.m1891a(str)) {
                return null;
            }
            MessageDigest instance = MessageDigest.getInstance("SHA-1");
            instance.update(str.getBytes("UTF-8"));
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
