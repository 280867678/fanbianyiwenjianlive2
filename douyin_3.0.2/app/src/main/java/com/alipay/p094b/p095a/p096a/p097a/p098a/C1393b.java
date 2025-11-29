package com.alipay.p094b.p095a.p096a.p097a.p098a;

import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import java.security.MessageDigest;

/* renamed from: com.alipay.b.a.a.a.a.b */
/* loaded from: classes.dex */
public final class C1393b {
    /* renamed from: a */
    public static String m29102a(String str) {
        try {
            if (C1391a.m29114a(str)) {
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
