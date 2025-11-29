package com.alipay.p188b.p189a.p190a.p191a.p192a;

import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import java.security.MessageDigest;

/* renamed from: com.alipay.b.a.a.a.a.b */
/* loaded from: classes.dex */
public final class C1833b {
    /* renamed from: a */
    public static String m16609a(String str) {
        try {
            if (C1831a.m16621a(str)) {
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
