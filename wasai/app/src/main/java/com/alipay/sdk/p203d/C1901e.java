package com.alipay.sdk.p203d;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.sdk.d.e */
/* loaded from: classes.dex */
public final class C1901e {

    /* renamed from: a */
    private static String f8267a = "DESede/CBC/PKCS5Padding";

    /* renamed from: a */
    public static byte[] m16439a(String str, byte[] bArr) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(new byte[8]);
            Cipher instance = Cipher.getInstance(f8267a);
            instance.init(1, secretKeySpec, ivParameterSpec);
            return instance.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m16437b(String str, byte[] bArr) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(new byte[8]);
            Cipher instance = Cipher.getInstance(f8267a);
            instance.init(2, secretKeySpec, ivParameterSpec);
            return instance.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m16440a(String str, String str2) {
        try {
            return C1897a.m16446a(m16439a(str, str2.getBytes()));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m16438b(String str, String str2) {
        try {
            return new String(m16437b(str, C1897a.m16447a(str2)));
        } catch (Exception unused) {
            return null;
        }
    }
}
