package com.seven.movie.commonsdk.utils;

import android.util.Base64;
import java.io.IOException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

/* loaded from: classes10.dex */
public class DesUtil {
    private static final String DES = "DES";

    public static void main(String[] strArr) throws Exception {
        System.out.println(Base64.decode("12345678", 0));
    }

    public static String encrypt(String str, String str2) throws Exception {
        return Base64.encodeToString(encrypt(str.getBytes(), str2.getBytes()), 2);
    }

    public static String decrypt(String str, String str2) throws IOException, Exception {
        if (str == null) {
            return null;
        }
        return new String(decrypt(Base64.decode(str, 2), str2.getBytes()));
    }

    private static byte[] encrypt(byte[] bArr, byte[] bArr2) throws Exception {
        SecureRandom secureRandom = new SecureRandom();
        SecretKey generateSecret = SecretKeyFactory.getInstance(DES).generateSecret(new DESKeySpec(bArr2));
        Cipher instance = Cipher.getInstance(DES);
        instance.init(1, generateSecret, secureRandom);
        return instance.doFinal(bArr);
    }

    private static byte[] decrypt(byte[] bArr, byte[] bArr2) throws Exception {
        SecureRandom secureRandom = new SecureRandom();
        SecretKey generateSecret = SecretKeyFactory.getInstance(DES).generateSecret(new DESKeySpec(bArr2));
        Cipher instance = Cipher.getInstance(DES);
        instance.init(2, generateSecret, secureRandom);
        return instance.doFinal(bArr);
    }
}
