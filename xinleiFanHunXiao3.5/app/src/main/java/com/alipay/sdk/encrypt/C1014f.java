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
    public static byte[] m2153a(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher instance = Cipher.getInstance(f516a);
            instance.init(1, secretKeySpec, new IvParameterSpec(C1012d.m2157a(instance, str2)));
            return instance.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m2151b(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher instance = Cipher.getInstance(f516a);
            instance.init(2, secretKeySpec, new IvParameterSpec(C1012d.m2157a(instance, str2)));
            return instance.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m2154a(String str, String str2, String str3) {
        try {
            return C1009a.m2166a(m2153a(str, str2.getBytes(), str3));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m2152b(String str, String str2, String str3) {
        try {
            return new String(m2151b(str, C1009a.m2167a(str2), str3));
        } catch (Exception unused) {
            return null;
        }
    }
}
