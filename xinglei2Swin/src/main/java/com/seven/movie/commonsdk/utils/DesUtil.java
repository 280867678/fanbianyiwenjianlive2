package com.seven.movie.commonsdk.utils;

import android.util.Base64;
import java.io.IOException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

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
        KeySpec dESKeySpec = new DESKeySpec(bArr2);
        bArr2 = DES;
        Key generateSecret = SecretKeyFactory.getInstance(bArr2).generateSecret(dESKeySpec);
        bArr2 = Cipher.getInstance(bArr2);
        bArr2.init(1, generateSecret, secureRandom);
        return bArr2.doFinal(bArr);
    }

    private static byte[] decrypt(byte[] bArr, byte[] bArr2) throws Exception {
        SecureRandom secureRandom = new SecureRandom();
        KeySpec dESKeySpec = new DESKeySpec(bArr2);
        bArr2 = DES;
        Key generateSecret = SecretKeyFactory.getInstance(bArr2).generateSecret(dESKeySpec);
        bArr2 = Cipher.getInstance(bArr2);
        bArr2.init(2, generateSecret, secureRandom);
        return bArr2.doFinal(bArr);
    }
}
