package com.alipay.sdk.encrypt;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.sdk.encrypt.f */
/* loaded from: classes.dex */
public class C1014f {

    /* renamed from: a */
    private static String f516a = "DESede/CBC/PKCS5Padding";

    /* renamed from: a */
    public static byte[] m2280a(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher cipher = Cipher.getInstance(f516a);
            cipher.init(1, secretKeySpec, new IvParameterSpec(C1012d.m2284a(cipher, str2)));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m2278b(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher cipher = Cipher.getInstance(f516a);
            cipher.init(2, secretKeySpec, new IvParameterSpec(C1012d.m2284a(cipher, str2)));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m2281a(String str, String str2, String str3) {
        try {
            return C1009a.m2293a(m2280a(str, str2.getBytes(), str3));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m2279b(String str, String str2, String str3) {
        try {
            return new String(m2278b(str, C1009a.m2294a(str2), str3));
        } catch (Exception unused) {
            return null;
        }
    }
}
