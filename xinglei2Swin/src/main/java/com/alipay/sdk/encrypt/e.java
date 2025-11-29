package com.alipay.sdk.encrypt;

import com.alipay.sdk.util.c;
import java.io.ByteArrayOutputStream;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

public class e {
    private static final String a = "RSA";

    private static PublicKey b(String str, String str2) throws NoSuchAlgorithmException, Exception {
        return KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(a.a(str2)));
    }

    public static byte[] a(String str, String str2) {
        Throwable e;
        byte[] toByteArray;
        ByteArrayOutputStream byteArrayOutputStream = null;
        ByteArrayOutputStream byteArrayOutputStream2;
        try {
            str2 = b(a, str2);
            Cipher instance = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            instance.init(1, str2);
            str = str.getBytes("UTF-8");
            str2 = instance.getBlockSize();
            byteArrayOutputStream2 = new ByteArrayOutputStream();
            int i = 0;
            while (i < str.length) {
                try {
                    byteArrayOutputStream2.write(instance.doFinal(str, i, str.length - i < str2 ? str.length - i : str2));
                    i += str2;
                } catch (Exception e2) {
                    e = e2;
                }
            }
            toByteArray = byteArrayOutputStream2.toByteArray();
            try {
                byteArrayOutputStream2.close();
            } catch (Throwable e3) {
                c.a(e3);
            }
        } catch (Exception e4) {
            e3 = e4;
            byteArrayOutputStream2 = null;
            try {
                c.a(e3);
                if (byteArrayOutputStream2 != null) {
                    byteArrayOutputStream2.close();
                }
                return toByteArray;
            } catch (Throwable th) {
                str = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable e5) {
                        c.a(e5);
                    }
                }
                throw str;
            }
        } catch (Throwable th2) {
            str = th2;
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
            }
            throw str;
        }
        return toByteArray;
    }
}
