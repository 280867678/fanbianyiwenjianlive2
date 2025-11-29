package com.alipay.security.mobile.module.p017a.p018a;

import com.alipay.security.mobile.module.p017a.C1081a;
import java.security.MessageDigest;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

/* renamed from: com.alipay.security.mobile.module.a.a.b */
/* loaded from: classes.dex */
public final class C1083b {
    /* renamed from: a */
    public static String m2006a(String str) {
        try {
            if (C1081a.m2018a(str)) {
                return null;
            }
            MessageDigest messageDigest = MessageDigest.getInstance(McElieceCCA2KeyGenParameterSpec.SHA1);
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
