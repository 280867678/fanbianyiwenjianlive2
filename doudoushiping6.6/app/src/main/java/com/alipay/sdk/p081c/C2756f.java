package com.alipay.sdk.p081c;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.sdk.c.f */
/* loaded from: classes2.dex */
public class C2756f {

    /* renamed from: a */
    private static String f5626a = "DESede/CBC/PKCS5Padding";

    /* renamed from: a */
    public static byte[] m66723a(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher cipher = Cipher.getInstance(f5626a);
            cipher.init(1, secretKeySpec, new IvParameterSpec(C2754d.m66727a(cipher, str2)));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m66721b(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher cipher = Cipher.getInstance(f5626a);
            cipher.init(2, secretKeySpec, new IvParameterSpec(C2754d.m66727a(cipher, str2)));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m66724a(String str, String str2, String str3) {
        try {
            return C2751a.m66736a(m66723a(str, str2.getBytes(), str3));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m66722b(String str, String str2, String str3) {
        try {
            return new String(m66721b(str, C2751a.m66737a(str2), str3));
        } catch (Exception unused) {
            return null;
        }
    }
}
