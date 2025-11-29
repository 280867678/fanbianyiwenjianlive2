package com.alipay.p101b.p102a.p103a.p104a.p105a;

import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import java.security.MessageDigest;

/* renamed from: com.alipay.b.a.a.a.a.b */
/* loaded from: classes.dex */
public final class C1605b {
    /* renamed from: a */
    public static String m32946a(String str) {
        try {
            if (C1603a.m32958a(str)) {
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
