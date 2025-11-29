package com.huawei.p290a.p291a.p292a.p293a.p294a;

import android.text.TextUtils;
import com.huawei.p290a.p291a.p292a.p293a.p296c.C3157b;
import com.huawei.p290a.p291a.p292a.p293a.p296c.C3158c;
import com.huawei.p290a.p291a.p292a.p293a.p296c.C3161f;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.huawei.a.a.a.a.a.a */
/* loaded from: classes.dex */
public final class C3154a {

    /* renamed from: a */
    private static final String f15200a = "a";

    private C3154a() {
    }

    /* renamed from: a */
    public static String m9568a(String str, String str2) {
        C3161f.m9538a(f15200a, "a c en begin");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C3161f.m9537b(f15200a, "cbc encrypt param is not right");
            return "";
        }
        byte[] a = C3158c.m9548a(str2);
        if (a.length >= 16) {
            return m9567a(str, a);
        }
        C3161f.m9537b(f15200a, "key length is not right");
        return "";
    }

    /* renamed from: b */
    public static String m9563b(String str, String str2) {
        C3161f.m9538a(f15200a, "a c de begin");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C3161f.m9537b(f15200a, "content or key is null");
            return "";
        }
        byte[] a = C3158c.m9548a(str2);
        if (a.length >= 16) {
            return m9562b(str, a);
        }
        C3161f.m9537b(f15200a, "key length is not right");
        return "";
    }

    /* renamed from: a */
    public static String m9567a(String str, byte[] bArr) {
        C3161f.m9538a(f15200a, "a c en begin 2");
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16) {
            C3161f.m9537b(f15200a, "cbc encrypt param is not right");
            return "";
        }
        byte[] a = C3157b.m9549a(16);
        byte[] b = m9561b(str, bArr, a);
        return (b == null || b.length == 0) ? "" : m9559c(C3158c.m9547a(a), C3158c.m9547a(b));
    }

    /* renamed from: b */
    public static String m9562b(String str, byte[] bArr) {
        C3161f.m9538a(f15200a, "a c de begin 2");
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16) {
            return "";
        }
        String a = m9569a(str);
        String b = m9564b(str);
        if (!TextUtils.isEmpty(a) && !TextUtils.isEmpty(b)) {
            return m9566a(b, bArr, C3158c.m9548a(a));
        }
        C3161f.m9537b(f15200a, "ivParameter or encrypedWord is null");
        return "";
    }

    /* renamed from: b */
    private static byte[] m9561b(String str, byte[] bArr, byte[] bArr2) {
        if (TextUtils.isEmpty(str)) {
            C3161f.m9537b(f15200a, "cbc encrypt param is not right");
            return new byte[0];
        }
        try {
            return m9565a(str.getBytes("UTF-8"), bArr, bArr2);
        } catch (UnsupportedEncodingException e) {
            String str2 = f15200a;
            C3161f.m9537b(str2, " cbc encrypt data error" + e.getMessage());
            return new byte[0];
        }
    }

    /* renamed from: a */
    public static String m9566a(String str, byte[] bArr, byte[] bArr2) {
        C3161f.m9538a(f15200a, "a c de begin 4");
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16 || bArr2 == null || bArr2.length < 16) {
            C3161f.m9537b(f15200a, "cbc decrypt param is not right");
            return "";
        }
        try {
            return new String(m9560b(C3158c.m9548a(str), bArr, bArr2), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            String str2 = f15200a;
            C3161f.m9537b(str2, " cbc decrypt data error" + e.getMessage());
            return "";
        }
    }

    /* renamed from: c */
    private static String m9559c(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            return str2.substring(0, 6) + str.substring(0, 6) + str2.substring(6, 10) + str.substring(6, 16) + str2.substring(10, 16) + str.substring(16) + str2.substring(16);
        } catch (Exception e) {
            String str3 = f15200a;
            C3161f.m9537b(str3, "mix exception: " + e.getMessage());
            return "";
        }
    }

    /* renamed from: a */
    public static byte[] m9565a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        C3161f.m9538a(f15200a, "a c en begin 5");
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length < 16 || bArr3 == null || bArr3.length < 16) {
            C3161f.m9537b(f15200a, "cbc encrypt param is not right");
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        try {
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
            instance.init(1, secretKeySpec, new IvParameterSpec(bArr3));
            return instance.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException e) {
            String str = f15200a;
            C3161f.m9537b(str, "InvalidAlgorithmParameterException: " + e.getMessage());
            return new byte[0];
        } catch (InvalidKeyException e2) {
            String str2 = f15200a;
            C3161f.m9537b(str2, "InvalidKeyException: " + e2.getMessage());
            return new byte[0];
        } catch (NoSuchAlgorithmException e3) {
            String str3 = f15200a;
            C3161f.m9537b(str3, "NoSuchAlgorithmException: " + e3.getMessage());
            return new byte[0];
        } catch (BadPaddingException e4) {
            String str4 = f15200a;
            C3161f.m9537b(str4, "BadPaddingException: " + e4.getMessage());
            return new byte[0];
        } catch (IllegalBlockSizeException e5) {
            String str5 = f15200a;
            C3161f.m9537b(str5, "IllegalBlockSizeException: " + e5.getMessage());
            return new byte[0];
        } catch (NoSuchPaddingException e6) {
            String str6 = f15200a;
            C3161f.m9537b(str6, "NoSuchPaddingException: " + e6.getMessage());
            return new byte[0];
        }
    }

    /* renamed from: b */
    public static byte[] m9560b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        C3161f.m9538a(f15200a, "a c de begin 5");
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length < 16 || bArr3 == null || bArr3.length < 16) {
            C3161f.m9537b(f15200a, "cbc decrypt param is not right");
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        try {
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
            instance.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            return instance.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException e) {
            String str = f15200a;
            C3161f.m9537b(str, "InvalidAlgorithmParameterException: " + e.getMessage());
            return new byte[0];
        } catch (InvalidKeyException e2) {
            String str2 = f15200a;
            C3161f.m9537b(str2, "InvalidKeyException: " + e2.getMessage());
            return new byte[0];
        } catch (NoSuchAlgorithmException e3) {
            String str3 = f15200a;
            C3161f.m9537b(str3, "NoSuchAlgorithmException: " + e3.getMessage());
            return new byte[0];
        } catch (BadPaddingException e4) {
            String str4 = f15200a;
            C3161f.m9537b(str4, "BadPaddingException: " + e4.getMessage());
            return new byte[0];
        } catch (IllegalBlockSizeException e5) {
            String str5 = f15200a;
            C3161f.m9537b(str5, "IllegalBlockSizeException: " + e5.getMessage());
            return new byte[0];
        } catch (NoSuchPaddingException e6) {
            String str6 = f15200a;
            C3161f.m9537b(str6, "NoSuchPaddingException: " + e6.getMessage());
            return new byte[0];
        }
    }

    /* renamed from: a */
    private static String m9569a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return str.substring(6, 12) + str.substring(16, 26) + str.substring(32, 48);
        } catch (Exception e) {
            String str2 = f15200a;
            C3161f.m9537b(str2, "getIv exception : " + e.getMessage());
            return "";
        }
    }

    /* renamed from: b */
    private static String m9564b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return str.substring(0, 6) + str.substring(12, 16) + str.substring(26, 32) + str.substring(48);
        } catch (Exception e) {
            String str2 = f15200a;
            C3161f.m9537b(str2, "get encryptword exception : " + e.getMessage());
            return "";
        }
    }
}
