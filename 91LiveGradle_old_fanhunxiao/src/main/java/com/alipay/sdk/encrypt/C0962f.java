package com.alipay.sdk.encrypt;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.sdk.encrypt.f */
public class C0962f {

    /* renamed from: a */
    private static String f1001a = "DESede/CBC/PKCS5Padding";

    /* renamed from: a */
    public static byte[] m1197a(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher instance = Cipher.getInstance(f1001a);
            instance.init(1, secretKeySpec, new IvParameterSpec(C0960d.m1193a(instance, str2)));
            return instance.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m1199b(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher instance = Cipher.getInstance(f1001a);
            instance.init(2, secretKeySpec, new IvParameterSpec(C0960d.m1193a(instance, str2)));
            return instance.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m1196a(String str, String str2, String str3) {
        try {
            return C0957a.m1183a(m1197a(str, str2.getBytes(), str3));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m1198b(String str, String str2, String str3) {
        try {
            return new String(m1199b(str, C0957a.m1185a(str2), str3));
        } catch (Exception unused) {
            return null;
        }
    }
}
