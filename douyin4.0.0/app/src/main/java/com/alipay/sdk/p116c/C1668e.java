package com.alipay.sdk.p116c;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.sdk.c.e */
/* loaded from: classes.dex */
public class C1668e {

    /* renamed from: a */
    private static String f11400a = "DESede/CBC/PKCS5Padding";

    /* renamed from: a */
    public static byte[] m32675a(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher instance = Cipher.getInstance(f11400a);
            instance.init(1, secretKeySpec, new IvParameterSpec(C1666c.m32679a(instance, str2)));
            return instance.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m32673b(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher instance = Cipher.getInstance(f11400a);
            instance.init(2, secretKeySpec, new IvParameterSpec(C1666c.m32679a(instance, str2)));
            return instance.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m32676a(String str, String str2, String str3) {
        try {
            return C1664a.m32685a(m32675a(str, str2.getBytes(), str3));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m32674b(String str, String str2, String str3) {
        try {
            return new String(m32673b(str, C1664a.m32686a(str2), str3));
        } catch (Exception unused) {
            return null;
        }
    }
}
