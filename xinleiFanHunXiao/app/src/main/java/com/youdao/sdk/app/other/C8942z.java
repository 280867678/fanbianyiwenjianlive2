package com.youdao.sdk.app.other;

import java.security.MessageDigest;
import java.util.concurrent.atomic.AtomicLong;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

/* renamed from: com.youdao.sdk.app.other.z */
/* loaded from: classes14.dex */
public class C8942z {

    /* renamed from: a */
    private static final AtomicLong f4217a = new AtomicLong(1);

    /* renamed from: a */
    public static String m292a(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(McElieceCCA2KeyGenParameterSpec.SHA1);
            byte[] bytes = str.getBytes("UTF-8");
            messageDigest.update(bytes, 0, bytes.length);
            byte[] digest = messageDigest.digest();
            int length = digest.length;
            for (int i = 0; i < length; i++) {
                sb.append(String.format("%02X", Byte.valueOf(digest[i])));
            }
            return sb.toString().toLowerCase();
        } catch (Exception unused) {
            return "";
        }
    }
}
