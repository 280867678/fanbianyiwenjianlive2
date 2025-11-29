package com.alipay.security.mobile.module.p325a.p326a;

import com.alipay.security.mobile.module.p325a.C2654a;
import java.security.MessageDigest;

/* renamed from: com.alipay.security.mobile.module.a.a.b */
/* loaded from: classes.dex */
public final class C2656b {
    /* renamed from: a */
    public static String m35309a(String str) {
        try {
            if (C2654a.m35321a(str)) {
                return null;
            }
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(str.getBytes("UTF-8"));
            byte[] digest = messageDigest.digest();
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
