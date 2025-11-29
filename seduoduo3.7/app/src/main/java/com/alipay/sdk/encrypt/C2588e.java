package com.alipay.sdk.encrypt;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.sdk.encrypt.e */
/* loaded from: classes.dex */
public class C2588e {

    /* renamed from: a */
    public static String f8878a = "DESede/CBC/PKCS5Padding";

    /* renamed from: a */
    public static byte[] m35571a(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher cipher = Cipher.getInstance(f8878a);
            cipher.init(1, secretKeySpec, new IvParameterSpec(C2586c.m35575a(cipher, str2)));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m35569b(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher cipher = Cipher.getInstance(f8878a);
            cipher.init(2, secretKeySpec, new IvParameterSpec(C2586c.m35575a(cipher, str2)));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m35572a(String str, String str2, String str3) {
        try {
            return C2584a.m35581a(m35571a(str, str2.getBytes(), str3));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m35570b(String str, String str2, String str3) {
        try {
            return new String(m35569b(str, C2584a.m35582a(str2), str3));
        } catch (Exception unused) {
            return null;
        }
    }
}
