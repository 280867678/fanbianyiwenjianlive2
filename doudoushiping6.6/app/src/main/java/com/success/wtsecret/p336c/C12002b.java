package com.success.wtsecret.p336c;

import com.success.wtsecret.base.C11997b;
import com.success.wtsecret.p334a.C11989a;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.IvParameterSpec;

/* renamed from: com.success.wtsecret.c.b */
/* loaded from: classes3.dex */
public class C12002b {

    /* renamed from: a */
    public static final String f40765a = "01234567";

    /* renamed from: com.success.wtsecret.c.b$a */
    /* loaded from: classes5.dex */
    @interface AbstractC12003a {
    }

    /* renamed from: a */
    public static String m31833a(String str, String str2, @AbstractC12003a int i) {
        try {
            SecureRandom secureRandom = new SecureRandom();
            DESKeySpec dESKeySpec = new DESKeySpec(str2.getBytes());
            SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(i, secretKeyFactory.generateSecret(dESKeySpec), secureRandom);
            if (i == 1) {
                return C11997b.m31841a(cipher.doFinal(str.getBytes("utf-8")));
            }
            return new String(cipher.doFinal(C11997b.m31842a(str)));
        } catch (UnsupportedEncodingException | InvalidKeyException | NoSuchAlgorithmException | InvalidKeySpecException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m31834a(String str, String str2) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("desede").generateSecret(new DESedeKeySpec(str2.getBytes()));
        Cipher cipher = Cipher.getInstance("desede/CBC/PKCS5Padding");
        cipher.init(1, generateSecret, new IvParameterSpec(f40765a.getBytes()));
        return C11989a.m31864a(cipher.doFinal(str.getBytes("utf-8")));
    }

    /* renamed from: b */
    public static String m31832b(String str, String str2) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("desede").generateSecret(new DESedeKeySpec(str2.getBytes()));
        Cipher cipher = Cipher.getInstance("desede/CBC/PKCS5Padding");
        cipher.init(2, generateSecret, new IvParameterSpec(f40765a.getBytes()));
        return new String(cipher.doFinal(C11989a.m31859f(str)), "utf-8");
    }

    /* renamed from: a */
    public static String m31835a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF8");
            byte[] bArr = new byte[bytes.length + (8 - (bytes.length % 8))];
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
            for (int length = bytes.length; length < bArr.length; length++) {
                bArr[length] = 0;
            }
            return new String(bArr, "UTF8");
        } catch (UnsupportedEncodingException unused) {
            System.out.println("Crypter.padding UnsupportedEncodingException");
            return null;
        }
    }
}
