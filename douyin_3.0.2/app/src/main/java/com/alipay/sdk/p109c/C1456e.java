package com.alipay.sdk.p109c;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.sdk.c.e */
/* loaded from: classes.dex */
public class C1456e {

    /* renamed from: a */
    private static String f9870a = "DESede/CBC/PKCS5Padding";

    /* renamed from: a */
    public static byte[] m28831a(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher instance = Cipher.getInstance(f9870a);
            instance.init(1, secretKeySpec, new IvParameterSpec(C1454c.m28835a(instance, str2)));
            return instance.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m28829b(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher instance = Cipher.getInstance(f9870a);
            instance.init(2, secretKeySpec, new IvParameterSpec(C1454c.m28835a(instance, str2)));
            return instance.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m28832a(String str, String str2, String str3) {
        try {
            return C1452a.m28841a(m28831a(str, str2.getBytes(), str3));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m28830b(String str, String str2, String str3) {
        try {
            return new String(m28829b(str, C1452a.m28842a(str2), str3));
        } catch (Exception unused) {
            return null;
        }
    }
}
