package com.youdao.sdk.app.other;

import android.util.Base64;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/* renamed from: com.youdao.sdk.app.other.i */
/* loaded from: classes10.dex */
public class C8941i {
    /* renamed from: a */
    public static byte[] m189a(String str, String str2) {
        return m188a(str, str2.getBytes());
    }

    /* renamed from: a */
    public static byte[] m188a(String str, byte[] bArr) {
        try {
            SecretKey generateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(str.getBytes()));
            Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
            instance.init(1, generateSecret, new IvParameterSpec(str.getBytes()));
            return instance.doFinal(bArr);
        } catch (Exception e) {
            throw new Exception(e);
        }
    }

    /* renamed from: b */
    public static byte[] m186b(String str, byte[] bArr) {
        try {
            new SecureRandom();
            SecretKey generateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(str.getBytes()));
            Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
            instance.init(2, generateSecret, new IvParameterSpec(str.getBytes()));
            return instance.doFinal(bArr);
        } catch (Exception e) {
            throw new Exception(e);
        }
    }

    /* renamed from: b */
    public static String m187b(String str, String str2) {
        try {
            return new String(m186b(str, Base64.decode(str2.getBytes(), 0)));
        } catch (Exception unused) {
            return "";
        }
    }
}
